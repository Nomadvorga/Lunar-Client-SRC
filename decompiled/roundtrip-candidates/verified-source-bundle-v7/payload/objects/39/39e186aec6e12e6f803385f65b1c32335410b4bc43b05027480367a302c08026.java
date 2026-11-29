/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.module.combat;

import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.module.ModuleDefinition;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.SimpleOption;
import io.leangen.geantyref.TypeToken;

@ModuleDefinition(id="combat", name="Combat")
public final class CombatModule
extends ApolloModule {
    public static final SimpleOption<Boolean> DISABLE_MISS_PENALTY = ((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)((SimpleOption.SimpleOptionBuilder)Option.builder().comment("Set to 'true' to remove the miss penalty on all versions 1.8 and above, otherwise 'false'.")).node("disable-miss-penalty")).type(TypeToken.get(Boolean.class))).defaultValue(false)).notifyClient()).build();

    CombatModule() {
        super();
        this.registerOptions(DISABLE_MISS_PENALTY);
    }

    @Override
    public boolean isClientNotify() {
        return true;
    }

    static {
    }
}

