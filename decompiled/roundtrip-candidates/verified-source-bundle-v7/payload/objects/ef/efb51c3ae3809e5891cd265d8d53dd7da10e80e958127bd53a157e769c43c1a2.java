/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CICIOCIOOCROCIORCRHOHHRRIOOHHI;

import com.moonsworth.lunar.client.CICIOCIOOCROCIORCRHOHHRRIOOHHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.Hashtable;
import java.util.Optional;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.InitialDirContext;

@FunctionalInterface
public interface HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    public static final HRIIORRRCCIIHRRIOHOHHIHROCIOHI EMPTY = cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> Optional.empty();

    public Optional<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> lookupRedirect(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1);

    public static HRIIORRRCCIIHRRIOHOHHIHROCIOHI createDnsSrvRedirectHandler() {
        InitialDirContext initialDirContext;
        try {
            Class.forName("com.sun.jndi.dns.DnsContextFactory");
            Hashtable<String, String> hashtable = new Hashtable<String, String>();
            hashtable.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
            hashtable.put("java.naming.provider.url", "dns:");
            hashtable.put("com.sun.jndi.dns.timeout.retries", "1");
            initialDirContext = new InitialDirContext(hashtable);
        }
        catch (Throwable throwable) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.error("Failed to initialize SRV redirect resolved, some servers might not work", throwable);
            return EMPTY;
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> {
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getPort() == 25565) {
                try {
                    InitialDirContext initialDirContext2 = new InitialDirContext(initialDirContext.getEnvironment());
                    Attributes attributes = initialDirContext2.getAttributes("_minecraft._tcp." + cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getHost(), new String[]{"SRV"});
                    initialDirContext2.close();
                    Attribute attribute = attributes.get("srv");
                    if (attribute != null) {
                        String[] stringArray = attribute.get().toString().split(" ", 4);
                        return Optional.of(new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(stringArray[3], CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RICIHICOHHHCIHOHOIHHRRHCRRCRRC(stringArray[2])));
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            return Optional.empty();
        };
    }

    static {
    }
}

