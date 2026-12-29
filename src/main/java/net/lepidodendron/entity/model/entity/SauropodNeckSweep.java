package net.lepidodendron.entity.model.entity;

import net.ilexiconn.llibrary.client.model.tools.AdvancedModelRenderer;

final class SauropodNeckSweep {
    private final AdvancedModelRenderer[] chain;
    private final float[] pitch;
    private final float arc;
    private final boolean extended;

    SauropodNeckSweep(float arcDegrees, float[] pitchDegrees, AdvancedModelRenderer... chain) {
        this(false, arcDegrees, pitchDegrees, chain);
    }

    SauropodNeckSweep(boolean extended, float arcDegrees, float[] pitchDegrees, AdvancedModelRenderer... chain) {
        this.extended = extended;
        if (chain.length != pitchDegrees.length) throw new IllegalArgumentException("Neck joint count");
        this.chain = chain;
        this.pitch = pitchDegrees;
        this.arc = (float) Math.toRadians(arcDegrees);
        for (int i = 0; i < pitch.length; i++) pitch[i] = (float) Math.toRadians(pitch[i]);
    }

    float apply(float tick, int impact, int duration) {
        if (tick <= 0 || tick >= duration) return 0F;
        float recovery = duration - impact;
        float down = smooth(tick / (impact * (extended ? 0.76F : 0.84F)))
                * (1F - smooth((tick - impact - 1F) / (recovery - 1F)));
        float halfSwing = impact * 0.32F;
        for (int i = 0; i < chain.length; i++) {
            float along = (float) i / (chain.length - 1);
            float half = halfSwing * (1F - 0.3F * along);
            float turn;
            if (tick < impact - half) {
                float approach = tick / (impact - half);
                turn = extended ? -(float) Math.sin(1.5707963F * smooth(approach)) : -smooth(approach);
            } else if (tick <= impact + half) {
                turn = 2F * smooth((tick - impact + half) / (2F * half)) - 1F;
            } else {
                turn = smooth((duration - tick) / (recovery - half));
            }
            float share = extended ? (i < 4 ? 0.25F : 0F) : i == 0 ? 0.58F : i == 1 ? 0.22F : 0.2F / (chain.length - 2);
            chain[i].rotateAngleX += pitch[i] * down;
            chain[i].rotateAngleY += arc * share * turn;
        }
        return down;
    }

    static void crouch(float amount, float backDegrees, float chestDegrees,
                       AdvancedModelRenderer body, AdvancedModelRenderer chest,
                       AdvancedModelRenderer left, AdvancedModelRenderer leftLower, AdvancedModelRenderer leftFoot,
                       AdvancedModelRenderer right, AdvancedModelRenderer rightLower, AdvancedModelRenderer rightFoot) {
        if (amount <= 0F) return;
        float back = (float) Math.toRadians(backDegrees * amount);
        float tilt = (float) Math.toRadians(chestDegrees * amount);
        flexLeg(body, chest, left, leftLower, leftFoot, back, tilt);
        flexLeg(body, chest, right, rightLower, rightFoot, back, tilt);
        body.rotateAngleX += back;
        chest.rotateAngleX += tilt;
    }

    private static void flexLeg(AdvancedModelRenderer body, AdvancedModelRenderer chest,
                                AdvancedModelRenderer upper, AdvancedModelRenderer lower, AdvancedModelRenderer foot,
                                float back, float tilt) {
        double b = body.rotateAngleX, c = b + chest.rotateAngleX;
        double a = c + upper.rotateAngleX, k = a + lower.rotateAngleX;
        double y = rotatedY(chest, b) - rotatedY(chest, b + back)
                + rotatedY(upper, c) - rotatedY(upper, c + back + tilt)
                + rotatedY(lower, a) + rotatedY(foot, k);
        double z = rotatedZ(chest, b) - rotatedZ(chest, b + back)
                + rotatedZ(upper, c) - rotatedZ(upper, c + back + tilt)
                + rotatedZ(lower, a) + rotatedZ(foot, k);
        double l1 = Math.hypot(lower.rotationPointY, lower.rotationPointZ);
        double l2 = Math.hypot(foot.rotationPointY, foot.rotationPointZ);
        double cosine = (y * y + z * z - l1 * l1 - l2 * l2) / (2 * l1 * l2);
        double u = Math.atan2(lower.rotationPointZ, lower.rotationPointY);
        double v = Math.atan2(foot.rotationPointZ, foot.rotationPointY);
        double elbow = -Math.acos(Math.max(-1, Math.min(1, cosine)));
        double shoulder = Math.atan2(z, y) - Math.atan2(l2 * Math.sin(elbow), l1 + l2 * Math.cos(elbow));
        upper.rotateAngleX = (float) (shoulder - u - c - back - tilt);
        lower.rotateAngleX = (float) (elbow + u - v);
        foot.rotateAngleX += (float) (k - (shoulder + elbow - v));
    }

    private static double rotatedY(AdvancedModelRenderer joint, double angle) {
        return joint.rotationPointY * Math.cos(angle) - joint.rotationPointZ * Math.sin(angle);
    }

    private static double rotatedZ(AdvancedModelRenderer joint, double angle) {
        return joint.rotationPointY * Math.sin(angle) + joint.rotationPointZ * Math.cos(angle);
    }

    private static float smooth(float t) {
        t = Math.max(0F, Math.min(1F, t));
        return t * t * (3F - 2F * t);
    }
}
