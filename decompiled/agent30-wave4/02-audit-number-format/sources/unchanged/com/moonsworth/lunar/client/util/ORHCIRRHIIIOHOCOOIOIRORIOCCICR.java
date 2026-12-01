/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.client.util.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Optional;
import lombok.Generated;

public final class ORHCIRRHIIIOHOCOOIOIRORIOCCICR {
    private static final NumberFormat CRHRROHCHHRCIHCRCRORCIIRHOOCRR = NumberFormat.getCompactNumberInstance(Locale.US, NumberFormat.Style.SHORT);
    private static final DecimalFormat ORORRIOOCRHHOIIOOIRCCCIOIROOOO = new DecimalFormat("###,###,###");

    public static long OOIHOOIHORHROOCRHHCHIORHCRIHOO(String string) {
        try {
            return Long.parseLong(string);
        }
        catch (NumberFormatException numberFormatException) {
            return 0L;
        }
    }

    public static double HHRIHIHHRHHIHCHCRRCCROOCOOHRCO(String string) {
        try {
            return Double.parseDouble(string);
        }
        catch (NumberFormatException numberFormatException) {
            return 0.0;
        }
    }

    public static int COCHOCROIRHRRCOIHCHOHOHOOORCCH(String string) {
        try {
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    public static int IHRRIHORRHOCOIOROOCIHROHHCOIRH(String string, int n) {
        try {
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            return n;
        }
    }

    public static int CCIICRHOIHHRCHOHCIIIOHCROCCOHC(String string) {
        try {
            return CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.RIHROIIRRRRROHOHRORCHCCROOHOHI(string);
        }
        catch (Exception exception) {
            return ORHCIRRHIIIOHOCOOIOIRORIOCCICR.COCHOCROIRHRRCOIHCHOHOHOOORCCH(string);
        }
    }

    public static Optional<Long> IRORIHCOOIIIHOOIRHIORCHRRIRIIO(String string) {
        try {
            return Optional.of(Long.parseLong(string));
        }
        catch (NumberFormatException numberFormatException) {
            return Optional.empty();
        }
    }

    public static Optional<Double> HHOORCIHRHIORIRIOCIRRCCRCOCROH(String string) {
        try {
            return Optional.of(Double.parseDouble(string));
        }
        catch (NumberFormatException numberFormatException) {
            return Optional.empty();
        }
    }

    public static Optional<Integer> OHRHRORHIORRHHCRORCORIHIOIHCOH(String string) {
        try {
            return Optional.of(Integer.parseInt(string));
        }
        catch (NumberFormatException numberFormatException) {
            return Optional.empty();
        }
    }

    public static int RHRORICOIHIRRRRRHCCCCRROORICHI(String string) {
        char c = Character.toLowerCase(string.charAt(string.length() - 1));
        switch (c) {
            case 'k': {
                float f = Float.parseFloat(string.substring(0, string.length() - 1));
                return Math.round(f * 1000.0f);
            }
            case 'm': {
                float f = Float.parseFloat(string.substring(0, string.length() - 1));
                return Math.round(f * 1000000.0f);
            }
            case 'b': {
                float f = Float.parseFloat(string.substring(0, string.length() - 1));
                return Math.round(f * 1.0E9f);
            }
        }
        return Integer.parseInt(string.replaceAll(",", ""));
    }

    public static String RCOICIHIROCHHIHOICCIIOOIRHOHII(long l) {
        return ORHCIRRHIIIOHOCOOIOIRORIOCCICR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(l, 0, 1);
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long l, int n, int n2) {
        CRHRROHCHHRCIHCRCRORCIIRHOOCRR.setMinimumFractionDigits(n);
        CRHRROHCHHRCIHCRCRORCIIRHOOCRR.setMaximumFractionDigits(n2);
        return CRHRROHCHHRCIHCRCRORCIIRHOOCRR.format(l);
    }

    public static String RHOOCIRCIOICHIOOOCHOIHRRROIIOC(double d) {
        return ORORRIOOCRHHOIIOOIRCCCIOIROOOO.format(d);
    }

    @Generated
    private ORHCIRRHIIIOHOCOOIOIRORIOCCICR() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }
}

