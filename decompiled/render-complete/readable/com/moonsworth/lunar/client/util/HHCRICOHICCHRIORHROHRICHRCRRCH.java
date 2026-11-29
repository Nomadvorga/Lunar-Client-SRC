/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.text.Normalizer;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;

public final class HHCRICOHICCHRIORHROHRICHRCRRCH {
    private final static Pattern CCOIOOHHRRIICIHHCRHICCIIRIHHRH = Pattern.compile("(?<raw>[$%](?<id>\\d+)?(?<i18n>\\$[sdf])?(\\{(?<name>[a-zA-Z0-9]+)})?)");

    public static String RRHICHRIRRRCORIIIOICHIOIROCCRO(String string, Object ... objectArray) {
        String string2 = string;
        if (string2.contains("$")) {
            Matcher matcher = CCOIOOHHRRIICIHHCRHICCIIRIHHRH.matcher(string2);
            while (matcher.find()) {
                boolean bl;
                String string3 = matcher.group("raw");
                String string4 = matcher.group("id");
                String string5 = matcher.group("name");
                String string6 = matcher.group("i18n");
                boolean bl2 = string6 != null;
                boolean bl3 = bl = string5 != null;
                if (bl) {
                    string2 = string2.replace(string3, Objects.requireNonNull(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.getReplacement(string5)));
                    continue;
                }
                if (string4 == null) continue;
                try {
                    int n = Integer.parseInt(string4) - (bl2 ? 1 : 0);
                    string2 = string2.replace(string3, objectArray[n].toString());
                }
                catch (Exception exception) {}
            }
        }
        return string2;
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OHICCRROROHOORIOHHOIHIHHIRCOHC(String string, Object ... objectArray) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HICHIHIICIHICIRICHCIOHRCHICICI();
        Matcher matcher = CCOIOOHHRRIICIHHCRHICCIIRIHHRH.matcher(string);
        int n = 0;
        while (matcher.find()) {
            String string2 = matcher.group("id");
            String string3 = matcher.group("name");
            String string4 = matcher.group("i18n");
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRIHCCICIIOHOOOCCHHORRCCROCH(string.substring(n, matcher.start()));
            if (string3 != null) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.getVariable(string3);
                if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC != null) {
                    if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.isDynamic()) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RROCCHHCCCHHOOHOIIHHHRRICIROHO(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getReplacement());
                    } else {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRIHCCICIIOHOOOCCHHORRCCROCH(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getReplacement().get().toString());
                    }
                } else {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRIHCCICIIOHOOOCCHHORRCCROCH("null");
                }
            } else if (string2 != null) {
                try {
                    int n2 = Integer.parseInt(string2);
                    int n3 = n2 - (string4 != null ? 1 : 0);
                    if (n3 >= 0 && n3 < objectArray.length) {
                        Object object = objectArray[n3];
                        if (object instanceof Supplier) {
                            Supplier supplier = (Supplier)object;
                            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RROCCHHCCCHHOOHOIIHHHRRICIROHO(supplier);
                        } else {
                            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRIHCCICIIOHOOOCCHHORRCCROCH(object.toString());
                        }
                    } else {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRIHCCICIIOHOOOCCHHORRCCROCH("null");
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            n = matcher.end();
        }
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRIHCCICIIOHOOOCCHHORRCCROCH(string.substring(n));
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HORIIOHCHHOHHIIOHHCHCOCCCHIRHR();
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRICRRHHHROOHICHROHORRCOHCIRCI(String string) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HICHIHIICIHICIRICHCIOHRCHICICI();
        Matcher matcher = CCOIOOHHRRIICIHHCRHICCIIRIHHRH.matcher(string);
        int n = 0;
        while (matcher.find()) {
            String string2 = matcher.group("id");
            String string3 = matcher.group("name");
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRIHCCICIIOHOOOCCHHORRCCROCH(string.substring(n, matcher.start()));
            if (string3 != null) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.getVariable(string3);
                if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC != null) {
                    if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.isDynamic()) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RROCCHHCCCHHOOHOIIHHHRRICIROHO(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getReplacement());
                    } else {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRIHCCICIIOHOOOCCHHORRCCROCH(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getReplacement().get().toString());
                    }
                } else {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRIHCCICIIOHOOOCCHHORRCCROCH("null");
                }
            } else if (string2 != null) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COROORHCRICCRORHRICIIHIROICHOC();
            }
            n = matcher.end();
        }
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRIHCCICIIOHOOOCCHHORRCCROCH(string.substring(n));
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HORIIOHCHHOHHIIOHHCHCOCCCHIRHR();
    }

    public static String RICIHIHORRICCHIOOIORROHIHRRHHI(String string) {
        return Normalizer.normalize(string, Normalizer.Form.NFD).replaceAll("[^A-Za-z0-9.]", "").toLowerCase();
    }

    @Generated
    private HHCRICOHICCHRIORHROHRICHRCRRCH() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }
}

