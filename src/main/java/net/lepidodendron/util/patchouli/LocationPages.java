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
    private String dimensionLife, dimid;
    private EntityLists.PrecambrianEon precambrianEon;
    private String mob, subject, biome, registry, heading, lifeGroup, minecraftSection;
    private boolean chinese;

    String mobId() { return mob; }
    private Map<String, String> lifeBiomes;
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
        if (dimensionLife != null) {
            DimensionLife.paginate(dimensionLife, dimid, data -> append(pages, data));
            return;
        }
        if ("plants".equals(minecraftSection)) {
            appendRows(pages, heading, PlantBiomeLists.vanillaEntries(), BIOME_UNKNOWN);
            return;
        }
        if ("biomes".equals(minecraftSection)) {
            appendMinecraftBiomes(pages);
            return;
        }
        if (biomeIndex != null) {
            appendBiomeIndex(pages);
            return;
        }
        if (precambrianEon != null) {
            Set<String> ids = new LinkedHashSet<>();
            collectMobileEntries(DimensionSpawns.entries(EntityLists.precambrianMobs(precambrianEon)), ids);
            appendRows(pages, heading, ids, DimensionSpawns.spawnsEmpty);
            return;
        }
        if (lifeBiomes != null) {
            appendEonLife(pages);
            return;
        }
        if (biome != null) {
            appendLife(pages, "Flora, Fungi, etc.", "plants/", "No flora or fungi listed here.");
            Set<String> mobile = new LinkedHashSet<>();
            boolean present = collectMobile(registry, mobile);
            appendRows(pages, "Mobile Creatures", mobile,
                    !present ? BiomeSpawns.biomeMissing : BiomeSpawns.spawnsEmpty);
            appendLife(pages, "Static Creatures:", "statics/", "No static creatures listed here.");
            return;
        }

        if (subject != null && net.lepidodendron.util.MinecraftLifeConfig.conditional(subject) && !pages.isEmpty()) {
            updatePresentRange(pages.get(0));
        }
        Map<String, Map<String, String>> sections = new TreeMap<>();
        Index index = index();
        for (Place place : index.places) {
            if (mob != null) {
                if (!SpawnLocations.spawnsHere(mob, place.id, place.spawns)) continue;
            } else if (!PlantBiomeLists.entriesFor(place.path).contains(subject)) continue;
            add(sections, place, false);
        }
        String entryPath = owner.getResource().getPath();
        for (String id : index.minecraft.locations.getOrDefault(entryPath, Collections.emptySet())) {
            Place place = index.byId.get(id);
            String dimension = minecraftHeading(place);
            sections.computeIfAbsent(dimension, key -> new TreeMap<>(String.CASE_INSENSITIVE_ORDER))
                    .put(place.biome.getBiomeName(), MinecraftBiomes.link(id));
        }
        if (mob != null) {
            for (String rule : LepidodendronConfig.mobSpawnBespoke) {
                String[] fields = rule.trim().split(":", 3);
                if (fields.length != 3 || !SpawnLocations.matchesSpawn(mob, fields[2])) continue;
                Place extra = index.byId.get((fields[0] + ":" + fields[1]).toLowerCase(Locale.ROOT));
                if (extra != null && !extra.path.isEmpty() && !index.minecraft.life.containsKey(extra.id)) add(sections, extra, true);
            }
        }
        if (sections.isEmpty() && entryPath.startsWith("fantasy/")) return;
        if (sections.isEmpty()) text(pages, "Biomes", BIOME_UNKNOWN);
        for (Map.Entry<String, Map<String, String>> section : sections.entrySet()) {
            appendBiomeNames(pages, section.getKey().substring(3), section.getValue(), false);
        }
    }

    // Patchouli 1.12 stores quest text privately and creates its renderer on display.
    private void updatePresentRange(BookPage page) {
        if (!(page instanceof vazkii.patchouli.client.book.page.PageQuest)) return;
        try {
            Field field = vazkii.patchouli.client.book.page.abstr.PageWithText.class.getDeclaredField("text");
            field.setAccessible(true);
            String text = (String) field.get(page);
            if (text != null) field.set(page, text.replaceFirst("Pleistocene (?:\\[ - present\\]|- present)",
                    "Pleistocene" + PlantBiomeLists.present(subject)));
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot update Patchouli temporal range for " + subject, e);
        }
    }

    private boolean collectMobile(String registry, Set<String> mobile) {
        Biome installed = ForgeRegistries.BIOMES.getValue(new ResourceLocation(registry));
        if (installed != null) {
            collectMobileEntries(BiomeSpawns.entries(registry, installed, index().mobNames), mobile);
        }
        return installed != null;
    }

    private static void collectMobileEntries(List<DimensionSpawns.PPEntry> entries, Set<String> mobile) {
        for (DimensionSpawns.PPEntry row : entries) {
            String link = row.getEntry();
            int end = link.indexOf(')');
            if (link.startsWith("$(l:mobs/") && end > 4) mobile.add(link.substring(4, end));
        }
    }

    private static String minecraftHeading(Place place) {
        if (BiomeDictionary.hasType(place.biome, BiomeDictionary.Type.NETHER)) return "97 Nether";
        if (BiomeDictionary.hasType(place.biome, BiomeDictionary.Type.END)) return "98 The End";
        return "96 Overworld";
    }

    private void appendMinecraftBiomes(List<BookPage> pages) {
        Index index = index();
        Map<String, Map<String, String>> groups = new TreeMap<>();
        for (String id : index.minecraft.life.keySet()) {
            Place place = index.byId.get(id);
            String name = place.biome.getBiomeName();
            Map<String, String> group = groups.computeIfAbsent(minecraftHeading(place),
                    key -> new TreeMap<>(String.CASE_INSENSITIVE_ORDER));
            if (group.containsKey(name)) name += " (" + id + ")";
            group.put(name, MinecraftBiomes.link(id));
        }
        for (Map.Entry<String, Map<String, String>> group : groups.entrySet()) {
            String title = group.getKey().substring(3);
            if (chinese) title = title.equals("Nether") ? "下界" : title.equals("The End") ? "末地" : "主世界";
            appendBiomeNames(pages, title, group.getValue(), false);
        }
        for (Map<String, String> group : groups.values()) {
            for (Map.Entry<String, String> row : group.entrySet()) {
                String anchor = row.getValue().substring(row.getValue().indexOf('#') + 1);
                Set<String> ids = index.minecraft.life.get(anchor.replaceFirst("/", ":"));
                JsonObject intro = new JsonObject();
                intro.addProperty("type", "text");
                intro.addProperty("anchor", anchor);
                intro.addProperty("title", chinese ? "生物群系" : "Biome");
                intro.addProperty("text", "$(l)" + row.getKey() + "$()$(br2)$(l:" + MinecraftBiomes.ENTRY + ")"
                        + (chinese ? "返回生物群系列表" : "Back to Minecraft Biomes") + "$(/l)");
                append(pages, intro);
                Set<String> plants = new LinkedHashSet<>(), mobile = new LinkedHashSet<>(), statics = new LinkedHashSet<>();
                for (String path : ids) {
                    if (path.startsWith("plants/")) plants.add(path);
                    else if (path.startsWith("statics/")) statics.add(path);
                    else mobile.add(path);
                }
                appendRows(pages, chinese ? "植物、真菌等" : "Flora, Fungi, etc.", plants,
                        chinese ? "未列出植物或真菌。" : "No flora or fungi listed here.");
                appendRows(pages, chinese ? "活动生物" : "Mobile Creatures", mobile,
                        chinese ? "未列出活动生物。" : "No mobile creatures listed here.");
                appendRows(pages, chinese ? "固着生物" : "Static Creatures", statics,
                        chinese ? "未列出固着生物。" : "No static creatures listed here.");
            }
        }
    }

    private void appendEonLife(List<BookPage> pages) {
        Set<String> ids = new LinkedHashSet<>();
        boolean installed = false;
        boolean mobile = "mobs".equals(lifeGroup);
        // Use the same entry paths and registry IDs as the individual biome pages.
        for (Map.Entry<String, String> location : lifeBiomes.entrySet()) {
            if (mobile) {
                installed |= collectMobile(location.getValue(), ids);
            } else {
                for (String id : PlantBiomeLists.entriesFor(location.getKey())) {
                    if (id.startsWith(lifeGroup + "/")) ids.add(id);
                }
            }
        }
        String empty = mobile ? (installed ? BiomeSpawns.spawnsEmpty : BiomeSpawns.biomeMissing)
                : "plants".equals(lifeGroup) ? "No flora or fungi listed here." : "No static creatures listed here.";
        appendRows(pages, heading, ids, empty);
    }

    private void appendBiomeIndex(List<BookPage> pages) {
        if (biomeIndex.isEmpty()) {
            text(pages, heading, BIOME_UNKNOWN);
            return;
        }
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
        BookEntry link = path.isEmpty() || path.startsWith(PREFIX) ? null : lookup(path);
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
        if (cached == null || cached.first != first) cached = new Index(first, book.contents.entries);
        return cached;
    }

    private static class Index {
        final BookEntry first;
        final List<Place> places = new ArrayList<>();
        final Map<String, String[]> mobNames = new HashMap<>();
        final Map<String, Place> byId = new HashMap<>();

        final MinecraftBiomes minecraft;

        Index(BookEntry first, Map<ResourceLocation, BookEntry> entries) {
            minecraft = new MinecraftBiomes(entries);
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
            // Match variants to their shared biome advancement. Keep dedicated pages distinct.
            case "archean_beach": return "archean_tide_pools";
            case "cambrian_estuary_helper": return "cambrian_estuary";
            case "cambrian_foreshore_dry": return "cambrian_foreshore";
            case "carboniferous_creek_cold_savanna": return "carboniferous_cold_savanna";
            case "carboniferous_creek_polar": return "carboniferous_polar_lakes";
            case "carboniferous_estuary_helper": return "carboniferous_estuary";
            case "carboniferous_hills_edge": return "carboniferous_hills";
            case "carboniferous_polar_desert_edge": return "carboniferous_polar_desert";
            case "carboniferous_swamp_flat":
            case "carboniferous_swamp_hills":
            case "carboniferous_swamp_river_border": return "carboniferous_swamp";
            case "carboniferous_volcanic_tarns":
            case "carboniferous_volcanic_tarns_ash":
            case "carboniferous_volcanic_tarns_crater": return "carboniferous_volcanic_tarns_crater_water";
            case "cretaceous_early_africa_peaks":
            case "cretaceous_early_africa_pinnacles": return "cretaceous_early_africa";
            case "cretaceous_early_creek_africa_savanna": return "cretaceous_early_africa_savanna";
            case "cretaceous_early_africa_savanna_hole_centre": return "cretaceous_early_africa_savanna_hole";
            case "cretaceous_early_creek_africa_swamp": return "cretaceous_early_africa_swamp_open";
            case "cretaceous_early_creek_boggy_glades": return "cretaceous_early_asia";
            case "cretaceous_early_creek_asia_drooping_swamp": return "cretaceous_early_asia_drooping_swamp";
            case "cretaceous_early_asia_phyrgana_lake":
            case "cretaceous_early_creek_asia_phyrgana": return "cretaceous_early_asia_phyrgana";
            case "cretaceous_early_australia_antarctica_creek":
            case "cretaceous_early_australia_antarctica_lakes":
            case "cretaceous_early_australia_antarctica_lakes_edge": return "cretaceous_early_australia_antarctica";
            case "cretaceous_early_creek_australia_antarctica_paddock": return "cretaceous_early_australia_antarctica_paddock";
            case "cretaceous_early_austro_antarctic_coastal_dunes":
            case "cretaceous_early_creek_austro_antarctic_coastal":
            case "cretaceous_early_creek_austro_antarctic_coastal_cliffs": return "cretaceous_early_austro_antarctic_coastal";
            case "cretaceous_early_austro_antarctic_coastal_cliffs_noroost": return "cretaceous_early_austro_antarctic_coastal_cliffs";
            case "cretaceous_early_creek_austro_antarctic_rainforest": return "cretaceous_early_austro_antarctic_rainforest";
            case "cretaceous_early_austro_antarctic_subalpine_lakes_rim_inner":
            case "cretaceous_early_austro_antarctic_subalpine_lakes_rim_outer": return "cretaceous_early_austro_antarctic_subalpine_lakes_rim";
            case "cretaceous_early_creek_banded_desert": return "cretaceous_early_banded_desert";
            case "cretaceous_early_creek_beach_africa": return "cretaceous_early_beach_africa";
            case "cretaceous_early_creek_beach_asia": return "cretaceous_early_beach_asia";
            case "cretaceous_early_creek_beach_asia_craggy": return "cretaceous_early_beach_asia_craggy";
            case "cretaceous_early_creek_beach_asia_marsh": return "cretaceous_early_beach_asia_marsh";
            case "cretaceous_early_creek_beach_australia_antarctica": return "cretaceous_early_beach_australia_antarctica";
            case "cretaceous_early_creek_beach_australia_antarctica_inland_sea": return "cretaceous_early_beach_australia_antarctica_inland_sea";
            case "cretaceous_early_creek_beach_australia_antarctica_muddy": return "cretaceous_early_beach_australia_antarctica_muddy";
            case "cretaceous_early_creek_beach_europe_dry": return "cretaceous_early_beach_europe_dry";
            case "cretaceous_early_creek_beach_europe_ferny": return "cretaceous_early_beach_europe_ferny";
            case "cretaceous_early_creek_beach_europe_swamp": return "cretaceous_early_beach_europe_swamp";
            case "cretaceous_early_creek_beach_namerica_cove": return "cretaceous_early_beach_namerica_cove";
            case "cretaceous_early_beach_afroamerica_red": return "cretaceous_early_creek_beach_afroamerica_red";
            case "cretaceous_early_ocean_shore_tethys_europe": return "cretaceous_early_europe";
            case "cretaceous_early_creek_europe_field": return "cretaceous_early_europe_field";
            case "cretaceous_early_creek_europe_field_copse": return "cretaceous_early_europe_field_copse";
            case "cretaceous_early_creek_europe_maquis": return "cretaceous_early_europe_maquis";
            case "cretaceous_early_europe_swamp_lakes_edge": return "cretaceous_early_europe_swamp_lakes";
            case "cretaceous_early_creek_north_america_braided": return "cretaceous_early_namerica";
            case "cretaceous_early_creek_namerica_shrubland": return "cretaceous_early_namerica_shrubland";
            case "cretaceous_early_creek_namerica_shrubland_copse": return "cretaceous_early_namerica_shrubland_copse";
            case "cretaceous_early_ocean_transition": return "cretaceous_early_ocean";
            case "cretaceous_early_ocean_crags_noroost": return "cretaceous_early_ocean_crags";
            case "cretaceous_early_creek_refugium": return "cretaceous_early_refugium";
            case "cretaceous_early_creek_south_america_desert":
            case "cretaceous_early_samerica_desert_low":
            case "cretaceous_early_samerica_desert_spikes": return "cretaceous_early_samerica";
            case "cretaceous_early_creek_samerica_arid": return "cretaceous_early_samerica_arid";
            case "cretaceous_early_creek_samerica_flats":
            case "cretaceous_early_creek_samerica_flats_stream": return "cretaceous_early_samerica_flats";
            case "cretaceous_early_creek_samerica_sandy_desert": return "cretaceous_early_samerica_sandy_desert";
            case "cretaceous_early_creek_shrubland":
            case "cretaceous_early_shrubland_dunes": return "cretaceous_early_shrubland";
            case "cretaceous_early_south_america_creek_wide_rift": return "cretaceous_early_south_america_creek_wide_centre";
            case "cretaceous_early_creek_south_america_patagonia": return "cretaceous_early_south_america_patagonia";
            case "cryogenian_beach": return "cryogenian_ocean";
            case "devonian_creek_aztec":
            case "devonian_creek_aztec_shallow": return "devonian_aztec";
            case "devonian_creek_coastal":
            case "devonian_forest": return "devonian_beach";
            case "devonian_creek_brackish": return "devonian_brackish";
            case "devonian_conulariid_land": return "devonian_conulariid";
            case "devonian_creek_floodplain": return "devonian_floodplain";
            case "devonian_creek_gilboa": return "devonian_gilboa";
            case "devonian_creek_forest": return "devonian_hills";
            case "devonian_hypersaline_sinkhole_transition": return "devonian_hypersaline_sinkhole";
            case "devonian_lagoon_helper": return "devonian_lagoon";
            case "devonian_creek_lycopsid_spinney": return "devonian_lycopsid_spinney";
            case "devonian_creek_meadow": return "devonian_meadow";
            case "devonian_mountains_early": return "devonian_mountains";
            case "devonian_reef_transition": return "devonian_reef";
            case "devonian_creek_savanna": return "devonian_savanna";
            case "devonian_creek_swamp": return "devonian_swamp";
            case "devonian_creek_vale":
            case "devonian_vale_edge": return "devonian_vale";
            case "hadean_smelts_helper": return "hadean_smelts";
            case "jurassic_desert_rim_desert_side":
            case "jurassic_desert_rim_helper": return "jurassic_desert_rim";
            case "jurassic_beach_forested_island": return "jurassic_island_forested";
            case "jurassic_island_large_creek":
            case "jurassic_island_large_scrub":
            case "jurassic_island_large_wet": return "jurassic_island_large_field";
            case "jurassic_island_sandy_forest": return "jurassic_island_sandy";
            case "jurassic_island_sandy_white_edge": return "jurassic_island_sandy_white";
            case "jurassic_lake_shore": return "jurassic_lakes";
            case "jurassic_mire_helper":
            case "jurassic_mire_lakes": return "jurassic_mire";
            case "jurassic_mudflats_helper": return "jurassic_mudflats";
            case "jurassic_mudflats_estuary_flat":
            case "jurassic_mudflats_estuary_helper": return "jurassic_mudflats_estuary";
            case "jurassic_outcrops_edge": return "jurassic_outcrops";
            case "jurassic_southern_taiga_basalt": return "jurassic_southern_taiga";
            case "mesoproterozoic_beach": return "mesoproterozoic_carpet";
            case "ordovician_lagoon_helper": return "ordovician_lagoon";
            case "ordovician_land_flat": return "ordovician_land";
            case "paleoproterozoic_beach": return "paleoproterozoic_shallows";
            case "permian_creek_arid": return "permian_arid_lands";
            case "permian_creek_arid_lands_lush": return "permian_arid_lands_lush";
            case "permian_creek_coastal": return "permian_beach";
            case "permian_cold_glossopteris_forest_craggy":
            case "permian_creek_cold_glossopteris": return "permian_cold_glossopteris_forest_light";
            case "permian_cold_glossopteris_forest":
            case "permian_creek_cold_glossopteris_foggy": return "permian_cold_glossopteris_swamp";
            case "permian_creek_desert": return "permian_desert";
            case "permian_floodbasalt_edge": return "permian_floodbasalt";
            case "permian_creek_highlands": return "permian_highlands";
            case "permian_creek_lowlands": return "permian_lowlands";
            case "permian_creek_lowlands_floodplain":
            case "permian_lowlands_floodplain_lake": return "permian_lowlands_floodplain";
            case "permian_creek_lowlands_floodplain_brake": return "permian_lowlands_floodplain_brake";
            case "permian_creek_lowlands_forest": return "permian_lowlands_forest";
            case "permian_creek_stony":
            case "permian_stony_depression_rim":
            case "permian_stony_plains_spikes": return "permian_stony_plains";
            case "permian_creek_temperate_glossopteris": return "permian_temperate_glossopteris";
            case "permian_creek_wetlands_fern_copse":
            case "permian_wetlands_fern_copse_lakes": return "permian_wetlands_fern_copse";
            case "permian_wooded_atoll_rim": return "permian_wooded_atoll";
            case "ediacaran_beach": return "precambrian_sea";
            case "silurian_creek_coastal": return "silurian_beach";
            case "silurian_creek":
            case "silurian_creek_cooksonia":
            case "silurian_creek_sands":
            case "silurian_creek_silty_swamp": return "silurian_creek_inland";
            case "silurian_lagoon_helper": return "silurian_lagoon";
            case "silurian_sea_shore_helper": return "silurian_sea_shore";
            case "triassic_creek_coastal": return "triassic_beach";
            case "triassic_china_lakes": return "triassic_cathay_lakes";
            case "triassic_china_trees": return "triassic_china_swamp";
            case "triassic_creek_chinle_flats": return "triassic_chinle_flats";
            case "triassic_creek_delta_flats": return "triassic_delta_flats";
            case "triassic_creek_desert":
            case "triassic_desert_plateau_broken":
            case "triassic_desert_plateau_canyons": return "triassic_desert_plateau";
            case "triassic_creek_estuary": return "triassic_estuary";
            case "triassic_creek_flooded_forest":
            case "triassic_flooded_forest_dense": return "triassic_flooded_forest";
            case "triassic_creek_gondwanan_forest":
            case "triassic_gondwanan_forest_crags":
            case "triassic_gondwanan_forest_hills": return "triassic_gondwanan_forest";
            case "triassic_gondwanan_forest_clearing_lake": return "triassic_gondwanan_forest_clearing";
            case "triassic_creek_gondwanan_plain":
            case "triassic_gondwanan_plain_flat": return "triassic_gondwanan_plain";
            case "triassic_creek_horsetails": return "triassic_horsetails";
            case "triassic_creek_karoo_forest": return "triassic_karoo_forest";
            case "triassic_creek_karoo_swamp":
            case "triassic_karoo_swamp_open": return "triassic_karoo_swamp";
            case "triassic_creek_lossiemouth": return "triassic_lossiemouth";
            case "triassic_creek":
            case "triassic_riverbank_forest": return "triassic_riverbank";
            case "triassic_creek_warm_lakeland": return "triassic_warm_lakeland";
            case "triassic_creek_warm_volcanic_hills":
            case "triassic_creek_warm_volcanic_hills_valley": return "triassic_warm_volcanic_hills_valley";
            case "triassic_creek_woodland": return "triassic_woodland";
            case "triassic_creek_woodland_field": return "triassic_woodland_field";
            case "triassic_woodland_polje_edge": return "triassic_woodland_polje";
            case "triassic_creek_xeric":
            case "triassic_xeric_scrubland":
            case "triassic_xeric_scrubland_lakes": return "triassic_xeric_forest";
            default: return id;
        }
    }
}
