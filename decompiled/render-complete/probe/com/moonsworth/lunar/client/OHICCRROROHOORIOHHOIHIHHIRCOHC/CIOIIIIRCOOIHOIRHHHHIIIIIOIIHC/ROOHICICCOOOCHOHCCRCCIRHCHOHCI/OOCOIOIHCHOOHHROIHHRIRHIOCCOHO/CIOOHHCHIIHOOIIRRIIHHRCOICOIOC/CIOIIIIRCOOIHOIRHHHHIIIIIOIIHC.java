/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.zstd.Zstd
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.nio.ByteBuffer;
import org.lwjgl.actually3.BufferUtils;
import org.lwjgl.util.zstd.Zstd;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private static ByteBuffer CRRRHRHHORRRCRRIHCIOIRROIOOHHR = BufferUtils.createByteBuffer(0);
    private static ByteBuffer OCCIHOHHOHIHCOCRHCHHOOCICCOOCO = BufferUtils.createByteBuffer(0);

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    private static ByteBuffer CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ByteBuffer byteBuffer, int n) {
        if (byteBuffer.capacity() < n) {
            return BufferUtils.createByteBuffer(n);
        }
        byteBuffer.clear();
        return byteBuffer;
    }

    public static synchronized byte[] OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byte[] byArray) {
        long l = Zstd.ZSTD_compressBound((long)byArray.length);
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHRHHORRRCRRIHCIOIRROIOOHHR, byArray.length);
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR.put(byArray);
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR.flip();
        OCCIHOHHOHIHCOCRHCHHOOCICCOOCO = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCCIHOHHOHIHCOCRHCHHOOCICCOOCO, (int)l);
        long l2 = Zstd.ZSTD_compress((ByteBuffer)OCCIHOHHOHIHCOCRHCHHOOCICCOOCO, (ByteBuffer)CRRRHRHHORRRCRRIHCIOIRROIOOHHR, (int)10);
        if (Zstd.ZSTD_isError((long)l2)) {
            throw new RuntimeException(Zstd.ZSTD_getErrorName((long)l2));
        }
        byte[] byArray2 = new byte[(int)l2];
        OCCIHOHHOHIHCOCRHCHHOOCICCOOCO.get(byArray2);
        return byArray2;
    }

    public static synchronized byte[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byte[] byArray, int n) {
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHRHHORRRCRRIHCIOIRROIOOHHR, byArray.length);
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR.put(byArray);
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR.flip();
        OCCIHOHHOHIHCOCRHCHHOOCICCOOCO = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCCIHOHHOHIHCOCRHCHHOOCICCOOCO, n);
        long l = Zstd.ZSTD_decompress((ByteBuffer)OCCIHOHHOHIHCOCRHCHHOOCICCOOCO, (ByteBuffer)CRRRHRHHORRRCRRIHCIOIRROIOOHHR);
        if (Zstd.ZSTD_isError((long)l)) {
            throw new RuntimeException(Zstd.ZSTD_getErrorName((long)l));
        }
        byte[] byArray2 = new byte[n];
        OCCIHOHHOHIHCOCRHCHHOOCICCOOCO.get(byArray2);
        return byArray2;
    }

    static {
    }
}

