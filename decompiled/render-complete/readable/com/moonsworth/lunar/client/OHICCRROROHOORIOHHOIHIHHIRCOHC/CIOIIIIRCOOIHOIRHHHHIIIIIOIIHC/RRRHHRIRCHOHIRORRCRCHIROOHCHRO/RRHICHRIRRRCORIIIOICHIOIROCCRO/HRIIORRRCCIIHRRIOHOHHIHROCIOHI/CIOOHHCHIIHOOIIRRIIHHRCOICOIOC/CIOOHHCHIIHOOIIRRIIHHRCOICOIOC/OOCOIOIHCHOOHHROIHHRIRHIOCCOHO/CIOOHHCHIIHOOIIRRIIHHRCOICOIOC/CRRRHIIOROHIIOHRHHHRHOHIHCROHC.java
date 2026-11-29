/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.util.Locale;
import lombok.Generated;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    FANCY_GREEN(16, 16),
    FANCY_WHITE(16, 16),
    FANCY_CROSS(16, 16),
    FANCY_UNKNOWN(16, 16),
    HIGHRES_GREEN(21, 22),
    HIGHRES_WHITE(21, 22),
    HIGHRES_CROSS(21, 22),
    HIGHRES_UNKNOWN(21, 22),
    HYPIXEL_OLD_GREEN(7, 7),
    HYPIXEL_OLD_WHITE(8, 8),
    HYPIXEL_OLD_CROSS(8, 8),
    HYPIXEL_OLD_UNKNOWN(7, 7),
    HYPIXEL_NEW_GREEN(18, 18),
    HYPIXEL_NEW_WHITE(18, 18),
    HYPIXEL_NEW_CROSS(8, 8),
    HYPIXEL_NEW_UNKNOWN(10, 18),
    VANILLA_MAP_PLAYER(5, 7);

    final private int textureWidth;
    final private int textureHeight;
    final private HHHIHHHCCHIORIOORIHOICHOORCOOR image;

    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n2, int n3) {
        this.textureWidth = n2;
        this.textureHeight = n3;
        this.image = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "skyblock/dungeon/map_icon/" + this.name().toLowerCase(Locale.ROOT) + ".png");
    }

    @Generated
    public int getTextureWidth() {
        return this.textureWidth;
    }

    @Generated
    public int getTextureHeight() {
        return this.textureHeight;
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR getImage() {
        return this.image;
    }

    static {
    }
}

