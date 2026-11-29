/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.lang.ref.SoftReference;

public final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends Writer {
    final static int IORHCHIOROROOROCCOCCCROIHCRCHH = 55296;
    final static int ORHIROHIOIIHOICIIOROIHOICOCCCI = 56319;
    final static int RHOOHCORHIIHCICIHCICOHCOHORIIO = 56320;
    final static int IROICHRCCOHOIOCOHIRIHIRHOIROCC = 57343;
    private final static int RCCRHIIRHCHHIRIRHRRCCCCRIRIRIR = 8000;
    protected final static ThreadLocal<SoftReference<byte[][]>> HHORRIROCRICIIHCCIRRHICCRORRII = new ThreadLocal();
    protected final byte[][] IRHCRCRCCRRHOOHICROHHIRIHICOCI;
    private OutputStream CICROIOHROROHCOCOIRCHOOOOROOHI;
    private byte[] OCCOOCORHROIHIICRCICICCRHIRCRC;
    private final int HRCCORIRCHCHCRCRIHCHOIHOCHCIOO;
    private int RHCOHHCORHCIHCRRHIHHORIROCOCHO;
    int RCRIOOHIRICCCHROIHHHRCCIOHCIIR = 0;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OutputStream outputStream) {
        super();
        this.CICROIOHROROHCOCOIRCHOOOOROOHI = outputStream;
        this.IRHCRCRCCRRHOOHICROHHIRIHICOCI = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOHIIOICIICICCHHRHHCCCHHOIORH();
        byte[] byArray = this.IRHCRCRCCRRHOOHICROHHIRIHICOCI[0];
        if (byArray == null) {
            byArray = new byte[8000];
        } else {
            this.IRHCRCRCCRRHOOHICROHHIRIHICOCI[0] = null;
        }
        this.OCCOOCORHROIHIICRCICICCRHIRCRC = byArray;
        this.HRCCORIRCHCHCRCRIHCHOIHOCHCIOO = this.OCCOOCORHROIHIICRCICICCRHIRCRC.length - 4;
        this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = 0;
    }

    private static byte[][] ICOHIIOICIICICCHHRHHCCCHHOIORH() {
        Object object = null;
        SoftReference<byte[][]> softReference = HHORRIROCRICIIHCCIRRHICCRORRII.get();
        if (softReference != null) {
            object = softReference.get();
        }
        if (object == null) {
            object = new byte[1][];
            HHORRIROCRICIIHCCIRRHICCRORRII.set(new SoftReference<byte[][]>((byte[][])object));
        }
        return object;
    }

    @Override
    public Writer java_io_Writer_append(char c) {
        this.write(c);
        return this;
    }

    @Override
    public void close() {
        if (this.CICROIOHROROHCOCOIRCHOOOOROOHI != null) {
            byte[] byArray;
            if (this.RHCOHHCORHCIHCRRHIHHORIROCOCHO > 0) {
                this.CICROIOHROROHCOCOIRCHOOOOROOHI.write(this.OCCOOCORHROIHIICRCICICCRHIRCRC, 0, this.RHCOHHCORHCIHCRRHIHHORIROCOCHO);
                this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = 0;
            }
            OutputStream outputStream = this.CICROIOHROROHCOCOIRCHOOOOROOHI;
            this.CICROIOHROROHCOCOIRCHOOOOROOHI = null;
            if (this.IRHCRCRCCRRHOOHICROHHIRIHICOCI != null && (byArray = this.OCCOOCORHROIHIICRCICICCRHIRCRC) != null) {
                this.OCCOOCORHROIHIICRCICICCRHIRCRC = null;
                this.IRHCRCRCCRRHOOHICROHHIRIHICOCI[0] = byArray;
            }
            outputStream.close();
            int n = this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR;
            this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = 0;
            if (n > 0) {
                this.ROICORRRRHROHORCHIIHIHRRICRRHC(n);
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
        int var6_6 = this.HRCCORIRCHCHCRCRIHCHOIHOCHCIOO;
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
                    this.ROICORRRRHROHORCHIIHIHRRICRRHC(var7_7);
                }
                this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = var7_7;
                if (var2_2 >= var3_3) break block0;
                if ((var7_7 = this.RIIOIRRICIHIIORRIOCRCHRIIRCRHC(var1_1[var2_2++])) > 0x10FFFF) {
                    this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = var4_4;
                    this.ROICORRRRHROHORCHIIHIHRRICRRHC(var7_7);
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
                this.ROICORRRRHROHORCHIIHIHRRICRRHC(n);
            }
            this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = n;
            return;
        }
        if (this.RHCOHHCORHCIHCRRHIHHORIROCOCHO >= this.HRCCORIRCHCHCRCRIHCHOIHOCHCIOO) {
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
                    this.ROICORRRRHROHORCHIIHIHRRICRRHC(n);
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
        int var6_6 = this.HRCCORIRCHCHCRCRIHCHOIHOCHCIOO;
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
                    this.ROICORRRRHROHORCHIIHIHRRICRRHC(var7_7);
                }
                this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = var7_7;
                if (var2_2 >= var3_3) break block0;
                if ((var7_7 = this.RIIOIRRICIHIIORRIOCRCHRIIRCRHC(var1_1.charAt(var2_2++))) > 0x10FFFF) {
                    this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = var4_4;
                    this.ROICORRRRHROHORCHIIHIHRRICRRHC(var7_7);
                }
                var5_5[var4_4++] = (byte)(240 | var7_7 >> 18);
                var5_5[var4_4++] = (byte)(128 | var7_7 >> 12 & 63);
                var5_5[var4_4++] = (byte)(128 | var7_7 >> 6 & 63);
                var5_5[var4_4++] = (byte)(128 | var7_7 & 63);
                continue block0;
        }
        this.RHCOHHCORHCIHCRRHIHHORIROCOCHO = var4_4;
    }

    private int RIIOIRRICIHIIORRIOCRCHRIIRCRHC(int n) {
        int n2 = this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR;
        this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = 0;
        if (n < 56320 || n > 57343) {
            throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(n2) + ", second 0x" + Integer.toHexString(n) + "; illegal combination");
        }
        return 65536 + (n2 - 55296 << 10) + (n - 56320);
    }

    private void ROICORRRRHROHORCHIIHIHRRICRRHC(int n) {
        if (n > 0x10FFFF) {
            throw new IOException("Illegal character point (0x" + Integer.toHexString(n) + ") to output; max is 0x10FFFF as per RFC 4627");
        }
        if (n >= 55296) {
            if (n <= 56319) {
                throw new IOException("Unmatched first part of surrogate pair (0x" + Integer.toHexString(n) + ")");
            }
            throw new IOException("Unmatched second part of surrogate pair (0x" + Integer.toHexString(n) + ")");
        }
        throw new IOException("Illegal character point (0x" + Integer.toHexString(n) + ") to output");
    }

    @Override
    public Appendable java_lang_Appendable_append(char c) {
        return this.java_io_Writer_append(c);
    }

    static {
    }
}
