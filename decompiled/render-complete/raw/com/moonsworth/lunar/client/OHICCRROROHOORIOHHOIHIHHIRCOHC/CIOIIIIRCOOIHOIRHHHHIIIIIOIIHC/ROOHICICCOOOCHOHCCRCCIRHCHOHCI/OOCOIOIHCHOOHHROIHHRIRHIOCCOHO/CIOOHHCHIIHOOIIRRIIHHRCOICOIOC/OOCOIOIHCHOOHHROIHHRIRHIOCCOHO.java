/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.lz4.LZ4
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.nio.ByteBuffer;
import org.lwjgl.actually3.BufferUtils;
import org.lwjgl.util.lz4.LZ4;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private static ByteBuffer CRRRHRHHORRRCRRIHCIOIRROIOOHHR = BufferUtils.createByteBuffer(0);
    private static ByteBuffer OCCIHOHHOHIHCOCRHCHHOOCICCOOCO = BufferUtils.createByteBuffer(0);

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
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
        long l = LZ4.LZ4_compressBound((int)byArray.length);
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHRHHORRRCRRIHCIOIRROIOOHHR, byArray.length);
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR.put(byArray);
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR.flip();
        OCCIHOHHOHIHCOCRHCHHOOCICCOOCO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCCIHOHHOHIHCOCRHCHHOOCICCOOCO, (int)l);
        long l2 = LZ4.LZ4_compress_fast((ByteBuffer)CRRRHRHHORRRCRRIHCIOIRROIOOHHR, (ByteBuffer)OCCIHOHHOHIHCOCRHCHHOOCICCOOCO, (int)10);
        byte[] byArray2 = new byte[(int)l2];
        OCCIHOHHOHIHCOCRHCHHOOCICCOOCO.get(byArray2);
        return byArray2;
    }

    public static synchronized byte[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byte[] byArray, int n) {
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHRHHORRRCRRIHCIOIRROIOOHHR, byArray.length);
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR.put(byArray);
        CRRRHRHHORRRCRRIHCIOIRROIOOHHR.flip();
        OCCIHOHHOHIHCOCRHCHHOOCICCOOCO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCCIHOHHOHIHCOCRHCHHOOCICCOOCO, n);
        LZ4.LZ4_decompress_safe((ByteBuffer)CRRRHRHHORRRCRRIHCIOIRROIOOHHR, (ByteBuffer)OCCIHOHHOHIHCOCRHCHHOOCICCOOCO);
        byte[] byArray2 = new byte[n];
        OCCIHOHHOHIHCOCRHCHHOOCICCOOCO.get(byArray2);
        return byArray2;
    }

    static {
    }
}

