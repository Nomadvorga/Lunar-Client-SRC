/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.morph.gson;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import mchorse.emoticons.morph.MorphConfiguration;
import mchorse.emoticons.morph.MorphEntry;

public class MorphConfigurationDeserializer
implements JsonDeserializer<MorphConfiguration> {
    public MorphConfigurationDeserializer() {
        super();
    }

    @Override
    public MorphConfiguration mchorse_emoticons_morph_MorphConfiguration_deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (jsonElement.isJsonObject()) {
            HashMap<String, MorphEntry> hashMap = new HashMap<String, MorphEntry>();
            for (Map.Entry<String, JsonElement> entry : jsonElement.getAsJsonObject().entrySet()) {
                hashMap.put(entry.getKey(), (MorphEntry)jsonDeserializationContext.deserialize(entry.getValue(), (Type)((Object)MorphEntry.class)));
            }
            return new MorphConfiguration(hashMap);
        }
        return null;
    }

    @Override
    public Object java_lang_Object_deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.mchorse_emoticons_morph_MorphConfiguration_deserialize(jsonElement, type, jsonDeserializationContext);
    }
}

