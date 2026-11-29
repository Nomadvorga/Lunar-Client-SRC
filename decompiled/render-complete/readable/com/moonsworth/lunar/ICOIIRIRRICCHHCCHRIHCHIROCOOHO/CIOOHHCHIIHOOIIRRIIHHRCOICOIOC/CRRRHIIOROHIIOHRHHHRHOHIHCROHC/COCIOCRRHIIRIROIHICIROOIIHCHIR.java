/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public abstract class COCIOCRRHIIRIROIHICIROOIIHCHIR {
    public COCIOCRRHIIRIROIHICIROOIIHCHIR() {
        super();
    }

    public abstract Object CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object var1, com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR var2, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var3, Object var4);

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends COCIOCRRHIIRIROIHICIROOIIHCHIR
    implements Serializable {
        private final static long HHOOOHROCRHHICOHIRCOIOCRCHCHOI = 1L;
        protected final Map<String, Object> RRHRCIOIIIHIRHOHRIHRHOHOORCCCH;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            this(new HashMap<String, Object>());
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Map<String, Object> map) {
            super();
            this.RRHRCIOIIIHIRHOHRIHRHOHOORCCCH = map;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCIHRCIHIIRIRCCRORROORHRRRICCC(String string, Object object) {
            this.RRHRCIOIIIHIRHOHRIHRHOHOORCCCH.put(string, object);
            return this;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOOIOHCCCRHHIIRHHIORRIOIRORICO(Class<?> clazz, Object object) {
            this.RRHRCIOIIIHIRHOHRIHRHOHOORCCCH.put(clazz.getName(), object);
            return this;
        }

        @Override
        public Object CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, Object object2) {
            String string;
            Object object3;
            if (!(object instanceof String)) {
                cRIHCRIRROOHHOHCCHOCIICHHIRRHR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHOIHCOCRIRRRRCHIOCCRROCCROOOC(object), String.format("Unrecognized inject value id type (%s), expecting String", CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OIHOHIIHIRICCOIIHICHCHRRHRCIRR(object)));
            }
            if ((object3 = this.RRHRCIOIIIHIRHOHRIHRHOHOORCCCH.get(string = (String)object)) == null && !this.RRHRCIOIIIHIRHOHRIHRHOHOORCCCH.containsKey(string)) {
                throw new IllegalArgumentException("No injectable id with value '" + string + "' found (for property '" + cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.getName() + "')");
            }
            return object3;
        }
    }
}

