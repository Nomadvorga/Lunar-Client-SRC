package dev.renderhud.deobfuscated.legacy;

import com.google.gson.JsonObject;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;

/** The bean belongs to a live portable owner. Native state never goes in this document. */
abstract class LegacyBridge<T> implements ModuleBridge {
    private final String id;
    private final String sourceId;
    protected final T options;

    LegacyBridge(String id, String sourceId, T options) {
        this.id = id;
        this.sourceId = sourceId;
        this.options = options;
    }

    @Override public final String id() { return id; }
    @Override public final String sourceId() { return sourceId; }
    @Override public final T settings() { return options; }
    @Override public JsonObject save() {
        JsonObject value = PortableSettings.save(options);
        value.addProperty("adapterEnabled", enabled());
        return value;
    }
    @Override public void load(JsonObject value) {
        PortableSettings.load(options, value);
        if (value.has("adapterEnabled")) enabled(value.get("adapterEnabled").getAsBoolean());
        changed();
    }
}
