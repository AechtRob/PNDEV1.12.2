package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraAxelrodichthys;
import net.lepidodendron.entity.model.entity.ModelAxelrodichthys;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderAxelrodichthys extends RenderLivingBaseWithBook<EntityPrehistoricFloraAxelrodichthys> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/axelrodichthys.png");

    public static float getScaler() {
        return 0.406504F;
    }
    public RenderAxelrodichthys(RenderManager mgr) {
        super(mgr, new ModelAxelrodichthys(), 0.0f);
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraAxelrodichthys entity) {
        return RenderAxelrodichthys.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraAxelrodichthys entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }
    @Override
    protected void preRenderCallback(EntityPrehistoricFloraAxelrodichthys entity, float f) {
        float scale = entity.getAgeScale() * this.getScaler() ;
        if (scale < 0.1f) {
            scale = 0.1f;
        }
        GlStateManager.scale(scale, scale, scale);
        this.shadowSize = 0;
    }

}