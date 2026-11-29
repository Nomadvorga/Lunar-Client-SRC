/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.InputStream;

public final class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
extends InputStream {
    private final OOOIOHCCCRHHIIRHHIORRIOIRORICO HIRCROHRRORHCRCHCHCCIROIHIICIO;
    private final InputStream CCORHCHIHOCRIHOICHOOOHIRRHRICC;
    private byte[] IOHCHHRRHCOCRRCRCHCHOIICROOOHI;
    private int OOORIIOOCICOHCHRICIOIIOOOCOIHC;
    private final int HIRORIOIROCHOHIOCOIHIOOCCIOHOC;

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, InputStream inputStream, byte[] byArray, int n, int n2) {
        super();
        this.HIRCROHRRORHCRCHCHCCIROIHIICIO = oOOIOHCCCRHHIIRHHIORRIOIRORICO;
        this.CCORHCHIHOCRIHOICHOOOHIRRHRICC = inputStream;
        this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI = byArray;
        this.OOORIIOOCICOHCHRICIOIIOOOCOIHC = n;
        this.HIRORIOIROCHOHIOCOIHIOOCCIOHOC = n2;
    }

    @Override
    public int available() {
        if (this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI != null) {
            return this.HIRORIOIROCHOHIOCOIHIOOCCIOHOC - this.OOORIIOOCICOHCHRICIOIIOOOCOIHC;
        }
        return this.CCORHCHIHOCRIHOICHOOOHIRRHRICC.available();
    }

    @Override
    public void close() {
        this.CCIIOOCHHICCCRHIOOOIHCCHHOHICO();
        this.CCORHCHIHOCRIHOICHOOOHIRRHRICC.close();
    }

    @Override
    public synchronized void mark(int n) {
        if (this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI == null) {
            this.CCORHCHIHOCRIHOICHOOOHIRRHRICC.mark(n);
        }
    }

    @Override
    public boolean markSupported() {
        return this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI == null && this.CCORHCHIHOCRIHOICHOOOHIRRHRICC.markSupported();
    }

    @Override
    public int read() {
        if (this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI != null) {
            int n = this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI[this.OOORIIOOCICOHCHRICIOIIOOOCOIHC++] & 0xFF;
            if (this.OOORIIOOCICOHCHRICIOIIOOOCOIHC >= this.HIRORIOIROCHOHIOCOIHIOOCCIOHOC) {
                this.CCIIOOCHHICCCRHIOOOIHCCHHOHICO();
            }
            return n;
        }
        return this.CCORHCHIHOCRIHOICHOOOHIRRHRICC.read();
    }

    @Override
    public int read(byte[] byArray) {
        return this.read(byArray, 0, byArray.length);
    }

    @Override
    public int read(byte[] byArray, int n, int n2) {
        if (this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI != null) {
            int n3 = this.HIRORIOIROCHOHIOCOIHIOOCCIOHOC - this.OOORIIOOCICOHCHRICIOIIOOOCOIHC;
            if (n2 > n3) {
                n2 = n3;
            }
            System.arraycopy(this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI, this.OOORIIOOCICOHCHRICIOIIOOOCOIHC, byArray, n, n2);
            this.OOORIIOOCICOHCHRICIOIIOOOCOIHC += n2;
            if (this.OOORIIOOCICOHCHRICIOIIOOOCOIHC >= this.HIRORIOIROCHOHIOCOIHIOOCCIOHOC) {
                this.CCIIOOCHHICCCRHIOOOIHCCHHOHICO();
            }
            return n2;
        }
        return this.CCORHCHIHOCRIHOICHOOOHIRRHRICC.read(byArray, n, n2);
    }

    @Override
    public synchronized void reset() {
        if (this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI == null) {
            this.CCORHCHIHOCRIHOICHOOOHIRRHRICC.reset();
        }
    }

    @Override
    public long skip(long l) {
        long l2 = 0L;
        if (this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI != null) {
            int n = this.HIRORIOIROCHOHIOCOIHIOOCCIOHOC - this.OOORIIOOCICOHCHRICIOIIOOOCOIHC;
            if ((long)n > l) {
                this.OOORIIOOCICOHCHRICIOIIOOOCOIHC += (int)l;
                return l;
            }
            this.CCIIOOCHHICCCRHIOOOIHCCHHOHICO();
            l2 += (long)n;
            l -= (long)n;
        }
        if (l > 0L) {
            l2 += this.CCORHCHIHOCRIHOICHOOOHIRRHRICC.skip(l);
        }
        return l2;
    }

    private void CCIIOOCHHICCCRHIOOOIHCCHHOHICO() {
        byte[] byArray = this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI;
        if (byArray != null) {
            this.IOHCHHRRHCOCRRCRCHCHOIICROOOHI = null;
            if (this.HIRCROHRRORHCRCHCHCCIROIHIICIO != null) {
                this.HIRCROHRRORHCRCHCHCCIROIHIICIO.COCOIIIHIRCIHIRRROHHRIRIHHOOCR(byArray);
            }
        }
    }
}

