package dev.renderhud.inventorypack.pack;

import dev.lunarmodules.modules.packorganizer.PackSearch;
import dev.lunarmodules.modules.packorganizer.PackSettingsScreen;
import dev.lunarmodules.modules.packorganizer.SettingScale;
import dev.lunarmodules.modules.packorganizer.SettingUiContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.util.Window;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.lwjgl.glfw.GLFW;

import java.util.List;

/** Game observations for the accepted Pack host; editing and scrolling stay portable. */
final class PackNativeContext implements PackSettingsScreen.Context, SettingUiContext.Primitives {
    private final MinecraftClient client;
    private final FabricPackOrganizerScreen screen;
    private final boolean originalClickSoundTrait;
    private final SettingUiContext controls;
    private final SettingScale.Source scale = new NativeScale();
    private final PackSearch.Clipboard clipboard = new PackSearch.Clipboard() {
        @Override public String get() { return client.keyboard.getClipboard(); }
        @Override public void set(String text) { client.keyboard.setClipboard(text); }
    };

    PackNativeContext(MinecraftClient client, FabricPackOrganizerScreen screen, boolean originalClickSoundTrait) {
        this.client = client;
        this.screen = screen;
        this.originalClickSoundTrait = originalClickSoundTrait;
        controls = new SettingUiContext(this, PackUiState.feedback(this));
    }

    @Override public long nowMillis() { return Util.getMeasuringTimeMs(); }
    @Override public float pixelRatio() { return controls.pixelRatio(); }
    @Override public SettingScale.Source scaleSource() { return scale; }
    @Override public Object currentScreen() { return client.currentScreen; }
    @Override public void clickSound() { controls.clickSound(); }
    @Override public void reinitializeScreen() { controls.reinitializeScreen(); }
    @Override public boolean resettableScreen() { return client.currentScreen == screen; }
    @Override public void initializeScreen() { screen.rebuildSettings(); }
    @Override public boolean modernClickSound() { return originalClickSoundTrait; }

    /** Keep the original boolean's direction, even when a pack supplies the legacy sound. */
    @Override public void playClickSound(boolean originalVersionTrait) {
        Identifier sound = Identifier.of("minecraft", originalVersionTrait ? "gui.button.press" : "ui.button.click");
        client.getSoundManager().play(PositionedSoundInstance.master(SoundEvent.of(sound), 1.0f));
    }

    @Override public String componentText(String key) {
        return switch (key) {
            case "on" -> "ON";
            case "off" -> "OFF";
            case "searchPlaceholder" -> "Search";
            case "resetToDefaults" -> "Reset settings to defaults";
            case "originalAuthors" -> "Original authors: ";
            default -> key;
        };
    }

    @Override public List<String> hostWrap(PackSettingsScreen.Font font, String text, double width) {
        return PackNativeCanvas.wrap(client.textRenderer, text, width, PackNativeCanvas.hostScale(font));
    }

    @Override public String trimSearch(String text, float width, boolean reverse) {
        return client.textRenderer.trimToWidth(text,
                Math.max(0, (int) (width / PackNativeCanvas.hostScale(PackSettingsScreen.Font.SEARCH))), reverse);
    }

    @Override public PackSearch.Clipboard clipboard() { return clipboard; }
    @Override public boolean ctrlDown() { return Screen.hasControlDown(); }
    @Override public boolean leftShiftDown() { return keyDown(GLFW.GLFW_KEY_LEFT_SHIFT); }
    @Override public boolean shiftDown() { return Screen.hasShiftDown(); }
    @Override public boolean leftAltDown() { return keyDown(GLFW.GLFW_KEY_LEFT_ALT); }
    @Override public boolean rightAltDown() { return keyDown(GLFW.GLFW_KEY_RIGHT_ALT); }
    @Override public boolean leftMouseDown() {
        return GLFW.glfwGetMouseButton(client.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
    }

    private boolean keyDown(int key) {
        return GLFW.glfwGetKey(client.getWindow().getHandle(), key) == GLFW.GLFW_PRESS;
    }

    /** This adapter uses vanilla GUI coordinates; it does not guess Lunar's global scale setting. */
    private final class NativeScale implements SettingScale.Source {
        @Override public SettingScale.Resolution resolution() {
            Window window = client.getWindow();
            int factor = Math.max(1, (int) window.getScaleFactor());
            return new SettingScale.Resolution(window.getFramebufferWidth(), window.getFramebufferHeight(),
                    window.getScaledWidth(), window.getScaledHeight(),
                    (double) window.getFramebufferWidth() / factor, (double) window.getFramebufferHeight() / factor, factor);
        }
        @Override public boolean clientPresent() { return true; }
        @Override public boolean managerPresent() { return true; }
        @Override public SettingScale.Settings settings() { return new SettingScale.Settings(SettingScale.Mode.ALL, false); }
        @Override public boolean clientReady() { return true; }
        @Override public boolean highDpiDisabled() { return true; }
        @Override public int version() { return 29; }
        @Override public boolean displayAvailable() { return true; }
        @Override public int displayHeight() { return client.getWindow().getFramebufferHeight(); }
        @Override public int logicalHeight() { return client.getWindow().getHeight(); }
        @Override public SettingScale.Screen screen() { return SettingScale.Screen.SCALE_AWARE; }
    }
}
