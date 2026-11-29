/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr;

import java.nio.ByteBuffer;

public interface TextureHandler {
    public int createTexture(int var1, int var2, int var3);

    public void resizeTexture(int var1, int var2, int var3, int var4);

    public void uploadTexture(int var1, ByteBuffer var2, int var3, int var4, int var5, int var6, int var7);

    public void readTexture(int var1, ByteBuffer var2, int var3, int var4, int var5);

    public void deleteTexture(int var1);
}

