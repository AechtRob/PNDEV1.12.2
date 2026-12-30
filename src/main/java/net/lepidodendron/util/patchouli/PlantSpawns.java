package net.lepidodendron.util.patchouli;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.lepidodendron.util.AcidBathOutputPlants;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.translation.I18n;
import vazkii.patchouli.api.IComponentProcessor;
import vazkii.patchouli.client.book.BookEntry;
import vazkii.patchouli.client.book.BookPage;
import vazkii.patchouli.client.book.gui.GuiBookEntry;
import vazkii.patchouli.client.book.template.BookTemplate;
import vazkii.patchouli.client.book.template.TemplateComponent;
import vazkii.patchouli.client.book.template.component.ComponentImage;

import javax.annotation.Nullable;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PlantSpawns {

    public static final String plantsEmpty = "$(br)No plants occur here";

    @Nullable
    public static String getSpawnList(String imageid, int index) {
        return getSpawnList(imageid, index, index, 2);
    }

    @Nullable
    public static String getSpawnList(String dimid, int from, int to) {
        return getSpawnList(dimid, from, to, 1);
    }

    @Nullable
    public static String getSpawnList(String dimid, int from, int to, int type) {
        //type 1: Names/hyperlink texts
        //type 2: One single icon for this reference, but this is also drawn from the spawn list ordering
        //type 3: One single advancement reference, but this is also drawn from the spawn list ordering

        String plantListFinal = "$(br)";
        String[] plantList = null;
        switch (Integer.parseInt(dimid)) {
            default:
                return plantsEmpty;

            case 0:
                plantList = AcidBathOutputPlants.getPrecambrianCleanedFossilsPlants();
                break;

            case 1:
                plantList = AcidBathOutputPlants.getCambrianCleanedFossilsPlants();
                break;

            case 2:
                plantList = AcidBathOutputPlants.getOrdovicianCleanedFossilsPlants();
                break;

            case 3:
                plantList = AcidBathOutputPlants.getSilurianCleanedFossilsPlants();
                break;

            case 4:
                plantList = AcidBathOutputPlants.getDevonianCleanedFossilsPlants();
                break;

            case 5:
                plantList = PlantBiomeLists.withSmallFungi(AcidBathOutputPlants.getCarboniferousCleanedFossilsPlants());
                break;

            case 6:
                plantList = PlantBiomeLists.withSmallFungi(AcidBathOutputPlants.getPermianCleanedFossilsPlants());
                break;

            case 7:
                plantList = PlantBiomeLists.withSmallFungi(AcidBathOutputPlants.getTriassicCleanedFossilsPlants());
                break;

            case 8:
                plantList = PlantBiomeLists.withSmallFungi(AcidBathOutputPlants.getJurassicCleanedFossilsPlants());
                break;

            case 9:
                plantList = PlantBiomeLists.withSmallFungi(AcidBathOutputPlants.getCretaceousCleanedFossilsPlantsEarly());
                break;

            case 10:
                plantList = PlantBiomeLists.lateCretaceousPlants();
                break;

            case 11:
                plantList = AcidBathOutputPlants.getPaleogeneCleanedFossilsPlants();
                break;

            case 12:
                plantList = AcidBathOutputPlants.getNeogeneCleanedFossilsPlants();
                break;

            case 13:
                plantList = AcidBathOutputPlants.getPleistoceneCleanedFossilsPlants();
                break;
        }

        ObjectArrayList<PPEntry> plantListInterim = getPlantEntries(plantList, true);
        if (!plantListInterim.isEmpty()) {
            Collections.sort(plantListInterim, new Comparator<PPEntry>() {
                @Override
                public int compare(PPEntry s1, PPEntry s2) {
                    return s1.getSortKey().compareToIgnoreCase(s2.getSortKey());
                }
            });

            if (type == 2) {
                //icons:
                if (from < plantListInterim.size()) {
                    String icon = plantListInterim.get(from).getIconPath();
                    // Reuse the block artwork for book entries without separate fossil icons.
                    switch (icon) {
                        case "paleopedia:textures/items/vine_icon.png": return "minecraft:textures/blocks/vine.png";
                        case "paleopedia:textures/items/azure_bluet_icon.png": return "minecraft:textures/blocks/flower_houstonia.png";
                        case "paleopedia:textures/items/fungi_icon.png": return "lepidodendron:textures/blocks/fungus_1.png";
                        default: return icon;
                    }
                }
                else {
                    return "";
                }
            }

            if (to + 1 > plantListInterim.size()) {
                to = plantListInterim.size() - 1;
            }
            if (from + 1 <= plantListInterim.size()) {
                for (int i = from; i <= to; i++) {
                    plantListFinal = plantListFinal + BiomeLifePage.fitLifeLink(plantListInterim.get(i).getEntry()) + "$(br)";
                }
            }
            if (plantListFinal.length() >= 1) {
                return plantListFinal;
            }
            if (from == 0) {
                return plantsEmpty;
            }
        }

        if (from == 0) {
            return plantsEmpty;
        }
        return "";
    }

    // The dimension index and its completion totals must use the same entries.
    // nameOverrides maps both heights of each vanilla fern or grass to one book link.
    public static ObjectArrayList<PPEntry> getPlantEntries(String[] fossils) {
        return getPlantEntries(fossils, false);
    }

    private static ObjectArrayList<PPEntry> getPlantEntries(String[] fossils, boolean bookList) {
        ObjectArrayList<PPEntry> entries = new ObjectArrayList<>();
        for (String fossil : fossils) {
            String icon = getIconPath(fossil);
            String link = bookList ? BiomeLifePage.groupedPlantLink(icon, fossil) : null;
            if (link == null) link = getPlantName(fossil);
            if (link == null) continue;
            int end = link.indexOf(')');
            String sortKey = end < 0 ? link : link.substring(end);
            PPEntry entry = new PPEntry(sortKey, link, icon);
            if (!alreadyInList(entries, entry)) {
                entries.add(entry);
            }
        }
        return entries;
    }

    public static class PPEntry {
        private String sortkey;
        private String entry;
        private String iconpath;

        public PPEntry(String sortkey,String entry, String iconpath){
            this.sortkey = sortkey;
            this.entry = entry;
            this.iconpath = iconpath;
        }

        public String getSortKey() {
            return this.sortkey;
        }

        public String getEntry() {
            return this.entry;
        }

        public String getIconPath() {
            return this.iconpath;
        }
    }

    public static boolean alreadyInList(ObjectArrayList<PlantSpawns.PPEntry> list, PlantSpawns.PPEntry entry) {
        for (PlantSpawns.PPEntry listEntry : list) {
            if (listEntry.getEntry().equalsIgnoreCase(entry.getEntry())) {
                return true;
            }
        }
        return false;
    }

    public static String nameOverrides(String plantStr) {
        if (plantStr.contains("caytoniales")) {
            return "caytoniales";
        }
        if (plantStr.contains("drosera")) {
            return "drosera";
        }
        if (plantStr.contains("isopogon")) {
            return "isopogon";
        }
        if (plantStr.equalsIgnoreCase("small_grass") || plantStr.equalsIgnoreCase("large_grass")) {
            return "grass";
        }
        if (plantStr.equalsIgnoreCase("large_fern")
                || plantStr.equalsIgnoreCase("small_fern")) {
            return "fern";
        }
        if (plantStr.equalsIgnoreCase("sapling")
                || plantStr.equalsIgnoreCase("lepidodendron")) {
            return "lepidodendron";
        }
        if (plantStr.equalsIgnoreCase("magnolia")
                || plantStr.equalsIgnoreCase("magnoliasapling")) {
            return "magnolia";
        }
        if (plantStr.equalsIgnoreCase("glossopteris")
                || plantStr.equalsIgnoreCase("glossopterissapling")) {
            return "glossopteris";
        }
        if (plantStr.equalsIgnoreCase("liriodendron")
                || plantStr.equalsIgnoreCase("liriodendronsapling")) {
            return "liriodendron";
        }
        if (plantStr.equalsIgnoreCase("algal_reef")
                || plantStr.equalsIgnoreCase("algal_reef_sticky")) {
            return "reef_algal";
        }
        if (plantStr.equalsIgnoreCase("green_algae_mat")
                || plantStr.equalsIgnoreCase("green_codium_algae")
                || plantStr.equalsIgnoreCase("green_crusted_algae")
                || plantStr.equalsIgnoreCase("green_leafy_algae")
                || plantStr.equalsIgnoreCase("piled_algae")
                || plantStr.equalsIgnoreCase("stalked_algae")
                || plantStr.equalsIgnoreCase("green_chara_algae")
                || plantStr.equalsIgnoreCase("green_filamentous_algae_item")
                || plantStr.equalsIgnoreCase("green_stemmed_algae")
                || plantStr.equalsIgnoreCase("green_sprouting_algae")
                || plantStr.equalsIgnoreCase("slimy_algae_item")) {
            return  "algae_green";
        }
        if (plantStr.equalsIgnoreCase("red_algae_mat")
                || plantStr.equalsIgnoreCase("red_tufted_algae")
                || plantStr.equalsIgnoreCase("red_leafy_algae")) {
            return "algae_red";
        }
        if (plantStr.equalsIgnoreCase("algae_brown_ascending")
                || plantStr.equalsIgnoreCase("leafy_brown_algae")
                || plantStr.equalsIgnoreCase("stalky_brown_algae")) {
            return "algae_brown";
        }

        return plantStr;
    }

    public static String getIconPath(String plantStr) {
        if (plantStr.equalsIgnoreCase("lepidodendron:pachypteris")) {
            return "paleopedia:textures/items/weichselia_icon.png";
        }
        plantStr = plantStr.replace("_sapling", "");
        plantStr = plantStr.replace("_item", "");
        if (plantStr.indexOf(":") >= 0) {
            plantStr = plantStr.substring(plantStr.indexOf(":") + 1);
        }
        String group = nameOverrides(plantStr);
        // Each alga has its own artwork. getAmendedAdv still groups discoveries.
        plantStr = group.startsWith("algae_") ? getHyperlink(plantStr) : group;
        return "paleopedia:textures/items/" + plantStr + "_icon.png";
    }

   public static String getPlantName(String plantStr) {
       String tmpName;
       if (plantStr.equalsIgnoreCase("lepidodendron:pachypteris")) {
           // The unsuffixed legacy block is Weichselia. Pachypteris uses pachypteris_sapling.
           plantStr = "weichselia";
           tmpName = I18n.translateToLocal("tile.pf_weichselia.name");
       }
       else {
           plantStr = plantStr.replace("_sapling", "");
           if (plantStr.indexOf(":") >= 0) {
               plantStr = plantStr.substring(plantStr.indexOf(":") + 1);
           }
           // Algae share advancements but each kind has its own entry.
           String group = nameOverrides(plantStr);
           if (!group.startsWith("algae_") && !group.equals("isopogon") && !group.equals("caytoniales")) plantStr = group;

           if (plantStr.equals("matonia_large")) plantStr = "matonia";
           String endName = plantStr;
           boolean flag = false;
           //Simple translations here. First we try as a block:
           tmpName = I18n.translateToLocal((plantStr.equals("caytoniales") ? "tile.pf_" : "icon.pf_") + plantStr + ".name");
           if (!tmpName.equalsIgnoreCase("icon.pf_" + plantStr + ".name")) {
               flag = true;
           }
           if (!flag) {
               tmpName = I18n.translateToLocal("item.pf_" + plantStr + ".name");
               if (!tmpName.equalsIgnoreCase("item.pf_" + plantStr + ".name")) {
                   flag = true;
               }
           }
           if (!flag) {
               tmpName = I18n.translateToLocal("tile.pf_" + plantStr + ".name");
               if (!tmpName.equalsIgnoreCase("tile.pf_" + plantStr + ".name")) {
                   flag = true;
               }
           }
            if (!flag) {
               if ("tsuga".equals(plantStr)) tmpName = "Tsuga";
               else return endName;
            }
        }

        return "$(l:plants/" + getHyperlink(plantStr)  + ")" + tmpName + "$(/l)";

   }

    public static String getHyperlink(String plantStr) {
        switch (plantStr) {
            case "acacia":
            case "birch":
            case "dark_oak":
            case "jungle":
            case "spruce":
                return plantStr + "_sapling";
        }
        if (plantStr.equalsIgnoreCase("grass") || plantStr.equalsIgnoreCase("fern")) {
            return "small_" + plantStr;
        }
        if (plantStr.equalsIgnoreCase("red_algae_mat")) return "algae_red";
        if (plantStr.equalsIgnoreCase("green_algae_mat")) {
            return "algae_green";
        }

        plantStr = plantStr.replace("_item", "");
        return plantStr;
    }

    public static void refreshForRender(int pageNumber, IComponentProcessor processor, GuiScreen parent) {

        try { //Reflection :/
            Field field = BookEntry.class.getDeclaredField("realPages");
            field.setAccessible(true);
            List<BookPage> pagesAll = (List<BookPage>)field.get(((GuiBookEntry) parent).getEntry());

            BookPage page = pagesAll.get(pageNumber);
            field = page.getClass().getDeclaredField("template");
            field.setAccessible(true);
            BookTemplate booktemplate = (BookTemplate) field.get(page);

            field = booktemplate.getClass().getDeclaredField("components");
            field.setAccessible(true);
            List<TemplateComponent> bookcomponents = (List<TemplateComponent>) field.get(booktemplate);

            field = TemplateComponent.class.getDeclaredField("negateAdvancement");
            field.setAccessible(true);

            for (int i = 1; i <= 15; i++) {
                String advStr = ((ComponentImage) bookcomponents.get(i)).image;
                advStr = advStr.replace("paleopedia:textures/items/", "");
                advStr = advStr.replace("_icon.png", "");
                advStr = "lepidodendron:pf_adv_book_" + getAmendedAdv(advStr);;
                bookcomponents.get(i + 15).advancement = advStr;
                bookcomponents.get(i + 30).advancement = advStr;
                field.setBoolean(bookcomponents.get(i + 30), true);
            }

        }
        catch(Exception e){
            //Do nothing
        }
    }

    public static String getAmendedAdv(String string) {
        switch (string) {
            case "minecraft:textures/blocks/vine.png": return "vine";
            case "minecraft:textures/blocks/flower_houstonia.png": return "azure_bluet";
            case "lepidodendron:textures/blocks/fungus_1.png": return "fungi";
        }
        if (string.equalsIgnoreCase("sea_grass")) {
            return "seagrass";
        }
        if (string.equalsIgnoreCase("seaweed")) {
            return "algae_green";
        }
        if (string.equalsIgnoreCase("macrocystis_kelp")
                || string.equalsIgnoreCase("nereocystis_kelp")) {
            return "kelp";
        }
        if (string.equalsIgnoreCase("green_algae_mat")
                || string.equalsIgnoreCase("green_codium_algae")
                || string.equalsIgnoreCase("green_crusted_algae")
                || string.equalsIgnoreCase("green_leafy_algae")
                || string.equalsIgnoreCase("piled_algae")
                || string.equalsIgnoreCase("stalked_algae")
                || string.equalsIgnoreCase("green_chara_algae")
                || string.equalsIgnoreCase("green_filamentous_algae")
                || string.equalsIgnoreCase("green_filamentous_algae_item")
                || string.equalsIgnoreCase("green_stemmed_algae")
                || string.equalsIgnoreCase("green_sprouting_algae")
                || string.equalsIgnoreCase("slimy_algae")
                || string.equalsIgnoreCase("slimy_algae_item")) {
            string = "algae_green";
        }
        if (string.equalsIgnoreCase("red_algae_mat")
                || string.equalsIgnoreCase("red_tufted_algae")
                || string.equalsIgnoreCase("red_leafy_algae")) {
            string = "algae_red";
        }
        if (string.equalsIgnoreCase("algae_brown_ascending")
                || string.equalsIgnoreCase("leafy_brown_algae")
                || string.equalsIgnoreCase("stalky_brown_algae")) {
            string = "algae_brown";
        }
        if (string.equalsIgnoreCase("algal_reef")) {
            string = "reef_algal";
        }
        if (string.contains("sphenophyllales")) {
            string = "sphenophyllales";
        }
        if (string.contains("matonia")) {
            string = "matonia";
        }
        return string;
    }

}
