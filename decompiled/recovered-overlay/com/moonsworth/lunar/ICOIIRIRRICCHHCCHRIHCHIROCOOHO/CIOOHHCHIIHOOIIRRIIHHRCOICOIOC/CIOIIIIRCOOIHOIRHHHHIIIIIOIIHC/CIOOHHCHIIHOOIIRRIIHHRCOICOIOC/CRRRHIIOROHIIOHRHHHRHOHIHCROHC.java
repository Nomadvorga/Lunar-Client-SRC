/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.ref.SoftReference;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends Reader {
    private static final int OIHHIHCCCHHCRHIRHHCRICHICIHROR = 8000;
    protected static final ThreadLocal<SoftReference<byte[][]>> RIRCICOOROIIRCORRHOIHRRRIHHCHI = new ThreadLocal();
    protected final byte[][] OCIIIHCRCIIHHCRRORCHIHOIOICCCC;
    private InputStream HHRCRIORROOIIOCHIORIOCRHIROOCI;
    private final boolean HHCOIICHCOOICHHRCOCROIIOORHRCC;
    protected byte[] RRRCICOOHIOIOHRCHRICHIIICHRHHO;
    protected int OIHIIRCIOHIHHIRHOCRRHHROROROOI;
    protected int RICOHIRIICHHICHROHHCIORRHIHCOI;
    protected int RCRIOOHIRICCCHROIHHHRCCIOHCIIR = -1;
    int ORCIIORROHCCOHCOCIROHHIICCCCCI = 0;
    int ICCIORCIICHHHHIRCIHOIIRRCOHCIC = 0;
    private char[] CROHCHROIOOCRHIHIRIOICIRRCRORH = null;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(InputStream inputStream, boolean bl) {
        super(inputStream == null ? new Object() : inputStream);
        this.HHRCRIORROOIIOCHIORIOCRHIROOCI = inputStream;
        this.OCIIIHCRCIIHHCRRORCHIHOIOICCCC = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOHIIOICIICICCHHRHHCCCHHOIORH();
        byte[] byArray = this.OCIIIHCRCIIHHCRRORCHIHOIOICCCC[0];
        if (byArray == null) {
            byArray = new byte[8000];
        } else {
            this.OCIIIHCRCIIHHCRRORCHIHOIOICCCC[0] = null;
        }
        this.RRRCICOOHIOIOHRCHRICHIIICHRHHO = byArray;
        this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = 0;
        this.RICOHIRIICHHICHROHHCIORRHIHCOI = 0;
        this.HHCOIICHCOOICHHRCOCROIIOORHRCC = bl;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byte[] byArray, int n, int n2, boolean bl) {
        super(new Object());
        this.HHRCRIORROOIIOCHIORIOCRHIROOCI = null;
        this.RRRCICOOHIOIOHRCHRICHIIICHRHHO = byArray;
        this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = n;
        this.RICOHIRIICHHICHROHHCIORRHIHCOI = n + n2;
        this.HHCOIICHCOOICHHRCOCROIIOORHRCC = bl;
        this.OCIIIHCRCIIHHCRRORCHIHOIOICCCC = null;
    }

    private static byte[][] ICOHIIOICIICICCHHRHHCCCHHOIORH() {
        Object object = null;
        SoftReference<byte[][]> softReference = RIRCICOOROIIRCORRHOIHRRRIHHCHI.get();
        if (softReference != null) {
            object = softReference.get();
        }
        if (object == null) {
            object = new byte[1][];
            RIRCICOOROIIRCORRHOIHRRRIHHCHI.set(new SoftReference<byte[][]>((byte[][])object));
        }
        return object;
    }

    protected final boolean IHROOICIORHHRCHIROIORHOCIHCOOC() {
        return this.OCIIIHCRCIIHHCRRORCHIHOIOICCCC != null;
    }

    @Override
    public void close() {
        InputStream inputStream = this.HHRCRIORROOIIOCHIORIOCRHIROOCI;
        if (inputStream != null) {
            this.HHRCRIORROOIIOCHIORIOCRHIROOCI = null;
            if (this.HHCOIICHCOOICHHRCOCROIIOORHRCC) {
                inputStream.close();
            }
        }
        this.RIRIIORRRCIIICRCRHOIORRCRCCRRO();
    }

    @Override
    public int read() {
        if (this.CROHCHROIOOCRHIHIRIOICIRRCRORH == null) {
            this.CROHCHROIOOCRHIHIRIOICIRRCRORH = new char[1];
        }
        if (this.read(this.CROHCHROIOOCRHIHIRIOICIRRCRORH, 0, 1) < 1) {
            return -1;
        }
        return this.CROHCHROIOOCRHIHIRIOICIRRCRORH[0];
    }

    @Override
    public int read(char[] cArray) {
        return this.read(cArray, 0, cArray.length);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public int read(char[] var1_1, int var2_2, int var3_3) {
        if (this.RRRCICOOHIOIOHRCHRICHIIICHRHHO == null) {
            return -1;
        }
        var3_3 += var2_2;
        int var4_4 = var2_2;
        if (this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR >= 0) {
            var1_1[var4_4++] = (char)this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR;
            this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = -1;
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI >= this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
                ++this.ORCIIORROHCCOHCOCIROHHIICCCCCI;
                return 1;
            }
        } else {
            int var5_5 = this.RICOHIRIICHHICHROHHCIORRHIHCOI - this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
            if (!(var5_5 >= 4 || var5_5 >= 1 && this.RRRCICOOHIOIOHRCHRICHIIICHRHHO[this.OIHIIRCIOHIHHIRHOCRRHHROROROOI] >= 0 || this.CIRCRCCOOICHROIROIIHCCICCRIIHH(var5_5))) {
                return -1;
            }
        }
        byte[] var5_6 = this.RRRCICOOHIOIOHRCHRICHIIICHRHHO;
        int var6_7 = this.OIHIIRCIOHIHHIRHOCRRHHROROROOI;
        int var7_8 = this.RICOHIRIICHHICHROHHCIORRHIHCOI;
        int var8_9;
        int var9_10;
        int var10_11;
        int var11_12;
        block0: while (var4_4 < var3_3) {
            asciiRun: {
                if ((var8_9 = var5_6[var6_7++]) < 0) break asciiRun;
                var1_1[var4_4++] = (char)var8_9;
                var10_11 = var7_8 - var6_7;
                var9_10 = var3_3 - var4_4;
                var11_12 = var6_7 + (var10_11 < var9_10 ? var10_11 : var9_10);
                while (var6_7 < var11_12) {
                    if ((var8_9 = var5_6[var6_7++]) >= 0) {
                        var1_1[var4_4++] = (char)var8_9;
                        continue;
                    }
                    break asciiRun;
                }
                break block0;
            }
                if ((var8_9 & 224) == 192) {
                    var8_9 &= 31;
                    var9_10 = 1;
                } else if ((var8_9 & 240) == 224) {
                    var8_9 &= 15;
                    var9_10 = 2;
                } else if ((var8_9 & 248) == 240) {
                    var8_9 &= 15;
                    var9_10 = 3;
                } else {
                    this.OIROHRRICCCRCIIIIRHHIORCOHCIHH(var8_9 & 255, var4_4 - var2_2);
                    var9_10 = 1;
                }
                if (var7_8 - var6_7 < var9_10) {
                    --var6_7;
                    break block0;
                }
                if (((var10_11 = var5_6[var6_7++]) & 192) != 128) {
                    this.IOCRHOICCHCCOOHOIIOCOIHHRRCHHI(var10_11 & 255, var4_4 - var2_2);
                }
                var8_9 = var8_9 << 6 | var10_11 & 63;
                if (var9_10 > 1) {
                    if (((var10_11 = var5_6[var6_7++]) & 192) != 128) {
                        this.IOCRHOICCHCCOOHOIIOCOIHHRRCHHI(var10_11 & 255, var4_4 - var2_2);
                    }
                    var8_9 = var8_9 << 6 | var10_11 & 63;
                    if (var9_10 > 2) {
                        if (((var10_11 = var5_6[var6_7++]) & 192) != 128) {
                            this.IOCRHOICCHCCOOHOIIOCOIHHRRCHHI(var10_11 & 255, var4_4 - var2_2);
                        }
                        var8_9 = var8_9 << 6 | var10_11 & 63;
                        var1_1[var4_4++] = (char)(55296 + ((var8_9 -= 65536) >> 10));
                        var8_9 = 56320 | var8_9 & 1023;
                        if (var4_4 >= var3_3) {
                            this.RCRIOOHIRICCCHROIHHHRCCIOHCIIR = var8_9;
                            break block0;
                        }
                    }
                }
                var1_1[var4_4++] = (char)var8_9;
                if (var6_7 < var7_8) continue block0;
                break block0;
        }
        this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = var6_7;
        var8_9 = var4_4 - var2_2;
        this.ORCIIORROHCCOHCOCIROHHIICCCCCI += var8_9;
        return var8_9;
    }

    protected final InputStream HHIOOOOOOOOOHIIIHHRCIROIORIRII() {
        return this.HHRCRIORROOIIOCHIORIOCRHIROOCI;
    }

    protected final int IOROIIHOIIHRRIRORCRIIOIIOHRCRC() {
        this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = 0;
        this.RICOHIRIICHHICHROHHCIORRHIHCOI = 0;
        if (this.HHRCRIORROOIIOCHIORIOCRHIROOCI != null) {
            int n = this.HHRCRIORROOIIOCHIORIOCRHIROOCI.read(this.RRRCICOOHIOIOHRCHRICHIIICHRHHO, 0, this.RRRCICOOHIOIOHRCHRICHIIICHRHHO.length);
            if (n > 0) {
                this.RICOHIRIICHHICHROHHCIORRHIHCOI = n;
            }
            return n;
        }
        return -1;
    }

    protected final int HIHCICOCROIHOOHHORRHIOHHIHICHO(int n) {
        if (this.HHRCRIORROOIIOCHIORIOCRHIROOCI != null) {
            int n2 = this.HHRCRIORROOIIOCHIORIOCRHIROOCI.read(this.RRRCICOOHIOIOHRCHRICHIIICHRHHO, n, this.RRRCICOOHIOIOHRCHRICHIIICHRHHO.length - n);
            if (n2 > 0) {
                this.RICOHIRIICHHICHROHHCIORRHIHCOI += n2;
            }
            return n2;
        }
        return -1;
    }

    public final void RIRIIORRRCIIICRCRHOIORRCRCCRRO() {
        byte[] byArray;
        if (this.OCIIIHCRCIIHHCRRORCHIHOIOICCCC != null && (byArray = this.RRRCICOOHIOIOHRCHRICHIIICHRHHO) != null) {
            this.RRRCICOOHIOIOHRCHRICHIIICHRHHO = null;
            this.OCIIIHCRCIIHHCRRORCHIHOIOICCCC[0] = byArray;
        }
    }

    private void OIROHRRICCCRCIIIIRHHIORCOHCIHH(int n, int n2) {
        int n3 = this.ICCIORCIICHHHHIRCIHOIIRRCOHCIC + this.OIHIIRCIOHIHHIRHOCRRHHROROROOI - 1;
        int n4 = this.ORCIIORROHCCOHCOCIROHHIICCCCCI + n2 + 1;
        throw new CharConversionException("Invalid UTF-8 start byte 0x" + Integer.toHexString(n) + " (at char #" + n4 + ", byte #" + n3 + ")");
    }

    private void IOCRHOICCHCCOOHOIIOCOIHHRRCHHI(int n, int n2) {
        int n3 = this.ICCIORCIICHHHHIRCIHOIIRRCOHCIC + this.OIHIIRCIOHIHHIRHOCRRHHROROROOI - 1;
        int n4 = this.ORCIIORROHCCOHCOCIROHHIICCCCCI + n2;
        throw new CharConversionException("Invalid UTF-8 middle byte 0x" + Integer.toHexString(n) + " (at char #" + n4 + ", byte #" + n3 + ")");
    }

    private void HIRIRRCOOOORIICRCCCRCRRCIRCRHO(int n, int n2) {
        int n3 = this.ICCIORCIICHHHHIRCIHOIIRRCOHCIC + n;
        int n4 = this.ORCIIORROHCCOHCOCIROHHIICCCCCI;
        throw new CharConversionException("Unexpected EOF in the middle of a multi-byte char: got " + n + ", needed " + n2 + ", at char #" + n4 + ", byte #" + n3 + ")");
    }

    private boolean CIRCRCCOOICHROIROIIHCCICCRIIHH(int n) {
        int n2;
        int n3;
        this.ICCIORCIICHHHHIRCIHOIIRRCOHCIC += this.RICOHIRIICHHICHROHHCIORRHIHCOI - n;
        if (n > 0) {
            if (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI > 0) {
                if (!this.IHROOICIORHHRCHIROIORHOCIHCOOC() && this.HHRCRIORROOIIOCHIORIOCRHIROOCI == null) {
                    throw new IOException(String.format("End-of-input after first %d byte(s) of a UTF-8 character: needed at least one more", n));
                }
                for (n3 = 0; n3 < n; ++n3) {
                    this.RRRCICOOHIOIOHRCHRICHIIICHRHHO[n3] = this.RRRCICOOHIOIOHRCHRICHIIICHRHHO[this.OIHIIRCIOHIHHIRHOCRRHHROROROOI + n3];
                }
                this.OIHIIRCIOHIHHIRHOCRRHHROROROOI = 0;
                this.RICOHIRIICHHICHROHHCIORRHIHCOI = n;
            }
        } else {
            n3 = this.IOROIIHOIIHRRIRORCRIIOIIOHRCRC();
            if (n3 < 1) {
                this.RIRIIORRRCIIICRCRHOIORRCRCCRRO();
                if (n3 < 0) {
                    return false;
                }
                this.CRCOIRCOIIOHRHCROCIHOIRIIRHIOC();
            }
        }
        if ((n3 = this.RRRCICOOHIOIOHRCHRICHIIICHRHHO[this.OIHIIRCIOHIHHIRHOCRRHHROROROOI]) >= 0) {
            return true;
        }
        if ((n3 & 0xE0) == 192) {
            n2 = 2;
        } else if ((n3 & 0xF0) == 224) {
            n2 = 3;
        } else if ((n3 & 0xF8) == 240) {
            n2 = 4;
        } else {
            return true;
        }
        while (this.OIHIIRCIOHIHHIRHOCRRHHROROROOI + n2 > this.RICOHIRIICHHICHROHHCIORRHIHCOI) {
            int n4 = this.HIHCICOCROIHOOHHORRHIOHHIHICHO(this.RICOHIRIICHHICHROHHCIORRHIHCOI);
            if (n4 >= 1) continue;
            if (n4 < 0) {
                this.RIRIIORRRCIIICRCRHOIORRCRCCRRO();
                this.HIRIRRCOOOORIICRCCCRCRRCIRCRHO(this.RICOHIRIICHHICHROHHCIORRHIHCOI, n2);
            }
            this.CRCOIRCOIIOHRHCROCIHOIRIIRHIOC();
        }
        return true;
    }

    protected void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(char[] cArray, int n, int n2) {
        throw new ArrayIndexOutOfBoundsException("read(buf," + n + "," + n2 + "), cbuf[" + cArray.length + "]");
    }

    protected void CRCOIRCOIIOHRHCROCIHOIRIIRHIOC() {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }

    static {
    }
}
