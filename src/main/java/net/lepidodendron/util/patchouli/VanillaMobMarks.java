package net.lepidodendron.util.patchouli;

import com.google.gson.JsonObject;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import vazkii.patchouli.api.IComponentProcessor;
import vazkii.patchouli.api.IComponentRenderContext;
import vazkii.patchouli.api.ICustomComponent;
import vazkii.patchouli.api.IVariableProvider;
import vazkii.patchouli.client.base.ClientAdvancements;
import vazkii.patchouli.client.book.BookEntry;
import vazkii.patchouli.client.book.BookIcon;
import vazkii.patchouli.client.book.gui.GuiBookEntry;
import vazkii.patchouli.common.book.BookRegistry;

import java.util.ArrayList;
import java.util.List;

/** Provides links and advancement marks for the Minecraft Life lists. */
public class VanillaMobMarks implements IComponentProcessor {
    private static final ResourceLocation BOOK = new ResourceLocation("lepidodendron", "paleopedia");
    private final List<String> triggers = new ArrayList<>();
    private final List<String> links = new ArrayList<>();
    private String title;

    private static BookEntry mob(String id) {
        return BookRegistry.INSTANCE.books.get(BOOK).contents.entries.get(
                new ResourceLocation("lepidodendron", "fantasy/" + id));
    }

    @Override
    public void setup(IVariableProvider<String> vars) {
        title = vars.get("title");
        for (int i = 0; vars.has("mob" + i); i++) {
            String id = vars.get("mob" + i);
            BookEntry entry = mob(id);
            // Keep the entry in the book for links, search and bookmarks. Only the
            // custom list should display its row in the Minecraft Life chapter.
            entry.getCategory().getEntries().remove(entry);
            links.add("$(l:fantasy/" + id + ")" + entry.getName() + "$(/l)");
            triggers.add(vars.get("trigger" + i));
        }
    }

    @Override
    public String process(String key) {
        if ("title".equals(key)) return title;
        if (!key.startsWith("link")) return key;
        int row = Integer.parseInt(key.substring(4));
        return row < links.size() ? links.get(row) : "";
    }

    @Override
    public boolean allowRender(String group) {
        int row = Integer.parseInt(group.substring(1));
        return row < triggers.size() && (group.charAt(0) == 't') == ClientAdvancements.hasDone(triggers.get(row));
    }

    // BookIcon handles both vanilla item metadata (including heads) and PNG icons.
    public static class Icons implements ICustomComponent {
        private transient int page;
        private transient final List<BookIcon> icons = new ArrayList<>();

        @Override
        public void build(int x, int y, int page) {
            this.page = page;
        }

        @Override
        public void onDisplayed(IComponentRenderContext context) {
            GuiBookEntry gui = (GuiBookEntry) context.getGui();
            JsonObject data = gui.getEntry().getPages().get(page).sourceObject;
            icons.clear();
            for (int i = 0; data.has("mob" + i); i++) {
                icons.add(mob(data.get("mob" + i).getAsString()).getIcon());
            }
        }

        @Override
        public void render(IComponentRenderContext context, float partialTicks, int mouseX, int mouseY) {
            GlStateManager.pushMatrix();
            GlStateManager.scale(0.5F, 0.5F, 1F);
            for (int i = 0; i < icons.size(); i++) {
                GlStateManager.color(1F, 1F, 1F, 1F);
                icons.get(i).render(0, 36 + 18 * i);
            }
            GlStateManager.popMatrix();
        }
    }
}
