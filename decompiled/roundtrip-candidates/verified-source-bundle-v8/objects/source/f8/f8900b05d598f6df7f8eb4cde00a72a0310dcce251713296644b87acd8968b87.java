/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI;
import com.moonsworth.lunar.client.util.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public interface IHRRIHORRHOCOIOROOCIHROHHCOIRH {
    public boolean HROCROHICCOCHIHORIHROHIRCORHCC();

    public boolean ICIIROHOCOHCROHRHRIRICCIHCOHIC();

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public boolean RHRORCRHCHCOCOCCRIRIOCIOCRCOCI();

    public void setFlipped(boolean var1);

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OORCCORCHOIRCRHROROOHRORCOCRHC() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI<IHRRIHORRHOCOIOROOCIHROHHCOIRH>,
    RHRIIIOICIOOICOHOIHHIIRORHORIR<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
        private boolean IRORIIOROHICOCCCIIRRIHOIHHOHIR;
        private boolean ORIICCICRCOCHHRHOOCHRRCOHCRCCC = true;
        @Nullable
        private String[] HHCHHOOCOHRICOROHROCIRIRHICICH = null;
        @Nullable
        private com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCRCIRCROOIHCHRHORIHHCOOIIOHRH = null;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int ... nArray) {
            int n = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().getOrdinal();
            for (int n2 : nArray) {
                if (n2 != n) continue;
                this.ORIICCICRCOCHHRHOOCHRRCOHCRCCC = true;
                return this;
            }
            this.ORIICCICRCOCHHRHOOCHRRCOHCRCCC = false;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int ... nArray) {
            int n = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().getOrdinal();
            for (int n2 : nArray) {
                if (n2 != n) continue;
                this.ORIICCICRCOCHHRHOOCHRRCOHCRCCC = false;
                return this;
            }
            this.ORIICCICRCOCHHRHOOCHRRCOHCRCCC = true;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(String ... stringArray) {
            if (this.HHCHHOOCOHRICOROHROCIRIRHICICH != null) {
                throw new UnsupportedOperationException("You are only allowed to set modules once!");
            }
            this.IRORIIOROHICOCCCIIRRIHOIHHOHIR = false;
            this.HHCHHOOCOHRICOROHROCIRIRHICICH = stringArray;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COCIOCRRHIIRIROIHICIROOIIHCHIR(String ... stringArray) {
            if (this.HHCHHOOCOHRICOROHROCIRIRHICICH != null) {
                throw new UnsupportedOperationException("You are only allowed to set modules once!");
            }
            this.IRORIIOROHICOCCCIIRRIHOIHHOHIR = true;
            this.HHCHHOOCOHRICOROHROCIRIRHICICH = stringArray;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            if (this.CCRCIRCROOIHCHRHORIHHCOOIIOHRH != null) {
                throw new UnsupportedOperationException("You are only allowed to set a single server!");
            }
            this.CCRCIRCROOIHCHRHORIHHCOOIIOHRH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            return this;
        }

        public IHRRIHORRHOCOIOROOCIHROHHCOIRH OHRHCIIHCCHROROHOHCRROROOOHIHO() {
            if (ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRRORHCICICCIOHRCCHHOOOIHOHOCI != null) {
                return COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(true, null);
            }
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RHHRHCIHOHICCRCRRCIOOCIHOCOCII) {
                return COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(true, this.CCRCIRCROOIHCHRHORIHHCOOIIOHRH);
            }
            boolean bl = this.ORIICCICRCOCHHRHOOCHRRCOHCRCCC;
            if (bl && this.HHCHHOOCOHRICOROHROCIRIRHICICH != null && this.HHCHHOOCOHRICOROHROCIRIRHICICH.length > 0) {
                boolean bl2 = false;
                for (String string : this.HHCHHOOCOHRICOROHROCIRIRHICICH) {
                    if (this.IRORIIOROHICOCCCIIRRIHOIHHOHIR != OCCCRIOCCCOCOHHROCOICRIIHCICIC.hasModule(string)) continue;
                    bl2 = true;
                    break;
                }
                bl = bl2;
            }
            return COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bl, this.CCRCIRCROOIHCHRHORIHHCOOIIOHRH);
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public /* synthetic */ Object build() {
            return this.OHRHCIIHCCHROROHOHCRROROOOHIHO();
        }

        @Override
        public /* synthetic */ Object HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(String[] stringArray) {
            return this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(stringArray);
        }

        @Override
        public /* synthetic */ Object ROHRORIOICHORHHHCRCIIRRHCCCOIR(String[] stringArray) {
            return this.COCIOCRRHIIRIROIHICIROOIIHCHIR(stringArray);
        }

        @Override
        public /* synthetic */ Object CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int[] nArray) {
            return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(nArray);
        }

        @Override
        public /* synthetic */ Object ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int[] nArray) {
            return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(nArray);
        }
    }
}

