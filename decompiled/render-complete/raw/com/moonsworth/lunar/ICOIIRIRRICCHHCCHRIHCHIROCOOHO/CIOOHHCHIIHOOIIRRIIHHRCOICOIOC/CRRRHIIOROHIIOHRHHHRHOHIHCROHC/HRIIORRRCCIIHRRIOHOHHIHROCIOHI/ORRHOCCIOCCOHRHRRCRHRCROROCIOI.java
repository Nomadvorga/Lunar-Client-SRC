/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Objects;

final class ORRHOCCIOCCOHRHRRCRHRCROROCIOI {
    ORRHOCCIOCCOHRHRRCRHRCROROCIOI() {
        super();
    }

    public static HHHIHHHCCHIORIOORIHOICHOORCOOR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Method method, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR = ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(method, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, hHHIHHHCCHIORIOORIHOICHOORCOOR);
        return cOOCOOOHIOOOOCHRIRIRORHOHIOCHR == null ? hHHIHHHCCHIORIOORIHOICHOORCOOR : new HHHIHHHCCHIORIOORIHOICHOORCOOR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(rHRIIIOICIOOICOHOIHHIIRORHORIR, cOOCOOOHIOOOOCHRIRIRORHOHIOCHR);
    }

    static COOCOOOHIOOOOCHRIRIRORHOHIOCHR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Method method, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        TypeVariable<Method>[] typeVariableArray = method.getTypeParameters();
        if (typeVariableArray.length == 0 || hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORHIRHOROIRIHHOOOHOCCCROHHCHR().isEmpty()) {
            return null;
        }
        Type type = method.getGenericReturnType();
        if (!(type instanceof ParameterizedType)) {
            return null;
        }
        ParameterizedType parameterizedType = (ParameterizedType)type;
        if (!Objects.equals(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICROHCCRRIOROOIIRIICRRIOOHOHOR(), parameterizedType.getRawType())) {
            return null;
        }
        Type[] typeArray = parameterizedType.getActualTypeArguments();
        ArrayList<String> arrayList = new ArrayList<String>(typeVariableArray.length);
        ArrayList<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> arrayList2 = new ArrayList<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH>(typeVariableArray.length);
        for (int i = 0; i < typeArray.length; ++i) {
            Type type2 = typeArray[i];
            TypeVariable<?> typeVariable = ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(type2);
            if (typeVariable == null) continue;
            String string = typeVariable.getName();
            if (string == null) {
                return null;
            }
            HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2 = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORHIRHOROIRIHHOOOHOCCCROHHCHR().IRICRRHHHROOHICHROHORRCOHCIRCI(i);
            if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2 == null) {
                return null;
            }
            TypeVariable<?> typeVariable2 = ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(typeVariableArray, string);
            if (typeVariable2 == null) {
                return null;
            }
            if (!ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHHIHHHCCHIORIOORIHOICHOORCOOR, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2, typeVariable2.getBounds())) continue;
            int n = arrayList.indexOf(string);
            if (n != -1) {
                HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH3 = arrayList2.get(n);
                if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2.equals(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH3)) continue;
                boolean bl = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH3.HHICRHICCCHHHHCHIRORCOHIOIOOOH(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2.ICROHCCRRIOROOIIRIICRRIOOHOHOR());
                boolean bl2 = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2.HHICRHICCCHHHHCHIRORCOHIOIOOOH(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH3.ICROHCCRRIOROOIIRIICRRIOOHOHOR());
                if (!bl && !bl2) {
                    return null;
                }
                if (!(bl ^ bl2) || !bl2) continue;
                arrayList2.set(n, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2);
                continue;
            }
            arrayList.add(string);
            arrayList2.add(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(arrayList, arrayList2);
    }

    private static TypeVariable<?> COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Type type) {
        if (type instanceof TypeVariable) {
            return (TypeVariable)type;
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType)type;
            if (wildcardType.getLowerBounds().length != 0) {
                return null;
            }
            Type[] typeArray = wildcardType.getUpperBounds();
            if (typeArray.length == 1) {
                return ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(typeArray[0]);
            }
        }
        return null;
    }

    private static ParameterizedType RHRIIIOICIOOICOHOIHHIIRORHORIR(Type type) {
        if (type instanceof ParameterizedType) {
            return (ParameterizedType)type;
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType)type;
            if (wildcardType.getLowerBounds().length != 0) {
                return null;
            }
            Type[] typeArray = wildcardType.getUpperBounds();
            if (typeArray.length == 1) {
                return ORRHOCCIOCCOHRHRRCRHRCROROCIOI.RHRIIIOICIOOICOHOIHHIIRORHORIR(typeArray[0]);
            }
        }
        return null;
    }

    private static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Type[] typeArray) {
        for (Type type : typeArray) {
            if (ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHHIHHHCCHIORIOORIHOICHOORCOOR, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, type)) continue;
            return false;
        }
        return true;
    }

    private static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Type type) {
        if (!hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HHICRHICCCHHHHCHIRORCOHIOIOOOH(hHHIHHHCCHIORIOORIHOICHOORCOOR.COCIOCRRHIIRIROIHICIROOIIHCHIR(type).ICROHCCRRIOROOIIRIICRRIOOHOHOR())) {
            return false;
        }
        ParameterizedType parameterizedType = ORRHOCCIOCCOHRHRRCRHRCROROCIOI.RHRIIIOICIOOICOHOIHHIIRORHORIR(type);
        if (parameterizedType != null && Objects.equals(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICROHCCRRIOROOIIRIICRRIOOHOHOR(), parameterizedType.getRawType())) {
            Type[] typeArray = parameterizedType.getActualTypeArguments();
            COOCOOOHIOOOOCHRIRIRORHOHIOCHR cOOCOOOHIOOOOCHRIRIRORHOHIOCHR = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORHIRHOROIRIHHOOOHOCCCROHHCHR();
            if (cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.size() != typeArray.length) {
                return false;
            }
            for (int i = 0; i < cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.size(); ++i) {
                Type type2;
                HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2 = cOOCOOOHIOOOOCHRIRIRORHOHIOCHR.IRICRRHHHROOHICHROHORRCOHCIRCI(i);
                if (ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHHIHHHCCHIORIOORIHOICHOORCOOR, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH2, type2 = typeArray[i])) continue;
                return false;
            }
        }
        return true;
    }

    private static TypeVariable<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(TypeVariable<?>[] typeVariableArray, String string) {
        if (typeVariableArray == null || string == null) {
            return null;
        }
        for (TypeVariable<?> typeVariable : typeVariableArray) {
            if (!string.equals(typeVariable.getName())) continue;
            return typeVariable;
        }
        return null;
    }
}

