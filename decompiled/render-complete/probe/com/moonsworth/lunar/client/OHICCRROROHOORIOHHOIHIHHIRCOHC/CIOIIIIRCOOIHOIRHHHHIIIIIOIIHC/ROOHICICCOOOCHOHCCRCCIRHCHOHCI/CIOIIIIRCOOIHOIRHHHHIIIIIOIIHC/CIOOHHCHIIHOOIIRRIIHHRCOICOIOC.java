/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public abstract void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO var1);

    public abstract void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(RRHICHRIRRRCORIIIOICHIOIROCCRO var1);

    public abstract void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1);

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        return null;
    }

    public String name() {
        return this.getClass().getSimpleName();
    }

    public String data() {
        return this.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(this);
    }

    protected String COCRHOOHOCCIIRORRHHCRCHOHHCHCI(Object object) {
        StringBuilder stringBuilder = new StringBuilder();
        ArrayList<Field> arrayList = new ArrayList<Field>(List.of(object.getClass().getFields()));
        for (Field field : object.getClass().getDeclaredFields()) {
            if (arrayList.contains(field)) continue;
            arrayList.add(field);
        }
        for (Field field : arrayList) {
            field.setAccessible(true);
            try {
                Object object2;
                if (field.getName().toLowerCase().contains("codec")) continue;
                if (!stringBuilder.isEmpty()) {
                    stringBuilder.append(", ");
                }
                if ((object2 = field.get(object)) != null && object2.toString().length() > 50) {
                    object2 = "LARGE_DATA";
                }
                stringBuilder.append(field.getName()).append("=").append(object2);
            }
            catch (IllegalAccessException illegalAccessException) {
                stringBuilder.append(field.getName()).append("=ERROR");
            }
        }
        return stringBuilder.toString();
    }
}

