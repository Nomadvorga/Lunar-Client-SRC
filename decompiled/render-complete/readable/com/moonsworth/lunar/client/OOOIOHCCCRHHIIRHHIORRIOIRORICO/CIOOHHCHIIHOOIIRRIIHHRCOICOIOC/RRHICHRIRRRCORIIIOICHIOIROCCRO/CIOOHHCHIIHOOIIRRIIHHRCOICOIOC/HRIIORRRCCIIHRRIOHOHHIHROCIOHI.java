/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import lombok.Generated;

public abstract class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    final private ICOIIRIRRICCHHCCHRIHCHIROCOOHO CHHHCIHHCOOIICCCICOROOOOIOIOIO;

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO RCCOICOIOCOHIROCIRHRHHRRRIRHRR() {
        return this.CHHHCIHHCOOIICCCICOROOOOIOIOIO;
    }

    @Generated
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        super();
        this.CHHHCIHHCOOIICCCICOROOOOIOIOIO = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
    }

    public static enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
        LAVA,
        WATER,
        POWDER_SNOW,
        RENDER_DISTANCE,
        BLINDNESS,
        DARKNESS,
        DIMENSION,
        BOSS,
        ATMOSPHERIC;


        @Generated
        private ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        }

        static {
        }
    }

    public static enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        DENSITY,
        START,
        END;


        @Generated
        private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        }

        static {
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        final private double HIRICIRORROIOCIIIRCIIHHHHHRIHI;
        private float red;
        private float green;
        private float blue;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, double d, float f, float f2, float f3) {
            super(iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
            this.HIRICIRORROIOCIIIRCIIHHHHHRIHI = d;
            this.red = f;
            this.green = f2;
            this.blue = f3;
        }

        public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(float f, float f2, float f3) {
            this.red = f;
            this.green = f2;
            this.blue = f3;
        }

        @Generated
        public double CCICRHHRIORRRIICHIOIOHCIIICOHR() {
            return this.HIRICIRORROIOCIIIRCIIHHHHHRIHI;
        }

        @Generated
        public float OOORHRIROCRCCIIROICHOHCHHHHRIH() {
            return this.red;
        }

        @Generated
        public float COIRIOOCCIHHHCORHRIRRCRIRRICRR() {
            return this.green;
        }

        @Generated
        public float RCHCCCCOOIHRCIIOICHOROROIRIIOO() {
            return this.blue;
        }
    }

    public static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        final private float IIOIHCCIHIOCIRIHOICRIHCOIRRCOO;
        final private boolean HHCHHRHOOIIIICRIRIIIOOIOOCICOC;
        private float CIICICHHIIRHRRRRRCCHIOCIOHCHCH;
        private float OIIRHOOOOHCROOICCOIHCCOOCOCCCO;

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, float f, boolean bl, float f2, float f3) {
            super(iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
            this.IIOIHCCIHIOCIRIHOICRIHCOIRRCOO = f;
            this.HHCHHRHOOIIIICRIRIIIOOIOOCICOC = bl;
            this.CIICICHHIIRHRRRRRCCHIOCIOHCHCH = f2;
            this.OIIRHOOOOHCROOICCOIHCCOOCOCCCO = f3;
        }

        public void RRHICHRIRRRCORIIIOICHIOIROCCRO(float f, float f2) {
            this.CIICICHHIIRHRRRRRCCHIOCIOHCHCH = f;
            this.OIIRHOOOOHCROOICCOIHCCOOCOCCCO = f2;
        }

        @Generated
        public float ICCICRCIHHHHOICIRCOORHIOOORROO() {
            return this.IIOIHCCIHIOCIRIHOICRIHCOIRRCOO;
        }

        @Generated
        public boolean ORIROOCCIOCOHCHRHIIOCRCRHCHHRH() {
            return this.HHCHHRHOOIIIICRIRIIIOOIOOCICOC;
        }

        @Generated
        public float CIRRHHCOHOCOIOHHOOCOCHRICHCRHH() {
            return this.CIICICHHIIRHRRRRRCCHIOCIOHCHCH;
        }

        @Generated
        public float IOCICCCIHRCOIRHRIIHCOHOIHRRORR() {
            return this.OIIRHOOOOHCROOICCOIHCCOOCOCCCO;
        }
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=25)
    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        final private float HOOOORORIHOCICORCROIICRRCRICRC;
        final private boolean CRRRIIOICCRHOIHROHIRCHRHCRORIR;
        final private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC ICICOOOIOICCIOHOROROCIOHOCRRCO;
        final private float ICHROROORRCHIRICROHOORIICHRCOC;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, float f, boolean bl, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, float f2) {
            super(iCOIIRIRRICCHHCCHRIHCHIROCOOHO);
            this.HOOOORORIHOCICORCROIICRRCRICRC = f;
            this.CRRRIIOICCRHOIHROHIRCHRHCRORIR = bl;
            this.ICICOOOIOICCIOHOROROCIOHOCRRCO = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
            this.ICHROROORRCHIRICROHOORIICHRCOC = f2;
        }

        public void CICIOCIOOCROCIORCRHOHHRRIOOHHI(float f) {
            switch (this.ICICOOOIOICCIOHOROROCIOHOCRRCO) {
                case START: {
                    com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(f);
                    break;
                }
                case END: {
                    com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().HRIIORRRCCIIHRRIOHOHHIHROCIOHI(f);
                    break;
                }
                case DENSITY: {
                    if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 7) break;
                    com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(f);
                }
            }
            this.setCancelled(true);
        }

        @Generated
        public float ICCICRCIHHHHOICIRCOORHIOOORROO() {
            return this.HOOOORORIHOCICORCROIICRRCRICRC;
        }

        @Generated
        public boolean ORIROOCCIOCOHCHRHIIOCRCRHCHHRH() {
            return this.CRRRIIOICCRHOIHROHIRCHRHCRORIR;
        }

        @Generated
        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HOIOORHRCIIIOIHRRCOIRIRHICCOCR() {
            return this.ICICOOOIOICCIOHOROROCIOHOCRRCO;
        }

        @Generated
        public float RHHOIRRHRIIRRHOCOHCHRRRIHRHORH() {
            return this.ICHROROORRCHIRICROHOORIICHRCOC;
        }
    }
}

