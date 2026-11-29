/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.skin_n_bones.api.animation.json;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.Map;
import mchorse.emoticons.skin_n_bones.api.animation.model.ActionConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.AnimatorActionsConfig;

public class AnimatorActionsConfigAdapter
implements JsonDeserializer<AnimatorActionsConfig> {
    public AnimatorActionsConfigAdapter() {
        super();
    }

    @Override
    public AnimatorActionsConfig mchorse_emoticons_skin_n_bones_api_animation_model_AnimatorActionsConfig_deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (!jsonElement.isJsonObject()) {
            return null;
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        AnimatorActionsConfig animatorActionsConfig = new AnimatorActionsConfig();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            JsonElement jsonElement2 = entry.getValue();
            String string = animatorActionsConfig.toKey(entry.getKey());
            if (jsonElement2.isJsonObject()) {
                ((JsonObject)jsonElement2).addProperty("name", string);
            }
            animatorActionsConfig.actions.put(string, (ActionConfig)jsonDeserializationContext.deserialize(jsonElement2, (Type)((Object)ActionConfig.class)));
        }
        return animatorActionsConfig;
    }

    @Override
    public Object java_lang_Object_deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.mchorse_emoticons_skin_n_bones_api_animation_model_AnimatorActionsConfig_deserialize(jsonElement, type, jsonDeserializationContext);
    }
}

