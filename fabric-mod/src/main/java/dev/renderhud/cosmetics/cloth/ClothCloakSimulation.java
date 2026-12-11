package dev.renderhud.cosmetics.cloth;

import java.util.ArrayList;
import java.util.List;

/**
 * Portable port of Lunar's original 5 by 8 cloth solver. Call from one owner thread.
 * Time is supplied in milliseconds; this class creates no threads or game objects.
 * See RECOVERY.md in this package for original class names and verified differences.
 */
public final class ClothCloakSimulation {
    public static final int COLUMNS = 5;
    public static final int ROWS = 8;
    public static final long UPDATE_INTERVAL_MS = 10;
    public static final long INACTIVE_TIMEOUT_MS = 5_000;
    public static final float SPACING = 0.1f;

    public record Vec3(float x, float y, float z) {}
    public record Particle(Vec3 position, Vec3 previousPosition, Vec3 normal, boolean locked) {}

    /** Immutable copy; indices are column * ROWS + row. */
    public record Snapshot(List<Particle> particles, long lastUpdateMillis) {
        public Snapshot { particles = List.copyOf(particles); }
        public Particle particle(int column, int row) {
            checkIndex(column, row);
            return particles.get(column * ROWS + row);
        }
    }

    /** Already rotated into body space and multiplied by the original 0.06 factor. */
    public record Motion(float x, float y, float z, boolean crouching) {
        public Motion {
            if (!Float.isFinite(x) || !Float.isFinite(y) || !Float.isFinite(z)) {
                throw new IllegalArgumentException("Cloth motion must be finite");
            }
        }

        /** World velocity in blocks/second; body yaw in degrees (not camera yaw). */
        public static Motion fromWorldVelocity(double x, double y, double z, float bodyYawDegrees,
                                               boolean crouching) {
            float vx = (float) x, vy = (float) y, vz = (float) z;
            float angle = (float) Math.toRadians(-bodyYawDegrees);
            float sin = (float) Math.sin(angle), cos = (float) Math.cos(angle);
            return new Motion((vx * cos - vz * sin) * 0.06f, vy * 0.06f,
                    (vx * sin + vz * cos) * 0.06f, crouching);
        }

        /** The original renderer derives velocity from the last game tick at 20 Hz. */
        public static Motion fromTickDisplacement(double x, double y, double z, float bodyYawDegrees,
                                                 boolean crouching) {
            return fromWorldVelocity(x * 20.0, y * 20.0, z * 20.0, bodyYawDegrees, crouching);
        }
    }

    private final Point[][] points = new Point[COLUMNS][ROWS];
    private final List<Link> links = new ArrayList<>(123);
    private Motion motion = new Motion(0, 0, 0, false);
    private boolean previousCrouching;
    private long crouchChangeMillis;
    private long lastVisibleMillis;
    private long lastUpdateMillis;

    public ClothCloakSimulation(long nowMillis) {
        lastVisibleMillis = nowMillis;
        float y = -0.4f;
        for (int row = 0; row < ROWS; row++) {
            float x = -0.25f;
            for (int column = 0; column < COLUMNS; column++) {
                float z = 5.0E-7f * (float) Math.sin(column * 1.2f + row * 0.5f);
                points[column][row] = new Point(new V(x, y, z));
                x += SPACING;
            }
            y += SPACING;
        }
        points[0][0].locked = true;
        points[4][0].locked = true;
        for (int column = 0; column < COLUMNS; column++) {
            for (int row = 0; row < ROWS; row++) {
                Point point = points[column][row];
                if (column < 4) links.add(new Link(point, points[column + 1][row], SPACING));
                if (row < 7) links.add(new Link(point, points[column][row + 1], SPACING));
                if (column < 4 && row < 7) links.add(new Link(point, points[column + 1][row + 1], 0.14141999f));
                if (column > 0 && row < 7) links.add(new Link(point, points[column - 1][row + 1], 0.14141999f));
            }
        }
    }

    /** Refresh on visible render frames, using the same millisecond clock as update(). */
    public void setMotion(long nowMillis, Motion motion) {
        this.motion = java.util.Objects.requireNonNull(motion);
        lastVisibleMillis = nowMillis;
    }

    /**
     * Runs the original two passes when at least 10 ms elapsed, then records nowMillis.
     * Delayed calls scale movement only; they do not run a fixed-step catch-up loop.
     */
    public boolean update(long nowMillis) {
        if (nowMillis - lastVisibleMillis > INACTIVE_TIMEOUT_MS) return false;
        long elapsed = nowMillis - lastUpdateMillis;
        if (elapsed < UPDATE_INTERVAL_MS) return false;
        float factor = (float) ((double) elapsed / UPDATE_INTERVAL_MS);
        V movement = new V(-motion.x, motion.y, motion.z).mul(0.1f).mul(factor);
        if (movement.length() > 0.2f) movement.normalize().mul(0.2f);
        float damping = 0.95f;
        if (previousCrouching != motion.crouching) {
            previousCrouching = motion.crouching;
            crouchChangeMillis = nowMillis;
            if (previousCrouching && movement.length() <= 1.0E-4f) crouchImpulse();
        }
        if (nowMillis - crouchChangeMillis < 100) damping = 0.75f;
        for (int pass = 0; pass < 2; pass++) {
            for (int column = 0; column < COLUMNS; column++) {
                for (int row = 0; row < ROWS; row++) {
                    Point point = points[column][row];
                    point.add(new V(movement).mul(0.015f));
                    float angle = (float) Math.toRadians(motion.crouching ? -30.0 : 0.0);
                    point.add(new V(0, 0.02f * (float) Math.cos(angle),
                            0.02f * (float) Math.sin(angle)).mul(0.015f));
                    wind(point, movement, column, row, nowMillis);
                    point.integrate(damping);
                    point.collide(motion.crouching);
                    point.normal(points[column > 0 ? column - 1 : column + 1][row],
                            points[column][row > 0 ? row - 1 : row + 1],
                            column > 0 && row > 0 || column == 0 && row == 0);
                }
            }
            for (Link link : links) link.solve();
        }
        lastUpdateMillis = nowMillis;
        return true;
    }

    public int constraintCount() { return links.size(); }

    public Snapshot snapshot() {
        List<Particle> result = new ArrayList<>(COLUMNS * ROWS);
        for (Point[] column : points) {
            for (Point point : column) {
                result.add(new Particle(point.position.value(), point.previous.value(),
                        point.normal.value(), point.locked));
            }
        }
        return new Snapshot(result, lastUpdateMillis);
    }

    private void wind(Point point, V movement, int column, int row, long nowMillis) {
        float time = (float) (nowMillis % 180_000L) / 1_000.0f;
        float speed = movement.length();
        float frequency = 2.0f * (1.0f + speed * 4.0f);
        float rowPhase = 0.3f * (1.0f + speed * 4.0f);
        float base = 2.0E-4f * (1.0f + speed);
        float amplitude = base * (3.0f + speed * 4000.0f);
        float phase = row * rowPhase + time * frequency + column * 0.3f;
        point.add(new V(0, 0, amplitude * (float) Math.sin(phase)).mul(0.015f));
    }

    private void crouchImpulse() {
        for (int column = 0; column < COLUMNS; column++) {
            for (int row = 0; row < ROWS; row++) {
                float angle = (float) Math.toRadians(row == 5 ? 0.0 : -30.0);
                points[column][row].add(new V(0, 0, 4.5f * (float) Math.sin(angle)).mul(0.015f));
            }
        }
    }

    private static void checkIndex(int column, int row) {
        if (column < 0 || column >= COLUMNS || row < 0 || row >= ROWS) {
            throw new IndexOutOfBoundsException("Cloth particle " + column + "," + row);
        }
    }

    private static final class Point {
        final V position;
        final V previous;
        final V normal = new V(0, 0, 1);
        boolean locked;
        Point(V position) { this.position = new V(position); previous = new V(position); }
        void add(V value) { if (!locked) position.add(value); }
        void integrate(float damping) {
            if (locked) return;
            V velocity = new V(position).sub(previous).mul(damping);
            V current = new V(position);
            position.add(velocity);
            previous.set(current);
        }
        void normal(Point horizontal, Point vertical, boolean negate) {
            V a = new V(horizontal.position).sub(position);
            V b = new V(vertical.position).sub(position);
            b.cross(a);
            if (negate) b.mul(-1);
            if (b.lengthSquared() < 1.0E-6f) b.set(new V(0, 0, 1));
            normal.set(b.normalize());
        }
        void collide(boolean crouching) {
            if (locked) return;
            box(-0.29f, 0.29f, -1.8f, crouching ? 0.11f : 1.8f, -0.3f, -0.016f);
            box(-0.35f, 0.35f, -1.5f, -0.5f, -0.15f, 0.15f);
        }
        void box(float minX, float maxX, float minY, float maxY, float minZ, float maxZ) {
            if (position.x < minX || position.x > maxX || position.y < minY || position.y > maxY
                    || position.z < minZ || position.z > maxZ) return;
            float distance = position.x - minX;
            int face = 0;
            if (maxX - position.x < distance) { distance = maxX - position.x; face = 1; }
            if (position.y - minY < distance) { distance = position.y - minY; face = 2; }
            if (maxY - position.y < distance) { distance = maxY - position.y; face = 3; }
            if (position.z - minZ < distance) { distance = position.z - minZ; face = 4; }
            if (maxZ - position.z < distance) face = 5;
            switch (face) {
                case 0 -> position.x = minX;
                case 1 -> position.x = maxX;
                case 2 -> position.y = minY;
                case 3 -> position.y = maxY;
                case 4 -> position.z = minZ;
                case 5 -> position.z = maxZ;
                default -> throw new AssertionError(face);
            }
        }
    }

    private record Link(Point first, Point second, float length) {
        void solve() {
            V delta = new V(second.position).sub(first.position);
            float current = delta.length();
            if (current == 0) return;
            float error = (current - length) / current;
            V correction = delta.mul(0.5f * error * 1.0f);
            if (!first.locked) first.position.add(correction);
            if (!second.locked) second.position.sub(correction);
        }
    }

    /** Float operations matching JOML's default (non-FMA) vector arithmetic. */
    private static final class V {
        float x, y, z;
        V(float x, float y, float z) { this.x = x; this.y = y; this.z = z; }
        V(V value) { this(value.x, value.y, value.z); }
        V set(V value) { x = value.x; y = value.y; z = value.z; return this; }
        V add(V value) { x += value.x; y += value.y; z += value.z; return this; }
        V sub(V value) { x -= value.x; y -= value.y; z -= value.z; return this; }
        V mul(float value) { x *= value; y *= value; z *= value; return this; }
        float lengthSquared() { return x * x + (y * y + z * z); }
        float length() { return (float) Math.sqrt(lengthSquared()); }
        V normalize() { return mul(1.0f / length()); }
        V cross(V value) {
            float nx = y * value.z - z * value.y;
            float ny = z * value.x - x * value.z;
            float nz = x * value.y - y * value.x;
            x = nx; y = ny; z = nz; return this;
        }
        Vec3 value() { return new Vec3(x, y, z); }
    }
}
