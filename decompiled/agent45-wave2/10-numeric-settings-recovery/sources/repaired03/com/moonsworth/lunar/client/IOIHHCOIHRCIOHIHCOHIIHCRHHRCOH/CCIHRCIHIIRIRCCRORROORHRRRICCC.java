/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHIHROICRRHCROCIIIOOHIIHICORIH;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.COCOIIIHIRCIHIRRROHHRIRIHHOOCR;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class CCIHRCIHIIRIRCCRORROORHRRRICCC<T extends Number & Comparable<T>>
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T> {
    private T min;
    private T max;
    private boolean HICRRRHIOOOIIIRHOCHHCHHROCCCHI = true;
    private boolean IORHHIHIOHHOCIIRRRCRRHHOHHCROC = true;
    private final int CHOOHHCICICHIHOHROOHHOCROHCORR;

    public CCIHRCIHIIRIRCCRORROORHRRRICCC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, T t2, T t3, T t4) {
        this(string, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.SLIDER, t2, t3, t4);
    }

    public CCIHRCIHIIRIRCCRORROORHRRRICCC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, T t2, T t3, T t4) {
        this(string, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, t2, t3, t4, 0);
    }

    public CCIHRCIHIIRIRCCRORROORHRRRICCC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, T t2, T t3, T t4, int n) {
        this(string, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.SLIDER, t2, t3, t4, n);
    }

    public CCIHRCIHIIRIRCCRORROORHRRRICCC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, T t2, T t3, T t4, int n) {
        this(string, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, t2, t3, t4, n, () -> false);
    }

    public CCIHRCIHIIRIRCCRORROORHRRRICCC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, T t2, T t3, T t4, int n, BooleanSupplier booleanSupplier) {
        this(string, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.SLIDER, t2, t3, t4, n, booleanSupplier);
    }

    public CCIHRCIHIIRIRCCRORROORHRRRICCC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, T t2, T t3, T t4, int n, BooleanSupplier booleanSupplier) {
        this(string, CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(t2, t3, t4), cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, t2, t3, t4, n, booleanSupplier);
    }

    public CCIHRCIHIIRIRCCRORROORHRRRICCC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, Codec<T> codec, T t2, T t3, T t4, int n, BooleanSupplier booleanSupplier) {
        this(string, codec, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.SLIDER, t2, t3, t4, n, booleanSupplier);
    }

    public CCIHRCIHIIRIRCCRORROORHRRRICCC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, Codec<T> codec, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, T t2, T t3, T t4, int n, BooleanSupplier booleanSupplier) {
        super(string, codec, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, t2, booleanSupplier);
        if (((Comparable)t3).compareTo(t4) > 0) {
            throw new IllegalArgumentException("Min cannot be more than Max!");
        }
        this.min = t3;
        this.max = t4;
        this.CHOOHHCICICHIHOHROOHHOCROHCORR = n;
    }

    public CCIHRCIHIIRIRCCRORROORHRRRICCC<T> RRIOICOHOICCOHCIIORRHRIIHIOHRH(boolean bl) {
        this.HICRRRHIOOOIIIRHOCHHCHHROCCCHI = bl;
        return this;
    }

    public CCIHRCIHIIRIRCCRORROORHRRRICCC<T> OCHOHCIHCCICROHHRRHCCOCIIRHRHI(boolean bl) {
        this.IORHHIHIOHHOCIIRRRCRRHHOHHCROC = bl;
        return this;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T t2, T t3) {
        this.min = t2;
        this.max = t3;
    }

    @Override
    public void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
        this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(this.<T>OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double.parseDouble(string)));
    }

    @Override
    public Optional<T> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String string) {
        return Optional.of(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double.parseDouble(string)));
    }

    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Double d) {
        this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(this.<T>OOOIOHCCCRHHIIRHHIORRIOIRORICO(d));
    }

    public boolean HHIHCCRCORRHOHIRHCCOHOHHRHCCHR() {
        Number number = (Number)this.get();
        return this.CHOOHHCICICHIHOHROOHHOCROHCORR == 1 || this.CHOOHHCICICHIHOHROOHHOCROHCORR < 1 && (number instanceof Integer || number instanceof Byte || number instanceof Short || number instanceof Long);
    }

    public String getValueAsString() {
        Number number = (Number)this.get();
        if (this.HHIHCCRCORRHOHIRHCCOHOHHRHCCHR()) {
            return "" + Math.round(number.floatValue());
        }
        return String.format("%.2f", Float.valueOf(number.floatValue()));
    }

    @Override
    public void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(T t2) {
        if (this.HICRRRHIOOOIIIRHOCHHCHHROCCCHI && ((Comparable)t2).compareTo(this.min) < 0) {
            t2 = this.min;
        }
        if (this.IORHHIHIOHHOCIIRRRCRRHHOHHCROC && ((Comparable)t2).compareTo(this.max) > 0) {
            t2 = this.max;
        }
        if (this.CHOOHHCICICHIHOHROOHHOCROHCORR != 0 && t2 instanceof Float) {
            float f = (float)Math.round(((Number)t2).floatValue() * (float)this.CHOOHHCICICHIHOHROOHHOCROHCORR) / (float)this.CHOOHHCICICHIHOHROOHHOCROHCORR;
            super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)Float.valueOf(f));
        } else if (this.CHOOHHCICICHIHOHROOHHOCROHCORR != 0 && t2 instanceof Double) {
            double d = (double)Math.round(((Number)t2).doubleValue() * (double)this.CHOOHHCICICHIHOHROOHHOCROHCORR) / (double)this.CHOOHHCICICHIHOHROOHHOCROHCORR;
            super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)Double.valueOf(d));
        } else {
            super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(t2);
        }
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CCIHRCIHIIRIRCCRORROORHRRRICCC<?> cCIHRCIHIIRIRCCRORROORHRRRICCC) {
        this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(this.<T>OOOIOHCCCRHHIIRHHIORRIOIRORICO(COCOIIIHIRCIHIRRROHHRIRIHHOOCR.HHHIHHHCCHIORIOORIHOICHOORCOOR(((Number)cCIHRCIHIIRIRCCRORROORHRRRICCC.get()).doubleValue(), ((Number)this.getMin()).doubleValue(), ((Number)this.getMax()).doubleValue())));
    }

    private <K extends Number> K OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double d) {
        Class<?> clazz = ((Number)this.getValue()).getClass();
        Number number;
        if (clazz == Integer.class) {
            number = Integer.valueOf((int)Math.round(d));
        } else if (clazz == Float.class) {
            number = Float.valueOf(d.floatValue());
        } else if (clazz == Byte.class) {
            number = Byte.valueOf((byte)Math.round(d));
        } else if (clazz == Long.class) {
            number = Long.valueOf(Math.round(d));
        } else if (clazz == Short.class) {
            number = Short.valueOf((short)Math.round(d));
        } else {
            number = d;
        }
        return (K)(Object)number;
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new IHIHROICRRHCROCIIIOOHIIHICORIH(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = (JsonObject)super.provide();
        jsonObject.addProperty("min", (Number)this.min);
        jsonObject.addProperty("max", (Number)this.max);
        jsonObject.addProperty("forceMin", this.HICRRRHIOOOIIIRHOCHHCHHROCCCHI);
        jsonObject.addProperty("forceMax", this.IORHHIHIOHHOCIIRRRCRRHHOHHCROC);
        jsonObject.addProperty("value_type", this.min.getClass().getSimpleName());
        jsonObject.addProperty("roundTo", this.HHIHCCRCORRHOHIRHCCOHOHHRHCCHR() ? 1 : this.CHOOHHCICICHIHOHROOHHOCROHCORR);
        return jsonObject;
    }

    private static <T> Codec<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T t2, T t3, T t4) {
        Class<?> clazz = t2.getClass();
        if (clazz == Integer.class) {
            return (Codec<T>)(Codec<?>)Codec.intRange((Integer)t3, (Integer)t4);
        }
        if (clazz == Float.class) {
            return (Codec<T>)(Codec<?>)Codec.floatRange(((Float)t3).floatValue(), ((Float)t4).floatValue());
        }
        if (clazz == Byte.class) {
            return (Codec<T>)(Codec<?>)com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Byte)t3, (Byte)t4);
        }
        if (clazz == Long.class) {
            return (Codec<T>)(Codec<?>)com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Long)t3, (Long)t4);
        }
        if (clazz == Short.class) {
            return (Codec<T>)(Codec<?>)com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Short)t3, (Short)t4);
        }
        return (Codec<T>)(Codec<?>)Codec.doubleRange((Double)t3, (Double)t4);
    }

    @Generated
    public T getMin() {
        return this.min;
    }

    @Generated
    public T getMax() {
        return this.max;
    }

    @Generated
    public boolean IOIROOCCORORHCCIIHOIOHICHCIICC() {
        return this.HICRRRHIOOOIIIRHOCHHCHHROCCCHI;
    }

    @Generated
    public boolean IROHHCCICCOCICCHOCCHIOOCROOOIH() {
        return this.IORHHIHIOHHOCIIRRRCRRHHOHHCROC;
    }

    @Generated
    public int IRIOCHHHOOORCORCOHICOHHIHORORI() {
        return this.CHOOHHCICICHIHOHROOHHOCROHCORR;
    }

    @Generated
    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(T t2) {
        this.min = t2;
    }

    @Generated
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(T t2) {
        this.max = t2;
    }

}

