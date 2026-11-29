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

public final class SimpleOption<T>
extends Option<T, SimpleOptionBuilder<T>, SimpleOption<T>> {
    private SimpleOption(SimpleOptionBuilder<T> simpleOptionBuilder) {
        super(simpleOptionBuilder);
    }

    public static class SimpleOptionBuilder<T>
    extends OptionBuilder<T, SimpleOptionBuilder<T>, SimpleOption<T>> {
        @Override
        public SimpleOption<T> build() {
            return new SimpleOption(this);
        }

        @Generated
        SimpleOptionBuilder() {
            super();
        }

        @Override
        public Option build() {
            return this.build();
        }
    }
}

