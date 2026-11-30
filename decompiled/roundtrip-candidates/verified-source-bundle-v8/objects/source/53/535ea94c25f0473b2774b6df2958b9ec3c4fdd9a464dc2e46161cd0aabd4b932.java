/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.mods.impl;

import com.lunarclient.apollo.option.SimpleOption;
import io.leangen.geantyref.TypeToken;

public final class ModAutoTextActions {
    public static final SimpleOption<Boolean> ENABLED = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)SimpleOption.builder().node("auto-text-actions", "enabled")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();

    private ModAutoTextActions() {
        super();
    }

    static {
    }
}

