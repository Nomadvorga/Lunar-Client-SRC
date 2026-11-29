/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo;

import com.lunarclient.apollo.option.Options;
import com.lunarclient.apollo.stats.ApolloStats;
import java.util.logging.Logger;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface ApolloPlatform {
    public Kind getKind();

    public Platform getPlatform();

    public Options getOptions();

    public String getApolloVersion();

    public Logger getPlatformLogger();

    public ApolloStats getStats();

    public Object getPlugin();

    public static enum Platform {
        BUKKIT,
        FOLIA,
        MINESTOM,
        BUNGEE,
        VELOCITY;


        private Platform() {
        }

        static {
        }
    }

    public static enum Kind {
        SERVER,
        PROXY;


        private Kind() {
        }

        static {
        }
    }
}

