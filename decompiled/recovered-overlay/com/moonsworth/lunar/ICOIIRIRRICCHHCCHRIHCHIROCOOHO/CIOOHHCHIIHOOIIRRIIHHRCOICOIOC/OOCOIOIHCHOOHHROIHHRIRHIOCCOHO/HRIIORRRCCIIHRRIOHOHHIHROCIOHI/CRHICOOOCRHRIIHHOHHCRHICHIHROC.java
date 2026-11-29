/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

public final class CRHICOOOCRHRIIHHOHHCRHICHIHROC
extends Writer {
    final static int HIRCORHORHRROOIOHCRORRICHHOHRO = 55296;
    final static int COIRRRIRRHCICCOCICCCROHRRROICH = 56319;
    final static int CCIRHCRRRCRROCCRCHCRCCIIRORCHH = 56320;
    final static int OIOHORCRCIOIHIHCRHIRIOIOHOHORH = 57343;
    private final OOOIOHCCCRHHIIRHHIORRIOIRORICO HROIHIOCROOOIHIRICCHORRCIIIRRH;
    private OutputStream CICROIOHROROHCOCOIRCHOOOOROOHI;
    private byte[] OCCOOCORHROIHIICRCICICCRHIRCRC;
    private final int IIHHROHRIHRIHROHRHIOIROHRIROHO;
    private int RHCOHHCORHCIHCRRHIHHORIROCOCHO;
    private int RCRIOOHIRICCCHROIHHHRCCIOHCIIR;

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, OutputStream outputStream) {
        super();
        this.HROIHIOCROOOIHIRICCHORRCIIIRRH = oOOIOHCCCRHHIIRHHIORRIOIRORICO;
        this.CICROIOHROROHCOCOIRCHOOOOROOHI = outputStream;
        this.OCCOOCORHROIHIICRCICICCRHIRCRC = oOOIOHCCCRHHIIRHHIORRIOIRORICO.ROIHCRIORRHRIOIORCOIORCIIIICCR();
        this.IIHHROHRIHRIHROHRHIOIROHRIROHO = this.OCCOOCORHROIHIICRCICICCRHIRCRC.length - 4;
        this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = 0;
    }

    @Override
    public Writer java_io_Writer_append(char c) {
        this.write(c);
        return this;
    }

    @Override
    public void close() {
        if (this.CICROIOHROROHCOCOIRCHOOOOROOHI != null) {
            if (this.RHCOHHCORHCIHCRRHIHHORIROCOCHO > 0) {
                this.CICROIOHROROHCOCOIRCHOOOOROOHI.write(this.OCCOOCORHROIHIICRCICICCRHIRCRC, 0, this.RHCOHHCORHCIHCRRHIHHORIROCOCHO);
                this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = 0;
            }
            OutputStream outputStream = this.CICROIOHROROHCOCOIRCHOOOOROOHI;
            this.CICROIOHROROHCOCOIRCHOOOOROOHI = null;
            byte[] byArray = this.OCCOOCORHROIHIICRCICICCRHIRCRC;
            if (byArray != null) {
                this.OCCOOCORHROIHIICRCICICCRHIRCRC = null;
                this.HROIHIOCROOOIHIRICCHORRCIIIRRH.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(byArray);
            }
            outputStream.close();
            int n = this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR;
            this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = 0;
            if (n > 0) {
                CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIHIRHHOOORHRIIROOROHIHIHOHRCO(n);
            }
        }
    }

    @Override
    public void flush() {
        if (this.CICROIOHROROHCOCOIRCHOOOOROOHI != null) {
            if (this.RHCOHHCORHCIHCRRHIHHORIROCOCHO > 0) {
                this.CICROIOHROROHCOCOIRCHOOOOROOHI.write(this.OCCOOCORHROIHIICRCICICCRHIRCRC, 0, this.RHCOHHCORHCIHCRRHIHHORIROCOCHO);
                this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = 0;
            }
            this.CICROIOHROROHCOCOIRCHOOOOROOHI.flush();
        }
    }

    @Override
    public void write(char[] cArray) {
        this.write(cArray, 0, cArray.length);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void write(char[] var1_1, int var2_2, int var3_3) {
        int var4_4;
        if (var3_3 < 2) {
            if (var3_3 == 1) {
                this.write(var1_1[var2_2]);
            }
            return;
        }
        if (this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR > 0) {
            var4_4 = var1_1[var2_2++];
            --var3_3;
            this.write(this.RIIOIRRICIHIIORRIOCRCHRIIRCRHC(var4_4));
        }
        var4_4 = this.RHCOHHCORHCIHCRRHIHHORIROCOCHO;
        byte[] var5_5 = this.OCCOOCORHROIHIICRCICICCRHIRCRC;
        int var6_6 = this.IIHHROHRIHRIHROHRHIOIROHRIROHO;
        var3_3 += var2_2;
        block0: while (var2_2 < var3_3) {
            if (var4_4 >= var6_6) {
                this.CICROIOHROROHCOCOIRCHOOOOROOHI.write(var5_5, 0, var4_4);
                var4_4 = 0;
            }
            int var7_7;
            block1: {
            if ((var7_7 = var1_1[var2_2++]) >= 128) break block1;
            var5_5[var4_4++] = (byte)var7_7;
            int var8_8 = var3_3 - var2_2;
            int var9_9 = var6_6 - var4_4;
            if (var8_8 > var9_9) {
                var8_8 = var9_9;
            }
            var8_8 += var2_2;
            while (var2_2 < var8_8) {
                if ((var7_7 = var1_1[var2_2++]) < 128) {
                    var5_5[var4_4++] = (byte)var7_7;
                    continue;
                }
                break block1;
            }
            continue block0;
            }
                if (var7_7 < 2048) {
                    var5_5[var4_4++] = (byte)(192 | var7_7 >> 6);
                    var5_5[var4_4++] = (byte)(128 | var7_7 & 63);
                    continue block0;
                }
                if (var7_7 < 55296 || var7_7 > 57343) {
                    var5_5[var4_4++] = (byte)(224 | var7_7 >> 12);
                    var5_5[var4_4++] = (byte)(128 | var7_7 >> 6 & 63);
                    var5_5[var4_4++] = (byte)(128 | var7_7 & 63);
                    continue block0;
                }
                if (var7_7 > 56319) {
                    this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = var4_4;
                    CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIHIRHHOOORHRIIROOROHIHIHOHRCO(var7_7);
                }
                this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = var7_7;
                if (var2_2 >= var3_3) break block0;
                if ((var7_7 = this.RIIOIRRICIHIIORRIOCRCHRIIRCRHC(var1_1[var2_2++])) > 0x10FFFF) {
                    this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = var4_4;
                    CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIHIRHHOOORHRIIROOROHIHIHOHRCO(var7_7);
                }
                var5_5[var4_4++] = (byte)(240 | var7_7 >> 18);
                var5_5[var4_4++] = (byte)(128 | var7_7 >> 12 & 63);
                var5_5[var4_4++] = (byte)(128 | var7_7 >> 6 & 63);
                var5_5[var4_4++] = (byte)(128 | var7_7 & 63);
                continue block0;
        }
        this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = var4_4;
    }

    @Override
    public void write(int n) {
        if (this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR > 0) {
            n = this.RIIOIRRICIHIIORRIOCRCHRIIRCRHC(n);
        } else if (n >= 55296 && n <= 57343) {
            if (n > 56319) {
                CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIHIRHHOOORHRIIROOROHIHIHOHRCO(n);
            }
            this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = n;
            return;
        }
        if (this.RHCOHHCORHCIHCRRHIHHORIROCOCHO >= this.IIHHROHRIHRIHROHRHIOIROHRIROHO) {
            this.CICROIOHROROHCOCOIRCHOOOOROOHI.write(this.OCCOOCORHROIHIICRCICICCRHIRCRC, 0, this.RHCOHHCORHCIHCRRHIHHORIROCOCHO);
            this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = 0;
        }
        if (n < 128) {
            this.OCCOOCORHROIHIICRCICICCRHIRCRC[this.RHCOHHCORHCIHCRRHIHHORIROCOCHO++] = (byte)n;
        } else {
            int n2 = this.RHCOHHCORHCIHCRRHIHHORIROCOCHO;
            if (n < 2048) {
                this.OCCOOCORHROIHIICRCICICCRHIRCRC[n2++] = (byte)(0xC0 | n >> 6);
                this.OCCOOCORHROIHIICRCICICCRHIRCRC[n2++] = (byte)(0x80 | n & 0x3F);
            } else if (n <= 65535) {
                this.OCCOOCORHROIHIICRCICICCRHIRCRC[n2++] = (byte)(0xE0 | n >> 12);
                this.OCCOOCORHROIHIICRCICICCRHIRCRC[n2++] = (byte)(0x80 | n >> 6 & 0x3F);
                this.OCCOOCORHROIHIICRCICICCRHIRCRC[n2++] = (byte)(0x80 | n & 0x3F);
            } else {
                if (n > 0x10FFFF) {
                    CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIHIRHHOOORHRIIROOROHIHIHOHRCO(n);
                }
                this.OCCOOCORHROIHIICRCICICCRHIRCRC[n2++] = (byte)(0xF0 | n >> 18);
                this.OCCOOCORHROIHIICRCICICCRHIRCRC[n2++] = (byte)(0x80 | n >> 12 & 0x3F);
                this.OCCOOCORHROIHIICRCICICCRHIRCRC[n2++] = (byte)(0x80 | n >> 6 & 0x3F);
                this.OCCOOCORHROIHIICRCICICCRHIRCRC[n2++] = (byte)(0x80 | n & 0x3F);
            }
            this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = n2;
        }
    }

    @Override
    public void write(String string) {
        this.write(string, 0, string.length());
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void write(String var1_1, int var2_2, int var3_3) {
        int var4_4;
        if (var3_3 < 2) {
            if (var3_3 == 1) {
                this.write(var1_1.charAt(var2_2));
            }
            return;
        }
        if (this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR > 0) {
            var4_4 = var1_1.charAt(var2_2++);
            --var3_3;
            this.write(this.RIIOIRRICIHIIORRIOCRCHRIIRCRHC(var4_4));
        }
        var4_4 = this.RHCOHHCORHCIHCRRHIHHORIROCOCHO;
        byte[] var5_5 = this.OCCOOCORHROIHIICRCICICCRHIRCRC;
        int var6_6 = this.IIHHROHRIHRIHROHRHIOIROHRIROHO;
        var3_3 += var2_2;
        block0: while (var2_2 < var3_3) {
            if (var4_4 >= var6_6) {
                this.CICROIOHROROHCOCOIRCHOOOOROOHI.write(var5_5, 0, var4_4);
                var4_4 = 0;
            }
            int var7_7;
            block1: {
            if ((var7_7 = var1_1.charAt(var2_2++)) >= 128) break block1;
            var5_5[var4_4++] = (byte)var7_7;
            int var8_8 = var3_3 - var2_2;
            int var9_9 = var6_6 - var4_4;
            if (var8_8 > var9_9) {
                var8_8 = var9_9;
            }
            var8_8 += var2_2;
            while (var2_2 < var8_8) {
                if ((var7_7 = (int)var1_1.charAt(var2_2++)) < 128) {
                    var5_5[var4_4++] = (byte)var7_7;
                    continue;
                }
                break block1;
            }
            continue block0;
            }
                if (var7_7 < 2048) {
                    var5_5[var4_4++] = (byte)(192 | var7_7 >> 6);
                    var5_5[var4_4++] = (byte)(128 | var7_7 & 63);
                    continue block0;
                }
                if (var7_7 < 55296 || var7_7 > 57343) {
                    var5_5[var4_4++] = (byte)(224 | var7_7 >> 12);
                    var5_5[var4_4++] = (byte)(128 | var7_7 >> 6 & 63);
                    var5_5[var4_4++] = (byte)(128 | var7_7 & 63);
                    continue block0;
                }
                if (var7_7 > 56319) {
                    this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = var4_4;
                    CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIHIRHHOOORHRIIROOROHIHIHOHRCO(var7_7);
                }
                this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = var7_7;
                if (var2_2 >= var3_3) break block0;
                if ((var7_7 = this.RIIOIRRICIHIIORRIOCRCHRIIRCRHC(var1_1.charAt(var2_2++))) > 0x10FFFF) {
                    this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = var4_4;
                    CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIHIRHHOOORHRIIROOROHIHIHOHRCO(var7_7);
                }
                var5_5[var4_4++] = (byte)(240 | var7_7 >> 18);
                var5_5[var4_4++] = (byte)(128 | var7_7 >> 12 & 63);
                var5_5[var4_4++] = (byte)(128 | var7_7 >> 6 & 63);
                var5_5[var4_4++] = (byte)(128 | var7_7 & 63);
                continue block0;
        }
        this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = var4_4;
    }

    protected int RIIOIRRICIHIIORRIOCRCHRIIRCRHC(int n) {
        int n2 = this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR;
        this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = 0;
        if (n < 56320 || n > 57343) {
            throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(n2) + ", second 0x" + Integer.toHexString(n) + "; illegal combination");
        }
        return 65536 + (n2 - 55296 << 10) + (n - 56320);
    }

    protected static void CIHIRHHOOORHRIIROOROHIHIHOHRCO(int n) {
        throw new IOException(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HICHHCIHRHROHIHRHORHCICIOOIIHC(n));
    }

    protected static String HICHHCIHRHROHIHRHORHCICIOOIIHC(int n) {
        if (n > 0x10FFFF) {
            return "Illegal character point (0x" + Integer.toHexString(n) + ") to output; max is 0x10FFFF as per RFC 4627";
        }
        if (n >= 55296) {
            if (n <= 56319) {
                return "Unmatched first part of surrogate pair (0x" + Integer.toHexString(n) + ")";
            }
            return "Unmatched second part of surrogate pair (0x" + Integer.toHexString(n) + ")";
        }
        return "Illegal character point (0x" + Integer.toHexString(n) + ") to output";
    }

    @Override
    public Appendable java_lang_Appendable_append(char c) {
        return this.java_io_Writer_append(c);
    }
}
