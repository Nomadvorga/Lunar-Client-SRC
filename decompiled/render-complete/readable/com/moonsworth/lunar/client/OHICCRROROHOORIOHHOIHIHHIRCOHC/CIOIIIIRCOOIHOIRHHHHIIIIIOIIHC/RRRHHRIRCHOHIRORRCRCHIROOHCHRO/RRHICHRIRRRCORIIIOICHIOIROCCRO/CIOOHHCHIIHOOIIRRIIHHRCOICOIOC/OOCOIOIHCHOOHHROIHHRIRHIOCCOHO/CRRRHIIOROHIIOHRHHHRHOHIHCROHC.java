/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    final private Map<String, ROHRORIOICHORHHHCRCIIRRHCCCOIR> CCHOIIIHOHIIHHHORIIOCHIHCRCICO = new HashMap<String, ROHRORIOICHORHHHCRCIIRRHCCCOIR>();
    final private Set<String> CHHICHCIOOCRHIIOHOICRRICRRIIIO = new LinkedHashSet<String>();
    final private Map<String, Set<String>> OICOCROCIIORHROOIHIHOOIIRHRHOO = new HashMap<String, Set<String>>();

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string) {
        if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCHIRRRCCHHHHICIORRRCORORIICIR() || !cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCICHHICROOCIIOOIOCCOHROHRCIC()) {
            throw new IllegalArgumentException("Tried to add a user defined subcommand to a command that does not allow it.");
        }
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOIHHCROCCIHCCIIRCHIICIORRHO().add(string);
        this.OICOCROCIIORHROOIHIHOOIIRHRHOO.put(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOIHHCROCCIHCCIIRCHIICIORRHO());
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string) {
        if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCHIRRRCCHHHHICIORRRCORORIICIR() || !cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCICHHICROOCIIOOIOCCOHROHRCIC()) {
            throw new IllegalArgumentException("Tried to remove a user defined subcommand to a command that does not allow it.");
        }
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOIHHCROCCIHCCIIRCHIICIORRHO().remove(string);
        this.OICOCROCIIORHROOIHIHOOIIRHRHOO.get(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key()).remove(string);
    }

    public void HROCRORHIRRCCOHCCICROIRCCCCIIH() {
        for (Map.Entry<String, Set<String>> entry : this.OICOCROCIIORHROOIHIHOOIIRHRHOO.entrySet()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.RHOCOHHRHCCIRCRRIROHORCIHIOHOO(entry.getKey());
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOIHHCROCCIHCCIIRCHIICIORRHO() == null) continue;
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOIHHCROCCIHCCIIRCHIICIORRHO().addAll((Collection<String>)entry.getValue());
        }
    }

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (!this.CCHOIIIHOHIIHHHORIIOCHIHCRCICO.containsKey(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key())) {
            return this.COHIRIOHIORRRIOHCOIRHRRHIOCHRC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key());
        }
        return this.CCHOIIIHOHIIHHHORIIOCHIHCRCICO.get(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key());
    }

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string) {
        if (!this.CCHOIIIHOHIIHHHORIIOCHIHCRCICO.containsKey(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key(string))) {
            return this.COHIRIOHIORRRIOHCOIRHRRHIOCHRC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key(string));
        }
        return this.CCHOIIIHOHIIHHHORIIOCHIHCRCICO.get(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key(string));
    }

    private ROHRORIOICHORHHHCRCIIRRHCCCOIR COHIRIOHIORRRIOHCOIRHRRHIOCHRC(String string) {
        if (this.CCHOIIIHOHIIHHHORIIOCHIHCRCICO.containsKey(string)) {
            return this.CCHOIIIHOHIIHHHORIIOCHIHCRCICO.get(string);
        }
        ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR = new ROHRORIOICHORHHHCRCIIRRHCCCOIR(string, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE);
        this.CCHOIIIHOHIIHHHORIIOCHIHCRCICO.put(string, rOHRORIOICHORHHHCRCIIRRHCCCOIR);
        rOHRORIOICHORHHHCRCIIRRHCCCOIR.HOICCCCOIRIRROHOIIRIICOICROOIO(true).RCOHCIHCCCHCRORRCRIIIRHRRHORIR(true).COCICIOHOOIIHHHIRCHORHIIHOHRIR(() -> {
            String string2;
            if (this.IIOOIHRRHCCCIOROIIOORCIHRIIIOI() && (string2 = this.HOIIRHRRRCHCOIHHCIOOOCCCIORIIR(string)) != null) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$sendCommand("/" + string2);
            }
        });
        return rOHRORIOICHORHHHCRCIIRRHCCCOIR;
    }

    public boolean IIOOIHRRHCCCIOROIIOORCIHRIIIOI() {
        return OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHCRCHCRHOOCIHOHCHIHCHICCCOOC().isEnabled() && OHICCRROROHOORIOHHOIHIHHIRCOHC.IICIHCHRHHOICHCHOHHRCOOOHCHRCO();
    }

    public String HOIIRHRRRCHCOIHHCIOOOCCCIORIIR(String string) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHCRCHCRHOOCIHOHCHIHCHICCCOOC().CCCCRRICOCOCIIORRCOORCRIRRRCRC().CICRRIHRIHCHOIOCRHIIIRCCRCCRHO();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            return null;
        }
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RORCRRORHIIOOHOCRICRCCORRIRRRI()) {
            String string2 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2);
            if (string2 == null) continue;
            return string2;
        }
        return null;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHOCOHHRHCCIRCRRIROHORCIHIOHOO(String string) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHCRCHCRHOOCIHOHCHIHCHICCCOOC().CCCCRRICOCOCIIORRCOORCRIRRRCRC().CICRRIHRIHCHOIOCRHIIIRCCRCCRHO();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            return null;
        }
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RORCRRORHIIOOHOCRICRCCORRIRRRI()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 == null) continue;
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3;
        }
        return null;
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        block3: {
            block4: {
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getPrettyName().equals(string)) {
                    return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
                }
                if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCHIRRRCCHHHHICIORRRCORORIICIR()) break block3;
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCICHHICROOCIIOOIOCCOHROHRCIC()) break block4;
                for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCRCCCCIIRHRRHCHHHHROOOCCCCRR()) {
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2);
                    if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 == null) continue;
                    return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3;
                }
                break block3;
            }
            if (!string.startsWith(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getPrettyName() + ":")) break block3;
            int n = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getPrettyName().length() + 1;
            String string2 = string.substring(n);
            for (String string3 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOIHHCROCCIHCCIIRCHIICIORRHO()) {
                if (!string2.equals(string3)) continue;
                return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            }
        }
        return null;
    }

    private String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        block3: {
            block4: {
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getPrettyName().equals(string)) {
                    return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getCommand();
                }
                if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCHIRRRCCHHHHICIORRRCORORIICIR()) break block3;
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCICHHICROOCIIOOIOCCOHROHRCIC()) break block4;
                for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCRCCCCIIRHRRHCHHHHROOOCCCCRR()) {
                    String string2 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2);
                    if (string2 == null) continue;
                    return string2;
                }
                break block3;
            }
            if (!string.startsWith(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getPrettyName() + ":")) break block3;
            int n = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getPrettyName().length() + 1;
            String string3 = string.substring(n);
            for (String string4 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOIHHCROCCIHCCIIRCHIICIORRHO()) {
                if (!string3.equals(string4)) continue;
                return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getCommand() + " " + string4;
            }
        }
        return null;
    }

    public void load(JsonObject jsonObject) {
        JsonElement jsonElement;
        String string;
        JsonElement jsonElement2;
        JsonObject jsonObject2 = jsonObject.getAsJsonObject();
        if (jsonObject2.has("sbCommandKeyBinds")) {
            jsonElement2 = jsonObject2.get("sbCommandKeyBinds").getAsJsonObject();
            for (Map.Entry<String, JsonElement> object : ((JsonObject)jsonElement2).entrySet()) {
                string = object.getKey();
                jsonElement = object.getValue().getAsJsonObject();
                this.COHIRIOHIORRRIOHCOIRHRRHIOCHRC(string).load((JsonObject)jsonElement);
            }
        }
        if (jsonObject2.has("sbCommandFavorites")) {
            this.CHHICHCIOOCRHIIOHOICRRICRRIIIO.clear();
            jsonElement2 = jsonObject2.getAsJsonArray("sbCommandFavorites");
            Iterator<Object> iterator = ((JsonArray)jsonElement2).iterator();
            while (iterator.hasNext()) {
                JsonElement jsonElement3 = (JsonElement)iterator.next();
                this.CHHICHCIOOCRHIIOHOICRRICRRIIIO.add(jsonElement3.getAsString());
            }
        }
        if (jsonObject2.has("sbUserDefinedSubCommands")) {
            this.OICOCROCIIORHROOIHIHOOIIRHRHOO.clear();
            jsonElement2 = jsonObject2.get("sbUserDefinedSubCommands").getAsJsonObject();
            for (Map.Entry entry : ((JsonObject)jsonElement2).entrySet()) {
                string = (String)entry.getKey();
                jsonElement = ((JsonElement)entry.getValue()).getAsJsonArray();
                LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
                Iterator<JsonElement> iterator = ((JsonArray)jsonElement).iterator();
                while (iterator.hasNext()) {
                    JsonElement jsonElement4 = iterator.next();
                    linkedHashSet.add(jsonElement4.getAsString());
                }
                this.OICOCROCIIORHROOIHIHOOIIRHRHOO.put(string, linkedHashSet);
            }
        }
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHCRCHCRHOOCIHOHCHIHCHICCCOOC().CCCCRRICOCOCIIORRCOORCRIRRRCRC().CICRRIHRIHCHOIOCRHIIIRCCRCCRHO();
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RORCRRORHIIOOHOCRICRCCORRIRRRI().isEmpty()) {
            return;
        }
        JsonObject jsonObject2 = new JsonObject();
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC object2 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RORCRRORHIIOOHOCRICRCCORRIRRRI()) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object2, jsonObject2);
        }
        jsonObject.add("sbCommandKeyBinds", jsonObject2);
        JsonArray jsonArray = new JsonArray();
        for (String string : this.CHHICHCIOOCRHIIOHOICRRICRRIIIO) {
            jsonArray.add(new JsonPrimitive(string));
        }
        jsonObject.add("sbCommandFavorites", jsonArray);
        JsonObject jsonObject3 = new JsonObject();
        for (Map.Entry<String, Set<String>> entry : this.OICOCROCIIORHROOIHIHOOIIRHRHOO.entrySet()) {
            String string = entry.getKey();
            Set<String> set = entry.getValue();
            JsonArray jsonArray2 = new JsonArray();
            for (String string2 : set) {
                jsonArray2.add(new JsonPrimitive(string2));
            }
            jsonObject3.add(string, jsonArray2);
        }
        jsonObject.add("sbUserDefinedSubCommands", jsonObject3);
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, JsonObject jsonObject) {
        block3: {
            block4: {
                if (this.CCHOIIIHOHIIHHHORIIOCHIHCRCICO.containsKey(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getPrettyName())) {
                    Iterator<String> iterator = this.CCHOIIIHOHIIHHHORIIOCHIHCRCICO.get(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key());
                    JsonObject object = new JsonObject();
                    ((HHIICHROIRHHCIRCIIOCOOHICCRIOC)((Object)iterator)).CRRRHIIOROHIIOHRHHHRHOHIHCROHC(object);
                    jsonObject.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key(), object);
                }
                if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCHIRRRCCHHHHICIORRRCORORIICIR()) break block3;
                if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCICHHICROOCIIOOIOCCOHROHRCIC()) break block4;
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOIHHCROCCIHCCIIRCHIICIORRHO() == null) break block3;
                for (String string : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOIHHCROCCIHCCIIRCHIICIORRHO()) {
                    ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR = this.CCHOIIIHOHIIHHHORIIOCHIHCRCICO.get(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key(string));
                    JsonObject jsonObject2 = new JsonObject();
                    rOHRORIOICHORHHHCRCIIRRHCCCOIR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject2);
                    jsonObject.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.key(string), jsonObject2);
                }
                break block3;
            }
            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCRCCCCIIRHRRHCHHHHROOOCCCCRR()) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2, jsonObject);
            }
        }
    }

    @Generated
    public Map<String, ROHRORIOICHORHHHCRCIIRRHCCCOIR> IIHICIRHHCIHRIOIIOHHHRRHHOROII() {
        return this.CCHOIIIHOHIIHHHORIIOCHIHCRCICO;
    }

    @Generated
    public Set<String> CRCROIRORCOOORRIROICCHOOHOROCC() {
        return this.CHHICHCIOOCRHIIOHOICRRICRRIIIO;
    }

    @Generated
    public Map<String, Set<String>> IIIORCIHRHRRIRRHCOOCRHOCOIORCI() {
        return this.OICOCROCIIORHROOIHIHOOIIRHRHOO;
    }
}

