package dev.lunarmodules.modules.cps;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.LongSupplier;

/** Portable C_02671. Inject one shared instance into consumers of the native listener. */
public final class ClickCounter {
    public enum Action { UP, DOWN }

    /** cancelled is carried through; the source listener never inspects it. */
    public record MouseEvent(int button, int modifiers, Action action, boolean cancelled) {
        public MouseEvent { Objects.requireNonNull(action); }
    }

    public record Input(boolean screenOpen, boolean playerPresent, boolean usingItem) {}

    private final List<Long> left = new ArrayList<>();
    private final List<Long> acceptedLeft = new ArrayList<>();
    private final List<Long> right = new ArrayList<>();

    public void onMouse(MouseEvent event, Input input) {
        onMouse(event, input, System.currentTimeMillis());
    }

    /** Records DOWN only with no screen; filtered left requires a non-using player. */
    public void onMouse(MouseEvent event, Input input, long wallClockMillis) {
        Objects.requireNonNull(event);
        Objects.requireNonNull(input);
        if (!input.screenOpen() && event.action() == Action.DOWN) {
            if (event.button() == 0) {
                left.add(wallClockMillis);
                if (input.playerPresent() && !input.usingItem()) {
                    acceptedLeft.add(wallClockMillis);
                }
            }
            if (event.button() == 1) {
                right.add(wallClockMillis);
            }
        }
    }

    public void onTick() { onTick(System::currentTimeMillis); }

    public void onTick(long wallClockMillis) { onTick(() -> wallClockMillis); }

    /** The predicate obtains wall time for every element, not for every tick. */
    public void onTick(LongSupplier wallClock) {
        left.removeIf(timestamp -> timestamp < wallClock.getAsLong() - 1000L);
        acceptedLeft.removeIf(timestamp -> timestamp < wallClock.getAsLong() - 1000L);
        right.removeIf(timestamp -> timestamp < wallClock.getAsLong() - 1000L);
    }

    public int left(boolean ignoreCancelledClicks) {
        return ignoreCancelledClicks ? acceptedLeft.size() : left.size();
    }

    public int acceptedLeft() { return acceptedLeft.size(); }
    public int right() { return right.size(); }
    public int count(boolean leftButton, boolean ignoreCancelledClicks) {
        return leftButton ? left(ignoreCancelledClicks) : right();
    }

    /** m_12345 clears only the unfiltered left list. */
    public void clearLeft() { left.clear(); }
    public void clearRight() { right.clear(); }
}
