/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.common.v1.Location;
import com.lunarclient.common.v1.ServerRichStatus;
import com.moonsworth.lunar.client.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.util.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
import java.util.UUID;

public class CROHOCIHCIORCIRRCHOHHRORIOHRHH {
    public CROHOCIHCIORCIRRCHOHHRORIOHRHH() {
        super();
    }

    public static JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, Location location, RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO, long l) {
        JsonObject jsonObject = new JsonObject();
        boolean bl = location == null;
        jsonObject.addProperty("onlineFriendStatus", rRHICHRIRRRCORIIIOICHIOIROCCRO.getName());
        if (bl) {
            jsonObject.add("offline", CROHOCIHCIORCIRRCHOHHRORIOHRHH.HRRIRIIHRHHHCHCRIHCRROCOOCOICI(l));
            return jsonObject;
        }
        jsonObject.addProperty("locationCase", location.getLocationCase().name());
        JsonObject jsonObject2 = CROHOCIHCIORCIRRCHOHHRORIOHRHH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, location);
        if (!jsonObject2.isEmpty()) {
            jsonObject.add("location", jsonObject2);
        }
        return jsonObject;
    }

    private static JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, Location location) {
        JsonObject jsonObject = new JsonObject();
        switch (location.getLocationCase()) {
            case PUBLIC_SERVER: {
                Object object;
                jsonObject.addProperty("serverName", location.getPublicServer().getName());
                jsonObject.addProperty("serverMappingsId", location.getPublicServer().getServerMappingsId());
                if (location.getPublicServer().hasColors()) {
                    object = new JsonObject();
                    ((JsonObject)object).addProperty("primary", String.format("#%06X", 0xFFFFFF & location.getPublicServer().getColors().getPrimary().getColor()));
                    ((JsonObject)object).addProperty("secondary", String.format("#%06X", 0xFFFFFF & location.getPublicServer().getColors().getSecondary().getColor()));
                    jsonObject.add("colors", (JsonElement)object);
                }
                if (!location.getPublicServer().hasRichStatus() || ((ServerRichStatus)(object = location.getPublicServer().getRichStatus())).getGameName().isEmpty()) break;
                jsonObject.addProperty("richStatusGameName", ((ServerRichStatus)object).getGameName());
                break;
            }
            case IN_GAME: {
                if (location.getInGame().hasMinecraftVersion()) {
                    String string = location.getInGame().getMinecraftVersion().getEnum();
                    String string2 = string;
                    if (string2.startsWith("v")) {
                        string2 = string2.substring(1);
                    }
                    string2 = string2.replace("_", ".");
                    jsonObject.addProperty("minecraftVersionEnum", string);
                    jsonObject.addProperty("minecraftVersionDisplay", string2);
                }
                jsonObject.addProperty("isBadlion", location.getInGame().getIsBadlion());
                break;
            }
            case HOSTED_WORLD: {
                UUID uUID2 = OCHHHHHRIHRHHOORORCIHOOOIOHIRC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(location.getHostedWorld().getWorldHost().getUuid());
                jsonObject.addProperty("worldHostUsername", location.getHostedWorld().getWorldHost().getUsername());
                jsonObject.addProperty("worldHostUuid", uUID2.toString());
                jsonObject.addProperty("isHostedWorldOwner", uUID2.equals(uUID));
                break;
            }
        }
        return jsonObject;
    }

    private static JsonObject HRRIRIIHRHHHCHCRIHCRROCOOCOICI(long l) {
        JsonObject jsonObject = new JsonObject();
        boolean bl = l != -1L;
        jsonObject.addProperty("hasLastVisibleOnline", bl);
        if (bl) {
            jsonObject.addProperty("lastVisibleOnlineMs", l);
            jsonObject.addProperty("offlineSinceMs", l);
            jsonObject.addProperty("offlineDurationMs", Math.max(0L, System.currentTimeMillis() - l));
        }
        return jsonObject;
    }
}

