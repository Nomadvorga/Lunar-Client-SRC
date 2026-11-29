/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.event;

import com.google.protobuf.Any;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.lunarclient.apollo.event.Event;
import com.lunarclient.apollo.player.ApolloPlayer;
import java.util.Optional;
import lombok.Generated;

public final class ApolloReceivePacketEvent
implements Event {
    private final ApolloPlayer player;
    private final Any packet;

    public <T extends Message> Optional<T> unpack(Class<T> clazz) {
        Optional optional;
        if (!this.packet.is(clazz)) {
            return Optional.empty();
        }
        try {
            optional = Optional.ofNullable(this.packet.unpack(clazz));
        }
        catch (InvalidProtocolBufferException invalidProtocolBufferException) {
            optional = Optional.empty();
        }
        return optional;
    }

    @Generated
    public ApolloReceivePacketEvent(ApolloPlayer apolloPlayer, Any any) {
        super();
        this.player = apolloPlayer;
        this.packet = any;
    }

    @Generated
    public ApolloPlayer getPlayer() {
        return this.player;
    }

    @Generated
    public Any getPacket() {
        return this.packet;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ApolloReceivePacketEvent)) {
            return false;
        }
        ApolloReceivePacketEvent apolloReceivePacketEvent = (ApolloReceivePacketEvent)object;
        ApolloPlayer apolloPlayer = this.getPlayer();
        ApolloPlayer apolloPlayer2 = apolloReceivePacketEvent.getPlayer();
        if (apolloPlayer == null ? apolloPlayer2 != null : !apolloPlayer.equals(apolloPlayer2)) {
            return false;
        }
        Any any = this.getPacket();
        Any any2 = apolloReceivePacketEvent.getPacket();
        return !(any == null ? any2 != null : !((Object)any).equals(any2));
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        ApolloPlayer apolloPlayer = this.getPlayer();
        n2 = n2 * 59 + (apolloPlayer == null ? 43 : apolloPlayer.hashCode());
        Any any = this.getPacket();
        n2 = n2 * 59 + (any == null ? 43 : ((Object)any).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "ApolloReceivePacketEvent(player=" + this.getPlayer() + ", packet=" + this.getPacket() + ")";
    }
}

