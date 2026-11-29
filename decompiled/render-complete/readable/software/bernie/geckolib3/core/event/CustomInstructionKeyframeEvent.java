/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.event;

import com.eliotlash.molang.ast.Evaluatable;
import com.eliotlash.molang.variables.ExecutionContext;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.KeyframeEvent;

public class CustomInstructionKeyframeEvent<T>
extends KeyframeEvent<T> {
    public final Evaluatable molang;

    public CustomInstructionKeyframeEvent(T t2, double d, Evaluatable evaluatable, AnimationController animationController, ExecutionContext executionContext) {
        super(t2, d, animationController, executionContext);
        this.molang = evaluatable;
    }
}

