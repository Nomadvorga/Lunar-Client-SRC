/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Range
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.google.common.collect.Range;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.RIHOOHIRHCIOROHICIIRRRHOICHOCC;
import java.util.Optional;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends com.moonsworth.lunar.client.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    protected boolean OROIRHHIIIICRCORRIHIOHCIHICIIO = false;
    private Range<Float> OHOOCCIRHCROOOHIOROROIIRCHOOIO;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject) {
        super(jsonObject);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, boolean bl, RIHOOHIRHCIOROHICIIRRRHOICHOCC ... rIHOOHIRHCIOROHICIIRRRHOICHOCCArray) {
        super(string, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HEAD, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HATS, bl, rIHOOHIRHCIOROHICIIRRRHOICHOCCArray);
    }

    @Override
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HOOHCRCOOCOHHHHHCIHCIRICICRCCI() {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HEAD;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRROCOIORCIOHOOCHCCHOIHRCCHIHO() {
        this.OCIOHRRRORHHCCIIICHIIRROCOROOC = true;
        return this;
    }

    @Override
    public boolean ORRIHCHCIIRIRIIRCCOROORIHOIICR() {
        return this.HIIHHCOCIHIICCRHOROCCOHRRROHRI;
    }

    public Optional<Range<Float>> RCRIOCHIHORRROHORHIRCIICHOIRCC() {
        return Optional.ofNullable(this.OHOOCCIRHCROOOHIOROROIIRCHOOIO);
    }

    @Override
    public void load(JsonObject jsonObject) {
        JsonArray jsonArray;
        super.load(jsonObject);
        if (jsonObject.has("heightOffsetRange") && jsonObject.get("heightOffsetRange").isJsonArray() && (jsonArray = jsonObject.get("heightOffsetRange").getAsJsonArray()).size() == 2) {
            this.OHOOCCIRHCROOOHIOROROIIRCHOOIO = Range.open((Comparable)Float.valueOf(jsonArray.get(0).getAsFloat()), (Comparable)Float.valueOf(jsonArray.get(1).getAsFloat()));
        }
    }

    @Generated
    public boolean CCCRHRHHORRRRCICICIRRIICHRICCI() {
        return this.OROIRHHIIIICRCORRIHIOHCIHICIIO;
    }
}

