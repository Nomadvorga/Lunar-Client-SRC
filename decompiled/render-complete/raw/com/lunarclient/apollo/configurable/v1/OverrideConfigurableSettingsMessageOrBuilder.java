/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.configurable.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.configurable.v1.ConfigurableSettings;
import com.lunarclient.apollo.configurable.v1.ConfigurableSettingsOrBuilder;
import java.util.List;

public interface OverrideConfigurableSettingsMessageOrBuilder
extends MessageOrBuilder {
    public List<ConfigurableSettings> getConfigurableSettingsList();

    public ConfigurableSettings getConfigurableSettings(int var1);

    public int getConfigurableSettingsCount();

    public List<? extends ConfigurableSettingsOrBuilder> getConfigurableSettingsOrBuilderList();

    public ConfigurableSettingsOrBuilder getConfigurableSettingsOrBuilder(int var1);
}

