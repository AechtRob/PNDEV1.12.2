package net.lepidodendron.world.gen;

import net.lepidodendron.block.*;
import net.lepidodendron.util.Functions;
import net.lepidodendron.world.biome.ChunkGenSpawner;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.util.math.ChunkPos;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.TerrainGen;

import java.util.Random;

public class WorldGenFungiSimple extends WorldGenerator
{
    private static final WorldGenFungiSimple FOREST_FUNGI = new WorldGenFungiSimple();

    // Called after tree decoration so the mushroom's light check sees the canopy.
    public static void generateInForest(World world, Random rand, BlockPos origin, Biome forest) {
        if (forest.getRainfall() <= 0 || (!forest.canRain() && !forest.getEnableSnow())
                || BiomeDictionary.hasType(forest, BiomeDictionary.Type.DRY)
                || !TerrainGen.decorate(world, rand, new ChunkPos(origin), DecorateBiomeEvent.Decorate.EventType.GRASS)) {
            return;
        }
        for (int attempt = 0; attempt < 3; ++attempt) {
            BlockPos column = origin.add(rand.nextInt(16) + 8, 0, rand.nextInt(16) + 8);
            BlockPos floor = ChunkGenSpawner.getTopSolidBlock(column, world);
            FOREST_FUNGI.generatePatch(world, rand, floor.up(), forest);
        }
    }

    @Override
    public boolean generate(World worldIn, Random rand, BlockPos position) {
        return generatePatch(worldIn, rand, position, null);
    }

    private boolean generatePatch(World worldIn, Random rand, BlockPos position, Biome forest) {
        boolean flag = false;
        Block fungus = BlockFungus1.block;

        int ii = rand.nextInt(15);
        switch (ii) {
            case 0 : default:
                fungus = BlockFungus1.block;
                break;
            case 1 :
                fungus = BlockFungus2.block;
                break;
            case 2 :
                fungus = BlockFungus3.block;
                break;
            case 3 :
                fungus = BlockFungus4.block;
                break;
            case 4 :
                fungus = BlockFungus5.block;
                break;
            case 5 :
                fungus = BlockFungus6.block;
                break;
            case 6 :
                fungus = BlockFungus7.block;
                break;
            case 7 :
                fungus = BlockFungus8.block;
                break;
            case 8 :
                fungus = BlockFungus9.block;
                break;
            case 9 :
                fungus = BlockFungus10.block;
                break;
            case 10 :
                fungus = BlockFungus11.block;
                break;
            case 11 :
                fungus = BlockFungus12.block;
                break;
            case 12 :
                fungus = BlockFungus13.block;
                break;
            case 13 :
                fungus = Blocks.BROWN_MUSHROOM;
                break;
            case 14 :
                fungus = Blocks.RED_MUSHROOM;
                break;
        }

        IBlockState state = fungus.getDefaultState();
        for (int i = 0; i < 18; ++i)
        {
            BlockPos blockpos = position.add(rand.nextInt(3) - rand.nextInt(3), rand.nextInt(3) - rand.nextInt(3), rand.nextInt(3) - rand.nextInt(3));

            if (worldIn.isAirBlock(blockpos) && (forest == null || worldIn.getBiome(blockpos) == forest)
                    && (worldIn.getLight(blockpos) > 3 || worldIn.canSeeSky(blockpos))
                    && (!worldIn.provider.isNether() || blockpos.getY() < 254)
                    && fungus.canPlaceBlockAt(worldIn, blockpos)) {
                Functions.setBlockStateAndCheckForDoublePlant(worldIn, blockpos, state, 2);
                flag = true;
            }
        }

        return flag;
    }
}
