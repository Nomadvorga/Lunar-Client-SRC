/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CICIOCIOOCROCIORCRHOHHRRIOOHHI;

import com.moonsworth.lunar.client.CICIOCIOOCROCIORCRHOHHRRIOOHHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.CICIOCIOOCROCIORCRHOHHRRIOOHHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.Optional;

@FunctionalInterface
public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public static final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC SYSTEM = cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> {
        try {
            InetAddress inetAddress = InetAddress.getByName(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getHost());
            return Optional.of(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new InetSocketAddress(inetAddress, cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getPort())));
        }
        catch (UnknownHostException unknownHostException) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Object)"Couldn't resolve server %s address", cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getHost(), unknownHostException);
            return Optional.empty();
        }
    };

    public Optional<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> resolve(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1);

    static {
    }
}

