/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.event.modsetting;

import com.lunarclient.apollo.event.Event;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.player.ApolloPlayer;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class ApolloUpdateModOptionEvent
implements Event {
    private final ApolloPlayer player;
    private final Option<?, ?, ?> option;
    @Nullable
    private final Object value;

    @Generated
    public ApolloUpdateModOptionEvent(ApolloPlayer apolloPlayer, Option<?, ?, ?> option, @Nullable Object object) {
        super();
        this.player = apolloPlayer;
        this.option = option;
        this.value = object;
    }

    @Generated
    public ApolloPlayer getPlayer() {
        return this.player;
    }

    @Generated
    public Option<?, ?, ?> getOption() {
        return this.option;
    }

    @Nullable
    @Generated
    public Object getValue() {
        return this.value;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ApolloUpdateModOptionEvent)) {
            return false;
        }
        ApolloUpdateModOptionEvent apolloUpdateModOptionEvent = (ApolloUpdateModOptionEvent)object;
        ApolloPlayer apolloPlayer = this.getPlayer();
        ApolloPlayer apolloPlayer2 = apolloUpdateModOptionEvent.getPlayer();
        if (apolloPlayer == null ? apolloPlayer2 != null : !apolloPlayer.equals(apolloPlayer2)) {
            return false;
        }
        Option<?, ?, ?> option = this.getOption();
        Option<?, ?, ?> option2 = apolloUpdateModOptionEvent.getOption();
        if (option == null ? option2 != null : !((Object)option).equals(option2)) {
            return false;
        }
        Object object2 = this.getValue();
        Object object3 = apolloUpdateModOptionEvent.getValue();
        return !(object2 == null ? object3 != null : !object2.equals(object3));
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        ApolloPlayer apolloPlayer = this.getPlayer();
        n2 = n2 * 59 + (apolloPlayer == null ? 43 : apolloPlayer.hashCode());
        Option<?, ?, ?> option = this.getOption();
        n2 = n2 * 59 + (option == null ? 43 : ((Object)option).hashCode());
        Object object = this.getValue();
        n2 = n2 * 59 + (object == null ? 43 : object.hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "ApolloUpdateModOptionEvent(player=" + this.getPlayer() + ", option=" + this.getOption() + ", value=" + this.getValue() + ")";
    }
}

