/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.common.emotes;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import mchorse.emoticons.api.animation.model.AnimatorEmoticonsController;
import mchorse.emoticons.common.emotes.Emote;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJArmature;

public class RockPaperScissorsEmote
extends Emote {
    public String suffix = "";

    public RockPaperScissorsEmote(String string, int n, boolean bl) {
        super(string, n, bl);
    }

    public RockPaperScissorsEmote(String string, int n, boolean bl, String string2) {
        super(string, n, bl);
        this.suffix = string2;
    }

    @Override
    public Emote applyMetadata(int n) {
        String string = switch (n) {
            case 1 -> "rock";
            case 2 -> "paper";
            default -> "scissors";
        };
        return this.getDynamicEmote(string);
    }

    @Override
    public Emote getDynamicEmote(String string) {
        return new RockPaperScissorsEmote(this.name, this.duration, this.looping, string);
    }

    @Override
    public String getKey() {
        return this.name + (String)(this.suffix.isEmpty() ? "" : ":" + this.suffix);
    }

    private static void setMeshVisible(AnimatorEmoticonsController animatorEmoticonsController, String string, boolean bl) {
        AnimationMeshConfig animationMeshConfig = animatorEmoticonsController.userConfig.meshes.get(string);
        if (animationMeshConfig != null) {
            animationMeshConfig.visible = bl;
        }
    }

    @Override
    public void progressAnimation(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, BOBJArmature bOBJArmature, AnimatorEmoticonsController animatorEmoticonsController, int n, float f) {
        if (n >= 1) {
            RockPaperScissorsEmote.setMeshVisible(animatorEmoticonsController, "rps_rock", this.suffix.equals("rock"));
            RockPaperScissorsEmote.setMeshVisible(animatorEmoticonsController, "rps_paper", this.suffix.equals("paper"));
            RockPaperScissorsEmote.setMeshVisible(animatorEmoticonsController, "rps_scissors", this.suffix.equals("scissors"));
        }
    }

    @Override
    public void startAnimation(AnimatorEmoticonsController animatorEmoticonsController) {
        RockPaperScissorsEmote.setMeshVisible(animatorEmoticonsController, "rps_rock", false);
        RockPaperScissorsEmote.setMeshVisible(animatorEmoticonsController, "rps_paper", false);
        RockPaperScissorsEmote.setMeshVisible(animatorEmoticonsController, "rps_scissors", false);
    }

    @Override
    public void stopAnimation(AnimatorEmoticonsController animatorEmoticonsController) {
        RockPaperScissorsEmote.setMeshVisible(animatorEmoticonsController, "rps_rock", false);
        RockPaperScissorsEmote.setMeshVisible(animatorEmoticonsController, "rps_paper", false);
        RockPaperScissorsEmote.setMeshVisible(animatorEmoticonsController, "rps_scissors", false);
    }

    @Override
    public int getMetadata() {
        return COIRICIRIIORIRCORHOHICHOHHHRHO.OICRCOCICHHORHRCIRIIORCORRCIRI.nextInt(3) + 1;
    }
}

