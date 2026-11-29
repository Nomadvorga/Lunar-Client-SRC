/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.mumble;

import com.moonsworth.lunar.client.mumble.LinkData;
import lombok.Generated;

public final class MumbleLink {
    private static boolean MUMBLELINK_LOADED = false;

    static synchronized void loadNativeLibrary() {
        if (!MUMBLELINK_LOADED) {
            try {
                System.loadLibrary("MumbleLink");
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                unsatisfiedLinkError.printStackTrace();
            }
            MUMBLELINK_LOADED = true;
        }
    }

    public native int init();

    public native void update(LinkData var1);

    public boolean isLoaded() {
        return MUMBLELINK_LOADED;
    }

    @Generated
    public MumbleLink() {
        super();
    }

    static {
        MumbleLink.loadNativeLibrary();
    }
}

