/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.common.collect.ImmutableList;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.kyori.adventure.text.Component;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private ImmutableList<Component> HOIIIOOICHHICIRHRROOCCRCOIICII = ImmutableList.of();
    private ImmutableList<String> HICCROOOCIRRCOHHCHCRRCHHIICORO = ImmutableList.of();

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR() {
        super();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.class, this::CRRRHIIOROHIIOHRHHHRHOHIHCROHC, 200);
    }

    private void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH iOIHHCOIHRCIOHIHCOHIIHCRHHRCOH) {
        List<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> list = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGuiIngame().bridge$getPlayerInfoList();
        ArrayList<Component> arrayList = new ArrayList<Component>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        for (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC object : list) {
            Component component = object.bridge$getDisplayName();
            if (component.equals(Component.empty())) continue;
            arrayList.add(component);
        }
        for (Component component : arrayList) {
            arrayList2.add(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(component));
        }
        this.HOIIIOOICHHICIRHRROOCCRCOIICII = ImmutableList.copyOf(arrayList);
        this.HICCROOOCIRRCOHHCHCRRCHHIICORO = ImmutableList.copyOf(arrayList2);
    }

    @Override
    protected void onEnable() {
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGuiIngame();
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null) {
            return;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.class, IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH::new);
    }

    @Generated
    public ImmutableList<Component> RICHHOIORHIRIHRIHCHRRRCOOORCCH() {
        return this.HOIIIOOICHHICIRHRROOCCRCOIICII;
    }

    @Generated
    public ImmutableList<String> OOIRIHHIIRIORICCCIHIIOCHCHORHR() {
        return this.HICCROOOCIRRCOHHCHCRRCHHIICORO;
    }
}

