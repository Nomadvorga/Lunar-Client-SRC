/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.module.packetenrichment;

import com.lunarclient.apollo.event.ApolloReceivePacketEvent;
import com.lunarclient.apollo.event.EventBus;
import com.lunarclient.apollo.event.packetenrichment.chat.ApolloPlayerChatCloseEvent;
import com.lunarclient.apollo.event.packetenrichment.chat.ApolloPlayerChatOpenEvent;
import com.lunarclient.apollo.event.packetenrichment.melee.ApolloPlayerAttackEvent;
import com.lunarclient.apollo.event.packetenrichment.world.ApolloPlayerUseItemBucketEvent;
import com.lunarclient.apollo.event.packetenrichment.world.ApolloPlayerUseItemEvent;
import com.lunarclient.apollo.module.packetenrichment.PacketEnrichmentModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.option.Options;
import com.lunarclient.apollo.packetenrichment.v1.PlayerAttackMessage;
import com.lunarclient.apollo.packetenrichment.v1.PlayerChatCloseMessage;
import com.lunarclient.apollo.packetenrichment.v1.PlayerChatOpenMessage;
import com.lunarclient.apollo.packetenrichment.v1.PlayerUseItemBucketMessage;
import com.lunarclient.apollo.packetenrichment.v1.PlayerUseItemMessage;

public final class PacketEnrichmentImpl
extends PacketEnrichmentModule {
    public PacketEnrichmentImpl() {
        super();
        this.handle(ApolloReceivePacketEvent.class, this::onReceivePacket);
    }

    private void onReceivePacket(ApolloReceivePacketEvent apolloReceivePacketEvent) {
        Options options = this.getOptions();
        if (((Boolean)options.get(PacketEnrichmentModule.PLAYER_ATTACK_EVENT)).booleanValue()) {
            apolloReceivePacketEvent.unpack(PlayerAttackMessage.class).ifPresent(playerAttackMessage -> {
                ApolloPlayerAttackEvent apolloPlayerAttackEvent = new ApolloPlayerAttackEvent(apolloReceivePacketEvent.getPlayer(), NetworkTypes.fromProtobuf(playerAttackMessage.getPacketInfo().getInstantiationTime()), NetworkTypes.fromProtobuf(playerAttackMessage.getTargetInfo()), NetworkTypes.fromProtobuf(playerAttackMessage.getAttackerInfo()), playerAttackMessage.getDistance());
                EventBus.EventResult<ApolloPlayerAttackEvent> eventResult = EventBus.getBus().post(apolloPlayerAttackEvent);
                for (Throwable throwable : eventResult.getThrowing()) {
                    throwable.printStackTrace();
                }
            });
        }
        if (((Boolean)options.get(PacketEnrichmentModule.PLAYER_CHAT_OPEN_EVENT)).booleanValue()) {
            apolloReceivePacketEvent.unpack(PlayerChatOpenMessage.class).ifPresent(playerChatOpenMessage -> {
                ApolloPlayerChatOpenEvent apolloPlayerChatOpenEvent = new ApolloPlayerChatOpenEvent(apolloReceivePacketEvent.getPlayer(), NetworkTypes.fromProtobuf(playerChatOpenMessage.getPacketInfo().getInstantiationTime()), NetworkTypes.fromProtobuf(playerChatOpenMessage.getPlayerInfo()));
                EventBus.EventResult<ApolloPlayerChatOpenEvent> eventResult = EventBus.getBus().post(apolloPlayerChatOpenEvent);
                for (Throwable throwable : eventResult.getThrowing()) {
                    throwable.printStackTrace();
                }
            });
        }
        if (((Boolean)options.get(PacketEnrichmentModule.PLAYER_CHAT_CLOSE_EVENT)).booleanValue()) {
            apolloReceivePacketEvent.unpack(PlayerChatCloseMessage.class).ifPresent(playerChatCloseMessage -> {
                ApolloPlayerChatCloseEvent apolloPlayerChatCloseEvent = new ApolloPlayerChatCloseEvent(apolloReceivePacketEvent.getPlayer(), NetworkTypes.fromProtobuf(playerChatCloseMessage.getPacketInfo().getInstantiationTime()), NetworkTypes.fromProtobuf(playerChatCloseMessage.getPlayerInfo()));
                EventBus.EventResult<ApolloPlayerChatCloseEvent> eventResult = EventBus.getBus().post(apolloPlayerChatCloseEvent);
                for (Throwable throwable : eventResult.getThrowing()) {
                    throwable.printStackTrace();
                }
            });
        }
        if (((Boolean)options.get(PacketEnrichmentModule.PLAYER_USE_ITEM_EVENT)).booleanValue()) {
            apolloReceivePacketEvent.unpack(PlayerUseItemMessage.class).ifPresent(playerUseItemMessage -> {
                ApolloPlayerUseItemEvent apolloPlayerUseItemEvent = new ApolloPlayerUseItemEvent(apolloReceivePacketEvent.getPlayer(), NetworkTypes.fromProtobuf(playerUseItemMessage.getPacketInfo().getInstantiationTime()), NetworkTypes.fromProtobuf(playerUseItemMessage.getPlayerInfo()), playerUseItemMessage.getMainHand());
                EventBus.EventResult<ApolloPlayerUseItemEvent> eventResult = EventBus.getBus().post(apolloPlayerUseItemEvent);
                for (Throwable throwable : eventResult.getThrowing()) {
                    throwable.printStackTrace();
                }
            });
        }
        if (((Boolean)options.get(PacketEnrichmentModule.PLAYER_USE_ITEM_BUCKET_EVENT)).booleanValue()) {
            apolloReceivePacketEvent.unpack(PlayerUseItemBucketMessage.class).ifPresent(playerUseItemBucketMessage -> {
                ApolloPlayerUseItemBucketEvent apolloPlayerUseItemBucketEvent = new ApolloPlayerUseItemBucketEvent(apolloReceivePacketEvent.getPlayer(), NetworkTypes.fromProtobuf(playerUseItemBucketMessage.getPacketInfo().getInstantiationTime()), NetworkTypes.fromProtobuf(playerUseItemBucketMessage.getPlayerInfo()), NetworkTypes.fromProtobuf(playerUseItemBucketMessage.getRayTraceResult()));
                EventBus.EventResult<ApolloPlayerUseItemBucketEvent> eventResult = EventBus.getBus().post(apolloPlayerUseItemBucketEvent);
                for (Throwable throwable : eventResult.getThrowing()) {
                    throwable.printStackTrace();
                }
            });
        }
    }
}

