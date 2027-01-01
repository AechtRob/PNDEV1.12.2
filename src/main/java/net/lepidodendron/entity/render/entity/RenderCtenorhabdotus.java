package net.lepidodendron.entity.render.entity;

import net.lepidodendron.entity.render.BookRenderContext;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraCtenorhabdotus;
import net.lepidodendron.entity.model.entity.ModelCtenorhabdotus;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderCtenorhabdotus extends RenderLivingBaseWithBook<EntityPrehistoricFloraCtenorhabdotus> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/ctenorhabdotus.png");

    public static float getScaler() {return 0.33F;}

    public RenderCtenorhabdotus(RenderManager mgr) {
        super(mgr, new ModelCtenorhabdotus(), 0.0f);
        this.addLayer(new LayerCtenorhabdotusEmissive(this));
    }

    @Override
    public ResourceLocation getEntityTexture(EntityPrehistoricFloraCtenorhabdotus entity) {
        return RenderCtenorhabdotus.TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPrehistoricFloraCtenorhabdotus entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
        super.applyRotations(entityLiving, ageInTicks, rotationYaw, partialTicks);
    }

    @Override
    protected void preRenderCallback(EntityPrehistoricFloraCtenorhabdotus entity, float f) {
        float scale = getScaler();
        GlStateManager.scale(scale, scale, scale);
        //this.shadowSize = entity.width * scale * 0.50F;
    }

    @Override
    public void doRender(EntityPrehistoricFloraCtenorhabdotus entity, double x, double y, double z, float entityYaw, float partialTicks) {
        try {
            boolean bookPreview = BookRenderContext.isEntity();
            if (bookPreview) {
                GlStateManager.pushMatrix();
                boolean flag = false;
                try {
                    GlStateManager.disableCull();
                    GlStateManager.enableAlpha();
                    flag = this.setDoRenderBrightness(entity, partialTicks);
                    //Start of renders
                    float scale = this.prepareScale(entity, partialTicks);
                    //Main model
                    this.bindTexture(TEXTURE);
                    GlStateManager.enableBlend();
                    GlStateManager.tryBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ZERO);
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 0.9F);
                    this.bookModel.renderStaticBook(scale, entity);
                    GlStateManager.disableBlend();
                    //Layer1:
                    this.bindTexture(LayerCtenorhabdotusEmissive.TEXTURE);
                    GlStateManager.pushMatrix();
                    float lightX = OpenGlHelper.lastBrightnessX;
                    float lightY = OpenGlHelper.lastBrightnessY;
                    try {
                        GlStateManager.enableBlend();
                        GlStateManager.disableAlpha();
                        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
                        if (entity.isInvisible())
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
                        this.bookModel.setModelAttributes(this.bookModel);
                        this.bookModel.renderStaticBook(scale, entity);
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
                    //End of renders
                } finally {
                    finishBookRender(flag);
                }
            }
            else {
                super.doRender(entity, x, y, z, entityYaw, partialTicks);
            }
        }
        catch (Exception e)
        {
            //Do nothing
        }
    }

}