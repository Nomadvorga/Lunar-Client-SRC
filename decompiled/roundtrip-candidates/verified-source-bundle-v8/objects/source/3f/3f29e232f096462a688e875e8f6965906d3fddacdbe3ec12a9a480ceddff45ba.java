/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import java.util.function.Supplier;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public interface IIOCHICCOCIOOHOOIRIROHRHHIOIHH<T>
extends Supplier<T> {
    public static <T> IIOCHICCOCIOOHOOIRIROHRHHIOIHH<T> RIHCHRHCOIHIIOIRIHOROCOCCCROHH(@Nonnull Supplier<T> supplier) {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T>(supplier);
    }

    public static <T> IIOCHICCOCIOOHOOIRIROHRHHIOIHH<T> COCOIIIHIRCIHIRRROHHRIRIHHOOCR(@Nonnull Supplier<T> supplier) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T>(supplier);
    }

    public boolean initialized();

    public static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T>
    implements IIOCHICCOCIOOHOOIRIROHRHHIOIHH<T> {
        private Supplier<T> supplier;
        private T instance;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Supplier<T> supplier) {
            super();
            this.supplier = supplier;
        }

        @Override
        @Nullable
        public final T get() {
            if (this.supplier != null) {
                this.instance = this.supplier.get();
                this.supplier = null;
            }
            return this.instance;
        }

        @Override
        public boolean initialized() {
            return this.supplier == null;
        }
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T>
    implements IIOCHICCOCIOOHOOIRIROHRHHIOIHH<T> {
        private volatile Object lock = new Object();
        private volatile Supplier<T> supplier;
        private volatile T instance;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Supplier<T> supplier) {
            super();
            this.supplier = supplier;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Override
        @Nullable
        public final T get() {
            Object object = this.lock;
            if (this.supplier != null) {
                Object object2 = object;
                synchronized (object2) {
                    if (this.supplier != null) {
                        this.instance = this.supplier.get();
                        this.supplier = null;
                        this.lock = null;
                    }
                }
            }
            return this.instance;
        }

        @Override
        public boolean initialized() {
            return this.supplier == null;
        }
    }
}

