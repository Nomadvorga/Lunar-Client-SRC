/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.event;

import com.lunarclient.apollo.event.Event;
import com.lunarclient.apollo.event.EventBus;
import java.util.function.Consumer;

public interface ApolloListener {
    default public <T extends Event> void handle(Class<T> clazz, Consumer<T> consumer) {
        EventBus.getBus().register(clazz, consumer);
    }
}

