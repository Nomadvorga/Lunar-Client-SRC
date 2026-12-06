package dev.renderhud.deobfuscated.settings;

import dev.renderhud.client.RenderHudClient;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/** Searchable native routes and explicit disabled source-status rows. */
public final class DeobfuscatedSettingsScreen extends Screen {
    private record Row(String id, String name, String status, String detail, boolean nativeSettings) {}
    private final Screen parent;
    private TextFieldWidget search;
    private String query = "";
    private int page;
    private boolean includeSource = true;
    private final List<ButtonWidget> rowButtons = new ArrayList<>();
    private List<Row> rows = List.of();
    private ButtonWidget previous, next, sourceToggle;
    private java.util.Set<String> registeredIds = java.util.Set.of();

    public DeobfuscatedSettingsScreen(Screen parent) { super(Text.literal("Module settings")); this.parent = parent; }
    @Override protected void init() {
        int w = Math.max(180, Math.min(580, width - 24)), x = (width - w) / 2;
        rowButtons.clear();
        search = addDrawableChild(new TextFieldWidget(textRenderer, x, 34, w, 20, Text.literal("Search modules and status")));
        search.setMaxLength(128); search.setText(query);
        search.setChangedListener(value -> { query = value; page = 0; rebuildRows(); });
        for (int n = 0; n < pageSize(); n++) {
            int index = n;
            rowButtons.add(addDrawableChild(ButtonWidget.builder(Text.empty(), button -> {
                int at = page * pageSize() + index;
                if (at < rows.size() && rows.get(at).nativeSettings())
                    RenderHudClient.instance().openModuleSettings(rows.get(at).id(), this);
            }).dimensions(x, 62 + n * 34, w, 20).build()));
        }
        int buttonY = height - 30, narrow = Math.max(44, (w - 18) / 4);
        previous = addDrawableChild(ButtonWidget.builder(Text.literal("<"), button -> { page--; rebuildRows(); })
                .dimensions(x, buttonY, narrow, 20).build());
        next = addDrawableChild(ButtonWidget.builder(Text.literal(">"), button -> { page++; rebuildRows(); })
                .dimensions(x + narrow + 6, buttonY, narrow, 20).build());
        sourceToggle = addDrawableChild(ButtonWidget.builder(Text.empty(), button -> {
            includeSource = !includeSource; page = 0; rebuildRows();
        }).dimensions(x + (narrow + 6) * 2, buttonY, narrow, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(x + (narrow + 6) * 3, buttonY, narrow, 20).build());
        rebuildRows();
    }
    private int pageSize() { return Math.max(1, (height - 114) / 34); }
    private void rebuildRows() {
        var all = new LinkedHashMap<String, Row>();
        for (var module : RenderHudClient.instance().nativeSettingsModules())
            all.put(module.id(), new Row(module.id(), module.name(), "Native settings", "", true));
        for (var bridge : PortableModuleRegistry.instance().entries())
            all.put(bridge.id(), new Row(bridge.id(), DeobfuscatedSettingsCatalog.moduleName(bridge),
                    "Registered adapter", bridge.limitations(), true));
        for (var module : DeobfuscatedSettingsCatalog.nativeModules())
            all.put(module.id(), new Row(module.id(), module.name(), "Native settings", module.description(), true));
        if (includeSource) for (var source : DeobfuscatedSettingsCatalog.sourceStatuses())
            all.putIfAbsent(source.id(), new Row(source.id(), source.name(), source.status(), source.detail(), false));
        String normalized = query.strip().toLowerCase(Locale.ROOT);
        rows = all.values().stream().filter(row -> (row.id() + " " + row.name() + " " + row.status() + " " + row.detail())
                        .toLowerCase(Locale.ROOT).contains(normalized))
                .sorted(Comparator.comparing(Row::nativeSettings).reversed().thenComparing(Row::name, String.CASE_INSENSITIVE_ORDER)).toList();
        page = Math.max(0, Math.min(page, Math.max(0, (rows.size() - 1) / pageSize())));
        for (int n = 0; n < rowButtons.size(); n++) {
            var button = rowButtons.get(n);
            int at = page * pageSize() + n;
            button.visible = at < rows.size();
            if (button.visible) {
                var row = rows.get(at); button.active = row.nativeSettings();
                button.setMessage(Text.literal(textRenderer.trimToWidth(row.name() + (row.nativeSettings() ? " — Open settings" : " — No Fabric screen"), button.getWidth() - 12)));
                button.setTooltip(net.minecraft.client.gui.tooltip.Tooltip.of(Text.literal(row.status() + (row.detail().isBlank() ? "" : ": " + row.detail()))));
            }
        }
        previous.active = page > 0; next.active = (page + 1) * pageSize() < rows.size();
        sourceToggle.setMessage(Text.literal(includeSource ? "Source: ON" : "Source: OFF"));
        registeredIds = DeobfuscatedSettingsCatalog.bridgeIds();
    }
    @Override public void tick() {
        if (!registeredIds.equals(DeobfuscatedSettingsCatalog.bridgeIds())) rebuildRows();
    }
    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    @Override public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
        draw.fill(0, 0, width, height, 0xF010151C);
        draw.drawCenteredTextWithShadow(textRenderer, title, width / 2, 9, 0xFFFFFFFF);
        draw.drawCenteredTextWithShadow(textRenderer, Text.literal("Installed modules open settings. Unavailable sources have disabled actions."), width / 2, 22, 0xFFB8C7D8);
        super.render(draw, mouseX, mouseY, delta);
        for (int n = 0; n < rowButtons.size(); n++) {
            int at = page * pageSize() + n;
            if (at >= rows.size()) break;
            Row row = rows.get(at);
            draw.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(row.status() + (row.nativeSettings() ? "" : " · settings unavailable"), rowButtons.get(n).getWidth()),
                    rowButtons.get(n).getX() + 2, rowButtons.get(n).getY() + 22, row.nativeSettings() ? 0xFF8CD8B1 : 0xFFD8BA83);
        }
        draw.drawCenteredTextWithShadow(textRenderer, Text.literal(rows.size() + " entries · page " + (page + 1) + "/" + Math.max(1, (rows.size() + pageSize() - 1) / pageSize())),
                width / 2, height - 44, 0xFFB8C7D8);
    }
    @Override public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        if (vertical != 0) { page += vertical > 0 ? -1 : 1; rebuildRows(); return true; }
        return super.mouseScrolled(x, y, horizontal, vertical);
    }
    @Override public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (key == GLFW.GLFW_KEY_ESCAPE) { close(); return true; }
        if (hasControlDown() && key == GLFW.GLFW_KEY_F) { setFocused(search); search.setFocused(true); return true; }
        if (key == GLFW.GLFW_KEY_PAGE_DOWN || key == GLFW.GLFW_KEY_PAGE_UP) {
            page += key == GLFW.GLFW_KEY_PAGE_DOWN ? 1 : -1; rebuildRows(); return true;
        }
        return super.keyPressed(key, scanCode, modifiers);
    }
    @Override public void close() { if (client != null) client.setScreen(parent); }
    @Override public boolean shouldPause() { return false; }
}
