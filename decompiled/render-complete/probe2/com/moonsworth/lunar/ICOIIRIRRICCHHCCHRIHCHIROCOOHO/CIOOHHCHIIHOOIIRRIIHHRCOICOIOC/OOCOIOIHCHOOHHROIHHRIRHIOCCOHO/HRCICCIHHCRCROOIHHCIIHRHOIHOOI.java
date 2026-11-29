/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.io.Serializable;

public class HRCICCIHHCRCROOIHHCIIHRHOIHOOI
implements Serializable {
    private static final long HIIHROICIIOOIRHHHRCICROCRIOCRI = 1L;
    public static final int OCRICIRIRIRRHOCOORIIIIROHICRCO = 1000;
    public static final int CORIIRCROIIRRORIHIRRHHHOORCOCC = 1000;
    public static final int CICIIRIOIIHROCOIHOIICHCRRCHIIO = 5000000;
    private static final int OHOHOHCIRHCIHIRCOCROCHIHOICORH = 100000;
    protected final int IOORIOHCIRIHHHIROIORRRCCHRIOCO;
    protected final int RCORHCHIOHORCCIHCIHORIHRIHCOCC;
    protected final int IHROHHRICOOORHIRCIOCOOROORHICO;
    private static final HRCICCIHHCRCROOIHHCIIHRHOIHOOI RORHORRRCHHRICRRHIOIHCCHRCRICI = new HRCICCIHHCRCROOIHHCIIHRHOIHOOI(1000, 1000, 5000000);

    protected HRCICCIHHCRCROOIHHCIIHRHOIHOOI(int n, int n2, int n3) {
        super();
        this.IOORIOHCIRIHHHIROIORRRCCHRIOCO = n;
        this.RCORHCHIOHORCCIHCIHORIHRIHCOCC = n2;
        this.IHROHHRICOOORHIRCIOCOOROORHICO = n3;
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RRRORCIOCOCIOOHIOIROORHRRHCCHI() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    public static HRCICCIHHCRCROOIHHCIIHRHOIHOOI IHRIHOOIOHRCCIOIOORIHIHOIRRCCC() {
        return RORHORRRCHHRICRRHIOIHCCHRCRICI;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRIHIRCOCOIHIIHHCHORIOHHOHHHOI() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this);
    }

    public int HIHCOCCCCOHHCCCRHIHIHOICIHHRRI() {
        return this.IOORIOHCIRIHHHIROIORRRCCHRIOCO;
    }

    public int OICHHCICOROCCHCHIRIRIOCHIOCCIR() {
        return this.RCORHCHIOHORCCIHCIHORIHRIHCOCC;
    }

    public int getMaxStringLength() {
        return this.IHROHHRICOOORHIRCIOCOOROORHICO;
    }

    public void CHOHCORRHRRICROOORORCOHORCRICI(int n) {
        if (n > this.IOORIOHCIRIHHHIROIORRRCCHRIOCO) {
            throw new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String.format("Depth (%d) exceeds the maximum allowed nesting depth (%d)", n, this.IOORIOHCIRIHHHIROIORRRCCHRIOCO));
        }
    }

    public void HCHRHHOCIOCHRHHIRROOOHHIRIRRCH(int n) {
        if (n > this.RCORHCHIOHORCCIHCIHORIHRIHCOCC) {
            throw new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String.format("Number length (%d) exceeds the maximum length (%d)", n, this.RCORHCHIOHORCCIHCIHORIHRIHCOCC));
        }
    }

    public void HOOCHRRHOOHHOOHOICCCIOHRRCRRHC(int n) {
        if (n > this.RCORHCHIOHORCCIHCIHORIHRIHCOCC) {
            throw new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String.format("Number length (%d) exceeds the maximum length (%d)", n, this.RCORHCHIOHORCCIHCIHORIHRIHCOCC));
        }
    }

    public void IIIHOCHOOHROHORICCORHCHOORRCRI(int n) {
        if (n > this.IHROHHRICOOORHIRCIOCOOROORHICO) {
            throw new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String.format("String length (%d) exceeds the maximum length (%d)", n, this.IHROHHRICOOORHIRCIOCOOROORHICO));
        }
    }

    public void HRHCCCCCHICROHCRCHHHHRHHHHCOIR(int n) {
        int n2 = Math.abs(n);
        int n3 = 100000;
        if (n2 > 100000) {
            throw new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String.format("BigDecimal scale (%d) magnitude exceeds maximum allowed (%d)", n, 100000));
        }
    }

    static {
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private int IICICCOIIHHHHIOHIIORIRIRROHHCC;
        private int IHROOHROHCRRCRHOHOHROOHHHRIHCR;
        private int IIHCIHICORRHCIIHCCRHOHRHHHRCRH;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIRCRCRCCOOOIHHOHOICIOCHRHHHHI(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Cannot set maxNestingDepth to a negative value");
            }
            this.IICICCOIIHHHHIOHIIORIRIRROHHCC = n;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IHRIOHRHCCOHOORCCCCCHOOORICRRR(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Cannot set maxNumberLength to a negative value");
            }
            this.IHROOHROHCRRCRHOHOHROOHHHRIHCR = n;
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIRROCHCCHIRIHIRRCOCHHRORHCCHC(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Cannot set maxStringLen to a negative value");
            }
            this.IIHCIHICORRHCIIHCCRHOHRHHHRCRH = n;
            return this;
        }

        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            this(1000, 1000, 5000000);
        }

        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, int n3) {
            super();
            this.IICICCOIIHHHHIOHIIORIRIRROHHCC = n;
            this.IHROOHROHCRRCRHOHOHROOHHHRIHCR = n2;
            this.IIHCIHICORRHCIIHCCRHOHRHHHRCRH = n3;
        }

        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRCICCIHHCRCROOIHHCIIHRHOIHOOI hRCICCIHHCRCROOIHHCIIHRHOIHOOI) {
            super();
            this.IICICCOIIHHHHIOHIIORIRIRROHHCC = hRCICCIHHCRCROOIHHCIIHRHOIHOOI.IOORIOHCIRIHHHIROIORRRCCHRIOCO;
            this.IHROOHROHCRRCRHOHOHROOHHHRIHCR = hRCICCIHHCRCROOIHHCIIHRHOIHOOI.RCORHCHIOHORCCIHCIHORIHRIHCOCC;
            this.IIHCIHICORRHCIIHCCRHOHRHHHRCRH = hRCICCIHHCRCROOIHHCIIHRHOIHOOI.IHROHHRICOOORHIRCIOCOOROORHICO;
        }

        public HRCICCIHHCRCROOIHHCIIHRHOIHOOI ROOOHRIRRHHCOHORROIOHRICIHCRRH() {
            return new HRCICCIHHCRCROOIHHCIIHRHOIHOOI(this.IICICCOIIHHHHIOHIIORIRIRROHHCC, this.IHROOHROHCRRCRHOHOHROOHHHRIHCR, this.IIHCIHICORRHCIIHCCRHOHRHHHRCRH);
        }
    }
}

