/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package com.lunarclient.apollo.world;

import com.lunarclient.apollo.world.ApolloWorld;
import com.lunarclient.apollo.world.ApolloWorldManager;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import lombok.Generated;
import lombok.NonNull;

public final class ApolloWorldManagerImpl
implements ApolloWorldManager {
    private final Map<String, ApolloWorld> worlds = new HashMap<String, ApolloWorld>();

    @Override
    public Optional<ApolloWorld> getWorld(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("world is marked non-null but is null");
        }
        return Optional.ofNullable(this.worlds.get(string));
    }

    @Override
    public Collection<ApolloWorld> getWorlds() {
        return Collections.unmodifiableCollection(this.worlds.values());
    }

    public void addWorld(@NonNull ApolloWorld apolloWorld) {
        if (apolloWorld == null) {
            throw new NullPointerException("world is marked non-null but is null");
        }
        this.worlds.putIfAbsent(apolloWorld.getName(), apolloWorld);
    }

    public void removeWorld(@NonNull String string) {
        if (string == null) {
            throw new NullPointerException("world is marked non-null but is null");
        }
        this.worlds.remove(string);
    }

    @Generated
    public ApolloWorldManagerImpl() {
        super();
    }
}

