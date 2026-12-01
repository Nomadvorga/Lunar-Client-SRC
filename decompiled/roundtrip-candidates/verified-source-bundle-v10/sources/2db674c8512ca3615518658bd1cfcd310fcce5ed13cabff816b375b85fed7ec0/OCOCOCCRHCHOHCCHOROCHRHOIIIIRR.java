/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import java.util.function.Consumer;

@FunctionalInterface
public interface OCOCOCCRHCHOHCCHOROCHRHOIIIIRR<T>
extends Consumer<T> {
    public void acceptWithException(T var1);

    @Override
    default public void accept(T t2) {
        try {
            this.acceptWithException(t2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

