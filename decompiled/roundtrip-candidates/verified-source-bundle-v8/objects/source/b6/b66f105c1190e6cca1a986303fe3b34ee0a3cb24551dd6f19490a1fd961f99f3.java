/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final Logger RHCCIOOORRORROICHROORICOOICRII = LogManager.getLogger((String)"Lunar Client");

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, Object ... objectArray) {
        RHCCIOOORRORROICHROORICOOICRII.debug("[LC] " + String.format(object.toString(), objectArray));
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Object object, Object ... objectArray) {
        RHCCIOOORRORROICHROORICOOICRII.debug("[LC " + string + "] " + String.format(object.toString(), objectArray));
    }

    public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Object object, Object ... objectArray) {
        RHCCIOOORRORROICHROORICOOICRII.info("[LC] " + String.format(object.toString(), objectArray));
    }

    public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, Object object, Object ... objectArray) {
        RHCCIOOORRORROICHROORICOOICRII.info("[LC " + string + "] " + String.format(object.toString(), objectArray));
    }

    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Object object, Object ... objectArray) {
        RHCCIOOORRORROICHROORICOOICRII.warn("[LC] " + String.format(object.toString(), objectArray));
    }

    public static void warn(String string, Throwable throwable) {
        RHCCIOOORRORROICHROORICOOICRII.warn("[LC] " + string, throwable);
    }

    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, Object object, Object ... objectArray) {
        RHCCIOOORRORROICHROORICOOICRII.warn("[LC " + string + "] " + String.format(object.toString(), objectArray));
    }

    public static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Object object, Object ... objectArray) {
        RHCCIOOORRORROICHROORICOOICRII.error("[LC] " + String.format(object.toString(), objectArray));
    }

    public static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, Object object, Object ... objectArray) {
        RHCCIOOORRORROICHROORICOOICRII.error("[LC " + string + "] " + String.format(object.toString(), objectArray));
    }

    public static void error(String string, Throwable throwable) {
        RHCCIOOORRORROICHROORICOOICRII.error("[LC Error] {}", new Object[]{string, throwable});
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Throwable throwable, String string, Object ... objectArray) {
        RHCCIOOORRORROICHROORICOOICRII.error(String.format(string, objectArray), throwable);
    }

    static {
    }
}

