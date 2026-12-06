package dev.renderhud.inventorypack.inventory;

import dev.lunarmodules.modules.inventorymod.Input;
import dev.lunarmodules.modules.inventorymod.InventorySearch;
import dev.renderhud.inventorypack.inventory.mixin.TextFieldWidgetAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/** GLFW observations and vanilla's text editing primitive, with portable paint. */
public final class InventoryNativeInput implements Input.DispatchHost, InventorySearch.NativeInput {
    private static final EnumMap<Input.Key, Integer> TO_NATIVE = new EnumMap<>(Input.Key.class);
    private static final Map<Integer, Input.Key> FROM_NATIVE = new HashMap<>();
    private final MinecraftClient client;
    private final Object screen;

    static {
        for (char letter = 'A'; letter <= 'Z'; letter++) map("KEY_" + letter, GLFW.GLFW_KEY_A + letter - 'A');
        for (int i = 0; i <= 9; i++) map("KEY_" + i, GLFW.GLFW_KEY_0 + i);
        for (int i = 1; i <= 19; i++) map("KEY_F" + i, GLFW.GLFW_KEY_F1 + i - 1);
        for (int i = 0; i <= 9; i++) map("KEY_NUMPAD" + i, GLFW.GLFW_KEY_KP_0 + i);
        map("KEY_LSHIFT", GLFW.GLFW_KEY_LEFT_SHIFT); map("KEY_RSHIFT", GLFW.GLFW_KEY_RIGHT_SHIFT);
        map("KEY_LCONTROL", GLFW.GLFW_KEY_LEFT_CONTROL); map("KEY_RCONTROL", GLFW.GLFW_KEY_RIGHT_CONTROL);
        map("KEY_LMENU", GLFW.GLFW_KEY_LEFT_ALT); map("KEY_RMENU", GLFW.GLFW_KEY_RIGHT_ALT);
        boolean mac = System.getProperty("os.name", "").toLowerCase(java.util.Locale.ROOT).contains("mac");
        map(mac ? "KEY_LCOMMAND" : "KEY_LWINDOWS", GLFW.GLFW_KEY_LEFT_SUPER);
        map(mac ? "KEY_RCOMMAND" : "KEY_RWINDOWS", GLFW.GLFW_KEY_RIGHT_SUPER);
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
    }

    public InventoryNativeInput(MinecraftClient client, Object screen) {
        this.client = client;
        this.screen = screen;
    }

    private static void map(String key, int nativeKey) {
        Input.Key portable = Input.Key.valueOf(key);
        TO_NATIVE.put(portable, nativeKey);
        FROM_NATIVE.put(nativeKey, portable);
    }

    public static Input.Key key(int nativeKey) { return FROM_NATIVE.getOrDefault(nativeKey, Input.Key.KEY_NONE); }
    public static int modifiers(int nativeMask) {
        return ((nativeMask & GLFW.GLFW_MOD_SHIFT) != 0 ? 1 : 0)
                | ((nativeMask & GLFW.GLFW_MOD_CONTROL) != 0 ? 2 : 0)
                | ((nativeMask & GLFW.GLFW_MOD_ALT) != 0 ? 4 : 0);
    }

    @Override public boolean down(Input.Key key) {
        if (key.name().startsWith("KEY_MOUSE")) {
            int button = Integer.parseInt(key.name().substring("KEY_MOUSE".length())) - 1;
            return button <= GLFW.GLFW_MOUSE_BUTTON_LAST && mouseButtonDown(button);
        }
        Integer code = TO_NATIVE.get(key);
        return code != null && InputUtil.isKeyPressed(client.getWindow().getHandle(), code);
    }
    @Override public boolean control() { return Screen.hasControlDown(); }
    @Override public boolean screenPresent() { return client.currentScreen != null; }
    @Override public boolean mouseButtonDown(int button) {
        return GLFW.glfwGetMouseButton(client.getWindow().getHandle(), button) == GLFW.GLFW_PRESS;
    }
    @Override public boolean shiftDown() { return Screen.hasShiftDown(); }
    @Override public long systemTime() { return net.minecraft.util.Util.getMeasuringTimeMs(); }
    @Override public Object currentScreen() { return screen == null ? client.currentScreen : screen; }

    /** The absent original key bridge is adapted to vanilla key/character phases. */
    public record KeyEvent(int keyCode, int scanCode, int modifiers, int action, String characters)
            implements InventorySearch.KeyEvent {
        public static KeyEvent key(int key, int scan, int modifiers, int action) {
            return new KeyEvent(key, scan, modifiers, action, null);
        }
        public static KeyEvent characters(int codePoint, int modifiers) {
            return new KeyEvent(GLFW.GLFW_KEY_UNKNOWN, 0, modifiers, GLFW.GLFW_PRESS,
                    new String(Character.toChars(codePoint)));
        }
        @Override public boolean sourceM01705() { return action != GLFW.GLFW_RELEASE; }
        @Override public boolean firstNativePredicate() { return characters == null && action != GLFW.GLFW_RELEASE; }
        @Override public boolean secondNativePredicate() {
            return keyCode == GLFW.GLFW_KEY_ENTER || keyCode == GLFW.GLFW_KEY_KP_ENTER || keyCode == GLFW.GLFW_KEY_ESCAPE;
        }
    }

    private TextFieldWidget editor(InventorySearch.TextState state) {
        TextFieldWidget editor = new TextFieldWidget(client.textRenderer, Math.max(1, state.width),
                Math.max(1, state.height), Text.literal("Inventory search"));
        editor.setDrawsBackground(false);
        editor.setMaxLength(state.maxLength);
        editor.setText(state.text);
        editor.setCursor(state.cursor, false);
        editor.setSelectionEnd(state.selection);
        ((TextFieldWidgetAccessor) editor).inventorypack$setScroll(Math.max(0, Math.min(state.scroll, editor.getText().length())));
        editor.setFocused(true);
        return editor;
    }

    private void copyBack(InventorySearch.TextState state, TextFieldWidget editor) {
        state.text = editor.getText();
        state.cursor = editor.getCursor();
        TextFieldWidgetAccessor access = (TextFieldWidgetAccessor) editor;
        state.selection = access.inventorypack$getSelectionEnd();
        state.scroll = access.inventorypack$getScroll();
    }

    @Override public void handleMousePressOnState(InventorySearch.TextState state, int button, int x, int y) {
        TextFieldWidget editor = editor(state);
        // Portable bridge coordinates include the source's six-pixel field offset.
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) editor.onClick(x - 6, y);
        copyBack(state, editor);
    }

    @Override public void handleKeyEventOnState(InventorySearch.TextState state, InventorySearch.KeyEvent event) {
        if (!(event instanceof KeyEvent nativeEvent) || nativeEvent.action() == GLFW.GLFW_RELEASE) return;
        TextFieldWidget editor = editor(state);
        if (nativeEvent.characters() != null) {
            for (char character : nativeEvent.characters().toCharArray()) editor.charTyped(character, nativeEvent.modifiers());
        } else editor.keyPressed(nativeEvent.keyCode(), nativeEvent.scanCode(), nativeEvent.modifiers());
        copyBack(state, editor);
    }
}
