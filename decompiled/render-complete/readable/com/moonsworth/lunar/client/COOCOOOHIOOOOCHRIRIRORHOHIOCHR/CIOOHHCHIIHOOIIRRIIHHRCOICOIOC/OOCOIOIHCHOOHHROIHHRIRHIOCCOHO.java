/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.Optional;
import java.util.function.Predicate;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T> {
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIHRCHCCOOCOHCRIOCRHIOICRIRHII;
    @Nullable
    private T IORROCOORCRICCOHOCOOOOHHOCRCOC;
    @Nullable
    private @Nullable Predicate<@Nullable String> IIIRHHCRCHHIROCRCRHIOHCROHIIIC;
    @Nullable
    private T HHOORHHRCRCCHIHCIHIROIRIHCCCCR = null;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public Optional<T> IHOORRIHIRHRHOIOOOICHRCOIHIIRH() {
        return Optional.ofNullable(this.IORROCOORCRICCOHOCOOOOHHOCRCOC);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, T t2) {
        this.IIHRCHCCOOCOHCRIOCRHIOICRIRHII = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.IORROCOORCRICCOHOCOOOOHHOCRCOC = t2;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Predicate<@Nullable String> predicate, T t2) {
        this.IIIRHHCRCHHIROCRCRHIOHCROHIIIC = this.IIIRHHCRCHHIROCRCRHIOHCROHIIIC == null ? predicate : this.IIIRHHCRCHHIROCRCRHIOHCROHIIIC.or(predicate);
        this.HHOORHHRCRCCHIHCIHIROIRIHCCCCR = t2;
    }

    public boolean test(@Nullable String string) {
        return this.IIIRHHCRCHHIROCRCRHIOHCROHIIIC != null && this.IIIRHHCRCHHIROCRCRHIOHCROHIIIC.test(string);
    }

    public boolean RRHHRIICRHOCIRRHCCCRIHRICHOIOR() {
        this.IORROCOORCRICCOHOCOOOOHHOCRCOC = null;
        this.IIHRCHCCOOCOHCRIOCRHIOICRIRHII = null;
        return this.IIIRHHCRCHHIROCRCRHIOHCROHIIIC == null;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRHHORRHICRCCCHRCRHRCRIROIRCHH() {
        return this.IIHRCHCCOOCOHCRIOCRHIOICRIRHII;
    }

    @Nullable
    @Generated
    public T IOCRIHHICHOCRCRCCHORCICCCCHICI() {
        return this.HHOORHHRCRCCHIHCIHIROIRIHCCCCR;
    }
}

