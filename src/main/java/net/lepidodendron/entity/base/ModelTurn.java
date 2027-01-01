package net.lepidodendron.entity.base;

import net.ilexiconn.llibrary.server.animation.Animation;
import net.ilexiconn.llibrary.server.animation.IAnimatedEntity;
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

    static boolean updateMovingBody(EntityPrehistoricFloraTurningBase mob, float previous, float rate) {
        Animation animation = mob.getAnimation();
        if (mob.ticksExisted <= 1 || mob.isRiding() || mob.isAIDisabled()) {
            mob.followingBodyTurn = false;
            return false;
        }
        boolean moving = mob.getDistanceSq(mob.prevPosX, mob.posY, mob.prevPosZ) > 1.0E-5D
                || (mob instanceof EntityPrehistoricFloraAgeableBase && ((EntityPrehistoricFloraAgeableBase) mob).getIsMoving());
        if ((animation != null && animation != IAnimatedEntity.NO_ANIMATION)
                || (!moving && !mob.followingBodyTurn)) {
            mob.followingBodyTurn = false;
            return false;
        }
        mob.prevRenderYawOffset = MathHelper.wrapDegrees(previous);
        float delta = MathHelper.wrapDegrees(mob.rotationYaw - mob.prevRenderYawOffset);
        float step = bodyStep(mob, delta, rate, mob.followingBodyTurn);
        mob.renderYawOffset = mob.prevRenderYawOffset + step;
        mob.followingBodyTurn = Math.abs(delta - step) > 0.01F;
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
}
