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

/** Shared by tooltips and Patchouli. Packaged data only seeds new Forge configuration lists. */
public final class MinecraftLifeConfig {
    private MinecraftLifeConfig() {}

    private static final class Defaults {
        String[] biomes, plants, life, chapter, ranges, plantUpdate;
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
        // Older builds stored only additions. Import them once, preserving deliberately empty lists thereafter.
        boolean migrate = !cfg.hasKey(category, "palaeopediaMinecraftPlantChapter");
        // Upgrade existing books once, leaving unrelated list edits and later removals intact.
        String version = "palaeopediaPlantDefaultsVersion";
        net.minecraftforge.common.config.Property revision = cfg.get(category, version, 0);
        if (revision.getInt() < 1) {
            if (!migrate) {
                Set<String> additions = new HashSet<>(Arrays.asList(defaults.plantUpdate));
                appendNewPlants(cfg, category, "palaeopediaMinecraftPlantChapter", defaults.chapter, additions);
                appendNewPlants(cfg, category, "palaeopediaOverworldPlants", defaults.plants, additions);
                appendNewPlants(cfg, category, "palaeopediaMinecraftLife", defaults.life, additions);
            }
        }
        if (revision.getInt() < 2) {
            updatePlantNames(cfg, category, "palaeopediaMinecraftPlantChapter");
            updatePlantNames(cfg, category, "palaeopediaOverworldPlants");
            updatePlantNames(cfg, category, "palaeopediaMinecraftLife");
            revision.set(2);
        }
        revision.setComment("Version of the Minecraft plant defaults already imported into this book.");
        order.add(version);
        LepidodendronConfig.palaeopediaMinecraftBiomes = list(cfg, order, category, "palaeopediaMinecraftBiomes",
                defaults.biomes, migrate, "Complete Minecraft biome index. One registry ID per line, optionally followed by | and a general config switch. Removing a biome hides it in both directions.");
        LepidodendronConfig.palaeopediaOverworldPlants = list(cfg, order, category, "palaeopediaOverworldPlants",
                defaults.plants, migrate, "Vanilla plant locations. One plant=modid:biome per line. Only listed biomes are shown.");
        LepidodendronConfig.palaeopediaMinecraftLife = list(cfg, order, category, "palaeopediaMinecraftLife",
                defaults.life, migrate, "Book only. Examples: plants/small_fern=example:wet_woods, statics/bivalve_green=example:lake, fantasy/cow=example:meadow. "
                + "Use @TAG for a Forge biome type, * for any Overworld biome, commas for alternatives and ! for exclusions. Optional fields after | are dimension list, weight and biome filter prefix (or blacklist field alone) from the plant config.");
        LepidodendronConfig.palaeopediaMinecraftRanges = list(cfg, order, category, "palaeopediaMinecraftRanges",
                defaults.ranges, false, "Plant entries whose present range depends on an enabled modern habitat.");
        LepidodendronConfig.palaeopediaMinecraftPlantChapter = list(cfg, order, category, "palaeopediaMinecraftPlantChapter",
                defaults.chapter, false, "Entry paths in Minecraft Life / Plants. These lists only affect the book and its tooltips.");
    }

    private static void updatePlantNames(net.minecraftforge.common.config.Configuration cfg, String category, String key) {
        if (!cfg.hasKey(category, key)) return;
        net.minecraftforge.common.config.Property property = cfg.get(category, key, new String[0]);
        Set<String> updated = new LinkedHashSet<>();
        for (String rule : property.getStringList()) {
            String id = rule.split("=", 2)[0].trim();
            if (id.equals("dead_bush") || id.equals("plants/dead_bush")) continue;
            updated.add(rule.replaceFirst("^(plants/)?(red|white|orange|pink)_tulip(?==|$)", "$1tulip"));
        }
        property.set(updated.toArray(new String[0]));
    }

    private static void appendNewPlants(net.minecraftforge.common.config.Configuration cfg, String category,
                                        String key, String[] defaults, Set<String> additions) {
        if (!cfg.hasKey(category, key)) return;
        net.minecraftforge.common.config.Property property = cfg.get(category, key, defaults);
        List<String> rules = new ArrayList<>(Arrays.asList(property.getStringList()));
        Set<String> existing = new HashSet<>();
        for (String rule : rules) existing.add(rule.split("=", 2)[0].trim());
        for (String rule : defaults) {
            String id = rule.split("=", 2)[0];
            String path = id.contains("/") ? id : "plants/" + id;
            if (additions.contains(path) && !existing.contains(id)) rules.add(rule);
        }
        property.set(rules.toArray(new String[0]));
    }

    private static String[] list(net.minecraftforge.common.config.Configuration cfg, List<String> order,
                                 String category, String key, String[] defaults, boolean migrate, String comment) {
        boolean existing = cfg.hasKey(category, key);
        net.minecraftforge.common.config.Property prop = cfg.get(category, key, defaults);
        if (migrate && existing) {
            Set<String> merged = new LinkedHashSet<>(Arrays.asList(defaults));
            Collections.addAll(merged, prop.getStringList());
            prop.set(merged.toArray(new String[0]));
        }
        prop.setComment(comment);
        order.add(prop.getName());
        return prop.getStringList();
    }

    public static Map<String, Biome> biomes() {
        Map<String, Biome> result = new LinkedHashMap<>();
        for (String rule : LepidodendronConfig.palaeopediaMinecraftBiomes) {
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
        return Arrays.asList(LepidodendronConfig.palaeopediaMinecraftRanges).contains(path);
    }

    public static boolean present(String path) {
        Map<String, Biome> biomes = biomes();
        for (String rule : LepidodendronConfig.palaeopediaMinecraftLife) {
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
