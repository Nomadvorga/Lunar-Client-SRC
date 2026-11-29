/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    static final private Deflater deflater = new Deflater(1);
    static final private Inflater inflater = new Inflater();
    static final private byte[] IIHHHRCRCCHCRHIHOCORCOOOHIHIIC = new byte[8192];

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    /*
     * Enabled aggressive exception aggregation
     */
    public static synchronized byte[] OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byte[] byArray) {
        deflater.reset();
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();){
            byte[] byArray2;
            try (DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream((OutputStream)byteArrayOutputStream, deflater);){
                deflaterOutputStream.write(byArray);
                deflaterOutputStream.finish();
                byArray2 = byteArrayOutputStream.toByteArray();
            }
            return byArray2;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return byArray;
        }
    }

    /*
     * Enabled aggressive exception aggregation
     */
    public static synchronized byte[] CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byte[] byArray) {
        inflater.reset();
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();){
            byte[] byArray2;
            try (InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(byArray), inflater);){
                int n;
                while ((n = inflaterInputStream.read(IIHHHRCRCCHCRHIHOCORCOOOHIHIIC)) > 0) {
                    byteArrayOutputStream.write(IIHHHRCRCCHCRHIHOCORCOOOHIHIIC, 0, n);
                }
                byArray2 = byteArrayOutputStream.toByteArray();
            }
            return byArray2;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return byArray;
        }
    }

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            deflater.end();
            inflater.end();
        }));
    }
}

