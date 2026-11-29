/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCROIIRROOIHHCRIHOIOCRHRCHRORH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCROIIRROOIHHCRIHOIOCRHRCHRORH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements OCOCOCCRHCHOHCCHOROCHRHOIIIIRR {
    private final List<Vector3dc> CRICCCIHIRHICCCCHCOOOOCCIRHHHC = new ArrayList<Vector3dc>();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR ORRHOCCIOCCOHRHRRCRHRCROROCIOI(double d, double d2, double d3) {
        this.CRICCCIHIRHICCCCHCOOOOCCIRHHHC.add((Vector3dc)new Vector3d(d, d2, d3));
        return this;
    }

    @Override
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR COCIOCRRHIIRIROIHICIROOIIHCHIR(double d, double d2) {
        this.CRICCCIHIRHICCCCHCOOOOCCIRHHHC.add((Vector3dc)new Vector3d(d, -1.0, d2));
        return this;
    }

    @Override
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, double d, double d2, double d3) {
        if (n >= this.CRICCCIHIRHICCCCHCOOOOCCIRHHHC.size()) {
            this.CRICCCIHIRHICCCCHCOOOOCCIRHHHC.add((Vector3dc)new Vector3d(d, d2, d3));
        } else {
            this.CRICCCIHIRHICCCCHCOOOOCCIRHHHC.set(n, (Vector3dc)new Vector3d(d, d2, d3));
        }
        return this;
    }

    @Generated
    public List<Vector3dc> getPoints() {
        return this.CRICCCIHIRHICCCCHCOOOOCCIRHHHC;
    }
}

