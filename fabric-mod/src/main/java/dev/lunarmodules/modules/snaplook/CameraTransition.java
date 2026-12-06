package dev.lunarmodules.modules.snaplook;

import java.util.Objects;
import java.util.function.LongSupplier;

/** Independent copy of the shared original helper; a combined client must share one instance. */
public final class CameraTransition implements SnaplookModule.Transition {
    public static final long DURATION_MILLIS = 650L;
    private final LongSupplier clock;
    private long startTime;
    private boolean active = true;
    private float pausedValue;
    private long pausedElapsed;
    private boolean reversed;
    private long durationMillis = DURATION_MILLIS;
    private boolean repeatForever;
    private int repeatLimit = 1;
    private int repeatCount = 1;
    public CameraTransition(LongSupplier milliseconds) { clock = Objects.requireNonNull(milliseconds); }
    @Override public void start() { startTime = clock.getAsLong(); active = true; }
    public void startElapsed(long elapsed) { startTime = clock.getAsLong() - elapsed; active = true; }
    @Override public void stop() { startTime = 0L; repeatCount = 1; active = false; }
    public boolean isStarted() { return startTime != 0L; }
    public boolean isActive() { return active; }
    public long startTime() { return startTime; }
    public boolean isAnimating() { return startTime != 0L && remaining() > 0L; }
    private long remaining() { return startTime + durationMillis - clock.getAsLong(); }
    public boolean isFinished() { return remaining() <= 0L && active; }
    private float eased() {
        float progress = (float) (durationMillis - remaining()) / (float) durationMillis;
        if (reversed) progress = 1.0F - progress;
        return (float) (progress >= 1.0F ? 1.0 : 1.0 - Math.pow(2.0, -10.0F * progress));
    }
    public float value() {
        if (startTime == 0L) return 0.0F;
        if (!isFinished()) return active ? eased() : pausedValue;
        if (repeatForever || repeatLimit >= 1 && repeatCount < repeatLimit) {
            start();
            repeatCount++;
        }
        return reversed ? 0.0F : 1.0F;
    }
    public void pause() { active = false; pausedValue = eased(); pausedElapsed = clock.getAsLong() - startTime; }
    public void resume() { startTime = clock.getAsLong() - pausedElapsed; active = true; }
    public void setReversed(boolean value) { reversed = value; }
    public boolean isReversed() { return reversed; }
    public void repeatForever() { repeatForever = true; }
    public void setRepeatLimit(int value) { repeatLimit = value; }
    public int repeatCount() { return repeatCount; }
    public long durationMillis() { return durationMillis; }
    public void setDurationMillis(long value) { durationMillis = value; }
    public long remainingMillis() {
        long value = active ? remaining() : clock.getAsLong() - pausedElapsed + durationMillis - clock.getAsLong();
        return Math.min(durationMillis, Math.max(0L, value));
    }
    public long elapsedMillis() { return durationMillis - remainingMillis(); }
}
