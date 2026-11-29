/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.util.Set;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    final private Set<Object> HRRIROOICCCHOOIIIOICRHCOHHICRC;

    @Nullable
    JsonElement IIORRRHHOOIHRICIHICOHRCRIHHICI() {
        JsonArray jsonArray = new JsonArray();
        for (Object object : this.HRRIROOICCCHOOIIIOICRHCOHHICRC) {
            jsonArray.add(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(object));
        }
        return jsonArray;
    }

    static OOOIOHCCCRHHIIRHHIORRIOIRORICO HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(final Set<Object> set) {
        return new OOOIOHCCCRHHIIRHHIORRIOIRORICO(){
            final private ICOIIRIRRICCHHCCHRIHCHIROCOOHO CICRROIHOIRIHRCCHRRHOOOIORRCRR;
            {
                super();
                this.CICRROIHOIRIHRCCHRRHOOOIORRCRR = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(set);
            }

            @Override
            public JsonElement provide() {
                return this.CICRROIHOIRIHRCCHRRHOOOIORRCRR.IIORRRHHOOIHRICIHICOHRCRIHHICI();
            }
        };
    }

    static HRIIORRRCCIIHRRIOHOHHIHROCIOHI RCORHCHCCORHIOICHIHCOOHHHOOHHH(final Set<Object> set) {
        return new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(){
            final private ICOIIRIRRICCHHCCHRIHCHIROCOOHO OCCCHIOHOHHOIRROHCCRHHROIHCOCH;
            {
                super();
                this.OCCCHIOHOHHOIRROHCCRHHROIHCOCH = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(set);
            }

            @Override
            public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
                return this.OCCCHIOHOHHOIRROHCCRHHROIHCOCH.IIORRRHHOOIHRICIHICOHRCRIHHICI();
            }
        };
    }

    @Generated
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Set<Object> set) {
        super();
        this.HRRIROOICCCHOOIIIOICRHCOHHICRC = set;
    }
}

