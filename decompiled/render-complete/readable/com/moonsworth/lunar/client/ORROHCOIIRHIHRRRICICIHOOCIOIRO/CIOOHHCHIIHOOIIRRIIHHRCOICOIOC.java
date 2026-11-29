/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  com.moonsworth.lunar.ichor.api.IchorAPI
 *  com.moonsworth.lunar.ichor.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR
 *  com.moonsworth.lunar.ichor.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
 */
package com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO;

import com.moonsworth.lunar.ichor.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ichor.api.IchorAPI;
import com.moonsworth.lunar.ichor.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Throwable throwable) {
        CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR = (CRIHCRIRROOHHOHCCHOCIICHHIRRHR)IchorAPI.getPipeline((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class.getClassLoader()).orElseThrow();
        StackTraceElement[] stackTraceElementArray = throwable.getStackTrace();
        boolean bl = false;
        for (int i = 0; i < stackTraceElementArray.length; ++i) {
            String string;
            ROHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            String string2;
            ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR;
            StackTraceElement stackTraceElement = stackTraceElementArray[i];
            if (stackTraceElement.isNativeMethod() || (rOHRORIOICHORHHHCRCIIRRHCCCOIR = cRIHCRIRROOHHOHCCHOCIICHHIRRHR.HIHCHOIRRRRHICOORCIRIRCRIOICRC((string2 = stackTraceElement.getClassName()).replace('.', '/'))) == null || (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = rOHRORIOICHORHHHCRCIIRRHCCCOIR.CCIOHICRRROIHRRIIRCIHCRCHCOIRI(string = stackTraceElement.getMethodName())) == null) continue;
            String string3 = stackTraceElement.getFileName() + ":" + cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICORCOHRCIIROCIRHOCOHOROOHHRCR().name();
            stackTraceElementArray[i] = new StackTraceElement(stackTraceElement.getClassName(), stackTraceElement.getMethodName(), string3, stackTraceElement.getLineNumber());
            bl = true;
        }
        if (bl) {
            throwable.setStackTrace(stackTraceElementArray);
        }
    }
}

