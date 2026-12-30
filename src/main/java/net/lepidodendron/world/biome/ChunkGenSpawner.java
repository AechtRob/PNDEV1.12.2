package net.lepidodendron.world.biome;

import net.lepidodendron.ElementsLepidodendronMod;
import net.lepidodendron.LepidodendronConfig;
import net.lepidodendron.block.BlockNest;
import net.lepidodendron.entity.EntityPrehistoricFloraDiictodon;
import net.lepidodendron.entity.EntityPrehistoricFloraDragonfly;
import net.lepidodendron.entity.EntityPrehistoricFloraHaldanodon;
import net.lepidodendron.entity.base.*;
import net.lepidodendron.util.Functions;
import net.lepidodendron.util.MaterialLatex;
import net.lepidodendron.util.MaterialResin;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import javax.annotation.Nullable;
import java.util.*;

@ElementsLepidodendronMod.ModElement.Tag
public class ChunkGenSpawner extends ElementsLepidodendronMod.ModElement {
    public ChunkGenSpawner(ElementsLepidodendronMod instance) {
        super(instance, 42);
    }


    private static double burrowSpread(EntityPrehistoricFloraAgeableBase mob) {
        // Leave a small margin at the wall even after growth.
        return Math.max(0.05D, 0.49D - Math.max(mob.width, mob.getMaxWidth()) * 0.5D);
    }

    private static boolean fitsBurrowSpawn(World world, BlockPos pos, EntityPrehistoricFloraAgeableBase mob) {
        double radius = Math.max(mob.width, mob.getMaxWidth()) * 0.5D + burrowSpread(mob);
        double height = Math.max(mob.height, mob.getMaxHeight());
        double x = pos.getX() + 0.5D;
        double z = pos.getZ() + 0.5D;
        AxisAlignedBB bounds = new AxisAlignedBB(x - radius, pos.getY(), z - radius,
                x + radius, pos.getY() + height, z + radius);
        return world.getCollisionBoxes(null, bounds).isEmpty() && !world.containsAnyLiquid(bounds);
    }

    // Nearest first, in quarter-block steps. Keep the group's individual jitter at every offset.
    private static final List<BlockPos> SPAWN_OFFSETS = spawnOffsets();

    private static List<BlockPos> spawnOffsets() {
        List<BlockPos> offsets = new ArrayList<>();
        for (int x = -8; x <= 8; x++) {
            for (int z = -8; z <= 8; z++) {
                if (x * x + z * z <= 64) offsets.add(new BlockPos(x, 0, z));
            }
        }
        offsets.sort(Comparator.comparingInt(p -> p.getX() * p.getX() + p.getZ() * p.getZ()));
        return offsets;
    }

    private static boolean nearWater(World world, BlockPos pos) {
        for (BlockPos p : BlockPos.getAllInBoxMutable(pos.add(-3, -2, -3), pos.add(3, 0, 3))) {
            if (world.isBlockLoaded(p) && world.getBlockState(p).getMaterial() == Material.WATER) return true;
        }
        return false;
    }

    private static boolean validColumn(World world, BlockPos origin, BlockPos pos, int habitat) {
        if (origin.equals(pos)) return true; // Already checked by the habitat roll.
        if (world.getBiome(pos) != world.getBiome(origin)) return false;
        IBlockState state = world.getBlockState(pos);
        if (habitat == 5) {
            IBlockState below = world.getBlockState(pos.down());
            if (!(below.getBlock() instanceof BlockLeaves) || !below.isFullCube()) return false;
            for (int i = 0; i < 4; i++) {
                BlockPos p = pos.up(i);
                if (!world.isAirBlock(p) && world.getBlockState(p).getMaterial() != Material.PLANTS) return false;
            }
            return true;
        }
        if (habitat != 1 && habitat != 8) return state.getMaterial() == Material.WATER;
        return world.getBlockState(pos.down()).isSideSolid(world, pos.down(), EnumFacing.UP)
                && !state.causesSuffocation() && !state.getMaterial().isLiquid()
                && !(state.getBlock() instanceof IFluidBlock)
                && state.getMaterial() != MaterialResin.RESIN && state.getMaterial() != MaterialLatex.LATEX
                && (habitat != 8 || nearWater(world, pos));
    }

    private static boolean placeSpawn(Entity mob, BlockPos origin, int habitat, double x, double y, double z) {
        World world = mob.world;
        mob.setPosition(x, y, z);
        AxisAlignedBB box = mob.getEntityBoundingBox();
        if (mob instanceof EntityPrehistoricFloraAgeableBase) {
            // The first age update can enlarge the constructor's hitbox.
            EntityPrehistoricFloraAgeableBase animal = (EntityPrehistoricFloraAgeableBase) mob;
            float scale = animal.getAgeScale();
            double radius = scale * animal.getMaxWidth() * 0.5D;
            box = box.union(new AxisAlignedBB(x - radius, y, z - radius,
                    x + radius, y + scale * animal.getMaxHeight(), z + radius));
        }
        List<AxisAlignedBB> obstacles = null;
        candidates:
        for (BlockPos step : SPAWN_OFFSETS) {
            double dx = step.getX() * 0.25D;
            double dz = step.getZ() * 0.25D;
            AxisAlignedBB test = box.offset(dx, 0, dz);
            BlockPos min = new BlockPos(test.minX, test.minY, test.minZ);
            BlockPos max = new BlockPos(Math.nextDown(test.maxX), Math.nextDown(test.maxY), Math.nextDown(test.maxZ));
            if (!world.isAreaLoaded(min, max)) continue;
            if (step.equals(BlockPos.ORIGIN)) {
                if (!world.getCollisionBoxes(null, test).isEmpty()) continue;
            } else {
                // Query block shapes once for the entire search, ignoring other members of the group.
                if (obstacles == null) obstacles = world.getCollisionBoxes(null, box.grow(2, 0, 2));
                for (AxisAlignedBB obstacle : obstacles) {
                    if (test.intersects(obstacle)) continue candidates;
                }
            }
            if (!validColumn(world, origin, new BlockPos(x + dx, origin.getY(), z + dz), habitat)) continue;
            for (BlockPos p : BlockPos.getAllInBoxMutable(min, max)) {
                if (world.getBlockState(p).causesSuffocation()) continue candidates;
            }
            mob.setLocationAndAngles(x + dx, y, z + dz, mob.rotationYaw, mob.rotationPitch);
            return true;
        }
        return false;
    }

    public static void executeProcedure(World world, BlockPos pos, Random rand, @Nullable String[] mobList, boolean worldGen) {
        executeProcedure(world, pos, rand, mobList, worldGen, false);
    }

    public static void executeProcedure(World world, BlockPos pos, Random rand, @Nullable String[] mobList, boolean worldGen, boolean genLakes) {

        double spawnDensity = LepidodendronConfig.spawnerDensity;
        if (spawnDensity < 0.0) {
            spawnDensity = 0.0;
        }
        if (spawnDensity > 100.0) {
            spawnDensity = 100.0;
        }

        //Hardcode to try to encourage more spawns

        int spawnerCycle = 0;
        int spawnCounter = 0;
        int throttle = 0; //Used as an absolute maximum and for dealing with invalid entries on the list etc.
        int retriesLeft = 4;
        while (throttle <= 100 && spawnerCycle < (int)Math.ceil((5.0D * spawnDensity))) {
            boolean retryPlacement = false;
            BlockPos spawnPos = pos.add(16, 0, 16); //move to the centre of the 2x2 of chunks we are populating
            spawnPos = spawnPos.add(rand.nextInt(16) - 8, 0, rand.nextInt(16) - 8); //Pick a random coordinate around
            if (genLakes) {
                spawnPos = pos;
            }
            //Get mob list and pick a mob for this biome:
            boolean TriassicCanyons = false;
            boolean Creeks = false;
            boolean Stromatolites = false;
            boolean SeaForests = false;
            boolean Deserts = false;
            boolean LowerSpawnBiomes = false;
            boolean HigherSpawnBiomes = false;
            int yMin = 0;
            int yMax = 255;
            String[] MobString = new String[0];
            if (mobList == null) {
                //Biome biome = world.getBiome(pos.add(16, 0, 16)); //move to the centre of the 2x2 of chunks we are populating so the biome is more "likely" to be right
                Biome biome = world.getBiome(spawnPos);
                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cretaceous_early_ocean_shore_atlantic")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cretaceous_early_ocean_shore_atlantic_deep")) {
                    MobString = EntityLists.mobString(biome, getTopSolidBlock(spawnPos, world).getY() + 1);
                }
                else {
                    MobString = EntityLists.mobString(biome);
                }
                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_creek")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_riverbank")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_riverbank_forest")) {
                    TriassicCanyons = true;
                }

                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cretaceous_early_samerica_arid_spikes")) {
                    yMin = 94;
                }

                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cretaceous_early_samerica_sandy_desert_spikes")) {
                    yMin = 102;
                }

                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cretaceous_early_austro_antarctic_coastal_cliffs")) {
                    yMin = 102;
                }

                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cretaceous_early_ocean_crags")) {
                    yMin = 85;
                }

                String biomeId = biome.getRegistryName().toString();
                // Riparian Wetlands and Flooded Rifts use normal spawn weights, even during lake generation.
                Creeks = (genLakes || (biomeId.startsWith("lepidodendron:") && biomeId.contains("creek")))
                        && !biomeId.equals("lepidodendron:cretaceous_early_south_america_creek_wide")
                        && !biomeId.equals("lepidodendron:cretaceous_early_south_america_creek_wide_centre")
                        && !biomeId.equals("lepidodendron:cretaceous_early_south_america_creek_wide_rift");
                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ediacaran_stromatolite_pavement")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ediacaran_shallow_reef")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cretaceous_early_ocean_shore_tethys_coral")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cretaceous_early_ocean_shore_tethys_rudist")) {
                    Stromatolites = true;
                }
                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_river")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_river")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_river")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_coral")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cambrian_foreshore")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ordovician_bryozoan_reef")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ordovician_algal_reef")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:silurian_sea_garden")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:silurian_reef")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:silurian_coral")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:carboniferous_ocean_cliff")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean_cliff")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean_sponge_reef")
                ){
                    Creeks = true;
                }

                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_rafts")
                ){
                    SeaForests = true;
                }

                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ediacaran_shallow_reef")
                ){
                    SeaForests = true;
                }

                if (biome.getRegistryName().toString().startsWith("lepidodendron:")
                        && biome.getRegistryName().toString().indexOf("desert") > 0) {
                    Deserts = true;
                }

                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_gondwanan_plain")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_gondwanan_plain_flat")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_desert_pleuromeia_beds")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_boulders")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_fern_pasture")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_garrigue")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ginkgo_parkland")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_island_large_field")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_island_large_scrub")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_mire")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_mire_helper")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_mire_lakes")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_mudflats_estuary")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_mudflats_estuary_flat")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_mudflats_estuary_helper")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_mudflats")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_mudflats_helper")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_southern_taiga")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_southern_taiga_basalt")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_southern_taiga_hills")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_island_sandy_hills")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cretaceous_early_ocean")
                    ) {
                    LowerSpawnBiomes = true;
                }

                if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_island_sandy")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_island_sandy_forest")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_island_sandy_hills")
                        || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_island_sandy_white")
                ) {
                    HigherSpawnBiomes = true;
                }

            } else {
                MobString = mobList;
            }

            MobString = cleanMobString(MobString); //Only passes mobs which exist

            if (MobString != null) {
                if (!(MobString.length >= 1)) {
                    break;
                }
            } else {
                break;
            }

            //System.err.println("Running");

            String mobToSpawn;
            String nbtStr = "";
            int locationID = 1;
            boolean errFound;
            boolean posCheck;
            int strPos1;
            int strPos2;
            int strPos3;
            int strPos4;
            int strPos5;

            String[] var2 = MobString;
            //Shuffle the string so we pick a random mob later:
            List<String> list = Arrays.asList(var2);
            Collections.shuffle(list);
            list.toArray(var2);

            int var3 = var2.length;
            if (!(var3 >= 1)) { //No valid mobs here so move onto another blockPos to try
                break;
            }

            int var4 = rand.nextInt(var3); //Pick a mob from the list
            errFound = false;
            String checkEntity = var2[var4].trim();

            strPos1 = 0;
            strPos2 = 0;
            strPos3 = 0;
            strPos4 = 0;
            strPos5 = 0;
            nbtStr = "";

            strPos1 = checkEntity.indexOf(":");
            if (!(strPos1 > 0)) {
                errFound = true;
            }
            else {
                String modid = checkEntity.substring(0, strPos1);

                //Get the last two bits, first the rightmost colon:
                for (int i = checkEntity.length(); i > 0; i--) {
                    if (checkEntity.charAt(i - 1) == ':') {
                        strPos2 = i;
                        break;
                    }
                }

                if (strPos2 <= strPos1) {
                    //The position means that something is missing
                    errFound = true;
                } else {
                    String locationStr = checkEntity.substring(checkEntity.length() - 1, checkEntity.length());
                    if (!(locationStr.equals((String) "1") || locationStr.equals((String) "2") || locationStr.equals((String) "3") || locationStr.equals((String) "4") || locationStr.equals((String) "5") || locationStr.equals((String) "6") || locationStr.equals((String) "7") || locationStr.equals((String) "8"))) {
                        errFound = true;
                    } else {
                        locationID = (int) Integer.parseInt(locationStr);

                        //Get the next last bit:
                        strPos3 = 0;
                        String tmpStr = checkEntity.substring(0, checkEntity.length() - 2);
                        for (int i = tmpStr.length(); i > 0; i--) {
                            if (tmpStr.charAt(i - 1) == ':') {
                                strPos3 = i;
                                break;
                            }
                        }
                        if (strPos3 <= strPos1) {
                            //The position means that something is missing
                            errFound = true;
                        } else {
                            tmpStr = tmpStr.substring(strPos3, tmpStr.length());
                            if (!isNumeric(tmpStr)) {
                                errFound = true;
                            } else {
                                int weight = (int) Integer.parseInt(tmpStr);
                                if (weight < -100 || weight > 100) {
                                    errFound = true;
                                } else {

                                    //Get the next last bit:
                                    strPos5 = 0;
                                    tmpStr = checkEntity.substring(0, strPos3 - 1);
                                    for (int i = tmpStr.length(); i > 0; i--) {
                                        if (tmpStr.charAt(i - 1) == ':') {
                                            strPos5 = i;
                                            break;
                                        }
                                    }
                                    if (strPos5 <= strPos1) {
                                        //The position means that something is missing
                                        errFound = true;
                                    } else {
                                        tmpStr = tmpStr.substring(strPos5, tmpStr.length());
                                        if (!isNumeric(tmpStr)) {
                                            errFound = true;
                                        } else {
                                            int maxSpawn = (int) Integer.parseInt(tmpStr);
                                            if (maxSpawn < 0 || maxSpawn > 20) {
                                                errFound = true;
                                            }

                                            //Everything left is the mod plus nbt (which may be wrong of course!)
                                            else { //Get the mob:

                                                mobToSpawn = checkEntity.substring(0, strPos5 - 1);
                                                //Is there nbt?
                                                strPos4 = 0;
                                                strPos4 = mobToSpawn.indexOf("{");
                                                if (strPos4 > 0) {
                                                    //we have nbt:
                                                    nbtStr = mobToSpawn.substring(strPos4, mobToSpawn.length());
                                                    mobToSpawn = mobToSpawn.substring(0, strPos4);

//                                                    //Is the nbt string made of alternates?
//                                                    if (nbtStr.indexOf("@") > 0) {
//                                                        String[] arrSplit = nbtStr.split("@");
//                                                        nbtStr = arrSplit[rand.nextInt(arrSplit.length)];
//                                                    }
                                                }

                                                if (findEntity(mobToSpawn) != null) {
                                                    //Spawn routine (finally!)
                                                    int i2;
                                                    int i18 = 0;
                                                    posCheck = false;

                                                    //System.err.println(mobToSpawn + " in ID " + locationID);
                                                    EntityEntry ee = ForgeRegistries.ENTITIES.getValue(new ResourceLocation(mobToSpawn));
                                                    EntityLiving entity = (EntityLiving) ee.newInstance(world);
                                                    if (entity == null) {
                                                        System.err.println("Could not construct Entity to spawn: " + mobToSpawn);
                                                        continue;
                                                    }
                                                    int offsetter = 0;

                                                    switch (locationID) {

                                                        case 1: //Land (or land near water)
                                                        case 8:
                                                        default:
                                                            offsetter = 2; //Trying to help avoid spawning into cliffsides :/
                                                            //System.err.println("Case: 1");
                                                            //We'll check a block is the biome topblock and that there are at least 4 blocks of non-solid blocks above it:
                                                            BlockPos pos1 = getTopSolidBlock(spawnPos, world).up();
                                                            //pos1 = world.getTopSolidOrLiquidBlock(new BlockPos(pos.getX() + k7, 0, pos.getZ() + j11));
                                                            float heightEntity = entity.height;
                                                            if (entity instanceof EntityPrehistoricFloraAgeableBase) {
                                                                heightEntity = ((EntityPrehistoricFloraAgeableBase)entity).getMaxHeight();
                                                            }
                                                            heightEntity = (float)Math.ceil(heightEntity) - 1;
                                                            boolean flagHeight = false;
                                                            for (int heightTest = 0; heightTest <= heightEntity; heightTest++) {
                                                                flagHeight = world.getBlockState(pos1.up(heightTest)).causesSuffocation();
                                                                if (flagHeight) {
                                                                    break;
                                                                }
                                                            }
                                                            if (
                                                                    world.getBlockState(pos1.down()).getBlock().isSideSolid(world.getBlockState(pos1.down()), world, pos1.down(), EnumFacing.UP)
                                                                            //&& (world.getBlockState(pos1.down()).getMaterial() != Material.WOOD)
                                                                            && (!flagHeight)
                                                                            && (!(world.getBlockState(pos1).getBlock() instanceof BlockFluidBase))
                                                                            && (!(world.getBlockState(pos1).getBlock() instanceof IFluidBlock))
                                                                            && (!(world.getBlockState(pos1).getBlock() instanceof BlockLiquid))
                                                                            && world.getBlockState(pos1).getMaterial() != Material.WATER
                                                                            && world.getBlockState(pos1).getMaterial() != MaterialResin.RESIN
                                                                            && world.getBlockState(pos1).getMaterial() != MaterialLatex.LATEX
                                                            ) {
                                                                if (locationID == 1) {
                                                                    if (world.getBiome(pos1).getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_estuary")
                                                                        || world.getBiome(pos1).getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_creek_estuary")) {
                                                                        if (pos1.getY() >= Functions.getAdjustedSeaLevel(world, pos1) + 1) { //In this biome the requirement for land spawn is one block higher
                                                                            posCheck = true;
                                                                            //System.err.println("Spawnable " + checkEntity);
                                                                            spawnPos = pos1;
                                                                        }
                                                                    }
                                                                    else {
                                                                        posCheck = true;
                                                                        //System.err.println("Spawnable " + checkEntity);
                                                                        spawnPos = pos1;
                                                                    }
                                                                }
                                                                else if (locationID == 8) {
                                                                    if (nearWater(world, pos1)) {
                                                                        posCheck = true;
                                                                        //System.err.println("Spawnable " + checkEntity);
                                                                        spawnPos = pos1;
                                                                    }
                                                                }
                                                            }
                                                            break;

                                                        case 2: //Deep water
                                                            //System.err.println("Case: 2");
                                                            posCheck = false;

                                                            pos1 = getTopSolidBlock(spawnPos, world).up();
                                                            if (world.getBlockState(pos1).getMaterial() == Material.WATER) {
                                                                //System.err.println("y: " + i18);
                                                                //System.err.println("block: " + (worldIn.getBlockState(pos1).getBlock()));
                                                                //System.err.println("topblock: " + topBlock.getBlock());

                                                                //First check if we are in an ocean biome with distinct shallow and deep parts:
//                                                                Biome biome = world.getBiome(pos1);
//                                                                if (biome instanceof BiomeCambrian || biome instanceof BiomeOrdovician || biome instanceof BiomeSilurian || biome instanceof BiomeDevonian || biome instanceof BiomeCarboniferous || biome instanceof BiomePermian || biome instanceof BiomeTriassic || biome instanceof BiomeJurassic) {
//                                                                    boolean isGenericOcean = false;
//                                                                    if (biome instanceof BiomeCambrian) {
//                                                                        if (((BiomeCambrian) biome).getBiomeType() == EnumBiomeTypeCambrian.Ocean) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeOrdovician) {
//                                                                        if (((BiomeOrdovician) biome).getBiomeType() == EnumBiomeTypeOrdovician.Ocean
//                                                                            || ((BiomeOrdovician) biome).getBiomeType() == EnumBiomeTypeOrdovician.FrozenOcean) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeSilurian) {
//                                                                        if (((BiomeSilurian) biome).getBiomeType() == EnumBiomeTypeSilurian.Ocean) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeDevonian) {
//                                                                        if (((BiomeDevonian) biome).getBiomeType() == EnumBiomeTypeDevonian.Ocean
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_dead_reef"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_reef"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_reef_transition"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeCarboniferous) {
//                                                                        if (((BiomeCarboniferous) biome).getBiomeType() == EnumBiomeTypeCarboniferous.Ocean
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:carboniferous_ocean_cliff"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomePermian) {
//                                                                        if (((BiomePermian) biome).getBiomeType() == EnumBiomeTypePermian.Ocean
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean_cliff"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean_sponge_reef"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeTriassic) {
//                                                                        if (((BiomeTriassic) biome).getBiomeType() == EnumBiomeTypeTriassic.Ocean
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean_clam_beds"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean_reef"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeJurassic) {
//                                                                        if (((BiomeJurassic) biome).getBiomeType() == EnumBiomeTypeJurassic.Ocean
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_rafts"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_glass_sponge_reef"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_coral"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (isGenericOcean) { //Test if we are in a deep ocean biome:
//                                                                        if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cambrian_sea")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ordovician_sea")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ordovician_sea_ice")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:silurian_sea")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:silurian_sea_sandy")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_deep")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_deep_rocky")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:carboniferous_ocean")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean")) {
//                                                                            //if ((world.getBlockState(pos1).getMaterial() == Material.WATER)
//                                                                            //        && (pos1.getY() > world.getSeaLevel() - 40)) {
//                                                                                //EntityEntry ee = ForgeRegistries.ENTITIES.getValue(new ResourceLocation(mobToSpawn));
//                                                                                //EntityLiving entity = (EntityLiving) ee.newInstance(world);
//                                                                                float entityHeight = entity.height;
//                                                                                if (entity instanceof EntityPrehistoricFloraAgeableBase) {
//                                                                                    entityHeight = ((EntityPrehistoricFloraAgeableBase) entity).maxHeight;
//                                                                                }
//                                                                                if (entityHeight < 0.9 || (entity instanceof EntityPrehistoricFloraAmphibianBase)
//                                                                                        || (entity instanceof EntityPrehistoricFloraFishBase)
//                                                                                        || (entity instanceof EntityPrehistoricFloraSlitheringWaterBase)
//                                                                                        || (entity instanceof EntityPrehistoricFloraTrilobiteBottomBase)
//                                                                                        || (entity instanceof EntityPrehistoricFloraTrilobiteSwimBase)) {
//                                                                                    posCheck = true;
//                                                                                } else if (entityHeight < 1.9) {
//                                                                                    if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER) {
//                                                                                        posCheck = true;
//                                                                                    }
//                                                                                } else if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER && world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER) {
//                                                                                    posCheck = true;
//                                                                                }
//                                                                            //}
//                                                                        } else {
//                                                                            posCheck = false;
//                                                                        }
//                                                                    } else if ((world.getBlockState(pos1).getMaterial() == Material.WATER)
//                                                                            && (world.getBlockState(pos1.up()).getMaterial() == Material.WATER)
//                                                                            && (world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER)
//                                                                            && (world.getBlockState(pos1.up(3)).getMaterial() == Material.WATER)
//                                                                            && (world.getBlockState(pos1.up(4)).getMaterial() == Material.WATER)
//                                                                            && (world.getBlockState(pos1.up(5)).getMaterial() == Material.WATER)
//                                                                            && (world.getBlockState(pos1.up(6)).getMaterial() == Material.WATER)
//                                                                    ) {
//                                                                        posCheck = true;
//                                                                    }
//                                                                } else
                                                                if ((world.getBlockState(pos1).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.up()).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.up(3)).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.up(4)).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.up(5)).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.up(6)).getMaterial() == Material.WATER)
                                                                ) {
                                                                    posCheck = true;
                                                                }

                                                                //Set a position in the water column:
                                                                pos1 = pos1.add(0, rand.nextInt(6), 0);

                                                                int xx = -4;
                                                                while (xx <= 4 && posCheck) {
                                                                    int zz = -4;
                                                                    while (zz <= 4 && posCheck) {
                                                                        if (world.isBlockLoaded(pos1.add(xx, 0, zz))) {
                                                                            if (world.getBlockState(pos1.add(xx, 0, zz)).getMaterial() != Material.WATER) {
                                                                                posCheck = false;
                                                                            }
                                                                        }
                                                                        else {
                                                                            posCheck = false;
                                                                        }
                                                                        zz = zz + 1;
                                                                    }
                                                                    xx = xx + 1;
                                                                }
                                                                spawnPos = pos1;
                                                            }
                                                            break;

                                                        case 3: //Shallow water
                                                            //System.err.println("Case: 3");
                                                            posCheck = false;

                                                            pos1 = getTopSolidBlock(spawnPos, world).up();
                                                            if (world.getBlockState(pos1).getMaterial() == Material.WATER) {
                                                                //System.err.println("y: " + i18);
                                                                //System.err.println("block: " + (worldIn.getBlockState(pos1).getBlock()));
                                                                //System.err.println("topblock: " + topBlock.getBlock());
                                                                //First check if we are in an ocean biome with distinct shallow and deep parts:

//                                                                Biome biome = world.getBiome(pos1);
//                                                                if (biome instanceof BiomeCambrian || biome instanceof BiomeOrdovician || biome instanceof BiomeSilurian || biome instanceof BiomeDevonian || biome instanceof BiomeCarboniferous || biome instanceof BiomePermian || biome instanceof BiomeTriassic || biome instanceof BiomeJurassic) {
//                                                                    boolean isGenericOcean = false;
//                                                                    if (biome instanceof BiomeCambrian) {
//                                                                        if (((BiomeCambrian) biome).getBiomeType() == EnumBiomeTypeCambrian.Ocean) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeOrdovician) {
//                                                                        if (((BiomeOrdovician) biome).getBiomeType() == EnumBiomeTypeOrdovician.Ocean
//                                                                                || ((BiomeOrdovician) biome).getBiomeType() == EnumBiomeTypeOrdovician.FrozenOcean) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeSilurian) {
//                                                                        if (((BiomeSilurian) biome).getBiomeType() == EnumBiomeTypeSilurian.Ocean) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeDevonian) {
//                                                                        if (((BiomeDevonian) biome).getBiomeType() == EnumBiomeTypeDevonian.Ocean
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_dead_reef"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_reef"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_reef_transition"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeCarboniferous) {
//                                                                        if (((BiomeCarboniferous) biome).getBiomeType() == EnumBiomeTypeCarboniferous.Ocean
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:carboniferous_ocean_cliff"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomePermian) {
//                                                                        if (((BiomePermian) biome).getBiomeType() == EnumBiomeTypePermian.Ocean
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean_cliff"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean_sponge_reef"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeTriassic) {
//                                                                        if (((BiomeTriassic) biome).getBiomeType() == EnumBiomeTypeTriassic.Ocean
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean_clam_beds"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean_reef"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeJurassic) {
//                                                                        if (((BiomeJurassic) biome).getBiomeType() == EnumBiomeTypeJurassic.Ocean
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_rafts"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_glass_sponge_reef"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_coral"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (isGenericOcean) {
//                                                                        if ((!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cambrian_sea"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ordovician_sea"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ordovician_sea_ice"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:silurian_sea"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:silurian_sea_sandy"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_deep"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_deep_rocky"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:carboniferous_ocean"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean"))) {
//                                                                            //We are in the shallow ocean biomes:
//                                                                            float entityHeight = entity.height;
//                                                                            if (entity instanceof EntityPrehistoricFloraAgeableBase) {
//                                                                                entityHeight = ((EntityPrehistoricFloraAgeableBase) entity).maxHeight;
//                                                                            }
//                                                                            if (entityHeight < 0.9 || (entity instanceof EntityPrehistoricFloraAmphibianBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraFishBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraSlitheringWaterBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraTrilobiteBottomBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraTrilobiteSwimBase)) {
//                                                                                posCheck = true;
//                                                                            } else if (entityHeight < 1.9) {
//                                                                                if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER) {
//                                                                                    posCheck = true;
//                                                                                }
//                                                                            } else if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER && world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER) {
//                                                                                posCheck = true;
//                                                                            }
//                                                                            //This is OK to spawn here at the sea floor with enough headroom
//                                                                        } else {
//                                                                            posCheck = false; //This is deep ocean so we dont spawn here
//                                                                        }
//                                                                    } else { //Is there a column of water above us no more than 6 blocks deep?
//                                                                        if (world.isAirBlock(pos1.up(6))
//                                                                                || world.getBlockState(pos1.up(6)).getMaterial() == Material.ICE
//                                                                                || world.getBlockState(pos1.up(6)).getMaterial() == Material.PACKED_ICE
//                                                                                || world.getBlockState(pos1.up(6)).getMaterial() == Material.VINE
//                                                                                || world.getBlockState(pos1.up(6)).getMaterial() == Material.LEAVES
//                                                                                || world.getBlockState(pos1.up(6)).getMaterial() == Material.PLANTS
//                                                                                || world.getBlockState(pos1.up(6)).getMaterial() == Material.WEB) {
//                                                                            posCheck = true;
//                                                                        }
//
//                                                                        //Get a position in the water column:
//                                                                        if (posCheck) {
//                                                                            posCheck = false; //final checks
//                                                                            float entityHeight = entity.height;
//                                                                            if (entity instanceof EntityPrehistoricFloraAgeableBase) {
//                                                                                entityHeight = ((EntityPrehistoricFloraAgeableBase) entity).maxHeight;
//                                                                            }
//                                                                            if (entityHeight < 0.9 || (entity instanceof EntityPrehistoricFloraAmphibianBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraFishBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraSlitheringWaterBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraTrilobiteBottomBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraTrilobiteSwimBase)) {
//                                                                                posCheck = true; //These are fine in a single block deep
//                                                                            } else if (entityHeight < 1.9) {
//                                                                                if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER) {
//                                                                                    posCheck = true; //These are fine in a double block deep
//                                                                                }
//                                                                            } else if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER && world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER) {
//                                                                                posCheck = true; //Else require triple block deep
//                                                                            }
//                                                                        }
//                                                                    }
//                                                                } else { //Is there a column of water above us no more than 6 blocks deep?
                                                                    if (world.isAirBlock(pos1.up(6))
                                                                            || world.getBlockState(pos1.up(6)).getMaterial() == Material.ICE
                                                                            || world.getBlockState(pos1.up(6)).getMaterial() == Material.PACKED_ICE
                                                                            || world.getBlockState(pos1.up(6)).getMaterial() == Material.VINE
                                                                            || world.getBlockState(pos1.up(6)).getMaterial() == Material.LEAVES
                                                                            || world.getBlockState(pos1.up(6)).getMaterial() == Material.PLANTS
                                                                            || world.getBlockState(pos1.up(6)).getMaterial() == Material.WEB) {
                                                                        posCheck = true;
                                                                    }

                                                                    //Get a position in the water column:
                                                                    if (posCheck) {
                                                                        posCheck = false; //final checks
                                                                        float entityHeight = entity.height;
                                                                        if (entity instanceof EntityPrehistoricFloraAgeableBase) {
                                                                            entityHeight = ((EntityPrehistoricFloraAgeableBase) entity).maxHeight;
                                                                        }
                                                                        if (entityHeight < 0.9 || (entity instanceof EntityPrehistoricFloraAmphibianBase)
                                                                                || (entity instanceof EntityPrehistoricFloraFishBase)
                                                                                || (entity instanceof EntityPrehistoricFloraSlitheringWaterBase)
                                                                                || (entity instanceof EntityPrehistoricFloraTrilobiteBottomBase)
                                                                                || (entity instanceof EntityPrehistoricFloraTrilobiteSwimBase)) {
                                                                            posCheck = true; //These are fine in a single block deep
                                                                        } else if (entityHeight < 1.9) {
                                                                            if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER) {
                                                                                posCheck = true; //These are fine in a double block deep
                                                                            }
                                                                        } else if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER && world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER) {
                                                                            posCheck = true; //Else require triple block deep
                                                                        }
//                                                                    }
                                                                }

                                                                //Finally validate it's not just a tiny puddle:
                                                                if (!Stromatolites) {
                                                                    int xx = -1;
                                                                    while (xx <= 1 && posCheck) {
                                                                        int zz = -1;
                                                                        while (zz <= 1 && posCheck) {
                                                                            if (world.isBlockLoaded(pos1.add(xx, 0, zz))) {
                                                                                if (world.getBlockState(pos1.add(xx, 0, zz)).getMaterial() != Material.WATER) {
                                                                                    posCheck = false;
                                                                                }
                                                                            } else {
                                                                                posCheck = false;
                                                                            }
                                                                            zz = zz + 1;
                                                                        }
                                                                        xx = xx + 1;
                                                                    }
                                                                }
                                                            }
                                                            spawnPos = pos1;
                                                            break;

                                                        case 4: //In a 5x5 block of water anywhere under sea-level
                                                            //System.err.println("Case: 4");
                                                            posCheck = false;

                                                            i18 = 0;
                                                            while (i18 < 255 && !posCheck) {
                                                                i18 = i18 + 1;
                                                                pos1 = new BlockPos(spawnPos.getX(), i18, spawnPos.getZ());
                                                                //System.err.println("y: " + i18);
                                                                //System.err.println("block: " + (worldIn.getBlockState(pos1).getBlock()));
                                                                //System.err.println("topblock: " + topBlock.getBlock());
                                                                if ((world.getBlockState(pos1).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.up()).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.down()).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.down(2)).getMaterial() == Material.WATER)
                                                                        && (pos1.getY() < (Functions.getAdjustedSeaLevel(world, pos1) - 2))
                                                                ) {
                                                                    posCheck = true;
                                                                }
                                                                int xx = -2;
                                                                while (xx <= 2 && posCheck) {
                                                                    int zz = -2;
                                                                    while (zz <= 2 && posCheck) {
                                                                        if (world.isBlockLoaded(pos1.add(xx, 0, zz))) {
                                                                            if (world.getBlockState(pos1.add(xx, 0, zz)).getMaterial() != Material.WATER) {
                                                                                posCheck = false;
                                                                            }
                                                                        }
                                                                        else {
                                                                            posCheck = false;
                                                                        }
                                                                        zz = zz + 1;
                                                                    }
                                                                    xx = xx + 1;
                                                                }
                                                                spawnPos = pos1;
                                                            }
                                                            break;

                                                        case 5: //On leaves
                                                            //System.err.println("Case: 5");
                                                            //We'll check a block is the biome topblock and that there are at least 4 blocks of non-solid blocks above it:
                                                            posCheck = false;

                                                            pos1 = getTopSolidOrLiquidBlockIncludingLeaves(new BlockPos(spawnPos.getX(), 0, spawnPos.getZ()), world);
                                                            IBlockState spawnBlock = world.getBlockState(pos1.down());
                                                            if (
                                                                    (
                                                                            (spawnBlock.getBlock() instanceof BlockLeaves
                                                                                    && spawnBlock.getBlock().isFullCube(spawnBlock))
                                                                    )
                                                                            && ((world.isAirBlock(pos1)) || (world.getBlockState(pos1).getMaterial() == Material.PLANTS))
                                                                            && ((world.isAirBlock(pos1.up())) || (world.getBlockState(pos1.up()).getMaterial() == Material.PLANTS))
                                                                            && ((world.isAirBlock(pos1.up(2))) || (world.getBlockState(pos1.up(2)).getMaterial() == Material.PLANTS))
                                                                            && ((world.isAirBlock(pos1.up(3))) || (world.getBlockState(pos1.up(3)).getMaterial() == Material.PLANTS))
                                                            ) {
                                                                posCheck = true;
                                                                //System.err.println("Spawnable " + checkEntity);
                                                                spawnPos = pos1;
                                                            }
                                                            break;

                                                        case 6: //Deep water in the upper parts
                                                            //System.err.println("Case: 6");
                                                            posCheck = false;

                                                            i18 = 0;
                                                            while (i18 < 255 && !posCheck) {
                                                                i18 = i18 + 1;
                                                                pos1 = new BlockPos(spawnPos.getX(), i18, spawnPos.getZ());
                                                                //System.err.println("pos1: " + pos1);
                                                                //System.err.println("block: " + (world.getBlockState(pos1).getBlock()));

                                                                //First check if we are in an ocean biome with distinct shallow and deep parts:
//                                                                Biome biome = world.getBiome(pos1);
//                                                                if (biome instanceof BiomeCambrian || biome instanceof BiomeOrdovician || biome instanceof BiomeSilurian || biome instanceof BiomeDevonian || biome instanceof BiomeCarboniferous || biome instanceof BiomePermian || biome instanceof BiomeTriassic) {
//                                                                    boolean isGenericOcean = false;
//                                                                    if (biome instanceof BiomeCambrian) {
//                                                                        if (((BiomeCambrian) biome).getBiomeType() == EnumBiomeTypeCambrian.Ocean) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeOrdovician) {
//                                                                        if (((BiomeOrdovician) biome).getBiomeType() == EnumBiomeTypeOrdovician.Ocean
//                                                                                || ((BiomeOrdovician) biome).getBiomeType() == EnumBiomeTypeOrdovician.FrozenOcean) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeSilurian) {
//                                                                        if (((BiomeSilurian) biome).getBiomeType() == EnumBiomeTypeSilurian.Ocean) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeDevonian) {
//                                                                        if (((BiomeDevonian) biome).getBiomeType() == EnumBiomeTypeDevonian.Ocean
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_dead_reef"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_reef"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_reef_transition"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeCarboniferous) {
//                                                                        if (((BiomeCarboniferous) biome).getBiomeType() == EnumBiomeTypeCarboniferous.Ocean
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:carboniferous_ocean_cliff"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomePermian) {
//                                                                        if (((BiomePermian) biome).getBiomeType() == EnumBiomeTypePermian.Ocean
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean_cliff"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean_sponge_reef"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeTriassic) {
//                                                                        if (((BiomeTriassic) biome).getBiomeType() == EnumBiomeTypeTriassic.Ocean
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean_clam_beds"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean_reef"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (biome instanceof BiomeJurassic) {
//                                                                        if (((BiomeJurassic) biome).getBiomeType() == EnumBiomeTypeJurassic.Ocean
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_rafts"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_glass_sponge_reef"))
//                                                                                && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_coral"))) {
//                                                                            isGenericOcean = true;
//                                                                        }
//                                                                    }
//                                                                    if (isGenericOcean) { //Test if we are in a deep ocean biome:
//                                                                        if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cambrian_sea")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ordovician_sea")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ordovician_sea_ice")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:silurian_sea")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:silurian_sea_sandy")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_deep")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_deep_rocky")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:carboniferous_ocean")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean")
//                                                                                || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean")) {
//                                                                            if ((world.getBlockState(pos1).getMaterial() == Material.WATER)
//                                                                                    && (pos1.getY() > world.getSeaLevel() - 40)) {
//                                                                                //EntityEntry ee = ForgeRegistries.ENTITIES.getValue(new ResourceLocation(mobToSpawn));
//                                                                                //EntityLiving entity = (EntityLiving) ee.newInstance(world);
//                                                                                float entityHeight = entity.height;
//                                                                                if (entity instanceof EntityPrehistoricFloraAgeableBase) {
//                                                                                    entityHeight = ((EntityPrehistoricFloraAgeableBase) entity).maxHeight;
//                                                                                }
//                                                                                if (entityHeight < 0.9 || (entity instanceof EntityPrehistoricFloraAmphibianBase)
//                                                                                        || (entity instanceof EntityPrehistoricFloraFishBase)
//                                                                                        || (entity instanceof EntityPrehistoricFloraSlitheringWaterBase)
//                                                                                        || (entity instanceof EntityPrehistoricFloraTrilobiteBottomBase)
//                                                                                        || (entity instanceof EntityPrehistoricFloraTrilobiteSwimBase)) {
//                                                                                    posCheck = true;
//                                                                                } else if (entityHeight < 1.9) {
//                                                                                    if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER) {
//                                                                                        posCheck = true;
//                                                                                    }
//                                                                                } else if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER && world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER) {
//                                                                                    posCheck = true;
//                                                                                }
//                                                                            }
//                                                                        } else {
//                                                                            posCheck = false;
//                                                                        }
//                                                                    } else if ((world.getBlockState(pos1).getMaterial() == Material.WATER)
//                                                                            && (world.isAirBlock(pos1.up(3)) || world.getBlockState(pos1.up(3)).getMaterial() == Material.ICE)
//                                                                            && (world.getBlockState(pos1.up()).getMaterial() == Material.WATER)
//                                                                            && (world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER)
//                                                                            && (world.getBlockState(pos1.down()).getMaterial() == Material.WATER)
//                                                                            && (world.getBlockState(pos1.down(2)).getMaterial() == Material.WATER)
//                                                                    ) {
//                                                                        posCheck = true;
//                                                                    }
//                                                                } else
                                                                if ((world.getBlockState(pos1).getMaterial() == Material.WATER)
                                                                        && (world.isAirBlock(pos1.up(3)) || world.getBlockState(pos1.up(3)).getMaterial() == Material.ICE)
                                                                        && (world.getBlockState(pos1.up()).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.down()).getMaterial() == Material.WATER)
                                                                        && (world.getBlockState(pos1.down(2)).getMaterial() == Material.WATER)
                                                                ) {
                                                                    posCheck = true;
                                                                }

                                                                if (pos1.getY() < Functions.getAdjustedSeaLevel(world, pos1) - 8) {
                                                                    posCheck = false; //If this is well below sea level then deny it, simples
                                                                }

                                                                int xx = -4;
                                                                while (xx <= 4 && posCheck) {
                                                                    int zz = -4;
                                                                    while (zz <= 4 && posCheck) {
                                                                        if (world.isBlockLoaded(pos1.add(xx, 0, zz))) {
                                                                            if (world.getBlockState(pos1.add(xx, 0, zz)).getMaterial() != Material.WATER) {
                                                                                posCheck = false;
                                                                            }
                                                                        }
                                                                        else {
                                                                            posCheck = false;
                                                                        }
                                                                        zz = zz + 1;
                                                                    }
                                                                    xx = xx + 1;
                                                                }

                                                                //System.err.println("posCheck: " + posCheck);
                                                                spawnPos = pos1;
                                                            }
                                                            break;


                                                        case 7: //Deep water in the lower parts
                                                            posCheck = false;
                                                            pos1 = (getTopSolidBlock(spawnPos, world)).up();
                                                            //System.err.println("y: " + i18);
                                                            //System.err.println("block: " + (worldIn.getBlockState(pos1).getBlock()));
                                                            //System.err.println("topblock: " + topBlock.getBlock());

                                                            //First check if we are in an ocean biome with distinct shallow and deep parts:
//                                                            Biome biome = world.getBiome(pos1);
//                                                            if (biome instanceof BiomeCambrian || biome instanceof BiomeOrdovician || biome instanceof BiomeSilurian || biome instanceof BiomeDevonian || biome instanceof BiomeCarboniferous || biome instanceof BiomePermian || biome instanceof BiomeTriassic) {
//                                                                boolean isGenericOcean = false;
//                                                                if (biome instanceof BiomeCambrian) {
//                                                                    if (((BiomeCambrian) biome).getBiomeType() == EnumBiomeTypeCambrian.Ocean) {
//                                                                        isGenericOcean = true;
//                                                                    }
//                                                                }
//                                                                if (biome instanceof BiomeOrdovician) {
//                                                                    if (((BiomeOrdovician) biome).getBiomeType() == EnumBiomeTypeOrdovician.Ocean
//                                                                            || ((BiomeOrdovician) biome).getBiomeType() == EnumBiomeTypeOrdovician.FrozenOcean) {
//                                                                        isGenericOcean = true;
//                                                                    }
//                                                                }
//                                                                if (biome instanceof BiomeSilurian) {
//                                                                    if (((BiomeSilurian) biome).getBiomeType() == EnumBiomeTypeSilurian.Ocean) {
//                                                                        isGenericOcean = true;
//                                                                    }
//                                                                }
//                                                                if (biome instanceof BiomeDevonian) {
//                                                                    if (((BiomeDevonian) biome).getBiomeType() == EnumBiomeTypeDevonian.Ocean
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_dead_reef"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_reef"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_reef_transition"))) {
//                                                                        isGenericOcean = true;
//                                                                    }
//                                                                }
//                                                                if (biome instanceof BiomeCarboniferous) {
//                                                                    if (((BiomeCarboniferous) biome).getBiomeType() == EnumBiomeTypeCarboniferous.Ocean
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:carboniferous_ocean_cliff"))) {
//                                                                        isGenericOcean = true;
//                                                                    }
//                                                                }
//                                                                if (biome instanceof BiomePermian) {
//                                                                    if (((BiomePermian) biome).getBiomeType() == EnumBiomeTypePermian.Ocean
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean_cliff"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean_sponge_reef"))) {
//                                                                        isGenericOcean = true;
//                                                                    }
//                                                                }
//                                                                if (biome instanceof BiomeTriassic) {
//                                                                    if (((BiomeTriassic) biome).getBiomeType() == EnumBiomeTypeTriassic.Ocean
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean_clam_beds"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean_reef"))) {
//                                                                        isGenericOcean = true;
//                                                                    }
//                                                                }
//                                                                if (biome instanceof BiomeJurassic) {
//                                                                    if (((BiomeJurassic) biome).getBiomeType() == EnumBiomeTypeJurassic.Ocean
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_rafts"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_glass_sponge_reef"))
//                                                                            && (!biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean_coral"))) {
//                                                                        isGenericOcean = true;
//                                                                    }
//                                                                }
//                                                                if (isGenericOcean) { //Test if we are in a deep ocean biome:
//                                                                    if (biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:cambrian_sea")
//                                                                            || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ordovician_sea")
//                                                                            || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:ordovician_sea_ice")
//                                                                            || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:silurian_sea")
//                                                                            || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:silurian_sea_sandy")
//                                                                            || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_deep")
//                                                                            || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:devonian_ocean_deep_rocky")
//                                                                            || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:carboniferous_ocean")
//                                                                            || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:permian_ocean")
//                                                                            || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:triassic_ocean")
//                                                                            || biome.getRegistryName().toString().equalsIgnoreCase("lepidodendron:jurassic_ocean")) {
//                                                                        if ((world.getBlockState(pos1).getMaterial() == Material.WATER))
//                                                                        //&& (pos1.getY() > world.getSeaLevel() - 40))
//                                                                        {
//                                                                            //EntityEntry ee = ForgeRegistries.ENTITIES.getValue(new ResourceLocation(mobToSpawn));
//                                                                            //EntityLiving entity = (EntityLiving) ee.newInstance(world);
//                                                                            float entityHeight = entity.height;
//                                                                            if (entity instanceof EntityPrehistoricFloraAgeableBase) {
//                                                                                entityHeight = ((EntityPrehistoricFloraAgeableBase) entity).maxHeight;
//                                                                            }
//                                                                            if (entityHeight < 0.9 || (entity instanceof EntityPrehistoricFloraAmphibianBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraFishBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraSlitheringWaterBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraTrilobiteBottomBase)
//                                                                                    || (entity instanceof EntityPrehistoricFloraTrilobiteSwimBase)) {
//                                                                                posCheck = true;
//                                                                            } else if (entityHeight < 1.9) {
//                                                                                if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER) {
//                                                                                    posCheck = true;
//                                                                                }
//                                                                            } else if (world.getBlockState(pos1.up()).getMaterial() == Material.WATER && world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER) {
//                                                                                posCheck = true;
//                                                                            }
//                                                                        }
//                                                                    } else {
//                                                                        posCheck = false; //By definition we are not in the deep oceans
//                                                                    }
//                                                                } else if ((world.getBlockState(pos1).getMaterial() == Material.WATER)
//                                                                        && (world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER)
//                                                                        && (world.getBlockState(pos1.up(3)).getMaterial() == Material.WATER)
//                                                                        && (world.getBlockState(pos1.up(4)).getMaterial() == Material.WATER)
//                                                                        && (world.getBlockState(pos1.up(5)).getMaterial() == Material.WATER)
//                                                                        && (world.getBlockState(pos1.up(6)).getMaterial() == Material.WATER)
//                                                                        && (world.getBlockState(pos1.up(7)).getMaterial() == Material.WATER)
//                                                                        && (world.getBlockState(pos1.up(8)).getMaterial() == Material.WATER)
//                                                                ) {
//                                                                    posCheck = true;
//                                                                }
//                                                            } else
                                                                if ((world.getBlockState(pos1).getMaterial() == Material.WATER)
                                                                    && (world.getBlockState(pos1.up(2)).getMaterial() == Material.WATER)
                                                                    && (world.getBlockState(pos1.up(3)).getMaterial() == Material.WATER)
                                                                    && (world.getBlockState(pos1.up(4)).getMaterial() == Material.WATER)
                                                                    && (world.getBlockState(pos1.up(5)).getMaterial() == Material.WATER)
                                                                    && (world.getBlockState(pos1.up(6)).getMaterial() == Material.WATER)
                                                                    && (world.getBlockState(pos1.up(7)).getMaterial() == Material.WATER)
                                                                    && (world.getBlockState(pos1.up(8)).getMaterial() == Material.WATER)
                                                            ) {
                                                                posCheck = true;
                                                            }

                                                            int xx = -4;
                                                            while (xx <= 4 && posCheck) {
                                                                int zz = -4;
                                                                while (zz <= 4 && posCheck) {
                                                                    if (world.isBlockLoaded(pos1.add(xx, 0, zz))) {
                                                                        if (world.getBlockState(pos1.add(xx, 0, zz)).getMaterial() != Material.WATER) {
                                                                            posCheck = false;
                                                                        }
                                                                    }
                                                                    else {
                                                                        posCheck = false;
                                                                    }
                                                                    zz = zz + 1;
                                                                }
                                                                xx = xx + 1;
                                                            }
                                                            spawnPos = pos1;

                                                            break;
                                                    }

                                                    //System.err.println("LocationID: " + locationID);
                                                    //System.err.println("Poscheck: " + posCheck);
                                                    //System.err.println("errFound: " + errFound);
                                                    if (posCheck && !errFound) {
                                                        //System.err.println("Spawning " + mobToSpawn + " with locationID " + locationID + " at: " + pos.add(k7, i18, j11).getX() + " " + pos.add(k7, i18, j11).getY() + " " + pos.add(k7, i18, j11).getZ());
                                                        //System.err.println("maxSpawn: " + maxSpawn);

                                                        boolean rare = (weight < 0);
                                                        weight = Math.abs(weight);

                                                        //System.err.println("weight: " + weight);
                                                        //System.err.println("rare: " + rare);

                                                        double weighter = 500D;
                                                        if (locationID == 2) { //Sea
                                                            weighter = 800D;
                                                        }
                                                        if (locationID == 1 || locationID == 6 || locationID == 7 || locationID == 8) { //Land and thin sea layers more common
                                                            weighter = 125D;
                                                        }
                                                        if (locationID == 5) { //Leaves more common
                                                            weighter = 200D;
                                                        }
                                                        //trySpawn += 1;

                                                        //Deal with rare spawns:
                                                        if (rare) {
                                                            weighter = weighter * 2;
                                                            if (rand.nextInt(2) == 0) {
                                                                break;
                                                            }
                                                        }

                                                        //Deal with bumping up creek spawns:
                                                        if (Creeks && locationID != 1) {
                                                            weighter = weighter * 0.225;
                                                        }

                                                        if (Stromatolites && (locationID == 3 || locationID == 7)) {
                                                            weighter = 0;
                                                        }

                                                        //Deal with bumping up sea forests spawns:
                                                        if (SeaForests) {
                                                            weighter = weighter * 0.333;
                                                        }

                                                        //Deal with reducing desert spawns on land:
                                                        else if (Deserts && locationID == 1) {
                                                            weighter = weighter * 1.35;
                                                        }

                                                        //Deal with reducing overspawning biomes spawns on land:
                                                        else if (LowerSpawnBiomes && locationID == 1) {
                                                            weighter = weighter * 1.25;
                                                        }

                                                        //Deal with reducing underspawning biomes spawns on land:
                                                        else if (HigherSpawnBiomes && (locationID == 1 || locationID == 5)) {
                                                            weighter = weighter * 0.75;
                                                        }

                                                        if ((Math.random() * weighter) <= (double) weight) {
                                                            //System.err.println("Trying......");
//                                                            if (entity instanceof EntityPrehistoricFloraKalbarria) {
//                                                                int ll = 0;
//                                                            }
                                                            int spawnQty = 0;
                                                            if (maxSpawn >= 1) {
                                                                spawnQty = rand.nextInt(maxSpawn) + 1;
                                                            }
                                                            if (entity instanceof EntityPrehistoricFloraAgeableBase) {
                                                                if (((EntityPrehistoricFloraAgeableBase)entity).canShoal() && ((EntityPrehistoricFloraAgeableBase)entity).getShoalSize() != 0) {
                                                                    int halfShoal = (int)Math.round((double)(((EntityPrehistoricFloraAgeableBase)entity).getShoalSize())/2D);
                                                                    int remainingShoal = ((EntityPrehistoricFloraAgeableBase)entity).getShoalSize() - halfShoal;
                                                                    spawnQty = Math.min(Math.max(1, halfShoal + rand.nextInt(remainingShoal + 1)), 15);
                                                                }
                                                                if ((!((EntityPrehistoricFloraAgeableBase)entity).canShoal()) && spawnQty == 0) {
                                                                    spawnQty = rand.nextInt(5);
                                                                }
                                                            }
                                                            if (entity instanceof EntityPrehistoricFloraFishBase) {
                                                                if (((EntityPrehistoricFloraFishBase)entity).canShoal() && ((EntityPrehistoricFloraFishBase)entity).getShoalSize() != 0) {
                                                                    int halfShoal = (int)Math.round((double)(((EntityPrehistoricFloraFishBase)entity).getShoalSize())/2D);
                                                                    int remainingShoal = ((EntityPrehistoricFloraFishBase)entity).getShoalSize() - halfShoal;
                                                                    spawnQty = Math.min(Math.max(1, halfShoal + rand.nextInt(remainingShoal + 1)), 15);
                                                                }
                                                                if ((!((EntityPrehistoricFloraFishBase)entity).canShoal()) && spawnQty == 0) {
                                                                    spawnQty = rand.nextInt(5);
                                                                }
                                                            }
                                                            if (entity instanceof EntityPrehistoricFloraTrilobiteBottomBase) {
                                                                if (((EntityPrehistoricFloraTrilobiteBottomBase)entity).canShoal() && ((EntityPrehistoricFloraTrilobiteBottomBase)entity).getShoalSize() != 0) {
                                                                    int halfShoal = (int)Math.round((double)(((EntityPrehistoricFloraTrilobiteBottomBase)entity).getShoalSize())/2D);
                                                                    int remainingShoal = ((EntityPrehistoricFloraTrilobiteBottomBase)entity).getShoalSize() - halfShoal;
                                                                    spawnQty = Math.min(Math.max(1, halfShoal + rand.nextInt(remainingShoal + 1)), 15);
                                                                }
                                                                if ((!((EntityPrehistoricFloraTrilobiteBottomBase)entity).canShoal()) && spawnQty == 0) {
                                                                    spawnQty = rand.nextInt(5);
                                                                }
                                                            }
                                                            //System.err.println("spawnQty: " + spawnQty);
                                                            BlockPos burrowNest = null;
                                                            boolean preferNest = false;
                                                            //Check if an associated block or structure is required:
                                                            //EntityEntry ee = ForgeRegistries.ENTITIES.getValue(new ResourceLocation(mobToSpawn));
                                                            //EntityLiving entity = (EntityLiving) ee.newInstance(world);
                                                            if (entity instanceof EntityPrehistoricFloraDiictodon) {
                                                                EntityPrehistoricFloraLandBase EntityLandBase = (EntityPrehistoricFloraLandBase) entity;
                                                                if (EntityLandBase.hasNest() && (EntityLandBase.homesToNest() && worldGen) && spawnPos.getY() >= Functions.getAdjustedSeaLevel(world, spawnPos)) {

                                                                    boolean isLoaded = true;
                                                                    int x = -6;
                                                                    while (x <= 6) {
                                                                        int z = -6;
                                                                        while (z <= 6) {
                                                                            BlockPos pos2 = new BlockPos(spawnPos.getX() + x, 0, spawnPos.getZ() + z);
                                                                            if (!world.isBlockLoaded(pos2)) {
                                                                                isLoaded = false;
                                                                                break;
                                                                            }
                                                                            z ++;
                                                                        }
                                                                        x ++;
                                                                    }

                                                                    if (isLoaded) {
                                                                        //Spawn a nest and burrow for it:
                                                                        //Buildburrow:
                                                                        BlockPos pos1 = EntityPrehistoricFloraDiictodon.buildBurrow(world, spawnPos, ((EntityPrehistoricFloraDiictodon) entity).hasLargeBurrow());
                                                                        burrowNest = pos1;
                                                                        preferNest = rand.nextInt(3) == 0;
                                                                        offsetter = 0;
                                                                        Functions.setBlockStateAndCheckForDoublePlant(world, pos1, BlockNest.block.getDefaultState(), 16);
                                                                        //world.setBlockState(pos1, BlockNest.block.getDefaultState(), 16);
                                                                        TileEntity te = world.getTileEntity(pos1);
                                                                        if (te != null) {

                                                                            if (te instanceof BlockNest.TileEntityNest) {
                                                                                String mobName = EntityLandBase.getEntityId(EntityLandBase);
                                                                                if ((!(nbtStr.equalsIgnoreCase(""))) && entity instanceof EntityPrehistoricFloraAgeableBase) {
                                                                                    NBTTagCompound nbttagcompound = new NBTTagCompound();
                                                                                    try {
                                                                                        nbttagcompound = JsonToNBT.getTagFromJson(nbtStr);
                                                                                    } catch (
                                                                                            NBTException nbtexception) {
                                                                                        //do nothing
                                                                                    }
                                                                                    if (nbttagcompound.hasKey("PNType")) {
                                                                                        mobName = EntityRegistry.getEntry(entity.getClass()).getRegistryName().toString() + "@" + nbttagcompound.getString("PNType");
                                                                                    }
                                                                                }

                                                                                te.getTileData().setString("creature", mobName);

                                                                                ItemStack stack = BlockNest.BlockCustom.getEggItemStack(mobName);
                                                                                if (stack == null) {
                                                                                    System.err.println("Error with eggs: " + EntityLandBase);
                                                                                }
                                                                                else {
                                                                                    stack.setCount(1);
                                                                                    ((BlockNest.TileEntityNest) te).setInventorySlotContents((int) (0), stack);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    else {
                                                                        //Do not spawn this as there is no room for the burrow:
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            else if (entity instanceof EntityPrehistoricFloraHaldanodon) {
                                                                EntityPrehistoricFloraHaldanodon EntityLandBase = (EntityPrehistoricFloraHaldanodon) entity;
                                                                if (EntityLandBase.hasNest() && (EntityLandBase.homesToNest() && worldGen) && spawnPos.getY() >= Functions.getAdjustedSeaLevel(world, spawnPos)) {
                                                                    boolean isLoaded = true;
                                                                    int x = -6;
                                                                    while (x <= 6) {
                                                                        int z = -6;
                                                                        while (z <= 6) {
                                                                            BlockPos pos2 = new BlockPos(spawnPos.getX() + x, 0, spawnPos.getZ() + z);
                                                                            if (!world.isBlockLoaded(pos2)) {
                                                                                isLoaded = false;
                                                                                break;
                                                                            }
                                                                            z++;
                                                                        }
                                                                        x++;
                                                                    }

                                                                    if (isLoaded) {
                                                                        //Spawn a nest and burrow for it:
                                                                        //Buildburrow:
                                                                        BlockPos pos1 = EntityPrehistoricFloraHaldanodon.buildBurrow(world, spawnPos, ((EntityPrehistoricFloraHaldanodon) entity).hasLargeBurrow());
                                                                        burrowNest = pos1;
                                                                        preferNest = rand.nextInt(3) == 0;
                                                                        offsetter = 0;
                                                                        Functions.setBlockStateAndCheckForDoublePlant(world, pos1, BlockNest.block.getDefaultState(), 16);
                                                                        //world.setBlockState(pos1, BlockNest.block.getDefaultState(), 16);
                                                                        TileEntity te = world.getTileEntity(pos1);
                                                                        if (te != null) {
                                                                            if (te instanceof BlockNest.TileEntityNest) {
                                                                                String mobName = EntityLandBase.getEntityId(EntityLandBase);
                                                                                if ((!(nbtStr.equalsIgnoreCase(""))) && entity instanceof EntityPrehistoricFloraAgeableBase) {
                                                                                    NBTTagCompound nbttagcompound = new NBTTagCompound();
                                                                                    try {
                                                                                        nbttagcompound = JsonToNBT.getTagFromJson(nbtStr);
                                                                                    } catch (
                                                                                            NBTException nbtexception) {
                                                                                        //do nothing
                                                                                    }
                                                                                    if (nbttagcompound.hasKey("PNType")) {
                                                                                        mobName = EntityRegistry.getEntry(entity.getClass()).getRegistryName().toString() + "@" + nbttagcompound.getString("PNType");
                                                                                    }
                                                                                }

                                                                                te.getTileData().setString("creature", mobName);

                                                                                ItemStack stack = BlockNest.BlockCustom.getEggItemStack(mobName);
                                                                                if (stack == null) {
                                                                                    System.err.println("Error with eggs: " + EntityLandBase);
                                                                                }
                                                                                else {
                                                                                    stack.setCount(1);
                                                                                    ((BlockNest.TileEntityNest) te).setInventorySlotContents((int) (0), stack);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    else {
                                                                        //Do not spawn this as there is no room for the burrow:
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            else if (entity instanceof EntityPrehistoricFloraLandBase && worldGen) {
                                                                if ((Math.random() > 0.8 || ((EntityPrehistoricFloraLandBase)entity).homesToNest()) && spawnPos.getY() >= Functions.getAdjustedSeaLevel(world, spawnPos)) { // 1:5 chance of nest coming too
                                                                    EntityPrehistoricFloraLandBase EntityLandBase = (EntityPrehistoricFloraLandBase) entity;
                                                                    if (EntityLandBase.hasNest() ) {
                                                                        if ((!EntityLandBase.isNestMound()) && world.getBlockState(spawnPos).getBlock() != BlockNest.block
                                                                                && BlockNest.block.canPlaceBlockAt(world, spawnPos)) {
                                                                            boolean leafCheck = true;
                                                                            if (EntityLandBase.canSpawnOnLeaves()) {
                                                                                if ((!world.isAirBlock(spawnPos)) || world.getBlockState(spawnPos.down()).getMaterial() != Material.LEAVES
                                                                                    || world.getBlockState(spawnPos.down()).getBlockFaceShape(world, spawnPos.down(), EnumFacing.UP) != BlockFaceShape.SOLID) {
                                                                                    leafCheck = false;
                                                                                }
                                                                                if (EntityLandBase.nestBlockMatch(world, spawnPos)) {
                                                                                    //Some CAN do ground nests despite this!
                                                                                    leafCheck = true;
                                                                                }
                                                                            }
                                                                            if (leafCheck) {
                                                                                //Spawn a nest under the mob:
                                                                                Functions.setBlockStateAndCheckForDoublePlant(world, spawnPos, BlockNest.block.getDefaultState(), 16);
                                                                                //world.setBlockState(spawnPos, BlockNest.block.getDefaultState(), 16);
                                                                                TileEntity te = world.getTileEntity(spawnPos);
                                                                                if (te != null) {
                                                                                    if (te instanceof BlockNest.TileEntityNest) {
                                                                                        String mobName = EntityLandBase.getEntityId(EntityLandBase);
                                                                                        String variantName = "";
                                                                                        if ((!(nbtStr.equalsIgnoreCase(""))) && entity instanceof EntityPrehistoricFloraAgeableBase) {
                                                                                            NBTTagCompound nbttagcompound = new NBTTagCompound();
                                                                                            try {
                                                                                                nbttagcompound = JsonToNBT.getTagFromJson(nbtStr);
                                                                                            } catch (
                                                                                                    NBTException nbtexception) {
                                                                                                //do nothing
                                                                                            }
                                                                                            if (nbttagcompound.hasKey("PNType")) {
                                                                                                mobName = EntityRegistry.getEntry(entity.getClass()).getRegistryName().toString() + "@" + nbttagcompound.getString("PNType");
                                                                                                entity.readEntityFromNBT(nbttagcompound);
                                                                                            }
                                                                                        }
                                                                                        te.getTileData().setString("creature", mobName);
                                                                                        te.getTileData().setBoolean("isMound", EntityLandBase.isNestMound());
                                                                                        if (Math.random() > 0.75) { // 1:4 chance of nest containing eggs
                                                                                            //te.getTileData().setString("egg", EntityLandBase.getEggNBT());
                                                                                            //ItemStack stack = BlockNest.BlockCustom.getEggItemStack(EntityLandBase.getEntityId(EntityLandBase));

                                                                                            te.getTileData().setString("creature", mobName);
                                                                                            ItemStack stack = BlockNest.BlockCustom.getEggItemStack(mobName);

                                                                                            if (stack == null) {
                                                                                                System.err.println("Error with eggs: " + EntityLandBase);
                                                                                            } else {
                                                                                                stack.setCount(1);
                                                                                                ((BlockNest.TileEntityNest) te).setInventorySlotContents((int) (0), stack);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else { //Mound nests:
                                                                            if (EntityLandBase.nestBlockMatch(world, spawnPos)) {
                                                                                Functions.setBlockStateAndCheckForDoublePlant(world, spawnPos, BlockNest.block.getDefaultState(), 16);
                                                                                //world.setBlockState(spawnPos, BlockNest.block.getDefaultState(), 16);
                                                                                TileEntity te = world.getTileEntity(spawnPos);
                                                                                if (te != null) {
                                                                                    if (te instanceof BlockNest.TileEntityNest) {
                                                                                        String mobName = EntityLandBase.getEntityId(EntityLandBase);
                                                                                        if ((!(nbtStr.equalsIgnoreCase(""))) && entity instanceof EntityPrehistoricFloraAgeableBase) {
                                                                                            NBTTagCompound nbttagcompound = new NBTTagCompound();
                                                                                            try {
                                                                                                nbttagcompound = JsonToNBT.getTagFromJson(nbtStr);
                                                                                            } catch (
                                                                                                    NBTException nbtexception) {
                                                                                                //do nothing
                                                                                            }
                                                                                            if (nbttagcompound.hasKey("PNType")) {
                                                                                                mobName = EntityRegistry.getEntry(entity.getClass()).getRegistryName().toString() + "@" + nbttagcompound.getString("PNType");
                                                                                            }
                                                                                        }
                                                                                        te.getTileData().setString("creature", mobName);
                                                                                        te.getTileData().setBoolean("isMound", EntityLandBase.isNestMound());

                                                                                        ItemStack stack = BlockNest.BlockCustom.getEggItemStack(mobName);
                                                                                        if (stack == null) {
                                                                                            System.err.println("Error with eggs: " + EntityLandBase);
                                                                                        }
                                                                                        else {
                                                                                            stack.setCount(1);
                                                                                            ((BlockNest.TileEntityNest) te).setInventorySlotContents((int) (0), stack);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            double spread = 0.0D;
                                                            double startAngle = 0.0D;
                                                            if (burrowNest != null) {
                                                                // Both burrow builders can change the surrounding terrain. Check the finished chamber.
                                                                EntityPrehistoricFloraAgeableBase burrower = (EntityPrehistoricFloraAgeableBase) entity;
                                                                spread = burrowSpread(burrower);
                                                                startAngle = world.rand.nextDouble() * Math.PI * 2.0D;
                                                                BlockPos preferred = preferNest ? burrowNest : spawnPos;
                                                                BlockPos fallback = preferNest ? spawnPos : burrowNest;
                                                                if (preferred.getY() >= yMin && preferred.getY() <= yMax && fitsBurrowSpawn(world, preferred, burrower)) {
                                                                    spawnPos = preferred;
                                                                } else if (fallback.getY() >= yMin && fallback.getY() <= yMax && fitsBurrowSpawn(world, fallback, burrower)) {
                                                                    spawnPos = fallback;
                                                                } else {
                                                                    spawnQty = 0;
                                                                }
                                                            }
                                                            boolean doAgeVar = false;
                                                            if (nbtStr.equalsIgnoreCase("")) {
                                                                doAgeVar = true;
                                                            }

                                                            if (mobToSpawn.equalsIgnoreCase("lepidodendron:prehistoric_flora_cidaroida")) {
                                                                nbtStr = "{variant:" + world.rand.nextInt(4) + "}";
                                                            }

                                                            if (!(TriassicCanyons && spawnPos.getY() > 70)) {
                                                                int spawned = 0;
                                                                for (int i = 0; i < spawnQty; ++i) {

                                                                    //Is the nbt string made of alternates?
                                                                    //String type = "";
                                                                    if (nbtStr.indexOf("@") > 0) {
                                                                        String[] arrSplit = nbtStr.split("@");
                                                                        nbtStr = arrSplit[rand.nextInt(arrSplit.length)];
                                                                    }

                                                                    if (entity instanceof EntityPrehistoricFloraAgeableBase) {
                                                                        EntityPrehistoricFloraAgeableBase ageableBase = (EntityPrehistoricFloraAgeableBase) entity;
                                                                        int adultAge = ageableBase.getAdultAge();
                                                                        if (rand.nextInt(20) == 0 && doAgeVar) {
                                                                            if (adultAge > 0) {
                                                                                if (nbtStr.equalsIgnoreCase("")) {
                                                                                    nbtStr = "{AgeTicks:" + rand.nextInt(adultAge) + 1 + "}";
                                                                                }
                                                                                else {
                                                                                    nbtStr = "{AgeTicks:" + rand.nextInt(adultAge) + 1 + "," + nbtStr.substring(1);
                                                                                }
                                                                            }
                                                                        }
                                                                        else {
                                                                            if (nbtStr.equalsIgnoreCase("")) {
                                                                                nbtStr = "{AgeTicks:" + adultAge + "}";
                                                                            }
                                                                            else {
                                                                                nbtStr = "{AgeTicks:" + adultAge + "," + nbtStr.substring(1);
                                                                            }
                                                                        }
                                                                    }
                                                                    else if (mobToSpawn.startsWith("fossil:")) {
                                                                        if (nbtStr.equalsIgnoreCase("")) {
                                                                            nbtStr = "{Gender:" + rand.nextInt(2) + "}";
                                                                        }
                                                                        else {
                                                                            nbtStr = "{Gender:" + rand.nextInt(2) + "," + nbtStr.substring(1);
                                                                        }
                                                                    }

                                                                    if (mobToSpawn.equalsIgnoreCase("lepidodendron:prehistoric_flora_dragonfly")) {
                                                                        nbtStr = "{PNType:\"" + EntityPrehistoricFloraDragonfly.Type.byId(rand.nextInt(EntityPrehistoricFloraDragonfly.Type.values().length) + 1) + "\"}";
                                                                    }

                                                                    //Spawn the mob via a command:
                                                                    if (spawnPos.getY() > yMax || spawnPos.getY() < yMin) {
                                                                        break;
                                                                    }
                                                                    if (!world.isRemote && world.getMinecraftServer() != null) {
                                                                        if (burrowNest != null) {
                                                                            // Spread the group around a randomly rotated circle so even pairs start apart.
                                                                            double angle = startAngle + 2.0D * Math.PI * i / spawnQty;
                                                                            EntityPrehistoricFloraAgeableBase.summon(world, mobToSpawn, nbtStr,
                                                                                    spawnPos.getX() + 0.5D + spread * Math.cos(angle), spawnPos.getY(),
                                                                                    spawnPos.getZ() + 0.5D + spread * Math.sin(angle));
                                                                            spawned++;
                                                                        } else {
                                                                            String id = mobToSpawn.equalsIgnoreCase("lepidodendron:prehistoric_flora_turboscinetes")
                                                                                    && world.rand.nextInt(16) == 0 ? "lepidodendron:prehistoric_flora_piranhamesodon" : mobToSpawn;
                                                                            double x = spawnPos.getX() + (worldGen ? 0.5D : 0) + (world.rand.nextFloat() - 0.5F) / 10F;
                                                                            double y = spawnPos.getY() + offsetter;
                                                                            double z = spawnPos.getZ() + (worldGen ? 0.5D : 0) + (world.rand.nextFloat() - 0.5F) / 10F;
                                                                            if (!worldGen) {
                                                                                EntityPrehistoricFloraAgeableBase.summon(world, id, nbtStr, x, y, z);
                                                                                spawned++;
                                                                            } else {
                                                                                BlockPos origin = spawnPos;
                                                                                int habitat = locationID;
                                                                                if (EntityPrehistoricFloraAgeableBase.summon(world, id, nbtStr, x, y, z, false,
                                                                                        mob -> placeSpawn(mob, origin, habitat, x, y, z))) spawned++;
                                                                            }
                                                                        }
                                                                    }

                                                                    //System.err.println("Spawned in " + world.getBiome(spawnPos).getBiomeName() + " at locID " + locationID + " " + mobToSpawn + " at " + spawnPos.getX() + " " + (spawnPos.getY() + 1) + " " + spawnPos.getZ());
                                                                }
                                                                if (spawned > 0) {
                                                                    spawnCounter += spawned > 2 && rand.nextInt(spawned) > 1 ? spawned : 1;
                                                                } else if (worldGen && (spawnQty > 0 || burrowNest != null) && retriesLeft > 0) {
                                                                    // Retry the whole roll without charging the density budget. The outer throttle still advances.
                                                                    retriesLeft--;
                                                                    retryPlacement = true;
                                                                }
                                                            }
                                                            if (spawnCounter > (int)Math.ceil((2D * spawnDensity))) {
                                                                //System.err.println("spawnCounter " + spawnCounter);
                                                                return; //Stop as we have spawned (or binned) our group in this chunk now
                                                            }
                                                        }
                                                        //System.err.println("Failed rarity test " + mobToSpawn);
                                                    }
                                                    if (entity != null) {
                                                        entity.setDead();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                }
                if (errFound) {
                    System.err.println("Syntax error in mob spawn config: '" + checkEntity + "'!");
                }
            }
            if (!errFound && !retryPlacement) {
                spawnerCycle += 1;
            }
            throttle ++;
        }
    }

    private static Class<? extends Entity> findEntity(String entity) {
        Class<? extends Entity> entityClass;
        EntityEntry ee = ForgeRegistries.ENTITIES.getValue(new ResourceLocation(entity));
        entityClass = ee == null ? null : ee.getEntityClass();
        if (entityClass == null) {
            //System.err.println("Unknown mob requested for spawn: '" + entity + "'!");
            return null;
        }
        return entityClass;
    }

    public static boolean isNumeric(String strNum) {
        if (strNum == null) {
            return false;
        }
        try {
            double d = Double.parseDouble(strNum);
        } catch (NumberFormatException nfe) {
            return false;
        }
        return true;
    }

    public static BlockPos getTopSolidOrLiquidBlockIncludingLeaves(BlockPos pos, World world)
    {
        Chunk chunk = world.getChunk(pos);
        BlockPos blockpos;
        BlockPos blockpos1;

        for (blockpos = new BlockPos(pos.getX(), chunk.getTopFilledSegment() + 16, pos.getZ()); blockpos.getY() >= 0; blockpos = blockpos1)
        {
            blockpos1 = blockpos.down();
            IBlockState state = chunk.getBlockState(blockpos1);

            if (state.getMaterial().blocksMovement()
                && state.getBlock() != Blocks.SNOW_LAYER)
            {
                break;
            }
        }

        return blockpos;
    }

    public static BlockPos getTopSolidBlock(BlockPos pos, World world)
    {
        Chunk chunk = world.getChunk(pos);
        BlockPos blockpos = new BlockPos(pos.getX(), chunk.getTopFilledSegment() + 16, pos.getZ());
        BlockPos blockpos1 = blockpos;
        int yy = blockpos.getY();
        while (yy > 0)
        {
            blockpos1 = new BlockPos(pos.getX(), yy, pos.getZ());
            IBlockState state = world.getBlockState(blockpos1);

            if (state.getMaterial().blocksMovement()
                    && state.getMaterial() != Material.WATER
                    && state.getMaterial() != Material.ICE
                    && state.getMaterial() != Material.PACKED_ICE
                    && state.getBlock() != Blocks.SNOW_LAYER
                    && state.getMaterial() != Material.LEAVES
                    && state.getMaterial() != Material.WOOD
                    && state.getMaterial() != Material.VINE
                    && state.getMaterial() != Material.PLANTS)
            {
                break;
            }
            yy --;
        }

        return blockpos1;
    }

    public static String[] cleanMobString(String[] mobString) {
        try {
            ArrayList<String> newMobString = new ArrayList<String>();
            for (String mob : mobString) {
                String mobPure;
                int first = mob.indexOf(":");
                int second = mob.indexOf(":", first + 1);
                mobPure = mob.substring(0, second);
                if (mobPure.contains("{")) {
                    mobPure = mobPure.substring(0, mobPure.indexOf("{"));
                }
                //Is this mob in the game?
                if (findEntity(mobPure) != null) {
                    newMobString.add(mob);
                }
            }
            String[] output = new String[newMobString.size()];
            newMobString.toArray(output);
            return output;
        }
        catch (Error e) {
            return mobString;
        }
    }

}