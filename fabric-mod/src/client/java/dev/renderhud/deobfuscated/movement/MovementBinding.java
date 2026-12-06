package dev.renderhud.deobfuscated.movement;

import dev.lunarmodules.modules.freelook.CameraInput.Key;
import dev.lunarmodules.modules.freelook.KeyBindingBridge;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.slf4j.LoggerFactory;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** One persistent Controls entry, synchronized in both directions with saved options. */
final class MovementBinding implements KeyBindingBridge.Registry {
    private final ModuleBridge owner;
    private final Supplier<Key> get;
    private final Consumer<Key> set;
    private final KeyBindingBridge bridge;
    private KeyBinding binding;
    private boolean updating;

    MovementBinding(ModuleBridge owner, String label, Key constructorDefault, Supplier<Key> get, Consumer<Key> set) {
        this.owner = owner; this.get = get; this.set = set;
        bridge = new KeyBindingBridge(this, label, constructorDefault);
        bridge.setCategory("Lunar Client - Movement");
        apply();
    }

    void apply() {
        MovementKeys.nativeKey(get.get()); // Reject source-only keys before changing any table.
        updating = true;
        try {
            if (!bridge.update(get.get().name(), set)) throw new IllegalArgumentException("Invalid movement binding");
        } finally { updating = false; }
    }

    boolean changed(KeyBinding candidate, InputUtil.Key nativeKey) {
        if (candidate != binding || updating) return false;
        Key decoded = MovementKeys.portable(nativeKey);
        if (decoded == null) {
            updating = true;
            try { binding.setBoundKey(MovementKeys.nativeKey(get.get())); }
            finally { updating = false; }
            LoggerFactory.getLogger("renderhud-movement").warn("{} does not belong to the recovered movement key domain", nativeKey.getTranslationKey());
        } else {
            set.accept(decoded);
            PortableModuleRegistry.instance().save(owner);
        }
        return true;
    }

    @Override public KeyBindingBridge.Handle create(String label, Key defaultKey, String category, boolean inControls) {
        InputUtil.Key nativeKey = MovementKeys.nativeKey(defaultKey);
        binding = KeyBindingHelper.registerKeyBinding(new MovementControlsBinding(label, nativeKey, category));
        return key -> binding.setBoundKey(MovementKeys.nativeKey(key));
    }
    @Override public void link(Optional<KeyBindingBridge.Handle> handle) {
        if (handle.isEmpty()) throw new IllegalArgumentException("Movement requires a native Controls handle");
    }
    @Override public void refreshKeyTable() { KeyBinding.updateKeysByCode(); }
    @Override public void refreshConflicts() {
        // The vanilla Controls list tests KeyBinding.equals against its live allKeys array.
        // Rebuilding the code table also makes the new assignment immediately usable.
        KeyBinding.updateKeysByCode();
    }
}
