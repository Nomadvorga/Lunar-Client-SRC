/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.recipients;

import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.recipients.ForwardingRecipients;
import java.util.function.Consumer;

public interface Recipients {
    public static ForwardingRecipients of(Iterable<? extends Recipients> iterable) {
        return () -> iterable;
    }

    public static ForwardingRecipients ofEveryone() {
        return () -> Apollo.getPlayerManager().getPlayers();
    }

    default public void forEach(Consumer<? super Recipients> consumer) {
        consumer.accept(this);
    }
}

