/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.List;
import java.util.UUID;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public void bridge$addToSendQueue(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1);

    public String bridge$getRegisterPacketName();

    public String bridge$getLCChannelName();

    public void bridge$quit();

    public void bridge$transferQuit();

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$getNetworkManager();

    public List<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> bridge$getPlayerInfoMap();

    public List<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> bridge$getSortedPlayerInfoMap();

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$getPlayerInfo(UUID var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=15)
    public byte[] bridge$serializeMessageSignatureCache();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=15)
    public void bridge$deserializeMessageSignatureCache(byte[] var1);

    public String bridge$getServerBrand();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=35)
    default public void bridge$setClientLoaded(boolean bl) {
    }
}

