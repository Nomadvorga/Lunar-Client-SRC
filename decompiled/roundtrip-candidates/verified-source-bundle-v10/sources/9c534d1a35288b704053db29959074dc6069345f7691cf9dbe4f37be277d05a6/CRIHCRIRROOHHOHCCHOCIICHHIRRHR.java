/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 */
package com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    private static ByteBuffer OIRICRORCORCCIRRRCOOHRCRCROIIO = null;

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR() {
        super();
    }

    public static ByteBuffer OICRICRRRORRCRIOIRCRHIRHCRHRII(int n) {
        ByteBuffer byteBuffer = OIRICRORCORCCIRRRCOOHRCRCROIIO;
        if (byteBuffer == null || byteBuffer.capacity() < n * 4) {
            OIRICRORCORCCIRRRCOOHRCRCROIIO = byteBuffer = BufferUtils.createByteBuffer((int)(n * 4));
        }
        byteBuffer.position(0);
        byteBuffer.limit(byteBuffer.capacity());
        return byteBuffer;
    }

    static {
    }
}

