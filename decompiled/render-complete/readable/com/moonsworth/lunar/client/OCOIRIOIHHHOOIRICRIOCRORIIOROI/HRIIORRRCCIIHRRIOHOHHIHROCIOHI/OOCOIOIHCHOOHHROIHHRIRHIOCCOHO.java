/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2IntMap
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import java.util.Optional;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<Int2IntMap> {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, Int2IntMap int2IntMap) {
        super(string, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIORCCRIIOORIRHIOCORHRHICROHRR, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.UNKNOWN, int2IntMap);
        ((Int2IntMap)this.getValue()).defaultReturnValue(-1);
    }

    @Override
    public void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
    }

    @Override
    public Optional<Int2IntMap> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String string) {
        return Optional.empty();
    }

    public boolean contains(int n) {
        return ((Int2IntMap)this.getValue()).get(n) != -1;
    }

    public void IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(int n, int n2) {
        ((Int2IntMap)this.getValue()).put(n, n2);
        this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((Int2IntMap)this.getValue());
    }

    public void OIICHCHIHRRRIHHRCRHCRIIROIRRHI(int n) {
        ((Int2IntMap)this.getValue()).remove(n);
        this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((Int2IntMap)this.getValue());
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return null;
    }
}

