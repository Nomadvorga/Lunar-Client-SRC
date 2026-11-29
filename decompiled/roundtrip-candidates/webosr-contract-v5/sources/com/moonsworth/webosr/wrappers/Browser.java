/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.wrappers;

import com.moonsworth.webosr.NativeHandle;
import com.moonsworth.webosr.handler.FunctionJS;
import com.moonsworth.webosr.input.Keyboard;
import com.moonsworth.webosr.input.Mouse;
import com.moonsworth.webosr.wrappers.NativeFuture;

public final class Browser
extends NativeHandle {
    private Browser(long l) {
        super(l);
    }

    public native void loadURL(String var1);

    public native String getURL();

    public native void next();

    public native void previous();

    public native void reload();

    public native void stopLoad();

    public native boolean hasFocus();

    public native void setFocus(boolean var1);

    public native boolean hasInputFocus();

    public native void triggerResize(int var1, int var2);

    public void triggerKeyEvent(String string, int n, String string2, int n2, Keyboard.Action action, int n3) {
        this.triggerKeyEvent(string, n, string2, n2, action.getValue(), n3);
    }

    public void triggerMouseEvent(Mouse.Button button, Mouse.Action action, int n, int n2, int n3) {
        this.triggerMouseEvent(button.getValue(), action.getValue(), n, n2, n3);
    }

    private native void triggerMouseEvent(int var1, int var2, int var3, int var4, int var5);

    private native void triggerKeyEvent(String var1, int var2, String var3, int var4, int var5, int var6);

    public native void triggerScrollEvent(int var1, int var2, int var3, int var4, int var5);

    public native int getTexture();

    public native void setDeviceScaleFactor(double var1);

    public native int getWidth();

    public native int getHeight();

    public native NativeFuture eval(String var1);

    public native void evalNoResult(String var1);

    public native void bindFunction(String var1, FunctionJS var2);

    public native void unbindFunction(String var1);

    public native void createInspector();

    @Override
    protected native void destroy();

    public static interface Listener {
        default public void onBeginLoad(Browser browser, long l, boolean bl, String string) {
        }

        default public void onFinishLoad(Browser browser, long l, boolean bl, String string) {
        }

        default public void onFailLoading(Browser browser, long l, boolean bl, String string, String string2, String string3, int n) {
        }

        default public void onWindowObjectReady(Browser browser, long l, boolean bl, String string) {
        }

        default public void onDocumentReady(Browser browser, long l, boolean bl, String string) {
        }

        default public void onUpdateHistory(Browser browser) {
        }

        default public boolean onNetworkRequest(Browser browser, String string, String string2, String string3, String string4, String string5, String string6) {
            return true;
        }

        default public String onEnforcePublicKey(Browser browser, String string, String string2, String string3, String string4, String string5, String string6) {
            return null;
        }

        default public void onChangeTitle(Browser browser, String string) {
        }

        default public void onChangeURL(Browser browser, String string) {
        }

        default public void onChangeTooltip(Browser browser, String string) {
        }

        default public void onRequestClose(Browser browser) {
        }

        default public void onCursorChange(Browser browser, Mouse.Cursor cursor) {
        }

        default public void onCursorChange(Browser browser, int n) {
            this.onCursorChange(browser, Mouse.Cursor.fromValue(n));
        }

        default public Browser onCreateChild(Browser browser, String string, String string2, boolean bl, int n, int n2, int n3, int n4) {
            return browser;
        }
    }
}

