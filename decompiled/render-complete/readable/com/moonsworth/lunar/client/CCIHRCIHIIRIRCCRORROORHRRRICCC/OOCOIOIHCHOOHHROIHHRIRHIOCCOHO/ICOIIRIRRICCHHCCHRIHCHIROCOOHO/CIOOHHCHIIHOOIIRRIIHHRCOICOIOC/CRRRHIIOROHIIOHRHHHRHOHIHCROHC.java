/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.lunarclient.websocket.cosmetic.v2.EquipCondition;
import com.lunarclient.websocket.cosmetic.v2.InLiquidCondition;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<InLiquidCondition> {
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(EquipCondition equipCondition) {
        super(equipCondition);
    }

    @Override
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, InLiquidCondition inLiquidCondition) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return false;
        }
        return switch (this.ORROHCOIIRHIHRRRICICIHOOCIOIRO(cRRRHIIOROHIIOHRHHHRHOHIHCROHC)) {
            case InLiquidCondition.Liquid.LIQUID_WATER -> {
                if (inLiquidCondition.getLiquid() == InLiquidCondition.Liquid.LIQUID_WATER) {
                    yield true;
                }
                yield false;
            }
            case InLiquidCondition.Liquid.LIQUID_LAVA -> {
                if (inLiquidCondition.getLiquid() == InLiquidCondition.Liquid.LIQUID_LAVA) {
                    yield true;
                }
                yield false;
            }
            default -> false;
        };
    }

    @Override
    public String RCORHCHCCORHIOICHIHCOOHHHOOHHH(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return null;
        }
        InLiquidCondition.Liquid liquid = this.ORROHCOIIRHIHRRRICICIHOOCIOIRO(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        if (liquid == InLiquidCondition.Liquid.LIQUID_UNSPECIFIED) {
            return null;
        }
        return liquid.name();
    }

    private InLiquidCondition.Liquid ORROHCOIIRHIHRRRICICIHOOCIOIRO(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isInWater()) {
            return InLiquidCondition.Liquid.LIQUID_WATER;
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isInLava()) {
            return InLiquidCondition.Liquid.LIQUID_LAVA;
        }
        return InLiquidCondition.Liquid.LIQUID_UNSPECIFIED;
    }

    @Override
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, Object object) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, (InLiquidCondition)object);
    }
}

