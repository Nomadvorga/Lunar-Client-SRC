/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1);

    default public Set<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> HHOCHOHHOOCHIIIOCOHRCRHHCCCOIH() {
        return OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HOCCCRICHOCIOIOHROCCRCCOHRIOHC().HIHICHORROOHHRHOIRORCOORORHCHH().values().stream().filter(this::CRRRHIIOROHIIOHRHHHRHOHIHCROHC).collect(Collectors.toSet());
    }

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HIRHRIRCRRCOCHHIHIRCIHHOOCIHRI(String string) {
        String[] stringArray = string.split(":", 2);
        if (stringArray.length != 2) {
            throw new IllegalStateException("Invalid cosmetic matcher syntax: " + string);
        }
        return switch (stringArray[0]) {
            case "type" -> new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.from(stringArray[1]).orElseThrow(() -> new IllegalStateException(stringArray[1] + " is not a valid cosmetic type")));
            case "cosmetic" -> new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(stringArray[1]);
            case "regex" -> new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Pattern.compile(stringArray[1]));
            default -> throw new IllegalStateException("Unexpected cosmetic matcher type: " + stringArray[0]);
        };
    }

    public static final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends Record
    implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        private final com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC HHHIORIIIOHIICHCCOOICOICIRICHH;

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            super();
            this.HHHIORIIIOHIICHCCOOICOICIRICHH = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }

        @Override
        public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIRIHRHICRHOIOHRIHRIRRROHOHOOC().map(cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> cRRRHIIOROHIIOHRHHHRHOHIHCROHC.equals(this.HHHIORIIIOHIICHCCOOICOICIRICHH)).orElse(false);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "type", "HHHIORIIIOHIICHCCOOICOICIRICHH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "type", "HHHIORIIIOHIICHCCOOICOICIRICHH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "type", "HHHIORIIIOHIICHCCOOICOICIRICHH"}, this, object);
        }

        public com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC HHRROOIOCHHICRRRHORRHORRICIIOH() {
            return this.HHHIORIIIOHIICHCCOOICOICIRICHH;
        }
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record
    implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        private final String CRHCOCIIIIIORHHROHHCROHOOCOOCH;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string) {
            super();
            this.CRHCOCIIIIIORHHROHHCROHOOCOOCH = string;
        }

        @Override
        public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getName().equals(this.CRHCOCIIIIIORHHROHHCROHOOCOOCH);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "cosmeticName", "CRHCOCIIIIIORHHROHHCROHOOCOOCH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "cosmeticName", "CRHCOCIIIIIORHHROHHCROHOOCOOCH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "cosmeticName", "CRHCOCIIIIIORHHROHHCROHOOCOOCH"}, this, object);
        }

        public String RCORHHOOCHCOOOHOOOHROCHCORHIIR() {
            return this.CRHCOCIIIIIORHHROHHCROHOOCOOCH;
        }
    }

    public static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record
    implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        private final Pattern OOHOCIIHICHCCCCOHCOCCOIHHIICCR;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Pattern pattern) {
            super();
            this.OOHOCIIHICHCCCCOHCOCCOIHHIICCR = pattern;
        }

        @Override
        public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            return this.OOHOCIIHICHCCCCOHCOCCOIHHIICCR.matcher(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getName()).matches();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "pattern", "OOHOCIIHICHCCCCOHCOCCOIHHIICCR"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "pattern", "OOHOCIIHICHCCCCOHCOCCOIHHIICCR"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "pattern", "OOHOCIIHICHCCCCOHCOCCOIHHIICCR"}, this, object);
        }

        public Pattern HORIHOIHOICIOOHRCICRORIOICIIHO() {
            return this.OOHOCIIHICHCCCCOHCOCCOIHHIICCR;
        }
    }
}

