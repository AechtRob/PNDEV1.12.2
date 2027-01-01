package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraJellyfish_Precambrian;
import net.lepidodendron.entity.model.entity.ModelPalaeoJelly1;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderJellyfish_Precambrian extends RenderLayeredJellyfish<EntityPrehistoricFloraJellyfish_Precambrian> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/jellyfish_precambrian.png");

    public RenderJellyfish_Precambrian(RenderManager mgr) {
        super(mgr, new ModelPalaeoJelly1(), new ResourceLocation(LepidodendronMod.MODID, "textures/entities/jellyfish_precambrian_bell.png"));
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraJellyfish_Precambrian entity) {
        return RenderJellyfish_Precambrian.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraJellyfish_Precambrian entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }

}