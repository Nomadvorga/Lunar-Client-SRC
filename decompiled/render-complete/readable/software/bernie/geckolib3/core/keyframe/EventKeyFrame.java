/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.keyframe;

public class EventKeyFrame<T> {
    private T eventData;
    private Double startTick;

    public EventKeyFrame(Double d, T t2) {
        super();
        this.startTick = d;
        this.eventData = t2;
    }

    public T getEventData() {
        return this.eventData;
    }

    public Double getStartTick() {
        return this.startTick;
    }
}

