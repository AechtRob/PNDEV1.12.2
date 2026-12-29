package net.lepidodendron.entity;

import net.lepidodendron.entity.base.EntityPrehistoricFloraAgeableBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;

final class SauropodSweep {
    static final float TURN_RATE = 6F;

    private SauropodSweep() {}

    static void aim(EntityLiving mob) {
        EntityLivingBase target = mob.getAttackTarget();
        if (mob.world.isRemote || target == null) return;
        double dx = target.posX - mob.posX;
        double dz = target.posZ - mob.posZ;
        if (dx * dx + dz * dz < 0.001D) return;
        float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
        float turn = MathHelper.wrapDegrees(yaw - mob.rotationYaw);
        mob.rotationYaw += MathHelper.clamp(turn, -TURN_RATE, TURN_RATE);
        mob.rotationYawHead = mob.renderYawOffset = mob.rotationYaw;
    }

    // Adult hitbox mean, with an exception for Xinjiangtitan's long model.
    static double multiplier(EntityPrehistoricFloraAgeableBase mob) {
        float size = (mob.maxWidth + mob.maxHeight) * 0.5F;
        double adult = mob instanceof EntityPrehistoricFloraXinjiangtitan || size >= 3.7F ? 4D
                : size >= 2.7F ? 3D : 2D;
        return 1D + (adult - 1D) * MathHelper.clamp(mob.getAgeScale(), 0F, 1F);
    }

    static void pushForward(EntityPrehistoricFloraAgeableBase mob, double strength, double lift) {
        double yaw = Math.toRadians(mob.renderYawOffset);
        double impulse = strength * multiplier(mob);
        mob.getAttackTarget().addVelocity(-Math.sin(yaw) * impulse, lift, Math.cos(yaw) * impulse);
    }

}
