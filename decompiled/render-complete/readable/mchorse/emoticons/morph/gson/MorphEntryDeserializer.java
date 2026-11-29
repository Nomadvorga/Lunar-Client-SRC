/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.morph.gson;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import mchorse.emoticons.morph.Morph;
import mchorse.emoticons.morph.MorphEntry;

public class MorphEntryDeserializer
implements JsonDeserializer<MorphEntry> {
    public MorphEntryDeserializer() {
        super();
    }

    @Override
    public MorphEntry mchorse_emoticons_morph_MorphEntry_deserialize(JsonElement jsonElement2, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (jsonElement2.isJsonObject()) {
            JsonObject jsonObject = jsonElement2.getAsJsonObject();
            String string = jsonObject.get("title").getAsString();
            String string2 = jsonObject.get("description").getAsString();
            ArrayList<Morph> arrayList = new ArrayList<Morph>();
            if (jsonObject.has("morphs")) {
                JsonArray jsonArray = jsonObject.getAsJsonArray("morphs");
                jsonArray.forEach(jsonElement -> arrayList.add((Morph)jsonDeserializationContext.deserialize((JsonElement)jsonElement, (Type)((Object)Morph.class))));
            }
            return new MorphEntry(string, string2, arrayList);
        }
        return null;
    }

    @Override
    public Object java_lang_Object_deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.mchorse_emoticons_morph_MorphEntry_deserialize(jsonElement, type, jsonDeserializationContext);
    }
}

