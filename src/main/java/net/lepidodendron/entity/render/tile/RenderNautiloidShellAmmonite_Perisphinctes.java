package net.lepidodendron.entity.render.tile;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.block.BlockNautiloidShellAmmonite_Perisphinctes;
import net.lepidodendron.entity.model.tile.ModelPerisphinctesShell;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;

public class RenderNautiloidShellAmmonite_Perisphinctes extends TileEntitySpecialRenderer<BlockNautiloidShellAmmonite_Perisphinctes.TileEntityCustom> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/ammonite_perisphinctes_shell.png");
    private final ModelPerisphinctesShell modelNautiloidShell;
    public static final PropertyDirection FACING = BlockDirectional.FACING;

    public RenderNautiloidShellAmmonite_Perisphinctes() {
        this.modelNautiloidShell = new ModelPerisphinctesShell();
    }

    @Override
    public void render(BlockNautiloidShellAmmonite_Perisphinctes.TileEntityCustom entity, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        EnumFacing facing = EnumFacing.UP;
        int currentRotation = 0;
        if (entity != null && entity.hasWorld() && entity.getWorld().getBlockState(entity.getPos()).getBlock() == BlockNautiloidShellAmmonite_Perisphinctes.block) {
            currentRotation = entity.getTileData().getInteger("rotation");
            facing = entity.getWorld().getBlockState(entity.getPos()).getValue(FACING);
        }
        GlStateManager.pushMatrix();
        try {
            GlStateManager.disableCull();
            GlStateManager.enableRescaleNormal();
            this.bindTexture(TEXTURE);

            TileRenderState.enableCutout();
            ModelPerisphinctesShell modelNautiloidShell = this.modelNautiloidShell;
            double scale = 0.2D;
            if (facing == EnumFacing.UP || facing == EnumFacing.DOWN) {
                //lying down
                GlStateManager.translate(x + 0.5 , y + 0.05, z + 0.5);
                GlStateManager.scale(scale,scale,scale);
                GlStateManager.rotate(90, 0F, 0F, 1F);
                GlStateManager.rotate(currentRotation, 1F, 0F, 0F);
            }
            else {
                //standing up
                GlStateManager.translate(x + 0.5, y + 0.170, z + 0.5);
                GlStateManager.scale(scale,scale,scale);
                GlStateManager.rotate(180, 0F, 0F, 1F);
                GlStateManager.rotate(currentRotation, 0F, 1F, 0F);
            }
            modelNautiloidShell.renderAll(Minecraft.getMinecraft().player.ticksExisted);
        } finally {
            //GlStateManager.disableAlpha();
            GlStateManager.disableRescaleNormal();
            GlStateManager.enableCull();
            GlStateManager.popMatrix();
        }
    }
}