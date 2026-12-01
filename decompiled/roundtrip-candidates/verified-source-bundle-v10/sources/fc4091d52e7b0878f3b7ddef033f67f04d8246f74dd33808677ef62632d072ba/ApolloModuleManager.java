/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.module;

import com.lunarclient.apollo.module.ApolloModule;
import java.util.Collection;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface ApolloModuleManager {
    public boolean isEnabled(Class<? extends ApolloModule> var1);

    public <T extends ApolloModule> T getModule(Class<T> var1);

    public Collection<ApolloModule> getModules();
}

