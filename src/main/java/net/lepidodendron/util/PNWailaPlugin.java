package net.lepidodendron.util;

import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.IWailaDataProvider;
import mcp.mobius.waila.api.IWailaPlugin;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.WailaPlugin;
import net.lepidodendron.LepidodendronMod;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.IFluidBlock;

import java.util.List;

@WailaPlugin(LepidodendronMod.MODID)
public final class PNWailaPlugin implements IWailaPlugin, IWailaDataProvider {
    @Override
    public void register(IWailaRegistrar registrar) {
        registrar.registerHeadProvider(this, Block.class);
    }

    @Override
    public List<String> getWailaHead(ItemStack stack, List<String> tooltip,
                                     IWailaDataAccessor accessor, IWailaConfigHandler config) {
        // HWYLA skips liquid materials in its block header, but only handles actual fluids separately.
        if (!tooltip.isEmpty()) return tooltip;
        IBlockState state = accessor.getBlockState();
        if (state.getMaterial() != Material.WATER) return tooltip;

        Block block = state.getBlock();
        ResourceLocation id = block.getRegistryName();
        if (id == null || !LepidodendronMod.MODID.equals(id.getNamespace())
                || block instanceof BlockLiquid || block instanceof IFluidBlock) return tooltip;

        String name = stack.isEmpty() ? "" : stack.getDisplayName();
        if (name.trim().isEmpty() || name.equals(stack.getTranslationKey() + ".name")) {
            name = block.getLocalizedName();
        }
        if (!name.trim().isEmpty() && !name.equals(block.getTranslationKey() + ".name")) {
            tooltip.add(name);
        }
        return tooltip;
    }
}
