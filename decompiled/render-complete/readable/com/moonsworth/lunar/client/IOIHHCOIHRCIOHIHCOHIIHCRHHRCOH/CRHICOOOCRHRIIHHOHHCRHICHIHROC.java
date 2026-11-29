/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HRCICCIHHCRCROOIHHCIIHRHOIHOOI;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import lombok.Generated;

public class CRHICOOOCRHRIIHHOHHCRHICHIHROC
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<String> {
    private Supplier<String> RRCRCCRIOICORIIOHHIRCOIIIHRCRO = null;
    private boolean IOCOCHOIOCHCHHHIIRCIIIRCCHRICO;
    private boolean CHOORHHHCOOIOCHRHCHOCIHIIHCCIH;
    private int color = 1356059603;

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_LABELS) String string, BooleanSupplier booleanSupplier) {
        super(string, Codec.STRING, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CATEGORY, string, booleanSupplier);
    }

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_LABELS) String string) {
        this(string, () -> false);
    }

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC() {
        this("", () -> false);
    }

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC IOOIRIRICCIHRCHRIRIROHIRHICROH(Supplier<String> supplier) {
        this.RRCRCCRIOICORIIOHHIRCOIIIHRCRO = supplier;
        return this;
    }

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC IHHHIRHHHORIOIRIRIRHORHRIOHOHO() {
        this.IOCOCHOIOCHCHHHIIRCIIIRCCHRICO = true;
        return this;
    }

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC IRCCOOCOOCCCHIHOIHIIRIHOHCHCII(int n) {
        this.color = n;
        return this;
    }

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC OHHCHCCHOCRCCICOIOCOIIOHORCOHC() {
        this.CHOORHHHCOOIOCHRHCHOCIHIIHCCIH = true;
        return this;
    }

    @Override
    public Optional<String> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String string) {
        return Optional.ofNullable(string);
    }

    @Override
    public String java_lang_String_get() {
        if (this.RRCRCCRIOICORIIOHHIRCOIIIHRCRO != null) {
            return this.RRCRCCRIOICORIIOHHIRCOIIIHRCRO.get();
        }
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((String)super.get(), new Object[0]);
    }

    @Override
    public String getName() {
        if (this.RRCRCCRIOICORIIOHHIRCOIIIHRCRO != null) {
            return this.RRCRCCRIOICORIIOHHIRCOIIIHRCRO.get();
        }
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((String)super.get(), new Object[0]);
    }

    public String ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Object ... objectArray) {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((String)super.get(), objectArray);
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (!this.getChildren().isEmpty()) {
            return new CCIHRCIHIIRIRCCRORROORHRRRICCC(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
        return new OCOIRIOIHHHOOIRICRIOCRORIIOROI(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
    }

    @Override
    public void load(JsonObject jsonObject) {
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRCICCIHHCRCROOIHHCIIHRHOIHOOI hRCICCIHHCRCROOIHHCIIHRHOIHOOI, String string) {
        if (this.getId() == null || this.getId().isBlank()) {
            return;
        }
        super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hRCICCIHHCRCROOIHHCIIHRHOIHOOI, string);
    }

    @Override
    public String getLanguagePath() {
        return super.getLanguagePath() + ".labels";
    }

    @Override
    public boolean isHidden() {
        return super.isHidden() || this.java_lang_String_get() == null;
    }

    @Override
    public String toString() {
        return this.getId();
    }

    @Generated
    public boolean IICIROOCHORIOIIHHHOOCCCCCICCHH() {
        return this.IOCOCHOIOCHCHHHIIRCIIIRCCHRICO;
    }

    @Generated
    public boolean HIHCORCRIIROIHORHRCHCOHHRHIOHC() {
        return this.CHOORHHHCOOIOCHRHCHOCIHIIHCCIH;
    }

    @Generated
    public int getColor() {
        return this.color;
    }

    @Override
    public Object java_lang_Object_get() {
        return this.java_lang_String_get();
    }

    @Override
    public void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
        super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string);
    }
}

