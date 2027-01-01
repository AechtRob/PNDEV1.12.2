package net.lepidodendron.entity.render.tile;

import net.lepidodendron.entity.base.EntityPrehistoricFloraAgeableBase;
import net.lepidodendron.entity.base.EntityPrehistoricFloraCrawlingFlyingInsectBase;
import net.lepidodendron.entity.base.EntityPrehistoricFloraInsectFlyingBase;
import net.lepidodendron.entity.model.tile.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class RenderEggsInBlock extends TileEntitySpecialRenderer<TileEntity> {

    private final ModelEggSmall small_egg;
    private final ModelEggMedium medium_egg;
    private final ModelEggLarge large_egg;
    private final ModelEggHuge huge_egg;
    private final ModelEggVast vast_egg;
    private final ModelEggRottenWood rotten_wood_eggs;
    private final ModelInsectEggs insect_eggs;

    public RenderEggsInBlock() {
        this.small_egg = new ModelEggSmall();
        this.medium_egg = new ModelEggMedium();
        this.large_egg = new ModelEggLarge();
        this.huge_egg = new ModelEggHuge();
        this.vast_egg = new ModelEggVast();
        this.rotten_wood_eggs = new ModelEggRottenWood();
        this.insect_eggs = new ModelInsectEggs();
    }

    @Override
    public void render(TileEntity entity, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        renderEggs(entity, x, y, z, false);
    }

    public void renderEggs(TileEntity entity, double x, double y, double z, boolean isLog) {
        if (!entity.hasWorld()) {
            return;
        }
        int eggType = -1;
        //splice in something obvious so we can see it is broken!
        ResourceLocation TEXTURE_EGG = new ResourceLocation("minecraft:textures/blocks/wool_colored_purple.png");;

        String eggRenderType = "";
        TileEntity tileEntity = entity.getWorld().getTileEntity(entity.getPos());
        if (tileEntity != null) {
            if (tileEntity.getTileData().hasKey("creature")) {
                eggRenderType = tileEntity.getTileData().getString("creature");
            }
        }

        String creatureType = "";
        int i = eggRenderType.indexOf("@");
        if (i >= 1) {
            creatureType = eggRenderType.substring(eggRenderType.indexOf("@") + 1);
            eggRenderType = eggRenderType.substring(0, eggRenderType.indexOf("@"));
        } else if (tileEntity != null) {
            creatureType = tileEntity.getTileData().getString("PNType");
        }

        if (!eggRenderType.equalsIgnoreCase("")) {
            EntityEntry ee = ForgeRegistries.ENTITIES.getValue(new ResourceLocation(eggRenderType));
            if (ee != null) {
                Entity entityEggs = ee.newInstance(entity.getWorld());
                if (entityEggs instanceof EntityPrehistoricFloraAgeableBase) {
                    EntityPrehistoricFloraAgeableBase entityBase = (EntityPrehistoricFloraAgeableBase) entityEggs;
                    if (entityBase.hasPNVariants() && !creatureType.equalsIgnoreCase("")) {
                        TEXTURE_EGG = entityBase.getEggTexture(creatureType);
                        eggType = entityBase.getEggType(creatureType);
                    }
                    else {
                        TEXTURE_EGG = entityBase.getEggTexture(null);
                        eggType = entityBase.getEggType(null);
                    }
                    if (entityBase.isNestMound()) {
                        eggType = -1;
                    }
                }
                if (entityEggs instanceof EntityPrehistoricFloraInsectFlyingBase) {
                    EntityPrehistoricFloraInsectFlyingBase entityBase = (EntityPrehistoricFloraInsectFlyingBase) entityEggs;
                    if (entityBase.hasPNVariants() && !creatureType.equalsIgnoreCase("")) {
                        TEXTURE_EGG = entityBase.getEggTexture(creatureType);
                        eggType = entityBase.getEggType(creatureType);
                    }
                    else {
                        TEXTURE_EGG = entityBase.getEggTexture(null);
                        eggType = entityBase.getEggType(null);
                    }
                }
                if (entityEggs instanceof EntityPrehistoricFloraCrawlingFlyingInsectBase) {
                    EntityPrehistoricFloraCrawlingFlyingInsectBase entityBase = (EntityPrehistoricFloraCrawlingFlyingInsectBase) entityEggs;
                    if (entityBase.hasPNVariants() && !creatureType.equalsIgnoreCase("")) {
                        TEXTURE_EGG = entityBase.getEggTexture(creatureType);
                        eggType = entityBase.getEggType(creatureType);
                    }
                    else {
                        TEXTURE_EGG = entityBase.getEggTexture(null);
                        eggType = entityBase.getEggType(null);
                    }
                }
                entityEggs.setDead();
            }

            if (eggType != -1) {
                GlStateManager.pushMatrix();
                try {
                    GlStateManager.disableCull();
                    GlStateManager.enableRescaleNormal();
                    if (eggType == 20) {
                        if (isLog) {
                            GlStateManager.translate(x + 0.5F, y + 1.140F, z + 0.5F);
                        }
                        else {
                            GlStateManager.translate(x + 0.5F, y + 1.080F, z + 0.5F);
                        }
                    }
                    else if (eggType == 10) {
                        if (isLog) {
                            GlStateManager.translate(x + 0.5F, y + 1.140F, z + 0.5F);
                        }
                        else {
                            GlStateManager.translate(x + 0.5F, y + 1.080F, z + 0.5F);
                        }
                    }
                    else {
                        GlStateManager.translate(x + 0.5F, y + 1.500F, z + 0.5F);
                    }
                    GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
                    GlStateManager.scale(0.05F, 0.05F, 0.05F);

                    try {
                        Minecraft.getMinecraft().renderEngine.bindTexture(TEXTURE_EGG);
                    }
                    catch (RuntimeException exception) {
                        //splice in something obvious so we can see it is broken!
                        Minecraft.getMinecraft().renderEngine.bindTexture(new ResourceLocation("minecraft:textures/blocks/wool_colored_purple.png"));
                    }

                    //Minecraft.getMinecraft().renderEngine.bindTexture(TEXTURE_EGG);
                    TileRenderState.enableCutout();
                    switch (eggType) {
                        case 0:
                        default:
                            this.small_egg.renderAllRaised(1.2f);
                            break;

                        case 1:
                            this.medium_egg.renderAll(1.2f);
                            break;

                        case 2:
                            this.large_egg.renderAll(1.2f);
                            break;

                        case 3:
                            this.huge_egg.renderAll(1.2f);
                            break;

                        case 4:
                            this.vast_egg.renderAll(0.9f);
                            break;

                        case 10:
                            this.rotten_wood_eggs.renderAll(0.9F);
                            break;

                        case 20:
                            this.insect_eggs.renderAll(0.9f);
                            break;
                    }
                } finally {
                    //GlStateManager.disableAlpha();
                    GlStateManager.disableRescaleNormal();
                    GlStateManager.enableCull();
                    GlStateManager.popMatrix();
                }
            }
        }

    }
}