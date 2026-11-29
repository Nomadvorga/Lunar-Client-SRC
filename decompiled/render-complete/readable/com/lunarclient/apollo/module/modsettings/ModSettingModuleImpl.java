/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.modsettings;

import com.google.protobuf.Any;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Value;
import com.lunarclient.apollo.ApolloManager;
import com.lunarclient.apollo.async.Future;
import com.lunarclient.apollo.client.mod.LunarClientMod;
import com.lunarclient.apollo.client.mod.LunarClientModType;
import com.lunarclient.apollo.configurable.v1.ConfigurableSettings;
import com.lunarclient.apollo.configurable.v1.OverrideConfigurableSettingsMessage;
import com.lunarclient.apollo.event.ApolloReceivePacketEvent;
import com.lunarclient.apollo.event.EventBus;
import com.lunarclient.apollo.event.modsetting.ApolloUpdateModOptionEvent;
import com.lunarclient.apollo.modsetting.v1.Mod;
import com.lunarclient.apollo.module.modsetting.InstalledModsRequest;
import com.lunarclient.apollo.module.modsetting.InstalledModsResponse;
import com.lunarclient.apollo.module.modsetting.ModSettingModule;
import com.lunarclient.apollo.network.NetworkOptions;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.StatusOptionsImpl;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.player.ApolloPlayer;
import com.lunarclient.apollo.roundtrip.pagination.ApolloPaginatedResponse;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.jetbrains.annotations.NotNull;

public final class ModSettingModuleImpl
extends ModSettingModule {
    private static final LunarClientModType[] MOD_TYPES = LunarClientModType.values();

    public ModSettingModuleImpl() {
        super();
        this.registerOptions(ApolloManager.getModsManager().getContainer().getModSettingsOptions());
        this.handle(ApolloReceivePacketEvent.class, this::onReceivePacket);
    }

    @Override
    public <T, C extends Option<T, ?, ?>> T getStatus(@NotNull ApolloPlayer apolloPlayer, @NonNull C c) {
        if (c == null) {
            throw new NullPointerException("option is marked non-null but is null");
        }
        return ApolloManager.getModsManager().getPlayerOptions().get(apolloPlayer, c);
    }

    @Override
    public Future<InstalledModsResponse> requestInstalledMods(@NotNull ApolloPlayer apolloPlayer) {
        InstalledModsRequest installedModsRequest = InstalledModsRequest.builder().build();
        com.lunarclient.apollo.modsetting.v1.InstalledModsRequest installedModsRequest2 = com.lunarclient.apollo.modsetting.v1.InstalledModsRequest.newBuilder().setRequestId(ByteString.copyFromUtf8(installedModsRequest.getRequestId().toString())).com_lunarclient_apollo_modsetting_v1_InstalledModsRequest_build();
        return ((AbstractApolloPlayer)apolloPlayer).sendRoundTripPacket(installedModsRequest, installedModsRequest2);
    }

    private void onReceivePacket(ApolloReceivePacketEvent apolloReceivePacketEvent) {
        ApolloPlayer apolloPlayer = apolloReceivePacketEvent.getPlayer();
        Any any = apolloReceivePacketEvent.getPacket();
        if (any.is(OverrideConfigurableSettingsMessage.class) || any.is(ConfigurableSettings.class)) {
            this.handleConfiguration(apolloPlayer, any);
        }
        apolloReceivePacketEvent.unpack(com.lunarclient.apollo.modsetting.v1.InstalledModsResponse.class).ifPresent(installedModsResponse -> {
            List list = installedModsResponse.getModGroupsList().stream().flatMap(modGroup -> modGroup.getModsList().stream().map(mod -> this.fromProtobuf(MOD_TYPES[modGroup.getTypeValue() - 1], (Mod)mod))).collect(Collectors.toList());
            ApolloPaginatedResponse apolloPaginatedResponse = ((InstalledModsResponse.InstalledModsResponseBuilder)((InstalledModsResponse.InstalledModsResponseBuilder)((InstalledModsResponse.InstalledModsResponseBuilder)((InstalledModsResponse.InstalledModsResponseBuilder)InstalledModsResponse.builder().packetId(UUID.fromString(installedModsResponse.getRequestId().toStringUtf8()))).page(installedModsResponse.getPage())).totalPages(installedModsResponse.getTotalPages())).elements(list)).com_lunarclient_apollo_roundtrip_pagination_ApolloPaginatedResponse_build();
            ApolloManager.getRoundtripManager().handleResponse(apolloPaginatedResponse);
        });
    }

    private LunarClientMod fromProtobuf(LunarClientModType lunarClientModType, Mod mod) {
        return LunarClientMod.builder().id(mod.getId()).displayName(mod.getId()).version(mod.getVersion()).type(lunarClientModType).build();
    }

    private void handleConfiguration(ApolloPlayer apolloPlayer, Any any) {
        List<ConfigurableSettings> list;
        try {
            if (any.is(OverrideConfigurableSettingsMessage.class)) {
                OverrideConfigurableSettingsMessage overrideConfigurableSettingsMessage = any.unpack(OverrideConfigurableSettingsMessage.class);
                list = overrideConfigurableSettingsMessage.getConfigurableSettingsList();
            } else {
                list = Collections.singletonList(any.unpack(ConfigurableSettings.class));
            }
        }
        catch (InvalidProtocolBufferException invalidProtocolBufferException) {
            throw new RuntimeException(invalidProtocolBufferException);
        }
        for (ConfigurableSettings configurableSettings : list) {
            if (!configurableSettings.hasApolloModule() || !configurableSettings.getApolloModule().equals(this.getId())) continue;
            this.updateOptions(apolloPlayer, configurableSettings.getPropertiesMap(), true);
        }
    }

    public void updateOptions(ApolloPlayer apolloPlayer, Map<String, Value> map, boolean bl) {
        StatusOptionsImpl statusOptionsImpl = ApolloManager.getModsManager().getPlayerOptions();
        for (Map.Entry<String, Value> entry : map.entrySet()) {
            Option<?, ?, ?> option = statusOptionsImpl.getRegistry().get(entry.getKey());
            if (option == null) continue;
            Object object = NetworkOptions.unwrapValue(entry.getValue(), option.getTypeToken().getType());
            statusOptionsImpl.set(apolloPlayer, option, object);
            if (!bl) continue;
            EventBus.EventResult<ApolloUpdateModOptionEvent> eventResult = EventBus.getBus().post(new ApolloUpdateModOptionEvent(apolloPlayer, option, object));
            for (Throwable throwable : eventResult.getThrowing()) {
                throwable.printStackTrace();
            }
        }
    }

    static {
    }
}

