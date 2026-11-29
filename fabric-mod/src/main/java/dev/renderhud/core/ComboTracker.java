package dev.renderhud.core;

/**
 * Lunar's combo counter. A hit counts when the entity the player last attacked takes damage
 * within 4 ticks of that attack, once per attack. Taking damage resets the combo, and once
 * the player has not attacked for 80 ticks every second one-second tick resets it.
 */
public final class ComboTracker {
    private static final int HIT_WINDOW_TICKS = 4;
    private static final int IDLE_TICKS = 80;

    private int combo;
    private boolean resetOnNextSecond;
    private int countedAttackTick = Integer.MIN_VALUE;
    private int lastAttackedEntity = -1;
    private int lastAttackTick = Integer.MIN_VALUE;

    public void attacked(int entityId, int playerAge) {
        lastAttackedEntity = entityId;
        lastAttackTick = playerAge;
    }

    public void entityDamaged(int entityId, int playerAge) {
        if (lastAttackedEntity == -1 || entityId != lastAttackedEntity) return;
        if (countedAttackTick == lastAttackTick) return;
        countedAttackTick = lastAttackTick;
        if (Math.abs(lastAttackTick - playerAge) <= HIT_WINDOW_TICKS) combo++;
    }

    public void playerHurt() {
        combo = 0;
    }

    public void second(int playerAge) {
        if (lastAttackedEntity != -1 && playerAge - lastAttackTick < IDLE_TICKS) return;
        if (resetOnNextSecond) combo = 0;
        resetOnNextSecond = !resetOnNextSecond;
    }

    public int combo() {
        return combo;
    }

    public void clear() {
        combo = 0;
        resetOnNextSecond = false;
        countedAttackTick = Integer.MIN_VALUE;
        lastAttackedEntity = -1;
        lastAttackTick = Integer.MIN_VALUE;
    }
}
