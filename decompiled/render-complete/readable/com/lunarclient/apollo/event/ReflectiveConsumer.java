/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.event;

import com.lunarclient.apollo.event.Event;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import lombok.Generated;

final class ReflectiveConsumer<T extends Event>
implements Consumer<T> {
    private final Object instance;
    private final Method method;

    ReflectiveConsumer(Object object, Method method) {
        super();
        this.instance = object;
        this.method = method;
        method.setAccessible(true);
    }

    @Override
    public void accept(T t2) {
        try {
            this.method.invoke(this.instance, t2);
        }
        catch (IllegalAccessException | InvocationTargetException reflectiveOperationException) {
            reflectiveOperationException.printStackTrace();
        }
    }

    @Generated
    public Object getInstance() {
        return this.instance;
    }

    @Override
    public void accept(Object object) {
        this.accept((T)((Event)object));
    }
}

