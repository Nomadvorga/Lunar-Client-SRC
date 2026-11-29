/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.common.emotes;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import mchorse.emoticons.api.animation.model.AnimatorEmoticonsController;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJArmature;

public class Emote {
    public final String name;
    public int duration;
    public boolean looping;
    public String particleEffect;
    public String morph;
    private boolean stopOnMove = false;
    private boolean renderCape = true;
    private boolean renderWings = true;
    private boolean renderBodywear = true;

    public Emote(String string, int n, boolean bl) {
        this(string, n, bl, null);
    }

    public Emote(String string, int n, boolean bl, String string2) {
        super();
        this.name = string;
        this.duration = n;
        this.looping = bl;
        this.particleEffect = string2;
    }

    public Emote withMorph(String string) {
        this.morph = string;
        return this;
    }

    public Emote stopOnMove(boolean bl) {
        this.stopOnMove = bl;
        return this;
    }

    public Emote renderCloak(boolean bl) {
        this.renderCape = bl;
        return this;
    }

    public Emote renderWings(boolean bl) {
        this.renderWings = bl;
        return this;
    }

    public Emote renderBodywear(boolean bl) {
        this.renderBodywear = bl;
        return this;
    }

    public boolean shouldStopOnMove() {
        return this.stopOnMove;
    }

    public boolean shouldRenderCape() {
        return this.renderCape;
    }

    public boolean shouldRenderWings() {
        return this.renderWings;
    }

    public boolean shouldRenderBodywear() {
        return this.renderBodywear;
    }

    public final boolean shouldLimitLoop() {
        return this.loops() > 0;
    }

    public int loops() {
        return -1;
    }

    public void progressAnimation(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, BOBJArmature bOBJArmature, AnimatorEmoticonsController animatorEmoticonsController, int n, float f) {
    }

    public void startAnimation(AnimatorEmoticonsController animatorEmoticonsController) {
    }

    public void stopAnimation(AnimatorEmoticonsController animatorEmoticonsController) {
    }

    public Emote applyMetadata(int n) {
        return this;
    }

    public Emote getDynamicEmote(String string) {
        return this;
    }

    public String getKey() {
        return this.name;
    }

    public float rand(float f) {
        return COIRICIRIIORIRCORHOHICHOHHHRHO.OICRCOCICHHORHRCIRIIORCORRCIRI.nextFloat() * f - f / 2.0f;
    }

    public int getMetadata() {
        return 0;
    }
}

