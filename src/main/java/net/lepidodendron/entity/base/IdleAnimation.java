package net.lepidodendron.entity.base;

import net.ilexiconn.llibrary.server.animation.Animation;
import net.ilexiconn.llibrary.server.animation.AnimationHandler;
import net.ilexiconn.llibrary.server.animation.IAnimatedEntity;
import net.lepidodendron.LepidodendronMod;
import net.lepidodendron.entity.EntityPrehistoricFloraBrachytrachelopan;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;

@Mod.EventBusSubscriber(modid = LepidodendronMod.MODID)
public final class IdleAnimation<T extends EntityLiving & IAnimatedEntity> {
    // Server thread only. Reset callbacks must use their argument, never capture the mob.
    private static final Map<EntityLiving, IdleAnimation<?>> ACTIVE = new WeakHashMap<>();
    private final Animation animation;
    private final boolean resting;
    private final Consumer<T> reset;
    private double x, y, z;

    private IdleAnimation(T mob, Animation animation, Consumer<T> reset, boolean resting) {
        this.resting = resting;
        this.animation = animation;
        this.reset = reset;
        remember(mob);
        coastX = mob.motionX;
        coastZ = mob.motionZ;
    }

    private void remember(EntityLiving mob) {
        x = mob.posX;
        y = mob.posY;
        z = mob.posZ;
    }

    public static <T extends EntityLiving & IAnimatedEntity> void start(T mob, Animation animation) {
        start(mob, animation, ignored -> {});
    }

    public static <T extends EntityLiving & IAnimatedEntity> void start(T mob, Animation animation, Consumer<T> reset) {
        start(mob, animation, reset, false);
    }

    // Only ground-based resting poses require continuous support.
    public static <T extends EntityLiving & IAnimatedEntity> void startRest(T mob, Animation animation, Consumer<T> reset) {
        start(mob, animation, reset, true);
    }

    private static boolean fullySupported(EntityLiving mob) {
        if (!mob.onGround) return false;
        AxisAlignedBB box = mob.getEntityBoundingBox();
        AxisAlignedBB feet = new AxisAlignedBB(box.minX, box.minY - 1.0E-5D, box.minZ,
                box.maxX, box.minY, box.maxZ);
        // A null entity excludes boats and other mobs from the supporting shapes.
        return covers(feet, mob.world.getCollisionBoxes(null, feet));
    }

    private static boolean covers(AxisAlignedBB feet, List<AxisAlignedBB> blocks) {
        // Slice at collision edges. Each strip must be covered from front to back,
        // even when slabs, stairs or several neighbouring blocks share the load.
        final double epsilon = 1.0E-7D;
        double x = feet.minX;
        while (x < feet.maxX - epsilon) {
            double nextX = feet.maxX;
            double z = feet.minZ;
            while (z < feet.maxZ - epsilon) {
                double nextZ = z;
                for (AxisAlignedBB block : blocks) {
                    if (block.minX > x + epsilon || block.maxX <= x + epsilon
                            || block.minZ > z + epsilon || block.maxZ <= nextZ) continue;
                    nextZ = block.maxZ;
                    nextX = Math.min(nextX, block.maxX);
                }
                if (nextZ <= z) return false;
                z = nextZ;
            }
            x = nextX;
        }
        return true;
    }

    private static <T extends EntityLiving & IAnimatedEntity> void start(T mob, Animation animation, Consumer<T> reset, boolean resting) {
        if (mob.world.isRemote) return;
        if (mob.hurtTime > 0 || falling(mob) || (resting && !fullySupported(mob))) {
            reset.accept(mob);
            return;
        }
        mob.setAnimation(animation);
        ACTIVE.put(mob, new IdleAnimation<>(mob, animation, reset, resting));
    }

    private static boolean swimming(EntityLiving mob) {
        if (mob instanceof EntityPrehistoricFloraLandBase) {
            EntityPrehistoricFloraLandBase land = (EntityPrehistoricFloraLandBase) mob;
            return land.canSwim() && land.isSwimmingInWater() && !land.onGround;
        }
        return mob.isInWater();
    }

    private static boolean supported(EntityLiving mob) {
        return mob.isOnLadder() || swimming(mob) || mob.isRiding()
            || mob instanceof EntityPrehistoricFloraLandClimbingBase && ((EntityPrehistoricFloraLandClimbingBase) mob).getIsClimbing()
            || mob instanceof EntityPrehistoricFloraLandClimbingGlidingBase && ((EntityPrehistoricFloraLandClimbingGlidingBase) mob).getIsFlying()
            || mob instanceof EntityPrehistoricFloraCrawlingFlyingInsectBase && ((EntityPrehistoricFloraCrawlingFlyingInsectBase) mob).getIsFlying()
            || mob instanceof EntityPrehistoricFloraInsectFlyingBase && (((EntityPrehistoricFloraInsectFlyingBase) mob).isFlying()
                || ((EntityPrehistoricFloraInsectFlyingBase) mob).getAttachmentPos() != null)
            || mob instanceof EntityPrehistoricFloraLandClimbingFlyingBase && (((EntityPrehistoricFloraLandClimbingFlyingBase) mob).isFlying()
                || ((EntityPrehistoricFloraLandClimbingFlyingBase) mob).getAttachmentPos() != null)
            || mob instanceof EntityPrehistoricFloraLandClimbingFlyingWalkingBase && (((EntityPrehistoricFloraLandClimbingFlyingWalkingBase) mob).isFlying()
                || ((EntityPrehistoricFloraLandClimbingFlyingWalkingBase) mob).getAttachmentPos() != null)
            || mob instanceof EntityPrehistoricFloraAquaticSticker && (((EntityPrehistoricFloraAquaticSticker) mob).isFlying()
                || ((EntityPrehistoricFloraAquaticSticker) mob).getAttachmentPos() != null);
    }

    private static boolean falling(EntityLiving mob) {
        return !mob.onGround && !supported(mob);
    }

    private static final double MAX_DISPLACEMENT = 0.5D;
    private double coastX, coastZ;
    private int pushedTicks;

    // Record the impulse before movement. Do not move the reference point on
    // successive pushes or a slow shove would never accumulate half a block.
    static void pushed(EntityLiving mob) {
        if (mob.world == null || mob.world.isRemote) return;
        IdleAnimation<?> idle = ACTIVE.get(mob);
        if (idle != null) {
            idle.pushedTicks = 10;
            idle.coastX = idle.coastZ = 0;
        }
    }

    private boolean displaced(EntityLiving mob) {
        double dx = mob.posX - x, dy = mob.posY - y, dz = mob.posZ - z;
        boolean pulled = mob.getLeashed() && mob.getLeashHolder() != null
                && mob.getDistanceSq(mob.getLeashHolder()) > 36D;
        boolean forced = pulled || pushedTicks > 0 || mob.velocityChanged;
        if (pushedTicks > 0) pushedTicks--;

        // A grounded mob may finish its existing stride. Only forgive motion
        // in the original direction while its horizontal speed is decaying.
        double speedSq = coastX * coastX + coastZ * coastZ;
        double stepSq = dx * dx + dz * dz;
        double dot = dx * coastX + dz * coastZ;
        boolean coasting = dot > 0 && dot * dot >= 0.98D * speedSq * stepSq
                && stepSq <= speedSq * 1.0001D
                && mob.motionX * mob.motionX + mob.motionZ * mob.motionZ < speedSq * 0.99D
                && Math.abs(dy) < 1.0E-5D;
        boolean mobile = supported(mob) && (!mob.onGround || swimming(mob));
        if (!forced && (coasting || mobile)) {
            remember(mob);
            coastX = mob.motionX;
            coastZ = mob.motionZ;
            return false;
        }
        coastX = coastZ = 0;
        return dx * dx + dy * dy + dz * dz > MAX_DISPLACEMENT * MAX_DISPLACEMENT;
    }

    @SubscribeEvent
    public static void update(LivingEvent.LivingUpdateEvent event) {
        if (event.getEntity().world.isRemote || !(event.getEntity() instanceof EntityLiving)) return;
        EntityLiving mob = (EntityLiving) event.getEntity();
        IdleAnimation<?> idle = ACTIVE.get(mob);
        if (idle == null) return;
        if (((IAnimatedEntity) mob).getAnimation() != idle.animation) {
            ACTIVE.remove(mob);
            return;
        }
        if (mob.hurtTime > 0 || falling(mob) || (idle.resting && !fullySupported(mob)) || idle.displaced(mob)) {
            interrupt(mob);
        }
    }

    @SubscribeEvent
    public static void hit(LivingAttackEvent event) {
        interrupt(event.getEntityLiving());
    }

    @SubscribeEvent
    public static void damaged(LivingDamageEvent event) {
        interrupt(event.getEntityLiving());
    }

    @SubscribeEvent
    public static void knockedBack(LivingKnockBackEvent event) {
        // The bite deals damage without the vanilla hit impulse.
        if (event.getOriginalAttacker() instanceof EntityPrehistoricFloraBrachytrachelopan) {
            event.setCanceled(true);
            return;
        }
        interrupt(event.getEntityLiving());
    }

    public static void interrupt(net.minecraft.entity.EntityLivingBase mob) {
        if (mob.world.isRemote) return;
        IdleAnimation<?> idle = ACTIVE.remove(mob);
        if (idle != null) idle.stop((EntityLiving) mob);
    }

    @SuppressWarnings("unchecked")
    private void stop(EntityLiving entity) {
        // The map key is the same mob passed to start().
        T mob = (T) entity;
        reset.accept(mob);
        if (mob.getAnimation() == animation || mob.getAnimation() == IAnimatedEntity.NO_ANIMATION) {
            mob.setAnimationTick(0);
            AnimationHandler.INSTANCE.sendAnimationMessage(mob, IAnimatedEntity.NO_ANIMATION);
        }
    }
}
