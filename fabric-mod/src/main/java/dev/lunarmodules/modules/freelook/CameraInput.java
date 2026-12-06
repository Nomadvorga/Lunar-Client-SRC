package dev.lunarmodules.modules.freelook;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.LongSupplier;

/** Portable C_00306 identities and the C_02690/C_02706 key dispatcher. */
public final class CameraInput {
    private CameraInput() {}

    public enum Key {
        KEY_NONE, KEY_0, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9,
        KEY_A, KEY_B, KEY_C, KEY_D, KEY_E, KEY_F, KEY_G, KEY_H, KEY_I, KEY_J, KEY_K,
        KEY_L, KEY_M, KEY_N, KEY_O, KEY_P, KEY_Q, KEY_R, KEY_S, KEY_T, KEY_U, KEY_V,
        KEY_W, KEY_X, KEY_Y, KEY_Z, KEY_RSHIFT, KEY_LSHIFT, KEY_FUNCTION,
        KEY_LCONTROL, KEY_RCONTROL, KEY_LCOMMAND, KEY_RCOMMAND, KEY_LWINDOWS,
        KEY_RWINDOWS, KEY_CLEAR, KEY_LMENU, KEY_RMENU, KEY_RETURN, KEY_ESCAPE,
        KEY_GRAVE, KEY_TAB, KEY_UP, KEY_BACK, KEY_LEFT, KEY_RIGHT, KEY_HOME,
        KEY_PGUP, KEY_PGDOWN, KEY_PG, KEY_END, KEY_DELETE, KEY_F1, KEY_F2, KEY_F3,
        KEY_F4, KEY_F5, KEY_F6, KEY_F7, KEY_F8, KEY_F9, KEY_F10, KEY_F11, KEY_F12,
        KEY_DOWN, KEY_SPACE, KEY_MOUSE1, KEY_MOUSE2, KEY_MOUSE3, KEY_MOUSE4,
        KEY_MOUSE5, KEY_MOUSE6, KEY_MOUSE7, KEY_MOUSE8, KEY_MOUSE9, KEY_MOUSE10,
        KEY_MOUSE11, KEY_MOUSE12, KEY_MOUSE13, KEY_MOUSE14, KEY_MOUSE15,
        KEY_MOUSE16, KEY_MINUS, KEY_EQUALS, KEY_LBRACKET, KEY_RBRACKET,
        KEY_SEMICOLON, KEY_APOSTROPHE, KEY_BACKSLASH, KEY_COMMA, KEY_PERIOD,
        KEY_SLASH, KEY_MULTIPLY, KEY_CAPITAL, KEY_NUMLOCK, KEY_SCROLL, KEY_PRINTSC,
        KEY_NUMPAD7, KEY_NUMPAD8, KEY_NUMPAD9, KEY_SUBTRACT, KEY_NUMPAD4,
        KEY_NUMPAD5, KEY_NUMPAD6, KEY_ADD, KEY_NUMPAD1, KEY_NUMPAD2, KEY_NUMPAD3,
        KEY_NUMPAD0, KEY_DECIMAL, KEY_F13, KEY_F14, KEY_F15, KEY_F16, KEY_F17,
        KEY_F18, KEY_F19, KEY_NUMPADEQUALS, KEY_NUMPADENTER, KEY_DIVIDE,
        KEY_PAUSE, KEY_INSERT;

        public static Key fromMouse(int button) { return valueOf("KEY_MOUSE" + (button + 1)); }
        public static Key parse(String value) { return valueOf(value.toUpperCase()); }
    }

    public enum ScreenType { ORIGINAL_C_00540, OTHER, NONE }

    /** C_02695.m_12478 only records screens implementing the original C_00540. */
    public static final class RecentScreenGate {
        private long lastScreenNanos;
        public void onScreenChanged(ScreenType screen, LongSupplier nanoseconds) {
            if (screen == ScreenType.ORIGINAL_C_00540) lastScreenNanos = nanoseconds.getAsLong();
        }
        public long timestampNanos() { return lastScreenNanos; }
    }

    public record Snapshot(boolean screenOpen, long lastC00540ScreenNanos,
                           Predicate<Key> physicalKeyDown) {
        public Snapshot { Objects.requireNonNull(physicalKeyDown, "physicalKeyDown"); }
    }

    /** The booleans are the actual C_03455 payload, not a toggled active state. */
    public record Callback(String moduleId, String settingId, boolean press, boolean quickRelease) {}

    public static final class Binding {
        private long pressedAtMillis;
        private boolean down;

        public boolean dispatch(Key configured, Key eventKey, boolean press, Snapshot input,
                                boolean effectiveEnabled, boolean suppressAfterTextFocus,
                                LongSupplier milliseconds, LongSupplier nanoseconds, Runnable onPress,
                                Consumer<Boolean> onRelease) {
            if (configured != eventKey || !effectiveEnabled || input.screenOpen()) return false;
            long focus = input.lastC00540ScreenNanos();
            if (suppressAfterTextFocus && focus != 0L && nanoseconds.getAsLong() - focus <= 500_000_000L) return false;
            if (input.physicalKeyDown().test(configured) && press) {
                pressedAtMillis = milliseconds.getAsLong();
                down = true;
                onPress.run();
                return true;
            }
            if (down && !press) {
                down = false;
                onRelease.accept(milliseconds.getAsLong() - pressedAtMillis <= 200);
                return true;
            }
            return false;
        }

        public void clearPressTimestamp() { pressedAtMillis = 0L; }
        public long pressedAtMillis() { return pressedAtMillis; }
        public boolean isDown() { return down; }
    }
}
