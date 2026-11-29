/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.protobuf.Message;
import com.lunarclient.apollo.module.title.TitleModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.title.v1.DisplayTitleMessage;
import com.lunarclient.apollo.title.v1.ResetTitlesMessage;
import com.lunarclient.apollo.title.v1.TitleType;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;

public class HRHHIHCRCCIORIOOIIHROOIIRHIOHH
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH() {
        super(TitleModule.class);
        this.handle(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    public Collection<Option<?, ?, ?>> RCCICCOIIHRHROCOOCHCRIIHHORIRC() {
        return List.of(TitleModule.CLEAR_TITLE_ON_SERVER_SWITCH);
    }

    @Override
    public Set<Class<? extends Message>> HCHHOIIRCOHHCCRRICOCOIROCOIHCR() {
        return Set.of(DisplayTitleMessage.class, ResetTitlesMessage.class);
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(DisplayTitleMessage.class).ifPresent(displayTitleMessage -> {
            TitleType titleType = displayTitleMessage.getTitleType();
            Component component = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCROIRIHIHHHRCHROCHRCCCICCROHR(displayTitleMessage.getAdventureJsonMessage());
            if (component == null) {
                return;
            }
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGuiIngame().bridge$displayTitle(titleType == TitleType.TITLE_TYPE_TITLE ? component : null, titleType == TitleType.TITLE_TYPE_SUBTITLE ? component : null, Title.Times.times(NetworkTypes.fromProtobuf(displayTitleMessage.getFadeInTime()), NetworkTypes.fromProtobuf(displayTitleMessage.getDisplayTime()), NetworkTypes.fromProtobuf(displayTitleMessage.getFadeOutTime())), displayTitleMessage.getScale(), displayTitleMessage.getInterpolationScale(), displayTitleMessage.getInterpolationRate());
            if (titleType == TitleType.TITLE_TYPE_TITLE) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CCIHRCIHIIRIRCCRORROORHRRRICCC.class, () -> new CCIHRCIHIIRIRCCRORROORHRRRICCC(component, CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.APOLLO));
            }
        });
        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.unpack(ResetTitlesMessage.class).ifPresent(resetTitlesMessage -> this.RIOORIHRCOCCOHHHCOHCHCORICIIHR());
    }

    private void RIOORIHRCOCCOHHHCOHCHCORICIIHR() {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGuiIngame().bridge$clearTitle();
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
        if (((Boolean)this.getOptions().get(TitleModule.CLEAR_TITLE_ON_SERVER_SWITCH)).booleanValue()) {
            this.RIOORIHRCOCCOHHHCOHCHCORICIIHR();
        }
    }
}

