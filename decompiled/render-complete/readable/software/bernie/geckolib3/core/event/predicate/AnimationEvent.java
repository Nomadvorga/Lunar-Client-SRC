/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.event.predicate;

import java.util.List;
import java.util.stream.Collectors;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.controller.AnimationController;

public class AnimationEvent<T extends IAnimatable> {
    private final T animatable;
    public double animationTick;
    private final float limbSwing;
    private final float limbSwingAmount;
    private final float partialTick;
    private final boolean isMoving;
    private final List<Object> extraData;
    protected AnimationController controller;

    public AnimationEvent(T t2, float f, float f2, float f3, boolean bl, List<Object> list) {
        super();
        this.animatable = t2;
        this.limbSwing = f;
        this.limbSwingAmount = f2;
        this.partialTick = f3;
        this.isMoving = bl;
        this.extraData = list;
    }

    public double getAnimationTick() {
        return this.animationTick;
    }

    public T getAnimatable() {
        return this.animatable;
    }

    public float getLimbSwing() {
        return this.limbSwing;
    }

    public float getLimbSwingAmount() {
        return this.limbSwingAmount;
    }

    public float getPartialTick() {
        return this.partialTick;
    }

    public boolean isMoving() {
        return this.isMoving;
    }

    public AnimationController getController() {
        return this.controller;
    }

    public void setController(AnimationController animationController) {
        this.controller = animationController;
    }

    public List<Object> getExtraData() {
        return this.extraData;
    }

    public <T> List<T> getExtraDataOfType(Class<T> clazz) {
        return this.extraData.stream().filter(object -> clazz.isAssignableFrom(object.getClass())).map(object -> clazz.cast(object)).collect(Collectors.toList());
    }
}

