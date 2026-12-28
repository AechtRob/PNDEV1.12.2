package net.lepidodendron.util.patchouli;

import net.lepidodendron.util.EnumBiomeTypeCambrian;
import net.lepidodendron.util.EnumBiomeTypeJurassic;
import net.lepidodendron.world.biome.jurassic.BiomeJurassic;
import net.lepidodendron.world.biome.EntityLists;
import net.lepidodendron.world.biome.cambrian.BiomeCambrian;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class SpawnLocations {

    public static boolean spawnsHere(String mobID, String biomeID) {
        Biome biome = ForgeRegistries.BIOMES.getValue(new ResourceLocation(biomeID));
        return biome != null && spawnsHere(mobID, biomeID, EntityLists.mobString(biome));
    }

    static boolean matchesSpawn(String mob, String spawn) {
        int split = mob.indexOf('@');
        String id = split < 0 ? mob : mob.substring(0, split);
        if (!spawn.startsWith(id) || spawn.length() <= id.length()) return false;
        char separator = spawn.charAt(id.length());
        if (separator != ':' && separator != '{') return false;
        if (spawn.endsWith(":0:0:0")) return false;
        return split < 0 || spawn.contains("PNType:\"" + mob.substring(split + 1) + "\"");
    }

    static boolean spawnsHere(String mobID, String biomeID, String[] possibleMobs) {
        // Juriassic Dry Gulleys, Ealyl K Riparian Wetlands and both Flooded Rift biomes are not ordinary creeks.
        if (biomeID.startsWith("lepidodendron:") && biomeID.contains("_creek_")
                && !biomeID.equals("lepidodendron:cretaceous_early_south_america_creek_wide")
                && !biomeID.equals("lepidodendron:cretaceous_early_south_america_creek_wide_centre")
                && !biomeID.equals("lepidodendron:cretaceous_early_south_america_creek_wide_rift")
                && !biomeID.equals("lepidodendron:jurassic_creek_desert")) {
            return false;
        }
        boolean spawns = false;
        String pnVariant = "";
        int i = mobID.indexOf("@");
        if (i > 0) {
            pnVariant = mobID.substring(i + 1);
            mobID = mobID.substring(0, i);
        }
        if (mobID.equalsIgnoreCase("lepidodendron:prehistoric_flora_piranhamesodon")) {
            mobID = "lepidodendron:prehistoric_flora_turboscinetes";
            //They school with this
        }
        String variantID = pnVariant.isEmpty() ? mobID : mobID + "@" + pnVariant;
        for (String spawn : possibleMobs) {
            if (matchesSpawn(variantID, spawn)) return true;
        }
        if (mobID.contains("lepidodendron:prehistoric_flora_roachoid_")
                && matchMob("lepidodendron:prehistoric_flora_roachoid_", possibleMobs)) return true;
        // Burrows generate as blocks, so mirror the Devonian Ocean entry in BiomeSpawns.
        if (mobID.equalsIgnoreCase("lepidodendron:prehistoric_flora_websteroprion")
                && biomeID.equalsIgnoreCase("lepidodendron:devonian_ocean")) {
            spawns = true;
        }

        if (mobID.equalsIgnoreCase("lepidodendron:prehistoric_flora_selkirkia")) {
            Biome biome = ForgeRegistries.BIOMES.getValue(new ResourceLocation(biomeID));
            if (biome instanceof BiomeCambrian)
            {
                BiomeCambrian biomeCambrian = (BiomeCambrian) biome;
                if (biomeCambrian.getBiomeType() == EnumBiomeTypeCambrian.Ocean) {
                    spawns = true;
                }
            }
        }
        if (mobID.equalsIgnoreCase("lepidodendron:prehistoric_flora_selkirkia")) {
            if (biomeID.equalsIgnoreCase("lepidodendron:ordovician_algal_reef"))
            {
                spawns = true;
            }
        }
        if (mobID.equalsIgnoreCase("lepidodendron:prehistoric_flora_selkirkia")) {
            if (biomeID.equalsIgnoreCase("lepidodendron:silurian_sea"))
            {
                spawns = true;
            }
        }
        if (mobID.equalsIgnoreCase("lepidodendron:prehistoric_flora_selkirkia")) {
            if (biomeID.equalsIgnoreCase("lepidodendron:devonian_ocean_deep_rocky"))
            {
                spawns = true;
            }
        }

        if (mobID.equalsIgnoreCase("lepidodendron:prehistoric_flora_dorygnathus")) {
            return canGenerateJurassicRaft(ForgeRegistries.BIOMES.getValue(new ResourceLocation(biomeID)));
        }
        return spawns;
    }

    // StructureJurassicRaft can summon Dorygnathus at a nest wherever the water is deep enough.
    static boolean canGenerateJurassicRaft(Biome biome) {
        return biome instanceof BiomeJurassic && ((BiomeJurassic) biome).getBiomeType() == EnumBiomeTypeJurassic.Ocean;
    }

    public static boolean matchMob(String mob, String[] mobList) {

        for (String mobFromList : mobList) {
            if (mobFromList.contains(mob)) {
                return true;
            }
        }
        return false;
    }
}
