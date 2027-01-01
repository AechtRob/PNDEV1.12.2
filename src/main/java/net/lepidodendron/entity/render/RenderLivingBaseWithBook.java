package net.lepidodendron.entity.render;

import net.lepidodendron.entity.base.EntityPrehistoricFloraLandClimbingBase;
import net.lepidodendron.entity.model.ModelBasePalaeopedia;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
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
    protected void applyRotations(T entity, float age, float yaw, float partialTicks) {
        if (!(entity instanceof EntityPrehistoricFloraLandClimbingBase) || entity.isRiding()
                || BookRenderContext.isEntity()) {
            super.applyRotations(entity, age, yaw, partialTicks);
            return;
        }
        EntityPrehistoricFloraLandClimbingBase climber = (EntityPrehistoricFloraLandClimbingBase) entity;
        if (!climber.getIsClimbing() || !climber.getClimbFacing().getAxis().isHorizontal()) {
            super.applyRotations(entity, age, yaw, partialTicks);
            return;
        }
        // The wall fixes the local rotation axis, independent of network yaw corrections.
        super.applyRotations(entity, age, climber.getClimbFacing().getOpposite().getHorizontalAngle(), partialTicks);
        float pose = climber.getWallPose(partialTicks);
        if (pose <= 0F) return;
        float turn = ease(pose / EntityPrehistoricFloraLandClimbingBase.WALL_TURN_TICKS);
        float landing = ease((pose - EntityPrehistoricFloraLandClimbingBase.WALL_TURN_TICKS)
                / EntityPrehistoricFloraLandClimbingBase.WALL_LANDING_TICKS);
        float pivot = entity.height * 0.5F;
        GlStateManager.translate(0F, pivot + (entity.width * 0.5F - pivot) * landing, 0F);
        GlStateManager.rotate(-90F * landing, 1F, 0F, 0F);
        GlStateManager.rotate(180F * turn, 0F, 0F, 1F);
        GlStateManager.translate(0F, -pivot, 0F);
    }

    private static float ease(float value) {
        float t = Math.max(0F, Math.min(1F, value));
        return t * t * (3F - 2F * t);
    }

    protected final void finishBookRender(boolean bright) {
        if (bright) unsetBrightness();
        GlStateManager.depthMask(true);
        GlStateManager.disableBlend();
        GlStateManager.color(1F, 1F, 1F, 1F);
        GlStateManager.disableRescaleNormal();
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.enableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableCull();
        GlStateManager.popMatrix();
    }

    @Override
    public void doRender(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
        if (!renderOutlines && MobRenderPass.defer(this, entity, x, y, z, entityYaw, partialTicks)) return;
        try {
            boolean bookPreview = BookRenderContext.isEntity();
            if (this.bookModel != null && bookPreview) {
                GlStateManager.pushMatrix();
                boolean flag = false;
                try {
                    GlStateManager.disableCull();
                    GlStateManager.enableAlpha();
                    flag = this.setDoRenderBrightness(entity, partialTicks);
                    if (!this.bindEntityTexture(entity))
                    {
                        return;
                    }
                    this.bookModel.renderStaticBook(this.prepareScale(entity, partialTicks), entity);
                } finally {
                    finishBookRender(flag);
                }
            }
            else {
                // Vanilla subtracts the interpolated angles directly. Shift both head
                // samples by whole turns so the model gets the shortest relative yaw.
                float prevHead = entity.prevRotationYawHead;
                float head = entity.rotationYawHead;
                float body = interpolateRotation(entity.prevRenderYawOffset, entity.renderYawOffset, partialTicks);
                float relative = interpolateRotation(prevHead, head, partialTicks) - body;
                float shift = MathHelper.wrapDegrees(relative) - relative;
                if (shift == 0F || bookPreview) {
                    super.doRender(entity, x, y, z, entityYaw, partialTicks);
                    return;
                }
                try {
                    entity.prevRotationYawHead = prevHead + shift;
                    entity.rotationYawHead = head + shift;
                    super.doRender(entity, x, y, z, entityYaw, partialTicks);
                } finally {
                    entity.prevRotationYawHead = prevHead;
                    entity.rotationYawHead = head;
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
