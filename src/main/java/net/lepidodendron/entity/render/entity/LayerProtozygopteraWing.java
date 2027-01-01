package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraProtozygoptera;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.util.ResourceLocation;

public class LayerProtozygopteraWing implements LayerRenderer<EntityPrehistoricFloraProtozygoptera>
{
    private final RenderProtozygoptera ProtozygopteraRenderer;
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/protozygoptera_wing.png");

    public LayerProtozygopteraWing(RenderProtozygoptera ProtozygopteraRendererIn)
    {
        this.ProtozygopteraRenderer = ProtozygopteraRendererIn;
    }

    @Override
    public void doRenderLayer(EntityPrehistoricFloraProtozygoptera entitylivingbaseIn, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale)
    {
        if (!entitylivingbaseIn.isInvisible())
        {
            this.ProtozygopteraRenderer.bindTexture(TEXTURE);
            GlStateManager.pushMatrix();
            try {
                GlStateManager.color(1.0F, 1.0F, 1.0F, 0.9F);
                GlStateManager.enableNormalize();
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                this.ProtozygopteraRenderer.getMainModel().setModelAttributes(this.ProtozygopteraRenderer.getMainModel());
                this.ProtozygopteraRenderer.getMainModel().setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entitylivingbaseIn);
                this.ProtozygopteraRenderer.getMainModel().render(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
            } finally {
                GlStateManager.disableBlend();
                GlStateManager.disableNormalize();
                GlStateManager.color(1F, 1F, 1F, 1F);
                GlStateManager.popMatrix();
            }
        }
    }

    @Override
    public boolean shouldCombineTextures()
    {
        return true;
    }
}
