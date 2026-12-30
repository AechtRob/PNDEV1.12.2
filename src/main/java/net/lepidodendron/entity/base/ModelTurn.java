package net.lepidodendron.entity.base;

import net.ilexiconn.llibrary.server.animation.Animation;
import net.ilexiconn.llibrary.server.animation.IAnimatedEntity;
import net.minecraft.entity.Entity;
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
            if (mob instanceof EntityPrehistoricFloraTurningBase && !(mob instanceof EntityPrehistoricFloraTrilobiteBottomBase)) {
                rate = ((EntityPrehistoricFloraTurningBase) mob).getModelTurnRate();
            } else if (mob instanceof EntityPrehistoricFloraSlitheringWaterBase) {
                rate = ((EntityPrehistoricFloraSlitheringWaterBase) mob).getMaxTurnDistancePerTick();
            } else if (mob instanceof EntityPrehistoricFloraTrilobiteBottomBase) {
                rate = ((EntityPrehistoricFloraTrilobiteBottomBase) mob).getMaxTurnDistancePerTick();
            }
            if (mob instanceof EntityPrehistoricFloraTurningBase) {
                look.fadeAngle = ((EntityPrehistoricFloraTurningBase) mob).getHeadLookFadeAngle();
            }
            look.update(mob, rate);
        }
        return look;
    }

    // Only living models with an articulated head opt in. Never store a mob in its own weak-map value.
    public static float headLead(Entity entity) {
        Look look = LOOKS.get(entity);
        if (look == null || look.tick != entity.ticksExisted) return 0F;
        look.articulated = true;
        return look.renderLead;
    }

    static boolean updateLead(EntityPrehistoricFloraTurningBase mob, float previous, float rate, float ahead) {
        Look look = LOOKS.get(mob);
        if (look == null || !look.articulated) return false;
        Animation animation = mob.getAnimation();
        if (mob.ticksExisted <= 1 || mob.isRiding() || mob.isAIDisabled()
                || (animation != null && animation != IAnimatedEntity.NO_ANIMATION)) {
            look.turn.reset();
            return false;
        }
        boolean moving = mob.getDistanceSq(mob.prevPosX, mob.posY, mob.prevPosZ) > 1.0E-5D
                || (mob instanceof EntityPrehistoricFloraAgeableBase && ((EntityPrehistoricFloraAgeableBase) mob).getIsMoving());
        if (!moving && !look.turn.following) {
            look.turn.reset();
            return false;
        }
        mob.prevRenderYawOffset = MathHelper.wrapDegrees(previous);
        float delta = MathHelper.wrapDegrees(mob.rotationYaw - mob.prevRenderYawOffset);
        mob.renderYawOffset = mob.prevRenderYawOffset + look.turn.advance(mob, delta, ahead, rate);
        return true;
    }

    private static float bodyStep(EntityPrehistoricFloraTurningBase mob, float delta, float rate, boolean following) {
        float speed = rate > 0F ? rate : Math.max(0.01F, mob.getDefaultBodyTurnRate());
        if (Math.abs(delta) < Math.min(0.25F, speed)) return delta;
        float ease = MathHelper.clamp(mob.getBodyTurnEasing(), 0.001F, 1F);
        return following ? MathHelper.clamp(delta * ease, -speed, speed) : 0F;
    }

    // A dedicated server cannot read a client's renderYawOffset. Follow the same
    // turn curve and allow for the tracking packet and client interpolation.
    static final class TargetFacing {
        private float body;
        private boolean following;
        private int settled;

        void update(EntityPrehistoricFloraTurningBase mob) {
            float yaw = mob.rotationYaw;
            if (mob.ticksExisted <= 1 || mob.isRiding()) {
                body = yaw;
                following = false;
                settled = 0;
            }
            float delta = MathHelper.wrapDegrees(yaw - body);
            body = MathHelper.wrapDegrees(body + bodyStep(mob, delta, mob.getModelTurnRate(), following));
            float lag = Math.abs(MathHelper.wrapDegrees(yaw - body));
            following = lag > 0.01F;
            settled = lag <= 1F ? Math.min(6, settled + 1) : 0;
        }

        boolean ready(EntityPrehistoricFloraTurningBase mob, float target) {
            return settled >= 6 && Math.abs(MathHelper.wrapDegrees(target - body)) <= 1F
                    && Math.abs(MathHelper.wrapDegrees(target - mob.rotationYaw)) <= 1F
                    && Math.abs(MathHelper.wrapDegrees(target - mob.renderYawOffset)) <= 1F
                    && Math.abs(MathHelper.wrapDegrees(target - mob.rotationYawHead)) <= 1F;
        }
    }

    static final class Turn {
        private float previousLead, lead;
        private boolean following;

        void reset() {
            previousLead = lead = 0F;
            following = false;
        }

        float advance(EntityPrehistoricFloraTurningBase mob, float delta, float ahead, float rate) {
            previousLead = lead;
            float anticipation = Math.max(0F, mob.getHeadAnticipationLimit());
            float headSpeed = Math.max(0F, mob.getHeadTurnRate());
            float limit = Math.max(0F, mob.getMaxHeadLead());
            float headEase = MathHelper.clamp(mob.getHeadTurnEasing(), 0.001F, 1F);
            float bodyStep = bodyStep(mob, delta, rate, following);
            float error = delta + MathHelper.clamp(ahead, -anticipation, anticipation) - lead;
            float headStep = Math.abs(error) < Math.min(0.25F, headSpeed) ? error : MathHelper.clamp(error * headEase, -headSpeed, headSpeed);
            lead = MathHelper.clamp(lead + headStep - bodyStep, -limit, limit);
            following = Math.abs(delta - bodyStep) > 0.01F || Math.abs(lead) > 0.01F;
            return bodyStep;
        }

        float interpolate(float partialTicks) {
            return previousLead + (lead - previousLead) * MathHelper.clamp(partialTicks, 0F, 1F);
        }
    }

    public static final class Look {
        private final Turn turn = new Turn();
        private boolean articulated;
        private float renderLead, fadeAngle;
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
            renderLead = turn.interpolate(partialTicks);
            float look = previousYaw + (yaw - previousYaw) * partialTicks;
            return look * (1F - Math.min(1F, Math.abs(renderLead) / Math.max(0.001F, fadeAngle)));
        }

        public float pitch(float partialTicks) {
            return previousPitch + (pitch - previousPitch) * partialTicks;
        }
    }
}
