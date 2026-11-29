/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.joml.Vector3d
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.Generated;
import org.joml.Vector3d;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    SPAWN("Spawn", "hub", true, new Vector3d(0.5, 77.0, -0.5)),
    MUSEUM("Museum", "museum", false, new Vector3d(29.5, 72.0, 1.5)),
    DARK_AUCTION("Dark Auction", "da", false, new Vector3d(91.5, 75.0, 173.5)),
    CASTLE("Castle", "castle", true, new Vector3d(-250.0, 130.0, 45.0)),
    CRYPTS("Crypts", "crypt", false, new Vector3d(-160.5, 62.0, -106.5)),
    STONKS("Stonk Auction", "stonks", true, new Vector3d(-36.5, 70.0, -81.5)),
    WIZARD("Wizard Tower", "wizard", false, new Vector3d(44.5, 119.0, 93.5));

    final private String name;
    final private String warp;
    final private boolean enabledByDefault;
    final private Vector3d position;

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC fromName(String string) {
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
            if (!string.equals(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getName())) continue;
            return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }
        return null;
    }

    public static List<String> names() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
            arrayList.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getName());
        }
        return arrayList;
    }

    public static Set<String> getEnabledByDefault() {
        HashSet<String> hashSet = new HashSet<String>();
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
            if (!cRRRHIIOROHIIOHRHHHRHOHIHCROHC.enabledByDefault) continue;
            hashSet.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getName());
        }
        return hashSet;
    }

    public double getDistanceSq(double d, double d2, double d3) {
        return this.getPosition().distanceSquared(d, d2, d3);
    }

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2, String string3, boolean bl, Vector3d vector3d) {
        this.name = string2;
        this.warp = string3;
        this.enabledByDefault = bl;
        this.position = vector3d;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getWarp() {
        return this.warp;
    }

    @Generated
    public Vector3d getPosition() {
        return this.position;
    }

    static {
    }
}

