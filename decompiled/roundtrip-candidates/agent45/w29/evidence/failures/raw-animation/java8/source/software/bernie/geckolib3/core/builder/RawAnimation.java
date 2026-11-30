/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.builder;

import java.util.Objects;

public class RawAnimation {
    public String animationName;
    public Boolean loop;

    public RawAnimation(String string, Boolean bl) {
        super();
        this.animationName = string;
        this.loop = bl;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof RawAnimation)) {
            return false;
        }
        RawAnimation rawAnimation = (RawAnimation)object;
        return rawAnimation.loop == this.loop && rawAnimation.animationName.equals(this.animationName);
    }

    public int hashCode() {
        return Objects.hash(this.animationName, this.loop);
    }
}

