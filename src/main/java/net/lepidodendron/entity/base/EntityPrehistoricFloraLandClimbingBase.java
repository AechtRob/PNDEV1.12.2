package net.lepidodendron.entity.base;

import net.ilexiconn.llibrary.client.model.tools.ChainBuffer;
import net.lepidodendron.block.BlockCageSmall;
import net.lepidodendron.block.BlockGlassJar;
import net.lepidodendron.util.MaterialLatex;
import net.lepidodendron.util.MaterialResin;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.MoverType;
import net.minecraft.init.MobEffects;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.*;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;

public abstract class EntityPrehistoricFloraLandClimbingBase extends EntityPrehistoricFloraLandBase {
    @Override
    public void onJarBroken() {
        ascentWall = null;
        descentEdge = null;
        ledge = null;
        setIsClimbing(false);
        setStartingToClimb(false);
        setClimbFacing(EnumFacing.DOWN);
        setHeadCollided(false);
        setHeadBlockCooldown(0);
        setClimbingCooldown(20);
        getNavigator().clearPath();
    }


    public BlockPos currentTarget;
    @SideOnly(Side.CLIENT)
    public ChainBuffer chainBuffer;
    private int wallRecoveryGraceTicks;
    // 0 = ascending, 1..20 = turn on the wall, 21..30 = roll out onto the floor.
    public static final int WALL_TURN_TICKS = 20;
    public static final int WALL_LANDING_TICKS = 10;
    public static final int DESCENT_END = WALL_TURN_TICKS + WALL_LANDING_TICKS;
    private static final DataParameter<Integer> DESCENT = EntityDataManager.createKey(EntityPrehistoricFloraLandClimbingBase.class, DataSerializers.VARINT);

    public boolean canClimbDown() {
        return canClimb();
    }

    // Only the server needs the exact movement timer. The tracked value is a
    // phase marker, so holding a pose or advancing a turn sends no tick updates.
    private int descentTick;
    private int previousWallPose;
    private int wallPose;
    private int lastWallPhase;

    public int getDescentTick() {
        return world.isRemote ? dataManager.get(DESCENT) : descentTick;
    }

    private void setDescentTick(int tick) {
        if (world.isRemote) return;
        descentTick = tick;
        int phase;
        if (tick < 0) phase = -WALL_TURN_TICKS;
        else if (tick == 0) phase = 0;
        else if (tick < WALL_TURN_TICKS) phase = 1;
        else if (tick == WALL_TURN_TICKS) phase = WALL_TURN_TICKS;
        else if (tick <= DESCENT_END) phase = WALL_TURN_TICKS + 1;
        else phase = ENTRY_END;
        if (dataManager.get(DESCENT) != phase) dataManager.set(DESCENT, phase);
    }

    // Local pose runs from upright (0), through head down (20), to feet on
    // horizontal ground (30). Both directions use the same continuous scale.
    private void updateWallPose() {
        int phase = getIsClimbing() ? dataManager.get(DESCENT) : 0;
        if (!getIsClimbing()) {
            previousWallPose = wallPose = lastWallPhase = 0;
            return;
        }
        if (lastWallPhase == 0 && phase != 0) {
            // Starting over a lip, or first seeing an already attached mob.
            if (phase == ENTRY_END) wallPose = DESCENT_END;
            else if (phase != 1) wallPose = WALL_TURN_TICKS;
        }
        previousWallPose = wallPose;
        int target = phase <= 0 ? 0 : phase == WALL_TURN_TICKS + 1 ? DESCENT_END : WALL_TURN_TICKS;
        wallPose += Integer.compare(target, wallPose);
        lastWallPhase = phase;
    }

    public float getWallPose(float partialTicks) {
        return previousWallPose + (wallPose - previousWallPose) * MathHelper.clamp(partialTicks, 0F, 1F);
    }

    private boolean hasDescentSupport(EnumFacing face) {
        BlockPos wall = new BlockPos(this).offset(face.getOpposite());
        if (isBlockClimbable(world, wall, face)) return true;
        // The last upward step can take the feet just past the lip.
        return posY - wall.getY() <= 0.25 && isBlockClimbable(world, wall.down(), face);
    }

    private double floorDistance(double range) {
        return floorDistance(getEntityBoundingBox(), range);
    }

    private double floorDistance(AxisAlignedBB box, double range) {
        double offset = -range;
        for (AxisAlignedBB block : world.getCollisionBoxes(null, box.expand(0, offset, 0))) {
            offset = block.calculateYOffset(box, offset);
        }
        return -offset;
    }

    private boolean startDescent() {
        EnumFacing face = getClimbFacing();
        if (!canClimbDown() || !face.getAxis().isHorizontal() || !hasDescentSupport(face)
                || isRiding() || getLeashed() || isInWater() || isInLava() || hurtTime > 0
                || floorDistance(0.05) < 0.05) return false;

        getNavigator().clearPath();
        setStartingToClimb(false);
        setHeadCollided(false);
        setHeadBlockCooldown(0);
        returningUpWall = false;
        setDescentTick(1);
        motionX = motionY = motionZ = 0;
        return true;
    }

    // While walking out over the lip, keep the normal walking pose. Once the
    // hitbox clears the top, play the floor transition in reverse to face down.
    private BlockPos descentEdge;
    private boolean returningUpWall;
    private EnumFacing edgeDirection;
    private static final int ENTRY_END = DESCENT_END + WALL_LANDING_TICKS;

    private int idleEdgeTicks;

    private BlockPos ascentWall;

    // The target is the floor at the foot of a wall. A one-block step is ordinary walking.
    public boolean usableAscentTarget(BlockPos floor, EnumFacing toward) {
        BlockPos wall = floor.up().offset(toward);
        EnumFacing face = toward.getOpposite();
        if (!world.isBlockLoaded(wall) || !isBlockClimbable(world, wall, face)
                || !isBlockClimbable(world, wall.up(), face)) return false;
        AxisAlignedBB box = getEntityBoundingBox();
        AxisAlignedBB feet = box.offset(floor.getX() + 0.5 - posX, wall.getY() - box.minY,
                floor.getZ() + 0.5 - posZ);
        AxisAlignedBB contact = outsideEdge(wall, face).offset(0, feet.minY - box.minY, 0);
        return supported(feet.union(contact)) && clearLedgePath(feet.union(contact).expand(0, 1, 0));
    }

    public void beginTargetedAscent(BlockPos floor, EnumFacing toward) {
        if (!canTargetWall() || !usableAscentTarget(floor, toward)) return;
        getNavigator().clearPath();
        idleEdgeTicks = 0;
        ascentWall = floor.up().offset(toward);
        edgeDirection = toward.getOpposite();
        motionX = motionY = motionZ = 0;
    }

    private boolean approachWall() {
        AxisAlignedBB box = getEntityBoundingBox();
        AxisAlignedBB contact = outsideEdge(ascentWall, edgeDirection);
        BlockPos floor = ascentWall.offset(edgeDirection).down();
        if (!isEntityAlive() || hurtTime > 0 || isRiding() || getLeashed() || !canClimbDown()
                || getClimbingCooldown() > 0 || getAttackTarget() != null || getLaying() || inPFLove > 0
                || Math.abs(motionX) + Math.abs(motionY) + Math.abs(motionZ) > 0.001
                || !getPosition().down().equals(floor) || !usableAscentTarget(floor, edgeDirection.getOpposite())
                || !clearLedgePath(box.union(contact)) || !supported(box.union(contact))) {
            ascentWall = null;
            return false;
        }
        rotationYaw = rotationYawHead = renderYawOffset = edgeDirection.getOpposite().getHorizontalAngle();
        if (stepToWall(box, contact)) return true;
        ascentWall = null;
        setIsClimbing(true);
        setClimbFacing(edgeDirection);
        setStartingToClimb(false);
        setHeadCollided(false);
        setHeadBlockCooldown(0);
        return true;
    }

    public boolean isWallTransitionActive() {
        return ascentWall != null || descentEdge != null || getDescentTick() != 0;
    }

    public boolean canTargetWall() {
        return canClimbDown() && onGround && !getIsClimbing() && !isMovementBlocked()
                && getClimbingCooldown() <= 0 && getAttackTarget() == null && !getLaying()
                && inPFLove <= 0 && !isRiding() && !getLeashed() && hurtTime == 0
                && !isJumping && !isInWater() && !isInLava() && getAnimation() == NO_ANIMATION;
    }

    // A wander destination is the top block and a specific face, never the ground below it.
    public boolean usableDescentEdge(BlockPos edge, EnumFacing side) {
        if (!world.isBlockLoaded(edge.offset(side)) || !isBlockClimbable(world, edge, side)
                || !isBlockClimbable(world, edge.down(), side)) return false;
        AxisAlignedBB top = getEntityBoundingBox().offset(edge.getX() + 0.5 - posX,
                edge.getY() + 1 - getEntityBoundingBox().minY, edge.getZ() + 0.5 - posZ);
        AxisAlignedBB outside = outsideEdge(edge, side).offset(0, top.minY - getEntityBoundingBox().minY, 0);
        return supported(top) && clearLedgePath(top.union(outside))
                && !safeDrop(outside) && clearLedgePath(outside.expand(0, -1, 0));
    }

    public void beginTargetedDescent(BlockPos edge, EnumFacing side) {
        if (!canTargetWall() || !usableDescentEdge(edge, side)
                || !clearLedgePath(getEntityBoundingBox().union(outsideEdge(edge, side)))) return;
        getNavigator().clearPath();
        idleEdgeTicks = 0;
        descentEdge = edge;
        edgeDirection = side;
        motionX = motionY = motionZ = 0;
    }

    // A high perch can leave the wander AI without a destination in its search range.
    // Look for a wall locally, without requiring a path to the bottom.
    private void tryIdleDescent(BlockPos origin) {
        if (++idleEdgeTicks < 60 || rand.nextInt(60) != 0) return;
        idleEdgeTicks = 0;
        AxisAlignedBB box = getEntityBoundingBox();
        int first = rand.nextInt(4);
        for (int i = 0; i < 4; i++) {
            EnumFacing side = EnumFacing.byHorizontalIndex((first + i) & 3);
            for (int distance = 0; distance <= 2; distance++) {
                BlockPos edge = origin.offset(side, distance);
                if (!world.isBlockLoaded(edge.offset(side)) || !isBlockClimbable(world, edge, side)) break;
                AxisAlignedBB approach = box.offset(edge.getX() + 0.5 - posX, 0, edge.getZ() + 0.5 - posZ);
                if (!supported(box.union(approach))) break;
                AxisAlignedBB outside = outsideEdge(edge, side);
                if (!clearLedgePath(box.union(outside))) break;
                if (safeDrop(outside)) continue;
                // A single overhanging block would force an immediate turn back.
                if (!isBlockClimbable(world, edge.down(), side)
                        || !clearLedgePath(outside.expand(0, -1, 0))) break;
                descentEdge = edge;
                edgeDirection = side;
                motionX = motionY = motionZ = 0;
                return;
            }
        }
    }

    // Flying climbers store the direction towards their support. Walkers store
    // the outward face instead. Exclude walking and ceiling attachments.
    public interface WallFlier {
        BlockPos getAttachmentPos();
        EnumFacing getAttachmentFacing();
        boolean checkFlyConditions();
        void setFlying();

        default boolean onVerticalWall() {
            return getAttachmentPos() != null && getAttachmentFacing().getAxis().isHorizontal();
        }
    }

    private int departingId;
    private int departureTicks;

    private boolean waitingFor(Entity other) {
        return departureTicks > 0 && other.getEntityId() == departingId;
    }

    static boolean skipWallPush(EntityPrehistoricFloraLandClimbingBase walker, Entity other) {
        if (!walker.getIsClimbing()) return false;
        if (walker.waitingFor(other)) return true;
        if (other instanceof WallFlier) return ((WallFlier) other).onVerticalWall();
        return other instanceof EntityPrehistoricFloraLandClimbingBase
                && ((EntityPrehistoricFloraLandClimbingBase) other).getIsClimbing();
    }

    @Override
    public void applyEntityCollision(Entity other) {
        if (!skipWallPush(this, other)) super.applyEntityCollision(other);
    }

    protected boolean leaveWallByGliding() {
        return false;
    }

    private void meetFlier(EntityPrehistoricFloraLandBase other, WallFlier flier) {
        EnumFacing out = getClimbFacing();
        AxisAlignedBB exit = other.getEntityBoundingBox().expand(
                out.getXOffset() * width, 0, out.getZOffset() * width);
        if (!clearLedgePath(exit) || other.isRiding() || other.getLeashed()) {
            turnBackUp();
            return;
        }
        if (flier != null) {
            if (!flier.checkFlyConditions()) {
                turnBackUp();
                return;
            }
            flier.setFlying();
        } else if (!((EntityPrehistoricFloraLandClimbingBase) other).leaveWallByGliding()) {
            turnBackUp();
            return;
        }
        // Start away from the wall, rather than continuing upwards into the walker.
        other.motionX = 0.15 * out.getXOffset();
        other.motionZ = 0.15 * out.getZOffset();
        other.motionY = 0;
        departingId = other.getEntityId();
        departureTicks = 20;
        setIsMoving(false);
    }

    private void turnBackUp() {
        returningUpWall = true;
        setDescentTick(-WALL_TURN_TICKS);
    }

    private boolean yieldOnWall(boolean descending, double step) {
        AxisAlignedBB box = getEntityBoundingBox();
        // Only look along this wall, with room for the next step and a small gap.
        AxisAlignedBB ahead = box.expand(0, (descending ? -1 : 1) * (step + 0.1), 0);
        for (EntityPrehistoricFloraLandBase nearby :
                world.getEntitiesWithinAABB(EntityPrehistoricFloraLandBase.class, ahead)) {
            if (nearby == this || !nearby.isEntityAlive()) continue;
            if (descending && waitingFor(nearby)) {
                if (--departureTicks == 0) turnBackUp();
                else setIsMoving(false);
                return true;
            }
            if (nearby instanceof WallFlier) {
                WallFlier flier = (WallFlier) nearby;
                if (descending && flier.onVerticalWall() && flier.getAttachmentFacing() == getClimbFacing().getOpposite()
                        && nearby.getEntityBoundingBox().minY <= box.minY) {
                    meetFlier(nearby, flier);
                    return true;
                }
                continue;
            }
            if (!(nearby instanceof EntityPrehistoricFloraLandClimbingBase)) continue;
            EntityPrehistoricFloraLandClimbingBase other = (EntityPrehistoricFloraLandClimbingBase) nearby;
            if (!other.getIsClimbing() || other.getClimbFacing() != getClimbFacing()) continue;
            if (!other.canClimbDown()) {
                if (descending && other.getEntityBoundingBox().minY <= box.minY) {
                    meetFlier(other, null);
                    return true;
                }
                continue;
            }
            // Break exact ties consistently so two overlapping followers can separate.
            int order = Double.compare(other.getEntityBoundingBox().minY, box.minY);
            if (order == 0) order = Integer.compare(other.getEntityId(), getEntityId());
            if (descending ? order > 0 : order < 0) continue;

            if (!descending && other.getDescentTick() > 0 && !returningUpWall) {
                if (startDescent()) return true;
                // At the foot of the wall there may be no room even to turn.
                if (floorDistance(0.05) < 0.05) releaseWall();
            } else if (descending && other.returningUpWall && other.getDescentTick() <= 0) {
                // A climber retreating from an unsafe gap cannot yield downwards.
                turnBackUp();
                return true;
            }
            motionX = motionY = motionZ = 0;
            fallDistance = 0;
            setIsMoving(false);
            return true;
        }
        departureTicks = 0;
        return false;
    }

    protected boolean travelWallTransition(float forward) {
        if (world.isRemote) return false;
        if (ascentWall != null) return approachWall();
        if (getDescentTick() != 0) {
            travelDownWall();
            return true;
        }
        if (getIsClimbing() && canClimbDown() && !crossingLedge() && hurtTime == 0
                && getClimbFacing().getAxis().isHorizontal() && hasDescentSupport(getClimbFacing())
                && yieldOnWall(false, Math.max(0, motionY))) return true;
        if (descentEdge == null && !crossingLedge() && !getIsClimbing() && onGround && canClimbDown()
                && hurtTime == 0 && !isRiding() && !getLeashed() && !isInWater() && !isInLava()
                && !isJumping && motionY <= 0 && getAnimation() == NO_ANIMATION) {
            BlockPos edge = new BlockPos(posX, getEntityBoundingBox().minY - 0.001, posZ);
            Path path = getNavigator().getPath();
            if (forward != 0 || (path != null && !path.isFinished())) idleEdgeTicks = 0;
            EnumFacing direction = null;
            if (path != null && !path.isFinished()) {
                PathPoint next = path.getPathPointFromIndex(path.getCurrentPathIndex());
                int dx = next.x - edge.getX(), dz = next.z - edge.getZ();
                if (Math.abs(dx) + Math.abs(dz) == 1 && edge.getY() + 1 - next.y > getMaxFallHeight()) {
                    direction = EnumFacing.getFacingFromVector(dx, 0, dz);
                }
            } else if (forward > 0 && getMoveHelper().isUpdating()) {
                direction = getHorizontalFacing();
            } else if (forward == 0 && getAttackTarget() == null && !isMovementBlocked()
                    && !getLaying() && inPFLove <= 0 && getAISpeedLand() > 0
                    && getClimbingCooldown() <= 0 && Math.abs(motionX) + Math.abs(motionZ) < 0.001) {
                tryIdleDescent(edge);
            }
            if (direction != null && isBlockClimbable(world, edge, direction)) {
                AxisAlignedBB outside = outsideEdge(edge, direction);
                if (!safeDrop(outside) && clearLedgePath(getEntityBoundingBox().union(outside))) {
                    descentEdge = edge;
                    edgeDirection = direction;
                    getNavigator().clearPath();
                    motionX = motionY = motionZ = 0;
                }
            }
        } else {
            idleEdgeTicks = 0;
        }
        if (descentEdge == null) return false;

        AxisAlignedBB box = getEntityBoundingBox();
        AxisAlignedBB outside = outsideEdge(descentEdge, edgeDirection);
        if (!isEntityAlive() || hurtTime > 0 || isRiding() || getLeashed() || !canClimbDown()
                || Math.abs(motionX) + Math.abs(motionY) + Math.abs(motionZ) > 0.001
                || !isBlockClimbable(world, descentEdge, edgeDirection)
                || !clearLedgePath(box.union(outside)) || safeDrop(outside)) {
            descentEdge = null;
            return false;
        }
        rotationYaw = rotationYawHead = renderYawOffset = edgeDirection.getHorizontalAngle();
        if (stepToWall(box, outside)) return true;
        setIsClimbing(true);
        setClimbFacing(edgeDirection);
        setHeadCollided(false);
        setHeadBlockCooldown(0);
        setStartingToClimb(false);
        setDescentTick(ENTRY_END);
        descentEdge = null;
        travelDownWall();
        return true;
    }

    private boolean stepToWall(AxisAlignedBB box, AxisAlignedBB destination) {
        double dx = destination.minX - box.minX, dz = destination.minZ - box.minZ;
        double distance = Math.hypot(dx, dz);
        if (distance > LEDGE_EPSILON) {
            double step = Math.min(distance, MathHelper.clamp(getAISpeedLand() * 0.3, 0.03, 0.1));
            move(MoverType.SELF, dx * step / distance, 0, dz * step / distance);
            setIsMoving(true);
            return true;
        }
        return false;
    }

    private AxisAlignedBB outsideEdge(BlockPos edge, EnumFacing direction) {
        // Keep rounding at the lip from counting the wall itself as the floor.
        double offset = 0.5 + width * 0.5 + 2 * LEDGE_EPSILON;
        return getEntityBoundingBox().offset(edge.getX() + 0.5 + direction.getXOffset() * offset - posX,
                0, edge.getZ() + 0.5 + direction.getZOffset() * offset - posZ);
    }

    private boolean safeDrop(AxisAlignedBB box) {
        double limit = getMaxFallHeight();
        return floorDistance(box, limit + 0.001) <= limit + LEDGE_EPSILON;
    }

    protected void travelDownWall() {
        EnumFacing face = getClimbFacing();
        if (!getIsClimbing() || !face.getAxis().isHorizontal() || !hasDescentSupport(face)
                || !isEntityAlive() || isRiding() || getLeashed() || isInWater() || isInLava()
                || hurtTime > 0 || Math.abs(motionX) > 0.001 || Math.abs(motionZ) > 0.001
                || Math.abs(motionY) > 0.001) {
            releaseWall();
            return;
        }
        // Keep the physical facing into the wall. Only the renderer turns in its plane.
        rotationYaw = rotationYawHead = renderYawOffset = face.getOpposite().getHorizontalAngle();
        motionX = motionY = motionZ = 0;
        fallDistance = 0;
        setIsFast(false);
        setIsMoving(true);
        int tick = getDescentTick();
        if (tick < 0) {
            // A gap too deep to drop across. Unwind the turn, then resume ascent.
            setDescentTick(tick + 1);
            return;
        }
        if (tick > DESCENT_END) {
            setDescentTick(tick == DESCENT_END + 1 ? WALL_TURN_TICKS : tick - 1);
            return;
        }
        if (tick < WALL_TURN_TICKS) {
            setDescentTick(tick + 1);
            return;
        }

        // Match the net upward speed after the usual gravity and drag.
        double speed = Math.max(0.01, (0.2 * getClimbSpeed() - 0.08) * 0.98);
        if (yieldOnWall(true, speed)) return;
        // Recheck the remaining distance in case the floor moves mid-landing.
        double approach = speed * (DESCENT_END - tick);
        double gap = floorDistance(approach + 0.001);
        if (gap > approach + LEDGE_EPSILON) {
            setDescentTick(WALL_TURN_TICKS);
            // Stop on the last solid face, before the feet pass into a gap.
            double lip = Math.floor(posY);
            if (posY - speed < lip && !isBlockClimbable(world,
                    new BlockPos(posX, lip - 1, posZ).offset(face.getOpposite()), face)) {
                if (posY > lip) move(MoverType.SELF, 0, lip - posY, 0);
                if (safeDrop(getEntityBoundingBox())) {
                    releaseWall();
                } else {
                    turnBackUp();
                }
                return;
            }
            move(MoverType.SELF, 0, -speed, 0);
        } else if (tick < DESCENT_END) {
            // Spend the last few ticks turning outwards, including on slabs and stairs.
            move(MoverType.SELF, 0, -gap / (DESCENT_END - tick), 0);
            setDescentTick(tick + 1);
        } else {
            move(MoverType.SELF, 0, -gap - 0.001, 0);
            rotationYaw = prevRotationYaw = rotationYawHead = prevRotationYawHead =
                    renderYawOffset = prevRenderYawOffset = face.getHorizontalAngle();
            releaseWall();
            setIsMoving(false);
        }
    }


    private static final DataParameter<Boolean> CLIMBING = EntityDataManager.createKey(EntityPrehistoricFloraLandClimbingBase.class, DataSerializers.BOOLEAN);
    private static final DataParameter<Boolean> HEADCOLLIDED = EntityDataManager.createKey(EntityPrehistoricFloraLandClimbingBase.class, DataSerializers.BOOLEAN);
    private static final DataParameter<Boolean> STARTINGTOCLIMB = EntityDataManager.createKey(EntityPrehistoricFloraLandClimbingBase.class, DataSerializers.BOOLEAN);
    private static final DataParameter<EnumFacing> CLIMBINGFACING = EntityDataManager.createKey(EntityPrehistoricFloraLandClimbingBase.class, DataSerializers.FACING);
    private static final DataParameter<Integer> CLIMBINGCOOLDOWN = EntityDataManager.createKey(EntityPrehistoricFloraLandClimbingBase.class, DataSerializers.VARINT);
    private static final DataParameter<Integer> HEADBLOCKCOOLDOWN = EntityDataManager.createKey(EntityPrehistoricFloraLandClimbingBase.class, DataSerializers.VARINT);

    public EntityPrehistoricFloraLandClimbingBase(World world) {
        super(world);
        if (world != null) {
            this.selectNavigator();
        }
        if (FMLCommonHandler.instance().getSide().isClient()) {
            this.chainBuffer = new ChainBuffer();
        }
    }

    @Override
    public boolean isEntityInsideOpaqueBlock() {
        return hasSuffocatingCollision();
    }

    private boolean moveOutOfWallIfClear(EnumFacing preferredDirection) {
        AxisAlignedBB currentBox = this.getEntityBoundingBox();
        java.util.List<AxisAlignedBB> collisions =
                this.world.getCollisionBoxes(this, currentBox);
        if (collisions.isEmpty()) {
            return false;
        }

        EnumFacing[] directions = new EnumFacing[]{
                preferredDirection, EnumFacing.UP, EnumFacing.DOWN,
                EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST
        };
        double bestDistance = Double.MAX_VALUE;
        double bestX = 0.0D;
        double bestY = 0.0D;
        double bestZ = 0.0D;

        for (int index = 0; index < directions.length; index++) {
            EnumFacing direction = directions[index];
            boolean alreadyChecked = false;
            for (int previous = 0; previous < index; previous++) {
                if (directions[previous] == direction) {
                    alreadyChecked = true;
                    break;
                }
            }
            if (alreadyChecked) {
                continue;
            }

            double distance = 0.0D;
            for (AxisAlignedBB collisionBox : collisions) {
                double needed;
                if (direction == EnumFacing.EAST) {
                    needed = collisionBox.maxX - currentBox.minX;
                } else if (direction == EnumFacing.WEST) {
                    needed = currentBox.maxX - collisionBox.minX;
                } else if (direction == EnumFacing.UP) {
                    needed = collisionBox.maxY - currentBox.minY;
                } else if (direction == EnumFacing.DOWN) {
                    needed = currentBox.maxY - collisionBox.minY;
                } else if (direction == EnumFacing.SOUTH) {
                    needed = collisionBox.maxZ - currentBox.minZ;
                } else {
                    needed = currentBox.maxZ - collisionBox.minZ;
                }
                distance = Math.max(distance, needed);
            }

            distance += 0.001D;
            double offsetX = direction.getXOffset() * distance;
            double offsetY = direction.getYOffset() * distance;
            double offsetZ = direction.getZOffset() * distance;
            AxisAlignedBB targetBox = currentBox.offset(offsetX, offsetY, offsetZ);

            if (distance < bestDistance
                    && this.world.getCollisionBoxes(this, targetBox).isEmpty()) {
                bestDistance = distance;
                bestX = offsetX;
                bestY = offsetY;
                bestZ = offsetZ;
            }
        }

        if (bestDistance == Double.MAX_VALUE) {
            return false;
        }

        this.setLocationAndAngles(
                this.posX + bestX, this.posY + bestY, this.posZ + bestZ,
                this.rotationYaw, this.rotationPitch);
        return true;
    }

    @Override
    public void knockBack(Entity entityIn, float strength, double xRatio, double zRatio)
    {
        if (this.getIsClimbing()) {
            //Is climbing, so do not apply knockback, it will instead just stop climbing:
            return;
        }
        super.knockBack(entityIn, strength, xRatio, zRatio);
    }

    @Override
    public IEntityLivingData onInitialSpawn(DifficultyInstance difficulty, @Nullable IEntityLivingData livingdata) {
        livingdata = super.onInitialSpawn(difficulty, livingdata);
        this.setIsClimbing(false);
        this.setHeadCollided(false);
        this.setStartingToClimb(false);
        this.setClimbFacing(EnumFacing.DOWN);
        this.setClimbingCooldown(0);
        this.setHeadBlockCooldown(0);
        return livingdata;
    }

    public float getClimbSpeed() {
        return 1.0F;
    }

    public boolean canClimb() {return true;}

    public boolean isBlockClimbable(World world, BlockPos pos, EnumFacing facing) {
        if (this.world.getBlockState(this.getPosition()).getBlock() == BlockGlassJar.block
            ||  this.world.getBlockState(this.getPosition()).getBlock() == BlockCageSmall.block) {
            return false;
        }
        IBlockState state = world.getBlockState(pos);
        if (state.getMaterial() == Material.WATER
            || state.getMaterial() == Material.LAVA
            || state.getMaterial() == Material.AIR
            || state.getMaterial() == Material.GLASS
            || state.getMaterial() == Material.ICE
            || state.getMaterial() == Material.PACKED_ICE
            || state.getMaterial() == Material.BARRIER) {
            return false;
        }
        if (
            state.getBlockFaceShape(world, pos, facing) == BlockFaceShape.SOLID
            || state.getBlock().isFullCube(state))
        {
            return true;
        }
        else if (state.getBlock() instanceof BlockSlab) {
            return state.getValue(BlockSlab.HALF) == BlockSlab.EnumBlockHalf.BOTTOM;
        }
        else if (state.getBlock() instanceof BlockStairs) {
            return state.getValue(BlockStairs.FACING) == facing.getOpposite();
        }
        return false;
    }

    public boolean canSwim() {
        return true;
    }

    @Override
    public float getEyeHeight() {
        return this.height/2.0F;
    }

    public float getSwimHeight() {
        return getEyeHeight();
    }

    public boolean homesToNest() {
        return false;
    }

    protected void entityInit()
    {
        super.entityInit();
        this.dataManager.register(CLIMBING, false);
        this.dataManager.register(DESCENT, 0);
        this.dataManager.register(STARTINGTOCLIMB, false);
        this.dataManager.register(HEADCOLLIDED, false);
        this.dataManager.register(CLIMBINGFACING, EnumFacing.DOWN);
        this.dataManager.register(CLIMBINGCOOLDOWN, 0);
        this.dataManager.register(HEADBLOCKCOOLDOWN, 0);
    }

    public boolean getIsClimbing()
    {
        return this.dataManager.get(CLIMBING);
    }

    public void setIsClimbing(boolean climbing)
    {
        if (!climbing || !canClimb()) {
            departureTicks = 0;
            returningUpWall = false;
            setDescentTick(0);
        }
        if(!canClimb()) {
            this.dataManager.set(CLIMBING, false);
        } else {
            this.dataManager.set(CLIMBING, climbing);
        }
    }

    public boolean getStartingToClimb()
    {
        return this.dataManager.get(STARTINGTOCLIMB);
    }

    public void setStartingToClimb(boolean startclimbing)
    {
        this.dataManager.set(STARTINGTOCLIMB, startclimbing);
    }

    public boolean getHeadCollided()
    {
        return this.dataManager.get(HEADCOLLIDED);
    }

    public void setHeadCollided(boolean collided)
    {
        this.dataManager.set(HEADCOLLIDED, collided);
    }

    public int getClimbingCooldown()
    {
        return this.dataManager.get(CLIMBINGCOOLDOWN);
    }

    public void setClimbingCooldown(int cooldown)
    {
        if (this.canClimb()) {
            this.dataManager.set(CLIMBINGCOOLDOWN, cooldown);
        } else {
            this.dataManager.set(CLIMBINGCOOLDOWN, 1);
        }
    }

    public int getHeadBlockCooldown()
    {
        return this.dataManager.get(HEADBLOCKCOOLDOWN);
    }

    public void setHeadBlockCooldown(int cooldown)
    {
        this.dataManager.set(HEADBLOCKCOOLDOWN, cooldown);
    }

    public EnumFacing getClimbFacing() { return this.dataManager.get(CLIMBINGFACING); }

    public void setClimbFacing(EnumFacing climbFace)
    {
        this.dataManager.set(CLIMBINGFACING, climbFace);
    }

    public void writeEntityToNBT(NBTTagCompound compound)
    {
        super.writeEntityToNBT(compound);
        compound.setBoolean("climbing", this.getIsClimbing());
        compound.setInteger("descentTick", getDescentTick());
        compound.setBoolean("returningUpWall", returningUpWall);
        compound.setBoolean("startingtoclimb", this.getStartingToClimb());
        compound.setBoolean("headcollided", this.getHeadCollided());
        compound.setInteger("climbingcooldwn", this.getClimbingCooldown());
        compound.setInteger("headblockcooldwn", this.getHeadBlockCooldown());
        compound.setByte("climbface", (byte) this.dataManager.get(CLIMBINGFACING).getIndex());
    }

    public void readEntityFromNBT(NBTTagCompound compound) {
        super.readEntityFromNBT(compound);
        this.setIsClimbing(compound.getBoolean("climbing"));
        this.setStartingToClimb(compound.getBoolean("startingtoclimb"));
        this.setHeadCollided(compound.getBoolean("headcollided"));
        this.setClimbingCooldown(compound.getInteger("climbingcooldwn"));
        this.setHeadBlockCooldown(compound.getInteger("headblockcooldwn"));
        this.dataManager.set(CLIMBINGFACING, EnumFacing.byIndex(compound.getByte("climbface")));
        if (getIsClimbing() && canClimbDown()) {
            returningUpWall = compound.getBoolean("returningUpWall");
            setDescentTick(MathHelper.clamp(compound.getInteger("descentTick"), -WALL_TURN_TICKS, ENTRY_END));
        }
    }

    @Override
    protected void updateFallState(double y, boolean onGroundIn, IBlockState state, BlockPos pos)
    { //Rewmove the dust particles when it falls
        if (!this.isInWater())
        {
            this.handleWaterMovement();
        }

        if (!this.world.isRemote && this.fallDistance > 3.0F && onGroundIn)
        {
            float f = (float)MathHelper.ceil(this.fallDistance - 3.0F);
        }

        if (onGroundIn)
        {
            if (this.fallDistance > 0.0F)
            {
                state.getBlock().onFallenUpon(this.world, pos, this, this.fallDistance);
            }

            this.fallDistance = 0.0F;
        }
        else if (y < 0.0D)
        {
            this.fallDistance = (float)((double)this.fallDistance - y);
        }
    }

    @Override
    public void fall(float distance, float damageMultiplier) {
    }

    @Override
    public boolean attackEntityFrom(DamageSource ds, float i) {
        //Dont understand why these sometimes get inside blocks, but this just fixes it anyway....
        if (ds == DamageSource.IN_WALL) {
            // Position correction is authoritative on the server. Running it
            // on both sides makes the mob appear to shake before syncing.
            if (this.world.isRemote) {
                return false;
            }

            // During a non-climbing jump, let normal movement collision
            // resolve the overlap through landing. Climbing entities still
            // need the wall-overlap recovery while climbing.
            if (!this.getIsClimbing()
                    && (this.isJumping || !this.onGround || this.wallRecoveryGraceTicks > 0)) {
                return false;
            }

            // Clear any actual overlap by the smallest valid displacement.
            // This preserves normal contact for climbing and avoids a large
            // horizontal shove when the overlap is at a block's top edge.
            EnumFacing preferredDirection = this.getIsClimbing()
                    ? this.getClimbFacing()
                    : this.getAdjustedHorizontalFacing().getOpposite();

            if (this.moveOutOfWallIfClear(preferredDirection)) {
                return false;
            }
        }

        if (ds == DamageSource.FALL) { //Immune to fall damage
            return false;
        }

        this.setIsClimbing(false);
        this.setStartingToClimb(false);
        this.setClimbFacing(EnumFacing.DOWN);
        this.setClimbingCooldown(0);
        //this.setHeadBlockCooldown(0);
        //this.setHeadCollided(false);
        //System.err.println("DamageSource: " + ds.getDamageType());
        ascentWall = null;
        descentEdge = null;
        ledge = null;
        return super.attackEntityFrom(ds, i);
    }

    public abstract float getAISpeedLand();

    // Server-only transition. Never disable entity gravity persistently: only
    // replace travel while the last wall block and the landing are still valid.
    private static final class Ledge {
        final BlockPos wall;
        final EnumFacing inward;
        AxisAlignedBB landing;
        final double crossingY;
        int waitTicks;

        Ledge(BlockPos wall, EnumFacing inward, AxisAlignedBB landing, double feet) {
            this.wall = wall;
            this.inward = inward;
            this.landing = landing;
            this.crossingY = Math.max(feet, landing.minY);
        }
    }

    private Ledge ledge;
    private static final double LEDGE_EPSILON = 1.0E-6;

    protected boolean crossingLedge() {
        return ledge != null;
    }

    @Override
    public boolean isMovementBlocked() {
        return isWallTransitionActive() || crossingLedge() || super.isMovementBlocked();
    }

    // Cover the footprint with strips of adjacent collision faces. Checking
    // just the centre or corners misses gaps between blocks and stair treads.
    private static boolean supported(AxisAlignedBB feet, java.util.List<AxisAlignedBB> surfaces) {
        double x = feet.minX;
        while (x < feet.maxX - LEDGE_EPSILON) {
            double nextX = feet.maxX;
            double z = feet.minZ;
            while (z < feet.maxZ - LEDGE_EPSILON) {
                double nextZ = z;
                for (AxisAlignedBB face : surfaces) {
                    if (Math.abs(face.maxY - feet.minY) > LEDGE_EPSILON
                            || face.minX > x + LEDGE_EPSILON || face.maxX <= x + LEDGE_EPSILON
                            || face.minZ > z + LEDGE_EPSILON || face.maxZ <= nextZ) continue;
                    nextX = Math.min(nextX, face.maxX);
                    nextZ = face.maxZ;
                }
                if (nextZ == z) return false;
                z = nextZ;
            }
            x = nextX;
        }
        return true;
    }

    private boolean supported(AxisAlignedBB box) {
        AxisAlignedBB feet = new AxisAlignedBB(box.minX, box.minY - 0.001, box.minZ,
                box.maxX, box.minY, box.maxZ);
        return supported(box, world.getCollisionBoxes(null, feet));
    }

    private boolean clearLedgePath(AxisAlignedBB path) {
        return world.getWorldBorder().contains(path) && !world.collidesWithAnyBlock(path)
                && !world.containsAnyLiquid(path) && !world.isFlammableWithin(path);
    }

    private AxisAlignedBB crossingPath(AxisAlignedBB box, Ledge step) {
        AxisAlignedBB raised = box.offset(0, step.crossingY - box.minY, 0);
        return raised.union(step.landing.offset(0, step.crossingY - step.landing.minY, 0));
    }

    private void findLedge() {
        EnumFacing face = getClimbFacing();
        if (!face.getAxis().isHorizontal() || getHeadCollided() || isRiding() || getLeashed()
                || hurtTime > 0 || isInWater() || isInLava()) return;
        EnumFacing inward = face.getOpposite();
        AxisAlignedBB box = getEntityBoundingBox();
        BlockPos wall = new BlockPos(this).offset(inward);
        if (!isBlockClimbable(world, wall, face)) wall = wall.down();
        // Slabs and the lower half of stairs can be reached half a block sooner.
        if (wall.getY() + 0.5 - box.minY > 0.125) return;
        if (!isBlockClimbable(world, wall, face) || isBlockClimbable(world, wall.up(), face)) return;

        // Try the centre of the top and each actual tread. A wider animal
        // needs to travel at least its whole width past the edge.
        int dx = inward.getXOffset(), dz = inward.getZOffset();
        for (AxisAlignedBB top : world.getCollisionBoxes(null, new AxisAlignedBB(wall))) {
            double rise = top.maxY - box.minY;
            if (rise > 0.125 || rise < -0.25) continue;
            double span = dx != 0 ? box.maxX - box.minX : box.maxZ - box.minZ;
            double centre = (top.getCenter().x - posX) * dx + (top.getCenter().z - posZ) * dz;
            double tread = dx != 0 ? top.maxX - top.minX : top.maxZ - top.minZ;
            // The lower box of stairs extends beneath the upper tread.
            // Aim for the middle of the exposed half when approaching it.
            if (world.getBlockState(wall).getBlock() instanceof BlockStairs && top.maxY == wall.getY() + 0.5) {
                centre -= 0.25;
            }
            double distance = Math.max(span, centre + Math.max(0, span - tread) / 2);
            AxisAlignedBB target = box.offset(dx * distance, rise, dz * distance);
            if (!supported(target)) continue;
            Ledge step = new Ledge(wall, inward, target, box.minY);
            if (!clearLedgePath(box.expand(0, Math.max(0, rise), 0))
                    || !clearLedgePath(crossingPath(box, step)) || !clearLedgePath(target)) continue;
            ledge = step;
            getNavigator().clearPath();
            setStartingToClimb(false);
            motionX = motionY = motionZ = 0;
            return;
        }
    }

    private void releaseWall() {
        ledge = null;
        setIsClimbing(false);
        setStartingToClimb(false);
        setClimbFacing(EnumFacing.DOWN);
        setHeadCollided(false);
        setHeadBlockCooldown(0);
        setClimbingCooldown(getClimbCooldown());
    }

    protected void travelOverLedge() {
        Ledge step = ledge;
        AxisAlignedBB box = getEntityBoundingBox();
        // A juvenile can grow during the crossing. Retest the enlarged footprint
        // around the same landing centre rather than using the old dimensions.
        Vec3d goal = step.landing.getCenter();
        double dx = goal.x - posX, dz = goal.z - posZ;
        double remaining = Math.hypot(dx, dz);
        double rise = step.crossingY - box.minY;
        if (!isEntityAlive() || isRiding() || getLeashed() || hurtTime > 0 || getLaying() || inPFLove > 0
                || Math.abs(motionX) > 0.001 || Math.abs(motionZ) > 0.001 || Math.abs(motionY) > 0.001
                || remaining > 1 + box.maxX - box.minX || Math.abs(rise) > 0.25) {
            releaseWall();
            return;
        }
        step.landing = box.offset(dx, step.landing.minY - box.minY, dz);
        AxisAlignedBB crossing = crossingPath(box, step);
        if (!isBlockClimbable(world, step.wall, step.inward.getOpposite())
                || !supported(step.landing) || !clearLedgePath(crossing)
                || !clearLedgePath(box.expand(0, rise, 0)) || !clearLedgePath(step.landing)) {
            releaseWall();
            return;
        }
        motionX = motionY = motionZ = 0;
        setIsFast(false);
        rotationYaw = rotationYawHead = renderYawOffset = step.inward.getHorizontalAngle();
        for (Entity other : world.getEntitiesWithinAABBExcludingEntity(this, crossing.union(box).union(step.landing))) {
            if (other.canBeCollidedWith()) {
                setIsMoving(false);
                if (++step.waitTicks >= 200) releaseWall();
                return;
            }
        }

        step.waitTicks = 0;
        if (rise > LEDGE_EPSILON) {
            move(MoverType.SELF, 0, Math.min(rise, 0.05), 0);
        } else if (remaining > LEDGE_EPSILON) {
            setIsClimbing(false);
            setClimbFacing(EnumFacing.DOWN);
            double speed = MathHelper.clamp(getAISpeedLand() * 0.3, 0.03, 0.1);
            double fraction = Math.min(1, speed / remaining);
            move(MoverType.SELF, dx * fraction, 0, dz * fraction);
        } else {
            // A small downward movement lets Minecraft resolve onGround.
            move(MoverType.SELF, 0, step.landing.minY - box.minY - 0.001, 0);
            releaseWall();
            setIsMoving(false);
            return;
        }
        setIsMoving(true);
        fallDistance = 0;
    }


    @Override
    public boolean isOnLadder() {
        return false;
    }

    public boolean isDirectPathBetweenPoints(Vec3d vec1, Vec3d vec2) {
        RayTraceResult movingobjectposition = this.world.rayTraceBlocks(vec1, new Vec3d(vec2.x, vec2.y, vec2.z), false, true, false);
        return movingobjectposition == null || movingobjectposition.typeOfHit != RayTraceResult.Type.BLOCK;
    }

    public int getClimbCooldown() {
        return 200 + rand.nextInt(400);
    }
    
    @Override
    public void onLivingUpdate() {
        if (world.isRemote) updateWallPose();

        if (!this.onGround) {
            this.wallRecoveryGraceTicks = 3;
        } else if (this.wallRecoveryGraceTicks > 0) {
            --this.wallRecoveryGraceTicks;
        }

        if (!world.isRemote) {

            if (this.inPFLove > 0 || this.getLaying())
            {
                setIsClimbing(false);
                this.setStartingToClimb(false);
                setClimbFacing(EnumFacing.DOWN);
                this.getNavigator().clearPath();
                this.setClimbingCooldown(this.getClimbCooldown());
                this.setHeadCollided(false);
            }


            if (this.getClimbingCooldown() > 0) {
                this.setClimbingCooldown(this.getClimbingCooldown() - 1);
            }
            if (this.getHeadBlockCooldown() > 0) {
                this.setHeadBlockCooldown(this.getHeadBlockCooldown() - rand.nextInt(20));
            }

            if (isWallTransitionActive()) {
                super.onLivingUpdate();
                return;
            }

            //Centre on a block:
            if (this.getIsClimbing() && !crossingLedge()) {
                if (this.getClimbFacing() == EnumFacing.NORTH) {
                    double offsetZ = (double)this.getPosition().getZ() + 1 - (this.width / 2F);
                    this.setPositionAndRotation(this.getPosition().getX() + 0.5, this.posY, offsetZ, this.rotationYaw, this.rotationPitch);
                }
                if (this.getClimbFacing() == EnumFacing.SOUTH) {
                    double offsetZ = (double)this.getPosition().getZ() + (this.width / 2F);
                    this.setPositionAndRotation(this.getPosition().getX() + 0.5, this.posY, offsetZ, this.rotationYaw, this.rotationPitch);
                }
                if (this.getClimbFacing() == EnumFacing.WEST) {
                    double offsetX = (double)this.getPosition().getX() + 1 - (this.width / 2F);
                    this.setPositionAndRotation(offsetX, this.posY, this.getPosition().getZ() + 0.5, this.rotationYaw, this.rotationPitch);
                }
                if (this.getClimbFacing() == EnumFacing.EAST) {
                    double offsetX = (double)this.getPosition().getX() +  (this.width / 2F);
                    this.setPositionAndRotation(offsetX, this.posY, this.getPosition().getZ() + 0.5, this.rotationYaw, this.rotationPitch);
                }
            }

            if (getIsClimbing() && !crossingLedge()) {
                findLedge();
                EnumFacing face = getClimbFacing();
                if (!crossingLedge() && canClimbDown() && face.getAxis().isHorizontal()) {
                    boolean noLanding = !isBlockClimbable(world, new BlockPos(this).offset(face.getOpposite()), face);
                    boolean waited = getHeadCollided() && getHeadBlockCooldown() <= 0;
                    boolean turnBack = !returningUpWall && !getHeadCollided() && rand.nextInt(4800) == 0
                            && floorDistance(1.0) >= 1.0;
                    if ((noLanding || waited || turnBack) && startDescent()) {
                        super.onLivingUpdate();
                        return;
                    }
                }
            }
            if (crossingLedge()) {
                super.onLivingUpdate();
                return;
            }

            IBlockState state = this.world.getBlockState(new BlockPos(this.posX, Math.floor(this.posY), this.posZ));
            if ((!(this.getClimbingCooldown() > 0)) && (!(this.getHeadBlockCooldown() > 0))
                && state.getMaterial() != Material.WATER
                && state.getMaterial() != Material.LAVA
                && state.getMaterial() != MaterialResin.RESIN
                && state.getMaterial() != MaterialLatex.LATEX
                && (!(state.getBlock() instanceof BlockFluidBase))
                && (!(state.getBlock() instanceof BlockLiquid))
                && (world.getBlockState(new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up()).getBlock().isPassable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up()))
            )
            {
                //Randomise the order of priority in checking, to deal with climbing at corners:
                int ii = rand.nextInt(4);
                switch (ii) {
                    case 0:
                    default: {
                        if (this.motionZ <=0 && !this.collidedHorizontally && this.isBlockClimbable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).north(), EnumFacing.SOUTH)) {
                            this.motionZ = -this.getAISpeedLand() * 0.1;
                            this.faceBlock(this.getPosition().north(), 10f, 10F);
                            this.setStartingToClimb(true);
                        }
                        else {
                            this.setStartingToClimb(false);
                        }
                        if (this.collidedHorizontally && this.isColllidedDirection(EnumFacing.NORTH) && this.isBlockClimbable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).north(), EnumFacing.SOUTH) && !this.getIsClimbing()) {
                            this.setIsClimbing(true);
                            this.setClimbFacing(EnumFacing.SOUTH);
                            this.faceBlock(this.getPosition().north(), 10f, 10F);
                            this.setStartingToClimb(false);
                        }
                        break;
                    }

                    case 1: {
                        if (this.motionZ >=0 && !this.collidedHorizontally && this.isBlockClimbable(world,new BlockPos(this.posX, Math.floor(this.posY), this.posZ).south(), EnumFacing.NORTH)) {
                            this.motionZ = this.getAISpeedLand() * 0.1;
                            this.faceBlock(this.getPosition().south(), 10f, 10F);
                            this.setStartingToClimb(true);
                        }
                        else {
                            this.setStartingToClimb(false);
                        }
                        if (this.collidedHorizontally && this.isColllidedDirection(EnumFacing.SOUTH)  && this.isBlockClimbable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).south(), EnumFacing.NORTH) && !this.getIsClimbing()) {
                            this.setIsClimbing(true);
                            this.setClimbFacing(EnumFacing.NORTH);
                            this.faceBlock(this.getPosition().south(), 10f, 10F);
                            this.setStartingToClimb(false);
                        }
                        break;
                    }

                    case 2: {
                        if (this.motionX >=0 && !this.collidedHorizontally && this.isBlockClimbable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).east(), EnumFacing.WEST)) {
                            this.motionX = this.getAISpeedLand() * 0.1;
                            this.faceBlock(this.getPosition().east(), 10f, 10F);
                            this.setStartingToClimb(true);
                        }
                        else {
                            this.setStartingToClimb(false);
                        }
                        if (this.collidedHorizontally && this.isColllidedDirection(EnumFacing.EAST)  && this.isBlockClimbable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).east(), EnumFacing.WEST) && !this.getIsClimbing()) {
                            this.setIsClimbing(true);
                            this.setClimbFacing(EnumFacing.WEST);
                            this.faceBlock(this.getPosition().east(), 10f, 10F);
                            this.setStartingToClimb(false);
                        }
                        break;
                    }

                    case 3: {
                        if (this.motionX <=0 && !this.collidedHorizontally && this.isBlockClimbable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).west(), EnumFacing.EAST)) {
                            this.motionX = -this.getAISpeedLand() * 0.1;
                            this.faceBlock(this.getPosition().west(), 10f, 10F);
                            this.setStartingToClimb(true);
                        }
                        else {
                            this.setStartingToClimb(false);
                        }
                        if (this.collidedHorizontally && this.isColllidedDirection(EnumFacing.WEST)  && this.isBlockClimbable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).west(), EnumFacing.EAST) && !this.getIsClimbing()) {
                            this.setIsClimbing(true);
                            this.setClimbFacing(EnumFacing.EAST);
                            this.faceBlock(this.getPosition().west(), 10f, 10F);
                            this.setStartingToClimb(false);
                        }
                        break;
                    }

                }

            }
            else {
                this.setStartingToClimb(false);
            }

            //Reset to not climbing if needed:
            if (this.getIsClimbing()) {
                this.setStartingToClimb(false);
                EnumFacing facing = this.getClimbFacing();

                if ((!world.isAirBlock(new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up()))
                    && !world.getBlockState(new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up()).getBlock().isPassable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up())
                    && !this.getHeadCollided()) {
                    //System.err.println("Is collided at head");
                    this.setHeadBlockCooldown(2000);
                    this.setHeadCollided(true);
                }
                else if ((!world.isAirBlock(new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up()))
                    && !world.getBlockState(new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up()).getBlock().isPassable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up())
                    && (!(this.getHeadBlockCooldown() > 0))) {
                    setIsClimbing(false);
                    this.setStartingToClimb(false);
                    setClimbFacing(EnumFacing.DOWN);
                    this.getNavigator().clearPath();
                    this.setClimbingCooldown(this.getClimbCooldown());
                    this.setHeadCollided(false);
                    //System.err.println("Uncollide at head 1");
                }
                if (!(state.getMaterial() != Material.WATER
                    && state.getMaterial() != Material.LAVA
                    && state.getMaterial() != MaterialResin.RESIN
                    && state.getMaterial() != MaterialLatex.LATEX
                    && (!(state.getBlock() instanceof BlockFluidBase))
                    && (!(state.getBlock() instanceof BlockLiquid)))) {
                    setIsClimbing(false);
                    this.setStartingToClimb(false);
                    setClimbFacing(EnumFacing.DOWN);
                    this.getNavigator().clearPath();
                    this.setClimbingCooldown(this.getClimbCooldown());
                    this.setHeadCollided(false);
                    this.setHeadBlockCooldown(0);
                    //System.err.println("Uncollide at head 2");
                }
                if (facing == EnumFacing.DOWN || facing == EnumFacing.UP) {
                    setIsClimbing(false);
                    this.setStartingToClimb(false);
                    setClimbFacing(EnumFacing.DOWN);
                    this.getNavigator().clearPath();
                    this.setClimbingCooldown(this.getClimbCooldown());
                    this.setHeadCollided(false);
                    this.setHeadBlockCooldown(0);
                    //System.err.println("Uncollide at head 3");
                }
                if (!(this.isBlockClimbable(this.world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).offset(facing.getOpposite()), facing))) {
                    setIsClimbing(false);
                    this.setStartingToClimb(false);
                    setClimbFacing(EnumFacing.DOWN);
                    this.getNavigator().clearPath();
                    this.setClimbingCooldown(this.getClimbCooldown());
                    this.setHeadCollided(false);
                    this.setHeadBlockCooldown(0);
                    // No safe landing was found. Release without pushing into the obstacle.
                }
            }

            //System.err.println("Head cooldown: " + this.getHeadBlockCooldown());
            if (((world.isAirBlock(new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up()))
                    || world.getBlockState(new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up()).getBlock().isPassable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up()))
                    && this.getHeadCollided()) {
                this.setHeadBlockCooldown(0);
                this.setHeadCollided(false);
                //System.err.println("Uncollide at head 5");
            }
            if (this.getHeadCollided() && !(this.getHeadBlockCooldown() > 0)) {
                this.setHeadCollided(false);
                //System.err.println("Uncollide at head 0");
            }
        }

        if (this.getIsClimbing()) {

            this.faceBlock(this.getPosition().offset(getClimbFacing().getOpposite()), 10, 10);

            switch (getClimbFacing()) {
                case NORTH:
                default:
                    this.renderYawOffset = 0;
                    this.rotationYaw = 0;
                    this.rotationYawHead = 0;
                    this.motionX = 0.0D;
                    if (!this.collidedHorizontally) {
                        this.motionZ = this.getAIMoveSpeed();
                    }
                    break;

                case SOUTH:
                    this.renderYawOffset = 180.0F;
                    this.rotationYaw = 180.0F;
                    this.rotationYawHead = 180.0F;
                    this.motionX = 0.0D;
                    if (!this.collidedHorizontally) {
                        this.motionZ = -this.getAIMoveSpeed();
                    }
                    break;

                case WEST:
                    this.renderYawOffset = 270.0F;
                    this.rotationYaw = 270.0F;
                    this.rotationYawHead = 270.0F;
                    this.motionZ = 0.0D;
                    if (!this.collidedHorizontally) {
                        this.motionX = this.getAIMoveSpeed();
                    }
                    break;

                case EAST:
                    this.renderYawOffset = 90.0F;
                    this.rotationYaw = 90.0F;
                    this.rotationYawHead = 90.0F;
                    this.motionZ = 0.0D;
                    if (!this.collidedHorizontally) {
                        this.motionX = -this.getAIMoveSpeed();
                    }
                    break;
            }
        }
        else {
            //this.renderYawOffset = this.rotationYaw;
        }

        super.onLivingUpdate();


    }

    public boolean isColllidedDirection(EnumFacing facing) {
        if (this.world.isRemote || (!this.collidedHorizontally)
            || (!world.getBlockState(new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up()).getBlock().isPassable(world, new BlockPos(this.posX, Math.floor(this.posY), this.posZ).up()))) {
            return false;
        }
        if (this.getEntityBoundingBox() != null) {
            double minVal = 0;
            double maxVal = 0;
            double minValBlock = 0;
            double maxValBlock = 0;
            AxisAlignedBB entityAABB = this.getEntityBoundingBox();
            AxisAlignedBB blockAABB = new AxisAlignedBB(this.getPosition().offset(facing));
            switch (facing.getIndex()) {
                case 0: case 1: default: //Down+Up
                    return false;

                case 2: //North
                    minVal = entityAABB.minZ;
                    minValBlock = blockAABB.minZ;
                    maxValBlock = blockAABB.maxZ;
                    if (minVal >= minValBlock && minVal <= maxValBlock) {
                        return true;
                    }
                    break;


                case 3: //South
                    maxVal = entityAABB.maxZ;
                    minValBlock = blockAABB.minZ;
                    maxValBlock = blockAABB.maxZ;
                    if (maxVal >= minValBlock && maxVal <= maxValBlock) {
                        return true;
                    }
                    break;

                case 4: //West
                    minVal = entityAABB.minX;
                    minValBlock = blockAABB.minX;
                    maxValBlock = blockAABB.maxX;
                    if (minVal >= minValBlock && minVal <= maxValBlock) {
                        return true;
                    }
                    break;

                case 5: //East
                    maxVal = entityAABB.maxX;
                    minValBlock = blockAABB.minX;
                    maxValBlock = blockAABB.maxX;
                    if (maxVal >= minValBlock && maxVal <= maxValBlock) {
                        return true;
                    }
                    break;

            }
        }
        return false;
    }

    @Override
    public void travel(float strafe, float vertical, float forward) {
        float f4;
        if (travelWallTransition(forward)) {
            // Keep the normal limb-swing update below.
        } else if (crossingLedge()) {
            travelOverLedge();
        } else if (this.isServerWorld()) {

            double yy = this.posY + Math.max((this.getSwimHeight() - 0.2), 0.1);
            BlockPos posEyes = new BlockPos(this.posX, yy, this.posZ);

            if (this.isReallyInWater() &&
                (world.getBlockState(posEyes).getMaterial() == Material.WATER
                || world.getBlockState(posEyes).getMaterial() == Material.LAVA
                || world.getBlockState(posEyes).getMaterial() == MaterialResin.RESIN
                || world.getBlockState(posEyes).getMaterial() == MaterialLatex.LATEX)
            ) {
                this.motionY = 0.2D;
            }


            if (this.isReallyInWater()) { //Is in water
                //System.err.println("Is in water");
                this.moveRelative(strafe, vertical, forward, 0.1F);
                f4 = 0.8F;
                float speedModifier = (float) EnchantmentHelper.getDepthStriderModifier(this);
                if (speedModifier > 3.0F) {
                    speedModifier = 3.0F;
                }

                BlockPos.PooledMutableBlockPos blockpos$pooledmutableblockpos = BlockPos.PooledMutableBlockPos.retain(this.posX, this.getEntityBoundingBox().minY - 1.0D, this.posZ);

                if (!this.onGround) {
                    speedModifier *= 0.5F;
                }
                if (speedModifier > 0.0F) {
                    f4 += (0.54600006F - f4) * speedModifier / 3.0F;
                }
                this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);

                if (this.motionX != 0 || this.motionZ != 0) {
                    this.setIsMoving(true);
                }
                else {
                    this.setIsMoving(false);
                }

                this.motionX *= f4;
                this.motionX *= 0.9;
                this.motionY *= 0.9;
                this.motionY *= f4;
                this.motionZ *= 0.9;
                this.motionZ *= f4;
            }
            else { //is not in water:
                if (!this.isInLava())
                {
                    float f6 = 0.91F;
                    BlockPos.PooledMutableBlockPos blockpos$pooledmutableblockpos = BlockPos.PooledMutableBlockPos.retain(this.posX, this.getEntityBoundingBox().minY - 1.0D, this.posZ);

                    if (this.onGround)
                    {
                        IBlockState underState = this.world.getBlockState(blockpos$pooledmutableblockpos);
                        f6 = underState.getBlock().getSlipperiness(underState, this.world, blockpos$pooledmutableblockpos, this) * 0.91F;
                    }

                    float f7 = 0.16277136F / (f6 * f6 * f6);
                    float f8;

                    if (this.onGround)
                    {
                        f8 = this.getAIMoveSpeed() * f7;
                    }
                    else
                    {
                        f8 = this.jumpMovementFactor;
                    }

                    this.moveRelative(strafe, vertical, forward, f8);
                    f6 = 0.91F;

                    if (this.onGround)
                    {
                        IBlockState underState = this.world.getBlockState(blockpos$pooledmutableblockpos.setPos(this.posX, this.getEntityBoundingBox().minY - 1.0D, this.posZ));
                        f6 = underState.getBlock().getSlipperiness(underState, this.world, blockpos$pooledmutableblockpos, this) * 0.91F;
                    }

                    if (this.isOnLadder())
                    {
                        float f9 = 0.15F;
                        this.motionX = MathHelper.clamp(this.motionX, -0.15000000596046448D, 0.15000000596046448D);
                        this.motionZ = MathHelper.clamp(this.motionZ, -0.15000000596046448D, 0.15000000596046448D);
                        this.fallDistance = 0.0F;

                        if (this.motionY < -0.15D)
                        {
                            this.motionY = -0.15D;
                        }

                    }

                    this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);

                    if (this.motionX != 0 || this.motionZ != 0
                        || (this.getIsClimbing() && (!(this.getHeadCollided())))) {
                        this.setIsMoving(true);
                    }
                    else {
                        this.setIsMoving(false);
                    }

                    if (this.getIsClimbing() && (!(this.getHeadCollided())))
                    {
                        this.motionY = 0.2D * this.getClimbSpeed();
                    }

                    if (this.isPotionActive(MobEffects.LEVITATION) && (!(this.getHeadCollided())))
                    {
                        this.motionY += (0.05D * (double)(this.getActivePotionEffect(MobEffects.LEVITATION).getAmplifier() + 1) - this.motionY) * 0.2D;
                    }
                    else
                    {
                        blockpos$pooledmutableblockpos.setPos(this.posX, 0.0D, this.posZ);

                        if (!this.world.isRemote || this.world.isBlockLoaded(blockpos$pooledmutableblockpos) && this.world.getChunk(blockpos$pooledmutableblockpos).isLoaded())
                        {
                            if (!this.hasNoGravity() && (!(this.getHeadCollided())))
                            {
                                this.motionY -= 0.08D;
                            }
                            if (this.getHeadCollided()) {
                                this.motionY = 0.0D;
                            }
                        }
                        else if (this.posY > 0.0D && (!(this.getHeadCollided())))
                        {
                            this.motionY = -0.1D;
                        }
                        else
                        {
                            this.motionY = 0.0D;
                        }
                    }

                    //System.err.println("Ypos: " + this.posY + " Ymotion: " + this.motionY);

                    this.motionY *= 0.9800000190734863D;
                    this.motionX *= (double)f6;
                    this.motionZ *= (double)f6;
                    blockpos$pooledmutableblockpos.release();

                }
                else //is in Lava
                {
                    double d4 = this.posY;
                    this.moveRelative(strafe, vertical, forward, 0.02F);
                    this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);

                    this.motionX *= 0.5D;
                    this.motionY *= 0.5D;
                    this.motionZ *= 0.5D;

                    if (!this.hasNoGravity())
                    {
                        this.motionY -= 0.02D;
                    }

                    if (this.collidedHorizontally && this.isOffsetPositionInLiquid(this.motionX, this.motionY + 0.6000000238418579D - this.posY + d4, this.motionZ))
                    {
                        this.motionY = 0.30000001192092896D;
                    }
                }
            }
        }
        this.prevLimbSwingAmount = this.limbSwingAmount;
        double deltaX = this.posX - this.prevPosX;
        double deltaZ = this.posZ - this.prevPosZ;
        double deltaY = this.posY - this.prevPosY;
        float delta = MathHelper.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ) * 4.0F;
        if (delta > 1.0F) {
            delta = 1.0F;
        }
        this.limbSwingAmount += (delta - this.limbSwingAmount) * 0.4F;
        this.limbSwing += this.limbSwingAmount;
    }

}