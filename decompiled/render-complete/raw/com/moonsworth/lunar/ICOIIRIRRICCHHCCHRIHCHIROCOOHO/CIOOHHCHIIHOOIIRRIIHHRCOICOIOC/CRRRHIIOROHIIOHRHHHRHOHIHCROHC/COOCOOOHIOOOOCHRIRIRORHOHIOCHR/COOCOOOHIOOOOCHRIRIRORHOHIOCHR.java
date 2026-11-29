/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import java.io.Serializable;
import java.lang.reflect.TypeVariable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class COOCOOOHIOOOOCHRIRIRORHOHIOCHR
implements Serializable {
    private static final long IHOOIHCOIHIHCROOHCCOHOIICRHRHC = 1L;
    private static final String[] COIHIIOHOOCCRICCCHCCCOICHOIOIR = new String[0];
    private static final HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[] RIRCORROIHOCICOIHHHCRCOHHOHCIH = new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[0];
    private static final COOCOOOHIOOOOCHRIRIRORHOHIOCHR HRICCORCRHHHRHOOOORIOOCCRICIIC = new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(COIHIIOHOOCCRICCCHCCCOICHOIOIR, RIRCORROIHOCICOIHHHCRCOHHOHCIH, null);
    private final String[] CHHIHIRCHOICIOOOIRHCRIOCCOICRC;
    private final HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[] RIRCROOORCCIRROIORRIHHHOOOOOII;
    private final String[] OCICHOOICOIOIHROROORIORCOIROOC;
    private final int CIIOCIIOHRICIRCIRCCRIICHIRHROI;

    private COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String[] stringArray, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[] hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray, String[] stringArray2) {
        super();
        this.CHHIHIRCHOICIOOOIRHCRIOCCOICRC = stringArray == null ? COIHIIOHOOCCRICCCHCCCOICHOIOIR : stringArray;
        HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[] hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray2 = this.RIRCROOORCCIRROIORRIHHHOOOOOII = hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray == null ? RIRCORROIHOCICOIHHHCRCOHHOHCIH : hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray;
        if (this.CHHIHIRCHOICIOOOIRHCRIOCCOICRC.length != this.RIRCROOORCCIRROIORRIHHHOOOOOII.length) {
            throw new IllegalArgumentException("Mismatching names (" + this.CHHIHIRCHOICIOOOIRHCRIOCCOICRC.length + "), types (" + this.RIRCROOORCCIRROIORRIHHHOOOOOII.length + ")");
        }
        this.OCICHOOICOIOIHROROORIORCOIROOC = stringArray2;
        this.CIIOCIIOHRICIRCIRCCRIICHIRHROI = Arrays.hashCode(this.RIRCROOORCCIRROIORRIHHHOOOOOII);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIRIRHIHIIIHIRROHCICCICHRCOICR() {
        return HRICCORCRHHHRHOOOORIOOCCRICIIC;
    }

    protected Object readResolve() {
        if (this.CHHIHIRCHOICIOOOIRHCRIOCCOICRC == null || this.CHHIHIRCHOICIOOOIRHCRIOCCOICRC.length == 0) {
            return HRICCORCRHHHRHOOOORIOOCCRICIIC;
        }
        return this;
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz, List<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> list) {
        HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[] hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray = list == null || list.isEmpty() ? RIRCORROIHOCICOIHHHCRCOHHOHCIH : list.toArray(RIRCORROIHOCICOIHHHCRCOHHOHCIH);
        return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[] hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray) {
        String[] stringArray;
        if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray == null) {
            hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray = RIRCORROIHOCICOIHHHCRCOHHOHCIH;
        } else {
            switch (hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray.length) {
                case 1: {
                    return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(clazz, hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray[0]);
                }
                case 2: {
                    return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(clazz, hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray[0], hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray[1]);
                }
            }
        }
        TypeVariable<Class<?>>[] typeVariableArray = clazz.getTypeParameters();
        if (typeVariableArray == null || typeVariableArray.length == 0) {
            stringArray = COIHIIOHOOCCRICCCHCCCOICHOIOIR;
        } else {
            int n = typeVariableArray.length;
            stringArray = new String[n];
            for (int i = 0; i < n; ++i) {
                stringArray[i] = typeVariableArray[i].getName();
            }
        }
        if (stringArray.length != hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray.length) {
            throw new IllegalArgumentException("Cannot create TypeBindings for class " + clazz.getName() + " with " + hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray.length + " type parameter" + (hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray.length == 1 ? "" : "s") + ": class expects " + stringArray.length);
        }
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(stringArray, hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray, null);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Class<?> clazz, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        int n;
        TypeVariable<?>[] typeVariableArray = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCCCHRCICRIRCCOCCRHHIHHCRICHRI(clazz);
        int n2 = n = typeVariableArray == null ? 0 : typeVariableArray.length;
        if (n != 1) {
            throw new IllegalArgumentException("Cannot create TypeBindings for class " + clazz.getName() + " with 1 type parameter: class expects " + n);
        }
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(new String[]{typeVariableArray[0].getName()}, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[]{hCOOHOOCIIIHOICIOCHCOCCOIIIIIH}, null);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Class<?> clazz, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2) {
        int n;
        TypeVariable<?>[] typeVariableArray = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICROHIICHRROOHCOIHROHOROIHCHH(clazz);
        int n2 = n = typeVariableArray == null ? 0 : typeVariableArray.length;
        if (n != 2) {
            throw new IllegalArgumentException("Cannot create TypeBindings for class " + clazz.getName() + " with 2 type parameters: class expects " + n);
        }
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(new String[]{typeVariableArray[0].getName(), typeVariableArray[1].getName()}, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[]{hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2}, null);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR HRIIORRRCCIIHRRIOHOHHIHROCIOHI(List<String> list, List<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> list2) {
        if (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) {
            return HRICCORCRHHHRHOOOORIOOCCRICIIC;
        }
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(list.toArray(COIHIIOHOOCCRICCCHCCCOICHOIOIR), list2.toArray(RIRCORROIHOCICOIHHHCRCOHHOHCIH), null);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Class<?> clazz, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        int n;
        TypeVariable<Class<?>>[] typeVariableArray = clazz.getTypeParameters();
        int n2 = n = typeVariableArray == null ? 0 : typeVariableArray.length;
        if (n == 0) {
            return HRICCORCRHHHRHOOOORIOOCCRICIIC;
        }
        if (n != 1) {
            throw new IllegalArgumentException("Cannot create TypeBindings for class " + clazz.getName() + " with 1 type parameter: class expects " + n);
        }
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(new String[]{typeVariableArray[0].getName()}, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[]{hCOOHOOCIIIHOICIOCHCOCCOIIIIIH}, null);
    }

    public static COOCOOOHIOOOOCHRIRIRORHOHIOCHR OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Class<?> clazz, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[] hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray) {
        TypeVariable<Class<?>>[] typeVariableArray = clazz.getTypeParameters();
        if (typeVariableArray == null || typeVariableArray.length == 0) {
            return HRICCORCRHHHRHOOOORIOOCCRICIIC;
        }
        if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray == null) {
            hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray = RIRCORROIHOCICOIHHHCRCOHHOHCIH;
        }
        int n = typeVariableArray.length;
        String[] stringArray = new String[n];
        for (int i = 0; i < n; ++i) {
            stringArray[i] = typeVariableArray[i].getName();
        }
        if (stringArray.length != hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray.length) {
            throw new IllegalArgumentException("Cannot create TypeBindings for class " + clazz.getName() + " with " + hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray.length + " type parameter" + (hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray.length == 1 ? "" : "s") + ": class expects " + stringArray.length);
        }
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(stringArray, hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray, null);
    }

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR HIIOOOHRHIORIOHCIROICORICICCIH(String string) {
        int n = this.OCICHOOICOIOIHROROORIORCOIROOC == null ? 0 : this.OCICHOOICOIOIHROROORIORCOIROOC.length;
        String[] stringArray = n == 0 ? new String[1] : Arrays.copyOf(this.OCICHOOICOIOIHROROORIORCOIROOC, n + 1);
        stringArray[n] = string;
        return new COOCOOOHIOOOOCHRIRIRORHOHIOCHR(this.CHHIHIRCHOICIOOOIRHCRIOCCOICRC, this.RIRCROOORCCIRROIORRIHHHOOOOOII, stringArray);
    }

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH OOIICRHORHRRHHCIRHRHIHIHICCICI(String string) {
        int n = this.CHHIHIRCHOICIOOOIRHCRIOCCOICRC.length;
        for (int i = 0; i < n; ++i) {
            COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR;
            HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
            if (!string.equals(this.CHHIHIRCHOICIOOOIRHCRIOCCOICRC[i])) continue;
            HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2 = this.RIRCROOORCCIRROIORRIHHHOOOOOII[i];
            if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2 instanceof COCIOCRRHIIRIROIHICIROOIIHCHIR && (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH = (cOCIOCRRHIIRIROIHICIROOIIHCHIR = (COCIOCRRHIIRIROIHICIROOIIHCHIR)hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2).CIRRICCRRCIRCIICIHCIOHOHHRIHCH()) != null) {
                hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2 = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
            }
            return hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2;
        }
        return null;
    }

    private boolean RCHRHHCHOIOCORCOHCHHICOIHROOHO() {
        for (HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH : this.RIRCROOORCCIRROIORRIHHHOOOOOII) {
            if (!(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI)) continue;
            return true;
        }
        return false;
    }

    public boolean isEmpty() {
        return this.RIRCROOORCCIRROIORRIHHHOOOOOII.length == 0;
    }

    public int size() {
        return this.RIRCROOORCCIRROIORRIHHHOOOOOII.length;
    }

    public String RHIIOCICCIIRHCRRHOCRIIOROHIRHI(int n) {
        if (n < 0 || n >= this.CHHIHIRCHOICIOOOIRHCRIOCCOICRC.length) {
            return null;
        }
        return this.CHHIHIRCHOICIOOOIRHCRIOCCOICRC[n];
    }

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH IRICRRHHHROOHICHROHORRCOHCIRCI(int n) {
        if (n < 0 || n >= this.RIRCROOORCCIRROIORRIHHHOOOOOII.length) {
            return null;
        }
        return this.RIRCROOORCCIRROIORRIHHHOOOOOII[n];
    }

    public List<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> getTypeParameters() {
        if (this.RIRCROOORCCIRROIORRIHHHOOOOOII.length == 0) {
            return Collections.emptyList();
        }
        return Arrays.asList(this.RIRCROOORCCIRROIORRIHHHOOOOOII);
    }

    public boolean RIHRCICIOIRHICHHROIIOOOCCCIHOI(String string) {
        if (this.OCICHOOICOIOIHROROORIORCOIROOC != null) {
            int n = this.OCICHOOICOIOIHROROORIORCOIROOC.length;
            while (--n >= 0) {
                if (!string.equals(this.OCICHOOICOIOIHROROORIORCOIROOC[n])) continue;
                return true;
            }
        }
        return false;
    }

    public Object IOCRHOICCHCCOOHOIIOCOIHHRRCHHI(Class<?> clazz) {
        if (this.RCHRHHCHOIOCORCOHCHHICOIHROOHO()) {
            return null;
        }
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(clazz, this.RIRCROOORCCIRROIORRIHHHOOOOOII, this.CIIOCIIOHRICIRCIRCCRIICHIRHROI);
    }

    public String toString() {
        if (this.RIRCROOORCCIRROIORRIHHHOOOOOII.length == 0) {
            return "<>";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('<');
        int n = this.RIRCROOORCCIRROIORRIHHHOOOOOII.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(',');
            }
            String string = this.RIRCROOORCCIRROIORRIHHHOOOOOII[i].getGenericSignature();
            stringBuilder.append(string);
        }
        stringBuilder.append('>');
        return stringBuilder.toString();
    }

    public int hashCode() {
        return this.CIIOCIIOHRICIRCIRCCRIICHIRHROI;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC(object, this.getClass())) {
            return false;
        }
        COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR = (COOCOOOHIOOOOCHRIRIRORHOHIOCHR)object;
        return this.CIIOCIIOHRICIRCIRCCRIICHIRHROI == cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIIOCIIOHRICIRCIRCCRIICHIRHROI && Arrays.equals(this.RIRCROOORCCIRROIORRIHHHOOOOOII, cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.RIRCROOORCCIRROIORRIHHHOOOOOII);
    }

    protected HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[] RRIHOOHRIHIHRHOOROCRRHHCCROCHH() {
        return this.RIRCROOORCCIRROIORRIHHHOOOOOII;
    }

    static {
    }

    static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private final Class<?> ROCCHCCOROCOICCHHHOIIOOIRHRRIO;
        private final HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[] IROOCRHIRHCOHOOCHICHOCRICCCOCH;
        private final int HIIOIIHIHICRCIOOCOCIIRHRRRRRRH;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Class<?> clazz, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[] hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray, int n) {
            super();
            this.ROCCHCCOROCOICCHHHOIIOOIRHRRIO = clazz;
            this.IROOCRHIRHCOHOOCHICHOCRICCCOCH = hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray;
            this.HIIOIIHIHICRCIOOCOCIIRHRRRRRRH = 31 * clazz.hashCode() + n;
        }

        public int hashCode() {
            return this.HIIOIIHIHICRCIOOCOCIIRHRRRRRRH;
        }

        public boolean equals(Object object) {
            HCOOHOOCIIIHOICIOCHCOCCOIIIIIH[] hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray;
            int n;
            if (object == this) {
                return true;
            }
            if (object == null) {
                return false;
            }
            if (object.getClass() != this.getClass()) {
                return false;
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
            if (this.HIIOIIHIHICRCIOOCOCIIRHRRRRRRH == cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIIOIIHIHICRCIOOCOCIIRHRRRRRRH && this.ROCCHCCOROCOICCHHHOIIOOIRHRRIO == cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROCCHCCOROCOICCHHHOIIOOIRHRRIO && (n = this.IROOCRHIRHCOHOOCHICHOCRICCCOCH.length) == (hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IROOCRHIRHCOHOOCHICHOCRICCCOCH).length) {
                for (int i = 0; i < n; ++i) {
                    if (this.IROOCRHIRHCOHOOCHICHOCRICCCOCH[i].equals(hCOOHOOCIIIHOICIOCHCOCCOIIIIIHArray[i])) continue;
                    return false;
                }
                return true;
            }
            return false;
        }

        public String toString() {
            return this.ROCCHCCOROCOICCHHHOIIOOIRHRRIO.getName() + "<>";
        }
    }

    static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        private static final TypeVariable<?>[] CICRCRHROIROOCCOCHOOIHCCOOCRCI = AbstractList.class.getTypeParameters();
        private static final TypeVariable<?>[] HORRIOCHRRIIOIOHOICICOCRIICRRH = Collection.class.getTypeParameters();
        private static final TypeVariable<?>[] HORCHRCRHCOIHCCIOHIICROIOHRIOH = Iterable.class.getTypeParameters();
        private static final TypeVariable<?>[] CCROCCCOOORHHHOHOOCRCICOOROIRO = List.class.getTypeParameters();
        private static final TypeVariable<?>[] HHCIIIOOIOIORCIROHOHRCHHHHORCO = ArrayList.class.getTypeParameters();
        private static final TypeVariable<?>[] CHCORHIOHCOHCCROCHCHORRIOCRCHH = Map.class.getTypeParameters();
        private static final TypeVariable<?>[] OHHOIOIORRRROROHIHCCORRCRCOCRC = HashMap.class.getTypeParameters();
        private static final TypeVariable<?>[] HRRRROCRRIOCOCIRCORHRCROIHCHCI = LinkedHashMap.class.getTypeParameters();

        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        public static TypeVariable<?>[] OCCCHRCICRIRCCOCCRHHIHHCRICHRI(Class<?> clazz) {
            if (clazz == Collection.class) {
                return HORRIOCHRRIIOIOHOICICOCRIICRRH;
            }
            if (clazz == List.class) {
                return CCROCCCOOORHHHOHOOCRCICOOROIRO;
            }
            if (clazz == ArrayList.class) {
                return HHCIIIOOIOIORCIROHOHRCHHHHORCO;
            }
            if (clazz == AbstractList.class) {
                return CICRCRHROIROOCCOCHOOIHCCOOCRCI;
            }
            if (clazz == Iterable.class) {
                return HORCHRCRHCOIHCCIOHIICROIOHRIOH;
            }
            return clazz.getTypeParameters();
        }

        public static TypeVariable<?>[] OICROHIICHRROOHCOIHROHOROIHCHH(Class<?> clazz) {
            if (clazz == Map.class) {
                return CHCORHIOHCOHCCROCHCHORRIOCRCHH;
            }
            if (clazz == HashMap.class) {
                return OHHOIOIORRRROROHIHCCORRCRCOCRC;
            }
            if (clazz == LinkedHashMap.class) {
                return HRRRROCRRIOCOCIRCORHRCROIHCHCI;
            }
            return clazz.getTypeParameters();
        }

        static {
        }
    }
}

