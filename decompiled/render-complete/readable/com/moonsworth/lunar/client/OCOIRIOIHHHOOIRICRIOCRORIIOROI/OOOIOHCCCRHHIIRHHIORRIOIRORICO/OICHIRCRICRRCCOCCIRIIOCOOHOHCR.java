/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.lunarclient.websocket.liveexperience.v1.LiveExperience;
import com.lunarclient.websocket.liveexperience.v1.LoadLiveExperienceRequest;
import com.lunarclient.websocket.liveexperience.v1.LoadLiveExperienceResponse;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import lombok.Generated;

public class OICHIRCRICRRCCOCCIRIIOCOOHOHCR
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI,
OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private LiveExperience RIHICRHCRCHRCHRCRHOOCHIHRIOIIO = null;
    private boolean HHHORHIIRCOOORICHOIIROIOORRRHI = false;
    private boolean RHORIOHCOHIIRHOIOIOHOIROHHOCOI = false;

    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR() {
        super();
        this.handle(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class, oICHIRCRICRRCCOCCIRIIOCOOHOHCR -> {
            this.HHHORHIIRCOOORICHOIIROIOORRRHI = false;
        });
        this.handle(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC -> {
            this.HHHORHIIRCOOORICHOIIROIOORRRHI = false;
        });
    }

    @Override
    public void close() {
    }

    @Override
    public void init() {
        if (this.RIHICRHCRCHRCHRCRHOOCHIHRIOIIO == null) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIIOIICOIRHRRIOOCRHRCCICCHRIRI().loadLiveExperience(null, LoadLiveExperienceRequest.getDefaultInstance(), this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC));
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LoadLiveExperienceResponse loadLiveExperienceResponse) {
        if (!loadLiveExperienceResponse.hasExperience()) {
            this.RIHICRHCRCHRCHRCRHOOCHIHRIOIIO = null;
            return;
        }
        this.RIHICRHCRCHRCHRCRHOOCHIHRIOIIO = loadLiveExperienceResponse.getExperience();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {});
    }

    @Generated
    public LiveExperience HIOOHIIOOHOOHIHIRCHHRCOHHRIIHH() {
        return this.RIHICRHCRCHRCHRCRHOOCHIHRIOIIO;
    }

    @Generated
    public boolean RIHROICOIOCHIOCIRHIOHICOCHCIOH() {
        return this.HHHORHIIRCOOORICHOIIROIOORRRHI;
    }

    @Generated
    public boolean CIRROIHCORROROOCHIOORRRHHHRCHC() {
        return this.RHORIOHCOHIIRHOIOIOHOIROHHOCOI;
    }

    @Generated
    public void ROIRHRCROROCCCIIIHOIIROHOOIRRR(boolean bl) {
        this.HHHORHIIRCOOORICHOIIROIOORRRHI = bl;
    }

    @Generated
    public void OHOIHCOCRIRRRRCHIOCCRROCCROOOC(boolean bl) {
        this.RHORIOHCOHIIRHOIOIOHOIROHHOCOI = bl;
    }
}

