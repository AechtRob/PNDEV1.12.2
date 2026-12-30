package net.lepidodendron.entity.model.entity;

import net.minecraft.util.math.MathHelper;
import net.ilexiconn.llibrary.client.model.ModelAnimator;
import net.ilexiconn.llibrary.client.model.tools.AdvancedModelRenderer;
import net.ilexiconn.llibrary.server.animation.IAnimatedEntity;
import net.lepidodendron.entity.EntityPrehistoricFloraRhomaleosaurus;
import net.lepidodendron.entity.model.ModelBasePalaeopedia;
import net.minecraft.client.model.ModelBox;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public class ModelRhomaleosaurus extends ModelBasePalaeopedia {
    private final AdvancedModelRenderer root;
    private final AdvancedModelRenderer Hips;
    private final AdvancedModelRenderer Bodymiddle;
    private final AdvancedModelRenderer Bodyfront;
    private final AdvancedModelRenderer Neck1;
    private final AdvancedModelRenderer Neck2;
    private final AdvancedModelRenderer Neck3;
    private final AdvancedModelRenderer Neck4;
    private final AdvancedModelRenderer Head;
    private final AdvancedModelRenderer Headslope_r1;
    private final AdvancedModelRenderer Lowerjaw;
    private final AdvancedModelRenderer Lowerfrontteeth_r1;
    private final AdvancedModelRenderer Rightlowerfang_r1;
    private final AdvancedModelRenderer Rightlowerfrontteeth_r1;
    private final AdvancedModelRenderer Leftlowerfangdetail_r1;
    private final AdvancedModelRenderer Leftlowerfrontteeth_r1;
    private final AdvancedModelRenderer Rightlowermiddleteeth_r1;
    private final AdvancedModelRenderer Leftlowermiddleteeth_r1;
    private final AdvancedModelRenderer Lowerbackteeth_r1;
    private final AdvancedModelRenderer Lowerjawfrontslope_r1;
    private final AdvancedModelRenderer Lowerjawfront_r1;
    private final AdvancedModelRenderer Lowerjawmiddleslope_r1;
    private final AdvancedModelRenderer Lowerjawmiddlefront_r1;
    private final AdvancedModelRenderer Lowerjawbackslopeslope_r1;
    private final AdvancedModelRenderer Lowerjawmiddlebase_r1;
    private final AdvancedModelRenderer Masseter;
    private final AdvancedModelRenderer Upperjawbase;
    private final AdvancedModelRenderer Upperfrontteeth_r1;
    private final AdvancedModelRenderer Rightupperfronttooth_r1;
    private final AdvancedModelRenderer Leftupperfronttooth_r1;
    private final AdvancedModelRenderer Rightuppermfrnttooth_r1;
    private final AdvancedModelRenderer Leftuppermfrnttooth_r1;
    private final AdvancedModelRenderer Rightuppermiddleteeth_r1;
    private final AdvancedModelRenderer Leftuppermiddleteeth_r1;
    private final AdvancedModelRenderer Upperbackteeth_r1;
    private final AdvancedModelRenderer Upperjawslope_r1;
    private final AdvancedModelRenderer Upperjawfront_r1;
    private final AdvancedModelRenderer Upperjawmiddle_r1;
    private final AdvancedModelRenderer Orbitflesh;
    private final AdvancedModelRenderer Lefteye;
    private final AdvancedModelRenderer Righteye;
    private final AdvancedModelRenderer Leftfrontflipper1;
    private final AdvancedModelRenderer Leftfrontflipper2;
    private final AdvancedModelRenderer Leftfrontflipper3;
    private final AdvancedModelRenderer Rightfrontflipper1;
    private final AdvancedModelRenderer Rightfrontflipper2;
    private final AdvancedModelRenderer Rightfrontflipper3;
    private final AdvancedModelRenderer Tail1;
    private final AdvancedModelRenderer Tail2;
    private final AdvancedModelRenderer Tail3;
    private final AdvancedModelRenderer Tailfluke1;
    private final AdvancedModelRenderer Tail4;
    private final AdvancedModelRenderer Tailfluke2;
    private final AdvancedModelRenderer Tailfluke3;
    private final AdvancedModelRenderer Lefthindflipper1;
    private final AdvancedModelRenderer Lefthindflipper2;
    private final AdvancedModelRenderer Lefthindflipper3;
    private final AdvancedModelRenderer Righthindflipper1;
    private final AdvancedModelRenderer Righthindflipper2;
    private final AdvancedModelRenderer Righthindflipper3;

    private ModelAnimator animator;

    public ModelRhomaleosaurus() {
        this.textureWidth = 200;
        this.textureHeight = 200;

        this.root = new AdvancedModelRenderer(this);
        this.root.setRotationPoint(0.0F, 17.0F, 0.0F);


        this.Hips = new AdvancedModelRenderer(this);
        this.Hips.setRotationPoint(0.0F, -4.0F, 17.5F);
        this.root.addChild(Hips);
        this.setRotateAngle(Hips, -0.1061F, 0.0F, 0.0F);
        this.Hips.cubeList.add(new ModelBox(Hips, 0, 141, -8.5F, -3.0F, 0.0F, 17, 12, 13, 0.0F, true));

        this.Bodymiddle = new AdvancedModelRenderer(this);
        this.Bodymiddle.setRotationPoint(0.0F, -0.1F, 0.5F);
        this.Hips.addChild(Bodymiddle);
        this.setRotateAngle(Bodymiddle, 0.0848F, 0.0F, 0.0F);
        this.Bodymiddle.cubeList.add(new ModelBox(Bodymiddle, 0, 167, -10.0F, -3.0F, -18.5F, 20, 14, 19, 0.0F, true));

        this.Bodyfront = new AdvancedModelRenderer(this);
        this.Bodyfront.setRotationPoint(0.0F, 0.1F, -18.0F);
        this.Bodymiddle.addChild(Bodyfront);
        this.setRotateAngle(Bodyfront, 0.1274F, 0.0F, 0.0F);
        this.Bodyfront.cubeList.add(new ModelBox(Bodyfront, 79, 174, -8.5F, -3.0F, -12.5F, 17, 13, 13, 0.0F, true));

        this.Neck1 = new AdvancedModelRenderer(this);
        this.Neck1.setRotationPoint(0.0F, 0.7F, -12.5F);
        this.Bodyfront.addChild(Neck1);
        this.setRotateAngle(Neck1, -0.0213F, 0.0F, 0.0F);
        this.Neck1.cubeList.add(new ModelBox(Neck1, 0, 121, -6.0F, -3.5F, -6.0F, 12, 11, 8, 0.0F, true));

        this.Neck2 = new AdvancedModelRenderer(this);
        this.Neck2.setRotationPoint(0.0F, -0.2F, -5.5F);
        this.Neck1.addChild(Neck2);
        this.setRotateAngle(Neck2, -0.0424F, 0.0F, 0.0F);
        this.Neck2.cubeList.add(new ModelBox(Neck2, 0, 102, -5.0F, -3.0F, -7.5F, 10, 9, 9, 0.0F, true));

        this.Neck3 = new AdvancedModelRenderer(this);
        this.Neck3.setRotationPoint(0.01F, -0.4F, -7.0F);
        this.Neck2.addChild(Neck3);
        this.setRotateAngle(Neck3, -0.0213F, 0.0F, 0.0F);
        this.Neck3.cubeList.add(new ModelBox(Neck3, 0, 85, -4.5F, -2.5F, -7.5F, 9, 8, 8, 0.0F, true));

        this.Neck4 = new AdvancedModelRenderer(this);
        this.Neck4.setRotationPoint(0.0F, 0.01F, -7.3F);
        this.Neck3.addChild(Neck4);
        this.setRotateAngle(Neck4, -0.0213F, 0.0F, 0.0F);
        this.Neck4.cubeList.add(new ModelBox(Neck4, 0, 70, -5.0F, -2.5F, -6.5F, 10, 7, 7, 0.0F, true));

        this.Head = new AdvancedModelRenderer(this);
        this.Head.setRotationPoint(0.0F, -0.9F, -5.4F);
        this.Neck4.addChild(Head);
        this.Head.cubeList.add(new ModelBox(Head, 0, 58, -5.5F, -1.5F, -5.5F, 11, 4, 6, 0.0F, true));

        this.Headslope_r1 = new AdvancedModelRenderer(this);
        this.Headslope_r1.setRotationPoint(-0.01F, -1.5F, -5.5F);
        this.Head.addChild(Headslope_r1);
        this.setRotateAngle(Headslope_r1, 0.2759F, 0.0F, 0.0F);
        this.Headslope_r1.cubeList.add(new ModelBox(Headslope_r1, 37, 55, -2.5F, 0.0F, -4.0F, 5, 2, 4, 0.0F, true));

        this.Lowerjaw = new AdvancedModelRenderer(this);
        this.Lowerjaw.setRotationPoint(0.0F, 2.5F, 0.5F);
        this.Head.addChild(Lowerjaw);
        this.Lowerjaw.cubeList.add(new ModelBox(Lowerjaw, 0, 47, -5.5F, 0.0F, -6.0F, 11, 3, 7, 0.0F, true));

        this.Lowerfrontteeth_r1 = new AdvancedModelRenderer(this);
        this.Lowerfrontteeth_r1.setRotationPoint(0.0F, 0.8422F, -16.7556F);
        this.Lowerjaw.addChild(Lowerfrontteeth_r1);
        this.setRotateAngle(Lowerfrontteeth_r1, 0.7854F, 0.0F, 0.0F);
        this.Lowerfrontteeth_r1.cubeList.add(new ModelBox(Lowerfrontteeth_r1, 14, 0, -1.5F, -1.0F, 0.0F, 3, 1, 0, 0.0F, true));

        this.Rightlowerfang_r1 = new AdvancedModelRenderer(this);
        this.Rightlowerfang_r1.setRotationPoint(-1.6299F, 0.7145F, -16.2898F);
        this.Lowerjaw.addChild(Rightlowerfang_r1);
        this.setRotateAngle(Rightlowerfang_r1, 0.1674F, 0.0587F, -0.7623F);
        this.Rightlowerfang_r1.cubeList.add(new ModelBox(Rightlowerfang_r1, 0, 11, 0.0F, -1.0F, -0.5F, 0, 2, 1, 0.0F, true));

        this.Rightlowerfrontteeth_r1 = new AdvancedModelRenderer(this);
        this.Rightlowerfrontteeth_r1.setRotationPoint(-1.45F, 0.7885F, -14.9436F);
        this.Lowerjaw.addChild(Rightlowerfrontteeth_r1);
        this.setRotateAngle(Rightlowerfrontteeth_r1, 0.1674F, 0.0587F, -0.7623F);
        this.Rightlowerfrontteeth_r1.cubeList.add(new ModelBox(Rightlowerfrontteeth_r1, 0, 9, 0.0F, -1.0F, 0.0F, 0, 1, 1, 0.0F, true));

        this.Leftlowerfangdetail_r1 = new AdvancedModelRenderer(this);
        this.Leftlowerfangdetail_r1.setRotationPoint(1.6299F, 0.7145F, -16.2898F);
        this.Lowerjaw.addChild(Leftlowerfangdetail_r1);
        this.setRotateAngle(Leftlowerfangdetail_r1, 0.1674F, -0.0587F, 0.7623F);
        this.Leftlowerfangdetail_r1.cubeList.add(new ModelBox(Leftlowerfangdetail_r1, 0, 6, 0.0F, -1.0F, -0.5F, 0, 2, 1, 0.0F, true));

        this.Leftlowerfrontteeth_r1 = new AdvancedModelRenderer(this);
        this.Leftlowerfrontteeth_r1.setRotationPoint(1.45F, 0.7885F, -14.9436F);
        this.Lowerjaw.addChild(Leftlowerfrontteeth_r1);
        this.setRotateAngle(Leftlowerfrontteeth_r1, 0.1674F, -0.0587F, 0.7623F);
        this.Leftlowerfrontteeth_r1.cubeList.add(new ModelBox(Leftlowerfrontteeth_r1, 0, 4, 0.0F, -1.0F, 0.0F, 0, 1, 1, 0.0F, true));

        this.Rightlowermiddleteeth_r1 = new AdvancedModelRenderer(this);
        this.Rightlowermiddleteeth_r1.setRotationPoint(-2.4F, 0.892F, -13.8536F);
        this.Lowerjaw.addChild(Rightlowermiddleteeth_r1);
        this.setRotateAngle(Rightlowermiddleteeth_r1, 0.1227F, 0.033F, -0.4662F);
        this.Rightlowermiddleteeth_r1.cubeList.add(new ModelBox(Rightlowermiddleteeth_r1, 35, 0, 0.0F, -2.0F, 0.0F, 0, 2, 3, 0.0F, true));

        this.Leftlowermiddleteeth_r1 = new AdvancedModelRenderer(this);
        this.Leftlowermiddleteeth_r1.setRotationPoint(2.4F, 0.892F, -13.8536F);
        this.Lowerjaw.addChild(Leftlowermiddleteeth_r1);
        this.setRotateAngle(Leftlowermiddleteeth_r1, 0.1227F, -0.033F, 0.4662F);
        this.Leftlowermiddleteeth_r1.cubeList.add(new ModelBox(Leftlowermiddleteeth_r1, 42, 0, 0.0F, -2.0F, 0.0F, 0, 2, 3, 0.0F, true));

        this.Lowerbackteeth_r1 = new AdvancedModelRenderer(this);
        this.Lowerbackteeth_r1.setRotationPoint(0.0F, 0.6723F, -9.951F);
        this.Lowerjaw.addChild(Lowerbackteeth_r1);
        this.setRotateAngle(Lowerbackteeth_r1, 0.0848F, 0.0F, 0.0F);
        this.Lowerbackteeth_r1.cubeList.add(new ModelBox(Lowerbackteeth_r1, 70, 0, -3.5F, -1.0F, 0.0F, 7, 1, 3, 0.0F, true));

        this.Lowerjawfrontslope_r1 = new AdvancedModelRenderer(this);
        this.Lowerjawfrontslope_r1.setRotationPoint(0.01F, 2.4822F, -14.2075F);
        this.Lowerjaw.addChild(Lowerjawfrontslope_r1);
        this.setRotateAngle(Lowerjawfrontslope_r1, -0.2335F, 0.0F, 0.0F);
        this.Lowerjawfrontslope_r1.cubeList.add(new ModelBox(Lowerjawfrontslope_r1, 42, 62, -1.5F, -1.0F, -2.5F, 3, 1, 3, 0.0F, true));

        this.Lowerjawfront_r1 = new AdvancedModelRenderer(this);
        this.Lowerjawfront_r1.setRotationPoint(0.0F, 0.588F, -13.7664F);
        this.Lowerjaw.addChild(Lowerjawfront_r1);
        this.setRotateAngle(Lowerjawfront_r1, 0.0848F, 0.0F, 0.0F);
        this.Lowerjawfront_r1.cubeList.add(new ModelBox(Lowerjawfront_r1, 42, 68, -1.5F, 0.0F, -3.0F, 3, 1, 3, 0.0F, true));

        this.Lowerjawmiddleslope_r1 = new AdvancedModelRenderer(this);
        this.Lowerjawmiddleslope_r1.setRotationPoint(0.0F, 2.5947F, -13.8814F);
        this.Lowerjaw.addChild(Lowerjawmiddleslope_r1);
        this.setRotateAngle(Lowerjawmiddleslope_r1, -0.0511F, 0.0F, 0.0F);
        this.Lowerjawmiddleslope_r1.cubeList.add(new ModelBox(Lowerjawmiddleslope_r1, 22, 24, -2.0F, -1.0F, 0.0F, 4, 1, 8, 0.0F, true));

        this.Lowerjawmiddlefront_r1 = new AdvancedModelRenderer(this);
        this.Lowerjawmiddlefront_r1.setRotationPoint(0.0F, 2.4251F, -9.885F);
        this.Lowerjaw.addChild(Lowerjawmiddlefront_r1);
        this.setRotateAngle(Lowerjawmiddlefront_r1, 0.0424F, 0.0F, 0.0F);
        this.Lowerjawmiddlefront_r1.cubeList.add(new ModelBox(Lowerjawmiddlefront_r1, 25, 16, -2.5F, -2.0F, -4.0F, 5, 2, 5, 0.0F, true));

        this.Lowerjawbackslopeslope_r1 = new AdvancedModelRenderer(this);
        this.Lowerjawbackslopeslope_r1.setRotationPoint(-0.01F, 1.9887F, -5.7882F);
        this.Lowerjaw.addChild(Lowerjawbackslopeslope_r1);
        this.setRotateAngle(Lowerjawbackslopeslope_r1, -0.1274F, 0.0F, 0.0F);
        this.Lowerjawbackslopeslope_r1.cubeList.add(new ModelBox(Lowerjawbackslopeslope_r1, 0, 16, -4.0F, 0.0F, -4.0F, 8, 1, 4, 0.0F, true));

        this.Lowerjawmiddlebase_r1 = new AdvancedModelRenderer(this);
        this.Lowerjawmiddlebase_r1.setRotationPoint(0.0F, 0.0F, -6.0F);
        this.Lowerjaw.addChild(Lowerjawmiddlebase_r1);
        this.setRotateAngle(Lowerjawmiddlebase_r1, 0.1061F, 0.0F, 0.0F);
        this.Lowerjawmiddlebase_r1.cubeList.add(new ModelBox(Lowerjawmiddlebase_r1, 0, 22, -4.0F, 0.0F, -4.0F, 8, 2, 4, 0.0F, true));

        this.Masseter = new AdvancedModelRenderer(this);
        this.Masseter.setRotationPoint(0.0F, 0.1F, -5.7F);
        this.Lowerjaw.addChild(Masseter);
        this.setRotateAngle(Masseter, -0.3396F, 0.0F, 0.0F);
        this.Masseter.cubeList.add(new ModelBox(Masseter, 0, 37, -4.5F, -4.0F, 0.0F, 9, 4, 5, 0.0F, true));

        this.Upperjawbase = new AdvancedModelRenderer(this);
        this.Upperjawbase.setRotationPoint(0.0F, 2.5F, -5.5F);
        this.Head.addChild(Upperjawbase);
        this.setRotateAngle(Upperjawbase, 0.1061F, 0.0F, 0.0F);
        this.Upperjawbase.cubeList.add(new ModelBox(Upperjawbase, 0, 29, -4.0F, -2.0F, -4.0F, 8, 2, 5, 0.0F, true));

        this.Upperfrontteeth_r1 = new AdvancedModelRenderer(this);
        this.Upperfrontteeth_r1.setRotationPoint(0.0F, -0.5334F, -10.6487F);
        this.Upperjawbase.addChild(Upperfrontteeth_r1);
        this.setRotateAngle(Upperfrontteeth_r1, -0.6795F, 0.0F, 0.0F);
        this.Upperfrontteeth_r1.cubeList.add(new ModelBox(Upperfrontteeth_r1, 11, 0, -0.5F, 0.0F, 0.0F, 1, 1, 0, 0.0F, true));

        this.Rightupperfronttooth_r1 = new AdvancedModelRenderer(this);
        this.Rightupperfronttooth_r1.setRotationPoint(-5.3694F, 2.5687F, 43.1618F);
        this.Upperjawbase.addChild(Rightupperfronttooth_r1);
        this.setRotateAngle(Rightupperfronttooth_r1, -0.0909F, -0.0146F, 0.764F);
        this.Rightupperfronttooth_r1.cubeList.add(new ModelBox(Rightupperfronttooth_r1, 0, 1, 0.0F, -1.0F, -52.8F, 0, 2, 1, 0.0F, true));

        this.Leftupperfronttooth_r1 = new AdvancedModelRenderer(this);
        this.Leftupperfronttooth_r1.setRotationPoint(1.5F, -0.3594F, -9.4147F);
        this.Upperjawbase.addChild(Leftupperfronttooth_r1);
        this.setRotateAngle(Leftupperfronttooth_r1, -0.0909F, 0.0146F, -0.764F);
        this.Leftupperfronttooth_r1.cubeList.add(new ModelBox(Leftupperfronttooth_r1, 0, 14, 0.0F, -1.0F, -0.5F, 0, 2, 1, 0.0F, true));

        this.Rightuppermfrnttooth_r1 = new AdvancedModelRenderer(this);
        this.Rightuppermfrnttooth_r1.setRotationPoint(-2.0F, -0.2546F, -7.9919F);
        this.Upperjawbase.addChild(Rightuppermfrnttooth_r1);
        this.setRotateAngle(Rightuppermfrnttooth_r1, -0.2937F, 0.0635F, 0.3365F);
        this.Rightuppermfrnttooth_r1.cubeList.add(new ModelBox(Rightuppermfrnttooth_r1, 5, 0, -0.5F, -1.1F, 0.0F, 1, 2, 0, 0.0F, true));

        this.Leftuppermfrnttooth_r1 = new AdvancedModelRenderer(this);
        this.Leftuppermfrnttooth_r1.setRotationPoint(2.0F, -0.2546F, -7.9919F);
        this.Upperjawbase.addChild(Leftuppermfrnttooth_r1);
        this.setRotateAngle(Leftuppermfrnttooth_r1, -0.2937F, -0.0635F, -0.3365F);
        this.Leftuppermfrnttooth_r1.cubeList.add(new ModelBox(Leftuppermfrnttooth_r1, 8, 0, -0.5F, -1.1F, 0.0F, 1, 2, 0, 0.0F, true));

        this.Rightuppermiddleteeth_r1 = new AdvancedModelRenderer(this);
        this.Rightuppermiddleteeth_r1.setRotationPoint(-2.2F, -0.7898F, -6.9557F);
        this.Upperjawbase.addChild(Rightuppermiddleteeth_r1);
        this.setRotateAngle(Rightuppermiddleteeth_r1, -0.0569F, 0.0287F, 0.4662F);
        this.Rightuppermiddleteeth_r1.cubeList.add(new ModelBox(Rightuppermiddleteeth_r1, 21, 0, 0.0F, 0.0F, 0.0F, 0, 2, 3, 0.0F, true));

        this.Leftuppermiddleteeth_r1 = new AdvancedModelRenderer(this);
        this.Leftuppermiddleteeth_r1.setRotationPoint(2.2F, -0.7898F, -6.9557F);
        this.Upperjawbase.addChild(Leftuppermiddleteeth_r1);
        this.setRotateAngle(Leftuppermiddleteeth_r1, -0.0569F, -0.0287F, -0.4662F);
        this.Leftuppermiddleteeth_r1.cubeList.add(new ModelBox(Leftuppermiddleteeth_r1, 28, 1, 0.0F, 0.0F, 0.0F, 0, 2, 3, 0.0F, true));

        this.Upperbackteeth_r1 = new AdvancedModelRenderer(this);
        this.Upperbackteeth_r1.setRotationPoint(0.01F, -0.25F, -3.0F);
        this.Upperjawbase.addChild(Upperbackteeth_r1);
        this.setRotateAngle(Upperbackteeth_r1, 0.0213F, 0.0F, 0.0F);
        this.Upperbackteeth_r1.cubeList.add(new ModelBox(Upperbackteeth_r1, 49, 0, -3.5F, 0.0F, 0.0F, 7, 1, 3, 0.0F, true));

        this.Upperjawslope_r1 = new AdvancedModelRenderer(this);
        this.Upperjawslope_r1.setRotationPoint(0.01F, -3.45F, -2.5F);
        this.Upperjawbase.addChild(Upperjawslope_r1);
        this.setRotateAngle(Upperjawslope_r1, 0.1559F, 0.0F, 0.0F);
        this.Upperjawslope_r1.cubeList.add(new ModelBox(Upperjawslope_r1, 44, 45, -1.5F, 0.0F, -7.0F, 3, 2, 6, 0.0F, true));

        this.Upperjawfront_r1 = new AdvancedModelRenderer(this);
        this.Upperjawfront_r1.setRotationPoint(0.0F, -2.3822F, -8.3572F);
        this.Upperjawbase.addChild(Upperjawfront_r1);
        this.setRotateAngle(Upperjawfront_r1, 0.0211F, 0.0F, 0.0F);
        this.Upperjawfront_r1.cubeList.add(new ModelBox(Upperjawfront_r1, 30, 41, -1.5F, 0.0F, -2.5F, 3, 2, 4, 0.0F, true));

        this.Upperjawmiddle_r1 = new AdvancedModelRenderer(this);
        this.Upperjawmiddle_r1.setRotationPoint(0.0F, 0.0F, -4.0F);
        this.Upperjawbase.addChild(Upperjawmiddle_r1);
        this.setRotateAngle(Upperjawmiddle_r1, -0.0637F, 0.0F, 0.0F);
        this.Upperjawmiddle_r1.cubeList.add(new ModelBox(Upperjawmiddle_r1, 27, 34, -2.5F, -2.0F, -4.0F, 5, 2, 4, 0.0F, true));

        this.Orbitflesh = new AdvancedModelRenderer(this);
        this.Orbitflesh.setRotationPoint(0.0F, -3.2F, -0.2F);
        this.Upperjawbase.addChild(Orbitflesh);
        this.setRotateAngle(Orbitflesh, 0.1061F, 0.0F, 0.0F);
        this.Orbitflesh.cubeList.add(new ModelBox(Orbitflesh, 40, 24, -3.5F, 0.0F, -2.0F, 7, 2, 3, 0.0F, true));

        this.Lefteye = new AdvancedModelRenderer(this);
        this.Lefteye.setRotationPoint(2.4F, -2.5F, -2.52F);
        this.Upperjawbase.addChild(Lefteye);
        this.setRotateAngle(Lefteye, -0.1061F, 0.4671F, -0.1698F);
        this.Lefteye.cubeList.add(new ModelBox(Lefteye, 46, 39, -1.0F, -0.5F, -1.0F, 2, 2, 2, 0.0F, true));

        this.Righteye = new AdvancedModelRenderer(this);
        this.Righteye.setRotationPoint(-2.4F, -2.5F, -2.52F);
        this.Upperjawbase.addChild(Righteye);
        this.setRotateAngle(Righteye, -0.1061F, -0.4671F, 0.1698F);
        this.Righteye.cubeList.add(new ModelBox(Righteye, 45, 33, -1.0F, -0.5F, -1.0F, 2, 2, 2, 0.0F, true));

        this.Leftfrontflipper1 = new AdvancedModelRenderer(this);
        this.Leftfrontflipper1.setRotationPoint(7.0F, 5.75F, -8.0F);
        this.Bodyfront.addChild(Leftfrontflipper1);
        this.setRotateAngle(Leftfrontflipper1, -0.1485F, -0.2972F, 0.1698F);
        this.Leftfrontflipper1.cubeList.add(new ModelBox(Leftfrontflipper1, 96, 148, -1.0F, -2.0F, -2.5F, 12, 4, 8, 0.0F, true));

        this.Leftfrontflipper2 = new AdvancedModelRenderer(this);
        this.Leftfrontflipper2.setRotationPoint(10.3F, 0.0F, 0.1F);
        this.Leftfrontflipper1.addChild(Leftfrontflipper2);
        this.setRotateAngle(Leftfrontflipper2, 0.0F, -0.1061F, 0.0F);
        this.Leftfrontflipper2.cubeList.add(new ModelBox(Leftfrontflipper2, 80, 61, -0.5F, -1.0F, -3.5F, 12, 2, 11, 0.0F, true));

        this.Leftfrontflipper3 = new AdvancedModelRenderer(this);
        this.Leftfrontflipper3.setRotationPoint(10.5F, 0.0F, -1.6F);
        this.Leftfrontflipper2.addChild(Leftfrontflipper3);
        this.setRotateAngle(Leftfrontflipper3, 0.0F, -0.1698F, 0.0F);
        this.Leftfrontflipper3.cubeList.add(new ModelBox(Leftfrontflipper3, 83, 31, 0.0F, -0.5F, -1.5F, 10, 1, 8, 0.0F, true));

        this.Rightfrontflipper1 = new AdvancedModelRenderer(this);
        this.Rightfrontflipper1.setRotationPoint(-7.0F, 5.75F, -8.0F);
        this.Bodyfront.addChild(Rightfrontflipper1);
        this.setRotateAngle(Rightfrontflipper1, -0.1485F, 0.2972F, -0.1698F);
        this.Rightfrontflipper1.cubeList.add(new ModelBox(Rightfrontflipper1, 96, 161, -11.0F, -2.0F, -2.5F, 12, 4, 8, 0.0F, true));

        this.Rightfrontflipper2 = new AdvancedModelRenderer(this);
        this.Rightfrontflipper2.setRotationPoint(-10.3F, 0.0F, 0.1F);
        this.Rightfrontflipper1.addChild(Rightfrontflipper2);
        this.setRotateAngle(Rightfrontflipper2, 0.0F, 0.1061F, 0.0F);
        this.Rightfrontflipper2.cubeList.add(new ModelBox(Rightfrontflipper2, 80, 46, -11.5F, -1.0F, -3.5F, 12, 2, 11, 0.0F, true));

        this.Rightfrontflipper3 = new AdvancedModelRenderer(this);
        this.Rightfrontflipper3.setRotationPoint(-10.5F, 0.0F, -1.6F);
        this.Rightfrontflipper2.addChild(Rightfrontflipper3);
        this.setRotateAngle(Rightfrontflipper3, 0.0F, 0.1698F, 0.0F);
        this.Rightfrontflipper3.cubeList.add(new ModelBox(Rightfrontflipper3, 83, 21, -10.0F, -0.5F, -1.5F, 10, 1, 8, 0.0F, true));

        this.Tail1 = new AdvancedModelRenderer(this);
        this.Tail1.setRotationPoint(0.0F, -0.4F, 12.0F);
        this.Hips.addChild(Tail1);
        this.setRotateAngle(Tail1, -0.0213F, 0.0F, 0.0F);
        this.Tail1.cubeList.add(new ModelBox(Tail1, 61, 157, -4.5F, -2.5F, 0.0F, 9, 8, 8, 0.0F, true));

        this.Tail2 = new AdvancedModelRenderer(this);
        this.Tail2.setRotationPoint(0.0F, -0.4F, 7.2F);
        this.Tail1.addChild(Tail2);
        this.setRotateAngle(Tail2, -0.0213F, 0.0F, 0.0F);
        this.Tail2.cubeList.add(new ModelBox(Tail2, 64, 143, -3.0F, -2.0F, 0.0F, 6, 6, 7, 0.0F, true));

        this.Tail3 = new AdvancedModelRenderer(this);
        this.Tail3.setRotationPoint(0.0F, 0.1F, 6.3F);
        this.Tail2.addChild(Tail3);
        this.setRotateAngle(Tail3, -0.0213F, 0.0F, 0.0F);
        this.Tail3.cubeList.add(new ModelBox(Tail3, 67, 131, -2.0F, -2.0F, 0.0F, 4, 5, 6, 0.0F, true));

        this.Tailfluke1 = new AdvancedModelRenderer(this);
        this.Tailfluke1.setRotationPoint(-0.01F, -2.0F, 0.0F);
        this.Tail3.addChild(Tailfluke1);
        this.setRotateAngle(Tailfluke1, 0.0637F, 0.0F, 0.0F);
        this.Tailfluke1.cubeList.add(new ModelBox(Tailfluke1, 60, 118, -0.5F, 0.0F, 0.0F, 1, 1, 6, 0.0F, true));

        this.Tail4 = new AdvancedModelRenderer(this);
        this.Tail4.setRotationPoint(0.0F, -0.2F, 5.5F);
        this.Tail3.addChild(Tail4);
        this.setRotateAngle(Tail4, -0.0424F, 0.0F, 0.0F);
        this.Tail4.cubeList.add(new ModelBox(Tail4, 68, 119, -1.0F, -1.5F, 0.0F, 2, 4, 7, 0.0F, true));

        this.Tailfluke2 = new AdvancedModelRenderer(this);
        this.Tailfluke2.setRotationPoint(0.0F, -2.0F, -0.8F);
        this.Tail4.addChild(Tailfluke2);
        this.setRotateAngle(Tailfluke2, 0.2759F, 0.0F, 0.0F);
        this.Tailfluke2.cubeList.add(new ModelBox(Tailfluke2, 70, 109, -0.5F, 0.0F, 0.0F, 1, 3, 6, 0.0F, true));

        this.Tailfluke3 = new AdvancedModelRenderer(this);
        this.Tailfluke3.setRotationPoint(0.01F, 0.0F, 6.0F);
        this.Tailfluke2.addChild(Tailfluke3);
        this.setRotateAngle(Tailfluke3, -1.0826F, 0.0F, 0.0F);
        this.Tailfluke3.cubeList.add(new ModelBox(Tailfluke3, 79, 109, -0.5F, 0.0F, 0.0F, 1, 2, 3, 0.0F, true));

        this.Lefthindflipper1 = new AdvancedModelRenderer(this);
        this.Lefthindflipper1.setRotationPoint(7.0F, 5.0F, 5.0F);
        this.Hips.addChild(Lefthindflipper1);
        this.setRotateAngle(Lefthindflipper1, 0.0F, -0.4671F, 0.1274F);
        this.Lefthindflipper1.cubeList.add(new ModelBox(Lefthindflipper1, 96, 124, -1.0F, -2.0F, -2.5F, 11, 4, 7, 0.0F, true));

        this.Lefthindflipper2 = new AdvancedModelRenderer(this);
        this.Lefthindflipper2.setRotationPoint(9.3F, 0.0F, 0.0F);
        this.Lefthindflipper1.addChild(Lefthindflipper2);
        this.setRotateAngle(Lefthindflipper2, 0.0F, -0.1061F, 0.0F);
        this.Lefthindflipper2.cubeList.add(new ModelBox(Lefthindflipper2, 81, 90, -0.5F, -1.0F, -3.0F, 12, 2, 10, 0.0F, true));

        this.Lefthindflipper3 = new AdvancedModelRenderer(this);
        this.Lefthindflipper3.setRotationPoint(10.5F, 0.0F, -1.1F);
        this.Lefthindflipper2.addChild(Lefthindflipper3);
        this.setRotateAngle(Lefthindflipper3, 0.0F, -0.1698F, 0.0F);
        this.Lefthindflipper3.cubeList.add(new ModelBox(Lefthindflipper3, 84, 0, 0.0F, -0.5F, -1.5F, 10, 1, 7, 0.0F, true));

        this.Righthindflipper1 = new AdvancedModelRenderer(this);
        this.Righthindflipper1.setRotationPoint(-7.0F, 5.0F, 5.0F);
        this.Hips.addChild(Righthindflipper1);
        this.setRotateAngle(Righthindflipper1, 0.0F, 0.4671F, -0.1274F);
        this.Righthindflipper1.cubeList.add(new ModelBox(Righthindflipper1, 96, 136, -10.0F, -2.0F, -2.5F, 11, 4, 7, 0.0F, true));

        this.Righthindflipper2 = new AdvancedModelRenderer(this);
        this.Righthindflipper2.setRotationPoint(-9.3F, 0.0F, 0.0F);
        this.Righthindflipper1.addChild(Righthindflipper2);
        this.setRotateAngle(Righthindflipper2, 0.0F, 0.1061F, 0.0F);
        this.Righthindflipper2.cubeList.add(new ModelBox(Righthindflipper2, 81, 76, -11.5F, -1.0F, -3.0F, 12, 2, 10, 0.0F, true));

        this.Righthindflipper3 = new AdvancedModelRenderer(this);
        this.Righthindflipper3.setRotationPoint(-10.5F, 0.0F, -1.1F);
        this.Righthindflipper2.addChild(Righthindflipper3);
        this.setRotateAngle(Righthindflipper3, 0.0F, 0.1698F, 0.0F);
        this.Righthindflipper3.cubeList.add(new ModelBox(Righthindflipper3, 84, 9, -10.0F, -0.5F, -1.5F, 10, 1, 7, 0.0F, true));
        updateDefaultPose();
        animator = ModelAnimator.create();
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        animate((IAnimatedEntity) entity, f, f1, f2, f3, f4, f5);
        float lead = headLead(entity);
        if (lead != 0F) applyHeadLead(lead, false, Neck1, Neck2, Neck3, Neck4, Head);
        this.root.render(f5);

    }
    @Override
    public void renderStaticBook(float f) {
        //Rotations, positions and sizing:
        this.root.offsetY = -0.50395F;
        this.root.offsetX = 0.09868F;
        this.root.offsetZ = 2.0F;
        this.root.rotateAngleY = (float)Math.toRadians(120);
        this.root.rotateAngleX = (float)Math.toRadians(0);
        this.root.rotateAngleZ = (float)Math.toRadians(0);
        this.root.scaleChildren = true;
        float scaler = 0.4F;
        this.root.setScale(scaler, scaler, scaler);
        //Start of pose:
        this.setRotateAngle(root, 0.6F, 3.8F, -0.2F);
        this.setRotateAngle(Hips, 0.0F, 0.0F, 0.8F);
        this.setRotateAngle(Bodymiddle, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Bodyfront, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Neck1, 0.0F, -0.12F, 0.0F);
        this.setRotateAngle(Neck2, 0.0F, -0.14F, 0.0F);
        this.setRotateAngle(Neck3, 0.0F, -0.16F, 0.0F);
        this.setRotateAngle(Neck4, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Head, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Lowerjaw, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Leftfrontflipper1, 0.0F, 0.1F, 0.3F);
        this.setRotateAngle(Rightfrontflipper1, 0.0F, 0.1F, -0.3F);
        this.setRotateAngle(Tail1, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Tail2, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Tail3, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Tail4, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Lefthindflipper1, 0.0F, 0.0F, -0.3F);
        this.setRotateAngle(Righthindflipper1, 0.0F, 0.0F, 0.3F);
        //End of pose, now render the model:
        this.root.render(f);
        //Reset rotations, positions and sizing:
        this.root.setScale(1.0F, 1.0F, 1.0F);
        this.root.scaleChildren = false;
        resetToDefaultPose();

    }

    public void renderStaticWall(float f) {
        this.Bodyfront.rotateAngleY = (float) Math.toRadians(0);
        this.setRotateAngle(Hips, 0.3F, 0.0F, 0.0F);
        this.setRotateAngle(Bodymiddle, -0.1F, 0.0F, 0.0F);
        this.setRotateAngle(Bodyfront, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Neck1, 0.0F, -0.1F, 0.0F);
        this.setRotateAngle(Neck2, 0.0F, -0.12F, 0.0F);
        this.setRotateAngle(Neck3, 0.0F, -0.13F, 0.0F);
        this.setRotateAngle(Neck4, 0.0F, 0.3F, 0.0F);
        this.setRotateAngle(Head, 0.0F, 0.2F, 0.0F);
        this.setRotateAngle(Lowerjaw, 0.4F, 0.0F, -0.0F);
        this.setRotateAngle(Leftfrontflipper1, 0.0F, 0.5F, -0.3F);
        this.setRotateAngle(Rightfrontflipper1, 0.0F, -0.5F, 0.3F);
        this.Bodyfront.offsetY = -0.04F;
        this.Bodyfront.offsetX = 0.0F;
        this.Bodyfront.offsetZ = 0.0F;
        this.Bodyfront.render(0.01F);
        resetToDefaultPose();
    }
    public void renderStaticFloor(float f) {
        this.setRotateAngle(Hips, 0.3F, 0.0F, 0.0F);
        this.setRotateAngle(Bodymiddle, -0.1F, 0.0F, 0.0F);
        this.setRotateAngle(Bodyfront, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Neck1, 0.0F, -0.1F, 0.0F);
        this.setRotateAngle(Neck2, 0.0F, -0.12F, 0.0F);
        this.setRotateAngle(Neck3, 0.0F, -0.13F, 0.0F);
        this.setRotateAngle(Neck4, 0.0F, 0.3F, 0.0F);
        this.setRotateAngle(Head, 0.0F, 0.2F, 0.0F);
        this.setRotateAngle(Lowerjaw, 0.4F, 0.0F, 0.0F);
        this.setRotateAngle(Leftfrontflipper1, 0.0F, 0.1F, -0.3F);
        this.setRotateAngle(Rightfrontflipper1, 0.0F, 0.1F, 0.3F);
        this.setRotateAngle(Tail1, 0.01F, 0.0F, 0.0F);
        this.setRotateAngle(Tail2, 0.05F, 0.0F, 0.0F);
        this.setRotateAngle(Tail3, 0.1F, 0.0F, 0.0F);
        this.setRotateAngle(Tail4, 0.13F, 0.0F, 0.0F);
        this.setRotateAngle(Lefthindflipper1, 0.0F, 0.0F, 0.3F);
        this.setRotateAngle(Righthindflipper1, 0.0F, 0.0F, -0.3F);
        this.root.offsetY = -0.5F;
        this.root.render(0.01F);
        resetToDefaultPose();
    }
    public void renderStaticSuspended(float f) {
        this.setRotateAngle(Hips, 0.0F, 0.0F, 0.8F);
        this.setRotateAngle(Bodymiddle, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Bodyfront, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Neck1, 0.0F, -0.12F, 0.0F);
        this.setRotateAngle(Neck2, 0.0F, -0.14F, 0.0F);
        this.setRotateAngle(Neck3, 0.0F, -0.16F, 0.0F);
        this.setRotateAngle(Neck4, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Head, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Lowerjaw, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Leftfrontflipper1, 0.0F, 0.1F, 0.3F);
        this.setRotateAngle(Rightfrontflipper1, 0.0F, 0.1F, -0.3F);
        this.setRotateAngle(Tail1, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Tail2, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Tail3, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Tail4, 0.0F, 0.0F, 0.0F);
        this.setRotateAngle(Lefthindflipper1, 0.0F, 0.0F, -0.3F);
        this.setRotateAngle(Righthindflipper1, 0.0F, 0.0F, 0.3F);
        this.root.offsetY = 0.09F;
        this.root.render(0.01F);
        resetToDefaultPose();
    }
    public void setRotateAngle(AdvancedModelRenderer AdvancedAdvancedModelRenderer, float x, float y, float z) {
        AdvancedAdvancedModelRenderer.rotateAngleX = x;
        AdvancedAdvancedModelRenderer.rotateAngleY = y;
        AdvancedAdvancedModelRenderer.rotateAngleZ = z;
    }


    @Override
    public void setLivingAnimations(EntityLivingBase entitylivingbaseIn, float limbSwing, float limbSwingAmount, float partialTickTime) {
        super.setLivingAnimations(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTickTime);
        this.resetToDefaultPose();
        EntityPrehistoricFloraRhomaleosaurus ee = (EntityPrehistoricFloraRhomaleosaurus) entitylivingbaseIn;

        if (isBeached(ee)) {
            animBeached(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTickTime);
        }
        else {

            if (ee.getIsFast()) { //Running
                animRunning(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTickTime);
            } else {
                animWalking(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTickTime);
            }


        }
        if (ee.getAnimation() == ee.ATTACK_ANIMATION) {
            animAttack(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTickTime, ee.getAnimationTick());
        }

    }

    public void animAttack(EntityLivingBase entitylivingbaseIn, float limbSwing, float limbSwingAmount, float partialTickTime, double animTick) {
        EntityPrehistoricFloraRhomaleosaurus entity = (EntityPrehistoricFloraRhomaleosaurus) entitylivingbaseIn;
        int animCycle = 20;
        double tickAnim = animTick + partialTickTime;
        double xx = 0;
        double yy = 0;
        double zz = 0;
        if (tickAnim >= 0 && tickAnim < 10) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1D)));
            yy = 0D + (((tickAnim - 0D) / 10D) * (0D-(0D)));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1D)));
        }
        else if (tickAnim >= 10 && tickAnim < 20) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-5D)));
            yy = 0D + (((tickAnim - 10D) / 10D) * (0D-(0D)));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-5D)));
        }
        this.setRotateAngle(Leftfrontflipper1, Leftfrontflipper1.rotateAngleX + (float) Math.toRadians(xx), Leftfrontflipper1.rotateAngleY + (float) Math.toRadians(yy), Leftfrontflipper1.rotateAngleZ + (float) Math.toRadians(zz));
        if (tickAnim >= 0 && tickAnim < 10) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-60))*5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-60))*2.5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1D)));
            zz = 0D + (((tickAnim - 0D) / 10D) * (0D-(0D)));
        }
        else if (tickAnim >= 10 && tickAnim < 20) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-60))*5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-60))*5D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-60))*2.5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-60))*2.5D)));
            zz = 0D + (((tickAnim - 10D) / 10D) * (0D-(0D)));
        }
        this.setRotateAngle(Bodymiddle, Bodymiddle.rotateAngleX + (float) Math.toRadians(xx), Bodymiddle.rotateAngleY + (float) Math.toRadians(yy), Bodymiddle.rotateAngleZ + (float) Math.toRadians(zz));

        if (tickAnim >= 0 && tickAnim < 10) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-2.5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1D)));
            zz = 0D + (((tickAnim - 0D) / 10D) * (0D-(0D)));
        }
        else if (tickAnim >= 10 && tickAnim < 20) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*5D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-2.5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-2.5D)));
            zz = 0D + (((tickAnim - 10D) / 10D) * (0D-(0D)));
        }
        this.setRotateAngle(Bodyfront, Bodyfront.rotateAngleX + (float) Math.toRadians(xx), Bodyfront.rotateAngleY + (float) Math.toRadians(yy), Bodyfront.rotateAngleZ + (float) Math.toRadians(zz));

        if (tickAnim >= 0 && tickAnim < 10) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2))*10D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2))*-5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1D)));
            zz = 0D + (((tickAnim - 0D) / 10D) * (0D-(0D)));
        }
        else if (tickAnim >= 10 && tickAnim < 20) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2))*10) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2))*10D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2))*-5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2))*-5D)));
            zz = 0D + (((tickAnim - 10D) / 10D) * (0D-(0D)));
        }
        this.setRotateAngle(Neck1, Neck1.rotateAngleX + (float) Math.toRadians(xx), Neck1.rotateAngleY + (float) Math.toRadians(yy), Neck1.rotateAngleZ + (float) Math.toRadians(zz));

        if (tickAnim >= 0 && tickAnim < 10) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1) + (((tickAnim - 0D) / 10D) * (2.5+Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+60))*10D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+50))*-5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1D)));
            zz = 0D + (((tickAnim - 0D) / 10D) * (0D-(0D)));
        }
        else if (tickAnim >= 10 && tickAnim < 20) {
            xx = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+60))*10) + (((tickAnim - 10D) / 10D) * (0D-(2.5+Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+60))*10D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+50))*-5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+50))*-5D)));
            zz = 0D + (((tickAnim - 10D) / 10D) * (0D-(0D)));
        }
        this.setRotateAngle(Neck2, Neck2.rotateAngleX + (float) Math.toRadians(xx), Neck2.rotateAngleY + (float) Math.toRadians(yy), Neck2.rotateAngleZ + (float) Math.toRadians(zz));

        if (tickAnim >= 0 && tickAnim < 10) {
            xx = 2.5D + (((tickAnim - 0D) / 10D) * (2.5+Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+120))*7.5D-(2.5D)));
            yy = 0D + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+120))*-5D-(0D)));
            zz = 0D + (((tickAnim - 0D) / 10D) * (0D-(0D)));
        }
        else if (tickAnim >= 10 && tickAnim < 20) {
            xx = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+120))*7.5) + (((tickAnim - 10D) / 10D) * (0D-(2.5+Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+120))*7.5D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+120))*-5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+120))*-5D)));
            zz = 0D + (((tickAnim - 10D) / 10D) * (0D-(0D)));
        }
        this.setRotateAngle(Neck3, Neck3.rotateAngleX + (float) Math.toRadians(xx), Neck3.rotateAngleY + (float) Math.toRadians(yy), Neck3.rotateAngleZ + (float) Math.toRadians(zz));

        if (tickAnim >= 0 && tickAnim < 10) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+180))*5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+180))*-5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1D)));
            zz = 0D + (((tickAnim - 0D) / 10D) * (0D-(0D)));
        }
        else if (tickAnim >= 10 && tickAnim < 20) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+180))*5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+180))*5D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+180))*-5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+180))*-5D)));
            zz = 0D + (((tickAnim - 10D) / 10D) * (0D-(0D)));
        }
        this.setRotateAngle(Neck4, Neck4.rotateAngleX + (float) Math.toRadians(xx), Neck4.rotateAngleY + (float) Math.toRadians(yy), Neck4.rotateAngleZ + (float) Math.toRadians(zz));

        if (tickAnim >= 0 && tickAnim < 10) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*5) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.66+60))*25D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*5D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+240))*-10D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1D)));
            zz = 0D + (((tickAnim - 0D) / 10D) * (0D-(0D)));
        }
        else if (tickAnim >= 10 && tickAnim < 13) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.66+60))*25) + (((tickAnim - 10D) / 3D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/2+280))*15D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.66+60))*25D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+240))*-10) + (((tickAnim - 10D) / 3D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+240))*-10D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+240))*-10D)));
            zz = 0D + (((tickAnim - 10D) / 3D) * (0D-(0D)));
        }
        else if (tickAnim >= 13 && tickAnim < 20) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/2+280))*15) + (((tickAnim - 13D) / 7D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/2+280))*15D)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+240))*-10) + (((tickAnim - 13D) / 7D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2+240))*-10D)));
            zz = 0D + (((tickAnim - 13D) / 7D) * (0D-(0D)));
        }
        this.setRotateAngle(Head, Head.rotateAngleX + (float) Math.toRadians(xx), Head.rotateAngleY + (float) Math.toRadians(yy), Head.rotateAngleZ + (float) Math.toRadians(zz));

        if (tickAnim >= 0 && tickAnim < 10) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*5) + (((tickAnim - 0D) / 10D) * (25+Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.66+240))*15D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*5D)));
            yy = 0D + (((tickAnim - 0D) / 10D) * (0D-(0D)));
            zz = 0D + (((tickAnim - 0D) / 10D) * (0D-(0D)));
        }
        else if (tickAnim >= 10 && tickAnim < 13) {
            xx = 25+(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.66+240))*15) + (((tickAnim - 10D) / 3D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/2+240))*-1D-(25+Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.66+240))*15D)));
            yy = 0D + (((tickAnim - 10D) / 3D) * (0D-(0D)));
            zz = 0D + (((tickAnim - 10D) / 3D) * (0D-(0D)));
        }
        else if (tickAnim >= 13 && tickAnim < 20) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/2+240))*-1) + (((tickAnim - 13D) / 7D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/2+240))*-1D)));
            yy = 0D + (((tickAnim - 13D) / 7D) * (0D-(0D)));
            zz = 0D + (((tickAnim - 13D) / 7D) * (0D-(0D)));
        }
        this.setRotateAngle(Lowerjaw, Lowerjaw.rotateAngleX + (float) Math.toRadians(xx), Lowerjaw.rotateAngleY + (float) Math.toRadians(yy), Lowerjaw.rotateAngleZ + (float) Math.toRadians(zz));

        if (tickAnim >= 0 && tickAnim < 10) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*1D)));
            yy = 0D + (((tickAnim - 0D) / 10D) * (0D-(0D)));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1) + (((tickAnim - 0D) / 10D) * (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*5D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*360/0.5))*-1D)));
        }
        else if (tickAnim >= 10 && tickAnim < 20) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*-5D)));
            yy = 0D + (((tickAnim - 10D) / 10D) * (0D-(0D)));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*5) + (((tickAnim - 10D) / 10D) * (0D-(Math.sin((Math.PI/180)*(((double)tickAnim/20D)*720/2-30))*5D)));
        }
        this.setRotateAngle(Rightfrontflipper1, Rightfrontflipper1.rotateAngleX + (float) Math.toRadians(xx), Rightfrontflipper1.rotateAngleY + (float) Math.toRadians(yy), Rightfrontflipper1.rotateAngleZ + (float) Math.toRadians(zz));
    }

    public void animBeached(EntityLivingBase entitylivingbaseIn, float limbSwing, float limbSwingAmount, float partialTickTime) {
        EntityPrehistoricFloraRhomaleosaurus entity = (EntityPrehistoricFloraRhomaleosaurus) entitylivingbaseIn;
        int animCycle = 160;
        double tickAnim = (entity.ticksExisted + entity.getTickOffset()) - (int) (Math.floor((double) (entity.ticksExisted + entity.getTickOffset()) / (double) animCycle) * (double) animCycle) + partialTickTime;
        double xx = 0;
        double yy = 0;
        double zz = 0;
        this.root.rotationPointX = this.root.rotationPointX + (float)(0);
        this.root.rotationPointY = this.root.rotationPointY - (float)(-0.75);
        this.root.rotationPointZ = this.root.rotationPointZ + (float)(0);



        if (tickAnim >= 0 && tickAnim < 20) {
            xx = 0 + (((tickAnim - 0) / 20) * (0-(0)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
        }
        else if (tickAnim >= 20 && tickAnim < 60) {
            xx = 0 + (((tickAnim - 20) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*-1)-(0)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 20) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 20) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
        }
        else if (tickAnim >= 60 && tickAnim < 100) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*-1) + (((tickAnim - 60) / 40) * (0-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 60) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 60) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
        }
        else if (tickAnim >= 100 && tickAnim < 160) {
            xx = 0 + (((tickAnim - 100) / 60) * (0-(0)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 100) / 60) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 100) / 60) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Bodymiddle, Bodymiddle.rotateAngleX + (float) Math.toRadians(xx), Bodymiddle.rotateAngleY + (float) Math.toRadians(yy), Bodymiddle.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 20) {
            xx = 0 + (((tickAnim - 0) / 20) * (0-(0)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5))));
        }
        else if (tickAnim >= 20 && tickAnim < 60) {
            xx = 0 + (((tickAnim - 20) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1)-(0)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 20) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5) + (((tickAnim - 20) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5))));
        }
        else if (tickAnim >= 60 && tickAnim < 100) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1) + (((tickAnim - 60) / 40) * (0-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 60) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5) + (((tickAnim - 60) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5))));
        }
        else if (tickAnim >= 100 && tickAnim < 160) {
            xx = 0 + (((tickAnim - 100) / 60) * (0-(0)));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 100) / 60) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5) + (((tickAnim - 100) / 60) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Bodyfront, Bodyfront.rotateAngleX + (float) Math.toRadians(xx), Bodyfront.rotateAngleY + (float) Math.toRadians(yy), Bodyfront.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 20) {
            xx = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 0) / 20) * (7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 0) / 20) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 0) / 20) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
        }
        else if (tickAnim >= 20 && tickAnim < 30) {
            xx = 7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 20) / 10) * (2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 20) / 10) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*-1)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 20) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
        }
        else if (tickAnim >= 30 && tickAnim < 40) {
            xx = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 30) / 10) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1)-(2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*-1) + (((tickAnim - 30) / 10) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*-1))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 30) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
        }
        else if (tickAnim >= 40 && tickAnim < 50) {
            xx = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1) + (((tickAnim - 40) / 10) * (7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 40) / 10) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 40) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
        }
        else if (tickAnim >= 50 && tickAnim < 110) {
            xx = 7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 50) / 60) * (7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 50) / 60) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 50) / 60) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
        }
        else if (tickAnim >= 110 && tickAnim < 140) {
            xx = 7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 110) / 30) * (-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1)-(7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 110) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-10)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 110) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
        }
        else if (tickAnim >= 140 && tickAnim < 150) {
            xx = -5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1) + (((tickAnim - 140) / 10) * (7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1)-(-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-10) + (((tickAnim - 140) / 10) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-10))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*3) + (((tickAnim - 140) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*3))));
        }
        else if (tickAnim >= 150 && tickAnim < 160) {
            xx = 7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1) + (((tickAnim - 150) / 10) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 150) / 10) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*1) + (((tickAnim - 150) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*1))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Neck1, Neck1.rotateAngleX + (float) Math.toRadians(xx), Neck1.rotateAngleY + (float) Math.toRadians(yy), Neck1.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 20) {
            xx = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 0) / 20) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5) + (((tickAnim - 0) / 20) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3) + (((tickAnim - 0) / 20) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3))));
        }
        else if (tickAnim >= 20 && tickAnim < 30) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 20) / 10) * (2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5) + (((tickAnim - 20) / 10) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+60))*-1)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3) + (((tickAnim - 20) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3))));
        }
        else if (tickAnim >= 30 && tickAnim < 40) {
            xx = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 30) / 10) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-90))*-1)-(2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+60))*-1) + (((tickAnim - 30) / 10) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+60))*-1))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3) + (((tickAnim - 30) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3))));
        }
        else if (tickAnim >= 40 && tickAnim < 50) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-90))*-1) + (((tickAnim - 40) / 10) * (-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-90))*-1))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5) + (((tickAnim - 40) / 10) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3) + (((tickAnim - 40) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3))));
        }
        else if (tickAnim >= 50 && tickAnim < 110) {
            xx = -5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 50) / 60) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5) + (((tickAnim - 50) / 60) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3) + (((tickAnim - 50) / 60) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3))));
        }
        else if (tickAnim >= 110 && tickAnim < 140) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 110) / 30) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-60))*1)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            yy = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5) + (((tickAnim - 110) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+60))*-10)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3) + (((tickAnim - 110) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+60))*3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3))));
        }
        else if (tickAnim >= 140 && tickAnim < 150) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-60))*1) + (((tickAnim - 140) / 10) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-90))*-1)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-60))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+60))*-10) + (((tickAnim - 140) / 10) * (7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+60))*-10))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+60))*3) + (((tickAnim - 140) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-90))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+60))*3))));
        }
        else if (tickAnim >= 150 && tickAnim < 160) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-90))*-1) + (((tickAnim - 150) / 10) * (2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-90))*-1))));
            yy = 7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5) + (((tickAnim - 150) / 10) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5)-(7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-90))*1) + (((tickAnim - 150) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-90))*1))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Neck2, Neck2.rotateAngleX + (float) Math.toRadians(xx), Neck2.rotateAngleY + (float) Math.toRadians(yy), Neck2.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 20) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5.5) + (((tickAnim - 0) / 20) * (2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5.5))));
            yy = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5) + (((tickAnim - 0) / 20) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3) + (((tickAnim - 0) / 20) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3))));
        }
        else if (tickAnim >= 20 && tickAnim < 30) {
            xx = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3) + (((tickAnim - 20) / 10) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3)-(2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3))));
            yy = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5) + (((tickAnim - 20) / 10) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+120))*-1)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3) + (((tickAnim - 20) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3))));
        }
        else if (tickAnim >= 30 && tickAnim < 40) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3) + (((tickAnim - 30) / 10) * (2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-180))*-1)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3))));
            yy = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+120))*-1) + (((tickAnim - 30) / 10) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+120))*-1))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3) + (((tickAnim - 30) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3))));
        }
        else if (tickAnim >= 40 && tickAnim < 50) {
            xx = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-180))*-1) + (((tickAnim - 40) / 10) * (2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3)-(2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-180))*-1))));
            yy = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5) + (((tickAnim - 40) / 10) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3) + (((tickAnim - 40) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3))));
        }
        else if (tickAnim >= 50 && tickAnim < 110) {
            xx = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3) + (((tickAnim - 50) / 60) * (2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3)-(2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3))));
            yy = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5) + (((tickAnim - 50) / 60) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3) + (((tickAnim - 50) / 60) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3))));
        }
        else if (tickAnim >= 110 && tickAnim < 140) {
            xx = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3) + (((tickAnim - 110) / 30) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-120))*-1)-(2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3))));
            yy = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5) + (((tickAnim - 110) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+120))*-5)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3) + (((tickAnim - 110) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+120))*3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3))));
        }
        else if (tickAnim >= 140 && tickAnim < 150) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-120))*-1) + (((tickAnim - 140) / 10) * (2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-180))*-1)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-120))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+120))*-5) + (((tickAnim - 140) / 10) * (2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+120))*-5))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+120))*3) + (((tickAnim - 140) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-180))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+120))*3))));
        }
        else if (tickAnim >= 150 && tickAnim < 160) {
            xx = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-180))*-1) + (((tickAnim - 150) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5.5)-(2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-180))*-1))));
            yy = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5) + (((tickAnim - 150) / 10) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5)-(2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-180))*1) + (((tickAnim - 150) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-180))*1))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Neck3, Neck3.rotateAngleX + (float) Math.toRadians(xx), Neck3.rotateAngleY + (float) Math.toRadians(yy), Neck3.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 20) {
            xx = -5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-(-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 0) / 20) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 20 && tickAnim < 30) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3) + (((tickAnim - 20) / 10) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5) + (((tickAnim - 20) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+180))*-1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 20) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 30 && tickAnim < 40) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3) + (((tickAnim - 30) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-190))*-1)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+180))*-1) + (((tickAnim - 30) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+180))*-1))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 30) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 40 && tickAnim < 50) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-190))*-1) + (((tickAnim - 40) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-190))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5) + (((tickAnim - 40) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 40) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 50 && tickAnim < 110) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3) + (((tickAnim - 50) / 60) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5) + (((tickAnim - 50) / 60) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 50) / 60) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 110 && tickAnim < 140) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3) + (((tickAnim - 110) / 30) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-180))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5) + (((tickAnim - 110) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+180))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 110) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+180))*3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 140 && tickAnim < 150) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-180))*1) + (((tickAnim - 140) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-190))*-1)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-180))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+180))*-5) + (((tickAnim - 140) / 10) * (2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+180))*-5))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+180))*3) + (((tickAnim - 140) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-190))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+180))*3))));
        }
        else if (tickAnim >= 150 && tickAnim < 160) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-190))*-1) + (((tickAnim - 150) / 10) * (-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-190))*-1))));
            yy = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5) + (((tickAnim - 150) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5)-(2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-190))*1) + (((tickAnim - 150) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-190))*1))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Neck4, Neck4.rotateAngleX + (float) Math.toRadians(xx), Neck4.rotateAngleY + (float) Math.toRadians(yy), Neck4.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 20) {
            xx = -5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1) + (((tickAnim - 0) / 20) * (-15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1)-(-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 0) / 20) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 20 && tickAnim < 30) {
            xx = -15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1) + (((tickAnim - 20) / 10) * (-20+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1)-(-15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5) + (((tickAnim - 20) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+180))*-5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 20) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 30 && tickAnim < 40) {
            xx = -20+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1) + (((tickAnim - 30) / 10) * (-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-1)-(-20+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+180))*-5) + (((tickAnim - 30) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*360+180))*-5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+180))*-3) + (((tickAnim - 30) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+180))*-3))));
        }
        else if (tickAnim >= 40 && tickAnim < 50) {
            xx = -5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-1) + (((tickAnim - 40) / 10) * (-15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1)-(-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5) + (((tickAnim - 40) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 40) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 50 && tickAnim < 110) {
            xx = -15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1) + (((tickAnim - 50) / 60) * (-15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1)-(-15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5) + (((tickAnim - 50) / 60) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 50) / 60) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 110 && tickAnim < 140) {
            xx = -15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1) + (((tickAnim - 110) / 30) * (-10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*10)-(-15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5) + (((tickAnim - 110) / 30) * (-10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+200))*10)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 110) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+200))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 140 && tickAnim < 150) {
            xx = -10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*10) + (((tickAnim - 140) / 10) * (-15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-1)-(-10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*10))));
            yy = -10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+200))*10) + (((tickAnim - 140) / 10) * (2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5)-(-10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+200))*10))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+200))*-3) + (((tickAnim - 140) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180+200))*-3))));
        }
        else if (tickAnim >= 150 && tickAnim < 160) {
            xx = -15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-1) + (((tickAnim - 150) / 10) * (-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*1)-(-15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-1))));
            yy = 2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5) + (((tickAnim - 150) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5)-(2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*1) + (((tickAnim - 150) / 10) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*1))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Head, Head.rotateAngleX + (float) Math.toRadians(xx), Head.rotateAngleY + (float) Math.toRadians(yy), Head.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 20) {
            xx = 6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1) + (((tickAnim - 0) / 20) * (6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1)-(6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3))));
        }
        else if (tickAnim >= 20 && tickAnim < 30) {
            xx = 6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1) + (((tickAnim - 20) / 10) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1)-(6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1) + (((tickAnim - 20) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3) + (((tickAnim - 20) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3))));
        }
        else if (tickAnim >= 30 && tickAnim < 40) {
            xx = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1) + (((tickAnim - 30) / 10) * (2+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-2)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1) + (((tickAnim - 30) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3) + (((tickAnim - 30) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3))));
        }
        else if (tickAnim >= 40 && tickAnim < 50) {
            xx = 2+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-2) + (((tickAnim - 40) / 10) * (6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1)-(2+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-2))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1) + (((tickAnim - 40) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3) + (((tickAnim - 40) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3))));
        }
        else if (tickAnim >= 50 && tickAnim < 110) {
            xx = 6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1) + (((tickAnim - 50) / 60) * (6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1)-(6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1) + (((tickAnim - 50) / 60) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3) + (((tickAnim - 50) / 60) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3))));
        }
        else if (tickAnim >= 110 && tickAnim < 140) {
            xx = 6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1) + (((tickAnim - 110) / 30) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-10)-(6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1) + (((tickAnim - 110) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3) + (((tickAnim - 110) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3))));
        }
        else if (tickAnim >= 140 && tickAnim < 150) {
            xx = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-10) + (((tickAnim - 140) / 10) * (2+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-2)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-10))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1) + (((tickAnim - 140) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*5) + (((tickAnim - 140) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*5))));
        }
        else if (tickAnim >= 150 && tickAnim < 160) {
            xx = 2+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-2) + (((tickAnim - 150) / 10) * (6+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1)-(2+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*720-200))*-2))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1) + (((tickAnim - 150) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*1))));
            zz = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3) + (((tickAnim - 150) / 10) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-200))*3))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Lowerjaw, Lowerjaw.rotateAngleX + (float) Math.toRadians(xx), Lowerjaw.rotateAngleY + (float) Math.toRadians(yy), Lowerjaw.rotateAngleZ + (float) Math.toRadians(zz));



        this.setRotateAngle(Lefteye, Lefteye.rotateAngleX + (float) Math.toRadians((Math.sin((Math.PI/180)*((((double)tickAnim/20D))*180))*5)), Lefteye.rotateAngleY + (float) Math.toRadians((Math.sin((Math.PI/180)*((((double)tickAnim/20D))*360))*5)), Lefteye.rotateAngleZ + (float) Math.toRadians((Math.sin((Math.PI/180)*((((double)tickAnim/20D))*180))*5)));


        this.setRotateAngle(Righteye, Righteye.rotateAngleX + (float) Math.toRadians((Math.sin((Math.PI/180)*((((double)tickAnim/20D))*180))*-5)), Righteye.rotateAngleY + (float) Math.toRadians((Math.sin((Math.PI/180)*((((double)tickAnim/20D))*360))*-5)), Righteye.rotateAngleZ + (float) Math.toRadians((Math.sin((Math.PI/180)*((((double)tickAnim/20D))*180))*-5)));



        if (tickAnim >= 0 && tickAnim < 60) {
            xx = -1.4748+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 0) / 60) * (-1.1497+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-(-1.4748+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = 0.804+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 0) / 60) * (0.79+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-(0.804+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
            zz = 7.65049 + (((tickAnim - 0) / 60) * (7.56923-(7.65049)));
        }
        else if (tickAnim >= 60 && tickAnim < 90) {
            xx = -1.1497+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 60) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-(-1.1497+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = 0.79+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 60) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-(0.79+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
            zz = 7.56923 + (((tickAnim - 60) / 30) * (-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5)-(7.56923)));
        }
        else if (tickAnim >= 90 && tickAnim < 120) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 90) / 30) * (-1.9557+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 90) / 30) * (0.8249+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
            zz = -5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5) + (((tickAnim - 90) / 30) * (7.80493-(-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5))));
        }
        else if (tickAnim >= 120 && tickAnim < 160) {
            xx = -1.9557+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 120) / 40) * (-1.4748+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-(-1.9557+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = 0.8249+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5) + (((tickAnim - 120) / 40) * (0.804+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5)-(0.8249+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*5))));
            zz = 7.80493 + (((tickAnim - 120) / 40) * (7.65049-(7.80493)));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Leftfrontflipper1, Leftfrontflipper1.rotateAngleX + (float) Math.toRadians(xx), Leftfrontflipper1.rotateAngleY + (float) Math.toRadians(yy), Leftfrontflipper1.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 35) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.2338) + (((tickAnim - 0) / 35) * (1.9202-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.2338))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.4942) + (((tickAnim - 0) / 35) * (-2.36965-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.4942))));
            zz = -10.01412 + (((tickAnim - 0) / 35) * (-12.54618-(-10.01412)));
        }
        else if (tickAnim >= 35 && tickAnim < 60) {
            xx = 1.9202 + (((tickAnim - 35) / 25) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.1555)-(1.9202)));
            yy = -2.36965 + (((tickAnim - 35) / 25) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.4925)-(-2.36965)));
            zz = -12.54618 + (((tickAnim - 35) / 25) * (-10.02361-(-12.54618)));
        }
        else if (tickAnim >= 60 && tickAnim < 90) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.1555) + (((tickAnim - 60) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.1555))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.4925) + (((tickAnim - 60) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.4925))));
            zz = -10.02361 + (((tickAnim - 60) / 30) * (-7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5)-(-10.02361)));
        }
        else if (tickAnim >= 90 && tickAnim < 120) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.5) + (((tickAnim - 90) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.5))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.5) + (((tickAnim - 90) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.5))));
            zz = -7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5) + (((tickAnim - 90) / 30) * (-7.5-(-7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5))));
        }
        else if (tickAnim >= 120 && tickAnim < 160) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.5) + (((tickAnim - 120) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.2338)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.5))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.5) + (((tickAnim - 120) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.4942)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-2.5))));
            zz = -7.5 + (((tickAnim - 120) / 40) * (-10.01412-(-7.5)));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Leftfrontflipper2, Leftfrontflipper2.rotateAngleX + (float) Math.toRadians(xx), Leftfrontflipper2.rotateAngleY + (float) Math.toRadians(yy), Leftfrontflipper2.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 120) {
            xx = -1.0177+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 0) / 120) * (-1.4748+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-(-1.0177+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = -0.7843+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*5) + (((tickAnim - 0) / 120) * (-0.804+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*5)-(-0.7843+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*5))));
            zz = -7.54186 + (((tickAnim - 0) / 120) * (-7.65049-(-7.54186)));
        }
        else if (tickAnim >= 120 && tickAnim < 140) {
            xx = -1.4748+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 120) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-(-1.4748+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = -0.804+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*5) + (((tickAnim - 120) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*5)-(-0.804+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*5))));
            zz = -7.65049 + (((tickAnim - 120) / 20) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5)-(-7.65049)));
        }
        else if (tickAnim >= 140 && tickAnim < 160) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 140) / 20) * (-1.0177+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*5) + (((tickAnim - 140) / 20) * (-0.7843+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*5))));
            zz = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5) + (((tickAnim - 140) / 20) * (-7.54186-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Rightfrontflipper1, Rightfrontflipper1.rotateAngleX + (float) Math.toRadians(xx), Rightfrontflipper1.rotateAngleY + (float) Math.toRadians(yy), Rightfrontflipper1.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 120) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.1229) + (((tickAnim - 0) / 120) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.2338)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.1229))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-2.5082) + (((tickAnim - 0) / 120) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-2.5058)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-2.5082))));
            zz = 10.02826 + (((tickAnim - 0) / 120) * (10.01412-(10.02826)));
        }
        else if (tickAnim >= 120 && tickAnim < 140) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.2338) + (((tickAnim - 120) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.2338))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-2.5058) + (((tickAnim - 120) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-2.5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-2.5058))));
            zz = 10.01412 + (((tickAnim - 120) / 20) * (7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5)-(10.01412)));
        }
        else if (tickAnim >= 140 && tickAnim < 160) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.5) + (((tickAnim - 140) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.1229)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-2.5))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-2.5) + (((tickAnim - 140) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-2.5082)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-2.5))));
            zz = 7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5) + (((tickAnim - 140) / 20) * (10.02826-(7.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Rightfrontflipper2, Rightfrontflipper2.rotateAngleX + (float) Math.toRadians(xx), Rightfrontflipper2.rotateAngleY + (float) Math.toRadians(yy), Rightfrontflipper2.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 30) {
            xx = -17.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 0) / 30) * (-15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-17.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            yy = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 0) / 30) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 0) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
        }
        else if (tickAnim >= 30 && tickAnim < 60) {
            xx = -15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 30) / 30) * (-17.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            yy = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 30) / 30) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*5)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 30) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
        }
        else if (tickAnim >= 60 && tickAnim < 130) {
            xx = -17.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 60) / 70) * (-17.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-17.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            yy = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*5) + (((tickAnim - 60) / 70) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-3) + (((tickAnim - 60) / 70) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-3))));
        }
        else if (tickAnim >= 130 && tickAnim < 160) {
            xx = -17.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 130) / 30) * (-17.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-17.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            yy = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 130) / 30) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 130) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Tail1, Tail1.rotateAngleX + (float) Math.toRadians(xx), Tail1.rotateAngleY + (float) Math.toRadians(yy), Tail1.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 30) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 0) / 30) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            yy = 3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 0) / 30) * (3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3) + (((tickAnim - 0) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3))));
        }
        else if (tickAnim >= 30 && tickAnim < 60) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 30) / 30) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            yy = 3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 30) / 30) * (3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-90))*5)-(3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3) + (((tickAnim - 30) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-90))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3))));
        }
        else if (tickAnim >= 60 && tickAnim < 130) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 60) / 70) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            yy = 3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-90))*5) + (((tickAnim - 60) / 70) * (3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-90))*5))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-90))*-3) + (((tickAnim - 60) / 70) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-90))*-3))));
        }
        else if (tickAnim >= 130 && tickAnim < 160) {
            xx = -2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3) + (((tickAnim - 130) / 30) * (-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3)-(-2.5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*3))));
            yy = 3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3) + (((tickAnim - 130) / 30) * (3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3)-(3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45))*-3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3) + (((tickAnim - 130) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-90))*-3))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Tail2, Tail2.rotateAngleX + (float) Math.toRadians(xx), Tail2.rotateAngleY + (float) Math.toRadians(yy), Tail2.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 30) {
            xx = 15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3) + (((tickAnim - 0) / 30) * (15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3)-(15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3))));
            yy = 3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3) + (((tickAnim - 0) / 30) * (3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-(3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3) + (((tickAnim - 0) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3))));
        }
        else if (tickAnim >= 30 && tickAnim < 60) {
            xx = 15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3) + (((tickAnim - 30) / 30) * (15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3)-(15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3))));
            yy = 3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3) + (((tickAnim - 30) / 30) * (3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-180))*3)-(3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3) + (((tickAnim - 30) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3))));
        }
        else if (tickAnim >= 60 && tickAnim < 130) {
            xx = 15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3) + (((tickAnim - 60) / 70) * (15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3)-(15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3))));
            yy = 3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-180))*3) + (((tickAnim - 60) / 70) * (3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-(3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-180))*3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-180))*-3) + (((tickAnim - 60) / 70) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-180))*-3))));
        }
        else if (tickAnim >= 130 && tickAnim < 160) {
            xx = 15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3) + (((tickAnim - 130) / 30) * (15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3)-(15+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3))));
            yy = 3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3) + (((tickAnim - 130) / 30) * (3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-(3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3) + (((tickAnim - 130) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-3))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Tail3, Tail3.rotateAngleX + (float) Math.toRadians(xx), Tail3.rotateAngleY + (float) Math.toRadians(yy), Tail3.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 30) {
            xx = 10 + (((tickAnim - 0) / 30) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-(10)));
            yy = 0 + (((tickAnim - 0) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3)-(0)));
            zz = 0 + (((tickAnim - 0) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(0)));
        }
        else if (tickAnim >= 30 && tickAnim < 60) {
            xx = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3) + (((tickAnim - 30) / 30) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3) + (((tickAnim - 30) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-190))*3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 30) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else if (tickAnim >= 60 && tickAnim < 130) {
            xx = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3) + (((tickAnim - 60) / 70) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-190))*3) + (((tickAnim - 60) / 70) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-190))*3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-190))*-3) + (((tickAnim - 60) / 70) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180-190))*-3))));
        }
        else if (tickAnim >= 130 && tickAnim < 160) {
            xx = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3) + (((tickAnim - 130) / 30) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3)-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*3))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3) + (((tickAnim - 130) / 30) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*90))*-3))));
            zz = -3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3) + (((tickAnim - 130) / 30) * (-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3)-(-3+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-190))*-3))));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Tail4, Tail4.rotateAngleX + (float) Math.toRadians(xx), Tail4.rotateAngleY + (float) Math.toRadians(yy), Tail4.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 20) {
            xx = -1.9925+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-(-1.9925+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = 0.087+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*5) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*5)-(0.087+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*5))));
            zz = 10.38144 + (((tickAnim - 0) / 20) * (-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5)-(10.38144)));
        }
        else if (tickAnim >= 20 && tickAnim < 40) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 20) / 20) * (-2.5164+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*5) + (((tickAnim - 20) / 20) * (0.1099+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*5))));
            zz = -5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5) + (((tickAnim - 20) / 20) * (10.59612-(-5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5))));
        }
        else if (tickAnim >= 40 && tickAnim < 160) {
            xx = -2.5164+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 40) / 120) * (-1.9925+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-(-2.5164+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = 0.1099+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*5) + (((tickAnim - 40) / 120) * (0.087+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*5)-(0.1099+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*5))));
            zz = 10.59612 + (((tickAnim - 40) / 120) * (10.38144-(10.59612)));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Lefthindflipper1, Lefthindflipper1.rotateAngleX + (float) Math.toRadians(xx), Lefthindflipper1.rotateAngleY + (float) Math.toRadians(yy), Lefthindflipper1.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 20) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-0.9996) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-0.9996))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*-2.4836) + (((tickAnim - 0) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*-2.5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*-2.4836))));
            zz = -10.00005 + (((tickAnim - 0) / 20) * (-10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5)-(-10.00005)));
        }
        else if (tickAnim >= 20 && tickAnim < 40) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1) + (((tickAnim - 20) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*-2.5) + (((tickAnim - 20) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*-2.5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*-2.5))));
            zz = -10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5) + (((tickAnim - 20) / 20) * (-10-(-10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5))));
        }
        else if (tickAnim >= 40 && tickAnim < 160) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1) + (((tickAnim - 40) / 120) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*-2.5) + (((tickAnim - 40) / 120) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*-2.5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-270))*-2.5))));
            zz = -10 + (((tickAnim - 40) / 120) * (-10-(-10)));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Lefthindflipper2, Lefthindflipper2.rotateAngleX + (float) Math.toRadians(xx), Lefthindflipper2.rotateAngleY + (float) Math.toRadians(yy), Lefthindflipper2.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 79) {
            xx = -3.7656+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 0) / 79) * (-3.7374+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-(-3.7656+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = -0.2469+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5) + (((tickAnim - 0) / 79) * (-0.2622+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5)-(-0.2469+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5))));
            zz = -13.38747 + (((tickAnim - 0) / 79) * (-13.37435-(-13.38747)));
        }
        else if (tickAnim >= 79 && tickAnim < 100) {
            xx = -3.7374+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 79) / 21) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-(-3.7374+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = -0.2622+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5) + (((tickAnim - 79) / 21) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5)-(-0.2622+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5))));
            zz = -13.37435 + (((tickAnim - 79) / 21) * (5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5)-(-13.37435)));
        }
        else if (tickAnim >= 100 && tickAnim < 120) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 100) / 20) * (-4.6197+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5) + (((tickAnim - 100) / 20) * (-0.303+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5))));
            zz = 5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5) + (((tickAnim - 100) / 20) * (-13.80166-(5+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360))*5))));
        }
        else if (tickAnim >= 120 && tickAnim < 160) {
            xx = -4.6197+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1) + (((tickAnim - 120) / 40) * (-3.7656+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1)-(-4.6197+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*1))));
            yy = -0.303+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5) + (((tickAnim - 120) / 40) * (-0.2469+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5)-(-0.303+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*5))));
            zz = -13.80166 + (((tickAnim - 120) / 40) * (-13.38747-(-13.80166)));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Righthindflipper1, Righthindflipper1.rotateAngleX + (float) Math.toRadians(xx), Righthindflipper1.rotateAngleY + (float) Math.toRadians(yy), Righthindflipper1.rotateAngleZ + (float) Math.toRadians(zz));




        if (tickAnim >= 0 && tickAnim < 79) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-0.4676) + (((tickAnim - 0) / 79) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-0.4606)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-0.4676))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5232) + (((tickAnim - 0) / 79) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5216)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5232))));
            zz = 15.02825 + (((tickAnim - 0) / 79) * (15.02896-(15.02825)));
        }
        else if (tickAnim >= 79 && tickAnim < 100) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-0.4606) + (((tickAnim - 79) / 21) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-0.4606))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5216) + (((tickAnim - 79) / 21) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5216))));
            zz = 15.02896 + (((tickAnim - 79) / 21) * (10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5)-(15.02896)));
        }
        else if (tickAnim >= 100 && tickAnim < 120) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1) + (((tickAnim - 100) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-0.6874)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-1))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5) + (((tickAnim - 100) / 20) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5068)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5))));
            zz = 10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5) + (((tickAnim - 100) / 20) * (15.00975-(10+(Math.sin((Math.PI/180)*(((double)tickAnim/20)*360-60))*5))));
        }
        else if (tickAnim >= 120 && tickAnim < 160) {
            xx = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-0.6874) + (((tickAnim - 120) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-0.4676)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*180))*-0.6874))));
            yy = (Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5068) + (((tickAnim - 120) / 40) * ((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5116)-((Math.sin((Math.PI/180)*(((double)tickAnim/20)*45-180))*-2.5068))));
            zz = 15.00975 + (((tickAnim - 120) / 40) * (15.02825-(15.00975)));
        }
        else {
            xx = 0;
            yy = 0;
            zz = 0;
        }
        this.setRotateAngle(Righthindflipper2, Righthindflipper2.rotateAngleX + (float) Math.toRadians(xx), Righthindflipper2.rotateAngleY + (float) Math.toRadians(yy), Righthindflipper2.rotateAngleZ + (float) Math.toRadians(zz));
    }

    public void animRunning(EntityLivingBase entitylivingbaseIn, float limbSwing, float limbSwingAmount, float partialTickTime) {
        EntityPrehistoricFloraRhomaleosaurus entity = (EntityPrehistoricFloraRhomaleosaurus) entitylivingbaseIn;
        int animCycle = 80;
        double tickAnim = (entity.ticksExisted + entity.getTickOffset()) - (int) (Math.floor((double) (entity.ticksExisted + entity.getTickOffset()) / (double) animCycle) * (double) animCycle) + partialTickTime;
        double xx = 0;
        double yy = 0;
        double zz = 0;
        this.setRotateAngle(Leftfrontflipper1, Leftfrontflipper1.rotateAngleX + (float) Math.toRadians(15+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-50))*30), Leftfrontflipper1.rotateAngleY + (float) Math.toRadians(10+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+70))*30), Leftfrontflipper1.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-60))*20));
        this.root.offsetX = (float) Math.toRadians(0);
        this.root.offsetY = (float) Math.toRadians(4);
        this.root.offsetZ = (float) Math.toRadians(0);
        this.setRotateAngle(Hips, Hips.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+30))*2), Hips.rotateAngleY + (float) Math.toRadians(0), Hips.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*90+30))*-3));
        this.Hips.offsetX = (float) Math.toRadians(0);
        this.Hips.offsetY = (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-50))*-0.5);
        this.Hips.offsetZ = (float) Math.toRadians(-2.5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+50))*2);
        this.setRotateAngle(Bodymiddle, Bodymiddle.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-60))*-2.5), Bodymiddle.rotateAngleY + (float) Math.toRadians(0), Bodymiddle.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*90-60))*3));
        this.setRotateAngle(Bodyfront, Bodyfront.rotateAngleX + (float) Math.toRadians(-2.5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-20))*-2), Bodyfront.rotateAngleY + (float) Math.toRadians(0), Bodyfront.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*90-20))*3));
        this.setRotateAngle(Neck1, Neck1.rotateAngleX + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-30))*-3), Neck1.rotateAngleY + (float) Math.toRadians(0), Neck1.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*90))*2.5));
        this.setRotateAngle(Neck2, Neck2.rotateAngleX + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+30))*-2.5), Neck2.rotateAngleY + (float) Math.toRadians(0), Neck2.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*90+30))*2.5));
        this.setRotateAngle(Neck3, Neck3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+50))*-2.5), Neck3.rotateAngleY + (float) Math.toRadians(0), Neck3.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*90+50))*2.5));
        this.setRotateAngle(Neck4, Neck4.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+30))*-2.5), Neck4.rotateAngleY + (float) Math.toRadians(0), Neck4.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*90+30))*2.5));
        this.setRotateAngle(Head, Head.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-90))*3), Head.rotateAngleY + (float) Math.toRadians(0), Head.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*90-90))*5));
        this.setRotateAngle(Lowerjaw, Lowerjaw.rotateAngleX + (float) Math.toRadians(1+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*90))*1), Lowerjaw.rotateAngleY + (float) Math.toRadians(0), Lowerjaw.rotateAngleZ + (float) Math.toRadians(0));
        this.setRotateAngle(Leftfrontflipper2, Leftfrontflipper2.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-20))*5), Leftfrontflipper2.rotateAngleY + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+100))*5), Leftfrontflipper2.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-90))*10));
        this.setRotateAngle(Leftfrontflipper3, Leftfrontflipper3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+10))*5), Leftfrontflipper3.rotateAngleY + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+130))*5), Leftfrontflipper3.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-120))*10));
        this.setRotateAngle(Rightfrontflipper1, Rightfrontflipper1.rotateAngleX + (float) Math.toRadians(15+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-70))*30), Rightfrontflipper1.rotateAngleY + (float) Math.toRadians(-10+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+50))*-30), Rightfrontflipper1.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-80))*-20));
        this.setRotateAngle(Rightfrontflipper2, Rightfrontflipper2.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-40))*5), Rightfrontflipper2.rotateAngleY + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+80))*-5), Rightfrontflipper2.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-110))*-10));
        this.setRotateAngle(Rightfrontflipper3, Rightfrontflipper3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-10))*5), Rightfrontflipper3.rotateAngleY + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+110))*-5), Rightfrontflipper3.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-140))*-10));
        this.setRotateAngle(Tail1, Tail1.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-10))*2.5), Tail1.rotateAngleY + (float) Math.toRadians(0), Tail1.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*90-10))*-3));
        this.setRotateAngle(Tail2, Tail2.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-60))*2.5), Tail2.rotateAngleY + (float) Math.toRadians(0), Tail2.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-60))*-3));
        this.setRotateAngle(Tail3, Tail3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-120))*5), Tail3.rotateAngleY + (float) Math.toRadians(0), Tail3.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-120))*-3));
        this.setRotateAngle(Tail4, Tail4.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-130))*5), Tail4.rotateAngleY + (float) Math.toRadians(0), Tail4.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-130))*-3));
        this.setRotateAngle(Lefthindflipper1, Lefthindflipper1.rotateAngleX + (float) Math.toRadians(15+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-80))*30), Lefthindflipper1.rotateAngleY + (float) Math.toRadians(-10+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-10))*25), Lefthindflipper1.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-150))*10));
        this.setRotateAngle(Lefthindflipper2, Lefthindflipper2.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-50))*5), Lefthindflipper2.rotateAngleY + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+20))*5), Lefthindflipper2.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-180))*10));
        this.setRotateAngle(Lefthindflipper3, Lefthindflipper3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-10))*5), Lefthindflipper3.rotateAngleY + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+50))*5), Lefthindflipper3.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-210))*10));
        this.setRotateAngle(Righthindflipper1, Righthindflipper1.rotateAngleX + (float) Math.toRadians(15+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-60))*30), Righthindflipper1.rotateAngleY + (float) Math.toRadians(10+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+10))*-25), Righthindflipper1.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-130))*-10));
        this.setRotateAngle(Righthindflipper2, Righthindflipper2.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-30))*5), Righthindflipper2.rotateAngleY + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+40))*-5), Righthindflipper2.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-160))*-10));
        this.setRotateAngle(Righthindflipper3, Righthindflipper3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+10))*5), Righthindflipper3.rotateAngleY + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180+70))*-5), Righthindflipper3.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/80D)*4D)*180-190))*-10));
    }

    public void animWalking(EntityLivingBase entitylivingbaseIn, float limbSwing, float limbSwingAmount, float partialTickTime) {
        EntityPrehistoricFloraRhomaleosaurus entity = (EntityPrehistoricFloraRhomaleosaurus) entitylivingbaseIn;
        int animCycle = 160;
        double tickAnim = (entity.ticksExisted + entity.getTickOffset()) - (int) (Math.floor((double) (entity.ticksExisted + entity.getTickOffset()) / (double) animCycle) * (double) animCycle) + partialTickTime;
        double xx = 0;
        double yy = 0;
        double zz = 0;
        this.root.offsetX = (float) Math.toRadians(0);
        this.root.offsetY = (float) Math.toRadians(2);
        this.root.offsetZ = (float) Math.toRadians(0);
        this.setRotateAngle(Hips, Hips.rotateAngleX + (float) Math.toRadians(3+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+120))*6), Hips.rotateAngleY + (float) Math.toRadians(0), Hips.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45+80))*-3));
        this.Hips.offsetX = (float) Math.toRadians(0);
        this.Hips.offsetY = (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+50))*-1);
        this.Hips.offsetZ = (float) Math.toRadians(-1.5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-10))*-2.5);
        this.setRotateAngle(Bodymiddle, Bodymiddle.rotateAngleX + (float) Math.toRadians(-2.5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+60))*-2.5), Bodymiddle.rotateAngleY + (float) Math.toRadians(0), Bodymiddle.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45+60))*3));
        this.setRotateAngle(Bodyfront, Bodyfront.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+50))*-2.5), Bodyfront.rotateAngleY + (float) Math.toRadians(0), Bodyfront.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45+50))*2));
        this.setRotateAngle(Neck1, Neck1.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+30))*-2.5), Neck1.rotateAngleY + (float) Math.toRadians(0), Neck1.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45+30))*3));
        this.setRotateAngle(Neck2, Neck2.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-50))*2.5), Neck2.rotateAngleY + (float) Math.toRadians(0), Neck2.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45-50))*-3));
        this.setRotateAngle(Neck3, Neck3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-50))*2.5), Neck3.rotateAngleY + (float) Math.toRadians(0), Neck3.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45-50))*-3));
        this.setRotateAngle(Neck4, Neck4.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-160))*-2.5), Neck4.rotateAngleY + (float) Math.toRadians(0), Neck4.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45-160))*3));
        this.setRotateAngle(Head, Head.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-190))*-2.5), Head.rotateAngleY + (float) Math.toRadians(0), Head.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45-80))*3));
        this.setRotateAngle(Leftfrontflipper1, Leftfrontflipper1.rotateAngleX + (float) Math.toRadians(15+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+260))*-20), Leftfrontflipper1.rotateAngleY + (float) Math.toRadians(15+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+190))*20), Leftfrontflipper1.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+30))*20));
        this.setRotateAngle(Leftfrontflipper2, Leftfrontflipper2.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+290))*-5), Leftfrontflipper2.rotateAngleY + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+220))*10), Leftfrontflipper2.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-10))*15));
        this.setRotateAngle(Leftfrontflipper3, Leftfrontflipper3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+320))*-5), Leftfrontflipper3.rotateAngleY + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+250))*10), Leftfrontflipper3.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-50))*15));
        this.setRotateAngle(Rightfrontflipper1, Rightfrontflipper1.rotateAngleX + (float) Math.toRadians(15+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+240))*-20), Rightfrontflipper1.rotateAngleY + (float) Math.toRadians(-15+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+170))*-20), Rightfrontflipper1.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+10))*-20));
        this.setRotateAngle(Rightfrontflipper2, Rightfrontflipper2.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+250))*-5), Rightfrontflipper2.rotateAngleY + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+200))*-10), Rightfrontflipper2.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-30))*-15));
        this.setRotateAngle(Rightfrontflipper3, Rightfrontflipper3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+300))*-5), Rightfrontflipper3.rotateAngleY + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+230))*-10), Rightfrontflipper3.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-70))*-15));
        this.setRotateAngle(Tail1, Tail1.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+30))*5), Tail1.rotateAngleY + (float) Math.toRadians(0), Tail1.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45+30))*-3));
        this.setRotateAngle(Tail2, Tail2.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-10))*2.5), Tail2.rotateAngleY + (float) Math.toRadians(0), Tail2.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45-10))*-3));
        this.setRotateAngle(Tail3, Tail3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-40))*9), Tail3.rotateAngleY + (float) Math.toRadians(0), Tail3.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45-50))*-3));
        this.setRotateAngle(Tail4, Tail4.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-40))*9), Tail4.rotateAngleY + (float) Math.toRadians(0), Tail4.rotateAngleZ + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*45-70))*-3));
        this.setRotateAngle(Lefthindflipper1, Lefthindflipper1.rotateAngleX + (float) Math.toRadians(15+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+170))*-20), Lefthindflipper1.rotateAngleY + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+80))*20), Lefthindflipper1.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-50))*15));
        this.setRotateAngle(Lefthindflipper2, Lefthindflipper2.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+200))*-5), Lefthindflipper2.rotateAngleY + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+110))*15), Lefthindflipper2.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-80))*10));
        this.setRotateAngle(Lefthindflipper3, Lefthindflipper3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+230))*-5), Lefthindflipper3.rotateAngleY + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+140))*15), Lefthindflipper3.rotateAngleZ + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-110))*10));
        this.setRotateAngle(Righthindflipper2, Righthindflipper2.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+220))*-5), Righthindflipper2.rotateAngleY + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+130))*-15), Righthindflipper2.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-60))*-10));
        this.setRotateAngle(Righthindflipper1, Righthindflipper1.rotateAngleX + (float) Math.toRadians(15+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+190))*-20), Righthindflipper1.rotateAngleY + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+100))*-20), Righthindflipper1.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-30))*-15));
        this.setRotateAngle(Righthindflipper3, Righthindflipper3.rotateAngleX + (float) Math.toRadians(Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+250))*-5), Righthindflipper3.rotateAngleY + (float) Math.toRadians(5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90+160))*-15), Righthindflipper3.rotateAngleZ + (float) Math.toRadians(-5+Math.sin((Math.PI/180)*((((double)tickAnim/160D)*8D)*90-90))*-10));

    }


    @Override
    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity e) {
        super.setRotationAngles(f, f1, f2, f3, f4, f5, e);
        //this.resetToDefaultPose();

        //this.body.offsetY = 1.50F;

        float neckYaw = MathHelper.clamp(MathHelper.wrapDegrees(f3), -90F, 90F);

        this.faceTarget(neckYaw, f4, 3, Neck1);
        this.faceTarget(neckYaw, f4, 3, Neck2);
        this.faceTarget(neckYaw, f4, 3, Neck3);
        this.faceTarget(neckYaw, f4, 3, Neck4);
        this.faceTarget(neckYaw, f4, 3, Head);

        AdvancedModelRenderer[] fishTail = {this.Tail1, this.Tail2, this.Tail3, this.Tail4};

        EntityPrehistoricFloraRhomaleosaurus ee = (EntityPrehistoricFloraRhomaleosaurus) e;
        ee.tailBuffer.applyChainSwingBuffer(fishTail);

    }

    public void animate(IAnimatedEntity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        animator.update(entity);
    }
}

