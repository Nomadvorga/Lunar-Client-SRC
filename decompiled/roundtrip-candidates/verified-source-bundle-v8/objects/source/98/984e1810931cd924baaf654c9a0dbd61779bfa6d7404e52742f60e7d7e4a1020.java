/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private static final int HHRICHIHHRRHHOIHCIORIHIROIHIHR = 101010256;
    private static final int IROCHRHCROCCRRIIIHIIRHRIHHCOIR = 117853008;
    private static final int OHIIRCOHIHRHIOHICOICOCHCCHCROH = 101075792;
    private static final int HCCIHIRIOOCOCIOHHRHOHOOOIIRIHI = 33639248;
    private static final int RHHCHORCRIIHCIRRORRCOCCOOIIOIO = 67324752;
    private static final long CCOOICHHOCIICIRRHHIIIIRCOROHII = 0xFFFFFFFFL;
    private static final int OHHRCIOCIOIIOCRRRRCHOOCRHCHORC = 65535;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FileChannel fileChannel, String string) {
        int n;
        int n2;
        int n3;
        long l = fileChannel.size();
        long l2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(fileChannel, l);
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(fileChannel, l2);
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IRRCCICOOIOOHRROIRROCHICRCCCCO() ? OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(fileChannel, l2) : new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOCRRIIOROOIRRIRRRRHCICCRROHHI(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCIRIORRCORIHHIHRCRIHCIROIIHH(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHCIOIIIHIRORRCRHORCIHHOHROCHR());
        long l3 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOIOIHRRHIOCORCHOOCOCOHRORORIC();
        long l4 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOIOIHRRHIOCORCHOOCOCOHRORORIC() + cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.size();
        for (long i = 0L; i < cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHOCOICOOOIHHRHORCORIOOIHOHRCH() && l3 < l4; l3 += 46L + (long)n3 + (long)n2 + (long)n, ++i) {
            ByteBuffer byteBuffer = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(fileChannel, l3, 46);
            if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteBuffer, 0) != 33639248L) {
                throw new IOException("Invalid central directory header at " + l3);
            }
            int n4 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byteBuffer, 10);
            long l5 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteBuffer, 20);
            long l6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteBuffer, 24);
            n3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byteBuffer, 28);
            n2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byteBuffer, 30);
            n = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byteBuffer, 32);
            long l7 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteBuffer, 42);
            ByteBuffer byteBuffer2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(fileChannel, l3 + 46L, n3);
            String string2 = StandardCharsets.UTF_8.decode(byteBuffer2).toString();
            ByteBuffer byteBuffer3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(fileChannel, l3 + 46L + (long)n3, n2);
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byteBuffer3, l6, l5, l7);
            l6 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.HRRCRHHHOOCHHOHHCHCROCHOROCIIO();
            l7 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.RIRIOICHORRRIHORCRIIOIOCHCHROC();
            if (!string2.equals(string)) continue;
            if (n4 != 0) {
                throw new IOException(string + " is not STORED");
            }
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(fileChannel, l7);
            long l8 = l7 + 30L + (long)cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORICCIIOROOHICICICRRHCOHHOCRRC + (long)cRRRHIIOROHIIOHRHHHRHOHIHCROHC.extraLength;
            return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(l8, l6);
        }
        throw new FileNotFoundException(string);
    }

    private static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FileChannel fileChannel, long l) {
        ByteBuffer byteBuffer = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(fileChannel, l, 22);
        if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteBuffer, 0) != 101010256L) {
            throw new IOException("Invalid EOCD at " + l);
        }
        int n = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byteBuffer, 10);
        long l2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteBuffer, 12);
        long l3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteBuffer, 16);
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(n, l2, l3);
    }

    private static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(FileChannel fileChannel, long l) {
        long l2 = l - 20L;
        if (l2 < 0L) {
            throw new IOException("ZIP64 EOCD locator not found");
        }
        ByteBuffer byteBuffer = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(fileChannel, l2, 20);
        if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteBuffer, 0) != 117853008L) {
            throw new IOException("ZIP64 EOCD locator not found at " + l2);
        }
        long l3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(byteBuffer, 8);
        ByteBuffer byteBuffer2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(fileChannel, l3, 56);
        if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteBuffer2, 0) != 101075792L) {
            throw new IOException("Invalid ZIP64 EOCD at " + l3);
        }
        long l4 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(byteBuffer2, 32);
        long l5 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(byteBuffer2, 40);
        long l6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(byteBuffer2, 48);
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(l4, l5, l6);
    }

    private static ICOIIRIRRICCHHCCHRIHCHIROCOOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ByteBuffer byteBuffer, long l, long l2, long l3) {
        boolean bl;
        boolean bl2 = l == 0xFFFFFFFFL;
        boolean bl3 = l2 == 0xFFFFFFFFL;
        boolean bl4 = bl = l3 == 0xFFFFFFFFL;
        if (!(bl2 || bl3 || bl)) {
            return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(l, l3);
        }
        int n = 0;
        while (n + 4 <= byteBuffer.limit()) {
            int n2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byteBuffer, n);
            int n3 = n + 4;
            int n4 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byteBuffer, n + 2);
            int n5 = n3 + n4;
            if (n5 > byteBuffer.limit()) {
                throw new IOException("Invalid ZIP extra field");
            }
            if (n2 == 1) {
                int n6 = n3;
                if (bl2) {
                    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byteBuffer, n6, n5);
                    l = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(byteBuffer, n6);
                    n6 += 8;
                }
                if (bl3) {
                    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byteBuffer, n6, n5);
                    n6 += 8;
                }
                if (bl) {
                    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byteBuffer, n6, n5);
                    l3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(byteBuffer, n6);
                }
                return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(l, l3);
            }
            n = n5;
        }
        throw new IOException("Required ZIP64 extra field missing");
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ByteBuffer byteBuffer, int n, int n2) {
        if (n + 8 > n2) {
            throw new IOException("Truncated ZIP64 extra field");
        }
    }

    private static CRRRHIIOROHIIOHRHHHRHOHIHCROHC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(FileChannel fileChannel, long l) {
        ByteBuffer byteBuffer = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(fileChannel, l, 30);
        if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteBuffer, 0) != 67324752L) {
            throw new IOException("Invalid local file header at " + l);
        }
        int n = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byteBuffer, 26);
        int n2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byteBuffer, 28);
        return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(n, n2);
    }

    private static long CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(FileChannel fileChannel, long l) {
        int n = 65535;
        int n2 = 22;
        int n3 = (int)Math.min(l, (long)(n2 + n));
        long l2 = l - (long)n3;
        ByteBuffer byteBuffer = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(fileChannel, l2, n3);
        for (int i = n3 - n2; i >= 0; --i) {
            if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteBuffer, i) != 101010256L) continue;
            return l2 + (long)i;
        }
        throw new IOException("Could not find ZIP end of central directory");
    }

    private static ByteBuffer CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FileChannel fileChannel, long l, int n) {
        ByteBuffer byteBuffer = ByteBuffer.allocate(n);
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        while (byteBuffer.hasRemaining()) {
            int n2 = fileChannel.read(byteBuffer, l + (long)byteBuffer.position());
            if (n2 >= 0) continue;
            throw new EOFException();
        }
        byteBuffer.flip();
        return byteBuffer;
    }

    private static int OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ByteBuffer byteBuffer, int n) {
        return Short.toUnsignedInt(byteBuffer.getShort(n));
    }

    private static long CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ByteBuffer byteBuffer, int n) {
        return Integer.toUnsignedLong(byteBuffer.getInt(n));
    }

    private static long CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(ByteBuffer byteBuffer, int n) {
        return byteBuffer.getLong(n);
    }

    private static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        private final int CCIICIHCRHRICOHCHCROOORHRORCHI;
        private final long HCCHIIOHOHHCRIIICRIRRHHHICOCHH;
        private final long IHRRIICIHRRHRHIOOROORIIRCOOIIO;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, long l, long l2) {
            super();
            this.CCIICIHCRHRICOHCHCROOORHRORCHI = n;
            this.HCCHIIOHOHHCRIIICRIRRHHHICOCHH = l;
            this.IHRRIICIHRRHRHIOOROORIIRCOOIIO = l2;
        }

        boolean IRRCCICOOIOOHRROIRROCHICRCCCCO() {
            return this.CCIICIHCRHRICOHCHCROOORHRORCHI == 65535 || this.HCCHIIOHOHHCRIIICRIRRHHHICOCHH == 0xFFFFFFFFL || this.IHRRIICIHRRHRHIOOROORIIRCOOIIO == 0xFFFFFFFFL;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "totalEntries;centralDirectorySize;centralDirectoryOffset", "CCIICIHCRHRICOHCHCROOORHRORCHI", "HCCHIIOHOHHCRIIICRIRRHHHICOCHH", "IHRRIICIHRRHRHIOOROORIIRCOOIIO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "totalEntries;centralDirectorySize;centralDirectoryOffset", "CCIICIHCRHRICOHCHCROOORHRORCHI", "HCCHIIOHOHHCRIIICRIRRHHHICOCHH", "IHRRIICIHRRHRHIOOROORIIRCOOIIO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "totalEntries;centralDirectorySize;centralDirectoryOffset", "CCIICIHCRHRICOHCHCROOORHRORCHI", "HCCHIIOHOHHCRIIICRIRRHHHICOCHH", "IHRRIICIHRRHRHIOOROORIIRCOOIIO"}, this, object);
        }

        public int IOCRRIIOROOIRRIRRRRHCICCRROHHI() {
            return this.CCIICIHCRHRICOHCHCROOORHRORCHI;
        }

        public long COCIRIORRCORIHHIHRCRIHCIROIIHH() {
            return this.HCCHIIOHOHHCRIIICRIRRHHHICOCHH;
        }

        public long RHCIOIIIHIRORRCRHORCIHHOHROCHR() {
            return this.IHRRIICIHRRHRHIOOROORIIRCOOIIO;
        }
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final long CIRRRIIOIHHIOOHHRCORIICCRCHCRI;
        private final long HIRCORICIHOCIOROHHHRCOIOIOIRRH;
        private final long RCIIICCCIRCIIROCOIRIOHHIOHHOIC;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long l, long l2, long l3) {
            super();
            this.CIRRRIIOIHHIOOHHRCORIICCRCHCRI = l;
            this.HIRCORICIHOCIOROHHHRCOIOIOIRRH = l2;
            this.RCIIICCCIRCIIROCOIRIOHHIOHHOIC = l3;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "totalEntries;size;offset", "CIRRRIIOIHHIOOHHRCORIICCRCHCRI", "HIRCORICIHOCIOROHHHRCOIOIOIRRH", "RCIIICCCIRCIIROCOIRIOHHIOHHOIC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "totalEntries;size;offset", "CIRRRIIOIHHIOOHHRCORIICCRCHCRI", "HIRCORICIHOCIOROHHHRCOIOIOIRRH", "RCIIICCCIRCIIROCOIRIOHHIOHHOIC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "totalEntries;size;offset", "CIRRRIIOIHHIOOHHRCORIICCRCHCRI", "HIRCORICIHOCIOROHHHRCOIOIOIRRH", "RCIIICCCIRCIIROCOIRIOHHIOHHOIC"}, this, object);
        }

        public long CHOCOICOOOIHHRHORCORIOOIHOHRCH() {
            return this.CIRRRIIOIHHIOOHHRCORIICCRCHCRI;
        }

        public long size() {
            return this.HIRCORICIHOCIOROHHHRCOIOIOIRRH;
        }

        public long IOIOIHRRHIOCORCHOOCOCOHRORORIC() {
            return this.RCIIICCCIRCIIROCOIRIOHHIOHHOIC;
        }
    }

    private static final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends Record {
        private final long ICOIHIHOHHRIRHOHIHRHRCIRHCCIRH;
        private final long OHRROCORRIOOOICCOHCOOCIHIIRHRO;

        private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(long l, long l2) {
            super();
            this.ICOIHIHOHHRIRHOHIHRHRCIRHCCIRH = l;
            this.OHRROCORRIOOOICCOHCOOCIHIIRHRO = l2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "uncompressedSize;localHeaderOffset", "ICOIHIHOHHRIRHOHIHRHRCIRHCCIRH", "OHRROCORRIOOOICCOHCOOCIHIIRHRO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "uncompressedSize;localHeaderOffset", "ICOIHIHOHHRIRHOHIHRHRCIRHCCIRH", "OHRROCORRIOOOICCOHCOOCIHIIRHRO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "uncompressedSize;localHeaderOffset", "ICOIHIHOHHRIRHOHIHRHRCIRHCCIRH", "OHRROCORRIOOOICCOHCOOCIHIIRHRO"}, this, object);
        }

        public long HRRCRHHHOOCHHOHHCHCROCHOROCIIO() {
            return this.ICOIHIHOHHRIRHOHIHRHRCIRHCCIRH;
        }

        public long RIRIOICHORRRIHORCRIIOIOCHCHROC() {
            return this.OHRROCORRIOOOICCOHCOOCIHIIRHRO;
        }
    }

    private static final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends Record {
        private final int ORICCIIOROOHICICICRRHCOHHOCRRC;
        private final int extraLength;

        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, int n2) {
            super();
            this.ORICCIIOROOHICICICRRHCOHHOCRRC = n;
            this.extraLength = n2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "nameLength;extraLength", "ORICCIIOROOHICICICRRHCOHHOCRRC", "extraLength"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "nameLength;extraLength", "ORICCIIOROOHICICICRRHCOHHOCRRC", "extraLength"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class, "nameLength;extraLength", "ORICCIIOROOHICICICRRHCOHHOCRRC", "extraLength"}, this, object);
        }

        public int CRIIRORIHCOOHHHCRCCCOOORRCHORR() {
            return this.ORICCIIOROOHICICICRRHCOHHOCRRC;
        }

        public int CRROHOICOIRCORCRRROOICOIHRCIOC() {
            return this.extraLength;
        }
    }

    public static final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends Record {
        private final long dataOffset;
        private final long ROORIOOHOICIHRCCCCCOCOIIRHHOOI;

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(long l, long l2) {
            super();
            this.dataOffset = l;
            this.ROORIOOHOICIHRCCCCCOCOIIRHHOOI = l2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "dataOffset;uncompressedSize", "dataOffset", "ROORIOOHOICIHRCCCCCOCOIIRHHOOI"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "dataOffset;uncompressedSize", "dataOffset", "ROORIOOHOICIHRCCCCCOCOIIRHHOOI"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, "dataOffset;uncompressedSize", "dataOffset", "ROORIOOHOICIHRCCCCCOCOIIRHHOOI"}, this, object);
        }

        public long ICOOHHHCOCRICIRHHHOROHICHRCCHC() {
            return this.dataOffset;
        }

        public long HRRCRHHHOOCHHOHHCHCROCHOROCIIO() {
            return this.ROORIOOHOICIHRCCCCCOCOIIRHHOOI;
        }
    }
}

