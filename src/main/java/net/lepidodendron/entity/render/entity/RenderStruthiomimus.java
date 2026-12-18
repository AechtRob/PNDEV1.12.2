package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraStruthiomimus;
import net.lepidodendron.entity.model.entity.ModelStruthiomimus;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderStruthiomimus extends RenderLivingBaseWithBook<EntityPrehistoricFloraStruthiomimus> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/struthiomimus.png");


    public RenderStruthiomimus(RenderManager mgr) {
        super(mgr, new ModelStruthiomimus(), 0.3f);
    }

    public static float getScaler() {
        return 0.692974F;
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraStruthiomimus entity) {
        return RenderStruthiomimus.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraStruthiomimus entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }

    @Override
    protected void preRenderCallback(EntityPrehistoricFloraStruthiomimus entity, float f) {
        float scale = entity.getAgeScale() * this.getScaler();
        if (scale < 0.1f) {scale = 0.1f;}
        GlStateManager.scale(scale, scale, scale);
        this.shadowSize = entity.width * scale * 0.35F;
    }

}