/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.mojang.authlib.GameProfile;
import lombok.Generated;

public abstract class COIRICIRIIORIRCORHOHICHOHHHRHO
extends com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private final GameProfile gameProfile;

    @Generated
    public GameProfile getGameProfile() {
        return this.gameProfile;
    }

    @Generated
    protected COIRICIRIIORIRCORHOHICHOHHHRHO(GameProfile gameProfile) {
        super();
        this.gameProfile = gameProfile;
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends COIRICIRIIORIRCORHOHICHOHHHRHO {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(GameProfile gameProfile) {
            super(gameProfile);
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends COIRICIRIIORIRCORHOHICHOHHHRHO {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(GameProfile gameProfile) {
            super(gameProfile);
        }
    }
}

