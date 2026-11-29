/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 */
package mchorse.emoticons.morph.gson;

import com.google.common.collect.Iterables;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.reflect.Type;
import mchorse.emoticons.morph.Morph;

public class MorphDeserializer
implements JsonDeserializer<Morph> {
    public MorphDeserializer() {
        super();
    }

    @Override
    public Morph mchorse_emoticons_morph_Morph_deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (jsonElement.isJsonObject()) {
            Float[] floatArray;
            JsonArray jsonArray;
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            Morph morph = new Morph();
            morph.setMorphNbt(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIOOOCICOOICIOCHCRHIICOOIRHHHI().CHRHRRCRCRORROCROOOCOOCHIOHOHO(jsonObject.get("morph").getAsString()));
            morph.setBone(jsonObject.get("bone").getAsString());
            morph.setStart(jsonObject.get("start").getAsLong());
            morph.setLength(jsonObject.get("length").getAsLong());
            morph.setTarget(jsonObject.has("target") && jsonObject.get("target").getAsBoolean());
            morph.setFadeIn(jsonObject.get("fade_in").getAsLong());
            morph.setFadeOut(jsonObject.get("fade_out").getAsLong());
            float[] fArray = new float[]{0.0f, 0.0f, 0.0f};
            float[] fArray2 = new float[]{1.0f, 1.0f, 1.0f};
            float[] fArray3 = new float[]{0.0f, 0.0f, 0.0f};
            if (jsonObject.has("translate")) {
                jsonArray = jsonObject.getAsJsonArray("translate").getAsJsonArray();
                floatArray = (Float[])Iterables.toArray((Iterable)Iterables.transform((Iterable)jsonArray, JsonElement::getAsFloat), Float.class);
                fArray[0] = floatArray[0].floatValue();
                fArray[1] = floatArray[1].floatValue();
                fArray[2] = floatArray[2].floatValue();
            }
            if (jsonObject.has("rotation")) {
                jsonArray = jsonObject.getAsJsonArray("rotation").getAsJsonArray();
                floatArray = (Float[])Iterables.toArray((Iterable)Iterables.transform((Iterable)jsonArray, JsonElement::getAsFloat), Float.class);
                fArray3[0] = floatArray[0].floatValue();
                fArray3[1] = floatArray[1].floatValue();
                fArray3[2] = floatArray[2].floatValue();
            }
            if (jsonObject.has("scale")) {
                jsonArray = jsonObject.getAsJsonArray("scale").getAsJsonArray();
                floatArray = (Float[])Iterables.toArray((Iterable)Iterables.transform((Iterable)jsonArray, JsonElement::getAsFloat), Float.class);
                fArray2[0] = floatArray[0].floatValue();
                fArray2[1] = floatArray[1].floatValue();
                fArray2[2] = floatArray[2].floatValue();
            }
            morph.setTranslate(fArray);
            morph.setScale(fArray2);
            morph.setRotation(fArray3);
            return morph;
        }
        return null;
    }

    @Override
    public Object java_lang_Object_deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.mchorse_emoticons_morph_Morph_deserialize(jsonElement, type, jsonDeserializationContext);
    }
}

