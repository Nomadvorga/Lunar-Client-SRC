/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return true;
    }

    @Override
    public JsonPrimitive CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, JsonPrimitive jsonPrimitive) {
        if (string.equals("fov")) {
            double d = jsonPrimitive.getAsDouble();
            if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().HHIICHROIRHHCIRCIIOCOOHICCRIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IICRIIHRIHCHIHRIOOICCHHHRHRORO)) {
                if (d < -1.0 || d > 1.0) {
                    double d2 = (d - 70.0) / 40.0;
                    d = d2 >= -1.0 && d2 <= 1.0 ? d2 : 0.0;
                }
            } else {
                d = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHOIROOICIIRHHIHICCHOCCHIOHROO(d);
            }
            return new JsonPrimitive(d);
        }
        return jsonPrimitive;
    }

    public static double RHOIROOICIIRHHIHICCHOCCHIOHROO(double d) {
        if (d < 30.0 || d > 110.0) {
            double d2 = d * 40.0 + 70.0;
            return d2 >= 30.0 && d2 <= 110.0 ? d2 : 70.0;
        }
        return d;
    }
}

