package dev.lunarmodules.modules.keystrokes;

/** C_03383/85/86, with the clock passed explicitly for deterministic replay. */
public final class KeyTimer {
    public enum Kind { HALF("half"), FULL("complete"), SYNCED("synced");
        public final String id;
        Kind(String id) { this.id = id; }
    }
    private final Kind kind;
    private final long duration;
    private long start;
    private double offset;
    private boolean pressed;
    public KeyTimer(Kind kind, double seconds, long nowNanos) {
        this.kind = kind;
        duration = (long)(seconds * 1.0e9);
        // The synced timer's original start field is zero until its first transition.
        start = kind == Kind.SYNCED ? 0 : nowNanos;
    }
    public void press(long now) {
        if (kind == Kind.SYNCED) { offset = value(now); pressed = true; start = now; }
    }
    public void release(long now) {
        if (kind == Kind.SYNCED) { offset = 1.0 + (1.0f - value(now)); pressed = false; start = now; }
    }
    public float phase(long now) {
        double elapsed = (double)(now - start) / duration;
        if (kind == Kind.HALF) return clamp((float)elapsed, 0, 1);
        double phase = elapsed * 2 + (kind == Kind.SYNCED ? offset : 0);
        if (kind == Kind.SYNCED && phase > 1 && pressed) return 1;
        return kind == Kind.FULL ? clamp((float)phase, 0, 2) : phase > 2 ? 2 : (float)phase;
    }
    public float value(long now) { float value = phase(now); return value > 1 ? 2 - value : value; }
    public boolean done(long now) { return kind == Kind.HALF ? value(now) == 1 : phase(now) == 2; }
    static float clamp(float value, float min, float max) { return Math.max(min, Math.min(max, value)); }
}
