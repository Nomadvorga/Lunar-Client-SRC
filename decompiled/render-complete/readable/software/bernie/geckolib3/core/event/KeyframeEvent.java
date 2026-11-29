/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.event;

import com.eliotlash.molang.variables.ExecutionContext;
import software.bernie.geckolib3.core.controller.AnimationController;

public abstract class KeyframeEvent<T> {
    private final T entity;
    private final double animationTick;
    private final AnimationController controller;
    private final ExecutionContext context;

    public KeyframeEvent(T t2, double d, AnimationController animationController, ExecutionContext executionContext) {
        super();
        this.entity = t2;
        this.animationTick = d;
        this.controller = animationController;
        this.context = executionContext;
    }

    public double getAnimationTick() {
        return this.animationTick;
    }

    public T getEntity() {
        return this.entity;
    }

    public AnimationController getController() {
        return this.controller;
    }

    public ExecutionContext getExecutionContext() {
        return this.context;
    }
}

