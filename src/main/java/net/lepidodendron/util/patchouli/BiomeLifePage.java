package net.lepidodendron.util.patchouli;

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
import vazkii.patchouli.client.book.gui.GuiBookEntry;
import vazkii.patchouli.common.book.BookRegistry;

import java.util.Arrays;
import java.util.List;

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
        String name = entry(path).getName().trim();
        FontRenderer font = Minecraft.getMinecraft().fontRenderer;
        if (font.getStringWidth(name) > 98) name = font.trimStringToWidth(name, 89) + "...";
        return "$(l:" + path + ")" + name + "$(/l)";
    }

    @Override
    public boolean allowRender(String group) {
        int i = Integer.parseInt(group.substring(1));
        if (i >= rows.size()) return false;
        // Read the entry's quest trigger, including shared advancements such as algae.
        if (triggers[i] == null) {
            BookEntry target = entry(rows.get(i));
            if (target.getPages().isEmpty()) return false;
            JsonObject quest = target.getPages().get(0).sourceObject;
            if (!quest.has("trigger")) return false;
            triggers[i] = quest.get("trigger").getAsString();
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

