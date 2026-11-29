/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.Cache
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;

import com.google.common.cache.Cache;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    static private File IOHHIRHRIHROIICOICHRRRIRIIRROC = null;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public static boolean CIRRCHICHIHCHRHCHORHOIHCOOIHIH() {
        return IOHHIRHRIHROIICOICHRRRIRIIRROC != null;
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR) {
        IOHHIRHRIHROIICOICHRRRIRIIRROC = new File(cOCIOCRRHIIRIROIHICIROOIIHCHIR.HOHRHHHOIHIIHHCHIIIRIROOOIHIOR(), "minimap");
        IOHHIRHRIHROIICOICHRRRIRIIRROC.mkdirs();
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n) {
        if (!OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIRRCHICHIHCHRHCHORHOIHCOOIHIH()) {
            return;
        }
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCRHRCOHHORHHROCHORCOOROHOHHR().forEach((l, longSet) -> {
            try {
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, l, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCRORHIRIIHICRIOOOCHIHIRRROHCI(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            }
            catch (IOException iOException) {
                throw new RuntimeException(iOException);
            }
        });
    }

    public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n);
        IOHHIRHRIHROIICOICHRRRIRIIRROC = null;
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, long l, Cache<Long, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> cache, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        File file = new File(IOHHIRHRIHROIICOICHRRRIRIIRROC, n + "/" + l + ".dat");
        file.getParentFile().mkdirs();
        try (RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");){
            randomAccessFile.setLength(0L);
            randomAccessFile.seek(4L);
            int n2 = 0;
            int n3 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIHRCIHIIRIRCCRORROORHRRRICCC(l);
            int n4 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIICHROIRHHCIRCIIOCOOHICCRIOC(l);
            for (int n5 = 0; n5 < 32; n5 = (int)((byte)(n5 + 1))) {
                for (int n6 = 0; n6 < 32; n6 = (int)((byte)(n6 + 1))) {
                    long l2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIICHROIRHHCIRCIIOCOOHICCRIOC(n3 * 32 + n5, n4 * 32 + n6);
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOICCCIOROHROOIORROORHICHRCCRO().remove(l2);
                    CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)cache.getIfPresent((Object)l2);
                    if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC == null) continue;
                    int[] nArray = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCHIHIHICIOHOHRRCCHOCOICIHRORO();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Deflater deflater = new Deflater();
                    try (DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream((OutputStream)byteArrayOutputStream, deflater);
                         DataOutputStream dataOutputStream = new DataOutputStream(deflaterOutputStream);){
                        for (int n7 : nArray) {
                            dataOutputStream.writeInt(n7);
                        }
                        dataOutputStream.close();
                        deflaterOutputStream.close();
                        byte[] objectArray = byteArrayOutputStream.toByteArray();
                        randomAccessFile.writeByte(n5);
                        randomAccessFile.writeByte(n6);
                        randomAccessFile.writeInt(objectArray.length);
                        randomAccessFile.write(objectArray);
                        ++n2;
                        continue;
                    }
                }
            }
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(n2);
        }
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, long l, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        int n2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCIHRCIHIIRIRCCRORROORHRRRICCC(l) * 32;
        int n3 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIICHROIRHHCIRCIIOCOOHICCRIOC(l) * 32;
        File file = new File(IOHHIRHRIHROIICOICHRRRIRIIRROC, n + "/" + l + ".dat");
        if (!file.exists()) {
            file = new File(IOHHIRHRIHROIICOICHRRRIRIIRROC, l + ".dat");
        }
        if (file.exists()) {
            try (RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");){
                if (randomAccessFile.length() == 0L) {
                    return;
                }
                randomAccessFile.seek(0L);
                int n4 = randomAccessFile.readInt();
                for (int i = 0; i < n4; ++i) {
                    byte by = randomAccessFile.readByte();
                    byte by2 = randomAccessFile.readByte();
                    int n5 = randomAccessFile.readInt();
                    byte[] byArray = new byte[n5];
                    randomAccessFile.readFully(byArray);
                    int[] nArray = new int[256];
                    Inflater inflater = new Inflater();
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
                    try (InflaterInputStream inflaterInputStream = new InflaterInputStream(byteArrayInputStream, inflater);
                         DataInputStream dataInputStream = new DataInputStream(inflaterInputStream);){
                        int n6;
                        for (n6 = 0; n6 < 256; ++n6) {
                            nArray[n6] = dataInputStream.readInt();
                        }
                        n6 = n2 + by;
                        int n7 = n3 + by2;
                        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
                        cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(nArray);
                        cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCCOICCHCIOHCHHOHOCIHOHOICIIH(true);
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCRORHIRIIHICRIOOOCHIHIRRROHCI().put((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIICHROIRHHCIRCIIOCOOHICCRIOC(n6, n7), (Object)cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
                        continue;
                    }
                }
            }
        }
    }

    static {
    }
}

