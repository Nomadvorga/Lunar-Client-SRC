/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.lang.reflect.Constructor;
import javax.annotation.Nullable;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final public static String IRCHRCHIHHOOIRRCRRRHIIIIICICHR = "com.terraformersmc.modmenu.gui.ModsScreen";
    @Nullable
    public static Class<?> ICRROIRCRRIRHCOOIRORORIOHCHCIH;
    @Nullable
    public static Constructor<?> RHORCIICICOHHHHICOIROCIRIIHOIH;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static boolean RCCHHOIHHIHRCOHHIOHCOHCOHORORO() {
        if (RHORCIICICOHHHHICOIROCIRIIHOIH == null) {
            return false;
        }
        try {
            Object obj = RHORCIICICOHHHHICOIROCIRIIHOIH.newInstance(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentScreen());
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen((HRRIHIOIRHRCOCIHRHIRIHRROCOOHI)obj);
            return true;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return false;
        }
    }

    public static boolean ROHOOCOCCIOHRCOCOIRCRHRIRCIHIR() {
        return ICRROIRCRRIRHCOOIRORORIOHCHCIH != null;
    }

    static {
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6) {
            try {
                Class<?> clazz;
                try {
                    clazz = Class.forName("net.minecraft.client.gui.screens.Screen");
                }
                catch (Throwable throwable) {
                    clazz = Class.forName("net.minecraft.class_437");
                }
                ICRROIRCRRIRHCOOIRORORIOHCHCIH = Class.forName("com.terraformersmc.modmenu.gui.ModsScreen");
                RHORCIICICOHHHHICOIROCIRIIHOIH = ICRROIRCRRIRHCOOIRORORIOHCHCIH.getConstructor(clazz);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }
}

