/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.easing;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.DoubleStream;
import software.bernie.geckolib3.core.easing.EasingType;
import software.bernie.geckolib3.core.util.Memoizer;

public class EasingManager {
    static Function<Double, Double> quart = EasingManager.poly(4.0);
    static Function<Double, Double> quint = EasingManager.poly(5.0);
    static Function<EasingFunctionArgs, Function<Double, Double>> getEasingFunction = Memoizer.memoize(EasingManager::getEasingFuncImpl);

    public EasingManager() {
        super();
    }

    public static double ease(double d, EasingType easingType, List<Double> list) {
        Double d2 = list == null || list.size() < 1 ? null : list.get(0);
        return getEasingFunction.apply(new EasingFunctionArgs(easingType, d2)).apply(d);
    }

    static Function<Double, Double> getEasingFuncImpl(EasingFunctionArgs easingFunctionArgs) {
        switch (easingFunctionArgs.easingType) {
            default: {
                return EasingManager.in(EasingManager::linear);
            }
            case Step: {
                return EasingManager.in(EasingManager.step(easingFunctionArgs.arg0));
            }
            case EaseInSine: {
                return EasingManager.in(EasingManager::sin);
            }
            case EaseOutSine: {
                return EasingManager.out(EasingManager::sin);
            }
            case EaseInOutSine: {
                return EasingManager.inOut(EasingManager::sin);
            }
            case EaseInQuad: {
                return EasingManager.in(EasingManager::quad);
            }
            case EaseOutQuad: {
                return EasingManager.out(EasingManager::quad);
            }
            case EaseInOutQuad: {
                return EasingManager.inOut(EasingManager::quad);
            }
            case EaseInCubic: {
                return EasingManager.in(EasingManager::cubic);
            }
            case EaseOutCubic: {
                return EasingManager.out(EasingManager::cubic);
            }
            case EaseInOutCubic: {
                return EasingManager.inOut(EasingManager::cubic);
            }
            case EaseInExpo: {
                return EasingManager.in(EasingManager::exp);
            }
            case EaseOutExpo: {
                return EasingManager.out(EasingManager::exp);
            }
            case EaseInOutExpo: {
                return EasingManager.inOut(EasingManager::exp);
            }
            case EaseInCirc: {
                return EasingManager.in(EasingManager::circle);
            }
            case EaseOutCirc: {
                return EasingManager.out(EasingManager::circle);
            }
            case EaseInOutCirc: {
                return EasingManager.inOut(EasingManager::circle);
            }
            case EaseInQuart: {
                return EasingManager.in(quart);
            }
            case EaseOutQuart: {
                return EasingManager.out(quart);
            }
            case EaseInOutQuart: {
                return EasingManager.inOut(quart);
            }
            case EaseInQuint: {
                return EasingManager.in(quint);
            }
            case EaseOutQuint: {
                return EasingManager.out(quint);
            }
            case EaseInOutQuint: {
                return EasingManager.inOut(quint);
            }
            case EaseInBack: {
                return EasingManager.in(EasingManager.back(easingFunctionArgs.arg0));
            }
            case EaseOutBack: {
                return EasingManager.out(EasingManager.back(easingFunctionArgs.arg0));
            }
            case EaseInOutBack: {
                return EasingManager.inOut(EasingManager.back(easingFunctionArgs.arg0));
            }
            case EaseInElastic: {
                return EasingManager.in(EasingManager.elastic(easingFunctionArgs.arg0));
            }
            case EaseOutElastic: {
                return EasingManager.out(EasingManager.elastic(easingFunctionArgs.arg0));
            }
            case EaseInOutElastic: {
                return EasingManager.inOut(EasingManager.elastic(easingFunctionArgs.arg0));
            }
            case EaseInBounce: {
                return EasingManager.in(EasingManager.bounce(easingFunctionArgs.arg0));
            }
            case EaseOutBounce: {
                return EasingManager.out(EasingManager.bounce(easingFunctionArgs.arg0));
            }
            case EaseInOutBounce: 
        }
        return EasingManager.inOut(EasingManager.bounce(easingFunctionArgs.arg0));
    }

    static Function<Double, Double> in(Function<Double, Double> function) {
        return function;
    }

    static Function<Double, Double> out(Function<Double, Double> function) {
        return d -> 1.0 - (Double)function.apply(1.0 - d);
    }

    static Function<Double, Double> inOut(Function<Double, Double> function) {
        return d -> {
            if (d < 0.5) {
                return (Double)function.apply(d * 2.0) / 2.0;
            }
            return 1.0 - (Double)function.apply((1.0 - d) * 2.0) / 2.0;
        };
    }

    static Function<Double, Double> step0() {
        return d -> d > 0.0 ? 1.0 : 0.0;
    }

    static Function<Double, Double> step1() {
        return d -> d >= 1.0 ? 1.0 : 0.0;
    }

    static double linear(double d) {
        return d;
    }

    static double quad(double d) {
        return d * d;
    }

    static double cubic(double d) {
        return d * d * d;
    }

    static Function<Double, Double> poly(double d) {
        return d2 -> Math.pow(d2, d);
    }

    static double sin(double d) {
        return 1.0 - Math.cos((float)(d * Math.PI / 2.0));
    }

    static double circle(double d) {
        return 1.0 - Math.sqrt(1.0 - d * d);
    }

    static double exp(double d) {
        return Math.pow(2.0, 10.0 * (d - 1.0));
    }

    static Function<Double, Double> elastic(Double d) {
        double d3 = (d == null ? 1.0 : d) * Math.PI;
        return d2 -> 1.0 - Math.pow(Math.cos((float)(d2 * Math.PI / 2.0)), 3.0) * Math.cos((float)(d2 * d3));
    }

    static Function<Double, Double> back(Double d) {
        double d3 = d == null ? 1.70158 : d * 1.70158;
        return d2 -> d2 * d2 * ((d3 + 1.0) * d2 - d3);
    }

    public static Function<Double, Double> bounce(Double d3) {
        double d4 = d3 == null ? 0.5 : d3;
        Function<Double, Double> function = d -> 7.5625 * d * d;
        Function<Double, Double> function2 = d2 -> 30.25 * d4 * Math.pow(d2 - 0.5454545454545454, 2.0) + 1.0 - d4;
        Function<Double, Double> function3 = d2 -> 121.0 * d4 * d4 * Math.pow(d2 - 0.8181818181818182, 2.0) + 1.0 - d4 * d4;
        Function<Double, Double> function4 = d2 -> 484.0 * d4 * d4 * d4 * Math.pow(d2 - 0.9545454545454546, 2.0) + 1.0 - d4 * d4 * d4;
        return d -> EasingManager.min((Double)function.apply((Double)d), (Double)function2.apply((Double)d), (Double)function3.apply((Double)d), (Double)function4.apply((Double)d));
    }

    static Function<Double, Double> step(Double d2) {
        int n = d2 != null ? d2.intValue() : 2;
        double[] dArray = EasingManager.stepRange(n);
        return d -> dArray[EasingManager.findIntervalBorderIndex(d, dArray, false)];
    }

    static double min(double d, double d2, double d3, double d4) {
        return Math.min(Math.min(d, d2), Math.min(d3, d4));
    }

    static int findIntervalBorderIndex(double d, double[] dArray, boolean bl) {
        if (d < dArray[0]) {
            return 0;
        }
        if (d > dArray[dArray.length - 1]) {
            return dArray.length - 1;
        }
        int n = 0;
        int n2 = 0;
        int n3 = dArray.length - 1;
        while (n3 - n2 != 1) {
            n = n2 + (n3 - n2) / 2;
            if (d >= dArray[n]) {
                n2 = n;
                continue;
            }
            n3 = n;
        }
        return bl ? n3 : n2;
    }

    static double[] stepRange(int n) {
        double d = 1.0;
        if (n < 2) {
            throw new IllegalArgumentException("steps must be > 2, got:" + n);
        }
        double d2 = 1.0 / (double)n;
        AtomicInteger atomicInteger = new AtomicInteger();
        return DoubleStream.generate(() -> (double)atomicInteger.getAndIncrement() * d2).limit(n).toArray();
    }

    static {
    }

    static class EasingFunctionArgs {
        public final EasingType easingType;
        public final Double arg0;

        public EasingFunctionArgs(EasingType easingType, Double d) {
            super();
            this.easingType = easingType;
            this.arg0 = d;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            EasingFunctionArgs easingFunctionArgs = (EasingFunctionArgs)object;
            return this.easingType == easingFunctionArgs.easingType && Objects.equals(this.arg0, easingFunctionArgs.arg0);
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.easingType, this.arg0});
        }
    }
}

