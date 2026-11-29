/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.module.notification.NotificationModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.notification.v1.DisplayNotificationMessage;
import com.lunarclient.apollo.notification.v1.ResetNotificationsMessage;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Set;
import net.kyori.adventure.text.Component;

public class COIRICIRIIORIRCORHOHICHOHHHRHO
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public COIRICIRIIORIRCORHOHICHOHHHRHO() {
        super(NotificationModule.class);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(ResetNotificationsMessage.class);
    }

    @Override
    protected void onEnable() {
        this.CIICOCIIOOCOICHOIIOCIRCHHOOORH();
    }

    @Override
    protected void onDisable() {
        this.CIICOCIIOOCOICHOIIOCIRCHHOOORH();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(DisplayNotificationMessage.class).ifPresent(displayNotificationMessage -> {
            HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR;
            String string;
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI();
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCIOHICRRROIHRRIIRCIHCRCHCOIRI();
            Component component = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCROIRIHIHHHRCHROCHRCCCICCROHR(displayNotificationMessage.getTitleAdventureJsonLines());
            Component component2 = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCROIRIHIHHHRCHROCHRCCCICCROHR(displayNotificationMessage.getDescriptionAdventureJsonLines());
            String string2 = displayNotificationMessage.getResourceLocation();
            long l = NetworkTypes.fromProtobuf(displayNotificationMessage.getDisplayTime()).toMillis();
            String string3 = component != null ? ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContentForRendering(component) : displayNotificationMessage.getTitle();
            String string4 = string = component2 != null ? ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContentForRendering(component2) : displayNotificationMessage.getDescription();
            if (component != null && component2 != null) {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(this.getId(), "DisplayNotificationMessage");
            } else {
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(this.getId(), "DisplayNotificationMessage-Deprecated");
            }
            if (string2.isEmpty()) {
                cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.INFO, string3, string).RHOIROOICIIRHHIHICCHOCCHIOHROO(l);
                return;
            }
            try {
                hHHIHHHCCHIORIOORIHOICHOORCOOR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(string2);
            }
            catch (Exception exception) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)("Failed to create resource location: " + string2), new Object[0]);
                exception.printStackTrace();
                return;
            }
            OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHHIHHHCCHIORIOORIHOICHOORCOOR, string3, string);
            if (displayNotificationMessage.hasDisplayTime()) {
                oOOIOHCCCRHHIIRHHIORRIOIRORICO.RHOIROOICIIRHHIHICCHOCCHIOHROO(l);
            }
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetNotificationsMessage.class).ifPresent(resetNotificationsMessage -> this.CIICOCIIOOCOICHOIIOCIRCHHOOORH());
    }

    private void CIICOCIIOOCOICHOIIOCIRCHHOOORH() {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().ORHICOHRIRCRRCCCCRIICOHCCIRRHC();
    }
}

