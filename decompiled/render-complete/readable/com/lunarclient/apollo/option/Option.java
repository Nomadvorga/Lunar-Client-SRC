/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.option;

import com.lunarclient.apollo.option.EnumOption;
import com.lunarclient.apollo.option.ListOption;
import com.lunarclient.apollo.option.NumberOption;
import com.lunarclient.apollo.option.OptionBuilder;
import com.lunarclient.apollo.option.SimpleOption;
import io.leangen.geantyref.TypeToken;
import java.util.Arrays;
import java.util.Objects;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public abstract class Option<V, M extends OptionBuilder<V, M, I>, I extends Option<V, M, I>>
implements Cloneable {
    private final String[] path;
    private final TypeToken<V> typeToken;
    @Nullable
    private final String comment;
    @Nullable
    private final V defaultValue;
    private final boolean notify;

    public static <V> SimpleOption.SimpleOptionBuilder<V> builder() {
        return new SimpleOption.SimpleOptionBuilder();
    }

    public static <V extends Number> NumberOption.NumberOptionBuilder<V> number() {
        return new NumberOption.NumberOptionBuilder();
    }

    public static <T> ListOption.ListOptionBuilder<T> list() {
        return new ListOption.ListOptionBuilder();
    }

    public static <T extends Enum<T>> EnumOption.EnumOptionBuilder<T> enumerator() {
        return new EnumOption.EnumOptionBuilder();
    }

    Option(M m4) {
        super();
        this.path = Objects.requireNonNull(((OptionBuilder)m4).node, "node");
        this.typeToken = Objects.requireNonNull(((OptionBuilder)m4).typeToken, "typeToken");
        this.comment = ((OptionBuilder)m4).comment;
        this.defaultValue = ((OptionBuilder)m4).defaultValue;
        this.notify = ((OptionBuilder)m4).notify;
    }

    public String getKey() {
        return String.join((CharSequence)".", this.getPath());
    }

    public Option<V, M, I> clone() {
        try {
            return (Option)super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            throw new AssertionError((Object)cloneNotSupportedException);
        }
    }

    @Generated
    public String[] getPath() {
        return this.path;
    }

    @Generated
    public TypeToken<V> getTypeToken() {
        return this.typeToken;
    }

    @Nullable
    @Generated
    public String getComment() {
        return this.comment;
    }

    @Nullable
    @Generated
    public V getDefaultValue() {
        return this.defaultValue;
    }

    @Generated
    public boolean isNotify() {
        return this.notify;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Option)) {
            return false;
        }
        Option option = (Option)object;
        if (!option.canEqual(this)) {
            return false;
        }
        if (this.isNotify() != option.isNotify()) {
            return false;
        }
        if (!Arrays.deepEquals(this.getPath(), option.getPath())) {
            return false;
        }
        TypeToken<V> typeToken = this.getTypeToken();
        TypeToken<V> typeToken2 = option.getTypeToken();
        if (typeToken == null ? typeToken2 != null : !((Object)typeToken).equals(typeToken2)) {
            return false;
        }
        String string = this.getComment();
        String string2 = option.getComment();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        V v = this.getDefaultValue();
        V v2 = option.getDefaultValue();
        return !(v == null ? v2 != null : !v.equals(v2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof Option;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + (this.isNotify() ? 79 : 97);
        n2 = n2 * 59 + Arrays.deepHashCode(this.getPath());
        TypeToken<V> typeToken = this.getTypeToken();
        n2 = n2 * 59 + (typeToken == null ? 43 : ((Object)typeToken).hashCode());
        String string = this.getComment();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        V v = this.getDefaultValue();
        n2 = n2 * 59 + (v == null ? 43 : v.hashCode());
        return n2;
    }

    public Object clone() {
        return this.clone();
    }
}

