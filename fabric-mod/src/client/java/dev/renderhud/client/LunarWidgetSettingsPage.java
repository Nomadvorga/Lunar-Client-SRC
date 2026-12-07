package dev.renderhud.client;

import dev.renderhud.client.mixin.TextFieldWidgetSettingsAccessor;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.hud.HudCollectionScreen;
import dev.renderhud.deobfuscated.model.ModelOptionsScreen;
import dev.renderhud.deobfuscated.settings.PortableModuleSettingsScreen;
import dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages;
import dev.renderhud.inventorypack.pack.FabricPackOrganizerScreen;
import dev.renderhud.inventorypack.settings.InventoryModuleSettingsPages;
import dev.renderhud.inventorypack.settings.NativeInventorySettingsScreen;
import dev.renderhud.menu.NativeModuleSettings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.ParentElement;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.CheckboxWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Adapts a recovered screen without changing its parent, confirmation callback or save policy. */
final class LunarWidgetSettingsPage implements NativeModuleSettings.Page {
    private static final String CAPTURE = "editor:capture", PREVIOUS = "editor:previous", NEXT = "editor:next";
    private static final String HUD_KEY_CAPTURE = "dev.renderhud.deobfuscated.hud.KeyCaptureScreen";
    private static final String INTERFACE_KEY_CAPTURE = "dev.renderhud.deobfuscated.interfacehud.BindingScreen";
    private static final String COMMUNICATION_KEY_CAPTURE = "dev.renderhud.deobfuscated.communication.BindingScreen";

    private record Control(NativeModuleSettings.Option option, ClickableWidget widget,
                           Supplier<?> read, Consumer<String> write, Runnable action) { }
    private record CollectionRow(int index, HudCollectionScreen.Row row) { }

    private final Screen screen;
    private final String id;
    private final NativeModuleSettings.Page sourcePage;
    private final NativeModuleSettings.Page metadataPage;
    private final Map<String, Control> controls = new LinkedHashMap<>();
    private final Map<String, Object> widgetDefaults = new LinkedHashMap<>();
    private List<NativeModuleSettings.Option> options = List.of();
    private List<NativeModuleSettings.Node> nodes = List.of();

    LunarWidgetSettingsPage(Screen screen) {
        this.screen = java.util.Objects.requireNonNull(screen, "screen");
        id = "editor:" + screen.getClass().getName() + ":" + Integer.toHexString(System.identityHashCode(screen));
        sourcePage = sourcePage(screen);
        metadataPage = settingsBean() != null && member(screen, "owner") instanceof ModuleBridge owner
                && settingsBean() == owner.settings() ? RecoveredModuleSettingsPages.create(owner.id()) : null;
        refresh();
    }

    Screen screen() { return screen; }

    /** Called by the shell when its viewport changes; keep native draft fields across screen reinitialization. */
    void resizeEditor(MinecraftClient client, int width, int height) {
        if (screen.width == width && screen.height == height) return;
        Map<String, String> drafts = new LinkedHashMap<>();
        controls.forEach((key, control) -> {
            if (control.widget() instanceof TextFieldWidget field) drafts.put(key, field.getText());
        });
        screen.resize(client, width, height);
        refresh();
        drafts.forEach((key, value) -> {
            Control control = controls.get(key);
            if (control != null && control.widget() instanceof TextFieldWidget field && !field.getText().equals(value))
                field.setText(value);
        });
        refresh();
    }

    void closeEditor() {
        // ConfirmScreen.close() has no negative callback. Its Escape handler invokes that callback exactly once,
        // including custom button labels and the period in which its buttons are temporarily disabled.
        if (screen instanceof ConfirmScreen) screen.keyPressed(GLFW.GLFW_KEY_ESCAPE, 0, 0);
        else screen.close();
    }

    /** Source-owned page adapters expose ranges/defaults that cannot be reconstructed from button captions. */
    private static NativeModuleSettings.Page sourcePage(Screen screen) {
        if (screen instanceof PortableModuleSettingsScreen || screen instanceof ModelOptionsScreen) {
            Object owner = member(screen, "bridge");
            if (!(owner instanceof ModuleBridge bridge)) throw new IllegalStateException("Editor has no module owner");
            NativeModuleSettings.Page page = RecoveredModuleSettingsPages.create(bridge.id());
            if (page == null) throw new IllegalStateException("Editor module is no longer registered: " + bridge.id());
            return page;
        }
        if (screen instanceof NativeInventorySettingsScreen) {
            String child = (String) member(screen, "child");
            String module = child == null ? "inventory-mod" : switch (child) {
                case "SLOT_LOCKING" -> "slot-locking";
                case "SLOT_BINDING" -> "slot-binding";
                case "INVENTORY_HUD" -> "inventory-hud";
                case "INVENTORY_SEARCH" -> "inventory-search";
                default -> throw new IllegalArgumentException("Unknown Inventory child: " + child);
            };
            return InventoryModuleSettingsPages.create(module);
        }
        if (screen instanceof FabricPackOrganizerScreen) return InventoryModuleSettingsPages.create("pack-organizer");
        return null;
    }

    void refresh() {
        if (sourcePage != null) {
            options = List.copyOf(sourcePage.options());
            nodes = List.copyOf(sourcePage.nodes());
            return;
        }
        controls.clear();
        List<NativeModuleSettings.Node> nextNodes = new ArrayList<>();
        Map<Integer, CollectionRow> rowContext = collectionRows();
        Map<Integer, List<NativeModuleSettings.Node>> rowNodes = new LinkedHashMap<>();
        List<NativeModuleSettings.Node> section = null;
        String sectionId = null, sectionLabel = null;
        Map<String, ClickableWidget> widgets = new LinkedHashMap<>();
        collectWidgets(screen.children(), "widget:", widgets);
        for (var entry : widgets.entrySet()) {
            ClickableWidget widget = entry.getValue();
            if (!widget.visible) continue;
            String widgetId = entry.getKey();
            String label = widget.getMessage().getString();
            if (isCommunicationLabel(widget)) {
                if (section != null) nextNodes.add(new NativeModuleSettings.Group(sectionId, sectionLabel, section, true));
                section = new ArrayList<>(); sectionId = "section:" + widgetId; sectionLabel = label;
                continue;
            }
            Control control = control(widgetId, widget, label.isBlank() ? "Value" : label);
            controls.put(widgetId, control);
            widgetDefaults.putIfAbsent(widgetId, control.read() == null ? null : control.read().get());
            NativeModuleSettings.Node node = new NativeModuleSettings.Item(control.option());
            if (rowContext.containsKey(widget.getY())) rowNodes.computeIfAbsent(widget.getY(), ignored -> new ArrayList<>()).add(node);
            else if (section != null) section.add(node);
            else nextNodes.add(node);
        }
        if (section != null) nextNodes.add(new NativeModuleSettings.Group(sectionId, sectionLabel, section, true));
        // Collection details belong to row headings. They are never fake, disabled actions.
        rowContext.forEach((y, context) -> {
            var row = context.row();
            String label = row.label() + (row.detail().isBlank() ? "" : " · " + row.detail());
            nextNodes.add(new NativeModuleSettings.Group("entry:" + context.index(), label,
                    rowNodes.getOrDefault(y, List.of()), true));
        });
        if (canScroll()) {
            addAction(nextNodes, PREVIOUS, "Previous entries", () -> scroll(1));
            addAction(nextNodes, NEXT, "More entries", () -> scroll(-1));
        }
        if (immediateKeyCapture()) {
            var option = NativeModuleSettings.Option.keybind(CAPTURE, "Choose binding");
            controls.put(CAPTURE, new Control(option, null, () -> "Press a key", null, () -> screen.setFocused(null)));
            nextNodes.add(new NativeModuleSettings.Item(option));
        }
        options = controls.values().stream().map(Control::option).toList();
        nodes = List.copyOf(nextNodes);
    }

    private void addAction(List<NativeModuleSettings.Node> nodes, String id, String label, Runnable action) {
        var option = NativeModuleSettings.Option.action(id, label);
        controls.put(id, new Control(option, null, () -> "", null, action));
        nodes.add(new NativeModuleSettings.Item(option));
    }

    private static void collectWidgets(List<? extends Element> children, String prefix, Map<String, ClickableWidget> result) {
        for (int index = 0; index < children.size(); index++) {
            Element child = children.get(index);
            String id = prefix + index;
            if (child instanceof ClickableWidget widget) result.put(id, widget);
            else if (child instanceof ParentElement parent) collectWidgets(parent.children(), id + ":", result);
        }
    }

    private Control control(String id, ClickableWidget widget, String label) {
        if (widget instanceof TextFieldWidget field) {
            NativeModuleSettings.Option option = fieldOption(id, field, label);
            return new Control(option, field, () -> fieldValue(option, field), encoded -> {
                String value = encoded;
                if (option.kind() == NativeModuleSettings.Kind.COLOR) {
                    int color = NativeSettingsValues.color(((Number) fieldValue(option, field)).intValue(), encoded);
                    value = settingsBean() == null ? String.format(Locale.ROOT, "%06X", color & 0xFFFFFF) : Integer.toString(color);
                }
                else if (option.kind() == NativeModuleSettings.Kind.SLIDER || option.kind() == NativeModuleSettings.Kind.NUMBER) {
                    double number = Double.parseDouble(encoded);
                    if (!Double.isFinite(number)) throw new IllegalArgumentException("Enter a finite number");
                    if (option.kind() == NativeModuleSettings.Kind.SLIDER && (number < option.min() || number > option.max()))
                        throw new IllegalArgumentException("Value is outside the editor's range");
                    if (option.kind() == NativeModuleSettings.Kind.SLIDER && option.step() == 1)
                        value = Integer.toString(NativeSettingsValues.integer(encoded));
                }
                field.setText(value);
                if (!field.getText().equals(value)) throw new IllegalArgumentException("The editor rejected this value");
                applyField(field);
            }, null);
        }
        PortableSettings.Option setting = scalarButton(label);
        if (setting != null) {
            var option = setting.type() == boolean.class || setting.type() == Boolean.class
                    ? NativeModuleSettings.Option.toggle(id, settingLabel(setting.path()))
                    : NativeModuleSettings.Option.choice(id, settingLabel(setting.path()), setting.choices());
            return new Control(option, widget, () -> liveSetting(setting.path()).value(), value -> {
                if (option.kind() == NativeModuleSettings.Kind.TOGGLE) booleanValue(value);
                else if (!option.choices().contains(value)) throw new IllegalArgumentException("Unknown choice: " + value);
                int attempts = Math.max(1, option.choices().size());
                for (int i = 0; !encoded(liveSetting(setting.path()).value()).equals(value) && i < attempts; i++) {
                    ClickableWidget current = settingsButton(setting.path());
                    if (!current.active || !current.visible) throw new IllegalStateException("This setting is not available");
                    click(current);
                }
                if (!encoded(liveSetting(setting.path()).value()).equals(value))
                    throw new IllegalStateException(status().isBlank() ? "The editor rejected this value" : status());
            }, null);
        }
        if (booleanButton(label)) {
            String prefix = label.substring(0, label.lastIndexOf(": "));
            Supplier<Boolean> read = () -> {
                ModuleBridge owner = capturedOwner();
                return prefix.equals("Module") && owner != null ? owner.enabled()
                        : booleanCaption(buttonWithPrefix(prefix).getMessage().getString());
            };
            return new Control(NativeModuleSettings.Option.toggle(id, prefix), widget, read, value -> {
                boolean desired = booleanValue(value);
                if (read.get() != desired) click(buttonWithPrefix(prefix));
                if (read.get() != desired) throw new IllegalStateException(status().isBlank() ? "The editor rejected this value" : status());
            }, null);
        }
        if (label.startsWith("Type: ") && member(screen, "type") instanceof Enum<?> choice) {
            List<String> values = Arrays.stream(choice.getDeclaringClass().getEnumConstants()).map(value -> ((Enum<?>) value).name()).toList();
            return new Control(NativeModuleSettings.Option.choice(id, "Type", values), widget,
                    () -> ((Enum<?>) member(screen, "type")).name(), value -> {
                if (!values.contains(value)) throw new IllegalArgumentException("Unknown choice: " + value);
                for (int i = 0; !((Enum<?>) member(screen, "type")).name().equals(value) && i < values.size(); i++)
                    click(buttonWithPrefix("Type"));
                if (!((Enum<?>) member(screen, "type")).name().equals(value)) throw new IllegalStateException("The editor rejected this choice");
            }, null);
        }
        if (widget instanceof CheckboxWidget checkbox) {
            return new Control(NativeModuleSettings.Option.toggle(id, label), widget, checkbox::isChecked,
                    encoded -> { if (booleanValue(encoded) != checkbox.isChecked()) checkbox.onPress(); }, null);
        }
        if (widget instanceof CyclingButtonWidget<?> cycling) {
            List<?> values = cyclingValues(cycling);
            String optionLabel = ((Text) typedMember(cycling, CyclingButtonWidget.class, Text.class)).getString();
            if (optionLabel.isBlank()) optionLabel = label;
            var option = cycling.getValue() instanceof Boolean ? NativeModuleSettings.Option.toggle(id, optionLabel)
                    : NativeModuleSettings.Option.choice(id, optionLabel, values.stream().map(LunarWidgetSettingsPage::encoded).toList());
            return new Control(option, widget, () -> cycling.getValue() instanceof Boolean bool ? bool : encoded(cycling.getValue()), value -> {
                if (option.kind() == NativeModuleSettings.Kind.TOGGLE) booleanValue(value);
                List<?> live = cyclingValues(cycling);
                int target = -1;
                for (int i = 0; i < live.size(); i++) if (encoded(live.get(i)).equals(value)) { target = i; break; }
                if (target < 0) throw new IllegalArgumentException("Unknown choice: " + value);
                int steps = Math.floorMod(target - live.indexOf(cycling.getValue()), live.size());
                // onPress invokes the recovered update callback; changing the private value alone would skip persistence.
                for (int i = 0; i < steps; i++) cycling.onPress();
            }, null);
        }
        if (widget instanceof SliderWidget slider) {
            // Vanilla stores the normalized slider value; source-specific units/ranges use sourcePage above.
            var option = NativeModuleSettings.Option.slider(id, label, 0, 1, 1.0 / Math.max(1, widget.getWidth() - 8));
            return new Control(option, widget, () -> typedMember(slider, SliderWidget.class, double.class), value -> {
                double normalized = Double.parseDouble(value);
                if (!Double.isFinite(normalized) || normalized < 0 || normalized > 1)
                    throw new IllegalArgumentException("Slider value must be between zero and one");
                slider.onClick(widget.getX() + 4 + normalized * (widget.getWidth() - 8), widget.getY() + widget.getHeight() / 2.0);
            }, null);
        }
        boolean keybind = communicationBinding() && label.equals("Listen for key or mouse button")
                || communicationHotkey() && label.startsWith("Bind: ");
        var option = keybind ? NativeModuleSettings.Option.keybind(id, "Choose binding") : NativeModuleSettings.Option.action(id, label);
        return new Control(option, widget, () -> keybind && capturingInput() ? "Press a key or mouse button" : widget.getMessage().getString(),
                null, () -> click(widget));
    }

    private NativeModuleSettings.Option fieldOption(String id, TextFieldWidget field, String label) {
        if (settingsBean() != null) {
            PortableSettings.Option setting = liveSetting(label);
            NativeModuleSettings.Option metadata = metadata(label);
            if (metadata != null) return new NativeModuleSettings.Option(id, metadata.label(), metadata.kind(),
                    metadata.min(), metadata.max(), metadata.step(), metadata.choices());
            if (setting.value() instanceof Number) {
                String leaf = label.substring(label.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
                if (setting.type() == int.class && (leaf.endsWith("color") || leaf.equals("argb") || leaf.equals("rgb")))
                    return NativeModuleSettings.Option.color(id, settingLabel(label));
                return NativeModuleSettings.Option.number(id, settingLabel(label));
            }
            return NativeModuleSettings.Option.text(id, settingLabel(label), ((TextFieldWidgetSettingsAccessor) field).renderhud$getMaxLength());
        }
        String type = screen.getClass().getSimpleName();
        if (type.equals("TimerDurationScreen")) {
            if (label.equals("Hours")) return NativeModuleSettings.Option.slider(id, label, 0, 23, 1);
            if (label.equals("Minutes") || label.equals("Seconds")) return NativeModuleSettings.Option.slider(id, label, 0, 59, 1);
        }
        if (type.equals("NavigationWaypointScreen")) {
            if (label.equals("RGB hex")) return NativeModuleSettings.Option.color(id, "Color");
            if (label.equals("X") || label.equals("Y") || label.equals("Z")) return NativeModuleSettings.Option.number(id, label);
        }
        if (type.equals("NavigationTrackerScreen") && label.equals("Popup seconds"))
            return NativeModuleSettings.Option.slider(id, label, .1, 30, .1);
        if (screen.getClass().getName().startsWith("dev.renderhud.deobfuscated.communication.KillSoundsBridge$")
                && label.equals("Volume 0..100")) return NativeModuleSettings.Option.slider(id, "Volume", 0, 100, 1);
        return NativeModuleSettings.Option.text(id, label, ((TextFieldWidgetSettingsAccessor) field).renderhud$getMaxLength());
    }

    private Object fieldValue(NativeModuleSettings.Option option, TextFieldWidget field) {
        String text = field.getText();
        if (option.kind() == NativeModuleSettings.Kind.COLOR)
            return settingsBean() == null ? NativeSettingsValues.color(0xFFFFFFFF, text) : NativeSettingsValues.integer(text);
        if (option.kind() == NativeModuleSettings.Kind.SLIDER || option.kind() == NativeModuleSettings.Kind.NUMBER) return Double.parseDouble(text);
        return text;
    }

    private void applyField(TextFieldWidget field) {
        String label = field.getMessage().getString();
        // Navigation forms stage all fields together. Only their explicit Save action
        // may validate, persist and leave the form; Enter in one field just edits its draft.
        if (screen.getClass().getSimpleName().startsWith("Navigation")) return;
        String[] candidates = screen.getClass().getSimpleName().equals("TimerDurationScreen")
                ? new String[]{"Apply", "Save"}
                : new String[]{"Apply " + label, "Save " + label, "Save", "Apply"};
        Map<String, ClickableWidget> widgets = new LinkedHashMap<>(); collectWidgets(screen.children(), "widget:", widgets);
        for (String candidate : candidates) {
            ClickableWidget button = widgets.values().stream().filter(widget -> widget != field
                    && widget.getMessage().getString().equals(candidate)).findFirst().orElse(null);
            if (button != null) { click(button); return; }
        }
        Map<String, ClickableWidget> communicationWidgets = new LinkedHashMap<>();
        collectWidgets(screen.children(), "widget:", communicationWidgets);
        ClickableWidget broad = communicationWidgets.values().stream()
                .filter(widget -> widget != field && (widget.getMessage().getString().startsWith("Apply ")
                        || widget.getMessage().getString().startsWith("Save "))).findFirst().orElse(null);
        if (broad != null) { click(broad); return; }
        // A live field with no owner-side commit callback must not look like a successful update.
        if (screen.getClass().getPackageName().equals("dev.renderhud.deobfuscated.communication")
                || screen.getClass().getSimpleName().equals("SettingsPage") || screen.getClass().getSimpleName().equals("TimerDurationScreen")
                || screen.getClass().getSimpleName().startsWith("Navigation"))
            throw new IllegalStateException("No Apply or Save control for " + label);
    }

    private void scroll(int amount) { screen.mouseScrolled(screen.width / 2.0, screen.height / 2.0, 0, amount); }

    private Object settingsBean() {
        return screen.getClass().getName().equals("dev.renderhud.deobfuscated.communication.SettingsPage") ? member(screen, "bean") : null;
    }
    private PortableSettings.Option liveSetting(String path) {
        return PortableSettings.options(settingsBean()).stream().filter(option -> option.path().equals(path)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("The editor setting is no longer available: " + path));
    }
    private PortableSettings.Option scalarButton(String label) {
        if (settingsBean() == null) return null;
        return PortableSettings.options(settingsBean()).stream().filter(option -> label.startsWith(option.path() + ": ")
                && (option.type() == boolean.class || option.type() == Boolean.class || !option.choices().isEmpty())).findFirst().orElse(null);
    }
    private ClickableWidget settingsButton(String path) {
        return buttonWithPrefix(path);
    }
    private ClickableWidget buttonWithPrefix(String prefix) {
        Map<String, ClickableWidget> widgets = new LinkedHashMap<>(); collectWidgets(screen.children(), "widget:", widgets);
        return widgets.values().stream().filter(widget -> widget.getMessage().getString().startsWith(prefix + ": ")).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("The editor control is no longer available: " + prefix));
    }
    private NativeModuleSettings.Option metadata(String path) {
        return metadataPage == null ? null : metadataPage.options().stream().filter(option -> option.id().equals(path)).findFirst().orElse(null);
    }
    private static String settingLabel(String path) {
        return path.replace('.', ' ').replace('_', ' ').replaceAll("([a-z0-9])([A-Z])", "$1 $2");
    }
    private boolean booleanButton(String label) {
        if (!label.matches(".+: (?:true|false|ON|OFF)")) return false;
        String prefix = label.substring(0, label.lastIndexOf(": "));
        return screen.getClass().getPackageName().equals("dev.renderhud.deobfuscated.communication")
                && List.of("Module", "Child enabled", "Command aliases", "Favorite", "Free scroll", "Shift lines").contains(prefix)
                || screen.getClass().getSimpleName().equals("NavigationScreen");
    }
    private static boolean booleanCaption(String label) {
        String value = label.substring(label.lastIndexOf(": ") + 2);
        if (!List.of("true", "false", "ON", "OFF").contains(value)) throw new IllegalStateException("The editor toggle is no longer available");
        return value.equals("true") || value.equals("ON");
    }
    private ModuleBridge capturedOwner() {
        if (member(screen, "owner") instanceof ModuleBridge owner) return owner;
        for (Class<?> type = screen.getClass(); type != null && type != Screen.class; type = type.getSuperclass())
            for (Field field : type.getDeclaredFields())
                if (!Modifier.isStatic(field.getModifiers()) && ModuleBridge.class.isAssignableFrom(field.getType()))
                    return (ModuleBridge) read(field, screen);
        return null;
    }

    private static void click(ClickableWidget widget) {
        double x = widget.getX() + widget.getWidth() / 2.0, y = widget.getY() + widget.getHeight() / 2.0;
        if (!widget.mouseClicked(x, y, GLFW.GLFW_MOUSE_BUTTON_LEFT)) throw new IllegalStateException("The editor did not accept this action");
        widget.mouseReleased(x, y, GLFW.GLFW_MOUSE_BUTTON_LEFT);
    }

    @Override public String id() { return id; }
    @Override public String title() { return sourcePage == null ? screen.getTitle().getString() : sourcePage.title(); }
    @Override public String description() {
        String status = status();
        if (!status.isBlank()) return status;
        if (screen instanceof ConfirmScreen) return screen.getNarratedTitle().getString();
        if (sourcePage != null) return sourcePage.description();
        return capturingInput() ? screen.getTitle().getString() : "Edit values, then use Apply or Save.";
    }
    @Override public List<NativeModuleSettings.Option> options() { return options; }
    @Override public List<NativeModuleSettings.Node> nodes() { return nodes; }
    @Override public boolean structured() { return true; }
    @Override public Object value(String id) { return sourcePage == null ? control(id).read().get() : sourcePage.value(id); }
    @Override public Object defaultValue(String id) {
        if (sourcePage != null) return sourcePage.defaultValue(id);
        Control control = control(id);
        String path = control.widget() instanceof TextFieldWidget field ? field.getMessage().getString()
                : control.widget() == null ? "" : control.widget().getMessage().getString().split(": ", 2)[0];
        return metadata(path) == null ? widgetDefaults.get(id) : metadataPage.defaultValue(path);
    }
    @Override public boolean canReset(String id) { return sourcePage != null && sourcePage.canReset(id); }
    @Override public boolean enabled(String id) {
        if (sourcePage != null) return sourcePage.enabled(id);
        Control control = controls.get(id);
        return control != null && (control.widget() == null || control.widget().visible && control.widget().active);
    }
    @Override public void update(String id, String encoded) {
        if (sourcePage != null) sourcePage.update(id, encoded);
        else {
            Control control = control(id);
            if (!enabled(id)) return;
            if (control.write() == null) throw new IllegalArgumentException("This control is an action: " + id);
            control.write().accept(encoded);
        }
        refresh();
    }
    @Override public void reset(String id) {
        if (sourcePage == null) throw new UnsupportedOperationException("This editor has no per-value reset");
        sourcePage.reset(id); refresh();
    }
    @Override public void resetAll() {
        if (sourcePage == null) throw new UnsupportedOperationException("Use this editor's reset controls");
        sourcePage.resetAll(); refresh();
    }
    @Override public NativeModuleSettings.Page childPage(String actionId) {
        return sourcePage == null ? null : sourcePage.childPage(actionId);
    }
    @Override public void performAction(String id) {
        if (sourcePage != null) sourcePage.performAction(id);
        else {
            Control control = control(id);
            if (!enabled(id)) return;
            if (control.action() == null) throw new IllegalArgumentException("This control requires a value: " + id);
            control.action().run();
        }
        refresh();
    }
    @Override public boolean keyPressed(int key, int scan, int modifiers) {
        if (sourcePage != null) {
            boolean handled = sourcePage.keyPressed(key, scan, modifiers); refresh(); return handled;
        }
        if (!capturingInput() && !(screen instanceof ConfirmScreen && key == GLFW.GLFW_KEY_ESCAPE)
                && key != GLFW.GLFW_KEY_PAGE_DOWN && key != GLFW.GLFW_KEY_PAGE_UP) return false;
        boolean handled = screen.keyPressed(key, scan, modifiers);
        refresh(); return handled;
    }
    @Override public boolean mousePressed(int button) {
        if (sourcePage != null) {
            boolean handled = sourcePage.mousePressed(button); refresh(); return handled;
        }
        if (!capturesMouse()) return false;
        boolean handled = screen.mouseClicked(0, 0, button);
        refresh(); return handled;
    }
    @Override public void tick() {
        if (sourcePage != null) sourcePage.tick();
        else screen.tick();
        if (metadataPage != null) metadataPage.tick();
        refresh();
    }

    boolean capturingInput() { return immediateKeyCapture() || communicationBinding() && Boolean.TRUE.equals(member(screen, "listening"))
            || communicationHotkey() && Boolean.TRUE.equals(member(screen, "binding")); }
    boolean capturesMouse() { return screen.getClass().getName().equals(INTERFACE_KEY_CAPTURE)
            || communicationBinding() && Boolean.TRUE.equals(member(screen, "listening"))
            || communicationHotkey() && Boolean.TRUE.equals(member(screen, "binding")); }
    private boolean immediateKeyCapture() {
        String name = screen.getClass().getName();
        return name.equals(HUD_KEY_CAPTURE) || name.equals(INTERFACE_KEY_CAPTURE);
    }
    private boolean communicationBinding() { return screen.getClass().getName().equals(COMMUNICATION_KEY_CAPTURE); }
    private boolean communicationHotkey() { return screen.getClass().getName().startsWith("dev.renderhud.deobfuscated.communication.HotkeyBridge$"); }
    private boolean isCommunicationLabel(ClickableWidget widget) {
        return !widget.active && !(widget instanceof TextFieldWidget)
                && screen.getClass().getPackageName().equals("dev.renderhud.deobfuscated.communication");
    }
    private Control control(String id) {
        Control control = controls.get(id);
        if (control == null) throw new IllegalArgumentException("The editor control is no longer available: " + id);
        return control;
    }

    /** HudCollectionScreen draws row labels twelve pixels above its buttons. */
    private Map<Integer, CollectionRow> collectionRows() {
        if (!(screen instanceof HudCollectionScreen)) return Map.of();
        Object sourceValue = member(screen, "source");
        if (!(sourceValue instanceof Supplier<?> source) || !(source.get() instanceof List<?> rows))
            throw new IllegalStateException("Collection editor has no row source");
        String query = ((String) member(screen, "query")).toLowerCase(Locale.ROOT);
        int offset = (Integer) member(screen, "offset");
        List<HudCollectionScreen.Row> filtered = rows.stream().map(HudCollectionScreen.Row.class::cast)
                .filter(row -> (row.label() + " " + row.detail()).toLowerCase(Locale.ROOT).contains(query)).toList();
        int capacity = Math.max(1, (screen.height - 130) / 42);
        Map<Integer, CollectionRow> result = new LinkedHashMap<>();
        for (int i = offset; i < Math.min(filtered.size(), offset + capacity); i++)
            result.put(72 + (i - offset) * 42, new CollectionRow(i, filtered.get(i)));
        return result;
    }

    private static Object member(Object owner, String name) {
        for (Class<?> type = owner.getClass(); type != null && type != Screen.class; type = type.getSuperclass()) {
            try { return read(type.getDeclaredField(name), owner); }
            catch (NoSuchFieldException absent) { /* Optional editor metadata may live on its superclass. */ }
        }
        return null;
    }

    /** Look up vanilla fields by their unique type so this also works after production remapping. */
    private static Object typedMember(Object owner, Class<?> declaring, Class<?> fieldType) {
        List<Field> fields = Arrays.stream(declaring.getDeclaredFields()).filter(field -> !Modifier.isStatic(field.getModifiers())
                && field.getType() == fieldType).toList();
        if (fields.size() != 1) throw new IllegalStateException("Ambiguous editor metadata in " + declaring.getName());
        return read(fields.getFirst(), owner);
    }
    private static Object read(Field field, Object owner) {
        try {
            if (!field.trySetAccessible()) throw new IllegalStateException("Cannot access editor metadata: " + field);
            return field.get(owner);
        } catch (IllegalAccessException failure) { throw new IllegalStateException("Cannot read editor metadata: " + field, failure); }
    }
    private static List<?> cyclingValues(CyclingButtonWidget<?> widget) {
        var values = (CyclingButtonWidget.Values<?>) typedMember(widget, CyclingButtonWidget.class, CyclingButtonWidget.Values.class);
        List<?> choices = values.getCurrent();
        if (choices.isEmpty() || new HashSet<>(choices.stream().map(LunarWidgetSettingsPage::encoded).toList()).size() != choices.size())
            throw new IllegalStateException("The editor has no distinct choices");
        return choices;
    }
    private static String encoded(Object value) { return value instanceof Enum<?> choice ? choice.name() : String.valueOf(value); }
    private static boolean booleanValue(String encoded) {
        if (!encoded.equals("true") && !encoded.equals("false")) throw new IllegalArgumentException("A boolean value is required");
        return Boolean.parseBoolean(encoded);
    }
    private boolean canScroll() {
        for (Class<?> type = screen.getClass(); type != null && type != Screen.class; type = type.getSuperclass())
            for (var method : type.getDeclaredMethods())
                if (method.getReturnType() == boolean.class && Arrays.equals(method.getParameterTypes(),
                        new Class<?>[]{double.class, double.class, double.class, double.class})) return true;
        return false;
    }
    private String status() {
        if (member(screen, "notice") instanceof String notice && !notice.isBlank()) return notice;
        return member(screen, "error") instanceof String error ? error : "";
    }
}
