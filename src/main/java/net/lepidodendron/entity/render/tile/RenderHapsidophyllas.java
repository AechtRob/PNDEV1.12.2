package net.lepidodendron.entity.render.tile;

import net.lepidodendron.entity.render.BookRenderContext;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.block.BlockHapsidophyllas;
import net.lepidodendron.entity.model.tile.ModelHapsidophyllas;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;

public class RenderHapsidophyllas extends TileEntitySpecialRenderer<BlockHapsidophyllas.TileEntityCustom> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/hapsidophyllas.png");
    private final ModelHapsidophyllas modelHapsidophyllas;
    public static final PropertyDirection FACING = BlockDirectional.FACING;

    public RenderHapsidophyllas() {
        this.modelHapsidophyllas = new ModelHapsidophyllas();
    }

    @Override
    public void render(BlockHapsidophyllas.TileEntityCustom entity, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        TileRenderState.enableCutout();
        EnumFacing facing = EnumFacing.NORTH;
        try { //to support book rendering:
            if (entity != null && entity.hasWorld() && entity.getWorld().getBlockState(entity.getPos()).getBlock() == BlockHapsidophyllas.block) {
                facing = entity.getWorld().getBlockState(entity.getPos()).getValue(FACING);
            }
        }
        catch (Exception e){
            facing = EnumFacing.NORTH;
        }
        this.bindTexture(TEXTURE);
        ModelHapsidophyllas modelHapsidophyllas = this.modelHapsidophyllas;
        GlStateManager.pushMatrix();
        try {
            GlStateManager.enableRescaleNormal();
            GlStateManager.color(1.0F, 1.0F, 1.0F, alpha);
            GlStateManager.translate(x + 0.5, y + 1.21, z + 0.5);
            GlStateManager.scale(0.5,0.5,0.5);
            GlStateManager.rotate(180, 0F, 0F, 1F);
            GlStateManager.rotate(facing.getHorizontalAngle(), 0.0F, 1.0F, 0.0F);
            //----Start PP Page adjustment
            boolean bookPreview = BookRenderContext.isMultiblock();
            if (bookPreview) {
                GlStateManager.scale(1.9, 1.9, 1.9);
                GlStateManager.translate(0,-1.2,0);
            }
            //----End PP Page adjustment
            GlStateManager.disableCull();
            modelHapsidophyllas.renderAll(Minecraft.getMinecraft().player.ticksExisted);
        } finally {
            GlStateManager.enableCull();
            GlStateManager.disableRescaleNormal();
            GlStateManager.popMatrix();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }
}