/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.io.FilenameUtils
 */
package com.moonsworth.lunar.client.util;

import java.net.URL;
import lombok.Generated;
import org.apache.commons.io.FilenameUtils;

public final class RRIRRIHICRHRRHORRCIRIRRCRHHROR {
    public static String COCRCHCOORIIIORHRRCHIRIOICHORH(String string) throws java.net.MalformedURLException {
        String string2 = FilenameUtils.getExtension((String)new URL(string).getPath());
        return RRIRRIHICRHRRHORRCIRIRRCRHHROR.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(string2, "application/octet-stream");
    }

    public static String IOICROOICIIOOHHOIIOHCOHHIHIORR(String string) {
        if (string == null) {
            return null;
        }
        String string2 = FilenameUtils.getExtension((String)string);
        String string3 = RRIRRIHICRHRRHORRCIRIRRCRHHROR.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(string2, null);
        if (string3 != null && string3.startsWith("image/")) {
            return string3;
        }
        return null;
    }

    private static String CHHOCHRCRRORIOIHOOCCCHIHRIHROC(String string, String string2) {
        if (string == null || string.isEmpty()) {
            return string2;
        }
        return switch (string.toLowerCase()) {
            case "png", "imgsrc" -> "image/png";
            case "jpeg", "jpg" -> "image/jpeg";
            case "gif" -> "image/gif";
            case "webp" -> "image/webp";
            case "html" -> "text/html";
            case "js" -> "application/javascript";
            case "css" -> "text/css";
            case "svg" -> "image/svg+xml";
            case "ttf" -> "font/ttf";
            default -> string2;
        };
    }

    @Generated
    private RRIRRIHICRHRRHORRCIRIRRCRHHROR() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
