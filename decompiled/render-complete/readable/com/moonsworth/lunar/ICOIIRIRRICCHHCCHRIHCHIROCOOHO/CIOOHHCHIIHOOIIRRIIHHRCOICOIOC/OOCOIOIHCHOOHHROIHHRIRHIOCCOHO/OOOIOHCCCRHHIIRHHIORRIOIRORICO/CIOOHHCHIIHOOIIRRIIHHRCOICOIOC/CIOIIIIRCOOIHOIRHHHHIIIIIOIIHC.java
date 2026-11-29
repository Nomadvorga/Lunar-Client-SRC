/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

public abstract class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private final static int IHIIIHRICIHHCROIIRROCRCHCRCRCI = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ALLOW_TRAILING_COMMA.getMask();
    private final static int OIRRHHOIICRIIOCRRRIOHIRCCOHCCR = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ALLOW_NUMERIC_LEADING_ZEROS.getMask();
    private final static int RIRRHOIROROHCICRCRRRCOHIORRIIC = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ALLOW_MISSING_VALUES.getMask();
    private final static int CCHCCOOHIRCCHHCOHHIRHOCCIRCOCR = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ALLOW_SINGLE_QUOTES.getMask();
    private final static int RCORCCCCIRCRCHHCIIOCHIICHIRIII = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ALLOW_UNQUOTED_FIELD_NAMES.getMask();
    private final static int ORIICORCIHHIOIOOROIORHORCORHOR = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ALLOW_COMMENTS.getMask();
    private final static int RHCCCOCIIICIRHHIIRIIOIIIHOHHHC = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ALLOW_YAML_COMMENTS.getMask();
    private final static int[] IRIIRCOCCCRCIIICRHOOOCHCIRIOCR = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCHCIRIHIICOCCIOHCIROCIOIIORRO();
    protected final static int[] ORIICHOCROORRROIRICIHHRCHRCIOR = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IRCRHRROCRCIRHHHRIOHRHOIIOIHOH();
    protected int OHCIIICCCRHCOCCHROCCHRIHCOCRCO;

    protected CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, int n, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super(oOOIOHCCCRHHIIRHHIORRIOIRORICO, n, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public final boolean OHCRIRICCRHCHIROOCIOHHICIRROHC() {
        return this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI && !this.OCRCICHCIHHRIOHIIHRROCIHOROHOH;
    }

    public void IICIHRORORIOCIRCCHRIRCRIHIOCCC() {
        this.OCRCICHCIHHRIOHIIHRROCIHOROHOH = true;
    }

    @Override
    protected char CRORCRICOCICCIRCOROIHIRHIHOOCI() {
        IHRRIHORRHOCOIOROOCIHROHHCOIRH.ORIRCHCOOCCROORCOCHHICCIOHOHCR();
        return ' ';
    }

    @Override
    public COIRICIRIIORIRCORHOHICHOHHHRHO IRROIIIHHCRRRCCHRRHHIRCHOCRIHI() {
        if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            if (this.RIROIROOICIHCRIHCCCIORICHROICR) {
                return null;
            }
            if (this.OCRCICHCIHHRIOHIIHRROCIHOROHOH) {
                if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO == COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE) {
                    return this.CIHHROHIHHRCRICOHHICROOHRICRIH();
                }
                return this.IROOORIRCOOIIIHRRICORCHIIOHCCI();
            }
            return COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
        }
        if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO == COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE) {
            return this.COHOOHOORCOCCICIRORRCRROHOICRR();
        }
        this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 0;
        this.OHOIOCRCRHHOCIIRROIRCOCOOCHCCI = this.CCCCIRIOHIHOCCOHIHHHCORCOHICRH + (long)this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        this.OCRORCCIOORICCHCOCIHCCIIOHOICI = null;
        int n = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
        switch (this.RHICROIHHHRHRICOIICHIIHRIICROR) {
            case 0: {
                return this.HCROOICRCOOIOIRIOOHOCCIIOCIIII(n);
            }
            case 1: {
                return this.HOHHRRCIRCIIOOOHROCIIHOOOCHRIR(n);
            }
            case 2: {
                return this.OICHHRHCIIROOHOIORCIHCCHRRIRIR(n);
            }
            case 3: {
                return this.RIRORCCHHRCOHRROOHCHRIIOHOHICO(n);
            }
            case 4: {
                return this.HIRCICROHHHRICIRIROOCRCHHCCHOR(n);
            }
            case 5: {
                return this.HOHHRRCIRCIIOOOHROCIIHOOOCHRIR(n);
            }
            case 6: {
                return this.ORHIICCCOCHOROCHIOHOHCCOHHOIOO(n);
            }
        }
        IHRRIHORRHOCOIOROOCIHROHHCOIRH.ORIRCHCOOCCROORCOCHHICCIOHOHCR();
        return null;
    }

    protected abstract byte RIIHRRCCRRRRORCRIHHRCHOOIIRCII();

    protected abstract int HIHRIRRRRORHHCHOCOCHHOCHRRIICO();

    protected abstract byte HCHCRRHROCHHHCRCHOOOHIICROOHIO(int var1);

    protected final COIRICIRIIORIRCORHOHICHOHHHRHO COHOOHOORCOCCICIRORRCRROHOICRR() {
        switch (this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO) {
            case 1: {
                return this.RHCHHHOOOORROHRROCROOHOIOHRHRO(this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR);
            }
            case 4: {
                return this.OICHHRHCIIROOHOIORCIHCCHRRIRIR(this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO());
            }
            case 5: {
                return this.RIRORCCHHRCOHRROOHCHRIIOHOHICO(this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO());
            }
            case 7: {
                return this.IOOIRIRICCIHRCHRIRIROHIRHICROH(this.HHRCCCCHIORROHCICIOHOHCRCIOOOI, this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, this.OOCCHOHRIOROCIORCCORROCORIORRC);
            }
            case 8: {
                return this.IRHIOOCHHORIOROOCRCIOHHRHIORIH();
            }
            case 9: {
                return this.RHOIROOICIIRHHIHICCHOCCHIOHROO(this.HHRCCCCHIORROHCICIOHOHCRCIOOOI, this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, this.OOCCHOHRIOROCIORCCORROCORIORRC);
            }
            case 10: {
                return this.RCIHRICOHHRRCHICIICHOHCCIROROH(this.HHRCCCCHIORROHCICIOHOHCRCIOOOI, this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, this.OOCCHOHRIOROCIORCCORROCORIORRC);
            }
            case 12: {
                return this.HOHHRRCIRCIIOOOHROCIIHOOOCHRIR(this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO());
            }
            case 15: {
                return this.RCROIIRHRHROCHCOHICIRICCICHOIO(this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO());
            }
            case 13: {
                return this.ORHIICCCOCHOROCHIOHOHCCOHHOIOO(this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO());
            }
            case 14: {
                return this.HIRCICROHHHRICIRIROOCRCHHCCHOR(this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO());
            }
            case 16: {
                return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("null", this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NULL);
            }
            case 17: {
                return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("true", this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_TRUE);
            }
            case 18: {
                return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("false", this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_FALSE);
            }
            case 19: {
                return this.RRRHRHICRHOCRRIIROORCHRHOICHCO(this.ICRIRCOCCCROCHHCCHRRIICRIHCIIC, this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR);
            }
            case 22: {
                return this.CRRCOORHHCCOCCCCCORCHIICIOORCO(this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO());
            }
            case 23: {
                return this.RIIHOHHICHOORCCHOIRRICROICIOHO(this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO());
            }
            case 24: {
                return this.HIOCCHHRICHHORHCIOOHCOOIHORIRR();
            }
            case 25: {
                return this.HHCCIOICCOHOHIIOCIHORRIRICOHOH();
            }
            case 26: {
                return this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OHRCOIRROHCOCCCROOCIIOHHCOCOHC(), this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HOHCIORICOCORHHHOOIHORCIRRCORH());
            }
            case 30: {
                return this.ICRHRIIHHCCOCIOCHCHOIIRRCICRIR();
            }
            case 31: {
                return this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(true, this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO());
            }
            case 32: {
                return this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(false, this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO());
            }
            case 40: {
                return this.IOOOIRHICHHRRRRIRORHHCRHHOHRHO();
            }
            case 42: {
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RCORHCHCCORHIOICHIHCOOHHHOOHHH((char)this.RCHHHRIHROOIHRIHCCIIHRICIRORHC(this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII()));
                if (this.OCHCOIIICCOROICICCIRCROOOCHIOR == 45) {
                    return this.RORRHCHHHRHRORRRCOORIRRCOCIHIC();
                }
                return this.IOOOIRHICHHRRRRIRORHHCRHHOHRHO();
            }
            case 43: {
                if (!this.RIHCHRHCOIHIIOIRIHOROCOCCCROHH(this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, this.OOCCHOHRIOROCIORCCORROCORIORRC, this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII())) {
                    return COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                }
                if (this.OCHCOIIICCOROICICCIRCROOOCHIOR == 45) {
                    return this.RORRHCHHHRHRORRRCOORIRRCOCIHIC();
                }
                return this.IOOOIRHICHHRRRRIRORHHCRHHOHRHO();
            }
            case 44: {
                if (!this.COCOIIIHIRCIHIRRROHHRIRIHHOOCR(this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, this.OOCCHOHRIOROCIORCCORROCORIORRC, this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII())) {
                    return COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                }
                if (this.OCHCOIIICCOROICICCIRCROOOCHIOR == 45) {
                    return this.RORRHCHHHRHRORRRCOORIRRCOCIHIC();
                }
                return this.IOOOIRHICHHRRRRIRORHHCRHHOHRHO();
            }
            case 41: {
                int n = this.OOCRHRIRROHCIHRRCOIROIHOCRIHRO(this.IICHRCOCOOOCOCIRHRCOCRRIIHHCHI, this.IRRCIIRIRHRROOIIORHHIHHHIHIHCR);
                if (n < 0) {
                    return COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                }
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RCORHCHCCORHIOICHIHCOOHHHOOHHH((char)n);
                if (this.OCHCOIIICCOROICICCIRCROOOCHIOR == 45) {
                    return this.RORRHCHHHRHRORRRCOORIRRCOCIHIC();
                }
                return this.IOOOIRHICHHRRRRIRORHHCRHHOHRHO();
            }
            case 45: {
                return this.RORRHCHHHRHRORRRCOORIRRCOCIHIC();
            }
            case 50: {
                return this.OOCHCCIRIRCOOHOIIRIROIHHHCHOHC();
            }
            case 51: {
                return this.IRRRRCCORHHCHCRROCCRCHCHRICICO(this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR);
            }
            case 52: {
                return this.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, true);
            }
            case 53: {
                return this.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, false);
            }
            case 54: {
                return this.ROORRIOOIHCRHOCOCOHOCOCORICROI(this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR);
            }
            case 55: {
                return this.OHCCROORHHHIICIROCRHHCOHCCRCII(this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR);
            }
        }
        IHRRIHORRHOCOIOROOCIHROHHCOIRH.ORIRCHCOOCCROORCOCHHICCIOHOHCR();
        return null;
    }

    protected final COIRICIRIIORIRCORHOHICHOHHHRHO CIHHROHIHHRCRICOHHICROOHRICRIH() {
        COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO = this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        switch (this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO) {
            case 3: {
                return this.IROOORIRCOOIIIHRRICORCHIIOHCCI();
            }
            case 12: {
                return this.IROOORIRCOOIIIHRRICORCHIIOHCCI();
            }
            case 16: {
                return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("null", this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NULL);
            }
            case 17: {
                return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("true", this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_TRUE);
            }
            case 18: {
                return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("false", this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR, COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_FALSE);
            }
            case 19: {
                return this.OCCCHHIHRHICCOOHIIHCIORIIRIHCH(this.ICRIRCOCCCROCHHCCHRRIICRIHCIIC, this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR);
            }
            case 50: {
                return this.IOHHHCIOOHIRCRRRCOHRHIOOCHHHCI();
            }
            case 24: 
            case 25: {
                return this.COCIOCRRHIIRIROIHICIROOIIHCHIR(0, "0");
            }
            case 26: {
                int n = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HOHCIORICOCORHHHOOIHORCIRRCORH();
                if (this.RCOHROOHRCHRORHCRHOIHHICIOCHIH) {
                    --n;
                }
                this.HOOOROHIRRCHOICIOHICCICOCHROII = n;
                return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT);
            }
            case 30: {
                this.OIRCIRICCOHRRRRICHROROIROCCIIH = 0;
            }
            case 32: {
                return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_FLOAT);
            }
            case 31: {
                this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(": was expecting fraction after exponent marker", COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_FLOAT);
            }
            case 52: 
            case 53: {
                this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(": was expecting closing '*/' for comment", COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE);
            }
            case 54: 
            case 55: {
                return this.IROOORIRCOOIIIHRRICORCHIIOHCCI();
            }
        }
        this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(": was expecting rest of token (internal state: " + this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO + ")", this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO);
        return cOIRICIRIIORIRCORHOHICHOHHHRHO;
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO HCROOICRCOOIOIRIOOHOCCIIOCIIII(int n) {
        if ((n &= 0xFF) == 239 && this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO != 1) {
            return this.RHCHHHOOOORROHRROCROOHOIOHRHRO(1);
        }
        while (n <= 32) {
            if (n != 32) {
                if (n == 10) {
                    ++this.RRRCOIOHICRCCOORIICRCOIIOOIHCI;
                    this.OHIRHCCICHIRRIROIIHOHIHCOOIRIR = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                } else if (n == 13) {
                    ++this.HICOICOROIROIOORCIICRIRCIORICR;
                    this.OHIRHCCICHIRRIROIIHOHIHCOOIRIR = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                } else if (n != 9) {
                    this.OHHOHHIRRROCOCORCOCHCCIOCOOROI(n);
                }
            }
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 3;
                if (this.RIROIROOICIHCRIHCCCIORICHROICR) {
                    return null;
                }
                if (this.OCRCICHCIHHRIOHIIHRROCIHOROHOH) {
                    return this.IROOORIRCOOIIIHRRICORCHIIOHCCI();
                }
                return COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            }
            n = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
        }
        return this.HOHHRRCIRCIIOOOHROCIIHOOOCHRIR(n);
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO RHCHHHOOOORROHRROCROOHOIOHRHRO(int n) {
        while (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI < this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            int n2 = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
            switch (n) {
                case 3: {
                    this.CCCCIRIOHIHOCCOHIHHHCORCOHICRH -= 3L;
                    return this.HCROOICRCOOIOIRIOOHOCCIIOCIIII(n2);
                }
                case 2: {
                    if (n2 == 191) break;
                    this.OCOIRIOIHHHOOIRICRIOCRORIIOROI("Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM", n2);
                    break;
                }
                case 1: {
                    if (n2 == 187) break;
                    this.OCOIRIOIHHHOOIRICRIOCRORIIOROI("Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM", n2);
                }
            }
            ++n;
        }
        this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
        this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 1;
        this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
        return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO OICHHRHCIIROOHOIORCIHCCHRRIRIR(int n) {
        String string;
        if (n <= 32 && (n = this.HRRRIRRHCHRRICIIOCCCOCOCHHCOCR(n)) <= 0) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 4;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        this.HOHHOIIIRRIRRORRHOIOOOCHORHIRO();
        if (n != 34) {
            if (n == 125) {
                return this.RROIOOROHHIOOROHCHIHRORIRHHHRR();
            }
            return this.RRHRRICOHHCRHHHCRRRIIHROOICIHO(n);
        }
        if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI + 13 <= this.RICOHIRIICHHICHROHHCIORRHIHCOI && (string = this.HRRHICOIICIRIHIOOOICHCRRIIRORC()) != null) {
            return this.IOOORRIIOHCOIHCCRIRHRCHORRIOCI(string);
        }
        return this.IOOIRIRICCIHRCHRIRIROHIRHICROH(0, 0, 0);
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO RIRORCCHHRCOHRROOHCHRIIOHOHICO(int n) {
        String string;
        int n2;
        if (n <= 32 && (n = this.HRRRIRRHCHRRICIIOCCCOCOCHHCOCR(n)) <= 0) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 5;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        if (n != 44) {
            if (n == 125) {
                return this.RROIOOROHHIOOROHCHIHRORIRHHHRR();
            }
            if (n == 35) {
                return this.OHCCROORHHHIICIROCRHHCOHCCRCII(5);
            }
            if (n == 47) {
                return this.IRRRRCCORHHCHCRROCCRCHCHRICICO(5);
            }
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO(n, "was expecting comma to separate " + this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.IHCRHCRHCHHIROCCCCHORICHHRIIRR() + " entries");
        }
        if ((n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI) >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 4;
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2);
        this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2 + 1;
        if (n <= 32 && (n = this.HRRRIRRHCHRRICIIOCCCOCOCHHCOCR(n)) <= 0) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 4;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        this.HOHHOIIIRRIRRORRHOIOOOCHORHIRO();
        if (n != 34) {
            if (n == 125 && (this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & IHIIIHRICIHHCROIIRROCRCHCRCRCI) != 0) {
                return this.RROIOOROHHIOOROHCHIHRORIRHHHRR();
            }
            return this.RRHRRICOHHCRHHHCRRRIIHROOICIHO(n);
        }
        if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI + 13 <= this.RICOHIRIICHHICHROHHCIORRHIHCOI && (string = this.HRRHICOIICIRIHIOOOICHCRRIIRORC()) != null) {
            return this.IOOORRIIOHCOIHCCRIRHRCHORRIOCI(string);
        }
        return this.IOOIRIRICCIHRCHRIRIROHIRHICROH(0, 0, 0);
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO HOHHRRCIRCIIOOOHROCIIHOOOCHRIR(int n) {
        if (n <= 32 && (n = this.HRRRIRRHCHRRICIIOCCCOCOCHHCOCR(n)) <= 0) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 12;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        this.HOHHOIIIRRIRRORRHOIOOOCHORHIRO();
        this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.CRICCCIHIRHICCCCHCOOOOCCIRHHHC();
        if (n == 34) {
            return this.HCOCOHIRCRCRHHRHHCRHIHHRHOCROC();
        }
        switch (n) {
            case 35: {
                return this.OHCCROORHHHIICIROCRHHCOHCCRCII(12);
            }
            case 43: {
                return this.HCICHCRICCRICOOCOCOOIOOROCRORC();
            }
            case 45: {
                return this.HIROIIHIICIHICRIOHHCROCROHCCRO();
            }
            case 47: {
                return this.IRRRRCCORHHCHCRROCCRCHCHRICICO(12);
            }
            case 46: {
                if (!this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.mappedFeature())) break;
                return this.RHIRROIHOHCHRCCOOCIOHCIHIOHIRH();
            }
            case 48: {
                return this.IOCRRCOOOOHCCIHRRHCICORRICIRRC();
            }
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: {
                return this.RROOHOHOHCRRHOOOCOHHOIRRHORHHH(n);
            }
            case 102: {
                return this.ICCCHOOIIHOIICCIICCRCCICCRCHRR();
            }
            case 110: {
                return this.ROICHIORICCIHRRHICHROHCHOCRRHI();
            }
            case 116: {
                return this.IRIRHRRHOOROCCROHRICIHCHICHRHO();
            }
            case 91: {
                return this.IIRRIIORHCCCRRRCHIRRIRHRCCICCR();
            }
            case 93: {
                return this.CHIHCOOCIORRRCCHHHICORRHCCHCCH();
            }
            case 123: {
                return this.RRIHRIIIOICCOHIRHOOCOOHOIIIRRO();
            }
            case 125: {
                return this.RROIOOROHHIOOROHCHIHRORIRHHHRR();
            }
        }
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(false, n);
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO ORHIICCCOCHOROCHIOHOHCCOHHOIOO(int n) {
        if (n <= 32 && (n = this.HRRRIRRHCHRRICIIOCCCOCOCHHCOCR(n)) <= 0) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 13;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        if (n != 44) {
            if (n == 93) {
                return this.CHIHCOOCIORRRCCHHHICORRHCCHCCH();
            }
            if (n == 125) {
                return this.RROIOOROHHIOOROHCHIHRORIRHHHRR();
            }
            if (n == 47) {
                return this.IRRRRCCORHHCHCRROCCRCHCHRICICO(13);
            }
            if (n == 35) {
                return this.OHCCROORHHHIICIROCRHHCOHCCRCII(13);
            }
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO(n, "was expecting comma to separate " + this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.IHCRHCRHCHHIROCCCCHORICHHRIIRR() + " entries");
        }
        this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.CRICCCIHIRHICCCCHCOOOOCCIRHHHC();
        int n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        if (n2 >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 15;
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2);
        this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2 + 1;
        if (n <= 32 && (n = this.HRRRIRRHCHRRICIIOCCCOCOCHHCOCR(n)) <= 0) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 15;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        this.HOHHOIIIRRIRRORRHOIOOOCHORHIRO();
        if (n == 34) {
            return this.HCOCOHIRCRCRHHRHHCRHIHHRHOCROC();
        }
        switch (n) {
            case 35: {
                return this.OHCCROORHHHIICIROCRHHCOHCCRCII(15);
            }
            case 43: {
                return this.HCICHCRICCRICOOCOCOOIOOROCRORC();
            }
            case 45: {
                return this.HIROIIHIICIHICRIOHHCROCROHCCRO();
            }
            case 47: {
                return this.IRRRRCCORHHCHCRROCCRCHCHRICICO(15);
            }
            case 48: {
                return this.IOCRRCOOOOHCCIHRRHCICORRICIRRC();
            }
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: {
                return this.RROOHOHOHCRRHOOOCOHHOIRRHORHHH(n);
            }
            case 102: {
                return this.ICCCHOOIIHOIICCIICCRCCICCRCHRR();
            }
            case 110: {
                return this.ROICHIORICCIHRRHICHROHCHOCRRHI();
            }
            case 116: {
                return this.IRIRHRRHOOROCCROHRICIHCHICHRHO();
            }
            case 91: {
                return this.IIRRIIORHCCCRRRCHIRRIRHRCCICCR();
            }
            case 93: {
                if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & IHIIIHRICIHHCROIIRROCRCHCRCRCI) == 0) break;
                return this.CHIHCOOCIORRRCCHHHICORRHCCHCCH();
            }
            case 123: {
                return this.RRIHRIIIOICCOHIRHOOCOOHOIIIRRO();
            }
            case 125: {
                if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & IHIIIHRICIHHCROIIRROCRCHCRCRCI) == 0) break;
                return this.RROIOOROHHIOOROHCHIHRORIRHHHRR();
            }
        }
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(true, n);
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO HIRCICROHHHRICIRIROOCRCHHCCHOR(int n) {
        int n2;
        if (n <= 32 && (n = this.HRRRIRRHCHRRICIIOCCCOCOCHHCOCR(n)) <= 0) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 14;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        if (n != 58) {
            if (n == 47) {
                return this.IRRRRCCORHHCHCRROCCRCHCHRICICO(14);
            }
            if (n == 35) {
                return this.OHCCROORHHHIICIROCRHHCOHCCRCII(14);
            }
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO(n, "was expecting a colon to separate field name and value");
        }
        if ((n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI) >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 12;
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2);
        this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2 + 1;
        if (n <= 32 && (n = this.HRRRIRRHCHRRICIIOCCCOCOCHHCOCR(n)) <= 0) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 12;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        this.HOHHOIIIRRIRRORRHOIOOOCHORHIRO();
        if (n == 34) {
            return this.HCOCOHIRCRCRHHRHHCRHIHHRHOCROC();
        }
        switch (n) {
            case 35: {
                return this.OHCCROORHHHIICIROCRHHCOHCCRCII(12);
            }
            case 43: {
                return this.HCICHCRICCRICOOCOCOOIOOROCRORC();
            }
            case 45: {
                return this.HIROIIHIICIHICRIOHHCROCROHCCRO();
            }
            case 47: {
                return this.IRRRRCCORHHCHCRROCCRCHCHRICICO(12);
            }
            case 48: {
                return this.IOCRRCOOOOHCCIHRRHCICORRICIRRC();
            }
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: {
                return this.RROOHOHOHCRRHOOOCOHHOIRRHORHHH(n);
            }
            case 102: {
                return this.ICCCHOOIIHOIICCIICCRCCICCRCHRR();
            }
            case 110: {
                return this.ROICHIORICCIHRRHICHROHCHOCRRHI();
            }
            case 116: {
                return this.IRIRHRRHOOROCCROHRICIHCHICHRHO();
            }
            case 91: {
                return this.IIRRIIORHCCCRRRCHIRRIRHRCCICCR();
            }
            case 123: {
                return this.RRIHRIIIOICCOHIRHOOCOOHOIIIRRO();
            }
        }
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(false, n);
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO RCROIIRHRHROCHCOHICIRICCICHOIO(int n) {
        if (n <= 32 && (n = this.HRRRIRRHCHRRICIIOCCCOCOCHHCOCR(n)) <= 0) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 15;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        this.HOHHOIIIRRIRRORRHOIOOOCHORHIRO();
        if (n == 34) {
            return this.HCOCOHIRCRCRHHRHHCRHIHHRHOCROC();
        }
        switch (n) {
            case 35: {
                return this.OHCCROORHHHIICIROCRHHCOHCCRCII(15);
            }
            case 43: {
                return this.HCICHCRICCRICOOCOCOOIOOROCRORC();
            }
            case 45: {
                return this.HIROIIHIICIHICRIOHHCROCROHCCRO();
            }
            case 47: {
                return this.IRRRRCCORHHCHCRROCCRCHCHRICICO(15);
            }
            case 48: {
                return this.IOCRRCOOOOHCCIHRRHCICORRICIRRC();
            }
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: {
                return this.RROOHOHOHCRRHOOOCOHHOIRRHORHHH(n);
            }
            case 102: {
                return this.ICCCHOOIIHOIICCIICCRCCICCRCHRR();
            }
            case 110: {
                return this.ROICHIORICCIHRRHICHROHCHOCRRHI();
            }
            case 116: {
                return this.IRIRHRRHOOROCCROHRICIHCHICHRHO();
            }
            case 91: {
                return this.IIRRIIORHCCCRRRCHIRRIRHRCCICCR();
            }
            case 93: {
                if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & IHIIIHRICIHHCROIIRROCRCHCRCRCI) == 0) break;
                return this.CHIHCOOCIORRRCCHHHICORRHCCHCCH();
            }
            case 123: {
                return this.RRIHRIIIOICCOHIRHOOCOOHOIIIRRO();
            }
            case 125: {
                if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & IHIIIHRICIHHCROIIRROCRCHCRCRCI) == 0) break;
                return this.RROIOOROHHIOOROHCHIHRORIRHHHRR();
            }
        }
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(true, n);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO ICOIIRIRRICCHHCCHRIHCHIROCOOHO(boolean bl, int n) {
        switch (n) {
            case 93: {
                if (!this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.CRRORHRIROOICIHICIOICRROOOCIOC()) break;
            }
            case 44: {
                if (!this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.OHOIRRORCCCORHOIHCICHCRRCOIOHO() && (this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & RIRRHOIROROHCICRCRRRCOHIORRIIC) != 0) {
                    --this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                    return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NULL);
                }
            }
            case 125: {
                break;
            }
            case 39: {
                if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & CCHCCOOHIRCCHHCOHHIRHOCCIRCOCR) == 0) break;
                return this.OOOHIOOIHROOICRRRHORIOCHCCHHIC();
            }
            case 43: {
                return this.RRRHRHICRHOCRRIIROORCHRHOICHCO(2, 1);
            }
            case 78: {
                return this.RRRHRHICRHOCRRIIROORCHRHOICHCO(0, 1);
            }
            case 73: {
                return this.RRRHRHICRHOCRRIIROORCHRHOICHCO(1, 1);
            }
        }
        this.RRHICHRIRRRCORIIIOICHIOIROCCRO(n, "expected a valid value " + this.CIHIIORIIHHRHRRHCROIHHHOHCHIIR());
        return null;
    }

    private final int HRRRIRRHCHRRICIIOCCCOCOCHHCOCR(int n) {
        do {
            if (n != 32) {
                if (n == 10) {
                    ++this.RRRCOIOHICRCCOORIICRCOIIOOIHCI;
                    this.OHIRHCCICHIRRIROIIHOHIHCOOIRIR = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                } else if (n == 13) {
                    ++this.HICOICOROIROIOORCIICRIRCIORICR;
                    this.OHIRHCCICHIRRIROIIHOHIHCOOIRIR = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                } else if (n != 9) {
                    this.OHHOHHIRRROCOCORCOCHCCIOCOOROI(n);
                }
            }
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI < this.RICOHIRIICHHICHROHHCIORRHIHCOI) continue;
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return 0;
        } while ((n = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO()) <= 32);
        return n;
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO IRRRRCCORHHCHCRROCCRCHCHRICICO(int n) {
        if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & ORIICORCIHHIOIOOROIORHORCORHOR) == 0) {
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 51;
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        byte by = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
        if (by == 42) {
            return this.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(n, false);
        }
        if (by == 47) {
            return this.ROORRIOOIHCRHOCOCOHOCOCORICROI(n);
        }
        this.RRHICHRIRRRCORIIIOICHIOIROCCRO(by & 0xFF, "was expecting either '*' or '/' for a comment");
        return null;
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO OHCCROORHHHIICIROCRHHCOHCCRCII(int n) {
        if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & RHCCCOCIIICIRHHIIRIIOIIIHOHHHC) == 0) {
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO(35, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_YAML_COMMENTS' not enabled for parser)");
        }
        while (true) {
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 55;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            int n2 = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
            if (n2 >= 32) continue;
            if (n2 == 10) {
                ++this.RRRCOIOHICRCCOORIICRCOIIOOIHCI;
                this.OHIRHCCICHIRRIROIIHOHIHCOOIRIR = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                break;
            }
            if (n2 == 13) {
                ++this.HICOICOROIROIOORCIICRIRCIORICR;
                this.OHIRHCCICHIRRIROIIHOHIHCOOIRIR = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                break;
            }
            if (n2 == 9) continue;
            this.OHHOHHIRRROCOCORCOCHCCIOCOOROI(n2);
        }
        return this.RCHCIRIHHIRICOOCCHHIHHRCOIRICO(n);
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO ROORRIOOIHCRHOCOCOHOCOCORICROI(int n) {
        while (true) {
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 54;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            int n2 = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
            if (n2 >= 32) continue;
            if (n2 == 10) {
                ++this.RRRCOIOHICRCCOORIICRCOIIOOIHCI;
                this.OHIRHCCICHIRRIROIIHOHIHCOOIRIR = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                break;
            }
            if (n2 == 13) {
                ++this.HICOICOROIROIOORCIICRIRCIORICR;
                this.OHIRHCCICHIRRIROIIHOHIHCOOIRIR = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                break;
            }
            if (n2 == 9) continue;
            this.OHHOHHIRRROCOCORCOCHCCIOCOOROI(n2);
        }
        return this.RCHCIRIHHIRICOOCCHHIHHRCOIRICO(n);
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO OICHIRCRICRRCCOCCIRIIOCOOHOHCR(int n, boolean bl) {
        while (true) {
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = bl ? 52 : 53;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            int n2 = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
            if (n2 < 32) {
                if (n2 == 10) {
                    ++this.RRRCOIOHICRCCOORIICRCOIIOOIHCI;
                    this.OHIRHCCICHIRRIROIIHOHIHCOOIRIR = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                } else if (n2 == 13) {
                    ++this.HICOICOROIROIOORCIICRIRCIORICR;
                    this.OHIRHCCICHIRRIROIIHOHIHCOOIRIR = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                } else if (n2 != 9) {
                    this.OHHOHHIRRROCOCORCOCHCCIOCOOROI(n2);
                }
            } else {
                if (n2 == 42) {
                    bl = true;
                    continue;
                }
                if (n2 == 47 && bl) break;
            }
            bl = false;
        }
        return this.RCHCIRIHHIRICOOCCHHIHHRCOIRICO(n);
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO RCHCIRIHHIRICOOCCHHIHHRCOIRICO(int n) {
        if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = n;
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        int n2 = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
        switch (n) {
            case 4: {
                return this.OICHHRHCIIROOHOIORCIHCCHRRIRIR(n2);
            }
            case 5: {
                return this.RIRORCCHHRCOHRROOHCHRIIOHOHICO(n2);
            }
            case 12: {
                return this.HOHHRRCIRCIIOOOHROCIIHOOOCHRIR(n2);
            }
            case 13: {
                return this.ORHIICCCOCHOROCHIOHOHCCOHHOIOO(n2);
            }
            case 14: {
                return this.HIRCICROHHHRICIRIROOCRCHHCCHOR(n2);
            }
            case 15: {
                return this.RCROIIRHRHROCHCOHICIRICCICHOIO(n2);
            }
        }
        IHRRIHORRHOCOIOROOCIHROHHCOIRH.ORIRCHCOOCCROORCOCHHICCIOHOHCR();
        return null;
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO ICCCHOOIIHOIICCIICCRCCICCRCHRR() {
        int n;
        int n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        if (n2 + 4 < this.RICOHIRIICHHICHROHHCIORRHIHCOI && this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) == 97 && this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) == 108 && this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) == 115 && this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) == 101 && ((n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2) & 0xFF) < 48 || n == 93 || n == 125)) {
            this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
            return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_FALSE);
        }
        this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 18;
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("false", 1, COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_FALSE);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO IRIRHRRHOOROCCROHRICIHCHICHRHO() {
        int n;
        int n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        if (n2 + 3 < this.RICOHIRIICHHICHROHHCIORRHIHCOI && this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) == 114 && this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) == 117 && this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) == 101 && ((n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2) & 0xFF) < 48 || n == 93 || n == 125)) {
            this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
            return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_TRUE);
        }
        this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 17;
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("true", 1, COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_TRUE);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO ROICHIORICCIHRRHICHROHCHOCRRHI() {
        int n;
        int n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        if (n2 + 3 < this.RICOHIRIICHHICHROHHCIORRHIHCOI && this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) == 117 && this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) == 108 && this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) == 108 && ((n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2) & 0xFF) < 48 || n == 93 || n == 125)) {
            this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
            return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NULL);
        }
        this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 16;
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("null", 1, COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NULL);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, int n, COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO) {
        int n2 = string.length();
        while (true) {
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            byte by = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
            if (n == n2) {
                if (by >= 48 && by != 93 && by != 125) break;
                return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(cOIRICIRIIORIRCORHOHICHOHHHRHO);
            }
            if (by != string.charAt(n)) break;
            ++n;
            ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        }
        this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 50;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RHRIIIOICIOOICOHOIHHIIRORHORIR(string, 0, n);
        return this.OOCHCCIRIRCOOHOIIRIROIHHHCHOHC();
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, int n, COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO) {
        if (n == string.length()) {
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = cOIRICIRIIORIRCORHOHICHOHHHRHO;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RHRIIIOICIOOICOHOIHHIIRORHORIR(string, 0, n);
        return this.IOHHHCIOOHIRCRRRCOHRHIOOCHHHCI();
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO RRRHRHICRHOCRRIIROORCHRHOICHCO(int n, int n2) {
        String string = this.CHHRIIHROOHOHCRRHCROORHOICOROR(n);
        int n3 = string.length();
        while (true) {
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.ICRIRCOCCCROCHHCCHRRIICRIHCIIC = n;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n2;
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 19;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            byte by = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
            if (n2 == n3) {
                if (by >= 48 && by != 93 && by != 125) break;
                return this.HOCRRCRICCROOIHHOCIRHCHOCRRCHR(n);
            }
            if (by != string.charAt(n2)) break;
            ++n2;
            ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        }
        this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 50;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RHRIIIOICIOOICOHOIHHIIRORHORIR(string, 0, n2);
        return this.OOCHCCIRIRCOOHOIIRIROIHHHCHOHC();
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO OCCCHHIHRHICCOOHIIHCIORIIRIHCH(int n, int n2) {
        String string = this.CHHRIIHROOHOHCRRHCROORHOICOROR(n);
        if (n2 == string.length()) {
            return this.HOCRRCRICCROOIHHOCIRHCHOCRRCHR(n);
        }
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RHRIIIOICIOOICOHOIHHIIRORHORIR(string, 0, n2);
        return this.IOHHHCIOOHIRCRRRCOHRHIOOCHHHCI();
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO OOCHCCIRIRCOOHOIIRIROIHHHCHOHC() {
        while (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI < this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            byte by = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
            char c = (char)by;
            if (Character.isJavaIdentifierPart(c)) {
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RCORHCHCCORHIOICHIHCOOHHHOOHHH(c);
                if (this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.size() < 256) continue;
            }
            return this.CRCIRIRHORICICICIIOCIHHIRRHRIO(this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RHOOOIROHOCCRHOCRROHOCICHOOCCC());
        }
        this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
        return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO IOHHHCIOOHIRCRRRCOHRHIOOCHHHCI() {
        return this.CRCIRIRHORICICICIIOCIHHIRRHRIO(this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RHOOOIROHOCCRHOCRROHOCICHOOCCC());
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO CRCIRIRHORICICICIIOCIHHIRRHRIO(String string) {
        this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Unrecognized token '%s': was expecting %s", this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RHOOOIROHOCCRHOCRROHOCICHOOCCC(), this.IHCCICRCICROIIOICHIHIOHOIORHIR());
        return COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO RHIRROIHOHCHRCCOOCIOHCIHIOHIRH() {
        this.RCOHROOHRCHRORHCRHOIHHICIOCHIH = false;
        this.HOOOROHIRRCHOICIOHICCICOCHROII = 0;
        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
        return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, 0, 46);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO RROOHOHOHCRRHOOOCOHHOIRRHORHHH(int n) {
        this.RCOHROOHRCHRORHCRHOIHHICIOCHIH = false;
        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
        cArray[0] = (char)n;
        if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 26;
            this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(1);
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        int n2 = 1;
        n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(this.OIHIIRCIOHIHHIRHOCRRHHROROROOI) & 0xFF;
        while (true) {
            if (n < 48) {
                if (n != 46) break;
                this.HOOOROHIRRCHOICIOHICCICOCHROII = n2;
                ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, n2, n);
            }
            if (n > 57) {
                if (n != 101 && n != 69) break;
                this.HOOOROHIRRCHOICIOHICCICOCHROII = n2;
                ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, n2, n);
            }
            if (n2 >= cArray.length) {
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH();
            }
            cArray[n2++] = (char)n;
            if (++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 26;
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(this.OIHIIRCIOHIHHIRHOCRRHHROROROOI) & 0xFF;
        }
        this.HOOOROHIRRCHOICIOHICCICOCHROII = n2;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO HIROIIHIICIHICRIOHHCROCROHCCRO() {
        this.RCOHROOHRCHRORHCRHOIHHICIOCHIH = true;
        if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 23;
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        int n = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
        if (n <= 48) {
            if (n == 48) {
                return this.HHCCIOICCOHOHIIOCIHORRIRICOHOH();
            }
            this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n, "expected digit (0-9) to follow minus sign, for valid numeric value");
        } else if (n > 57) {
            if (n == 73) {
                return this.RRRHRHICRHOCRRIIROORCHRHOICHCO(3, 2);
            }
            this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n, "expected digit (0-9) to follow minus sign, for valid numeric value");
        }
        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
        cArray[0] = 45;
        cArray[1] = (char)n;
        if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 26;
            this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(2);
            this.HOOOROHIRRCHOICIOHICCICOCHROII = 1;
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
        int n2 = 2;
        while (true) {
            if (n < 48) {
                if (n != 46) break;
                this.HOOOROHIRRCHOICIOHICCICOCHROII = n2 - 1;
                ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, n2, n);
            }
            if (n > 57) {
                if (n != 101 && n != 69) break;
                this.HOOOROHIRRCHOICIOHICCICOCHROII = n2 - 1;
                ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, n2, n);
            }
            if (n2 >= cArray.length) {
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH();
            }
            cArray[n2++] = (char)n;
            if (++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 26;
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(this.OIHIIRCIOHIHHIRHOCRRHHROROROOI) & 0xFF;
        }
        this.HOOOROHIRRCHOICIOHICCICOCHROII = n2 - 1;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO HCICHCRICCRICOOCOCOOIOOROCRORC() {
        this.RCOHROOHRCHRORHCRHOIHHICIOCHIH = false;
        if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 22;
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        int n = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
        if (n <= 48) {
            if (n == 48) {
                if (!this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.mappedFeature())) {
                    this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow");
                }
                return this.HOHRCHCROCIHHCIHOICCCHCRCCIHHC();
            }
            this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n, "expected digit (0-9) to follow plus sign, for valid numeric value");
        } else if (n > 57) {
            if (n == 73) {
                return this.RRRHRHICRHOCRRIIROORCHRHOICHCO(2, 2);
            }
            this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n, "expected digit (0-9) to follow plus sign, for valid numeric value");
        }
        if (!this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.mappedFeature())) {
            this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow");
        }
        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
        cArray[0] = 43;
        cArray[1] = (char)n;
        if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 26;
            this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(2);
            this.HOOOROHIRRCHOICIOHICCICOCHROII = 1;
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
        int n2 = 2;
        while (true) {
            if (n < 48) {
                if (n != 46) break;
                this.HOOOROHIRRCHOICIOHICCICOCHROII = n2 - 1;
                ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, n2, n);
            }
            if (n > 57) {
                if (n != 101 && n != 69) break;
                this.HOOOROHIRRCHOICIOHICCICOCHROII = n2 - 1;
                ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, n2, n);
            }
            if (n2 >= cArray.length) {
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH();
            }
            cArray[n2++] = (char)n;
            if (++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 26;
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(this.OIHIIRCIOHIHHIRHOCRRHHROROROOI) & 0xFF;
        }
        this.HOOOROHIRRCHOICIOHICCICOCHROII = n2 - 1;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO IOCRRCOOOOHCCIHRRHCICORRICIRRC() {
        int n;
        int n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        if (n2 >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 24;
            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
        }
        if ((n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) & 0xFF) < 48) {
            if (n == 46) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                this.HOOOROHIRRCHOICIOHICCICOCHROII = 1;
                char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
                cArray[0] = 48;
                return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, 1, n);
            }
        } else if (n > 57) {
            if (n == 101 || n == 69) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                this.HOOOROHIRRCHOICIOHICCICOCHROII = 1;
                char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
                cArray[0] = 48;
                return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, 1, n);
            }
            if (n != 93 && n != 125) {
                this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
        } else {
            return this.HIOCCHHRICHHORHCIOOHCOOIHORIRR();
        }
        return this.COCIOCRRHIIRIROIHICIROOIIHCHIR(0, "0");
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO RIIHOHHICHOORCCHOIRRICROICIOHO(int n) {
        return this.OCOIRIOIHHHOOIRICRIOCRORIIOROI(n, true);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO CRRCOORHHCCOCCCCCORCHIICIOORCO(int n) {
        return this.OCOIRIOIHHHOOIRICRIOCRORIIOROI(n, false);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO OCOIRIOIHHHOOIRICRIOCRORIIOROI(int n, boolean bl) {
        Object object;
        if (n <= 48) {
            if (n == 48) {
                if (bl) {
                    return this.HHCCIOICCOHOHIIOCIHORRIRICOHOH();
                }
                if (!this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.mappedFeature())) {
                    this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow");
                }
                return this.HOHRCHCROCIHHCIHOICCCHCRCCIHHC();
            }
            if (n == 46 && this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.mappedFeature())) {
                if (bl) {
                    --this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                    return this.HHCCIOICCOHOHIIOCIHORRIRICOHOH();
                }
                if (!this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.mappedFeature())) {
                    this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow");
                }
                --this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                return this.HOHRCHCROCIHHCIHOICCCHCRCCIHHC();
            }
            object = bl ? "expected digit (0-9) to follow minus sign, for valid numeric value" : "expected digit (0-9) for valid numeric value";
            this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n, (String)object);
        } else if (n > 57) {
            if (n == 73) {
                int n2 = bl ? 3 : 2;
                return this.RRRHRHICRHOCRRIIROORCHRHOICHCO(n2, 2);
            }
            object = bl ? "expected digit (0-9) to follow minus sign, for valid numeric value" : "expected digit (0-9) for valid numeric value";
            this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n, (String)object);
        }
        if (!bl && !this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.mappedFeature())) {
            this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow");
        }
        object = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
        object[0] = bl ? 45 : 43;
        object[1] = (char)n;
        this.HOOOROHIRRCHOICIOHICCICOCHROII = 1;
        return this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((char[])object, 2);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO HIOCCHHRICHHORHCIOOHCOOIHORIRR() {
        block7: {
            int n;
            do {
                if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                    this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 24;
                    this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                    return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
                }
                n = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
                if (n < 48) {
                    if (n == 46) {
                        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
                        cArray[0] = 48;
                        this.HOOOROHIRRCHOICIOHICCICOCHROII = 1;
                        return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, 1, n);
                    }
                    break block7;
                }
                if (n > 57) {
                    if (n == 101 || n == 69) {
                        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
                        cArray[0] = 48;
                        this.HOOOROHIRRCHOICIOHICCICOCHROII = 1;
                        return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, 1, n);
                    }
                    if (n != 93 && n != 125) {
                        this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                    }
                    break block7;
                }
                if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & OIRRHHOIICRIIOCRRRIOHIRCCOHCCR) != 0) continue;
                this.RIICIOCOIHRHHORIICRRHROOOIIOCH("Leading zeroes not allowed");
            } while (n == 48);
            char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
            cArray[0] = (char)n;
            this.HOOOROHIRRCHOICIOHICCICOCHROII = 1;
            return this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(cArray, 1);
        }
        --this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        return this.COCIOCRRHIIRIROIHICIROOIIHCHIR(0, "0");
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO HHCCIOICCOHOHIIOCIHORRIRICOHOH() {
        return this.OHCORORRIHCCIIOHCIRIOHOHCHHHIO(true);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO HOHRCHCROCIHHCIHOICCCHCRCCIHHC() {
        return this.OHCORORRIHCCIIOHCIRIOHOHCHHHIO(false);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO OHCORORRIHCCIIOHCIRIOHOHCHHHIO(boolean bl) {
        block7: {
            int n;
            do {
                if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                    this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = bl ? 25 : 24;
                    this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                    return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
                }
                n = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
                if (n < 48) {
                    if (n == 46) {
                        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
                        cArray[0] = bl ? 45 : 43;
                        cArray[1] = 48;
                        this.HOOOROHIRRCHOICIOHICCICOCHROII = 1;
                        return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, 2, n);
                    }
                    break block7;
                }
                if (n > 57) {
                    if (n == 101 || n == 69) {
                        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
                        cArray[0] = bl ? 45 : 43;
                        cArray[1] = 48;
                        this.HOOOROHIRRCHOICIOHICCICOCHROII = 1;
                        return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, 2, n);
                    }
                    if (n != 93 && n != 125) {
                        this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                    }
                    break block7;
                }
                if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & OIRRHHOIICRIIOCRRRIOHIRCCOHCCR) != 0) continue;
                this.RIICIOCOIHRHHORIICRRHROOOIIOCH("Leading zeroes not allowed");
            } while (n == 48);
            char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
            cArray[0] = bl ? 45 : 43;
            cArray[1] = (char)n;
            this.HOOOROHIRRCHOICIOHICCICOCHROII = 1;
            return this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(cArray, 2);
        }
        --this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        return this.COCIOCRRHIIRIROIHICIROOIIHCHIR(0, "0");
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO HRIIORRRCCIIHRRIOHOHHIHROCIOHI(char[] cArray, int n) {
        int n2;
        int n3 = n2 = this.RCOHROOHRCHRORHCRHOIHHICIOCHIH ? -1 : 0;
        while (true) {
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 26;
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            int n4 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(this.OIHIIRCIOHIHHIRHOCRRHHROROROOI) & 0xFF;
            if (n4 < 48) {
                if (n4 != 46) break;
                this.HOOOROHIRRCHOICIOHICCICOCHROII = n + n2;
                ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, n, n4);
            }
            if (n4 > 57) {
                if (n4 != 101 && n4 != 69) break;
                this.HOOOROHIRRCHOICIOHICCICOCHROII = n + n2;
                ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                return this.HHIICHROIRHHCIRCIIOCOOHICCRIOC(cArray, n, n4);
            }
            ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
            if (n >= cArray.length) {
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH();
            }
            cArray[n++] = (char)n4;
        }
        this.HOOOROHIRRCHOICIOHICCICOCHROII = n + n2;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO HHIICHROIRHHCIRCIIOCOOHICCRIOC(char[] cArray, int n, int n2) {
        int n3 = 0;
        if (n2 == 46) {
            if (n >= cArray.length) {
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH();
            }
            cArray[n++] = 46;
            while (true) {
                if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                    this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
                    this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 30;
                    this.HHROOIHHIRRHHRIRROIIOORORRHROR = n3;
                    this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                    return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
                }
                n2 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
                if (n2 < 48 || n2 > 57) {
                    n2 &= 0xFF;
                    if (n3 != 0 || this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS.mappedFeature())) break;
                    this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n2, "Decimal point not followed by a digit");
                    break;
                }
                if (n >= cArray.length) {
                    cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH();
                }
                cArray[n++] = (char)n2;
                ++n3;
            }
        }
        this.HHROOIHHIRRHHRIRROIIOORORRHROR = n3;
        int n4 = 0;
        if (n2 == 101 || n2 == 69) {
            if (n >= cArray.length) {
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH();
            }
            cArray[n++] = (char)n2;
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 31;
                this.OIRCIRICCOHRRRRICHROROIROCCIIH = 0;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            n2 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
            if (n2 == 45 || n2 == 43) {
                if (n >= cArray.length) {
                    cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH();
                }
                cArray[n++] = (char)n2;
                if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                    this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
                    this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 32;
                    this.OIRCIRICCOHRRRRICHROROIROCCIIH = 0;
                    this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                    return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
                }
                n2 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
            }
            while (n2 >= 48 && n2 <= 57) {
                ++n4;
                if (n >= cArray.length) {
                    cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH();
                }
                cArray[n++] = (char)n2;
                if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                    this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
                    this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 32;
                    this.OIRCIRICCOHRRRRICHROROIROCCIIH = n4;
                    this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                    return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
                }
                n2 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
            }
            n2 &= 0xFF;
            if (n4 == 0) {
                this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n2, "Exponent indicator not followed by a digit");
            }
        }
        --this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
        this.OIRCIRICCOHRRRRICHROROIROCCIIH = n4;
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_FLOAT);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO ICRHRIIHHCCOCIOCHCHOIIRRCICRIR() {
        int n = this.HHROOIHHIRRHHRIRROIIOORORRHROR;
        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OHRCOIRROHCOCCCROOCIIOHHCOCOHC();
        int n2 = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HOHCIORICOCORHHHOOIHORCIRRCORH();
        byte by = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
        boolean bl = true;
        while (bl) {
            if (by >= 48 && by <= 57) {
                ++n;
                if (n2 >= cArray.length) {
                    cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH();
                }
                cArray[n2++] = (char)by;
                if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                    this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
                    this.HHROOIHHIRRHHRIRROIIOORORRHROR = n;
                    return COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                }
                by = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
                continue;
            }
            if (by == 102 || by == 100 || by == 70 || by == 68) {
                this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(by, "JSON does not support parsing numbers that have 'f' or 'd' suffixes");
                continue;
            }
            if (by == 46) {
                this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(by, "Cannot parse number with more than one decimal point");
                continue;
            }
            bl = false;
        }
        if (n == 0 && !this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS.mappedFeature())) {
            this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(by, "Decimal point not followed by a digit");
        }
        this.HHROOIHHIRRHHRIRROIIOORORRHROR = n;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
        if (by == 101 || by == 69) {
            this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RCORHCHCCORHIOICHIHCOOHHHOOHHH((char)by);
            this.OIRCIRICCOHRRRRICHROROIROCCIIH = 0;
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 31;
                return COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            }
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 32;
            return this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(true, this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO());
        }
        --this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
        this.OIRCIRICCOHRRRRICHROROIROCCIIH = 0;
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_FLOAT);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO HRIIORRRCCIIHRRIOHOHHIHROCIOHI(boolean bl, int n) {
        if (bl) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 32;
            if (n == 45 || n == 43) {
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RCORHCHCCORHIOICHIHCOOHHHOOHHH((char)n);
                if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                    this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 32;
                    this.OIRCIRICCOHRRRRICHROROIROCCIIH = 0;
                    return COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                }
                n = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
            }
        }
        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OHRCOIRROHCOCCCROOCIIOHHCOCOHC();
        int n2 = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HOHCIORICOCORHHHOOIHORCIRRCORH();
        int n3 = this.OIRCIRICCOHRRRRICHROROIROCCIIH;
        while (n >= 48 && n <= 57) {
            ++n3;
            if (n2 >= cArray.length) {
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH();
            }
            cArray[n2++] = (char)n;
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
                this.OIRCIRICCOHRRRRICHROROIROCCIIH = n3;
                return COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
            }
            n = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
        }
        n &= 0xFF;
        if (n3 == 0) {
            this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n, "Exponent indicator not followed by a digit");
        }
        --this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
        this.OIRCIRICCOHRRRRICHROROIROCCIIH = n3;
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_FLOAT);
    }

    private final String HRRHICOIICIRIHIOOOICHCRRIIRORC() {
        int n;
        int[] nArray = ORIICHOCROORRROIRICIHHRCHRCIOR;
        int n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        if (nArray[n = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) & 0xFF] == 0) {
            int n3;
            if (nArray[n3 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) & 0xFF] == 0) {
                int n4 = n << 8 | n3;
                if (nArray[n3 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) & 0xFF] == 0) {
                    n4 = n4 << 8 | n3;
                    if (nArray[n3 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) & 0xFF] == 0) {
                        n4 = n4 << 8 | n3;
                        if (nArray[n3 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) & 0xFF] == 0) {
                            this.ORRHHIHHORHHROOOROICOCCIOCIHIC = n4;
                            return this.IHCOIIOCRIRIRIOIHHRIRCIIOHCHIH(n2, n3);
                        }
                        if (n3 == 34) {
                            this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                            return this.HHCICROCIOHICHCIIRRHCIOIHHCIOR(n4, 4);
                        }
                        return null;
                    }
                    if (n3 == 34) {
                        this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                        return this.HHCICROCIOHICHCIIRRHCIOIHHCIOR(n4, 3);
                    }
                    return null;
                }
                if (n3 == 34) {
                    this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                    return this.HHCICROCIOHICHCIIRRHCIOIHHCIOR(n4, 2);
                }
                return null;
            }
            if (n3 == 34) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                return this.HHCICROCIOHICHCIIRRHCIOIHHCIOR(n, 1);
            }
            return null;
        }
        if (n == 34) {
            this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
            return "";
        }
        return null;
    }

    private final String IHCOIIOCRIRIRIOIHHRIRCIIOHCHIH(int n, int n2) {
        int n3;
        int[] nArray = ORIICHOCROORRROIRICIHHRCHRCIOR;
        if (nArray[n3 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n++) & 0xFF] == 0) {
            n2 = n2 << 8 | n3;
            if (nArray[n3 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n++) & 0xFF] == 0) {
                n2 = n2 << 8 | n3;
                if (nArray[n3 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n++) & 0xFF] == 0) {
                    n2 = n2 << 8 | n3;
                    if (nArray[n3 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n++) & 0xFF] == 0) {
                        return this.CROHOCIHCIORCIRRCHOHHRORIOHRHH(n, n3, n2);
                    }
                    if (n3 == 34) {
                        this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n;
                        return this.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(this.ORRHHIHHORHHROOOROICOCCIOCIHIC, n2, 4);
                    }
                    return null;
                }
                if (n3 == 34) {
                    this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n;
                    return this.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(this.ORRHHIHHORHHROOOROICOCCIOCIHIC, n2, 3);
                }
                return null;
            }
            if (n3 == 34) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n;
                return this.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(this.ORRHHIHHORHHROOOROICOCCIOCIHIC, n2, 2);
            }
            return null;
        }
        if (n3 == 34) {
            this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n;
            return this.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(this.ORRHHIHHORHHROOOROICOCCIOCIHIC, n2, 1);
        }
        return null;
    }

    private final String CROHOCIHCIORCIRRCHOHHRORIOHRHH(int n, int n2, int n3) {
        int n4;
        int[] nArray = ORIICHOCROORRROIRICIHHRCHRCIOR;
        if (nArray[n4 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n++) & 0xFF] != 0) {
            if (n4 == 34) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n;
                return this.IHIHROICRRHCROCIIIOOHIIHICORIH(this.ORRHHIHHORHHROOOROICOCCIOCIHIC, n3, n2, 1);
            }
            return null;
        }
        n2 = n2 << 8 | n4;
        if (nArray[n4 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n++) & 0xFF] != 0) {
            if (n4 == 34) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n;
                return this.IHIHROICRRHCROCIIIOOHIIHICORIH(this.ORRHHIHHORHHROOOROICOCCIOCIHIC, n3, n2, 2);
            }
            return null;
        }
        n2 = n2 << 8 | n4;
        if (nArray[n4 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n++) & 0xFF] != 0) {
            if (n4 == 34) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n;
                return this.IHIHROICRRHCROCIIIOOHIIHICORIH(this.ORRHHIHHORHHROOOROICOCCIOCIHIC, n3, n2, 3);
            }
            return null;
        }
        n2 = n2 << 8 | n4;
        if ((n4 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n++) & 0xFF) == 34) {
            this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n;
            return this.IHIHROICRRHCROCIIIOOHIIHICORIH(this.ORRHHIHHORHHROOOROICOCCIOCIHIC, n3, n2, 4);
        }
        return null;
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO IOOIRIRICCIHRCHRIRIROHIRHICROH(int n, int n2, int n3) {
        int[] nArray = this.HRRORRHCIIOHHICOROOHCHOCICCIII;
        int[] nArray2 = ORIICHOCROORRROIRICIHHRCHRCIOR;
        while (true) {
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHRCCCCHIORROHCICIOHOHCRCIOOOI = n;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n2;
                this.OOCCHOHRIOROCIORCCORROCORIORRC = n3;
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 7;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            int n4 = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
            if (nArray2[n4] == 0) {
                if (n3 < 4) {
                    ++n3;
                    n2 = n2 << 8 | n4;
                    continue;
                }
                if (n >= nArray.length) {
                    this.HRRORRHCIIOHHICOROOHCHOCICCIII = nArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(nArray, nArray.length);
                }
                nArray[n++] = n2;
                n2 = n4;
                n3 = 1;
                continue;
            }
            if (n4 == 34) break;
            if (n4 != 92) {
                this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n4, "name");
            } else {
                n4 = this.OIOOROOOHOIHICCIRHROCOIHCCIRRR();
                if (n4 < 0) {
                    this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 8;
                    this.OCHCOIIICCOROICICCIRCROOOCHIOR = 7;
                    this.HHRCCCCHIORROHCICIOHOHCRCIOOOI = n;
                    this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n2;
                    this.OOCCHOHRIOROCIORCCORROCORIORRC = n3;
                    this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                    return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
                }
            }
            if (n >= nArray.length) {
                this.HRRORRHCIIOHHICOROOHCHOCICCIII = nArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(nArray, nArray.length);
            }
            if (n4 > 127) {
                if (n3 >= 4) {
                    nArray[n++] = n2;
                    n2 = 0;
                    n3 = 0;
                }
                if (n4 < 2048) {
                    n2 = n2 << 8 | (0xC0 | n4 >> 6);
                    ++n3;
                } else {
                    n2 = n2 << 8 | (0xE0 | n4 >> 12);
                    if (++n3 >= 4) {
                        nArray[n++] = n2;
                        n2 = 0;
                        n3 = 0;
                    }
                    n2 = n2 << 8 | (0x80 | n4 >> 6 & 0x3F);
                    ++n3;
                }
                n4 = 0x80 | n4 & 0x3F;
            }
            if (n3 < 4) {
                ++n3;
                n2 = n2 << 8 | n4;
                continue;
            }
            nArray[n++] = n2;
            n2 = n4;
            n3 = 1;
        }
        if (n3 > 0) {
            if (n >= nArray.length) {
                this.HRRORRHCIIOHHICOROOHCHOCICCIII = nArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(nArray, nArray.length);
            }
            nArray[n++] = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHORIORCORHCCCIHHHIICHIHOHICIC(n2, n3);
        } else if (n == 0) {
            return this.IOOORRIIOHCOIHCCRIRHRCHORRIOCI("");
        }
        String string = this.CHRICCHRORHIOHROHHRRHHIHCCORRI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(nArray, n);
        if (string == null) {
            string = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(nArray, n, n3);
        }
        return this.IOOORRIIOHCOIHCCRIRHRCHORRIOCI(string);
    }

    private COIRICIRIIORIRCORHOHICHOHHHRHO RRHRRICOHHCRHHHCRRRIIHROOICIHO(int n) {
        int[] nArray;
        switch (n) {
            case 35: {
                if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & RHCCCOCIIICIRHHIIRIIOIIIHOHHHC) == 0) break;
                return this.OHCCROORHHHIICIROCRHHCOHCCRCII(4);
            }
            case 47: {
                return this.IRRRRCCORHHCHCRROCCRCHCHRICICO(4);
            }
            case 39: {
                if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & CCHCCOOHIRCCHHCOHHIRHOCCIRCOCR) == 0) break;
                return this.RHOIROOICIIRHHIHICCHOCCHIOHROO(0, 0, 0);
            }
            case 93: {
                return this.CHIHCOOCIORRRCCHHHICORRHCCHCCH();
            }
        }
        if ((this.RHCIOHROCRIRRRIRIIRHHIRIHHCCIO & RCORCCCCIRCRCHHCIIOCHIICHIRIII) == 0) {
            char c = (char)n;
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO(c, "was expecting double-quote to start field name");
        }
        if ((nArray = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HIHOOHHRCCHRROHROIRCCROCIIOORO())[n] != 0) {
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO(n, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        return this.RCIHRICOHHRRCHICIICHOHCCIROROH(0, n, 1);
    }

    private COIRICIRIIORIRCORHOHICHOHHHRHO RCIHRICOHHRRCHICIICHOHCCIROROH(int n, int n2, int n3) {
        String string;
        int[] nArray = this.HRRORRHCIIOHHICOROOHCHOCICCIII;
        int[] nArray2 = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HIHOOHHRCCHRROHROIRCCROCIIOORO();
        while (true) {
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHRCCCCHIORROHCICIOHOHCRCIOOOI = n;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n2;
                this.OOCCHOHRIOROCIORCCORROCORIORRC = n3;
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 10;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            int n4 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(this.OIHIIRCIOHIHHIRHOCRRHHROROROOI) & 0xFF;
            if (nArray2[n4] != 0) break;
            ++this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
            if (n3 < 4) {
                ++n3;
                n2 = n2 << 8 | n4;
                continue;
            }
            if (n >= nArray.length) {
                this.HRRORRHCIIOHHICOROOHCHOCICCIII = nArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(nArray, nArray.length);
            }
            nArray[n++] = n2;
            n2 = n4;
            n3 = 1;
        }
        if (n3 > 0) {
            if (n >= nArray.length) {
                this.HRRORRHCIIOHHICOROOHCHOCICCIII = nArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(nArray, nArray.length);
            }
            nArray[n++] = n2;
        }
        if ((string = this.CHRICCHRORHIOHROHHRRHHIHCCORRI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(nArray, n)) == null) {
            string = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(nArray, n, n3);
        }
        return this.IOOORRIIOHCOIHCCRIRHRCHORRIOCI(string);
    }

    private COIRICIRIIORIRCORHOHICHOHHHRHO RHOIROOICIIRHHIHICCHOCCHIOHROO(int n, int n2, int n3) {
        int[] nArray = this.HRRORRHCIIOHHICOROOHCHOCICCIII;
        int[] nArray2 = ORIICHOCROORRROIRICIHHRCHRCIOR;
        while (true) {
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHRCCCCHIORROHCICIOHOHCRCIOOOI = n;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n2;
                this.OOCCHOHRIOROCIORCCORROCORIORRC = n3;
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 9;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            int n4 = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
            if (n4 == 39) break;
            if (n4 != 34 && nArray2[n4] != 0) {
                if (n4 != 92) {
                    this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n4, "name");
                } else {
                    n4 = this.OIOOROOOHOIHICCIRHROCOIHCCIRRR();
                    if (n4 < 0) {
                        this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 8;
                        this.OCHCOIIICCOROICICCIRCROOOCHIOR = 9;
                        this.HHRCCCCHIORROHCICIOHOHCRCIOOOI = n;
                        this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n2;
                        this.OOCCHOHRIOROCIORCCORROCORIORRC = n3;
                        this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                        return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
                    }
                }
                if (n4 > 127) {
                    if (n3 >= 4) {
                        if (n >= nArray.length) {
                            this.HRRORRHCIIOHHICOROOHCHOCICCIII = nArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(nArray, nArray.length);
                        }
                        nArray[n++] = n2;
                        n2 = 0;
                        n3 = 0;
                    }
                    if (n4 < 2048) {
                        n2 = n2 << 8 | (0xC0 | n4 >> 6);
                        ++n3;
                    } else {
                        n2 = n2 << 8 | (0xE0 | n4 >> 12);
                        if (++n3 >= 4) {
                            if (n >= nArray.length) {
                                this.HRRORRHCIIOHHICOROOHCHOCICCIII = nArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(nArray, nArray.length);
                            }
                            nArray[n++] = n2;
                            n2 = 0;
                            n3 = 0;
                        }
                        n2 = n2 << 8 | (0x80 | n4 >> 6 & 0x3F);
                        ++n3;
                    }
                    n4 = 0x80 | n4 & 0x3F;
                }
            }
            if (n3 < 4) {
                ++n3;
                n2 = n2 << 8 | n4;
                continue;
            }
            if (n >= nArray.length) {
                this.HRRORRHCIIOHHICOROOHCHOCICCIII = nArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(nArray, nArray.length);
            }
            nArray[n++] = n2;
            n2 = n4;
            n3 = 1;
        }
        if (n3 > 0) {
            if (n >= nArray.length) {
                this.HRRORRHCIIOHHICOROOHCHOCICCIII = nArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(nArray, nArray.length);
            }
            nArray[n++] = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHORIORCORHCCCIHHHIICHIHOHICIC(n2, n3);
        } else if (n == 0) {
            return this.IOOORRIIOHCOIHCCRIRHRCHORRIOCI("");
        }
        String string = this.CHRICCHRORHIOHROHHRRHHIHCCORRI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(nArray, n);
        if (string == null) {
            string = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(nArray, n, n3);
        }
        return this.IOOORRIIOHCOIHCCRIRHRCHORRIOCI(string);
    }

    protected final COIRICIRIIORIRCORHOHICHOHHHRHO IRHIOOCHHORIOROOCRCIOHHRHIORIH() {
        int n = this.OOCRHRIRROHCIHRRCOIROIHOCRIHRO(this.IICHRCOCOOOCOCIRHRCOCRRIIHHCHI, this.IRRCIIRIRHRROOIIORHHIHHHIHIHCR);
        if (n < 0) {
            this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 8;
            return COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
        }
        if (this.HHRCCCCHIORROHCICIOHOHCRCIOOOI >= this.HRRORRHCIIOHHICOROOHCHOCICCIII.length) {
            this.HRRORRHCIIOHHICOROOHCHOCICCIII = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HRRORRHCIIOHHICOROOHCHOCICCIII, 32);
        }
        int n2 = this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR;
        int n3 = this.OOCCHOHRIOROCIORCCORROCORIORRC;
        if (n > 127) {
            if (n3 >= 4) {
                this.HRRORRHCIIOHHICOROOHCHOCICCIII[this.HHRCCCCHIORROHCICIOHOHCRCIOOOI++] = n2;
                n2 = 0;
                n3 = 0;
            }
            if (n < 2048) {
                n2 = n2 << 8 | (0xC0 | n >> 6);
                ++n3;
            } else {
                n2 = n2 << 8 | (0xE0 | n >> 12);
                if (++n3 >= 4) {
                    this.HRRORRHCIIOHHICOROOHCHOCICCIII[this.HHRCCCCHIORROHCICIOHOHCRCIOOOI++] = n2;
                    n2 = 0;
                    n3 = 0;
                }
                n2 = n2 << 8 | (0x80 | n >> 6 & 0x3F);
                ++n3;
            }
            n = 0x80 | n & 0x3F;
        }
        if (n3 < 4) {
            ++n3;
            n2 = n2 << 8 | n;
        } else {
            this.HRRORRHCIIOHHICOROOHCHOCICCIII[this.HHRCCCCHIORROHCICIOHOHCRCIOOOI++] = n2;
            n2 = n;
            n3 = 1;
        }
        if (this.OCHCOIIICCOROICICCIRCROOOCHIOR == 9) {
            return this.RHOIROOICIIRHHIHICCHOCCHIOHROO(this.HHRCCCCHIORROHCICIOHOHCRCIOOOI, n2, n3);
        }
        return this.IOOIRIRICCIHRCHRIRIROHIRHICROH(this.HHRCCCCHIORROHCICIOHOHCRCIOOOI, n2, n3);
    }

    private int OOCRHRIRROHCIHRRCOIROIHOCRIHRO(int n, int n2) {
        if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            this.IICHRCOCOOOCOCIRHRCOCRRIIHHCHI = n;
            this.IRRCIIRIRHRROOIIORHHIHHHIHIHCR = n2;
            return -1;
        }
        int n3 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
        if (n2 == -1) {
            switch (n3) {
                case 98: {
                    return 8;
                }
                case 116: {
                    return 9;
                }
                case 110: {
                    return 10;
                }
                case 102: {
                    return 12;
                }
                case 114: {
                    return 13;
                }
                case 34: 
                case 47: 
                case 92: {
                    return n3;
                }
                case 117: {
                    break;
                }
                default: {
                    char c = (char)n3;
                    return this.CCIHRCIHIIRIRCCRORROORHRRRICCC(c);
                }
            }
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.IRRCIIRIRHRROOIIORHHIHHHIHIHCR = 0;
                this.IICHRCOCOOOCOCIRHRCOCRRIIHHCHI = 0;
                return -1;
            }
            n3 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
            n2 = 0;
        }
        n3 &= 0xFF;
        while (true) {
            int n4;
            if ((n4 = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRCHRCOICIIHCCICCRHHCHRHOHHHCH(n3)) < 0) {
                this.RRHICHRIRRRCORIIIOICHIOIROCCRO(n3 & 0xFF, "expected a hex-digit for character escape sequence");
            }
            n = n << 4 | n4;
            if (++n2 == 4) {
                return n;
            }
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.IRRCIIRIRHRROOIIORHHIHHHIHIHCR = n2;
                this.IICHRCOCOOOCOCIRHRCOCRRIIHHCHI = n;
                return -1;
            }
            n3 = this.HIHRIRRRRORHHCHOCOCHHOCHRRIICO();
        }
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO HCOCOHIRCRCRHHRHHCRHIHHRHOCROC() {
        int n;
        int n2 = 0;
        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
        int[] nArray = IRIIRCOCCCRCIIICRHOOOCHCIRIOCR;
        int n3 = Math.min(this.RICOHIRIICHHICHROHHCIORRHIHCOI, n + cArray.length);
        for (n = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI; n < n3; ++n) {
            int n4 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n) & 0xFF;
            if (nArray[n4] != 0) {
                if (n4 != 34) break;
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n + 1;
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
                return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING);
            }
            cArray[n2++] = (char)n4;
        }
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
        this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n;
        return this.IOOOIRHICHHRRRRIRORHHCRHHOHRHO();
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO IOOOIRHICHHRRRRIRORHHCRHHOHRHO() {
        int[] nArray = IRIIRCOCCCRCIIICRHOOOCHCIRIOCR;
        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OHRCOIRROHCOCCCROOCIIOHHCOCOHC();
        int n = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HOHCIORICOCORHHHOOIHORCIRRCORH();
        int n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        int n3 = this.RICOHIRIICHHICHROHHCIORRHIHCOI - 5;
        block6: while (true) {
            int n4;
            if (n2 >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 40;
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            if (n >= cArray.length) {
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OOCHCIHRIHRRHHOICORROHORIOOICR();
                n = 0;
            }
            int n5 = Math.min(this.RICOHIRIICHHICHROHHCIORRHIHCOI, n2 + (cArray.length - n));
            while (true) {
                if (n2 >= n5) continue block6;
                if (nArray[n4 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) & 0xFF] != 0) break;
                cArray[n++] = (char)n4;
            }
            if (n4 == 34) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
                return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING);
            }
            if (n2 >= n3) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
                if (!this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(n4, nArray[n4], n2 < this.RICOHIRIICHHICHROHHCIORRHIHCOI)) {
                    this.OCHCOIIICCOROICICCIRCROOOCHIOR = 40;
                    this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                    return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
                }
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OHRCOIRROHCOCCCROOCIIOHHCOCOHC();
                n = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HOHCIORICOCORHHHOOIHORCIRRCORH();
                n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                continue;
            }
            switch (nArray[n4]) {
                case 1: {
                    this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                    n4 = this.HROOIHOORROOCCOICIRRHOCHOICIRH();
                    n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                    break;
                }
                case 2: {
                    n4 = this.RCHHHRIHROOIHRIHCCIIHRICIRORHC(n4, this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++));
                    break;
                }
                case 3: {
                    n4 = this.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(n4, this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++), this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++));
                    break;
                }
                case 4: {
                    n4 = this.ORHHHIOORROROCCHCIRHHCIHHHIHRC(n4, this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++), this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++), this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++));
                    cArray[n++] = (char)(0xD800 | n4 >> 10);
                    if (n >= cArray.length) {
                        cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OOCHCIHRIHRRHHOICORROHORIOOICR();
                        n = 0;
                    }
                    n4 = 0xDC00 | n4 & 0x3FF;
                    break;
                }
                default: {
                    if (n4 < 32) {
                        this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n4, "string value");
                        break;
                    }
                    this.CCHHRRRICHIROORIOIORRROOCIRIHR(n4);
                }
            }
            if (n >= cArray.length) {
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OOCHCIHRIHRRHHOICORROHORIOOICR();
                n = 0;
            }
            cArray[n++] = (char)n4;
        }
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO OOOHIOOIHROOICRRRHORIOCHCCHHIC() {
        int n;
        int n2 = 0;
        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HHIOIRCHHICRRRROCRROHHIOOIIOCO();
        int[] nArray = IRIIRCOCCCRCIIICRHOOOCHCIRIOCR;
        int n3 = Math.min(this.RICOHIRIICHHICHROHHCIORRHIHCOI, n + cArray.length);
        for (n = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI; n < n3; ++n) {
            int n4 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n) & 0xFF;
            if (n4 == 39) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n + 1;
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
                return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING);
            }
            if (nArray[n4] != 0) break;
            cArray[n2++] = (char)n4;
        }
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n2);
        this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n;
        return this.RORRHCHHHRHRORRRCOORIRRCOCIHIC();
    }

    private final COIRICIRIIORIRCORHOHICHOHHHRHO RORRHCHHHRHRORRRCOORIRRCOCIHIC() {
        int[] nArray = IRIIRCOCCCRCIIICRHOOOCHCIRIOCR;
        char[] cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OHRCOIRROHCOCCCROOCIIOHHCOCOHC();
        int n = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HOHCIORICOCORHHHOOIHORCIRRCORH();
        int n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        int n3 = this.RICOHIRIICHHICHROHHCIORRHIHCOI - 5;
        block6: while (true) {
            int n4;
            if (n2 >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 45;
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            if (n >= cArray.length) {
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OOCHCIHRIHRRHHOICORROHORIOOICR();
                n = 0;
            }
            int n5 = Math.min(this.RICOHIRIICHHICHROHHCIORRHIHCOI, n2 + (cArray.length - n));
            while (true) {
                if (n2 >= n5) continue block6;
                if (nArray[n4 = this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++) & 0xFF] != 0 && n4 != 34) break;
                if (n4 == 39) {
                    this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                    this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
                    return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING);
                }
                cArray[n++] = (char)n4;
            }
            if (n2 >= n3) {
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n);
                if (!this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(n4, nArray[n4], n2 < this.RICOHIRIICHHICHROHHCIORRHIHCOI)) {
                    this.OCHCOIIICCOROICICCIRCROOOCHIOR = 45;
                    this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.NOT_AVAILABLE;
                    return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
                }
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OHRCOIRROHCOCCCROOCIIOHHCOCOHC();
                n = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.HOHCIORICOCORHHHOOIHORCIRRCORH();
                n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                continue;
            }
            switch (nArray[n4]) {
                case 1: {
                    this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n2;
                    n4 = this.HROOIHOORROOCCOICIRRHOCHOICIRH();
                    n2 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
                    break;
                }
                case 2: {
                    n4 = this.RCHHHRIHROOIHRIHCCIIHRICIRORHC(n4, this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++));
                    break;
                }
                case 3: {
                    n4 = this.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(n4, this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++), this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++));
                    break;
                }
                case 4: {
                    n4 = this.ORHHHIOORROROCCHCIRHHCIHHHIHRC(n4, this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++), this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++), this.HCHCRRHROCHHHCRCHOOOHIICROOHIO(n2++));
                    cArray[n++] = (char)(0xD800 | n4 >> 10);
                    if (n >= cArray.length) {
                        cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OOCHCIHRIHRRHHOICORROHORIOOICR();
                        n = 0;
                    }
                    n4 = 0xDC00 | n4 & 0x3FF;
                    break;
                }
                default: {
                    if (n4 < 32) {
                        this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n4, "string value");
                        break;
                    }
                    this.CCHHRRRICHIROORIOIORRROOCIRIHR(n4);
                }
            }
            if (n >= cArray.length) {
                cArray = this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.OOCHCIHRIHRRHHOICORROHORIOOICR();
                n = 0;
            }
            cArray[n++] = (char)n4;
        }
    }

    private final boolean OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(int n, int n2, boolean bl) {
        switch (n2) {
            case 1: {
                n = this.OOCRHRIRROHCIHRRCOIROIHOCRIHRO(0, -1);
                if (n < 0) {
                    this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 41;
                    return false;
                }
                this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RCORHCHCCORHIOICHIHCOOHHHOOHHH((char)n);
                return true;
            }
            case 2: {
                if (bl) {
                    n = this.RCHHHRIHROOIHRIHCCIIHRICIRORHC(n, this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII());
                    this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RCORHCHCCORHIOICHIHCOOHHHOOHHH((char)n);
                    return true;
                }
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 42;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
                return false;
            }
            case 3: {
                n &= 0xF;
                if (bl) {
                    return this.RIHCHRHCOIHIIOIRIHOROCOCCCROHH(n, 1, this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII());
                }
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 43;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
                this.OOCCHOHRIOROCIORCCORROCORIORRC = 1;
                return false;
            }
            case 4: {
                n &= 7;
                if (bl) {
                    return this.COCOIIIHIRCIHIRRROHHRIRIHHOOCR(n, 1, this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII());
                }
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
                this.OOCCHOHRIOROCIORCCORROCORIORRC = 1;
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 44;
                return false;
            }
        }
        if (n < 32) {
            this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n, "string value");
        } else {
            this.CCHHRRRICHIROORIOIORRROOCIRIHR(n);
        }
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RCORHCHCCORHIOICHIHCOOHHHOOHHH((char)n);
        return true;
    }

    private final boolean RIHCHRHCOIHIIOIRIHOROCOCCCROHH(int n, int n2, int n3) {
        if (n2 == 1) {
            if ((n3 & 0xC0) != 128) {
                this.RRIHCHOIICRRHOOHCICHCRIIOCOCHC(n3 & 0xFF, this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
            }
            n = n << 6 | n3 & 0x3F;
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 43;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
                this.OOCCHOHRIOROCIORCCORROCORIORRC = 2;
                return false;
            }
            n3 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
        }
        if ((n3 & 0xC0) != 128) {
            this.RRIHCHOIICRRHOOHCICHCRIIOCOCHC(n3 & 0xFF, this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
        }
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RCORHCHCCORHIOICHIHCOOHHHOOHHH((char)(n << 6 | n3 & 0x3F));
        return true;
    }

    private final boolean COCOIIIHIRCIHIRRROHHRIRIHHOOCR(int n, int n2, int n3) {
        if (n2 == 1) {
            if ((n3 & 0xC0) != 128) {
                this.RRIHCHOIICRRHOOHCICHCRIIOCOCHC(n3 & 0xFF, this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
            }
            n = n << 6 | n3 & 0x3F;
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 44;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
                this.OOCCHOHRIOROCIORCCORROCORIORRC = 2;
                return false;
            }
            n2 = 2;
            n3 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
        }
        if (n2 == 2) {
            if ((n3 & 0xC0) != 128) {
                this.RRIHCHOIICRRHOOHCICHCRIIOCOCHC(n3 & 0xFF, this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
            }
            n = n << 6 | n3 & 0x3F;
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                this.HHHCOIHCORRCOCROIIHIIHCCIOCOOO = 44;
                this.OOHOOHRCHIHRICCHRICCHIRCHIRHIR = n;
                this.OOCCHOHRIOROCIORCCORROCORIORRC = 3;
                return false;
            }
            n3 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
        }
        if ((n3 & 0xC0) != 128) {
            this.RRIHCHOIICRRHOOHCICHCRIIOCOCHC(n3 & 0xFF, this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
        }
        int n4 = (n << 6 | n3 & 0x3F) - 65536;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RCORHCHCCORHIOICHIHCOOHHHOOHHH((char)(0xD800 | n4 >> 10));
        n4 = 0xDC00 | n4 & 0x3FF;
        this.HCHRCOCICOCHRRCIICIIHIRCIIIORI.RCORHCHCCORHIOICHIHCOOHHHOOHHH((char)n4);
        return true;
    }

    private final int OIOOROOOHOIHICCIRHROCOIHCCIRRR() {
        int n = this.RICOHIRIICHHICHROHHCIORRHIHCOI - this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        if (n < 5) {
            return this.OOCRHRIRROHCIHRRCOIROIHOCRIHRO(0, -1);
        }
        return this.HROOIHOORROOCCOICIRRHOCHOICIRH();
    }

    private final int HROOIHOORROOCCOICIRRHOCHOICIRH() {
        int n;
        byte by = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
        switch (by) {
            case 98: {
                return 8;
            }
            case 116: {
                return 9;
            }
            case 110: {
                return 10;
            }
            case 102: {
                return 12;
            }
            case 114: {
                return 13;
            }
            case 34: 
            case 47: 
            case 92: {
                return (char)by;
            }
            case 117: {
                break;
            }
            default: {
                char c = (char)by;
                return this.CCIHRCIHIIRIRCCRORROORHRRRICCC(c);
            }
        }
        byte by2 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
        int n2 = n = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRCHRCOICIIHCCICCRHHCHRHOHHHCH(by2);
        if (n >= 0 && (n = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRCHRCOICIIHCCICCRHHCHRHOHHHCH(by2 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII())) >= 0) {
            n2 = n2 << 4 | n;
            by2 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
            n = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRCHRCOICIIHCCICCRHHCHRHOHHHCH(by2);
            if (n >= 0) {
                n2 = n2 << 4 | n;
                by2 = this.RIIHRRCCRRRRORCRIHHRCHOOIIRCII();
                n = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRCHRCOICIIHCCICCRHHCHRHOHHHCH(by2);
                if (n >= 0) {
                    return n2 << 4 | n;
                }
            }
        }
        this.RRHICHRIRRRCORIIIOICHIOIROCCRO(by2 & 0xFF, "expected a hex-digit for character escape sequence");
        return -1;
    }

    private final int RCHHHRIHROOIHRIHCCIIHRICIRORHC(int n, int n2) {
        if ((n2 & 0xC0) != 128) {
            this.RRIHCHOIICRRHOOHCICHCRIIOCOCHC(n2 & 0xFF, this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
        }
        return (n & 0x1F) << 6 | n2 & 0x3F;
    }

    private final int RCOROIRCCIOOIOHIOICHOHIHCRIRRO(int n, int n2, int n3) {
        n &= 0xF;
        if ((n2 & 0xC0) != 128) {
            this.RRIHCHOIICRRHOOHCICHCRIIOCOCHC(n2 & 0xFF, this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
        }
        n = n << 6 | n2 & 0x3F;
        if ((n3 & 0xC0) != 128) {
            this.RRIHCHOIICRRHOOHCICHCRIIOCOCHC(n3 & 0xFF, this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
        }
        return n << 6 | n3 & 0x3F;
    }

    private final int ORHHHIOORROROCCHCIRHHCIHHHIHRC(int n, int n2, int n3, int n4) {
        if ((n2 & 0xC0) != 128) {
            this.RRIHCHOIICRRHOOHCICHCRIIOCOCHC(n2 & 0xFF, this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
        }
        n = (n & 7) << 6 | n2 & 0x3F;
        if ((n3 & 0xC0) != 128) {
            this.RRIHCHOIICRRHOOHCICHCRIIOCOCHC(n3 & 0xFF, this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
        }
        n = n << 6 | n3 & 0x3F;
        if ((n4 & 0xC0) != 128) {
            this.RRIHCHOIICRRHOOHCICHCRIIOCOCHC(n4 & 0xFF, this.OIHIIRCIOHIHHIRHOCRRHHROROROOI);
        }
        return (n << 6 | n4 & 0x3F) - 65536;
    }

    static {
    }
}

