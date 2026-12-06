package dev.lunarmodules.modules.zoom;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import dev.lunarmodules.modules.zoom.CameraInput.Key;

/** C_02707 native registration/rebinding, including Zoom's existing optional key. */
public final class KeyBindingBridge {
    public interface Handle { void setKey(Key key); }
    public interface Registry {
        Handle create(String translatedSettingName, Key constructorDefault, String category, boolean inControls);
        void link(Optional<Handle> handle);
        void refreshKeyTable();
        void refreshConflicts();
    }
    private final Registry registry;
    private final String settingName;
    private final Key constructorDefault;
    private Handle handle;
    private boolean created;
    private String category = "Lunar Client";
    public KeyBindingBridge(Registry registry, String translatedSettingName, Key constructorDefault) {
        this.registry = Objects.requireNonNull(registry);
        settingName = Objects.requireNonNull(translatedSettingName);
        this.constructorDefault = Objects.requireNonNull(constructorDefault);
    }
    /** Call once with the actual bridge$getZoomKey result, including Optional.empty(). */
    public void useExisting(Optional<Handle> existing) {
        handle = Objects.requireNonNull(existing).orElse(null);
        registry.link(existing);
        registry.refreshKeyTable();
    }
    private void applyNative(Key key) {
        if (handle == null) {
            useExisting(Optional.of(Objects.requireNonNull(registry.create(settingName, constructorDefault, category, true))));
            created = true;
        }
        handle.setKey(key);
        registry.refreshKeyTable();
    }
    public boolean update(String text, Consumer<Key> storeDecodedValue) {
        Objects.requireNonNull(storeDecodedValue);
        try {
            Key key = Key.parse(text);
            applyNative(key);
            storeDecodedValue.accept(key);
            registry.refreshConflicts();
            return true;
        } catch (IllegalArgumentException ex) { return false; }
    }
    public Optional<Key> validateAndApply(String text) {
        try {
            Key key = Key.parse(text);
            applyNative(key);
            registry.refreshConflicts();
            return Optional.of(key);
        } catch (IllegalArgumentException ex) { return Optional.empty(); }
    }
    public boolean createdNativeBinding() { return created; }
    public void setCategory(String moduleCategory) { category = moduleCategory == null ? "Lunar Client" : moduleCategory; }
}
