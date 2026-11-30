/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.time.DurationFormatUtils
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.function.Function;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;

public class IIOHIHHOIRROOCCRCRIRCRCRCCCRRI {
    public IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        super();
    }

    public static String HIICRROROOHOHROORCHHCIIRRCIORC(long l) {
        String string;
        if (l < 0L) {
            return "now";
        }
        Object object = DurationFormatUtils.formatDuration((long)l, (String)"d'd 'H'h 'm'm 's's'");
        String string2 = StringUtils.replaceOnce((String)(object = " " + (String)object), (String)" 0d", (String)"");
        if (string2.length() != ((String)object).length() && (string2 = StringUtils.replaceOnce((String)(object = string2), (String)" 0h", (String)"")).length() != ((String)object).length() && (string2 = StringUtils.replaceOnce((String)(object = string2), (String)" 0m", (String)"")).length() != ((String)object).length()) {
            object = StringUtils.replaceOnce((String)string2, (String)" 0s", (String)"");
        }
        return !(string = ((String)object).trim()).isEmpty() ? string : "0s";
    }

    public static String RHOOIOOIORIIOOICHOOIICOHORIIHI(long l) {
        int n = (int)(l / 1000L);
        int n2 = n / 60;
        n %= 60;
        int n3 = n2 / 60;
        n2 %= 60;
        int n4 = n3 / 24;
        n3 %= 24;
        StringBuilder stringBuilder = new StringBuilder();
        if (n4 > 0) {
            stringBuilder.append(String.format("%02d", n4)).append(":");
        }
        if (n3 > 0) {
            stringBuilder.append(String.format("%02d", n3)).append(":");
        }
        stringBuilder.append(String.format("%02d", n2)).append(":").append(String.format("%02d", n));
        return stringBuilder.toString();
    }

    public static String COCCOICCHCIOHCHHOHOCIHOHOICIIH(long l) {
        long l2 = 1000L;
        long l3 = 60000L;
        long l4 = 3600000L;
        long l5 = 86400000L;
        long l6 = 604800000L;
        long l7 = 2419200000L;
        long l8 = 29030400000L;
        long l9 = System.currentTimeMillis();
        long l10 = l9 - l;
        CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI();
        if (l10 < 0L) {
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "future", new Object[0]);
        }
        if (l10 < 1000L) {
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "now", new Object[0]);
        }
        if (l10 < 60000L) {
            long l11 = l10 / 1000L;
            if (l11 == 1L) {
                return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "second", l11);
            }
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "seconds", l11);
        }
        if (l10 < 3600000L) {
            long l12 = l10 / 60000L;
            if (l12 == 1L) {
                return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "minute", l12);
            }
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "minutes", l12);
        }
        if (l10 < 86400000L) {
            long l13 = l10 / 3600000L;
            if (l13 == 1L) {
                return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "hour", l13);
            }
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "hours", l13);
        }
        if (l10 < 604800000L) {
            long l14 = l10 / 86400000L;
            if (l14 == 1L) {
                return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "day", l14);
            }
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "days", l14);
        }
        if (l10 < 2419200000L) {
            long l15 = l10 / 604800000L;
            if (l15 == 1L) {
                return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "week", l15);
            }
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "weeks", l15);
        }
        if (l10 < 29030400000L) {
            long l16 = l10 / 2419200000L;
            if (l16 == 1L) {
                return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "month", l16);
            }
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "months", l16);
        }
        long l17 = l10 / 29030400000L;
        if (l17 == 1L) {
            return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "year", l17);
        }
        return cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("time.ago", "years", l17);
    }

    public static String HHICRHICCCHHHHCHIRORCOHIOIOOOH(long l) {
        Date date = new Date(l);
        SimpleDateFormat simpleDateFormat = Calendar.getInstance().get(1) == date.getYear() + 1900 ? new SimpleDateFormat("d MMM HH:mm:ss") : new SimpleDateFormat("d MMM yyyy HH:mm:ss");
        return simpleDateFormat.format(date);
    }

    public static String RCIROCCCRORRRCOCCOIRIOIROCIICH(long l) {
        float f = (float)Math.round((float)l / 10.0f) / 100.0f;
        return String.format("%.2f", Float.valueOf(f));
    }

    private static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, long l, boolean bl, boolean bl2, boolean bl3) {
        if (bl) {
            long l2 = l / 3600000L % 24L;
            long l3 = l / 60000L % 60L;
            if (bl2) {
                long l4 = l / 1000L % 60L;
                if (bl3) {
                    return String.format(string, l2, l3, l4, l % 1000L);
                }
                return String.format(string, l2, l3, l4);
            }
            return String.format(string, l2, l3);
        }
        if (bl2) {
            long l5 = l / 1000L;
            if (bl3) {
                return String.format(string, l5, l % 1000L);
            }
            return String.format(string, l5);
        }
        return String.format(string, l);
    }

    private static String CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(long l) {
        double d = (double)l / 1000.0;
        if (d < 60.0) {
            double d2 = (double)Math.round(d * 10.0) / 10.0;
            return d2 + "s";
        }
        long l2 = l / 1000L;
        long l3 = l2 % 60L;
        long l4 = l2 / 60L % 60L;
        long l5 = l2 / 3600L % 24L;
        long l6 = l2 / 86400L;
        if (l6 > 0L) {
            return l6 + "d" + l5 + "h";
        }
        if (l5 > 0L) {
            return l5 + "h" + l4 + "m";
        }
        return l4 + "m" + l3 + "s";
    }

    private static String IICICHCOORCHOCOHHHRIICIRCOOROC(long l) {
        long l2 = l / 86400000L;
        long l3 = l / 3600000L % 24L;
        long l4 = l / 60000L % 60L;
        long l5 = l / 1000L % 60L;
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = false;
        if (l2 > 0L || bl) {
            if (bl) {
                stringBuilder.append(" ");
            }
            bl = true;
            stringBuilder.append(l2).append("d");
        }
        if (l3 > 0L || bl) {
            if (bl) {
                stringBuilder.append(" ");
            }
            bl = true;
            stringBuilder.append(l3).append("h");
        }
        if (l4 > 0L || bl) {
            if (bl) {
                stringBuilder.append(" ");
            }
            bl = true;
            stringBuilder.append(l4).append("m");
        }
        if (bl) {
            stringBuilder.append(" ");
        }
        bl = true;
        stringBuilder.append(l5).append("s");
        return stringBuilder.toString();
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
    {
        DEFAULT(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.DEFAULT),
        COMPACT_1(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COMPACT_1),
        COMPACT_2(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COMPACT_2),
        COMPACT_3(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COMPACT_3),
        SPREAD_1(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.SPREAD_1),
        SPREAD_2(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.SPREAD_2),
        SPREAD_3(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.SPREAD_3),
        SPREAD_4(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.SPREAD_4),
        EASY_1(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.EASY_1),
        EASY_2(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.EASY_2),
        EASY_3(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.EASY_3),
        STOPWATCH(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.STOPWATCH),
        MILLISECONDS(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.MILLISECONDS);

        private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO format;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            this.format = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }

        @Override
        public String id() {
            return this.format.name();
        }

        @Override
        public String toString() {
            return this.format.display;
        }

        public String format(long l) {
            return this.format.format(l);
        }

        static {
        }
    }

    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        DEFAULT("12:34:56", "%d:%02d:%02d", false),
        COMPACT_1("12:34", "%d:%02d", false, false),
        COMPACT_2("12:34:56.789", "%d:%02d:%02d.%03d"),
        COMPACT_3("12:34:56:789", "%d:%02d:%02d:%03d"),
        SPREAD_1("12 : 34 : 56", "%d : %02d : %02d", false),
        SPREAD_2("12 : 34", "%d : %02d", false, false),
        SPREAD_3("12 : 34 : 56 . 789", "%d : %02d : %02d . %03d"),
        SPREAD_4("12 : 34 : 56 : 789", "%d : %02d : %02d : %03d"),
        EASY_1("12h 34m", "%2dh %2dm", false, false),
        EASY_2("12h 34m 56s", "%2dh %2dm %02ds", false),
        EASY_3("12h 34m 56s 789ms", "%2dh %2dm %2ds %03dms"),
        STOPWATCH("123.456s", "%d.%03ds", true, true, false),
        MILLISECONDS("12345ms", "%dms", true, false, false),
        EASY_DYNAMIC_1("34m 56s", IIOHIHHOIRROOCCRCRIRCRCRCCCRRI::IICICHCOORCHOCOHHHRIICIRCOOROC),
        COMPACT_DYNAMIC("1m59s", IIOHIHHOIRROOCCRCRIRCRCRCCCRRI::CHRCRHIHIIIHCRIHHOHHCCCHHHICOC);

        private final String display;
        private final Function<Long, String> formatter;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, String string3) {
            this(string2, string3, true);
        }

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, String string3, boolean bl) {
            this(string2, string3, bl, true);
        }

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, String string3, boolean bl, boolean bl2) {
            this(string2, string3, bl, bl2, true);
        }

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, String string3, boolean bl, boolean bl2, boolean bl3) {
            this(string2, (Long l) -> IIOHIHHOIRROOCCRCRIRCRCRCCCRRI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string3, l, bl3, bl2, bl));
        }

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, Function<Long, String> function) {
            this.display = string2;
            this.formatter = function;
        }

        public String format(long l) {
            return this.formatter.apply(l);
        }

        static {
        }
    }
}

