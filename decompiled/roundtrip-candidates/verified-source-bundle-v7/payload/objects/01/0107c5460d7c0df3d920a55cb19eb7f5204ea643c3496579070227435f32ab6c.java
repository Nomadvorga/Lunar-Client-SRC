/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.version;

import lombok.Generated;

public class ApolloVersion {
    private final int major;
    private final int minor;
    private final int patch;

    public ApolloVersion(String string) {
        super();
        String[] stringArray = string.replaceAll("[^0-9.]", "").split("\\.");
        if (stringArray.length != 3) {
            throw new RuntimeException("Failed to parse Apollo version.");
        }
        try {
            this.major = Integer.parseInt(stringArray[0]);
            this.minor = Integer.parseInt(stringArray[1]);
            this.patch = Integer.parseInt(stringArray[2]);
        }
        catch (NumberFormatException numberFormatException) {
            throw new RuntimeException("Failed to parse Apollo version.");
        }
    }

    public boolean isUpdateAvailable(ApolloVersion apolloVersion) {
        if (apolloVersion.getMajor() > this.major) {
            return true;
        }
        if (apolloVersion.getMajor() < this.major) {
            return false;
        }
        if (apolloVersion.getMinor() > this.minor) {
            return true;
        }
        if (apolloVersion.getMinor() < this.minor) {
            return false;
        }
        return apolloVersion.getPatch() > this.patch;
    }

    @Generated
    public int getMajor() {
        return this.major;
    }

    @Generated
    public int getMinor() {
        return this.minor;
    }

    @Generated
    public int getPatch() {
        return this.patch;
    }
}

