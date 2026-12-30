package net.lepidodendron.util.patchouli;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import vazkii.patchouli.api.IComponentProcessor;
import vazkii.patchouli.api.IComponentRenderContext;
import vazkii.patchouli.api.ICustomComponent;
import vazkii.patchouli.api.IVariableProvider;
import vazkii.patchouli.client.base.ClientAdvancements;
import vazkii.patchouli.client.book.BookEntry;
import vazkii.patchouli.client.book.BookPage;
import vazkii.patchouli.client.book.gui.GuiBookEntry;
import vazkii.patchouli.common.book.BookRegistry;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class BiomeLifePage implements IComponentProcessor {
    private static final ResourceLocation BOOK = new ResourceLocation("lepidodendron", "paleopedia");
    static final int ROWS = 14;
    private List<String> rows;
    private String title;
    private final String[] triggers = new String[ROWS];

    private static BookEntry entry(String path) {
        return BookRegistry.INSTANCE.books.get(BOOK).contents.entries.get(new ResourceLocation("lepidodendron", path));
    }

    @Override
    public void setup(IVariableProvider<String> vars) {
        title = vars.get("heading");
        rows = Arrays.asList(vars.get("ids").split(","));
    }

    @Override
    public String process(String key) {
        if ("title".equals(key)) return title;
        if (!key.startsWith("link")) return key;
        int i = Integer.parseInt(key.substring(4));
        if (i >= rows.size()) return "";
        String path = rows.get(i);
        return lifeLink(path, entry(path));
    }

    // Use the same group-first entry names on the dimension and biome lists.
    static String groupedPlantLink(String icon, String fossil) {
        String id = icon.substring("paleopedia:textures/items/".length(), icon.length() - "_icon.png".length());
        if (id.indexOf(':') >= 0) return null;
        // Both Caytoniales share an icon but have separate book entries.
        if ("caytoniales".equals(id) && "lepidodendron:caytoniales_2".equals(fossil)) id = "caytoniales_2";
        String path = "plants/" + id;
        BookEntry plant = entry(path);
        if (plant == null) return null;
        String name = plant.getName();
        if ("vine".equals(id) || "azure_bluet".equals(id) || "fungi".equals(id)) {
            return "$(l:" + path + ")" + name + "$(/l)";
        }
        if (!(name.startsWith("Algae, ") || name.startsWith("Araucaria, ") || name.startsWith("Reef, ") || name.startsWith("Fern, ") || name.startsWith("Treefern, ")
                || name.startsWith("Gigantopterid, ") || name.startsWith("Pine, ") || name.startsWith("Rose, ") || name.startsWith("Caytoniales, ")
                || name.startsWith("Cypress, ") || name.startsWith("Sphenophyllales, ") || name.startsWith("Horsetail, ") || name.startsWith("Cycad, ") || name.startsWith("Equisetites, "))) return null;
        return "$(l:" + path + ")" + name + "$(/l)";
    }

    static String groupedStaticLink(String icon) {
        String id = icon.substring("paleopedia:textures/items/".length(), icon.length() - "_icon.png".length());
        if (!(id.equals("coral") || id.startsWith("bivalve_") || id.startsWith("brachiopod_") || id.startsWith("reef_"))) return null;
        String path = "statics/" + StaticSpawns.getHyperlink(id);
        BookEntry target = entry(path);
        if (target == null) return null;
        String name = target.getName();
        if (!(name.startsWith("Coral, ") || name.startsWith("Rudist, ") || name.startsWith("Bivalve, ") || name.startsWith("Brachiopod, ") || name.startsWith("Reef, "))) return null;
        return "$(l:" + path + ")" + name + "$(/l)";
    }

    static String fitLifeLink(String link) {
        if (!link.startsWith("$(l:plants/") && !link.startsWith("$(l:statics/")) return link;
        String path = link.substring(4, link.indexOf(')'));
        BookEntry target = entry(path);
        if (target == null || !link.equals("$(l:" + path + ")" + target.getName() + "$(/l)")) return link;
        return lifeLink(path, target);
    }

    private static String lifeLink(String path, BookEntry target) {
        String name = target.getName().trim();
        FontRenderer font = Minecraft.getMinecraft().fontRenderer;
        boolean unicode = font.getUnicodeFlag();
        try {
            if (!target.getBook().useBlockyFont) font.setUnicodeFlag(true);
            if (font.getStringWidth(name) > 98) {
                name = font.trimStringToWidth(name, 98 - font.getStringWidth("...")) + "...";
            }
        } finally {
            font.setUnicodeFlag(unicode);
        }
        return "$(l:" + path + ")" + name + "$(/l)";
    }

    private static boolean trackedBlock(String block) {
        int colon = block.indexOf(':');
        String namespace = colon < 0 ? "minecraft" : block.substring(0, colon);
        return "minecraft".equals(namespace) || "lepidodendron".equals(namespace);
    }

    private static boolean tracksPlant(BookEntry target, JsonObject quest) {
        // Mixed-mod previews can identify the actual plant on the first page.
        if (quest.has("plant")) return trackedBlock(quest.get("plant").getAsString());
        for (BookPage page : target.getPages()) {
            JsonObject data = page.sourceObject;
            if (data == null || !data.has("multiblock") || !data.get("multiblock").isJsonObject()) continue;
            JsonObject mapping = data.getAsJsonObject("multiblock").getAsJsonObject("mapping");
            if (mapping == null) continue;
            boolean found = false;
            for (Map.Entry<String, JsonElement> part : mapping.entrySet()) {
                if (!part.getValue().isJsonPrimitive()) continue;
                String block = part.getValue().getAsString().trim();
                if (!trackedBlock(block)) return false;
                if (!"AIR".equals(block) && !"minecraft:air".equals(block)
                        && !"minecraft:water".equals(block)) found = true;
            }
            if (found) return true;
        }
        return false;
    }

    @Override
    public boolean allowRender(String group) {
        int i = Integer.parseInt(group.substring(1));
        if (i >= rows.size()) return false;
        // Read the entry's quest trigger, including shared advancements such as algae.
        if (triggers[i] == null) {
            BookEntry target = entry(rows.get(i));
            if (target == null || target.getPages().isEmpty()) return false;
            JsonObject quest = target.getPages().get(0).sourceObject;
            if (!quest.has("trigger")) return false;
            String trigger = quest.get("trigger").getAsString();
            if (rows.get(i).startsWith("plants/") && !tracksPlant(target, quest)) return false;
            triggers[i] = trigger;
        }
        return (group.charAt(0) == 't') == ClientAdvancements.hasDone(triggers[i]);
    }

    public static class Icons implements ICustomComponent {
        private transient int page;
        private transient List<String> ids;

        @Override
        public void build(int x, int y, int page) {
            this.page = page;
        }

        @Override
        public void onDisplayed(IComponentRenderContext context) {
            GuiBookEntry gui = (GuiBookEntry) context.getGui();
            JsonObject data = gui.getEntry().getPages().get(page).sourceObject;
            ids = Arrays.asList(data.get("ids").getAsString().split(","));
        }

        @Override
        public void render(IComponentRenderContext context, float partialTicks, int mouseX, int mouseY) {
            GlStateManager.pushMatrix();
            try {
                GlStateManager.scale(0.5F, 0.5F, 1F);
                for (int i = 0; i < ids.size(); i++) {
                    GlStateManager.color(1F, 1F, 1F, 1F);
                    entry(ids.get(i)).getIcon().render(0, 36 + 18 * i);
                }
            } finally {
                GlStateManager.popMatrix();
            }
        }
    }
}

