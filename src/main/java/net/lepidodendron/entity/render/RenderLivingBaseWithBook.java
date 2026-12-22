package net.lepidodendron.entity.render;

import net.lepidodendron.entity.base.EntityPrehistoricFloraAgeableBase;
import net.lepidodendron.entity.base.ModelTurn;
import net.lepidodendron.entity.model.ModelBasePalaeopedia;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class RenderLivingBaseWithBook<T extends EntityLiving> extends RenderLiving<T>
{

    protected ModelBasePalaeopedia bookModel;

    // The sexed pages call PageEntity.renderEntity directly, replacing its outer page frame.
    protected static boolean isBookPageCaller(String callerClass) {
        return "vazkii.patchouli.client.book.page.PageEntity".equals(callerClass)
                || "net.lepidodendron.util.patchouli.GenderedEntityPage".equals(callerClass);
    }

    public RenderLivingBaseWithBook(RenderManager rendermanagerIn, ModelBase modelbaseIn, ModelBasePalaeopedia modelBaseBook, float shadowsizeIn) {
        super(rendermanagerIn, modelbaseIn, shadowsizeIn);
        this.bookModel = modelBaseBook;
    }

    public RenderLivingBaseWithBook(RenderManager rendermanagerIn, ModelBase modelbaseIn, float shadowsizeIn) {
        super(rendermanagerIn, modelbaseIn, shadowsizeIn);
        try {
            this.bookModel = (ModelBasePalaeopedia) modelbaseIn.getClass().newInstance();
        }
        catch (Exception e) {
            this.bookModel = null;
        }
    }

    @Override
    public void doRender(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
        try {
            StackTraceElement[] elements = new Throwable().getStackTrace();
            String  callerClass = elements[4].getClassName();
            if (this.bookModel != null && isBookPageCaller(callerClass)) {
                GlStateManager.pushMatrix();
                GlStateManager.disableCull();
                GlStateManager.enableAlpha();
                boolean flag = this.setDoRenderBrightness(entity, partialTicks);
                if (!this.bindEntityTexture(entity))
                {
                    return;
                }
                this.bookModel.renderStaticBook(this.prepareScale(entity, partialTicks), entity);
                if (flag)
                {
                    this.unsetBrightness();
                }
                GlStateManager.depthMask(true);
                GlStateManager.disableRescaleNormal();
                GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
                GlStateManager.enableTexture2D();
                GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
                GlStateManager.enableCull();
                GlStateManager.popMatrix();
            }
            else {
                ModelTurn.Look look = entity instanceof EntityPrehistoricFloraAgeableBase
                        ? ((EntityPrehistoricFloraAgeableBase) entity).getModelLook() : null;
                if (look == null || entity.isRiding() || isBookPageCaller(callerClass)) {
                    super.doRender(entity, x, y, z, entityYaw, partialTicks);
                    return;
                }
                float yaw = entity.rotationYawHead, lastYaw = entity.prevRotationYawHead;
                float pitch = entity.rotationPitch, lastPitch = entity.prevRotationPitch;
                try {
                    entity.rotationYawHead = look.yaw;
                    entity.prevRotationYawHead = look.previousYaw;
                    entity.rotationPitch = look.pitch;
                    entity.prevRotationPitch = look.previousPitch;
                    super.doRender(entity, x, y, z, entityYaw, partialTicks);
                } finally {
                    entity.rotationYawHead = yaw;
                    entity.prevRotationYawHead = lastYaw;
                    entity.rotationPitch = pitch;
                    entity.prevRotationPitch = lastPitch;
                }
            }
        }
        catch (Exception e)
        {
            //Do nothing
        }
    }
}

