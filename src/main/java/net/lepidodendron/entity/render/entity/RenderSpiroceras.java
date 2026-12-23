package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraSpiroceras;
import net.lepidodendron.entity.model.entity.ModelSpiroceras;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderSpiroceras extends RenderLivingBaseWithBook<EntityPrehistoricFloraSpiroceras> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/spiroceras.png");

    public static float getScaler() {
        return 0.7F * 0.2F;
    }
    public RenderSpiroceras(RenderManager mgr) {
        super(mgr, new ModelSpiroceras(), 0.0f);
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraSpiroceras entity) {
        return RenderSpiroceras.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraSpiroceras entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }
    @Override
    protected void preRenderCallback(EntityPrehistoricFloraSpiroceras entity, float f) {
        float scale = this.getScaler();
        if (scale < 0.1f) {
            scale = 0.1f;
        }
        scale *= entity.getAgeScale();
        GlStateManager.scale(scale, scale, scale);
        this.shadowSize = 0;
    }

}