package net.lepidodendron.util.patchouli;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.world.World;
import vazkii.patchouli.api.IComponentRenderContext;
import vazkii.patchouli.api.ICustomComponent;
import vazkii.patchouli.client.book.gui.GuiBook;

public class DragonPreview implements ICustomComponent {
    private transient EntityDragon dragon;

    @Override
    public void build(int x, int y, int page) {
    }

    @Override
    public void onDisplayed(IComponentRenderContext context) {
        dragon = new EntityDragon(context.getGui().mc.world);
    }

    @Override
    public void render(IComponentRenderContext context, float partialTicks, int mouseX, int mouseY) {
        GuiBook gui = (GuiBook) context.getGui();
        World world = gui.mc.world;
        if (dragon == null || dragon.world != world) {
            dragon = new EntityDragon(world);
        }

        GlStateManager.enableBlend();
        try {
            GlStateManager.color(1F, 1F, 1F, 1F);
            GuiBook.drawFromTexture(gui.book, 5, 7, 405, 149, 106, 106);
        } finally {
            GlStateManager.disableBlend();
        }
        gui.drawCenteredStringNoShadow(dragon.getName(), 58, 0, context.getHeaderColor());

        GlStateManager.pushMatrix();
        try {
            GlStateManager.translate(58F, 61F, 50F);
            GlStateManager.rotate(-9F, 0F, 0F, 1F);
            GlStateManager.rotate(-38F, 1F, 0F, 0F);
            GlStateManager.translate(0F, 0F, -50F);
            VariantPage.drawPreview(dragon, 0F, 0F, 0F, 140F, 8.2F, 1.8F, null);
        } finally {
            GlStateManager.popMatrix();
        }
    }
}
