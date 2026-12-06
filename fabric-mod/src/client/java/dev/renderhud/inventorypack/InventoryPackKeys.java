package dev.renderhud.inventorypack;

import dev.lunarmodules.modules.inventorymod.Input;
import dev.lunarmodules.modules.inventorymod.InventoryMod;
import dev.lunarmodules.modules.inventorymod.Options;
import dev.lunarmodules.modules.packorganizer.KeyClashes;
import dev.renderhud.inventorypack.inventory.InventoryNativeInput;
import dev.renderhud.inventorypack.settings.InventorySettingsLabels;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Stable Minecraft binding identities and physical reads shared by both portable key registries. */
public final class InventoryPackKeys implements Input.KeyHost, Input.DispatchHost {
    private final MinecraftClient client;
    private final InventoryNativeInput physical;
    private final InventorySettingsLabels labels = new InventorySettingsLabels();
    private final IdentityHashMap<KeyBinding, NativeBinding> nativeBindings = new IdentityHashMap<>();
    private final IdentityHashMap<KeyBinding, KeyClashes.Binding> packBindings = new IdentityHashMap<>();
    private final Input.KeyClashes inventory;
    private final KeyClashes packs;
    private final List<KeyBinding> previousBindings = new ArrayList<>();
    private final Map<KeyBinding, String> previousCodes = new IdentityHashMap<>();
    private final List<Options.Value<Input.Binding>> portableBindings = new ArrayList<>();
    private final Map<Options.Value<Input.Binding>, Input.Binding> previousPortable = new IdentityHashMap<>();

    InventoryPackKeys(MinecraftClient client) {
        this.client = client;
        physical = new InventoryNativeInput(client, null);
        inventory = new Input.KeyClashes(this);
        packs = new KeyClashes(this::gameSettingsPresent, () -> {
            KeyBinding.updateKeysByCode();
            inventory.refresh();
        });
    }

    public Input.KeyClashes inventoryRegistry() { return inventory; }
    public KeyClashes packRegistry() { return packs; }

    void inventoryOptions(InventoryMod owner) {
        for (Options.Value<Input.Binding> option : List.of(owner.locking.key, owner.binding.key, owner.search.key)) {
            portableBindings.add(option);
            packs.chords.add(new KeyClashes.Binding(KeyClashes.Kind.CHORD, option.id(),
                    () -> labels.setting(option.id()),
                    () -> {
                        Input.Binding binding = option.get();
                        return new KeyClashes.Key(binding.key().name(), binding.shift(), binding.alt(), binding.control());
                    }, () -> true, option::hidden, option::trackKeyConflicts, () -> false, ignored -> {}));
        }
        refresh();
    }

    /** Refresh on user rebinding or a new Fabric binding, without rebuilding owner/trait identities. */
    void tick() {
        if (client.options == null) return;
        KeyBinding[] current = client.options.allKeys;
        boolean changed = current.length != previousBindings.size();
        for (int i = 0; i < current.length && !changed; i++) {
            changed = current[i] != previousBindings.get(i)
                    || !current[i].getBoundKeyTranslationKey().equals(previousCodes.get(current[i]));
        }
        if (!changed) for (Options.Value<Input.Binding> option : portableBindings) {
            if (!option.get().equals(previousPortable.get(option))) { changed = true; break; }
        }
        if (changed) refresh();
    }

    public void refresh() {
        previousBindings.clear();
        previousCodes.clear();
        previousPortable.clear();
        for (Options.Value<Input.Binding> option : portableBindings) previousPortable.put(option, option.get());
        packs.vanilla.clear();
        if (client.options != null) for (KeyBinding key : client.options.allKeys) {
            previousBindings.add(key);
            previousCodes.put(key, key.getBoundKeyTranslationKey());
            NativeBinding nativeKey = nativeBindings.computeIfAbsent(key, NativeBinding::new);
            packs.vanilla.add(packBindings.computeIfAbsent(key, ignored -> new KeyClashes.Binding(
                    KeyClashes.Kind.VANILLA, key.getTranslationKey(), nativeKey::label,
                    () -> new KeyClashes.Key(nativeKey.key().name()), () -> true, () -> false,
                    () -> true, () -> false, ignoredBadges -> {})));
        }
        packs.refresh();
    }

    public boolean clientLoaded() { return client.getWindow() != null; }
    public boolean gameSettingsPresent() { return client.options != null; }
    // The source's C_02239 clash screen has no native equivalent. Any Screen is not that predicate.
    public boolean clashScreenPresent() { return false; }
    public Iterable<? extends Input.NativeKey> bindings() {
        if (client.options == null) return List.of();
        List<NativeBinding> result = new ArrayList<>();
        for (KeyBinding key : client.options.allKeys) result.add(nativeBindings.computeIfAbsent(key, NativeBinding::new));
        return result;
    }
    public Collection<?> replacementBindings() { return List.of(); }
    public boolean clientServicesPresent() { return true; }
    public boolean featureManagerPresent() { return true; }
    public Collection<String> excludedCategories() { return List.of(); }
    public void refreshMappings() { KeyBinding.updateKeysByCode(); }
    public boolean screenPresent() { return client.currentScreen != null; }
    public boolean control() { return physical.control(); }
    public boolean down(Input.Key key) {
        if (client.getWindow() == null) return false;
        return physical.down(key);
    }

    public Set<Input.KeyClash> nativeClashes(KeyBinding key) {
        NativeBinding binding = nativeBindings.get(key);
        return binding == null ? Set.of() : Collections.unmodifiableSet(binding.clashes);
    }

    public static Input.Key fromNative(InputUtil.Key key) {
        if (key.getCategory() == InputUtil.Type.MOUSE) {
            int button = key.getCode();
            return button >= 0 && button < 16 ? Input.Key.fromMouse(button) : Input.Key.KEY_NONE;
        }
        if (key.getCategory() != InputUtil.Type.KEYSYM) return Input.Key.KEY_NONE;
        return InventoryNativeInput.key(key.getCode());
    }

    private final class NativeBinding implements Input.NativeKey {
        private final KeyBinding key;
        private Set<Input.KeyClash> clashes = Set.of();
        private NativeBinding(KeyBinding key) { this.key = key; }
        public Object object() { return key; }
        public String id() { return key.getTranslationKey(); }
        public String label() { return Text.translatable(key.getTranslationKey()).getString(); }
        public Input.Key key() { return fromNative(InputUtil.fromTranslationKey(key.getBoundKeyTranslationKey())); }
        public String category() { return key.getCategory(); }
        public void clashes(Set<Input.KeyClash> members) { clashes = members; }
    }
}
