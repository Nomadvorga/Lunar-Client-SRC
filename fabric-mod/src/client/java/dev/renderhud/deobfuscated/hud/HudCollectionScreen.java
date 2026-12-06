package dev.renderhud.deobfuscated.hud;

import dev.renderhud.deobfuscated.ModuleBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

/** Native collection editor for source-owned dynamic children and their operations. */
public final class HudCollectionScreen extends Screen {
    public record Row(String label, String detail, List<ModuleBridge.Action> actions) {}
    private final Screen parent;
    private final Supplier<List<Row>> source;
    private final List<ModuleBridge.Action> toolbar;
    private String query = "", notice = "";
    private int offset;
    private int filteredSize;
    public HudCollectionScreen(Screen parent, String title, Supplier<List<Row>> source, List<ModuleBridge.Action> toolbar) {
        super(Text.literal(title));
        this.parent = parent; this.source = source; this.toolbar = toolbar;
    }
    private int capacity() { return Math.max(1, (height - 130) / 42); }
    @Override protected void init() {
        clearChildren();
        int left = Math.max(12, (width - 650) / 2), available = width - left * 2;
        var search = addDrawableChild(new TextFieldWidget(textRenderer, left, 28, available, 20, Text.literal("Search children")));
        search.setMaxLength(256); search.setText(query);
        search.setChangedListener(value -> {
            int cursor = search.getCursor(); query = value; offset = 0; init();
            var focus = children().stream().filter(c -> c instanceof TextFieldWidget).findFirst().orElse(null);
            if (focus instanceof TextFieldWidget field) { setFocused(field); field.setFocused(true); field.setCursor(cursor, false); }
        });
        String match = query.toLowerCase(Locale.ROOT);
        List<Row> rows = source.get().stream().filter(row -> (row.label() + " " + row.detail()).toLowerCase(Locale.ROOT).contains(match)).toList();
        filteredSize = rows.size(); offset = Math.clamp(offset, 0, Math.max(0, rows.size() - capacity()));
        for (int index = offset; index < Math.min(rows.size(), offset + capacity()); index++) {
            Row row = rows.get(index); int y = 60 + (index - offset) * 42;
            int buttonWidth = Math.max(40, Math.min(100, available / Math.max(2, row.actions().size() + 2)));
            for (int actionIndex = 0; actionIndex < row.actions().size(); actionIndex++) {
                var action = row.actions().get(actionIndex);
                addDrawableChild(ButtonWidget.builder(Text.literal(action.label()), button -> run(action))
                        .dimensions(left + available - (row.actions().size() - actionIndex) * (buttonWidth + 3), y + 12, buttonWidth, 20).build());
            }
        }
        int toolbarWidth = Math.max(60, (available - 6 * toolbar.size()) / (toolbar.size() + 1));
        for (int index = 0; index < toolbar.size(); index++) {
            var action = toolbar.get(index);
            addDrawableChild(ButtonWidget.builder(Text.literal(action.label()), button -> run(action))
                    .dimensions(left + index * (toolbarWidth + 6), height - 28, toolbarWidth, 20).build());
        }
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), button -> close())
                .dimensions(left + toolbar.size() * (toolbarWidth + 6), height - 28, toolbarWidth, 20).build());
    }
    private void run(ModuleBridge.Action action) {
        try { action.run().run(); notice = ""; }
        catch (RuntimeException failure) { notice = String.valueOf(failure.getMessage()); }
        if (client.currentScreen == this) init();
    }
    @Override public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        offset = Math.clamp(offset - (int) Math.signum(vertical), 0, Math.max(0, filteredSize - capacity()));
        init(); return true;
    }
    @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        int left = Math.max(12, (width - 650) / 2);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 10, -1);
        String match = query.toLowerCase(Locale.ROOT);
        List<Row> rows = source.get().stream().filter(row -> (row.label() + " " + row.detail()).toLowerCase(Locale.ROOT).contains(match)).toList();
        for (int index = offset; index < Math.min(rows.size(), offset + capacity()); index++) {
            Row row = rows.get(index); int y = 60 + (index - offset) * 42;
            context.drawTextWithShadow(textRenderer, row.label(), left, y, -1);
            int available = width - left * 2;
            int buttonWidth = Math.max(40, Math.min(100, available / Math.max(2, row.actions().size() + 2)));
            int detailWidth = Math.max(10, available - row.actions().size() * (buttonWidth + 3) - 6);
            context.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(row.detail(), detailWidth), left, y + 12, 0xffaaaaaa);
        }
        context.drawTextWithShadow(textRenderer, notice.isEmpty() ? rows.size() + " entries · scroll to browse" : notice,
                left, height - 43, notice.isEmpty() ? 0xffaaaaaa : 0xffff7777);
    }
    @Override public void close() { client.setScreen(parent); }
}
