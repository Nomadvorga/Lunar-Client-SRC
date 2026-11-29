/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.io.OutputStream;
import java.util.LinkedList;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends OutputStream {
    public static final byte[] OOIRICIHOHCHOHHCHOHRHCCOROHOOC = new byte[0];
    private static final int RROHRCOIICCOHORIROOHCRROOHRIII = 500;
    private static final int HIOOCHHRHROICIHRCHIOIOCIRHHOCC = 131072;
    static final int HRRHOICICHCRRCIOHHHIRIHHOHOCHR = 40;
    private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHIHIIRRROCHHOIHHHHOOCICHOORII;
    private final LinkedList<byte[]> IRRCCHIIORHCHHHOOICHIRORICIOCO = new LinkedList();
    private int CIHOHRHICHOHHHRHHOHROIRCOCRCII;
    private byte[] ORRROROIIIRRRHIIIOOICCOIRHOORI;
    private int HIRRCRICORHHCCCCHHCOIHRHIRCICI;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        this(null);
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, 500);
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n) {
        this(null, n);
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n) {
        super();
        this.RHIHIIRRROCHHOIHHHHOOCICHOORII = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        if (n > 131072) {
            n = 131072;
        }
        this.ORRROROIIIRRRHIIIOOICCOIRHOORI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null ? new byte[n] : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCCORHOOICRRHCROCRIHIHROORCCII(2);
    }

    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, byte[] byArray, int n) {
        super();
        this.RHIHIIRRROCHHOIHHHHOOCICHOORII = null;
        this.ORRROROIIIRRRHIIIOOICCOIRHOORI = byArray;
        this.HIRRCRICORHHCCCCHHCOIHRHIRCICI = n;
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC CCIHRCIHIIRIRCCRORROORHRRRICCC(byte[] byArray, int n) {
        return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(null, byArray, n);
    }

    public void reset() {
        this.CIHOHRHICHOHHHRHHOHROIRCOCRCII = 0;
        this.HIRRCRICORHHCCCCHHCOIHRHIRCICI = 0;
        if (!this.IRRCCHIIORHCHHHOOICHIRORICIOCO.isEmpty()) {
            this.IRRCCHIIORHCHHHOOICHIRORICIOCO.clear();
        }
    }

    public int size() {
        return this.CIHOHRHICHOHHHRHHOHROIRCOCRCII + this.HIRRCRICORHHCCCCHHCOIHRHIRCICI;
    }

    public void release() {
        this.reset();
        if (this.RHIHIIRRROCHHOIHHHHOOCICHOORII != null && this.ORRROROIIIRRRHIIIOOICCOIRHOORI != null) {
            this.RHIHIIRRROCHHOIHHHHOOCICHOORII.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(2, this.ORRROROIIIRRRHIIIOOICCOIRHOORI);
            this.ORRROROIIIRRRHIIIOOICCOIRHOORI = null;
        }
    }

    public void HRRHCRCIICHCOOIRRRHIHICHCIOOHC(int n) {
        if (this.HIRRCRICORHHCCCCHHCOIHRHIRCICI >= this.ORRROROIIIRRRHIIIOOICCOIRHOORI.length) {
            this.HRROCHIROICCRHOIHOOCICCOIRROII();
        }
        this.ORRROROIIIRRRHIIIOOICCOIRHOORI[this.HIRRCRICORHHCCCCHHCOIHRHIRCICI++] = (byte)n;
    }

    public void ORIORIIHOHOCHRRIHCHCOIOIHCROIR(int n) {
        if (this.HIRRCRICORHHCCCCHHCOIHRHIRCICI + 1 < this.ORRROROIIIRRRHIIIOOICCOIRHOORI.length) {
            this.ORRROROIIIRRRHIIIOOICCOIRHOORI[this.HIRRCRICORHHCCCCHHCOIHRHIRCICI++] = (byte)(n >> 8);
            this.ORRROROIIIRRRHIIIOOICCOIRHOORI[this.HIRRCRICORHHCCCCHHCOIHRHIRCICI++] = (byte)n;
        } else {
            this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n >> 8);
            this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n);
        }
    }

    public void IOROOHROORHOOCHOHHOHRIIIHIHOCI(int n) {
        if (this.HIRRCRICORHHCCCCHHCOIHRHIRCICI + 2 < this.ORRROROIIIRRRHIIIOOICCOIRHOORI.length) {
            this.ORRROROIIIRRRHIIIOOICCOIRHOORI[this.HIRRCRICORHHCCCCHHCOIHRHIRCICI++] = (byte)(n >> 16);
            this.ORRROROIIIRRRHIIIOOICCOIRHOORI[this.HIRRCRICORHHCCCCHHCOIHRHIRCICI++] = (byte)(n >> 8);
            this.ORRROROIIIRRRHIIIOOICCOIRHOORI[this.HIRRCRICORHHCCCCHHCOIHRHIRCICI++] = (byte)n;
        } else {
            this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n >> 16);
            this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n >> 8);
            this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n);
        }
    }

    public void COCHCHRROCCIHCRICCRHRROHHOHOHO(int n) {
        if (this.HIRRCRICORHHCCCCHHCOIHRHIRCICI + 3 < this.ORRROROIIIRRRHIIIOOICCOIRHOORI.length) {
            this.ORRROROIIIRRRHIIIOOICCOIRHOORI[this.HIRRCRICORHHCCCCHHCOIHRHIRCICI++] = (byte)(n >> 24);
            this.ORRROROIIIRRRHIIIOOICCOIRHOORI[this.HIRRCRICORHHCCCCHHCOIHRHIRCICI++] = (byte)(n >> 16);
            this.ORRROROIIIRRRHIIIOOICCOIRHOORI[this.HIRRCRICORHHCCCCHHCOIHRHIRCICI++] = (byte)(n >> 8);
            this.ORRROROIIIRRRHIIIOOICCOIRHOORI[this.HIRRCRICORHHCCCCHHCOIHRHIRCICI++] = (byte)n;
        } else {
            this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n >> 24);
            this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n >> 16);
            this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n >> 8);
            this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n);
        }
    }

    public byte[] toByteArray() {
        int n = this.CIHOHRHICHOHHHRHHOHROIRCOCRCII + this.HIRRCRICORHHCCCCHHCOIHRHIRCICI;
        if (n == 0) {
            return OOIRICIHOHCHOHHCHOHRHCCOROHOOC;
        }
        byte[] byArray = new byte[n];
        int n2 = 0;
        for (byte[] byArray2 : this.IRRCCHIIORHCHHHOOICHIRORICIOCO) {
            int n3 = byArray2.length;
            System.arraycopy(byArray2, 0, byArray, n2, n3);
            n2 += n3;
        }
        System.arraycopy(this.ORRROROIIIRRRHIIIOOICCOIRHOORI, 0, byArray, n2, this.HIRRCRICORHHCCCCHHCOIHRHIRCICI);
        if ((n2 += this.HIRRCRICORHHCCCCHHCOIHRHIRCICI) != n) {
            throw new RuntimeException("Internal error: total len assumed to be " + n + ", copied " + n2 + " bytes");
        }
        if (!this.IRRCCHIIORHCHHHOOICHIRORICIOCO.isEmpty()) {
            this.reset();
        }
        return byArray;
    }

    public byte[] IRCOCOHHHHHOICRRHOHCICRCHHCOHO() {
        this.reset();
        return this.ORRROROIIIRRRHIIIOOICCOIRHOORI;
    }

    public byte[] ICCIOHIRCCHRHRHOCOROHOIIIICHOI() {
        this.HRROCHIROICCRHOIHOOCICCOIRROII();
        return this.ORRROROIIIRRRHIIIOOICCOIRHOORI;
    }

    public byte[] IHOHIRCCRCOCOICCOIIORRHIHRROOR(int n) {
        this.HIRRCRICORHHCCCCHHCOIHRHIRCICI = n;
        return this.toByteArray();
    }

    public byte[] OHIIRHHOOOHIOIOOHHHIRICCHCORRO() {
        return this.ORRROROIIIRRRHIIIOOICCOIRHOORI;
    }

    public void HROCRCIORHCOCORRHOCRHOIRIRRRCH(int n) {
        this.HIRRCRICORHHCCCCHHCOIHRHIRCICI = n;
    }

    public int OIROROCOIORCOIHOORCRRIICIHIOII() {
        return this.HIRRCRICORHHCCCCHHCOIHRHIRCICI;
    }

    @Override
    public void write(byte[] byArray) {
        this.write(byArray, 0, byArray.length);
    }

    @Override
    public void write(byte[] byArray, int n, int n2) {
        while (true) {
            int n3;
            int n4;
            if ((n4 = Math.min(n3 = this.ORRROROIIIRRRHIIIOOICCOIRHOORI.length - this.HIRRCRICORHHCCCCHHCOIHRHIRCICI, n2)) > 0) {
                System.arraycopy(byArray, n, this.ORRROROIIIRRRHIIIOOICCOIRHOORI, this.HIRRCRICORHHCCCCHHCOIHRHIRCICI, n4);
                n += n4;
                this.HIRRCRICORHHCCCCHHCOIHRHIRCICI += n4;
                n2 -= n4;
            }
            if (n2 <= 0) break;
            this.HRROCHIROICCRHOIHOOCICCOIRROII();
        }
    }

    @Override
    public void write(int n) {
        this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(n);
    }

    @Override
    public void close() {
    }

    @Override
    public void flush() {
    }

    private void HRROCHIROICCRHOIHOOCICCOIRROII() {
        int n = this.CIHOHRHICHOHHHRHHOHROIRCOCRCII + this.ORRROROIIIRRRHIIIOOICCOIRHOORI.length;
        if (n < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this.CIHOHRHICHOHHHRHHOHROIRCOCRCII = n;
        int n2 = Math.max(this.CIHOHRHICHOHHHRHHOHROIRCOCRCII >> 1, 1000);
        if (n2 > 131072) {
            n2 = 131072;
        }
        this.IRRCCHIIORHCHHHOOICHIRORICIOCO.add(this.ORRROROIIIRRRHIIIOOICCOIRHOORI);
        this.ORRROROIIIRRRHIIIOOICCOIRHOORI = new byte[n2];
        this.HIRRCRICORHHCCCCHHCOIHRHIRCICI = 0;
    }

    static {
    }
}

