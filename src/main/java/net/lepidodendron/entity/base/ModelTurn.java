package net.lepidodendron.entity.base;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;

/** Visual angles only. Steering, collision and targeting keep the actual entity angles. */
public final class ModelTurn {
    private ModelTurn() {}

    static float step(float from, float to, float rate) {
        return from + MathHelper.clamp(MathHelper.wrapDegrees(to - from), -rate, rate);
    }

    static void updateBody(EntityLivingBase mob, float previous, float rate) {
        if (mob.ticksExisted <= 1 || mob.isRiding()) previous = mob.rotationYaw;
        previous = MathHelper.wrapDegrees(previous);
        mob.prevRenderYawOffset = previous;
        mob.renderYawOffset = step(previous, mob.rotationYaw, rate);
    }

    public static final class Look {
        private boolean initialized;
        public float yaw, previousYaw, pitch, previousPitch;

        void update(EntityLivingBase mob, float rate) {
            float offset = MathHelper.wrapDegrees(mob.rotationYawHead - mob.renderYawOffset);
            float target = mob.renderYawOffset + MathHelper.clamp(offset, -60.0F, 60.0F);
            if (!initialized || mob.isRiding()) {
                yaw = target;
                pitch = mob.rotationPitch;
                initialized = true;
            }
            previousYaw = MathHelper.wrapDegrees(yaw);
            previousPitch = pitch;
            float lookRate = Math.max(4.0F, rate * 2.0F);
            yaw = step(previousYaw, target, lookRate);
            pitch = step(pitch, mob.rotationPitch, lookRate);
        }
    }
}
