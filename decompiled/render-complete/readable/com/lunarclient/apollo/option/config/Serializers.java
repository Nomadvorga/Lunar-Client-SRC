/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.spongepowered.configurate.serialize.TypeSerializer
 *  org.spongepowered.configurate.serialize.TypeSerializerCollection
 *  org.spongepowered.configurate.serialize.TypeSerializerCollection$Builder
 */
package com.lunarclient.apollo.option.config;

import lombok.NonNull;
import org.spongepowered.configurate.serialize.TypeSerializer;
import org.spongepowered.configurate.serialize.TypeSerializerCollection;

public final class Serializers {
    private static final TypeSerializerCollection.Builder builder = TypeSerializerCollection.builder();

    public static <T> void register(@NonNull Class<T> clazz, @NonNull TypeSerializer<T> typeSerializer) {
        if (clazz == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (typeSerializer == null) {
            throw new NullPointerException("serializer is marked non-null but is null");
        }
        builder.register(clazz, typeSerializer);
    }

    public static TypeSerializerCollection serializers() {
        return builder.build();
    }

    private Serializers() {
        super();
    }

    static {
    }
}

