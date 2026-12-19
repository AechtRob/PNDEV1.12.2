
package net.lepidodendron.item.entities;

import net.lepidodendron.ElementsLepidodendronMod;
import net.lepidodendron.LepidodendronSorter;
import net.lepidodendron.creativetab.TabLepidodendronMobile;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@ElementsLepidodendronMod.ModElement.Tag
public class ItemSeymouriaRaw extends ElementsLepidodendronMod.ModElement {
	@GameRegistry.ObjectHolder("lepidodendron:seymouria_raw")
	public static final Item block = null;
	public ItemSeymouriaRaw(ElementsLepidodendronMod instance) {
		super(instance, LepidodendronSorter.seymouria_raw);
	}

	@Override
	public void initElements() {

		//elements.items.add(() -> new ItemFoodCustom());
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void registerModels(ModelRegistryEvent event) {
		//ModelLoader.setCustomModelResourceLocation(block, 0, new ModelResourceLocation("lepidodendron:entities/seymouria_raw", "inventory"));
	}


	@Override
	public void init(FMLInitializationEvent event) {
		super.init(event);
		// This placeholder has no raw item until its registration is enabled.
		if (block == null) {
			return;
		}
		OreDictionary.registerOre("listAllmeatraw", ItemSeymouriaRaw.block);
		OreDictionary.registerOre("pnfurnaceAmphibian", ItemSeymouriaRaw.block);
		OreDictionary.registerOre("pndietMeat", ItemSeymouriaRaw.block);
	}

	public static class ItemFoodCustom extends ItemPNTaxidermyItem {
		public ItemFoodCustom() {
			super(2, 0.1f, false);
			setTranslationKey("pf_seymouria_raw");
			setRegistryName("seymouria_raw");
			setCreativeTab(TabLepidodendronMobile.tab);
			setMaxStackSize(64);
		}
	}
}
