/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.InitialDirContext;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final String HCOCOROHIIRHCROOICOOIHCOIICCRI = "mc_transfer_accept_from";

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static boolean RRHICHRIRRRCORIIIOICHIOIROCCRO(String string, String string2) {
        String[] stringArray = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI(string).split("\\.");
        String[] stringArray2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI(string2).split("\\.");
        if (stringArray2.length == 0) {
            return false;
        }
        int n = Math.max(stringArray2.length, stringArray.length);
        int n2 = Math.abs(stringArray2.length - stringArray.length);
        for (int i = 0; i < n; ++i) {
            String string3 = stringArray2[Math.min(i, stringArray2.length - 1)];
            String string4 = stringArray[Math.min(i, stringArray.length - 1)];
            if (i > stringArray2.length - 1) {
                return string4.equalsIgnoreCase("*") && n2 <= 1;
            }
            if (string4.equalsIgnoreCase(string3) || string4.equals("*")) continue;
            return false;
        }
        return true;
    }

    private static String RCRCOHOIRHIIRIIIOOOHIIHOCIICRI(String string) {
        return new StringBuffer(string).reverse().toString();
    }

    public static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, Consumer<Set<String>> consumer) {
        new Thread(() -> {
            try {
                Class.forName("com.sun.jndi.dns.DnsContextFactory");
                Hashtable<String, String> hashtable = new Hashtable<String, String>();
                hashtable.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
                hashtable.put("java.naming.provider.url", "dns:");
                hashtable.put("com.sun.jndi.dns.timeout.retries", "1");
                InitialDirContext initialDirContext = new InitialDirContext(hashtable);
                try {
                    String string2 = string;
                    HashSet<String> hashSet = new HashSet<String>();
                    while (string2.indexOf(".") < string2.lastIndexOf(".") && hashSet.isEmpty()) {
                        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string2, hashSet, initialDirContext);
                        string2 = string2.substring(string2.indexOf(".") + 1);
                    }
                    if (hashSet.isEmpty()) {
                        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string2, hashSet, initialDirContext);
                    }
                    consumer.accept(hashSet);
                }
                catch (Throwable throwable) {
                    consumer.accept(null);
                }
            }
            catch (Throwable throwable) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.error("Failed to initialize SRV redirect resolved, some servers might not work", throwable);
            }
        }).start();
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Set<String> set, InitialDirContext initialDirContext) {
        try {
            Attributes attributes = initialDirContext.getAttributes(string, new String[]{"TXT"});
            Attribute attribute = attributes.get("TXT");
            if (attribute != null) {
                Iterator iterator = attribute.getAll().asIterator();
                while (iterator.hasNext()) {
                    String[] stringArray;
                    Object e = iterator.next();
                    if (e == null || (stringArray = e.toString().split("=")).length != 2 || !stringArray[0].equalsIgnoreCase("mc_transfer_accept_from")) continue;
                    String[] stringArray2 = stringArray[1].split(",");
                    set.addAll(Arrays.stream(stringArray2).collect(Collectors.toSet()));
                }
            }
        }
        catch (NamingException namingException) {
            // empty catch block
        }
    }
}

