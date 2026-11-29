/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.handler;

import java.nio.ByteBuffer;

public interface FileSystem {
    public Payload onRequest(String var1);

    public boolean doesResourceExist(String var1);

    public record Payload(ByteBuffer buffer, int length, String mimeType, int statusCode) {
    }
}

