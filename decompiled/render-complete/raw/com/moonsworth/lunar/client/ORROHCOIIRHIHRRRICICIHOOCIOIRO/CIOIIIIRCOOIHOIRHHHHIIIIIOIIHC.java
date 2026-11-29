/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.exception.ExceptionUtils
 */
package com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO;

import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import java.util.regex.Pattern;
import lombok.Generated;
import org.apache.commons.lang3.exception.ExceptionUtils;

public final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public static boolean CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Throwable throwable) {
        if (throwable.getCause() != null && !CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(throwable.getCause())) {
            return false;
        }
        String string = ExceptionUtils.getStackTrace((Throwable)throwable);
        for (Pattern pattern : com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ROHCHIIIIIHHCIICHICHIORHIRRCOO()) {
            if (!pattern.matcher(string).find()) continue;
            return false;
        }
        return !(throwable instanceof OutOfMemoryError);
    }

    public static Throwable ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Throwable throwable) {
        String string;
        if (throwable == null) {
            return null;
        }
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(throwable);
        String string2 = throwable.getMessage();
        if (string2 != null && !(string = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRHORRCCIRCHCCOIRRHCIIRHIHICCH(string2)).equals(string2)) {
            boolean bl = throwable.getCause() != null;
            Throwable throwable2 = bl ? CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(throwable.getCause()) : null;
            try {
                Throwable throwable3 = bl ? (Throwable)throwable.getClass().getConstructor(String.class, Throwable.class).newInstance(string, throwable2) : (Throwable)throwable.getClass().getConstructor(String.class).newInstance(string);
                throwable3.setStackTrace(throwable.getStackTrace());
                throwable = throwable3;
            }
            catch (Throwable throwable4) {
                throwable = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(throwable, string, throwable2);
            }
        }
        return throwable;
    }

    private static void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Throwable throwable) {
        StackTraceElement[] stackTraceElementArray = throwable.getStackTrace();
        for (int i = 0; i < stackTraceElementArray.length; ++i) {
            StackTraceElement stackTraceElement = stackTraceElementArray[i];
            stackTraceElementArray[i] = new StackTraceElement(stackTraceElement.getClassLoaderName(), stackTraceElement.getModuleName(), stackTraceElement.getModuleVersion(), stackTraceElement.getClassName(), CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIHIOIRHHCCRCHHRHRHHRIHIOICCCH(stackTraceElement.getMethodName()), stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        }
        throwable.setStackTrace(stackTraceElementArray);
    }

    private static String CRHORRCCIRCHCCOIRRHCIIRHIHICCH(String string) {
        return string.replaceAll("com\\.moonsworth\\.lunar(\\.[ICHOR]+)+", "Obf'd").replaceAll("[ICHOR]{5,}", "Obf'd").replaceAll("'Genesis' @[a-f0-9A-F]+", "Genesis");
    }

    private static String CIHIOIRHHCCRCHHRHRHHRIHIOICCCH(String string) {
        return string.replaceFirst("handler\\$[A-Za-z0-9]+\\$", "handler_").replaceFirst("redirect\\$[A-Za-z0-9]+\\$", "redirect_").replaceFirst("proxy\\$[A-Za-z0-9]+\\$", "proxy_").replaceFirst("wrapOperation\\$[A-Za-z0-9]+\\$", "wrapOperation_");
    }

    @Generated
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

