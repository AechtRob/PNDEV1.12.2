package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraOtwayemys;
import net.lepidodendron.entity.model.entity.ModelOtwayemys;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderOtwayemys extends RenderLivingBaseWithBook<EntityPrehistoricFloraOtwayemys> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/otwayemys.png");

    public RenderOtwayemys(RenderManager mgr) {
        super(mgr, new ModelOtwayemys(), 0.0f);
    }

    public static float getScaler() {return 0.228F; }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraOtwayemys entity) {
        return RenderOtwayemys.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraOtwayemys entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }

    @Override
    protected void preRenderCallback(EntityPrehistoricFloraOtwayemys entity, float f) {
        float scale = entity.getAgeScale() * this.getScaler();
        GlStateManager.scale(scale, scale, scale);
        this.shadowSize = entity.width * scale * 0.3F;
    }

}

