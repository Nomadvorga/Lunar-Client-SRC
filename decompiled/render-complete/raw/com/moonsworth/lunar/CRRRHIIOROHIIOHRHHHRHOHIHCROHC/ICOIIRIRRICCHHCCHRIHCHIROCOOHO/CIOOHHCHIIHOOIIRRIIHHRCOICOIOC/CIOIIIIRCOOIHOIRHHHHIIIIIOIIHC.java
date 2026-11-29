/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.util.Set;

public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public void bridge$playSound(HHHIHHHCCHIORIOORIHOICHOORCOOR var1, boolean var2, float var3);

    public void bridge$playSound(HHHIHHHCCHIORIOORIHOICHOORCOOR var1);

    public void bridge$play(HHHIHHHCCHIORIOORIHOICHOORCOOR var1, ICOIIRIRRICCHHCCHRIHCHIROCOOHO var2, float var3, float var4, boolean var5, int var6, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var7, double var8, double var10, double var12);

    public void bridge$playLunarMusic(HHHIHHHCCHIORIOORIHOICHOORCOOR var1);

    public void bridge$stopPlayingLunarMusic();

    public void bridge$setLunarMusicVolume(float var1);

    default public Object CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, float f, boolean bl) {
        return this.bridge$playMp3FromURL(string, f, bl, true);
    }

    public Object bridge$playMp3FromURL(String var1, float var2, boolean var3, boolean var4);

    public boolean bridge$isSoundPlaying(Object var1);

    public void bridge$destroySound(Object var1);

    public void bridge$setVolume(Object var1, float var2);

    public void bridge$setSoundLocation(Object var1, double var2, double var4, double var6);

    public Set<HHHIHHHCCHIORIOORIHOICHOORCOOR> bridge$getAllRegisteredSounds();

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$getSoundEngine();

    public void bridge$reload();

    public boolean bridge$shouldIgnoreVolumeSettings();

    public int bridge$getPlayingSoundCount();

    public String bridge$getDebugString();
}

