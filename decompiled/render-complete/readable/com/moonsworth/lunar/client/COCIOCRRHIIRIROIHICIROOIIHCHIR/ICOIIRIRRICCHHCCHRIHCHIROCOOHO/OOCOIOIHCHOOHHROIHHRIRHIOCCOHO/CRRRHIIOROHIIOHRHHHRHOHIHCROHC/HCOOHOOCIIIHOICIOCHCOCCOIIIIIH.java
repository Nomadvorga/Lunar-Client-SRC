/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.List;
import java.util.function.Consumer;
import lombok.Generated;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<String> {
    private Consumer<String> OCCRRHIICCRHIRRRIRIOHRRCCRCHOI;
    protected final List<String> CCHCRHHOICRCIRRCCCHROHCOOHRRRI;

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, List<String> list, List<String> list2) {
        super(string, Codec.STRING, list);
        this.CCHCRHHOICRCIRRCCCHROHCOOHRRRI = list2;
    }

    public boolean HIHHHCIRHCOIOHOHIHROOICROROCCO(String string) {
        boolean bl = ((List)this.get()).add(string);
        if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
            this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(string);
        }
        return bl;
    }

    @Override
    public boolean remove(String string) {
        boolean bl = ((List)this.get()).remove(string);
        if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
            this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(string);
        }
        return bl;
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new ROHRORIOICHORHHHCRCIIRRHCCCOIR(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    @Generated
    public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(Consumer<String> consumer) {
        this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI = consumer;
    }

    @Override
    public boolean remove(Object object) {
        return this.remove((String)object);
    }

    @Override
    public boolean add(Object object) {
        return this.HIHHHCIRHCOIOHOHIHROOICROROCCO((String)object);
    }
}

