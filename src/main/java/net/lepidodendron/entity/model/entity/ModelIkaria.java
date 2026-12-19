package net.lepidodendron.entity.model.entity;

import net.ilexiconn.llibrary.client.model.tools.AdvancedModelRenderer;
import net.lepidodendron.entity.EntityPrehistoricFloraIkaria;
import net.lepidodendron.entity.model.ModelBasePalaeopedia;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelIkaria extends ModelBasePalaeopedia {
    private final AdvancedModelRenderer main;

    public ModelIkaria() {
        textureWidth = 16;
        textureHeight = 16;

        main = new AdvancedModelRenderer(this);
        main.setRotationPoint(0.0F, 24.0F, 0.0F);
        main.cubeList.add(new ModelBox(main, 0, 0, -2.0F, -3.0F, -3.5F, 4, 3, 4, 0.0F, false));
        main.cubeList.add(new ModelBox(main, 7, 13, -1.5F, -2.0F, -4.5F, 3, 2, 1, 0.0F, false));
        main.cubeList.add(new ModelBox(main, 0, 8, -1.5F, -2.0F, 0.5F, 3, 2, 3, 0.0F, false));
        main.cubeList.add(new ModelBox(main, 0, 14, -1.0F, -1.0F, 3.5F, 2, 1, 1, 0.0F, false));

        updateDefaultPose();
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        this.main.render(f5);
    }

    @Override
    public void renderStaticBook(float f) {
        //Rotations, positions and sizing:
        this.main.offsetY = -1.67587F;
        this.main.offsetX = -0.13516F;
        this.main.rotateAngleY = (float)Math.toRadians(250.0);
        this.main.rotateAngleX = (float)Math.toRadians(25);
        this.main.rotateAngleZ = (float)Math.toRadians(-8);
        this.main.scaleChildren = true;
        float scaler = 6.14697F;
        this.main.setScale(scaler, scaler, scaler);
        //Start of pose:

        //End of pose, now render the model:
        this.main.render(f);
        //Reset rotations, positions and sizing:
        this.main.setScale(1.0F, 1.0F, 1.0F);
        this.main.scaleChildren = false;
        resetToDefaultPose();
    }

    public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }

    @Override
    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity e) {
        super.setRotationAngles(f, f1, f2, f3, f4, f5, e);
        this.resetToDefaultPose();

        //this.Body.offsetY = 0.383F;

        EntityPrehistoricFloraIkaria ee = (EntityPrehistoricFloraIkaria) e;

        this.main.scaleChildren = true;
        float scaler = ((float)(((double)ee.getSlitherStage())/10D) * 0.07F) + 1F;
        this.main.setScaleZ(scaler * 0.65F);
        float scaler2 = 2F - (float)((((double)ee.getSlitherStage())/10D) * 0.07F);
        this.main.setScaleX(scaler2 * 0.325F);

    }

    public void renderStaticFloor(float f) {
        resetToDefaultPose();
        this.main.offsetX = -0.0F;
        this.main.offsetY = 0.0933333F;
        this.main.offsetZ = -0.0F;
        this.main.render(0.01F);
        this.main.offsetX = this.main.offsetY = this.main.offsetZ = 0.0F;
        resetToDefaultPose();
    }
}
