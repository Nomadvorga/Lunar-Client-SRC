package dev.renderhud.client;

import dev.renderhud.core.HudAnchor;
import dev.renderhud.core.HudEditorModel;
import dev.renderhud.core.HudPlacement;
import dev.renderhud.core.LunarTranslations;
import dev.renderhud.menu.LunarShapeGeometry;
import dev.renderhud.menu.ModBrowserLayout.Rect;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.util.InputUtil;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Lunar's movement editor (Right Shift): every enabled HUD gets a box with hover, selection, settings
 * and delete icons and a corner resize handle; HUDs drag with edge corrections, center/peer snapping
 * and release-time reanchoring. The center block holds the animated logo, "LUNAR CLIENT" and the Mods
 * button; the bottom-left "?" button shows the shortcuts.
 */
final class HudEditorScreen extends Screen implements dev.renderhud.deobfuscated.editor.PortableHudEditor.Host {
    private static final Identifier LOGO = ui("animatedlogo/128/logo_128_no_stars.png");
    private static final Identifier[] STARS = new Identifier[8];
    private static final Identifier COG = ui("icons/mainmenu/cog-20x20.png");
    private static final Identifier EXIT = ui("icons/exit-17x17-small.png");
    private static final int GUIDE_RGB = 0xD93CFF;
    private static final int SELECTED_FILL = 0x507FFFD4;
    private static final int ACCENT = 0xFF7FFFD4;
    private static final long INTRO_MS = 500L;
    private static final long PULSE_MS = 1000L;

    static {
        for (int i = 0; i < STARS.length; i++) STARS[i] = ui("animatedlogo/128/logo_128_star_" + (i + 1) + ".png");
    }

    private final RenderHudClient hud;
    private final Screen parent;
    private final Star[] stars = new Star[8];
    private final float[] starInitialAlpha = new float[8];
    private boolean starsInitial = true;
    private long introStart;
    private long horizontalPulse = -1L;
    private long verticalPulse = -1L;
    private List<HudEditorElements.Element> elements = List.of();
    private String candidate;
    private Handle handle;
    private Resize resize;
    private final LinkedHashSet<String> selected = new LinkedHashSet<>();
    private HudEditorModel.Drag drag;
    private long pressMillis;
    private float rectX;
    private float rectY;
    private long rectMillis;
    private final List<String> rectHits = new ArrayList<>();
    private final List<Snapshot> undo = new ArrayList<>();
    private final List<Snapshot> redo = new ArrayList<>();
    private final List<Snapshot> pending = new ArrayList<>();
    private final Map<String, Runnable> dirty = new LinkedHashMap<>();
    private long historyTime;
    private final Set<Integer> heldArrows = new HashSet<>();
    private int arrowTicks;
    private boolean nudged;
    private boolean nudgeRecorded;
    private long lastClick;

    /** Corner index as in the source: 0 top-left, 1 top-right, 2 bottom-left, 3 bottom-right. */
    private record Handle(String id, int corner) {
    }

    private record Resize(String id, int corner) {
    }

    private record Snapshot(HudEditorElements.Element element, HudAnchor anchor, HudPlacement.Offsets offsets,
                            float scale, long time, boolean enabled) {
        static Snapshot of(HudEditorElements.Element element, long time) {
            return new Snapshot(element, element.anchor(), element.offsets(), element.scale(), time, element.enabled());
        }
    }

    HudEditorScreen(RenderHudClient hud) {
        this(hud, null);
    }

    HudEditorScreen(RenderHudClient hud, Screen parent) {
        super(Text.literal("Movement"));
        this.hud = hud;
        this.parent = parent;
    }

    private static Identifier ui(String path) {
        return Identifier.of("renderhud", "lunar-ui/" + path);
    }

    @Override
    protected void init() {
        introStart = System.currentTimeMillis();
        rectX = 0.0f;
        rectY = 0.0f;
        if (stars[0] == null) resetStars(introStart);
    }

    // ---------------------------------------------------------------- geometry

    private Rect modsButton() {
        return new Rect(width / 2.0 - 50.0, height / 2.0 - 14.0, 100.0, 28.0);
    }

    private Rect helpButton() {
        return new Rect(4.0, height - 28.0, 24.0, 24.0);
    }

    private static boolean contains(Rect rect, double x, double y) {
        return x >= rect.x() && y >= rect.y() && x <= rect.x() + rect.width() && y <= rect.y() + rect.height();
    }

    private double mouseX() {
        return client.mouse.getX() * width / client.getWindow().getWidth();
    }

    private double mouseY() {
        return client.mouse.getY() * height / client.getWindow().getHeight();
    }

    private boolean buttonHeld(int button) {
        return GLFW.glfwGetMouseButton(client.getWindow().getHandle(), button) == GLFW.GLFW_PRESS;
    }

    private HudEditorElements.Element element(String id) {
        for (HudEditorElements.Element element : elements) if (element.id().equals(id)) return element;
        return null;
    }

    private static int corner(HudAnchor anchor) {
        boolean left = anchor == HudAnchor.TOP_LEFT || anchor == HudAnchor.MIDDLE_LEFT || anchor == HudAnchor.BOTTOM_LEFT;
        if (left) return isBottom(anchor) ? 1 : 3;
        return isTop(anchor) ? 2 : 0;
    }

    private static boolean isTop(HudAnchor anchor) {
        return anchor == HudAnchor.TOP_LEFT || anchor == HudAnchor.TOP_CENTER || anchor == HudAnchor.TOP_RIGHT;
    }

    private static boolean isBottom(HudAnchor anchor) {
        return anchor == HudAnchor.BOTTOM_LEFT || anchor == HudAnchor.BOTTOM_CENTER_L
                || anchor == HudAnchor.BOTTOM_CENTER_R || anchor == HudAnchor.BOTTOM_RIGHT;
    }

    private static boolean isMiddleRow(HudAnchor anchor) {
        return anchor == HudAnchor.MIDDLE_LEFT || anchor == HudAnchor.MIDDLE_CENTER || anchor == HudAnchor.MIDDLE_RIGHT;
    }

    private static boolean isMiddleColumn(HudAnchor anchor) {
        return anchor == HudAnchor.TOP_CENTER || anchor == HudAnchor.MIDDLE_CENTER
                || anchor == HudAnchor.BOTTOM_CENTER_L || anchor == HudAnchor.BOTTOM_CENTER_R;
    }

    /** Settings cog: inside the bottom-left (top-left while resizing a lower corner) of large HUDs, else outside. */
    private float[] cogPosition(HudEditorElements.Element element) {
        HudPlacement p = element.drawn();
        if (p.screenWidth() > 16.0f && p.screenHeight() > 10.0f) {
            if (handle != null && (handle.corner() == 2 || handle.corner() == 3)) {
                return new float[]{p.screenX() + 1.0f, p.screenY() + 2.0f};
            }
            return new float[]{p.screenX() + 1.0f, p.screenY() + p.screenHeight() - 8.0f - 2.0f};
        }
        return new float[]{p.screenX() + p.screenWidth() / 2.0f - 8.0f - 2.0f, smallIconY(element)};
    }

    private float[] deletePosition(HudEditorElements.Element element) {
        HudPlacement p = element.drawn();
        if (p.screenWidth() > 16.0f && p.screenHeight() > 10.0f) {
            float x = p.screenX() + p.screenWidth() - 8.0f - 2.0f;
            if (handle != null && (handle.corner() == 2 || handle.corner() == 3)) {
                return new float[]{x, p.screenY() + 2.0f};
            }
            return new float[]{x, p.screenY() + p.screenHeight() - 8.0f - 2.0f};
        }
        return new float[]{p.screenX() + p.screenWidth() / 2.0f + 2.0f, smallIconY(element)};
    }

    private static float smallIconY(HudEditorElements.Element element) {
        HudPlacement p = element.drawn();
        return isTop(element.anchor()) ? p.screenY() + p.screenHeight() * 2.0f - 8.0f - 2.0f
                : p.screenY() - 8.0f - 2.0f;
    }

    private static boolean iconHit(double x, double y, float[] icon) {
        return x > icon[0] - 2.0f && y > icon[1] - 2.0f && x < icon[0] + 8.0f + 2.0f && y < icon[1] + 8.0f + 2.25f;
    }

    private HudEditorModel.State modelState() {
        LinkedHashMap<String, HudEditorModel.Widget> widgets = new LinkedHashMap<>();
        for (HudEditorElements.Element element : elements) {
            widgets.put(element.id(), new HudEditorModel.Widget(element.id(), element.anchor(), element.offsets(),
                    element.width(), element.height(), element.scale()));
        }
        LinkedHashSet<String> live = new LinkedHashSet<>(selected);
        live.retainAll(widgets.keySet());
        return new HudEditorModel.State(widgets, live);
    }

    private void apply(HudEditorModel.State state) {
        for (String id : state.selected()) {
            HudEditorModel.Widget widget = state.widgets().get(id);
            HudEditorElements.Element element = element(id);
            if (widget != null && element != null) {
                element.place(widget.anchor(), widget.offsets());
                changed(element);
            }
        }
    }

    // ---------------------------------------------------------------- render

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
    }

    @Override
    public void render(DrawContext context, int ignoredX, int ignoredY, float delta) {
        long now = System.currentTimeMillis();
        float mx = (float) mouseX();
        float my = (float) mouseY();
        HudEditorFrame.begin();
        try {
            hud.renderHuds(context, true);
            elements = new ArrayList<>(HudEditorElements.collect(hud));
            elements.addAll(HudEditorElements.renderPortable(context, client.getRenderTickCounter()));
        } finally {
            HudEditorFrame.end();
        }
        selected.retainAll(elements.stream().map(HudEditorElements.Element::id).toList());
        if (candidate != null && element(candidate) == null) candidate = null;
        if (resize != null && element(resize.id()) == null) { resize = null; handle = null; pending.clear(); }
        float intro = ease(Math.min(1.0f, (now - introStart) / (float) INTRO_MS));

        context.getMatrices().push();
        context.getMatrices().translate(0.0f, 0.0f, 400.0f);
        try {
            float edge = 0.5f;
            outline(context, 2.0f - edge, 2.0f - edge, width - 4.0f + edge * 2.0f, height - 4.0f + edge * 2.0f,
                    edge, alpha(0.8f * intro) | 0x00FFFF);
            drawPulses(context, now);
            if ((rectX != 0.0f || rectY != 0.0f) && now - rectMillis >= 100L) {
                float x = Math.min(mx, rectX);
                float y = Math.min(my, rectY);
                float w = Math.abs(mx - rectX);
                float h = Math.abs(my - rectY);
                fill(context, x, y, x + w, y + h, SELECTED_FILL);
                outline(context, x, y, w, h, 0.5f, ACCENT);
            }
            drawElements(context, mx, my, now);
            if (drag != null) updateDrag(context, mx, my);
            drawHoverIcons(context, mx, my);
            if (resize != null) updateResize(mx, my);
            drawCenter(context, mx, my, intro, now);
            drawButton(context, helpButton(), LunarTranslations.translate("gui.components", "help"),
                    contains(helpButton(), mx, my));
            if (contains(helpButton(), mx, my)) drawHelp(context);
        } finally {
            context.getMatrices().pop();
        }
    }

    private void drawPulses(DrawContext context, long now) {
        if (horizontalPulse >= 0 && now - horizontalPulse < PULSE_MS) {
            int color = alpha(pulse(now - horizontalPulse)) | GUIDE_RGB;
            fill(context, 0.0f, height / 2.0f - 0.25f, width, height / 2.0f + 0.25f, color);
        }
        if (verticalPulse >= 0 && now - verticalPulse < PULSE_MS) {
            int color = alpha(pulse(now - verticalPulse)) | GUIDE_RGB;
            fill(context, width / 2.0f - 0.25f, 0.0f, width / 2.0f + 0.25f, height, color);
        }
    }

    private void drawElements(DrawContext context, float mx, float my, long now) {
        rectHits.clear();
        boolean anyHover = false;
        boolean handleDrawn = false;
        boolean overButtons = contains(modsButton(), mx, my);
        float left = Math.min(rectX, mx);
        float top = Math.min(rectY, my);
        float right = Math.max(rectX, mx);
        float bottom = Math.max(rectY, my);
        boolean rectActive = (rectX != 0.0f || rectY != 0.0f) && now - rectMillis >= 100L;
        for (HudEditorElements.Element element : elements) {
            HudPlacement p = element.drawn();
            float x = p.screenX();
            float y = p.screenY();
            float w = p.screenWidth();
            float h = p.screenHeight();
            boolean free = candidate == null || candidate.equals(element.id());
            boolean inside = free && mx >= x && mx <= x + w && my >= y && my <= y + h && !overButtons;
            boolean inRect = rectActive && cornerInside(x, y, w, h, left, right, top, bottom);
            if (inRect) rectHits.add(element.id());
            int color = selected.contains(element.id()) || inRect ? SELECTED_FILL : inside ? 0x80FFFFFF : 0x20FFFFFF;
            fill(context, x, y, x + w, y + h, color);
            outline(context, x, y, w - 0.5f, h - 0.5f, 0.5f, 0x80000000);

            int corner = resize != null && resize.id().equals(element.id()) ? resize.corner() : corner(element.anchor());
            float cx = (corner == 0 || corner == 2 ? x : x + w) - 2.5f;
            float cy = (corner == 0 || corner == 1 ? y : y + h) - 2.5f;
            boolean cornerHover = free && mx >= cx - 2.0f && mx <= cx + 7.0f && my >= cy - 2.0f && my <= cy + 7.0f;
            boolean resizing = resize != null && resize.id().equals(element.id());
            if (resizing || !handleDrawn && cornerHover || inside) {
                if (resize == null) handle = new Handle(element.id(), corner);
                fill(context, cx, cy, cx + 5.0f, cy + 5.0f, ACCENT);
                handleDrawn = true;
            }
            boolean cogHit = iconHit(mx, my, cogPosition(element));
            boolean deleteHit = iconHit(mx, my, deletePosition(element));
            if (!overButtons && (inside || cogHit || deleteHit || cornerHover)) {
                candidate = element.id();
                anyHover = true;
            }
        }
        if (!anyHover) candidate = null;
    }

    /** Source rectangle test: any of the four corners strictly inside the selection. */
    private static boolean cornerInside(float x, float y, float w, float h,
                                        float left, float right, float top, float bottom) {
        return strictly(x, y + h, left, right, top, bottom) || strictly(x + w, y, left, right, top, bottom)
                || strictly(x, y, left, right, top, bottom) || strictly(x + w, y + h, left, right, top, bottom);
    }

    private static boolean strictly(float x, float y, float left, float right, float top, float bottom) {
        return x > left && x < right && y > top && y < bottom;
    }

    private void updateDrag(DrawContext context, float mx, float my) {
        boolean leftHeld = buttonHeld(GLFW.GLFW_MOUSE_BUTTON_LEFT);
        boolean rightHeld = buttonHeld(GLFW.GLFW_MOUSE_BUTTON_RIGHT);
        if (!leftHeld && !rightHeld) {
            finishDrag(drag.button());
            return;
        }
        drag = HudEditorModel.updateDrag(drag, mx, my, width, height, rightHeld);
        apply(drag.state());
        for (HudEditorModel.Guide guide : drag.guides()) {
            int color = 0xFF000000 | GUIDE_RGB;
            if (guide.vertical()) fill(context, guide.position() - 0.25f, 0.0f, guide.position() + 0.25f, height, color);
            else fill(context, 0.0f, guide.position() - 0.25f, width, guide.position() + 0.25f, color);
        }
    }

    private void drawHoverIcons(DrawContext context, float mx, float my) {
        HudEditorElements.Element hovered = candidate == null ? null : element(candidate);
        if (hovered == null) return;
        float[] cog = cogPosition(hovered);
        float[] delete = deletePosition(hovered);
        boolean cogHit = iconHit(mx, my, cog);
        boolean deleteHit = iconHit(mx, my, delete);
        icon(context, COG, cog[0] + 1.0f, cog[1] + 1.0f, cogHit ? 0xFF000000 : 0xB3000000);
        icon(context, EXIT, delete[0] + 1.0f, delete[1] + 1.0f, deleteHit ? 0xFF000000 : 0xB3000000);
        icon(context, COG, cog[0], cog[1], cogHit ? 0xFFFFFFFF : 0x80FFFFFF);
        icon(context, EXIT, delete[0], delete[1], deleteHit ? 0xFFFF3333 : 0x80FF3333);
    }

    /** Corner drag: the scale that puts the grabbed corner under the mouse, kept within the option range. */
    private void updateResize(float mx, float my) {
        HudEditorElements.Element element = element(resize.id());
        if (element == null) return;
        HudPlacement p = HudPlacement.calculate(element.anchor(), width, height, element.width(), element.height(),
                element.offsets().x(), element.offsets().y(), element.scale());
        float x = p.screenX();
        float y = p.screenY();
        float w = p.screenWidth();
        float h = p.screenHeight();
        float size = Math.max(element.width(), element.height());
        float scale = switch (resize.corner()) {
            case 0 -> Math.max((x + w - mx) / size, (y + h - my) / size);
            case 1 -> Math.max((mx - x) / size, (y + h - my) / size);
            case 2 -> Math.max((x + w - mx) / size, (my - y) / size);
            case 3 -> Math.max((mx - x) / size, (my - y) / size);
            default -> 1.0f;
        };
        if (scale >= HudEditorElements.MIN_SCALE && scale <= HudEditorElements.MAX_SCALE) {
            element.scale((float) (Math.round(scale * 100.0) / 100.0));
            changed(element);
        }
    }

    private void drawCenter(DrawContext context, float mx, float my, float intro, long now) {
        if (intro > 0.2f) {
            int color = alpha(intro) | 0xFFFFFF;
            int shadow = alpha(0.4f * intro);
            LunarUiFont bold = LunarUiFont.get(LunarUiFont.Face.RALEWAY_EXTRABOLD_22);
            LunarUiFont light = LunarUiFont.get(LunarUiFont.Face.RALEWAY_LIGHT_22);
            float y = height / 2.0f - 40.0f;
            if (bold != null) {
                double x = width / 2.0f - bold.width("LUNAR") - 2.0f;
                bold.draw(context, "LUNAR", x + 1.0f, y + 1.0f, shadow);
                bold.draw(context, "LUNAR", x, y, color);
            }
            if (light != null) {
                light.draw(context, "CLIENT", width / 2.0f + 2.0f + 1.0f, y + 1.0f, shadow);
                light.draw(context, "CLIENT", width / 2.0f + 2.0f, y, color);
            }
        }
        context.getMatrices().push();
        try {
            context.getMatrices().translate(0.0f, -20.0f * intro, 0.0f);
            drawLogo(context, width / 2.0f - 32.0f, height / 2.0f - 80.0f, 64.0f, 58.5f, now);
        } finally {
            context.getMatrices().pop();
        }
        Rect mods = modsButton();
        drawButton(context, mods, LunarTranslations.translate("gui.components", "mods"),
                candidate == null && contains(mods, mx, my));
    }

    private void drawLogo(DrawContext context, float x, float y, float w, float h, long now) {
        logo(context, LOGO, x + 1.0f, y + 1.0f, w, h, 0x33000000);
        logo(context, LOGO, x, y, w, h, 0xFFFFFFFF);
        for (int i = 0; i < stars.length; i++) {
            if (!stars[i].running(now)) stars[i] = new Star(now);
            float value = stars[i].alpha(now);
            if (stars[i].fadedIn(now)) starsInitial = false;
            if (starsInitial) value = Math.max(value, starInitialAlpha[i]);
            logo(context, STARS[i], x + 1.0f, y + 1.0f, w, h, alpha(value / 5.0f));
            logo(context, STARS[i], x, y, w, h, alpha(value) | 0xFFFFFF);
        }
    }

    /** Source button: framed rounded body (argument 4), translucent fill and a centered label raised by 2. */
    private void drawButton(DrawContext context, Rect bounds, String label, boolean hovered) {
        int outline = hovered ? 0x99FFFFFF : 0x40252525;
        int fill = hovered ? 0x50000000 : 0x30000000;
        mesh(context, LunarShapeGeometry.fillQuads(bounds, 5.0, LunarShapeGeometry.ALL_CORNERS), fill);
        mesh(context, LunarShapeGeometry.outlineQuads(bounds, 4.0, LunarShapeGeometry.ALL_CORNERS), outline);
        mesh(context, LunarShapeGeometry.outlineQuads(new Rect(bounds.x() + 1.0, bounds.y() + 1.0,
                bounds.width() - 2.0, bounds.height() - 2.0), 2.75, LunarShapeGeometry.ALL_CORNERS), 0x20FFFFFF);
        LunarUiFont font = LunarUiFont.get(LunarUiFont.Face.ROBOTO_LIGHT_22);
        if (font == null) {
            context.drawCenteredTextWithShadow(textRenderer, label, (int) (bounds.x() + bounds.width() / 2),
                    (int) (bounds.y() + bounds.height() / 2 - 4), 0xFFFFFFFF);
            return;
        }
        double textX = bounds.x() + bounds.width() / 2.0 - font.width(label) / 2.0;
        double textY = bounds.y() + bounds.height() / 2.0 - font.height() + 2.0;
        font.draw(context, label, textX + 1.0, textY + 1.0, 0x20000000);
        font.draw(context, label, textX, textY, 0xFFFFFFFF);
    }

    private void drawHelp(DrawContext context) {
        context.getMatrices().push();
        try {
            context.getMatrices().translate(0.0f, height - 185.0f, 0.0f);
            fill(context, 0.0f, 0.0f, 240.0f, 140.0f, 0x80000000);
            LunarUiFont title = LunarUiFont.get(LunarUiFont.Face.ROBOTO_LIGHT_16);
            if (title != null) title.draw(context, movement("shortcutsMovement"), 4.0, 2.0, 0xFFFFFFFF);
            fill(context, 4.0f, 12.0f, 234.0f, 12.5f, 0x80FFFFFF);
            String hold = "\u00a7b" + movement("hold") + "\u00a7r ";
            String click = "\u00a7b" + movement("click") + "\u00a7r ";
            int row = 16;
            key(context, "Mouse1", 6, row);
            describe(context, "| " + hold + movement("addModsToRegion"), row);
            key(context, "Mouse1", 6, row += 12);
            describe(context, "| " + hold + movement("selectDragMods"), row);
            key(context, "Mouse2", 6, row += 12);
            describe(context, "| " + click + movement("resetToClosest"), row);
            key(context, "Mouse2", 6, row += 12);
            describe(context, "| " + hold + movement("dontLockDragging"), row);
            combo(context, "Mouse1", row += 12, "toggleModSelection");
            combo(context, "Z", row += 12, "undoMovements");
            combo(context, "Y", row += 12, "redoMovements");
            row = 112;
            key(context, "Up", 31, row);
            key(context, "Left", 6, row += 12);
            key(context, "Down", 26, row);
            key(context, "Right", 51, row);
            describe(context, "| " + movement("moveWithPrecision"), row);
        } finally {
            context.getMatrices().pop();
        }
    }

    private void combo(DrawContext context, String key, int row, String description) {
        key(context, "CTRL", 6, row);
        describe(context, "+", 30, row);
        key(context, key, 36, row);
        describe(context, "| " + movement(description), row);
    }

    private static String movement(String key) {
        return LunarTranslations.translate("gui.movement", key);
    }

    private void key(DrawContext context, String label, int x, int y) {
        LunarUiFont font = LunarUiFont.get(LunarUiFont.Face.ROBOTO_MEDIUM_13);
        double w = font == null ? textRenderer.getWidth(label) : font.width(label);
        mesh(context, LunarShapeGeometry.fillQuads(new Rect(x, y, w + 4.0, 10.0), 2.0,
                LunarShapeGeometry.ALL_CORNERS), 0xFFFFFFFF);
        if (font != null) font.draw(context, label, x + 2, y, 0xFF000000);
        else context.drawText(textRenderer, label, x + 2, y + 1, 0xFF000000, false);
    }

    private void describe(DrawContext context, String text, int y) {
        describe(context, text, 80, y);
    }

    private void describe(DrawContext context, String text, int x, int y) {
        LunarUiFont font = LunarUiFont.get(LunarUiFont.Face.ROBOTO_MEDIUM_13);
        if (font != null) font.draw(context, text, x, y, 0xFFFFFFFF);
        else context.drawText(textRenderer, text, x, y + 1, 0xFFFFFFFF, false);
    }

    // ---------------------------------------------------------------- input

    /** Package-private framebuffer smoke access to the FPS box painted by the last frame. */
    HudPlacement smokeFpsPlacement() {
        for (var element : elements) if (element.moduleId().equals(HudEditorElements.FPS)) return element.drawn();
        return null;
    }

    /** Current real renderer bindings; the opt-in evidence runner uses these without inventing HUD boxes. */
    List<HudEditorElements.Element> smokeElements() {
        return List.copyOf(elements);
    }

    /** A point on the painted HUD that avoids settings, delete, resize and central navigation controls. */
    double[] smokeDragPoint(HudEditorElements.Element element) {
        HudPlacement p = element.drawn();
        for (double fy : new double[]{.5, .25, .75}) for (double fx : new double[]{.5, .25, .75}) {
            float x = (float) (p.screenX() + p.screenWidth() * fx);
            float y = (float) (p.screenY() + p.screenHeight() * fy);
            if (!contains(modsButton(), x, y) && !iconHit(x, y, cogPosition(element))
                    && !iconHit(x, y, deletePosition(element)) && !nearCorner(element, x, y))
                return new double[]{x, y};
        }
        throw new IllegalStateException("No unobstructed drag point on " + element.id() + ": " + p);
    }

    /** Synthetic input (smoke) has no preceding hover frame, so resolve the box under the press. */
    private void hoverAt(float mx, float my) {
        if (contains(modsButton(), mx, my)) {
            candidate = null;
            handle = null;
            return;
        }
        if (candidate != null) return;
        for (HudEditorElements.Element element : elements) {
            HudPlacement p = element.drawn();
            if (mx >= p.screenX() && mx <= p.screenX() + p.screenWidth()
                    && my >= p.screenY() && my <= p.screenY() + p.screenHeight()) {
                candidate = element.id();
                return;
            }
        }
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (drag != null && (button == 0 || button == 1)) {
            drag = HudEditorModel.updateDrag(drag, mouseX, mouseY, width, height,
                    button == 1 || buttonHeld(GLFW.GLFW_MOUSE_BUTTON_RIGHT));
            apply(drag.state());
        }
        return true;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        float mx = (float) mouseX;
        float my = (float) mouseY;
        hoverAt(mx, my);
        if (button == 0 && candidate == null && contains(modsButton(), mx, my)) {
            rectX = 0.0f;
            rectY = 0.0f;
            click();
            saveChanges();
            hud.openModBrowser();
            return true;
        }
        if (resize == null && candidate != null) {
            HudEditorElements.Element hovered = element(candidate);
            if (hovered != null && iconHit(mx, my, cogPosition(hovered))) {
                click();
                openSettings(hovered.moduleId());
                return true;
            }
            if (hovered != null && iconHit(mx, my, deletePosition(hovered))) {
                click();
                undo.add(Snapshot.of(hovered, nextHistoryTime()));
                redo.clear();
                hovered.setEnabled(false);
                changed(hovered);
                selected.remove(hovered.id());
                saveChanges();
                return true;
            }
        } else if (candidate == null) {
            selected.clear();
        }
        if ((button == 0 || button == 1) && handle != null && resize == null) {
            HudEditorElements.Element target = element(handle.id());
            if (target != null && nearCorner(target, mx, my)) {
                pending.clear();
                pending.add(Snapshot.of(target, nextHistoryTime()));
                resize = new Resize(target.id(), handle.corner());
                return true;
            }
        }
        if (resize == null && (button == 0 || button == 1)) {
            if (candidate != null) {
                long now = System.currentTimeMillis();
                pressMillis = now;
                pending.clear();
                long group = nextHistoryTime();
                for (HudEditorElements.Element element : elements) pending.add(Snapshot.of(element, group));
                drag = HudEditorModel.beginDrag(modelState(), candidate, mx, my, button, width, height,
                        hasControlDown());
                selected.clear();
                selected.addAll(drag.state().selected());
            } else {
                rectX = mx;
                rectY = my;
                rectMillis = System.currentTimeMillis();
            }
        }
        return true;
    }

    private static boolean nearCorner(HudEditorElements.Element element, float mx, float my) {
        HudPlacement p = element.drawn();
        double x = p.screenX();
        double y = p.screenY();
        double right = x + p.screenWidth();
        double bottom = y + p.screenHeight();
        double d = 2.5;
        boolean column = mx >= x - d && mx <= x + d || mx >= right - d && mx <= right + d;
        boolean row = my <= y + d && my >= y - d || my >= bottom - d && my <= bottom + d;
        return column && row;
    }

    private void openSettings(String moduleId) {
        saveChanges();
        // Owner actions can replace a child graph, so placement history must not retain those old children.
        undo.clear();
        redo.clear();
        pending.clear();
        drag = null;
        resize = null;
        hud.openModuleSettings(moduleId, this);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (resize != null) {
            undo.addAll(pending);
            redo.clear();
            pending.clear();
            resize = null;
            handle = null;
            saveChanges();
        }
        if (button == 0 || button == 1) {
            if (rectX != 0.0f || rectY != 0.0f) {
                rectX = 0.0f;
                rectY = 0.0f;
                selected.addAll(rectHits);
                rectHits.clear();
            }
            if (drag != null) finishDrag(button);
        }
        return true;
    }

    /** Release: reanchor every selected HUD, apply the quick right-click reset, record history and save. */
    private void finishDrag(int button) {
        long elapsed = Math.max(0L, System.currentTimeMillis() - pressMillis);
        HudEditorModel.Drag finished = drag;
        drag = null;
        HudEditorModel.Release release = HudEditorModel.release(finished, width, height, elapsed, hasShiftDown());
        apply(release.state());
        if (button == 1 && elapsed <= 250L) {
            HudAnchor anchor = release.state().widgets().get(finished.primaryId()).anchor();
            long now = System.currentTimeMillis();
            boolean shift = hasShiftDown();
            if (!shift && (anchor == HudAnchor.TOP_CENTER || anchor == HudAnchor.BOTTOM_CENTER_L
                    || anchor == HudAnchor.BOTTOM_CENTER_R)) {
                verticalPulse = now;
            } else if (!shift && (anchor == HudAnchor.MIDDLE_LEFT || anchor == HudAnchor.MIDDLE_RIGHT)) {
                horizontalPulse = now;
            } else {
                if (isMiddleRow(anchor)) horizontalPulse = now;
                if (isMiddleColumn(anchor)) verticalPulse = now;
            }
            click();
        }
        for (Snapshot snapshot : pending) {
            HudEditorModel.Widget widget = release.state().widgets().get(snapshot.element().id());
            if (widget != null && (!widget.offsets().equals(snapshot.offsets()) || widget.anchor() != snapshot.anchor())) undo.add(snapshot);
        }
        if (!pending.isEmpty() && undo.stream().anyMatch(snapshot -> snapshot.time() == pending.getFirst().time())) redo.clear();
        pending.clear();
        selected.clear();
        selected.addAll(release.state().selected());
        saveChanges();
        click();
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }
        if (hasControlDown()) {
            if (keyCode == GLFW.GLFW_KEY_Z) restore(undo, redo);
            else if (keyCode == GLFW.GLFW_KEY_Y) restore(redo, undo);
            else if (keyCode == GLFW.GLFW_KEY_X) cut();
        }
        if (isArrow(keyCode) && heldArrows.add(keyCode)) nudge(1);
        return true;
    }

    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        heldArrows.remove(keyCode);
        if (nudged && heldArrows.isEmpty()) {
            nudged = false;
            nudgeRecorded = false;
            saveChanges();
        }
        return true;
    }

    private static boolean isArrow(int keyCode) {
        return keyCode == GLFW.GLFW_KEY_LEFT || keyCode == GLFW.GLFW_KEY_RIGHT
                || keyCode == GLFW.GLFW_KEY_UP || keyCode == GLFW.GLFW_KEY_DOWN;
    }

    /** Held-arrow repeat after ten ticks, doubled after twenty, as the source update loop. */
    @Override
    public void tick() {
        while (undo.size() > 50) undo.removeFirst();
        if (selected.isEmpty() || heldArrows.isEmpty()) {
            arrowTicks = 0;
            return;
        }
        arrowTicks++;
        if (arrowTicks > 10) nudge(arrowTicks > 20 ? 2 : 1);
    }

    private void nudge(int step) {
        if (selected.isEmpty()) return;
        long window = client.getWindow().getHandle();
        int dx = 0;
        int dy = 0;
        if (InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_LEFT)) dx--;
        if (InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_RIGHT)) dx++;
        if (InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_UP)) dy--;
        if (InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_DOWN)) dy++;
        if (dx == 0 && dy == 0) return;
        if (!nudgeRecorded) {
            long group = nextHistoryTime();
            for (String id : selected) {
                var element = element(id);
                if (element != null) undo.add(Snapshot.of(element, group));
            }
            redo.clear();
            nudgeRecorded = true;
        }
        for (String id : selected) {
            HudEditorElements.Element element = element(id);
            if (element == null) continue;
            element.place(element.anchor(), element.offsets().translatedBy(dx * step, dy * step));
            changed(element);
            nudged = true;
        }
        var refreshed = new ArrayList<>(HudEditorElements.collect(hud));
        for (var element : elements) if (element.live() != null) refreshed.add(element);
        elements = refreshed;
    }

    /** Ctrl+Z / Ctrl+Y: restore the newest group (same timestamp) and record the inverse on the other list. */
    private void restore(List<Snapshot> from, List<Snapshot> to) {
        if (from.isEmpty()) return;
        long time = from.getLast().time();
        List<Snapshot> group = new ArrayList<>();
        for (Snapshot snapshot : from) if (snapshot.time() == time) group.add(snapshot);
        Map<String, HudEditorElements.Element> live = new LinkedHashMap<>();
        for (HudEditorElements.Element element : elements) live.put(element.id(), element);
        for (Snapshot snapshot : group) {
            HudEditorElements.Element current = live.getOrDefault(snapshot.element().id(), snapshot.element());
            to.add(Snapshot.of(current, time));
            snapshot.element().setEnabled(snapshot.enabled());
            snapshot.element().scale(snapshot.scale());
            snapshot.element().place(snapshot.anchor(), snapshot.offsets());
            changed(snapshot.element());
        }
        from.removeAll(group);
        saveChanges();
    }

    private void cut() {
        if (selected.isEmpty()) return;
        long now = nextHistoryTime();
        for (String id : selected) {
            HudEditorElements.Element element = element(id);
            if (element == null) continue;
            undo.add(Snapshot.of(element, now));
            element.setEnabled(false);
            changed(element);
        }
        redo.clear();
        selected.clear();
        saveChanges();
    }

    @Override
    public void close() {
        saveChanges();
        client.setScreen(parent);
    }

    @Override
    public void removed() {
        // Settings/browser navigation and window changes can remove a screen without close().
        saveChanges();
        heldArrows.clear();
        nudged = false;
        nudgeRecorded = false;
        super.removed();
    }

    private long nextHistoryTime() {
        historyTime = Math.max(System.currentTimeMillis(), historyTime + 1);
        return historyTime;
    }

    private void changed(HudEditorElements.Element element) {
        if (element.persist() != null) dirty.put(element.moduleId(), element.persist());
    }

    private void saveChanges() {
        for (Runnable persist : dirty.values()) persist.run();
        dirty.clear();
        hud.save();
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    private void click() {
        long now = System.currentTimeMillis();
        if (now - lastClick < 50L) return;
        lastClick = now;
        client.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.UI_BUTTON_CLICK, 1.0f));
    }

    // ---------------------------------------------------------------- drawing helpers

    private void resetStars(long now) {
        for (int i = 0; i < stars.length; i++) {
            stars[i] = new Star(now);
            starInitialAlpha[i] = Math.max(ThreadLocalRandom.current().nextFloat(), 0.8f);
        }
    }

    /** One twinkling logo star: eased fade-in, hold, then an eased fade-out to 15% before respawning. */
    private static final class Star {
        private final long start;
        private final long lifetime;
        private final long fadeIn;
        private final long fadeOut;

        Star(long now) {
            start = now;
            lifetime = ThreadLocalRandom.current().nextLong(4000L, 12000L);
            fadeIn = Math.min((long) Math.min(lifetime * 0.2f, 3000.0f), 1500L);
            fadeOut = Math.min((long) (lifetime * 0.4f), 5000L);
        }

        boolean running(long now) {
            return now - start < lifetime;
        }

        boolean fadedIn(long now) {
            return now - start >= fadeIn;
        }

        float alpha(long now) {
            long elapsed = now - start;
            if (elapsed < fadeIn) return Math.max(ease(elapsed / (float) fadeIn), 0.15f);
            long remaining = lifetime - elapsed;
            if (remaining <= fadeOut) return 1.0f - 0.85f * ease(1.0f - remaining / (float) fadeOut);
            return 1.0f;
        }
    }

    private static float ease(float f) {
        f = Math.clamp(f, 0.0f, 1.0f);
        return f < 0.5f ? 2.0f * f * f : -1.0f + (4.0f - 2.0f * f) * f;
    }

    private static float pulse(long elapsed) {
        float f = Math.clamp(elapsed / (float) PULSE_MS, 0.0f, 1.0f);
        return (float) (Math.cos((f * 2.0f - 1.0f) * Math.PI) + 1.0) / 2.0f;
    }

    private static int alpha(float value) {
        return Math.round(Math.clamp(value, 0.0f, 1.0f) * 255.0f) << 24;
    }

    private static void logo(DrawContext context, Identifier texture, float x, float y, float w, float h, int color) {
        context.getMatrices().push();
        try {
            context.getMatrices().translate(x, y, 0.0f);
            context.getMatrices().scale(w / 128.0f, h / 117.0f, 1.0f);
            context.drawTexture(RenderLayer::getGuiTextured, texture, 0, 0, 0, 0, 128, 117, 128, 117, color);
        } finally {
            context.getMatrices().pop();
        }
    }

    private static void icon(DrawContext context, Identifier texture, float x, float y, int color) {
        context.getMatrices().push();
        try {
            context.getMatrices().translate(x, y, 0.0f);
            context.getMatrices().scale(8.0f / 17.0f, 8.0f / 17.0f, 1.0f);
            context.drawTexture(RenderLayer::getGuiTextured, texture, 0, 0, 0, 0, 17, 17, 17, 17, color);
        } finally {
            context.getMatrices().pop();
        }
    }

    /** Fractional two-corner rectangle through the GUI layer. */
    private static void fill(DrawContext context, float x1, float y1, float x2, float y2, int color) {
        if (x2 <= x1 || y2 <= y1 || color >>> 24 == 0) return;
        var matrix = context.getMatrices().peek().getPositionMatrix();
        context.draw(consumers -> {
            var vertices = consumers.getBuffer(RenderLayer.getGui());
            vertices.vertex(matrix, x1, y2, 0).color(color);
            vertices.vertex(matrix, x2, y2, 0).color(color);
            vertices.vertex(matrix, x2, y1, 0).color(color);
            vertices.vertex(matrix, x1, y1, 0).color(color);
        });
    }

    private static void outline(DrawContext context, float x, float y, float w, float h, float t, int color) {
        fill(context, x, y, x + w, y + t, color);
        fill(context, x, y + h - t, x + w, y + h, color);
        fill(context, x, y + t, x + t, y + h - t, color);
        fill(context, x + w - t, y + t, x + w, y + h - t, color);
    }

    private static void mesh(DrawContext context, List<LunarShapeGeometry.Quad> quads, int color) {
        if (quads.isEmpty() || color >>> 24 == 0) return;
        var matrix = context.getMatrices().peek().getPositionMatrix();
        context.draw(consumers -> {
            var vertices = consumers.getBuffer(RenderLayer.getGui());
            for (var quad : quads) {
                vertices.vertex(matrix, (float) quad.a().x(), (float) quad.a().y(), 0).color(color);
                vertices.vertex(matrix, (float) quad.b().x(), (float) quad.b().y(), 0).color(color);
                vertices.vertex(matrix, (float) quad.c().x(), (float) quad.c().y(), 0).color(color);
                vertices.vertex(matrix, (float) quad.d().x(), (float) quad.d().y(), 0).color(color);
            }
        });
    }
}
