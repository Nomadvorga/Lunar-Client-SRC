/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2FloatArrayMap
 *  it.unimi.dsi.fastutil.objects.Object2FloatMap
 */
package mchorse.emoticons.common.emotes;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import it.unimi.dsi.fastutil.objects.Object2FloatArrayMap;
import it.unimi.dsi.fastutil.objects.Object2FloatMap;
import mchorse.emoticons.api.animation.model.AnimatorEmoticonsController;
import mchorse.emoticons.common.emotes.Emote;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJArmature;

public class ScriptedEmote
extends Emote {
    private final Object2FloatMap<String> meshMap = new Object2FloatArrayMap();

    public ScriptedEmote(String string, int n, boolean bl, String string2) {
        super(string, n, bl, string2);
    }

    @Override
    public void progressAnimation(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, BOBJArmature bOBJArmature, AnimatorEmoticonsController animatorEmoticonsController, int n, float f) {
        this.meshMap.object2FloatEntrySet().forEach(entry -> {
            AnimationMeshConfig animationMeshConfig;
            if ((float)n >= entry.getFloatValue() && (animationMeshConfig = animatorEmoticonsController.userConfig.meshes.get(entry.getKey())) != null) {
                animationMeshConfig.visible = true;
            }
        });
    }

    @Override
    public void startAnimation(AnimatorEmoticonsController animatorEmoticonsController) {
        this.meshMap.keySet().forEach(string -> {
            AnimationMeshConfig animationMeshConfig = animatorEmoticonsController.userConfig.meshes.get(string);
            if (animationMeshConfig != null) {
                animationMeshConfig.visible = false;
            }
        });
    }

    @Override
    public void stopAnimation(AnimatorEmoticonsController animatorEmoticonsController) {
        this.meshMap.keySet().forEach(string -> {
            AnimationMeshConfig animationMeshConfig = animatorEmoticonsController.userConfig.meshes.get(string);
            if (animationMeshConfig != null) {
                animationMeshConfig.visible = false;
            }
        });
    }

    public void addMesh(String string, float f) {
        this.meshMap.put((Object)string, f);
    }
}

