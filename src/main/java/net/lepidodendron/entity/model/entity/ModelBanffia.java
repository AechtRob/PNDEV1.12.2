package net.lepidodendron.entity.model.entity;

import net.ilexiconn.llibrary.client.model.tools.AdvancedModelRenderer;
import net.lepidodendron.entity.model.ModelBasePalaeopedia;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;

public class ModelBanffia extends ModelBasePalaeopedia {
    private final AdvancedModelRenderer body;
    private final AdvancedModelRenderer body2;
    private final AdvancedModelRenderer body3;
    private final AdvancedModelRenderer body4;
    private final AdvancedModelRenderer body5;
    private final AdvancedModelRenderer body6;
    private final AdvancedModelRenderer body7;
    private final AdvancedModelRenderer cube_r1;
    private final AdvancedModelRenderer cube_r2;

    public ModelBanffia() {
        this.textureWidth = 32;
        this.textureHeight = 32;

        this.body = new AdvancedModelRenderer(this);
        this.body.setRotationPoint(0.0F, 24.0F, 0.0F);
        this.body.cubeList.add(new ModelBox(body, 12, 14, -1.5F, -2.0F, -8.0F, 3, 1, 1, 0.0F, false));
        this.body.cubeList.add(new ModelBox(body, 0, 0, -2.5F, -3.0F, -7.0F, 5, 3, 7, 0.0F, false));

        this.body2 = new AdvancedModelRenderer(this);
        this.body2.setRotationPoint(0.0F, -1.5F, 0.0F);
        this.body.addChild(body2);
        this.body2.cubeList.add(new ModelBox(body2, 7, 10, -1.5F, -1.0F, 0.0F, 3, 2, 2, 0.0F, false));

        this.body3 = new AdvancedModelRenderer(this);
        this.body3.setRotationPoint(0.0F, 0.0F, 2.0F);
        this.body2.addChild(body3);
        this.body3.cubeList.add(new ModelBox(body3, 0, 4, -1.0F, -0.99F, 0.0F, 2, 2, 1, 0.0F, false));

        this.body4 = new AdvancedModelRenderer(this);
        this.body4.setRotationPoint(0.0F, 0.0F, 0.25F);
        this.body3.addChild(body4);
        this.body4.cubeList.add(new ModelBox(body4, 2, 12, -0.5F, -1.5F, 0.0F, 1, 3, 3, 0.0F, false));

        this.body5 = new AdvancedModelRenderer(this);
        this.body5.setRotationPoint(0.0F, 0.0F, 3.0F);
        this.body4.addChild(body5);
        this.body5.cubeList.add(new ModelBox(body5, 0, 18, -0.49F, -1.51F, 0.0F, 1, 3, 2, 0.0F, false));

        this.body6 = new AdvancedModelRenderer(this);
        this.body6.setRotationPoint(0.0F, 0.0F, 2.0F);
        this.body5.addChild(body6);
        this.body6.cubeList.add(new ModelBox(body6, 0, 0, -0.51F, -1.0F, 0.0F, 1, 2, 2, 0.0F, false));

        this.body7 = new AdvancedModelRenderer(this);
        this.body7.setRotationPoint(0.0F, 0.0F, 2.0F);
        this.body6.addChild(body7);


        this.cube_r1 = new AdvancedModelRenderer(this);
        this.cube_r1.setRotationPoint(0.0F, 1.5F, -8.5F);
        this.body7.addChild(cube_r1);
        this.setRotateAngle(cube_r1, -1.0908F, 0.0F, 0.0F);
        this.cube_r1.cubeList.add(new ModelBox(cube_r1, 3, 10, -0.01F, -8.75F, 2.4F, 0, 1, 1, 0.0F, false));

        this.cube_r2 = new AdvancedModelRenderer(this);
        this.cube_r2.setRotationPoint(0.0F, 1.5F, -8.5F);
        this.body7.addChild(cube_r2);
        this.setRotateAngle(cube_r2, -0.3927F, 0.0F, 0.0F);
        this.cube_r2.cubeList.add(new ModelBox(cube_r2, 3, 10, 0.0F, -5.3F, 6.95F, 0, 1, 1, 0.0F, false));

        updateDefaultPose();
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        this.body.render(f5 * 0.28F);
    }
    public void renderStatic(float f) {
        //GlStateManager.pushMatrix();
        //GlStateManager.enableBlend();
        //GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        //GlStateManager.disableCull();
        this.body.render(0.01F);
        //GlStateManager.enableCull();
        //GlStateManager.disableBlend();
        //GlStateManager.popMatrix();
    }
    @Override
    public void renderStaticBook(float f) {
        //Rotations, positions and sizing:
        this.body.offsetY = -0.41875F;
        this.body.offsetX = 0.04375F;
        this.body.offsetZ = 1.8F;
        this.body.rotateAngleY = (float)Math.toRadians(120);
        this.body.rotateAngleX = (float)Math.toRadians(1);
        this.body.rotateAngleZ = (float)Math.toRadians(0);
        this.body.scaleChildren = true;
        float scaler = 1.0F;
        this.body.setScale(scaler, scaler, scaler);
        //Start of pose:
        this.setRotateAngle(body, 0.2F, 3.8F, 0.0F);
        this.setRotateAngle(body2, 0.0F, 0.2F, 0.0F);
        this.setRotateAngle(body3, 0.0F, 0.0F, 0.3F);
        this.setRotateAngle(body4, 0.0F, 0.0F, 0.3F);
        this.setRotateAngle(body5, 0.0F, 0.2F, 0.3F);
        this.setRotateAngle(body6, 0.0F, 0.0F, 0.2F);
        this.setRotateAngle(body7, 0.0F, 0.0F, 0.2F);
        //End of pose, now render the model:
        this.body.render(f);
        //Reset rotations, positions and sizing:
        this.body.setScale(1.0F, 1.0F, 1.0F);
        this.body.scaleChildren = false;
        resetToDefaultPose();

    }

    public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }

    @Override
    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity e) {
        final boolean beached = isBeached(e);
        super.setRotationAngles(f, f1, f2, f3, f4, f5, e);
        this.resetToDefaultPose();
        this.body.offsetY = 1.0F;

        //this.Tailfin.setScale(1.1F, 1.1F, 1.1F);
        AdvancedModelRenderer[] fishTail = {this.body2, this.body3, this.body4, this.body5, this.body6};
        float speed = 0.4F;
        if (beached) {
            speed = 0.8F;
        }
        if (e instanceof EntityLiving && !((EntityLiving) e).isAIDisabled()) {
            this.chainWave(fishTail, speed, 0.05F, -3, f2, 1);
            this.chainSwing(fishTail, speed, 0.4F, -3, f2, 0.8F);
            this.flap(body4, speed, 0.1F, false, 0, 0, f2, 0.8F);
            this.flap(body5, speed * 0.5F, 0.8F, false, 0, 0, f2, 0.8F);
            this.flap(body6, speed * 0.5F, 0.8F, false, 0, 0, f2, 0.8F);
            this.swing(body, speed * 0.5F, 0.8F, true, 0, 0, f2, 0.8F);
            if (beached) {
                this.body.rotateAngleZ = (float) Math.toRadians(90);
                this.body.offsetY = 1.0F;
                this.bob(body, -speed, 5F, false, f2, 1);
            }
        }
    }

    public void renderStaticFloor(float f) {
        resetToDefaultPose();
        this.setRotateAngle(body2, 0.0F, 0.2F, 0.0F);
        this.setRotateAngle(body3, 0.0F, 0.0F, 0.3F);
        this.setRotateAngle(body4, 0.0F, 0.0F, 0.3F);
        this.setRotateAngle(body5, 0.0F, 0.2F, 0.3F);
        this.setRotateAngle(body6, 0.0F, 0.0F, 0.2F);
        this.setRotateAngle(body7, 0.0F, 0.0F, 0.2F);
        this.body.offsetX = -0.0F;
        this.body.offsetY = -0.0270041F;
        this.body.offsetZ = 0.035F;
        this.body.render(0.01F);
        this.body.offsetX = this.body.offsetY = this.body.offsetZ = 0.0F;
        resetToDefaultPose();
    }

    public void renderStaticWall(float f) {
        resetToDefaultPose();
        this.setRotateAngle(body2, 0.0F, 0.2F, 0.0F);
        this.setRotateAngle(body3, 0.0F, 0.0F, 0.3F);
        this.setRotateAngle(body4, 0.0F, 0.0F, 0.3F);
        this.setRotateAngle(body5, 0.0F, 0.2F, 0.3F);
        this.setRotateAngle(body6, 0.0F, 0.0F, 0.2F);
        this.setRotateAngle(body7, 0.0F, 0.0F, 0.2F);
        this.body.rotateAngleX = 1.5707963F;
        this.body.offsetX = -0.0043111F;
        this.body.offsetY = -0.2310188F;
        this.body.offsetZ = -0.0060517F;
        this.body.render(0.01F);
        this.body.offsetX = this.body.offsetY = this.body.offsetZ = 0.0F;
        resetToDefaultPose();
    }
}
