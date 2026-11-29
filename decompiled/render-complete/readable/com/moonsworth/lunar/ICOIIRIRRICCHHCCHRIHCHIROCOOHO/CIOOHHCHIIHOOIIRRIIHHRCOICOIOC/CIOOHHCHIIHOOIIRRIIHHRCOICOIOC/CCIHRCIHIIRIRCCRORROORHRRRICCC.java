/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Target(value={ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(value=RetentionPolicy.RUNTIME)
@com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
public @interface CCIHRCIHIIRIRCCRORROORHRRRICCC {
    public String[] value() default {};

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<CCIHRCIHIIRIRCCRORROORHRRRICCC>,
    Serializable {
        private final static long OOHOOIORHHROCRHCROCOCHRCCHICIC = 1L;
        protected final static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICIIOROHOIRHIOIICOCHCRCRCIHHCC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null);
        protected final Set<String> ORCIHCROORRCIRICOOCIROCORRRIIC;

        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Set<String> set) {
            super();
            this.ORCIHCROORRCIRICOOCIROCORRRIIC = set;
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC) {
            if (cCIHRCIHIIRIRCCRORROORHRRRICCC == null) {
                return ICIIOROHOIRHIOIICOCHCRCRCIHHCC;
            }
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IRIRRICCOHORHCCCIIOHOOCOIIROHI(cCIHRCIHIIRIRCCRORROORHRRRICCC.value()));
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIOHOCOHCHHCRORIOORICOCHHRHOII() {
            return ICIIOROHOIRHIOIICOCHCRCRCIHHCC;
        }

        @Override
        public Class<CCIHRCIHIIRIRCCRORROORHRRRICCC> OIRROOCCIOROCHRORCICRICRCHHIHI() {
            return CCIHRCIHIIRIRCCRORROORHRRRICCC.class;
        }

        public Set<String> HOCIHCOCIHIOIRIRHCIOIHOHHHCORH() {
            return this.ORCIHCROORRCIRICOOCIROCORRRIIC;
        }

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            Set<String> set;
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null || (set = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOCIHCOCIHIOIRIRHCIOIHOHHHCORH()) == null) {
                return this;
            }
            if (this.ORCIHCROORRCIRICOOCIROCORRRIIC == null) {
                return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            }
            HashSet<String> hashSet = new HashSet<String>();
            for (String string : set) {
                if (!this.ORCIHCROORRCIRICOOCIROCORRRIIC.contains(string)) continue;
                hashSet.add(string);
            }
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hashSet);
        }

        public String toString() {
            return String.format("JsonIncludeProperties.Value(included=%s)", this.ORCIHCROORRCIRICOOCIROCORRRIIC);
        }

        public int hashCode() {
            return this.ORCIHCROORRCIRICOOCIROCORRRIIC == null ? 0 : this.ORCIHCROORRCIRICOOCIROCORRRIIC.size();
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (object == null) {
                return false;
            }
            return object.getClass() == this.getClass() && CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(this.ORCIHCROORRCIRICOOCIROCORRRIIC, ((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object).ORCIHCROORRCIRICOOCIROCORRRIIC);
        }

        private static boolean OOOIOHCCCRHHIIRHHIORRIOIRORICO(Set<String> set, Set<String> set2) {
            return set == null ? set2 == null : set.equals(set2);
        }

        private static Set<String> IRIRRICCOHORHCCCIIOHOOCOIIROHI(String[] stringArray) {
            if (stringArray == null || stringArray.length == 0) {
                return Collections.emptySet();
            }
            HashSet<String> hashSet = new HashSet<String>(stringArray.length);
            for (String string : stringArray) {
                hashSet.add(string);
            }
            return hashSet;
        }

        static {
        }
    }
}

