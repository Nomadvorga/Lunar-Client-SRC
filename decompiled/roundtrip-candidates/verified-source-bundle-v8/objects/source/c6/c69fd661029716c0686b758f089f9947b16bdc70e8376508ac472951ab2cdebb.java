/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.Arrays;
import javax.annotation.Nullable;
import lombok.Generated;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    final private String RORCCCOIRRIHOOCIOHHRHIHCORHRRR;
    final private String CHCRIHHIOIOIHCCIOOHICOCIOOHRHC;
    @Nullable
    private String[] IHROIRCOOHIHOROHRIHCORIIIOOIHR;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string) {
        super();
        this.RORCCCOIRRIHOOCIOHHRHIHCORHRRR = string;
        int n = string.indexOf(32);
        this.CHCRIHHIOIOIHCCIOOHICOCIOOHRHC = n > 2 ? string.substring(0, n) : string;
    }

    public boolean RIOOOCICOOICIOCHCRHIICOOIRHHHI(String string) {
        return string.equals(this.CHCRIHHIOIOIHCCIOOHICOCIOOHRHC);
    }

    public String get(int n) {
        if (this.IHROIRCOOHIHOROHRIHCORIIIOOIHR == null) {
            String[] stringArray = this.RORCCCOIRRIHOOCIOHHRHIHCORHRRR.split(" ");
            this.IHROIRCOOHIHOROHRIHCORIIIOOIHR = Arrays.copyOfRange(stringArray, 1, stringArray.length);
        }
        return n < this.IHROIRCOOHIHOROHRIHCORIIIOOIHR.length ? this.IHROIRCOOHIHOROHRIHCORIIIOOIHR[n] : "";
    }

    @Generated
    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@Nullable String[] stringArray) {
        this.IHROIRCOOHIHOROHRIHCORIIIOOIHR = stringArray;
    }

    @Generated
    public String getCommand() {
        return this.RORCCCOIRRIHOOCIOHHRHIHCORHRRR;
    }

    @Generated
    public String CHCCRRRHOICCCORHHHROHCICOROOII() {
        return this.CHCRIHHIOIOIHCCIOOHICOCIOOHRHC;
    }

    @Nullable
    @Generated
    public String[] CROOOOICOICRCIHOHCCHCCHHICIIRO() {
        return this.IHROIRCOOHIHOROHRIHCORIIIOOIHR;
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        final private String HHRRRCOCRHIHRHHICCOHRCROIRIHII;
        final private String ROROHHIRIHHCRHHCOIRCIRORRHOCRI;
        private boolean valid;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string) {
            super();
            this.HHRRRCOCRHIHRHHICCOHRCROIRIHII = string;
            int n = string.indexOf(32);
            this.ROROHHIRIHHCRHHCOIRCIRORRHOCRI = n > 2 ? string.substring(0, n) : string;
        }

        public boolean RIOOOCICOOICIOCHCRHIICOOIRHHHI(String string) {
            return string.equals(this.ROROHHIRIHHCRHHCOIRCIRORRHOCRI);
        }

        public void OICCCICCCOIHCOHHHHCHRCROCCOCIC() {
            this.valid = true;
        }

        @Generated
        public String getCommand() {
            return this.HHRRRCOCRHIHRHHICCOHRCROIRIHII;
        }

        @Generated
        public boolean isValid() {
            return this.valid;
        }
    }
}

