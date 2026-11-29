/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package com.lunarclient.apollo.option;

import com.lunarclient.apollo.option.Option;
import io.leangen.geantyref.TypeToken;
import lombok.Generated;
import lombok.NonNull;
import org.jetbrains.annotations.Nullable;

public abstract class OptionBuilder<V, M extends OptionBuilder<V, M, I>, I extends Option<V, M, I>> {
    String[] node;
    TypeToken<V> typeToken;
    String comment = null;
    V defaultValue = null;
    boolean notify;

    public M node(String ... stringArray) {
        if (stringArray == null) {
            throw new NullPointerException("key is marked non-null but is null");
        }
        this.node = stringArray;
        return (M)this;
    }

    public M type(@NonNull TypeToken<V> typeToken) {
        if (typeToken == null) {
            throw new NullPointerException("typeToken is marked non-null but is null");
        }
        this.typeToken = typeToken;
        return (M)this;
    }

    public M comment(@Nullable String string) {
        this.comment = string;
        return (M)this;
    }

    public M defaultValue(@Nullable V v) {
        this.defaultValue = v;
        return (M)this;
    }

    public M notifyClient() {
        this.notify = true;
        return (M)this;
    }

    public abstract I build();

    @Generated
    OptionBuilder() {
        super();
    }
}

