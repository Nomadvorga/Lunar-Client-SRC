/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.event;

import com.eliotlash.molang.variables.ExecutionContext;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.KeyframeEvent;

public class ParticleKeyFrameEvent<T>
extends KeyframeEvent<T> {
    public final String effect;
    public final String locator;
    public final String script;

    public ParticleKeyFrameEvent(T t2, double d, String string, String string2, String string3, AnimationController animationController, ExecutionContext executionContext) {
        super(t2, d, animationController, executionContext);
        this.effect = string;
        this.locator = string2;
        this.script = string3;
    }
}

