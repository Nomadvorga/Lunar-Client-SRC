/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.RHOOCIRCIOICHIOOOCHOIHRRROIIOC;
import java.io.File;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.util.Objects;

public enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    ULTRALIGHT("UltralightCore", "WebCore", "Ultralight"),
    COMMON("WebOSR-Binding");

    private final String[] natives;

    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String ... stringArray) {
        this.natives = stringArray;
    }

    public void load() {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO.tryLoadNatives(this.natives);
    }

    public static void loadWebOSR() {
        if (RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isWindows()) {
            System.loadLibrary("vcruntime140");
            System.loadLibrary("vcruntime140_1");
            System.loadLibrary("msvcp140");
            System.loadLibrary("msvcp140_atomic_wait");
            System.loadLibrary("msvcp140_codecvt_ids");
            System.loadLibrary("msvcp140_1");
            System.loadLibrary("msvcp140_2");
        } else if (RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isLinux() && CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRHRCORCHIROCORHIRHRCRCOOCOCHH().isPresent()) {
            for (File file : Objects.requireNonNull(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRHRCORCHIROCORHIRHRCRCOOCOCHH().get().listFiles())) {
                if (!file.getName().endsWith("*.ttf")) continue;
                try {
                    Files.copy(file.toPath(), new File("/usr/local/share/fonts/", file.getName()).toPath(), new CopyOption[0]);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
        ULTRALIGHT.load();
        COMMON.load();
    }

    private static void tryLoadNatives(String ... stringArray) {
        for (String string : stringArray) {
            try {
                if (!RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isWindows()) {
                    if (string.endsWith("-0")) {
                        string = string.replace("-0", "");
                    }
                    if (string.startsWith("lib")) {
                        string = string.substring(3);
                    }
                }
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("WebOSR", (Object)("Loading native: " + string), new Object[0]);
                System.loadLibrary(string);
            }
            catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                unsatisfiedLinkError.printStackTrace();
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("WebOSR", (Object)("Failed to load library " + string), new Object[0]);
            }
        }
    }

    static {
    }
}

