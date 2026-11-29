/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.hash.Hashing
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.google.common.hash.Hashing;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;

public class ORHHHIOORROROCCHCIRHHCIHHHIHRC
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    private final Map<String, Component> HIOICOCOCOIOOCOICCORRHHHIHIIOI = new HashMap<String, Component>();

    public ORHHHIOORROROCCHCIRHHCIHHHIHRC() {
        super();
    }

    @Override
    public void init() {
        new Thread(() -> {
            Path path = COIRICIRIIORIRCORHOHICHOHHHRHO.OCCOCIOCCCCROROCRHCORRICHHCORR.resolve("vanilla_capes.json");
            if (path.toFile().exists()) {
                try {
                    String string = Files.readString(path);
                    JsonArray jsonArray = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson(string, JsonArray.class);
                    for (JsonElement jsonElement : jsonArray) {
                        if (!jsonElement.isJsonObject()) continue;
                        JsonObject jsonObject = jsonElement.getAsJsonObject();
                        this.HIOICOCOCOIOOCOICCORRHHHIHIIOI.put(jsonObject.get("hash").getAsString(), ORHHHIOORROROCCHCIRHHCIHHHIHRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject.get("name").getAsString(), CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.valueOf(jsonObject.get("rarity").getAsString())));
                    }
                }
                catch (Exception exception) {
                    CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Loading Vanilla Cape Data");
                }
            }
        }).start();
    }

    @Override
    public void close() {
    }

    public Optional<Component> CROHOCIHCIORCIRRCHOHHRORIOHRHH(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        if (this.HIOICOCOCOIOOCOICCORRHHHIHIIOI.isEmpty()) {
            return Optional.empty();
        }
        String[] stringArray = hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath().split("/");
        if (stringArray.length < 2) {
            return Optional.empty();
        }
        String string = stringArray[1];
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION <= 5) {
            string = Hashing.sha1().hashUnencodedChars((CharSequence)string).toString();
        }
        return Optional.ofNullable(this.HIOICOCOCOIOOCOICCORRHHHIHIIOI.get(string));
    }

    private static Component CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        TextComponent textComponent = Component.text(string);
        switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            case UNCOMMON: {
                textComponent = (TextComponent)textComponent.color(TextColor.color(98, 214, 90));
                break;
            }
            case RARE: {
                textComponent = (TextComponent)textComponent.color(TextColor.color(56, 194, 224));
                break;
            }
            case EPIC: {
                textComponent = (TextComponent)textComponent.color(TextColor.color(179, 0, 224));
                break;
            }
            case LEGENDARY: {
                textComponent = (TextComponent)textComponent.color(TextColor.color(255, 187, 0));
                break;
            }
            case MOJANG: {
                textComponent = (TextComponent)textComponent.color(TextColor.color(224, 41, 43));
            }
        }
        return textComponent;
    }

    private static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        COMMON,
        UNCOMMON,
        RARE,
        EPIC,
        LEGENDARY,
        MOJANG;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

