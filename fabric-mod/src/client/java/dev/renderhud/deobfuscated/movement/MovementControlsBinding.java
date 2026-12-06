package dev.renderhud.deobfuscated.movement;

import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;

/** Controls and conflict metadata; portable callbacks own dispatch even when keys overlap. */
public final class MovementControlsBinding extends KeyBinding {
    MovementControlsBinding(String label, InputUtil.Key defaultKey, String category) {
        super(label, defaultKey.getCategory(), defaultKey.getCode(), category);
    }
}
