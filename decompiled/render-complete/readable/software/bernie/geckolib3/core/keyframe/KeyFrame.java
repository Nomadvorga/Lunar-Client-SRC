/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.keyframe;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import software.bernie.geckolib3.core.easing.EasingType;

public class KeyFrame<T> {
    private Double length;
    private T startValue;
    private T endValue;
    public EasingType easingType = EasingType.Linear;
    public List<Double> easingArgs = new ArrayList<Double>();

    public KeyFrame(Double d, T t2, T t3) {
        super();
        this.length = d;
        this.startValue = t2;
        this.endValue = t3;
    }

    public KeyFrame(Double d, T t2, T t3, EasingType easingType) {
        super();
        this.length = d;
        this.startValue = t2;
        this.endValue = t3;
        this.easingType = easingType;
    }

    public KeyFrame(Double d, T t2, T t3, EasingType easingType, List<Double> list) {
        super();
        this.length = d;
        this.startValue = t2;
        this.endValue = t3;
        this.easingType = easingType;
        this.easingArgs = list;
    }

    public Double getLength() {
        return this.length;
    }

    public void setLength(Double d) {
        this.length = d;
    }

    public T getStartValue() {
        return this.startValue;
    }

    public void setStartValue(T t2) {
        this.startValue = t2;
    }

    public T getEndValue() {
        return this.endValue;
    }

    public void setEndValue(T t2) {
        this.endValue = t2;
    }

    public int hashCode() {
        return Objects.hash(this.length, this.startValue, this.endValue);
    }

    public boolean equals(Object object) {
        return object instanceof KeyFrame && this.hashCode() == object.hashCode();
    }
}

