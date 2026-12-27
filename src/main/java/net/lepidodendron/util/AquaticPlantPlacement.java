package net.lepidodendron.util;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/** Placement checks for emergent plants whose submerged sections replace water sources. */
public final class AquaticPlantPlacement {
    private AquaticPlantPlacement() {}

    public static boolean openWater(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        return state.getMaterial() == Material.WATER && state.getBlock() instanceof BlockLiquid
                && state.getValue(BlockLiquid.LEVEL) == 0;
    }

    public static boolean clearAir(World world, BlockPos base, int height) {
        if (base.getY() < 0 || base.getY() + height > world.getHeight()) return false;
        for (int i = 0; i < height; i++) {
            if (!world.isAirBlock(base.up(i))) return false;
        }
        return true;
    }

    // Return the offset of the first air block. Never count a water-material plant as open water.
    public static int surface(World world, BlockPos bottom, int limit, int height) {
        int depth = 0;
        while (depth < limit && openWater(world, bottom.up(depth))) depth++;
        return depth > 0 && clearAir(world, bottom.up(depth), height) ? depth : -1;
    }

    // The surface water directly below the leaf or flower is left intact.
    public static boolean canGrowLily(World world, BlockPos root, boolean flower) {
        int depth = surface(world, root.up(), 5, flower ? 2 : 1);
        return depth > 0 && (!flower || world.canSeeSky(root.up(depth + 1)));
    }

    public static boolean restoreWater(World world, BlockPos pos) {
        return world.setBlockState(pos, Blocks.WATER.getDefaultState(), world.isRemote ? 11 : 3);
    }
}
