/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.common.emotes;

import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import mchorse.emoticons.api.animation.model.AnimatorEmoticonsController;
import mchorse.emoticons.common.emotes.Emote;

public class CoinflipEmote
extends Emote {
    public String suffix = "";

    public CoinflipEmote(String string, int n, boolean bl) {
        super(string, n, bl);
    }

    public CoinflipEmote(String string, int n, boolean bl, String string2) {
        super(string, n, bl);
        this.suffix = string2;
    }

    @Override
    public Emote applyMetadata(int n) {
        return this.getDynamicEmote(n == 1 ? "heads" : "tails");
    }

    @Override
    public Emote getDynamicEmote(String string) {
        return new CoinflipEmote(this.name, this.duration, this.looping, string);
    }

    @Override
    public String getKey() {
        return this.name + (String)(this.suffix.isEmpty() ? "" : ":" + this.suffix);
    }

    @Override
    public void startAnimation(AnimatorEmoticonsController animatorEmoticonsController) {
        boolean bl;
        animatorEmoticonsController.userConfig.meshes.get((Object)"tone_coin").visible = true;
        animatorEmoticonsController.userConfig.meshes.get((Object)"coin_heads").visible = bl = this.suffix.equals("heads");
        animatorEmoticonsController.userConfig.meshes.get((Object)"coin_tails").visible = !bl;
    }

    @Override
    public void stopAnimation(AnimatorEmoticonsController animatorEmoticonsController) {
        animatorEmoticonsController.userConfig.meshes.get((Object)"coin_heads").visible = false;
        animatorEmoticonsController.userConfig.meshes.get((Object)"coin_tails").visible = false;
        animatorEmoticonsController.userConfig.meshes.get((Object)"tone_coin").visible = false;
    }

    @Override
    public int getMetadata() {
        return COIRICIRIIORIRCORHOHICHOHHHRHO.OICRCOCICHHORHRCIRIIORCORRCIRI.nextInt(2) + 1;
    }
}

