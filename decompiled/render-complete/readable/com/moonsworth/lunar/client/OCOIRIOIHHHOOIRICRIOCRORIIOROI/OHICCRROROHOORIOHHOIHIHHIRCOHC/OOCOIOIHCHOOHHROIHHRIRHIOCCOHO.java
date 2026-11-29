/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.io.FilenameUtils
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Objects;
import lombok.Generated;
import org.apache.commons.io.FilenameUtils;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    final private String HOCRCHCIHHIIIHRRCOIOHHHRROOIOH;
    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO COHORICHCIOOHIRIHIRRHOROIIOIHC;
    private String name;
    final private String HRCCOOIHOHHIORIRHHORIRHRIROHOR;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, String string2) {
        super();
        this.HOCRCHCIHHIIIHRRCOIOHHHRROOIOH = string;
        this.COHORICHCIOOHIRIHIRRHOROIIOIHC = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
        this.name = string2;
        this.HRCCOOIHOHHIORIRHHORIRHRIROHOR = FilenameUtils.getBaseName((String)string);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)object;
        return Objects.equals(this.HRCCOOIHOHHIORIRHHORIRHRIROHOR, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getHash());
    }

    public int hashCode() {
        return Objects.hash(this.HRCCOOIHOHHIORIRHHORIRHRIROHOR);
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("url", this.HOCRCHCIHHIIIHRRCOIOHHHRROOIOH);
        jsonObject.addProperty("skinType", this.COHORICHCIOOHIRIHIRRHOROIIOIHC.getName());
        jsonObject.addProperty("name", this.name);
        jsonObject.addProperty("hash", this.HRCCOOIHOHHIORIRHHORIRHRIROHOR);
        jsonObject.addProperty("favoriteIndex", OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOHIRCHCCHIIOROORCCOHIIRRHOHCR().RIRCRCOIIRCIRROCICIOOROHIICHHO().indexOf(this));
        return jsonObject;
    }

    @Generated
    public String getUrl() {
        return this.HOCRCHCIHHIIIHRRCOIOHHHRROOIOH;
    }

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO ORRHHORHCIOCCOHIOCHCHCCCHOCIIO() {
        return this.COHORICHCIOOHIRIHIRRHOROIIOIHC;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getHash() {
        return this.HRCCOOIHOHHIORIRHHORIRHRIROHOR;
    }

    @Generated
    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        this.COHORICHCIOOHIRIHIRRHOROIIOIHC = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
    }

    @Generated
    public void setName(String string) {
        this.name = string;
    }
}

