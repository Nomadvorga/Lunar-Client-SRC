package dev.renderhud.deobfuscated.interfacehud;

import dev.renderhud.inventorypack.inventory.InventoryNativeInput;
import net.minecraft.client.util.InputUtil;

final class NativeBindings {
    private NativeBindings() {}
    static boolean matches(String id, int key, int scan, boolean mouse) {
        if (id == null || id.equals("KEY_NONE")) return false;
        if (mouse) return id.equals("KEY_MOUSE" + (key + 1));
        return id.equals(InputUtil.fromKeyCode(key, scan).getTranslationKey()) || id.equals(InventoryNativeInput.key(key).name());
    }
}
