/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.wrappers;

import com.moonsworth.webosr.config.ThreadConfig;
import com.moonsworth.webosr.config.UltralightConfig;
import com.moonsworth.webosr.handler.Logger;
import com.moonsworth.webosr.wrappers.WebEngine;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class WebOSR {
    public static void loadLibraries() {
        System.loadLibrary("UltralightCore");
        System.loadLibrary("WebCore");
        System.loadLibrary("Ultralight");
        System.loadLibrary("WebOSR-Binding");
    }

    public static native WebEngine createEngine(Logger var0, UltralightConfig var1, ThreadConfig var2);

    public static ByteBuffer allocateByteBuffer(int n) {
        return ByteBuffer.allocateDirect(n).order(ByteOrder.nativeOrder());
    }
}

