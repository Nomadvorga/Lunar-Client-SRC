/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.joml.Vector3i
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Type;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.joml.Vector3i;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR {
    public Map<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> RCHCHCRHRHIHROORIOOIOOCOIRRRCH;
    public Map<String, Map<CRRRHIIOROHIIOHRHHHRHOHIHCROHC, Set<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>>> CRHRRRICHHCCOROHIOHRRRCHIRIIIR;

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR() {
        super();
    }

    public static enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        COAL(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOCCCHCIRCORHRCCHCCORIICCROIRO().HCHRHHOCIOCHRHHIRROOOHHIRIRRCH(), new Vector3i(20, 61, 10), "COAL_BLOCK"),
        GOLD(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOCCCHCIRCORHRCCHCCORIICCROIRO().HRHROIROHIRROIHRRIOOCCHRRIHCOI(), new Vector3i(20, 61, 15), "GOLD_BLOCK"),
        QUARTZ(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOCCCHCIRCORHRCCHCCORIICCROIRO().HIOCRRIORICRIOOHCIRRCHRIRIORHH(), new Vector3i(20, 61, 20), "QUARTZ_BLOCK"),
        TERRACOTTA(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOCCCHCIRCORHRCCHCCORIICCROIRO().OOHHIOOCRIHRIHOOHRCOIIRHHRIHRH(), new Vector3i(10, 61, 10), "HARDENED_CLAY"),
        EMERALD(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOCCCHCIRCORHRCCHCCORIICCROIRO().CCOHORHRRORCRICRRHCOOCIOCORCCC(), new Vector3i(10, 61, 15), "EMERALD_BLOCK"),
        DIAMOND(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOCCCHCIRCORHRCCHCCORIICCROIRO().CRRHHIRIICCOHIHHHROOCCORRHHHRC(), new Vector3i(10, 61, 20), "DIAMOND_BLOCK"),
        WATER(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOCCCHCIRCORHRCCHCCORIICCROIRO().HIRORCRIIHIOCHHHOCHHICRROICCHH(), new Vector3i(15, 60, 5), "WATER");

        private final com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC block;
        private final Vector3i relativePos;
        private final String id;

        public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC byId(String string) {
            for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.values()) {
                if (!cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.id.equals(string)) continue;
                return cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
            }
            return null;
        }

        @Generated
        public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getBlock() {
            return this.block;
        }

        @Generated
        public Vector3i getRelativePos() {
            return this.relativePos;
        }

        @Generated
        public String getId() {
            return this.id;
        }

        @Generated
        private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Vector3i vector3i, String string2) {
            this.block = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            this.relativePos = vector3i;
            this.id = string2;
        }

        static {
        }
    }

    public static enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        PURPLE(Component.text("Purple").color(NamedTextColor.LIGHT_PURPLE), new Vector3i(16, 57, 19), "PURPLE_WOOL"),
        ORANGE(Component.text("Orange").color(NamedTextColor.GOLD), new Vector3i(16, 57, 18), "ORANGE_WOOL"),
        BLUE(Component.text("Blue").color(NamedTextColor.BLUE), new Vector3i(16, 57, 17), "BLUE_WOOL"),
        GREEN(Component.text("Green").color(NamedTextColor.GREEN), new Vector3i(16, 57, 16), "LIME_WOOL"),
        RED(Component.text("Red").color(NamedTextColor.RED), new Vector3i(16, 57, 15), "RED_WOOL");

        private final Component pretty;
        private final Vector3i relativePos;
        private final String serializedName;

        private static CRRRHIIOROHIIOHRHHHRHOHIHCROHC bySerializedName(String string) {
            for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
                if (!cRRRHIIOROHIIOHRHHHRHOHIHCROHC.serializedName.equals(string)) continue;
                return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
            }
            return null;
        }

        @Generated
        public Component getPretty() {
            return this.pretty;
        }

        @Generated
        public Vector3i getRelativePos() {
            return this.relativePos;
        }

        @Generated
        public String getSerializedName() {
            return this.serializedName;
        }

        @Generated
        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Component component, Vector3i vector3i, String string2) {
            this.pretty = component;
            this.relativePos = vector3i;
            this.serializedName = string2;
        }

        static {
        }
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    implements JsonDeserializer<OCOCOCCRHCHOHCCHOROCHRHOIIIIRR> {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR COOCOOOHIOOOOCHRIRIRORHOHIOCHR(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR = new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR();
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            JsonObject jsonObject2 = jsonObject.get("fast").getAsJsonObject();
            JsonObject jsonObject3 = jsonObject.get("normal").getAsJsonObject();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.RCHCHCRHRHIHROORIOOIOOCOIRRRCH = this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(jsonObject2);
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CRHRRRICHHCCOROHIOHRRRCHIRIIIR = this.RHRIIIOICIOOICOHOIHHIIRORHORIR(jsonObject3);
            return oCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
        }

        private Map<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> COOCOOOHIOOOOCHRIRIRORHOHIOCHR(JsonObject jsonObject) {
            HashMap<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> hashMap = new HashMap<String, List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>>();
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                JsonArray jsonArray = entry.getValue().getAsJsonArray();
                ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
                for (JsonElement jsonElement : jsonArray) {
                    arrayList.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonElement.getAsJsonObject(), true));
                }
                hashMap.put(entry.getKey(), arrayList);
            }
            return hashMap;
        }

        private Map<String, Map<CRRRHIIOROHIIOHRHHHRHOHIHCROHC, Set<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>>> RHRIIIOICIOOICOHOIHHIIRORHORIR(JsonObject jsonObject) {
            HashMap<String, Map<CRRRHIIOROHIIOHRHHHRHOHIHCROHC, Set<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>>> hashMap = new HashMap<String, Map<CRRRHIIOROHIIOHRHHHRHOHIHCROHC, Set<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>>>();
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                HashMap hashMap2 = new HashMap();
                for (Map.Entry<String, JsonElement> entry2 : entry.getValue().getAsJsonObject().entrySet()) {
                    JsonArray jsonArray = entry2.getValue().getAsJsonArray();
                    HashSet<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> hashSet = new HashSet<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
                    for (JsonElement jsonElement : jsonArray) {
                        hashSet.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonElement.getAsJsonObject(), false));
                    }
                    hashMap2.put(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.bySerializedName(entry2.getKey()), hashSet);
                }
                hashMap.put(entry.getKey(), hashMap2);
            }
            return hashMap;
        }

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, boolean bl) {
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.byId(jsonObject.get("a").getAsString());
            int n = bl ? jsonObject.get("b").getAsInt() : -1;
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = bl ? CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.FLIP : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.byId(jsonObject.get("b").getAsString());
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }

        @Override
        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(jsonElement, type, jsonDeserializationContext);
        }
    }

    public static final class com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final int HHHCOCHHOHOIOCHIRHROCOIRHHIICR;
        private final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC COCHIIOHIOHOCOCIHIRHHIOOIRHHII;
        private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCHIRHCHOOCRHICICOHOHRCOOCHOOO;

        public com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            super();
            this.HHHCOCHHOHOIOCHIRHROCOIRHHIICR = n;
            this.COCHIIOHIOHOCOCIHIRHHIOOIRHHII = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
            this.CCHIRHCHOOCRHICICOHOHRCOOCHOOO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "time;block;type", "HHHCOCHHOHOIOCHIRHROCOIRHHIICR", "COCHIIOHIOHOCOCIHIRHHIOOIRHHII", "CCHIRHCHOOCRHICICOHOHRCOOCHOOO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "time;block;type", "HHHCOCHHOHOIOCHIRHROCOIRHHIICR", "COCHIIOHIOHOCOCIHIRHHIOOIRHHII", "CCHIRHCHOOCRHICICOHOHRCOOCHOOO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "time;block;type", "HHHCOCHHOHOIOCHIRHROCOIRHHIICR", "COCHIIOHIOHOCOCIHIRHHIOOIRHHII", "CCHIRHCHOOCRHICICOHOHRCOOCHOOO"}, this, object);
        }

        public int IHRHHICCOHICIOOIIHRCRRRIOOIROC() {
            return this.HHHCOCHHOHOIOCHIRHROCOIRHHIICR;
        }

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IRCICRHRHRHHCHIHCHRRHHRRCRCICO() {
            return this.COCHIIOHIOHOCOCIHIRHHIOOIRHHII;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHCORIICIRIIHOHOHIHRRROIHHCIOR() {
            return this.CCHIRHCHOOCRHICICOHOHRCOOCHOOO;
        }

        public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
            FLIP("FLIP"),
            UP("UP"),
            DOWN("DOWN");

            private final String id;

            private static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC byId(String string) {
                for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
                    if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.id.equals(string)) continue;
                    return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
                }
                return null;
            }

            @Generated
            public String getId() {
                return this.id;
            }

            @Generated
            private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2) {
                this.id = string2;
            }

            static {
            }
        }
    }
}

