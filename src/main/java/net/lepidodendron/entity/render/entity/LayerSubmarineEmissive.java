package net.lepidodendron.entity.render.entity;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.boats.PrehistoricFloraSubmarine;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.ResourceLocation;

public class LayerSubmarineEmissive implements LayerRendererBoat<PrehistoricFloraSubmarine>
{
    private final RenderSubmarine SubmarineRenderer;
    private static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/boats/boat_submarine_glow.png");

    public LayerSubmarineEmissive(RenderSubmarine SubmarineRendererIn)
    {
        this.SubmarineRenderer = SubmarineRendererIn;
    }

    @Override
    public void doRenderLayer(PrehistoricFloraSubmarine submarineIn, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale)
    {
        if (!submarineIn.isInvisible())
        {
            this.SubmarineRenderer.bindTexture(TEXTURE);
            GlStateManager.pushMatrix();
            float lightX = OpenGlHelper.lastBrightnessX;
            float lightY = OpenGlHelper.lastBrightnessY;
            try {
                GlStateManager.enableBlend();
                GlStateManager.disableAlpha();
                GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
                if (submarineIn.isInvisible())
                {
                    GlStateManager.depthMask(false);
                }
                else
                {
                    GlStateManager.depthMask(true);
                }

                int i = 61680;
                int j = i % 65536;
                int k = i / 65536;
                OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, (float)j, (float)k);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                Minecraft.getMinecraft().entityRenderer.setupFogColor(true);
                this.SubmarineRenderer.modelBoat.setModelAttributes(this.SubmarineRenderer.modelBoat);
                this.SubmarineRenderer.modelBoat.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, submarineIn);
                this.SubmarineRenderer.modelBoat.renderLayer(submarineIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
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
