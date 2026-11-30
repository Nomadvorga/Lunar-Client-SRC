/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC;

import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
    }

    public static String CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
        if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI == null) {
            return "Container is null";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TraitContainer [size=").append(hRIIORRRCCIIHRRIOHOHHIHROCIOHI.size()).append("]\n");
        hRIIORRRCCIIHRRIOHOHHIHROCIOHI.stream().sorted((iCOIIRIRRICCHHCCHRIHCHIROCOOHO, iCOIIRIRRICCHHCCHRIHCHIROCOOHO2) -> Integer.compare(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.type(), iCOIIRIRRICCHHCCHRIHCHIROCOOHO2.type())).forEach(iCOIIRIRRICCHHCCHRIHCHIROCOOHO -> {
            String string = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.IHOOCOICRCHRHHIIRHHHOOOIROOOIR().OICOHIHIOROHRIRIIHCHOCOHHCCHOH(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.type());
            stringBuilder.append("  - ").append(string).append(" (").append(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.type()).append("): ");
            stringBuilder.append(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.value() != null ? iCOIIRIRRICCHHCCHRIHCHIROCOOHO.value().toString() : "null").append("\n");
        });
        return stringBuilder.toString();
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR, RHRIIIOICIOOICOHOIHHIIRORHORIR<?> rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (cOCIOCRRHIIRIROIHICIROOIIHCHIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR == null) {
            return "Registry or TraitType is null";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TraitType: ").append(rHRIIIOICIOOICOHOIHHIIRORHORIR).append("\n");
        stringBuilder.append("  - ID: ").append(rHRIIIOICIOOICOHOIHHIIRORHORIR.getId()).append("\n");
        stringBuilder.append("  - Name: ").append(cOCIOCRRHIIRIROIHICIROOIIHCHIR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH(rHRIIIOICIOOICOHOIHHIIRORHORIR.getId())).append("\n");
        Map<CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int[]> map = cOCIOCRRHIIRIROIHICIROOIIHCHIR.CRCORIHCIRCIIOOOHHCCOOCRRCOIOO(rHRIIIOICIOOICOHOIHHIIRORHORIR.getId());
        if (map != null && !map.isEmpty()) {
            stringBuilder.append("  - Conditions:\n");
            for (Map.Entry<CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int[]> entry : map.entrySet()) {
                stringBuilder.append("    - ").append((Object)entry.getKey()).append(": ");
                List list = Arrays.stream(entry.getValue()).mapToObj(cOCIOCRRHIIRIROIHICIROOIIHCHIR::OICOHIHIOROHRIRIIHCHOCOHHCCHOH).collect(Collectors.toList());
                stringBuilder.append(String.join((CharSequence)", ", list)).append("\n");
            }
        } else {
            stringBuilder.append("  - No conditions\n");
        }
        return stringBuilder.toString();
    }

    public static List<String> ICOIIRIRRICCHHCCHRIHCHIROCOOHO(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
        ArrayList<String> arrayList = new ArrayList<String>();
        COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.IHOOCOICRCHRHHIIRHHHOOOIROOOIR();
        for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO<?> iCOIIRIRRICCHHCCHRIHCHIROCOOHO : hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            RHRIIIOICIOOICOHOIHHIIRORHORIR<?> rHRIIIOICIOOICOHOIHHIIRORHORIR;
            int n;
            int n2;
            int[] nArray;
            int n3 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.type();
            String string = cOCIOCRRHIIRIROIHICIROOIIHCHIR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH(n3);
            Map<CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int[]> map = cOCIOCRRHIIRIROIHICIROOIIHCHIR.CRCORIHCIRCIIOOOHHCCOOCRRCOIOO(n3);
            if (map == null) continue;
            int[] nArray2 = nArray = map.getOrDefault((Object)CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.REQUIRES, new int[0]);
            int n4 = nArray2.length;
            for (n2 = 0; n2 < n4; ++n2) {
                n = nArray2[n2];
                RHRIIIOICIOOICOHOIHHIIRORHORIR<?> rHRIIIOICIOOICOHOIHHIIRORHORIR2 = cOCIOCRRHIIRIROIHICIROOIIHCHIR.OIHOHIIHIRICCOIIHICHCHRRHRCIRR(n);
                if (rHRIIIOICIOOICOHOIHHIIRORHORIR2 == null || hRIIORRRCCIIHRRIOHOHHIHROCIOHI.RCORHCHCCORHIOICHIHCOOHHHOOHHH(rHRIIIOICIOOICOHOIHHIIRORHORIR2)) continue;
                rHRIIIOICIOOICOHOIHHIIRORHORIR = cOCIOCRRHIIRIROIHICIROOIIHCHIR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH(n);
                arrayList.add(string + " requires " + (String)((Object)rHRIIIOICIOOICOHOIHHIIRORHORIR) + " but it is not present");
            }
            int[] nArray3 = nArray2 = map.getOrDefault((Object)CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CONFLICTS, new int[0]);
            n2 = nArray3.length;
            for (n = 0; n < n2; ++n) {
                int n5 = nArray3[n];
                rHRIIIOICIOOICOHOIHHIIRORHORIR = cOCIOCRRHIIRIROIHICIROOIIHCHIR.OIHOHIIHIRICCOIIHICHCHRRHRCIRR(n5);
                if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || !hRIIORRRCCIIHRRIOHOHHIHROCIOHI.RCORHCHCCORHIOICHIHCOOHHHOOHHH(rHRIIIOICIOOICOHOIHHIIRORHORIR)) continue;
                String string2 = cOCIOCRRHIIRIROIHICIROOIIHCHIR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH(n5);
                arrayList.add(string + " conflicts with " + string2 + " but both are present");
            }
        }
        return arrayList;
    }

    public static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR, RHRIIIOICIOOICOHOIHHIIRORHORIR<?> rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (cOCIOCRRHIIRIROIHICIROOIIHCHIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR == null) {
            return "Registry or TraitType is null";
        }
        int n = rHRIIIOICIOOICOHOIHHIIRORHORIR.getId();
        String string = cOCIOCRRHIIRIROIHICIROOIIHCHIR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH(n);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Related conditions for ").append(string).append(":\n");
        boolean bl = false;
        for (int i = 0; i <= cOCIOCRRHIIRIROIHICIROOIIHCHIR.RICCICRRHHOORRCHCHHHOHORIHHCCR(); ++i) {
            Map<CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int[]> map;
            if (i == n || (map = cOCIOCRRHIIRIROIHICIROOIIHCHIR.CRCORIHCIRCIIOOOHHCCOOCRRCOIOO(i)) == null) continue;
            boolean bl2 = false;
            StringBuilder stringBuilder2 = new StringBuilder();
            String string2 = cOCIOCRRHIIRIROIHICIROOIIHCHIR.OICOHIHIOROHRIRIIHCHOCOHHCCHOH(i);
            stringBuilder2.append("  - ").append(string2).append(":\n");
            for (Map.Entry<CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int[]> entry : map.entrySet()) {
                if (!Arrays.stream(entry.getValue()).anyMatch(n2 -> n2 == n)) continue;
                stringBuilder2.append("    - ").append((Object)entry.getKey()).append(" ").append(string).append("\n");
                bl2 = true;
                bl = true;
            }
            if (!bl2) continue;
            stringBuilder.append((CharSequence)stringBuilder2);
        }
        if (!bl) {
            stringBuilder.append("  No other trait types have conditions related to this type\n");
        }
        return stringBuilder.toString();
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI2) {
        RHRIIIOICIOOICOHOIHHIIRORHORIR<?> rHRIIIOICIOOICOHOIHHIIRORHORIR;
        Object object4;
        if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI == null || hRIIORRRCCIIHRRIOHOHHIHROCIOHI2 == null) {
            return "One or both containers are null";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Comparing trait containers:\n");
        stringBuilder.append("Traits only in first container:\n");
        boolean bl = false;
        for (Object object2 : hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            Object object3 = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.IHOOCOICRCHRHHIIRHHHOOOIROOOIR().OIHOHIIHIRICCOIIHICHCHRRHRCIRR(((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object2).type());
            if (object3 == null || hRIIORRRCCIIHRRIOHOHHIHROCIOHI2.RCORHCHCCORHIOICHIHCOOHHHOOHHH((RHRIIIOICIOOICOHOIHHIIRORHORIR<?>)object3)) continue;
            object4 = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.IHOOCOICRCHRHHIIRHHHOOOIROOOIR().OICOHIHIOROHRIRIIHCHOCOHHCCHOH(((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object2).type());
            stringBuilder.append("  - ").append((String)object4).append(" (").append(((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object2).type()).append(")\n");
            bl = true;
        }
        if (!bl) {
            stringBuilder.append("  None\n");
        }
        stringBuilder.append("Traits only in second container:\n");
        boolean bl2 = false;
        for (Object object3 : hRIIORRRCCIIHRRIOHOHHIHROCIOHI2) {
            object4 = hRIIORRRCCIIHRRIOHOHHIHROCIOHI2.IHOOCOICRCHRHHIIRHHHOOOIROOOIR().OIHOHIIHIRICCOIIHICHCHRRHRCIRR(((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object3).type());
            if (object4 == null || hRIIORRRCCIIHRRIOHOHHIHROCIOHI.RCORHCHCCORHIOICHIHCOOHHHOOHHH((RHRIIIOICIOOICOHOIHHIIRORHORIR<?>)object4)) continue;
            rHRIIIOICIOOICOHOIHHIIRORHORIR = hRIIORRRCCIIHRRIOHOHHIHROCIOHI2.IHOOCOICRCHRHHIIRHHHOOOIROOOIR().OICOHIHIOROHRIRIIHCHOCOHHCCHOH(((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object3).type());
            stringBuilder.append("  - ").append((String)((Object)rHRIIIOICIOOICOHOIHHIIRORHORIR)).append(" (").append(((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object3).type()).append(")\n");
            bl2 = true;
        }
        if (!bl2) {
            stringBuilder.append("  None\n");
        }
        stringBuilder.append("Traits with different values:\n");
        boolean bl3 = false;
        for (Object object4 : hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            rHRIIIOICIOOICOHOIHHIIRORHORIR = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.IHOOCOICRCHRHHIIRHHHOOOIROOOIR().OIHOHIIHIRICCOIIHICHCHRRHRCIRR(((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object4).type());
            if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || !hRIIORRRCCIIHRRIOHOHHIHROCIOHI2.RCORHCHCCORHIOICHIHCOOHHHOOHHH(rHRIIIOICIOOICOHOIHHIIRORHORIR)) continue;
            Object obj = ((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object4).value();
            Object t2 = hRIIORRRCCIIHRRIOHOHHIHROCIOHI2.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(rHRIIIOICIOOICOHOIHHIIRORHORIR);
            if ((obj != null || t2 == null) && (obj == null || obj.equals(t2))) continue;
            String string = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.IHOOCOICRCHRHHIIRHHHOOOIROOOIR().OICOHIHIOROHRIRIIHCHOCOHHCCHOH(((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object4).type());
            stringBuilder.append("  - ").append(string).append(" (").append(((ICOIIRIRRICCHHCCHRIHCHIROCOOHO)object4).type()).append("): \n");
            stringBuilder.append("    First: ").append(obj).append("\n");
            stringBuilder.append("    Second: ").append(t2).append("\n");
            bl3 = true;
        }
        if (!bl3) {
            stringBuilder.append("  None\n");
        }
        return stringBuilder.toString();
    }
}

