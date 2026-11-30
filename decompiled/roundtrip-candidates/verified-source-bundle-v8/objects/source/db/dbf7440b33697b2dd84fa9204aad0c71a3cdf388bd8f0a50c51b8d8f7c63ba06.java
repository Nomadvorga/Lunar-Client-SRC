/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.IOOIRIRICCIHRCHRIRIROHIRHICROH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    @NotNull
    private static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRRCOIIRIICIOCOOHOHHCROHRROOHH = new com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    private final Map<String, List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>> COOHOCHRCCOORCHRIOCOIOHORCOOIO = new ConcurrentHashMap<String, List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>>();
    private final ICOIIRIRRICCHHCCHRIHCHIROCOOHO ORCCOOHIOCRIHIOCOHRCCIRICCCIOO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.hasModule("optifine") ? this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class) : null;
    private volatile boolean RCRIRIOROOOCHHOHCHROOOHHRIHICO = false;

    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.hasModule("sodium")) {
            this.handle(HHIICHROIRHHCIRCIIOCOOHICCRIOC.class, hHIICHROIRHHCIRCIIOCOOHICCRIOC -> {
                if (this.RCRIRIOROOOCHHOHCHROOOHHRIHICO) {
                    com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
                    this.RCRIRIOROOOCHHOHCHROOOHHRIHICO = false;
                    if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII() != null && (iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getLevelRenderer()) != null) {
                        iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$reloadChunks();
                    }
                }
            });
        }
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            return;
        }
        IOOIRIRICCIHRCHRIRIROHIRHICROH.HRIOHIIRHHRHHCRORHHIIIICCRRICC(() -> {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = IRRCOIIRIICIOCOOHOHHCROHRROOHH;
            IRRCOIIRIICIOCOOHOHHCROHRROOHH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 instanceof com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2;
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.OIHOHRRORIIORHIOROIRHHOCCIIOIO());
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.OIHOHRRORIIORHIOROIRHHOCCIIOIO().clear();
            }
        });
    }

    @Override
    protected void onDisable() {
        if (!this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.isEmpty()) {
            HashSet<String> hashSet = new HashSet<String>(this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.keySet());
            this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.clear();
            this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(hashSet);
        }
    }

    public void HHIICHROIRHHCIRCIIOCOOHICCRIOC(Set<? extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> set) {
        HashSet<String> hashSet = new HashSet<String>();
        block0: for (String string : this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.keySet()) {
            List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list = this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.get(string);
            for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : list) {
                if (!set.contains(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO)) continue;
                hashSet.add(string);
                continue block0;
            }
        }
        if (!hashSet.isEmpty()) {
            IRRCOIIRIICIOCOOHOHHCROHRROOHH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(hashSet);
            this.RCRIRIOROOOCHHOHCHROOOHHRIHICO = true;
        }
    }

    public void ORROHRHIOROOIIHROCIOOIIHHRICOO() {
        if (!this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.isEmpty()) {
            IRRCOIIRIICIOCOOHOHHCROHRROOHH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.keySet());
            this.RCRIRIOROOOCHHOHCHROOOHHRIHICO = true;
        }
    }

    public void HRCICCIHHCRCROOIHHCIIHRHOIHOOI(Set<String> set) {
        if (!set.isEmpty()) {
            IRRCOIIRIICIOCOOHOHHCROHRROOHH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(set);
            this.RCRIRIOROOOCHHOHCHROOOHHRIHICO = true;
        }
    }

    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, Supplier<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> supplier) {
        List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list = this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.get(string);
        if (list != null && !list.isEmpty()) {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = supplier.get();
            for (int i = list.size() - 1; i >= 0; --i) {
                list.get(i).process(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            }
        }
    }

    public boolean RHICCRHRHIHRORCHIHRIOHOOHOCHIH(String string) {
        List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list = this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.get(string);
        return list != null && !list.isEmpty();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, boolean bl) {
        List list = this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.computeIfAbsent(string2 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHIOCRRCHRHRCCIHORIOHIIICRIICH(string2), string -> new CopyOnWriteArrayList());
        if (!list.contains(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO)) {
            list.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
            if (bl) {
                this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(Set.of(string2));
            }
        }
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, boolean bl) {
        List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list = this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.get(string = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHIOCRRCHRHRCCIHORIOHIIICRIICH(string));
        if (list != null) {
            boolean bl2;
            boolean bl3 = bl2 = list.remove(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) && bl;
            if (list.isEmpty()) {
                this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.remove(string);
            }
            if (bl2) {
                this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(Set.of(string));
            }
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, boolean bl) {
        HashSet<String> hashSet = new HashSet<String>();
        Iterator<Map.Entry<String, List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>>> iterator = this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>> entry = iterator.next();
            String string = entry.getKey();
            List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list = entry.getValue();
            if (list == null || !list.remove(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO)) continue;
            if (bl) {
                hashSet.add(string);
            }
            if (!list.isEmpty()) continue;
            iterator.remove();
        }
        if (!hashSet.isEmpty()) {
            this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(hashSet);
        }
    }

    public void OCOIRIOIHHHOOIRICRIOCRORIIOROI(String string, boolean bl) {
        List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list = this.COOHOCHRCCOORCHRIOCOIOHORCOOIO.remove(string = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHIOCRRCHRHRCCIHORIOHIIICRIICH(string));
        if (list != null) {
            boolean bl2 = bl && !list.isEmpty();
            list.clear();
            if (bl2) {
                this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(Set.of(string));
            }
        }
    }

    public Optional<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> IIORHRROROIOCHHRHRHCHCRCCIOCOR() {
        if (this.ORCCOOHIOCRIHIOCOHRCCIRICCCIOO == null || !this.ORCCOOHIOCRIHIOCOHRCCIRICCCIOO.CRCHHHHHHOCOIHHOIOCOIIIRHCRRCI()) {
            return Optional.empty();
        }
        return Optional.of(this.ORCCOOHIOCRIHIOCOHRCCIRICCCIOO);
    }

    public static String RHIOCRRCHRHRCCIHORIOHIIICRIICH(String object) {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION == 0) {
            int n = ((String)object).indexOf(":");
            if (n != -1) {
                object = ((String)object).substring(n + 1);
            }
            object = ((String)object).replace("blocks/", "");
            object = ((String)object).replace("block/", "");
            object = ((String)object).replace("items/", "");
            object = ((String)object).replace("item/", "");
            return object;
        }
        if (!((String)object).contains(":")) {
            object = "minecraft:" + (String)object;
        }
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 5) {
            object = ((String)object).replace("minecraft:blocks/", "minecraft:block/");
            object = ((String)object).replace("minecraft:items/", "minecraft:item/");
        } else {
            object = ((String)object).replace("minecraft:block/", "minecraft:blocks/");
            object = ((String)object).replace("minecraft:item/", "minecraft:items/");
        }
        return object;
    }

    static {
    }
}

