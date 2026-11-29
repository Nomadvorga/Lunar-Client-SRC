/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.io.File;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
implements Serializable {
    private static final long RCRIIRRRRHCIIIOCIRCCIOIOROHCCC = 1L;
    protected static final ICOIIRIRRICCHHCCHRIHCHIROCOOHO RIIHIORIROICIROOICHIRHHHHOORCR = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(false, null);
    public static final int HRIRHRIIRCICCHOOHHOOHCRRIHRICI = 500;
    protected final transient Object OIICICROHIRICOIHROIOCIICOCOCOR;
    protected final int OIOICIIRICIRCRCHRHHHRCROCRIRHR;
    protected final int CHICOCIOCCRRCCRCOHRHHROHOIOHII;
    protected final boolean IRCORORRCIOCHRIICCRCIHIRIIOIRH;

    protected ICOIIRIRRICCHHCCHRIHCHIROCOOHO(boolean bl, Object object) {
        this(bl, object, -1, -1);
    }

    protected ICOIIRIRRICCHHCCHRIHCHIROCOOHO(boolean bl, Object object, int n, int n2) {
        super();
        this.IRCORORRCIOCHRIICCRCIHIRIIOIRH = bl;
        this.OIICICROHIRICOIHROIOCIICOCOCOR = object;
        this.OIOICIIRICIRCRCHRHHHRCROCRIRHR = n;
        this.CHICOCIOCCRRCCRCOHRHHROHOIOHII = n2;
    }

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO CRHCRIOCICCIHHICHCHHCHOCOOOCOC() {
        return RIIHIORIROICIROOICHIRHHHHOORCR;
    }

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl, Object object) {
        return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(bl, object);
    }

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl, Object object, int n, int n2) {
        return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(bl, object, n, n2);
    }

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(boolean bl, Object object) {
        if (object instanceof ICOIIRIRRICCHHCCHRIHCHIROCOOHO) {
            return (ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object;
        }
        return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(bl, object);
    }

    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO OHCHCIIRRHCIOICIRRHHCRICOHCIOO(Object object) {
        return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(false, object);
    }

    private void readObject(ObjectInputStream objectInputStream) {
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
    }

    protected Object readResolve() {
        return RIIHIORIROICIROOICHIRHHHHOORCR;
    }

    public boolean OOHCRORROCCRHORIRCOIICHORIOHRC() {
        return this.IRCORORRCIOCHRIICCRCIHIRIIOIRH;
    }

    public Object IRHRCIHCOCOCIIIOROCROOHIHOICRO() {
        return this.OIICICROHIRICOIHROIOCIICOCOCOR;
    }

    public int RHICRCIROCHRRHOROOIOIICIORCCRC() {
        return this.OIOICIIRICIRCRCHRHHHRCROCRIRHR;
    }

    public int RRCRHCRIRRICCCRIIOOHCHIHCORHCO() {
        return this.CHICOCIOCCRRCCRCOHRHHROHOIOHII;
    }

    protected int ICCOOCHHHOICCCOICIOROHOOIIORIC() {
        return 500;
    }

    public String RICOHICIHHOIOCHROOOICHHHCCIIRH() {
        return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new StringBuilder(200)).toString();
    }

    public StringBuilder CRRRHIIOROHIIOHRHHHRHOHIHCROHC(StringBuilder stringBuilder) {
        Object object = this.IRHRCIHCOCOCIIIOROCROOHIHOICRO();
        if (object == null) {
            stringBuilder.append("UNKNOWN");
            return stringBuilder;
        }
        Class<?> clazz = object instanceof Class ? (Class<?>)object : object.getClass();
        String string = clazz.getName();
        if (string.startsWith("java.")) {
            string = clazz.getSimpleName();
        } else if (object instanceof byte[]) {
            string = "byte[]";
        } else if (object instanceof char[]) {
            string = "char[]";
        }
        stringBuilder.append('(').append(string).append(')');
        if (this.OOHCRORROCCRHORIRCOIICHORIOHRC()) {
            String string2;
            String string3 = " chars";
            int n = this.ICCOOCHHHOICCCOICIOROHOOIIORIC();
            int[] nArray = new int[]{this.RHICRCIROCHRRHOROOIOIICIORCCRC(), this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO()};
            if (object instanceof CharSequence) {
                string2 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((CharSequence)object, nArray, n);
            } else if (object instanceof char[]) {
                string2 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((char[])object, nArray, n);
            } else if (object instanceof byte[]) {
                string2 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((byte[])object, nArray, n);
                string3 = " bytes";
            } else {
                string2 = null;
            }
            if (string2 != null) {
                this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(stringBuilder, string2);
                if (nArray[1] > n) {
                    stringBuilder.append("[truncated ").append(nArray[1] - n).append(string3).append(']');
                }
            }
        } else if (object instanceof byte[]) {
            int n = this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO();
            if (n < 0) {
                n = ((byte[])object).length;
            }
            stringBuilder.append('[').append(n).append(" bytes]");
        }
        return stringBuilder;
    }

    protected String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CharSequence charSequence, int[] nArray, int n) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(nArray, charSequence.length());
        int n2 = nArray[0];
        int n3 = Math.min(nArray[1], n);
        return charSequence.subSequence(n2, n2 + n3).toString();
    }

    protected String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char[] cArray, int[] nArray, int n) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(nArray, cArray.length);
        int n2 = nArray[0];
        int n3 = Math.min(nArray[1], n);
        return new String(cArray, n2, n3);
    }

    protected String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byte[] byArray, int[] nArray, int n) {
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(nArray, byArray.length);
        int n2 = nArray[0];
        int n3 = Math.min(nArray[1], n);
        return new String(byArray, n2, n3, StandardCharsets.UTF_8);
    }

    protected void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int[] nArray, int n) {
        int n2 = nArray[0];
        if (n2 < 0) {
            n2 = 0;
        } else if (n2 >= n) {
            n2 = n;
        }
        nArray[0] = n2;
        int n3 = nArray[1];
        int n4 = n - n2;
        if (n3 < 0 || n3 > n4) {
            nArray[1] = n4;
        }
    }

    protected int CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(StringBuilder stringBuilder, String string) {
        stringBuilder.append('\"');
        int n = string.length();
        for (int i = 0; i < n; ++i) {
            char c = string.charAt(i);
            if (Character.isISOControl(c) && this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(stringBuilder, c)) continue;
            stringBuilder.append(c);
        }
        stringBuilder.append('\"');
        return string.length();
    }

    protected boolean CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(StringBuilder stringBuilder, int n) {
        if (n == 13 || n == 10) {
            return false;
        }
        stringBuilder.append('\\');
        stringBuilder.append('u');
        stringBuilder.append(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IROROOIHORIRIROCHIORRCCOHOCRII(n >> 12 & 0xF));
        stringBuilder.append(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IROROOIHORIRIROCHIORRCCOHOCRII(n >> 8 & 0xF));
        stringBuilder.append(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IROROOIHORIRIROCHIORRCCOHOCRII(n >> 4 & 0xF));
        stringBuilder.append(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IROROOIHORIRIROCHIORRCCOHOCRII(n & 0xF));
        return true;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof ICOIIRIRRICCHHCCHRIHCHIROCOOHO)) {
            return false;
        }
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = (ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object;
        if (this.OIOICIIRICIRCRCHRHHHRCROCRIRHR != iCOIIRIRRICCHHCCHRIHCHIROCOOHO.OIOICIIRICIRCRCHRHHHRCROCRIRHR || this.CHICOCIOCCRRCCRCOHRHHROHOIOHII != iCOIIRIRRICCHHCCHRIHCHIROCOOHO.CHICOCIOCCRRCCRCOHRHHROHOIOHII) {
            return false;
        }
        Object object2 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.OIICICROHIRICOIHROIOCIICOCOCOR;
        if (this.OIICICROHIRICOIHROIOCIICOCOCOR == null) {
            return object2 == null;
        }
        if (object2 == null) {
            return false;
        }
        if (this.OIICICROHIRICOIHROIOCIICOCOCOR instanceof File || this.OIICICROHIRICOIHROIOCIICOCOCOR instanceof URL || this.OIICICROHIRICOIHROIOCIICOCOCOR instanceof URI) {
            return this.OIICICROHIRICOIHROIOCIICOCOCOR.equals(object2);
        }
        return this.OIICICROHIRICOIHROIOCIICOCOCOR == iCOIIRIRRICCHHCCHRIHCHIROCOOHO.OIICICROHIRICOIHROIOCIICOCOCOR;
    }

    public int hashCode() {
        return Objects.hashCode(this.OIICICROHIRICOIHROIOCIICOCOCOR);
    }

    static {
    }
}

