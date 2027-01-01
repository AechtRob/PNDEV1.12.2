package net.lepidodendron.entity.render.entity;

import net.lepidodendron.entity.model.ModelBasePalaeopedia;
import net.lepidodendron.entity.render.BookRenderContext;
import net.lepidodendron.entity.render.RenderLivingBaseWithBook;
import net.minecraft.client.renderer.GlStateManager;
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
        boolean bright = false;
        try {
            GlStateManager.disableCull();
            GlStateManager.enableAlpha();
            bright = setDoRenderBrightness(entity, partialTicks);
            float scale = prepareScale(entity, partialTicks);
            bindTexture(getEntityTexture(entity));
            bookModel.renderStaticBook(scale, entity);

            bindTexture(bellTexture);
            GlStateManager.depthMask(false);
            bookModel.renderStaticBook(scale, entity);
        } finally {
            finishBookRender(bright);
        }
    }
}
