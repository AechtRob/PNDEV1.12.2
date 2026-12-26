package net.lepidodendron.util.patchouli;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.lepidodendron.entity.model.tile.ModelAngiopteris;
import net.lepidodendron.entity.model.tile.ModelFlowerAristolochia;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import net.minecraft.init.Blocks;
import net.lepidodendron.block.BlockParadoxopterisLog;
import net.lepidodendron.block.BlockWattiezaLog;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import java.util.Map;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import vazkii.patchouli.client.book.page.PageMultiblock;
import vazkii.patchouli.common.multiblock.Multiblock;

/** Keep Patchouli's normal multiblock layout, but pin each random model to a repeatable choice. */
public class PlantVariantPage extends PageMultiblock {
    private Map<String, Integer> modelSlots;
    private float previewScale = 1F;
    private float previewLift;
    private float[] previewCentre;
    private transient FloatBuffer vineMatrix;
    private transient BlockPos vinePos;
    private String specimen;
    private transient ModelAngiopteris fern;
    private transient ModelFlowerAristolochia flower;

    // These tile models normally require an actual world at the display position.
    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        vinePos = null;
        super.render(mouseX, mouseY, partialTicks);
        if (specimen == null) return;
        Minecraft client = Minecraft.getMinecraft();
        GlStateManager.pushMatrix();
        GlStateManager.disableCull();
        GlStateManager.enableDepth();
        GlStateManager.enableAlpha();
        GlStateManager.color(1F, 1F, 1F, 1F);
        try {
            GlStateManager.translate(58F, 62F, 110F);
            if ("angiopteris".equals(specimen)) {
                if (fern == null) fern = new ModelAngiopteris();
                client.getTextureManager().bindTexture(new ResourceLocation("lepidodendron", "textures/entities/angiopteris.png"));
                GlStateManager.rotate(-30F, 1F, 0F, 0F);
                GlStateManager.rotate((client.player.ticksExisted + partialTicks) * 0.6F, 0F, 1F, 0F);
                GlStateManager.translate(0F, 5F, 0F);
                fern.renderAll(0.39F);
            } else if (vinePos != null) {
                // Draw after Patchouli has finished its vertex batch, using the vine's exact transform.
                GlStateManager.loadIdentity();
                GlStateManager.multMatrix(vineMatrix);
                if (flower == null) flower = new ModelFlowerAristolochia();
                client.getTextureManager().bindTexture(new ResourceLocation("lepidodendron", "textures/entities/flower_aristolochia.png"));
                // North-facing flower stem ends at the vine plane (z = 15.2 / 16).
                GlStateManager.translate(vinePos.getX() + 0.5F, vinePos.getY() - 0.3F, vinePos.getZ() + 0.55F);
                GlStateManager.scale(0.05F, 0.05F, 0.05F);
                flower.renderAll(0F);
            }
        } finally {
            GlStateManager.enableCull();
            GlStateManager.popMatrix();
        }
    }

    private static <T extends Comparable<T>> IBlockState copyProperty(IBlockState state, IBlockState specified, IProperty<T> property) {
        return state.withProperty(property, specified.getValue(property));
    }

    @Override
    public void renderBlock(IBlockState state, BlockPos pos, Multiblock structure, BufferBuilder buffer) {
        if ("angiopteris".equals(specimen)) return;
        if (state.getBlock() == Blocks.WATER || state.getBlock() == Blocks.FLOWING_WATER) {
            renderPreviewWater(state, pos, structure, buffer);
            return;
        }
        String block = state.getBlock().getRegistryName().toString();
        if ("aristolochia".equals(specimen) && "lepidodendron:aristolochia".equals(block)) {
            if (vineMatrix == null) vineMatrix = BufferUtils.createFloatBuffer(16);
            vineMatrix.clear();
            GlStateManager.getFloat(GL11.GL_MODELVIEW_MATRIX, vineMatrix);
            vinePos = pos.toImmutable();
        }
        Integer slot = modelSlots == null ? null : modelSlots.get(block);
        // The upward and side-facing lists can have different weights.
        if (slot != null) {
            IProperty<?> facing = state.getBlock().getBlockState().getProperty("facing");
            if (facing != null) {
                slot = modelSlots.getOrDefault(block + "[facing=" + state.getValue(facing) + "]", slot);
            }
        }
        if (state.getRenderType() != EnumBlockRenderType.MODEL) {
            super.renderBlock(state, pos, structure, buffer);
            return;
        }

        // Preserve the specified trunk bases even when the book shows no soil beneath it.
        if (state.getBlock() == BlockWattiezaLog.block || state.getBlock() == BlockParadoxopterisLog.block) {
            IBlockAccess preview = structure;
            IBlockState trunk = preview.getBlockState(pos);
            if (trunk.getBlock() == state.getBlock() && (trunk.getBlock() == BlockWattiezaLog.block
                    ? trunk.getValue(BlockWattiezaLog.BlockCustom.GROUND)
                    : trunk.getValue(BlockParadoxopterisLog.BlockCustom.ROOTS))) {
                state = trunk;
                slot = 0;
            }
        }
        if (slot != null) {
            // Patchouli calls getActualState first. Some plants recalculate their form from world coordinates.
            IBlockAccess preview = structure;
            IBlockState specified = preview.getBlockState(pos);
            if (specified.getBlock() == state.getBlock()) {
                for (IProperty<?> property : specified.getPropertyKeys()) {
                    switch (property.getName()) {
                        case "var":
                        case "colour":
                        case "flowers":
                        case "fruits":
                        case "seeds":
                        case "stage":
                            state = copyProperty(state, specified, property);
                            break;
                    }
                }
            }
        }

        // Patchouli starts each multiblock pass with an untranslated buffer.
        // Cancel only the horizontal jitter for this block, including ordinary previews.
        Vec3d offset = state.getOffset(structure, pos);
        double dy = previewLift;
        boolean shift = dy != 0.0D || offset.x != 0.0D || offset.z != 0.0D;
        int firstVertex = buffer.getVertexCount();
        if (shift) buffer.setTranslation(-offset.x, dy, -offset.z);
        try {
            if (slot == null) {
                super.renderBlock(state, pos, structure, buffer);
                return;
            }
            BlockRendererDispatcher dispatcher = Minecraft.getMinecraft().getBlockRendererDispatcher();
            IBakedModel model = dispatcher.getModelForState(state);
            IBlockState extended = state.getBlock().getExtendedState(state, structure, pos);
            // 1.12 WeightedBakedModel selects by the high 16 bits of the low int, in weight order.
            long seed = (long) slot << 16;
            dispatcher.getBlockModelRenderer().renderModel(structure, model, extended, pos, buffer, false, seed);
        } finally {
            if (shift) buffer.setTranslation(0.0D, 0.0D, 0.0D);
            if (previewScale != 1F || previewCentre != null) {
                fitPreview(buffer, structure, firstVertex);
            }
        }
    }

    private void renderPreviewWater(IBlockState state, BlockPos pos, Multiblock structure, BufferBuilder buffer) {
        int first = buffer.getVertexCount();
        super.renderBlock(state, pos, structure, buffer);
        // Snap the upper face and the tops of its sides to the exact block boundary.
        int stride = buffer.getVertexFormat().getSize();
        ByteBuffer bytes = buffer.getByteBuffer();
        int end = buffer.getVertexCount() * stride;
        for (int i = first * stride + 4; i < end; i += stride) {
            if (bytes.getFloat(i) > pos.getY() + 0.01F) {
                bytes.putFloat(i, pos.getY() + 1F);
            }
        }

        // Submerged stems have water material but only draw cutout plant geometry.
        // Let the north neighbour supply the missing surface once, in the water pass.
        BlockPos centre = pos.south();
        IBlockAccess preview = structure;
        if (preview.getBlockState(centre).getMaterial() == Material.WATER
                && !isPreviewWater(structure, centre)
                && isPreviewWater(structure, centre.east()) && isPreviewWater(structure, centre.west())
                && isPreviewWater(structure, centre.south()) && !isPreviewWater(structure, pos.up())) {
            renderStemSurface(state, centre, structure, buffer);
        }
        if (previewScale != 1F || previewCentre != null) fitPreview(buffer, structure, first);
    }

    private static boolean isPreviewWater(IBlockAccess structure, BlockPos pos) {
        IBlockState state = structure.getBlockState(pos);
        return state.getBlock() == Blocks.WATER || state.getBlock() == Blocks.FLOWING_WATER;
    }

    private static void renderStemSurface(IBlockState water, BlockPos pos, Multiblock structure, BufferBuilder buffer) {
        Minecraft client = Minecraft.getMinecraft();
        TextureAtlasSprite sprite = client.getTextureMapBlocks().getAtlasSprite("minecraft:blocks/water_still");
        int tint = client.getBlockColors().colorMultiplier(water, structure, pos, 0);
        int light = water.getPackedLightmapCoords(structure, pos);
        for (int i = 0; i < 4; i++) {
            int x = i < 2 ? 0 : 1;
            int z = i == 1 || i == 2 ? 1 : 0;
            buffer.pos(pos.getX() + x, pos.getY() + 1, pos.getZ() + z)
                    .color((tint >> 16) & 255, (tint >> 8) & 255, tint & 255, 255)
                    .tex(sprite.getInterpolatedU(x * 16), sprite.getInterpolatedV(z * 16))
                    .lightmap(light >> 16 & 65535, light & 65535).endVertex();
        }
    }

    // Patchouli fits the entire rectangular footprint, including empty corners.
    // Transform only this preview's new XYZ vertices, leaving the frame and other pages alone.
    private void fitPreview(BufferBuilder buffer, Multiblock structure, int firstVertex) {
        float x = structure.sizeX * 0.5F;
        float y = structure.sizeY * 0.5F;
        float z = structure.sizeZ * 0.5F;
        float cx = previewCentre == null ? x : previewCentre[0];
        float cy = previewCentre == null ? y : previewCentre[1];
        float cz = previewCentre == null ? z : previewCentre[2];
        int stride = buffer.getVertexFormat().getSize();
        ByteBuffer bytes = buffer.getByteBuffer();
        int end = buffer.getVertexCount() * stride;
        for (int i = firstVertex * stride; i < end; i += stride) {
            bytes.putFloat(i, x + (bytes.getFloat(i) - cx) * previewScale);
            bytes.putFloat(i + 4, y + (bytes.getFloat(i + 4) - cy) * previewScale);
            bytes.putFloat(i + 8, z + (bytes.getFloat(i + 8) - cz) * previewScale);
        }
    }
}
