/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.jspecify.annotations.NonNull
 */
package com.moonsworth.lunar.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.BiFunction;
import java.util.function.Function;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.jspecify.annotations.NonNull;

public final class CROHIIIHCIROOIIIRHORHOIIHOICHO {
    public static boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, boolean bl) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? bl : jsonElement.getAsBoolean();
    }

    public static byte CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, byte by) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? by : jsonElement.getAsByte();
    }

    public static short CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, short s2) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? s2 : jsonElement.getAsShort();
    }

    public static int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, int n) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? n : jsonElement.getAsInt();
    }

    public static long CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, long l) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? l : jsonElement.getAsLong();
    }

    public static float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, float f) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? f : jsonElement.getAsFloat();
    }

    public static double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, double d) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? d : jsonElement.getAsDouble();
    }

    public static Number CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, Number number) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? (Number)number : (Number)jsonElement.getAsNumber();
    }

    public static String CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, String string2) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? string2 : jsonElement.getAsString();
    }

    public static JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, JsonObject jsonObject2) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? jsonObject2 : jsonElement.getAsJsonObject();
    }

    public static JsonArray CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, JsonArray jsonArray) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? jsonArray : jsonElement.getAsJsonArray();
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, boolean bl, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, (JsonElement jsonElement) -> jsonElement == null ? bl : jsonElement.getAsBoolean(), stringArray);
    }

    public static byte CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, byte by, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, (JsonElement jsonElement) -> jsonElement == null ? by : jsonElement.getAsByte(), stringArray);
    }

    public static short CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, short s2, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, (JsonElement jsonElement) -> jsonElement == null ? s2 : jsonElement.getAsShort(), stringArray);
    }

    public static int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, int n, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, (JsonElement jsonElement) -> jsonElement == null ? n : jsonElement.getAsInt(), stringArray);
    }

    public static long CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, long l, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, (JsonElement jsonElement) -> jsonElement == null ? l : jsonElement.getAsLong(), stringArray);
    }

    public static float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, float f, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, (JsonElement jsonElement) -> Float.valueOf(jsonElement == null ? f : jsonElement.getAsFloat()), stringArray).floatValue();
    }

    public static double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, double d, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, (JsonElement jsonElement) -> jsonElement == null ? d : jsonElement.getAsDouble(), stringArray);
    }

    public static Number CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, Number number, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, (JsonElement jsonElement) -> jsonElement == null ? (Number)number : (Number)jsonElement.getAsNumber(), stringArray);
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, (JsonElement jsonElement) -> jsonElement == null ? string : jsonElement.getAsString(), stringArray);
    }

    public static JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, JsonObject jsonObject2, String ... stringArray) {
        for (String string : stringArray) {
            JsonElement jsonElement = jsonObject.get(string);
            if (jsonElement == null || jsonElement.isJsonNull()) {
                return jsonObject2;
            }
            jsonObject = jsonElement.getAsJsonObject();
        }
        return jsonObject;
    }

    public static JsonArray CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, JsonArray jsonArray, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, (JsonElement jsonElement) -> jsonElement == null ? jsonArray : jsonElement.getAsJsonArray(), stringArray);
    }

    public static <T> @NonNull T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, Function<@Nullable JsonElement, @NonNull T> function, String ... stringArray) {
        int n = stringArray.length - 1;
        for (int i = 0; i < n; ++i) {
            String string = stringArray[i];
            JsonElement jsonElement = jsonObject.get(string);
            if (jsonElement == null || jsonElement.isJsonNull()) {
                return function.apply(null);
            }
            jsonObject = jsonElement.getAsJsonObject();
        }
        return function.apply(jsonObject.get(stringArray[n]));
    }

    public static boolean CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonObject jsonObject, String string, boolean bl) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isBoolean() ? jsonPrimitive.getAsBoolean() : bl;
    }

    public static byte OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, byte by) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonPrimitive.getAsByte() : by;
    }

    public static short OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, short s2) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonPrimitive.getAsShort() : s2;
    }

    public static int OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, int n) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonPrimitive.getAsInt() : n;
    }

    public static long OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, long l) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonPrimitive.getAsLong() : l;
    }

    public static float OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, float f) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonPrimitive.getAsFloat() : f;
    }

    public static double OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, double d) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonPrimitive.getAsDouble() : d;
    }

    public static Number OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, Number number) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? (Number)jsonPrimitive.getAsNumber() : (Number)number;
    }

    public static String CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonObject jsonObject, String string, String string2) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isString() ? jsonPrimitive.getAsString() : string2;
    }

    public static JsonObject OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, JsonObject jsonObject2) {
        JsonObject jsonObject3;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonObject ? (jsonObject3 = (JsonObject)jsonElement) : jsonObject2;
    }

    public static JsonArray OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, JsonArray jsonArray) {
        JsonArray jsonArray2;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonArray ? (jsonArray2 = (JsonArray)jsonElement) : jsonArray;
    }

    public static boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, boolean bl, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isBoolean() ? Boolean.valueOf(jsonPrimitive.getAsBoolean()) : Boolean.valueOf(bl);
        }, stringArray);
    }

    public static byte OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, byte by, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Byte.valueOf(jsonPrimitive.getAsByte()) : Byte.valueOf(by);
        }, stringArray);
    }

    public static short OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, short s2, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Short.valueOf(jsonPrimitive.getAsShort()) : Short.valueOf(s2);
        }, stringArray);
    }

    public static int OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, int n, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Integer.valueOf(jsonPrimitive.getAsInt()) : Integer.valueOf(n);
        }, stringArray);
    }

    public static long OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, long l, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Long.valueOf(jsonPrimitive.getAsLong()) : Long.valueOf(l);
        }, stringArray);
    }

    public static float OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, float f, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Float.valueOf(jsonPrimitive.getAsFloat()) : Float.valueOf(f);
        }, stringArray).floatValue();
    }

    public static double OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, double d, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Double.valueOf(jsonPrimitive.getAsDouble()) : Double.valueOf(d);
        }, stringArray);
    }

    public static Number OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, Number number, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? (Number)jsonPrimitive.getAsNumber() : (Number)number;
        }, stringArray);
    }

    public static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isString() ? jsonPrimitive.getAsString() : string;
        }, stringArray);
    }

    public static JsonObject OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, JsonObject jsonObject2, String ... stringArray) {
        for (String string : stringArray) {
            JsonObject jsonObject3;
            JsonElement jsonElement = jsonObject.get(string);
            if (!(jsonElement instanceof JsonObject)) {
                return jsonObject2;
            }
            jsonObject = jsonObject3 = (JsonObject)jsonElement;
        }
        return jsonObject;
    }

    public static JsonArray OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, JsonArray jsonArray, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject, (JsonElement jsonElement) -> {
            JsonArray jsonArray2;
            return jsonElement instanceof JsonArray ? (jsonArray2 = (JsonArray)jsonElement) : jsonArray;
        }, stringArray);
    }

    public static <T> @NonNull T OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, Function<@Nullable JsonElement, @NonNull T> function, String ... stringArray) {
        int n = stringArray.length - 1;
        for (int i = 0; i < n; ++i) {
            JsonObject jsonObject2;
            String string = stringArray[i];
            JsonElement jsonElement = jsonObject.get(string);
            if (!(jsonElement instanceof JsonObject)) {
                return function.apply(null);
            }
            jsonObject = jsonObject2 = (JsonObject)jsonElement;
        }
        return function.apply(jsonObject.get(stringArray[n]));
    }

    public static Optional<Boolean> RHRIIIOICIOOICOHOIHHIIRORHORIR(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isBoolean() ? Optional.of(jsonPrimitive.getAsBoolean()) : Optional.empty();
    }

    public static Optional<Byte> COIRICIRIIORIRCORHOHICHOHHHRHO(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(jsonPrimitive.getAsByte()) : Optional.empty();
    }

    public static Optional<Short> CRHICOOOCRHRIIHHOHHCRHICHIHROC(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(jsonPrimitive.getAsShort()) : Optional.empty();
    }

    public static OptionalInt IHRRIHORRHOCOIOROOCIHROHHCOIRH(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? OptionalInt.of(jsonPrimitive.getAsInt()) : OptionalInt.empty();
    }

    public static OptionalLong OICHIRCRICRRCCOCCIRIIOCOOHOHCR(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? OptionalLong.of(jsonPrimitive.getAsLong()) : OptionalLong.empty();
    }

    public static Optional<Float> OCOIRIOIHHHOOIRICRIOCRORIIOROI(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(Float.valueOf(jsonPrimitive.getAsFloat())) : Optional.empty();
    }

    public static OptionalDouble CCIHRCIHIIRIRCCRORROORHRRRICCC(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? OptionalDouble.of(jsonPrimitive.getAsDouble()) : OptionalDouble.empty();
    }

    public static Optional<Number> HHIICHROIRHHCIRCIIOCOOHICCRIOC(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(jsonPrimitive.getAsNumber()) : Optional.empty();
    }

    public static Optional<String> HRCICCIHHCRCROOIHHCIIHRHOIHOOI(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isString() ? Optional.of(jsonPrimitive.getAsString()) : Optional.empty();
    }

    public static Optional<JsonObject> IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(JsonObject jsonObject, String string) {
        Optional<JsonObject> optional;
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject2 = (JsonObject)jsonElement;
            optional = Optional.of(jsonObject2);
        } else {
            optional = Optional.empty();
        }
        return optional;
    }

    public static Optional<JsonArray> HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(JsonObject jsonObject, String string) {
        Optional<JsonArray> optional;
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray)jsonElement;
            optional = Optional.of(jsonArray);
        } else {
            optional = Optional.empty();
        }
        return optional;
    }

    public static Optional<Boolean> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isBoolean() ? Optional.of(jsonPrimitive.getAsBoolean()) : Optional.empty();
        }, stringArray);
    }

    public static Optional<Byte> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(jsonPrimitive.getAsByte()) : Optional.empty();
        }, stringArray);
    }

    public static Optional<Short> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(jsonPrimitive.getAsShort()) : Optional.empty();
        }, stringArray);
    }

    public static OptionalInt CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, OptionalInt.empty(), (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? OptionalInt.of(jsonPrimitive.getAsInt()) : OptionalInt.empty();
        }, stringArray);
    }

    public static OptionalLong ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, OptionalLong.empty(), (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? OptionalLong.of(jsonPrimitive.getAsLong()) : OptionalLong.empty();
        }, stringArray);
    }

    public static Optional<Float> HRIIORRRCCIIHRRIOHOHHIHROCIOHI(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(Float.valueOf(jsonPrimitive.getAsFloat())) : Optional.empty();
        }, stringArray);
    }

    public static OptionalDouble OOOIOHCCCRHHIIRHHIORRIOIRORICO(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, OptionalDouble.empty(), (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? OptionalDouble.of(jsonPrimitive.getAsDouble()) : OptionalDouble.empty();
        }, stringArray);
    }

    public static Optional<Number> CRIHCRIRROOHHOHCCHOCIICHHIRRHR(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(jsonPrimitive.getAsNumber()) : Optional.empty();
        }, stringArray);
    }

    public static Optional<String> RRHICHRIRRRCORIIIOICHIOIROCCRO(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject, (JsonElement jsonElement) -> {
            JsonPrimitive jsonPrimitive;
            return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isString() ? Optional.of(jsonPrimitive.getAsString()) : Optional.empty();
        }, stringArray);
    }

    public static Optional<JsonObject> OHICCRROROHOORIOHHOIHIHHIRCOHC(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject, (JsonElement jsonElement) -> {
            Optional<Object> optional;
            if (jsonElement instanceof JsonObject) {
                JsonObject jsonObject = (JsonObject)jsonElement;
                optional = Optional.of(jsonObject);
            } else {
                optional = Optional.empty();
            }
            return optional;
        }, stringArray);
    }

    public static Optional<JsonArray> OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject, (JsonElement jsonElement) -> {
            Optional<Object> optional;
            if (jsonElement instanceof JsonArray) {
                JsonArray jsonArray = (JsonArray)jsonElement;
                optional = Optional.of(jsonArray);
            } else {
                optional = Optional.empty();
            }
            return optional;
        }, stringArray);
    }

    public static <T> Optional<T> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, Function<JsonElement, Optional<T>> function, String ... stringArray) {
        int n = stringArray.length - 1;
        for (int i = 0; i < n; ++i) {
            JsonObject jsonObject2;
            String string = stringArray[i];
            JsonElement jsonElement = jsonObject.get(string);
            if (!(jsonElement instanceof JsonObject)) {
                return Optional.empty();
            }
            jsonObject = jsonObject2 = (JsonObject)jsonElement;
        }
        return function.apply(jsonObject.get(stringArray[n]));
    }

    private static <T> T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, T t2, Function<JsonElement, T> function, String ... stringArray) {
        int n = stringArray.length - 1;
        for (int i = 0; i < n; ++i) {
            JsonObject jsonObject2;
            String string = stringArray[i];
            JsonElement jsonElement = jsonObject.get(string);
            if (!(jsonElement instanceof JsonObject)) {
                return t2;
            }
            jsonObject = jsonObject2 = (JsonObject)jsonElement;
        }
        return function.apply(jsonObject.get(stringArray[n]));
    }

    public static JsonElement RCORHCHCCORHIOICHIHCOOHHHOOHHH(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null) {
            throw new JSONException("Failed to find key \"" + string + "\" in: \"" + String.valueOf(jsonObject) + "\"");
        }
        return jsonElement;
    }

    public static boolean HRHHIHCRCCIORIOOIIHROOIIRHIOHH(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isBoolean()) {
            return jsonPrimitive.getAsBoolean();
        }
        throw new JSONException("Key \"" + string + "\" was the wrong type in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static byte ORRHOCCIOCCOHRHRRCRHRCROROCIOI(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsByte();
        }
        throw new JSONException("Key \"" + string + "\" was the wrong type in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static short CORCRIRHROCICICHRHCIRCIHRHCIIO(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsShort();
        }
        throw new JSONException("Key \"" + string + "\" was the wrong type in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static int ORROHCOIIRHIHRRRICICIHOOCIOIRO(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsInt();
        }
        throw new JSONException("Key \"" + string + "\" was the wrong type in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static long CICIOCIOOCROCIORCRHOHHRRIOOHHI(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsLong();
        }
        throw new JSONException("Key \"" + string + "\" was the wrong type in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static float COCICIOHOOIIHHHIRCHORHIIHOHRIR(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsFloat();
        }
        throw new JSONException("Key \"" + string + "\" was the wrong type in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static double OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsDouble();
        }
        throw new JSONException("Key \"" + string + "\" was the wrong type in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static String HHHIHHHCCHIORIOORIHOICHOORCOOR(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isString()) {
            return jsonPrimitive.getAsString();
        }
        throw new JSONException("Key \"" + string + "\" was the wrong type in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static JsonObject RCRCIRCCHIIHOCCRRICHICCCRHRHIH(JsonObject jsonObject, String string) {
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject2 = (JsonObject)jsonElement;
            return jsonObject2;
        }
        throw new JSONException("Key \"" + string + "\" was the wrong type in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static JsonArray CCHRCIIOCOOCHICHORRHRRORCHOIOH(JsonObject jsonObject, String string) {
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray)jsonElement;
            return jsonArray;
        }
        throw new JSONException("Key \"" + string + "\" was the wrong type in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static JsonElement COCIOCRRHIIRIROIHICIROOIIHCHIR(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, CROHIIIHCIROOIIIRHORHOIIHOICHO::RCORHCHCCORHIOICHIHCOOHHHOOHHH, stringArray);
    }

    public static boolean HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, CROHIIIHCIROOIIIRHORHOIIHOICHO::HRHHIHCRCCIORIOOIIHROOIIRHIOHH, stringArray);
    }

    public static byte ROHRORIOICHORHHHCRCIIRRHCCCOIR(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, CROHIIIHCIROOIIIRHORHOIIHOICHO::ORRHOCCIOCCOHRHRRCRHRCROROCIOI, stringArray);
    }

    public static short COOCOOOHIOOOOCHRIRIRORHOHIOCHR(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, CROHIIIHCIROOIIIRHORHOIIHOICHO::CORCRIRHROCICICHRHCIRCIHRHCIIO, stringArray);
    }

    public static int RHRIIIOICIOOICOHOIHHIIRORHORIR(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, CROHIIIHCIROOIIIRHORHOIIHOICHO::ORROHCOIIRHIHRRRICICIHOOCIOIRO, stringArray);
    }

    public static long COIRICIRIIORIRCORHOHICHOHHHRHO(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, CROHIIIHCIROOIIIRHORHOIIHOICHO::CICIOCIOOCROCIORCRHOHHRRIOOHHI, stringArray);
    }

    public static float CRHICOOOCRHRIIHHOHHCRHICHIHROC(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, CROHIIIHCIROOIIIRHORHOIIHOICHO::COCICIOHOOIIHHHIRCHORHIIHOHRIR, stringArray).floatValue();
    }

    public static double IHRRIHORRHOCOIOROOCIHROHHCOIRH(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, CROHIIIHCIROOIIIRHORHOIIHOICHO::OIHIOOCCCHCCROOIHIRCOIIRRRHRCC, stringArray);
    }

    public static String OICHIRCRICRRCCOCCIRIIOCOOHOHCR(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, CROHIIIHCIROOIIIRHORHOIIHOICHO::HHHIHHHCCHIORIOORIHOICHOORCOOR, stringArray);
    }

    public static JsonObject OCOIRIOIHHHOOIRICRIOCRORIIOROI(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, CROHIIIHCIROOIIIRHORHOIIHOICHO::RCRCIRCCHIIHOCCRRICHICCCRHRHIH, stringArray);
    }

    public static JsonArray CCIHRCIHIIRIRCCRORROORHRRRICCC(JsonObject jsonObject, String ... stringArray) {
        return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, CROHIIIHCIROOIIIRHORHOIIHOICHO::CCHRCIIOCOOCHICHORRHRRORCHOIOH, stringArray);
    }

    public static <T> @NonNull T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, BiFunction<JsonObject, String, @NonNull T> biFunction, String ... stringArray) {
        int n = stringArray.length - 1;
        for (int i = 0; i < n; ++i) {
            String string = stringArray[i];
            jsonObject = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(jsonObject, string);
        }
        return biFunction.apply(jsonObject, stringArray[n]);
    }

    public static <T> T[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, Function<JsonElement, T> function) {
        List<JsonElement> list = jsonArray.asList();
        Object[] objectArray = new Object[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            objectArray[i] = function.apply(list.get(i));
        }
        return objectArray;
    }

    public static <T> T[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, Function<JsonElement, T> function) {
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray)jsonElement;
            return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, function);
        }
        return new Object[0];
    }

    public static <T> T[] OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, String string, Function<JsonElement, T> function) {
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray)jsonElement;
            return CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, function);
        }
        throw new JSONException("Key \"" + string + "\" isn't a array in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static <T> List<T> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, Function<JsonElement, @Nullable T> function) {
        Object object = jsonObject.get(string);
        if (object instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray)object;
            object = jsonArray.asList();
            ArrayList<T> arrayList = new ArrayList<T>(object.size());
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                JsonElement jsonElement = (JsonElement)iterator.next();
                T t2 = function.apply(jsonElement);
                if (t2 == null) continue;
                arrayList.add(t2);
            }
            return arrayList;
        }
        return List.of();
    }

    public static <T> List<T> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonObject jsonObject, String string, Function<JsonElement, @Nullable T> function) {
        Object object = CROHIIIHCIROOIIIRHORHOIIHOICHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH(jsonObject, string);
        if (object instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray)object;
            object = jsonArray.asList();
            ArrayList<T> arrayList = new ArrayList<T>(object.size());
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                JsonElement jsonElement = (JsonElement)iterator.next();
                T t2 = function.apply(jsonElement);
                if (t2 == null) continue;
                arrayList.add(t2);
            }
            return arrayList;
        }
        throw new JSONException("Key \"" + string + "\" isn't a list in: \"" + String.valueOf(jsonObject) + "\"");
    }

    public static Optional<JsonElement> IROOICRHIOHHCHCHOCCRCROCRRCOHR(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? Optional.empty() : Optional.of(jsonElement);
    }

    public static <T> Optional<T> ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonObject jsonObject, String string, Function<JsonElement, T> function) {
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return Optional.empty();
        }
        return Optional.of(function.apply(jsonElement));
    }

    public static JsonElement IHIHROICRRHCROCIIIOOHIIHICORIH(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null) {
            throw new JSONException("Failed to find key \"" + string + "\" in: \"" + String.valueOf(jsonObject) + "\"");
        }
        if (jsonElement.isJsonNull()) {
            throw new JSONException("Key \"" + string + "\" is null in: \"" + String.valueOf(jsonObject) + "\"");
        }
        return jsonElement;
    }

    public static <T> T HRIIORRRCCIIHRRIOHOHHIHROCIOHI(JsonObject jsonObject, String string, Function<JsonElement, T> function) {
        return function.apply(CROHIIIHCIROOIIIRHORHOIIHOICHO.IHIHROICRRHCROCIIIOOHIIHICORIH(jsonObject, string));
    }

    @Nullable
    public static JsonElement ORHHHIOORROROCCHCIRHHCIHHHIHRC(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() ? null : jsonElement;
    }

    @Nullable
    public static <T> T OOOIOHCCCRHHIIRHHIORRIOIRORICO(JsonObject jsonObject, String string, Function<@NotNull JsonElement, T> function) {
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return null;
        }
        return function.apply(jsonElement);
    }

    public static boolean COCRHOOHOCCIIRORRHHCRCHOHHCHCI(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement != null && !jsonElement.isJsonNull();
    }

    public static boolean HRIOHIIRHHRHHCRORHHIIIICCRRICC(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement != null && jsonElement.isJsonNull()) {
            jsonObject.remove(string);
            return true;
        }
        return false;
    }

    @Nullable
    public static JsonElement HHOROIOROHOCRHCRCCCHORRCIORIRI(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return null;
        }
        return jsonObject.remove(string);
    }

    @Nullable
    public static <T> T CRIHCRIRROOHHOHCCHOCIICHHIRRHR(JsonObject jsonObject, String string, Function<@NotNull JsonElement, T> function) {
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return null;
        }
        return function.apply(jsonObject.remove(string));
    }

    public static Optional<Boolean> HIHIOORROORIICRIHCRIIHRRHIRHOR(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isBoolean() ? Optional.of(jsonObject.remove(string).getAsBoolean()) : Optional.empty();
    }

    public static Optional<Byte> IRIRRICCOHORHCCCIIOHOOCOIIROHI(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(jsonObject.remove(string).getAsByte()) : Optional.empty();
    }

    public static Optional<Short> RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(jsonObject.remove(string).getAsShort()) : Optional.empty();
    }

    public static OptionalInt CROHIIIHCIROOIIIRHORHOIIHOICHO(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? OptionalInt.of(jsonObject.remove(string).getAsInt()) : OptionalInt.empty();
    }

    public static OptionalLong RRIIHIRHRCOROIRHHIRRIROHCOCRRH(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? OptionalLong.of(jsonObject.remove(string).getAsLong()) : OptionalLong.empty();
    }

    public static Optional<Float> HCHOIHIRCROIOHHRHIOIOIOORRRIRC(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(Float.valueOf(jsonObject.remove(string).getAsFloat())) : Optional.empty();
    }

    public static OptionalDouble HHRORCOIORCORROCIRORIIOROOCOHC(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? OptionalDouble.of(jsonObject.remove(string).getAsDouble()) : OptionalDouble.empty();
    }

    public static Optional<Number> IIOCHICCOCIOOHOOIRIROHRHHIOIHH(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Optional.of(jsonObject.remove(string).getAsNumber()) : Optional.empty();
    }

    public static Optional<String> RROCCHHCCCHHOOHOIIHHHRRICIROHO(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isString() ? Optional.of(jsonObject.remove(string).getAsString()) : Optional.empty();
    }

    public static Optional<JsonObject> CCHCCRIHHCROOCROOIHHOOORCOOHIO(JsonObject jsonObject, String string) {
        return jsonObject.get(string) instanceof JsonObject ? Optional.of(jsonObject.remove(string).getAsJsonObject()) : Optional.empty();
    }

    public static Optional<JsonArray> HCRCOOIIRICOIRIOORHHHHIICHIRCC(JsonObject jsonObject, String string) {
        return jsonObject.get(string) instanceof JsonArray ? Optional.of(jsonObject.remove(string).getAsJsonArray()) : Optional.empty();
    }

    @Nullable
    public static Boolean IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isBoolean() ? Boolean.valueOf(jsonObject.remove(string).getAsBoolean()) : null;
    }

    @Nullable
    public static Byte CROHOCIHCIORCIRRCHOHHRORIOHRHH(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Byte.valueOf(jsonObject.remove(string).getAsByte()) : null;
    }

    @Nullable
    public static Short IOOIRIRICCIHRCHRIRIROHIRHICROH(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Short.valueOf(jsonObject.remove(string).getAsShort()) : null;
    }

    @Nullable
    public static Integer RCIHRICOHHRRCHICIICHOHCCIROROH(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Integer.valueOf(jsonObject.remove(string).getAsInt()) : null;
    }

    @Nullable
    public static Long RHOIROOICIIRHHIHICCHOCCHIOHROO(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Long.valueOf(jsonObject.remove(string).getAsLong()) : null;
    }

    @Nullable
    public static Float RIHCHRHCOIHIIOIRIHOROCOCCCROHH(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Float.valueOf(jsonObject.remove(string).getAsFloat()) : null;
    }

    @Nullable
    public static Double COCOIIIHIRCIHIRRROHHRIRIHHOOCR(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? Double.valueOf(jsonObject.remove(string).getAsDouble()) : null;
    }

    @Nullable
    public static Number RCOROIRCCIOOIOHIOICHOHIHCRIRRO(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? (Number)jsonObject.remove(string).getAsNumber() : (Number)null;
    }

    @Nullable
    public static String ROOHICICCOOOCHOHCCRCCIRHCHOHCI(JsonObject jsonObject, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isString() ? jsonObject.remove(string).getAsString() : null;
    }

    @Nullable
    public static JsonObject RRIRRIHICRHRRHORRCIRIRRCRHHROR(JsonObject jsonObject, String string) {
        return jsonObject.get(string) instanceof JsonObject ? jsonObject.remove(string).getAsJsonObject() : null;
    }

    @Nullable
    public static JsonArray HCIOHOHIHCHRRCORCCHRICCRRHICII(JsonObject jsonObject, String string) {
        return jsonObject.get(string) instanceof JsonArray ? jsonObject.remove(string).getAsJsonArray() : null;
    }

    public static boolean ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonObject jsonObject, String string, boolean bl) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isBoolean() ? jsonObject.remove(string).getAsBoolean() : bl;
    }

    public static byte CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, byte by) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonObject.remove(string).getAsByte() : by;
    }

    public static short CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, short s2) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonObject.remove(string).getAsShort() : s2;
    }

    public static int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, int n) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonObject.remove(string).getAsInt() : n;
    }

    public static long CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, long l) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonObject.remove(string).getAsLong() : l;
    }

    public static float CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, float f) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonObject.remove(string).getAsFloat() : f;
    }

    public static double CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, double d) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? jsonObject.remove(string).getAsDouble() : d;
    }

    public static Number CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, Number number) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber() ? (Number)jsonObject.remove(string).getAsNumber() : (Number)number;
    }

    @NotNull
    public static String ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonObject jsonObject, String string, @NotNull String string2) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isString() ? jsonObject.remove(string).getAsString() : string2;
    }

    @NotNull
    public static JsonObject CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, @NotNull JsonObject jsonObject2) {
        return jsonObject.get(string) instanceof JsonObject ? jsonObject.remove(string).getAsJsonObject() : jsonObject2;
    }

    @NotNull
    public static JsonArray CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, String string, @NotNull JsonArray jsonArray) {
        return jsonObject.get(string) instanceof JsonArray ? jsonObject.remove(string).getAsJsonArray() : jsonArray;
    }

    public static boolean HRIIORRRCCIIHRRIOHOHHIHROCIOHI(JsonObject jsonObject, String string, String string2) {
        JsonElement jsonElement;
        if (!string.equals(string2) && (jsonElement = jsonObject.get(string)) != null && !jsonElement.isJsonNull()) {
            jsonObject.remove(string);
            jsonObject.add(string2, jsonElement);
            return true;
        }
        return false;
    }

    public static JsonElement CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, int n, JsonElement jsonElement) {
        JsonElement jsonElement2 = jsonArray.get(n);
        if (jsonElement2 == null) {
            return jsonElement;
        }
        return jsonElement2;
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, int n, boolean bl) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n, (JsonElement)null);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isBoolean()) {
            return jsonPrimitive.getAsBoolean();
        }
        return bl;
    }

    public static byte CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, int n, byte by) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n, (JsonElement)null);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsByte();
        }
        return by;
    }

    public static short CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, int n, short s2) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n, (JsonElement)null);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsShort();
        }
        return s2;
    }

    public static int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, int n, int n2) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n, (JsonElement)null);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsInt();
        }
        return n2;
    }

    public static float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, int n, float f) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n, (JsonElement)null);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsFloat();
        }
        return f;
    }

    public static double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, int n, double d) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n, (JsonElement)null);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsDouble();
        }
        return d;
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, int n, String string) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n, (JsonElement)null);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isString()) {
            return jsonPrimitive.getAsString();
        }
        return string;
    }

    public static JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, int n, JsonObject jsonObject) {
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n, (JsonElement)null);
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject2 = (JsonObject)jsonElement;
            return jsonObject2;
        }
        return jsonObject;
    }

    public static JsonArray CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, int n, JsonArray jsonArray2) {
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n, (JsonElement)null);
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray3 = (JsonArray)jsonElement;
            return jsonArray3;
        }
        return jsonArray2;
    }

    public static JsonElement CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, int n) {
        JsonElement jsonElement = jsonArray.get(n);
        if (jsonElement == null) {
            throw new JSONException("Failed to find index \"" + n + "\" in: \"" + String.valueOf(jsonArray) + "\"");
        }
        return jsonElement;
    }

    public static boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonArray jsonArray, int n) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isBoolean()) {
            return jsonPrimitive.getAsBoolean();
        }
        throw new JSONException("Index \"" + n + "\" was the wrong type in: \"" + String.valueOf(jsonArray) + "\"");
    }

    public static byte CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonArray jsonArray, int n) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsByte();
        }
        throw new JSONException("Index \"" + n + "\" was the wrong type in: \"" + String.valueOf(jsonArray) + "\"");
    }

    public static short CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonArray jsonArray, int n) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsShort();
        }
        throw new JSONException("Index \"" + n + "\" was the wrong type in: \"" + String.valueOf(jsonArray) + "\"");
    }

    public static int ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonArray jsonArray, int n) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsInt();
        }
        throw new JSONException("Index \"" + n + "\" was the wrong type in: \"" + String.valueOf(jsonArray) + "\"");
    }

    public static float HRIIORRRCCIIHRRIOHOHHIHROCIOHI(JsonArray jsonArray, int n) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsFloat();
        }
        throw new JSONException("Index \"" + n + "\" was the wrong type in: \"" + String.valueOf(jsonArray) + "\"");
    }

    public static double OOOIOHCCCRHHIIRHHIORRIOIRORICO(JsonArray jsonArray, int n) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isNumber()) {
            return jsonPrimitive.getAsDouble();
        }
        throw new JSONException("Index \"" + n + "\" was the wrong type in: \"" + String.valueOf(jsonArray) + "\"");
    }

    public static String CRIHCRIRROOHHOHCCHOCIICHHIRRHR(JsonArray jsonArray, int n) {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n);
        if (jsonElement instanceof JsonPrimitive && (jsonPrimitive = (JsonPrimitive)jsonElement).isString()) {
            return jsonPrimitive.getAsString();
        }
        throw new JSONException("Index \"" + n + "\" was the wrong type in: \"" + String.valueOf(jsonArray) + "\"");
    }

    public static JsonObject RRHICHRIRRRCORIIIOICHIOIROCCRO(JsonArray jsonArray, int n) {
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n);
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject)jsonElement;
            return jsonObject;
        }
        throw new JSONException("Index \"" + n + "\" was the wrong type in: \"" + String.valueOf(jsonArray) + "\"");
    }

    public static JsonArray OHICCRROROHOORIOHHOIHIHHIRCOHC(JsonArray jsonArray, int n) {
        JsonElement jsonElement = CROHIIIHCIROOIIIRHORHOIIHOICHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonArray, n);
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray2 = (JsonArray)jsonElement;
            return jsonArray2;
        }
        throw new JSONException("Index \"" + n + "\" was the wrong type in: \"" + String.valueOf(jsonArray) + "\"");
    }

    @Generated
    private CROHIIIHCIROOIIIRHORHOIIHOICHO() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

