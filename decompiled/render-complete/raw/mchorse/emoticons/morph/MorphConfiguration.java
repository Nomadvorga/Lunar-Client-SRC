/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.morph;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Map;
import mchorse.emoticons.morph.Morph;
import mchorse.emoticons.morph.MorphEntry;
import mchorse.emoticons.morph.gson.MorphConfigurationDeserializer;
import mchorse.emoticons.morph.gson.MorphDeserializer;
import mchorse.emoticons.morph.gson.MorphEntryDeserializer;

public record MorphConfiguration(Map<String, MorphEntry> morphs) {
    public static final Gson GSON = new GsonBuilder().registerTypeAdapter((Type)((Object)Morph.class), new MorphDeserializer()).registerTypeAdapter((Type)((Object)MorphEntry.class), new MorphEntryDeserializer()).registerTypeAdapter((Type)((Object)MorphConfiguration.class), new MorphConfigurationDeserializer()).create();

    public MorphConfiguration(Map<String, MorphEntry> map) {
        super();
        this.morphs = map;
    }

    public static MorphConfiguration parse(Reader reader) {
        return GSON.fromJson(reader, MorphConfiguration.class);
    }

    static {
    }
}

