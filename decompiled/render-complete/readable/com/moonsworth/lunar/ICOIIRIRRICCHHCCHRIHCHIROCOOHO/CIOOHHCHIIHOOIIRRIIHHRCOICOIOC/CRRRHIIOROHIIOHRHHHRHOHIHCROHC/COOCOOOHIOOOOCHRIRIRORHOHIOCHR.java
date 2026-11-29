/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class COOCOOOHIOOOOCHRIRIRORHOHIOCHR
extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    private final static long RCCIIOICRHIRHOHORRCCRHCHHCHIRI = 3L;
    final static int CCIRIIRHIHRIOHHOCHRHIRCRIOICHI = 1000;
    protected LinkedList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HROCIOCRHROCIHRRIIROHHRCCCHCHC;
    protected transient Closeable CCCIRRRICHCRRCCOOHIROCOHIOIRHH;

    @Deprecated
    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String string) {
        super(string);
    }

    @Deprecated
    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String string, Throwable throwable) {
        super(string, throwable);
    }

    @Deprecated
    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String string, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
        super(string, oCOCOCCRHCHOHCCHOROCHRHOIIIIRR);
    }

    @Deprecated
    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String string, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Throwable throwable) {
        super(string, oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, throwable);
    }

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Closeable closeable, String string) {
        super(string);
        this.CCCIRRRICHCRRCCOOHIROCOHIOIRHH = closeable;
        if (closeable instanceof HCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
            this.RRHCCHHROCOIRHHIIRICOCCICCRRIR = ((HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)closeable).RRORCOCOICICICCCROCIIIIORHIIRC();
        }
    }

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Closeable closeable, String string, Throwable throwable) {
        super(string, throwable);
        this.CCCIRRRICHCRRCCOOHIROCOHIOIRHH = closeable;
        if (throwable instanceof ICOIIRIRRICCHHCCHRIHCHIROCOOHO) {
            this.RRHCCHHROCOIRHHIIRICOCCICCRRIR = ((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)throwable).ICHIIHHCHIOOHIIIHHCIOIOHHHOCCH();
        } else if (closeable instanceof HCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
            this.RRHCCHHROCOIRHHIIRICOCCICCRRIR = ((HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)closeable).RRORCOCOICICICCCROCIIIIORHIIRC();
        }
    }

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Closeable closeable, String string, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
        super(string, oCOCOCCRHCHOHCCHOROCHRHOIIIIRR);
        this.CCCIRRRICHCRRCCOOHIROCOHIOIRHH = closeable;
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, String string) {
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, string);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, String string, Throwable throwable) {
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR((Closeable)hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, string, throwable);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC, String string) {
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR((Closeable)oHICCRROROHOORIOHHOIHIHHIRCOHC, string, (Throwable)null);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OHICCRROROHOORIOHHOIHIHHIRCOHC oHICCRROROHOORIOHHOIHIHHIRCOHC, String string, Throwable throwable) {
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR((Closeable)oHICCRROROHOORIOHHOIHIHHIRCOHC, string, throwable);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, String string) {
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRIHCRIRROOHHOHCCHOCIICHHIRRHR), string);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, String string, Throwable throwable) {
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR((Closeable)COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRIHCRIRROOHHOHCCHOCIICHHIRRHR), string, throwable);
    }

    private static HCOOHOOCIIIHOICIOCHCOCCOIIIIIH CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
        return cRIHCRIRROOHHOHCCHOCIICHHIRRHR == null ? null : cRIHCRIRROOHHOHCCHOCIICHHIRRHR.HOHHCHRCHROCROHRICICICHRIRCRHO();
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, String string) {
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHHIHHHCCHIORIOORIHOICHOORCOOR), string);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, String string, Throwable throwable) {
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR((Closeable)COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHHIHHHCCHIORIOORIHOICHOORCOOR), string, throwable);
    }

    private static OHICCRROROHOORIOHHOIHIHHIRCOHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        return hHHIHHHCCHIORIOORIHOICHOORCOOR == null ? null : hHHIHHHCCHIORIOORIHOICHOORCOOR.ROHCORHROCOOOIIRCCIOIIHIRIIIIO();
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IOException iOException) {
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(null, String.format("Unexpected IOException (of type %s): %s", iOException.getClass().getName(), CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(iOException)));
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Throwable throwable, Object object, String string) {
        return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(throwable, new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object, string));
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Throwable throwable, Object object, int n) {
        return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(throwable, new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object, n));
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Throwable throwable, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR;
        if (throwable instanceof COOCOOOHIOOOOCHRIRIRORHOHIOCHR) {
            cOOCOOOHIOOOOCHRIRIRORHOHIOCHR = (COOCOOOHIOOOOCHRIRIRORHOHIOCHR)throwable;
        } else {
            Object object;
            String string = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(throwable);
            if (string == null || string.isEmpty()) {
                string = "(was " + throwable.getClass().getName() + ")";
            }
            Closeable closeable = null;
            if (throwable instanceof ICOIIRIRRICCHHCCHRIHCHIROCOOHO && (object = ((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)throwable).CRHRHCHOROROCOIIROICCICROICIHC()) instanceof Closeable) {
                closeable = (Closeable)object;
            }
            cOOCOOOHIOOOOCHRIRIRORHOHIOCHR = new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(closeable, string, throwable);
        }
        cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        return cOOCOOOHIOOOOCHRIRIRORHOHIOCHR;
    }

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR COCIOCRRHIIRIROIHICIROOIIHCHIR(Throwable throwable) {
        this.initCause(throwable);
        return this;
    }

    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ICCHHCOIICCHRIHOCHRCRCCIHORIOC() {
        if (this.HROCIOCRHROCIHRRIIROHHRCCCHCHC == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(this.HROCIOCRHROCIHRRIIROHHRCCCHCHC);
    }

    public String RHRRCHOHCICRROCIHHIORIOROOHHHI() {
        return this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(new StringBuilder()).toString();
    }

    public StringBuilder HRIIORRRCCIIHRRIOHOHHIHROCIOHI(StringBuilder stringBuilder) {
        this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(stringBuilder);
        return stringBuilder;
    }

    @Override
    public void RRHICHRIRRRCORIIIOICHIOIROCCRO(Object object, String string) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object, string));
    }

    @Override
    public void CRHICOOOCRHRIIHHOHHCRHICHIHROC(Object object, int n) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object, n));
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (this.HROCIOCRHROCIHRRIIROHHRCCCHCHC == null) {
            this.HROCIOCRHROCIHRRIIROHHRCCCHCHC = new LinkedList();
        }
        if (this.HROCIOCRHROCIHRRIIROHHRCCCHCHC.size() < 1000) {
            this.HROCIOCRHROCIHRRIIROHHRCCCHCHC.addFirst(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
    }

    @Override
    @CRHICOOOCRHRIIHHOHHCRHICHIHROC
    public Object CRHRHCHOROROCOIIROICCICROICIHC() {
        return this.CCCIRRRICHCRRCCOOHIROCOHIOIRHH;
    }

    @Override
    public String getLocalizedMessage() {
        return this.HOROCRIRHRHIHHICCCHRCRRCHHOROO();
    }

    @Override
    public String getMessage() {
        return this.HOROCRIRHRHIHHICCCHRCRRCHHOROO();
    }

    protected String HOROCRIRHRHIHHICCCHRCRRCHHOROO() {
        String string = super.getMessage();
        if (this.HROCIOCRHROCIHRRIIROHHRCCCHCHC == null) {
            return string;
        }
        StringBuilder stringBuilder = string == null ? new StringBuilder() : new StringBuilder(string);
        stringBuilder.append(" (through reference chain: ");
        stringBuilder = this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(stringBuilder);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }

    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.getMessage();
    }

    protected void OOOIOHCCCRHHIIRHHIORRIOIRORICO(StringBuilder stringBuilder) {
        if (this.HROCIOCRHROCIHRRIIROHHRCCCHCHC == null) {
            return;
        }
        Iterator iterator = this.HROCIOCRHROCIHRRIIROHHRCCCHCHC.iterator();
        while (iterator.hasNext()) {
            stringBuilder.append(((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)iterator.next()).toString());
            if (!iterator.hasNext()) continue;
            stringBuilder.append("->");
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Serializable {
        private final static long RCIIIIIRIIROHHIOOHCHHCHRHHCHCH = 2L;
        protected transient Object IIRCCICOROCCHIRHCRHOICIROICORO;
        protected String HCRIHICHIROORCRRHOOORHRHRIHIIC;
        protected int _index = -1;
        protected String OHRICHHOHOIROOIIRROOOROHHCHOHO;

        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object) {
            super();
            this.IIRCCICOROCCHIRHCRHOICIROICORO = object;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, String string) {
            super();
            this.IIRCCICOROCCHIRHCRHOICIROICORO = object;
            if (string == null) {
                throw new NullPointerException("Cannot pass null fieldName");
            }
            this.HCRIHICHIROORCRRHOOORHRHRIHIIC = string;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, int n) {
            super();
            this.IIRCCICOROCCHIRHCRHOICIROICORO = object;
            this._index = n;
        }

        void CIRHHIORIICROCHHRCHCORHHRCORIH(String string) {
            this.HCRIHICHIROORCRRHOOORHRHRIHIIC = string;
        }

        void setIndex(int n) {
            this._index = n;
        }

        void setDescription(String string) {
            this.OHRICHHOHOIROOIIRROOOROHHCHOHO = string;
        }

        @CRHICOOOCRHRIIHHOHHCRHICHIHROC
        public Object IICHCIRIOHICHHCHHOOOOHCROCCRHH() {
            return this.IIRCCICOROCCHIRHCRHOICIROICORO;
        }

        public String getFieldName() {
            return this.HCRIHICHIROORCRRHOOORHRHRIHIIC;
        }

        public int getIndex() {
            return this._index;
        }

        public String getDescription() {
            if (this.OHRICHHOHOIROOIIRROOOROHHCHOHO == null) {
                StringBuilder stringBuilder = new StringBuilder();
                if (this.IIRCCICOROCCHIRHCRHOICIROICORO == null) {
                    stringBuilder.append("UNKNOWN");
                } else {
                    Class<?> clazz = this.IIRCCICOROCCHIRHCRHOICIROICORO instanceof Class ? (Class<?>)this.IIRCCICOROCCHIRHCRHOICIROICORO : this.IIRCCICOROCCHIRHCRHOICIROICORO.getClass();
                    int n = 0;
                    while (clazz.isArray()) {
                        clazz = clazz.getComponentType();
                        ++n;
                    }
                    stringBuilder.append(clazz.getName());
                    while (--n >= 0) {
                        stringBuilder.append("[]");
                    }
                }
                stringBuilder.append('[');
                if (this.HCRIHICHIROORCRRHOOORHRHRIHIIC != null) {
                    stringBuilder.append('\"');
                    stringBuilder.append(this.HCRIHICHIROORCRRHOOORHRHRIHIIC);
                    stringBuilder.append('\"');
                } else if (this._index >= 0) {
                    stringBuilder.append(this._index);
                } else {
                    stringBuilder.append('?');
                }
                stringBuilder.append(']');
                this.OHRICHHOHOIROOIIRROOOROHHCHOHO = stringBuilder.toString();
            }
            return this.OHRICHHOHOIROOIIRROOOROHHCHOHO;
        }

        public String toString() {
            return this.getDescription();
        }

        Object writeReplace() {
            this.getDescription();
            return this;
        }
    }
}

