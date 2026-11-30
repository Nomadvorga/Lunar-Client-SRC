/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.recipients;

import com.lunarclient.apollo.recipients.Recipients;
import java.util.function.Consumer;

@FunctionalInterface
public interface ForwardingRecipients
extends Recipients {
    public Iterable<? extends Recipients> recipients();

    @Override
    default public void forEach(Consumer<? super Recipients> consumer) {
        for (Recipients recipients : this.recipients()) {
            consumer.accept(recipients);
        }
    }
}

