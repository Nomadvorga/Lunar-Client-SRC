package dev.renderhud.inventorypack.settings;

import dev.lunarmodules.modules.inventorymod.Input;
import dev.lunarmodules.modules.inventorymod.InventoryControls;
import dev.lunarmodules.modules.inventorymod.InventoryMod;
import dev.lunarmodules.modules.inventorymod.InventorySettingsScreen;
import dev.lunarmodules.modules.inventorymod.InventoryScalarControls;
import dev.lunarmodules.modules.inventorymod.InventoryColorControl;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import dev.renderhud.inventorypack.inventory.InventoryNativeInput;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;

/** Hosts every accepted Inventory control using the portable screen's own behavior. */
public final class NativeInventorySettingsScreen extends Screen {
    private final Screen parent;
    private final String child;
    private final InventoryControls.State uiState = new InventoryControls.State(6);
    private InventorySettingsPort port;
    private InventorySettingsScreen panel;
    private Map<String, Object> observed;
    private float panelScale = 1, panelHeight;
    private double panelLeft;
    private boolean rebuildRequested, paletteLoaded;
    private int savedPaletteRevision;
    private String notice;
    private ButtonWidget enabled;

    public NativeInventorySettingsScreen(Screen parent) { this(parent, null); }
    public NativeInventorySettingsScreen(Screen parent, String child) {
        super(Text.literal("Inventory Mod")); this.parent = parent; this.child = child;
    }
    private InventoryMod inventory() { return InventoryPackRuntime.instance().inventory(); }

    @Override protected void init() {
        disposePanel();
        if (observed != null) saveChanges();
        if (!paletteLoaded) {
            try { InventorySettingsPalette.load(uiState); }
            catch (IOException failure) { notice = "Could not read the saved color palette."; }
            paletteLoaded = true;
        }
        port = new InventorySettingsPort(() -> panel, () -> rebuildRequested = true);
        panel = inventory().settingsScreen(new InventoryControls.Context(port, new InventorySettingsLabels(), uiState));
        if (child != null) expandChild(panel.controls(), child);
        observed = inventory().save();
        panelHeight = Math.min(400, Math.max(220, height - 88));
        panelScale = (float) Math.max(.1, Math.min(1, Math.min((width - 16) / 460.0, Math.max(1, height - 88) / panelHeight)));
        panelLeft = (width - 460 * panelScale) / 2;
        uiState.screenWidth = width / panelScale; uiState.screenHeight = height / panelScale;
        panel.layout(0, 0, 460, panelHeight);
        int buttonWidth = Math.max(60, Math.min(140, (width - 32) / 3));
        int x = width / 2 - (buttonWidth * 3 + 12) / 2;
        enabled = addDrawableChild(ButtonWidget.builder(enabledText(), button -> {
            inventory().setEnabled(!inventory().rawEnabled()); saveChanges(); button.setMessage(enabledText());
        }).dimensions(x, height - 30, buttonWidth, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Reset settings"), button -> {
            commitText(panel.controls()); panel.reset(); saveChanges();
        }).dimensions(x + buttonWidth + 6, height - 30, buttonWidth, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(x + buttonWidth * 2 + 12, height - 30, buttonWidth, 20).build());
    }

    private void expandChild(java.util.List<InventoryControls.Control> controls, String id) {
        for (var control : controls) {
            if (control instanceof InventorySettingsScreen.FeatureGroup group && group.node().id().equals(id)) {
                group.expanded(true); panel.scrollTo(group);
            }
            if (control instanceof InventoryControls.Group group) expandChild(group.children(), id);
        }
    }
    private Text enabledText() { return Text.literal("Inventory: " + (inventory().rawEnabled() ? "ON" : "OFF")); }
    private float localX(double x) { return (float) ((x - panelLeft) / panelScale); }
    private float localY(double y) { return (float) ((y - 36) / panelScale); }
    private boolean inside(double x, double y) { return localX(x) >= 0 && localX(x) <= 460 && localY(y) >= 0 && localY(y) <= panelHeight; }

    private void saveChanges() {
        Map<String, Object> next = inventory().save();
        if (!Objects.equals(observed, next)) {
            InventoryPackRuntime.instance().requestSave(); observed = next;
        }
        if (uiState.paletteSaves() != savedPaletteRevision) {
            try {
                InventorySettingsPalette.save(uiState); savedPaletteRevision = uiState.paletteSaves(); notice = null;
            } catch (IOException failure) { notice = "Could not save the color palette; changes remain in memory."; }
        }
        if (enabled != null) enabled.setMessage(enabledText());
    }
    @Override public void tick() {
        if (panel == null) return;
        panel.update(); saveChanges();
        if (rebuildRequested) {
            rebuildRequested = false;
            String query = panel.query();
            disposePanel();
            port = new InventorySettingsPort(() -> panel, () -> rebuildRequested = true);
            panel = inventory().settingsScreen(new InventoryControls.Context(port, new InventorySettingsLabels(), uiState));
            panel.searchField().set(query); panel.filter(query); panel.layout(0, 0, 460, panelHeight);
        }
    }
    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0xDD10151C);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 8, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Ctrl+F search | drag sliders | click values to type | Esc back"),
                width / 2, 22, 0xFFBCC8D6);
        if (panel != null) {
            panel.layout(0, 0, 460, panelHeight);
            context.getMatrices().push();
            context.getMatrices().translate(panelLeft, 36, 0);
            context.getMatrices().scale(panelScale, panelScale, 1);
            port.begin(context, panelLeft, 36, panelScale, delta);
            try { panel.paint(localX(mouseX), localY(mouseY), inside(mouseX, mouseY)); }
            finally { port.end(); context.getMatrices().pop(); }
            saveChanges(); // Portable slider/color drags mutate while painting.
        }
        super.render(context, mouseX, mouseY, delta);
        String status = InventoryPackRuntime.instance().persistenceAvailable() ? notice
                : "Configuration could not be loaded safely; changes stay in memory.";
        if (status != null) context.drawCenteredTextWithShadow(textRenderer, Text.literal(status), width / 2, height - 42, 0xFFFFA080);
    }
    @Override public boolean mouseClicked(double x, double y, int button) {
        if (panel != null && !panel.searchField().hover(localX(x), localY(y))) panel.searchField().editing(false);
        if (super.mouseClicked(x, y, button)) return true;
        if (panel == null || !inside(x, y)) return false;
        setFocused(null);
        boolean handled = panel.press(localX(x), localY(y), button);
        saveChanges();
        if (panel.backRequested()) close();
        return handled;
    }
    @Override public boolean mouseReleased(double x, double y, int button) {
        if (panel != null) {
            // Portable release clears its text focus. Keep the native click-to-type search focused.
            boolean searchEditing = panel.searchField().editing();
            panel.release(localX(x), localY(y), button);
            if (searchEditing) panel.searchField().editing(true);
            saveChanges();
        }
        return super.mouseReleased(x, y, button) || inside(x, y);
    }
    @Override public boolean mouseDragged(double x, double y, int button, double dx, double dy) {
        return panel != null && (panel.editing() || inside(x, y)) || super.mouseDragged(x, y, button, dx, dy);
    }
    @Override public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        if (panel != null && inside(x, y)) return panel.wheel((int) Math.round(vertical * 120));
        return super.mouseScrolled(x, y, horizontal, vertical);
    }
    @Override public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (panel == null) return super.keyPressed(key, scanCode, modifiers);
        if (!panel.editing() && hasControlDown() && key == GLFW.GLFW_KEY_F) { panel.searchField().editing(true); setFocused(null); return true; }
        if (key == GLFW.GLFW_KEY_ESCAPE && !panel.editing()) { close(); return true; }
        if (!panel.editing() && (key == GLFW.GLFW_KEY_PAGE_DOWN || key == GLFW.GLFW_KEY_PAGE_UP)) {
            panel.scroll().velocity(key == GLFW.GLFW_KEY_PAGE_DOWN ? -200 : 200); return true;
        }
        if (!panel.editing() && key == GLFW.GLFW_KEY_TAB) return super.keyPressed(key, scanCode, modifiers);
        if (!panel.editing() && getFocused() != null && (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_SPACE))
            return super.keyPressed(key, scanCode, modifiers);
        Input.Key mapped = InventoryNativeInput.key(key);
        if (mapped == Input.Key.KEY_NONE) return true;
        boolean capturing = capturingKey(panel.controls());
        if (mapped == Input.Key.KEY_NUMPADENTER && !capturing) mapped = Input.Key.KEY_RETURN;
        if (!capturing) {
            boolean editingKey = switch (mapped) {
                case KEY_ESCAPE, KEY_BACK, KEY_DELETE, KEY_HOME, KEY_END, KEY_LEFT, KEY_RIGHT, KEY_RETURN -> true;
                case KEY_A, KEY_C, KEY_V, KEY_X -> hasControlDown();
                default -> false;
            };
            // Printable input arrives through charTyped. Sending a zero character for a modifier
            // or letter to the portable field would erase its current selection before that phase.
            if (!editingKey) return true;
        }
        panel.key('\0', mapped); saveChanges();
        if (panel.backRequested()) close();
        return true;
    }
    @Override public boolean charTyped(char character, int modifiers) {
        if (panel == null || Character.isISOControl(character)) return false;
        if (capturingKey(panel.controls())) return true;
        panel.key(character, Input.Key.KEY_NONE); saveChanges(); return true;
    }
    private boolean capturingKey(java.util.List<InventoryControls.Control> controls) {
        for (var control : controls) {
            if (control instanceof InventoryScalarControls.Key key && key.editing()) return true;
            if (control instanceof InventoryControls.Group group && capturingKey(group.children())) return true;
        }
        return false;
    }
    private void disposePanel() {
        if (panel != null) { commitText(panel.controls()); panel.close(); panel = null; }
        if (port != null) { port.close(); port = null; }
    }
    private void commitText(java.util.List<InventoryControls.Control> controls) {
        for (var control : controls) {
            if (control instanceof InventoryScalarControls.Numeric numeric && numeric.editing()) numeric.key('\0', Input.Key.KEY_RETURN);
            if (control instanceof InventoryColorControl color && color.editing()) color.key('\0', Input.Key.KEY_RETURN);
            if (control instanceof InventoryControls.Group group) commitText(group.children());
        }
    }
    @Override public void removed() { disposePanel(); saveChanges(); }
    @Override public void close() {
        disposePanel(); saveChanges(); InventoryPackRuntime.instance().requestSave();
        if (client != null) client.setScreen(parent);
    }
    @Override public boolean shouldPause() { return false; }
}
