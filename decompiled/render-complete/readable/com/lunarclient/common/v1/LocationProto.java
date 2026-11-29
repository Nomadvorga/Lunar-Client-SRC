/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.common.v1.ColorProto;
import com.lunarclient.common.v1.ModpackProto;
import com.lunarclient.common.v1.UuidProto;
import com.lunarclient.common.v1.VersionProto;

public final class LocationProto {
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_ServerRichStatus_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_ServerRichStatus_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_PublicServerColors_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_PublicServerColors_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_PublicServerVersions_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_PublicServerVersions_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_PublicServer_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_PublicServer_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_PrivateServer_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_PrivateServer_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_LocalServer_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_LocalServer_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_SinglePlayer_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_SinglePlayer_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_MinecraftRealms_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_MinecraftRealms_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_InMenus_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_InMenus_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_InLauncher_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_InLauncher_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_HostedWorld_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_HostedWorld_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_ReplayWorld_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_ReplayWorld_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_RewindWorld_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_RewindWorld_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_InGame_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_InGame_fieldAccessorTable;
    final static Descriptors.Descriptor internal_static_lunarclient_common_v1_Location_descriptor;
    final static GeneratedMessageV3.FieldAccessorTable internal_static_lunarclient_common_v1_Location_fieldAccessorTable;
    static private Descriptors.FileDescriptor descriptor;

    private LocationProto() {
        super();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        LocationProto.registerAllExtensions((ExtensionRegistryLite)extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] stringArray = new String[]{"\n$lunarclient/common/v1/location.proto\u0012\u0015lunarclient.common.v1\u001a!lunarclient/common/v1/color.proto\u001a#lunarclient/common/v1/modpack.proto\u001a lunarclient/common/v1/uuid.proto\u001a#lunarclient/common/v1/version.proto\"\u00c4\u0003\n\u0010ServerRichStatus\u0012F\n\u0006source\u0018\b \u0001(\u000e2..lunarclient.common.v1.ServerRichStatus.SourceR\u0006source\u0012\u001b\n\tgame_name\u0018\u0001 \u0001(\tR\bgameName\u0012*\n\u0011game_variant_name\u0018\t \u0001(\tR\u000fgameVariantName\u0012\u001d\n\ngame_state\u0018\u0002 \u0001(\tR\tgameState\u0012!\n\fplayer_state\u0018\u0003 \u0001(\tR\u000bplayerState\u0012\u0019\n\bmap_name\u0018\u0004 \u0001(\tR\u0007mapName\u0012\u001d\n\nsub_server\u0018\u0005 \u0001(\tR\tsubServer\u0012*\n\u0011team_current_size\u0018\u0006 \u0001(\u0005R\u000fteamCurrentSize\u0012\"\n\rteam_max_size\u0018\u0007 \u0001(\u0005R\u000bteamMaxSize\"S\n\u0006Source\u0012\u0016\n\u0012SOURCE_UNSPECIFIED\u0010\u0000\u0012\u0011\n\rSOURCE_APOLLO\u0010\u0001\u0012\u001e\n\u001aSOURCE_LUNAR_CLIENT_PARSED\u0010\u0002\"\u0088\u0001\n\u0012PublicServerColors\u00126\n\u0007primary\u0018\u0001 \u0001(\u000b2\u001c.lunarclient.common.v1.ColorR\u0007primary\u0012:\n\tsecondary\u0018\u0002 \u0001(\u000b2\u001c.lunarclient.common.v1.ColorR\tsecondary\"\u00a8\u0001\n\u0014PublicServerVersions\u0012E\n\tsupported\u0018\u0001 \u0003(\u000b2'.lunarclient.common.v1.MinecraftVersionR\tsupported\u0012I\n\u000brecommended\u0018\u0002 \u0001(\u000b2'.lunarclient.common.v1.MinecraftVersionR\u000brecommended\"\u00b3\u0003\n\fPublicServer\u0012,\n\u0012server_mappings_id\u0018\u0001 \u0001(\tR\u0010serverMappingsId\u0012\u0012\n\u0004name\u0018\u0002 \u0001(\tR\u0004name\u0012\u0019\n\blogo_url\u0018\b \u0001(\tR\u0007logoUrl\u0012'\n\u000fprimary_address\u0018\u0003 \u0001(\tR\u000eprimaryAddress\u0012A\n\u0006colors\u0018\u0004 \u0001(\u000b2).lunarclient.common.v1.PublicServerColorsR\u0006colors\u0012G\n\bversions\u0018\u0005 \u0001(\u000b2+.lunarclient.common.v1.PublicServerVersionsR\bversions\u0012G\n\u001esupports_discord_rich_presence\u0018\u0006 \u0001(\bB\u0002\u0018\u0001R\u001bsupportsDiscordRichPresence\u0012H\n\u000brich_status\u0018\u0007 \u0001(\u000b2'.lunarclient.common.v1.ServerRichStatusR\nrichStatus\"\u000f\n\rPrivateServer\"W\n\u000bLocalServer\u0012H\n\u000brich_status\u0018\u0001 \u0001(\u000b2'.lunarclient.common.v1.ServerRichStatusR\nrichStatus\"\u000e\n\fSinglePlayer\"\u0011\n\u000fMinecraftRealms\"\t\n\u0007InMenus\"\f\n\nInLauncher\"T\n\u000bHostedWorld\u0012E\n\nworld_host\u0018\u0001 \u0001(\u000b2&.lunarclient.common.v1.UuidAndUsernameR\tworldHost\"\r\n\u000bReplayWorld\"\r\n\u000bRewindWorld\"\u00bd\u0001\n\u0006InGame\u0012T\n\u0011minecraft_version\u0018\u0001 \u0001(\u000b2'.lunarclient.common.v1.MinecraftVersionR\u0010minecraftVersion\u0012>\n\u0007modpack\u0018\u0002 \u0001(\u000b2$.lunarclient.common.v1.PlayerModpackR\u0007modpack\u0012\u001d\n\nis_badlion\u0018\u0003 \u0001(\bR\tisBadlion\"\u00b3\u0006\n\bLocation\u0012J\n\rpublic_server\u0018\u0001 \u0001(\u000b2#.lunarclient.common.v1.PublicServerH\u0000R\fpublicServer\u0012M\n\u000eprivate_server\u0018\u0002 \u0001(\u000b2$.lunarclient.common.v1.PrivateServerH\u0000R\rprivateServer\u0012G\n\flocal_server\u0018\u0003 \u0001(\u000b2\".lunarclient.common.v1.LocalServerH\u0000R\u000blocalServer\u0012J\n\rsingle_player\u0018\u0004 \u0001(\u000b2#.lunarclient.common.v1.SinglePlayerH\u0000R\fsinglePlayer\u0012S\n\u0010minecraft_realms\u0018\u0005 \u0001(\u000b2&.lunarclient.common.v1.MinecraftRealmsH\u0000R\u000fminecraftRealms\u0012;\n\bin_menus\u0018\u0006 \u0001(\u000b2\u001e.lunarclient.common.v1.InMenusH\u0000R\u0007inMenus\u0012D\n\u000bin_launcher\u0018\u0007 \u0001(\u000b2!.lunarclient.common.v1.InLauncherH\u0000R\ninLauncher\u0012G\n\fhosted_world\u0018\b \u0001(\u000b2\".lunarclient.common.v1.HostedWorldH\u0000R\u000bhostedWorld\u0012G\n\freplay_world\u0018\t \u0001(\u000b2\".lunarclient.common.v1.ReplayWorldH\u0000R\u000breplayWorld\u00128\n\u0007in_game\u0018\n \u0001(\u000b2\u001d.lunarclient.common.v1.InGameH\u0000R\u0006inGame\u0012G\n\frewind_world\u0018\u000b \u0001(\u000b2\".lunarclient.common.v1.RewindWorldH\u0000R\u000brewindWorldB\n\n\blocationB\u00a0\u0001\n\u0019com.lunarclient.common.v1B\rLocationProtoP\u0001\u00a2\u0002\u0003LCX\u00aa\u0002\u0015Lunarclient.Common.V1\u00ca\u0002\u0015Lunarclient\\Common\\V1\u00e2\u0002!Lunarclient\\Common\\V1\\GPBMetadata\u00ea\u0002\u0017Lunarclient::Common::V1b\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(stringArray, new Descriptors.FileDescriptor[]{ColorProto.getDescriptor(), ModpackProto.getDescriptor(), UuidProto.getDescriptor(), VersionProto.getDescriptor()});
        internal_static_lunarclient_common_v1_ServerRichStatus_descriptor = LocationProto.getDescriptor().getMessageTypes().get(0);
        internal_static_lunarclient_common_v1_ServerRichStatus_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_ServerRichStatus_descriptor, new String[]{"Source", "GameName", "GameVariantName", "GameState", "PlayerState", "MapName", "SubServer", "TeamCurrentSize", "TeamMaxSize"});
        internal_static_lunarclient_common_v1_PublicServerColors_descriptor = LocationProto.getDescriptor().getMessageTypes().get(1);
        internal_static_lunarclient_common_v1_PublicServerColors_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_PublicServerColors_descriptor, new String[]{"Primary", "Secondary"});
        internal_static_lunarclient_common_v1_PublicServerVersions_descriptor = LocationProto.getDescriptor().getMessageTypes().get(2);
        internal_static_lunarclient_common_v1_PublicServerVersions_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_PublicServerVersions_descriptor, new String[]{"Supported", "Recommended"});
        internal_static_lunarclient_common_v1_PublicServer_descriptor = LocationProto.getDescriptor().getMessageTypes().get(3);
        internal_static_lunarclient_common_v1_PublicServer_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_PublicServer_descriptor, new String[]{"ServerMappingsId", "Name", "LogoUrl", "PrimaryAddress", "Colors", "Versions", "SupportsDiscordRichPresence", "RichStatus"});
        internal_static_lunarclient_common_v1_PrivateServer_descriptor = LocationProto.getDescriptor().getMessageTypes().get(4);
        internal_static_lunarclient_common_v1_PrivateServer_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_PrivateServer_descriptor, new String[0]);
        internal_static_lunarclient_common_v1_LocalServer_descriptor = LocationProto.getDescriptor().getMessageTypes().get(5);
        internal_static_lunarclient_common_v1_LocalServer_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_LocalServer_descriptor, new String[]{"RichStatus"});
        internal_static_lunarclient_common_v1_SinglePlayer_descriptor = LocationProto.getDescriptor().getMessageTypes().get(6);
        internal_static_lunarclient_common_v1_SinglePlayer_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_SinglePlayer_descriptor, new String[0]);
        internal_static_lunarclient_common_v1_MinecraftRealms_descriptor = LocationProto.getDescriptor().getMessageTypes().get(7);
        internal_static_lunarclient_common_v1_MinecraftRealms_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_MinecraftRealms_descriptor, new String[0]);
        internal_static_lunarclient_common_v1_InMenus_descriptor = LocationProto.getDescriptor().getMessageTypes().get(8);
        internal_static_lunarclient_common_v1_InMenus_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_InMenus_descriptor, new String[0]);
        internal_static_lunarclient_common_v1_InLauncher_descriptor = LocationProto.getDescriptor().getMessageTypes().get(9);
        internal_static_lunarclient_common_v1_InLauncher_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_InLauncher_descriptor, new String[0]);
        internal_static_lunarclient_common_v1_HostedWorld_descriptor = LocationProto.getDescriptor().getMessageTypes().get(10);
        internal_static_lunarclient_common_v1_HostedWorld_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_HostedWorld_descriptor, new String[]{"WorldHost"});
        internal_static_lunarclient_common_v1_ReplayWorld_descriptor = LocationProto.getDescriptor().getMessageTypes().get(11);
        internal_static_lunarclient_common_v1_ReplayWorld_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_ReplayWorld_descriptor, new String[0]);
        internal_static_lunarclient_common_v1_RewindWorld_descriptor = LocationProto.getDescriptor().getMessageTypes().get(12);
        internal_static_lunarclient_common_v1_RewindWorld_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_RewindWorld_descriptor, new String[0]);
        internal_static_lunarclient_common_v1_InGame_descriptor = LocationProto.getDescriptor().getMessageTypes().get(13);
        internal_static_lunarclient_common_v1_InGame_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_InGame_descriptor, new String[]{"MinecraftVersion", "Modpack", "IsBadlion"});
        internal_static_lunarclient_common_v1_Location_descriptor = LocationProto.getDescriptor().getMessageTypes().get(14);
        internal_static_lunarclient_common_v1_Location_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_lunarclient_common_v1_Location_descriptor, new String[]{"PublicServer", "PrivateServer", "LocalServer", "SinglePlayer", "MinecraftRealms", "InMenus", "InLauncher", "HostedWorld", "ReplayWorld", "InGame", "RewindWorld", "Location"});
        ColorProto.getDescriptor();
        ModpackProto.getDescriptor();
        UuidProto.getDescriptor();
        VersionProto.getDescriptor();
    }
}

