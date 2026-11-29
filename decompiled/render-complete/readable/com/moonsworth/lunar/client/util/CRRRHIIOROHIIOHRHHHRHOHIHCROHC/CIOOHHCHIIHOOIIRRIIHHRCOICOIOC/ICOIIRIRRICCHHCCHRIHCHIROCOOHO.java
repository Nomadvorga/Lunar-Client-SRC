/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.collect.ImmutableSet;
import com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.reflect.Modifier;
import java.util.Set;
import javax.annotation.Nullable;
import lombok.Generated;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private String fieldName;
    private String HCCHHIHCHIOCCCRROOROCOROCIOIHO;
    @Nullable
    private String OOHIORROICIOOIIORRHRCHIHCRCIHR;
    private int modifiers;
    @Nullable
    private String CHRRCHRORRCHHIHHHCHCCHIOOCICRO;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@Nullable String string) {
        super(null, null);
        this.CHRRCHRORRCHHIHHHCHCCHIOOCICRO = string;
    }

    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Set<OOOIOHCCCRHHIIRHHIORRIOIRORICO> set, Set<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> set2, String string, String string2, @Nullable String string3, int n) {
        super(set, set2);
        this.fieldName = string;
        this.HCCHHIHCHIOCCCRROOROCOROCIOIHO = string2;
        this.OOHIORROICIOOIIORRHRCHIHCRCIHR = string3;
        this.modifiers = n;
    }

    @Override
    public String HHIIROHHHRORHCHHIHRIIRIOCRCCIC(int n) {
        if (this.CHRRCHRORRCHHIHHHCHCCHIOOCICRO != null) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIICCOOIHHCICCHOOIHRRCOHIROOHC(n) + this.CHRRCHRORRCHHIHHHCHCCHIOOCICRO;
        }
        StringBuilder stringBuilder = new StringBuilder();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(stringBuilder, n);
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuilder, n);
        stringBuilder.append(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIICCOOIHHCICCHOOIHRRCOHIROOHC(n) + Modifier.toString(this.modifiers)).append(" ").append(this.HCCHHIHCHIOCCCRROOROCOROCIOIHO).append(" ").append(this.fieldName);
        if (this.OOHIORROICIOOIIORRHRCHIHCRCIHR != null) {
            String[] stringArray = this.OOHIORROICIOOIIORRHRCHIHCRCIHR.split("\n");
            stringBuilder.append(" = ").append(stringArray[0]);
            for (int i = 1; i < stringArray.length; ++i) {
                stringBuilder.append("\n").append(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIICCOOIHHCICCHOOIHRRCOHIROOHC(n + 1)).append(stringArray[i]);
            }
        }
        stringBuilder.append(";");
        return stringBuilder.toString();
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICIRHCORRIORIIHIHICIIIHIOROHRC(String string, String string2) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, string2);
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
        private final String HROCCOCCOOCCIIIOHROICICIRCHHIO;
        private final String CRIORRIRCICCOHORRRIIOIORICHCOC;
        private String OOHIORROICIOOIIORRHRCHIHCRCIHR;
        private int modifiers;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOIIOCORHROCIOIHHHOHCCRHICCO(String string) {
            this.OOHIORROICIOOIIORRHRCHIHCRCIHR = string;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCRCIRCCHIIHOCCRRICHICCCRHRHIH(String ... stringArray) {
            this.OOHIORROICIOOIIORRHRCHIHCRCIHR = String.join((CharSequence)"\n", stringArray);
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICCHHHRRRHHCCHOCROICRCIOOHOCHH(String string) {
            this.OOHIORROICIOOIIORRHRCHIHCRCIHR = this.OOHIORROICIOOIIORRHRCHIHCRCIHR == null ? string : this.OOHIORROICIOOIIORRHRCHIHCRCIHR + "\n" + string;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            this.modifiers |= (switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                default -> throw new IncompatibleClassChangeError();
                case com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PUBLIC -> 1;
                case com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PROTECTED -> 4;
                case com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PRIVATE -> 2;
                case com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PACKAGE -> 0;
            });
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRROROHRRHOCIHCOIRHIRCOHCCHOHO() {
            this.modifiers |= 0x10;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RROHCCROOHRIIORHHCIIROICRHHHOO() {
            this.modifiers |= 8;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHIRCHROHHRCHRHIHHRICRHROOCIHI() {
            this.modifiers |= 0x80;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICOCIROCIIHOOCHHCOOIHROIOIICRR() {
            this.modifiers |= 0x40;
            return this;
        }

        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO CIHHHOCCRIHRCIICRCRHRROIRIOCCI() {
            return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO((Set<OOOIOHCCCRHHIIRHHIORRIOIRORICO>)ImmutableSet.copyOf(this.ICIRIOCCCHCRCRCIIOHHICCCCIHRHC()), (Set<CRRRHIIOROHIIOHRHHHRHOHIHCROHC>)ImmutableSet.copyOf(this.HRCOCOHIICHHOHRCOOIRHIHRIHHHCR()), this.HROCCOCCOOCCIIIOHROICICIRCHHIO, this.CRIORRIRCICCOHORRRIIOIORICHCOC, this.OOHIORROICIOOIIORRHRCHIHCRCIHR, this.modifiers);
        }

        @Generated
        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2) {
            super();
            this.HROCCOCCOOCCIIIOHROICICIRCHHIO = string;
            this.CRIORRIRCICCOHORRRIIOIORICHCOC = string2;
        }
    }
}

