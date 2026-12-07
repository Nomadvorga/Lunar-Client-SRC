package dev.renderhud.client.web;

/** GLFW numeric constants -> original WebOSR / Windows virtual-key codes; no LWJGL dependency. */
final class WebOsrInput {
    private WebOsrInput() { }

    static int modifiers(int glfw) {
        return ((glfw & 1) != 0 ? 2 : 0) | ((glfw & 2) != 0 ? 4 : 0)
                | ((glfw & 4) != 0 ? 8 : 0) | ((glfw & 8) != 0 ? 16 : 0)
                | ((glfw & 16) != 0 ? 1 : 0) | ((glfw & 32) != 0 ? 256 : 0);
    }

    static int keyModifiers(int glfwKey, int glfwAction, int glfwModifiers) {
        int mask = modifiers(glfwModifiers);
        if (glfwAction == 2) mask |= 4096;
        if (glfwKey >= 320 && glfwKey <= 336) mask |= 512;
        if (glfwKey >= 340 && glfwKey <= 343) mask |= 1024;
        if (glfwKey >= 344 && glfwKey <= 347) mask |= 2048;
        return mask;
    }

    static int mouseButtonMask(WebOsrBackend.MouseButton button) {
        return switch (button) {
            case LEFT -> 32;
            case RIGHT -> 64;
            case MIDDLE -> 128;
            case NONE -> throw new IllegalArgumentException("A mouse button is required");
        };
    }

    static String cursorName(Object cursor, Object[] cursors) {
        if (cursor instanceof Number index) {
            int value = index.intValue();
            if (value < 0 || value >= cursors.length) return "POINTER";
            cursor = cursors[value];
        }
        return cursor instanceof Enum<?> value ? value.name() : "POINTER";
    }

    static int virtualKey(int glfw) {
        if (glfw >= 48 && glfw <= 57 || glfw >= 65 && glfw <= 90) return glfw;
        if (glfw >= 290 && glfw <= 313) return 0x70 + glfw - 290; // F1-F24
        if (glfw >= 320 && glfw <= 329) return 0x60 + glfw - 320; // keypad digits
        return switch (glfw) {
            case 32 -> 0x20;
            case 39 -> 0xDE;
            case 44 -> 0xBC;
            case 45 -> 0xBD;
            case 46 -> 0xBE;
            case 47 -> 0xBF;
            case 59 -> 0xBA;
            case 61, 336 -> 0xBB;
            case 91 -> 0xDB;
            case 92 -> 0xDC;
            case 93 -> 0xDD;
            case 96 -> 0xC0;
            case 161 -> 0xE2;
            case 256 -> 0x1B;
            case 257, 335 -> 0x0D;
            case 258 -> 0x09;
            case 259 -> 0x08;
            case 260 -> 0x2D;
            case 261 -> 0x2E;
            case 262 -> 0x27;
            case 263 -> 0x25;
            case 264 -> 0x28;
            case 265 -> 0x26;
            case 266 -> 0x21;
            case 267 -> 0x22;
            case 268 -> 0x24;
            case 269 -> 0x23;
            case 280 -> 0x14;
            case 281 -> 0x91;
            case 282 -> 0x90;
            case 283 -> 0x2C;
            case 284 -> 0x13;
            case 330 -> 0x6E;
            case 331 -> 0x6F;
            case 332 -> 0x6A;
            case 333 -> 0x6D;
            case 334 -> 0x6B;
            case 340, 344 -> 0x10;
            case 341, 345 -> 0x11;
            case 342, 346 -> 0x12;
            case 343 -> 0x5B;
            case 347 -> 0x5C;
            case 348 -> 0x5D;
            default -> 0;
        };
    }
}
