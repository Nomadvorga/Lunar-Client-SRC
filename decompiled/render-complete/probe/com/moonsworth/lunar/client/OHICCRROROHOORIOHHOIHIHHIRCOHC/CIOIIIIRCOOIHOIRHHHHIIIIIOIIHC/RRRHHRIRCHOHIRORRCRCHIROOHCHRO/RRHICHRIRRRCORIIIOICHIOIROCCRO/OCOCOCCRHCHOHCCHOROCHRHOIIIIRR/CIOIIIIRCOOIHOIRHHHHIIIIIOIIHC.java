/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import com.moonsworth.lunar.client.util.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @Nullable
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set<Vector3d> set, int n) {
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(set, 100, 0.1, n);
    }

    @Nullable
    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set<Vector3d> set, int n, double d, int n2) {
        if (set.size() < n2) {
            return null;
        }
        ArrayList<Vector3d> arrayList = new ArrayList<Vector3d>(set);
        Random random = new Random();
        List<Vector3d> list = Collections.emptyList();
        for (int i = 0; i < n; ++i) {
            Vector3d vector3d;
            Vector3d vector3d2;
            Vector3d vector3d3 = (Vector3d)arrayList.get(random.nextInt(arrayList.size()));
            if (vector3d3.equals((Object)(vector3d2 = (Vector3d)arrayList.get(random.nextInt(arrayList.size())))) || (vector3d = new Vector3d((Vector3dc)vector3d2).sub((Vector3dc)vector3d3).normalize()).lengthSquared() == 0.0) continue;
            ArrayList<Vector3d> arrayList2 = new ArrayList<Vector3d>();
            for (Vector3d vector3d4 : arrayList) {
                double d2 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(vector3d4, vector3d3, vector3d);
                if (!(d2 < d)) continue;
                arrayList2.add(vector3d4);
            }
            if (arrayList2.size() >= n2 && arrayList2.size() > list.size() && (double)(list = arrayList2).size() > 0.9 * (double)arrayList.size()) break;
        }
        if (list.size() < n2) {
            return null;
        }
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHROIIOOOOICOOOROICIRHHOOORHHR(list);
    }

    private static double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector3d vector3d, Vector3d vector3d2, Vector3d vector3d3) {
        Vector3d vector3d4 = new Vector3d((Vector3dc)vector3d).sub((Vector3dc)vector3d2);
        Vector3d vector3d5 = vector3d4.cross((Vector3dc)vector3d3, new Vector3d());
        return vector3d5.length();
    }

    private static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CHROIIOOOOICOOOROICIRHHOOORHHR(List<Vector3d> list) {
        Vector3d vector3d5;
        Vector3d vector3d2 = new Vector3d();
        for (Vector3d vector3d3 : list) {
            vector3d2.add((Vector3dc)vector3d3);
        }
        vector3d2.div((double)list.size());
        Vector3d vector3d4 = new Vector3d((Vector3dc)list.get(0)).sub((Vector3dc)vector3d2).normalize();
        double d = Double.POSITIVE_INFINITY;
        double d2 = Double.NEGATIVE_INFINITY;
        for (Vector3d vector3d5 : list) {
            double d3 = new Vector3d((Vector3dc)vector3d5).sub((Vector3dc)vector3d2).dot((Vector3dc)vector3d4);
            d = Math.min(d, d3);
            d2 = Math.max(d2, d3);
        }
        Vector3d vector3d6 = new Vector3d((Vector3dc)vector3d4).mul(d).add((Vector3dc)vector3d2);
        vector3d5 = new Vector3d((Vector3dc)vector3d4).mul(d2).add((Vector3dc)vector3d2);
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Vector3dc)vector3d6, (Vector3dc)vector3d5);
    }
}

