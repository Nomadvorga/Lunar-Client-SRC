/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  lombok.NonNull
 *  org.spongepowered.configurate.CommentedConfigurationNode
 */
package com.lunarclient.apollo.module;

import com.lunarclient.apollo.ApolloConfig;
import com.lunarclient.apollo.ApolloManager;
import com.lunarclient.apollo.event.EventBus;
import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.module.ApolloModuleManager;
import com.lunarclient.apollo.option.ConfigOptions;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.Options;
import com.lunarclient.apollo.option.OptionsImpl;
import com.lunarclient.apollo.util.ConfigTarget;
import java.lang.reflect.Constructor;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import lombok.Generated;
import lombok.NonNull;
import org.spongepowered.configurate.CommentedConfigurationNode;

public final class ApolloModuleManagerImpl
implements ApolloModuleManager {
    private final Map<Class<? extends ApolloModule>, ApolloModule> modules = new LinkedHashMap<Class<? extends ApolloModule>, ApolloModule>();

    @Override
    public boolean isEnabled(@NonNull Class<? extends ApolloModule> clazz) {
        if (clazz == null) {
            throw new NullPointerException("moduleClass is marked non-null but is null");
        }
        return this.modules.containsKey(clazz);
    }

    @Override
    public <T extends ApolloModule> T getModule(@NonNull Class<T> clazz) {
        if (clazz == null) {
            throw new NullPointerException("moduleClass is marked non-null but is null");
        }
        return (T)this.modules.get(clazz);
    }

    @Override
    public Collection<ApolloModule> getModules() {
        return Collections.unmodifiableCollection(this.modules.values());
    }

    public void enableModules() {
        for (ApolloModule apolloModule : this.modules.values()) {
            List<Option<?, ?, ?>> list = apolloModule.getOptionKeys();
            apolloModule.setOptions(new OptionsImpl(apolloModule, list));
            this.loadConfiguration(apolloModule, list);
            if (apolloModule.isEnabled() || apolloModule.getOptions().get(ApolloModule.ENABLE_OPTION_ON) == Boolean.FALSE) continue;
            EventBus.getBus().register(apolloModule);
            apolloModule.enable();
        }
    }

    public void reloadModules() {
        for (ApolloModule apolloModule : this.modules.values()) {
            List<Option<?, ?, ?>> list = apolloModule.getOptionKeys();
            this.loadConfiguration(apolloModule, list);
            Boolean bl = (Boolean)apolloModule.getOptions().get(ApolloModule.ENABLE_OPTION_ON);
            if (bl == Boolean.valueOf(apolloModule.isEnabled())) continue;
            if (bl == Boolean.TRUE) {
                EventBus.getBus().register(apolloModule);
                apolloModule.enable();
                continue;
            }
            EventBus.getBus().unregister(apolloModule);
            apolloModule.disable();
        }
        this.saveConfiguration();
    }

    public void disableModules() {
        for (ApolloModule apolloModule : this.modules.values()) {
            if (!apolloModule.isEnabled()) continue;
            EventBus.getBus().unregister(apolloModule);
            apolloModule.disable();
        }
    }

    public <T extends ApolloModule> ApolloModuleManagerImpl addModule(@NonNull Class<T> clazz) {
        if (clazz == null) {
            throw new NullPointerException("moduleClass is marked non-null but is null");
        }
        this.modules.computeIfAbsent(clazz, clazz2 -> {
            try {
                Constructor constructor = clazz.getDeclaredConstructor(new Class[0]);
                constructor.setAccessible(true);
                return (ApolloModule)constructor.newInstance(new Object[0]);
            }
            catch (Throwable throwable) {
                throw new RuntimeException(throwable);
            }
        });
        return this;
    }

    public <T extends ApolloModule> ApolloModuleManagerImpl addModule(Class<T> clazz, @NonNull T t2) {
        if (t2 == null) {
            throw new NullPointerException("module is marked non-null but is null");
        }
        this.modules.putIfAbsent(clazz, t2);
        return this;
    }

    public void saveConfiguration() {
        for (ApolloModule apolloModule : this.modules.values()) {
            ConfigTarget configTarget = apolloModule.getConfigTarget();
            ApolloConfig apolloConfig = ApolloConfig.get(configTarget);
            CommentedConfigurationNode commentedConfigurationNode = apolloConfig.node();
            CommentedConfigurationNode commentedConfigurationNode2 = (CommentedConfigurationNode)commentedConfigurationNode.node((Object[])configTarget.getModulesNode());
            CommentedConfigurationNode commentedConfigurationNode3 = (CommentedConfigurationNode)commentedConfigurationNode2.node(new Object[]{apolloModule.getId().toLowerCase(Locale.ROOT)});
            Options options = apolloModule.getOptions();
            ConfigOptions.saveOptions(options, commentedConfigurationNode3, apolloModule.getOptionKeys());
        }
    }

    private void loadConfiguration(ApolloModule apolloModule, List<Option<?, ?, ?>> list) {
        ConfigTarget configTarget = apolloModule.getConfigTarget();
        ApolloConfig apolloConfig = ApolloConfig.compute(ApolloManager.getConfigPath(), configTarget);
        CommentedConfigurationNode commentedConfigurationNode = apolloConfig.node();
        CommentedConfigurationNode commentedConfigurationNode2 = (CommentedConfigurationNode)commentedConfigurationNode.node((Object[])configTarget.getModulesNode());
        CommentedConfigurationNode commentedConfigurationNode3 = (CommentedConfigurationNode)commentedConfigurationNode2.node(new Object[]{apolloModule.getId().toLowerCase(Locale.ROOT)});
        if (commentedConfigurationNode3.virtual()) {
            return;
        }
        Options options = apolloModule.getOptions();
        ConfigOptions.loadOptions(options, commentedConfigurationNode3, list);
    }

    @Generated
    public ApolloModuleManagerImpl() {
        super();
    }
}

