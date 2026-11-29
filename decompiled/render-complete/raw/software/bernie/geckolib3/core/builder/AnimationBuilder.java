/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.builder;

import java.util.ArrayList;
import java.util.List;
import software.bernie.geckolib3.core.builder.RawAnimation;

public class AnimationBuilder {
    private List<RawAnimation> animationList = new ArrayList<RawAnimation>();

    public AnimationBuilder() {
        super();
    }

    public AnimationBuilder addAnimation(String string, Boolean bl) {
        this.animationList.add(new RawAnimation(string, bl));
        return this;
    }

    public AnimationBuilder addAnimation(String string) {
        this.animationList.add(new RawAnimation(string, null));
        return this;
    }

    public AnimationBuilder addRepeatingAnimation(String string, int n) {
        assert (n > 0);
        for (int i = 0; i < n; ++i) {
            this.addAnimation(string, false);
        }
        return this;
    }

    public AnimationBuilder clearAnimations() {
        this.animationList.clear();
        return this;
    }

    public List<RawAnimation> getRawAnimationList() {
        return this.animationList;
    }

    static {
    }
}

