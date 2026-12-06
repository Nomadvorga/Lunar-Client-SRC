package dev.lunarmodules.modules.cps;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.Objects;

/** Cps and its C_03076 renderer, with the original post-text separator. */
public final class CpsModule {
    public static final String ID = "CPS";
    public static final HudSize SIZE = new HudSize(10, 18, 22, 40, 56, 62);
    public final Settings settings;
    private final ClickCounter counter;
    private final ReplayValues replay;
    private final Labels labels;
    private final TextHudRenderer renderer = new TextHudRenderer();

    public static final class Settings {
        public final HudSettings hud = new HudSettings(10.0F, 103.0F, Anchor.TOP_LEFT, SIZE);
        private boolean rightClick;
        public boolean showCPSText = true;
        public boolean reverseText;
        public boolean ignoreCancelledClicks;
        public int lineColor = -14671840;
        public HudColor lineColorEffect;
        private final Runnable rightClickChanged;

        private Settings(Runnable rightClickChanged) { this.rightClickChanged = rightClickChanged; }
        public boolean rightClick() { return rightClick; }

        /** Both transitions clear the shared right list; repeated identical values do not. */
        public void setRightClick(boolean value) {
            if (rightClick != value) {
                rightClick = value;
                rightClickChanged.run();
            }
        }
    }

    @FunctionalInterface
    public interface ReplayValues {
        int value(String key, int liveValue);
        ReplayValues LIVE = (key, liveValue) -> liveValue;
    }

    /** C_02295.f_05888 is the localized global label with translation key "cps". */
    @FunctionalInterface
    public interface Labels { String cps(); }

    public CpsModule(Labels labels) { this(new ClickCounter(), ReplayValues.LIVE, labels); }

    public CpsModule(ClickCounter counter, ReplayValues replay, Labels labels) {
        this.counter = Objects.requireNonNull(counter);
        this.replay = Objects.requireNonNull(replay);
        this.labels = Objects.requireNonNull(labels);
        this.settings = new Settings(counter::clearRight);
    }

    public String getId() { return ID; }
    public ClickCounter counter() { return counter; }

    public String text() {
        String separator = settings.rightClick() ? "  " : "";
        String labelSpace = settings.showCPSText ? " " : "";
        String left = Integer.toString(replay.value("leftCPS", counter.left(settings.ignoreCancelledClicks)));
        // This interception occurs even while rightClick is disabled.
        String right = Integer.toString(replay.value("rightCPS", counter.right()));
        if (!settings.rightClick()) {
            right = "";
        }
        String label = settings.showCPSText ? Objects.requireNonNull(labels.cps()) : "";
        return settings.reverseText ? label + labelSpace + left + separator + right
                : left + separator + right + labelSpace + label;
    }

    public TextHudRenderer.Layout render(HudCanvas canvas, int viewportWidth, int viewportHeight) {
        TextHudRenderer.Layout layout = renderer.render(canvas, settings.hud, text(),
                viewportWidth, viewportHeight);
        if (settings.rightClick()) {
            HudPlacement placement = layout.placement();
            // m_15428 calls m_15366 again; its measurement intentionally excludes brackets.
            float contentWidth = canvas.textWidth(text());
            // This term uses live CPS even when the displayed count came from replay.
            float leftWidth = canvas.textWidth(counter.left(settings.ignoreCancelledClicks) + " ");
            float labelWidth = settings.reverseText && settings.showCPSText
                    ? canvas.textWidth(Objects.requireNonNull(labels.cps()) + " ") : 0.0F;
            float separatorX = placement.x() + placement.width() / 2.04F - contentWidth / 2.0F;
            if (settings.reverseText) {
                separatorX += labelWidth;
            }
            separatorX += leftWidth;
            // Retain the source's absolute-coordinate float arithmetic before scaling.
            canvas.push(0.0F, 0.0F, placement.scale());
            try {
                if (settings.hud.textShadow) {
                    canvas.fill(separatorX + 0.25F, placement.y() + placement.height() / 2.0F - 4.0F,
                            1.0F, 9.0F, 1862270976);
                }
                float lineX = separatorX - 0.5F;
                float lineY = placement.y() + placement.height() / 2.0F - 4.5F;
                if (settings.lineColorEffect == null) {
                    canvas.fill(lineX, lineY, 1.0F, 9.0F, settings.lineColor);
                } else {
                    // C_02748.m_12801 uses width (1), including for its second Y endpoint.
                    int left = settings.lineColorEffect.at(lineX + 1.0F + lineY);
                    int right = settings.lineColorEffect.at(lineX + (lineY + 1.0F));
                    canvas.gradient(lineX, lineY, 1.0F, 9.0F, left, right, right, left);
                }
            } finally {
                canvas.pop();
            }
        }
        return layout;
    }
}
