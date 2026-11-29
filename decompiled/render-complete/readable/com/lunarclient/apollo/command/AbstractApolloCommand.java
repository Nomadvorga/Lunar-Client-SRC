/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 */
package com.lunarclient.apollo.command;

import java.util.function.BiConsumer;
import lombok.Generated;
import lombok.NonNull;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;

public abstract class AbstractApolloCommand<T> {
    protected final BiConsumer<T, Component> textConsumer;
    protected String usage;

    protected void sendCommandUsage(@NonNull T t2) {
        if (t2 == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        this.textConsumer.accept(t2, Component.text("Usage: ", (TextColor)NamedTextColor.RED).append(Component.text(this.usage, (TextColor)NamedTextColor.RED)));
    }

    @Generated
    public void setUsage(String string) {
        this.usage = string;
    }

    @Generated
    public AbstractApolloCommand(BiConsumer<T, Component> biConsumer) {
        super();
        this.textConsumer = biConsumer;
    }
}

