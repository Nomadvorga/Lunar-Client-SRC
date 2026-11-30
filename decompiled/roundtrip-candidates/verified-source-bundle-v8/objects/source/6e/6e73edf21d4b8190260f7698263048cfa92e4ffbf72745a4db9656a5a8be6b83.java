/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Type;
import java.lang.runtime.ObjectMethods;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements JsonDeserializer<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOOIOHCCCRHHIIRHHIORRIOIRORICO(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (!(jsonElement instanceof JsonObject)) {
            throw new JsonParseException(jsonElement.toString());
        }
        JsonObject jsonObject = (JsonObject)jsonElement;
        LinkedHashSet<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> linkedHashSet = new LinkedHashSet<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            linkedHashSet.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(entry.getKey(), entry.getValue()));
        }
        this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(linkedHashSet);
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(linkedHashSet);
    }

    private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, JsonElement jsonElement) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORRRHIHHIHCOHCROIHCOCIOHOCIRCI();
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COOIRRORHICRCRORHIIOORCRRCHRHC(string);
        if (!(jsonElement instanceof JsonObject)) {
            throw new JsonParseException(jsonElement.toString());
        }
        JsonObject jsonObject = (JsonObject)jsonElement;
        JsonElement jsonElement2 = jsonObject.get("command");
        if (!(jsonElement2 instanceof JsonPrimitive)) {
            throw new JsonParseException(jsonElement2.toString());
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive)jsonElement2;
        if (!jsonPrimitive.isString()) {
            throw new JsonParseException("command is not a string");
        }
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOCHRCHHIOOHICCOICIHIHOHRRCOR(jsonPrimitive.getAsString());
        JsonElement jsonElement3 = jsonObject.get("allowsArguments");
        if (jsonElement3 != null) {
            JsonElement jsonElement4;
            if (!(jsonElement3 instanceof JsonPrimitive)) {
                throw new JsonParseException(jsonElement3.toString());
            }
            JsonPrimitive jsonPrimitive2 = (JsonPrimitive)jsonElement3;
            if (!jsonPrimitive2.isBoolean()) {
                throw new JsonParseException("allowsArguments is not a boolean");
            }
            boolean bl = jsonPrimitive2.getAsBoolean();
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCOROHICRRICCICCIIOIIORRRIRHIC(bl);
            boolean bl2 = false;
            JsonElement jsonElement5 = jsonObject.get("anySubCommand");
            if (jsonElement5 != null) {
                if (!(jsonElement5 instanceof JsonPrimitive)) {
                    throw new JsonParseException(jsonElement5.toString());
                }
                jsonElement4 = (JsonPrimitive)jsonElement5;
                if (!((JsonPrimitive)jsonElement4).isBoolean()) {
                    throw new JsonParseException("anySubCommands is not a boolean");
                }
                bl2 = ((JsonPrimitive)jsonElement4).getAsBoolean();
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCCOHCROCRROOOCRIROCOOHORHOHII(bl2);
            }
            if (bl && !bl2) {
                jsonElement4 = jsonObject.get("subCommands");
                if (jsonElement4 == null) {
                    throw new JsonParseException("subCommands is null while anySubCommands is false");
                }
                if (!(jsonElement4 instanceof JsonObject)) {
                    throw new JsonParseException(jsonElement4.toString());
                }
                JsonObject jsonObject2 = (JsonObject)jsonElement4;
                LinkedHashSet<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> linkedHashSet = new LinkedHashSet<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
                for (Map.Entry<String, JsonElement> entry : jsonObject2.entrySet()) {
                    linkedHashSet.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(entry.getKey(), entry.getValue()));
                }
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO(linkedHashSet);
            } else {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO(new LinkedHashSet<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>());
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC(new LinkedHashSet<String>());
            }
        }
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHCOICCCCHHROHRHIHRORIRHIRRCC();
    }

    private void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> set) {
        for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : set) {
            this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    private void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCHIRRRCCHHHHICIORRRCORORIICIR() || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCICHHICROOCIIOOIOCCOHROHRCIC()) {
            return;
        }
        for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCRCCCCIIRHRRHCHHHHROOOCCCCRR()) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2);
        }
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(jsonElement, type, jsonDeserializationContext);
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OCHCOOHCOHHIICICRHCRCIIIRHRIRC;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> set) {
            super();
            this.OCHCOOHCOHHIICICRHCRCIIIRHRIRC = set;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "commands", "OCHCOOHCOHHIICICRHCRCIIIRHRIRC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "commands", "OCHCOOHCOHHIICICRHCRCIIIRHRIRC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "commands", "OCHCOOHCOHHIICICRHCRCIIIRHRIRC"}, this, object);
        }

        public Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> RORCRRORHIIOOHOCRICRCCORRIRRRI() {
            return this.OCHCOOHCOHHIICICRHCRCIIIRHRIRC;
        }
    }
}

