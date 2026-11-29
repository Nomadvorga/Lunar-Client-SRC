/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.UUID;
import net.kyori.adventure.text.Component;

public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public GameProfile bridge$getGameProfile();

    public UUID bridge$getProfileTextureId();

    public int bridge$getLatency();

    public Component bridge$getDisplayName();

    public boolean bridge$hasMismatchedId();

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public HHHIHHHCCHIORIOORIHOICHOORCOOR bridge$getLocationSkin();

    public Component bridge$formatName();
}

