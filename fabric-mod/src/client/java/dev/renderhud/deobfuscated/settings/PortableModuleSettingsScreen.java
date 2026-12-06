package dev.renderhud.deobfuscated.settings;

import com.google.gson.JsonObject;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Edits the registered adapter's exact exposed fields; no game policy or ranges are inferred. */
public final class PortableModuleSettingsScreen extends Screen {
    private record EditorRow(PortableSettings.Option option, ModuleBridge.Action action) {}
    private record VisibleRow(EditorRow row, int y, TextFieldWidget field) {}
    private final Screen parent;
    private final ModuleBridge bridge;
    private final Map<String, String> drafts = new LinkedHashMap<>();
    private final List<VisibleRow> visible = new ArrayList<>();
    private List<EditorRow> filtered = List.of();
    private TextFieldWidget search;
    private String query = "", notice;
    private int offset, left, contentWidth;
    private boolean draggingScroll, needsSave, refreshAfterAction;

    public PortableModuleSettingsScreen(Screen parent, ModuleBridge bridge) {
        super(Text.literal(DeobfuscatedSettingsCatalog.moduleName(bridge)));
        this.parent = parent;
        this.bridge = bridge;
    }

    private int capacity() { return Math.max(1, (height - 130) / 38); }
    private int maxOffset() { return Math.max(0, filtered.size() - capacity()); }
    private int contentBottom() { return 70 + capacity() * 38; }

    @Override protected void init() { refreshAfterAction = false; rebuild(null); }

    @Override public void tick() {
        if (refreshAfterAction && client != null && client.currentScreen == this) {
            refreshAfterAction = false;
            rebuild(null);
        }
    }

    private void rebuild(String focusedPath) {
        clearChildren(); visible.clear();
        contentWidth = Math.max(180, Math.min(650, width - 28));
        left = (width - contentWidth) / 2;
        ButtonWidget enabled = addDrawableChild(ButtonWidget.builder(enabledText(), button -> {
            try { bridge.enabled(!bridge.enabled()); needsSave = true; persist(); }
            catch (RuntimeException failure) { error("Cannot change enabled state", failure); }
            rebuild(null);
        }).dimensions(left, 30, 100, 20).build());
        enabled.setTooltip(Tooltip.of(Text.literal(bridge.limitations())));
        search = addDrawableChild(new TextFieldWidget(textRenderer, left + 106, 30, contentWidth - 106, 20,
                Text.literal("Search settings")));
        search.setMaxLength(256); search.setText(query);
        search.setChangedListener(value -> {
            int cursor = search.getCursor();
            query = value; offset = 0; rebuild(null);
            setFocused(search); search.setFocused(true); search.setCursor(cursor, false);
        });
        String normalized = query.strip().toLowerCase(Locale.ROOT);
        List<EditorRow> rows = new ArrayList<>();
        for (var action : bridge.actions())
            if (action.label().toLowerCase(Locale.ROOT).contains(normalized)) rows.add(new EditorRow(null, action));
        for (var option : PortableSettings.options(bridge.settings()))
            if ((option.path() + " " + label(option.path()) + " " + option.type().getSimpleName() + " " + option.value())
                    .toLowerCase(Locale.ROOT).contains(normalized)) rows.add(new EditorRow(option, null));
        filtered = List.copyOf(rows);
        offset = Math.clamp(offset, 0, maxOffset());
        int labelWidth = Math.max(68, contentWidth * 43 / 100);
        for (int n = offset; n < Math.min(filtered.size(), offset + capacity()); n++) {
            var row = filtered.get(n);
            int y = 70 + (n - offset) * 38;
            if (row.action() != null) {
                addDrawableChild(ButtonWidget.builder(Text.literal(row.action().label()), button -> runAction(row.action()))
                        .dimensions(left + 3, y, contentWidth - 18, 24).build());
                visible.add(new VisibleRow(row, y, null));
                continue;
            }
            var option = row.option();
            int editorX = left + labelWidth, editorWidth = contentWidth - labelWidth - 12;
            TextFieldWidget field = null;
            if (option.type() == boolean.class || option.type() == Boolean.class) {
                var toggle = addDrawableChild(ButtonWidget.builder(Text.literal(Boolean.TRUE.equals(option.value()) ? "ON" : "OFF"), button -> {
                    if (change(option.path(), Boolean.toString(!Boolean.TRUE.equals(current(option.path()).value())))) rebuild(option.path());
                }).dimensions(editorX, y, editorWidth, 20).build());
                if (option.path().equals(focusedPath)) setFocused(toggle);
            } else if (!option.choices().isEmpty()) {
                ButtonWidget choice = addDrawableChild(ButtonWidget.builder(Text.literal(encoded(option)), button -> {
                    var live = current(option.path());
                    int index = live.choices().indexOf(encoded(live));
                    String value = live.choices().get(Math.floorMod(index + (hasShiftDown() ? -1 : 1), live.choices().size()));
                    if (change(option.path(), value)) rebuild(option.path());
                }).dimensions(editorX, y, editorWidth, 20).build());
                choice.setTooltip(Tooltip.of(Text.literal("Click: next; Shift+click: previous\n" + String.join(", ", option.choices()))));
                if (option.path().equals(focusedPath)) setFocused(choice);
            } else {
                field = addDrawableChild(new TextFieldWidget(textRenderer, editorX, y, editorWidth - 48, 20,
                        Text.literal(option.path() + " (" + option.type().getSimpleName() + ")")));
                field.setMaxLength(Integer.MAX_VALUE);
                String initial = encoded(option);
                field.setText(drafts.getOrDefault(option.path(), initial));
                field.setChangedListener(value -> {
                    String live = encoded(current(option.path()));
                    if (value.equals(live)) drafts.remove(option.path()); else drafts.put(option.path(), value);
                });
                field.setTooltip(Tooltip.of(Text.literal(option.path() + " · " + option.type().getSimpleName()
                        + "\nEnter a value, then Apply or press Enter.")));
                addDrawableChild(ButtonWidget.builder(Text.literal("Apply"), button -> applyDraft(option.path()))
                        .dimensions(editorX + editorWidth - 44, y, 44, 20).build());
                if (option.path().equals(focusedPath)) { setFocused(field); field.setFocused(true); }
            }
            visible.add(new VisibleRow(row, y, field));
        }
        int buttonWidth = (contentWidth - 12) / 3;
        addDrawableChild(ButtonWidget.builder(Text.literal("Save changes"), button -> saveDrafts())
                .dimensions(left, height - 28, buttonWidth, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Discard edits"), button -> {
            drafts.clear(); notice = needsSave ? "Changes remain in memory; retry Save changes." : null; rebuild(null);
        }).dimensions(left + buttonWidth + 6, height - 28, buttonWidth, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), button -> close())
                .dimensions(left + (buttonWidth + 6) * 2, height - 28, buttonWidth, 20).build());
    }

    private Text enabledText() { return Text.literal("Module: " + (bridge.enabled() ? "ON" : "OFF")); }
    private static String encoded(PortableSettings.Option option) {
        return option.value() instanceof Enum<?> choice ? choice.name() : option.value() == null ? "" : String.valueOf(option.value());
    }
    private PortableSettings.Option current(String path) {
        return PortableSettings.options(bridge.settings()).stream().filter(option -> option.path().equals(path))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Option is no longer exposed: " + path));
    }
    private static String label(String path) { return path.replace('.', ' ').replace('_', ' ').replaceAll("([a-z0-9])([A-Z])", "$1 $2"); }

    private boolean persist() {
        try {
            PortableModuleRegistry.instance().save(bridge);
            needsSave = false; notice = "Saved."; return true;
        } catch (RuntimeException failure) {
            needsSave = true; error("Could not save; changes remain in memory. Retry Save changes", failure); return false;
        }
    }
    private void error(String message, RuntimeException failure) {
        notice = message + ": " + (failure.getMessage() == null ? failure.getClass().getSimpleName() : failure.getMessage());
    }
    private boolean change(String path, String value) {
        JsonObject before = bridge.save().deepCopy();
        try { PortableSettings.change(bridge.settings(), path, value); }
        catch (RuntimeException failure) {
            bridge.load(before); error("Invalid " + path, failure); return false;
        }
        needsSave = true;
        persist();
        return true;
    }
    private void applyDraft(String path) {
        if (!drafts.containsKey(path)) return;
        if (change(path, drafts.get(path))) { drafts.remove(path); rebuild(path); }
    }
    private boolean saveDrafts() {
        if (drafts.isEmpty()) return persist();
        JsonObject before = bridge.save().deepCopy();
        String path = "settings";
        try {
            for (var entry : drafts.entrySet()) {
                path = entry.getKey(); PortableSettings.change(bridge.settings(), path, entry.getValue());
            }
        } catch (RuntimeException failure) {
            bridge.load(before); error("Invalid " + path, failure); return false;
        }
        needsSave = true;
        if (!persist()) return false;
        drafts.clear(); rebuild(null); return true;
    }

    private void runAction(ModuleBridge.Action action) {
        if (client == null) return;
        client.execute(() -> {
            if (client.currentScreen != this || !saveDrafts()) return;
            refreshAfterAction = true;
            try { action.run().run(); }
            catch (RuntimeException failure) { error("Could not run " + action.label(), failure); }
            finally {
                if (client.currentScreen == this) {
                    refreshAfterAction = false;
                    rebuild(null);
                }
            }
        });
    }

    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    @Override public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
        draw.fill(0, 0, width, height, 0xF010151C);
        draw.drawCenteredTextWithShadow(textRenderer, title, width / 2, 10, 0xFFFFFFFF);
        long fields = filtered.stream().filter(row -> row.option() != null).count();
        draw.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(fields + " fields · "
                        + (filtered.size() - fields) + " actions · " + drafts.size() + " pending", contentWidth), left, 56, 0xFFB8C7D8);
        for (var row : visible) {
            draw.fill(left - 3, row.y() - 2, left + contentWidth - 9, row.y() + 33, 0x553A4657);
            var option = row.row().option();
            if (option == null) continue;
            int labelWidth = contentWidth * 43 / 100 - 8;
            draw.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(label(option.path()), labelWidth),
                    left, row.y() + 2, 0xFFE0E6EF);
            draw.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(option.path() + " · "
                            + option.type().getSimpleName(), contentWidth - 20), left, row.y() + 23, 0xFF95A8BF);
        }
        if (maxOffset() > 0) {
            int track = capacity() * 38, thumb = Math.max(14, track * capacity() / filtered.size());
            int top = 70 + (track - thumb) * offset / maxOffset();
            draw.fill(left + contentWidth - 6, 70, left + contentWidth - 2, contentBottom(), 0x604C596A);
            draw.fill(left + contentWidth - 6, top, left + contentWidth - 2, top + thumb, 0xFFA2BCD8);
        }
        if (filtered.isEmpty()) draw.drawCenteredTextWithShadow(textRenderer, Text.literal("No settings or actions match this search."), width / 2, 78, 0xFFB8C7D8);
        String status = notice == null ? bridge.limitations() : notice;
        draw.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(status, contentWidth), left, height - 43,
                needsSave ? 0xFFFFAD88 : 0xFFB8C7D8);
        super.render(draw, mouseX, mouseY, delta);
        for (var row : visible) if (row.row().option() != null && mouseX >= left && mouseX < left + contentWidth * 43 / 100
                && mouseY >= row.y() && mouseY <= row.y() + 20)
            draw.drawTooltip(textRenderer, Text.literal(row.row().option().path() + " · " + row.row().option().type().getSimpleName()), mouseX, mouseY);
        if (mouseX >= left && mouseX <= left + contentWidth && mouseY >= height - 46 && mouseY < height - 30)
            draw.drawTooltip(textRenderer, Text.literal(status), mouseX, mouseY);
    }
    private void scroll(int next) { int clamped = Math.clamp(next, 0, maxOffset()); if (clamped != offset) { offset = clamped; rebuild(null); } }
    @Override public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        if (vertical != 0) { scroll(offset + (vertical > 0 ? -3 : 3)); return true; }
        return super.mouseScrolled(x, y, horizontal, vertical);
    }
    private void scrollTo(double y) {
        int track = capacity() * 38, thumb = Math.max(14, track * capacity() / Math.max(1, filtered.size()));
        double fraction = (y - 70 - thumb / 2.0) / Math.max(1, track - thumb);
        scroll((int) Math.round(fraction * maxOffset()));
    }
    @Override public boolean mouseClicked(double x, double y, int button) {
        if (button == 0 && maxOffset() > 0 && x >= left + contentWidth - 9 && x < left + contentWidth
                && y >= 70 && y <= contentBottom()) { draggingScroll = true; scrollTo(y); return true; }
        return super.mouseClicked(x, y, button);
    }
    @Override public boolean mouseDragged(double x, double y, int button, double dx, double dy) {
        if (draggingScroll && button == 0) { scrollTo(y); return true; }
        return super.mouseDragged(x, y, button, dx, dy);
    }
    @Override public boolean mouseReleased(double x, double y, int button) {
        if (button == 0 && draggingScroll) { draggingScroll = false; return true; }
        return super.mouseReleased(x, y, button);
    }
    @Override public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (hasControlDown() && key == GLFW.GLFW_KEY_F) { setFocused(search); search.setFocused(true); return true; }
        if (key == GLFW.GLFW_KEY_PAGE_DOWN || key == GLFW.GLFW_KEY_PAGE_UP) {
            scroll(offset + (key == GLFW.GLFW_KEY_PAGE_DOWN ? capacity() : -capacity())); return true;
        }
        if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
            for (var row : visible) if (row.field() != null && row.field().isFocused()) { applyDraft(row.row().option().path()); return true; }
        }
        return super.keyPressed(key, scanCode, modifiers);
    }
    @Override public void close() { if (saveDrafts() && client != null) client.setScreen(parent); }
    @Override public boolean shouldPause() { return false; }
}
