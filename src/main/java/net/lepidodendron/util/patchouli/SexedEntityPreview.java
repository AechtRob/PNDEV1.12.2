package net.lepidodendron.util.patchouli;

import net.minecraft.command.EntityNotFoundException;
import net.minecraft.entity.Entity;
import vazkii.patchouli.api.IComponentRenderContext;
import vazkii.patchouli.api.ICustomComponent;
import vazkii.patchouli.api.VariableHolder;
import vazkii.patchouli.client.book.page.PageEntity;
import vazkii.patchouli.common.util.EntityUtil;

/** Standard non-rotating Patchouli entity page with a centred caption under the frame. */
public class SexedEntityPreview implements ICustomComponent {
    @VariableHolder public String entity;
    @VariableHolder public String name;
    @VariableHolder public String label;
    @VariableHolder public String scale;
    @VariableHolder public String offset;

    private transient EntityUtil.EntityCreator creator;
    private transient Entity specimen;
    private transient float renderScale, renderOffset;

    @Override
    public void build(int x, int y, int page) {
        creator = EntityUtil.loadEntity(entity);
    }

    @Override
    public void onDisplayed(IComponentRenderContext context) {
        try {
            specimen = creator.create(context.getGui().mc.world);
            // Match PageEntity's scale and vertical offset, including the entry's adjustments.
            float size = Math.max(1F, Math.max(specimen.width, specimen.height));
            renderScale = 100F / size * 0.8F * Float.parseFloat(scale);
            renderOffset = size * 0.5F + Float.parseFloat(offset);
        } catch (EntityNotFoundException missing) {
            specimen = null;
        }
    }

    @Override
    public void render(IComponentRenderContext context, float partialTicks, int mouseX, int mouseY) {
        VariantPreview.drawFrame(context, name, label, specimen == null);
        if (specimen != null) {
            PageEntity.renderEntity(specimen, context.getGui().mc.world, 58F,
                    60F, 0F, renderScale, renderOffset);
        }
    }
}
