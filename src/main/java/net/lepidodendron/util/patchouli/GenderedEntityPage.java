package net.lepidodendron.util.patchouli;

import net.minecraft.command.EntityNotFoundException;
import net.minecraft.entity.Entity;
import vazkii.patchouli.api.IComponentRenderContext;
import vazkii.patchouli.api.ICustomComponent;
import vazkii.patchouli.api.VariableHolder;
import vazkii.patchouli.client.book.page.PageEntity;
import vazkii.patchouli.common.util.EntityUtil;

public class GenderedEntityPage implements ICustomComponent {
    @VariableHolder public String entity;
    @VariableHolder public String name;
    @VariableHolder public String label;
    @VariableHolder public String scale;
    @VariableHolder public String offset;
    @VariableHolder public String shiftX;
    @VariableHolder public String shiftY;

    // Page coordinates keep centring independent of the model's in-world scale.
    private transient float centerX, centerY;

    private transient EntityUtil.EntityCreator creator;
    private transient Entity specimen;
    private transient float renderScale, renderOffset;

    @Override
    public void build(int x, int y, int page) {
        creator = EntityUtil.loadEntity(entity);
        centerX = 58F + Float.parseFloat(shiftX);
        centerY = 60F + Float.parseFloat(shiftY);
    }

    @Override
    public void onDisplayed(IComponentRenderContext context) {
        try {
            specimen = creator.create(context.getGui().mc.world);
            float size = Math.max(1F, Math.max(specimen.width, specimen.height));
            renderScale = 100F / size * 0.8F * Float.parseFloat(scale);
            renderOffset = size * 0.5F + Float.parseFloat(offset);
        } catch (EntityNotFoundException missing) {
            specimen = null;
        }
    }

    @Override
    public void render(IComponentRenderContext context, float partialTicks, int mouseX, int mouseY) {
        VariantPage.drawFrame(context, name, label, specimen == null);
        if (specimen != null) {
            PageEntity.renderEntity(specimen, context.getGui().mc.world, centerX,
                    centerY, 0F, renderScale, renderOffset);
        }
    }
}
