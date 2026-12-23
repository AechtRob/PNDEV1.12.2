package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraConnemarraspis;
import net.lepidodendron.entity.model.entity.ModelConnemarraspis;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderConnemarraspis extends RenderLivingBaseWithBook<EntityPrehistoricFloraConnemarraspis> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/connemarraspis.png");

    public static float getScaler() {
        return 0.26F;
    }
    public RenderConnemarraspis(RenderManager mgr) {
        super(mgr, new ModelConnemarraspis(), 0.0f);
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraConnemarraspis entity) {
        return RenderConnemarraspis.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraConnemarraspis entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }
    @Override
    protected void preRenderCallback(EntityPrehistoricFloraConnemarraspis entity, float f) {
        float scale = this.getScaler();
        if (scale < 0.1f) {
            scale = 0.1f;
        }
        scale *= entity.getAgeScale();
        GlStateManager.scale(scale, scale, scale);
        this.shadowSize = 0;
    }

}