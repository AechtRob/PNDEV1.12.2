package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraHypophylloceras;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.util.ResourceLocation;

public class LayerHypophyllocerasEmissive implements LayerRenderer<EntityPrehistoricFloraHypophylloceras>
{
    private final RenderHypophylloceras HypophyllocerasRenderer;
    private static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/hypophylloceras_glow.png");

    public LayerHypophyllocerasEmissive(RenderHypophylloceras HypophyllocerasRendererIn)
    {
        this.HypophyllocerasRenderer = HypophyllocerasRendererIn;
    }

    @Override
    public void doRenderLayer(EntityPrehistoricFloraHypophylloceras entitylivingbaseIn, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale)
    {
        if (!entitylivingbaseIn.isInvisible())
        {
            this.HypophyllocerasRenderer.bindTexture(TEXTURE);
            GlStateManager.pushMatrix();
            float lightX = OpenGlHelper.lastBrightnessX;
            float lightY = OpenGlHelper.lastBrightnessY;
            try {
                GlStateManager.enableBlend();
                GlStateManager.disableAlpha();
                GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
                if (entitylivingbaseIn.isInvisible())
                {
                    GlStateManager.depthMask(false);
                }
                else
                {
                    GlStateManager.depthMask(net.lepidodendron.entity.render.MobRenderPass.current(entitylivingbaseIn) == net.lepidodendron.entity.render.MobRenderPass.NORMAL);
                }

                int i = 61680;
                int j = i % 65536;
                int k = i / 65536;
                OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, (float)j, (float)k);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                Minecraft.getMinecraft().entityRenderer.setupFogColor(true);
                this.HypophyllocerasRenderer.getMainModel().setModelAttributes(this.HypophyllocerasRenderer.getMainModel());
                this.HypophyllocerasRenderer.getMainModel().setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entitylivingbaseIn);
                this.HypophyllocerasRenderer.getMainModel().render(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
            } finally {
                Minecraft.getMinecraft().entityRenderer.setupFogColor(false);
                OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, lightX, lightY);
                GlStateManager.depthMask(true);
                GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                GlStateManager.disableBlend();
                GlStateManager.enableAlpha();
                GlStateManager.color(1F, 1F, 1F, 1F);
                GlStateManager.popMatrix();
            }
        }
    }

    @Override
    public boolean shouldCombineTextures()
    {
        return false;
    }
}
