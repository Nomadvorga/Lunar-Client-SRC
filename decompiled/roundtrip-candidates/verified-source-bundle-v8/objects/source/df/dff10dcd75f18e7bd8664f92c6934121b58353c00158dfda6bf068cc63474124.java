/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC
implements JsonDeserializer<OCOCOCCRHCHOHCCHOROCHRHOIIIIRR> {
    private CRHICOOOCRHRIIHHOHHCRHICHIHROC COCOOHHICOCOHIHRCIOORIRICCIHHC = null;
    private RRHICHRIRRRCORIIIOICHIOIROCCRO CIHORICRCHHRROIHORRCCIOHIROOHI = null;
    private RRHICHRIRRRCORIIIOICHIOIROCCRO HROIHIRCIHHHCRIRCCHCHIRRHCIHRI = null;
    private RRHICHRIRRRCORIIIOICHIOIROCCRO IIHCRHRHCICOROHIIICIOICCHIICHR = null;
    private RRHICHRIRRRCORIIIOICHIOIROCCRO CCCRROOHIHRRCCCRHIRIRCROCCOOOH = null;
    private RRHICHRIRRRCORIIIOICHIOIROCCRO OHCIHCHIROHOIROCCHCOHCCIHRHIIH = null;

    public OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR ROHRORIOICHORHHHCRCIIRRHCCCOIR(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        JsonObject jsonObject;
        Object illegalArgumentException;
        Object object5;
        JsonObject jsonObject2 = jsonElement.getAsJsonObject();
        this.COCOOHHICOCOHIHRCIOORIRICCIHHC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHCRCHCRHOOCIHOHCHIHCHICCCOOC().OCHCCHRHIHCRHHRRRRIOCRIORHHORC();
        JsonObject jsonObject3 = jsonObject2.getAsJsonObject("catacombs");
        JsonObject jsonObject4 = jsonObject3.getAsJsonObject("basic");
        String string = jsonObject4.get("finalPattern").getAsString();
        JsonObject jsonObject5 = jsonObject4.getAsJsonObject("bloodOpen");
        JsonObject jsonObject6 = jsonObject4.getAsJsonObject("bloodClear");
        this.CIHORICRCHHRROIHORRCCIOHIROOHI = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(jsonObject5, string);
        this.HROIHIRCIHHHCRIRCCHCHIRRHCIHRI = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(jsonObject6, string);
        HashMap<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, List<RRHICHRIRRRCORIIIOICHIOIROCCRO>> hashMap = new HashMap<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, List<RRHICHRIRRRCORIIIOICHIOIROCCRO>>();
        for (Map.Entry<String, JsonElement> object72 : jsonObject3.entrySet()) {
            try {
                object5 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.valueOf(object72.getKey());
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                continue;
            }
            illegalArgumentException = new ArrayList();
            jsonObject = object72.getValue().getAsJsonObject();
            object4 = jsonObject.get("bossName").getAsString();
            object3 = NamedTextColor.NAMES.valueOrThrow(jsonObject.get("color").getAsString());
            JsonArray jsonArray = jsonObject.getAsJsonArray("uniqueSplits");
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((String)object4, (NamedTextColor)object3, (List<RRHICHRIRRRCORIIIOICHIOIROCCRO>)illegalArgumentException);
            Iterator<JsonElement> iterator = jsonArray.iterator();
            while (iterator.hasNext()) {
                object2 = iterator.next();
                object = object2.getAsJsonObject();
                illegalArgumentException.add(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((JsonObject)object, string));
            }
            hashMap.put((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)((Object)object5), (List<RRHICHRIRRRCORIIIOICHIOIROCCRO>)illegalArgumentException);
        }
        JsonObject jsonObject7 = jsonObject2.getAsJsonObject("kuudra");
        JsonObject jsonObject8 = jsonObject7.getAsJsonObject("basic");
        object5 = jsonObject8.get("finalPattern").getAsString();
        illegalArgumentException = jsonObject8.getAsJsonObject("supplies");
        jsonObject = jsonObject8.getAsJsonObject("build");
        object4 = jsonObject8.getAsJsonObject("stun");
        this.IIHCRHRHCICOROHIIICIOICCHIICHR = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((JsonObject)illegalArgumentException, (String)object5);
        this.CCCRROOHIHRRCCCRHIRIRCROCCOOOH = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(jsonObject, (String)object5);
        this.OHCIHCHIROHOIROCCHCOHCCIHRHIIH = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((JsonObject)object4, (String)object5);
        object3 = new HashMap();
        for (Map.Entry entry : jsonObject7.entrySet()) {
            try {
                object2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.valueOf((String)entry.getKey());
            }
            catch (IllegalArgumentException illegalArgumentException3) {
                continue;
            }
            object = new ArrayList();
            JsonArray jsonArray = ((JsonElement)entry.getValue()).getAsJsonObject().getAsJsonArray("uniqueSplits");
            this.RHOOCIRCIOICHIOOOCHOIHRRROIIOC((List<RRHICHRIRRRCORIIIOICHIOIROCCRO>)object);
            for (JsonElement jsonElement2 : jsonArray) {
                JsonObject jsonObject9 = jsonElement2.getAsJsonObject();
                object.add(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(jsonObject9, (String)object5));
            }
            object3.put(object2, object);
        }
        return new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(hashMap, (Map<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, List<RRHICHRIRRRCORIIIOICHIOIROCCRO>>)object3);
    }

    private RRHICHRIRRRCORIIIOICHIOIROCCRO HRIIORRRCCIIHRRIOHOHHIHROCIOHI(JsonObject jsonObject, String string) {
        String string2;
        if (jsonObject.has("name")) {
            string2 = jsonObject.get("name").getAsString();
        } else if (jsonObject.has("translatableName")) {
            string2 = this.COCOOHHICOCOHIHRCIOORIRICCIHHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject.get("translatableName").getAsString(), new Object[0]);
        } else {
            throw new JsonParseException("Timer has no name or translatable name");
        }
        NamedTextColor namedTextColor = NamedTextColor.NAMES.valueOrThrow(jsonObject.get("color").getAsString());
        TextComponent textComponent = (TextComponent)Component.text(string2).color(namedTextColor);
        if (jsonObject.has("final") && jsonObject.get("final").getAsBoolean()) {
            return new RRHICHRIRRRCORIIIOICHIOIROCCRO(textComponent, string);
        }
        String string3 = jsonObject.get("pattern").getAsString();
        return new RRHICHRIRRRCORIIIOICHIOIROCCRO(textComponent, string3);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, NamedTextColor namedTextColor, List<RRHICHRIRRRCORIIIOICHIOIROCCRO> list) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, (TextComponent)Component.text(this.COCOOHHICOCOHIHRCIOORIRICCIHHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("bossEntry", string)).color(namedTextColor), list);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, TextComponent textComponent, List<RRHICHRIRRRCORIIIOICHIOIROCCRO> list) {
        list.add(new RRHICHRIRRRCORIIIOICHIOIROCCRO(this.CIHORICRCHHRROIHORRCCIOHIROOHI));
        list.add(new RRHICHRIRRRCORIIIOICHIOIROCCRO(this.HROIHIRCIHHHCRIRCCHCHIRRHCIHRI));
        list.add(new RRHICHRIRRRCORIIIOICHIOIROCCRO(textComponent, "\\[BOSS\\] " + string + ": .*"));
    }

    private void RHOOCIRCIOICHIOOOCHOIHRRROIIOC(List<RRHICHRIRRRCORIIIOICHIOIROCCRO> list) {
        list.add(new RRHICHRIRRRCORIIIOICHIOIROCCRO(this.IIHCRHRHCICOROHIIICIOICCHIICHR));
        list.add(new RRHICHRIRRRCORIIIOICHIOIROCCRO(this.CCCRROOHIHRRCCCRHIRIRCROCCOOOH));
        list.add(new RRHICHRIRRRCORIIIOICHIOIROCCRO(this.OHCIHCHIROHOIROCCHCOHCCIHRHIIH));
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.ROHRORIOICHORHHHCRCIIRRHCCCOIR(jsonElement, type, jsonDeserializationContext);
    }
}

