package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraHarpactognathus;
import net.lepidodendron.entity.model.entity.ModelHarpactognathus;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderHarpactognathus extends RenderLivingBaseWithBook<EntityPrehistoricFloraHarpactognathus> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/harpactognathus.png");

    public static float getScaler() {
        return 0.33F;
    }

    public RenderHarpactognathus(RenderManager mgr) {
        super(mgr, new ModelHarpactognathus(), 0.15f);
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraHarpactognathus entity) {
        return RenderHarpactognathus.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraHarpactognathus entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
        float ageScale = entityLiving.getAgeScale();
        float getOffset = 0.0F;
        switch (entityLiving.getAttachmentFacing()) {
            case UP:
                if (entityLiving.getAttachmentPos() != null) {
                    GlStateManager.translate(0.0F, 0.022F * entityLiving.getAgeScale(), 0.0F);
                }
                break;
            case DOWN:
            default:
                break;
            case EAST: case WEST: case NORTH: case SOUTH:
                GlStateManager.translate(0.0, 0.05F * ageScale, -getOffset);
                GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
                break;
        }
    }

    @Override
    protected void preRenderCallback(EntityPrehistoricFloraHarpactognathus entity, float f) {
        float scale = entity.getAgeScale()*this.getScaler();
        GlStateManager.scale(scale, scale, scale);
        this.shadowSize = entity.width * scale * 0.35F;
    }

}





