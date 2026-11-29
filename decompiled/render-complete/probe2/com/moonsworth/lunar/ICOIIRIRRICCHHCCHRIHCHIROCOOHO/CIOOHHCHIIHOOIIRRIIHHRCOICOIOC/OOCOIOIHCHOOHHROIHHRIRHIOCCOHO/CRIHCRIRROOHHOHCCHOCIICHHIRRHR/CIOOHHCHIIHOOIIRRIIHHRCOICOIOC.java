/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final int CHCICCORRHHRRIRHROHCCOROOCHRIC = 64;
    private static final int RCHCRIHOCIICRORCROOCOIOIROOIIO = 65536;
    private static final int RHCROHHIOHOIRIRCRCRCIOHCRORHCH = 16;
    protected static final int CROIOHIHHCOIIHCOOOHHRRHIRROICO = 6000;
    protected final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOCOOHIRHIOCRORHCRIICIICHIIHHC;
    protected final AtomicReference<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CROOOIRHIHCOROHOROCCOIRCIOIICR;
    protected final int HHIRHIHIRIIRIOIIIOCROCOORHRIHO;
    protected final boolean OHCRRROIHICCCCCHRRRHCHIIRHOHCH;
    protected final boolean IHRHOIIIROHCOROOIRHOROHRHCHHCO;
    protected int[] OHOROHRIHICIRRHRIRHOOICROHOOIO;
    protected int RHCCOIRICOORCHHHIIROOROOIOOOOH;
    protected int ICCOHHOIHIOHHRHHCHRRHROIIIRRRR;
    protected int OIHROIRIICCOHCCOCHCIOCCIRRROIO;
    protected int ICHRCRRHRCRIRRICOORIOHHHHOCROI;
    protected int RROCOIIHICICIOICOCCRHHIOOCCIHH;
    protected String[] ORRICCHIIIIRRRIOIRICOICHOOCIRR;
    protected int RROHOIIIOHHHRRIIIORCOCICIRIIII;
    protected int RHHCCOICIOCOOOCOHCCRCOHRRCIRRI;
    protected boolean IOIHIHHORRRCHHCIHCCCRRICOIOHCO;
    private static final int COOROHORRRRCCHCIIHOHRIHROHIICC = 33;
    private static final int RHRORIHCRIRICRRIHOCOHIOORHORCO = 65599;
    private static final int OICIRHRIOICCIIHRCOROROHRHCCHRC = 31;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2) {
        super();
        this.HOCOOHIRHIOCRORHCRIICIICHIIHHC = null;
        this.RROCOIIHICICIOICOCCRHHIOOCCIHH = 0;
        this.IOIHIHHORRRCHHCIHCCCRRICOIOHCO = true;
        this.HHIRHIHIRIIRIOIIIOCROCOORHRIHO = n2;
        this.OHCRRROIHICCCCCHRRRHCHIIRHOHCH = false;
        this.IHRHOIIIROHCOROOIRHOROHRHCHHCO = true;
        if (n < 16) {
            n = 16;
        } else if ((n & n - 1) != 0) {
            int n3;
            for (n3 = 16; n3 < n; n3 += n3) {
            }
            n = n3;
        }
        this.CROOOIRHIHCOROHOROCCOIRCIOIICR = new AtomicReference<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HORORRHCOCRIOCROHOHCIIHOHCOHHI(n));
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2, boolean bl, boolean bl2) {
        super();
        this.HOCOOHIRHIOCRORHCRIICIICHIIHHC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.HHIRHIHIRIIRIOIIIOCROCOORHRIHO = n;
        this.OHCRRROIHICCCCCHRRRHCHIIRHOHCH = bl;
        this.IHRHOIIIROHCOROOIRHOROHRHCHHCO = bl2;
        this.CROOOIRHIHCOROHOROCCOIRCIOIICR = null;
        this.RROCOIIHICICIOICOCCRHHIOOCCIHH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HOCICIRCHCIHRORRIOIHOOOIOOICOC;
        this.RHCCOIRICOORCHHHIIROOROOIOOOOH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HIIRIHROCOHIRCHHRHIROHHORIOOOH;
        this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR = this.RHCCOIRICOORCHHHIIROOROOIOOOOH << 2;
        this.OIHROIRIICCOHCCOCHCIOCCIRRROIO = this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR + (this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR >> 1);
        this.ICHRCRRHRCRIRRICOORIOHHHHOCROI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.OCRHHCRCRHCOROICICIHIIICCOOCHI;
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.ORCCIHICOHOHCCCRHCRICCHHCRHRHR;
        this.ORRICCHIIIIRRRIOIRICOICHOOCIRR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HRROHOOCIORIOOIHHRRIIOCHOIICOH;
        this.RROHOIIIOHHHRRIIIORCOCICIRIIII = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.OHHRCHICIICCRCRIHRHHOIRHCRHIRH;
        this.RHHCCOICIOCOOOCOHCCRCOHRRCIRRI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.IICCORHRICHRCHIOCIHRCHIIOICRHO;
        this.IOIHIHHORRRCHHCIHCCCRRICOIOHCO = true;
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        int n;
        this.HOCOOHIRHIOCRORHCRIICIICHIIHHC = null;
        this.HHIRHIHIRIIRIOIIIOCROCOORHRIHO = 0;
        this.OHCRRROIHICCCCCHRRRHCHIIRHOHCH = false;
        this.IHRHOIIIROHCOROOIRHOROHRHCHHCO = true;
        this.CROOOIRHIHCOROHOROCCOIRCIOIICR = null;
        this.RROCOIIHICICIOICOCCRHHIOOCCIHH = -1;
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORCCIHICOHOHCCCRHCRICCHHCRHRHR;
        this.ORRICCHIIIIRRRIOIRICOICHOOCIRR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRROHOOCIORIOOIHHRRIIOCHOIICOH;
        this.RHCCOIRICOORCHHHIIROOROOIOOOOH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIIRIHROCOHIRCHHRHIROHHORIOOOH;
        this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR = n = this.OHOROHRIHICIRRHRIRHOOICROHOOIO.length;
        this.OIHROIRIICCOHCCOCHCIOCCIRRROIO = n;
        this.ICHRCRRHRCRIRRICOORIOHHHHOCROI = 1;
        this.RROHOIIIOHHHRRIIIORCOCICIRIIII = n;
        this.RHHCCOICIOCOOOCOHCCRCOHRRCIRRI = n;
        this.IOIHIHHORRRCHHCIHCCCRRICOIOHCO = true;
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOCHIOIHIOHCOOCRHICHRCCCHIIC() {
        long l = System.currentTimeMillis();
        int n = (int)l + (int)(l >>> 32) | 1;
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROICIIROOHOICCOCROOHOHHHIIOCCI(n);
    }

    protected static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ROICIIROOHOICCOCROOHOHHHIIOCCI(int n) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(64, n);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCORIRCROHCORROHIHOCROHIRICOIH(int n) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, this.HHIRHIHIRIIRIOIIIOCROCOORHRIHO, this.CROOOIRHIHCOROHOROCCOIRCIOIICR.get(), OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.INTERN_FIELD_NAMES.enabledIn(n), OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(n));
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRHORRCIHRHHCOROOHROIOIHHRCRRO(int n) {
        if (OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CANONICALIZE_FIELD_NAMES.enabledIn(n)) {
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, this.HHIRHIHIRIIRIOIIIOCROCOORHRIHO, this.CROOOIRHIHCOROHOROCCOIRCIOIICR.get(), OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.INTERN_FIELD_NAMES.enabledIn(n), OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(n));
        }
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.CROOOIRHIHCOROHOROCCOIRCIOIICR.get());
    }

    public void release() {
        if (this.HOCOOHIRHIOCRORHCRIICIICHIIHHC != null && this.CIOHOIRCOHROIRHRHCCCIOOCIIOCHR()) {
            this.HOCOOHIRHIOCRORHCRIICIICHIIHHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this));
            this.IOIHIHHORRRCHHCIHCCCRRICOIOHCO = true;
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        int n = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCICIRCHCIHRORRIOIHOOOIOOICOC;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = this.CROOOIRHIHCOROHOROCCOIRCIOIICR.get();
        if (n == cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.HOCICIRCHCIHRORRIOIHOOOIOOICOC) {
            return;
        }
        if (n > 6000) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HORORRHCOCRIOCROHOHCIIHOHCOHHI(64);
        }
        this.CROOOIRHIHCOROHOROCCOIRCIOIICR.compareAndSet(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public int size() {
        if (this.CROOOIRHIHCOROHOROCCOIRCIOIICR != null) {
            return this.CROOOIRHIHCOROHOROCCOIRCIOIICR.get().HOCICIRCHCIHRORRIOIHOOOIOOICOC;
        }
        return this.RROCOIIHICICIOICOCCRHHIOOCCIHH;
    }

    public int ORCHCRHCIORIIHICOHCCCHHOCHIIIR() {
        return this.RHCCOIRICOORCHHHIIROOROOIOOOOH;
    }

    public boolean CIOHOIRCOHROIRHRHCCCIOOCIIOCHR() {
        return !this.IOIHIHHORRRCHHCIHCCCRRICOIOHCO;
    }

    public int OROROOCROIRIHHCRHIHIHCHIOROROR() {
        return this.HHIRHIHIRIIRIOIIIOCROCOORHRIHO;
    }

    public boolean ROOHIHCRRHCIRIIIHHORIORORIIHIC() {
        return this.HOCOOHIRHIOCRORHCRIICIICHIIHHC != null;
    }

    public int HORHOOIHHCHHHHOOHCCOCICCRCHHHI() {
        int n = 0;
        int n2 = this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR;
        for (int i = 3; i < n2; i += 4) {
            if (this.OHOROHRIHICIRRHRIRHOOICROHOOIO[i] == 0) continue;
            ++n;
        }
        return n;
    }

    public int HOCCHRROIRICHOHIIHOICOIORIHRIO() {
        int n = 0;
        int n2 = this.OIHROIRIICCOHCCOCHCIOCCIRRROIO;
        for (int i = this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR + 3; i < n2; i += 4) {
            if (this.OHOROHRIHICIRRHRIRHOOICROHOOIO[i] == 0) continue;
            ++n;
        }
        return n;
    }

    public int OOHOHOCRCRHOHCRRIHICCCOHCRIOOH() {
        int n;
        int n2 = 0;
        int n3 = n + this.RHCCOIRICOORCHHHIIROOROOIOOOOH;
        for (n = this.OIHROIRIICCOHCCOCHCIOCCIRRROIO + 3; n < n3; n += 4) {
            if (this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n] == 0) continue;
            ++n2;
        }
        return n2;
    }

    public int ORHRHIIIHRCCIOCCROIRICCIRRHCIR() {
        return this.RROHOIIIOHHHRRIIIORCOCICIRIIII - this.RRROCHHCORIIHHIOOOHHCOHHRIORHC() >> 2;
    }

    public int IRHOHRICOCROHIOCRIHCOROOIHICHC() {
        int n = 0;
        int n2 = this.RHCCOIRICOORCHHHIIROOROOIOOOOH << 3;
        for (int i = 3; i < n2; i += 4) {
            if (this.OHOROHRIHICIRRHRIRHOOICROHOOIO[i] == 0) continue;
            ++n;
        }
        return n;
    }

    public String toString() {
        int n = this.HORHOOIHHCHHHHOOHCCOCICCRCHHHI();
        int n2 = this.HOCCHRROIRICHOHIIHOICOIORIHRIO();
        int n3 = this.OOHOHOCRCRHOHCRRIHICCCOHCRIOOH();
        int n4 = this.ORHRHIIIHRCCIOCCROIRICCIRRHCIR();
        int n5 = this.IRHOHRICOCROHIOCRIHCOROOIHICHC();
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", this.getClass().getName(), this.RROCOIIHICICIOICOCCRHHIOOCCIHH, this.RHCCOIRICOORCHHHIIROOROOIOOOOH, n, n2, n3, n4, n + n2 + n3 + n4, n5);
    }

    public String HIRORHIRIRICIIIIRHHORRCHCCORRR(int n) {
        int n2;
        int[] nArray = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        int n3 = this.CRIHCCHCOROHCHRRHRCRCOHORIIIOI(this.RIORCHRIICCIIIRIRCHRCROOCORIIR(n));
        int n4 = nArray[n3 + 3];
        if (n4 == 1) {
            if (nArray[n3] == n) {
                return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n3 >> 2];
            }
        } else if (n4 == 0) {
            return null;
        }
        if ((n4 = nArray[(n2 = this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR + (n3 >> 3 << 2)) + 3]) == 1) {
            if (nArray[n2] == n) {
                return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n2 >> 2];
            }
        } else if (n4 == 0) {
            return null;
        }
        return this.CCOROHICRRICCICCIIOIIORRRIRHIC(n3, n);
    }

    public String HHCOHRHHHOICHORIHROCHRROOHRIHI(int n, int n2) {
        int n3;
        int[] nArray = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        int n4 = this.CRIHCCHCOROHCHRRHRCRCOHORIIIOI(this.HCCOHCROCRROOOCRIROCOOHORHOHII(n, n2));
        int n5 = nArray[n4 + 3];
        if (n5 == 2) {
            if (n == nArray[n4] && n2 == nArray[n4 + 1]) {
                return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n4 >> 2];
            }
        } else if (n5 == 0) {
            return null;
        }
        if ((n5 = nArray[(n3 = this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR + (n4 >> 3 << 2)) + 3]) == 2) {
            if (n == nArray[n3] && n2 == nArray[n3 + 1]) {
                return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n3 >> 2];
            }
        } else if (n5 == 0) {
            return null;
        }
        return this.ROOHICICCOOOCHOHCCRCCIRHCHOHCI(n4, n, n2);
    }

    public String IIOCHICCOCIOOHOOIRIROHRHHIOIHH(int n, int n2, int n3) {
        int n4;
        int[] nArray = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        int n5 = this.CRIHCCHCOROHCHRRHRCRCOHORIIIOI(this.RRIRRIHICRHRRHORRCIRIRRCRHHROR(n, n2, n3));
        int n6 = nArray[n5 + 3];
        if (n6 == 3) {
            if (n == nArray[n5] && nArray[n5 + 1] == n2 && nArray[n5 + 2] == n3) {
                return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n5 >> 2];
            }
        } else if (n6 == 0) {
            return null;
        }
        if ((n6 = nArray[(n4 = this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR + (n5 >> 3 << 2)) + 3]) == 3) {
            if (n == nArray[n4] && nArray[n4 + 1] == n2 && nArray[n4 + 2] == n3) {
                return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n4 >> 2];
            }
        } else if (n6 == 0) {
            return null;
        }
        return this.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(n5, n, n2, n3);
    }

    public String CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int[] nArray, int n) {
        if (n < 4) {
            switch (n) {
                case 3: {
                    return this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(nArray[0], nArray[1], nArray[2]);
                }
                case 2: {
                    return this.HHCOHRHHHOICHORIHROCHRROOHRIHI(nArray[0], nArray[1]);
                }
                case 1: {
                    return this.HIRORHIRIRICIIIIRHHORRCHCCORRR(nArray[0]);
                }
            }
            return "";
        }
        int n2 = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(nArray, n);
        int n3 = this.CRIHCCHCOROHCHRRHRCRCOHORIIIOI(n2);
        int[] nArray2 = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        int n4 = nArray2[n3 + 3];
        if (n2 == nArray2[n3] && n4 == n && this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(nArray, n, nArray2[n3 + 1])) {
            return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n3 >> 2];
        }
        if (n4 == 0) {
            return null;
        }
        int n5 = this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR + (n3 >> 3 << 2);
        int n6 = nArray2[n5 + 3];
        if (n2 == nArray2[n5] && n6 == n && this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(nArray, n, nArray2[n5 + 1])) {
            return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n5 >> 2];
        }
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n3, n2, nArray, n);
    }

    private final int CRIHCCHCOROHCHRRHRCRCOHORIIIOI(int n) {
        int n2 = n & this.RHCCOIRICOORCHHHIIROOROOIOOOOH - 1;
        return n2 << 2;
    }

    private String CCOROHICRRICCICCIIOIIORRRIRHIC(int n, int n2) {
        int n3;
        int[] nArray = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        int n4 = 1 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI;
        int n5 = n3 + n4;
        for (n3 = this.OIHROIRIICCOHCCOCHCIOCCIRRROIO + (n >> this.ICHRCRRHRCRIRRICOORIOHHHHOCROI + 2 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI); n3 < n5; n3 += 4) {
            int n6 = nArray[n3 + 3];
            if (n2 == nArray[n3] && 1 == n6) {
                return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n3 >> 2];
            }
            if (n6 != 0) continue;
            return null;
        }
        for (n3 = this.RRROCHHCORIIHHIOOOHHCOHHRIORHC(); n3 < this.RROHOIIIOHHHRRIIIORCOCICIRIIII; n3 += 4) {
            if (n2 != nArray[n3] || 1 != nArray[n3 + 3]) continue;
            return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n3 >> 2];
        }
        return null;
    }

    private String ROOHICICCOOOCHOHCCRCCIRHCHOHCI(int n, int n2, int n3) {
        int n4;
        int[] nArray = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        int n5 = 1 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI;
        int n6 = n4 + n5;
        for (n4 = this.OIHROIRIICCOHCCOCHCIOCCIRRROIO + (n >> this.ICHRCRRHRCRIRRICOORIOHHHHOCROI + 2 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI); n4 < n6; n4 += 4) {
            int n7 = nArray[n4 + 3];
            if (n2 == nArray[n4] && n3 == nArray[n4 + 1] && 2 == n7) {
                return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n4 >> 2];
            }
            if (n7 != 0) continue;
            return null;
        }
        for (n4 = this.RRROCHHCORIIHHIOOOHHCOHHRIORHC(); n4 < this.RROHOIIIOHHHRRIIIORCOCICIRIIII; n4 += 4) {
            if (n2 != nArray[n4] || n3 != nArray[n4 + 1] || 2 != nArray[n4 + 3]) continue;
            return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n4 >> 2];
        }
        return null;
    }

    private String COCRHOOHOCCIIRORRHHCRCHOHHCHCI(int n, int n2, int n3, int n4) {
        int n5;
        int[] nArray = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        int n6 = 1 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI;
        int n7 = n5 + n6;
        for (n5 = this.OIHROIRIICCOHCCOCHCIOCCIRRROIO + (n >> this.ICHRCRRHRCRIRRICOORIOHHHHOCROI + 2 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI); n5 < n7; n5 += 4) {
            int n8 = nArray[n5 + 3];
            if (n2 == nArray[n5] && n3 == nArray[n5 + 1] && n4 == nArray[n5 + 2] && 3 == n8) {
                return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n5 >> 2];
            }
            if (n8 != 0) continue;
            return null;
        }
        for (n5 = this.RRROCHHCORIIHHIOOOHHCOHHRIORHC(); n5 < this.RROHOIIIOHHHRRIIIORCOCICIRIIII; n5 += 4) {
            if (n2 != nArray[n5] || n3 != nArray[n5 + 1] || n4 != nArray[n5 + 2] || 3 != nArray[n5 + 3]) continue;
            return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n5 >> 2];
        }
        return null;
    }

    private String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, int[] nArray, int n3) {
        int n4;
        int[] nArray2 = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        int n5 = 1 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI;
        int n6 = n4 + n5;
        for (n4 = this.OIHROIRIICCOHCCOCHCIOCCIRRROIO + (n >> this.ICHRCRRHRCRIRRICOORIOHHHHOCROI + 2 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI); n4 < n6; n4 += 4) {
            int n7 = nArray2[n4 + 3];
            if (n2 == nArray2[n4] && n3 == n7 && this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(nArray, n3, nArray2[n4 + 1])) {
                return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n4 >> 2];
            }
            if (n7 != 0) continue;
            return null;
        }
        for (n4 = this.RRROCHHCORIIHHIOOOHHCOHHRIORHC(); n4 < this.RROHOIIIOHHHRRIIIORCOCICIRIIII; n4 += 4) {
            if (n2 != nArray2[n4] || n3 != nArray2[n4 + 3] || !this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(nArray, n3, nArray2[n4 + 1])) continue;
            return this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n4 >> 2];
        }
        return null;
    }

    private boolean OOOIOHCCCRHHIIRHHIORRIOIRORICO(int[] nArray, int n, int n2) {
        int[] nArray2 = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        int n3 = 0;
        switch (n) {
            default: {
                return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(nArray, n, n2);
            }
            case 8: {
                if (nArray[n3++] != nArray2[n2++]) {
                    return false;
                }
            }
            case 7: {
                if (nArray[n3++] != nArray2[n2++]) {
                    return false;
                }
            }
            case 6: {
                if (nArray[n3++] != nArray2[n2++]) {
                    return false;
                }
            }
            case 5: {
                if (nArray[n3++] == nArray2[n2++]) break;
                return false;
            }
            case 4: 
        }
        if (nArray[n3++] != nArray2[n2++]) {
            return false;
        }
        if (nArray[n3++] != nArray2[n2++]) {
            return false;
        }
        if (nArray[n3++] != nArray2[n2++]) {
            return false;
        }
        return nArray[n3++] == nArray2[n2++];
    }

    private boolean CRIHCRIRROOHHOHCCHOCIICHHIRRHR(int[] nArray, int n, int n2) {
        int n3 = 0;
        do {
            if (nArray[n3++] == this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2++]) continue;
            return false;
        } while (n3 < n);
        return true;
    }

    public String COCRHOOHOCCIIRORRHHCRCHOHHCHCI(String string, int n) {
        this.CRHIOCIIOOHHCIORORCHHORHCRRROH();
        if (this.OHCRRROIHICCCCCHRRRHCHIIRHOHCH) {
            string = OOOIOHCCCRHHIIRHHIORRIOIRORICO.RIROICHOOOIRHROOIHOHHROOHHHOCR.CCOHRCIOHCCRHCHHCCICCICHIIIOOI(string);
        }
        int n2 = this.OCRROOHRCCRCHCOHCICOIHOHRORCIO(this.RIORCHRIICCIIIRIRCHRCROOCORIIR(n));
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2] = n;
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2 + 3] = 1;
        this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n2 >> 2] = string;
        ++this.RROCOIIHICICIOICOCCRHHIOOCCIHH;
        return string;
    }

    public String COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String string, int n, int n2) {
        this.CRHIOCIIOOHHCIORORCHHORHCRRROH();
        if (this.OHCRRROIHICCCCCHRRRHCHIIRHOHCH) {
            string = OOOIOHCCCRHHIIRHHIORRIOIRORICO.RIROICHOOOIRHROOIHOHHROOHHHOCR.CCOHRCIOHCCRHCHHCCICCICHIIIOOI(string);
        }
        int n3 = this.HCCOHCROCRROOOCRIROCOOHORHOHII(n, n2);
        int n4 = this.OCRROOHRCCRCHCOHCICOIHOHRORCIO(n3);
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n4] = n;
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n4 + 1] = n2;
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n4 + 3] = 2;
        this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n4 >> 2] = string;
        ++this.RROCOIIHICICIOICOCCRHHIOOCCIHH;
        return string;
    }

    public String ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string, int n, int n2, int n3) {
        this.CRHIOCIIOOHHCIORORCHHORHCRRROH();
        if (this.OHCRRROIHICCCCCHRRRHCHIIRHOHCH) {
            string = OOOIOHCCCRHHIIRHHIORRIOIRORICO.RIROICHOOOIRHROOIHOHHROOHHHOCR.CCOHRCIOHCCRHCHHCCICCICHIIIOOI(string);
        }
        int n4 = this.OCRROOHRCCRCHCOHCICOIHOHRORCIO(this.RRIRRIHICRHRRHORRCIRIRRCRHHROR(n, n2, n3));
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n4] = n;
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n4 + 1] = n2;
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n4 + 2] = n3;
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n4 + 3] = 3;
        this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n4 >> 2] = string;
        ++this.RROCOIIHICICIOICOCCRHHIOOCCIHH;
        return string;
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, int[] nArray, int n) {
        this.CRHIOCIIOOHHCIORORCHHORHCRRROH();
        if (this.OHCRRROIHICCCCCHRRRHCHIIRHOHCH) {
            string = OOOIOHCCCRHHIIRHHIORRIOIRORICO.RIROICHOOOIRHROOIHOHHROOHHHOCR.CCOHRCIOHCCRHCHHCCICCICHIIIOOI(string);
        }
        switch (n) {
            case 1: {
                int n2 = this.OCRROOHRCCRCHCOHCICOIHOHRORCIO(this.RIORCHRIICCIIIRIRCHRCROOCORIIR(nArray[0]));
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2] = nArray[0];
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2 + 3] = 1;
                break;
            }
            case 2: {
                int n2 = this.OCRROOHRCCRCHCOHCICOIHOHRORCIO(this.HCCOHCROCRROOOCRIROCOOHORHOHII(nArray[0], nArray[1]));
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2] = nArray[0];
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2 + 1] = nArray[1];
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2 + 3] = 2;
                break;
            }
            case 3: {
                int n2 = this.OCRROOHRCCRCHCOHCICOIHOHRORCIO(this.RRIRRIHICRHRRHORRCIRIRRCRHHROR(nArray[0], nArray[1], nArray[2]));
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2] = nArray[0];
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2 + 1] = nArray[1];
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2 + 2] = nArray[2];
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2 + 3] = 3;
                break;
            }
            default: {
                int n3;
                int n4 = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(nArray, n);
                int n2 = this.OCRROOHRCCRCHCOHCICOIHOHRORCIO(n4);
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2] = n4;
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2 + 1] = n3 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(nArray, n);
                this.OHOROHRIHICIRRHRIRHOOICROHOOIO[n2 + 3] = n;
            }
        }
        this.ORRICCHIIIIRRRIOIRICOICHOOCIRR[n2 >> 2] = string;
        ++this.RROCOIIHICICIOICOCCRHHIOOCCIHH;
        return string;
    }

    private void CRHIOCIIOOHHCIORORCHHORHCRRROH() {
        if (this.IOIHIHHORRRCHHCIHCCCRRICOIOHCO) {
            if (this.HOCOOHIRHIOCRORHCRIICIICHIIHHC == null) {
                if (this.RROCOIIHICICIOICOCCRHHIOOCCIHH == 0) {
                    throw new IllegalStateException("Internal error: Cannot add names to Root symbol table");
                }
                throw new IllegalStateException("Internal error: Cannot add names to Placeholder symbol table");
            }
            this.OHOROHRIHICIRRHRIRHOOICROHOOIO = Arrays.copyOf(this.OHOROHRIHICIRRHRIRHOOICROHOOIO, this.OHOROHRIHICIRRHRIRHOOICROHOOIO.length);
            this.ORRICCHIIIIRRRIOIRICOICHOOCIRR = Arrays.copyOf(this.ORRICCHIIIIRRRIOIRICOICHOOCIRR, this.ORRICCHIIIIRRRIOIRICOICHOOCIRR.length);
            this.IOIHIHHORRRCHHCIHCCCRRICOIOHCO = false;
        }
    }

    private int OCRROOHRCCRCHCOHCICOIHOHRORCIO(int n) {
        int[] nArray = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        int n2 = this.CRIHCCHCOROHCHRRHRCRCOHORIIIOI(n);
        if (nArray[n2 + 3] == 0) {
            return n2;
        }
        if (this.OCRIOCHHOHOIOHRRRIHOHRHIHICHRC()) {
            return this.RHORCCRCIRCRROCOIRCICCOHRIHHCC(n);
        }
        int n3 = this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR + (n2 >> 3 << 2);
        if (nArray[n3 + 3] == 0) {
            return n3;
        }
        int n4 = 1 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI;
        int n5 = n3 + n4;
        for (n3 = this.OIHROIRIICCOHCCOCHCIOCCIRRROIO + (n2 >> this.ICHRCRRHRCRIRRICOORIOHHHHOCROI + 2 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI); n3 < n5; n3 += 4) {
            if (nArray[n3 + 3] != 0) continue;
            return n3;
        }
        n2 = this.RROHOIIIOHHHRRIIIORCOCICIRIIII;
        this.RROHOIIIOHHHRRIIIORCOCICIRIIII += 4;
        n5 = this.RHCCOIRICOORCHHHIIROOROOIOOOOH << 3;
        if (this.RROHOIIIOHHHRRIIIORCOCICIRIIII >= n5) {
            if (this.IHRHOIIIROHCOROOIRHOROHRHCHHCO) {
                this.ORCRIIOCIHHOCHRRROIHCRCCOHICOR();
            }
            return this.RHORCCRCIRCRROCOIRCICCOHRIHHCC(n);
        }
        return n2;
    }

    private int RHORCCRCIRCRROCOIRCICCOHRIHHCC(int n) {
        this.rehash();
        int n2 = this.CRIHCCHCOROHCHRRHRCRCOHORIIIOI(n);
        int[] nArray = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        if (nArray[n2 + 3] == 0) {
            return n2;
        }
        int n3 = this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR + (n2 >> 3 << 2);
        if (nArray[n3 + 3] == 0) {
            return n3;
        }
        int n4 = 1 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI;
        int n5 = n3 + n4;
        for (n3 = this.OIHROIRIICCOHCCOCHCIOCCIRRROIO + (n2 >> this.ICHRCRRHRCRIRRICOORIOHHHHOCROI + 2 << this.ICHRCRRHRCRIRRICOORIOHHHHOCROI); n3 < n5; n3 += 4) {
            if (nArray[n3 + 3] != 0) continue;
            return n3;
        }
        n2 = this.RROHOIIIOHHHRRIIIORCOCICIRIIII;
        this.RROHOIIIOHHHRRIIIORCOCICIRIIII += 4;
        return n2;
    }

    private boolean OCRIOCHHOHOIOHRRRIHOHRHIHICHRC() {
        int n;
        return this.RROCOIIHICICIOICOCCRHHIOOCCIHH > this.RHCCOIRICOORCHHHIIROOROOIOOOOH >> 1 && ((n = this.RROHOIIIOHHHRRIIIORCOCICIRIIII - this.RRROCHHCORIIHHIOOOHHCOHHRIORHC() >> 2) > 1 + this.RROCOIIHICICIOICOCCRHHIOOCCIHH >> 7 || (double)this.RROCOIIHICICIOICOCCRHHIOOCCIHH > (double)this.RHCCOIRICOORCHHHIIROOROOIOOOOH * 0.8);
    }

    private int ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int[] nArray, int n) {
        int n2 = this.RHHCCOICIOCOOOCOHCCRCOHRRCIRRI;
        if (n2 + n > this.OHOROHRIHICIRRHRIRHOOICROHOOIO.length) {
            int n3 = n2 + n - this.OHOROHRIHICIRRHRIRHOOICROHOOIO.length;
            int n4 = Math.min(4096, this.RHCCOIRICOORCHHHIIROOROOIOOOOH);
            int n5 = this.OHOROHRIHICIRRHRIRHOOICROHOOIO.length + Math.max(n3, n4);
            this.OHOROHRIHICIRRHRIRHOOICROHOOIO = Arrays.copyOf(this.OHOROHRIHICIRRHRIRHOOICROHOOIO, n5);
        }
        System.arraycopy(nArray, 0, this.OHOROHRIHICIRRHRIRHOOICROHOOIO, n2, n);
        this.RHHCCOICIOCOOOCOHCCRCOHRRCIRRI += n;
        return n2;
    }

    public int RIORCHRIICCIIIRIRCHRCROOCORIIR(int n) {
        int n2 = n ^ this.HHIRHIHIRIIRIOIIIOCROCOORHRIHO;
        n2 += n2 >>> 16;
        n2 ^= n2 << 3;
        n2 += n2 >>> 12;
        return n2;
    }

    public int HCCOHCROCRROOOCRIROCOOHORHOHII(int n, int n2) {
        int n3 = n;
        n3 += n3 >>> 15;
        n3 ^= n3 >>> 9;
        n3 += n2 * 33;
        n3 ^= this.HHIRHIHIRIIRIOIIIOCROCOORHRIHO;
        n3 += n3 >>> 16;
        n3 ^= n3 >>> 4;
        n3 += n3 << 3;
        return n3;
    }

    public int RRIRRIHICRHRRHORRCIRIRRCRHHROR(int n, int n2, int n3) {
        int n4 = n ^ this.HHIRHIHIRIIRIOIIIOCROCOORHRIHO;
        n4 += n4 >>> 9;
        n4 *= 31;
        n4 += n2;
        n4 *= 33;
        n4 += n4 >>> 15;
        n4 ^= n3;
        n4 += n4 >>> 4;
        n4 += n4 >>> 15;
        n4 ^= n4 << 9;
        return n4;
    }

    public int HRIIORRRCCIIHRRIOHOHHIHROCIOHI(int[] nArray, int n) {
        if (n < 4) {
            throw new IllegalArgumentException("qlen is too short, needs to be at least 4");
        }
        int n2 = nArray[0] ^ this.HHIRHIHIRIIRIOIIIOCROCOORHRIHO;
        n2 += n2 >>> 9;
        n2 += nArray[1];
        n2 += n2 >>> 15;
        n2 *= 33;
        n2 ^= nArray[2];
        n2 += n2 >>> 4;
        for (int i = 3; i < n; ++i) {
            int n3 = nArray[i];
            n3 ^= n3 >> 21;
            n2 += n3;
        }
        n2 *= 65599;
        n2 += n2 >>> 19;
        n2 ^= n2 << 5;
        return n2;
    }

    private void rehash() {
        this.IOIHIHHORRRCHHCIHCCCRRICOIOHCO = false;
        int[] nArray = this.OHOROHRIHICIRRHRIRHOOICROHOOIO;
        String[] stringArray = this.ORRICCHIIIIRRRIOIRICOICHOOCIRR;
        int n = this.RHCCOIRICOORCHHHIIROOROOIOOOOH;
        int n2 = this.RROCOIIHICICIOICOCCRHHIOOCCIHH;
        int n3 = n + n;
        int n4 = this.RROHOIIIOHHHRRIIIORCOCICIRIIII;
        if (n3 > 65536) {
            this.CCIHHHIIHRIHRHHHRCRIIRCOHIICCR(true);
            return;
        }
        this.OHOROHRIHICIRRHRIRHOOICROHOOIO = new int[nArray.length + (n << 3)];
        this.RHCCOIRICOORCHHHIIROOROOIOOOOH = n3;
        this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR = n3 << 2;
        this.OIHROIRIICCOHCCOCHCIOCCIRRROIO = this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR + (this.ICCOHHOIHIOHHRHHCHRRHROIIIRRRR >> 1);
        this.ICHRCRRHRCRIRRICOORIOHHHHOCROI = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORHIHRCHRCICCCOHHRIOHIOCIIRRRI(n3);
        this.ORRICCHIIIIRRRIOIRICOICHOOCIRR = new String[stringArray.length << 1];
        this.CCIHHHIIHRIHRHHHRCRIIRCOHIICCR(false);
        int n5 = 0;
        int[] nArray2 = new int[16];
        int n6 = n4;
        block5: for (int i = 0; i < n6; i += 4) {
            int n7 = nArray[i + 3];
            if (n7 == 0) continue;
            ++n5;
            String string = stringArray[i >> 2];
            switch (n7) {
                case 1: {
                    nArray2[0] = nArray[i];
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, nArray2, 1);
                    continue block5;
                }
                case 2: {
                    nArray2[0] = nArray[i];
                    nArray2[1] = nArray[i + 1];
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, nArray2, 2);
                    continue block5;
                }
                case 3: {
                    nArray2[0] = nArray[i];
                    nArray2[1] = nArray[i + 1];
                    nArray2[2] = nArray[i + 2];
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, nArray2, 3);
                    continue block5;
                }
                default: {
                    if (n7 > nArray2.length) {
                        nArray2 = new int[n7];
                    }
                    int n8 = nArray[i + 1];
                    System.arraycopy(nArray, n8, nArray2, 0, n7);
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, nArray2, n7);
                }
            }
        }
        if (n5 != n2) {
            throw new IllegalStateException("Internal error: Failed rehash(), old count=" + n2 + ", copyCount=" + n5);
        }
    }

    private void CCIHHHIIHRIHRHHHRCRIIRCOHIICCR(boolean bl) {
        this.RROCOIIHICICIOICOCCRHHIOOCCIHH = 0;
        this.RROHOIIIOHHHRRIIIORCOCICIRIIII = this.RRROCHHCORIIHHIOOOHHCOHHRIORHC();
        this.RHHCCOICIOCOOOCOHCCRCOHRRCIRRI = this.RHCCOIRICOORCHHHIIROOROOIOOOOH << 3;
        if (bl) {
            Arrays.fill(this.OHOROHRIHICIRRHRIRHOOICROHOOIO, 0);
            Arrays.fill(this.ORRICCHIIIIRRRIOIRICOICHOOCIRR, null);
        }
    }

    private final int RRROCHHCORIIHHIOOOHHCOHHRIORHC() {
        int n = this.RHCCOIRICOORCHHHIIROOROOIOOOOH;
        return (n << 3) - n;
    }

    protected void ORCRIIOCIHHOCHRRROIHCRCCOHICOR() {
        if (this.RHCCOIRICOORCHHHIIROOROOIOOOOH <= 1024) {
            return;
        }
        throw new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Spill-over slots in symbol table with " + this.RROCOIIHICICIOICOCCRHHIOOCCIHH + " entries, hash area of " + this.RHCCOIRICOORCHHHIIROOROOIOOOOH + " slots is now full (all " + (this.RHCCOIRICOORCHHHIIROOROOIOOOOH >> 3) + " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`");
    }

    static int ORHIHRCHRCICCCOHHRIOHIOCIIRRRI(int n) {
        int n2 = n >> 2;
        if (n2 < 64) {
            return 4;
        }
        if (n2 <= 256) {
            return 5;
        }
        if (n2 <= 1024) {
            return 6;
        }
        return 7;
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        public final int HIIRIHROCOHIRCHHRHIROHHORIOOOH;
        public final int HOCICIRCHCIHRORRIOIHOOOIOOICOC;
        public final int OCRHHCRCRHCOROICICIHIIICCOOCHI;
        public final int[] ORCCIHICOHOHCCCRHCRICCHHCRHRHR;
        public final String[] HRROHOOCIORIOOIHHRRIIOCHOIICOH;
        public final int OHHRCHICIICCRCRIHRHHOIRHCRHIRH;
        public final int IICCORHRICHRCHIOCIHRCHIIOICRHO;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, int n3, int[] nArray, String[] stringArray, int n4, int n5) {
            super();
            this.HIIRIHROCOHIRCHHRHIROHHORIOOOH = n;
            this.HOCICIRCHCIHRORRIOIHOOOIOOICOC = n2;
            this.OCRHHCRCRHCOROICICIHIIICCOOCHI = n3;
            this.ORCCIHICOHOHCCCRHCRICCHHCRHRHR = nArray;
            this.HRROHOOCIORIOOIHHRRIIOCHOIICOH = stringArray;
            this.OHHRCHICIICCRCRIHRHHOIRHCRHIRH = n4;
            this.IICCORHRICHRCHIOCIHRCHIIOICRHO = n5;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            super();
            this.HIIRIHROCOHIRCHHRHIROHHORIOOOH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHCCOIRICOORCHHHIIROOROOIOOOOH;
            this.HOCICIRCHCIHRORRIOIHOOOIOOICOC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RROCOIIHICICIOICOCCRHHIOOCCIHH;
            this.OCRHHCRCRHCOROICICIHIIICCOOCHI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICHRCRRHRCRIRRICOORIOHHHHOCROI;
            this.ORCCIHICOHOHCCCRHCRICCHHCRHRHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHOROHRIHICIRRHRIRHOOICROHOOIO;
            this.HRROHOOCIORIOOIHHRRIIOCHOIICOH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORRICCHIIIIRRRIOIRICOICHOOCIRR;
            this.OHHRCHICIICCRCRIHRHHOIRHCRHIRH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RROHOIIIOHHHRRIIIORCOCICIRIIII;
            this.IICCORHRICHRCHIOCIHRCHIIOICRHO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHHCCOICIOCOOOCOHCCRCOHRRCIRRI;
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HORORRHCOCRIOCROHOHCIIHOHCOHHI(int n) {
            int n2 = n << 3;
            int n3 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORHIHRCHRCICCCOHHRIOHIOCIIRRRI(n);
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, 0, n3, new int[n2], new String[n << 1], n2 - n, n2);
        }
    }
}

