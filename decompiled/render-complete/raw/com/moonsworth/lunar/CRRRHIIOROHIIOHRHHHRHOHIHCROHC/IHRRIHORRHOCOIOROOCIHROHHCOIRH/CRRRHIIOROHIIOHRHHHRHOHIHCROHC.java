/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import java.net.SocketAddress;
import org.jetbrains.annotations.Nullable;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getClientPacketListener();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=22)
    default public HRIIORRRCCIIHRRIOHOHHIHROCIOHI bridge$getClientboundProtocolInfo() {
        return null;
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=22)
    default public HRIIORRRCCIIHRRIOHOHHIHROCIOHI bridge$getServerboundProtocolInfo() {
        return null;
    }

    @Nullable
    public String bridge$getEnteredHostName();

    public void bridge$setEnteredHostName(String var1);

    public SocketAddress bridge$getRemoteAddress();

    public void bridge$channelInactive();
}

