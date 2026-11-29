/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public abstract class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR {
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR() {
        super();
    }

    public static IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, Class<?> clazz) {
        if (clazz == com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class) {
            return new CRHICOOOCRHRIIHHOHHCRHICHIHROC();
        }
        if (Collection.class.isAssignableFrom(clazz)) {
            if (clazz == ArrayList.class) {
                return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCIHOHCHOHICRIIOCCOCRHRIIIOCOC;
            }
            if (Collections.EMPTY_SET.getClass() == clazz) {
                return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Collections.EMPTY_SET);
            }
            if (Collections.EMPTY_LIST.getClass() == clazz) {
                return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Collections.EMPTY_LIST);
            }
        } else if (Map.class.isAssignableFrom(clazz)) {
            if (clazz == LinkedHashMap.class) {
                return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHCIROHOHIRHHRICICHRIOORCOHIII;
            }
            if (clazz == HashMap.class) {
                return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCIIIIORCIRHHCCIIICHRRHHHHORIH;
            }
            if (Collections.EMPTY_MAP.getClass() == clazz) {
                return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Collections.EMPTY_MAP);
            }
        }
        return null;
    }

    private static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Serializable {
        private final static long ICHIRHOHOICHOIRORHIICHHCIOHCCH = 2L;
        protected final Object _value;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Object object) {
            super(object.getClass());
            this._value = object;
        }

        @Override
        public boolean COIIIHROROIICCCICCOHORRRIROHIH() {
            return true;
        }

        @Override
        public boolean ICIOOIRRHRCCIIOCHRORICHCICIRHH() {
            return true;
        }

        @Override
        public Object ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return this._value;
        }
    }

    private static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Serializable {
        private final static long IRHIIOCRCHROHCICOCHIICHHICOROI = 2L;
        final static public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CHCIROHOHIRHHRICICHRIOORCOHIII = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
            super(LinkedHashMap.class);
        }

        @Override
        public boolean COIIIHROROIICCCICCOHORRRIROHIH() {
            return true;
        }

        @Override
        public boolean ICIOOIRRHRCCIIOCHRORICHCICIRHH() {
            return true;
        }

        @Override
        public Object ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return new LinkedHashMap();
        }

        static {
        }
    }

    private static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Serializable {
        private final static long IICIHOHICOROIOIHRCRCCOOCOHORHC = 2L;
        final static public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OCIIIIORCIRHHCCIIICHRRHHHHORIH = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
            super(HashMap.class);
        }

        @Override
        public boolean COIIIHROROIICCCICCOHORRRIROHIH() {
            return true;
        }

        @Override
        public boolean ICIOOIRRHRCCIIOCHRORICHCICIRHH() {
            return true;
        }

        @Override
        public Object ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return new HashMap();
        }

        static {
        }
    }

    private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Serializable {
        private final static long HIHOCCHHICIOOOOHRCCHIIORRICOHR = 2L;
        final static public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCIHOHCHOHICRIIOCCOCRHRIIIOCOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super(ArrayList.class);
        }

        @Override
        public boolean COIIIHROROIICCCICCOHORRRIROHIH() {
            return true;
        }

        @Override
        public boolean ICIOOIRRHRCCIIOCHRORICHCICIRHH() {
            return true;
        }

        @Override
        public Object ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR) {
            return new ArrayList();
        }

        static {
        }
    }
}

