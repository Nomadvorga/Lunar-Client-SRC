/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.module.chat;

import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.module.ModuleDefinition;
import com.lunarclient.apollo.recipients.Recipients;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.ApiStatus;

@ModuleDefinition(id="chat", name="Chat")
@ApiStatus.NonExtendable
public abstract class ChatModule
extends ApolloModule {
    public ChatModule() {
        super();
    }

    public abstract void displayLiveChatMessage(Recipients var1, Component var2, int var3);

    public abstract void removeLiveChatMessage(Recipients var1, int var2);
}

