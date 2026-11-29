/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.ApolloConfig;
import com.lunarclient.apollo.ApolloPlatform;
import com.lunarclient.apollo.api.ApolloHttpManager;
import com.lunarclient.apollo.mods.ApolloModsManager;
import com.lunarclient.apollo.module.ApolloModuleManagerImpl;
import com.lunarclient.apollo.network.ApolloNetworkManager;
import com.lunarclient.apollo.option.ConfigOptions;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.Options;
import com.lunarclient.apollo.option.config.CommonSerializers;
import com.lunarclient.apollo.player.ApolloPlayerManagerImpl;
import com.lunarclient.apollo.roundtrip.ApolloRoundtripManager;
import com.lunarclient.apollo.stats.ApolloStatsManager;
import com.lunarclient.apollo.stats.metadata.ApolloMetadataManager;
import com.lunarclient.apollo.util.ConfigTarget;
import com.lunarclient.apollo.version.ApolloVersionManager;
import com.lunarclient.apollo.world.ApolloWorldManagerImpl;
import java.nio.file.Path;
import java.util.Collection;
import lombok.Generated;

public final class ApolloManager {
    public static final String PLUGIN_MESSAGE_CHANNEL = "lunar:apollo";
    public static final String PLUGIN_ROOT_MODULE = "apollo";
    public static final Gson GSON = new GsonBuilder().create();
    private static ApolloPlatform platform;
    private static ApolloRoundtripManager roundtripManager;
    private static ApolloHttpManager httpManager;
    private static ApolloNetworkManager networkManager;
    private static ApolloVersionManager versionManager;
    private static ApolloStatsManager statsManager;
    private static ApolloModsManager modsManager;
    private static ApolloMetadataManager metadataManager;
    private static Path configPath;
    private static boolean bootstrapped;

    public static void bootstrap(ApolloPlatform apolloPlatform) {
        if (bootstrapped) {
            throw new IllegalStateException("Cannot bootstrap Apollo more than once!");
        }
        try {
            Apollo.initialize(apolloPlatform, new ApolloModuleManagerImpl(), new ApolloWorldManagerImpl(), new ApolloPlayerManagerImpl());
            roundtripManager = new ApolloRoundtripManager();
            httpManager = new ApolloHttpManager();
            networkManager = new ApolloNetworkManager();
            versionManager = new ApolloVersionManager();
            statsManager = new ApolloStatsManager();
            modsManager = new ApolloModsManager();
            new CommonSerializers();
            platform = apolloPlatform;
        }
        catch (Throwable throwable) {
            throw new RuntimeException("Unable to bootstrap Apollo!", throwable);
        }
        bootstrapped = true;
    }

    public static void registerOptions(Option<?, ?, ?> ... optionArray) {
        Options options = Apollo.getPlatform().getOptions();
        for (Option<?, ?, ?> option : optionArray) {
            options.register(option);
        }
    }

    public static void setConfigPath(Path path) {
        configPath = path;
    }

    public static void loadConfiguration() {
        ApolloConfig apolloConfig2;
        for (ApolloConfig apolloConfig2 : ApolloConfig.configs()) {
            apolloConfig2.reset();
        }
        Collection<Option<?, ?, ?>> collection = Apollo.getPlatform().getOptions().getRegistry().values();
        apolloConfig2 = ApolloConfig.compute(configPath, ConfigTarget.GENERAL_SETTINGS);
        ConfigOptions.loadOptions(platform.getOptions(), apolloConfig2.node(), collection);
    }

    public static void saveConfiguration() {
        Collection<Option<?, ?, ?>> collection = Apollo.getPlatform().getOptions().getRegistry().values();
        ApolloConfig apolloConfig = ApolloConfig.compute(configPath, ConfigTarget.GENERAL_SETTINGS);
        ConfigOptions.saveOptions(platform.getOptions(), apolloConfig.node(), collection);
        ((ApolloModuleManagerImpl)Apollo.getModuleManager()).saveConfiguration();
        for (ApolloConfig apolloConfig2 : ApolloConfig.configs()) {
            apolloConfig2.save();
        }
    }

    private ApolloManager() {
        super();
    }

    @Generated
    public static ApolloRoundtripManager getRoundtripManager() {
        return roundtripManager;
    }

    @Generated
    public static ApolloHttpManager getHttpManager() {
        return httpManager;
    }

    @Generated
    public static ApolloNetworkManager getNetworkManager() {
        return networkManager;
    }

    @Generated
    public static ApolloVersionManager getVersionManager() {
        return versionManager;
    }

    @Generated
    public static ApolloStatsManager getStatsManager() {
        return statsManager;
    }

    @Generated
    public static ApolloModsManager getModsManager() {
        return modsManager;
    }

    @Generated
    public static ApolloMetadataManager getMetadataManager() {
        return metadataManager;
    }

    @Generated
    public static void setMetadataManager(ApolloMetadataManager apolloMetadataManager) {
        metadataManager = apolloMetadataManager;
    }

    @Generated
    public static Path getConfigPath() {
        return configPath;
    }

    static {
        bootstrapped = false;
    }
}

