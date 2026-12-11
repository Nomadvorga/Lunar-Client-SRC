package dev.renderhud.deobfuscated.movement;

import com.sun.jna.Native;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.platform.win32.WinDef.LPARAM;
import com.sun.jna.platform.win32.WinDef.RECT;
import com.sun.jna.platform.win32.WinDef.WPARAM;
import com.sun.jna.platform.win32.WinUser;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.win32.StdCallLibrary;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWNativeWin32;

import java.awt.event.KeyEvent;
import java.util.ArrayList;

/** Explicitly synthetic evidence input. Only Windows' real queue/WndProc can deliver receipts. */
public final class MovementEvidenceWin32Input {
    // JNA-platform 5.15 maps PostMessage as void, losing its BOOL result. Keep the native result.
    public interface Messages extends StdCallLibrary {
        boolean PostMessageW(HWND window, int message, WPARAM wParam, LPARAM lParam);
        short GetKeyState(int virtualKey);
    }
    private static final class Api {
        static final Messages MESSAGES = Native.load("user32", Messages.class);
    }

    private final long window;
    private final HWND hwnd;
    private final int thread;
    private long enqueued;

    public MovementEvidenceWin32Input(long window) {
        if (!ModuleEvidence.enabled() || !Platform.isWindows())
            throw new IllegalStateException("Win32 window-message input requires opt-in Windows evidence");
        this.window = window;
        long handle = GLFWNativeWin32.glfwGetWin32Window(window);
        if (handle == 0) throw new IllegalStateException("GLFW has no Win32 HWND");
        hwnd = new HWND(Pointer.createConstant(handle));
        var process = new IntByReference();
        thread = User32.INSTANCE.GetWindowThreadProcessId(hwnd, process);
        if (thread == 0 || process.getValue() != Kernel32.INSTANCE.GetCurrentProcessId())
            throw new IllegalStateException("Evidence target is not this process's GLFW window");
        checkThread();
    }

    public String key(int virtualKey, boolean down, boolean previouslyDown) {
        checkThread();
        int sidedVirtualKey = switch (virtualKey) {
            case KeyEvent.VK_SHIFT -> WinUser.VK_LSHIFT;
            case KeyEvent.VK_CONTROL -> WinUser.VK_LCONTROL;
            default -> virtualKey;
        };
        int expectedKey = switch (virtualKey) {
            case KeyEvent.VK_F8 -> GLFW.GLFW_KEY_F8;
            case KeyEvent.VK_F9 -> GLFW.GLFW_KEY_F9;
            case KeyEvent.VK_F10 -> GLFW.GLFW_KEY_F10;
            case KeyEvent.VK_SHIFT -> GLFW.GLFW_KEY_LEFT_SHIFT;
            case KeyEvent.VK_CONTROL -> GLFW.GLFW_KEY_LEFT_CONTROL;
            case KeyEvent.VK_W -> GLFW.GLFW_KEY_W;
            case KeyEvent.VK_G -> GLFW.GLFW_KEY_G;
            default -> throw new IllegalArgumentException("Unsupported evidence virtual key " + virtualKey);
        };
        int mapped = User32.INSTANCE.MapVirtualKeyEx(sidedVirtualKey, WinUser.MAPVK_VK_TO_VSC_EX,
                User32.INSTANCE.GetKeyboardLayout(thread));
        int prefix = (mapped >>> 8) & 0xff;
        if (mapped == 0 || (prefix != 0 && prefix != 0xe0))
            throw new IllegalStateException("Unsupported Win32 scan code 0x" + Integer.toHexString(mapped));
        int scan = (mapped & 0xff) | (prefix == 0xe0 ? 0x100 : 0);
        if (scan != GLFW.glfwGetKeyScancode(expectedKey))
            throw new IllegalStateException("Keyboard layout maps vk=" + virtualKey + " to scan=" + scan
                    + ", not the requested GLFW key's scan=" + GLFW.glfwGetKeyScancode(expectedKey));
        // Repeat count 1; scan in bits 16..23; extended 24; previous 30; transition 31.
        long flags = 1L | ((long) (scan & 0xff) << 16) | ((long) (scan & 0x100) << 16);
        if (!down || previouslyDown) flags |= 1L << 30;
        if (!down) flags |= 1L << 31;
        // F10 is a system key even without Alt; the Alt-context bit 29 remains clear.
        int message = virtualKey == KeyEvent.VK_F10
                ? (down ? WinUser.WM_SYSKEYDOWN : WinUser.WM_SYSKEYUP)
                : (down ? WinUser.WM_KEYDOWN : WinUser.WM_KEYUP);
        return post(message, virtualKey, flags) + " scan=" + scan;
    }

    String orbit(int dx, int dy) {
        checkThread();
        if (GLFW.glfwGetWindowAttrib(window, GLFW.GLFW_FOCUSED) != GLFW.GLFW_TRUE
                || GLFW.glfwGetInputMode(window, GLFW.GLFW_CURSOR) != GLFW.GLFW_CURSOR_DISABLED
                || GLFW.glfwGetInputMode(window, GLFW.GLFW_RAW_MOUSE_MOTION) != GLFW.GLFW_FALSE)
            throw new IllegalStateException("WM_MOUSEMOVE requires actual GLFW focus, disabled cursor and raw motion off");
        var rect = new RECT();
        if (!User32.INSTANCE.GetClientRect(hwnd, rect))
            throw new IllegalStateException("GetClientRect failed: " + Native.getLastError());
        if (rect.right <= rect.left || rect.bottom <= rect.top)
            throw new IllegalStateException("Evidence HWND has no drawable client area");
        int centerX = (rect.right - rect.left) / 2, centerY = (rect.bottom - rect.top) / 2;
        String result = "";
        // GLFW uses client coordinates relative to its cached last position. Three distinct
        // messages survive a possible zero delta and Minecraft's first-event-after-lock discard.
        for (int part = 1; part <= 3; part++) {
            int x = centerX + dx * part / 3, y = centerY + dy * part / 3;
            if (x < Short.MIN_VALUE || x > Short.MAX_VALUE || y < Short.MIN_VALUE || y > Short.MAX_VALUE)
                throw new IllegalStateException("WM_MOUSEMOVE client coordinates exceed signed 16-bit range");
            result += " [" + post(0x0200, 0, (x & 0xffffL) | ((y & 0xffffL) << 16)) + " x=" + x + " y=" + y + "]";
        }
        return result;
    }

    String queueModifiers() {
        var down = new ArrayList<String>();
        for (int key : new int[]{KeyEvent.VK_SHIFT, WinUser.VK_LSHIFT, WinUser.VK_RSHIFT,
                KeyEvent.VK_CONTROL, WinUser.VK_LCONTROL, WinUser.VK_RCONTROL}) {
            if ((Api.MESSAGES.GetKeyState(key) & 0x8000) != 0) down.add("0x" + Integer.toHexString(key));
        }
        return down.toString();
    }

    private void checkThread() {
        if (thread != Kernel32.INSTANCE.GetCurrentThreadId())
            throw new IllegalStateException("Evidence must post from the actual GLFW window thread");
    }

    private String post(int message, long wParam, long lParam) {
        if (!User32.INSTANCE.IsWindow(hwnd)) throw new IllegalStateException("Evidence HWND was destroyed");
        Native.setLastError(0);
        if (!Api.MESSAGES.PostMessageW(hwnd, message, new WPARAM(wParam), new LPARAM(lParam)))
            throw new IllegalStateException("PostMessageW failed: " + Native.getLastError());
        // A successful post acknowledges queueing only. The existing onKey hook owns receipts.
        return "enqueued=" + (++enqueued) + " hwnd=0x" + Long.toHexString(Pointer.nativeValue(hwnd.getPointer()))
                + " message=0x" + Integer.toHexString(message) + " wParam=0x" + Long.toHexString(wParam)
                + " lParam=0x" + Long.toHexString(lParam);
    }
}
