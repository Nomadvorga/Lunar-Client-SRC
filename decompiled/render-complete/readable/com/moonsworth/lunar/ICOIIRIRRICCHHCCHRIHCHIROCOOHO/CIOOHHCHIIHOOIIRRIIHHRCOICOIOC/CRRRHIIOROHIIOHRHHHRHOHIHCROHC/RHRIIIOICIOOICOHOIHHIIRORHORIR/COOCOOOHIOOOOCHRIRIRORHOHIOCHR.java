/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

@Deprecated
public class COOCOOOHIOOOOCHRIRIRORHOHIOCHR {
    protected final static int HRHCOCRRRIORROIIHCHOIRIRIOHROI = "yyyy-MM-ddThh:mm:ss.SSS+00:00".length();
    private final static TimeZone IIOHCHHRHCROIHROROIIHOORIHHCHI = TimeZone.getTimeZone("UTC");

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR() {
        super();
    }

    public static String format(Date date) {
        return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.format(date, false, IIOHCHHRHCROIHROROIIHOORIHHCHI);
    }

    public static String format(Date date, boolean bl) {
        return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.format(date, bl, IIOHCHHRHCROIHROROIIHOORIHHCHI);
    }

    @Deprecated
    public static String format(Date date, boolean bl, TimeZone timeZone) {
        return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(date, bl, timeZone, Locale.US);
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Date date, boolean bl, TimeZone timeZone, Locale locale) {
        int n;
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, locale);
        gregorianCalendar.setTime(date);
        StringBuilder stringBuilder = new StringBuilder(30);
        stringBuilder.append(String.format("%04d-%02d-%02dT%02d:%02d:%02d", gregorianCalendar.get(1), gregorianCalendar.get(2) + 1, gregorianCalendar.get(5), gregorianCalendar.get(11), gregorianCalendar.get(12), gregorianCalendar.get(13)));
        if (bl) {
            stringBuilder.append(String.format(".%03d", gregorianCalendar.get(14)));
        }
        if ((n = timeZone.getOffset(gregorianCalendar.getTimeInMillis())) != 0) {
            int n2 = Math.abs(n / 60000 / 60);
            int n3 = Math.abs(n / 60000 % 60);
            stringBuilder.append(String.format("%c%02d:%02d", Character.valueOf(n < 0 ? (char)'-' : '+'), n2, n3));
        } else {
            stringBuilder.append('Z');
        }
        return stringBuilder.toString();
    }

    public static Date parse(String string, ParsePosition parsePosition) {
        Objects.requireNonNull(string);
        Exception exception = null;
        try {
            int n;
            int n2 = parsePosition.getIndex();
            int n3 = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.parseInt(string, n2, n2 += 4);
            if (COOCOOOHIOOOOCHRIRIRORHOHIOCHR.checkOffset(string, n2, '-')) {
                // empty if block
            }
            int n4 = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.parseInt(string, ++n2, n2 += 2);
            if (COOCOOOHIOOOOCHRIRIRORHOHIOCHR.checkOffset(string, n2, '-')) {
                // empty if block
            }
            int n5 = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.parseInt(string, ++n2, n2 += 2);
            int n6 = 0;
            int n7 = 0;
            int n8 = 0;
            int n9 = 0;
            boolean bl = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.checkOffset(string, n2, 'T');
            if (!bl && string.length() <= n2) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(n3, n4 - 1, n5);
                parsePosition.setIndex(n2);
                return gregorianCalendar.getTime();
            }
            if (bl) {
                char c;
                n6 = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.parseInt(string, ++n2, n2 += 2);
                if (COOCOOOHIOOOOCHRIRIRORHOHIOCHR.checkOffset(string, n2, ':')) {
                    // empty if block
                }
                n7 = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.parseInt(string, ++n2, n2 += 2);
                if (COOCOOOHIOOOOCHRIRIRORHOHIOCHR.checkOffset(string, n2, ':')) {
                    ++n2;
                }
                if (string.length() > n2 && (c = string.charAt(n2)) != 'Z' && c != '+' && c != '-') {
                    if ((n8 = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.parseInt(string, n2, n2 += 2)) > 59 && n8 < 63) {
                        n8 = 59;
                    }
                    if (COOCOOOHIOOOOCHRIRIRORHOHIOCHR.checkOffset(string, n2, '.')) {
                        n = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.indexOfNonDigit(string, ++n2 + 1);
                        int n10 = Math.min(n, n2 + 3);
                        int n11 = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.parseInt(string, n2, n10);
                        switch (n10 - n2) {
                            case 2: {
                                n9 = n11 * 10;
                                break;
                            }
                            case 1: {
                                n9 = n11 * 100;
                                break;
                            }
                            default: {
                                n9 = n11;
                            }
                        }
                        n2 = n;
                    }
                }
            }
            if (string.length() <= n2) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            TimeZone timeZone = null;
            n = string.charAt(n2);
            if (n == 90) {
                timeZone = IIOHCHHRHCROIHROROIIHOORIHHCHI;
                ++n2;
            } else if (n == 43 || n == 45) {
                String string2 = string.substring(n2);
                n2 += string2.length();
                if ("+0000".equals(string2) || "+00:00".equals(string2)) {
                    timeZone = IIOHCHHRHCROIHROROIIHOORIHHCHI;
                } else {
                    String string3;
                    String string4 = "GMT" + string2;
                    timeZone = TimeZone.getTimeZone(string4);
                    String string5 = timeZone.getID();
                    if (!string5.equals(string4) && !(string3 = string5.replace(":", "")).equals(string4)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + string4 + " given, resolves to " + timeZone.getID());
                    }
                }
            } else {
                throw new IndexOutOfBoundsException("Invalid time zone indicator '" + (char)n + "'");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, n3);
            gregorianCalendar.set(2, n4 - 1);
            gregorianCalendar.set(5, n5);
            gregorianCalendar.set(11, n6);
            gregorianCalendar.set(12, n7);
            gregorianCalendar.set(13, n8);
            gregorianCalendar.set(14, n9);
            parsePosition.setIndex(n2);
            return gregorianCalendar.getTime();
        }
        catch (Exception exception2) {
            exception = exception2;
            String string6 = string == null ? null : '\"' + string + '\"';
            String string7 = exception.getMessage();
            if (string7 == null || string7.isEmpty()) {
                string7 = "(" + exception.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date " + string6 + ": " + string7, parsePosition.getIndex());
            parseException.initCause(exception);
            throw parseException;
        }
    }

    private static boolean checkOffset(String string, int n, char c) {
        return n < string.length() && string.charAt(n) == c;
    }

    private static int parseInt(String string, int n, int n2) {
        int n3;
        if (n < 0 || n2 > string.length() || n > n2) {
            throw new NumberFormatException(string);
        }
        int n4 = n;
        int n5 = 0;
        if (n4 < n2) {
            if ((n3 = Character.digit(string.charAt(n4++), 10)) < 0) {
                throw new NumberFormatException("Invalid number: " + string.substring(n, n2));
            }
            n5 = -n3;
        }
        while (n4 < n2) {
            if ((n3 = Character.digit(string.charAt(n4++), 10)) < 0) {
                throw new NumberFormatException("Invalid number: " + string.substring(n, n2));
            }
            n5 *= 10;
            n5 -= n3;
        }
        return -n5;
    }

    private static int indexOfNonDigit(String string, int n) {
        for (int i = n; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c >= '0' && c <= '9') continue;
            return i;
        }
        return string.length();
    }

    static {
    }
}

