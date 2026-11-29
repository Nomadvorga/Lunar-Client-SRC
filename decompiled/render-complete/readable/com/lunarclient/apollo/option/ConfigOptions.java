/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.configurate.CommentedConfigurationNode
 */
package com.lunarclient.apollo.option;

import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.Options;
import java.util.Collection;
import org.spongepowered.configurate.CommentedConfigurationNode;

public final class ConfigOptions {
    public static void loadOptions(Options options, CommentedConfigurationNode commentedConfigurationNode, Collection<Option<?, ?, ?>> collection) {
        for (Option<?, ?, ?> option : collection) {
            CommentedConfigurationNode commentedConfigurationNode2 = (CommentedConfigurationNode)commentedConfigurationNode.node((Object[])option.getPath());
            if (commentedConfigurationNode2.virtual()) continue;
            try {
                Object object = commentedConfigurationNode2.get(option.getTypeToken());
                options.set(option, object);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    public static void saveOptions(Options options, CommentedConfigurationNode commentedConfigurationNode, Collection<Option<?, ?, ?>> collection) {
        for (Option<?, ?, ?> option : collection) {
            CommentedConfigurationNode commentedConfigurationNode2 = (CommentedConfigurationNode)commentedConfigurationNode.node((Object[])option.getPath());
            try {
                commentedConfigurationNode2.comment(option.getComment());
                commentedConfigurationNode2.set(option.getTypeToken(), options.get(option));
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    private ConfigOptions() {
        super();
    }
}

