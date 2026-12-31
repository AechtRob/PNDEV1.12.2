package net.lepidodendron.util.patchouli;

import com.google.gson.JsonObject;
import vazkii.patchouli.api.IComponentProcessor;
import vazkii.patchouli.api.IVariableProvider;
import vazkii.patchouli.client.base.ClientAdvancements;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;

/** Dimension life lists keep the original headed and continuation layouts. */
public class DimensionLife implements IComponentProcessor {
    interface Row {
        String getEntry();
        String getIconPath();
    }

    static void paginate(String section, String dimid, Consumer<JsonObject> append) {
        switch (section) {
            case "mobile":
                pages(section, DimensionSpawns.entries(dimid), DimensionSpawns.spawnsEmpty,
                        DimensionSpawns::getAmendedAdv, append);
                break;
            case "plants":
                pages(section, PlantSpawns.entries(dimid), PlantSpawns.plantsEmpty,
                        PlantSpawns::getAmendedAdv, append);
                break;
            case "statics":
                pages(section, StaticSpawns.entries(dimid), StaticSpawns.staticsEmpty,
                        StaticSpawns::getAmendedAdv, append);
                break;
            default:
                throw new IllegalArgumentException("Unknown dimension life list " + section);
        }
    }

    static void pages(String section, List<? extends Row> rows, String empty,
                      UnaryOperator<String> advancement, Consumer<JsonObject> append) {
        int start = 0;
        do {
            boolean first = start == 0;
            int end = Math.min(rows.size(), start + (first ? 14 : 15));
            JsonObject page = new JsonObject();
            page.addProperty("type", "lepidodendron:dimension_life_" + (first ? section : "continued"));
            StringBuilder text = new StringBuilder("$(br)");
            for (int i = start; i < end; i++) {
                Row row = rows.get(i);
                String link = row.getEntry();
                text.append("mobile".equals(section) ? link : BiomeLifePage.fitLifeLink(link)).append("$(br)");
                String icon = row.getIconPath();
                if ("plants".equals(section)) icon = PlantSpawns.bookIcon(icon);
                String key = icon.replace("paleopedia:textures/items/", "").replace("_icon.png", "");
                int slot = i - start;
                page.addProperty("imageid" + slot, icon);
                page.addProperty("adv" + slot, "lepidodendron:pf_adv_book_" + advancement.apply(key));
            }
            page.addProperty("list", rows.isEmpty() ? empty : text.toString());
            append.accept(page);
            start = end;
        } while (start < rows.size());
    }

    private IVariableProvider<String> variables;

    @Override
    public void setup(IVariableProvider<String> variables) {
        this.variables = variables;
    }

    @Override
    public String process(String key) {
        return variables.has(key) ? variables.get(key) : "";
    }

    @Override
    public boolean allowRender(String group) {
        // Patchouli checks visibility again when the page is displayed.
        boolean tick = group.startsWith("tick");
        String key = "adv" + group.substring(tick ? 4 : 5);
        return variables.has(key) && ClientAdvancements.hasDone(variables.get(key)) == tick;
    }
}
