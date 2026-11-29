/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.io.Serializable;
import java.util.Arrays;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements Serializable {
    private final static int RIOOOHOCOHRHRHORHHCHHRRIIHHRCC = 32;
    private final static long ROICOCCROOIRIIORRHHOCCHRCCORCR = 1L;
    protected final static char ROIOORIORHOOOOCRIRCOOIHCCCHCRH = '\u0000';
    final static public int OCHOCRRCHOIOHICOIRHRRIIICIOOOI = -1;
    final static public int HHOIRRCRHOHCIIIIIOOHRIIRICCCRR = -2;
    private transient final int[] IRHCOCRRCRHCOIOIHOIRIIRCRIICOC = new int[128];
    private transient final char[] RCCIOOROOCRHIIORCORIIOOHCRICIC = new char[64];
    private transient final byte[] CHHIOHCORIRCHHOIROOORRHOOHORRR = new byte[64];
    final String OCICHCOHHIIHCORCCHHICHHRIIIIOC;
    private final char HICOORROOOHICRHRRHCIOOIIROICHI;
    private final int RCCICRCCOOCRRIICIOCOICHHROCROH;
    private final boolean CCIRICROIIHHRICROCOORIHOIOORIO;
    private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIHCHHOOCRIHIIHRCCCIHRCOIHHROI;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, boolean bl, char c, int n) {
        super();
        this.OCICHCOHHIIHCORCCHHICHHRIIIIOC = string;
        this.CCIRICROIIHHRICROCOORIHOIOORIO = bl;
        this.HICOORROOOHICRHRRHCIOOIIROICHI = c;
        this.RCCICRCCOOCRRIICIOCOICHHROCROH = n;
        int n2 = string2.length();
        if (n2 != 64) {
            throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + n2 + ")");
        }
        string2.getChars(0, n2, this.RCCIOOROOCRHIIORCORIIOOHCRICIC, 0);
        Arrays.fill(this.IRHCOCRRCRHCOIOIHOIRIIRCRIICOC, -1);
        int n3 = 0;
        while (n3 < n2) {
            char c2 = this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n3];
            this.CHHIOHCORIRCHHOIROOORRHOOHORRR[n3] = (byte)c2;
            this.IRHCOCRRCRHCOIOIHOIRIIRCRIICOC[c2] = n3++;
        }
        if (bl) {
            this.IRHCOCRRCRHCOIOIHOIRIIRCRIICOC[c] = -2;
        }
        this.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI = bl ? CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PADDING_REQUIRED : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PADDING_FORBIDDEN;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string, int n) {
        this(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRICROIIHHRICROCOORIHOIOORIO, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HICOORROOOHICRHRRHCIOOIIROICHI, n);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string, boolean bl, char c, int n) {
        this(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, string, bl, c, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI, n);
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string, boolean bl, char c, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2, int n) {
        super();
        this.OCICHCOHHIIHCORCCHHICHHRIIIIOC = string;
        byte[] byArray = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHHIOHCORIRCHHOIROOORRHOOHORRR;
        System.arraycopy(byArray, 0, this.CHHIOHCORIRCHHOIROOORRHOOHORRR, 0, byArray.length);
        char[] cArray = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCCIOOROOCRHIIORCORIIOOHCRICIC;
        System.arraycopy(cArray, 0, this.RCCIOOROOCRHIIORCORIIOOHCRICIC, 0, cArray.length);
        int[] nArray = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRHCOCRRCRHCOIOIHOIRIIRCRIICOC;
        System.arraycopy(nArray, 0, this.IRHCOCRRCRHCOIOIHOIRIIRCRIICOC, 0, nArray.length);
        this.CCIRICROIIHHRICROCOORIHOIOORIO = bl;
        this.HICOORROOOHICRHRRHCIOOIIROICHI = c;
        this.RCCICRCCOOCRRIICIOCOICHHROCROH = n;
        this.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2;
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2) {
        this(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCICHCOHHIIHCORCCHHICHHRIIIIOC, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRICROIIHHRICROCOORIHOIOORIO, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HICOORROOOHICRHRRHCIOOIIROICHI, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCCICRCCOOCRRIICIOCOICHHROCROH);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIHCORCIICHCRCRRCCOOCOHOIIOROC() {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PADDING_ALLOWED);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIHOCOIHIIOCOCHIRIORORRHIOCHHH() {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PADDING_REQUIRED);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHRHIHIRHOIRCOHIRCCRROIICIHCRH() {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PADDING_FORBIDDEN);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == this.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI ? this : new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COHIRIOHIORRRIOHCOIRHRRHIOCHRC(boolean bl) {
        return bl == this.CCIRICROIIHHRICROCOORIHOIOORIO ? this : new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, this.OCICHCOHHIIHCORCCHHICHHRIIIIOC, bl, this.HICOORROOOHICRHRRHCIOOIIROICHI, this.RCCICRCCOOCRRIICIOCOICHHROCROH);
    }

    protected Object readResolve() {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHOCOCHHOCOORCIIIRHICOCRHHRICH(this.OCICHCOHHIIHCORCCHHICHHRIIIIOC);
        if (this.CCIRICROIIHHRICROCOORIHOIOORIO != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRICROIIHHRICROCOORIHOIOORIO || this.HICOORROOOHICRHRRHCIOOIIROICHI != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HICOORROOOHICRHRRHCIOOIIROICHI || this.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI || this.RCCICRCCOOCRRIICIOCOICHHROCROH != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCCICRCCOOCRRIICIOCOICHHROCROH || this.CCIRICROIIHHRICROCOORIHOIOORIO != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRICROIIHHRICROCOORIHOIOORIO) {
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, this.OCICHCOHHIIHCORCCHHICHHRIIIIOC, this.CCIRICROIIHHRICROCOORIHOIOORIO, this.HICOORROOOHICRHRRHCIOOIIROICHI, this.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI, this.RCCICRCCOOCRRIICIOCOICHHROCROH);
        }
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    public String getName() {
        return this.OCICHCOHHIIHCORCCHHICHHRIIIIOC;
    }

    public boolean IOHIIHRIOCOORIHHRHRRHOIHRRCHOC() {
        return this.CCIRICROIIHHRICROCOORIHOIOORIO;
    }

    public boolean HRIRCHOCRIOCCOOHRHHOCHCCORRRRR() {
        return this.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PADDING_REQUIRED;
    }

    public boolean CRIIHCOOHCOIHRCOIRHHRRIORRIOCO() {
        return this.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI != CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PADDING_FORBIDDEN;
    }

    public boolean CRHICOOOCRHRIIHHOHHCRHICHIHROC(char c) {
        return c == this.HICOORROOOHICRHRRHCIOOIIROICHI;
    }

    public boolean CHIHIRHRCHCHIHRORIHCHRORCOHRRH(int n) {
        return n == this.HICOORROOOHICRHRRHCIOOIIROICHI;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICRIROOOOOHOCRHRCHHHIHOHHIHOHO() {
        return this.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI;
    }

    public char IRCHRHICOCIHHRIHIROCRHCOOCRRRR() {
        return this.HICOORROOOHICRHRRHCIOOIIROICHI;
    }

    public byte HOIIOORORRHOOICCOCCHHROCRHHRRH() {
        return (byte)this.HICOORROOOHICRHRRHCIOOIIROICHI;
    }

    public int OOORHORHIIHRHIRRRHOCRROCIROHCO() {
        return this.RCCICRCCOOCRRIICIOCOICHHROCROH;
    }

    public int IHRRIHORRHOCOIOROOCIHROHHCOIRH(char c) {
        char c2 = c;
        return c2 <= '\u007f' ? this.IRHCOCRRCRHCOIOIHOIRIIRCRIICOC[c2] : -1;
    }

    public int IIIOHROHOHCOIIRCHCOHCRCIOHIIHO(int n) {
        return n <= 127 ? this.IRHCOCRRCRHCOIOIHOIRIIRCRIICOC[n] : -1;
    }

    public int HRIIORRRCCIIHRRIOHOHHIHROCIOHI(byte by) {
        byte by2 = by;
        if (by2 < 0) {
            return -1;
        }
        return this.IRHCOCRRCRHCOIOIHOIRIIRCRIICOC[by2];
    }

    public char RRHRRCRHIHCROCICOCICOHIHRORHHR(int n) {
        return this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n];
    }

    public int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, char[] cArray, int n2) {
        cArray[n2++] = this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 18 & 0x3F];
        cArray[n2++] = this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 12 & 0x3F];
        cArray[n2++] = this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 6 & 0x3F];
        cArray[n2++] = this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n & 0x3F];
        return n2;
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(StringBuilder stringBuilder, int n) {
        stringBuilder.append(this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 18 & 0x3F]);
        stringBuilder.append(this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 12 & 0x3F]);
        stringBuilder.append(this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 6 & 0x3F]);
        stringBuilder.append(this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n & 0x3F]);
    }

    public int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, char[] cArray, int n3) {
        cArray[n3++] = this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 18 & 0x3F];
        cArray[n3++] = this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 12 & 0x3F];
        if (this.IOHIIHRIOCOORIHHRHRRHOIHRRCHOC()) {
            cArray[n3++] = n2 == 2 ? this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 6 & 0x3F] : this.HICOORROOOHICRHRRHCIOOIIROICHI;
            cArray[n3++] = this.HICOORROOOHICRHRRHCIOOIIROICHI;
        } else if (n2 == 2) {
            cArray[n3++] = this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 6 & 0x3F];
        }
        return n3;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(StringBuilder stringBuilder, int n, int n2) {
        stringBuilder.append(this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 18 & 0x3F]);
        stringBuilder.append(this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 12 & 0x3F]);
        if (this.IOHIIHRIOCOORIHHRHRRHOIHRRCHOC()) {
            stringBuilder.append(n2 == 2 ? this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 6 & 0x3F] : this.HICOORROOOHICRHRRHCIOOIIROICHI);
            stringBuilder.append(this.HICOORROOOHICRHRRHCIOOIIROICHI);
        } else if (n2 == 2) {
            stringBuilder.append(this.RCCIOOROOCRHIIORCORIIOOHCRICIC[n >> 6 & 0x3F]);
        }
    }

    public byte HOOROOHOIOHRCHOORCRRICRCIRRCOC(int n) {
        return this.CHHIOHCORIRCHHOIROOORRHOOHORRR[n];
    }

    public int OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, byte[] byArray, int n2) {
        byArray[n2++] = this.CHHIOHCORIRCHHOIROOORRHOOHORRR[n >> 18 & 0x3F];
        byArray[n2++] = this.CHHIOHCORIRCHHOIROOORRHOOHORRR[n >> 12 & 0x3F];
        byArray[n2++] = this.CHHIOHCORIRCHHOIROOORRHOOHORRR[n >> 6 & 0x3F];
        byArray[n2++] = this.CHHIOHCORIRCHHOIROOORRHOOHORRR[n & 0x3F];
        return n2;
    }

    public int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, byte[] byArray, int n3) {
        byArray[n3++] = this.CHHIOHCORIRCHHOIROOORRHOOHORRR[n >> 18 & 0x3F];
        byArray[n3++] = this.CHHIOHCORIRCHHOIROOORRHOOHORRR[n >> 12 & 0x3F];
        if (this.IOHIIHRIOCOORIHHRHRRHOIHRRCHOC()) {
            byte by = (byte)this.HICOORROOOHICRHRRHCIOOIIROICHI;
            byArray[n3++] = n2 == 2 ? this.CHHIOHCORIRCHHOIROOORRHOOHORRR[n >> 6 & 0x3F] : by;
            byArray[n3++] = by;
        } else if (n2 == 2) {
            byArray[n3++] = this.CHHIOHCORIRCHHOIROOORRHOOHORRR[n >> 6 & 0x3F];
        }
        return n3;
    }

    public String encode(byte[] byArray) {
        return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byArray, false);
    }

    public String CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byte[] byArray, boolean bl) {
        int n;
        int n2 = byArray.length;
        StringBuilder stringBuilder = new StringBuilder(n2 + (n2 >> 2) + (n2 >> 3));
        if (bl) {
            stringBuilder.append('\"');
        }
        int n3 = this.OOORHORHIIHRHIRRRHOCRROCIROHCO() >> 2;
        int n4 = 0;
        int n5 = n2 - 3;
        while (n4 <= n5) {
            n = byArray[n4++] << 8;
            n |= byArray[n4++] & 0xFF;
            n = n << 8 | byArray[n4++] & 0xFF;
            this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(stringBuilder, n);
            if (--n3 > 0) continue;
            stringBuilder.append('\\');
            stringBuilder.append('n');
            n3 = this.OOORHORHIIHRHIRRRHOCRROCIROHCO() >> 2;
        }
        n = n2 - n4;
        if (n > 0) {
            int n6 = byArray[n4++] << 16;
            if (n == 2) {
                n6 |= (byArray[n4++] & 0xFF) << 8;
            }
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(stringBuilder, n6, n);
        }
        if (bl) {
            stringBuilder.append('\"');
        }
        return stringBuilder.toString();
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byte[] byArray, boolean bl, String string) {
        int n;
        int n2 = byArray.length;
        StringBuilder stringBuilder = new StringBuilder(n2 + (n2 >> 2) + (n2 >> 3));
        if (bl) {
            stringBuilder.append('\"');
        }
        int n3 = this.OOORHORHIIHRHIRRRHOCRROCIROHCO() >> 2;
        int n4 = 0;
        int n5 = n2 - 3;
        while (n4 <= n5) {
            n = byArray[n4++] << 8;
            n |= byArray[n4++] & 0xFF;
            n = n << 8 | byArray[n4++] & 0xFF;
            this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(stringBuilder, n);
            if (--n3 > 0) continue;
            stringBuilder.append(string);
            n3 = this.OOORHORHIIHRHIRRRHOCRROCIROHCO() >> 2;
        }
        n = n2 - n4;
        if (n > 0) {
            int n6 = byArray[n4++] << 16;
            if (n == 2) {
                n6 |= (byArray[n4++] & 0xFF) << 8;
            }
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(stringBuilder, n6, n);
        }
        if (bl) {
            stringBuilder.append('\"');
        }
        return stringBuilder.toString();
    }

    public byte[] decode(String string) {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.toByteArray();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        int n = 0;
        int n2 = string.length();
        while (n < n2) {
            char c;
            if ((c = string.charAt(n++)) <= ' ') continue;
            int n3 = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(c);
            if (n3 < 0) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(c, 0, null);
            }
            int n4 = n3;
            if (n >= n2) {
                this.COHRORRHRROOOCOHCRCHOROIRROROH();
            }
            if ((n3 = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(c = string.charAt(n++))) < 0) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(c, 1, null);
            }
            n4 = n4 << 6 | n3;
            if (n >= n2) {
                if (!this.HRIRCHOCRIOCCOOHRHHOCHCCORRRRR()) {
                    cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n4 >>= 4);
                    break;
                }
                this.COHRORRHRROOOCOHCRCHOROIRROROH();
            }
            if ((n3 = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(c = string.charAt(n++))) < 0) {
                if (n3 != -2) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(c, 2, null);
                }
                if (!this.CRIIHCOOHCOIHRCOIRHHRRIORRIOCO()) {
                    this.RRCHHIHOHRCIHIIHRCOOROOCIOOHOI();
                }
                if (n >= n2) {
                    this.COHRORRHRROOOCOHCRCHOROIRROROH();
                }
                if (!this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(c = string.charAt(n++))) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(c, 3, "expected padding character '" + this.IRCHRHICOCIHHRIHIROCRHCOOCRRRR() + "'");
                }
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n4 >>= 4);
                continue;
            }
            n4 = n4 << 6 | n3;
            if (n >= n2) {
                if (!this.HRIRCHOCRIOCCOOHRHHOCHCCORRRRR()) {
                    cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORIORIIHOHOCHRRIHCHCOIOIHCROIR(n4 >>= 2);
                    break;
                }
                this.COHRORRHRROOOCOHCRCHOROIRROROH();
            }
            if ((n3 = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(c = string.charAt(n++))) < 0) {
                if (n3 != -2) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(c, 3, null);
                }
                if (!this.CRIIHCOOHCOIHRCOIRHHRRIORRIOCO()) {
                    this.RRCHHIHOHRCIHIIHRCOOROOCIOOHOI();
                }
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORIORIIHOHOCHRRIHCHCOIOIHCROIR(n4 >>= 2);
                continue;
            }
            n4 = n4 << 6 | n3;
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOROOHROORHOOCHOHHOHRIIIHIHOCI(n4);
        }
    }

    public String toString() {
        return this.OCICHCOHHIIHCORCCHHICHHRIIIIOC;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object == null || object.getClass() != this.getClass()) {
            return false;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HICOORROOOHICRHRRHCIOOIIROICHI == this.HICOORROOOHICRHRRHCIOOIIROICHI && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCCICRCCOOCRRIICIOCOICHHROCROH == this.RCCICRCCOOCRRIICIOCOICHHROCROH && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIRICROIIHHRICROCOORIHOIOORIO == this.CCIRICROIIHHRICROCOORIHOIOORIO && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI == this.CIHCHHOOCRIHIIHRCCCIHRCOIHHROI && this.OCICHCOHHIIHCORCCHHICHHRIIIIOC.equals(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCICHCOHHIIHCORCCHHICHHRIIIIOC);
    }

    public int hashCode() {
        return this.OCICHCOHHIIHCORCCHHICHHRIIIIOC.hashCode();
    }

    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char c, int n, String string) {
        String string2 = c <= ' ' ? "Illegal white space character (code 0x" + Integer.toHexString(c) + ") as character #" + (n + 1) + " of 4-char base64 unit: can only used between units" : (this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(c) ? "Unexpected padding character ('" + this.IRCHRHICOCIHHRIHIROCRHCOOCRRRR() + "') as character #" + (n + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character" : (!Character.isDefined(c) || Character.isISOControl(c) ? "Illegal character (code 0x" + Integer.toHexString(c) + ") in base64 content" : "Illegal character '" + c + "' (code 0x" + Integer.toHexString(c) + ") in base64 content"));
        if (string != null) {
            string2 = string2 + ": " + string;
        }
        throw new IllegalArgumentException(string2);
    }

    protected void COHRORRHRROOOCOHCRCHOROIRROROH() {
        throw new IllegalArgumentException(this.ROCHIOCCCCIOHRCCHCIHCRIRRIHRCO());
    }

    protected void RRCHHIHOHRCIHIIHRCOOROOCIOOHOI() {
        throw new IllegalArgumentException(this.RRCIIRRCHCRICHIHCOICIIOORHRORC());
    }

    protected String RRCIIRRCHCRICHIHCOICIIOORHRORC() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured", this.getName());
    }

    public String ROCHIOCCCCIOHRCCHCIHCRIRRIHRCO() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects padding (one or more '%c' characters) at the end. This Base64Variant might have been incorrectly configured", this.getName(), Character.valueOf(this.IRCHRHICOCIHHRIHIROCRHCOOCRRRR()));
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        PADDING_FORBIDDEN,
        PADDING_REQUIRED,
        PADDING_ALLOWED;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

