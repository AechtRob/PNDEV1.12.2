package net.lepidodendron.entity.render.tile;

import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

final class TileRenderState {
    private TileRenderState() {}

    // Tile renderers share GL state. Popping the model matrix does not restore alpha testing.
    static void enableCutout() {
        GlStateManager.enableAlpha();
        GlStateManager.alphaFunc(GL11.GL_GREATER, 0.1F);
    }
}
