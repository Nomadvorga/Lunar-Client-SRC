/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.configurate.CommentedConfigurationNode
 *  org.spongepowered.configurate.ConfigurationNode
 *  org.spongepowered.configurate.loader.HeaderMode
 *  org.spongepowered.configurate.yaml.NodeStyle
 *  org.spongepowered.configurate.yaml.YamlConfigurationLoader
 *  org.spongepowered.configurate.yaml.YamlConfigurationLoader$Builder
 */
package com.lunarclient.apollo;

import com.lunarclient.apollo.option.config.Serializers;
import com.lunarclient.apollo.util.ConfigTarget;
import java.nio.file.Path;
import java.util.Collection;
import java.util.EnumMap;
import org.spongepowered.configurate.CommentedConfigurationNode;
import org.spongepowered.configurate.ConfigurationNode;
import org.spongepowered.configurate.loader.HeaderMode;
import org.spongepowered.configurate.yaml.NodeStyle;
import org.spongepowered.configurate.yaml.YamlConfigurationLoader;

public final class ApolloConfig {
    private static final EnumMap<ConfigTarget, ApolloConfig> CONFIGS = new EnumMap(ConfigTarget.class);
    private final YamlConfigurationLoader loader;
    private CommentedConfigurationNode node;

    public static ApolloConfig compute(Path path, ConfigTarget configTarget2) {
        return CONFIGS.computeIfAbsent(configTarget2, configTarget -> new ApolloConfig(path, (ConfigTarget)((Object)configTarget)));
    }

    public static ApolloConfig get(ConfigTarget configTarget) {
        return CONFIGS.get((Object)configTarget);
    }

    public static Collection<ApolloConfig> configs() {
        return CONFIGS.values();
    }

    ApolloConfig(Path path, ConfigTarget configTarget) {
        super();
        this.loader = ((YamlConfigurationLoader.Builder)((YamlConfigurationLoader.Builder)((YamlConfigurationLoader.Builder)YamlConfigurationLoader.builder().nodeStyle(NodeStyle.BLOCK).path(path.resolve(configTarget.getFileName()))).headerMode(HeaderMode.PRESET)).defaultOptions(configurationOptions -> configurationOptions.serializers(builder -> builder.registerAll(Serializers.serializers())).header(configTarget.getHeaderComment()))).build();
    }

    public CommentedConfigurationNode node() {
        if (this.node != null) {
            return this.node;
        }
        this.node = (CommentedConfigurationNode)this.loader.load();
        return this.node;
    }

    public void save() {
        this.loader.save((ConfigurationNode)this.node);
    }

    public void reset() {
        this.node = null;
    }

    static {
    }
}

