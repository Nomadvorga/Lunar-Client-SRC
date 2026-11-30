/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.List;
import java.util.Map;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends RuntimeException {
    static final private long HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH = 1L;
    private int code = 0;
    private Map<String, List<String>> HOCOROROOHOOCRHOROHHCIOOHIIIRO = null;
    private String HHCRICOHICCHRIORHROHRICHRCRRCH = null;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Throwable throwable) {
        super(throwable);
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string) {
        super(string);
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, Throwable throwable, int n, Map<String, List<String>> map, String string2) {
        super(string, throwable);
        this.code = n;
        this.HOCOROROOHOOCRHOROHHCIOOHIIIRO = map;
        this.HHCRICOHICCHRIORHROHRICHRCRRCH = string2;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, int n, Map<String, List<String>> map, String string2) {
        this(string, (Throwable)null, n, map, string2);
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, Throwable throwable, int n, Map<String, List<String>> map) {
        this(string, throwable, n, map, null);
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, Map<String, List<String>> map, String string) {
        this("Response Code: " + n + " Response Body: " + string, (Throwable)null, n, map, string);
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, String string) {
        super(string);
        this.code = n;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, String string, Map<String, List<String>> map, String string2) {
        this(n, string);
        this.HOCOROROOHOOCRHOROHHCIOOHIIIRO = map;
        this.HHCRICOHICCHRIORHROHRICHRCRRCH = string2;
    }

    public int getCode() {
        return this.code;
    }

    public Map<String, List<String>> COCOIIIHIRCIHIRRROHHRIRIHHOOCR() {
        return this.HOCOROROOHOOCRHOROHHCIOOHIIIRO;
    }

    public String RCOROIRCCIOOIOHIOICHOHIHCRIRRO() {
        return this.HHCRICOHICCHRIORHROHRICHRCRRCH;
    }

    @Override
    public String getMessage() {
        return String.format("Message: %s%nHTTP response code: %s%nHTTP response body: %s%nHTTP response headers: %s", super.getMessage(), this.getCode(), this.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(), this.COCOIIIHIRCIHIRRROHHRIRIHHOOCR());
    }
}

