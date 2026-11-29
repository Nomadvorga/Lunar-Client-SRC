/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HRRIRIIHRHHHCHCRIHCRROCOOCOICI;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRIIHIRHRCOROIRHHIRRIROHCOCRRH;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    protected final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IIOHOCOHCHHCRORIOORICOCHHRHOII = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("active", true).IIRRROHRRORIORHIHHHIHHRCROHROC();
    protected final RRIIHIRHRCOROIRHHIRRIROHCOCRRH HOCIHCOCIHIOIRIRHCIOIHOHHHCORH = new RRIIHIRHRCOROIRHHIRRIROHCOCRRH("triggerKey", "");
    protected final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IROCIHCOCHRHCCOOHRRHHCOOIIICRI = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("regex", false).IIRRROHRRORIORHIHHHIHHRCROHROC();
    protected final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCIICCCOIIOCOIOIOOORHICRHOHHHH = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("contains", false).IIRRROHRRORIORHIHHHIHHRCROHROC();
    protected final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IIHRCRCRROCRRHCRRIRCRCOIOCIHOH = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("caseSensitive", false).IIRRROHRRORIORHIHHHIHHRCROHROC();
    protected final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OROHHRHIHROCIRHCOHHOHRRHRCROIO = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("hideMessage", false);
    protected final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ICIICHRIHCIRCHCRRIORHOOROORCHI = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("showTitleAction", false);
    protected final RRIIHIRHRCOROIRHHIRRIROHCOCRRH OOHRHICHIRIRCOOIHOIIHRCHHHIOOC = new RRIIHIRHRCOROIRHHIRRIROHCOCRRH("titleText", "");
    protected final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIIRIOOIRCHRHIOOOCCHRCIORICCIO = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("desktopNotification", false);
    protected final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHICOCHROOIHCCCIIIHCICHCIRIHIO = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("ingameNotification", false);
    protected final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OCHHRIIIOCRRCOHOCIHOHCORIIHCHI = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("playSound", false).IIRRROHRRORIORHIHHHIHHRCROHROC();
    private Pattern pattern = null;
    private String CCCRIIRICORHIHHCIHOIIIHOHHOOOO = null;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OHCHROORRIIOHHIIHRIROIRHIOCCHO() {
        JsonObject jsonObject = new JsonObject();
        this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.load(jsonObject);
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }

    @Override
    public void load(JsonObject jsonObject) {
        this.IIOHOCOHCHHCRORIOORICOCHHRHOII.load(jsonObject);
        this.HOCIHCOCIHIOIRIRHCIOIHOHHHCORH.load(jsonObject);
        this.IROCIHCOCHRHCCOOHRRHHCOOIIICRI.load(jsonObject);
        this.HCIICCCOIIOCOIOIOOORHICRHOHHHH.load(jsonObject);
        this.IIHRCRCRROCRRHCRRIRCRCOIOCIHOH.load(jsonObject);
        this.OROHHRHIHROCIRHCOHHOHRRHRCROIO.load(jsonObject);
        this.ICIICHRIHCIRCHCRRIORHOOROORCHI.load(jsonObject);
        this.OOHRHICHIRIRCOOIHOIIHRCHHHIOOC.load(jsonObject);
        this.CIIRIOOIRCHRHIOOOCCHRCIORICCIO.load(jsonObject);
        this.RHICOCHROOIHCCCIIIHCICHCIRIHIO.load(jsonObject);
        this.OCHHRIIIOCRRCOHOCIHOHCORIIHCHI.load(jsonObject);
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        this.IIOHOCOHCHHCRORIOORICOCHHRHOII.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        this.HOCIHCOCIHIOIRIRHCIOIHOHHHCORH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        this.IROCIHCOCHRHCCOOHRRHHCOOIIICRI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        this.HCIICCCOIIOCOIOIOOORHICRHOHHHH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        this.IIHRCRCRROCRRHCRRIRCRCOIOCIHOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        this.OROHHRHIHROCIRHCOHHOHRRHRCROIO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        this.ICIICHRIHCIRCHCRRIORHOOROORCHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        this.OOHRHICHIRIRCOOIHOIIHRCHHHIOOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        this.CIIRIOOIRCHRHIOOOCCHRCIORICCIO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        this.RHICOCHROOIHCCCIIIHCICHCIRIHIO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
        this.OCHHRIIIOCRRCOHOCIHOHCORIIHCHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
    }

    public String getDisplayName() {
        CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI();
        Object object = (String)this.HOCIHCOCIHIOIRIRHCIOIHOHHHCORH.get();
        if (object == null || ((String)object).trim().isEmpty()) {
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("gui.autoTextTriggers", "newTrigger", new Object[0]);
        }
        if (((String)object).length() > 8) {
            object = ((String)object).substring(0, 8) + "...";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" (");
        if (this.IROCIHCOCHRHCCOOHRRHHCOOIIICRI.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            this.validate();
            if (this.pattern == null) {
                stringBuilder.append(cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("gui.autoTextTriggers", "regexInvalid", new Object[0]));
            } else {
                stringBuilder.append(cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("gui.autoTextTriggers", "regexValid", new Object[0]));
            }
        } else {
            if (this.HCIICCCOIIOCOIOIOOORHICRHOHHHH.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                stringBuilder.append(cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("gui.autoTextTriggers", "contains", new Object[0]));
            } else {
                stringBuilder.append(cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("gui.autoTextTriggers", "literal", new Object[0]));
            }
            if (this.IIHRCRCRROCRRHCRRIRCRCOIOCIHOH.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                stringBuilder.append(", ");
                stringBuilder.append(cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("gui.autoTextTriggers", "caseSensitive", new Object[0]));
            }
        }
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public boolean matches(String string) {
        if (!this.IIOHOCOHCHHCRORIOORICOCHHRHOII.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            return false;
        }
        String string2 = (String)this.HOCIHCOCIHIOIRIRHCIOIHOHHHCORH.get();
        if (string2 == null || string2.trim().isEmpty()) {
            return false;
        }
        if (this.IROCIHCOCHRHCCOOHRRHHCOOIIICRI.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            this.validate();
            if (this.pattern == null) {
                return false;
            }
            Matcher matcher = this.pattern.matcher(string);
            return matcher.find();
        }
        if (!this.IIHRCRCRROCRRHCRRIRCRCOIOCIHOH.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            string = string.toLowerCase(Locale.ROOT);
            string2 = string2.toLowerCase(Locale.ROOT);
        }
        boolean bl = this.HCIICCCOIIOCOIOIOOORHICRHOHHHH.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() == false;
        return bl ? string.equals(string2) : string.contains(string2);
    }

    protected void validate() {
        String string = (String)this.HOCIHCOCIHIOIRIRHCIOIHOHHHCORH.get();
        if (!this.IROCIHCOCHRHCCOOHRRHHCOOIIICRI.CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            this.CCCRIIRICORHIHHCIHOIIIHOHHOOOO = null;
            return;
        }
        if (!Objects.equals(this.CCCRIIRICORHIHHCIHOIIIHOHHOOOO, string)) {
            this.CCCRIIRICORHIHHCIHOIIIHOHHOOOO = string;
            try {
                this.pattern = Pattern.compile(string);
            }
            catch (Exception exception) {
                this.pattern = null;
            }
        }
    }
}

