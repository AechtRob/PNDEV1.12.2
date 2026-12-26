package net.lepidodendron.entity.base;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;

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

    // Client render state only. Model instances are shared, so keep each mob's
    // look separate and let unloaded entities disappear from the cache.
    private static final java.util.Map<EntityLivingBase, Look> LOOKS = new java.util.WeakHashMap<>();

    public static Look look(EntityLivingBase mob) {
        Look look = LOOKS.computeIfAbsent(mob, ignored -> new Look());
        if (look.tick != mob.ticksExisted) {
            float rate = 0F;
            if (mob instanceof EntityPrehistoricFloraAgeableBase) {
                rate = ((EntityPrehistoricFloraAgeableBase) mob).getModelTurnRate();
            } else if (mob instanceof EntityPrehistoricFloraSlitheringWaterBase) {
                rate = ((EntityPrehistoricFloraSlitheringWaterBase) mob).getMaxTurnDistancePerTick();
            } else if (mob instanceof EntityPrehistoricFloraTrilobiteBottomBase) {
                rate = ((EntityPrehistoricFloraTrilobiteBottomBase) mob).getMaxTurnDistancePerTick();
            }
            look.update(mob, rate);
        }
        return look;
    }

    public static final class Look {
        private int tick = Integer.MIN_VALUE;
        private float yaw, previousYaw, pitch, previousPitch;

        private void update(EntityLivingBase mob, float rate) {
            float offset = MathHelper.wrapDegrees(mob.rotationYawHead - mob.renderYawOffset);
            // A target directly behind the mob has no stable left/right side.
            // Ease back towards centre as it passes behind the body.
            float limit = Math.min(60F, 180F - Math.abs(offset));
            float target = MathHelper.clamp(offset, -limit, limit);
            float speed = rate > 0F ? MathHelper.clamp(rate, 2F, 12F) : 8F;
            int elapsed = mob.ticksExisted - tick;
            if (tick == Integer.MIN_VALUE || elapsed <= 0 || elapsed > 20) {
                previousYaw = yaw = target;
                previousPitch = pitch = mob.rotationPitch;
            } else {
                // Relative angles must pass through zero when changing sides.
                previousYaw = approach(yaw, target, speed * (elapsed - 1));
                previousPitch = approach(pitch, mob.rotationPitch, speed * (elapsed - 1));
                yaw = approach(previousYaw, target, speed);
                pitch = approach(previousPitch, mob.rotationPitch, speed);
            }
            tick = mob.ticksExisted;
        }

        private static float approach(float from, float to, float amount) {
            return from + MathHelper.clamp(to - from, -amount, amount);
        }

        public float yaw(float partialTicks) {
            return previousYaw + (yaw - previousYaw) * partialTicks;
        }

        public float pitch(float partialTicks) {
            return previousPitch + (pitch - previousPitch) * partialTicks;
        }
    }
}
