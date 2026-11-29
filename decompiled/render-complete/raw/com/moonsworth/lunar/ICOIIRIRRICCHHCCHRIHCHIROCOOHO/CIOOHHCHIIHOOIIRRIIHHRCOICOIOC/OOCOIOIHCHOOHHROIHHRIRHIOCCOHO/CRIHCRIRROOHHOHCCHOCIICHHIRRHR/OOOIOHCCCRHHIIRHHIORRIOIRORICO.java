/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.Arrays;

public final class OOOIOHCCCRHHIIRHHIORRIOIRORICO
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private final int HIIIRHORIOIICOIOCROIIOHCICOROI;
    private final int OHROIHCOHHHHCOHHROORRCRIOORHHO;
    private final int COOIRIIICOCRHRIIHOIIOCRCIORCCH;
    private final int HIOCROCIRIHICRICORORHIROIICOOR;
    private final int IOOCOIIHCHORHRRRICIOIIOHCRORII;
    private final int[] RCCIHCIHRHIHIHOHOHROCHCHIIIIIO;

    OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string, int n, int n2, int n3, int n4, int n5, int[] nArray, int n6) {
        super(string, n);
        this.HIIIRHORIOIICOIOCROIIOHCICOROI = n2;
        this.OHROIHCOHHHHCOHHROORRCRIOORHHO = n3;
        this.COOIRIIICOCRHRIIHOIIOCRCIORCCH = n4;
        this.HIOCROCIRIHICRICORORHIROIICOOR = n5;
        this.RCCIHCIHRHIHIHOHOHROCHCHIIIIIO = nArray;
        this.IOOCOIIHCHORHRRRICIOIIOHCRORII = n6;
    }

    public static OOOIOHCCCRHHIIRHHIORRIOIRORICO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, int n, int[] nArray, int n2) {
        if (n2 < 4) {
            throw new IllegalArgumentException();
        }
        int n3 = nArray[0];
        int n4 = nArray[1];
        int n5 = nArray[2];
        int n6 = nArray[3];
        int n7 = n2 - 4;
        int[] nArray2 = n7 > 0 ? Arrays.copyOfRange(nArray, 4, n2) : null;
        return new OOOIOHCCCRHHIIRHHIORRIOIRORICO(string, n, n3, n4, n5, n6, nArray2, n2);
    }

    @Override
    public boolean RCIOIIOIHCOCIHOOIHIORICRRCHHHO(int n) {
        return false;
    }

    @Override
    public boolean RORCHHORCIHICIIHOIIROIHROICHRI(int n, int n2) {
        return false;
    }

    @Override
    public boolean HCIOHOHIHCHRRCORCCHRICCRRHICII(int n, int n2, int n3) {
        return false;
    }

    @Override
    public boolean OOOIOHCCCRHHIIRHHIORRIOIRORICO(int[] nArray, int n) {
        if (n != this.IOOCOIIHCHORHRRRICIOIIOHCRORII) {
            return false;
        }
        if (nArray[0] != this.HIIIRHORIOIICOIOCROIIOHCICOROI) {
            return false;
        }
        if (nArray[1] != this.OHROIHCOHHHHCOHHROORRCRIOORHHO) {
            return false;
        }
        if (nArray[2] != this.COOIRIIICOCRHRIIHOIIOCRCIORCCH) {
            return false;
        }
        if (nArray[3] != this.HIOCROCIRIHICRICORORHIROIICOOR) {
            return false;
        }
        switch (n) {
            default: {
                return this.IRIRRICCOHORHCCCIIOHOOCOIIROHI(nArray);
            }
            case 8: {
                if (nArray[7] != this.RCCIHCIHRHIHIHOHOHROCHCHIIIIIO[3]) {
                    return false;
                }
            }
            case 7: {
                if (nArray[6] != this.RCCIHCIHRHIHIHOHOHROCHCHIIIIIO[2]) {
                    return false;
                }
            }
            case 6: {
                if (nArray[5] != this.RCCIHCIHRHIHIHOHOHROCHCHIIIIIO[1]) {
                    return false;
                }
            }
            case 5: {
                if (nArray[4] == this.RCCIHCIHRHIHIHOHOHROCHCHIIIIIO[0]) break;
                return false;
            }
            case 4: 
        }
        return true;
    }

    private final boolean IRIRRICCOHORHCCCIIOHOOCOIIROHI(int[] nArray) {
        int n = this.IOOCOIIHCHORHRRRICIOIIOHCRORII - 4;
        for (int i = 0; i < n; ++i) {
            if (nArray[i + 4] == this.RCCIHCIHRHIHIHOHOHROCHCHIIIIIO[i]) continue;
            return false;
        }
        return true;
    }
}

