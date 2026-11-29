/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.google.common.collect.ImmutableMap
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.HHCRICOHICCHRIORHROHRICHRCRRCH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.TextReplacementConfig;
import net.kyori.adventure.text.TranslatableComponent;
import org.jetbrains.annotations.Nullable;

public class CRHICOOOCRHRIIHHOHHCRHICHIHROC
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    static final private Pattern CIOCCOOHCOIOCOOOIRCIOROOOOIHIO = Pattern.compile("\\$([{]?([a-zA-Z0-9]*)[}]?)");
    final private com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC OHRIOCIORCOIHIRHRIROOCIOORRROO = new com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCROHOIIHHIOHOHIOOHRCCOHIHRHHH;
    private String RIIICRCHRIICCRHCHHHHRIRCOOOIRH;
    private JsonObject IRHCHICCORROROIIROHOIIIIHIIRIR = new JsonObject();
    private JsonObject RCRHRIHOCIIOHRCRCRHCCHOOOICHCO = new JsonObject();
    @Nullable
    private JsonObject COHRIHCIOICRHCICIHHRRCCCHHCCHC = null;
    final private Map<String, List<String>> OCRCOOHOOCOCRIHHICCOIHHHIHRCCO = new HashMap<String, List<String>>();
    final private List<String> HCHCHICHOCHORRHCRHCHCCRHIHHIHH = new ArrayList<String>();
    private JsonObject OHOHRRRRIOICHCRHCORHHOCOIOCOOI = new JsonObject();

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC() {
        super();
        this.handle(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> {
            this.HCHCHICHOCHORRHCRHCHCCRHIHHIHH.addAll(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COIIOCRHIOHHHRCIRIRCHHRRIOCROR().keySet());
            this.RCOOHIOCCHROIOOCORCRHRIHROCHCO();
        });
        this.RCOOHIOCCHROIOOCORCRHRIHROCHCO();
        this.IHHCIICICHOORCOHIICOHCORHIIHOI();
    }

    @Override
    protected Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> RCRROOHROIHRCRIOHRRIRICOCHIHRI() {
        return ImmutableMap.copyOf(Arrays.stream(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()).collect(Collectors.toMap(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::getFileName, Function.identity())));
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, Object ... objectArray) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IRRCHROOCORICOICCIOOORIHCIROOI(string), string2, objectArray);
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, String string, Object ... objectArray) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.getLanguagePath(), string, objectArray);
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<String> list, String string2, Object ... objectArray) {
        Optional<String> optional = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, string2, this.IRHCHICCORROROIIROHOIIIIHIIRIR).or(() -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, string2, this.RCRHRIHOCIIOHRCRCRHCCHOOOICHCO)).or(() -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, string2, this.OHOHRRRRIOICHCRHCORHHOCOIOCOOI));
        if (!com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC && this.COHRIHCIOICRHCICIHHRRCCCHHCCHC != null) {
            optional = optional.or(() -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, string2, this.COHRIHCIOICRHCICIHHRRCCCHHCCHC));
        }
        return optional.map(string -> HHCRICOHICCHRIORHROHRICHRCRRCH.RRHICHRIRRRCORIIIOICHIOIROCCRO(string, objectArray)).orElse(string2);
    }

    public boolean RRIIHIRHRCOROIRHHIRRIROHCOCRRH(String string, String string2) {
        return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.IRRCHROOCORICOICCIOOORIHCIROOI(string), string2);
    }

    public boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(List<String> list, String string) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, string, this.IRHCHICCORROROIIROHOIIIIHIIRIR).or(() -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, string, this.RCRHRIHOCIIOHRCRCRHCCHOOOICHCO)).or(() -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, string, this.OHOHRRRRIOICHCRHCORHHOCOIOCOOI)).isPresent();
    }

    public Component CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(TranslatableComponent translatableComponent) {
        String[] stringArray = translatableComponent.key().split(Pattern.quote("."));
        ArrayList<String> arrayList = new ArrayList<String>();
        for (int i = 0; i < stringArray.length - 1; ++i) {
            String string = stringArray[i];
            if (string.isEmpty()) continue;
            arrayList.add(string);
        }
        if (arrayList.isEmpty()) {
            return translatableComponent;
        }
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(arrayList, stringArray[stringArray.length - 1], translatableComponent.args());
    }

    public Component CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, List<Component> list) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IRRCHROOCORICOICCIOOORIHCIROOI(string), string2, list);
    }

    public Component CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<String> list, String string2, List<Component> list2) {
        Optional<String> optional = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, string2, this.IRHCHICCORROROIIROHOIIIIHIIRIR).or(() -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, string2, this.RCRHRIHOCIIOHRCRCRHCCHOOOICHCO)).or(() -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, string2, this.OHOHRRRRIOICHCRHCORHHOCOIOCOOI));
        if (!com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC && this.COHRIHCIOICRHCICIHHRRCCCHHCCHC != null) {
            optional = optional.or(() -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, string2, this.COHRIHCIOICRHCICIHHRRCCCHHCCHC));
        }
        return optional.map(string -> {
            if (string.contains("$")) {
                return Component.text(string).replaceText((TextReplacementConfig)TextReplacementConfig.builder().match(CIOCCOOHCOIOCOOOIRCIOROOOOIHIO).replacement((matchResult, builder) -> {
                    String string;
                    boolean bl;
                    String string2 = matchResult.group(1);
                    boolean bl2 = bl = !string2.equals(string = matchResult.group(2));
                    if (bl) {
                        return Component.text(Objects.requireNonNull(com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.getReplacement(string)));
                    }
                    int n = Integer.parseInt(string2);
                    return (ComponentLike)list2.get(n);
                }).build());
            }
            return Component.text(string);
        }).orElse(Component.text(string2));
    }

    private synchronized List<String> IRRCHROOCORICOICCIOOORIHCIROOI(String string2) {
        return this.OCRCOOHOOCOCRIHHICCOIHHHIHRCCO.computeIfAbsent(string2, string -> {
            ImmutableList.Builder builder = ImmutableList.builder();
            for (String string2 : string.split(Pattern.quote("."))) {
                if (string2.isEmpty()) continue;
                builder.add((Object)string2);
            }
            return builder.build();
        });
    }

    private Optional<String> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<String> list, String string, JsonObject jsonObject) {
        String string2 = null;
        try {
            JsonObject jsonObject2 = jsonObject;
            for (String string3 : list) {
                JsonObject jsonObject3 = jsonObject2.getAsJsonObject(string3);
                if (jsonObject3 == null) continue;
                jsonObject2 = jsonObject3;
            }
            JsonElement jsonElement = jsonObject2.get(string);
            if (jsonElement != null) {
                string2 = jsonElement.getAsString();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return string2 == null || string2.isEmpty() ? Optional.empty() : Optional.of(string2);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.HCROHOIIHHIOHOHIOOHRCCOHIHRHHH = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.RCOOHIOCCHROIOOCORCRHRIHROCHCO();
    }

    public void setLanguage(String string) {
        this.RIIICRCHRIICCRHCHHHHRIRCOOOIRH = string;
        this.COCOHICROCHHRORHORRCHHOCHICIHO();
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().getOrDefault(string, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ENGLISH);
        if (this.HCROHOIIHHIOHOHIOOHRCCOHIHRHHH != null && this.HCROHOIIHHIOHOHIOOHRCCOHIHRHHH.equals((Object)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO)) {
            return;
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
    }

    private void RCOOHIOCCHROIOOCORCRHRIHROCHCO() {
        if (!com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC && this.COHRIHCIOICRHCICIHHRRCCCHHCCHC == null) {
            this.COHRIHCIOICRHCICIHHRRCCCHHCCHC = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC("lang/lunar/dev-langs", false);
        }
        if (this.HCROHOIIHHIOHOHIOOHRCCOHIHRHHH == null) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Lang", (Object)"Couldn't get a valid language so we're setting it to ENGLISH.", new Object[0]);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ENGLISH);
            return;
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Lang", (Object)"Language set as %s (%s).", this.HCROHOIIHHIOHOHIOOHRCCOHIHRHHH.name(), this.HCROHOIIHHIOHOHIOOHRCCOHIHRHHH.getFileName());
        this.IRHCHICCORROROIIROHOIIIIHIIRIR = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC("lang/lunar/" + this.HCROHOIIHHIOHOHIOOHRCCOHIHRHHH.getFileName(), true);
        this.RCRHRIHOCIIOHRCRCRHCCHOOOICHCO = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC("lang/lunar/en_US", true);
        for (String string : this.HCHCHICHOCHORRHCRHCHCCRHIHHIHH) {
            JsonObject jsonObject = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC("assets/" + string + "/lang/" + this.HCROHOIIHHIOHOHIOOHRCCOHIHRHHH.getFileName(), false);
            if (jsonObject.keySet().isEmpty()) {
                jsonObject = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC("assets/" + string + "/lang/en_US", false);
            }
            if (jsonObject.keySet().isEmpty()) continue;
            this.IRHCHICCORROROIIROHOIIIIHIIRIR.add(string, jsonObject);
            this.RCRHRIHOCIIOHRCRCRHCCHOOOICHCO.add(string, jsonObject);
        }
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI() != null) {
            com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOIIRORORCHIRIRORORRHOCIIHRCII();
            for (HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI : HRIIORRRCCIIHRRIOHOHHIHROCIOHI.values()) {
                hRIIORRRCCIIHRRIOHOHHIHROCIOHI.updateNametagPrefixLang();
            }
        }
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI() != null) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().IROOOHHROICCHORCICOCRCORHIRROH().forEach(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC::OOIIRORORCHIRIRORORRHOCIIHRCII);
        }
        this.COCOHICROCHHRORHORRCHHOCHICIHO();
    }

    public void COCOHICROCHHRORHORRCHHOCHICIHO() {
        this.OHRIOCIORCOIHIRHRIROOCIOORRROO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("active", this.RIIICRCHRIICCRHCHHHHRIRCOOOIRH);
        this.OHRIOCIORCOIHIRHRIROOCIOORRROO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("default", CCCIIRCCRROOHRROOHRICOCRRIIHOO.IORCICIIRRROOHCICCHHCRRHOIHIHI);
        this.OHRIOCIORCOIHIRHRIROOCIOORRROO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("lang", this.IRHCHICCORROROIIROHOIIIIHIIRIR);
        this.OHRIOCIORCOIHIRHRIROOCIOORRROO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("defaultLang", this.RCRHRIHOCIIOHRCRCRHCCHOOOICHCO);
        this.OHRIOCIORCOIHIRHRIROOCIOORRROO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("forceUnicode", OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGameSettings().bridge$isForceUnicode());
    }

    private JsonObject CRHICOOOCRHRIIHHOHHCRHICHIHROC(String string, boolean bl) {
        JsonObject jsonObject;
        block8: {
            jsonObject = new JsonObject();
            try {
                InputStream inputStream = this.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(string + ".json", string.toLowerCase() + ".json", string + ".lang", string.toLowerCase() + ".lang");
                if (inputStream != null) {
                    int n;
                    if (bl) {
                        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Lang", (Object)"Language file found: %s.", string);
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] byArray = new byte[1024];
                    while ((n = inputStream.read(byArray)) != -1) {
                        byteArrayOutputStream.write(byArray, 0, n);
                    }
                    String string2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8);
                    try {
                        jsonObject = new JsonParser().parse(string2).getAsJsonObject();
                    }
                    catch (Exception exception) {
                        jsonObject = this.RCCIROHHRRHOIHOCHCORORIRORRORC(string2);
                    }
                    inputStream.close();
                    break block8;
                }
                if (bl) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Lang", (Object)"Language file not found %s.", string);
                }
            }
            catch (JsonParseException | IOException | IllegalStateException exception) {
                exception.printStackTrace();
            }
        }
        return jsonObject;
    }

    private JsonObject RCCIROHHRRHOIHOCHCORORIRORRORC(String string) {
        JsonObject jsonObject = new JsonObject();
        for (String string2 : string.split("\\r?\\n")) {
            if (string2.isEmpty() || string2.startsWith("#")) continue;
            String[] stringArray = string2.split("=", 2);
            jsonObject.addProperty(stringArray[0], stringArray[1]);
        }
        return jsonObject;
    }

    private InputStream HRCICCIHHCRCROOIHHCIIHRHOIHOOI(String ... stringArray) {
        for (String string : stringArray) {
            InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream(string);
            if (inputStream == null) continue;
            return inputStream;
        }
        return null;
    }

    @Override
    public void init() {
        super.init();
        this.RCOOHIOCCHROIOOCORCRHRIHROCHCO();
        this.IHHCIICICHOORCOHIICOHCORHIIHOI();
    }

    public void IHHCIICICHOORCOHIICOHCORHIIHOI() {
        JsonArray jsonArray = new JsonArray();
        List<HRHHIHCRCCIORIOOIIHROOIIRHIOHH> list = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getLanguageManager().bridge$getLanguages();
        list.sort(Comparator.comparing(HRHHIHCRCCIORIOOIIHROOIIRHIOHH::name));
        for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH hRHHIHCRCCIORIOOIIHROOIIRHIOHH : list) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("code", hRHHIHCRCCIORIOOIIHROOIIRHIOHH.IORICOCCRIIOIHHCHIOOIOIRIIHOHH());
            jsonObject.addProperty("region", hRHHIHCRCCIORIOOIIHROOIIRHIOHH.HIOICCRICCCHROIIROIIRICOORROHO());
            jsonObject.addProperty("name", hRHHIHCRCCIORIOOIIHROOIIRHIOHH.name());
            jsonObject.addProperty("lunarSupported", hRHHIHCRCCIORIOOIIHROOIIRHIOHH.COOHRCCRCHOOHCIIHRCIOIHRORRHCC());
            jsonArray.add(jsonObject);
        }
        this.OHRIOCIORCOIHIRHRIROOCIOORRROO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("available", jsonArray);
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Object[] objectArray, boolean bl) {
        boolean bl2 = bl && string.startsWith("key.");
        String string2 = bl2 ? string.substring("key.".length()) : string;
        Optional<String> optional = Arrays.stream(string2.split("\\.")).findFirst();
        if (optional.isPresent()) {
            String string3;
            Object object = string2;
            if (bl2 && optional.get().equals("replaymod")) {
                object = "replaymod.input." + ((String)object).substring("replaymod.".length());
            }
            if (!(string3 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((List<String>)ImmutableList.of((Object)optional.get()), (String)object, objectArray)).equals(object)) {
                return string3;
            }
        }
        if (!bl) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, objectArray, true);
        }
        return null;
    }

    @Generated
    public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
        return this.OHRIOCIORCOIHIRHRIROOCIOORRROO;
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IHCCCCRHRHOIOROCHCHOICIHHHRHOR() {
        return this.HCROHOIIHHIOHOHIOOHRCCOHIHRHHH;
    }

    @Generated
    public void IRIRRICCOHORHCCCIIOHOOCOIIROHI(JsonObject jsonObject) {
        this.OHOHRRRRIOICHCRHCORHHOCOIOCOOI = jsonObject;
    }

    static {
    }
}

