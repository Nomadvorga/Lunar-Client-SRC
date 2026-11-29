/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.configurable.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Value;
import com.lunarclient.apollo.configurable.v1.ConfigurableSettings;
import java.util.Map;

public interface ConfigurableSettingsOrBuilder
extends MessageOrBuilder {
    public boolean hasLunarClientMod();

    public String getLunarClientMod();

    public ByteString getLunarClientModBytes();

    public boolean hasApolloModule();

    public String getApolloModule();

    public ByteString getApolloModuleBytes();

    public boolean getEnable();

    public int getPropertiesCount();

    public boolean containsProperties(String var1);

    @Deprecated
    public Map<String, Value> getProperties();

    public Map<String, Value> getPropertiesMap();

    public Value getPropertiesOrDefault(String var1, Value var2);

    public Value getPropertiesOrThrow(String var1);

    public ConfigurableSettings.TargetCase getTargetCase();
}

