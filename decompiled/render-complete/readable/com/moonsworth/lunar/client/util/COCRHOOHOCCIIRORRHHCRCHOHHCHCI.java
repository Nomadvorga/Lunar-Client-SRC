/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import lombok.Generated;
import org.json.JSONObject;

public final class COCRHOOHOCCIIRORRHHCRCHOHHCHCI {
    final static public int CROCIROHIIRHROHOOCRCRCORRCRHOC = 10;

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, HttpRequest.Builder builder, Consumer<JsonObject> consumer) {
        COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, builder, consumer, null);
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, HttpRequest.Builder builder, Consumer<JsonObject> consumer, Consumer<Throwable> consumer2) {
        block2: {
            try {
                URI uRI = new URI(string);
                builder.uri(uRI).timeout(Duration.ofSeconds(10L));
                HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).build().sendAsync(builder.build(), HttpResponse.BodyHandlers.ofString()).orTimeout(10L, TimeUnit.SECONDS).handleAsync((httpResponse, throwable) -> {
                    if (throwable != null) {
                        if (consumer2 != null) {
                            consumer2.accept((Throwable)throwable);
                        }
                    } else {
                        JsonElement jsonElement = new JsonParser().parse((String)httpResponse.body());
                        if (jsonElement.isJsonObject()) {
                            try {
                                consumer.accept(jsonElement.getAsJsonObject());
                            }
                            catch (Exception exception) {
                                if (consumer2 != null) {
                                    consumer2.accept(exception);
                                }
                            }
                        } else if (consumer2 != null) {
                            consumer2.accept(new NullPointerException("object was not a JsonObject"));
                        }
                    }
                    return null;
                });
            }
            catch (Exception exception) {
                if (consumer2 == null) break block2;
                consumer2.accept(exception);
            }
        }
    }

    public static HttpRequest.BodyPublisher IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(Map<Object, Object> map) {
        return HttpRequest.BodyPublishers.ofString(new JSONObject(map).toString());
    }

    public static HttpRequest.BodyPublisher HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(Map<Object, Object> map) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append("&");
            }
            stringBuilder.append(URLEncoder.encode(entry.getKey().toString(), StandardCharsets.UTF_8));
            stringBuilder.append("=");
            stringBuilder.append(URLEncoder.encode(entry.getValue().toString(), StandardCharsets.UTF_8));
        }
        return HttpRequest.BodyPublishers.ofString(stringBuilder.toString());
    }

    public static HttpRequest.BodyPublisher OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, Map<Object, Object> map) {
        ArrayList<byte[]> arrayList = new ArrayList<byte[]>();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\r\n--").append(string).append("\r\n");
            stringBuilder.append("Content-Disposition: form-data; name=\"").append(entry.getKey()).append("\"");
            Object object = entry.getValue();
            if (object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
                stringBuilder.append("; filename=\"").append(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.filename()).append("\"\r\n");
                stringBuilder.append("Content-Type: ").append(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOOHCRIOCRORCHIHOCORIHCIOHIHI()).append("\r\n\r\n");
                arrayList.add(stringBuilder.toString().getBytes(StandardCharsets.UTF_8));
                arrayList.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOORCOOIHHICHHHHHRRHHCORORCIRO());
                continue;
            }
            stringBuilder.append("\r\n\r\n");
            stringBuilder.append(entry.getValue());
            arrayList.add(stringBuilder.toString().getBytes(StandardCharsets.UTF_8));
        }
        arrayList.add(("\r\n--" + string + "--\r\n").getBytes(StandardCharsets.UTF_8));
        return HttpRequest.BodyPublishers.ofByteArrays(arrayList);
    }

    public static String RCIIRRHOOCOOOCCCHRCHHIIOIHRHOH() {
        return UUID.randomUUID().toString();
    }

    public static String ICIIOOROOCRCCIHHHHIRCROIHCHHRH(String string) {
        return string.startsWith("http://") || string.startsWith("https://") ? string : "http://" + string;
    }

    public static String IIORCRCHCICRRCCOOICIRHHROROORI(String string) {
        return string.startsWith("wss://") ? string : "wss://" + string;
    }

    @Generated
    private COCRHOOHOCCIIRORRHHCRCHOHHCHCI() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final String filename;
        private final String CRHOHIRRHOCCHIHCIHHHHHCIICIIOC;
        private final byte[] CIRIICCHHOCIHRRHCIRORCIOIHIORO;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, byte[] byArray) {
            super();
            this.filename = string;
            this.CRHOHIRRHOCCHIHCIHHHHHCIICIIOC = string2;
            this.CIRIICCHHOCIHRRHCIRORCIOIHIORO = byArray;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "filename;contentType;data", "filename", "CRHOHIRRHOCCHIHCIHHHHHCIICIIOC", "CIRIICCHHOCIHRRHCIRORCIOIHIORO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "filename;contentType;data", "filename", "CRHOHIRRHOCCHIHCIHHHHHCIICIIOC", "CIRIICCHHOCIHRRHCIRORCIOIHIORO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "filename;contentType;data", "filename", "CRHOHIRRHOCCHIHCIHHHHHCIICIIOC", "CIRIICCHHOCIHRRHCIRORCIOIHIORO"}, this, object);
        }

        public String filename() {
            return this.filename;
        }

        public String IOOOHCRIOCRORCHIHOCORIHCIOHIHI() {
            return this.CRHOHIRRHOCCHIHCIHHHHHCIICIIOC;
        }

        public byte[] IOORCOOIHHICHHHHHRRHHCORORCIRO() {
            return this.CIRIICCHHOCIHRRHCIRORCIOIHIORO;
        }
    }
}

