/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.properties.PropertyMap
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.PropertyMap;

public interface IHRRIHORRHOCOIOROOCIHROHHCOIRH {
    default public GameProfile CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(GameProfile gameProfile, PropertyMap propertyMap) {
        gameProfile.getProperties().putAll((Multimap)propertyMap);
        return gameProfile;
    }

    public static IHRRIHORRHOCOIOROOCIHROHHCOIRH ICRCHIRROOHIOIOIHOHCRRHCIICHOH() {
        return new IHRRIHORRHOCOIOROOCIHROHHCOIRH(){

            @Override
            public GameProfile CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(GameProfile gameProfile, PropertyMap propertyMap) {
                return IHRRIHORRHOCOIOROOCIHROHHCOIRH.super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(gameProfile, propertyMap);
            }
        };
    }
}

