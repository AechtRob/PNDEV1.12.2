package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraJellyfish1;
import net.lepidodendron.entity.model.entity.ModelJellyfish;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderJellyfish1 extends RenderLayeredJellyfish<EntityPrehistoricFloraJellyfish1> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/jellyfish_1.png");

    public RenderJellyfish1(RenderManager mgr) {
        super(mgr, new ModelJellyfish(), new ResourceLocation(LepidodendronMod.MODID, "textures/entities/jellyfish_1_bell.png"));
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraJellyfish1 entity) {
        return RenderJellyfish1.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraJellyfish1 entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }

}