/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.configurate.serialize.TypeSerializer
 */
package com.lunarclient.apollo.option.config;

import com.lunarclient.apollo.option.config.Serializers;
import org.spongepowered.configurate.serialize.TypeSerializer;

public interface Serializer {
    default public <T> void serializer(Class<T> clazz, TypeSerializer<T> typeSerializer) {
        Serializers.register(clazz, typeSerializer);
    }
}

