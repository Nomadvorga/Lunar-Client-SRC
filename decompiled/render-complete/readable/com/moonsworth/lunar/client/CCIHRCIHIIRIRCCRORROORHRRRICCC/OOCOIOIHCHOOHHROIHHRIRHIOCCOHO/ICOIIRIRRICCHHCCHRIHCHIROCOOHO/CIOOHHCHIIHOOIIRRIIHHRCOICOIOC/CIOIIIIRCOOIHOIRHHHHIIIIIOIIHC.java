/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.lunarclient.websocket.cosmetic.v2.EquipCondition;
import com.lunarclient.websocket.cosmetic.v2.MovementStateCondition;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<MovementStateCondition> {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(EquipCondition equipCondition) {
        super(equipCondition);
    }

    @Override
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, MovementStateCondition movementStateCondition) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return false;
        }
        MovementStateCondition.State state = this.CICIOCIOOCROCIORCRHOHHRRIOOHHI(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        return state != MovementStateCondition.State.STATE_UNSPECIFIED && state == movementStateCondition.getState();
    }

    @Override
    public String RCORHCHCCORHIOICHIHCOOHHHOOHHH(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return null;
        }
        MovementStateCondition.State state = this.CICIOCIOOCROCIORCRHOHHRRIOOHHI(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        if (state == MovementStateCondition.State.STATE_UNSPECIFIED) {
            return null;
        }
        return state.name();
    }

    private MovementStateCondition.State CICIOCIOOCROCIORCRHOHHRRIOOHHI(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSwimming()) {
            return MovementStateCondition.State.STATE_SWIMMING;
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isElytraFlying()) {
            return MovementStateCondition.State.STATE_ELYTRA_FLYING;
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isFlying()) {
            return MovementStateCondition.State.STATE_CREATIVE_FLYING;
        }
        return MovementStateCondition.State.STATE_UNSPECIFIED;
    }

    @Override
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, Object object) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, (MovementStateCondition)object);
    }
}

