/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHOROIOROHOCRHCRCCCHORRCIORIRI;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value={ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(value=RetentionPolicy.RUNTIME)
@com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
public @interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public String value() default "";

    public HHOROIOROHOCRHCRCCCHORRCIORIRI IHCHIHROIHCHOHRIIOOHCRCRCCCCOH() default HHOROIOROHOCRHCRCCCHORRCIORIRI.DEFAULT;

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC>,
    Serializable {
        private static final long OROIOICCIIRHROOIHCOCCCHCOHIRHH = 1L;
        protected static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RORROOICHORHCHHCOIORCIOICRCHCH = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, null);
        protected final Object RRHOIOIHHIRCOCORRRRRROIRHIIHCO;
        protected final Boolean IRIIRIHOOOCRICIOCCOORIOCORORRO;

        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, Boolean bl) {
            super();
            this.RRHOIOIHHIRCOCORRRRRROIRHIIHCO = object;
            this.IRIIRIHOOOCRICIOCCOORIOCORORRO = bl;
        }

        @Override
        public Class<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> OIRROOCCIOROCHRORCICRICRCHHIHI() {
            return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class;
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIOCRICIROOCIOCRCRCCRCCIOHRCCH() {
            return RORROOICHORHCHHCOIORCIOICRCHCH;
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, Boolean bl) {
            if ("".equals(object)) {
                object = null;
            }
            if (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(object, bl)) {
                return RORROOICHORHCHHCOIORCIOICRCHCH;
            }
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object, bl);
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
            if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC == null) {
                return RORROOICHORHCHHCOIORCIOICRCHCH;
            }
            return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.value(), cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHCHIHROIHCHOHRIIOOHCRCRCCCCOH().asBoolean());
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCOROHICRRICCICCIIOIIORRRIRHIC(Object object) {
            return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object, null);
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCCOHCROCRROOOCRIROCOOHORHOHII(Object object) {
            if (object == null ? this.RRHOIOIHHIRCOCORRRRRROIRHIIHCO == null : object.equals(this.RRHOIOIHHIRCOCORRRRRROIRHIIHCO)) {
                return this;
            }
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object, this.IRIIRIHOOOCRICIOCCOORIOCORORRO);
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ORHCIRRHIIIOHOCOOIOIRORIOCCICR(Boolean bl) {
            if (bl == null ? this.IRIIRIHOOOCRICIOCCOORIOCORORRO == null : bl.equals(this.IRIIRIHOOOCRICIOCCOORIOCORORRO)) {
                return this;
            }
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RRHOIOIHHIRCOCORRRRRROIRHIIHCO, bl);
        }

        public Object IHRCHIOIRIHOICOCROHICIIOOHIROI() {
            return this.RRHOIOIHHIRCOCORRRRRROIRHIIHCO;
        }

        public Boolean CROHCOCCRRCCHOHIOHRCCIIHCORIRH() {
            return this.IRIIRIHOOOCRICIOCCOORIOCORORRO;
        }

        public boolean hasId() {
            return this.RRHOIOIHHIRCOCORRRRRROIRHIIHCO != null;
        }

        public boolean COOIRRORHICRCRORHIIOORCRRCHRHC(boolean bl) {
            return this.IRIIRIHOOOCRICIOCCOORIOCORORRO == null ? bl : this.IRIIRIHOOOCRICIOCCOORIOCORORRO;
        }

        public String toString() {
            return String.format("JacksonInject.Value(id=%s,useInput=%s)", this.RRHOIOIHHIRCOCORRRRRROIRHIIHCO, this.IRIIRIHOOOCRICIOCCOORIOCORORRO);
        }

        public int hashCode() {
            int n = 1;
            if (this.RRHOIOIHHIRCOCORRRRRROIRHIIHCO != null) {
                n += this.RRHOIOIHHIRCOCORRRRRROIRHIIHCO.hashCode();
            }
            if (this.IRIIRIHOOOCRICIOCCOORIOCORORRO != null) {
                n += this.IRIIRIHOOOCRICIOCCOORIOCORORRO.hashCode();
            }
            return n;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (object == null) {
                return false;
            }
            if (object.getClass() == this.getClass()) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
                if (HHOROIOROHOCRHCRCCCHORRCIORIRI.equals(this.IRIIRIHOOOCRICIOCCOORIOCORORRO, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRIIRIHOOOCRICIOCCOORIOCORORRO)) {
                    if (this.RRHOIOIHHIRCOCORRRRRROIRHIIHCO == null) {
                        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHOIOIHHIRCOCORRRRRROIRHIIHCO == null;
                    }
                    return this.RRHOIOIHHIRCOCORRRRRROIRHIIHCO.equals(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHOIOIHHIRCOCORRRRRROIRHIIHCO);
                }
            }
            return false;
        }

        private static boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Object object, Boolean bl) {
            return object == null && bl == null;
        }

        static {
        }
    }
}

