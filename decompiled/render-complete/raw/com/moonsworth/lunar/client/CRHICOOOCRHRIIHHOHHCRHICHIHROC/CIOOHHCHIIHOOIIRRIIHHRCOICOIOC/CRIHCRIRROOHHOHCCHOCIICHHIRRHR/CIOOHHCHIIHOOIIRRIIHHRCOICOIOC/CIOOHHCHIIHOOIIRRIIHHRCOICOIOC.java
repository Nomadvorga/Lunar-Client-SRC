/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.jspecify.annotations.Nullable
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.eliotlash.molang.ast.Evaluatable;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import lombok.Generated;
import org.jspecify.annotations.Nullable;
import software.bernie.geckolib3.core.builder.AnimationBuilder;
import software.bernie.geckolib3.core.easing.EasingType;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="anim")
    private AnimationBuilder RHIIHRCRCOIOROOIHHROHOORHIOOIH;
    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="transition_ticks")
    private @Nullable Evaluatable RCHHCIHHOROIOOHICOCCHCOROCRIOC = null;
    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="transition_args")
    private Double @Nullable [] HRORRRHHCRIIOICRHCORHROIOORRIR = null;
    @HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(value="transition_easing")
    private EasingType OIROCCHHHOCOICHRHICOOCCIIHCCCR = EasingType.NONE;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(AnimationBuilder animationBuilder) {
        super();
        this.RHIIHRCRCOIOROOIHHROHOORHIOOIH = animationBuilder;
    }

    @Override
    public @Nullable CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        return this;
    }

    @Generated
    public AnimationBuilder IOCOHCOHHRRCIHIIHCHOOOHHRCICCR() {
        return this.RHIIHRCRCOIOROOIHHROHOORHIOOIH;
    }

    @Generated
    public @Nullable Evaluatable CICIHRRRIRRRIIORRHROCRRHOHHRHH() {
        return this.RCHHCIHHOROIOOHICOCCHCOROCRIOC;
    }

    @Generated
    public Double @Nullable [] COOHHCRCIORHCCRRHIHCHCCHRIOCRI() {
        return this.HRORRRHHCRIIOICRHCORHROIOORRIR;
    }

    @Generated
    public EasingType CIOHRORORIROROICCCRRRCRCHRCRRC() {
        return this.OIROCCHHHOCOICHRHICOOCCIIHCCCR;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(AnimationBuilder animationBuilder, @Nullable Evaluatable evaluatable, Double @Nullable [] doubleArray, EasingType easingType) {
        super();
        this.RHIIHRCRCOIOROOIHHROHOORHIOOIH = animationBuilder;
        this.RCHHCIHHOROIOOHICOCCHCOROCRIOC = evaluatable;
        this.HRORRRHHCRIIOICRHCORHROIOORRIR = doubleArray;
        this.OIROCCHHHOCOICHRHICOOCCIIHCCCR = easingType;
    }
}

