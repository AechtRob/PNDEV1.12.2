
package net.lepidodendron.item.entities;

import net.lepidodendron.ElementsLepidodendronMod;
import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.LepidodendronSorter;
import net.lepidodendron.creativetab.TabLepidodendronMobile;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.oredict.OreDictionary;

@ElementsLepidodendronMod.ModElement.Tag
public class ItemEggsSpinolestes extends ElementsLepidodendronMod.ModElement {
	@GameRegistry.ObjectHolder("lepidodendron:eggs_spinolestes")
	public static final Item block = null;
	public ItemEggsSpinolestes(ElementsLepidodendronMod instance) {
		super(instance, LepidodendronSorter.eggs_spinolestes);
	}

	@Override
	public void initElements() {
		elements.items.add(() -> new ItemCustom());
	}

	@SideOnly(Side.CLIENT)
	@Override
	public void registerModels(ModelRegistryEvent event) {
		ModelLoader.setCustomModelResourceLocation(block, 0, new ModelResourceLocation("lepidodendron:entities/eggs_spinolestes", "inventory"));
	}

	@Override
	public void init(FMLInitializationEvent event) {
		super.init(event);
		OreDictionary.registerOre("bakingEgg", ItemEggsSpinolestes.block);
		OreDictionary.registerOre("egg", ItemEggsSpinolestes.block);
		OreDictionary.registerOre("eggCookable", ItemEggsSpinolestes.block);
		OreDictionary.registerOre("foodSimpleEgg", ItemEggsSpinolestes.block);
		OreDictionary.registerOre("ingredientEgg", ItemEggsSpinolestes.block);
		OreDictionary.registerOre("listAllegg", ItemEggsSpinolestes.block);
		OreDictionary.registerOre("objectEgg", ItemEggsSpinolestes.block);
	}

	public static class ItemCustom extends ItemEggsPF {
		public ItemCustom() {
			super();
			setTranslationKey("pf_eggs_spinolestes");
			setRegistryName("eggs_spinolestes");
			setCreativeTab(TabLepidodendronMobile.tab);
		}

		@Override
		public String getMobString() {
			return LepidodendronMod.MODID + ":prehistoric_flora_spinolestes";
		}
	}

}
