/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package com.moonsworth.lunar.client.util;

import com.mojang.authlib.GameProfile;

public interface HHIICHROIRHHCIRCIIOCOOHICCRIOC {
    public void incrementTicksExisted();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getDummyPlayerType();

    public void setDummyPlayerType(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public void setRenderNametag(boolean var1);

    public boolean shouldRenderNametag();

    public void setGameProfile(GameProfile var1);

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        SELF,
        MANNEQUIN;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

