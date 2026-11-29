/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableSet
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import lombok.Generated;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
extends com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private final String methodName;
    private final String returnType;
    private final List<RRHICHRIRRRCORIIIOICHIOIROCCRO<String>> params;
    private final List<String> CCRHHIOIHHHHORCCCOCRCHIRIRCROR;
    private final int HOHRCRORCHRHORCRICIOIICRIIORIR;
    private final boolean IRHOIORHIHOOIICOCHORRCORHHRCRO;

    private CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Set<OOOIOHCCCRHHIIRHHIORRIOIRORICO> set, Set<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> set2, String string, String string2, List<RRHICHRIRRRCORIIIOICHIOIROCCRO<String>> list, List<String> list2, int n, boolean bl) {
        super(set, set2);
        this.methodName = string;
        this.returnType = string2;
        this.params = list;
        this.CCRHHIOIHHHHORCCCOCRCHIRIRCROR = list2;
        this.HOHRCRORCHRHORCRICIOIICRIIORIR = n;
        this.IRHOIORHIHOOIICOCHORRCORHHRCRO = bl;
    }

    @Override
    public String HHIIROHHHRORHCHHIHRIIRIOCRCCIC(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(stringBuilder, n);
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuilder, n);
        String string = Modifier.toString(this.HOHRCRORCHRHORCRICIOIICRIIORIR);
        stringBuilder.append(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIICCOOIHHCICCHOOIHRRCOHIROOHC(n)).append(string);
        if (!this.IRHOIORHIHOOIICOCHORRCORHHRCRO) {
            if (!string.isEmpty()) {
                stringBuilder.append(" ");
            }
            stringBuilder.append(this.returnType);
        }
        stringBuilder.append(" ").append(this.methodName).append("(");
        boolean bl = true;
        for (RRHICHRIRRRCORIIIOICHIOIROCCRO<String> object : this.params) {
            if (bl) {
                bl = false;
            } else {
                stringBuilder.append(", ");
            }
            stringBuilder.append(object.HHIIROHHHRORHCHHIHRIIRIOCRCCIC(0));
        }
        stringBuilder.append(") {\n");
        for (String string2 : this.CCRHHIOIHHHHORCCCOCRCHIRIRCROR) {
            stringBuilder.append(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(string2, n + 1)).append("\n");
        }
        stringBuilder.append(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIICCOOIHHCICCHOOIHRRCOHIROOHC(n)).append("}");
        return stringBuilder.toString();
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CHROIIOOOOICOOOROICIRHHOOORHHR(String string, String string2) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, string2);
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
        private final String IOIHCCOHOCCRCCHRHOHRICRORRIICR;
        private final String OHHOOOIOHHIICIRHOORICOOCIOCCCC;
        private final List<RRHICHRIRRRCORIIIOICHIOIROCCRO<String>> RRIOCCIRIHIIIOCRICIRICCCORROCR = new ArrayList<RRHICHRIRRRCORIIIOICHIOIROCCRO<String>>();
        private final List<String> HRHIRIOOOHOCRRCRHORCCCIHORROHI = new ArrayList<String>();
        private int modifiers;
        private boolean IRHOIORHIHOOIICOCHORRCORHHRCRO;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ROCIIIHIIRHCICRCCRCRIORHHHIHRH() {
            this.IRHOIORHIHOOIICOCHORRCORHHRCRO = true;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(RRHICHRIRRRCORIIIOICHIOIROCCRO<String> rRHICHRIRRRCORIIIOICHIOIROCCRO) {
            this.RRIOCCIRIHIIIOCRICIRICCCORROCR.add(rRHICHRIRRRCORIIIOICHIOIROCCRO);
            return this;
        }

        @SafeVarargs
        public final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(RRHICHRIRRRCORIIIOICHIOIROCCRO<String> ... rRHICHRIRRRCORIIIOICHIOIROCCROArray) {
            this.RRIOCCIRIHIIIOCRICIRICCCORROCR.addAll(List.of(rRHICHRIRRRCORIIIOICHIOIROCCROArray));
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COHCHRRCIRROICROCICHCCCIIIRIRO(String string) {
            this.HRHIRIOOOHOCRRCRHORCCCIHORROHI.add(string);
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IROOICRHIOHHCHCHOCCRCROCRRCOHR(String ... stringArray) {
            this.HRHIRIOOOHOCRRCRHORCCCIHORROHI.addAll(List.of(stringArray));
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            this.modifiers |= (switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                default -> throw new IncompatibleClassChangeError();
                case com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PUBLIC -> 1;
                case com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PROTECTED -> 4;
                case com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PRIVATE -> 2;
                case com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PACKAGE -> 0;
            });
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IORRROROORCICHHOHIHRIHCHHRROCI() {
            this.modifiers |= 0x400;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCCIHOHOHCRIICRRIRCHHCRRORRCRH() {
            this.modifiers |= 0x10;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRIHHCORCHRHORCICCCRHHCIOIOHCH() {
            this.modifiers |= 8;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OIHHRHRIROHIOICHOOCRIORHIHROIO() {
            this.modifiers |= 0x10;
            return this;
        }

        public CRIHCRIRROOHHOHCCHOCIICHHIRRHR RIHRCROIRRIHCRIRCRRCROICCHHCIO() {
            return new CRIHCRIRROOHHOHCCHOCIICHHIRRHR((Set<OOOIOHCCCRHHIIRHHIORRIOIRORICO>)ImmutableSet.copyOf(this.ICIRIOCCCHCRCRCIIOHHICCCCIHRHC()), (Set<CRRRHIIOROHIIOHRHHHRHOHIHCROHC>)ImmutableSet.copyOf(this.HRCOCOHIICHHOHRCOOIRHIHRIHHHCR()), this.IOIHCCOHOCCRCCHRHOHRICRORRIICR, this.OHHOOOIOHHIICIRHOORICOOCIOCCCC, (List<RRHICHRIRRRCORIIIOICHIOIROCCRO<String>>)ImmutableList.copyOf(this.RRIOCCIRIHIIIOCRICIRICCCORROCR), (List<String>)ImmutableList.copyOf(this.HRHIRIOOOHOCRRCRHORCCCIHORROHI), this.modifiers, this.IRHOIORHIHOOIICOCHORRCORHHRCRO);
        }

        @Generated
        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2) {
            super();
            this.IOIHCCOHOCCRCCHRHOHRICRORRIICR = string;
            this.OHHOOOIOHHIICIRHOORICOOCIOCCCC = string2;
        }
    }
}

