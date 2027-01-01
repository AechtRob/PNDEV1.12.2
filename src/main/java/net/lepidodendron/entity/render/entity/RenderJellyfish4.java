package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraJellyfish4;
import net.lepidodendron.entity.model.entity.ModelJellyfish;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderJellyfish4 extends RenderLayeredJellyfish<EntityPrehistoricFloraJellyfish4> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/jellyfish_4.png");

    public RenderJellyfish4(RenderManager mgr) {
        super(mgr, new ModelJellyfish(), new ResourceLocation(LepidodendronMod.MODID, "textures/entities/jellyfish_4_bell.png"));
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraJellyfish4 entity) {
        return RenderJellyfish4.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraJellyfish4 entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }

}