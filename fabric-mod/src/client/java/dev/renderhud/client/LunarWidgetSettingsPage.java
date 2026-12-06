package dev.renderhud.client;

import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.client.mixin.TextFieldWidgetSettingsAccessor;
import dev.renderhud.deobfuscated.hud.HudCollectionScreen;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import org.lwjgl.glfw.GLFW;
import net.minecraft.text.Text;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.HashSet;
import java.util.Locale;
import java.util.function.Supplier;

/** Presents an initialized recovered editor through Lunar without replacing its validation or save policy. */
final class LunarWidgetSettingsPage implements NativeModuleSettings.Page {
    private static final String CAPTURE = "editor:capture", PREVIOUS = "editor:previous", NEXT = "editor:next";
    private final Screen screen;
    private final String id;
    private final Map<String, ClickableWidget> widgets = new LinkedHashMap<>();
    private List<NativeModuleSettings.Option> options = List.of();
    private boolean captureKeys;

    LunarWidgetSettingsPage(Screen screen) {
        this.screen = screen;
        id = "editor:" + screen.getClass().getName() + ":" + Integer.toHexString(System.identityHashCode(screen));
        refresh();
    }

    Screen screen() { return screen; }

    void closeEditor() {
        if (screen instanceof ConfirmScreen) {
            String no = Text.translatable("gui.no").getString(), cancel = Text.translatable("gui.cancel").getString();
            for (var entry : widgets.entrySet()) {
                String label = entry.getValue().getMessage().getString();
                if (label.equals(no) || label.equals(cancel)) { performAction(entry.getKey()); return; }
            }
        }
        screen.close();
    }

    void refresh() {
        List<NativeModuleSettings.Option> next = new ArrayList<>();
        widgets.clear();
        List<? extends Element> children = screen.children();
        Map<Integer, HudCollectionScreen.Row> rowContext = collectionRows();
        var describedRows = new HashSet<Integer>();
        for (int index = 0; index < children.size(); index++) {
            if (!(children.get(index) instanceof ClickableWidget widget) || !widget.visible) continue;
            String widgetId = "widget:" + index;
            String label = widget.getMessage().getString();
            if (label.isBlank()) label = widget instanceof TextFieldWidget ? "Value" : "Action";
            HudCollectionScreen.Row context = rowContext.get(widget.getY());
            if (context != null) {
                if (describedRows.add(widget.getY())) next.add(NativeModuleSettings.Option.action("context:" + widget.getY(),
                        context.label() + (context.detail().isBlank() ? "" : " · " + context.detail())));
                label += " · " + context.label();
            }
            widgets.put(widgetId, widget);
            next.add(widget instanceof TextFieldWidget field
                    ? NativeModuleSettings.Option.text(widgetId, label, ((TextFieldWidgetSettingsAccessor) field).renderhud$getMaxLength())
                    : NativeModuleSettings.Option.action(widgetId, label));
        }
        if (canScroll()) {
            next.add(NativeModuleSettings.Option.action(PREVIOUS, "Previous editor entries"));
            next.add(NativeModuleSettings.Option.action(NEXT, "More editor entries"));
        }
        if (widgets.isEmpty() && !canScroll()) {
            // Recovered binding editors intentionally have no widgets and consume the next key themselves.
            captureKeys = true;
            next.add(NativeModuleSettings.Option.action(CAPTURE, "Press a key · Backspace clears · Escape cancels"));
        }
        options = List.copyOf(next);
    }

    @Override public String id() { return id; }
    @Override public String title() { return screen.getTitle().getString(); }
    @Override public String description() {
        String status = status();
        if (!status.isBlank()) return status;
        if (screen instanceof ConfirmScreen) return screen.getNarratedTitle().getString();
        return capturingInput() ? "Press a key to bind it. Escape cancels."
                : "Edit values, then use this editor's Apply or Save controls.";
    }
    @Override public List<NativeModuleSettings.Option> options() { return options; }
    @Override public Object value(String id) {
        ClickableWidget widget = widgets.get(id);
        return widget instanceof TextFieldWidget field ? field.getText() : widget == null ? "" : widget.getMessage().getString();
    }
    @Override public Object defaultValue(String id) { return value(id); }
    @Override public boolean canReset(String id) { return false; }
    @Override public boolean enabled(String id) {
        if (id.startsWith("context:")) return false;
        ClickableWidget widget = widgets.get(id);
        return widget == null || widget.visible && widget.active;
    }
    @Override public void update(String id, String encoded) {
        if (enabled(id) && widgets.get(id) instanceof TextFieldWidget field) field.setText(encoded);
        refresh();
    }
    @Override public void reset(String id) { }
    @Override public void resetAll() { }
    @Override public void performAction(String id) {
        if (CAPTURE.equals(id)) { captureKeys = true; return; }
        if (PREVIOUS.equals(id) || NEXT.equals(id)) {
            screen.mouseScrolled(0, 0, 0, PREVIOUS.equals(id) ? 1 : -1);
        } else {
            ClickableWidget widget = widgets.get(id);
            if (widget == null || !widget.visible || !widget.active) return;
            // onClick preserves CyclingButtonWidget and any other recovered clickable widget semantics.
            widget.onClick(widget.getX() + widget.getWidth() / 2.0, widget.getY() + widget.getHeight() / 2.0);
        }
        refresh();
    }
    @Override public boolean keyPressed(int key, int scan, int modifiers) {
        if (!capturingInput() && key != GLFW.GLFW_KEY_PAGE_DOWN && key != GLFW.GLFW_KEY_PAGE_UP) return false;
        boolean handled = screen.keyPressed(key, scan, modifiers);
        refresh();
        return handled;
    }
    @Override public boolean mousePressed(int button) {
        if (!capturesMouse()) return false;
        boolean handled = screen.mouseClicked(0, 0, button);
        refresh();
        return handled;
    }
    @Override public void tick() { screen.tick(); refresh(); }

    boolean capturingInput() { return captureKeys || Boolean.TRUE.equals(member("listening")) || Boolean.TRUE.equals(member("binding")); }
    boolean capturesMouse() {
        return Boolean.TRUE.equals(member("listening")) || Boolean.TRUE.equals(member("binding"))
                || captureKeys && declaresHandler(double.class, double.class, int.class);
    }

    private boolean declaresHandler(Class<?>... parameters) {
        for (Class<?> type = screen.getClass(); type != null && type != Screen.class; type = type.getSuperclass()) {
            for (var method : type.getDeclaredMethods()) {
                if (method.getReturnType() == boolean.class && java.util.Arrays.equals(method.getParameterTypes(), parameters)) return true;
            }
        }
        return false;
    }

    /** Collection labels/details were drawn as text by the old editor rather than stored in its buttons. */
    private Map<Integer, HudCollectionScreen.Row> collectionRows() {
        if (!(screen instanceof HudCollectionScreen) || !(member("source") instanceof Supplier<?> source)
                || !(source.get() instanceof List<?> rows)) return Map.of();
        String query = member("query") instanceof String value ? value.toLowerCase(Locale.ROOT) : "";
        int offset = member("offset") instanceof Integer value ? value : 0;
        List<HudCollectionScreen.Row> filtered = rows.stream().filter(HudCollectionScreen.Row.class::isInstance)
                .map(HudCollectionScreen.Row.class::cast)
                .filter(row -> (row.label() + " " + row.detail()).toLowerCase(Locale.ROOT).contains(query)).toList();
        Map<Integer, HudCollectionScreen.Row> result = new LinkedHashMap<>();
        for (int i = offset; i < filtered.size(); i++) result.put(72 + (i - offset) * 42, filtered.get(i));
        return result;
    }

    private Object member(String name) {
        for (Class<?> type = screen.getClass(); type != null && type != Screen.class; type = type.getSuperclass()) {
            try {
                Field field = type.getDeclaredField(name);
                if (field.trySetAccessible()) return field.get(screen);
            } catch (ReflectiveOperationException | RuntimeException ignored) { }
        }
        return null;
    }

    private boolean canScroll() {
        // Inspect the signature so this also works after Minecraft method names are remapped for production.
        return declaresHandler(double.class, double.class, double.class, double.class);
    }

    /** Older editors catch validation failures into a notice; expose that same feedback in the Lunar header. */
    private String status() {
        if (member("notice") instanceof String notice && !notice.isBlank()) return notice;
        return member("error") instanceof String error ? error : "";
    }
}
