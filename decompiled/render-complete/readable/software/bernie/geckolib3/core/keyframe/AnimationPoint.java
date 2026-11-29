/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.keyframe;

import com.eliotlash.molang.ast.Evaluatable;
import software.bernie.geckolib3.core.keyframe.KeyFrame;

public class AnimationPoint {
    public final Double currentTick;
    public final Double animationEndTick;
    public final Double animationStartValue;
    public final Double animationEndValue;
    public final KeyFrame<Evaluatable> keyframe;

    public AnimationPoint(KeyFrame<Evaluatable> keyFrame, Double d, Double d2, Double d3, Double d4) {
        super();
        this.keyframe = keyFrame;
        this.currentTick = d;
        this.animationEndTick = d2;
        this.animationStartValue = d3;
        this.animationEndValue = d4;
    }

    public AnimationPoint(KeyFrame<Evaluatable> keyFrame, double d, double d2, float f, double d3) {
        super();
        this.keyframe = keyFrame;
        this.currentTick = d;
        this.animationEndTick = d2;
        this.animationStartValue = f;
        this.animationEndValue = d3;
    }

    public String toString() {
        return "Tick: " + this.currentTick + " | End Tick: " + this.animationEndTick + " | Start Value: " + this.animationStartValue + " | End Value: " + this.animationEndValue;
    }
}

