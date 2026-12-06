package dev.lunarmodules.modules.onesevenvisuals;

/** Persistent C_03151; source starts every float (including baseline) at zero. */
public final class SneakAnimation {
    public record EyeInput(float eyeHeight, float sourceM25001, boolean sneakKey, boolean sneaking,
                           boolean canEnterStandingPose, float timerPartialTicks) {}
    public record EyeResult(boolean changed, float height) {}
    public record State(float baseline, float lastEye, int stableFrames, float target, float previous, float height, boolean key) {}
    private final int version;
    private float speed = 1.0F, baseline, lastEye, target, previous, height;
    private int stableFrames;
    private boolean key;
    public SneakAnimation(int version) { this.version = version; }
    public void speedChanged(float value) { speed = value; }
    public State state() { return new State(baseline, lastEye, stableFrames, target, previous, height, key); }
    public void tick(float sourceModernAnimationSpeed) {
        previous = height;
        if (height != target) {
            float delta = target - height;
            float factor = key ? 1.0F : (version > 5 ? 0.5F : 0.6F);
            float effective = Math.max(0.1F, speed);
            if (version > 5) effective *= Math.max(0.1F, sourceModernAnimationSpeed);
            height = height + delta * factor * effective;
            if (previous > height && height < target || height > previous && height > target) height = target;
        }
    }
    public EyeResult eyeHeight(EyeInput i, boolean animation, boolean eyeHeightOption) {
        if (!animation) return new EyeResult(false, i.eyeHeight());
        key = i.sneakKey();
        if (stableFrames >= 5 && !key && !i.sneaking()) baseline = i.eyeHeight();
        if (lastEye == i.eyeHeight()) stableFrames++;
        else { lastEye = i.eyeHeight(); stableFrames = 0; }
        if (key) {
            float reduction = version > 5 && eyeHeightOption ? 0.09F : i.sourceM25001();
            target = baseline - reduction;
        } else target = baseline;
        if (version <= 5 || i.canEnterStandingPose()) {
            float value = height;
            if (version <= 5) value = previous + (height - previous) * i.timerPartialTicks();
            return new EyeResult(true, value);
        }
        return new EyeResult(false, i.eyeHeight());
    }
}
