/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.net.HostAndPort
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CICIOCIOOCROCIORCRHOHHRRIOOHHI;

import com.google.common.net.HostAndPort;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.net.IDN;
import lombok.Generated;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private final HostAndPort IRCOICOHRIROCIIHROOIIHCRHCRCHI;
    private static final CRRRHIIOROHIIOHRHHHRHOHIHCROHC HIIHHROOOCHCCHHCRIOOORCIRICIIR = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HostAndPort.fromParts((String)"server.invalid", (int)25565));

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, int n) {
        this(HostAndPort.fromParts((String)string, (int)n));
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HostAndPort hostAndPort) {
        super();
        this.IRCOICOHRIROCIIHROOIIHCRHCRCHI = hostAndPort;
    }

    public String getHost() {
        try {
            return IDN.toASCII(this.IRCOICOHRIROCIIHROOIIHCRHCRCHI.getHostText());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return "";
        }
    }

    public int getPort() {
        return this.IRCOICOHRIROCIIHROOIIHCRHCRCHI.getPort();
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC OHCOHOOIHCCOIRRRIIOIOHHHCCOOCR(String string) {
        if (string == null) {
            return HIIHHROOOCHCCHHCRIOOORCIRICIIR;
        }
        try {
            HostAndPort hostAndPort = HostAndPort.fromString((String)string).withDefaultPort(25565);
            return hostAndPort.getHostText().isEmpty() ? HIIHHROOOCHCCHHCRIOOORCIRICIIR : new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(hostAndPort);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"Failed to parse URL {}", string, illegalArgumentException);
            return HIIHHROOOCHCCHHCRIOOORCIRICIIR;
        }
    }

    public static boolean CORROOCHHOCIRIIICHIOOORHCHORCC(String string) {
        try {
            HostAndPort hostAndPort = HostAndPort.fromString((String)string);
            String string2 = hostAndPort.getHostText();
            if (!string2.isEmpty()) {
                IDN.toASCII(string2);
                return true;
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
        return false;
    }

    static int RICIHICOHHHCIHOHOIHHRRHCRRCRRC(String string) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return 25565;
        }
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC)) {
            return false;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object;
        HostAndPort hostAndPort = this.IRCOICOHRIROCIIHROOIIHCRHCRCHI;
        HostAndPort hostAndPort2 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IRCOICOHRIROCIIHROOIIHCRHCRCHI;
        return !(hostAndPort == null ? hostAndPort2 != null : !hostAndPort.equals(hostAndPort2));
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        HostAndPort hostAndPort = this.IRCOICOHRIROCIIHROOIIHCRHCRCHI;
        n2 = n2 * 59 + (hostAndPort == null ? 43 : hostAndPort.hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "ServerAddress(hostAndPort=" + String.valueOf(this.IRCOICOHRIROCIIHROOIIHCRHCRCHI) + ")";
    }

    static {
    }
}

