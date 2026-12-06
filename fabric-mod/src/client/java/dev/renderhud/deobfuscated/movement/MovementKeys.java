package dev.renderhud.deobfuscated.movement;

import dev.lunarmodules.modules.freelook.CameraInput.Key;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/** Explicit translation of the accepted symbolic key domain into GLFW inputs. */
public final class MovementKeys {
    private static final EnumMap<Key, InputUtil.Key> NATIVE = new EnumMap<>(Key.class);
    private static final Map<InputUtil.Key, Key> PORTABLE = new HashMap<>();

    static {
        for (char c = 'A'; c <= 'Z'; c++) map("KEY_" + c, GLFW.GLFW_KEY_A + c - 'A');
        for (int n = 0; n <= 9; n++) {
            map("KEY_" + n, GLFW.GLFW_KEY_0 + n);
            map("KEY_NUMPAD" + n, GLFW.GLFW_KEY_KP_0 + n);
        }
        for (int n = 1; n <= 19; n++) map("KEY_F" + n, GLFW.GLFW_KEY_F1 + n - 1);
        map("KEY_LSHIFT", GLFW.GLFW_KEY_LEFT_SHIFT); map("KEY_RSHIFT", GLFW.GLFW_KEY_RIGHT_SHIFT);
        map("KEY_LCONTROL", GLFW.GLFW_KEY_LEFT_CONTROL); map("KEY_RCONTROL", GLFW.GLFW_KEY_RIGHT_CONTROL);
        map("KEY_LMENU", GLFW.GLFW_KEY_LEFT_ALT); map("KEY_RMENU", GLFW.GLFW_KEY_RIGHT_ALT);
        map("KEY_LWINDOWS", GLFW.GLFW_KEY_LEFT_SUPER); map("KEY_RWINDOWS", GLFW.GLFW_KEY_RIGHT_SUPER);
        // Both source spellings have the same native key, with platform-specific event identity.
        alias(Key.KEY_LCOMMAND, Key.KEY_LWINDOWS); alias(Key.KEY_RCOMMAND, Key.KEY_RWINDOWS);
        if (MinecraftClient.IS_SYSTEM_MAC) {
            PORTABLE.put(NATIVE.get(Key.KEY_LCOMMAND), Key.KEY_LCOMMAND);
            PORTABLE.put(NATIVE.get(Key.KEY_RCOMMAND), Key.KEY_RCOMMAND);
        }
        map("KEY_RETURN", GLFW.GLFW_KEY_ENTER); map("KEY_ESCAPE", GLFW.GLFW_KEY_ESCAPE);
        map("KEY_GRAVE", GLFW.GLFW_KEY_GRAVE_ACCENT); map("KEY_TAB", GLFW.GLFW_KEY_TAB);
        map("KEY_UP", GLFW.GLFW_KEY_UP); map("KEY_DOWN", GLFW.GLFW_KEY_DOWN);
        map("KEY_LEFT", GLFW.GLFW_KEY_LEFT); map("KEY_RIGHT", GLFW.GLFW_KEY_RIGHT);
        map("KEY_BACK", GLFW.GLFW_KEY_BACKSPACE); map("KEY_DELETE", GLFW.GLFW_KEY_DELETE);
        map("KEY_HOME", GLFW.GLFW_KEY_HOME); map("KEY_END", GLFW.GLFW_KEY_END);
        map("KEY_PGUP", GLFW.GLFW_KEY_PAGE_UP); map("KEY_PGDOWN", GLFW.GLFW_KEY_PAGE_DOWN);
        map("KEY_SPACE", GLFW.GLFW_KEY_SPACE); map("KEY_MINUS", GLFW.GLFW_KEY_MINUS);
        map("KEY_EQUALS", GLFW.GLFW_KEY_EQUAL); map("KEY_LBRACKET", GLFW.GLFW_KEY_LEFT_BRACKET);
        map("KEY_RBRACKET", GLFW.GLFW_KEY_RIGHT_BRACKET); map("KEY_SEMICOLON", GLFW.GLFW_KEY_SEMICOLON);
        map("KEY_APOSTROPHE", GLFW.GLFW_KEY_APOSTROPHE); map("KEY_BACKSLASH", GLFW.GLFW_KEY_BACKSLASH);
        map("KEY_COMMA", GLFW.GLFW_KEY_COMMA); map("KEY_PERIOD", GLFW.GLFW_KEY_PERIOD);
        map("KEY_SLASH", GLFW.GLFW_KEY_SLASH); map("KEY_MULTIPLY", GLFW.GLFW_KEY_KP_MULTIPLY);
        map("KEY_SUBTRACT", GLFW.GLFW_KEY_KP_SUBTRACT); map("KEY_ADD", GLFW.GLFW_KEY_KP_ADD);
        map("KEY_DECIMAL", GLFW.GLFW_KEY_KP_DECIMAL); map("KEY_DIVIDE", GLFW.GLFW_KEY_KP_DIVIDE);
        map("KEY_NUMPADEQUALS", GLFW.GLFW_KEY_KP_EQUAL); map("KEY_NUMPADENTER", GLFW.GLFW_KEY_KP_ENTER);
        map("KEY_CAPITAL", GLFW.GLFW_KEY_CAPS_LOCK); map("KEY_NUMLOCK", GLFW.GLFW_KEY_NUM_LOCK);
        map("KEY_SCROLL", GLFW.GLFW_KEY_SCROLL_LOCK); map("KEY_PRINTSC", GLFW.GLFW_KEY_PRINT_SCREEN);
        map("KEY_PAUSE", GLFW.GLFW_KEY_PAUSE); map("KEY_INSERT", GLFW.GLFW_KEY_INSERT);
        NATIVE.put(Key.KEY_NONE, InputUtil.UNKNOWN_KEY);
        PORTABLE.put(InputUtil.UNKNOWN_KEY, Key.KEY_NONE);
        for (int b = 0; b < 16; b++) {
            Key key = Key.fromMouse(b);
            InputUtil.Key nativeKey = InputUtil.Type.MOUSE.createFromCode(b);
            NATIVE.put(key, nativeKey); PORTABLE.put(nativeKey, key);
        }
    }

    private MovementKeys() {}
    private static void map(String key, int code) {
        Key portable = Key.valueOf(key);
        InputUtil.Key nativeKey = InputUtil.Type.KEYSYM.createFromCode(code);
        NATIVE.put(portable, nativeKey); PORTABLE.put(nativeKey, portable);
    }
    private static void alias(Key alias, Key target) { NATIVE.put(alias, NATIVE.get(target)); }
    public static InputUtil.Key nativeKey(Key key) {
        InputUtil.Key result = NATIVE.get(key);
        if (result == null) throw new IllegalArgumentException("No GLFW input for source key " + key);
        return result;
    }
    public static Key portable(InputUtil.Key key) { return PORTABLE.get(key); }
    public static Key keyboard(int key, int scan) { return portable(InputUtil.fromKeyCode(key, scan)); }
    public static boolean down(MinecraftClient client, Key key) {
        InputUtil.Key nativeKey = NATIVE.get(key);
        if (nativeKey == null || key == Key.KEY_NONE || !client.isWindowFocused()) return false;
        if (nativeKey.getCategory() == InputUtil.Type.MOUSE) {
            int button = nativeKey.getCode();
            return button <= GLFW.GLFW_MOUSE_BUTTON_LAST
                    && GLFW.glfwGetMouseButton(client.getWindow().getHandle(), button) == GLFW.GLFW_PRESS;
        }
        return InputUtil.isKeyPressed(client.getWindow().getHandle(), nativeKey.getCode());
    }
    public static Key configuredEvent(Key configured, Key event) {
        // Command/Windows aliases must compare by native identity on either platform.
        return event != null && nativeKey(configured).equals(nativeKey(event)) ? configured : event;
    }
}
