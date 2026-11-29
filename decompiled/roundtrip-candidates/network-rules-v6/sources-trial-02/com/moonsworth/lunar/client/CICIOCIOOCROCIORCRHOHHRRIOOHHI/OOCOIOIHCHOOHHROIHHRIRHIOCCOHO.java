/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CICIOCIOOCROCIORCRHOHHRRIOOHHI;

import java.net.InetSocketAddress;

public interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public String HCRROHRIORRIHCOOCRHORHCHIIRIIR();

    public String RIOCIIORIIIRHCRHHORHOCHCHHICIC();

    public int getPort();

    public InetSocketAddress RHOHRROOOIHRRIROHOHHICHRRICCCH();

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(final InetSocketAddress inetSocketAddress) {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(){

            @Override
            public String HCRROHRIORRIHCOOCRHORHCHIIRIIR() {
                return inetSocketAddress.getAddress().getHostName();
            }

            @Override
            public String RIOCIIORIIIRHCRHHORHOCHCHHICIC() {
                return inetSocketAddress.getAddress().getHostAddress();
            }

            @Override
            public int getPort() {
                return inetSocketAddress.getPort();
            }

            @Override
            public InetSocketAddress RHOHRROOOIHRRIROHOHHICHRRICCCH() {
                return inetSocketAddress;
            }
        };
    }
}

