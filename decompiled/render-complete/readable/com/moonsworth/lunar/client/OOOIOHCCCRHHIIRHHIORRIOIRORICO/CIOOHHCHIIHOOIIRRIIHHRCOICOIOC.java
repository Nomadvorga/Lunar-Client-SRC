/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.Deque;
import java.util.Map;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    final private static boolean ORICCIIRRHHROHOORRRHHCIOCCCIIR = false;
    final private static boolean OHCCOIRCRIRCHOOOCCCHRCRIIOCRRI = false;
    final private static boolean RIIRHCCOHOICRROHHRHRRCICICICOH = false;
    protected final Deque<Class<? extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>> CHHCRORICCCCOOROORHROHCOIOHIHI = null;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
        if (com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC) {
            throw new IllegalAccessError("DebuggingEventBus is being used in production environment!");
        }
    }

    public Object2IntMap<String> HRCCCRHOOHHIRRCRHIOIORORHCRHHH() {
        Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
        for (Map.Entry entry : this.COIRIOOCCIHHHCORHRIRRCRIRRICRR.entrySet()) {
            int n = ((ICOIIRIRRICCHHCCHRIHCHIROCOOHO[])entry.getValue()).length;
            if (n <= 1) continue;
            object2IntOpenHashMap.put((Object)this.RRHICHRIRRRCORIIIOICHIOIROCCRO((Class)entry.getKey()), n);
        }
        return object2IntOpenHashMap;
    }

    @Override
    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.CCICRHHRIORRRIICHIOIOHCIIICOHR.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    protected void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Class<? extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> clazz) {
        super.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(clazz);
    }

    @Override
    protected void ICCIRIHOICCOORCIHRIHIOCOOROHOI() {
        super.ICCIRIHOICCOORCIHRIHIOCOOROHOI();
    }

    @Override
    protected void OIHOIRCCRHOIIIRICRRRRCHOHIROOC() {
        if (this.CCICRHHRIORRRIICHIOIOHCIIICOHR.isEmpty()) {
            return;
        }
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.CCICRHHRIORRRIICHIOIOHCIIICOHR) {
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOIHHHORRROHCRHICCIRIHCOHOCCCR()) {
                this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIIOOOHRHIORIOHCIROICORICICCIH(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCOHOHHOORIICIHOICHORCHOHORHOR(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.priority());
                continue;
            }
            this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIIOOOHRHIORIOHCIROICORICICCIH(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCOHOHHOORIICIHOICHORCHOHORHOR());
        }
        this.CCICRHHRIORRRIICHIOIOHCIIICOHR.clear();
    }

    private String RRHICHRIRRRCORIIIOICHIOIROCCRO(Class<?> clazz) {
        String string = clazz.getSimpleName();
        int n = string.length();
        if (n <= 8 || !string.contains("Event")) {
            String string2 = clazz.getName();
            int n2 = string2.lastIndexOf(46);
            if (n2 != -1 && string2.length() - n2 >= 8) {
                return string2.substring(n2 + 1);
            }
            return string2;
        }
        return string;
    }
}

