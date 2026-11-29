/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.configurate.ConfigurationNode
 *  org.spongepowered.configurate.serialize.TypeSerializer
 */
package com.lunarclient.apollo.option.config;

import com.lunarclient.apollo.option.config.Serializer;
import java.awt.Color;
import java.lang.reflect.Type;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.spongepowered.configurate.ConfigurationNode;
import org.spongepowered.configurate.serialize.TypeSerializer;

public final class CommonSerializers
implements Serializer {
    public CommonSerializers() {
        super();
        this.serializer(Color.class, new ColorSerializer());
    }

    private static final class ColorSerializer
    implements TypeSerializer<Color> {
        private ColorSerializer() {
            super();
        }

        public Color java_awt_Color_deserialize(Type type, ConfigurationNode configurationNode) {
            String string = configurationNode.getString();
            if (string == null || string.isEmpty()) {
                return null;
            }
            String string2 = configurationNode.getString();
            if (string2.startsWith("#")) {
                string2 = string2.substring(1);
            }
            if (string2.length() == 6) {
                return new Color(Integer.parseInt(string2, 16));
            }
            if (string2.length() == 8) {
                long l = Long.parseLong(string2, 16);
                int n = (int)(l >> 24 & 0xFFL);
                int n2 = (int)(l >> 16 & 0xFFL);
                int n3 = (int)(l >> 8 & 0xFFL);
                int n4 = (int)(l & 0xFFL);
                return new Color(n2, n3, n4, n);
            }
            throw new NumberFormatException("Invalid color string length: " + string2);
        }

        public void serialize(Type type, @Nullable Color color, ConfigurationNode configurationNode) {
            if (color == null) {
                configurationNode.set(null);
                return;
            }
            configurationNode.set((Object)String.format("#%08X", color.getRGB()));
        }

        public void serialize(Type type, @Nullable Object object, ConfigurationNode configurationNode) {
            this.serialize(type, (Color)object, configurationNode);
        }

        public Object java_lang_Object_deserialize(Type type, ConfigurationNode configurationNode) {
            return this.java_awt_Color_deserialize(type, configurationNode);
        }
    }
}

