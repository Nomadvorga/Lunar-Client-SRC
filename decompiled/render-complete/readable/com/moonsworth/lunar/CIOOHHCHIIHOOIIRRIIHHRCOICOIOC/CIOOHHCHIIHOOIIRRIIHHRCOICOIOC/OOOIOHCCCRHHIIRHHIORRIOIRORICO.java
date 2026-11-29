/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CICIOCIOOCROCIORCRHOHHRRIOOHHI;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRCICCIHHCRCROOIHHCIIHRHOIHOOI;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORROHCOIIRHIHRRRICICIHOOCIOIRO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RCORHCHCCORHIOICHIHCOOHHHOOHHH;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.ORROHCOIIRHIHRRRICICIHOOCIOIRO;
import io.gsonfire.GsonFireBuilder;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.TimeZone;
import okio.ByteString;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    static private Gson gson;
    static private boolean IOCOCCRCOORRCRIIHHHICRROHROROC;
    static private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ORRHHIHHRIOOHOHIROIRRCIOCOCCCO;
    static private ICOIIRIRRICCHHCCHRIHCHIROCOOHO HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO;
    static private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IROHHIRHRCOOHRHIOOCRHCHHIIRRII;
    static private CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIRHRIHCRIIIROHRCHRHRHHICCRCIR;
    static private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIIICORIRHHHRIRCROICROOIIORCOI;
    static final private ORROHCOIIRHIHRRRICICIHOOCIOIRO HCIOROHIIHHIRCIRCRIHCROICOOOCR;
    static final private DateTimeFormatter CCCIIHRCCROORCCCRCRICHICOIOHHH;

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
    }

    public static GsonBuilder HCIOHOHIHCHRRCORCCHRICCRRHICII() {
        GsonFireBuilder gsonFireBuilder = new GsonFireBuilder();
        GsonBuilder gsonBuilder = gsonFireBuilder.createGsonBuilder();
        return gsonBuilder;
    }

    private static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonElement jsonElement, String string) {
        JsonElement jsonElement2 = jsonElement.getAsJsonObject().get(string);
        if (null == jsonElement2) {
            throw new IllegalArgumentException("missing discriminator field: <" + string + ">");
        }
        return jsonElement2.getAsString();
    }

    private static Class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Map map, String string) {
        Class clazz = (Class)map.get(string);
        if (null == clazz) {
            throw new IllegalArgumentException("cannot determine model class of name: <" + string + ">");
        }
        return clazz;
    }

    public static Gson RRHIROCICOCCHRIIOHHIIIOIHIRRHC() {
        return gson;
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Gson gson) {
        OOOIOHCCCRHHIIRHHIORRIOIRORICO.gson = gson;
    }

    public static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(boolean bl) {
        IOCOCCRCOORRCRIIHHHICRROHROROC = bl;
    }

    public static String CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Object object) {
        return gson.toJson(object);
    }

    public static <T> T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Type type) {
        try {
            if (IOCOCCRCOORRCRIIHHHICRROHROROC) {
                JsonReader jsonReader = new JsonReader(new StringReader(string));
                jsonReader.setLenient(true);
                return gson.fromJson(jsonReader, type);
            }
            return gson.fromJson(string, type);
        }
        catch (JsonParseException jsonParseException) {
            if (type.equals(String.class)) {
                return (T)string;
            }
            throw jsonParseException;
        }
    }

    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(DateTimeFormatter dateTimeFormatter) {
        IROHHIRHRCOOHRHIOOCRHCHHIIRRII.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(dateTimeFormatter);
    }

    public static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(DateTimeFormatter dateTimeFormatter) {
        OIRHRIHCRIIIROHRCHRHRHHICCRCIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(dateTimeFormatter);
    }

    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(DateFormat dateFormat) {
        ORRHHIHHRIOOHOHIROIRRCIOCOCCCO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(dateFormat);
    }

    public static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(DateFormat dateFormat) {
        HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(dateFormat);
    }

    static {
        IOCOCCRCOORRCRIIHHHICRROHROROC = false;
        ORRHHIHHRIOOHOHIROIRRCIOCOCCCO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
        HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO();
        IROHHIRHRCOOHRHIOOCRHCHHIIRRII = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
        OIRHRIHCRIIIROHRCHRHRHHICCRCIR = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
        RIIICORIRHHHRIRCROICROOIIORCOI = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
        HCIOROHIIHHIRCIRCRIHCROICOOOCR = new ORROHCOIIRHIHRRRICICIHOOCIOIRO().CRIHCRIRROOHHOHCCHOCIICHHIRRHR(TimeZone.getTimeZone(ZoneId.systemDefault())).CIOIOOIIOCRRHHOOHRCOOHCIIOHIII(true);
        CCCIIHRCCROORCCCRCRICHICOIOHHH = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
        GsonBuilder gsonBuilder = OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCIOHOHIHCHRRCORCCHRICCRRHICII();
        gsonBuilder.registerTypeAdapter((Type)((Object)java.util.Date.class), ORRHHIHHRIOOHOHIROIRRCIOCOCCCO);
        gsonBuilder.registerTypeAdapter((Type)((Object)Date.class), HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO);
        gsonBuilder.registerTypeAdapter((Type)((Object)OffsetDateTime.class), IROHHIRHRCOOHRHIOOCRHCHHIIRRII);
        gsonBuilder.registerTypeAdapter((Type)((Object)LocalDate.class), OIRHRIHCRIIIROHRCHRHRHHICCRCIR);
        gsonBuilder.registerTypeAdapter((Type)((Object)byte[].class), RIIICORIRHHHRIRCROICROOIIORCOI);
        gsonBuilder.registerTypeAdapterFactory(new CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO());
        gsonBuilder.registerTypeAdapterFactory(new CCIHRCIHIIRIRCCRORROORHRRRICCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new HRCICCIHHCRCROOIHHCIIHRHOIHOOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new RCORHCHCCORHIOICHIHCOOHHHOOHHH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new HRHHIHCRCCIORIOOIIHROOIIRHIOHH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new CORCRIRHROCICICHRHCIRCIHRHCIIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new ORROHCOIIRHIHRRRICICIHOOCIOIRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new CICIOCIOOCROCIORCRHOHHRRIOOHHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gsonBuilder.registerTypeAdapterFactory(new COCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
        gson = gsonBuilder.create();
    }

    public static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends TypeAdapter<OffsetDateTime> {
        private DateTimeFormatter CHHHHCHIOOOCICOIIRCORCIHCRCOII;

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
            this(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        }

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(DateTimeFormatter dateTimeFormatter) {
            super();
            this.CHHHHCHIOOOCICOIIRCORCIHCRCOII = dateTimeFormatter;
        }

        public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(DateTimeFormatter dateTimeFormatter) {
            this.CHHHHCHIOOOCICOIIRCORCIHCRCOII = dateTimeFormatter;
        }

        public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, OffsetDateTime offsetDateTime) {
            if (offsetDateTime == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(this.CHHHHCHIOOOCICOIIRCORCIHCRCOII.format(offsetDateTime));
            }
        }

        public OffsetDateTime CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonReader jsonReader) {
            switch (jsonReader.peek()) {
                case NULL: {
                    jsonReader.nextNull();
                    return null;
                }
            }
            Object object = jsonReader.nextString();
            if (((String)object).endsWith("+0000")) {
                object = ((String)object).substring(0, ((String)object).length() - 5) + "Z";
            }
            return OffsetDateTime.parse((CharSequence)object, this.CHHHHCHIOOOCICOIIRCORCIHCRCOII);
        }

        @Override
        public Object read(JsonReader jsonReader) {
            return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonReader);
        }

        @Override
        public void write(JsonWriter jsonWriter, Object object) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (OffsetDateTime)object);
        }
    }

    public static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends TypeAdapter<LocalDate> {
        private DateTimeFormatter CHHHHCHIOOOCICOIIRCORCIHCRCOII;

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
            this(DateTimeFormatter.ISO_LOCAL_DATE);
        }

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(DateTimeFormatter dateTimeFormatter) {
            super();
            this.CHHHHCHIOOOCICOIIRCORCIHCRCOII = dateTimeFormatter;
        }

        public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(DateTimeFormatter dateTimeFormatter) {
            this.CHHHHCHIOOOCICOIIRCORCIHCRCOII = dateTimeFormatter;
        }

        public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, LocalDate localDate) {
            if (localDate == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(this.CHHHHCHIOOOCICOIIRCORCIHCRCOII.format(localDate));
            }
        }

        public LocalDate OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonReader jsonReader) {
            switch (jsonReader.peek()) {
                case NULL: {
                    jsonReader.nextNull();
                    return null;
                }
            }
            String string = jsonReader.nextString();
            return LocalDate.parse(string, this.CHHHHCHIOOOCICOIIRCORCIHCRCOII);
        }

        @Override
        public Object read(JsonReader jsonReader) {
            return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonReader);
        }

        @Override
        public void write(JsonWriter jsonWriter, Object object) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (LocalDate)object);
        }
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends TypeAdapter<java.util.Date> {
        private DateFormat HCCHCOOHHRCRCCOROCHHCHRIIRCIRR;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DateFormat dateFormat) {
            super();
            this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR = dateFormat;
        }

        public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(DateFormat dateFormat) {
            this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR = dateFormat;
        }

        @Override
        public void write(JsonWriter jsonWriter, java.util.Date date) {
            if (date == null) {
                jsonWriter.nullValue();
            } else {
                String string = this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR != null ? this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR.format(date) : date.toInstant().atOffset(ZoneOffset.UTC).format(CCCIIHRCCROORCCCRCRICHICOIOHHH);
                jsonWriter.value(string);
            }
        }

        @Override
        public java.util.Date java_util_Date_read(JsonReader jsonReader) {
            try {
                switch (jsonReader.peek()) {
                    case NULL: {
                        jsonReader.nextNull();
                        return null;
                    }
                }
                String string = jsonReader.nextString();
                try {
                    if (this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR != null) {
                        return this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR.parse(string);
                    }
                    return HCIOROHIIHHIRCIRCRIHCROICOOOCR.parse(string);
                }
                catch (ParseException parseException) {
                    throw new JsonParseException(parseException);
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw new JsonParseException(illegalArgumentException);
            }
        }

        @Override
        public Object java_lang_Object_read(JsonReader jsonReader) {
            return this.java_util_Date_read(jsonReader);
        }

        @Override
        public void write(JsonWriter jsonWriter, Object object) {
            this.write(jsonWriter, (java.util.Date)object);
        }
    }

    public static class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends TypeAdapter<Date> {
        private DateFormat HCCHCOOHHRCRCCOROCHHCHRIIRCIRR;

        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
            super();
        }

        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(DateFormat dateFormat) {
            super();
            this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR = dateFormat;
        }

        public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(DateFormat dateFormat) {
            this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR = dateFormat;
        }

        @Override
        public void write(JsonWriter jsonWriter, Date date) {
            if (date == null) {
                jsonWriter.nullValue();
            } else {
                String string = this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR != null ? this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR.format(date) : date.toString();
                jsonWriter.value(string);
            }
        }

        @Override
        public Date java_sql_Date_read(JsonReader jsonReader) {
            switch (jsonReader.peek()) {
                case NULL: {
                    jsonReader.nextNull();
                    return null;
                }
            }
            String string = jsonReader.nextString();
            try {
                if (this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR != null) {
                    return new Date(this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR.parse(string).getTime());
                }
                return new Date(HCIOROHIIHHIRCIRCRIHCROICOOOCR.parse(string).getTime());
            }
            catch (ParseException parseException) {
                throw new JsonParseException(parseException);
            }
        }

        @Override
        public Object java_lang_Object_read(JsonReader jsonReader) {
            return this.java_sql_Date_read(jsonReader);
        }

        @Override
        public void write(JsonWriter jsonWriter, Object object) {
            this.write(jsonWriter, (Date)object);
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends TypeAdapter<byte[]> {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, byte[] byArray) {
            if (byArray == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(ByteString.of(byArray).base64());
            }
        }

        public byte[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonReader jsonReader) {
            switch (jsonReader.peek()) {
                case NULL: {
                    jsonReader.nextNull();
                    return null;
                }
            }
            String string = jsonReader.nextString();
            ByteString byteString = ByteString.decodeBase64(string);
            return byteString.toByteArray();
        }

        @Override
        public Object read(JsonReader jsonReader) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonReader);
        }

        @Override
        public void write(JsonWriter jsonWriter, Object object) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (byte[])object);
        }
    }
}

