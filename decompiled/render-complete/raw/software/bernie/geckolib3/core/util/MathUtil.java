/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.util;

import java.util.List;
import java.util.function.Function;
import software.bernie.geckolib3.core.easing.EasingManager;
import software.bernie.geckolib3.core.easing.EasingType;
import software.bernie.geckolib3.core.keyframe.AnimationPoint;

public class MathUtil {
    public MathUtil() {
        super();
    }

    public static float lerpValues(AnimationPoint animationPoint, EasingType easingType, Function<Double, Double> function, List<Double> list) {
        List<Double> list2;
        if (animationPoint.currentTick >= animationPoint.animationEndTick) {
            return animationPoint.animationEndValue.floatValue();
        }
        if (animationPoint.currentTick == 0.0 && animationPoint.animationEndTick == 0.0) {
            return animationPoint.animationEndValue.floatValue();
        }
        if (easingType == EasingType.CUSTOM && function != null) {
            return MathUtil.lerpValues(function.apply(animationPoint.currentTick / animationPoint.animationEndTick), animationPoint.animationStartValue, animationPoint.animationEndValue);
        }
        if (easingType == EasingType.NONE && animationPoint.keyframe != null) {
            easingType = animationPoint.keyframe.easingType;
        }
        List<Double> list3 = list2 = animationPoint.keyframe == null ? null : animationPoint.keyframe.easingArgs;
        if (list != null) {
            list2 = list;
        }
        double d = EasingManager.ease(animationPoint.currentTick / animationPoint.animationEndTick, easingType, list2);
        return MathUtil.lerpValues(d, animationPoint.animationStartValue, animationPoint.animationEndValue);
    }

    public static float lerpValues(double d, double d2, double d3) {
        return (float)MathUtil.lerp(d, d2, d3);
    }

    public static double lerp(double d, double d2, double d3) {
        return d2 + d * (d3 - d2);
    }
}

