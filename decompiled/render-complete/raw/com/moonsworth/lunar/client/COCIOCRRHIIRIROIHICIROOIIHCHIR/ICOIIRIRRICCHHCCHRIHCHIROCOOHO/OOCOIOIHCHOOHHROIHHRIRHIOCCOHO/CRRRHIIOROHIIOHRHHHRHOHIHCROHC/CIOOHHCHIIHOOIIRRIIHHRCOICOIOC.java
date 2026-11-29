/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<Set<String>> {
    private final List<String> IHHIHRIORICIRHICHIIHIHICRCHHOC = new ArrayList<String>();
    private Consumer<String> OCCRRHIICCRHIRRRIRIOHRRCCRCHOI;
    private Consumer<Set<String>> OHHIIHCICOHOCOCRCOIHHCHCCCRICH;
    private final Function<String, String> RIIORRIRROHHCHRROOCRICICROHOCO;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, Collection<String> collection, Set<String> set, Function<String, String> function) {
        super(string, com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Codec.STRING), CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.MODIFIABLE_LIST, set);
        this.RIIORRIRROHHCHRROOCRICICROHOCO = function;
        this.IHHIHRIORICIRHICHIIHIHICRCHHOC.addAll(collection);
        this.RRIIHIRHRCOROIRHHIRRIROHCOCRRH(new HashSet<String>(set));
    }

    @Override
    protected void ROOCCOCIHOOIHIIICCIOORRHCHHHIC() {
        super.ROOCCOCIHOOIHIIICCIOORRHCHHHIC();
        if (this.OHHIIHCICOHOCOCRCOIHHCHCCCRICH != null) {
            this.OHHIIHCICOHOCOCRCOIHHCHCCCRICH.accept((Set)this.get());
        }
    }

    @Override
    public void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
    }

    public void HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(Set<String> set) {
        super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(new LinkedHashSet<String>(set));
    }

    @Override
    public Optional<Set<String>> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String string) {
        return Optional.empty();
    }

    public boolean HIHHHCIRHCOIOHOHIHROOICROROCCO(String string) {
        boolean bl = ((Set)this.get()).add(string);
        if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
            this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(string);
        }
        return bl;
    }

    public boolean remove(String string) {
        boolean bl = ((Set)this.get()).remove(string);
        if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
            this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(string);
        }
        return bl;
    }

    public boolean contains(String string) {
        return ((Set)this.get()).contains(string);
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    public void reset() {
        this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(new LinkedHashSet<String>());
    }

    @Override
    public boolean isDefault() {
        return ((Set)this.getValue()).isEmpty();
    }

    @Generated
    public List<String> OROCCROIICCOCOOCOCOOHOIHIRHIRH() {
        return this.IHHIHRIORICIRHICHIIHIHICRCHHOC;
    }

    @Generated
    public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(Consumer<String> consumer) {
        this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI = consumer;
    }

    @Generated
    protected void CICIOCIOOCROCIORCRHOHHRRIOOHHI(Consumer<Set<String>> consumer) {
        this.OHHIIHCICOHOCOCRCOIHHCHCCCRICH = consumer;
    }

    @Generated
    public Function<String, String> CORRROOOOOIRRHOHOCIHRHHRRIIHIO() {
        return this.RIIORRIRROHHCHRROOCRICICROHOCO;
    }

    @Override
    public /* synthetic */ void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(Object object) {
        this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH((Set)object);
    }
}

