package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraBarwickosteus;
import net.lepidodendron.entity.model.entity.ModelBarwickosteus;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderBarwickosteus extends RenderLivingBaseWithBook<EntityPrehistoricFloraBarwickosteus> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/barwickosteus.png");

    public static float getScaler() {
        return 0.15F;
    }
    public RenderBarwickosteus(RenderManager mgr) {
        super(mgr, new ModelBarwickosteus(), 0.0f);
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraBarwickosteus entity) {
        return RenderBarwickosteus.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraBarwickosteus entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }
    @Override
    protected void preRenderCallback(EntityPrehistoricFloraBarwickosteus entity, float f) {
        float scale = this.getScaler();
        if (scale < 0.1f) {
            scale = 0.1f;
        }
        scale *= entity.getAgeScale();
        GlStateManager.scale(scale, scale, scale);
        this.shadowSize = 0;
    }

}