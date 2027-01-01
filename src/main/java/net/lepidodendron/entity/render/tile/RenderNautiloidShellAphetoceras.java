package net.lepidodendron.entity.render.tile;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.block.BlockNautiloidShellAphetoceras;
import net.lepidodendron.entity.model.tile.ModelAphetocerasShell;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;

public class RenderNautiloidShellAphetoceras extends TileEntitySpecialRenderer<BlockNautiloidShellAphetoceras.TileEntityCustom> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/aphetoceras_shell.png");
    private final ModelAphetocerasShell modelNautiloidShell;
    public static final PropertyDirection FACING = BlockDirectional.FACING;

    public RenderNautiloidShellAphetoceras() {
        this.modelNautiloidShell = new ModelAphetocerasShell();
    }

    @Override
    public void render(BlockNautiloidShellAphetoceras.TileEntityCustom entity, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        EnumFacing facing = EnumFacing.UP;
        int currentRotation = 0;
        if (entity != null && entity.hasWorld() && entity.getWorld().getBlockState(entity.getPos()).getBlock() == BlockNautiloidShellAphetoceras.block) {
            currentRotation = entity.getTileData().getInteger("rotation");
            facing = entity.getWorld().getBlockState(entity.getPos()).getValue(FACING);
        }
        GlStateManager.pushMatrix();
        try {
            GlStateManager.disableCull();
            GlStateManager.enableRescaleNormal();
            this.bindTexture(TEXTURE);

            TileRenderState.enableCutout();
            ModelAphetocerasShell modelNautiloidShell = this.modelNautiloidShell;
            double scale = 0.0685D;
            if (facing == EnumFacing.UP || facing == EnumFacing.DOWN) {
                //lying down
                GlStateManager.translate(x + 0.5 , y + 0.05, z + 0.5);
                GlStateManager.scale(scale,scale,scale);
                GlStateManager.rotate(90, 0F, 0F, 1F);
                GlStateManager.rotate(currentRotation, 1F, 0F, 0F);
            }
            else {
                //standing up
                GlStateManager.translate(x + 0.5, y - 0.05, z + 0.5);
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