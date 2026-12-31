package net.lepidodendron.entity.ai;

import net.lepidodendron.entity.base.EntityPrehistoricFloraLandClimbingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class LandWanderAvoidWaterClimbingAI extends EntityAIBase
{
    protected final EntityPrehistoricFloraLandClimbingBase entity;
    protected double x;
    protected double y;
    protected double z;
    protected final double speed;
    protected int executionChance;
    protected int executionChanceInWater;
    protected boolean mustUpdate;

    public LandWanderAvoidWaterClimbingAI(EntityPrehistoricFloraLandClimbingBase creatureIn, double speedIn)
    {
        this(creatureIn, speedIn, 120, 1);
    }

    public LandWanderAvoidWaterClimbingAI(EntityPrehistoricFloraLandClimbingBase creatureIn, double speedIn, int chanceStill)
    {
        this(creatureIn, speedIn, chanceStill, 1);
    }

    public LandWanderAvoidWaterClimbingAI(EntityPrehistoricFloraLandClimbingBase creatureIn, double speedIn, int chanceStill, int chanceStillInWater)
    {
        this.entity = creatureIn;
        this.speed = speedIn;
        this.executionChance = chanceStill;
        this.executionChanceInWater = chanceStillInWater;
        this.setMutexBits(1);
    }

    public boolean shouldExecute()
    {

        if (!(entity.getAISpeedLand() > 0)) {
            return false;
        }
        if (entity.getAnimation() == entity.DRINK_ANIMATION) {
            return false;
        }

        if (entity.isWallTransitionActive() || entity.getIsClimbing() || entity.getHeadCollided() || entity.getStartingToClimb()) {
            return false;
        }

        if (!this.mustUpdate)
        {
            if (this.entity.getIdleTime() >= 100 && !this.entity.isReallyInWater())
            {
                return false;
            }

            if (this.entity.getRNG().nextInt(this.executionChance) != 0 && !this.entity.isReallyInWater())
            {
                return false;
            }

            if (this.entity.getRNG().nextInt(this.executionChanceInWater) != 0 && this.entity.isReallyInWater())
            {
                return false;
            }
        }

        // Roll once per target choice, never while following an existing route.
        if (entity.canTargetWall()) {
            int choice = entity.getRNG().nextInt(20);
            // 0 descends, 1 ascends. An unavailable choice falls back to normal wandering.
            if (choice < 2 && chooseWallTarget(choice == 1)) {
                mustUpdate = false;
                return true;
            }
        }

        Vec3d vec3d = this.getPosition();

        if (vec3d == null)
        {
            return false;
        }
        else
        {
            this.x = vec3d.x;
            this.y = vec3d.y;
            this.z = vec3d.z;
            this.mustUpdate = false;
            return true;
        }
    }

    protected Vec3d getPosition()
    {
        Vec3d vecRnd = RandomPositionGenerator.findRandomTarget(this.entity, 10, 7);
        if (this.entity.isReallyInWater())
        {
            Vec3d vec3d = RandomPositionGenerator.getLandPos(this.entity, 15, 7);
            return vec3d == null ? vecRnd : vec3d;
        }
        else
        {
            return this.entity.getRNG().nextFloat() >= 0.001 ? RandomPositionGenerator.getLandPos(this.entity, 10, 7) : vecRnd;
        }
    }

    private BlockPos wallTarget;
    private EnumFacing wallSide;
    private Path approach;

    private boolean ascending;

    private boolean chooseWallTarget(boolean up) {
        BlockPos origin = entity.getPosition().down();
        int first = entity.getRNG().nextInt(4);
        for (int distance = 0; distance <= 10; distance++) {
            for (int i = 0; i < 4; i++) {
                EnumFacing side = EnumFacing.byHorizontalIndex((first + i) & 3);
                BlockPos edge = origin.offset(side, distance);
                if (up) {
                    if (!entity.usableAscentTarget(edge, side)) continue;
                } else if (!entity.world.isBlockLoaded(edge.offset(side))
                        || !entity.world.isAirBlock(edge.offset(side))
                        || !entity.usableDescentEdge(edge, side)) continue;
                Path route = null;
                if (distance != 0) {
                    route = entity.getNavigator().getPathToPos(edge.up());
                    PathPoint end = route == null ? null : route.getFinalPathPoint();
                    // Minecraft can return a partial path to an unreachable destination.
                    if (end == null || end.x != edge.getX() || end.z != edge.getZ()
                            || end.y != edge.getY() + 1) continue;
                }
                ascending = up;
                wallTarget = edge;
                wallSide = side;
                approach = route;
                return true;
            }
        }
        return false;
    }

    private boolean atWallTarget() {
        return entity.onGround && entity.getPosition().down().equals(wallTarget);
    }

    @Override
    public boolean shouldContinueExecuting() {
        if (wallTarget != null && (entity.getClimbingCooldown() > 0 || entity.getIsClimbing())) return false;
        return !entity.isWallTransitionActive() && (!entity.getNavigator().noPath()
                || (wallTarget != null && atWallTarget()));
    }

    @Override
    public void startExecuting() {
        if (wallTarget == null) {
            entity.getNavigator().tryMoveToXYZ(x, y, z, speed);
        } else if (approach != null) {
            entity.getNavigator().setPath(approach, speed);
        }
    }

    @Override
    public void updateTask() {
        if (wallTarget != null && atWallTarget()) {
            if (ascending) entity.beginTargetedAscent(wallTarget, wallSide);
            else entity.beginTargetedDescent(wallTarget, wallSide);
            wallTarget = null;
        }
    }

    @Override
    public void resetTask() {
        if (wallTarget != null && approach != null && entity.getNavigator().getPath() == approach) {
            entity.getNavigator().clearPath();
        }
        wallTarget = null;
        approach = null;
    }

    public void makeUpdate()
    {
        this.mustUpdate = true;
    }

    public void setExecutionChance(int newchance)
    {
        this.executionChance = newchance;
    }
}
