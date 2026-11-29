/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.async;

import com.lunarclient.apollo.api.ApiResponse;
import com.lunarclient.apollo.async.Handler;

public interface Future<T extends ApiResponse> {
    public Future<T> onSuccess(Handler<T> var1);

    public Future<T> onFailure(Handler<Throwable> var1);

    public void handleSuccess(T var1);

    public void handleFailure(Throwable var1);
}

