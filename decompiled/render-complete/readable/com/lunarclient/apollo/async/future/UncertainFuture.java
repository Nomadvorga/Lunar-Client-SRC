/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.async.future;

import com.lunarclient.apollo.api.ApiResponse;
import com.lunarclient.apollo.async.Future;
import com.lunarclient.apollo.async.Handler;
import java.util.HashSet;
import java.util.Set;
import lombok.Generated;

public final class UncertainFuture<T extends ApiResponse>
implements Future<T> {
    private final Set<Handler<T>> success = new HashSet<Handler<T>>();
    private final Set<Handler<Throwable>> failure = new HashSet<Handler<Throwable>>();

    @Override
    public UncertainFuture<T> onSuccess(Handler<T> handler) {
        this.success.add(handler);
        return this;
    }

    @Override
    public UncertainFuture<T> onFailure(Handler<Throwable> handler) {
        this.failure.add(handler);
        return this;
    }

    @Override
    public void handleSuccess(T t2) {
        this.success.forEach(handler -> handler.handle(t2));
    }

    @Override
    public void handleFailure(Throwable throwable) {
        this.failure.forEach(handler -> handler.handle(throwable));
    }

    @Generated
    public UncertainFuture() {
        super();
    }

    @Override
    public Future onFailure(Handler handler) {
        return this.onFailure(handler);
    }

    @Override
    public Future onSuccess(Handler handler) {
        return this.onSuccess(handler);
    }
}

