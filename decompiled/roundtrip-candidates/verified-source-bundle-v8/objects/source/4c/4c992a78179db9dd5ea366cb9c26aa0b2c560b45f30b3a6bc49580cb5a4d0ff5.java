/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.world;

import com.lunarclient.apollo.world.ApolloWorld;
import java.util.Collection;
import java.util.Optional;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface ApolloWorldManager {
    public Optional<ApolloWorld> getWorld(String var1);

    public Collection<ApolloWorld> getWorlds();
}

