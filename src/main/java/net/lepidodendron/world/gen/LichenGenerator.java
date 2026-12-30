package net.lepidodendron.world.gen;

import net.lepidodendron.block.BlockLichen;
import net.lepidodendron.util.Functions;
import net.lepidodendron.block.BlockLavaCobbleMolten;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

import java.util.Random;

public class LichenGenerator extends WorldGenerator
{
	public static final PropertyDirection FACING = BlockDirectional.FACING;
	private Block Lichen;
    private IBlockState state;

    public LichenGenerator(Block LichenIn)
    {
        this.setGeneratedBlock(LichenIn);
    }

    public void setGeneratedBlock(Block LichenIn)
    {
        this.Lichen = LichenIn;
        this.state = LichenIn.getDefaultState();
    }

    public boolean generate(World worldIn, Random rand, BlockPos position)
    {
        for (int i = 0; i < 24; ++i)
        {
            int j = position.getX() + rand.nextInt(4) - rand.nextInt(4);
            int k = position.getY() + rand.nextInt(4) - rand.nextInt(4);
            int l = position.getZ() + rand.nextInt(4) - rand.nextInt(4);

            if (k < 0 || k >= worldIn.getHeight()) continue;
            BlockPos pos = new BlockPos(j, k, l);
            if (k < Functions.getAdjustedSeaLevel(worldIn, pos) || !worldIn.isAirBlock(pos)
                    || !worldIn.canSeeSky(pos) || !this.Lichen.canPlaceBlockAt(worldIn, pos)) continue;

            // The random offset can cross a biome boundary even within a single chunk.
            if (BlockLichen.lichenAttempts(worldIn.getBiome(pos), worldIn.provider.getDimension()) == 0) continue;
            for (EnumFacing facing : FACING.getAllowedValues()) {
                if (worldIn.getBlockState(pos.offset(facing.getOpposite())).getBlock() == BlockLavaCobbleMolten.block) continue;
                if (BlockLichen.BlockCustom.canPlaceAt(worldIn, pos, facing)) {
                    Functions.setBlockStateAndCheckForDoublePlant(worldIn, pos, state.withProperty(FACING, facing), 3);
                    return true;
                }
            }
        }
        return true;
    }

    public boolean shouldGenerateInDimension(int id, int[] dims) {
		int[] var2 = dims;
		int var3 = dims.length;
		for (int var4 = 0; var4 < var3; ++var4) {
			int dim = var2[var4];
			if (dim == id) {
				return true;
			}
		}
		return false;
	}

}
