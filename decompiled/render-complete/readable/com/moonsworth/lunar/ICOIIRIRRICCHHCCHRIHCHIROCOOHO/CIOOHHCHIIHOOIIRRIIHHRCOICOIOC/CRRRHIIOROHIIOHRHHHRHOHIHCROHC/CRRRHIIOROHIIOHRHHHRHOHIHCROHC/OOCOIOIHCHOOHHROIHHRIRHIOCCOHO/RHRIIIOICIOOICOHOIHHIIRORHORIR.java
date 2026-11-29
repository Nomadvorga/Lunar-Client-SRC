/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import java.io.File;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Currency;
import java.util.IllformedLocaleException;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;

public abstract class RHRIIIOICIOOICOHOIHHIIRORHORIR<T>
extends COCICIOHOOIIHHHIRCHORHIIHOHRIR<T> {
    public static Class<?>[] types() {
        return new Class[]{File.class, URL.class, URI.class, Class.class, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class, Currency.class, Pattern.class, Locale.class, Charset.class, TimeZone.class, InetAddress.class, InetSocketAddress.class, StringBuilder.class, StringBuffer.class};
    }

    protected RHRIIIOICIOOICOHOIHHIIRORHORIR(Class<?> clazz) {
        super(clazz);
    }

    public static RHRIIIOICIOOICOHOIHHIIRORHORIR<?> ORHCORIOORICHOCHOHHCCRRHOICOCH(Class<?> clazz) {
        int n = 0;
        if (clazz == File.class) {
            n = 1;
        } else if (clazz == URL.class) {
            n = 2;
        } else if (clazz == URI.class) {
            n = 3;
        } else if (clazz == Class.class) {
            n = 4;
        } else if (clazz == HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class) {
            n = 5;
        } else if (clazz == Currency.class) {
            n = 6;
        } else if (clazz == Pattern.class) {
            n = 7;
        } else if (clazz == Locale.class) {
            n = 8;
        } else if (clazz == Charset.class) {
            n = 9;
        } else if (clazz == TimeZone.class) {
            n = 10;
        } else if (clazz == InetAddress.class) {
            n = 11;
        } else if (clazz == InetSocketAddress.class) {
            n = 12;
        } else {
            if (clazz == StringBuilder.class) {
                return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
            }
            if (clazz == StringBuffer.class) {
                return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
            }
            return null;
        }
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, n);
    }

    @Override
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO logicalType() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.OtherScalar;
    }

    @Override
    public T deserialize(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        Object object;
        String string = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getValueAsString();
        if (string == null) {
            object = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IIHRCRIHORRIOROCRCROOOIHRIHIHH();
            if (object != COIRICIRIIORIRCORHOHICHOHHHRHO.START_OBJECT) {
                return (T)this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR, (COIRICIRIIORIRCORHOHICHOHHHRHO)((Object)object));
            }
            string = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, this, this._valueClass);
        }
        if (string.isEmpty()) {
            return (T)this.RHRIIIOICIOOICOHOIHHIIRORHORIR(cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
        if (this.OHHCRIHICOOOHICOOORCIIHROCOIIC()) {
            object = string;
            if ((string = string.trim()) != object && string.isEmpty()) {
                return (T)this.RHRIIIOICIOOICOHOIHHIIRORHORIR(cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
            }
        }
        object = null;
        try {
            return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
        catch (IllegalArgumentException | MalformedURLException exception) {
            object = exception;
            String string2 = "not a valid textual representation";
            String string3 = ((Throwable)object).getMessage();
            if (string3 != null) {
                string2 = string2 + ", problem: " + string3;
            }
            throw cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, this._valueClass, string2).COCIOCRRHIIRIROIHICIROOIIHCHIR((Throwable)object);
        }
    }

    protected abstract T OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String var1, CRIHCRIRROOHHOHCCHOCIICHHIRRHR var2);

    protected boolean OHHCRIHICOOOHICOOORCIIHROCOIIC() {
        return true;
    }

    protected Object CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO) {
        if (cOIRICIRIIORIRCORHOHICHOHHHRHO == COIRICIRIIORIRCORHOHICHOHHHRHO.START_ARRAY) {
            return this._deserializeFromArray(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
        if (cOIRICIRIIORIRCORHOHICHOHHHRHO == COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_EMBEDDED_OBJECT) {
            Object object = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HOHIICRCHIHRCCROCHRHCHIRHRIOOH();
            if (object == null) {
                return null;
            }
            if (this._valueClass.isAssignableFrom(object.getClass())) {
                return object;
            }
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
        return cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this._valueClass, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
    }

    protected T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, "Don't know how to convert embedded Object of type %s into %s", object.getClass().getName(), this._valueClass.getName());
        return null;
    }

    @Deprecated
    protected final T OICOIHRHOHRHCHORCHIICRRORCRHIO() {
        return null;
    }

    protected Object RHRIIIOICIOOICOHOIHHIIRORHORIR(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.logicalType(), this._valueClass, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.EmptyString);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.Fail) {
            cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, "Cannot coerce empty String (\"\") to %s (but could if enabling coercion using `CoercionConfig`)", this._coercedTypeDesc());
        }
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.AsNull) {
            return this.getNullValue(cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.AsEmpty) {
            return this.getEmptyValue(cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }
        return this.COIRICIRIIORIRCORHOHICHOHHHRHO(cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
    }

    protected Object COIRICIRIIORIRCORHOHICHOHHHRHO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        return this.getNullValue(cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
    }

    static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends RHRIIIOICIOOICOHOIHHIIRORHORIR<Object> {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super(StringBuffer.class);
        }

        @Override
        public OOOIOHCCCRHHIIRHHIORRIOIRORICO logicalType() {
            return OOOIOHCCCRHHIIRHHIORRIOIRORICO.Textual;
        }

        @Override
        public Object getEmptyValue(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return new StringBuffer();
        }

        @Override
        public Object deserialize(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            String string = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getValueAsString();
            if (string != null) {
                return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
            }
            return super.deserialize(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }

        @Override
        protected Object OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return new StringBuffer(string);
        }
    }

    static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends RHRIIIOICIOOICOHOIHHIIRORHORIR<Object> {
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
            super(StringBuilder.class);
        }

        @Override
        public OOOIOHCCCRHHIIRHHIORRIOIRORICO logicalType() {
            return OOOIOHCCCRHHIIRHHIORRIOIRORICO.Textual;
        }

        @Override
        public Object getEmptyValue(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return new StringBuilder();
        }

        @Override
        public Object deserialize(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            String string = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getValueAsString();
            if (string != null) {
                return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
            }
            return super.deserialize(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }

        @Override
        protected Object OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return new StringBuilder(string);
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends RHRIIIOICIOOICOHOIHHIIRORHORIR<Object> {
        private final static long HHOOCROOOHCIIRCHHHOCIOOCHIHCCR = 1L;
        final static public int ROCHRIIOHHHCRHIRIIIHOOROHHCIII = 1;
        final static public int ORCIRCRIRICCHIHOOOCIICIOIOHCHC = 2;
        final static public int IOORHCIHIOICIRICIOHRIIRCOCIOHI = 3;
        final static public int RHCRRRICRIRRHOOORHOOOHCHHIOROC = 4;
        final static public int HHRCIRHHCIHHROOOHHCHOCHORRRRHO = 5;
        final static public int COHIRHHROOOHRRHHCHOCHRCORHICRH = 6;
        final static public int OIIRORIICIROIOIRCRHIRICRHOIRRO = 7;
        final static public int ICCIHORRORHHIHRICCIROIORRCCHIC = 8;
        final static public int RIORCOOIRCHORCRHIIRHRIHHOIICOH = 9;
        final static public int CCOHCIRRHCIOOICCRROHIRHIRHRHIO = 10;
        final static public int RRICRIIHRHIIHOCOHRROOHCRORRRCO = 11;
        final static public int ICCCCCHHCCOOCOICOCOIIIOCORHIIH = 12;
        protected final static String RRIOROHHCCOCHRIRIHOCHRRRCCRCIH = "_#";
        protected final int OIOICCOOCHRRRROHIOICCCRRRORHRO;

        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz, int n) {
            super(clazz);
            this.OIOICCOOCHRRRROHIOICCCRRRORHRO = n;
        }

        @Override
        protected Object OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            switch (this.OIOICCOOCHRRRROHIOICCCRRRORHRO) {
                case 1: {
                    return new File(string);
                }
                case 2: {
                    return new URL(string);
                }
                case 3: {
                    return URI.create(string);
                }
                case 4: {
                    try {
                        return cRIHCRIRROOHHOHCCHOCIICHHIRRHR.findClass(string);
                    }
                    catch (Exception exception) {
                        return cRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this._valueClass, (Object)string, com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.getRootCause(exception));
                    }
                }
                case 5: {
                    return cRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCHHOHRRIOOCIOHHHOHCRICHHOOIHR().HICRCRHCRIICORHHIRICCRCOOCOOOH(string);
                }
                case 6: {
                    return Currency.getInstance(string);
                }
                case 7: {
                    return Pattern.compile(string);
                }
                case 8: {
                    return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(string, cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
                }
                case 9: {
                    return Charset.forName(string);
                }
                case 10: {
                    return TimeZone.getTimeZone(string);
                }
                case 11: {
                    return InetAddress.getByName(string);
                }
                case 12: {
                    if (string.startsWith("[")) {
                        int n = string.lastIndexOf(93);
                        if (n == -1) {
                            throw new com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cRIHCRIRROOHHOHCCHOCIICHHIRRHR.HOHHCHRCHROCROHRICICICHRIRCRHO(), "Bracketed IPv6 address must contain closing bracket", (Object)string, InetSocketAddress.class);
                        }
                        int n2 = string.indexOf(58, n);
                        int n3 = n2 > -1 ? Integer.parseInt(string.substring(n2 + 1)) : 0;
                        return new InetSocketAddress(string.substring(0, n + 1), n3);
                    }
                    int n = string.indexOf(58);
                    if (n >= 0 && string.indexOf(58, n + 1) < 0) {
                        int n4 = Integer.parseInt(string.substring(n + 1));
                        return new InetSocketAddress(string.substring(0, n), n4);
                    }
                    return new InetSocketAddress(string, 0);
                }
            }
            IHRRIHORRHOCOIOROOCIHROHHCOIRH.ORIRCHCOOCCROORCOCHHICCIOHOHCR();
            return null;
        }

        @Override
        public Object getEmptyValue(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            switch (this.OIOICCOOCHRRRROHIOICCCRRRORHRO) {
                case 3: {
                    return URI.create("");
                }
                case 8: {
                    return Locale.ROOT;
                }
            }
            return super.getEmptyValue(cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }

        @Override
        protected Object COIRICIRIIORIRCORHOHICHOHHHRHO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return this.getEmptyValue(cRIHCRIRROOHHOHCCHOCIICHHIRRHR);
        }

        @Override
        protected boolean OHHCRIHICOOOHICOOORCIIHROCOIIC() {
            return this.OIOICCOOCHRRRROHIOICCCRRRORHRO != 7;
        }

        protected int CHOOOIORICIHCOHHRHOCOCOCRIORCO(String string) {
            int n = string.length();
            for (int i = 0; i < n; ++i) {
                char c = string.charAt(i);
                if (c != '_' && c != '-') continue;
                return i;
            }
            return -1;
        }

        private Locale CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            int n = this.CHOOOIORICIHCOHHRHOCOCOCRIORCO(string);
            if (n < 0) {
                return new Locale(string);
            }
            String string2 = string.substring(0, n);
            if ((n = this.CHOOOIORICIHCOHHRHOCOCOCRIORCO(string = string.substring(n + 1))) < 0) {
                return new Locale(string2, string);
            }
            String string3 = string.substring(0, n);
            int n2 = string.indexOf("_#");
            if (n2 < 0) {
                return new Locale(string2, string3, string.substring(n + 1));
            }
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, n, string2, string3, n2);
        }

        private Locale CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, int n, String string2, String string3, int n2) {
            String string4 = "";
            try {
                int n3;
                if (n2 > 0 && n2 > n) {
                    string4 = string.substring(n + 1, n2);
                }
                if ((n3 = (string = string.substring(n2 + 2)).indexOf(95)) < 0) {
                    int n4 = string.indexOf(45);
                    if (n4 < 0) {
                        return new Locale.Builder().setLanguage(string2).setRegion(string3).setVariant(string4).setScript(string).build();
                    }
                    return new Locale.Builder().setLanguage(string2).setRegion(string3).setVariant(string4).setExtension(string.charAt(0), string.substring(n4 + 1)).build();
                }
                int n5 = string.length();
                Locale.Builder builder = new Locale.Builder().setLanguage(string2).setRegion(string3).setVariant(string4).setScript(string.substring(0, n3));
                if (n3 + 1 < n5) {
                    builder = builder.setExtension(string.charAt(n3 + 1), string.substring(Math.min(n5, n3 + 3)));
                }
                return builder.build();
            }
            catch (IllformedLocaleException illformedLocaleException) {
                return new Locale(string2, string3, string4);
            }
        }
    }
}

