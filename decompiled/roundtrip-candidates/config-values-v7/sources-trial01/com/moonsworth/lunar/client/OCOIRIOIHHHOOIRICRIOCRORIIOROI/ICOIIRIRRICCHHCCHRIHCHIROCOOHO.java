/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    private static final Map<String, Pattern> OROHCRCRIIOOOHIOCOHCIHROCOICCR = new HashMap<String, Pattern>();

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Pattern pattern) {
        OROHCRCRIIOOOHIOCOHCIHROCOICCR.put(string.toLowerCase(), pattern);
    }

    public static Collection<Pattern> ROHCHIIIIIHHCIICHICHIORHIRRCOO() {
        return OROHCRCRIIOOOHIOCOHCIHROCOICCR.values();
    }

    static {
    }
}

