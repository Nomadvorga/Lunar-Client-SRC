/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import java.util.UUID;
import lombok.Generated;

public enum HRIIORRRCCIIHRRIOHOHHIHROCIOHI implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    NETWORK("levelHeadSourceNetwork", "NETWORK", 25, 50),
    BEDWARS("levelHeadSourceBedWars", "BEDWARS", 25, 50),
    SKYWARS("levelHeadSourceSkyWars", "SKYWARS", 12, 30);

    final private String id;
    final private String queryParam;
    final private int randomLevelMin;
    final private int randomLevelMax;
    private String nametagPrefix;

    private HRIIORRRCCIIHRRIOHOHHIHROCIOHI(String string2, String string3, int n2, int n3) {
        this.id = string2;
        this.queryParam = string3;
        this.randomLevelMin = n2;
        this.randomLevelMax = n3;
        this.updateNametagPrefixLang();
    }

    public void updateNametagPrefixLang() {
        this.nametagPrefix = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("settings", this.id + "Prefix", new Object[0]);
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    public int generateRandomLevelForNicked(UUID uUID) {
        int n = this.randomLevelMax - this.randomLevelMin;
        return this.randomFromUuid(uUID, n) + this.randomLevelMin;
    }

    private int randomFromUuid(UUID uUID, int n) {
        long l = uUID.getMostSignificantBits() ^ uUID.getLeastSignificantBits();
        l = l < 0L ? -l : l;
        return (int)(l % (long)n);
    }

    @Generated
    public String getQueryParam() {
        return this.queryParam;
    }

    @Generated
    public String getNametagPrefix() {
        return this.nametagPrefix;
    }

    static {
    }
}

