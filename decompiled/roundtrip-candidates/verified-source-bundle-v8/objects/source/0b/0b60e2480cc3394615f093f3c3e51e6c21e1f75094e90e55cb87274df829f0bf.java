/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.event;

import com.lunarclient.apollo.event.Event;

public interface EventCancellable
extends Event {
    public boolean isCancelled();

    public void setCancelled(boolean var1);
}

