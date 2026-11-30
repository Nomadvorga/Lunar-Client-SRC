/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.ProfileLookupCallback
 *  com.mojang.authlib.yggdrasil.ProfileNotFoundException
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import com.mojang.authlib.yggdrasil.ProfileNotFoundException;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.util.UUID;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements ProfileLookupCallback {
    private GameProfile ICIHCRRCHHHCIHHHHOOCICORCRCRHH;
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HCCCOOOORIHROHRIORICHOHIOHCRCC;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public void onProfileLookupSucceeded(String string, UUID uUID) {
        this.onProfileLookupSucceeded(new GameProfile(uUID, string));
    }

    public void onProfileLookupSucceeded(GameProfile gameProfile) {
        this.ICIHCRRCHHHCIHHHHOOCICORCRCRHH = gameProfile;
    }

    public void onProfileLookupFailed(String string, Exception exception) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(exception);
    }

    public void onProfileLookupFailed(GameProfile gameProfile, Exception exception) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(exception);
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Exception exception) {
        this.HCCCOOOORIHROHRIORICHOHIOHCRCC = exception instanceof ProfileNotFoundException ? new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("No account with that username exists", exception) : new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("An unknown server error occurred", exception);
    }

    public GameProfile CCCIROHIOHHRIIRRCOCHORROHRHIRR() {
        if (this.ICIHCRRCHHHCIHHHHOOCICORCRCRHH != null) {
            return this.ICIHCRRCHHHCIHHHHOOCICORCRCRHH;
        }
        throw this.HCCCOOOORIHROHRIORICHOHIOHCRCC;
    }
}

