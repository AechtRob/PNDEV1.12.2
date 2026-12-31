package net.lepidodendron.util.patchouli;

import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import vazkii.patchouli.client.book.BookEntry;
import vazkii.patchouli.client.book.page.PageCrafting;

public class PhialCraftingPage extends PageCrafting {
    @Override
    protected IRecipe loadRecipe(BookEntry entry, String id) {
        IRecipe recipe = super.loadRecipe(entry, id);
        if (recipe != null || id == null) return recipe;

        // Generated phial IDs embed a second namespace. Forge 1.12 registered
        // them split at the last colon, whereas ResourceLocation uses the first.
        int split = id.lastIndexOf(':');
        if (split <= id.indexOf(':')) return null;
        recipe = CraftingManager.getRecipe(new ResourceLocation(id.substring(0, split), id.substring(split + 1)));
        if (recipe != null) entry.addRelevantStack(recipe.getRecipeOutput(), pageNum);
        return recipe;
    }
}
