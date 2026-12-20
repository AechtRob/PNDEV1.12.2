package net.lepidodendron.util.patchouli;

import net.lepidodendron.util.EnumBiomeTypeCambrian;
import net.lepidodendron.world.biome.EntityLists;
import net.lepidodendron.world.biome.cambrian.BiomeCambrian;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class SpawnLocations {

    public static boolean spawnsHere(String mobID, String biomeID) {
        // Riparian Wetlands and both Flooded Rift biomes are not ordinary creeks.
        if (biomeID.startsWith("lepidodendron:") && biomeID.contains("_creek_")
                && !biomeID.equals("lepidodendron:cretaceous_early_south_america_creek_wide")
                && !biomeID.equals("lepidodendron:cretaceous_early_south_america_creek_wide_centre")
                && !biomeID.equals("lepidodendron:cretaceous_early_south_america_creek_wide_rift")) {
            return false;
        }
        Biome biome = ForgeRegistries.BIOMES.getValue(new ResourceLocation(biomeID));
        String[] possibleMobs = EntityLists.mobString(biome);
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
        if (matchMob(mobID + ":", possibleMobs) || matchMob(mobID + "{", possibleMobs)
            || (
                    mobID.contains("lepidodendron:prehistoric_flora_roachoid_") && matchMob("lepidodendron:prehistoric_flora_roachoid_", possibleMobs)
                )) {
            if (pnVariant.equalsIgnoreCase("")) {
                spawns = true;
            }
            else {
                if (matchMob("PNType:\"" + pnVariant + "\"", possibleMobs)) {
                    spawns = true;
                }
            }
        }
        // Burrows generate as blocks, so mirror the Devonian Ocean entry in BiomeSpawns.
        if (mobID.equalsIgnoreCase("lepidodendron:prehistoric_flora_websteroprion")
                && biomeID.equalsIgnoreCase("lepidodendron:devonian_ocean")) {
            spawns = true;
        }

        if (mobID.equalsIgnoreCase("lepidodendron:prehistoric_flora_selkirkia")) {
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
            if (biomeID.equalsIgnoreCase("lepidodendron:jurassic_ocean_rafts")
                    || biomeID.equalsIgnoreCase("lepidodendron:jurassic_ocean_coral"))
            {
                spawns = true;
            }
        }
        return spawns;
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
