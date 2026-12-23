package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraPalaeacanthaspis;
import net.lepidodendron.entity.model.entity.ModelPalaeacanthaspis;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderPalaeacanthaspis extends RenderLivingBaseWithBook<EntityPrehistoricFloraPalaeacanthaspis> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/palaeacanthaspis.png");

    public static float getScaler() {
        return 0.19F;
    }
    public RenderPalaeacanthaspis(RenderManager mgr) {
        super(mgr, new ModelPalaeacanthaspis(), 0.0f);
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraPalaeacanthaspis entity) {
        return RenderPalaeacanthaspis.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraPalaeacanthaspis entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }
    @Override
    protected void preRenderCallback(EntityPrehistoricFloraPalaeacanthaspis entity, float f) {
        float scale = this.getScaler();
        if (scale < 0.1f) {
            scale = 0.1f;
        }
        scale *= entity.getAgeScale();
        GlStateManager.scale(scale, scale, scale);
        this.shadowSize = 0;
    }

}