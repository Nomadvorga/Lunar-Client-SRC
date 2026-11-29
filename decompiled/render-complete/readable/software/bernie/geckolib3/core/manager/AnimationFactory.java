/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.manager;

import java.util.HashMap;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.manager.AnimationData;

public class AnimationFactory {
    private final IAnimatable animatable;
    private HashMap<Integer, AnimationData> animationDataMap = new HashMap();

    public AnimationFactory(IAnimatable iAnimatable) {
        super();
        this.animatable = iAnimatable;
    }

    public AnimationData getOrCreateAnimationData(Integer n) {
        if (!this.animationDataMap.containsKey(n)) {
            AnimationData animationData = new AnimationData();
            this.animatable.registerControllers(animationData);
            this.animationDataMap.put(n, animationData);
        }
        return this.animationDataMap.get(n);
    }
}

