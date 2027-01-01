package net.lepidodendron.entity.model;

import net.lepidodendron.entity.model.llibraryextensions.AdvancedModelBaseExtended;

import net.lepidodendron.entity.base.EntityPrehistoricFloraTurningBase;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import java.util.function.Supplier;
import net.minecraft.util.math.AxisAlignedBB;

public abstract class ModelBasePalaeopedia extends AdvancedModelBaseExtended {

    // Keep the existing body-turn opt-in independent of head or neck animation.
    protected static void enableBodyTurn(Entity entity) {
        if (entity instanceof EntityPrehistoricFloraTurningBase) {
            ((EntityPrehistoricFloraTurningBase) entity).enableBodyTurn();
        }
    }

    // A surface breach can leave the entity origin in air. Only use the dry
    // pose when the entire body and the block layer beneath it are clear.
    protected static boolean isBeached(Entity entity) {
        if (entity == null || entity.world == null || entity.isInWater()) {
            return false;
        }
        AxisAlignedBB area = entity.getEntityBoundingBox().expand(0.0D, -1.0D, 0.0D);
        return !entity.world.isMaterialInBB(area, Material.WATER)
                && !entity.world.isMaterialInBB(area, Material.CORAL);
    }

    public abstract void renderStaticBook(float f);

    /** Standard book pages keep their existing poses unless a model needs the entity. */
    public void renderStaticBook(float f, Entity entity) {
        renderStaticBook(f);
    }

    /** One isolated model per preview. The renderer still chooses the model, texture and layers. */
    public static final class VariantPose {
        private static VariantPose active;
        private Entity specimen;
        private ModelBasePalaeopedia model;

        public void draw(Entity entity, Runnable render) {
            VariantPose previous = active;
            if (specimen != entity) {
                specimen = entity;
                model = null;
            }
            active = this;
            try {
                render.run();
            } finally {
                active = previous;
            }
        }
    }

    protected static boolean isVariantPose(Entity entity) {
        return VariantPose.active != null && VariantPose.active.specimen == entity;
    }

    protected final boolean renderVariantPose(Entity entity, float scale, Supplier<ModelBasePalaeopedia> factory) {
        VariantPose pose = VariantPose.active;
        if (pose == null || entity != pose.specimen) {
            return false;
        }
        if (pose.model == null || pose.model.getClass() != getClass()) {
            pose.model = factory.get();
        }
        pose.model.renderStaticBook(scale, entity);
        return true;
    }

}
