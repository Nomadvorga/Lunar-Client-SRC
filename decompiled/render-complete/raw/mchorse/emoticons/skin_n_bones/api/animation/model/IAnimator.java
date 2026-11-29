/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.skin_n_bones.api.animation.model;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import mchorse.emoticons.skin_n_bones.api.animation.model.ActionPlayback;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJArmature;

public interface IAnimator {
    public void refresh();

    public void setEmote(ActionPlayback var1);

    public void update(RRHICHRIRRRCORIIIOICHIOIROCCRO var1);

    public void applyActions(BOBJArmature var1, float var2);
}

