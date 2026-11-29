/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.Range
 */
package com.moonsworth.lunar.client.util;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.util.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.Generated;
import org.apache.commons.lang3.Range;

public class CCHRCIIOCOOCHICHORRHRRORCHOIOH {
    public CCHRCIIOCOOCHICHORRHRRORCHOIOH() {
        super();
    }

    public static class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
    implements ExclusionStrategy {
        @Override
        public boolean shouldSkipClass(Class<?> clazz) {
            return false;
        }

        @Override
        public boolean shouldSkipField(FieldAttributes fieldAttributes) {
            for (Annotation annotation2 : fieldAttributes.getDeclaringClass().getAnnotations()) {
                if (!(annotation2 instanceof HRRIHIOIRHRCOCIHRHIRIHRROCOOHI)) continue;
                return fieldAttributes.getAnnotations().stream().noneMatch(annotation -> annotation instanceof SerializedName);
            }
            return false;
        }

        @Generated
        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
            super();
        }
    }

    public static class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    implements JsonDeserializer<Range<Integer>> {
        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
            super();
        }

        public Range<Integer> IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            String string = jsonElement.getAsString();
            String[] stringArray = (string = string.substring(1, string.length() - 1)).split("\\.\\.");
            if (stringArray.length != 2) {
                throw new JsonParseException("Invalid range format: " + string);
            }
            int n = Integer.parseInt(stringArray[0]);
            int n2 = Integer.parseInt(stringArray[1]);
            return Range.between((Comparable)Integer.valueOf(n), (Comparable)Integer.valueOf(n2));
        }

        @Override
        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return this.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonElement, type, jsonDeserializationContext);
        }
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    implements JsonSerializer<Map<?, ?>> {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        public JsonElement CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Map<?, ?> map, Type type, JsonSerializationContext jsonSerializationContext) {
            if (map == null || map.isEmpty()) {
                return null;
            }
            JsonObject jsonObject = new JsonObject();
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                jsonObject.add(entry.getKey().toString(), jsonSerializationContext.serialize(entry.getValue()));
            }
            return jsonObject;
        }

        @Override
        public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Map)object, type, jsonSerializationContext);
        }
    }

    public static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    implements JsonSerializer<Set<?>> {
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
            super();
        }

        public JsonElement CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set<?> set, Type type, JsonSerializationContext jsonSerializationContext) {
            if (set == null || set.isEmpty()) {
                return null;
            }
            JsonArray jsonArray = new JsonArray();
            for (Object obj : set) {
                JsonElement jsonElement = jsonSerializationContext.serialize(obj);
                jsonArray.add(jsonElement);
            }
            return jsonArray;
        }

        @Override
        public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Set)object, type, jsonSerializationContext);
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements JsonSerializer<List<?>> {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public JsonElement CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<?> list, Type type, JsonSerializationContext jsonSerializationContext) {
            if (list == null || list.isEmpty()) {
                return null;
            }
            JsonArray jsonArray = new JsonArray();
            for (Object obj : list) {
                JsonElement jsonElement = jsonSerializationContext.serialize(obj);
                jsonArray.add(jsonElement);
            }
            return jsonArray;
        }

        @Override
        public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((List)object, type, jsonSerializationContext);
        }
    }

    public static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    implements JsonSerializer<String> {
        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
            super();
        }

        public JsonElement CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Type type, JsonSerializationContext jsonSerializationContext) {
            if (string == null || string.isEmpty()) {
                return null;
            }
            return new JsonPrimitive(string);
        }

        @Override
        public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((String)object, type, jsonSerializationContext);
        }
    }
}

