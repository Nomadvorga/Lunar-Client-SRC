package dev.renderhud.deobfuscated.model;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.lunarmodules.core.ChromaColor;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Edits complete codec payloads so records and observable option wrappers retain their owners. */
public final class ModelOptionsScreen extends Screen {
    private record Row(String path, JsonPrimitive value) {}
    private final Screen parent;
    private final ModuleBridge bridge;
    private List<Row> rows = List.of();
    private int page;
    private String notice = "";

    private ModelOptionsScreen(Screen parent, ModuleBridge bridge) {
        super(Text.literal(bridge.sourceId().replace('_', ' ') + " settings"));
        this.parent = parent; this.bridge = bridge;
    }
    public static void open(String id) {
        var c = MinecraftClient.getInstance();
        c.setScreen(new ModelOptionsScreen(c.currentScreen, PortableModuleRegistry.instance().find(id)));
    }
    private int capacity() { return Math.max(1, (height - 115) / 32); }
    private int pages() { return Math.max(1, (rows.size() + capacity() - 1) / capacity()); }
    @Override protected void init() {
        clearChildren();
        var values = new ArrayList<Row>(); collect(bridge.save(), "", values); rows = List.copyOf(values);
        page = Math.clamp(page, 0, pages() - 1);
        int left = Math.max(10, width / 2 - 290), total = Math.min(580, width - 20);
        int editorX = left + total / 2, editorWidth = total - total / 2;
        for (int i = page * capacity(); i < Math.min(rows.size(), (page + 1) * capacity()); i++) {
            Row row = rows.get(i); int y = 40 + (i % capacity()) * 32;
            String text = row.value().getAsString(); List<String> choices = choices(row.path());
            if (text.equals("true") || text.equals("false")) {
                addDrawableChild(ButtonWidget.builder(Text.literal(Boolean.parseBoolean(text) ? "ON" : "OFF"), b ->
                        change(row, new JsonPrimitive(!Boolean.parseBoolean(text))))
                        .dimensions(editorX, y, editorWidth, 20).build());
            } else if (!choices.isEmpty()) {
                addDrawableChild(ButtonWidget.builder(Text.literal(text), b -> {
                    int next = Math.floorMod(choices.indexOf(text) + (hasShiftDown() ? -1 : 1), choices.size());
                    change(row, new JsonPrimitive(choices.get(next)));
                }).dimensions(editorX, y, editorWidth, 20).build());
            } else {
                TextFieldWidget field = addDrawableChild(new TextFieldWidget(textRenderer, editorX, y, Math.max(30, editorWidth - 52), 20, Text.literal(row.path())));
                field.setMaxLength(256); field.setText(text);
                addDrawableChild(ButtonWidget.builder(Text.literal("Apply"), b -> {
                    try {
                        boolean number = row.value().isNumber() || bridge.id().equals("3d-skins") && !row.path().equals("enabled");
                        JsonPrimitive value;
                        if (number) {
                            double parsed = Double.parseDouble(field.getText());
                            if (!Double.isFinite(parsed) || !Float.isFinite((float) parsed)) throw new IllegalArgumentException("Enter a finite number");
                            if (row.path().endsWith(".sneakSpeed") && (parsed < 0 || parsed > 2)) throw new IllegalArgumentException("Sneak speed must be between 0 and 2");
                            boolean integer = row.path().equals("renderDistanceLod") || row.value().isNumber() && row.value().getAsString().matches("-?\\d+");
                            value = integer ? new JsonPrimitive(new java.math.BigDecimal(field.getText()).intValueExact()) : new JsonPrimitive(parsed);
                        } else value = new JsonPrimitive(field.getText());
                        change(row, value);
                    } catch (RuntimeException failure) { notice = failure.getMessage(); }
                }).dimensions(editorX + editorWidth - 48, y, 48, 20).build());
            }
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Previous"), b -> { page--; init(); }).dimensions(left, height - 50, 85, 20).build()).active = page > 0;
        addDrawableChild(ButtonWidget.builder(Text.literal("Next"), b -> { page++; init(); }).dimensions(left + 90, height - 50, 85, 20).build()).active = page + 1 < pages();
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> close()).dimensions(left + total - 85, height - 50, 85, 20).build());
    }
    private void collect(JsonObject object, String prefix, List<Row> values) {
        object.entrySet().forEach(entry -> {
            String path = prefix + entry.getKey();
            // Version 28 has exactly the two modern children. Retain legacy configuration in storage.
            if (bridge.id().equals("one-seven-visuals") && (path.startsWith("legacyItems") || path.startsWith("legacyAnimations"))) return;
            if (entry.getValue().isJsonObject()) collect(entry.getValue().getAsJsonObject(), path + ".", values);
            else if (entry.getValue().isJsonPrimitive()) values.add(new Row(path, entry.getValue().getAsJsonPrimitive()));
        });
    }
    private static List<String> choices(String path) {
        if (path.equals("glint")) return List.of("all", "inventoryOnly", "none");
        if (path.equals("hideEndportals")) return List.of("Always", "Skyblock Only", "Never");
        if (path.endsWith("chromaType")) return Arrays.stream(ChromaColor.Type.values()).map(Enum::name).toList();
        return List.of();
    }
    private void change(Row row, JsonElement value) {
        JsonObject before = bridge.save().deepCopy(), updated = before.deepCopy();
        String[] path = row.path().split("\\."); JsonObject owner = updated;
        for (int i = 0; i < path.length - 1; i++) owner = owner.getAsJsonObject(path[i]);
        owner.add(path[path.length - 1], value);
        try { bridge.load(updated); }
        catch (RuntimeException failure) {
            bridge.load(before); notice = failure.getMessage(); return;
        }
        try { PortableModuleRegistry.instance().save(bridge); notice = "Saved"; }
        catch (RuntimeException failure) { notice = "Changed in memory; save failed: " + failure.getMessage(); }
        init();
    }
    @Override public void close() { client.setScreen(parent); }
    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0xf0181a20);
        int left = Math.max(10, width / 2 - 290), labelWidth = Math.min(580, width - 20) / 2 - 6;
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 12, -1);
        for (int i = page * capacity(); i < Math.min(rows.size(), (page + 1) * capacity()); i++)
            context.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(rows.get(i).path(), labelWidth), left, 46 + (i % capacity()) * 32, -1);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal((page + 1) + "/" + pages()), width / 2, height - 44, -1);
        context.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(notice, width - 20), 10, height - 20, 0xffb8c7d8);
        super.render(context, mouseX, mouseY, delta);
    }
}
