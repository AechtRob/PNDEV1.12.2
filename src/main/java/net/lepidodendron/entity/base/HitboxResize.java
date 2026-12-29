package net.lepidodendron.entity.base;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class HitboxResize {
    private HitboxResize() {}

    public static boolean resize(Entity mob, float width, float height) {
        if (mob.width == width && mob.height == height) return true;
        return fit(mob, width, height);
    }

    public static boolean fit(Entity mob, float width, float height) {
        AxisAlignedBB old = mob.getEntityBoundingBox();
        double r = width * 0.5D;
        AxisAlignedBB target = new AxisAlignedBB(mob.posX - r, mob.posY, mob.posZ - r,
                mob.posX + r, mob.posY + height, mob.posZ + r);
        if (mob.world != null && !mob.noClip && (width > old.maxX - old.minX + 1E-9 || height > old.maxY - old.minY + 1E-9)) {
            if (!mob.world.getCollisionBoxes(mob, target).isEmpty()) {
                target = findSpace(mob, old, target);
                if (target == null) return false;
            }
        }
        mob.width = width;
        mob.height = height;
        mob.setEntityBoundingBox(target);
        mob.resetPositionToBB();
        return true;
    }

    private static AxisAlignedBB findSpace(Entity mob, AxisAlignedBB old, AxisAlignedBB box) {
        double side = (box.maxX - box.minX) * 0.5D;
        double up = Math.min(old.maxY - old.minY, box.maxY - box.minY) * 0.5D;
        double down = box.maxY - box.minY - up;
        List<AxisAlignedBB> obstacles = mob.world.getCollisionBoxes(mob,
                box.grow(side, 0, side).expand(0, -down, 0).expand(0, up, 0));
        Set<Double> xs = new HashSet<>(), ys = new HashSet<>(), zs = new HashSet<>();
        xs.add(0D);
        ys.add(0D);
        zs.add(0D);
        for (AxisAlignedBB b : obstacles) {
            add(xs, b.minX - box.maxX, side);
            add(xs, b.maxX - box.minX, side);
            add(ys, b.minY - box.maxY, down);
            add(ys, b.maxY - box.minY, up);
            add(zs, b.minZ - box.maxZ, side);
            add(zs, b.maxZ - box.minZ, side);
        }
        double best = Double.POSITIVE_INFINITY;
        AxisAlignedBB result = null;
        for (double x : xs) for (double y : ys) for (double z : zs) {
            double distance = x*x + y*y + z*z;
            if (distance >= best) continue;
            AxisAlignedBB candidate = box.offset(x, y, z);
            if (obstacles.stream().noneMatch(candidate::intersects)) {
                result = candidate;
                best = distance;
            }
        }
        return result;
    }

    private static void add(Set<Double> values, double offset, double limit) {
        if (Math.abs(offset) < limit) values.add(offset);
    }
}

