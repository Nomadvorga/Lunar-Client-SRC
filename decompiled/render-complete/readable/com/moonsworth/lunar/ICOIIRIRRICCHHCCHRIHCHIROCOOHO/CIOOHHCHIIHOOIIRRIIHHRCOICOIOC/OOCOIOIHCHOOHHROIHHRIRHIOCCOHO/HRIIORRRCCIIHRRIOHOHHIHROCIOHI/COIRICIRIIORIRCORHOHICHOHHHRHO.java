/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

public class COIRICIRIIORIRCORHOHICHOHHHRHO
extends Reader {
    protected final static int OCHICHHIIICIIHOHCORIIICRHIHOIH = 0x10FFFF;
    protected final static char OOHHROHRIOIOCRRCIRRCIIHORRROHH = '\u0000';
    protected final OOOIOHCCCRHHIIRHHIORRIOIRORICO OCCOIIORIHHRIRICHHHRICORROOOOH;
    protected InputStream HICRICHHIICRCHHCCICRCIIIRCHHRH;
    protected byte[] RHRHIHOHROICHIHIHRICCCCHIORIRO;
    protected int OOORIIOOCICOHCHRICIOIIOOOCOIHC;
    protected int CHICOCIOCCRRCCRCOHRHHROHOIOHII;
    protected final boolean RORRCICIOICOIRRICCCIIOCCIHCIRH;
    protected char HOHRHCRIICHRORROOCRIOCCCOHRROH = '\u0000';
    protected int ORCIIORROHCCOHCOCIROHHIICCCCCI;
    protected int ICCIORCIICHHHHIRCIHOIIRRCOHCIC;
    protected final boolean CROCCCRIIIOCCCHRROCCOCOCCCIRRR;
    protected char[] CCHORRRHCOHOORROCIRRCRHIHCHOCI;

    public COIRICIRIIORIRCORHOHICHOHHHRHO(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, InputStream inputStream, byte[] byArray, int n, int n2, boolean bl) {
        super();
        this.OCCOIIORIHHRIRICHHHRICORROOOOH = oOOIOHCCCRHHIIRHHIORRIOIRORICO;
        this.HICRICHHIICRCHHCCICRCIIIRCHHRH = inputStream;
        this.RHRHIHOHROICHIHIHRICCCCHIORIRO = byArray;
        this.OOORIIOOCICOHCHRICIOIIOOOCOIHC = n;
        this.CHICOCIOCCRRCCRCOHRHHROHOIOHII = n2;
        this.RORRCICIOICOIRRICCCIIOCCIHCIRH = bl;
        this.CROCCCRIIIOCCCHRROCCOCOCCCIRRR = inputStream != null;
    }

    @Override
    public void close() {
        InputStream inputStream = this.HICRICHHIICRCHHCCICRCIIIRCHHRH;
        if (inputStream != null) {
            this.HICRICHHIICRCHHCCICRCIIIRCHHRH = null;
            this.RCCHHCIRRIOHCIIOROHOCRHCRHCHRI();
            inputStream.close();
        }
    }

    @Override
    public int read() {
        if (this.CCHORRRHCOHOORROCIRRCRHIHCHOCI == null) {
            this.CCHORRRHCOHOORROCIRRCRHIHCHOCI = new char[1];
        }
        if (this.read(this.CCHORRRHCOHOORROCIRRCRHIHCHOCI, 0, 1) < 1) {
            return -1;
        }
        return this.CCHORRRHCOHOORROCIRRCRHIHCHOCI[0];
    }

    @Override
    public int read(char[] cArray, int n, int n2) {
        int n3;
        int n4;
        if (this.RHRHIHOHROICHIHIHRICCCCHIORIRO == null) {
            return -1;
        }
        if (n2 < 1) {
            return n2;
        }
        if (n < 0 || n + n2 > cArray.length) {
            this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(cArray, n, n2);
        }
        int n5 = n;
        int n6 = n2 + n;
        if (this.HOHRHCRIICHRORROOCRIOCCCOHRROH != '\u0000') {
            cArray[n5++] = this.HOHRHCRIICHRORROOCRIOCCCOHRROH;
            this.HOHRHCRIICHRORROOCRIOCCCOHRROH = '\u0000';
        } else {
            n4 = this.CHICOCIOCCRRCCRCOHRHHROHOIOHII - this.OOORIIOOCICOHCHRICIOIIOOOCOIHC;
            if (n4 < 4 && !this.CIRCRCCOOICHROIROIIHCCICCRIIHH(n4)) {
                if (n4 == 0) {
                    return -1;
                }
                this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO(this.CHICOCIOCCRRCCRCOHRHHROHOIOHII - this.OOORIIOOCICOHCHRICIOIIOOOCOIHC, 4);
            }
        }
        n4 = this.CHICOCIOCCRRCCRCOHRHHROHOIOHII - 4;
        while (n5 < n6 && this.OOORIIOOCICOHCHRICIOIIOOOCOIHC <= n4) {
            int n7;
            int n8;
            n3 = this.OOORIIOOCICOHCHRICIOIIOOOCOIHC;
            if (this.RORRCICIOICOIRRICCCIIOCCIHCIRH) {
                n8 = this.RHRHIHOHROICHIHIHRICCCCHIORIRO[n3] << 8 | this.RHRHIHOHROICHIHIHRICCCCHIORIRO[n3 + 1] & 0xFF;
                n7 = (this.RHRHIHOHROICHIHIHRICCCCHIORIRO[n3 + 2] & 0xFF) << 8 | this.RHRHIHOHROICHIHIHRICCCCHIORIRO[n3 + 3] & 0xFF;
            } else {
                n7 = this.RHRHIHOHROICHIHIHRICCCCHIORIRO[n3] & 0xFF | (this.RHRHIHOHROICHIHIHRICCCCHIORIRO[n3 + 1] & 0xFF) << 8;
                n8 = this.RHRHIHOHROICHIHIHRICCCCHIORIRO[n3 + 2] & 0xFF | this.RHRHIHOHROICHIHIHRICCCCHIORIRO[n3 + 3] << 8;
            }
            this.OOORIIOOCICOHCHRICIOIIOOOCOIHC += 4;
            if (n8 != 0) {
                int n9 = (n8 &= 0xFFFF) - 1 << 16 | n7;
                if (n8 > 16) {
                    this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(n9, n5 - n, String.format(" (above 0x%08x)", 0x10FFFF));
                }
                cArray[n5++] = (char)(55296 + (n9 >> 10));
                n7 = 0xDC00 | n9 & 0x3FF;
                if (n5 >= n6) {
                    this.HOHRHCRIICHRORROOCRIOCCCOHRROH = (char)n9;
                    break;
                }
            }
            cArray[n5++] = (char)n7;
        }
        n3 = n5 - n;
        this.ORCIIORROHCCOHCOCIROHHIICCCCCI += n3;
        return n3;
    }

    private void HIRIRRCOOOORIICRCCCRCRRCIRCRHO(int n, int n2) {
        int n3 = this.ICCIORCIICHHHHIRCIHOIIRRCOHCIC + n;
        int n4 = this.ORCIIORROHCCOHCOCIROHHIICCCCCI;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + n + ", needed " + n2 + ", at char #" + n4 + ", byte #" + n3 + ")");
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, int n2, String string) {
        int n3 = this.ICCIORCIICHHHHIRCIHOIIRRCOHCIC + this.OOORIIOOCICOHCHRICIOIIOOOCOIHC - 1;
        int n4 = this.ORCIIORROHCCOHCOCIROHHIICCCCCI + n2;
        throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(n) + string + " at char #" + n4 + ", byte #" + n3 + ")");
    }

    private boolean CIRCRCCOOICHROIROIIHCCICCRIIHH(int n) {
        int n2;
        if (this.HICRICHHIICRCHHCCICRCIIIRCHHRH == null || this.RHRHIHOHROICHIHIHRICCCCHIORIRO == null) {
            return false;
        }
        this.ICCIORCIICHHHHIRCIHOIIRRCOHCIC += this.CHICOCIOCCRRCCRCOHRHHROHOIOHII - n;
        if (n > 0) {
            if (this.OOORIIOOCICOHCHRICIOIIOOOCOIHC > 0) {
                System.arraycopy(this.RHRHIHOHROICHIHIHRICCCCHIORIRO, this.OOORIIOOCICOHCHRICIOIIOOOCOIHC, this.RHRHIHOHROICHIHIHRICCCCHIORIRO, 0, n);
                this.OOORIIOOCICOHCHRICIOIIOOOCOIHC = 0;
            }
            this.CHICOCIOCCRRCCRCOHRHHROHOIOHII = n;
        } else {
            this.OOORIIOOCICOHCHRICIOIIOOOCOIHC = 0;
            n2 = this.HICRICHHIICRCHHCCICRCIIIRCHHRH.read(this.RHRHIHOHROICHIHIHRICCCCHIORIRO);
            if (n2 < 1) {
                this.CHICOCIOCCRRCCRCOHRHHROHOIOHII = 0;
                if (n2 < 0) {
                    if (this.CROCCCRIIIOCCCHRROCCOCOCCCIRRR) {
                        this.RCCHHCIRRIOHCIIOROHOCRHCRHCHRI();
                    }
                    return false;
                }
                this.CRCOIRCOIIOHRHCROCIHOIRIIRHIOC();
            }
            this.CHICOCIOCCRRCCRCOHRHHROHOIOHII = n2;
        }
        while (this.CHICOCIOCCRRCCRCOHRHHROHOIOHII < 4) {
            n2 = this.HICRICHHIICRCHHCCICRCIIIRCHHRH.read(this.RHRHIHOHROICHIHIHRICCCCHIORIRO, this.CHICOCIOCCRRCCRCOHRHHROHOIOHII, this.RHRHIHOHROICHIHIHRICCCCHIORIRO.length - this.CHICOCIOCCRRCCRCOHRHHROHOIOHII);
            if (n2 < 1) {
                if (n2 < 0) {
                    if (this.CROCCCRIIIOCCCHRROCCOCOCCCIRRR) {
                        this.RCCHHCIRRIOHCIIOROHOCRHCRHCHRI();
                    }
                    this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO(this.CHICOCIOCCRRCCRCOHRHHROHOIOHII, 4);
                }
                this.CRCOIRCOIIOHRHCROCIHOIRIIRHIOC();
            }
            this.CHICOCIOCCRRCCRCOHRHHROHOIOHII += n2;
        }
        return true;
    }

    private void RCCHHCIRRIOHCIIOROHOCRHCRHCHRI() {
        byte[] byArray = this.RHRHIHOHROICHIHIHRICCCCHIORIRO;
        if (byArray != null) {
            this.RHRHIHOHROICHIHIHRICCCCHIORIRO = null;
            if (this.OCCOIIORIHHRIRICHHHRICORROOOOH != null) {
                this.OCCOIIORIHHRIRICHHHRICORROOOOH.COCOIIIHIRCIHIRRROHHRIRIHHOOCR(byArray);
            }
        }
    }

    private void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(char[] cArray, int n, int n2) {
        throw new ArrayIndexOutOfBoundsException(String.format("read(buf,%d,%d), cbuf[%d]", n, n2, cArray.length));
    }

    private void CRCOIRCOIIOHRHCROCIHOIRIIRHIOC() {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }
}

