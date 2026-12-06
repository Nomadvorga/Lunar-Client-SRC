package dev.renderhud.deobfuscated.editor;

import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.hud.AdditionalHudEditorAdapters;
import dev.renderhud.deobfuscated.legacy.LegacyHudEditorAdapters;

/** Built-in typed adapters for owners with public contracts; bridges can override hudEditor(). */
public final class PortableHudEditors {
    private PortableHudEditors() {}

    public static PortableHudEditor forBridge(ModuleBridge bridge) {
        PortableHudEditor editor = LegacyHudEditorAdapters.forBridge(bridge);
        return editor == PortableHudEditor.NONE ? AdditionalHudEditorAdapters.forBridge(bridge) : editor;
    }
}
