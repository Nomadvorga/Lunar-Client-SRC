/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.util.Locale;
import lombok.Generated;

public enum RHOOCIRCIOICHIOOOCHOIHRRROIIOC {
    MACOS,
    LINUX,
    WINDOWS,
    SOLARIS,
    UNKNOWN;

    private final static RHOOCIRCIOICHIOOOCHOIHRRROIIOC currentOS;
    private static int macOsMajorVersion;

    private RHOOCIRCIOICHIOOOCHOIHRRROIIOC() {
    }

    private static RHOOCIRCIOICHIOOOCHOIHRRROIIOC getOperatingSystem() {
        String string = COIRICIRIIORIRCORHOHICHOHHHRHO.CORRHRORRHOCIICCHHOCRRIHRCRCCC.toLowerCase(Locale.US);
        if (string.contains("win")) {
            return WINDOWS;
        }
        if (string.contains("mac")) {
            return MACOS;
        }
        if (string.contains("linux") || string.contains("unix")) {
            return LINUX;
        }
        return string.contains("solaris") || string.contains("sunos") ? SOLARIS : UNKNOWN;
    }

    public static boolean isMacos() {
        return currentOS == MACOS;
    }

    public static boolean isLinux() {
        return currentOS == LINUX;
    }

    public static boolean isWindows() {
        return currentOS == WINDOWS;
    }

    public static boolean isSolaris() {
        return currentOS == SOLARIS;
    }

    public static boolean isOther() {
        return currentOS == UNKNOWN;
    }

    public static boolean isAppleSilicon() {
        String string = System.getProperty("os.arch");
        return RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isMacos() && (string.startsWith("armv8") || string.startsWith("aarch64"));
    }

    @Generated
    public static int getMacOsMajorVersion() {
        return macOsMajorVersion;
    }

    static {
        currentOS = RHOOCIRCIOICHIOOOCHOIHRRROIIOC.getOperatingSystem();
        macOsMajorVersion = -1;
        if (currentOS == MACOS) {
            try {
                String[] stringArray = System.getProperty("os.version").split("\\.");
                if (stringArray.length > 0) {
                    macOsMajorVersion = Integer.parseInt(stringArray[0]);
                }
            }
            catch (NumberFormatException numberFormatException) {
                numberFormatException.printStackTrace();
            }
        }
    }
}

