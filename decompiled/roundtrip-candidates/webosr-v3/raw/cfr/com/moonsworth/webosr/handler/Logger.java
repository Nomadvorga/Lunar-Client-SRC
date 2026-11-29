/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.handler;

import com.moonsworth.webosr.wrappers.Browser;

public interface Logger {
    public void onBrowserMessage(Browser var1, Level var2, String var3, String var4, int var5);

    public void onStandardOut(Level var1, String var2);

    public void onStandardErr(Level var1, String var2);

    public static enum Level {
        DEBUG,
        INFO,
        WARNING,
        ERROR;


        public static Level fromValue(int n) {
            return Level.values()[n];
        }

        public int getValue() {
            return this.ordinal();
        }
    }
}

