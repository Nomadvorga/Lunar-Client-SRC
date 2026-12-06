package dev.renderhud.inventorypack.pack;

import dev.lunarmodules.modules.packorganizer.PackClipStack;
import dev.lunarmodules.modules.packorganizer.PackOrganizer;
import dev.lunarmodules.modules.packorganizer.PackScroll;
import dev.lunarmodules.modules.packorganizer.PackSearch;
import dev.lunarmodules.modules.packorganizer.PackSettingsScreen;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.pack.PackScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/** Public native entry page for the accepted, childless Pack Organizer owner. */
public final class FabricPackOrganizerScreen extends Screen implements PackSettingsScreen.ScreenBridge {
    private final Screen parent;
    private final boolean originalClickSoundTrait;
    private final PackSettingsScreen.MainGui gui = new PackSettingsScreen.MainGui() {
        @Override public void initGui() { rebuildSettings(); }
        @Override public float panelHeight() { return height; }
    };
    private PackNativeContext context;
    private PackSettingsScreen settings;
    private ButtonWidget enabled;
    private boolean seenRawEnabled;
    private boolean seenRawIncompatible;
    private double wheelRemainder;

    /** The Minecraft 1.21.4 adapter explicitly selects ui.button.click (false). */
    public FabricPackOrganizerScreen(Screen parent) { this(parent, false); }

    /**
     * Allows an enclosing adapter with an established original version trait to
     * supply it unchanged: true = gui.button.press, false = ui.button.click.
     */
    public FabricPackOrganizerScreen(Screen parent, boolean originalClickSoundTrait) {
        super(Text.literal("Pack Organizer"));
        this.parent = parent;
        this.originalClickSoundTrait = originalClickSoundTrait;
    }

    /** Call once from the owning client initializer; safe to call more than once. */
    public static void install() { VanillaPackOrganizerAdapter.install(); }

    public PackOrganizer organizer() { return InventoryPackRuntime.instance().packs(); }
    public PackSettingsScreen portableScreen() { return settings; }
    public PackClipStack clipStack() { return PackUiState.CLIPS; }
    public PackScroll.Offset scrollOffset() { return PackUiState.SCROLL_OFFSET; }
    @Override public PackSettingsScreen.Gui gui() { return gui; }

    @Override protected void init() {
        if (settings == null) {
            context = new PackNativeContext(client, this, originalClickSoundTrait);
            settings = organizer().settingsScreen(context, new PackSettingsScreen.Parent() {
                @Override public void clearSearch() { settings.search().text(""); }
                @Override public void showList() { close(); }
                @Override public void selectPage(int index) { /* The native parent owns its selected page. */ }
            }, PackUiState.CLIPS, PackUiState.SCROLL_OFFSET);
            settings.opened();
            rememberRawValues();
        }

        int panelWidth = Math.min(620, Math.max(180, width - 24));
        int left = (width - panelWidth) / 2;
        enabled = addDrawableChild(ButtonWidget.builder(enabledText(), button -> {
            organizer().setEnabled(!organizer().rawEnabled());
            persistChanges();
            updateEnabledText();
        }).dimensions(left, 12, Math.min(220, panelWidth), 20).build());
        int buttonWidth = (panelWidth - 8) / 2;
        addDrawableChild(ButtonWidget.builder(Text.literal(parent instanceof PackScreen ? "Back to resource packs" : "Resource packs…"), button -> {
            persistChanges();
            if (parent instanceof PackScreen) close();
            else VanillaPackOrganizerAdapter.open(this);
        }).dimensions(left, height - 30, buttonWidth, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), button -> close())
                .dimensions(left + buttonWidth + 8, height - 30, buttonWidth, 20).build());
        layoutSettings();
    }

    private Text enabledText() {
        PackOrganizer pack = organizer();
        String value = pack.rawEnabled() ? "ON" : "OFF";
        if (pack.rawEnabled() != pack.enabled()) value += " (effective " + (pack.enabled() ? "ON" : "OFF") + ")";
        return Text.literal("Pack Organizer: " + value);
    }

    private void updateEnabledText() { if (enabled != null) enabled.setMessage(enabledText()); }

    private void layoutSettings() {
        if (settings == null) return;
        float panelWidth = Math.min(620, Math.max(180, width - 24));
        settings.layout((width - panelWidth) / 2, 42, panelWidth, Math.max(75, height - 80));
    }

    /** Reset/reinitialize route used by the portable host. Keeps the host and shared UI state alive. */
    void rebuildSettings() {
        if (settings != null) settings.refreshSettings();
        persistChanges();
        layoutSettings();
        updateEnabledText();
    }

    private void rememberRawValues() {
        seenRawEnabled = organizer().rawEnabled();
        seenRawIncompatible = organizer().rawShowIncompatible();
    }

    private void persistChanges() {
        PackOrganizer pack = organizer();
        if (pack.rawEnabled() != seenRawEnabled || pack.rawShowIncompatible() != seenRawIncompatible) {
            rememberRawValues();
            InventoryPackRuntime.instance().requestSave();
        }
    }

    @Override public void tick() {
        if (settings != null) settings.update();
        persistChanges();
        updateEnabledText();
    }

    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    @Override public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
        draw.fill(0, 0, width, height, 0xEF11151D);
        layoutSettings();
        if (settings != null) {
            PackNativeCanvas canvas = new PackNativeCanvas(client, draw);
            try { settings.render(canvas, mouseX, mouseY, true); }
            finally { canvas.finish(); }
        }
        // The effective state is visible when an allowed/server override masks a raw preference.
        if (organizer().rawShowIncompatible() != organizer().showIncompatible()) {
            draw.drawTextWithShadow(textRenderer,
                    "Effective incompatible-pack visibility: " + (organizer().showIncompatible() ? "shown" : "hidden"),
                    (width - Math.min(620, Math.max(180, width - 24))) / 2, height - 43, 0xFFFFFFAA);
        }
        super.render(draw, mouseX, mouseY, delta);
    }

    @Override public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (settings == null) return super.mouseClicked(mouseX, mouseY, button);
        if (!settings.search().hit((float) mouseX, (float) mouseY)) settings.search().editing(false);
        if (super.mouseClicked(mouseX, mouseY, button)) return true;
        layoutSettings();
        if (!settings.hit((float) mouseX, (float) mouseY)) return false;
        boolean handled = settings.mouseDown((float) mouseX, (float) mouseY, button);
        if (handled) context.clickSound();
        persistChanges();
        return handled || settings.search().hit((float) mouseX, (float) mouseY);
    }

    @Override public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (settings == null) return super.mouseReleased(mouseX, mouseY, button);
        boolean editing = settings.editing();
        boolean handled = settings.mouseUp((float) mouseX, (float) mouseY, button);
        // The portable release path ends text editing. Native GLFW releases end
        // pointer capture; retain native keyboard focus until an outside click/Esc.
        if (editing) settings.search().editing(true);
        persistChanges();
        return super.mouseReleased(mouseX, mouseY, button) || handled || editing;
    }

    @Override public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (settings != null && settings.mouseDrag((float) mouseX, (float) mouseY, button)) {
            persistChanges();
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (settings == null || !settings.hit((float) mouseX, (float) mouseY)) return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
        // Portable wheel input is the LWJGL2-style 120 units per detent. Keep
        // fractional native trackpad deltas instead of truncating each event.
        wheelRemainder += verticalAmount * 120;
        int delta = (int) wheelRemainder;
        wheelRemainder -= delta;
        return settings.wheel(delta) || super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override public boolean charTyped(char character, int modifiers) {
        if (settings != null && settings.editing() && !PackSearch.filter(Character.toString(character)).isEmpty()) {
            settings.key(character, PackSearch.Key.OTHER);
            layoutSettings();
            return true;
        }
        return super.charTyped(character, modifiers);
    }

    @Override public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (settings == null) return super.keyPressed(keyCode, scanCode, modifiers);
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            if (settings.editing()) settings.key('\0', PackSearch.Key.ESCAPE);
            else close();
            return true;
        }
        if (Screen.hasControlDown() && keyCode == GLFW.GLFW_KEY_F) {
            settings.search().editing(true);
            settings.search().cursor(settings.search().text().length());
            settings.search().selection(0);
            return true;
        }
        PackSearch.Key key = searchKey(keyCode);
        if (settings.editing()) {
            // Printable characters arrive once via charTyped. Sending OTHER on
            // keyPressed would duplicate input or insert a NUL into the search.
            if (key != PackSearch.Key.OTHER && key != PackSearch.Key.ESCAPE) {
                if (key == PackSearch.Key.A || key == PackSearch.Key.C || key == PackSearch.Key.X || key == PackSearch.Key.V) {
                    if (!Screen.hasControlDown()) return true;
                }
                settings.key('\0', key);
                layoutSettings();
            }
            return true;
        }
        if (super.keyPressed(keyCode, scanCode, modifiers)) return true;
        if (key == PackSearch.Key.BACK || key == PackSearch.Key.LEFT) {
            settings.key('\0', key);
            return true;
        }
        return false;
    }

    private static PackSearch.Key searchKey(int code) {
        return switch (code) {
            case GLFW.GLFW_KEY_BACKSPACE -> PackSearch.Key.BACK;
            case GLFW.GLFW_KEY_LEFT -> PackSearch.Key.LEFT;
            case GLFW.GLFW_KEY_RIGHT -> PackSearch.Key.RIGHT;
            case GLFW.GLFW_KEY_HOME -> PackSearch.Key.HOME;
            case GLFW.GLFW_KEY_END -> PackSearch.Key.END;
            case GLFW.GLFW_KEY_DELETE -> PackSearch.Key.DELETE;
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> PackSearch.Key.RETURN;
            case GLFW.GLFW_KEY_A -> PackSearch.Key.A;
            case GLFW.GLFW_KEY_C -> PackSearch.Key.C;
            case GLFW.GLFW_KEY_X -> PackSearch.Key.X;
            case GLFW.GLFW_KEY_V -> PackSearch.Key.V;
            default -> PackSearch.Key.OTHER;
        };
    }

    @Override public void removed() {
        persistChanges();
        if (settings != null) { settings.close(); settings.onClose(); }
        if (client != null) PackNativeCanvas.resetCursor(client);
    }

    @Override public void close() {
        persistChanges();
        if (client != null) client.setScreen(parent);
    }
    @Override public boolean shouldPause() { return false; }
}
