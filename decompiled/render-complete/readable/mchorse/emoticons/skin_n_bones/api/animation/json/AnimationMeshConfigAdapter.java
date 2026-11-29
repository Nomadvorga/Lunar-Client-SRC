/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.skin_n_bones.api.animation.json;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.lang.reflect.Type;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;
import mchorse.mclib.utils.resources.RLUtils;

public class AnimationMeshConfigAdapter
implements JsonDeserializer<AnimationMeshConfig>,
JsonSerializer<AnimationMeshConfig> {
    public AnimationMeshConfigAdapter() {
        super();
    }

    @Override
    public AnimationMeshConfig mchorse_emoticons_skin_n_bones_api_animation_AnimationMeshConfig_deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (!jsonElement.isJsonObject()) {
            return null;
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        AnimationMeshConfig animationMeshConfig = new AnimationMeshConfig();
        if (jsonObject.has("texture")) {
            String string = jsonObject.get("texture").getAsString();
            if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().OICOHIHIOROHRIRIIHCHOCOHHCCHOH()) {
                string = string.replace("minecraft:textures/blocks/", "minecraft:textures/block/");
                string = string.replace("minecraft:textures/items/", "minecraft:textures/item/");
                if (jsonObject.has("modern_texture")) {
                    string = jsonObject.get("modern_texture").getAsString();
                }
            } else {
                string = string.replace("minecraft:textures/block/", "minecraft:textures/blocks/");
                string = string.replace("minecraft:textures/item/", "minecraft:textures/items/");
            }
            animationMeshConfig.texture = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(string);
        }
        if (jsonObject.has("filtering")) {
            int n = animationMeshConfig.filtering = jsonObject.get("filtering").getAsString().equalsIgnoreCase("linear") ? 9729 : 9728;
        }
        if (jsonObject.has("animated_texture")) {
            animationMeshConfig.animatedTexture = jsonObject.get("animated_texture").getAsBoolean();
        }
        if (jsonObject.has("normals")) {
            animationMeshConfig.normals = jsonObject.get("normals").getAsBoolean();
        }
        if (jsonObject.has("smooth")) {
            animationMeshConfig.smooth = jsonObject.get("smooth").getAsBoolean();
        }
        if (jsonObject.has("visible")) {
            animationMeshConfig.visible = jsonObject.get("visible").getAsBoolean();
        }
        if (jsonObject.has("lighting")) {
            animationMeshConfig.lighting = jsonObject.get("lighting").getAsBoolean();
        }
        if (jsonObject.has("color")) {
            animationMeshConfig.color = jsonObject.get("color").getAsInt();
        }
        return animationMeshConfig;
    }

    @Override
    public JsonElement serialize(AnimationMeshConfig animationMeshConfig, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        if (animationMeshConfig.texture != null) {
            jsonObject.add("texture", RLUtils.writeJson(animationMeshConfig.texture));
        }
        jsonObject.addProperty("filtering", animationMeshConfig.filtering == 9729 ? "linear" : "nearest");
        jsonObject.addProperty("normals", animationMeshConfig.normals);
        jsonObject.addProperty("smooth", animationMeshConfig.smooth);
        jsonObject.addProperty("visible", animationMeshConfig.visible);
        jsonObject.addProperty("lighting", animationMeshConfig.lighting);
        jsonObject.addProperty("color", animationMeshConfig.color);
        return jsonObject;
    }

    @Override
    public Object java_lang_Object_deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.mchorse_emoticons_skin_n_bones_api_animation_AnimationMeshConfig_deserialize(jsonElement, type, jsonDeserializationContext);
    }

    @Override
    public JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
        return this.serialize((AnimationMeshConfig)object, type, jsonSerializationContext);
    }
}

