package dev.renderhud.core;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Lunar's click counter: press timestamps from the last second for left clicks, left clicks
 * made while not using an item, and right clicks. Only presses outside screens are recorded.
 */
public final class CpsTracker {
    private static final long WINDOW_MILLIS = 1000L;

    private final Deque<Long> left = new ArrayDeque<>();
    private final Deque<Long> leftWithoutItemUse = new ArrayDeque<>();
    private final Deque<Long> right = new ArrayDeque<>();

    public synchronized void press(int button, boolean usingItem, long nowMillis) {
        if (button == 0) {
            left.addLast(nowMillis);
            if (!usingItem) leftWithoutItemUse.addLast(nowMillis);
        } else if (button == 1) {
            right.addLast(nowMillis);
        }
    }

    /** Drops presses older than one second; Lunar runs this every client tick. */
    public synchronized void prune(long nowMillis) {
        long cutoff = nowMillis - WINDOW_MILLIS;
        prune(left, cutoff);
        prune(leftWithoutItemUse, cutoff);
        prune(right, cutoff);
    }

    public synchronized int left(boolean ignoreCancelledClicks) {
        return ignoreCancelledClicks ? leftWithoutItemUse.size() : left.size();
    }

    public synchronized int right() {
        return right.size();
    }

    public synchronized void clearRight() {
        right.clear();
    }

    private static void prune(Deque<Long> clicks, long cutoff) {
        while (!clicks.isEmpty() && clicks.peekFirst() < cutoff) clicks.removeFirst();
    }
}
