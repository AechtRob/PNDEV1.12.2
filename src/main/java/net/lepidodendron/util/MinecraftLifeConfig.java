package net.lepidodendron.util;

import com.google.gson.Gson;
import net.lepidodendron.LepidodendronConfig;
import net.lepidodendron.LepidodendronConfigPlants;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** Shared by tooltips and Patchouli. Habitat rules are configurable. Conditional range formatting comes from the book data. */
public final class MinecraftLifeConfig {
    private MinecraftLifeConfig() {}

    private static Set<String> conditionalRanges = Collections.emptySet();

    private static final class Defaults {
        String[] biomes, life, chapter, ranges;
    }

    public static void loadDefaults(net.minecraftforge.common.config.Configuration cfg, List<String> order) {
        Defaults defaults;
        try (InputStream in = MinecraftLifeConfig.class.getResourceAsStream("/assets/lepidodendron/minecraft_life_defaults.json")) {
            if (in == null) throw new FileNotFoundException("minecraft_life_defaults.json");
            defaults = new Gson().fromJson(new InputStreamReader(in, StandardCharsets.UTF_8), Defaults.class);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read the Minecraft Life defaults", e);
        }
        String category = "Global World-Gen";
        if (cfg.hasKey(category, "palaeopediaPlantDefaultsVersion")) {
            cfg.getCategory(category).remove("palaeopediaPlantDefaultsVersion");
        }
        for (String suffix : Arrays.asList("Biomes", "Life", "PlantChapter")) {
            String previous = "palaeopediaMinecraft" + suffix;
            if (!cfg.hasKey(category, previous)) continue;
            String key = "palaeopediaNonPN" + suffix;
            // A list explicitly set under its new name takes priority, even if empty.
            if (!cfg.hasKey(category, key)) {
                String[] saved = cfg.get(category, previous, new String[0]).getStringList();
                cfg.get(category, key, saved).set(saved);
            }
            cfg.getCategory(category).remove(previous);
        }
        mergeOverworldPlants(cfg, category);
        LepidodendronConfig.palaeopediaNonPNBiomes = list(cfg, order, category, "palaeopediaNonPNBiomes",
                defaults.biomes, "Non-PN biome index (including configured Overworld orchards). One registry ID per line, optionally followed by | and a general config switch. Removing a biome hides it in both directions.");
        LepidodendronConfig.palaeopediaNonPNLife = list(cfg, order, category, "palaeopediaNonPNLife",
                defaults.life, "Book only. Extra entries can be supplied in assets/lepidodendron/patchouli_books/paleopedia/en_us/entries/<path>.json. Examples: plants/small_fern=example:wet_woods, statics/bivalve_green=example:lake, fantasy/cow=example:meadow. "
                + "Use @TAG for a Forge biome type, * for any Overworld biome, commas for alternatives and ! for exclusions. Optional fields after | are dimension list, weight and biome filter prefix (or blacklist field alone) from the plant config.");
        conditionalRanges = new HashSet<>(Arrays.asList(defaults.ranges));
        if (cfg.hasKey(category, "palaeopediaMinecraftRanges")) {
            cfg.getCategory(category).remove("palaeopediaMinecraftRanges");
        }
        LepidodendronConfig.palaeopediaNonPNPlantChapter = list(cfg, order, category, "palaeopediaNonPNPlantChapter",
                defaults.chapter, "Entry paths in Minecraft Life / Plants. These lists only affect the book and its tooltips.");
    }

    // The old list used bare plant paths. Its presence is the migration marker.
    private static void mergeOverworldPlants(net.minecraftforge.common.config.Configuration cfg, String category) {
        String oldKey = "palaeopediaOverworldPlants";
        if (!cfg.hasKey(category, oldKey)) return;
        net.minecraftforge.common.config.Property life = cfg.get(category, "palaeopediaNonPNLife", new String[0]);
        Set<String> rules = new LinkedHashSet<>(Arrays.asList(life.getStringList()));
        for (String row : cfg.get(category, oldKey, new String[0]).getStringList()) {
            String[] pair = row.toLowerCase(Locale.ROOT).split("=", 2);
            if (pair.length != 2 || pair[0].trim().isEmpty() || pair[1].trim().isEmpty()) continue;
            String path = pair[0].trim();
            if (!path.startsWith("plants/")) path = "plants/" + path;
            rules.add(path + "=" + pair[1].trim());
        }
        life.set(rules.toArray(new String[0]));
        cfg.getCategory(category).remove(oldKey);
    }

    private static String[] list(net.minecraftforge.common.config.Configuration cfg, List<String> order,
                                 String category, String key, String[] defaults, String comment) {
        net.minecraftforge.common.config.Property prop = cfg.get(category, key, defaults);
        prop.setComment(comment);
        order.add(prop.getName());
        // Fold the former vanilla mushroom pages into Small Fungi in existing books.
        if (key.equals("palaeopediaNonPNLife") || key.equals("palaeopediaNonPNPlantChapter")) {
            String[] saved = prop.getStringList();
            Set<String> merged = new LinkedHashSet<>();
            boolean changed = false;
            for (String row : saved) {
                int split = row.indexOf('=');
                String path = (split < 0 ? row : row.substring(0, split)).trim();
                if (path.equalsIgnoreCase("plants/brown_mushroom") || path.equalsIgnoreCase("plants/red_mushroom")) {
                    row = "plants/fungi" + (split < 0 ? "" : row.substring(split));
                    changed = true;
                }
                // Upgrade only the old shipped rule. Preserve edited and removed entries.
                if (row.equals("plants/lichen=@COLD,@SNOWY,!@DEAD,!@VOID|||")) {
                    for (String rule : defaults) {
                        if (rule.startsWith("plants/lichen=")) {
                            row = rule;
                            changed = true;
                            break;
                        }
                    }
                }
                merged.add(row);
            }
            if (changed) prop.set(merged.toArray(new String[0]));
        }
        return prop.getStringList();
    }

    public static Map<String, Biome> biomes() {
        Map<String, Biome> result = new LinkedHashMap<>();
        for (String rule : LepidodendronConfig.palaeopediaNonPNBiomes) {
            String[] fields = rule.trim().split("\\|", -1);
            String id = fields[0].trim().toLowerCase(Locale.ROOT);
            if (!id.matches("[a-z0-9_.-]+:[a-z0-9_./-]+")) continue;
            if (fields.length > 1) {
                try {
                    if (!LepidodendronConfig.class.getField(fields[1].trim()).getBoolean(null)) continue;
                } catch (ReflectiveOperationException | IllegalArgumentException | NullPointerException invalid) {
                    continue;
                }
            }
            ResourceLocation key = new ResourceLocation(id);
            if (!ForgeRegistries.BIOMES.containsKey(key)) continue;
            Biome biome = ForgeRegistries.BIOMES.getValue(key);
            if (biome != null) result.put(id, biome);
        }
        return result;
    }

    public static boolean conditional(String path) {
        return conditionalRanges.contains(path);
    }

    public static boolean present(String path) {
        Map<String, Biome> biomes = biomes();
        for (String rule : LepidodendronConfig.palaeopediaNonPNLife) {
            if (rule.trim().startsWith(path + "=") && !matches(rule, biomes).isEmpty()) return true;
        }
        return false;
    }

    private static Object setting(String key) throws ReflectiveOperationException {
        return LepidodendronConfigPlants.class.getField(key.trim()).get(null);
    }

    public static Set<String> matches(String rule, Map<String, Biome> biomes) {
        int split = rule.indexOf('=');
        if (split < 1) return Collections.emptySet();
        String[] parts = rule.substring(split + 1).trim().split("\\|", -1);
        // Most entries point directly to a single biome without generation conditions.
        if (parts.length == 1 && parts[0].indexOf(':') >= 0 && parts[0].indexOf(',') < 0
                && !parts[0].startsWith("!")) {
            String id = parts[0].toLowerCase(Locale.ROOT);
            return biomes.containsKey(id) ? Collections.singleton(id) : Collections.emptySet();
        }
        String[] blacklist = {}, overrides = {};
        try {
            if (parts.length > 1 && !parts[1].isEmpty()
                    && !Functions.shouldGenerateInDimension(0, (int[]) setting(parts[1]))) return Collections.emptySet();
            if (parts.length > 2 && !parts[2].isEmpty()
                    && ((Number) setting(parts[2])).doubleValue() <= 0) return Collections.emptySet();
            if (parts.length > 3 && !parts[3].isEmpty()) {
                if (parts[3].endsWith("BlacklistBiomes")) {
                    blacklist = (String[]) setting(parts[3]);
                } else {
                    blacklist = (String[]) setting(parts[3] + "BlacklistBiomes");
                    overrides = (String[]) setting(parts[3] + "OverrideBiomes");
                }
            }
        } catch (ReflectiveOperationException | ClassCastException | NullPointerException invalid) {
            return Collections.emptySet();
        }
        String[] selectors = parts[0].split(",");
        Set<String> result = new LinkedHashSet<>();
        for (Map.Entry<String, Biome> entry : biomes.entrySet()) {
            Biome biome = entry.getValue();
            boolean include = false, exclude = false;
            for (String raw : selectors) {
                String selector = raw.trim();
                boolean negative = selector.startsWith("!");
                if (negative) selector = selector.substring(1);
                boolean applies = selector.equalsIgnoreCase(entry.getKey());
                if (selector.equals("*")) applies = !BiomeDictionary.hasType(biome, BiomeDictionary.Type.NETHER)
                        && !BiomeDictionary.hasType(biome, BiomeDictionary.Type.END);
                if (selector.startsWith("@")) {
                    for (BiomeDictionary.Type type : BiomeDictionary.getTypes(biome)) {
                        if (type.getName().equalsIgnoreCase(selector.substring(1))) applies = true;
                    }
                }
                if (negative) exclude |= applies;
                else include |= applies;
            }
            if ((include && !exclude && !Functions.matchBiome(biome, blacklist))
                    || Functions.matchBiome(biome, overrides)) result.add(entry.getKey());
        }
        return result;
    }
}
