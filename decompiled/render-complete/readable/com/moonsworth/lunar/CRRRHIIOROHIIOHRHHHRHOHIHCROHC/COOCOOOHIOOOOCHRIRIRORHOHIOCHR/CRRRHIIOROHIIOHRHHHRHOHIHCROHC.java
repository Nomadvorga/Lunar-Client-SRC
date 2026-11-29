/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import lombok.Generated;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    public int bridge$getArmorIndex();

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR bridge$getSlot();

    public boolean bridge$hasColor(RHRIIIOICIOOICOHOIHHIIRORHORIR var1);

    public int bridge$getColor(RHRIIIOICIOOICOHOIHHIIRORHORIR var1);

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getArmorMaterial();

    public String bridge$getResourcePath();

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    public float bridge$getArmorToughness(RHRIIIOICIOOICOHOIHHIIRORHORIR var1);

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        LEATHER("leather"),
        CHAIN("chainmail"),
        IRON("iron"),
        GOLD("gold"),
        DIAMOND("diamond"),
        TURTLE("turtle"),
        NETHERITE("netherite"),
        ARMADILLO("armadillo"),
        TURTLE_SCUTE("turtle_scute"),
        COPPER("copper"),
        UNKNOWN("unknown");

        final private String material;

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC fromMaterial(String string) {
            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
                if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getMaterial().equals(string)) continue;
                return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            }
            return UNKNOWN;
        }

        @Generated
        public String getMaterial() {
            return this.material;
        }

        @Generated
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2) {
            this.material = string2;
        }

        static {
        }
    }
}

