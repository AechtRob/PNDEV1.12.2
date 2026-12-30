package net.lepidodendron.block.base;

import net.lepidodendron.LepidodendronConfig;
import net.lepidodendron.creativetab.TabLepidodendronPlants;
import net.lepidodendron.util.CustomTrigger;
import net.lepidodendron.util.ModTriggers;
import net.minecraft.block.BlockMushroom;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.List;
import java.util.Random;

public class BlockSmallFungus extends BlockMushroom implements IAdvancementGranter {
    public BlockSmallFungus(String translationKey) {
        setTranslationKey(translationKey);
        setSoundType(SoundType.PLANT);
        setHardness(0.0F);
        setCreativeTab(TabLepidodendronPlants.tab);
    }

    @Override
    public CustomTrigger getModTrigger() {
        return ModTriggers.CLICK_FUNGI;
    }

    // Old saves stored orientation and spread flags. Vanilla mushrooms have a single state.
    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState();
    }

    @Override
    public boolean canGrow(World world, BlockPos pos, IBlockState state, boolean client) {
        return false;
    }

    @Override
    public boolean generateBigMushroom(World world, BlockPos pos, IBlockState state, Random rand) {
        return false;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, World world, List<String> tooltip, ITooltipFlag advanced) {
        if (LepidodendronConfig.showTooltips) {
            tooltip.add("Type: Fungus");
            tooltip.add("Periods: Carboniferous - Permian - Triassic - Jurassic - Early Cretaceous - Late Cretaceous - Paleogene - Neogene - Pleistocene [ - present]");
            tooltip.add("Note: Spreads to surrounding blocks.");
            tooltip.add("Propagation: Spores");
        }
        super.addInformation(stack, world, tooltip, advanced);
    }
}
