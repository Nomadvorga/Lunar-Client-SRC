/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public abstract class OHICCRROROHOORIOHHOIHIHHIRCOHC {
    public OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    public static OHICCRROROHOORIOHHOIHIHHIRCOHC RHROCIOHOHOORCCIOOHHIHIHOIHIRO() {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHROCIOHOHOORCCIOOHHIHIHOIHIRO();
    }

    public abstract OHICCRROROHOORIOHHOIHIHHIRCOHC RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(Object var1, Object var2);

    public abstract OHICCRROROHOORIOHHOIHIHHIRCOHC COCOIIIHIRCIHIRRROHHRIRIHHOOCR(Map<?, ?> var1);

    public abstract OHICCRROROHOORIOHHOIHIHHIRCOHC ROHRCOCIOHCROOHCICRRCRHIHHOIOI(Object var1);

    public abstract Object HIROCRRRRIOROOOCOHRIHICHCIRRIC(Object var1);

    public abstract OHICCRROROHOORIOHHOIHIHHIRCOHC CROHIIIHCIROOIIIRHORHOIIHOICHO(Object var1, Object var2);

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends OHICCRROROHOORIOHHOIHIHHIRCOHC
    implements Serializable {
        private static final long RHOROHOHRCRRCIRRCOHIIIOOHCIHCR = 1L;
        protected static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICHCHHOCOCCRCOICICCCRHHOCCCHII = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Collections.emptyMap());
        protected static final Object CRCCORCOIHROCCIOCHIIIOROHRORCI = new Object();
        protected final Map<?, ?> COOCHOICICHICCORRHHCIHCRRCOICC;
        protected transient Map<Object, Object> HRCHCHOICIICRRICROIHCRHOOHORIC;

        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Map<?, ?> map) {
            super();
            this.COOCHOICICHICCORRHHCIHCRRCOICC = map;
            this.HRCHCHOICIICRRICROIHCRHOOHORIC = null;
        }

        protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Map<?, ?> map, Map<Object, Object> map2) {
            super();
            this.COOCHOICICHICCORRHHCIHCRRCOICC = map;
            this.HRCHCHOICIICRRICROIHCRHOOHORIC = map2;
        }

        public static OHICCRROROHOORIOHHOIHIHHIRCOHC RHROCIOHOHOORCCIOOHHIHIHOIHIRO() {
            return ICHCHHOCOCCRCOICICCCRHHOCCCHII;
        }

        @Override
        public OHICCRROROHOORIOHHOIHIHHIRCOHC RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(Object object, Object object2) {
            Map<Object, Object> map = this == ICHCHHOCOCCRCOICICCCRHHOCCCHII ? new HashMap(8) : this.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(this.COOCHOICICHICCORRHHCIHCRRCOICC);
            map.put(object, object2);
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(map);
        }

        @Override
        public OHICCRROROHOORIOHHOIHIHHIRCOHC COCOIIIHIRCIHIRRROHHRIRIHHOOCR(Map<?, ?> map) {
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(map);
        }

        @Override
        public OHICCRROROHOORIOHHOIHIHHIRCOHC ROHRCOCIOHCROOHCICRRCRHIHHOIOI(Object object) {
            if (this.COOCHOICICHICCORRHHCIHCRRCOICC.isEmpty()) {
                return this;
            }
            if (this.COOCHOICICHICCORRHHCIHCRRCOICC.containsKey(object)) {
                if (this.COOCHOICICHICCORRHHCIHCRRCOICC.size() == 1) {
                    return ICHCHHOCOCCRCOICICCCRHHOCCCHII;
                }
            } else {
                return this;
            }
            Map<Object, Object> map = this.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(this.COOCHOICICHICCORRHHCIHCRRCOICC);
            map.remove(object);
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(map);
        }

        @Override
        public Object HIROCRRRRIOROOOCOHRIHICHCIRRIC(Object object) {
            Object object2;
            if (this.HRCHCHOICIICRRICROIHCRHOOHORIC != null && (object2 = this.HRCHCHOICIICRRICROIHCRHOOHORIC.get(object)) != null) {
                if (object2 == CRCCORCOIHROCCIOCHIIIOROHRORCI) {
                    return null;
                }
                return object2;
            }
            return this.COOCHOICICHICCORRHHCIHCRRCOICC.get(object);
        }

        @Override
        public OHICCRROROHOORIOHHOIHIHHIRCOHC CROHIIIHCIROOIIIRHORHOIIHOICHO(Object object, Object object2) {
            if (object2 == null) {
                if (this.COOCHOICICHICCORRHHCIHCRRCOICC.containsKey(object)) {
                    object2 = CRCCORCOIHROCCIOCHIIIOROHRORCI;
                } else {
                    if (this.HRCHCHOICIICRRICROIHCRHOOHORIC == null || !this.HRCHCHOICIICRRICROIHCRHOOHORIC.containsKey(object)) {
                        return this;
                    }
                    this.HRCHCHOICIICRRICROIHCRHOOHORIC.remove(object);
                    return this;
                }
            }
            if (this.HRCHCHOICIICRRICROIHCRHOOHORIC == null) {
                return this.RRIIHIRHRCOROIRHHIRRIROHCOCRRH(object, object2);
            }
            this.HRCHCHOICIICRRICROIHCRHOOHORIC.put(object, object2);
            return this;
        }

        protected OHICCRROROHOORIOHHOIHIHHIRCOHC RRIIHIRHRCOROIRHHIRRIROHCOCRRH(Object object, Object object2) {
            HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
            if (object2 == null) {
                object2 = CRCCORCOIHROCCIOCHIIIOROHRORCI;
            }
            hashMap.put(object, object2);
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.COOCHOICICHICCORRHHCIHCRRCOICC, hashMap);
        }

        private Map<Object, Object> RCOROIRCCIOOIOHIOICHOHIHCRIRRO(Map<?, ?> map) {
            return new HashMap<Object, Object>(map);
        }

        static {
        }
    }
}

