package dev.renderhud.deobfuscated.hud;

import org.slf4j.LoggerFactory;

import java.awt.EventQueue;
import java.awt.GraphicsEnvironment;
import java.awt.SystemTray;
import java.awt.TrayIcon;
import java.awt.image.BufferedImage;

/** Optional native desktop notification service; all AWT operations run on its event thread. */
final class DesktopNotifications {
    private static TrayIcon icon;
    private static volatile boolean closed;
    private DesktopNotifications() {}

    static boolean available() { return !closed && !GraphicsEnvironment.isHeadless() && SystemTray.isSupported(); }

    static void show(String title, String description) {
        if (!available()) return;
        EventQueue.invokeLater(() -> {
            if (closed) return;
            try {
                if (icon == null) {
                    var image = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
                    var graphics = image.createGraphics();
                    try {
                        graphics.setColor(new java.awt.Color(0x67d7ef)); graphics.fillOval(1, 1, 14, 14);
                        graphics.setColor(new java.awt.Color(0x102938)); graphics.fillOval(6, 0, 10, 12);
                    } finally { graphics.dispose(); }
                    icon = new TrayIcon(image, "Render HUD timers");
                    icon.setImageAutoSize(true);
                    SystemTray.getSystemTray().add(icon);
                }
                icon.displayMessage(title, description, TrayIcon.MessageType.INFO);
            } catch (java.awt.AWTException | RuntimeException failure) {
                LoggerFactory.getLogger("renderhud-stopwatch").warn("Cannot display timer desktop notification", failure);
            }
        });
    }

    static void close() {
        closed = true;
        if (icon == null) return;
        EventQueue.invokeLater(() -> {
            if (icon != null) { SystemTray.getSystemTray().remove(icon); icon = null; }
        });
    }
}
