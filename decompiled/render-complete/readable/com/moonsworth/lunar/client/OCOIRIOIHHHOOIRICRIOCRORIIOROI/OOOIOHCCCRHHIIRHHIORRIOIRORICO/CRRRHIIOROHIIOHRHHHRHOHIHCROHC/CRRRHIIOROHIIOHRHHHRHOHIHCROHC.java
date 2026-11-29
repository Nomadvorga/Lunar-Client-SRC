/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.apache.commons.io.IOUtils;
import org.jgrapht.alg.cycle.CycleDetector;
import org.jgrapht.graph.DefaultDirectedGraph;
import org.jgrapht.traverse.TopologicalOrderIterator;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    static final private HHHIHHHCCHIORIOORIHOICHOORCOOR ORHOIRIRCOHOHIIOOIRCHRHHOIHCRH = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "cosmetics/compat.json");
    private Map<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HRORRICHRORRROIIHROIICCHIHOIHC = new HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public Optional<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> RHOCRRRCRHIOCOHRHRHCRHOIRHCICH(String string) {
        return Optional.ofNullable(this.HRORRICHRORRROIIHROIICCHIHOIHC.get(string));
    }

    @Override
    public void close() {
    }

    @Override
    public void init() {
        this.HRORRICHRORRROIIHROIICCHIHOIHC.clear();
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getResourceManager();
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"Loading cosmetic compatibility json", new Object[0]);
        try {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.bridge$getResource(ORHOIRIRCOHOHIIOOIRCHRHHOIHCRH);
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)("Could not find cosmetic compatibility json file: " + String.valueOf(ORHOIRIRCOHOHIIOOIRCHRHHOIHCRH)), new Object[0]);
                return;
            }
            JsonObject jsonObject = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson(IOUtils.toString((InputStream)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getInputStream()), JsonObject.class);
            DefaultDirectedGraph<JsonObject, ICOIIRIRRICCHHCCHRIHCHIROCOOHO> defaultDirectedGraph = this.HHRORCOIORCORROCIRORIIOROOCOHC(jsonObject);
            CycleDetector<JsonObject, ICOIIRIRRICCHHCCHRIHCHIROCOOHO> cycleDetector = new CycleDetector<JsonObject, ICOIIRIRRICCHHCCHRIHCHIROCOOHO>(defaultDirectedGraph);
            if (cycleDetector.detectCycles()) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Invalid parenting cycle in compatibility presets", new Object[0]);
                Set<JsonObject> set = cycleDetector.findCycles();
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Following compatibility presets are in a cycle", new Object[0]);
                set.forEach(System.out::println);
                return;
            }
            TopologicalOrderIterator<JsonObject, ICOIIRIRRICCHHCCHRIHCHIROCOOHO> topologicalOrderIterator = new TopologicalOrderIterator<JsonObject, ICOIIRIRRICCHHCCHRIHCHIROCOOHO>(defaultDirectedGraph);
            HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> hashMap = new HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
            while (topologicalOrderIterator.hasNext()) {
                JsonElement jsonElement2;
                JsonElement jsonElement3;
                JsonObject jsonObject2 = topologicalOrderIterator.next();
                ArrayList arrayList = new ArrayList(defaultDirectedGraph.incomingEdgesOf(jsonObject2));
                String string2 = jsonObject2.get("name").getAsString();
                HashSet<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> hashSet = new HashSet<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
                HashSet<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> hashSet2 = new HashSet<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
                HashSet<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> hashSet3 = new HashSet<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
                HashSet<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> hashSet4 = new HashSet<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = null;
                if (arrayList.size() == 1) {
                    jsonElement3 = ((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)arrayList.get(0)).IIOOICOHCRICOCICCCCHRCOORIICOO();
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)hashMap.get(((JsonObject)jsonElement3).get("name").getAsString());
                    hashSet.addAll(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.CICCCRIOCOHIRHCHRRIORCCOIRRRCI());
                    hashSet2.addAll(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.CRRHHRROHORRRHHHORORIHRROOIHRC());
                }
                if ((jsonElement2 = jsonObject2.get("incompatible")) instanceof JsonArray) {
                    jsonElement3 = (JsonArray)jsonElement2;
                    jsonElement3.forEach(jsonElement -> {
                        Set<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> set3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HIRHRIRCRRCOCHHIHIRCIHHOOCIHRI(jsonElement.getAsString()).HHOCHOHHOOCHIIIOCOHRCRHHCCCOIH();
                        hashSet3.addAll(set3);
                        hashSet2.removeAll(set3);
                    });
                }
                if ((jsonElement2 = jsonObject2.get("compatible")) instanceof JsonArray) {
                    jsonElement3 = (JsonArray)jsonElement2;
                    jsonElement3.forEach(jsonElement -> {
                        Set<com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> set3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HIRHRIRCRRCOCHHIHIRCIHHOOCIHRI(jsonElement.getAsString()).HHOCHOHHOOCHIIIOCOHRCRHHCCCOIH();
                        hashSet4.addAll(set3);
                        hashSet.removeAll(set3);
                    });
                }
                hashSet4.addAll(hashSet2);
                hashSet3.addAll(hashSet);
                hashMap.put(string2, new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string2, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2, hashSet4, hashSet3));
            }
            hashMap.forEach((string, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) -> this.HRORRICHRORRROIIHROIICCHIHOIHC.put((String)string, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IROOIICHHICICICRRHRHRHIICRCRRH()));
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"Compiled cosmetic compatability presets", new Object[0]);
        }
        catch (IOException iOException) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Could not find cosmetic compatibility json file", new Object[0]);
        }
    }

    private DefaultDirectedGraph<JsonObject, ICOIIRIRRICCHHCCHRIHCHIROCOOHO> HHRORCOIORCORROCIRORIIOROOCOHC(JsonObject jsonObject) {
        DefaultDirectedGraph<JsonObject, ICOIIRIRRICCHHCCHRIHCHIROCOOHO> defaultDirectedGraph = new DefaultDirectedGraph<JsonObject, ICOIIRIRRICCHHCCHRIHCHIROCOOHO>(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class);
        HashMap hashMap = new HashMap();
        JsonElement jsonElement2 = jsonObject.get("presets");
        if (jsonElement2 instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray)jsonElement2;
            jsonArray.forEach(jsonElement -> {
                JsonObject jsonObject;
                if (jsonElement instanceof JsonObject && (jsonObject = (JsonObject)jsonElement).has("name")) {
                    hashMap.put(jsonObject.get("name").getAsString(), jsonObject);
                    defaultDirectedGraph.addVertex(jsonObject);
                }
            });
            for (JsonElement jsonElement3 : jsonArray) {
                JsonObject jsonObject2;
                if (!(jsonElement3 instanceof JsonObject) || !(jsonObject2 = (JsonObject)jsonElement3).has("parent")) continue;
                String string = jsonObject2.get("parent").getAsString();
                if (hashMap.containsKey(string)) {
                    defaultDirectedGraph.addEdge((JsonObject)hashMap.get(string), jsonObject2);
                    continue;
                }
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Could not find compatibility preset {}, referenced from {}", string, jsonObject2.get("name").getAsString());
            }
        }
        return defaultDirectedGraph;
    }

    static {
    }
}

