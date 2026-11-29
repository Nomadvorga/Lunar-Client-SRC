/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class OCOIRIOIHHHOOIRICRIOCRORIIOROI {
    final static public DateTimeFormatter ROOCOROCOIRRRHRCRICHIRRCRROCIH = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM).withLocale(Locale.getDefault());
    final static public DateTimeFormatter ORHIIHOHHCRRHIIIHHCCOORCHIIIRO = DateTimeFormatter.ofPattern("d MMMM uuuu", Locale.getDefault());

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI() {
        super();
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LocalDate localDate, ZoneId zoneId) {
        LocalDate localDate2 = LocalDate.now(zoneId);
        long l = ChronoUnit.DAYS.between(localDate2, localDate);
        if (l == 0L) {
            return OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("today", new Object[0]);
        }
        if (l == 1L) {
            return OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("tomorrow", new Object[0]);
        }
        if (l == -1L) {
            return OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("yesterday", new Object[0]);
        }
        if (l > 0L) {
            return OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("inDays", l);
        }
        return OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("daysAgo", Math.abs(l));
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Instant instant, ZoneId zoneId) {
        return OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(instant.atZone(zoneId).toLocalDate(), zoneId);
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long l, ZoneId zoneId) {
        return OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Instant.ofEpochMilli(l), zoneId);
    }

    public static String CHROIIOOOOICOOOROICIRHHOOORHHR(long l) {
        return OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(l, ZoneId.systemDefault());
    }

    public static String RRHICHRIRRRCORIIIOICHIOIROCCRO(Instant instant) {
        return OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(instant, ZoneId.systemDefault());
    }

    public static String CRRRHIIOROHIIOHRHHHRHOHIHCROHC(LocalDate localDate) {
        return OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(localDate, ZoneId.systemDefault());
    }

    private static String CRIHCRIRROOHHOHCCHOCIICHHIRRHR(String string, Object ... objectArray) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("date", string, objectArray);
    }

    static {
    }
}

