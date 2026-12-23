package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraNamurotypusNymph;
import net.lepidodendron.entity.model.entity.ModelMeganeuropsisNymph;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderNamurotypusNymph extends RenderLivingBaseWithBook<EntityPrehistoricFloraNamurotypusNymph> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/meganeuropsis_nymph.png");

    public RenderNamurotypusNymph(RenderManager mgr) {
        super(mgr, new ModelMeganeuropsisNymph(), 0.0f);
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraNamurotypusNymph entity) {
        return RenderNamurotypusNymph.TEXTURE;
    }

    @Override
    protected void preRenderCallback(EntityPrehistoricFloraNamurotypusNymph entity, float f) {
        float scale = 4F;
        scale *= entity.getAgeScale();
        GlStateManager.scale(scale, scale, scale);
        //this.shadowSize = entity.width * scale * 0.45F;
    }

}