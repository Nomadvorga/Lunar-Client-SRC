/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.ORROHCOIIRHIHRRRICICIHOOCIOIRO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.lang.reflect.Constructor;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.TimeZone;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC {
    private static final HashSet<String> RIOHCRRHCIRRHIHIHOOOORROIRORHO = new HashSet();

    public OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    public static ROHRORIOICHORHHHCRCIIRRHCCCOIR<?> CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Class<?> clazz, String string) {
        if (RIOHCRRHCIRRHIHIHOOOORROIRORHO.contains(string)) {
            if (clazz == Calendar.class) {
                return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
            }
            if (clazz == java.util.Date.class) {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCCOHCCHOHRCOCRRIOOIORIOIRIHOR;
            }
            if (clazz == GregorianCalendar.class) {
                return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Class<? extends Calendar>)GregorianCalendar.class);
            }
        }
        return null;
    }

    public static boolean RRCOHHOROHOIOHORRROIHCOCRRHROR(Class<?> clazz) {
        return RIOHCRRHCIRRHIHIHOOOORROIRORHO.contains(clazz.getName());
    }

    static {
        RIOHCRRHCIRRHIHIHOOOORROIRORHO.add("java.util.Calendar");
        RIOHCRRHCIRRHIHIHOOOORROIRORHO.add("java.util.GregorianCalendar");
        RIOHCRRHCIRRHIHIHOOOORROIRORHO.add("java.util.Date");
    }

    public static class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Timestamp> {
        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
            super(Timestamp.class);
        }

        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, DateFormat dateFormat, String string) {
            super(iCOIIRIRRICCHHCCHRIHCHIROCOOHO, dateFormat, string);
        }

        protected ICOIIRIRRICCHHCCHRIHCHIROCOOHO ICOIIRIRRICCHHCCHRIHCHIROCOOHO(DateFormat dateFormat, String string) {
            return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this, dateFormat, string);
        }

        @Override
        public Object getEmptyValue(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return new Timestamp(0L);
        }

        public Timestamp RRIIHIRHRCOROIRHHIRRIROHCOCRRH(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            java.util.Date date = this._parseDate(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
            return date == null ? null : new Timestamp(date.getTime());
        }

        @Override
        protected /* synthetic */ OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DateFormat dateFormat, String string) {
            return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(dateFormat, string);
        }

        @Override
        public /* synthetic */ Object deserialize(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return this.RRIIHIRHRCOROIRHHIRRIROHCOCRRH(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
    }

    public static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Date> {
        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
            super(Date.class);
        }

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, DateFormat dateFormat, String string) {
            super(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, dateFormat, string);
        }

        protected CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(DateFormat dateFormat, String string) {
            return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(this, dateFormat, string);
        }

        @Override
        public Object getEmptyValue(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return new Date(0L);
        }

        public Date CROHIIIHCIROOIIIRHORHOIIHOICHO(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            java.util.Date date = this._parseDate(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
            return date == null ? null : new Date(date.getTime());
        }

        @Override
        protected /* synthetic */ OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DateFormat dateFormat, String string) {
            return this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(dateFormat, string);
        }

        @Override
        public /* synthetic */ Object deserialize(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return this.CROHIIIHCIROOIIIRHORHOIIHOICHO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
    }

    @com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    public static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<java.util.Date> {
        public static final CRRRHIIOROHIIOHRHHHRHOHIHCROHC HCCOHCCHOHRCOCRRIOOIORIOIRIHOR = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
            super(java.util.Date.class);
        }

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, DateFormat dateFormat, String string) {
            super(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, dateFormat, string);
        }

        protected CRRRHIIOROHIIOHRHHHRHOHIHCROHC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(DateFormat dateFormat, String string) {
            return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this, dateFormat, string);
        }

        @Override
        public Object getEmptyValue(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return new java.util.Date(0L);
        }

        public java.util.Date RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return this._parseDate(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }

        @Override
        protected /* synthetic */ OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DateFormat dateFormat, String string) {
            return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(dateFormat, string);
        }

        @Override
        public /* synthetic */ Object deserialize(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }

        static {
        }
    }

    @com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Calendar> {
        protected final Constructor<Calendar> IRRHROCICORHHHHCCIRCIRHIHRHOHH;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super(Calendar.class);
            this.IRRHROCICORHHHHCCIRCIRHIHRHOHH = null;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<? extends Calendar> clazz) {
            super(clazz);
            this.IRRHROCICORHHHHCCIRCIRHIHRHOHH = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(clazz, false);
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, DateFormat dateFormat, String string) {
            super(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, dateFormat, string);
            this.IRRHROCICORHHHHCCIRCIRHIHRHOHH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRRHROCICORHHHHCCIRCIRHIHRHOHH;
        }

        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DateFormat dateFormat, String string) {
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, dateFormat, string);
        }

        @Override
        public Object getEmptyValue(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(0L);
            return gregorianCalendar;
        }

        public Calendar IRIRRICCOHORHCCCIIOHOOCOIIROHI(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            java.util.Date date = this._parseDate(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
            if (date == null) {
                return null;
            }
            if (this.IRRHROCICORHHHHCCIRCIRHIHRHOHH == null) {
                return cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(date);
            }
            try {
                Calendar calendar = this.IRRHROCICORHHHHCCIRCIRHIHRHOHH.newInstance(new Object[0]);
                calendar.setTimeInMillis(date.getTime());
                TimeZone timeZone = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.getTimeZone();
                if (timeZone != null) {
                    calendar.setTimeZone(timeZone);
                }
                return calendar;
            }
            catch (Exception exception) {
                return (Calendar)cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.handledType(), (Object)date, exception);
            }
        }

        @Override
        protected /* synthetic */ OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DateFormat dateFormat, String string) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(dateFormat, string);
        }

        @Override
        public /* synthetic */ Object deserialize(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return this.IRIRRICCOHORHCCCIIOHOOCOIIROHI(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
    }

    protected static abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T>
    extends COCICIOHOOIIHHHIRCHORHIIHOHRIR<T>
    implements RRHICHRIRRRCORIIIOICHIOIROCCRO {
        protected final DateFormat RIRRCCIRHHCCHIHHRCCCCHCHRIORHH;
        protected final String CCOOOIICHICOIICRORCORCCIHOHHRO;

        protected OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<?> clazz) {
            super(clazz);
            this.RIRRCCIRHHCCHIHHRCCCCHCHRIORHH = null;
            this.CCOOOIICHICOIICRORCORCCIHOHHRO = null;
        }

        protected OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, DateFormat dateFormat, String string) {
            super(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO._valueClass);
            this.RIRRCCIRHHCCHIHHRCCCCHCHRIORHH = dateFormat;
            this.CCOOOIICHICOIICRORCORCCIHOHHRO = string;
        }

        protected abstract OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DateFormat var1, String var2);

        @Override
        public OOOIOHCCCRHHIIRHHIORRIOIRORICO logicalType() {
            return OOOIOHCCCRHHIIRHHIORRIOIRORICO.DateTime;
        }

        @Override
        public ROHRORIOICHORHHHCRCIIRRHCCCOIR<?> createContextual(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
            ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2 = this.findFormatOverrides(cRIHCRIRROOHHOHCCHOCIICHHIRRHR, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, this.handledType());
            if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2 != null) {
                TimeZone timeZone = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.getTimeZone();
                Boolean bl = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.IHROHRHOIROORIHHHICRHIOOIOOOIR();
                if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.RCOHROROIHCOOIOCIOCIIICIOHHRHC()) {
                    String string = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.getPattern();
                    Locale locale = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.HICOROCCHIRHCOOCIOHOHRHOIRHORH() ? cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.RICCIIIRCRHIICHOOOROHHICCIRORC() : cRIHCRIRROOHHOHCCHOCIICHHIRRHR.RICCIIIRCRHIICHOOOROHHICCIRORC();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(string, locale);
                    if (timeZone == null) {
                        timeZone = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.getTimeZone();
                    }
                    simpleDateFormat.setTimeZone(timeZone);
                    if (bl != null) {
                        simpleDateFormat.setLenient(bl);
                    }
                    return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(simpleDateFormat, string);
                }
                if (timeZone != null) {
                    DateFormat dateFormat = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.HICRCRRICORCOCCCIHHCOCHOROROII().HHOOCOCOORHRIHRIHRRCROIRRRORRH();
                    if (dateFormat.getClass() == ORROHCOIIRHIHRRRICICIHOOCIOIRO.class) {
                        Locale locale = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.HICOROCCHIRHCOOCIOHOHRHOIRHORH() ? cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.RICCIIIRCRHIICHOOOROHHICCIRORC() : cRIHCRIRROOHHOHCCHOCIICHHIRRHR.RICCIIIRCRHIICHOOOROHHICCIRORC();
                        ORROHCOIIRHIHRRRICICIHOOCIOIRO oRROHCOIIRHIHRRRICICIHOOCIOIRO = (ORROHCOIIRHIHRRRICICIHOOCIOIRO)dateFormat;
                        oRROHCOIIRHIHRRRICICIHOOCIOIRO = oRROHCOIIRHIHRRRICICIHOOCIOIRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(timeZone);
                        oRROHCOIIRHIHRRRICICIHOOCIOIRO = oRROHCOIIRHIHRRRICICIHOOCIOIRO.RRHICHRIRRRCORIIIOICHIOIROCCRO(locale);
                        if (bl != null) {
                            oRROHCOIIRHIHRRRICICIHOOCIOIRO = oRROHCOIIRHIHRRRICICIHOOCIOIRO.RHOOIOOIORIIOOICHOOIICOHORIIHI(bl);
                        }
                        dateFormat = oRROHCOIIRHIHRRRICICIHOOCIOIRO;
                    } else {
                        dateFormat = (DateFormat)dateFormat.clone();
                        dateFormat.setTimeZone(timeZone);
                        if (bl != null) {
                            dateFormat.setLenient(bl);
                        }
                    }
                    return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(dateFormat, this.CCOOOIICHICOIICRORCORCCIHOHHRO);
                }
                if (bl != null) {
                    DateFormat dateFormat = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.HICRCRRICORCOCCCIHHCOCHOROROII().HHOOCOCOORHRIHRIHRRCROIRRRORRH();
                    String string = this.CCOOOIICHICOIICRORCORCCIHOHHRO;
                    if (dateFormat.getClass() == ORROHCOIIRHIHRRRICICIHOOCIOIRO.class) {
                        ORROHCOIIRHIHRRRICICIHOOCIOIRO oRROHCOIIRHIHRRRICICIHOOCIOIRO = (ORROHCOIIRHIHRRRICICIHOOCIOIRO)dateFormat;
                        oRROHCOIIRHIHRRRICICIHOOCIOIRO = oRROHCOIIRHIHRRRICICIHOOCIOIRO.RHOOIOOIORIIOOICHOOIICOHORIIHI(bl);
                        dateFormat = oRROHCOIIRHIHRRRICICIHOOCIOIRO;
                        string = oRROHCOIIRHIHRRRICICIHOOCIOIRO.OIRIHIHOOOHHICOIRCHIOCOROIOROC();
                    } else {
                        dateFormat = (DateFormat)dateFormat.clone();
                        dateFormat.setLenient(bl);
                        if (dateFormat instanceof SimpleDateFormat) {
                            ((SimpleDateFormat)dateFormat).toPattern();
                        }
                    }
                    if (string == null) {
                        string = "[unknown]";
                    }
                    return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(dateFormat, string);
                }
            }
            return this;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Override
        protected java.util.Date _parseDate(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            if (this.RIRRCCIRHHCCHIHHRCCCCHCHRIORHH != null && hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING)) {
                String string = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getText().trim();
                if (string.isEmpty()) {
                    com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this._checkFromStringCoercion(cRIHCRIRROOHHOHCCHOCIICHHIRRHR, string);
                    switch (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
                        case AsEmpty: {
                            return new java.util.Date(0L);
                        }
                    }
                    return null;
                }
                DateFormat dateFormat = this.RIRRCCIRHHCCHIHHRCCCCHCHRIORHH;
                synchronized (dateFormat) {
                    try {
                        return this.RIRRCCIRHHCCHIHHRCCCCHCHRIORHH.parse(string);
                    }
                    catch (ParseException parseException) {
                        return (java.util.Date)cRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.handledType(), string, "expected format \"%s\"", this.CCOOOIICHICOIICRORCORCCIHOHHRO);
                    }
                }
            }
            return super._parseDate(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
    }
}

