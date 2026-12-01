/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import lombok.Generated;

public final class HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH {
    public static String RHHOHRCHRIOIHCHRICCRHRICIOHIIO(String string) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(string.getBytes(StandardCharsets.UTF_8));
        gZIPOutputStream.close();
        return Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
    }

    public static String IROICCIOOIIIRCIRICHOOOHCHCORIC(String string) {
        String string2;
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(string.getBytes())));
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)gZIPInputStream, StandardCharsets.UTF_8));
        StringBuilder stringBuilder = new StringBuilder();
        while ((string2 = bufferedReader.readLine()) != null) {
            stringBuilder.append(string2);
        }
        return stringBuilder.toString();
    }

    @Generated
    private HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

