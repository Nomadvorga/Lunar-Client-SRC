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

public final class EnumOption<T extends Enum<T>>
extends Option<T, EnumOptionBuilder<T>, EnumOption<T>> {
    private EnumOption(EnumOptionBuilder<T> enumOptionBuilder) {
        super(enumOptionBuilder);
    }

    public static class EnumOptionBuilder<T extends Enum<T>>
    extends OptionBuilder<T, EnumOptionBuilder<T>, EnumOption<T>> {
        @Override
        public EnumOption<T> build() {
            return new EnumOption(this);
        }

        @Generated
        EnumOptionBuilder() {
            super();
        }

        @Override
        public Option build() {
            return this.build();
        }
    }
}

