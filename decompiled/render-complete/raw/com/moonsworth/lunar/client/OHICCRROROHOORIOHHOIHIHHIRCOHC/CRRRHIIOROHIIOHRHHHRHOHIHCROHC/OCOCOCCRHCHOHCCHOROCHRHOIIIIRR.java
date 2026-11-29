/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Pair
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import it.unimi.dsi.fastutil.Pair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import lombok.Generated;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
implements HCOOHOOCIIIHOICIOCHCOCCOIIIIIH {
    private final List<String> IOIHRIORCRCCIIIORHROCCRIHIHRIR = new ArrayList<String>();
    private final List<String> ROOCRIRCORHOHHCCHRCRORCIORIIRR = new ArrayList<String>();

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR() {
        super();
    }

    @Override
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (this.IOIHRIORCRCCIIIORHROCCRIHIHRIR.isEmpty()) {
            Pair<List<String>, List<String>> pair = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.COCIOCRRHIIRIROIHICIROOIIHCHIR(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
            this.IOIHRIORCRCCIIIORHROCCRIHIHRIR.addAll((Collection)pair.first());
            this.ROOCRIRCORHOHHCCHRCRORCIORIIRR.addAll((Collection)pair.second());
        }
    }

    @Override
    public boolean OHCOOCHRIORIROIHHCOOIRRCCHOCOC(String string) {
        return this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR(string = string.toLowerCase()) || this.HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH(string);
    }

    @Override
    public boolean HROOHCOIOIOCOHHHCIOHHOOCRHROOR(String string) {
        for (String string2 : this.CIIHOOIOIICRIOCIHRIIHROIRICICH()) {
            if (!string2.startsWith(string)) continue;
            return true;
        }
        return false;
    }

    @Override
    public boolean HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH(String string) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().HIOOCOIIROIHOIRRIIHIROOHHCRIHH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            for (String string2 : this.HROIHHRRRRRHIHOOCROCOCHHOCCOCI()) {
                if (!string2.startsWith(string)) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    @Generated
    public List<String> CIIHOOIOIICRIOCIHRIIHROIRICICH() {
        return this.IOIHRIORCRCCIIIORHROCCRIHIHRIR;
    }

    @Override
    @Generated
    public List<String> HROIHHRRRRRHIHOOCROCOCHHOCCOCI() {
        return this.ROOCRIRCORHOHHCCHRCRORCIORIIRR;
    }
}

