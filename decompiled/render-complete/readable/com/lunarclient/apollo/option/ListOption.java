/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.option;

import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.OptionBuilder;
import java.util.List;
import lombok.Generated;

public final class ListOption<T>
extends Option<List<T>, ListOptionBuilder<T>, ListOption<T>> {
    private ListOption(ListOptionBuilder<T> listOptionBuilder) {
        super(listOptionBuilder);
    }

    public static class ListOptionBuilder<T>
    extends OptionBuilder<List<T>, ListOptionBuilder<T>, ListOption<T>> {
        @Override
        public ListOption<T> build() {
            return new ListOption(this);
        }

        @Generated
        ListOptionBuilder() {
            super();
        }

        @Override
        public Option build() {
            return this.build();
        }
    }
}

