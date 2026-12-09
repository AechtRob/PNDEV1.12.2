package net.lepidodendron.world.gen;

import net.lepidodendron.util.patchouli.SpawnLocations;
import net.lepidodendron.world.biome.EntityLists;
import net.minecraft.world.biome.Biome;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class BiomeEggVariants {
    private static final String PREFIX = "lepidodendron:prehistoric_flora_";
    private static final Pattern PN_TYPE = Pattern.compile("(?:^|[,{])\\s*PNType\\s*:\\s*\"([a-zA-Z0-9_]+)\"");

    private final String biomeId;
    private final String[] spawns;

    public BiomeEggVariants(Biome biome) {
        biomeId = biome.getRegistryName().toString();
        spawns = EntityLists.mobString(biome);
    }

    @Nullable
    public String select(String egg, Random random) {
        if (biomeId.startsWith("lepidodendron:") && biomeId.contains("_creek_")) {
            return null;
        }
        int separator = egg.indexOf('@');
        String creature = separator < 0 ? egg : egg.substring(0, separator);
        String fixedVariant = separator < 0 ? "" : egg.substring(separator + 1);
        String adult = creature.replace("_nymph", "");
        boolean variantNamesAdult = !fixedVariant.isEmpty()
                && (creature.equals(PREFIX + "tadpole") || creature.equals(PREFIX + "aquaticnymph"));
        if (variantNamesAdult) {
            adult = PREFIX + fixedVariant;
        }

        Set<String> variants = new LinkedHashSet<>();
        boolean hasBareSpawn = false;
        for (String spawn : spawns) {
            if (spawn.startsWith(adult + ":")) {
                hasBareSpawn = true;
            } else if (spawn.startsWith(adult + "{")) {
                int end = spawn.lastIndexOf('}');
                if (end > adult.length()) {
                    Matcher matcher = PN_TYPE.matcher(spawn.substring(adult.length(), end));
                    boolean hasVariant = false;
                    while (matcher.find()) {
                        variants.add(matcher.group(1));
                        hasVariant = true;
                    }
                    hasBareSpawn |= !hasVariant;
                }
            }
        }
        if (!fixedVariant.isEmpty()) {
            // Tadpoles and aquatic nymphs encode their adult species as the egg variant.
            if (variantNamesAdult) {
                return hasBareSpawn || !variants.isEmpty() ? egg : null;
            }
            if (variants.contains(fixedVariant)
                    || (adult.equals(PREFIX + "dragonfly") && hasBareSpawn)) {
                return egg;
            }
            return null;
        }
        if (!hasBareSpawn && variants.isEmpty() && !SpawnLocations.spawnsHere(adult, biomeId)) {
            return null;
        }
        if (usesGenderedEggs(creature)) {
            return creature + "@gendered";
        }
        if (variants.isEmpty()) {
            return egg;
        }
        return creature + "@" + new ArrayList<>(variants).get(random.nextInt(variants.size()));
    }

    private static boolean usesGenderedEggs(String creature) {
        switch (creature) {
            case PREFIX + "archaboilus":
            case PREFIX + "fortiholcorpa":
            case PREFIX + "pycnophlebia":
            case PREFIX + "sarcoprion":
            case PREFIX + "scorpionfly":
                return true;
            default:
                return false;
        }
    }
}
