package dev.lunarmodules.modules.ping;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** The PING_HUD child, including the original one-frame dimension update. */
public final class PingHud {
    public static final String ID = "PING_HUD";
    /** Native matrix boundary used only by the five-bar icon path. */
    public interface IconCanvas extends HudCanvas {
        /** Push; translate(centerX,y,0); scale(2,2,1); translate(-5,0,0). Pop with pop(). */
        void pushPingBars(float centerX, float y);
    }
    public static final class Settings {
        public final HudSettings hud = new HudSettings();
        public int pingIconColor = -16711909;
        public int pingIconBackgroundColor = -10461088;
        public HudColor pingIconColorEffect, pingIconBackgroundColorEffect;
        public boolean iconShadow = true;
        public boolean overridePingTextColor = false;
        public int pingPrefixColor = -1;
        public int pingTextColor = -1;
        public boolean iconMode = false;
        public boolean dynamicIconColor = false;
        public Settings() { hud.enabled = true; hud.x = 70; hud.y = 86; }
    }
    public record Layout(HudPlacement placement, PingModule.RichText text, float textX, float textY,
                         float nextWidth, float nextHeight, int activeBars) {}

    public final Settings settings = new Settings();
    private final PingModule parent;
    private float width = 56;
    private float height = 18;

    public PingHud(PingModule parent) { this.parent = Objects.requireNonNull(parent); }
    public String getId() { return ID; }
    public float width() { return width; }
    public float height() { return height; }

    /** Host handles child/parent enabled gates, just as the original module dispatcher. */
    public Layout render(HudCanvas canvas, PingModule.Labels labels, PingModule.ReplayValues replay,
                         int viewportWidth, int viewportHeight) {
        HudSettings hud = settings.hud;
        if (settings.iconMode && !(canvas instanceof IconCanvas)) {
            throw new UnsupportedOperationException("Ping icon mode requires PingHud.IconCanvas");
        }
        int value = replay.intercept(ID, "ping", parent.displayedPing());
        HudPlacement placement = place(hud, width, height, viewportWidth, viewportHeight);
        canvas.push(0, 0, placement.scale());
        try {
            PingPainter.background(canvas, hud, placement);
            // Unlike the generic text HUD, Ping draws a border even without a background.
            if (hud.border) PingPainter.border(canvas, hud, placement);
            float nextWidth = 0;
            float textY = 0;
            int bars = -1;
            if (settings.iconMode) {
                bars = activeBars(value);
                int color = settings.dynamicIconColor ? parent.numberColor(value) : settings.pingIconColor;
                HudColor effect = settings.dynamicIconColor ? parent.numberColorEffect(value) : settings.pingIconColorEffect;
                ((IconCanvas) canvas).pushPingBars(placement.x() + width / 2.0f, placement.y());
                try {
                    for (int bar = 0; bar < 5; bar++) {
                        int barColor = bar < bars ? color : settings.pingIconBackgroundColor;
                        HudColor barEffect = bar < bars ? effect : settings.pingIconBackgroundColorEffect;
                        PingPainter.bar(canvas, bar, barColor, barEffect, settings.iconShadow);
                    }
                } finally { canvas.pop(); }
                nextWidth += hud.background ? 4 : 8;
                textY += 18;
            } else if (hud.background) {
                nextWidth += 4;
                textY += 5;
            } else {
                textY++;
            }

            String prefix = parent.settings.pingPrefix;
            boolean showPrefix = parent.settings.showPingPrefix;
            boolean brackets = !hud.background && hud.brackets;
            PingModule.RichText number = parent.format(value, true,
                    settings.overridePingTextColor ? settings.pingTextColor : null, labels);
            float numberWidth = textWidth(canvas, number);
            float prefixWidth = showPrefix ? canvas.textWidth(prefix) : 0;
            if (brackets) {
                if (showPrefix) prefixWidth += canvas.textWidth("[");
                else numberWidth += canvas.textWidth("[");
                numberWidth += canvas.textWidth("]");
            }
            nextWidth += prefixWidth + numberWidth;
            nextWidth += !brackets && !hud.background ? 1 : 4;
            float textX = !hud.background && !settings.iconMode ? 0 : width / 2 - nextWidth / 2 + 4;
            // C_04309 scales only; preserve the source's left-associated absolute CENTER expression.
            float absoluteX = !hud.background && !settings.iconMode ? placement.x()
                    : placement.x() + width / 2.0f - nextWidth / 2.0f + 4.0f;
            float absoluteY = placement.y() + textY;

            List<PingModule.Run> all = new ArrayList<>();
            if (brackets) all.add(new PingModule.Run("[", PingModule.opaque(hud.bracketColor)));
            if (showPrefix) all.add(new PingModule.Run(prefix, PingModule.opaque(settings.pingPrefixColor)));
            all.addAll(number.runs());
            if (brackets) all.add(new PingModule.Run("]", PingModule.opaque(hud.bracketColor)));
            PingModule.RichText text = new PingModule.RichText(all);
            // Keep the source's separate prefix/component origins, rather than re-centering runs.
            List<PingModule.Run> prefixRuns = new ArrayList<>();
            if (showPrefix) {
                if (brackets) prefixRuns.add(new PingModule.Run("[", PingModule.opaque(hud.bracketColor)));
                prefixRuns.add(new PingModule.Run(prefix, PingModule.opaque(settings.pingPrefixColor)));
                draw(canvas, new PingModule.RichText(prefixRuns), absoluteX, absoluteY, hud.textShadow);
            }
            List<PingModule.Run> numberRuns = new ArrayList<>();
            if (brackets && !showPrefix) numberRuns.add(new PingModule.Run("[", PingModule.opaque(hud.bracketColor)));
            numberRuns.addAll(number.runs());
            if (brackets) numberRuns.add(new PingModule.Run("]", PingModule.opaque(hud.bracketColor)));
            draw(canvas, new PingModule.RichText(numberRuns), absoluteX + prefixWidth, absoluteY, hud.textShadow);
            float nextHeight = settings.iconMode ? 28 : (hud.background ? 18 : 10);
            width = nextWidth;
            height = nextHeight;
            return new Layout(placement, text, textX, textY, nextWidth, nextHeight, bars);
        } finally { canvas.pop(); }
    }

    public static int activeBars(int ping) {
        if (ping < 0) return 0;
        if (ping < 150) return 5;
        if (ping < 300) return 4;
        if (ping < 600) return 3;
        return ping < 1000 ? 2 : 1;
    }

    static float textWidth(HudCanvas canvas, PingModule.RichText text) {
        float result = 0;
        for (PingModule.Run run : text.runs()) result += canvas.textWidth(run.text());
        return result;
    }

    public static float draw(HudCanvas canvas, PingModule.RichText text, float x, float y, boolean shadow) {
        for (PingModule.Run run : text.runs()) {
            canvas.text(run.text(), x, y, run.argb(), shadow);
            x += canvas.textWidth(run.text());
        }
        return x;
    }

    private static HudPlacement place(HudSettings settings, float width, float height, int vw, int vh) {
        HudPlacement result = HudPlacement.calculate(settings.anchor, vw, vh, width, height,
                settings.x, settings.y, settings.scale);
        return settings.positionGridFactor > 0 ? result.pixelAligned(settings.positionGridFactor) : result;
    }
}
