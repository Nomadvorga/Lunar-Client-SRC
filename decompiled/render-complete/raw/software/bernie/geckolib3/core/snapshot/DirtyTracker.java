/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.snapshot;

import software.bernie.geckolib3.core.processor.IBone;

public class DirtyTracker {
    public IBone model;
    public boolean hasScaleChanged;
    public boolean hasPositionChanged;
    public boolean hasRotationChanged;

    public DirtyTracker(boolean bl, boolean bl2, boolean bl3, IBone iBone) {
        super();
        this.hasScaleChanged = bl;
        this.hasPositionChanged = bl2;
        this.hasRotationChanged = bl3;
        this.model = iBone;
    }
}

