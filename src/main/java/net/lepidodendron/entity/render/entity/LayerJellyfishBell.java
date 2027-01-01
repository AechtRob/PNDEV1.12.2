package net.lepidodendron.entity.render.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;

public final class LayerJellyfishBell<T extends EntityLiving> implements LayerRenderer<T> {
    private final RenderLiving<T> renderer;
    private final ResourceLocation texture;

    public LayerJellyfishBell(RenderLiving<T> renderer, ResourceLocation texture) {
        this.renderer = renderer;
        this.texture = texture;
    }

    @Override
    public void doRenderLayer(T mob, float swing, float amount, float partial, float age,
                              float yaw, float pitch, float scale) {
        if (mob.isInvisible()) return;
        renderer.bindTexture(texture);
        try {
            renderer.getMainModel().render(mob, swing, amount, age, yaw, pitch, scale);
        } finally {
            GlStateManager.color(1F, 1F, 1F, 1F);
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }
}
