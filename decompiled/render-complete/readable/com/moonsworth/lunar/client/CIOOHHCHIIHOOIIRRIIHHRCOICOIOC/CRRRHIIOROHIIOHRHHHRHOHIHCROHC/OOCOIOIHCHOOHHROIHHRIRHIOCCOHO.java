/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import java.util.HashMap;
import java.util.Map;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    RENDER_COSMETICS("render-cosmetics"),
    RENDER_COSMETICS_ALL("render-cosmetics:all"),
    RENDER_EMOTES("render-emotes"),
    RENDER_EMOTES_ALL("render-emotes:all"),
    RENDER_SPRAYS("render-sprays"),
    RENDER_SPRAYS_ALL("render-sprays:all");

    private final String key;
    private final static Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> SCOPES_BY_KEY;

    @Nullable
    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO get(String string) {
        return SCOPES_BY_KEY.get(string);
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2) {
        this.key = string2;
    }

    static {
        SCOPES_BY_KEY = new HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()) {
            SCOPES_BY_KEY.put(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.key, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        }
    }
}

