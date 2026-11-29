/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public class COIRICIRIIORIRCORHOHICHOHHHRHO {
    final static char[] IOROOOOIRCHCORIOHCOHHIICHIRRIR = new char[0];
    final static int HIOHRROCOIIRICIRRIRHOHICOOHCRH = 500;
    final static int IICIOHCRIRCCHRCCICORHOORIHROCC = 65536;
    private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIHHRCIHHCROOORICRIHCROIRIHOCH;
    private char[] RRRROHIHHHORRCRHRCCHCRCRRIICCC;
    private int CRCICIRROHOHRHRICOHOOIIIOOOORO;
    private int OHCCCHIOICRRIIIIHHHCIRRIIOCHOR;
    private ArrayList<char[]> HORHHOIORHIRHHHOCIHOOOOOIRRHHI;
    private boolean ICORCOCOHCOICHRHIRHOICCHRRHHHO;
    private int CHHIRORIHHIHIRCICRRHIOOIORHRIR;
    private char[] HOHICHCHCHRRCORICHCCCCCIIICICR;
    private int RRIRCICCIOHCOHCCCIOCOOIHOHROCR;
    private String RRIIRROCCOHHOCRIRICHHIOHOHHOII;
    private char[] RROCCICIHCIIRHHHRRCOOOCHIHIHOI;

    public COIRICIRIIORIRCORHOHICHOHHHRHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.RIHHRCIHHCROOORICRIHCROIRIHOCH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, char[] cArray) {
        this(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.HOHICHCHCHRRCORICHCCCCCIIICICR = cArray;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = cArray.length;
        this.CRCICIRROHOHRHRICOHOOIIIOOOORO = -1;
    }

    public static COIRICIRIIORIRCORHOHICHOHHHRHO CRIHCRIRROOHHOHCCHOCIICHHIRRHR(char[] cArray) {
        return new COIRICIRIIORIRCORHOHICHOHHHRHO(null, cArray);
    }

    public void RROOICHIOCOIRCHCROOCRRHCOHHRIO() {
        this.CRCICIRROHOHRHRICOHOOIIIOOOORO = -1;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = 0;
        this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR = 0;
        this.RRRROHIHHHORRCRHRCCHCRCRRIICCC = null;
        this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = null;
        if (this.ICORCOCOHCOICHRHIRHOICCHRRHHHO) {
            this.RCOOOCICOCIROIRICCHCCICIIRIORC();
        }
        if (this.RIHHRCIHHCROOORICRIHCROIRIHOCH != null && this.HOHICHCHCHRRCORICHCCCCCIIICICR != null) {
            char[] cArray = this.HOHICHCHCHRRCORICHCCCCCIIICICR;
            this.HOHICHCHCHRRCORICHCCCCCIIICICR = null;
            this.RIHHRCIHHCROOORICRIHCROIRIHOCH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(2, cArray);
        }
    }

    public void RCIHRRHHIIORCIHRORCIIICICOIHCO() {
        this.CRCICIRROHOHRHRICOHOOIIIOOOORO = -1;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = 0;
        this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR = 0;
        this.RRRROHIHHHORRCRHRCCHCRCRRIICCC = null;
        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = null;
        this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = null;
        if (this.ICORCOCOHCOICHRHIRHOICCHRRHHHO) {
            this.RCOOOCICOCIROIRICCHCCICIIRIORC();
        }
    }

    public void HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(char c) {
        this.CRCICIRROHOHRHRICOHOOIIIOOOORO = -1;
        this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR = 0;
        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = null;
        this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = null;
        if (this.ICORCOCOHCOICHRHIRHOICCHRRHHHO) {
            this.RCOOOCICOCIROIRICCHCCICIIRIORC();
        } else if (this.HOHICHCHCHRRCORICHCCCCCIIICICR == null) {
            this.HOHICHCHCHRRCORICHCCCCCIIICICR = this.RHHRCHOCOORRCRRIHOHHHIORHHHOIC(1);
        }
        this.HOHICHCHCHRRCORICHCCCCCIIICICR[0] = c;
        this.CHHIRORIHHIHIRCICRRHIOOIORHRIR = 1;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = 1;
    }

    public void HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(char[] cArray, int n, int n2) {
        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = null;
        this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = null;
        this.RRRROHIHHHORRCRHRCCHCRCRRIICCC = cArray;
        this.CRCICIRROHOHRHRICOHOOIIIOOOORO = n;
        this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR = n2;
        if (this.ICORCOCOHCOICHRHIRHOICCHRRHHHO) {
            this.RCOOOCICOCIROIRICCHCCICIIRIORC();
        }
    }

    public void RCORHCHCCORHIOICHIHCOOHHHOOHHH(char[] cArray, int n, int n2) {
        this.RRRROHIHHHORRCRHRCCHCRCRRIICCC = null;
        this.CRCICIRROHOHRHRICOHOOIIIOOOORO = -1;
        this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR = 0;
        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = null;
        this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = null;
        if (this.ICORCOCOHCOICHRHIRHOICCHRRHHHO) {
            this.RCOOOCICOCIROIRICCHCCICIIRIORC();
        } else if (this.HOHICHCHCHRRCORICHCCCCCIIICICR == null) {
            this.HOHICHCHCHRRCORICHCCCCCIIICICR = this.RHHRCHOCOORRCRRIHOHHHIORHHHOIC(n2);
        }
        this.CHHIRORIHHIHIRCICRRHIOOIORHRIR = 0;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = 0;
        this.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(cArray, n, n2);
    }

    public void RHRIIIOICIOOICOHOIHHIIRORHORIR(String string, int n, int n2) {
        this.RRRROHIHHHORRCRHRCCHCRCRRIICCC = null;
        this.CRCICIRROHOHRHRICOHOOIIIOOOORO = -1;
        this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR = 0;
        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = null;
        this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = null;
        if (this.ICORCOCOHCOICHRHIRHOICCHRRHHHO) {
            this.RCOOOCICOCIROIRICCHCCICIIRIORC();
        } else if (this.HOHICHCHCHRRCORICHCCCCCIIICICR == null) {
            this.HOHICHCHCHRRCORICHCCCCCIIICICR = this.RHHRCHOCOORRCRRIHOHHHIORHHHOIC(n2);
        }
        this.CHHIRORIHHIHIRCICRRHIOOIORHRIR = 0;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = 0;
        this.COIRICIRIIORIRCORHOHICHOHHHRHO(string, n, n2);
    }

    public void ICCORRIRHHORRICCHCIORCRRRORIOH(String string) {
        this.RRRROHIHHHORRCRHRCCHCRCRRIICCC = null;
        this.CRCICIRROHOHRHRICOHOOIIIOOOORO = -1;
        this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR = 0;
        this.IIIHOCHOOHROHORICCORHCHOORRCRI(string.length());
        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = string;
        this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = null;
        if (this.ICORCOCOHCOICHRHIRHOICCHRRHHHO) {
            this.RCOOOCICOCIROIRICCHCCICIIRIORC();
        }
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = 0;
    }

    public char[] OHRCOIRROHCOCCCROOCIIOHHCOCOHC() {
        return this.HOHICHCHCHRRCORICHCCCCCIIICICR;
    }

    private char[] RHHRCHOCOORRCRRIHOHHHIORHHHOIC(int n) {
        if (this.RIHHRCIHHCROOORICRIHCROIRIHOCH != null) {
            return this.RIHHRCIHHCROOORICRIHCROIRIHOCH.RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC(2, n);
        }
        return new char[Math.max(n, 500)];
    }

    private void RCOOOCICOCIROIRICCHCCICIIRIORC() {
        this.ICORCOCOHCOICHRHIRHOICCHRRHHHO = false;
        this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.clear();
        this.CHHIRORIHHIHIRCICRRHIOOIORHRIR = 0;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = 0;
    }

    public int size() {
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0) {
            return this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR;
        }
        if (this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI != null) {
            return this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI.length;
        }
        if (this.RRIIRROCCOHHOCRIRICHHIOHOHHOII != null) {
            return this.RRIIRROCCOHHOCRIRICHHIOHOHHOII.length();
        }
        return this.CHHIRORIHHIHIRCICRRHIOOIORHRIR + this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR;
    }

    public int IHROIIRRORICRIROIIOIRROIOCCHOR() {
        return this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0 ? this.CRCICIRROHOHRHRICOHOOIIIOOOORO : 0;
    }

    public boolean IROCRHIIIRRCOCCCORHOIRIHRRCRCR() {
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0 || this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI != null) {
            return true;
        }
        return this.RRIIRROCCOHHOCRIRICHHIOHOHHOII == null;
    }

    public char[] RROICIORORIRHRIIRHHOCRIOIORCRR() {
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0) {
            return this.RRRROHIHHHORRCRHRCCHCRCRRIICCC;
        }
        if (this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI != null) {
            return this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI;
        }
        if (this.RRIIRROCCOHHOCRIRICHHIOHOHHOII != null) {
            this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = this.RRIIRROCCOHHOCRIRICHHIOHOHHOII.toCharArray();
            return this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI;
        }
        if (!this.ICORCOCOHCOICHRHIRHOICCHRRHHHO) {
            return this.HOHICHCHCHRRCORICHCCCCCIIICICR == null ? IOROOOOIRCHCORIOHCOHHIICHIRRIR : this.HOHICHCHCHRRCORICHCCCCCIIICICR;
        }
        return this.CRIIRCOIIHIRIRIRHHRCICIIRORHHI();
    }

    public String RHOOOIROHOCCRHOCRROHOCICHOOCCC() {
        if (this.RRIIRROCCOHHOCRIRICHHIOHOHHOII == null) {
            if (this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI != null) {
                this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = new String(this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI);
            } else if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0) {
                if (this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR < 1) {
                    this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = "";
                    return "";
                }
                this.IIIHOCHOOHROHORICCORHCHOORRCRI(this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR);
                this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = new String(this.RRRROHIHHHORRCRHRCCHCRCRRIICCC, this.CRCICIRROHOHRHRICOHOOIIIOOOORO, this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR);
            } else {
                int n = this.CHHIRORIHHIHIRCICRRHIOOIORHRIR;
                int n2 = this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR;
                if (n == 0) {
                    if (n2 == 0) {
                        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = "";
                    } else {
                        this.IIIHOCHOOHROHORICCORHCHOORRCRI(n2);
                        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = new String(this.HOHICHCHCHRRCORICHCCCCCIIICICR, 0, n2);
                    }
                } else {
                    this.IIIHOCHOOHROHORICCORHCHOORRCRI(n + n2);
                    StringBuilder stringBuilder = new StringBuilder(n + n2);
                    if (this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI != null) {
                        int n3 = this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.size();
                        for (int i = 0; i < n3; ++i) {
                            char[] cArray = this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.get(i);
                            stringBuilder.append(cArray, 0, cArray.length);
                        }
                    }
                    stringBuilder.append(this.HOHICHCHCHRRCORICHCCCCCIIICICR, 0, this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR);
                    this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = stringBuilder.toString();
                }
            }
        }
        return this.RRIIRROCCOHHOCRIRICHHIOHOHHOII;
    }

    public char[] CRIIRCOIIHIRIRIRHHRCICIIRORHHI() {
        char[] cArray = this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI;
        if (cArray == null) {
            this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = cArray = this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH();
        }
        return cArray;
    }

    public double HOCHOCOCRCCRICOHIIRRIICOCIIHHI(boolean bl) {
        try {
            return COCIOCRRHIIRIROIHICIROOIIHCHIR.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(this.RHOOOIROHOCCRHOCRROHOCICHOOCCC(), bl);
        }
        catch (IOException iOException) {
            throw new NumberFormatException(iOException.getMessage());
        }
    }

    @Deprecated
    public double CIICRRHHHIRCCCIHIOCROCRHCRRIIR() {
        return this.HOCHOCOCRCCRICOHIIRRIICOCIIHHI(false);
    }

    @Deprecated
    public float OIOIICRRROHOCRIOIOHRHIOOOIOORO() {
        return this.ROICORRCCIRRCOHRROIORIHHRRIHRO(false);
    }

    public float ROICORRCCIRRCOHRROIORIHHRRIHRO(boolean bl) {
        try {
            return COCIOCRRHIIRIROIHICIROOIIHCHIR.CCHRCIIOCOOCHICHORRHRRORCHOIOH(this.RHOOOIROHOCCRHOCRROHOCICHOOCCC(), bl);
        }
        catch (IOException iOException) {
            throw new NumberFormatException(iOException.getMessage());
        }
    }

    @Deprecated
    public BigDecimal HOCCHIHRIROIHIRRORCCCCICIIHRHR() {
        try {
            return COCIOCRRHIIRIROIHICIROOIIHCHIR.parseBigDecimal(this.CRIIRCOIIHIRIRIRHHRCICIIRORHHI());
        }
        catch (IOException iOException) {
            throw new NumberFormatException(iOException.getMessage());
        }
    }

    public int IHICHCCIROIHCCRHCOORHRHOOIRHIR(boolean bl) {
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0 && this.RRRROHIHHHORRCRHRCCHCRCRRIICCC != null) {
            if (bl) {
                return -COCIOCRRHIIRIROIHICIROOIIHCHIR.RRHICHRIRRRCORIIIOICHIOIROCCRO(this.RRRROHIHHHORRCRHRCCHCRCRRIICCC, this.CRCICIRROHOHRHRICOHOOIIIOOOORO + 1, this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR - 1);
            }
            return COCIOCRRHIIRIROIHICIROOIIHCHIR.RRHICHRIRRRCORIIIOICHIOIROCCRO(this.RRRROHIHHHORRCRHRCCHCRCRRIICCC, this.CRCICIRROHOHRHRICOHOOIIIOOOORO, this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR);
        }
        if (bl) {
            return -COCIOCRRHIIRIROIHICIROOIIHCHIR.RRHICHRIRRRCORIIIOICHIOIROCCRO(this.HOHICHCHCHRRCORICHCCCCCIIICICR, 1, this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR - 1);
        }
        return COCIOCRRHIIRIROIHICIROOIIHCHIR.RRHICHRIRRRCORIIIOICHIOIROCCRO(this.HOHICHCHCHRRCORICHCCCCCIIICICR, 0, this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR);
    }

    public long CRICHOIIRORRHOOOICROHIIHRHCCRC(boolean bl) {
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0 && this.RRRROHIHHHORRCRHRCCHCRCRRIICCC != null) {
            if (bl) {
                return -COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC(this.RRRROHIHHHORRCRHRCCHCRCRRIICCC, this.CRCICIRROHOHRHRICOHOOIIIOOOORO + 1, this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR - 1);
            }
            return COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC(this.RRRROHIHHHORRCRHRCCHCRCRRIICCC, this.CRCICIRROHOHRHRICOHOOIIIOOOORO, this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR);
        }
        if (bl) {
            return -COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC(this.HOHICHCHCHRRCORICHCCCCCIIICICR, 1, this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR - 1);
        }
        return COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC(this.HOHICHCHCHRRCORICHCCCCCIIICICR, 0, this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR);
    }

    public int ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Writer writer) {
        int n;
        if (this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI != null) {
            writer.write(this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI);
            return this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI.length;
        }
        if (this.RRIIRROCCOHHOCRIRICHHIOHOHHOII != null) {
            writer.write(this.RRIIRROCCOHHOCRIRICHHIOHOHHOII);
            return this.RRIIRROCCOHHOCRIRICHHIOHOHHOII.length();
        }
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0) {
            int n2 = this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR;
            if (n2 > 0) {
                writer.write(this.RRRROHIHHHORRCRHRCCHCRCRRIICCC, this.CRCICIRROHOHRHRICOHOOIIIOOOORO, n2);
            }
            return n2;
        }
        int n3 = 0;
        if (this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI != null) {
            int n4 = this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.size();
            for (n = 0; n < n4; ++n) {
                char[] cArray = this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.get(n);
                int n5 = cArray.length;
                n3 += n5;
                writer.write(cArray, 0, n5);
            }
        }
        if ((n = this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR) > 0) {
            n3 += n;
            writer.write(this.HOHICHCHCHRRCORICHCCCCCIIICICR, 0, n);
        }
        return n3;
    }

    public void IICRROIHRHCRCIORORHOHCHORRROOI() {
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0) {
            this.RHHROCHIHOCOICHCCCHCOIRIIHCICH(16);
        }
    }

    public void RCORHCHCCORHIOICHIHCOOHHHOOHHH(char c) {
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0) {
            this.RHHROCHIHOCOICHCCCHCOIRIIHCICH(16);
        }
        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = null;
        this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = null;
        char[] cArray = this.HOHICHCHCHRRCORICHCCCCCIIICICR;
        if (this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR >= cArray.length) {
            this.HCRICRROOCRICCCCHRICCOCRIHHOIH(1);
            this.expand();
            cArray = this.HOHICHCHCHRRCORICHCCCCCIIICICR;
        }
        cArray[this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR++] = c;
    }

    public void HRHHIHCRCCIORIOOIIHROOIIRHIOHH(char[] cArray, int n, int n2) {
        int n3;
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0) {
            this.RHHROCHIHOCOICHCCCHCOIRIIHCICH(n2);
        }
        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = null;
        this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = null;
        char[] cArray2 = this.HOHICHCHCHRRCORICHCCCCCIIICICR;
        int n4 = cArray2.length - this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR;
        if (n4 >= n2) {
            System.arraycopy(cArray, n, cArray2, this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR, n2);
            this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR += n2;
            return;
        }
        this.HCRICRROOCRICCCCHRICCOCRIHHOIH(n2);
        if (n4 > 0) {
            System.arraycopy(cArray, n, cArray2, this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR, n4);
            n += n4;
            n2 -= n4;
        }
        do {
            this.expand();
            n3 = Math.min(this.HOHICHCHCHRRCORICHCCCCCIIICICR.length, n2);
            System.arraycopy(cArray, n, this.HOHICHCHCHRRCORICHCCCCCIIICICR, 0, n3);
            this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR += n3;
            n += n3;
        } while ((n2 -= n3) > 0);
    }

    public void COIRICIRIIORIRCORHOHICHOHHHRHO(String string, int n, int n2) {
        int n3;
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0) {
            this.RHHROCHIHOCOICHCCCHCOIRIIHCICH(n2);
        }
        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = null;
        this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = null;
        char[] cArray = this.HOHICHCHCHRRCORICHCCCCCIIICICR;
        int n4 = cArray.length - this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR;
        if (n4 >= n2) {
            string.getChars(n, n + n2, cArray, this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR);
            this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR += n2;
            return;
        }
        this.HCRICRROOCRICCCCHRICCOCRIHHOIH(n2);
        if (n4 > 0) {
            string.getChars(n, n + n4, cArray, this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR);
            n2 -= n4;
            n += n4;
        }
        do {
            this.expand();
            n3 = Math.min(this.HOHICHCHCHRRCORICHCCCCCIIICICR.length, n2);
            string.getChars(n, n + n3, this.HOHICHCHCHRRCORICHCCCCCIIICICR, 0);
            this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR += n3;
            n += n3;
        } while ((n2 -= n3) > 0);
    }

    private void HCRICRROOCRICCCCHRICCOCRIHHOIH(int n) {
        int n2 = this.CHHIRORIHHIHIRCICRRHIOOIORHRIR + this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR + n;
        if (n2 < 0) {
            n2 = Integer.MAX_VALUE;
        }
        this.IIIHOCHOOHROHORICCORHCHOORRCRI(n2);
    }

    public char[] OICRHCRCROIHROHCCOHIIOCOCCCIRH() {
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0) {
            this.RHHROCHIHOCOICHCCCHCOIRIIHCICH(1);
        } else {
            char[] cArray = this.HOHICHCHCHRRCORICHCCCCCIIICICR;
            if (cArray == null) {
                this.HOHICHCHCHRRCORICHCCCCCIIICICR = this.RHHRCHOCOORRCRRIHOHHHIORHHHOIC(0);
            } else if (this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR >= cArray.length) {
                this.expand();
            }
        }
        return this.HOHICHCHCHRRCORICHCCCCCIIICICR;
    }

    public char[] HHIOIRCHHICRRRROCRROHHIOOIIOCO() {
        char[] cArray;
        this.CRCICIRROHOHRHRICOHOOIIIOOOORO = -1;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = 0;
        this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR = 0;
        this.RRRROHIHHHORRCRHRCCHCRCRRIICCC = null;
        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = null;
        this.RROCCICIHCIIRHHHRRCOOOCHIHIHOI = null;
        if (this.ICORCOCOHCOICHRHIRHOICCHRRHHHO) {
            this.RCOOOCICOCIROIRICCHCCICIIRIORC();
        }
        if ((cArray = this.HOHICHCHCHRRCORICHCCCCCIIICICR) == null) {
            this.HOHICHCHCHRRCORICHCCCCCIIICICR = cArray = this.RHHRCHOCOORRCRRIHOHHHIORHHHOIC(0);
        }
        return cArray;
    }

    public int HOHCIORICOCORHHHOOIHORCIRRCORH() {
        return this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR;
    }

    public void HCHORICOIROIIHIIOHOIIIHRHCHIRC(int n) {
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = n;
    }

    public String IRORIHCOHRCRRHCHOOROIRCCCHCRII(int n) {
        String string;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = n;
        if (this.CHHIRORIHHIHIRCICRRHIOOIORHRIR > 0) {
            return this.RHOOOIROHOCCRHOCRROHOCICHOOCCC();
        }
        int n2 = this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR;
        this.IIIHOCHOOHROHORICCORHCHOORRCRI(n2);
        this.RRIIRROCCOHHOCRIRICHHIOHOHHOII = string = n2 == 0 ? "" : new String(this.HOHICHCHCHRRCORICHCCCCCIIICICR, 0, n2);
        return string;
    }

    public char[] OOCHCIHRIHRRHHOICORROHORIOOICR() {
        if (this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI == null) {
            this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI = new ArrayList();
        }
        this.ICORCOCOHCOICHRHIRHOICCHRRHHHO = true;
        this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.add(this.HOHICHCHCHRRCORICHCCCCCIIICICR);
        int n = this.HOHICHCHCHRRCORICHCCCCCIIICICR.length;
        this.CHHIRORIHHIHIRCICRRHIOOIORHRIR += n;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = 0;
        this.IIIHOCHOOHROHORICCORHCHOORRCRI(this.CHHIRORIHHIHIRCICRRHIOOIORHRIR);
        int n2 = n + (n >> 1);
        if (n2 < 500) {
            n2 = 500;
        } else if (n2 > 65536) {
            n2 = 65536;
        }
        char[] cArray = this.IRROORRHICOICROOCHCCIHCRHOORCH(n2);
        this.HOHICHCHCHRRCORICHCCCCCIIICICR = cArray;
        return cArray;
    }

    public String CCIHRCIHIIRIRCCRORROORHRRRICCC(int n, boolean bl) {
        int n2;
        if (bl && ((n2 = n - 1) < 0 || this.HOHICHCHCHRRCORICHCCCCCIIICICR[n2] <= ' ')) {
            return this.IOIHHCCRORHRCHCCIOHHCIRHIROCCO(n2);
        }
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = n;
        return this.RHOOOIROHOCCRHOCRROHOCICHOOCCC();
    }

    private String IOIHHCCRORHRCHCCIOHHCIRHIROCCO(int n) {
        while (true) {
            char[] cArray = this.HOHICHCHCHRRCORICHCCCCCIIICICR;
            while (--n >= 0) {
                if (cArray[n] <= ' ') continue;
                this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = n + 1;
                return this.RHOOOIROHOCCRHOCRROHOCICHOOCCC();
            }
            if (this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI == null || this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.isEmpty()) break;
            this.HOHICHCHCHRRCORICHCCCCCIIICICR = this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.remove(this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.size() - 1);
            n = this.HOHICHCHCHRRCORICHCCCCCIIICICR.length;
        }
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = 0;
        this.ICORCOCOHCOICHRHIRHOICCHRRHHHO = false;
        return this.RHOOOIROHOCCRHOCRROHOCICHOOCCC();
    }

    public char[] HCHCHHIRCRRCIOCHRCCHHIHOICCOHH() {
        char[] cArray = this.HOHICHCHCHRRCORICHCCCCCIIICICR;
        int n = cArray.length;
        int n2 = n + (n >> 1);
        if (n2 > 65536) {
            n2 = n + (n >> 2);
        }
        this.HOHICHCHCHRRCORICHCCCCCIIICICR = Arrays.copyOf(cArray, n2);
        return this.HOHICHCHCHRRCORICHCCCCCIIICICR;
    }

    public char[] OHHORIHHIHHORIHIICHCICHCRIHIHC(int n) {
        char[] cArray = this.HOHICHCHCHRRCORICHCCCCCIIICICR;
        if (cArray.length >= n) {
            return cArray;
        }
        this.HOHICHCHCHRRCORICHCCCCCIIICICR = cArray = Arrays.copyOf(cArray, n);
        return cArray;
    }

    public String toString() {
        try {
            return this.RHOOOIROHOCCRHOCRROHOCICHOOCCC();
        }
        catch (IOException iOException) {
            return "TextBuffer: Exception when reading contents";
        }
    }

    private void RHHROCHIHOCOICHCCCHCOIRIIHCICH(int n) {
        int n2 = this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR;
        this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR = 0;
        char[] cArray = this.RRRROHIHHHORRCRHRCCHCRCRRIICCC;
        this.RRRROHIHHHORRCRHRCCHCRCRRIICCC = null;
        int n3 = this.CRCICIRROHOHRHRICOHOOIIIOOOORO;
        this.CRCICIRROHOHRHRICOHOOIIIOOOORO = -1;
        int n4 = n2 + n;
        if (this.HOHICHCHCHRRCORICHCCCCCIIICICR == null || n4 > this.HOHICHCHCHRRCORICHCCCCCIIICICR.length) {
            this.HOHICHCHCHRRCORICHCCCCCIIICICR = this.RHHRCHOCOORRCRRIHOHHHIORHHHOIC(n4);
        }
        if (n2 > 0) {
            System.arraycopy(cArray, n3, this.HOHICHCHCHRRCORICHCCCCCIIICICR, 0, n2);
        }
        this.CHHIRORIHHIHIRCICRRHIOOIORHRIR = 0;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = n2;
    }

    private void expand() {
        if (this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI == null) {
            this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI = new ArrayList();
        }
        char[] cArray = this.HOHICHCHCHRRCORICHCCCCCIIICICR;
        this.ICORCOCOHCOICHRHIRHOICCHRRHHHO = true;
        this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.add(cArray);
        this.CHHIRORIHHIHIRCICRRHIOOIORHRIR += cArray.length;
        this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR = 0;
        int n = cArray.length;
        int n2 = n + (n >> 1);
        if (n2 < 500) {
            n2 = 500;
        } else if (n2 > 65536) {
            n2 = 65536;
        }
        this.HOHICHCHCHRRCORICHCCCCCIIICICR = this.IRROORRHICOICROOCHCCIHCRHOORCH(n2);
    }

    private char[] CCIICHHIIHCHRHIRIORIOOHOOIOIRH() {
        if (this.RRIIRROCCOHHOCRIRICHHIOHOHHOII != null) {
            return this.RRIIRROCCOHHOCRIRICHHIOHOHHOII.toCharArray();
        }
        if (this.CRCICIRROHOHRHRICOHOOIIIOOOORO >= 0) {
            int n = this.OHCCCHIOICRRIIIIHHHCIRRIIOCHOR;
            if (n < 1) {
                return IOROOOOIRCHCORIOHCOHHIICHIRRIR;
            }
            this.IIIHOCHOOHROHORICCORHCHOORRCRI(n);
            int n2 = this.CRCICIRROHOHRHRICOHOOIIIOOOORO;
            if (n2 == 0) {
                return Arrays.copyOf(this.RRRROHIHHHORRCRHRCCHCRCRRIICCC, n);
            }
            return Arrays.copyOfRange(this.RRRROHIHHHORRCRHRCCHCRCRRIICCC, n2, n2 + n);
        }
        int n = this.size();
        if (n < 1) {
            return IOROOOOIRCHCORIOHCOHHIICHIRRIR;
        }
        this.IIIHOCHOOHROHORICCORHCHOORRCRI(n);
        int n3 = 0;
        char[] cArray = this.IRROORRHICOICROOCHCCIHCRHOORCH(n);
        if (this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI != null) {
            int n4 = this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.size();
            for (int i = 0; i < n4; ++i) {
                char[] cArray2 = this.HORHHOIORHIRHHHOCIHOOOOOIRRHHI.get(i);
                int n5 = cArray2.length;
                System.arraycopy(cArray2, 0, cArray, n3, n5);
                n3 += n5;
            }
        }
        System.arraycopy(this.HOHICHCHCHRRCORICHCCCCCIIICICR, 0, cArray, n3, this.RRIRCICCIOHCOHCCCIOCOOIHOHROCR);
        return cArray;
    }

    private char[] IRROORRHICOICROOCHCCIHCRHOORCH(int n) {
        return new char[n];
    }

    protected void IIIHOCHOOHROHORICCORHCHOORRCRI(int n) {
    }

    static {
    }
}

