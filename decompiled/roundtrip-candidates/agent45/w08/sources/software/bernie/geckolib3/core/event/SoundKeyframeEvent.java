/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.event;

import com.eliotlash.molang.variables.ExecutionContext;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.KeyframeEvent;

public class SoundKeyframeEvent<T>
extends KeyframeEvent<T> {
    public final String sound;

    public SoundKeyframeEvent(T t2, double d, String string, AnimationController animationController, ExecutionContext executionContext) {
        super(t2, d, animationController, executionContext);
        this.sound = string;
    }
}

