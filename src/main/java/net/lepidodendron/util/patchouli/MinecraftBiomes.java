package net.lepidodendron.util.patchouli;

import net.lepidodendron.LepidodendronConfig;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.lepidodendron.util.MinecraftLifeConfig;
import net.minecraftforge.common.BiomeDictionary;
import vazkii.patchouli.client.book.BookEntry;
import vazkii.patchouli.client.book.BookPage;

import java.lang.reflect.Field;
import java.util.*;

/** One shared, bidirectional index per book build. Never change biome spawn lists. */
final class MinecraftBiomes {
    static final String ENTRY = "biome_indexes/minecraft_biome";
    final Map<String, Set<String>> life = new TreeMap<>();
    final Map<String, Set<String>> locations = new HashMap<>();
    private final Map<String, Biome> installed = MinecraftLifeConfig.biomes();
    private final Set<String> known = new HashSet<>();

    static String link(String id) {
        return ENTRY + "#" + id.replace(':', '/');
    }

    private void add(String id, String path) {
        if (!known.contains(path) || !life.containsKey(id)) return;
        life.get(id).add(path);
        locations.computeIfAbsent(path, k -> new LinkedHashSet<>()).add(id);
    }

    MinecraftBiomes(Map<ResourceLocation, BookEntry> entries) {
        for (ResourceLocation key : entries.keySet()) {
            if ("lepidodendron".equals(key.getNamespace())) known.add(key.getPath());
        }
        for (String id : installed.keySet()) life.put(id, new LinkedHashSet<>());
        for (String rule : LepidodendronConfig.palaeopediaOverworldPlants) {
            String[] pair = rule.trim().toLowerCase(Locale.ROOT).split("=", 2);
            if (pair.length != 2) continue;
            String id = pair[1].trim();
            Biome biome = installed.get(id);
            if (biome != null && !BiomeDictionary.hasType(biome, BiomeDictionary.Type.NETHER)
                    && !BiomeDictionary.hasType(biome, BiomeDictionary.Type.END)) add(id, "plants/" + pair[0].trim());
        }
        for (String rule : LepidodendronConfig.palaeopediaMinecraftLife) {
            int split = rule.indexOf('=');
            if (split < 1) continue;
            String path = rule.substring(0, split).trim();
            if (!path.matches("(plants|statics|fantasy|mobs)/[a-z0-9_./-]+")) continue;
            for (String id : MinecraftLifeConfig.matches(rule, installed)) add(id, path);
        }
        // Resolve configured PN spawns from the original page declarations, independent of build order.
        Map<String, List<String>> mobs = new HashMap<>();
        if (LepidodendronConfig.mobSpawnBespoke.length > 0) {
            try {
                Field declarations = BookEntry.class.getDeclaredField("pages");
                declarations.setAccessible(true);
                for (Map.Entry<ResourceLocation, BookEntry> entry : entries.entrySet()) {
                    String path = entry.getKey().getPath();
                    if (!path.startsWith("mobs/")) continue;
                    BookPage[] pages = (BookPage[]) declarations.get(entry.getValue());
                    if (pages == null) continue;
                    for (BookPage page : pages) {
                        if (!(page instanceof LocationPages)) continue;
                        String mob = ((LocationPages) page).mobId();
                        if (mob != null) mobs.computeIfAbsent(mob, k -> new ArrayList<>()).add(path);
                    }
                }
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException("Cannot read Patchouli mob locations", e);
            }
        }
        for (String rule : LepidodendronConfig.mobSpawnBespoke) {
            String[] parts = rule.trim().split(":", 3);
            if (parts.length != 3) continue;
            String id = (parts[0] + ":" + parts[1]).toLowerCase(Locale.ROOT);
            if (!life.containsKey(id)) continue;
            for (String mob : mobs.keySet()) {
                if (SpawnLocations.matchesSpawn(mob, parts[2])) {
                    for (String path : mobs.get(mob)) add(id, path);
                }
            }
            if (parts[2].startsWith("minecraft:") && !parts[2].endsWith(":0:0:0"))
                add(id, "fantasy/" + parts[2].substring(10).split("[:{]", 2)[0]);
        }
        if (!LepidodendronConfig.palaeopediaReadBiomeSpawns) return;
        for (String id : life.keySet()) {
            Biome biome = installed.get(id);
            for (EnumCreatureType type : EnumCreatureType.values()) {
                for (Biome.SpawnListEntry spawn : biome.getSpawnableList(type)) {
                    if (spawn.itemWeight <= 0 || spawn.maxGroupCount <= 0) continue;
                    ResourceLocation key = EntityList.getKey(spawn.entityClass);
                    if (key != null && "minecraft".equals(key.getNamespace())) add(id, "fantasy/" + key.getPath());
                }
            }
        }
    }
}
