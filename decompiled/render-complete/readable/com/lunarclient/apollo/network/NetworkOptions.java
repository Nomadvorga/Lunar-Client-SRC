/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.network;

import com.google.protobuf.ListValue;
import com.google.protobuf.NullValue;
import com.google.protobuf.Value;
import com.lunarclient.apollo.configurable.v1.ConfigurableSettings;
import com.lunarclient.apollo.configurable.v1.OverrideConfigurableSettingsMessage;
import com.lunarclient.apollo.module.ApolloModule;
import com.lunarclient.apollo.option.Option;
import com.lunarclient.apollo.option.Options;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.player.ApolloPlayer;
import io.leangen.geantyref.GenericTypeReflector;
import java.awt.Color;
import java.lang.reflect.AnnotatedParameterizedType;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public final class NetworkOptions {
    public static void sendOption(@Nullable ApolloModule apolloModule, Option<?, ?, ?> option, Value value, Iterable<ApolloPlayer> iterable) {
        if (!option.isNotify()) {
            return;
        }
        OverrideConfigurableSettingsMessage.Builder builder = OverrideConfigurableSettingsMessage.newBuilder();
        ConfigurableSettings.Builder builder2 = NetworkOptions.module(apolloModule);
        builder2.putProperties(option.getKey(), value);
        builder.addConfigurableSettings(builder2.com_lunarclient_apollo_configurable_v1_ConfigurableSettings_build());
        for (ApolloPlayer apolloPlayer : iterable) {
            ((AbstractApolloPlayer)apolloPlayer).sendPacket(builder.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_build());
        }
    }

    public static void sendOptions(Iterable<ApolloModule> iterable, boolean bl, ApolloPlayer ... apolloPlayerArray) {
        for (ApolloPlayer apolloPlayer : apolloPlayerArray) {
            OverrideConfigurableSettingsMessage.Builder builder = OverrideConfigurableSettingsMessage.newBuilder();
            for (ApolloModule apolloModule : iterable) {
                builder.addConfigurableSettings(NetworkOptions.moduleWithOptions(apolloModule, bl).com_lunarclient_apollo_configurable_v1_ConfigurableSettings_build());
            }
            ((AbstractApolloPlayer)apolloPlayer).sendPacket(builder.com_lunarclient_apollo_configurable_v1_OverrideConfigurableSettingsMessage_build());
        }
    }

    public static Value wrapValue(Value.Builder builder, Type type, @Nullable Object object) {
        if (object == null) {
            return builder.setNullValue(NullValue.NULL_VALUE).build();
        }
        Type type2 = GenericTypeReflector.box(type);
        Class<?> clazz = GenericTypeReflector.erase(type2);
        if (clazz.isEnum()) {
            return builder.setStringValue(((Enum)object).name()).build();
        }
        if (Number.class.isAssignableFrom(clazz)) {
            return builder.setNumberValue(((Number)object).doubleValue()).build();
        }
        if (String.class.isAssignableFrom(clazz)) {
            return builder.setStringValue((String)object).build();
        }
        if (Boolean.class.isAssignableFrom(clazz)) {
            return builder.setBoolValue((Boolean)object).build();
        }
        if (List.class.isAssignableFrom(clazz)) {
            AnnotatedType annotatedType = NetworkOptions.elementType(type2);
            ListValue.Builder builder2 = ListValue.newBuilder();
            for (Object e : (List)object) {
                builder2.addValues(NetworkOptions.wrapValue(Value.newBuilder(), annotatedType.getType(), e));
            }
            return builder.setListValue(builder2.build()).build();
        }
        if (Color.class.isAssignableFrom(clazz)) {
            if (object instanceof String) {
                String string = (String)object;
                return builder.setStringValue(string).build();
            }
            if (object instanceof Color) {
                Color color = (Color)object;
                return builder.setStringValue(Integer.toHexString(color.getRGB())).build();
            }
            if (object instanceof Integer) {
                int n = (Integer)object;
                return builder.setStringValue(Integer.toHexString(n)).build();
            }
            throw new RuntimeException("Unable to wrap Color value of type '" + clazz.getSimpleName() + "'!");
        }
        throw new RuntimeException("Unable to wrap value of type '" + clazz.getSimpleName() + "'!");
    }

    @Nullable
    public static Object unwrapValue(Value value, Type type) {
        if (value.hasNullValue()) {
            return null;
        }
        Type type2 = GenericTypeReflector.box(type);
        Class<?> clazz = GenericTypeReflector.erase(type2);
        if (clazz.isEnum() && value.hasStringValue()) {
            return Enum.valueOf(clazz, value.getStringValue());
        }
        if (Number.class.isAssignableFrom(clazz) && value.hasNumberValue()) {
            return value.getNumberValue();
        }
        if (String.class.isAssignableFrom(clazz) && value.hasStringValue()) {
            return value.getStringValue();
        }
        if (Boolean.class.isAssignableFrom(clazz) && value.hasBoolValue()) {
            return value.getBoolValue();
        }
        if (List.class.isAssignableFrom(clazz) && value.hasListValue()) {
            AnnotatedType annotatedType = NetworkOptions.elementType(type2);
            ListValue listValue = value.getListValue();
            ArrayList<Object> arrayList = new ArrayList<Object>(listValue.getValuesCount());
            for (int i = 0; i < listValue.getValuesCount(); ++i) {
                arrayList.add(NetworkOptions.unwrapValue(listValue.getValues(i), annotatedType.getType()));
            }
            return Collections.unmodifiableList(arrayList);
        }
        if (Color.class.isAssignableFrom(clazz) && value.hasStringValue()) {
            return value.getStringValue();
        }
        throw new RuntimeException("Unable to unwrap value of type '" + clazz.getSimpleName() + "'!");
    }

    private static ConfigurableSettings.Builder moduleWithOptions(ApolloModule apolloModule, boolean bl) {
        ConfigurableSettings.Builder builder = NetworkOptions.module(apolloModule);
        Options options = apolloModule.getOptions();
        for (Option option : options) {
            if (!option.isNotify()) continue;
            Value.Builder builder2 = Value.newBuilder();
            Object t2 = options.get(option);
            if (t2 == null && bl) continue;
            Value value = NetworkOptions.wrapValue(builder2, option.getTypeToken().getType(), t2);
            builder.putProperties(option.getKey(), value);
        }
        return builder;
    }

    private static AnnotatedType elementType(Type type) {
        AnnotatedType annotatedType = GenericTypeReflector.annotate(type);
        if (!(annotatedType instanceof AnnotatedParameterizedType)) {
            throw new RuntimeException("Raw types for lists are not supported!");
        }
        return ((AnnotatedParameterizedType)annotatedType).getAnnotatedActualTypeArguments()[0];
    }

    private static ConfigurableSettings.Builder module(@Nullable ApolloModule apolloModule) {
        return ConfigurableSettings.newBuilder().setApolloModule(apolloModule == null ? "apollo" : apolloModule.getId()).setEnable(apolloModule == null || apolloModule.isEnabled());
    }

    private NetworkOptions() {
        super();
    }
}

