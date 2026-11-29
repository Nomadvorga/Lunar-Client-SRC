/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.chat;

import com.lunarclient.apollo.chat.v1.DisplayLiveChatMessageMessage;
import com.lunarclient.apollo.chat.v1.RemoveLiveChatMessageMessage;
import com.lunarclient.apollo.common.ApolloComponent;
import com.lunarclient.apollo.module.chat.ChatModule;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import lombok.NonNull;
import net.kyori.adventure.text.Component;

public final class ChatModuleImpl
extends ChatModule {
    public ChatModuleImpl() {
        super();
    }

    @Override
    public void displayLiveChatMessage(@NonNull Recipients recipients2, @NonNull Component component, int n) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (component == null) {
            throw new NullPointerException("text is marked non-null but is null");
        }
        DisplayLiveChatMessageMessage displayLiveChatMessageMessage = DisplayLiveChatMessageMessage.newBuilder().setAdventureJsonLines(ApolloComponent.toJson(component)).setMessageId(n).com_lunarclient_apollo_chat_v1_DisplayLiveChatMessageMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(displayLiveChatMessageMessage));
    }

    @Override
    public void removeLiveChatMessage(@NonNull Recipients recipients2, int n) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        RemoveLiveChatMessageMessage removeLiveChatMessageMessage = RemoveLiveChatMessageMessage.newBuilder().setMessageId(n).com_lunarclient_apollo_chat_v1_RemoveLiveChatMessageMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(removeLiveChatMessageMessage));
    }
}

