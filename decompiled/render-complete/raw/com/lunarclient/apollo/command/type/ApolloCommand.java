/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.command.type;

import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.ApolloManager;
import com.lunarclient.apollo.command.AbstractApolloCommand;
import com.lunarclient.apollo.module.ApolloModuleManagerImpl;
import java.util.function.BiConsumer;
import java.util.logging.Level;
import lombok.NonNull;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;

public class ApolloCommand<T>
extends AbstractApolloCommand<T> {
    protected ApolloCommand(BiConsumer<T, Component> biConsumer) {
        super(biConsumer);
    }

    protected void getCurrentVersion(@NonNull T t2) {
        if (t2 == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        this.textConsumer.accept(t2, ((TextComponent)Component.text("Apollo is running version ", (TextColor)NamedTextColor.GREEN).append(Component.text(Apollo.getPlatform().getApolloVersion(), (TextColor)NamedTextColor.WHITE))).append(Component.text(".", (TextColor)NamedTextColor.GREEN)));
    }

    protected void reloadConfiguration(@NonNull T t2) {
        if (t2 == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        try {
            ApolloManager.loadConfiguration();
            ((ApolloModuleManagerImpl)Apollo.getModuleManager()).reloadModules();
            ApolloManager.saveConfiguration();
        }
        catch (Throwable throwable) {
            Apollo.getPlatform().getPlatformLogger().log(Level.SEVERE, "Unable to save Apollo configuration!", throwable);
            this.textConsumer.accept(t2, Component.text("An error occurred attempting to save the configuration!", (TextColor)NamedTextColor.RED));
            return;
        }
        this.textConsumer.accept(t2, Component.text("Reloaded the Apollo configuration!", (TextColor)NamedTextColor.GREEN));
    }
}

