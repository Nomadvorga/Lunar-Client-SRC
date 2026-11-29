/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.Range
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.lunarclient.websocket.cosmetic.v2.BiomeTemperatureCondition;
import com.lunarclient.websocket.cosmetic.v2.EquipCondition;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import org.apache.commons.lang3.Range;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<BiomeTemperatureCondition> {
    static final public float RRRRIHCCHOCOIHHCICIIHIIHROOCRI = 0.2f;
    static final private Range<Float> OROOHHHCRHCOHIOICHIIOCIIHOCIRH = Range.between((Comparable)Float.valueOf(-1.0f), (Comparable)Float.valueOf(0.0f));
    static final private Range<Float> ROCOHHCICRHHOHCIICHIHCCOOHRRIR = Range.between((Comparable)Float.valueOf(1.0f), (Comparable)Float.valueOf(2.0f));

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(EquipCondition equipCondition) {
        super(equipCondition);
    }

    @Override
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, BiomeTemperatureCondition biomeTemperatureCondition) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return false;
        }
        float f = this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        return switch (this.OROIHHRCRICIRHHHCOIHRRCIICIHOO(f)) {
            case BiomeTemperatureCondition.Temperature.TEMPERATURE_COLD -> {
                if (biomeTemperatureCondition.getTemperature() == BiomeTemperatureCondition.Temperature.TEMPERATURE_COLD) {
                    yield true;
                }
                yield false;
            }
            case BiomeTemperatureCondition.Temperature.TEMPERATURE_HOT -> {
                if (biomeTemperatureCondition.getTemperature() == BiomeTemperatureCondition.Temperature.TEMPERATURE_HOT) {
                    yield true;
                }
                yield false;
            }
            default -> false;
        };
    }

    @Override
    public String RCORHCHCCORHIOICHIHCOOHHHOOHHH(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return null;
        }
        float f = this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        BiomeTemperatureCondition.Temperature temperature = this.OROIHHRCRICIRHHHCOIHRRCIICIHOO(f);
        if (temperature == BiomeTemperatureCondition.Temperature.TEMPERATURE_UNSPECIFIED) {
            return null;
        }
        return temperature.name();
    }

    private BiomeTemperatureCondition.Temperature OROIHHRCRICIRHHHCOIHRRCIICIHOO(float f) {
        if (OROOHHHCRHCOHIOICHIIOCIIHOCIRH.contains((Object)Float.valueOf(f))) {
            return BiomeTemperatureCondition.Temperature.TEMPERATURE_COLD;
        }
        if (ROCOHHCICRHHOHCIICHIHCCOOHRRIR.contains((Object)Float.valueOf(f))) {
            return BiomeTemperatureCondition.Temperature.TEMPERATURE_HOT;
        }
        return BiomeTemperatureCondition.Temperature.TEMPERATURE_UNSPECIFIED;
    }

    private float ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        int n;
        int n2;
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getWorld();
        if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI == null) {
            return 0.2f;
        }
        int n3 = (int)Math.floor(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosX());
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.bridge$getBiome(n3, n2 = (int)Math.floor(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosY()), n = (int)Math.floor(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPosZ()));
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            return 0.2f;
        }
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getTemperature(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n3, n2, n));
    }

    @Override
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, Object object) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, (BiomeTemperatureCondition)object);
    }

    static {
    }
}

