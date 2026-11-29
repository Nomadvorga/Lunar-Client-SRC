/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.skin_n_bones.api.animation.json;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.AnimatorActionsConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.AnimatorConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.AnimatorHeldItemConfig;

public class AnimatorConfigAdapter
implements JsonDeserializer<AnimatorConfig> {
    public AnimatorConfigAdapter() {
        super();
    }

    @Override
    public AnimatorConfig mchorse_emoticons_skin_n_bones_api_animation_model_AnimatorConfig_deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (!jsonElement.isJsonObject()) {
            return null;
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        AnimatorConfig animatorConfig = new AnimatorConfig();
        if (jsonObject.has("name")) {
            animatorConfig.name = jsonObject.get("name").getAsString();
        }
        if (jsonObject.has("primaryMesh")) {
            animatorConfig.primaryMesh = jsonObject.get("primaryMesh").getAsString();
        }
        if (jsonObject.has("scale")) {
            animatorConfig.scale = jsonObject.get("scale").getAsFloat();
        }
        if (jsonObject.has("scaleGui")) {
            animatorConfig.scaleGui = jsonObject.get("scaleGui").getAsFloat();
        }
        if (jsonObject.has("scaleItems")) {
            animatorConfig.scaleItems = jsonObject.get("scaleItems").getAsFloat();
        }
        if (jsonObject.has("renderHeldItems")) {
            animatorConfig.renderHeldItems = jsonObject.get("renderHeldItems").getAsBoolean();
        }
        if (jsonObject.has("leftHands")) {
            this.addHeldConfig(animatorConfig.leftHands, jsonObject.get("leftHands"), jsonDeserializationContext);
        }
        if (jsonObject.has("rightHands")) {
            this.addHeldConfig(animatorConfig.rightHands, jsonObject.get("rightHands"), jsonDeserializationContext);
        }
        if (jsonObject.has("head")) {
            animatorConfig.head = jsonObject.get("head").getAsString();
        }
        if (jsonObject.has("actions")) {
            animatorConfig.actions = (AnimatorActionsConfig)jsonDeserializationContext.deserialize(jsonObject.get("actions"), (Type)((Object)AnimatorActionsConfig.class));
        }
        if (jsonObject.has("meshes")) {
            HashMap<String, AnimationMeshConfig> hashMap = new HashMap<String, AnimationMeshConfig>();
            for (Map.Entry<String, JsonElement> entry : jsonObject.getAsJsonObject("meshes").entrySet()) {
                hashMap.put(entry.getKey(), (AnimationMeshConfig)jsonDeserializationContext.deserialize(entry.getValue(), (Type)((Object)AnimationMeshConfig.class)));
            }
            animatorConfig.meshes = hashMap;
        }
        return animatorConfig;
    }

    private void addHeldConfig(Map<String, AnimatorHeldItemConfig> map, JsonElement jsonElement, JsonDeserializationContext jsonDeserializationContext) {
        block3: {
            block2: {
                map.clear();
                if (!jsonElement.isJsonArray()) break block2;
                for (String string : AnimatorConfigAdapter.toStringArray(jsonElement.getAsJsonArray())) {
                    map.put(string, new AnimatorHeldItemConfig(string));
                }
                break block3;
            }
            if (!jsonElement.isJsonObject()) break block3;
            for (Map.Entry<String, JsonElement> entry : ((JsonObject)jsonElement).entrySet()) {
                AnimatorHeldItemConfig animatorHeldItemConfig = (AnimatorHeldItemConfig)jsonDeserializationContext.deserialize(entry.getValue(), (Type)((Object)AnimatorHeldItemConfig.class));
                animatorHeldItemConfig.boneName = entry.getKey();
                map.put(animatorHeldItemConfig.boneName, animatorHeldItemConfig);
            }
        }
    }

    public static String[] toStringArray(JsonArray jsonArray) {
        ArrayList<String> arrayList = new ArrayList<String>();
        int n = jsonArray.size();
        for (int i = 0; i < n; ++i) {
            JsonElement jsonElement = jsonArray.get(i);
            if (!jsonElement.isJsonPrimitive()) continue;
            arrayList.add(jsonElement.getAsString());
        }
        return arrayList.toArray(new String[arrayList.size()]);
    }

    @Override
    public Object java_lang_Object_deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.mchorse_emoticons_skin_n_bones_api_animation_model_AnimatorConfig_deserialize(jsonElement, type, jsonDeserializationContext);
    }
}

