package dev.renderhud.core;

/**
 * Lunar's reach display: the attack distance becomes the shown reach once the attacked entity
 * takes damage within 4 ticks, capped at the player's entity interaction range. After 80
 * ticks without an attack every second one-second tick clears it.
 */
public final class ReachTracker {
    private static final int HIT_WINDOW_TICKS = 4;
    private static final int IDLE_TICKS = 80;

    private int entityId = -1;
    private double attackDistance;
    private long sentTick = Long.MIN_VALUE / 2;
    private double reach;
    private boolean resetOnNextSecond;

    public void attacked(int targetId, double distance, int playerAge) {
        entityId = targetId;
        attackDistance = distance;
        sentTick = playerAge;
    }

    public void entityDamaged(int targetId, int playerAge, double interactionRange) {
        if (targetId == entityId && playerAge - sentTick <= HIT_WINDOW_TICKS) {
            reach = Math.min(interactionRange, attackDistance);
        }
    }

    public void second(int playerAge) {
        if (playerAge - sentTick < IDLE_TICKS) return;
        if (resetOnNextSecond) reach = 0.0;
        resetOnNextSecond = !resetOnNextSecond;
    }

    public double reach() {
        return reach;
    }

    public void clear() {
        entityId = -1;
        attackDistance = 0.0;
        sentTick = Long.MIN_VALUE / 2;
        reach = 0.0;
        resetOnNextSecond = false;
    }
}
