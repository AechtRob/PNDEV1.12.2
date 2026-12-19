package net.lepidodendron.entity.model;

import net.lepidodendron.entity.model.llibraryextensions.AdvancedModelBaseExtended;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;

public abstract class ModelBasePalaeopedia extends AdvancedModelBaseExtended {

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

}
