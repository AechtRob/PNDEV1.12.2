package net.lepidodendron.entity;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/** Server-side attack volumes. Regenerate with tools/bake-sweeps.cjs after editing the rigs. */
final class SweepGeometry {
    private static final Map<String, SweepGeometry> PROFILES = load();
    private final int first, last;
    private final double[][] extents;
    private final double[][][] frames;
    final double reach;

    static SweepGeometry forName(String name) {
        return PROFILES.get(name);
    }

    private static Map<String, SweepGeometry> load() {
        Map<String, SweepGeometry> result = new HashMap<>();
        try (DataInputStream in = new DataInputStream(new BufferedInputStream(new GZIPInputStream(
                SweepGeometry.class.getResourceAsStream("/assets/lepidodendron/sweeps.bin.gz"))))) {
            int count = in.readInt();
            for (int i = 0; i < count; i++) {
                byte[] name = new byte[in.readInt()];
                in.readFully(name);
                result.put(new String(name, StandardCharsets.US_ASCII), new SweepGeometry(in));
            }
        } catch (IOException ex) {
            throw new IllegalStateException("Cannot read sauropod sweep geometry", ex);
        }
        return result;
    }

    private SweepGeometry(DataInputStream in) throws IOException {
        first = in.readInt();
        last = in.readInt();
        int count = in.readInt();
        extents = new double[count][3];
        for (double[] size : extents) for (int i = 0; i < 3; i++) size[i] = in.readFloat();
        // Centre followed by three orthonormal axes, in adult blocks at yaw zero.
        frames = new double[(last - first) * 4 + 1][count][12];
        double radius = 0;
        for (double[][] frame : frames) for (int i = 0; i < count; i++) {
            double[] box = frame[i], h = extents[i];
            for (int j = 0; j < 12; j++) box[j] = in.readFloat();
            radius = Math.max(radius, Math.hypot(box[0], box[2]) + Math.sqrt(h[0]*h[0]+h[1]*h[1]+h[2]*h[2]));
        }
        reach = radius;
    }

    boolean active(int tick) {
        return tick >= first && tick <= last;
    }

    // Test each quarter tick since the last update against the target's real bounding box.
    boolean touches(int tick, double yaw, double scale, double x, double y, double z,
                    double hx, double hy, double hz) {
        if (!active(tick) || scale <= 0) return false;
        double c = Math.cos(yaw), s = Math.sin(yaw);
        int end = (tick - first) * 4;
        double[] axes = new double[9];
        for (int k = Math.max(0, end - 3); k <= end; k++) {
            for (int i = 0; i < extents.length; i++) {
                double[] box = frames[k][i], h = extents[i];
                double dx = x / scale - (c * box[0] - s * box[2]);
                double dy = y / scale - box[1];
                double dz = z / scale - (s * box[0] + c * box[2]);
                double bound = h[0]+h[1]+h[2];
                if (Math.abs(dy) > hy/scale + bound || Math.abs(dx) > hx/scale + bound
                        || Math.abs(dz) > hz/scale + bound) continue;
                for (int j = 0; j < 9; j += 3) {
                    axes[j] = c * box[j+3] - s * box[j+5];
                    axes[j+1] = box[j+4];
                    axes[j+2] = s * box[j+3] + c * box[j+5];
                }
                if (overlaps(axes, h, dx, dy, dz, hx/scale, hy/scale, hz/scale)) return true;
            }
        }
        return false;
    }

    // Separating axis test for a rotated model cuboid against a world-aligned entity.
    private static boolean overlaps(double[] a, double[] h, double x, double y, double z,
                                    double w, double v, double d) {
        for (int i = 0; i < 15; i++) {
            double u, t, r;
            if (i < 3) {
                u = i == 0 ? 1 : 0;
                t = i == 1 ? 1 : 0;
                r = i == 2 ? 1 : 0;
            } else {
                int j = (i % 3) * 3;
                u = a[j]; t = a[j+1]; r = a[j+2];
                if (i >= 12) { u = -t; t = a[j]; r = 0; }
                else if (i >= 9) { u = r; t = 0; r = -a[j]; }
                else if (i >= 6) { u = 0; t = -r; r = a[j+1]; }
            }
            double radius = w*Math.abs(u) + v*Math.abs(t) + d*Math.abs(r);
            for (int j = 0; j < 3; j++) {
                radius += h[j] * Math.abs(u*a[3*j] + t*a[3*j+1] + r*a[3*j+2]);
            }
            if (Math.abs(x*u + y*t + z*r) > radius + 1e-7) return false;
        }
        return true;
    }
}
