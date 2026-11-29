/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements Serializable {
    private final static long IIOCOCCHCHIHIOOHRCCCHHHRHCOCHH = 1L;
    private final static Set<String> HIHCOOHRHIORRCCCCCOOHCIRORRHHH = new HashSet<String>(Arrays.asList("false", "False", "FALSE", "n", "N", "no", "No", "NO", "null", "Null", "NULL", "on", "On", "ON", "off", "Off", "OFF", "true", "True", "TRUE", "y", "Y", "yes", "Yes", "YES"));

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public abstract boolean HHCICRIICOCCROCOHOICIIRIHCIRIH(String var1);

    public abstract boolean HOIRORHHRRIRRHCCRHCOOHRCRRORHC(String var1);

    protected boolean RCOIHIOIHCCOIRHRRIRRHIIICOHHHO(String string) {
        if (string.length() == 0) {
            return true;
        }
        return this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(string.charAt(0), string);
    }

    protected boolean COOCOOOHIOOOOCHRIRIRORHOHIOCHR(int n, String string) {
        switch (n) {
            case 70: 
            case 78: 
            case 79: 
            case 84: 
            case 89: 
            case 102: 
            case 110: 
            case 111: 
            case 116: 
            case 121: {
                return HIHCOOHRHIORRCCCCCOOHCIRORRHHH.contains(string);
            }
            case 126: {
                return true;
            }
        }
        return false;
    }

    protected boolean HICRCIHORCCCHRIRRRHICCCRHHOORR(String string) {
        if (string.length() > 0) {
            return this.RHRIIIOICIOOICOHOIHHIIRORHORIR(string.charAt(0), string);
        }
        return false;
    }

    protected boolean RHRIIIOICIOOICOHOIHHIIRORHORIR(int n, String string) {
        switch (n) {
            case 43: 
            case 45: 
            case 46: 
            case 48: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: {
                return true;
            }
        }
        return false;
    }

    protected boolean IRRCOROOROOHCCIRRICCRHRHOCROCO(String string) {
        int n = string.length();
        block5: for (int i = 0; i < n; ++i) {
            switch (string.charAt(i)) {
                case ',': 
                case '[': 
                case ']': 
                case '{': 
                case '}': {
                    return true;
                }
                case '#': {
                    char c;
                    if (i <= 0 || ' ' != (c = string.charAt(i - 1)) && '\t' != c) continue block5;
                    return true;
                }
                case ':': {
                    char c;
                    if (i >= n - 1 || ' ' != (c = string.charAt(i + 1)) && '\t' != c) continue block5;
                    return true;
                }
            }
        }
        return false;
    }

    protected boolean CIIRHHRCCORIIIHRORCRRCHRRRRIOO(String string) {
        int n = string.length();
        for (int i = 0; i < n; ++i) {
            char c = string.charAt(i);
            if (c >= ' ') continue;
            return true;
        }
        return false;
    }

    static {
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Serializable {
        private final static long IHIRCROIIHOICRCCHOCRCHHHRHCOCR = 1L;
        private final static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRCRCROCRHCCRICCIHCCOCORIHOIRH = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IOHRRRRROHICHHRIOHCCHRRRIIRHOI() {
            return IRCRCROCRHCCRICCIHCCOCORIHOIRH;
        }

        @Override
        public boolean HHCICRIICOCCROCOHOICIIRIHCIRIH(String string) {
            return this.RCOIHIOIHCCOIRHRRIRRHIIICOHHHO(string) || this.HICRCIHORCCCHRIRRRHICCCRHHOORR(string) || this.CIIRHHRCCORIIIHRORCRRCHRRRRIOO(string);
        }

        @Override
        public boolean HOIRORHHRRIRRHCCRHCOOHRCRRORHC(String string) {
            return this.RCOIHIOIHCCOIRHRRIRRHIIICOHHHO(string) || this.IRRCOROOROOHCCIRRICCRHRHOCROCO(string);
        }

        static {
        }
    }
}

