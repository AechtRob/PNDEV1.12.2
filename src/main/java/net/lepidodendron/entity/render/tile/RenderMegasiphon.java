package net.lepidodendron.entity.render.tile;

import net.lepidodendron.entity.render.BookRenderContext;

import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.block.BlockMegasiphon;
import net.lepidodendron.entity.model.tile.ModelMegasiphon;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class RenderMegasiphon extends TileEntitySpecialRenderer<BlockMegasiphon.TileEntityCustom> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/megasiphon.png");
    private static final ResourceLocation TEXTURE_T = new ResourceLocation(LepidodendronMod.MODID + ":textures/entities/megasiphon_t.png");
    private final ModelMegasiphon modelMegasiphon;
    public static final PropertyDirection FACING = BlockDirectional.FACING;

    public RenderMegasiphon() {
        this.modelMegasiphon = new ModelMegasiphon();
        //this.addLayer(new LayerOdaraiaShell(this));
    }

    @Override
    public void render(BlockMegasiphon.TileEntityCustom entity, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        TileRenderState.enableCutout();

        float PPscaler = 3.1f;
        float PPoffset = -16.0f;
        BlockPos pos = entity == null ? null : entity.getPos();
        World world = entity == null ? null : entity.getWorld();
        boolean placed = world != null && world.getBlockState(pos).getBlock() == BlockMegasiphon.block;
        boolean bookPreview = !placed && BookRenderContext.isMultiblock();

        GlStateManager.pushMatrix();
        try {
            GlStateManager.disableCull();
            GlStateManager.enableRescaleNormal();
            if (placed) {
                GlStateManager.translate(x + 0.581F, y + 0.325F, z + 0.485F);
                GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
                GlStateManager.scale(0.025F, 0.025F, 0.025F);
                Minecraft.getMinecraft().renderEngine.bindTexture(TEXTURE);
                if (world.getBlockState(pos).getValue(BlockMegasiphon.BlockCustom.FACING) == EnumFacing.EAST) {
                    GlStateManager.rotate(270.0F, 0F, 1f, 0.0F);
                } else if (world.getBlockState(pos).getValue(BlockMegasiphon.BlockCustom.FACING) == EnumFacing.SOUTH) {
                } else if (world.getBlockState(pos).getValue(BlockMegasiphon.BlockCustom.FACING) == EnumFacing.WEST) {
                    GlStateManager.rotate(90.0F, 0F, 1f, 0.0F);
                } else {
                    GlStateManager.rotate(180.0F, 0F, 1f, 0.0F);
                }
            } else {
                GlStateManager.translate(x + 0.5F, y + .76F, z + 0.5F);
                GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
                GlStateManager.scale(0.025F, 0.025F, 0.025F);
                if (bookPreview) {
                    GlStateManager.enableBlend();
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
                    GlStateManager.scale(PPscaler, PPscaler, PPscaler);
                    GlStateManager.translate(0,PPoffset,0);
                }
                Minecraft.getMinecraft().renderEngine.bindTexture(TEXTURE);
            }
            this.modelMegasiphon.renderAll(1.25f);
        } finally {
            GlStateManager.disableBlend();
            GlStateManager.disableRescaleNormal();
            GlStateManager.enableCull();
            GlStateManager.popMatrix();
        }

        GlStateManager.pushMatrix();
        try {
            GlStateManager.disableCull();
            GlStateManager.enableRescaleNormal();
            if (placed) {
                GlStateManager.translate(x + 0.58F, y + 0.0F, z + 0.483F);
                GlStateManager.rotate(0.0F, 1.0F, 0.0F, 0.0F);
                GlStateManager.scale(0.025F, 0.025F, 0.025F);
                Minecraft.getMinecraft().renderEngine.bindTexture(TEXTURE_T);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 0.8F);
                GlStateManager.enableNormalize();
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                if (world.getBlockState(pos).getValue(BlockMegasiphon.BlockCustom.FACING) == EnumFacing.EAST) {
                    GlStateManager.rotate(270.0F, 0F, 1f, 0.0F);
                } else if (world.getBlockState(pos).getValue(BlockMegasiphon.BlockCustom.FACING) == EnumFacing.SOUTH) {
                } else if (world.getBlockState(pos).getValue(BlockMegasiphon.BlockCustom.FACING) == EnumFacing.WEST) {
                    GlStateManager.rotate(90.0F, 0F, 1f, 0.0F);
                } else {
                    GlStateManager.rotate(180.0F, 0F, 1f, 0.0F);
                }
            } else {
                GlStateManager.translate(x + 0.5F, y + .76F, z + 0.5F);
                GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
                GlStateManager.scale(0.025F, 0.025F, 0.025F);
                if (bookPreview) {
                    GlStateManager.enableBlend();
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
                    GlStateManager.scale(PPscaler, PPscaler, PPscaler);
                    GlStateManager.translate(0,PPoffset,0);
                }
                Minecraft.getMinecraft().renderEngine.bindTexture(TEXTURE_T);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 0.6F);
                GlStateManager.enableNormalize();
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            }
            this.modelMegasiphon.renderAll(1.25f);
        } finally {
            GlStateManager.disableNormalize();
            GlStateManager.color(1F, 1F, 1F, 1F);
            GlStateManager.disableBlend();
            GlStateManager.disableRescaleNormal();
            GlStateManager.enableCull();
            GlStateManager.popMatrix();
        }
    }
}
