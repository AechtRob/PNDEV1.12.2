package net.lepidodendron.entity.model.entity;

import net.ilexiconn.llibrary.client.model.ModelAnimator;
import net.ilexiconn.llibrary.client.model.tools.AdvancedModelRenderer;
import net.ilexiconn.llibrary.server.animation.IAnimatedEntity;
import net.lepidodendron.entity.base.EntityPrehistoricFloraAgeableBase;
import net.lepidodendron.entity.model.ModelBasePalaeopedia;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelBurrinjucosteus extends ModelBasePalaeopedia {
    private final AdvancedModelRenderer main;
    private final AdvancedModelRenderer cube_r1;
    private final AdvancedModelRenderer cube_r2;
    private final AdvancedModelRenderer cube_r3;
    private final AdvancedModelRenderer cube_r4;
    private final AdvancedModelRenderer cube_r5;
    private final AdvancedModelRenderer cube_r6;
    private final AdvancedModelRenderer cube_r7;
    private final AdvancedModelRenderer cube_r8;
    private final AdvancedModelRenderer cube_r9;
    private final AdvancedModelRenderer cube_r10;
    private final AdvancedModelRenderer cube_r11;
    private final AdvancedModelRenderer cube_r12;
    private final AdvancedModelRenderer cube_r13;
    private final AdvancedModelRenderer cube_r14;
    private final AdvancedModelRenderer cube_r15;
    private final AdvancedModelRenderer cube_r16;
    private final AdvancedModelRenderer cube_r17;
    private final AdvancedModelRenderer cube_r18;
    private final AdvancedModelRenderer cube_r19;
    private final AdvancedModelRenderer cube_r20;
    private final AdvancedModelRenderer cube_r21;
    private final AdvancedModelRenderer cube_r22;
    private final AdvancedModelRenderer cube_r23;
    private final AdvancedModelRenderer cube_r24;
    private final AdvancedModelRenderer cube_r25;
    private final AdvancedModelRenderer cube_r26;
    private final AdvancedModelRenderer frontLeftFin;
    private final AdvancedModelRenderer frontRightFin;
    private final AdvancedModelRenderer jaw;
    private final AdvancedModelRenderer cube_r27;
    private final AdvancedModelRenderer cube_r28;
    private final AdvancedModelRenderer cube_r29;
    private final AdvancedModelRenderer cube_r30;
    private final AdvancedModelRenderer cube_r31;
    private final AdvancedModelRenderer cube_r32;
    private final AdvancedModelRenderer cube_r33;
    private final AdvancedModelRenderer cube_r34;
    private final AdvancedModelRenderer cube_r35;
    private final AdvancedModelRenderer cube_r36;
    private final AdvancedModelRenderer cube_r37;
    private final AdvancedModelRenderer cube_r38;
    private final AdvancedModelRenderer body;
    private final AdvancedModelRenderer cube_r39;
    private final AdvancedModelRenderer tail;
    private final AdvancedModelRenderer cube_r40;
    private final AdvancedModelRenderer cube_r41;
    private final AdvancedModelRenderer backLeftFin;
    private final AdvancedModelRenderer cube_r42;
    private final AdvancedModelRenderer backRightFin;
    private final AdvancedModelRenderer cube_r43;
    private final AdvancedModelRenderer tail2;
    private final AdvancedModelRenderer cube_r44;
    private final AdvancedModelRenderer cube_r45;
    private final AdvancedModelRenderer tail3;
    private final AdvancedModelRenderer cube_r46;
    private final AdvancedModelRenderer tail4;
    private final AdvancedModelRenderer cube_r47;
    private final AdvancedModelRenderer cube_r48;
    private ModelAnimator animator;

    public ModelBurrinjucosteus() {
        animator = ModelAnimator.create();

        this.textureWidth = 80;
        this.textureHeight = 80;

        this.main = new AdvancedModelRenderer(this);
        this.main.setRotationPoint(0.0F, 22.6F, 0.0F);
        this.main.cubeList.add(new ModelBox(main, 0, 0, -5.5F, -3.5759F, -1.052F, 11, 5, 6, 0.0F, false));

        this.cube_r1 = new AdvancedModelRenderer(this);
        this.cube_r1.setRotationPoint(0.0367F, 0.4332F, -7.223F);
        this.main.addChild(cube_r1);
        this.setRotateAngle(cube_r1, 0.0F, -0.0941F, 0.0F);
        this.cube_r1.cubeList.add(new ModelBox(cube_r1, 54, 79, -1.0F, -0.5F, 0.0F, 2, 1, 0, 0.0F, false));

        this.cube_r2 = new AdvancedModelRenderer(this);
        this.cube_r2.setRotationPoint(-1.5F, -1.0F, -8.0F);
        this.main.addChild(cube_r2);
        this.setRotateAngle(cube_r2, 0.0998F, 0.648F, 0.1644F);
        this.cube_r2.cubeList.add(new ModelBox(cube_r2, 53, 79, -3.0F, 1.0F, 1.0F, 3, 1, 0, 0.0F, true));

        this.cube_r3 = new AdvancedModelRenderer(this);
        this.cube_r3.setRotationPoint(-1.5F, -1.0F, -8.0F);
        this.main.addChild(cube_r3);
        this.setRotateAngle(cube_r3, -0.0998F, 0.648F, -0.1644F);
        this.cube_r3.cubeList.add(new ModelBox(cube_r3, 65, 53, -3.0F, 0.0F, 0.0F, 3, 1, 3, 0.0F, true));

        this.cube_r4 = new AdvancedModelRenderer(this);
        this.cube_r4.setRotationPoint(-3.8801F, -0.5F, -6.1737F);
        this.main.addChild(cube_r4);
        this.setRotateAngle(cube_r4, 0.0F, 0.9599F, 0.0F);
        this.cube_r4.cubeList.add(new ModelBox(cube_r4, 0, 66, -2.85F, -0.1F, 0.05F, 3, 1, 3, 0.0F, true));

        this.cube_r5 = new AdvancedModelRenderer(this);
        this.cube_r5.setRotationPoint(-4.0117F, 0.4F, -3.492F);
        this.main.addChild(cube_r5);
        this.setRotateAngle(cube_r5, 0.0F, 1.3526F, 0.0F);
        this.cube_r5.cubeList.add(new ModelBox(cube_r5, 13, 66, -3.0F, -1.0F, -1.5F, 3, 1, 3, 0.006F, true));

        this.cube_r6 = new AdvancedModelRenderer(this);
        this.cube_r6.setRotationPoint(4.0117F, 0.4F, -3.492F);
        this.main.addChild(cube_r6);
        this.setRotateAngle(cube_r6, 0.0F, -1.3526F, 0.0F);
        this.cube_r6.cubeList.add(new ModelBox(cube_r6, 13, 66, 0.0F, -1.0F, -1.5F, 3, 1, 3, 0.006F, false));

        this.cube_r7 = new AdvancedModelRenderer(this);
        this.cube_r7.setRotationPoint(3.8801F, -0.5F, -6.1737F);
        this.main.addChild(cube_r7);
        this.setRotateAngle(cube_r7, 0.0F, -0.9599F, 0.0F);
        this.cube_r7.cubeList.add(new ModelBox(cube_r7, 0, 66, -0.15F, -0.1F, 0.05F, 3, 1, 3, 0.0F, false));

        this.cube_r8 = new AdvancedModelRenderer(this);
        this.cube_r8.setRotationPoint(1.5F, -1.0F, -8.0F);
        this.main.addChild(cube_r8);
        this.setRotateAngle(cube_r8, 0.0998F, -0.648F, -0.1644F);
        this.cube_r8.cubeList.add(new ModelBox(cube_r8, 53, 79, 0.0F, 1.0F, 1.0F, 3, 1, 0, 0.0F, false));

        this.cube_r9 = new AdvancedModelRenderer(this);
        this.cube_r9.setRotationPoint(1.5F, -1.0F, -8.0F);
        this.main.addChild(cube_r9);
        this.setRotateAngle(cube_r9, -0.0998F, -0.648F, 0.1644F);
        this.cube_r9.cubeList.add(new ModelBox(cube_r9, 65, 53, 0.0F, 0.0F, 0.0F, 3, 1, 3, 0.0F, false));

        this.cube_r10 = new AdvancedModelRenderer(this);
        this.cube_r10.setRotationPoint(0.5F, 0.4241F, -1.027F);
        this.main.addChild(cube_r10);
        this.setRotateAngle(cube_r10, -0.0829F, 0.0F, 0.0F);
        this.cube_r10.cubeList.add(new ModelBox(cube_r10, 52, 30, -4.0F, -1.0F, -4.025F, 7, 1, 4, 0.0F, false));

        this.cube_r11 = new AdvancedModelRenderer(this);
        this.cube_r11.setRotationPoint(-6.325F, -0.8759F, -1.052F);
        this.main.addChild(cube_r11);
        this.setRotateAngle(cube_r11, -0.0262F, -0.2443F, 0.0F);
        this.cube_r11.cubeList.add(new ModelBox(cube_r11, 0, 59, 0.125F, 0.075F, -0.275F, 3, 2, 4, 0.0F, true));

        this.cube_r12 = new AdvancedModelRenderer(this);
        this.cube_r12.setRotationPoint(-6.25F, -1.0759F, -1.052F);
        this.main.addChild(cube_r12);
        this.setRotateAngle(cube_r12, 0.0F, -0.0349F, 0.0F);
        this.cube_r12.cubeList.add(new ModelBox(cube_r12, 52, 19, 0.125F, -1.925F, -0.275F, 3, 4, 6, 0.0F, true));

        this.cube_r13 = new AdvancedModelRenderer(this);
        this.cube_r13.setRotationPoint(-7.0332F, -1.0759F, 4.8967F);
        this.main.addChild(cube_r13);
        this.setRotateAngle(cube_r13, 0.0F, 0.3578F, 0.0F);
        this.cube_r13.cubeList.add(new ModelBox(cube_r13, 57, 58, 0.8F, -1.925F, 0.0F, 2, 4, 5, -0.003F, true));

        this.cube_r14 = new AdvancedModelRenderer(this);
        this.cube_r14.setRotationPoint(7.0332F, -1.0759F, 4.8967F);
        this.main.addChild(cube_r14);
        this.setRotateAngle(cube_r14, 0.0F, -0.3578F, 0.0F);
        this.cube_r14.cubeList.add(new ModelBox(cube_r14, 57, 58, -2.8F, -1.925F, 0.0F, 2, 4, 5, -0.003F, false));

        this.cube_r15 = new AdvancedModelRenderer(this);
        this.cube_r15.setRotationPoint(6.325F, -0.8759F, -1.052F);
        this.main.addChild(cube_r15);
        this.setRotateAngle(cube_r15, -0.0262F, 0.2443F, 0.0F);
        this.cube_r15.cubeList.add(new ModelBox(cube_r15, 0, 59, -3.125F, 0.075F, -0.275F, 3, 2, 4, 0.0F, false));

        this.cube_r16 = new AdvancedModelRenderer(this);
        this.cube_r16.setRotationPoint(6.25F, -1.0759F, -1.052F);
        this.main.addChild(cube_r16);
        this.setRotateAngle(cube_r16, 0.0F, 0.0349F, 0.0F);
        this.cube_r16.cubeList.add(new ModelBox(cube_r16, 52, 19, -3.125F, -1.925F, -0.275F, 3, 4, 6, 0.0F, false));

        this.cube_r17 = new AdvancedModelRenderer(this);
        this.cube_r17.setRotationPoint(-1.8473F, -1.186F, -6.1951F);
        this.main.addChild(cube_r17);
        this.setRotateAngle(cube_r17, 0.8925F, -0.1375F, -0.9123F);
        this.cube_r17.cubeList.add(new ModelBox(cube_r17, 15, 59, -0.6F, -1.1F, -0.5F, 1, 2, 1, 0.0F, true));

        this.cube_r18 = new AdvancedModelRenderer(this);
        this.cube_r18.setRotationPoint(-1.5F, -1.0F, -8.0F);
        this.main.addChild(cube_r18);
        this.setRotateAngle(cube_r18, 0.3748F, -0.7239F, -0.0824F);
        this.cube_r18.cubeList.add(new ModelBox(cube_r18, 62, 0, 0.0F, 0.0F, 0.0F, 2, 2, 4, 0.0F, true));

        this.cube_r19 = new AdvancedModelRenderer(this);
        this.cube_r19.setRotationPoint(-5.3141F, -2.8749F, -1.5144F);
        this.main.addChild(cube_r19);
        this.setRotateAngle(cube_r19, 0.1711F, -0.3239F, -0.0393F);
        this.cube_r19.cubeList.add(new ModelBox(cube_r19, 40, 58, -0.225F, 0.0F, -4.0F, 3, 3, 5, 0.0F, true));

        this.cube_r20 = new AdvancedModelRenderer(this);
        this.cube_r20.setRotationPoint(1.8473F, -1.186F, -6.1951F);
        this.main.addChild(cube_r20);
        this.setRotateAngle(cube_r20, 0.8925F, 0.1375F, 0.9123F);
        this.cube_r20.cubeList.add(new ModelBox(cube_r20, 15, 59, -0.4F, -1.1F, -0.5F, 1, 2, 1, 0.0F, false));

        this.cube_r21 = new AdvancedModelRenderer(this);
        this.cube_r21.setRotationPoint(-0.5F, -3.1732F, -3.5426F);
        this.main.addChild(cube_r21);
        this.setRotateAngle(cube_r21, 0.1222F, 0.0F, 0.0F);
        this.cube_r21.cubeList.add(new ModelBox(cube_r21, 52, 36, -3.5F, 0.0F, 0.0F, 8, 2, 3, 0.0F, false));

        this.cube_r22 = new AdvancedModelRenderer(this);
        this.cube_r22.setRotationPoint(0.0F, -2.1471F, -6.3617F);
        this.main.addChild(cube_r22);
        this.setRotateAngle(cube_r22, 0.3491F, 0.0F, 0.0F);
        this.cube_r22.cubeList.add(new ModelBox(cube_r22, 52, 42, -2.5F, 0.0F, 0.0F, 5, 2, 3, 0.0F, false));

        this.cube_r23 = new AdvancedModelRenderer(this);
        this.cube_r23.setRotationPoint(5.3141F, -2.8749F, -1.5144F);
        this.main.addChild(cube_r23);
        this.setRotateAngle(cube_r23, 0.1711F, 0.3239F, 0.0393F);
        this.cube_r23.cubeList.add(new ModelBox(cube_r23, 40, 58, -2.775F, 0.0F, -4.0F, 3, 3, 5, 0.0F, false));

        this.cube_r24 = new AdvancedModelRenderer(this);
        this.cube_r24.setRotationPoint(1.5F, -1.0F, -8.0F);
        this.main.addChild(cube_r24);
        this.setRotateAngle(cube_r24, 0.3748F, 0.7239F, 0.0824F);
        this.cube_r24.cubeList.add(new ModelBox(cube_r24, 62, 0, -2.0F, 0.0F, 0.0F, 2, 2, 4, 0.0F, false));

        this.cube_r25 = new AdvancedModelRenderer(this);
        this.cube_r25.setRotationPoint(0.0F, -1.0F, -8.0F);
        this.main.addChild(cube_r25);
        this.setRotateAngle(cube_r25, 0.6109F, 0.0F, 0.0F);
        this.cube_r25.cubeList.add(new ModelBox(cube_r25, 64, 15, -1.5F, 0.0F, 0.0F, 3, 1, 2, 0.0F, false));

        this.cube_r26 = new AdvancedModelRenderer(this);
        this.cube_r26.setRotationPoint(0.0F, -1.0F, -8.0F);
        this.main.addChild(cube_r26);
        this.setRotateAngle(cube_r26, -0.0305F, 0.0F, 0.0F);
        this.cube_r26.cubeList.add(new ModelBox(cube_r26, 65, 48, -1.5F, 0.0F, 0.0F, 3, 1, 3, 0.003F, false));

        this.frontLeftFin = new AdvancedModelRenderer(this);
        this.frontLeftFin.setRotationPoint(6.7751F, 0.3547F, 2.4841F);
        this.main.addChild(frontLeftFin);
        this.setRotateAngle(frontLeftFin, -0.0475F, -0.346F, 0.1392F);
        this.frontLeftFin.cubeList.add(new ModelBox(frontLeftFin, 33, 12, -0.5F, 0.0F, 0.0F, 9, 0, 6, 0.0F, false));

        this.frontRightFin = new AdvancedModelRenderer(this);
        this.frontRightFin.setRotationPoint(-6.7751F, 0.3547F, 2.4841F);
        this.main.addChild(frontRightFin);
        this.setRotateAngle(frontRightFin, -0.0475F, 0.346F, -0.1392F);
        this.frontRightFin.cubeList.add(new ModelBox(frontRightFin, 33, 12, -8.5F, 0.0F, 0.0F, 9, 0, 6, 0.0F, true));

        this.jaw = new AdvancedModelRenderer(this);
        this.jaw.setRotationPoint(-0.0291F, 0.0855F, -1.0918F);
        this.main.addChild(jaw);


        this.cube_r27 = new AdvancedModelRenderer(this);
        this.cube_r27.setRotationPoint(-5.5717F, -0.8855F, -2.5495F);
        this.jaw.addChild(cube_r27);
        this.setRotateAngle(cube_r27, 0.0F, 1.3526F, 0.0F);
        this.cube_r27.cubeList.add(new ModelBox(cube_r27, 26, 66, -2.925F, 0.9F, 0.15F, 3, 1, 3, 0.006F, true));

        this.cube_r28 = new AdvancedModelRenderer(this);
        this.cube_r28.setRotationPoint(-3.8509F, -0.8855F, -5.007F);
        this.jaw.addChild(cube_r28);
        this.setRotateAngle(cube_r28, 0.0F, 0.9599F, 0.0F);
        this.cube_r28.cubeList.add(new ModelBox(cube_r28, 65, 68, -2.9F, 0.9F, 0.1F, 3, 1, 3, 0.0F, true));

        this.cube_r29 = new AdvancedModelRenderer(this);
        this.cube_r29.setRotationPoint(-1.3673F, -0.394F, -6.9127F);
        this.jaw.addChild(cube_r29);
        this.setRotateAngle(cube_r29, -0.1379F, 0.6519F, -0.1264F);
        this.cube_r29.cubeList.add(new ModelBox(cube_r29, 39, 67, -3.15F, 0.0F, 0.075F, 3, 1, 3, 0.0F, true));

        this.cube_r30 = new AdvancedModelRenderer(this);
        this.cube_r30.setRotationPoint(5.6299F, -0.8855F, -2.5495F);
        this.jaw.addChild(cube_r30);
        this.setRotateAngle(cube_r30, 0.0F, -1.3526F, 0.0F);
        this.cube_r30.cubeList.add(new ModelBox(cube_r30, 26, 66, -0.075F, 0.9F, 0.15F, 3, 1, 3, 0.006F, false));

        this.cube_r31 = new AdvancedModelRenderer(this);
        this.cube_r31.setRotationPoint(3.9092F, -0.8855F, -5.007F);
        this.jaw.addChild(cube_r31);
        this.setRotateAngle(cube_r31, 0.0F, -0.9599F, 0.0F);
        this.cube_r31.cubeList.add(new ModelBox(cube_r31, 65, 68, -0.1F, 0.9F, 0.1F, 3, 1, 3, 0.0F, false));

        this.cube_r32 = new AdvancedModelRenderer(this);
        this.cube_r32.setRotationPoint(-2.6604F, -0.508F, -3.9343F);
        this.jaw.addChild(cube_r32);
        this.setRotateAngle(cube_r32, -0.2077F, 0.8165F, -0.2245F);
        this.cube_r32.cubeList.add(new ModelBox(cube_r32, 26, 76, -3.4F, 0.0F, -0.5F, 6, 1, 0, 0.0F, true));

        this.cube_r33 = new AdvancedModelRenderer(this);
        this.cube_r33.setRotationPoint(-1.2595F, -0.4317F, -6.2346F);
        this.jaw.addChild(cube_r33);
        this.setRotateAngle(cube_r33, -1.5587F, 1.4291F, -1.6307F);
        this.cube_r33.cubeList.add(new ModelBox(cube_r33, 25, 75, 0.0F, -0.5F, 0.0F, 0, 1, 1, 0.0F, true));

        this.cube_r34 = new AdvancedModelRenderer(this);
        this.cube_r34.setRotationPoint(1.3177F, -0.4317F, -6.2346F);
        this.jaw.addChild(cube_r34);
        this.setRotateAngle(cube_r34, -1.5587F, -1.4291F, 1.6307F);
        this.cube_r34.cubeList.add(new ModelBox(cube_r34, 25, 75, 0.0F, -0.5F, 0.0F, 0, 1, 1, 0.0F, false));

        this.cube_r35 = new AdvancedModelRenderer(this);
        this.cube_r35.setRotationPoint(2.7186F, -0.508F, -3.9343F);
        this.jaw.addChild(cube_r35);
        this.setRotateAngle(cube_r35, -0.2077F, -0.8165F, 0.2245F);
        this.cube_r35.cubeList.add(new ModelBox(cube_r35, 26, 76, -2.6F, 0.0F, -0.5F, 6, 1, 0, 0.0F, false));

        this.cube_r36 = new AdvancedModelRenderer(this);
        this.cube_r36.setRotationPoint(1.4256F, -0.394F, -6.9127F);
        this.jaw.addChild(cube_r36);
        this.setRotateAngle(cube_r36, -0.1379F, -0.6519F, 0.1264F);
        this.cube_r36.cubeList.add(new ModelBox(cube_r36, 39, 67, 0.15F, 0.0F, 0.075F, 3, 1, 3, 0.0F, false));

        this.cube_r37 = new AdvancedModelRenderer(this);
        this.cube_r37.setRotationPoint(0.0291F, -0.2926F, -3.8465F);
        this.jaw.addChild(cube_r37);
        this.setRotateAngle(cube_r37, -0.0698F, 0.0F, 0.0F);
        this.cube_r37.cubeList.add(new ModelBox(cube_r37, 25, 41, -4.0F, 0.275F, -0.1F, 8, 1, 5, 0.003F, false));

        this.cube_r38 = new AdvancedModelRenderer(this);
        this.cube_r38.setRotationPoint(0.0291F, -0.3859F, -6.8638F);
        this.jaw.addChild(cube_r38);
        this.setRotateAngle(cube_r38, -0.1222F, 0.0F, 0.0F);
        this.cube_r38.cubeList.add(new ModelBox(cube_r38, 52, 68, -1.5F, 0.0F, 0.0F, 3, 1, 3, 0.0F, false));

        this.body = new AdvancedModelRenderer(this);
        this.body.setRotationPoint(0.0F, 0.0F, -0.5F);
        this.main.addChild(body);
        this.body.cubeList.add(new ModelBox(body, 0, 12, -4.5F, -3.5759F, 4.948F, 9, 5, 7, -0.003F, false));

        this.cube_r39 = new AdvancedModelRenderer(this);
        this.cube_r39.setRotationPoint(-4.5F, -3.5759F, 5.598F);
        this.body.addChild(cube_r39);
        this.setRotateAngle(cube_r39, -0.1745F, 0.0F, 0.0F);
        this.cube_r39.cubeList.add(new ModelBox(cube_r39, 64, 7, 4.5F, -2.0F, 0.0F, 0, 2, 5, 0.0F, false));

        this.tail = new AdvancedModelRenderer(this);
        this.tail.setRotationPoint(0.0F, -1.7834F, 10.872F);
        this.body.addChild(tail);


        this.cube_r40 = new AdvancedModelRenderer(this);
        this.cube_r40.setRotationPoint(0.5F, 2.5979F, 6.838F);
        this.tail.addChild(cube_r40);
        this.setRotateAngle(cube_r40, 0.0873F, 0.0F, 0.0F);
        this.cube_r40.cubeList.add(new ModelBox(cube_r40, 35, 0, -3.5F, -1.0F, -7.0F, 6, 1, 7, -0.006F, false));

        this.cube_r41 = new AdvancedModelRenderer(this);
        this.cube_r41.setRotationPoint(0.0F, -1.7925F, 0.076F);
        this.tail.addChild(cube_r41);
        this.setRotateAngle(cube_r41, -0.0524F, 0.0F, 0.0F);
        this.cube_r41.cubeList.add(new ModelBox(cube_r41, 0, 25, -3.5F, 0.025F, 0.0F, 7, 4, 7, 0.0F, false));

        this.backLeftFin = new AdvancedModelRenderer(this);
        this.backLeftFin.setRotationPoint(3.0256F, 2.6013F, 0.5183F);
        this.tail.addChild(backLeftFin);
        this.setRotateAngle(backLeftFin, 0.0165F, 0.1247F, 0.2554F);


        this.cube_r42 = new AdvancedModelRenderer(this);
        this.cube_r42.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.backLeftFin.addChild(cube_r42);
        this.setRotateAngle(cube_r42, 0.0F, -0.48F, 0.0F);
        this.cube_r42.cubeList.add(new ModelBox(cube_r42, 33, 19, 0.0F, 0.0F, 0.0F, 5, 0, 4, 0.0F, false));

        this.backRightFin = new AdvancedModelRenderer(this);
        this.backRightFin.setRotationPoint(-3.0256F, 2.6013F, 0.5183F);
        this.tail.addChild(backRightFin);
        this.setRotateAngle(backRightFin, 0.0165F, -0.1247F, -0.2554F);


        this.cube_r43 = new AdvancedModelRenderer(this);
        this.cube_r43.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.backRightFin.addChild(cube_r43);
        this.setRotateAngle(cube_r43, 0.0F, 0.48F, 0.0F);
        this.cube_r43.cubeList.add(new ModelBox(cube_r43, 33, 19, -5.0F, 0.0F, 0.0F, 5, 0, 4, 0.0F, true));

        this.tail2 = new AdvancedModelRenderer(this);
        this.tail2.setRotationPoint(0.0F, -0.2017F, 5.9926F);
        this.tail.addChild(tail2);


        this.cube_r44 = new AdvancedModelRenderer(this);
        this.cube_r44.setRotationPoint(-0.5F, 2.2902F, 6.8571F);
        this.tail2.addChild(cube_r44);
        this.setRotateAngle(cube_r44, 0.0785F, 0.0F, 0.0F);
        this.cube_r44.cubeList.add(new ModelBox(cube_r44, 21, 48, -1.5F, -1.0F, -7.0F, 4, 1, 7, 0.0F, false));

        this.cube_r45 = new AdvancedModelRenderer(this);
        this.cube_r45.setRotationPoint(0.0F, -1.1908F, 0.0834F);
        this.tail2.addChild(cube_r45);
        this.setRotateAngle(cube_r45, -0.0698F, 0.0F, 0.0F);
        this.cube_r45.cubeList.add(new ModelBox(cube_r45, 0, 37, -2.5F, 0.0F, 0.0F, 5, 3, 7, 0.0F, false));

        this.tail3 = new AdvancedModelRenderer(this);
        this.tail3.setRotationPoint(0.0F, 0.384F, 6.1011F);
        this.tail2.addChild(tail3);
        this.tail3.cubeList.add(new ModelBox(tail3, 44, 48, -1.5F, -1.0747F, -0.0177F, 3, 2, 7, 0.0F, false));

        this.cube_r46 = new AdvancedModelRenderer(this);
        this.cube_r46.setRotationPoint(-0.5F, 0.9253F, 6.9823F);
        this.tail3.addChild(cube_r46);
        this.setRotateAngle(cube_r46, 0.1396F, 0.0F, 0.0F);
        this.cube_r46.cubeList.add(new ModelBox(cube_r46, 21, 57, -0.5F, -1.0F, -7.0F, 2, 1, 7, 0.0F, false));

        this.tail4 = new AdvancedModelRenderer(this);
        this.tail4.setRotationPoint(0.0F, -0.8425F, 6.271F);
        this.tail3.addChild(tail4);


        this.cube_r47 = new AdvancedModelRenderer(this);
        this.cube_r47.setRotationPoint(0.0F, 1.7203F, 0.1442F);
        this.tail4.addChild(cube_r47);
        this.setRotateAngle(cube_r47, 0.432F, 0.0F, 0.0F);
        this.cube_r47.cubeList.add(new ModelBox(cube_r47, 69, 42, -0.5F, -1.0F, 0.575F, 1, 1, 4, -0.006F, false));

        this.cube_r48 = new AdvancedModelRenderer(this);
        this.cube_r48.setRotationPoint(-0.5F, -0.2323F, -0.2887F);
        this.tail4.addChild(cube_r48);
        this.setRotateAngle(cube_r48, 0.2182F, 0.0F, 0.0F);
        this.cube_r48.cubeList.add(new ModelBox(cube_r48, 29, 25, 0.5F, 0.0F, 0.0F, 0, 4, 11, 0.0F, false));
        this.cube_r48.cubeList.add(new ModelBox(cube_r48, 0, 48, 0.0F, 0.0F, 0.0F, 1, 1, 9, 0.0F, false));

        updateDefaultPose();
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        this.main.render(f5);
    }

    public void renderStaticWall(float f) {
        resetToDefaultPose();
        this.main.rotateAngleZ = (float) Math.toRadians(0);
        this.main.rotateAngleY = (float) Math.toRadians(180);
        this.main.rotateAngleX = (float) Math.toRadians(270);
        this.main.offsetX = -0.0F;
        this.main.offsetY = -0.3858681F;
        this.main.offsetZ = -0.0220772F;
        this.main.render(0.01F);
        this.main.offsetX = this.main.offsetY = this.main.offsetZ = 0.0F;
        resetToDefaultPose();
    }
    public void renderStaticFloor(float f) {
        resetToDefaultPose();
        this.main.offsetX = -0.0F;
        this.main.offsetY = -0.1567101F;
        this.main.offsetZ = -0.01948F;
        this.main.render(0.01F);
        this.main.offsetX = this.main.offsetY = this.main.offsetZ = 0.0F;
        resetToDefaultPose();
    }

    @Override
    public void renderStaticBook(float f) {
        //Rotations, positions and sizing:
        this.main.offsetY = -0.4125F;
        this.main.offsetX = 0.62864F;
        this.main.offsetZ = 2.0F;
        this.main.rotateAngleY = (float)Math.toRadians(120);
        this.main.rotateAngleX = (float)Math.toRadians(1);
        this.main.rotateAngleZ = (float)Math.toRadians(0);
        this.main.scaleChildren = true;
        float scaler = 0.80197F;
        this.main.setScale(scaler, scaler, scaler);
        //Start of pose:
        this.setRotateAngle(main, 0.6F, 4.3854F, -0.2F);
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
        final boolean beached = isBeached(e);
        super.setRotationAngles(f, f1, f2, f3, f4, f5, e);
        this.resetToDefaultPose();

        //this.head.offsetY = 0.8F;

        AdvancedModelRenderer[] fishTail = {this.tail, this.tail2, this.tail3, this.tail4};

        float speed = 0.186F;
        EntityPrehistoricFloraAgeableBase ee = (EntityPrehistoricFloraAgeableBase) e;
        if (ee.getIsFast()) {
            speed = speed * 2.6F;
        }
        float still = 1f;
        if (f3 == 0.0F) {
            still = 0.8F;
        }
        if (beached) {
            speed = 0.26F;
        }
        this.main.offsetZ = -0.5F;

        //this.head.rotateAngleY += f3 / (180F / (float) Math.PI);
        //this.head.rotateAngleX += f4 / (180F / (float) Math.PI);

        //if (f3 != 0.0F) {this.walk(Jaw, (float) (speed * 1.5), 0.2F, true, 0, 0, f2, 1);}
        if (!beached) {
            this.chainWave(fishTail, speed * still, 0.02F * still, -0.2, f2, 0.8F * still);
            this.chainSwing(fishTail, speed * still, 0.29F * still, -0.85, f2, 0.5F * still);
            this.swing(main, speed, 0.2F, true, 0, 0, f2, 0.8F);
        }
        else {
            this.swing(main, speed, 0.1F, true, 0, 0, f2, 0.5F);
        }
        this.flap(frontLeftFin, (float) (speed * 0.65), 0.28F, false, 0.8F, 0, f2, 0.5F);
        this.swing(frontLeftFin, (float) (speed * 0.65), 0.18F, true, 0, 0, f2, 0.5F);
        this.flap(frontRightFin, (float) (speed * 0.65), -0.28F, false, 0.8F, 0, f2, 0.5F);
        this.swing(frontRightFin, (float) (speed * 0.65), -0.18F, true, 0, 0, f2, 0.5F);

        this.flap(backLeftFin, (float) (speed * 0.65), 0.28F, false, 1.8F, 0, f2, 0.5F);
        this.swing(backLeftFin, (float) (speed * 0.65), 0.18F, true, 1, 0, f2, 0.5F);
        this.flap(backRightFin, (float) (speed * 0.65), -0.28F, false, 1.8F, 0, f2, 0.5F);
        this.swing(backRightFin, (float) (speed * 0.65), -0.18F, true, 1, 0, f2, 0.5F);


        if (beached) {
//            this.main.rotateAngleZ = (float) Math.toRadians(270);
//            this.body.offsetY = -0.05F;
            this.bob(main, -speed * 1.9F, 2.5F, false, f2, 1);
            this.chainWave(fishTail, speed * 1.7F, 0.028F, -3, f2, 1F * still);
            this.chainSwing(fishTail, speed * 1.7F, 0.15F, -3, f2, 1F * still);

        }

    }
    public void animate(IAnimatedEntity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        EntityPrehistoricFloraAgeableBase e = (EntityPrehistoricFloraAgeableBase) entity;
        animator.update(entity);
        this.resetToDefaultPose();
        setRotationAngles(f, f1, f2, f3, f4, f5, (Entity) entity);

        animator.setAnimation(e.ATTACK_ANIMATION);
        animator.startKeyframe(8);
        animator.rotate(this.jaw, (float) Math.toRadians(40), (float) Math.toRadians(0), (float) Math.toRadians(0));
        animator.endKeyframe();
        animator.setStaticKeyframe(5);
        animator.resetKeyframe(2);

        animator.setAnimation(e.ROAR_ANIMATION);
        animator.startKeyframe(8);
        animator.rotate(this.jaw, (float) Math.toRadians(37.5), (float) Math.toRadians(0), (float) Math.toRadians(0));
        animator.endKeyframe();
        animator.setStaticKeyframe(5);
        animator.resetKeyframe(2);

    }
}
