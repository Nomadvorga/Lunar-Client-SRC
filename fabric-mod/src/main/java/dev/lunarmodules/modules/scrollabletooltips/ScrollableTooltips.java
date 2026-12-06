package dev.lunarmodules.modules.scrollabletooltips;

import java.util.List;
import java.util.Objects;
import java.util.Properties;
import java.util.function.LongSupplier;

/** Portable owner, controller and transformers; see evidence/source for original names. */
public final class ScrollableTooltips {
    public static final String ID = "SCROLLABLE_TOOLTIPS";
    public static final int LAYOUT_PRIORITY = 99;
    public enum Axis { VERTICAL, HORIZONTAL, SCALE }
    public static final class Settings {
        public boolean enabled, verticalKeybind;
        public boolean startAtTop = true;
        public String horizontalScrollingKey = "KEY_LSHIFT", scaleScrollingKey = "KEY_LCONTROL";
        public float tooltipScale = 1.0f;
        private boolean tooltipFreeScroll, lineShiftMode;
        public boolean tooltipFreeScroll() { return tooltipFreeScroll; }
        public boolean lineShiftMode() { return lineShiftMode; }
        public void setTooltipFreeScroll(boolean value) {
            tooltipFreeScroll = value;
            if (value) lineShiftMode = false;
        }
        public void setLineShiftMode(boolean value) {
            lineShiftMode = value;
            if (value) tooltipFreeScroll = false;
        }
        public void setTooltipScale(float value) { tooltipScale = Math.max(.25f, Math.min(2.5f, value)); }
    }
    /** Stack and item identities must be native identities, not display-name equality. */
    public record Hover(Object stackIdentity, Object itemIdentity, boolean specialItem) {
        public Hover { Objects.requireNonNull(stackIdentity); Objects.requireNonNull(itemIdentity); }
    }
    /** current screen (not rewind) drives input/slot equality; rewind is used only by hoveredItem. */
    public record Screen(boolean container, boolean excluded00510, boolean excluded00512,
                         int hoveredSlot, Hover hoveredItem) {}
    public record View(int scaledWidth, int scaledHeight, int displayHeight, int mcVersion) {}
    public record Keys(boolean horizontalDown, boolean scaleDown) {}
    public record Bounds(double x, double y, double width, double height) {}
    public record Layout(int x, int y, int width, int height, boolean modified, float scale) {}
    /** Actual version tooltip compositor is absent. Adapter consumes C_04437 geometry and scale. */
    public interface TooltipHook { void apply(Layout geometry, float tooltipScale); }

    private final LongSupplier systemTime;
    private Settings settings = new Settings();
    private final Animation x, y, scale;
    private Hover hovered;
    private int previousSlot, lineOffset;
    private boolean rendered, lineShifted;
    private Bounds bounds = new Bounds(0, 0, 0, 0);

    public ScrollableTooltips(LongSupplier bridgeSystemTime) {
        systemTime = Objects.requireNonNull(bridgeSystemTime);
        x = new Animation(0); y = new Animation(0); scale = new Animation(1);
    }
    public Settings settings() { return settings; }
    public Bounds bounds() { return bounds; }
    public int lineOffset() { return lineOffset; }
    public double targetX() { return x.target; }
    public double targetY() { return y.target; }
    public double targetScale() { return scale.target; }
    public boolean rendered() { return rendered; }
    public Axis axis(Keys keys) {
        if (keys.scaleDown()) return Axis.SCALE;
        if (settings.verticalKeybind) return keys.horizontalDown() ? Axis.VERTICAL : Axis.HORIZONTAL;
        return keys.horizontalDown() ? Axis.HORIZONTAL : Axis.VERTICAL;
    }
    public static Hover hoveredItem(Screen currentScreenOrRewind) {
        return currentScreenOrRewind != null && currentScreenOrRewind.container()
                ? currentScreenOrRewind.hoveredItem() : null;
    }
    private int slot(Screen screen) { return screen != null && screen.container() ? screen.hoveredSlot() : -1; }
    private boolean same(Hover next, Screen screen) {
        if (next == null || hovered == null) return false;
        if (next.stackIdentity() == hovered.stackIdentity()) return true;
        if (next.itemIdentity() != hovered.itemIdentity()) return false;
        return previousSlot == -1 && slot(screen) == -1 || slot(screen) == previousSlot;
    }
    /** C_04436: update hovered state before clamping and removing the prefix in place. */
    public <T> void beforeLines(Hover itemFromEvent, Screen currentScreen, List<T> lines) {
        Objects.requireNonNull(lines);
        if (!settings.enabled) return;
        if (!same(itemFromEvent, currentScreen)) resetController();
        hovered = itemFromEvent;
        previousSlot = slot(currentScreen);
        if (settings.lineShiftMode() && !lines.isEmpty()) {
            lineOffset = Math.max(0, Math.min(lines.size() - 1, lineOffset));
            lines.subList(0, lineOffset).clear();
        }
    }
    private boolean special(View view) { return view.mcVersion() >= 8 && hovered != null && hovered.specialItem(); }
    public void wheel(double delta, boolean cancelled, Keys keys, Screen screen, View view) {
        if (!settings.enabled || cancelled || hovered == null || special(view)
                || screen == null || !screen.container() || screen.excluded00510() || screen.excluded00512()) return;
        Axis axis = axis(keys);
        boolean allowed = settings.tooltipFreeScroll() || switch (axis) {
            case VERTICAL -> settings.lineShiftMode() || bounds.height() > view.scaledHeight();
            case HORIZONTAL -> bounds.width() > view.scaledWidth();
            case SCALE -> true;
        };
        if (!allowed) return;
        double amount = delta * (view.displayHeight() / 100);
        switch (axis) {
            case VERTICAL -> {
                if (settings.lineShiftMode()) { lineOffset = amount > 0.0 ? lineOffset - 1 : lineOffset + 1; lineShifted = true; }
                else y.set(y.target + amount, 100L);
            }
            case HORIZONTAL -> x.set(x.target + amount, 100L);
            case SCALE -> {
                double factor = 1.0 + .05 * Math.abs(delta);
                scale.set(scale.target * (delta > 0.0 ? factor : 1.0 / factor), 100L);
            }
        }
    }
    /** Ordered transformer list: scale correction, start-at-top, ordinary bounds correction. */
    public Layout layout(int eventX, int eventY, int width, int height, View view) {
        boolean modified = settings.enabled && !special(view);
        int resultX = eventX, resultY = eventY;
        float eventScale = 1.0f;
        if (modified) {
            if (scale.animating()) {
                boolean growing = scale.target > scale.start;
                clamp(eventX, eventY, width, height, growing ? eventX + x.value() : eventX,
                        growing ? eventY + y.value() : eventY, view);
            }
            if (lineShifted || !rendered && settings.startAtTop) {
                double s = scale.value();
                if (width * s > view.scaledWidth()) x.set(-eventX + margin(), 0);
                if (height * s > view.scaledHeight()) y.set(-eventY + margin(), 0);
            }
            if (!rendered || !settings.tooltipFreeScroll())
                clamp(eventX, eventY, width, height, eventX + x.value(), eventY + y.value(), view);
            rendered = true; lineShifted = false;
            resultX = eventX + (int)x.value();
            resultY = eventY + (int)y.value();
            eventScale = (float)scale.value();
        }
        Layout result = new Layout(resultX, resultY, width, height, modified, eventScale);
        updateCache(result);
        return result;
    }
    /** C_04437.updateCache runs even when the module is disabled. Float multiplication is deliberate. */
    public void updateCache(Layout layout) {
        float base = settings.enabled ? settings.tooltipScale : 1.0f;
        float effective = layout.modified() ? layout.scale() * base : base;
        bounds = new Bounds(layout.x(), layout.y(), effective * layout.width(), effective * layout.height());
    }
    public void apply(TooltipHook hook, Layout layout) {
        Objects.requireNonNull(hook, "Missing native tooltip event/compositor adapter C_04435.C_04437").apply(
                layout, settings.enabled ? settings.tooltipScale : 1.0f);
    }
    private double margin() { return 6.0 * scale.value(); }
    private double clampCoordinate(double position, double size, double viewport) {
        double a = margin(), b = viewport - size - a;
        return Math.max(Math.min(a, b), Math.min(Math.max(a, b), position));
    }
    private void clamp(int eventX, int eventY, int width, int height, double px, double py, View view) {
        double s = scale.value();
        double cx = clampCoordinate(px, width * s, view.scaledWidth());
        double cy = clampCoordinate(py, height * s, view.scaledHeight());
        if (px != cx) x.set(-eventX + cx, 0);
        if (py != cy) y.set(-eventY + cy, 0);
    }
    public void resetController() {
        rendered = false; lineOffset = 0;
        x.set(0, 0); y.set(0, 0); scale.set(1, 0);
        bounds = new Bounds(0, 0, 0, 0);
        // Original reset does not clear f_09213 or hovered/slot until the surrounding event does so.
    }
    public void resetSettings() { settings = new Settings(); }
    public Properties save() {
        Properties p = new Properties();
        p.setProperty("enabled", "" + settings.enabled); p.setProperty("startAtTop", "" + settings.startAtTop);
        p.setProperty("verticalKeybind", "" + settings.verticalKeybind);
        p.setProperty("horizontalScrollingKey", settings.horizontalScrollingKey);
        p.setProperty("scaleScrollingKey", settings.scaleScrollingKey);
        p.setProperty("tooltipScale", "" + settings.tooltipScale);
        p.setProperty("tooltipFreeScroll", "" + settings.tooltipFreeScroll());
        p.setProperty("lineShiftMode", "" + settings.lineShiftMode()); return p;
    }
    /** Portable properties transport, not a claim to reproduce the original JSON option framework. */
    public void load(Properties p) {
        Settings s = new Settings();
        s.enabled = Boolean.parseBoolean(p.getProperty("enabled", "false"));
        s.startAtTop = Boolean.parseBoolean(p.getProperty("startAtTop", "true"));
        s.verticalKeybind = Boolean.parseBoolean(p.getProperty("verticalKeybind", "false"));
        s.horizontalScrollingKey = p.getProperty("horizontalScrollingKey", "KEY_LSHIFT");
        s.scaleScrollingKey = p.getProperty("scaleScrollingKey", "KEY_LCONTROL");
        s.setTooltipScale(Float.parseFloat(p.getProperty("tooltipScale", "1.0")));
        s.setTooltipFreeScroll(Boolean.parseBoolean(p.getProperty("tooltipFreeScroll", "false")));
        s.setLineShiftMode(Boolean.parseBoolean(p.getProperty("lineShiftMode", "false")));
        settings = s;
    }
    private final class Animation {
        double target, start; long end, duration;
        Animation(double initial) { target = initial; }
        double value() {
            long now = systemTime.getAsLong();
            if (now < end) {
                double fraction = 1.0 - ((double)end - now) / duration;
                return start + fraction * (target - start);
            }
            return target;
        }
        void set(double next, long millis) {
            if (target != next) { start = value(); duration = millis; end = systemTime.getAsLong() + millis; target = next; }
        }
        boolean animating() { return systemTime.getAsLong() < end; }
    }
}
