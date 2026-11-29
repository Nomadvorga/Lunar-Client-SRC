/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  it.unimi.dsi.fastutil.booleans.BooleanConsumer
 *  lombok.Generated
 */
package mchorse.emoticons.common.emotes;

import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import lombok.Generated;
import mchorse.emoticons.ClientProxy;
import mchorse.emoticons.common.emotes.CoinflipEmote;
import mchorse.emoticons.common.emotes.Emote;
import mchorse.emoticons.common.emotes.IEmoteConstructor;
import mchorse.emoticons.common.emotes.RockPaperScissorsEmote;
import mchorse.emoticons.common.emotes.ScriptedEmote;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationManager;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;

public final class Emotes {
    public static final Map<String, Emote> EMOTES = new HashMap<String, Emote>();
    public static final HHHIHHHCCHIORIOORIHOICHOORCOOR EMOTES_FILE = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "emotes/emotes.json");
    public static final Map<String, IEmoteConstructor> customEmotes = ImmutableMap.builder().put((Object)"rock_paper_scissors", RockPaperScissorsEmote::new).put((Object)"coin_flip", CoinflipEmote::new).build();

    public static boolean has(String string) {
        if (string.contains(":")) {
            string = string.split(":")[0];
        }
        return EMOTES.containsKey(string);
    }

    public static Optional<Emote> get(String string) {
        return Optional.ofNullable(EMOTES.get(string));
    }

    public static void register() {
        try {
            Emotes.registerJsonEmotes();
        }
        catch (Exception exception) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Failed to register emotes from json file", new Object[0]);
            exception.printStackTrace();
        }
    }

    private static void registerJsonEmotes() {
        JsonObject jsonObject = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ICIRHCORRIORIIHIHICIIIHIOROHRC(EMOTES_FILE).getAsJsonObject();
        JsonArray jsonArray = jsonObject.getAsJsonArray("emotes");
        jsonObject.getAsJsonArray("props").forEach(jsonElement -> ClientProxy.props.add(jsonElement.getAsString()));
        jsonObject.getAsJsonArray("actions").forEach(jsonElement -> ClientProxy.actions.add(jsonElement.getAsString()));
        jsonObject.get("meshes").getAsJsonObject().entrySet().forEach(entry -> {
            AnimationMeshConfig animationMeshConfig = AnimationManager.INSTANCE.gson.fromJson((JsonElement)entry.getValue(), AnimationMeshConfig.class);
            if (animationMeshConfig.animatedTexture) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(animationMeshConfig.texture, new com.moonsworth.lunar.client.util.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(animationMeshConfig.texture, ROHRORIOICHORHHHCRCIIRRHCCCOIR.FULL));
                    CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$getTexture(animationMeshConfig.texture);
                    CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = cRHICOOOCRHRIIHHOHHCRHICHIHROC.HCRCCIRICIICHCHROIOOIIHOHHIIOI();
                    if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC instanceof RRHICHRIRRRCORIIIOICHIOIROCCRO) {
                        RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = (RRHICHRIRRRCORIIIOICHIOIROCCRO)cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
                        rRHICHRIRRRCORIIIOICHIOIROCCRO.COIRICIRIIORIRCORHOHICHOHHHRHO(true);
                    }
                });
            }
            ClientProxy.extraMeshes.put((String)entry.getKey(), animationMeshConfig);
        });
        for (JsonElement jsonElement2 : jsonArray) {
            JsonObject jsonObject2 = jsonElement2.getAsJsonObject();
            String string = jsonObject2.get("name").getAsString();
            int n = jsonObject2.get("duration").getAsInt();
            int n2 = jsonObject2.get("id").getAsInt();
            boolean bl = jsonObject2.get("looping").getAsBoolean();
            String string2 = jsonObject2.has("particleEffect") ? jsonObject2.get("particleEffect").getAsString() : null;
            String string3 = jsonObject2.get("author").getAsString();
            Emote emote = customEmotes.containsKey(string) ? customEmotes.get(string).create(string, n, bl) : new ScriptedEmote(string, n, bl, string2);
            Emotes.ifString(jsonObject2, "morph", emote::withMorph);
            Emotes.ifBoolean(jsonObject2, "stopOnMove", emote::stopOnMove);
            Emotes.ifBoolean(jsonObject2, "renderCloak", emote::renderCloak);
            Emotes.ifBoolean(jsonObject2, "renderWings", emote::renderWings);
            Emotes.ifBoolean(jsonObject2, "renderBodywear", emote::renderBodywear);
            if (emote instanceof ScriptedEmote) {
                Emote emote2 = emote;
                JsonArray jsonArray2 = jsonObject2.getAsJsonArray("meshes");
                if (jsonArray2 != null) {
                    for (JsonElement jsonElement3 : jsonArray2) {
                        JsonObject jsonObject3 = jsonElement3.getAsJsonObject();
                        String string4 = jsonObject3.get("name").getAsString();
                        float f = jsonObject3.get("show_at").getAsFloat();
                        ((ScriptedEmote)emote2).addMesh(string4, f);
                    }
                }
            }
            Emotes.register(emote);
            OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.IOCIHCIRCIOORCRRHHHRHIOCHRCHCO.put((Object)n2, (Object)CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(string, string3));
        }
    }

    private static void ifString(JsonObject jsonObject, String string, Consumer<String> consumer) {
        if (jsonObject.has(string)) {
            consumer.accept(jsonObject.get(string).getAsString());
        }
    }

    private static void ifBoolean(JsonObject jsonObject, String string, BooleanConsumer booleanConsumer) {
        if (jsonObject.has(string)) {
            booleanConsumer.accept(jsonObject.get(string).getAsBoolean());
        }
    }

    public static void register(Emote emote) {
        EMOTES.put(emote.name, emote);
        if (emote.particleEffect != null) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCHIRICOHHIIOROCCORHIHCCHCRRRI().CCOHORHRRORCRICRRHCOOCIOCORCCC(emote.particleEffect);
        }
        if (emote.morph != null) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCHIRICOHHIIOROCCORHIHCCHCRRRI().HIOCRRIORICRIOOHCIRRCHRIRIORHH(emote.morph);
        }
    }

    @Generated
    private Emotes() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }
}

