/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T>
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<List<T>> {
    protected Consumer<T> OCCRRHIICCRHIRRRIRIOHRRCCRCHOI = null;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, Codec<T> codec, List<T> list) {
        super(string, codec.listOf(), com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.MODIFIABLE_LIST, list);
    }

    @Override
    public void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
    }

    public void HRRIRIIHRHHHCHCRIHCRROCOOCOICI(List<T> list) {
        super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(new ArrayList<T>(list));
    }

    @Override
    public Optional<List<T>> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String string) {
        return Optional.empty();
    }

    public boolean add(T t2) {
        try {
            ArrayList<T> arrayList = new ArrayList<T>((Collection)this.get());
            boolean bl = arrayList.add(t2);
            if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
                this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(t2);
            }
            this.HRRIRIIHRHHHCHCRIHCRROCOOCOICI(arrayList);
            return bl;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    public boolean remove(T t2) {
        try {
            ArrayList arrayList = new ArrayList((Collection)this.get());
            boolean bl = arrayList.remove(t2);
            if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
                this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(t2);
            }
            this.HRRIRIIHRHHHCHCRIHCRROCOOCOICI(arrayList);
            return bl;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    public boolean contains(T t2) {
        try {
            return ((List)this.get()).contains(t2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = (JsonObject)super.provide();
        jsonObject.add("value", this.HRORHRCOCCRRRCOOCICOOIIHHOIORO(true));
        return jsonObject;
    }

    @Override
    @Nullable
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        return this.provide();
    }

    private JsonArray HRORHRCOCCRRRCOOCICOOIIHHOIORO(boolean bl) {
        JsonArray jsonArray = new JsonArray();
        for (Object e : (List)this.getValue()) {
            if (bl) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("name", this.CROHIIIHCIROOIIIRHORHOIIHOICHO(e));
                jsonObject.addProperty("value", e.toString());
                jsonArray.add(jsonObject);
                continue;
            }
            jsonArray.add(e.toString());
        }
        return jsonArray;
    }

    protected String CROHIIIHCIROOIIIRHORHOIIHOICHO(T t2) {
        return t2.toString();
    }

    @Override
    public HHIICHROIRHHCIRCIIOCOOHICCRIOC<List<T>> IOOROROCOIIIHHHIIRCORRHRORORRO() {
        HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC = super.IOOROROCOIIIHHHIIRCORRHRORORRO();
        hHIICHROIRHHCIRCIIOCOOHICCRIOC.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(new ArrayList((Collection)this.get()));
        return hHIICHROIRHHCIRCIIOCOOHICCRIOC;
    }

    @Generated
    public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(Consumer<T> consumer) {
        this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI = consumer;
    }

    @Override
    public /* synthetic */ void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(Object object) {
        this.HRRIRIIHRHHHCHCRIHCRROCOOCOICI((List)object);
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.IOOROROCOIIIHHHIIRCORRHRORORRO();
    }
}

