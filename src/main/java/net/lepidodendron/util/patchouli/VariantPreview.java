package net.lepidodendron.util.patchouli;

import net.lepidodendron.entity.model.ModelBasePalaeopedia;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.command.EntityNotFoundException;
import net.minecraft.entity.Entity;
import vazkii.patchouli.api.IComponentRenderContext;
import vazkii.patchouli.api.ICustomComponent;
import vazkii.patchouli.api.VariableHolder;
import vazkii.patchouli.client.book.gui.GuiBook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import vazkii.patchouli.common.util.EntityUtil;

/** A tilted preview using the same registry ID and @variant as the diet and spawn pages. */
public class VariantPreview implements ICustomComponent {
    @VariableHolder public String mob;
    @VariableHolder public String heading;
    @VariableHolder public String scale;
    @VariableHolder public String yaw;
    @VariableHolder public String pitch;
    @VariableHolder public String shiftX;
    @VariableHolder public String shiftY;

    private transient String label;
    private transient EntityUtil.EntityCreator creator;
    private transient Entity specimen;
    private transient ModelBasePalaeopedia.VariantPose pose;
    private transient float zoom, turn, tilt, centerX, centerY;

    @Override
    public void build(int x, int y, int page) {
        int split = mob.indexOf('@');
        creator = split < 0 ? EntityUtil.loadEntity(mob) : EntityUtil.loadEntity(mob.substring(0, split) + "{PNType:\"" + mob.substring(split + 1) + "\"}");
        label = mob.endsWith("@male") ? "Male" : mob.endsWith("@female") ? "Female" : null;
        zoom = Float.parseFloat(scale);
        turn = Float.parseFloat(yaw);
        tilt = Float.parseFloat(pitch);
        centerX = x + 58 + Float.parseFloat(shiftX);
        centerY = y + 60 + Float.parseFloat(shiftY);
    }

    @Override
    public void onDisplayed(IComponentRenderContext context) {
        try {
            specimen = creator.create(context.getGui().mc.world);
        } catch (EntityNotFoundException missing) {
            specimen = null;
        }
    }

    static void drawFrame(IComponentRenderContext context, String heading, String label, boolean missing) {
        GuiBook gui = (GuiBook) context.getGui();
        GlStateManager.enableBlend();
        GlStateManager.color(1F, 1F, 1F, 1F);
        GuiBook.drawFromTexture(gui.book, 5, 7, 405, 149, 106, 106);
        gui.drawCenteredStringNoShadow(heading, 58, 0, context.getHeaderColor());
        if (label != null) {
            gui.drawCenteredStringNoShadow(label, 58, 117, context.getTextColor());
        }
        if (missing) {
            gui.drawCenteredStringNoShadow("?", 58, 60, context.getTextColor());
        }
    }

    @Override
    public void render(IComponentRenderContext context, float partialTicks, int mouseX, int mouseY) {
        drawFrame(context, heading, label, specimen == null);
        if (specimen != null) {
            drawSpecimen(specimen);
        }
    }

    // Keep renderer transforms and layer passes while the model supplies the static pose.
    void drawSpecimen(Entity specimen) {
        // Match PageEntity sizing, but tilt around its centre to reveal wings and dorsal markings.
        float size = Math.max(1F, Math.max(specimen.width, specimen.height));
        RenderManager manager = Minecraft.getMinecraft().getRenderManager();
        float oldView = manager.playerViewY;
        GlStateManager.pushMatrix();
        try {
            GlStateManager.translate(centerX, centerY, 50F);
            GlStateManager.rotate(tilt, 1F, 0F, 0F);
            float factor = 80F / size * zoom;
            GlStateManager.scale(-factor, factor, factor);
            GlStateManager.translate(0F, (size - 1F) * 0.5F, 0F);
            GlStateManager.rotate(180F, 0F, 0F, 1F);
            GlStateManager.rotate(turn, 0F, 1F, 0F);
            RenderHelper.enableStandardItemLighting();
            manager.playerViewY = 180F;
            if (pose == null) {
                pose = new ModelBasePalaeopedia.VariantPose();
            }
            pose.draw(specimen, () -> manager.renderEntity(specimen, 0, 0, 0, 0F, 1F, false));
        } finally {
            manager.playerViewY = oldView;
            GlStateManager.popMatrix();
            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableRescaleNormal();
            GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
            GlStateManager.disableTexture2D();
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        }
    }
}
