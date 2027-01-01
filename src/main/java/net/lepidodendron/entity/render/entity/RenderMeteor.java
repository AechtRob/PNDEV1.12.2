package net.lepidodendron.entity.render.entity;

import net.lepidodendron.entity.EntityPrehistoricFloraMeteor;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;

import java.util.Random;

@SideOnly(Side.CLIENT)
public class RenderMeteor extends Render<EntityPrehistoricFloraMeteor>
{
    public RenderMeteor(RenderManager renderManagerIn)
    {
        super(renderManagerIn);
        this.shadowSize = 0.5F;
    }

    /**
     * Renders the desired {@code T} type Entity.
     */
    public void doRender(EntityPrehistoricFloraMeteor entity, double x, double y, double z, float entityYaw, float partialTicks)
    {            
            Tessellator tessellator = Tessellator.getInstance();
            BufferBuilder bufferbuilder = tessellator.getBuffer();
            RenderHelper.disableStandardItemLighting();
            float timeFactor = ((float) entity.ticksExisted + partialTicks) / 20.0F;

            Random random = new Random(432L);
            GlStateManager.disableTexture2D();
            GlStateManager.shadeModel(7425);
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
            GlStateManager.disableAlpha();
            GlStateManager.enableCull();
            GlStateManager.depthMask(false);
            GlStateManager.pushMatrix();
            try {
                GlStateManager.translate((float)x, (float)y, (float)z);
                GL11.glScalef(1, 1, 1);

                for (int i = 0;  i < 50 ; ++i)
                {
                    GlStateManager.rotate(random.nextFloat() * 360.0F, 1.0F, 0.0F, 0.0F);
                    GlStateManager.rotate(random.nextFloat() * 360.0F, 0.0F, 1.0F, 0.0F);
                    GlStateManager.rotate(random.nextFloat() * 360.0F, 0.0F, 0.0F, 1.0F);
                    GlStateManager.rotate(random.nextFloat() *10.0F*timeFactor, 0.0F, 0.0F, 1.0F);

                    float width = random.nextFloat()*2.5F + 1.0F;

                    bufferbuilder.begin(6, DefaultVertexFormats.POSITION_COLOR);

                    bufferbuilder.pos(0.0D, 0.0D, 0.0D).color(255, 255, 255, 255).endVertex();
                    bufferbuilder.pos((double)(-1*width) , 0.0, -10.0).color(0, 0, 0, 0).endVertex();
                    bufferbuilder.pos((double)(1*width), 0.0, -10.0).color(0, 0, 0, 0).endVertex();
                    bufferbuilder.pos((double)(1*width), 0.0, -10.0).color(0, 0, 0, 0).endVertex();
                    bufferbuilder.pos((double)(-1*width) , 0.0, -10.0).color(0, 0, 0, 0).endVertex();

                    tessellator.draw();
                }
            } finally {
                GlStateManager.popMatrix();
                GlStateManager.depthMask(true);
                GlStateManager.enableCull();
                GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                GlStateManager.disableBlend();
                GlStateManager.shadeModel(7424);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                GlStateManager.enableTexture2D();
                GlStateManager.enableAlpha();
                RenderHelper.enableStandardItemLighting();
            }
    }

    /**
     * Returns the location of an entity's texture. Doesn't seem to be called unless you call Render.bindEntityTexture.
     */
    protected ResourceLocation getEntityTexture(EntityPrehistoricFloraMeteor entity)
    {
        return TextureMap.LOCATION_BLOCKS_TEXTURE;
    }
}