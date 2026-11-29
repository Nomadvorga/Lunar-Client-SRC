/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$FastEntrySet
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.lunarclient.websocket.analytics.v1.CounterUpdate;
import com.lunarclient.websocket.analytics.v1.RecordCountersRequest;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Map;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC<String, Integer>
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI,
OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    static final private int ORORICIOIHCCHOIRROCIHRROORCIOC = 60;
    private int IHIIOCOIHIOCIOORHOHHRHCIHOCOCI = 0;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
        this.handle(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC -> this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR("stat:minecraft.custom:minecraft.deaths", 1));
        this.handle(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class, oICHIRCRICRRCCOCCIRIIOCOOHOHCR -> this.ORORRCIRHORCOHRCRHOHRCHHCCCIRH(false));
        this.handle(OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class, oICHIRCRICRRCCOCCIRIIOCOOHOHCR -> this.ORORRCIRHORCOHRCRHOHRCHHCCCIRH(true));
    }

    @Override
    protected Map<String, Integer> RCRROOHROIHRCRIOHRRIRICOCHIHRI() {
        Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
        object2IntOpenHashMap.defaultReturnValue(0);
        return object2IntOpenHashMap;
    }

    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(String string, int n) {
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
            Object2IntOpenHashMap object2IntOpenHashMap = (Object2IntOpenHashMap)this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII();
            object2IntOpenHashMap.put((Object)string, object2IntOpenHashMap.getInt((Object)string) + n);
        });
    }

    private void ORORRCIRHORCOHRCRHOHRCHHCCCIRH(boolean bl) {
        if (bl || this.IHIIOCOIHIOCIOORHOHHRHCIHOCOCI >= 60) {
            this.IHIIOCOIHIOCIOORHOHHRHCIHOCOCI = 0;
            if (!this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().isEmpty()) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.IOIHIHRHHRHHIICRCCOHHOCORIRROO().ifPresent(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
                    RecordCountersRequest.Builder builder = RecordCountersRequest.newBuilder();
                    Object2IntMap.FastEntrySet fastEntrySet = ((Object2IntOpenHashMap)this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII()).object2IntEntrySet();
                    ObjectIterator objectIterator = fastEntrySet.fastIterator();
                    while (objectIterator.hasNext()) {
                        Object2IntMap.Entry entry = (Object2IntMap.Entry)objectIterator.next();
                        int n = entry.getIntValue();
                        if (n == 0) continue;
                        builder.addUpdates(CounterUpdate.newBuilder().setCounter((String)entry.getKey()).setDelta(n).build());
                    }
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCOIRCRRCCORIIRHHCRHOCHHOOICC().recordCounters(null, builder.build(), recordCountersResponse -> {});
                    this.clear();
                });
            }
        } else {
            ++this.IHIIOCOIHIOCIOORHOHHRHCIHOCOCI;
        }
    }

    @Override
    public void close() {
        this.ORORRCIRHORCOHRCRHOHRCHHCCCIRH(true);
    }

    @Generated
    public int HRHCOHOIRIRCOIRHHCIHHRCOHRHIIR() {
        return this.IHIIOCOIHIOCIOORHOHHRHCIHOCOCI;
    }
}

