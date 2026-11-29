package dev.renderhud.modules.freelook;

/**
 * Source-derived port of the native Freelook owner state machine
 * ({@code OOCOIOIHCHOOHHROIHHRIRHIOCCOHO}): rotation applied to the detached
 * camera only, never to the player entity.
 */
public final class FreelookCamera {
    /** The owner divides raw mouse deltas by 8 before applying them. */
    public static final float ROTATION_DIVISOR = 8.0f;
    /** The owner clamps the detached pitch to the player limit of +-90 degrees. */
    public static final float PITCH_LIMIT = 90.0f;

    /** Game state the owner reads and writes; implemented by the Fabric client wiring. */
    public interface Host {
        /** Mirrors the owner's {@code camera.isFixedToPlayer()} guard. */
        boolean cameraFixedToPlayer();

        float playerYaw();

        float playerPitch();

        /** Current value of the game renderer's third-person view field. */
        int thirdPersonView();

        void setThirdPersonView(int view);

        void scheduleTerrainUpdate();
    }

    private FreelookSettings settings;
    private boolean active;
    private float yaw;
    private float pitch;
    private int savedView;
    private boolean appliedView;

    public FreelookCamera(FreelookSettings settings) {
        this.settings = settings.copy();
        this.settings.normalize();
    }

    public void updateSettings(FreelookSettings next) {
        this.settings = next.copy();
        this.settings.normalize();
    }

    public boolean active() {
        return active;
    }

    public float yaw() {
        return yaw;
    }

    public float pitch() {
        return pitch;
    }

    /**
     * Starts freelook: stores the player rotation and the current perspective,
     * then switches the perspective to the configured mode. Refuses while the
     * camera is fixed to the player, exactly like the owner's start guard.
     */
    public boolean start(Host host) {
        if (active || host.cameraFixedToPlayer()) return false;
        yaw = normalizeYaw(host.playerYaw());
        pitch = host.playerPitch();
        savedView = host.thirdPersonView();
        appliedView = true;
        host.setThirdPersonView(settings.mode.perspective);
        active = true;
        host.scheduleTerrainUpdate();
        return true;
    }

    /**
     * Applies a raw mouse delta to the detached camera. Returns true when the
     * delta was consumed and must not reach the player look direction.
     * {@code modernPitchSign} selects the branch the owner picks by game version.
     */
    public boolean mouse(double deltaX, double deltaY, boolean modernPitchSign, Host host) {
        if (!active || host.cameraFixedToPlayer()) return false;
        yaw += (float) deltaX * (settings.invertYaw ? -1.0f : 1.0f) / ROTATION_DIVISOR;
        pitch += (float) deltaY
                * (modernPitchSign
                        ? (settings.invertPitch ? -1.0f : 1.0f)
                        : (settings.invertPitch ? 1.0f : -1.0f))
                / ROTATION_DIVISOR;
        pitch = clampPitch(pitch);
        yaw = normalizeYaw(yaw);
        host.scheduleTerrainUpdate();
        return true;
    }

    /** Stops freelook and restores the perspective the game had before the start. */
    public void stop(Host host) {
        if (!active) return;
        if (appliedView) {
            host.setThirdPersonView(savedView);
            appliedView = false;
        }
        active = false;
        host.scheduleTerrainUpdate();
    }

    /** The owner clamps the detached pitch to the same +-90 limit as the player. */
    public static float clampPitch(float pitch) {
        return Math.max(-PITCH_LIMIT, Math.min(PITCH_LIMIT, pitch));
    }

    /** The owner normalizes yaw into [0, 360) after every applied delta. */
    public static float normalizeYaw(float yaw) {
        float wrapped = yaw % 360.0f;
        if (wrapped < 0.0f) wrapped += 360.0f;
        return wrapped;
    }
}
