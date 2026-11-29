/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.wrappers;

import com.moonsworth.webosr.NativeHandle;
import com.moonsworth.webosr.config.BrowserConfig;
import com.moonsworth.webosr.javascript.FunctionBus;
import com.moonsworth.webosr.wrappers.Browser;
import com.moonsworth.webosr.wrappers.PlatformInterface;
import com.moonsworth.webosr.wrappers.Session;
import com.moonsworth.webosr.wrappers.image.TexturedImageSource;

public final class WebEngine
extends NativeHandle {
    private final Thread owner = Thread.currentThread();

    private WebEngine(long l) {
        super(l);
    }

    public void invokeIteration() {
        if (this.owner.equals(Thread.currentThread())) {
            FunctionBus.consumeMainActorQueue();
        }
        this.invokeIteration0();
    }

    public native TexturedImageSource createImageSourceTextured(String var1);

    public native Session createSession(String var1, boolean var2);

    public native Browser createBrowser(BrowserConfig var1);

    public native PlatformInterface getPlatformInterface();

    public native void setFPS(int var1);

    @Override
    protected native void destroy();

    private native void invokeIteration0();
}

