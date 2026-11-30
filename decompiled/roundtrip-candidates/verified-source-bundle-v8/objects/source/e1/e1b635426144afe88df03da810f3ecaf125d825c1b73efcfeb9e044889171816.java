/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRCICCIHHCRCROOIHHCIIHRHOIHOOI;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.RRRHHRIRCHOHIRORRCRCHIROOHCHRO;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BooleanSupplier;

public class OICHIRCRICRRCCOCCIRIIOCOOHOHCR<T extends Number>
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<List<T>> {
    private List<String> OCIROOOHRICCCIIRIICIIIRHROICIR;

    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR(@RRRHHRIRCHOHIRORRCRCHIROOHCHRO String string, Codec<T> codec, List<T> list) {
        super(string, codec.listOf(), CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.MULTI_NUMBER, list);
    }

    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR(@RRRHHRIRCHOHIRORRCRCHIROOHCHRO String string, Codec<T> codec, List<T> list, BooleanSupplier booleanSupplier) {
        super(string, codec.listOf(), CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.MULTI_NUMBER, list, booleanSupplier);
    }

    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR<T> HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO(List<String> list) {
        this.OCIROOOHRICCCIIRIICIIIRHROICIR = list;
        return this;
    }

    @Override
    public void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
        String[] stringArray;
        if (string.startsWith("[") && string.endsWith("]")) {
            string = string.substring(1, string.length() - 1);
        }
        if (string.contains(",")) {
            stringArray = string.split(",");
        } else {
            String[] stringArray2 = new String[1];
            stringArray = stringArray2;
            stringArray2[0] = string;
        }
        String[] stringArray3 = stringArray;
        ArrayList arrayList = new ArrayList();
        for (String string2 : stringArray3) {
            arrayList.add(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double.parseDouble(string2)));
        }
        this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(arrayList);
    }

    public void IROHHIRHRCOOHRHIOOCRHCHHIIRRII(List<Double> list) {
        ArrayList arrayList = new ArrayList();
        for (Double d : list) {
            arrayList.add(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(d));
        }
        this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(arrayList);
    }

    @Override
    public Optional<List<T>> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String string) {
        String[] stringArray = string.substring(1, string.length() - 1).split(",");
        ArrayList arrayList = new ArrayList();
        for (String string2 : stringArray) {
            arrayList.add(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double.parseDouble(string2)));
        }
        return Optional.of(arrayList);
    }

    public String OHRRICRIICRHOHORRHRRRCCOHHROIH(int n) {
        Number number = (Number)((List)this.get()).get(n);
        return String.format("%.2f", Float.valueOf(number.floatValue()));
    }

    private <K extends Number> K OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double d) {
        Class<?> clazz = ((Number)((List)this.getValue()).get(0)).getClass();
        Number number = clazz == Integer.class ? (Number)((int)Math.round(d)) : (Number)(clazz == Float.class ? (Number)Float.valueOf(d.floatValue()) : (Number)(clazz == Byte.class ? (Number)((byte)Math.round(d)) : (Number)(clazz == Long.class ? (Number)Math.round(d) : (Number)(clazz == Short.class ? (Number)((short)Math.round(d)) : (Number)d))));
        return (K)number;
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new HRCICCIHHCRCROOIHHCIIHRHOIHOOI(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = super.provide().getAsJsonObject();
        if (this.OCIROOOHRICCCIIRIICIIIRHROICIR != null) {
            JsonArray jsonArray = new JsonArray();
            for (String string : this.OCIROOOHRICCCIIRIICIIIRHROICIR) {
                jsonArray.add(string);
            }
            jsonObject.add("names", jsonArray);
        }
        jsonObject.addProperty("integer", !((List)this.getValue()).isEmpty() && ((List)this.getValue()).get(0) instanceof Integer);
        return jsonObject;
    }
}

