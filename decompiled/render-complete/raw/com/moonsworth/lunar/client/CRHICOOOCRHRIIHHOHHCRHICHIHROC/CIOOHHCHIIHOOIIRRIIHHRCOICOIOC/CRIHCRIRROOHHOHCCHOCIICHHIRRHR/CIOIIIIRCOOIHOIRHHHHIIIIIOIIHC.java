/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends AnimationController<IAnimatable> {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(IAnimatable iAnimatable, String string, float f, final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super(iAnimatable, string, f, new AnimationController.IAnimationPredicate<IAnimatable>(){

            @Override
            public PlayState test(AnimationEvent animationEvent) {
                return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.test((OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)animationEvent);
            }
        });
    }

    public static interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        public PlayState test(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1);
    }
}

