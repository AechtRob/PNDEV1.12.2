package net.lepidodendron.entity.render.entity;

import net.lepidodendron.entity.model.ModelBasePalaeopedia;
import net.lepidodendron.entity.render.BookRenderContext;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;

public abstract class RenderLayeredJellyfish<T extends EntityLiving> extends RenderLivingBaseWithBook<T> {
    private final ResourceLocation bellTexture;

    protected RenderLayeredJellyfish(RenderManager manager, ModelBasePalaeopedia model, ResourceLocation bellTexture) {
        super(manager, model, 0F);
        this.bellTexture = bellTexture;
        addLayer(new LayerJellyfishBell<>(this, bellTexture));
    }

    @Override
    public void doRender(T entity, double x, double y, double z, float yaw, float partialTicks) {
        if (bookModel == null || !BookRenderContext.isEntity()) {
            super.doRender(entity, x, y, z, yaw, partialTicks);
            return;
        }

        GlStateManager.pushMatrix();
        GlStateManager.disableCull();
        GlStateManager.enableAlpha();
        boolean bright = setDoRenderBrightness(entity, partialTicks);
        try {
            float scale = prepareScale(entity, partialTicks);
            bindTexture(getEntityTexture(entity));
            bookModel.renderStaticBook(scale, entity);

            bindTexture(bellTexture);
            GlStateManager.depthMask(false);
            bookModel.renderStaticBook(scale, entity);
        } finally {
            GlStateManager.depthMask(true);
            GlStateManager.color(1F, 1F, 1F, 1F);
            if (bright) unsetBrightness();
            GlStateManager.disableRescaleNormal();
            GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
            GlStateManager.enableTexture2D();
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
            GlStateManager.enableCull();
            GlStateManager.popMatrix();
        }
    }
}
