/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.player;

import com.lunarclient.apollo.player.ApolloPlayer;
import java.util.Collection;
import java.util.Optional;
import java.util.UUID;
import lombok.NonNull;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface ApolloPlayerManager {
    default public boolean hasSupport(@NonNull UUID uUID) {
        if (uUID == null) {
            throw new NullPointerException("playerIdentifier is marked non-null but is null");
        }
        return this.getPlayer(uUID).isPresent();
    }

    public Optional<ApolloPlayer> getPlayer(UUID var1);

    public Collection<ApolloPlayer> getPlayers();
}

