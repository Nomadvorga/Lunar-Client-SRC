/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.option;

import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.OptionBuilder;
import lombok.Generated;

public final class NumberOption<T extends Number>
extends Option<T, NumberOptionBuilder<T>, NumberOption<T>> {
    private final T min;
    private final T max;

    private NumberOption(NumberOptionBuilder<T> numberOptionBuilder) {
        super(numberOptionBuilder);
        this.min = ((NumberOptionBuilder)numberOptionBuilder).min;
        this.max = ((NumberOptionBuilder)numberOptionBuilder).max;
    }

    @Generated
    public T getMin() {
        return this.min;
    }

    @Generated
    public T getMax() {
        return this.max;
    }

    public static class NumberOptionBuilder<T extends Number>
    extends OptionBuilder<T, NumberOptionBuilder<T>, NumberOption<T>> {
        private T min;
        private T max;

        public NumberOptionBuilder<T> min(T t2) {
            this.min = t2;
            return this;
        }

        public NumberOptionBuilder<T> max(T t2) {
            this.max = t2;
            return this;
        }

        @Override
        public NumberOption<T> build() {
            return new NumberOption(this);
        }

        @Generated
        NumberOptionBuilder() {
            super();
        }

        @Override
        public Option build() {
            return this.build();
        }
    }
}

