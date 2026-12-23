package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraDolganosteus;
import net.lepidodendron.entity.model.entity.ModelDolganosteus;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderDolganosteus extends RenderLivingBaseWithBook<EntityPrehistoricFloraDolganosteus> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/dolganosteus.png");

    public static float getScaler() {
        return 0.2F;
    }
    public RenderDolganosteus(RenderManager mgr) {
        super(mgr, new ModelDolganosteus(), 0.0f);
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraDolganosteus entity) {
        return RenderDolganosteus.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraDolganosteus entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }
    @Override
    protected void preRenderCallback(EntityPrehistoricFloraDolganosteus entity, float f) {
        float scale = this.getScaler();
        if (scale < 0.1f) {
            scale = 0.1f;
        }
        scale *= entity.getAgeScale();
        GlStateManager.scale(scale, scale, scale);
        this.shadowSize = 0;
    }

}