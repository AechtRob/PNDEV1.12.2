package net.lepidodendron.util.patchouli;

import com.google.gson.JsonObject;
import net.lepidodendron.LepidodendronConfig;
import net.lepidodendron.world.biome.EntityLists;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import vazkii.patchouli.client.book.BookEntry;
import vazkii.patchouli.client.book.BookPage;
import vazkii.patchouli.client.book.ClientBookRegistry;

import java.lang.reflect.Field;
import java.util.*;

/** Final page declaration in an entry. Expand it while Patchouli builds the book. */
public class LocationPages extends BookPage {
    private String mob, subject, biome, registry, heading;
    private Map<String, String> biomeIndex;
    private static final Field REAL_PAGES = pagesField();
    private static final String BIOME_UNKNOWN = "$(br)Biomes not yet defined or not present in this modpack";
    private static final String PREFIX = "lepidodendron:";
    private static final List<String> PERIODS = Arrays.asList("precambrian", "cambrian", "ordovician",
            "silurian", "devonian", "carboniferous", "permian", "triassic", "jurassic",
            "cretaceous_early", "cretaceous_late", "paleogene", "neogene", "pleistocene");
    private static final String[] TITLES = {"Precambrian", "Cambrian", "Ordovician", "Silurian", "Devonian",
            "Carboniferous", "Permian", "Triassic", "Jurassic", "Early Cretaceous", "Late Cretaceous",
            "Paleogene", "Neogene", "Pleistocene"};

    private static Field pagesField() {
        try {
            Field field = BookEntry.class.getDeclaredField("realPages");
            field.setAccessible(true);
            return field;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot access Patchouli's page list", e);
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public void build(BookEntry owner, int number) {
        super.build(owner, number);
        // Patchouli 1.12 appends each page before build(). getPages() returns a filtered copy.
        List<BookPage> pages;
        try {
            pages = (List<BookPage>) REAL_PAGES.get(owner);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
        if (pages.get(pages.size() - 1) != this) throw new IllegalStateException("Unexpected Patchouli page order");
        pages.remove(pages.size() - 1);
        if (biomeIndex != null) {
            appendBiomeIndex(pages);
            return;
        }
        if (biome != null) {
            appendLife(pages, "Flora, Fungi, etc.", "plants/", "No flora or fungi listed here.");
            Biome installed = ForgeRegistries.BIOMES.getValue(new ResourceLocation(registry));
            Set<String> mobile = new LinkedHashSet<>();
            if (installed != null) {
                for (DimensionSpawns.PPEntry row : BiomeSpawns.entries(registry, installed, index().mobNames)) {
                    String link = row.getEntry();
                    int end = link.indexOf(')');
                    if (link.startsWith("$(l:mobs/") && end > 4) mobile.add(link.substring(4, end));
                }
            }
            appendRows(pages, "Mobile Creatures", mobile,
                    installed == null ? BiomeSpawns.biomeMissing : BiomeSpawns.spawnsEmpty);
            appendLife(pages, "Static Creatures:", "statics/", "No static creatures listed here.");
            return;
        }

        Map<String, Map<String, String>> sections = new TreeMap<>();
        Index index = index();
        for (Place place : index.places) {
            if (mob != null) {
                if (!SpawnLocations.spawnsHere(mob, place.id, place.spawns)) continue;
            } else if (!PlantBiomeLists.entriesFor(place.path).contains(subject)) continue;
            add(sections, place, false);
        }
        if (mob != null) {
            for (String rule : LepidodendronConfig.mobSpawnBespoke) {
                String[] fields = rule.trim().split(":", 3);
                if (fields.length != 3 || !SpawnLocations.matchesSpawn(mob, fields[2])) continue;
                Place extra = index.byId.get((fields[0] + ":" + fields[1]).toLowerCase(Locale.ROOT));
                if (extra != null) add(sections, extra, true);
            }
        }
        if (sections.isEmpty()) text(pages, "Biomes", BIOME_UNKNOWN);
        for (Map.Entry<String, Map<String, String>> section : sections.entrySet()) {
            appendBiomeNames(pages, section.getKey().substring(3), section.getValue(), false);
        }
    }

    private void appendBiomeIndex(List<BookPage> pages) {
        List<String> ids = new ArrayList<>(biomeIndex.keySet());
        ids.sort((a, b) -> lookup(a).getName().compareToIgnoreCase(lookup(b).getName()));
        Map<String, String> rows = new LinkedHashMap<>();
        for (String path : ids) rows.put(path, lookup(path).getName());
        appendBiomeNames(pages, heading, rows, true);
    }

    private void appendBiomeNames(List<BookPage> pages, String title, Map<String, String> rows, boolean indexPage) {
        JsonObject page = null;
        int line = 0;
        for (Map.Entry<String, String> row : rows.entrySet()) {
            String path = indexPage ? row.getKey() : row.getValue();
            String name = (indexPage ? row.getValue() : row.getKey()).trim();
            List<String> lines = wrapBiomeName(name, indexPage);
            if (page == null || line + lines.size() > BiomeIndexPage.LINES) {
                if (page != null) append(pages, page);
                page = new JsonObject();
                page.addProperty("type", PREFIX + "biome_index");
                page.addProperty("heading", title);
                line = 0;
            }
            page.addProperty("rowBullet" + line, "\u2022");
            if (indexPage) page.addProperty("adv" + line, PREFIX + biomeIndex.get(path));
            for (String part : lines) {
                page.addProperty("row" + line++, path.isEmpty() ? part : "$(l:" + path + ")" + part + "$(/l)");
            }
        }
        if (page != null) append(pages, page);
    }

    private List<String> wrapBiomeName(String name, boolean indexPage) {
        // Patchouli measures spaces before switching to the book font.
        FontRenderer font = Minecraft.getMinecraft().fontRenderer;
        boolean unicode = font.getUnicodeFlag();
        int space = font.getStringWidth(" ");
        int width = (indexPage ? 108 : 115) - 7; // Marks start at x=110, text component ends at 116.
        List<String> lines = new ArrayList<>();
        try {
            if (!book.useBlockyFont) font.setUnicodeFlag(true);
            String line = "";
            int used = 0;
            for (String word : name.split("\\s+")) {
                int size = font.getStringWidth(word);
                if (!line.isEmpty() && used + space + size > width) {
                    lines.add(line);
                    line = "";
                    used = 0;
                }
                if (size > width) {
                    List<String> parts = font.listFormattedStringToWidth(word, width);
                    lines.addAll(parts.subList(0, parts.size() - 1));
                    word = parts.get(parts.size() - 1);
                    size = font.getStringWidth(word);
                }
                used += (line.isEmpty() ? 0 : space) + size;
                line = line.isEmpty() ? word : line + " " + word;
            }
            lines.add(line);
            return lines;
        } finally {
            font.setUnicodeFlag(unicode);
        }
    }

    private void appendLife(List<BookPage> pages, String title, String prefix, String empty) {
        Set<String> ids = new LinkedHashSet<>();
        for (String id : PlantBiomeLists.entriesFor(biome)) {
            if (id.startsWith(prefix)) ids.add(id);
        }
        appendRows(pages, title, ids, empty);
    }

    private void appendRows(List<BookPage> pages, String title, Set<String> ids, String empty) {
        List<String> rows = new ArrayList<>();
        for (String id : ids) {
            if (lookup(id) != null) rows.add(id);
        }
        if (rows.isEmpty()) {
            text(pages, title, empty);
            return;
        }
        rows.sort((a, b) -> lookup(a).getName().compareToIgnoreCase(lookup(b).getName()));
        for (int i = 0; i < rows.size(); i += BiomeLifePage.ROWS) {
            JsonObject data = new JsonObject();
            data.addProperty("type", PREFIX + "biome_life");
            data.addProperty("heading", title);
            data.addProperty("ids", String.join(",", rows.subList(i, Math.min(i + BiomeLifePage.ROWS, rows.size()))));
            append(pages, data);
        }
    }

    private void append(List<BookPage> pages, JsonObject data) {
        BookPage page = ClientBookRegistry.INSTANCE.gson.fromJson(data, BookPage.class);
        // Patchouli resolves a template in canAdd before building its page.
        if (!page.canAdd(entry.getBook())) return;
        int index = pages.size();
        pages.add(page);
        page.build(entry, index);
    }

    private void text(List<BookPage> pages, String title, String content) {
        JsonObject data = new JsonObject();
        data.addProperty("type", "text");
        data.addProperty("title", title);
        data.addProperty("text", content);
        append(pages, data);
    }

    private BookEntry lookup(String path) {
        return book.contents.entries.get(new ResourceLocation(PREFIX + path));
    }

    private void add(Map<String, Map<String, String>> sections, Place place, boolean extra) {
        String path = place.path;
        BookEntry link = path.isEmpty() ? null : lookup(path);
        String name = link == null ? place.biome.getBiomeName() : link.getName();
        if (name == null || name.isEmpty() || "null".equalsIgnoreCase(name)) return;
        String heading = place.heading;
        if (extra) {
            Map<String, String> base = sections.get(heading);
            if (base != null && base.containsKey(name)) return;
            heading = "90 " + heading.substring(3);
        }
        sections.computeIfAbsent(heading, key -> new TreeMap<>(String.CASE_INSENSITIVE_ORDER))
                .put(name, link == null ? "" : path);
    }

    // One registry scan per book build. Patchouli replaces its entry objects on reload.
    private static Index cached;
    private Index index() {
        BookEntry first = book.contents.entries.values().iterator().next();
        if (cached == null || cached.first != first) cached = new Index(first);
        return cached;
    }

    private static class Index {
        final BookEntry first;
        final List<Place> places = new ArrayList<>();
        final Map<String, String[]> mobNames = new HashMap<>();
        final Map<String, Place> byId = new HashMap<>();

        Index(BookEntry first) {
            this.first = first;
            for (Biome biome : ForgeRegistries.BIOMES.getValues()) {
                if (biome.getRegistryName() == null) continue;
                Place place = new Place(biome);
                byId.put(place.id, place);
                if (place.id.startsWith(PREFIX)) places.add(place);
            }
        }
    }

    private static class Place {
        final Biome biome;
        final String id, path, heading;
        final String[] spawns;

        Place(Biome biome) {
            this.biome = biome;
            id = biome.getRegistryName().toString();
            spawns = id.startsWith(PREFIX) ? EntityLists.mobString(biome) : new String[0];
            String key = canonical(id.substring(id.indexOf(':') + 1));
            int period = -1;
            if (id.startsWith(PREFIX)) {
                for (int i = 0; i < PERIODS.size(); i++) {
                    if (key.startsWith(PERIODS.get(i) + "_")) {
                        period = i;
                        break;
                    }
                }
                if (biome instanceof net.lepidodendron.world.biome.precambrian.BiomePrecambrian) period = 0;
            }
            if (period >= 0) {
                path = PERIODS.get(period) + "_biomes/" + key;
                heading = (period < 10 ? "0" : "") + period + " " + TITLES[period];
            } else {
                path = "";
                String mod = id.substring(0, id.indexOf(':'));
                if (BiomeDictionary.hasType(biome, BiomeDictionary.Type.NETHER)) heading = "99 Nether";
                else if (BiomeDictionary.hasType(biome, BiomeDictionary.Type.END)) heading = "99 The End";
                else if ("minecraft".equals(mod)) heading = "99 Overworld";
                else heading = "99 " + mod;
            }
        }
    }

    private static String canonical(String id) {
        switch (id) {
            case "carboniferous_volcanic_tarns_ash":
            case "carboniferous_volcanic_tarns_crater":
            case "carboniferous_volcanic_tarns": return "carboniferous_volcanic_tarns_crater_water";
            case "jurassic_island_large_scrub":
            case "jurassic_island_large_wet": return "jurassic_island_large_field";
            case "jurassic_creek_desert": return "jurassic_desert";
            case "jurassic_outcrops_edge": return "jurassic_outcrops";
            case "jurassic_beach_forested_island": return "jurassic_island_forested";
            case "triassic_china_trees": return "triassic_china_swamp";
            case "cretaceous_early_austro_antarctic_subalpine_lakes_rim_inner": return "cretaceous_early_austro_antarctic_subalpine_lakes_rim";
            case "triassic_china_lakes": return "triassic_cathay_lakes";
            case "silurian_creek": return "silurian_creek_inland";
            default: return id;
        }
    }
}
