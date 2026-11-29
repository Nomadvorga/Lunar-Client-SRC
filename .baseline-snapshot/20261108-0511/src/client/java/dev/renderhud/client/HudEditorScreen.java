package dev.renderhud.client;

import dev.renderhud.core.FpsHudLayout;
import dev.renderhud.core.HudAnchor;
import dev.renderhud.core.HudEditorModel;
import dev.renderhud.core.HudPlacement;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.function.BooleanSupplier;

/** Native FPS editor path backed by the recovered Lunar drag/release semantics. */
final class HudEditorScreen extends Screen {
    private final RenderHudClient hud;
    private final Screen parent;
    private FpsHudLayout.Layout bounds;
    private HudEditorModel.Drag drag;
    private long dragStartedNanos;
    private boolean savedOnClose;

    HudEditorScreen(RenderHudClient hud) {
        this(hud, null);
    }

    HudEditorScreen(RenderHudClient hud, Screen parent) {
        super(Text.translatable("screen.renderhud.title"));
        this.hud = hud;
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = width / 2 - 147;
        int top = height - 96;
        toggle("enabled", left, top, () -> hud.settings().enabled,
                () -> hud.settings().enabled = !hud.settings().enabled);
        toggle("background", left + 150, top, () -> hud.settings().background,
                () -> hud.settings().background = !hud.settings().background);
        toggle("shadow", left, top + 24, () -> hud.settings().textShadow,
                () -> hud.settings().textShadow = !hud.settings().textShadow);
        toggle("brackets", left + 150, top + 24, () -> hud.settings().brackets,
                () -> hud.settings().brackets = !hud.settings().brackets);
        toggle("reverse", left, top + 48, () -> hud.settings().reverseOrder,
                () -> hud.settings().reverseOrder = !hud.settings().reverseOrder);
        addDrawableChild(ButtonWidget.builder(anchorLabel(), button -> cycleAnchor())
                .dimensions(left + 150, top - 24, 144, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("screen.renderhud.reset"), button -> {
            hud.resetFps();
            clearAndInit();
        }).dimensions(left + 150, top + 48, 144, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("screen.renderhud.done"), button -> close())
                .dimensions(left, top + 72, 294, 20).build());
    }

    private void toggle(String key, int x, int y, BooleanSupplier value, Runnable change) {
        addDrawableChild(ButtonWidget.builder(label(key, value.getAsBoolean()), button -> {
            change.run();
            button.setMessage(label(key, value.getAsBoolean()));
        }).dimensions(x, y, 144, 20).build());
    }

    private Text label(String key, boolean value) {
        return Text.translatable("screen.renderhud." + key).append(": ")
                .append(Text.translatable(value ? "options.on" : "options.off"));
    }

    private Text anchorLabel() {
        return Text.literal("Anchor: " + hud.settings().anchor.id());
    }

    private void cycleAnchor() {
        HudAnchor[] anchors = HudAnchor.values();
        HudAnchor current = hud.settings().anchor;
        HudAnchor next = anchors[(current.ordinal() + 1) % anchors.length];
        HudEditorModel.State state = modelState().select("fps", false);
        HudEditorModel.State changed = HudEditorModel.changeAnchor(state, "fps", next,
                width, height);
        var widget = changed.widgets().get("fps");
        hud.settings().anchor = next;
        hud.settings().x = widget.offsets().x();
        hud.settings().y = widget.offsets().y();
        clearAndInit();
    }

    private HudEditorModel.State modelState() {
        float width = bounds == null ? 56 : bounds.width();
        float height = bounds == null ? 18 : bounds.height();
        return HudEditorModel.State.of(new HudEditorModel.Widget("fps", hud.settings().anchor,
                new HudPlacement.Offsets((float) hud.settings().x, (float) hud.settings().y), width, height,
                (float) hud.settings().scale));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0x66000000);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 8, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.translatable("screen.renderhud.help"), width / 2, 22, 0xFFFFFFFF);
        bounds = hud.render(context, true);
        int x = (int) Math.floor(bounds.placement().screenX()) - 1;
        int y = (int) Math.floor(bounds.placement().screenY()) - 1;
        int w = (int) Math.ceil(bounds.width() * bounds.scale()) + 2;
        int h = (int) Math.ceil(bounds.height() * bounds.scale()) + 2;
        context.drawBorder(x, y, w, h, 0xFFAAAAAA);
        context.drawTextWithShadow(textRenderer, String.format(java.util.Locale.ROOT,
                "x: %.2f  y: %.2f  scale: %.2f", hud.settings().x, hud.settings().y, hud.settings().scale),
                6, height - 110, 0xFFFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    private boolean overHud(double x, double y) {
        return bounds != null && bounds.placement().contains(x, y);
    }

    /** Package-private framebuffer smoke access; normal input never uses this. */
    FpsHudLayout.Layout smokeBounds() {
        return bounds;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (super.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        if ((button == 0 || button == 1) && overHud(mouseX, mouseY)) {
            drag = HudEditorModel.beginDrag(modelState(), "fps", mouseX, mouseY, button,
                    width, height);
            dragStartedNanos = System.nanoTime();
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (drag != null && (button == 0 || button == 1) && bounds != null) {
            boolean secondaryHeld = button == 1 || (client != null
                    && GLFW.glfwGetMouseButton(client.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_RIGHT)
                    == GLFW.GLFW_PRESS);
            drag = HudEditorModel.updateDrag(drag, mouseX, mouseY, width, height, secondaryHeld);
            apply(drag.state());
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (drag != null && button == drag.button()) {
            long elapsedMillis = Math.max(0L, (System.nanoTime() - dragStartedNanos) / 1_000_000L);
            HudEditorModel.Release release = HudEditorModel.release(drag, width, height,
                    elapsedMillis, hasShiftDown());
            apply(release.state());
            drag = null;
            hud.save();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    private void apply(HudEditorModel.State state) {
        HudEditorModel.Widget widget = state.widgets().get("fps");
        hud.settings().anchor = widget.anchor();
        hud.settings().x = widget.offsets().x();
        hud.settings().y = widget.offsets().y();
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (overHud(mouseX, mouseY)) {
            hud.settings().scale = Math.round((hud.settings().scale + verticalAmount * 0.05) * 100) / 100.0;
            hud.settings().normalize();
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public void close() {
        if (!hud.save()) {
            savedOnClose = false;
            return;
        }
        savedOnClose = true;
        client.setScreen(parent);
    }

    @Override
    public void removed() {
        if (!savedOnClose) {
            hud.save();
        }
        super.removed();
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
