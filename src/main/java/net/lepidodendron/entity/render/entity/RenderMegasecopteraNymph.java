package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraMegasecopteraNymph;
import net.lepidodendron.entity.model.entity.ModelMeganeuropsisNymph;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderMegasecopteraNymph extends RenderLivingBaseWithBook<EntityPrehistoricFloraMegasecopteraNymph> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/meganeuropsis_nymph.png");

    public RenderMegasecopteraNymph(RenderManager mgr) {
        super(mgr, new ModelMeganeuropsisNymph(), 0.0f);
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraMegasecopteraNymph entity) {
        return RenderMegasecopteraNymph.TEXTURE;
    }

    @Override
    protected void preRenderCallback(EntityPrehistoricFloraMegasecopteraNymph entity, float f) {
        float scale = 4F * entity.getMaxWidth() / 0.6F;
        scale *= entity.getAgeScale();
        GlStateManager.scale(scale, scale, scale);

    }

}