package net.lepidodendron.entity.render;

import net.lepidodendron.entity.base.ModelTurn;
import net.lepidodendron.entity.model.ModelBasePalaeopedia;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class RenderLivingBaseWithBook<T extends EntityLiving> extends RenderLiving<T>
{

    protected ModelBasePalaeopedia bookModel;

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
            boolean bookPreview = BookRenderContext.isEntity();
            if (this.bookModel != null && bookPreview) {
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
                if (entity.isRiding() || bookPreview) {
                    super.doRender(entity, x, y, z, entityYaw, partialTicks);
                    return;
                }
                float yaw = entity.rotationYawHead, lastYaw = entity.prevRotationYawHead;
                float pitch = entity.rotationPitch, lastPitch = entity.prevRotationPitch;
                try {
                    ModelTurn.Look look = ModelTurn.look(entity);
                    float body = interpolateRotation(entity.prevRenderYawOffset, entity.renderYawOffset, partialTicks);
                    entity.prevRotationYawHead = entity.rotationYawHead = body + look.yaw(partialTicks);
                    entity.prevRotationPitch = entity.rotationPitch = look.pitch(partialTicks);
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

    @Override
    protected void renderModel(T mob, float swing, float amount, float age, float yaw, float pitch, float scale) {
        MobRenderPass pass = renderOutlines ? MobRenderPass.NORMAL : MobRenderPass.current(mob);
        if (pass == MobRenderPass.LAYERS_ONLY) return;
        pass.beginModel();
        try {
            super.renderModel(mob, swing, amount, age, yaw, pitch, scale);
        } finally {
            pass.endModel();
        }
    }

    @Override
    protected void renderLayers(T mob, float swing, float amount, float partial, float age, float yaw, float pitch, float scale) {
        MobRenderPass pass = renderOutlines ? MobRenderPass.NORMAL : MobRenderPass.current(mob);
        if (pass == MobRenderPass.NORMAL) {
            super.renderLayers(mob, swing, amount, partial, age, yaw, pitch, scale);
            return;
        }
        for (LayerRenderer<T> layer : layerRenderers) {
            if (!pass.drawsLayer(layer)) continue;
            boolean bright = setBrightness(mob, partial, layer.shouldCombineTextures());
            try {
                pass.drawLayer(layer, mob, swing, amount, partial, age, yaw, pitch, scale);
            } finally {
                if (bright) unsetBrightness();
            }
        }
    }

    @Override
    public void renderName(T mob, double x, double y, double z) {
        if (!MobRenderPass.current(mob).secondary()) super.renderName(mob, x, y, z);
    }

    @Override
    protected void renderLeash(T mob, double x, double y, double z, float yaw, float partial) {
        if (!MobRenderPass.current(mob).secondary()) super.renderLeash(mob, x, y, z, yaw, partial);
    }

    @Override
    public void doRenderShadowAndFire(Entity mob, double x, double y, double z, float yaw, float partial) {
        if (!MobRenderPass.current(mob).secondary()) super.doRenderShadowAndFire(mob, x, y, z, yaw, partial);
    }
}
