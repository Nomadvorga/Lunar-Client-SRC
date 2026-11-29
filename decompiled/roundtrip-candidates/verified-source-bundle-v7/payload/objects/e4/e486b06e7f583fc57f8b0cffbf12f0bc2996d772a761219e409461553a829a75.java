/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.util;

import lombok.Generated;

public enum ConfigTarget {
    GENERAL_SETTINGS("config.yml", "General and module specific settings. https://lunarclient.dev/apollo/server-owners/config", new String[]{"modules"}),
    MOD_SETTINGS("mods.yml", "Lunar Client mod option overrides. https://lunarclient.dev/apollo/server-owners/config", new String[0]);

    private final String fileName;
    private final String headerComment;
    private final String[] modulesNode;

    @Generated
    public String getFileName() {
        return this.fileName;
    }

    @Generated
    public String getHeaderComment() {
        return this.headerComment;
    }

    @Generated
    public String[] getModulesNode() {
        return this.modulesNode;
    }

    @Generated
    private ConfigTarget(String string2, String string3, String[] stringArray) {
        this.fileName = string2;
        this.headerComment = string3;
        this.modulesNode = stringArray;
    }

    static {
    }
}

