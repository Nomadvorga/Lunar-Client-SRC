/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ORROHCOIIRHIHRRRICICIHOOCIOIRO
extends DateFormat {
    protected static final String HHIIHCICRHIRIHHCHIHHRIRRCCCIHC = "\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d";
    protected static final Pattern ORRRIIRIRIHHHRHCHHRHIIIROIRRCH = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d");
    protected static final Pattern IIOHCHHIRCHHRRCCCHIICCCCCOHIHH;
    public static final String OICHRHIHROOCCIHCIHHRCRCRCOCOCR = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
    protected static final String IOCICHOOCIRHOOHCICORORRHOORCRC = "yyyy-MM-dd";
    protected static final String OICICHIHRRIIORRHOCROROIIHCIHIC = "EEE, dd MMM yyyy HH:mm:ss zzz";
    protected static final String[] RROOHRCIOOCIHHRHIOCHHIRIHOCHCO;
    protected static final TimeZone RHRIIOHHHOORIIIOOHOHOHOIOIOCCC;
    protected static final Locale CIROCIIIHHCOIOORCOHRIOIIICCRHC;
    protected static final DateFormat HOIIICIOOCHRHOHRRICCCCICRROCHR;
    public static final ORROHCOIIRHIHRRRICICIHOOCIOIRO HHHCIIRORRORIHIICIRRCCCRHICHRC;
    protected static final Calendar HHHIORCCHRCCHHCCROCRHHOOIIHOII;
    protected transient TimeZone ICIOIOCIROHIIOIRCIRIIRRHICOCCR;
    protected final Locale CROHRCCHRRCHORCHHHIRHHHCIHIRCO;
    protected Boolean CCIOCCHCCOOHHICOHCOOOHRHRCCRHH;
    private transient Calendar COOHROHRCIOHRIIOOHHROHOICIIRIH;
    private transient DateFormat OORIRRHHRRROROCOOHOHICHIOCCRHR;
    private boolean RHHOCOOHCHCIOCIRORIRORCOOHCOIH = true;

    public ORROHCOIIRHIHRRRICICIHOOCIOIRO() {
        super();
        this.CROHRCCHRRCHORCHHHIRHHHCIHIRCO = CIROCIIIHHCOIOORCOHRIOIIICCRHC;
    }

    @Deprecated
    public ORROHCOIIRHIHRRRICICIHOOCIOIRO(TimeZone timeZone, Locale locale) {
        super();
        this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR = timeZone;
        this.CROHRCCHRRCHORCHHHIRHHHCIHIRCO = locale;
    }

    protected ORROHCOIIRHIHRRRICICIHOOCIOIRO(TimeZone timeZone, Locale locale, Boolean bl) {
        this(timeZone, locale, bl, false);
    }

    protected ORROHCOIIRHIHRRRICICIHOOCIOIRO(TimeZone timeZone, Locale locale, Boolean bl, boolean bl2) {
        super();
        this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR = timeZone;
        this.CROHRCCHRRCHORCHHHIRHHHCIHIRCO = locale;
        this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH = bl;
        this.RHHOCOOHCHCIOCIRORIRORCOOHCOIH = bl2;
    }

    public static TimeZone CCRHOIRORHHORCRORIRRCCHHIRRCCO() {
        return RHRIIOHHHOORIIIOOHOHOHOIOIOCCC;
    }

    public ORROHCOIIRHIHRRRICICIHOOCIOIRO CRIHCRIRROOHHOHCCHOCIICHHIRRHR(TimeZone timeZone) {
        if (timeZone == null) {
            timeZone = RHRIIOHHHOORIIIOOHOHOHOIOIOCCC;
        }
        if (timeZone == this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR || timeZone.equals(this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR)) {
            return this;
        }
        return new ORROHCOIIRHIHRRRICICIHOOCIOIRO(timeZone, this.CROHRCCHRRCHORCHHHIRHHHCIHIRCO, this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH, this.RHHOCOOHCHCIOCIRORIRORCOOHCOIH);
    }

    public ORROHCOIIRHIHRRRICICIHOOCIOIRO RRHICHRIRRRCORIIIOICHIOIROCCRO(Locale locale) {
        if (locale.equals(this.CROHRCCHRRCHORCHHHIRHHHCIHIRCO)) {
            return this;
        }
        return new ORROHCOIIRHIHRRRICICIHOOCIOIRO(this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR, locale, this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH, this.RHHOCOOHCHCIOCIRORIRORCOOHCOIH);
    }

    public ORROHCOIIRHIHRRRICICIHOOCIOIRO RHOOIOOIORIIOOICHOOIICOHORIIHI(Boolean bl) {
        if (ORROHCOIIRHIHRRRICICIHOOCIOIRO.RCIHRICOHHRRCHICIICHOHCCIROROH(bl, this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH)) {
            return this;
        }
        return new ORROHCOIIRHIHRRRICICIHOOCIOIRO(this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR, this.CROHRCCHRRCHORCHHHIRHHHCIHIRCO, bl, this.RHHOCOOHCHCIOCIRORIRORCOOHCOIH);
    }

    public ORROHCOIIRHIHRRRICICIHOOCIOIRO CIOIOOIIOCRRHHOOHRCOOHCIIOHIII(boolean bl) {
        if (this.RHHOCOOHCHCIOCIRORIRORCOOHCOIH == bl) {
            return this;
        }
        return new ORROHCOIIRHIHRRRICICIHOOCIOIRO(this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR, this.CROHRCCHRRCHORCHHHIRHHHCIHIRCO, this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH, bl);
    }

    public ORROHCOIIRHIHRRRICICIHOOCIOIRO RRCOOOOCHCHCCIRCIOOORRRRRHRCCR() {
        return new ORROHCOIIRHIHRRRICICIHOOCIOIRO(this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR, this.CROHRCCHRRCHORCHHHIRHHHCIHIRCO, this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH, this.RHHOCOOHCHCIOCIRORIRORCOOHCOIH);
    }

    @Deprecated
    public static DateFormat CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(TimeZone timeZone, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX", locale);
        simpleDateFormat.setTimeZone(RHRIIOHHHOORIIIOOHOHOHOIOIOCCC);
        return simpleDateFormat;
    }

    @Deprecated
    public static DateFormat OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(TimeZone timeZone, Locale locale) {
        return ORROHCOIIRHIHRRRICICIHOOCIOIRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HOIIICIOOCHRHOHRRICCCCICRROCHR, "EEE, dd MMM yyyy HH:mm:ss zzz", timeZone, locale, null);
    }

    @Override
    public TimeZone getTimeZone() {
        return this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR;
    }

    @Override
    public void setTimeZone(TimeZone timeZone) {
        if (!timeZone.equals(this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR)) {
            this.HROHHCORCRROCRHRHCHRHIIORORCRR();
            this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR = timeZone;
        }
    }

    @Override
    public void setLenient(boolean bl) {
        Boolean bl2 = bl;
        if (!ORROHCOIIRHIHRRRICICIHOOCIOIRO.RCIHRICOHHRRCHICIICHOHCCIROROH(bl2, this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH)) {
            this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH = bl2;
            this.HROHHCORCRROCRHRHCHRHIIORORCRR();
        }
    }

    @Override
    public boolean isLenient() {
        return this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH == null || this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH != false;
    }

    public boolean HOHRHRCRRHHRHIIROHOIIIIOIROHIH() {
        return this.RHHOCOOHCHCIOCIRORIRORCOOHCOIH;
    }

    @Override
    public Date parse(String string) {
        ParsePosition parsePosition;
        Date date = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string = string.trim(), parsePosition = new ParsePosition(0));
        if (date != null) {
            return date;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : RROOHRCIOOCIHHRHIOCHHIRIHOCHCO) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append("\", \"");
            } else {
                stringBuilder.append('\"');
            }
            stringBuilder.append(string2);
        }
        stringBuilder.append('\"');
        throw new ParseException(String.format("Cannot parse date \"%s\": not compatible with any of standard forms (%s)", string, stringBuilder.toString()), parsePosition.getErrorIndex());
    }

    @Override
    public Date parse(String string, ParsePosition parsePosition) {
        try {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, parsePosition);
        }
        catch (ParseException parseException) {
            return null;
        }
    }

    protected Date CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, ParsePosition parsePosition) {
        char c;
        if (this.HRIHROCIOIHRROIRHHCOHICCRIHCCC(string)) {
            return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(string, parsePosition);
        }
        int n = string.length();
        while (--n >= 0 && ((c = string.charAt(n)) >= '0' && c <= '9' || n <= 0 && c == '-')) {
        }
        if (n < 0 && (string.charAt(0) == '-' || COCIOCRRHIIRIROIHICIROOIIHCHIR.HHHIHHHCCHIORIOORIHOICHOORCOOR(string, false))) {
            return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, parsePosition);
        }
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(string, parsePosition);
    }

    @Override
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        TimeZone timeZone = this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR;
        if (timeZone == null) {
            timeZone = RHRIIOHHHOORIIIOOHOHOHOIOIOCCC;
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(timeZone, this.CROHRCCHRRCHORCHHHIRHHHCIHIRCO, date, stringBuffer);
        return stringBuffer;
    }

    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(TimeZone timeZone, Locale locale, Date date, StringBuffer stringBuffer) {
        Calendar calendar = this.RRHICHRIRRRCORIIIOICHIOIROCCRO(timeZone);
        calendar.setTime(date);
        int n = calendar.get(1);
        if (calendar.get(0) == 0) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(stringBuffer, n);
        } else {
            if (n > 9999) {
                stringBuffer.append('+');
            }
            ORROHCOIIRHIHRRRICICIHOOCIOIRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(stringBuffer, n);
        }
        stringBuffer.append('-');
        ORROHCOIIRHIHRRRICICIHOOCIOIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuffer, calendar.get(2) + 1);
        stringBuffer.append('-');
        ORROHCOIIRHIHRRRICICIHOOCIOIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuffer, calendar.get(5));
        stringBuffer.append('T');
        ORROHCOIIRHIHRRRICICIHOOCIOIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuffer, calendar.get(11));
        stringBuffer.append(':');
        ORROHCOIIRHIHRRRICICIHOOCIOIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuffer, calendar.get(12));
        stringBuffer.append(':');
        ORROHCOIIRHIHRRRICICIHOOCIOIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuffer, calendar.get(13));
        stringBuffer.append('.');
        ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(stringBuffer, calendar.get(14));
        int n2 = timeZone.getOffset(calendar.getTimeInMillis());
        if (n2 != 0) {
            int n3 = Math.abs(n2 / 60000 / 60);
            int n4 = Math.abs(n2 / 60000 % 60);
            stringBuffer.append(n2 < 0 ? (char)'-' : '+');
            ORROHCOIIRHIHRRRICICIHOOCIOIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuffer, n3);
            if (this.RHHOCOOHCHCIOCIRORIRORCOOHCOIH) {
                stringBuffer.append(':');
            }
            ORROHCOIIRHIHRRRICICIHOOCIOIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuffer, n4);
        } else if (this.RHHOCOOHCHCIOCIRORIRORCOOHCOIH) {
            stringBuffer.append("+00:00");
        } else {
            stringBuffer.append("+0000");
        }
    }

    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(StringBuffer stringBuffer, int n) {
        if (n == 1) {
            stringBuffer.append("+0000");
            return;
        }
        int n2 = n - 1;
        stringBuffer.append('-');
        ORROHCOIIRHIHRRRICICIHOOCIOIRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(stringBuffer, n2);
    }

    private static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(StringBuffer stringBuffer, int n) {
        int n2 = n / 10;
        if (n2 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char)(48 + n2));
            n -= 10 * n2;
        }
        stringBuffer.append((char)(48 + n));
    }

    private static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(StringBuffer stringBuffer, int n) {
        int n2 = n / 100;
        if (n2 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char)(48 + n2));
            n -= n2 * 100;
        }
        ORROHCOIIRHIHRRRICICIHOOCIOIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuffer, n);
    }

    private static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(StringBuffer stringBuffer, int n) {
        int n2 = n / 100;
        if (n2 == 0) {
            stringBuffer.append('0').append('0');
        } else {
            if (n2 > 99) {
                stringBuffer.append(n2);
            } else {
                ORROHCOIIRHIHRRRICICIHOOCIOIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuffer, n2);
            }
            n -= 100 * n2;
        }
        ORROHCOIIRHIHRRRICICIHOOCIOIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(stringBuffer, n);
    }

    public String toString() {
        return String.format("DateFormat %s: (timezone: %s, locale: %s, lenient: %s)", this.getClass().getName(), this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR, this.CROHRCCHRRCHORCHHHIRHHHCIHIRCO, this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH);
    }

    public String OIRIHIHOOOHHICOIRCHIOCOROIOROC() {
        StringBuilder stringBuilder = new StringBuilder(100);
        stringBuilder.append("[one of: '").append("yyyy-MM-dd'T'HH:mm:ss.SSSX").append("', '").append("EEE, dd MMM yyyy HH:mm:ss zzz").append("' (");
        stringBuilder.append(Boolean.FALSE.equals(this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH) ? "strict" : "lenient").append(")]");
        return stringBuilder.toString();
    }

    @Override
    public boolean equals(Object object) {
        return object == this;
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this);
    }

    protected boolean HRIHROCIOIHRROIRHHCOHICCRIHCCC(String string) {
        return string.length() >= 7 && Character.isDigit(string.charAt(0)) && Character.isDigit(string.charAt(3)) && string.charAt(4) == '-' && Character.isDigit(string.charAt(5));
    }

    private Date OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, ParsePosition parsePosition) {
        long l;
        try {
            l = COCIOCRRHIIRIROIHICIROOIIHCHIR.COCHCRROIHOCOIICIRHOOOIOCRICHR(string);
        }
        catch (NumberFormatException numberFormatException) {
            throw new ParseException(String.format("Timestamp value %s out of 64-bit value range", string), parsePosition.getErrorIndex());
        }
        return new Date(l);
    }

    protected Date CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, ParsePosition parsePosition) {
        try {
            return this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string, parsePosition);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new ParseException(String.format("Cannot parse date \"%s\", problem: %s", string, illegalArgumentException.getMessage()), parsePosition.getErrorIndex());
        }
    }

    protected Date CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, ParsePosition parsePosition) {
        String string2;
        int n = string.length();
        TimeZone timeZone = RHRIIOHHHOORIIIOOHOHOHOIOIOCCC;
        if (this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR != null && 'Z' != string.charAt(n - 1)) {
            timeZone = this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR;
        }
        Calendar calendar = this.RRHICHRIRRRCORIIIOICHIOIROCCRO(timeZone);
        calendar.clear();
        if (n <= 10) {
            Matcher matcher = ORRRIIRIRIHHHRHCHHRHIIIROIRRCH.matcher(string);
            if (matcher.matches()) {
                int n2 = ORROHCOIIRHIHRRRICICIHOOCIOIRO.IRIRRICCOHORHCCCIIOHOOCOIIROHI(string, 0);
                int n3 = ORROHCOIIRHIHRRRICICIHOOCIOIRO.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string, 5) - 1;
                int n4 = ORROHCOIIRHIHRRRICICIHOOCIOIRO.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string, 8);
                calendar.set(n2, n3, n4, 0, 0, 0);
                calendar.set(14, 0);
                return calendar.getTime();
            }
            string2 = "yyyy-MM-dd";
        } else {
            Matcher matcher = IIOHCHHIRCHHRRCCCHIICCCCCOHIHH.matcher(string);
            if (matcher.matches()) {
                int n5;
                int n6 = matcher.start(2);
                int n7 = matcher.end(2);
                int n8 = n7 - n6;
                if (n8 > 1) {
                    n5 = ORROHCOIIRHIHRRRICICIHOOCIOIRO.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string, n6 + 1) * 3600;
                    if (n8 >= 5) {
                        n5 += ORROHCOIIRHIHRRRICICIHOOCIOIRO.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string, n7 - 2) * 60;
                    }
                    n5 = string.charAt(n6) == '-' ? (n5 *= -1000) : (n5 *= 1000);
                    calendar.set(15, n5);
                    calendar.set(16, 0);
                }
                n5 = ORROHCOIIRHIHRRRICICIHOOCIOIRO.IRIRRICCOHORHCCCIIOHOOCOIIROHI(string, 0);
                int n9 = ORROHCOIIRHIHRRRICICIHOOCIOIRO.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string, 5) - 1;
                int n10 = ORROHCOIIRHIHRRRICICIHOOCIOIRO.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string, 8);
                int n11 = ORROHCOIIRHIHRRRICICIHOOCIOIRO.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string, 11);
                int n12 = ORROHCOIIRHIHRRRICICIHOOCIOIRO.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string, 14);
                int n13 = n > 16 && string.charAt(16) == ':' ? ORROHCOIIRHIHRRRICICIHOOCIOIRO.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string, 17) : 0;
                calendar.set(n5, n9, n10, n11, n12, n13);
                n6 = matcher.start(1) + 1;
                n7 = matcher.end(1);
                int n14 = 0;
                if (n6 >= n7) {
                    calendar.set(14, 0);
                } else {
                    n14 = 0;
                    int n15 = n7 - n6;
                    switch (n15) {
                        default: {
                            if (n15 > 9) {
                                throw new ParseException(String.format("Cannot parse date \"%s\": invalid fractional seconds '%s'; can use at most 9 digits", string, matcher.group(1).substring(1)), n6);
                            }
                        }
                        case 3: {
                            n14 += string.charAt(n6 + 2) - 48;
                        }
                        case 2: {
                            n14 += 10 * (string.charAt(n6 + 1) - 48);
                        }
                        case 1: {
                            n14 += 100 * (string.charAt(n6) - 48);
                        }
                        case 0: 
                    }
                    calendar.set(14, n14);
                }
                return calendar.getTime();
            }
            string2 = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
        }
        throw new ParseException(String.format("Cannot parse date \"%s\": while it seems to fit format '%s', parsing fails (leniency? %s)", string, string2, this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH), 0);
    }

    private static int IRIRRICCOHORHCCCIIOHOOCOIIROHI(String string, int n) {
        return 1000 * (string.charAt(n) - 48) + 100 * (string.charAt(n + 1) - 48) + 10 * (string.charAt(n + 2) - 48) + (string.charAt(n + 3) - 48);
    }

    private static int RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(String string, int n) {
        return 10 * (string.charAt(n) - 48) + (string.charAt(n + 1) - 48);
    }

    protected Date ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string, ParsePosition parsePosition) {
        if (this.OORIRRHHRRROROCOOHOHICHIOCCRHR == null) {
            this.OORIRRHHRRROROCOOHOHICHIOCCRHR = ORROHCOIIRHIHRRRICICIHOOCIOIRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HOIIICIOOCHRHOHRRICCCCICRROCHR, "EEE, dd MMM yyyy HH:mm:ss zzz", this.ICIOIOCIROHIIOIRCIRIIRRHICOCCR, this.CROHRCCHRRCHORCHHHIRHHHCIHIRCO, this.CCIOCCHCCOOHHICOHCOOOHRHRCCRHH);
        }
        return this.OORIRRHHRRROROCOOHOHICHIOCCRHR.parse(string, parsePosition);
    }

    private static final DateFormat CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DateFormat dateFormat, String string, TimeZone timeZone, Locale locale, Boolean bl) {
        if (!locale.equals(CIROCIIIHHCOIOORCOHRIOIIICCRHC)) {
            dateFormat = new SimpleDateFormat(string, locale);
            dateFormat.setTimeZone(timeZone == null ? RHRIIOHHHOORIIIOOHOHOHOIOIOCCC : timeZone);
        } else {
            dateFormat = (DateFormat)dateFormat.clone();
            if (timeZone != null) {
                dateFormat.setTimeZone(timeZone);
            }
        }
        if (bl != null) {
            dateFormat.setLenient(bl);
        }
        return dateFormat;
    }

    protected void HROHHCORCRROCRHRHCHRHIIORORCRR() {
        this.OORIRRHHRRROROCOOHOHICHIOCCRHR = null;
    }

    protected Calendar RRHICHRIRRRCORIIIOICHIOIROCCRO(TimeZone timeZone) {
        Calendar calendar = this.COOHROHRCIOHRIIOOHHROHOICIIRIH;
        if (calendar == null) {
            this.COOHROHRCIOHRIIOOHHROHOICIIRIH = calendar = (Calendar)HHHIORCCHRCCHHCCROCRHHOOIIHOII.clone();
        }
        if (!calendar.getTimeZone().equals(timeZone)) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setLenient(this.isLenient());
        return calendar;
    }

    protected static <T> boolean RCIHRICOHHRRCHICIICHOHCCIROROH(T t2, T t3) {
        if (t2 == t3) {
            return true;
        }
        return t2 != null && t2.equals(t3);
    }

    @Override
    public /* synthetic */ Object clone() {
        return this.RRCOOOOCHCHCCIRCIOOORRRRRHRCCR();
    }

    static {
        Pattern pattern = null;
        try {
            pattern = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?");
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
        IIOHCHHIRCHHRRCCCHIICCCCCOHIHH = pattern;
        RROOHRCIOOCIHHRHIOCHHIRIHOCHCO = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSX", "yyyy-MM-dd'T'HH:mm:ss.SSS", "EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd"};
        RHRIIOHHHOORIIIOOHOHOHOIOIOCCC = TimeZone.getTimeZone("UTC");
        CIROCIIIHHCOIOORCOHRIOIIICCRHC = Locale.US;
        HOIIICIOOCHRHOHRRICCCCICRROCHR = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", CIROCIIIHHCOIOORCOHRIOIIICCRHC);
        HOIIICIOOCHRHOHRRICCCCICRROCHR.setTimeZone(RHRIIOHHHOORIIIOOHOHOHOIOIOCCC);
        HHHCIIRORRORIHIICIRRCCCRHICHRC = new ORROHCOIIRHIHRRRICICIHOOCIOIRO();
        HHHIORCCHRCCHHCCROCRHHOOIIHOII = new GregorianCalendar(RHRIIOHHHOORIIIOOHOHOHOIOIOCCC, CIROCIIIHHCOIOORCOHRIOIIICCRHC);
    }
}

