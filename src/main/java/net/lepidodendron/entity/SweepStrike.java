package net.lepidodendron.entity;

import net.lepidodendron.entity.base.EntityPrehistoricFloraAgeableBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;

/** Per-attacker state. Only the combat target can be struck, once per animation. */
final class SweepStrike {
    private final SweepGeometry geometry;
    private boolean spent;

    private final boolean kick;

    SweepStrike(String name) {
        this(name, false);
    }

    SweepStrike(String name, boolean kick) {
        this.kick = kick;
        geometry = SweepGeometry.forName(name);
    }

    AxisAlignedBB reach(EntityPrehistoricFloraAgeableBase mob, AxisAlignedBB original) {
        double radius = geometry.reach * mob.getAgeScale();
        if (kick) return new AxisAlignedBB(mob.posX-radius, mob.posY, mob.posZ-radius,
                mob.posX+radius, mob.posY+radius, mob.posZ+radius);
        return original.union(new AxisAlignedBB(mob.posX-radius, original.minY, mob.posZ-radius,
                mob.posX+radius, original.maxY, mob.posZ+radius));
    }

    void reset() {
        spent = false;
    }

    void update(EntityPrehistoricFloraAgeableBase mob, DamageSource source, double strength) {
        int tick = mob.getAnimationTick();
        if (mob.world.isRemote) return;
        if (kick && tick < 8 && mob.getAttackTarget() != null) {
            // Line up the moving left foot with the victim before extending it.
            EntityLivingBase victim = mob.getAttackTarget();
            double dx = victim.posX - mob.posX, dz = victim.posZ - mob.posZ;
            float desired = (float)Math.toDegrees(Math.atan2(-dx, dz)
                    + Math.atan2(0.55D * mob.getAgeScale(), Math.hypot(dx, dz)));
            float delta = net.minecraft.util.math.MathHelper.wrapDegrees(desired - mob.rotationYaw);
            mob.rotationYaw += net.minecraft.util.math.MathHelper.clamp(delta, -6F, 6F);
            mob.rotationYawHead = mob.renderYawOffset = mob.rotationYaw;
        }
        if (mob.getAnimation() != mob.ATTACK_ANIMATION || !geometry.active(tick)) {
            spent = false;
            return;
        }
        EntityLivingBase target = mob.getAttackTarget();
        if (spent || target == null || !target.isEntityAlive()) return;
        AxisAlignedBB box = target.getEntityBoundingBox();
        boolean trample = mob.getEntityBoundingBox().grow(1.0E-6D).intersects(box);
        double yaw = Math.toRadians(mob.renderYawOffset);
        if (mob instanceof EntityPrehistoricFloraShunosaurus) {
            yaw -= Math.toRadians(((EntityPrehistoricFloraShunosaurus) mob).getRotationAngle());
        }
        if (!trample && !geometry.touches(tick, yaw, mob.getAgeScale(),
                (box.minX+box.maxX)*0.5-mob.posX, (box.minY+box.maxY)*0.5-mob.posY,
                (box.minZ+box.maxZ)*0.5-mob.posZ, (box.maxX-box.minX)*0.5,
                (box.maxY-box.minY)*0.5, (box.maxZ-box.minZ)*0.5)) return;
        if (!mob.canEntityBeSeen(target)) return;
        spent = true;
        float damage = (float) mob.getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).getAttributeValue();
        if (target.attackEntityFrom(source, damage) && !trample) {
            double scale = mob.getAgeScale();
            double impulse = strength * SauropodSweep.multiplier(mob) * 0.5D;
            if (mob instanceof EntityPrehistoricFloraPatagotitan || mob instanceof EntityPrehistoricFloraSauroposeidon) {
                impulse *= 1D + 3D * Math.min(1D, scale);
            }
            if (mob instanceof EntityPrehistoricFloraEuropasaurus) impulse = 0.125D;
            if (kick) {
                target.addVelocity(-Math.sin(yaw)*impulse, 0.1D, Math.cos(yaw)*impulse);
            } else if (mob instanceof EntityPrehistoricFloraShunosaurus) {
                target.addVelocity(Math.cos(yaw)*impulse, 0.1D, Math.sin(yaw)*impulse);
            } else {
                target.addVelocity(-Math.cos(yaw)*impulse, 0, -Math.sin(yaw)*impulse);
            }
        }
        if (mob.getOneHit()) {
            mob.setAttackTarget(null);
            mob.setRevengeTarget(null);
            mob.setWarnTarget(null);
        }
        mob.setOneHit(false);
    }
}
