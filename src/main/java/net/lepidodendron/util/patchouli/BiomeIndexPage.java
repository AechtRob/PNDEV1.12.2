package net.lepidodendron.util.patchouli;

import net.lepidodendron.LepidodendronMod;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import vazkii.patchouli.client.book.gui.GuiBookLanding;
import vazkii.patchouli.client.book.gui.button.GuiButtonIndex;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import vazkii.patchouli.api.IComponentProcessor;
import vazkii.patchouli.api.IVariableProvider;
import vazkii.patchouli.client.base.ClientAdvancements;
import vazkii.patchouli.client.book.BookCategory;
import vazkii.patchouli.client.book.BookEntry;
import vazkii.patchouli.client.book.gui.GuiBook;
import vazkii.patchouli.client.book.gui.GuiBookEntry;
import vazkii.patchouli.client.book.gui.button.GuiButtonCategory;

@Mod.EventBusSubscriber(modid = LepidodendronMod.MODID, value = Side.CLIENT)
public class BiomeIndexPage implements IComponentProcessor {
    static final int LINES = 12;
    private IVariableProvider<String> vars;

    @SubscribeEvent
    public static void compactLanding(GuiScreenEvent.InitGuiEvent.Post event) {
        if (!(event.getGui() instanceof GuiBookLanding)) return;
        GuiBookLanding gui = (GuiBookLanding) event.getGui();
        if (!new ResourceLocation("lepidodendron", "paleopedia").equals(gui.book.resourceLoc)) return;

        // Reuse Patchouli's original slots, including the final alphabetical index.
        List<GuiButton> slots = new ArrayList<>();
        int visible = 0;
        for (Iterator<GuiButton> it = event.getButtonList().iterator(); it.hasNext();) {
            GuiButton button = it.next();
            if (!(button instanceof GuiButtonCategory)) continue;
            slots.add(button);
            if (!(button instanceof GuiButtonIndex)) {
                String id = ((GuiButtonCategory) button).getCategory().getResource().toString();
                if ("lepidodendron:plants".equals(id) || "lepidodendron:statics".equals(id)
                        || "lepidodendron:mobs".equals(id)) {
                    it.remove();
                    continue;
                }
            }
            GuiButton slot = slots.get(visible++);
            button.x = slot.x;
            button.y = slot.y;
        }
        if (visible != slots.size()) {
            // The landing screen positions its separator using this count.
            ReflectionHelper.setPrivateValue(GuiBookLanding.class, gui, visible, "loadedCategories");
        }
    }

    // Keep the existing category button and Patchouli history. Only the destination changes.
    @SubscribeEvent
    public static void openIndex(GuiScreenEvent.ActionPerformedEvent.Pre event) {
        if (!(event.getGui() instanceof GuiBook) || !(event.getButton() instanceof GuiButtonCategory)) return;
        BookCategory category = ((GuiButtonCategory) event.getButton()).getCategory();
        if (category == null || category.isLocked()) return;
        GuiBook gui = (GuiBook) event.getGui();
        String path = category.getResource().getPath();
        if (!path.endsWith("_biome")) return;
        BookEntry index = gui.book.contents.entries.get(new ResourceLocation("lepidodendron",
                "biome_indexes/" + path.substring(path.lastIndexOf('/') + 1)));
        if (index == null || index.getCategory() != category) return;
        event.setCanceled(true);
        gui.displayLexiconGui(new GuiBookEntry(gui.book, index), true);
    }

    @Override
    public void setup(IVariableProvider<String> vars) {
        this.vars = vars;
    }

    @Override
    public String process(String key) {
        if (!key.startsWith("row") && !"heading".equals(key)) return key;
        return vars.has(key) ? vars.get(key) : "";
    }

    @Override
    public boolean allowRender(String group) {
        String key = "adv" + group.substring(1);
        return vars.has(key) && (group.charAt(0) == 't') == ClientAdvancements.hasDone(vars.get(key));
    }
}
