/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.command.type;

import com.lunarclient.apollo.command.AbstractApolloCommand;
import java.util.function.BiConsumer;
import net.kyori.adventure.text.Component;

public class LunarClientCommand<T>
extends AbstractApolloCommand<T> {
    protected LunarClientCommand(BiConsumer<T, Component> biConsumer) {
        super(biConsumer);
    }
}

