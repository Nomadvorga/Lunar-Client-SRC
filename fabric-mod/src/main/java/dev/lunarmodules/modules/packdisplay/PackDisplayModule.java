package dev.lunarmodules.modules.packdisplay;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/** PackDisplay, with source painting policies and current-frame HUD placement. */
public final class PackDisplayModule {
    public static final String ID = "PACK_DISPLAY";
    public static final HudSize SIZE = new HudSize(12, 24, 64, 60, 100, 300);
    private static final Pattern COLORS = Pattern.compile("(?i)§[0-9A-F]");

    public enum Order {
        FIRST("first"), LAST("last");
        public final String id;
        Order(String id) { this.id = id; }
    }
    public enum Replacement {
        NONE("none"), FULL("full_text"), WHITE_ONLY("white_only_text");
        public final String id;
        Replacement(String id) { this.id = id; }
    }
    public static final class Settings {
        public final HudSettings hud = new HudSettings(0, 0, Anchor.TOP_RIGHT, SIZE);
        public boolean packIcon = true, packDescription = false, packExtension = false;
        public Order packOrder = Order.FIRST;
        public Replacement titleReplacement = Replacement.WHITE_ONLY;
        /** Serialized key is textColor; UI translation key is titleReplacementColor. */
        public int textColor = -1;
        public Replacement descriptionReplacement = Replacement.NONE;
        public int descriptionReplacementColor = -1;
        public HudColor textColorEffect;
        public boolean moveTitleDown = true;
        public boolean keepBold = true, keepItalic = true, keepUnderline = true;
        public boolean keepStrikethrough = true, keepObfuscated = true;
    }

    public record Texture(String id) { public Texture { Objects.requireNonNull(id); } }
    public interface Pack {
        String name();
        Optional<BufferedImage> image();
        /** Bridge description + font wrapLines + component-to-legacy conversion. Null allowed. */
        List<String> wrappedDescription(int pixelWidth) throws IOException;
    }
    public interface Services {
        /** The native texture manager owns registrations and replacement of matching names. */
        Texture registerDynamicTexture(String name, BufferedImage image);
        /** A real built-in pack icon supplied by the host when a pack has no readable image. */
        default Texture fallbackTexture() { return null; }
        String translation(String key);
        void warning(String message);
    }
    public interface Canvas extends HudCanvas {
        /** Legacy formatting is interpreted by the font; return its actual ending x. */
        float legacyText(String text, float x, float y, int argb, boolean shadow);
        void texture(Texture texture, float x, float y, float width, float height, int argb);
    }
    public record Layout(float width, float height, String title, float textX, float textY,
                         boolean descriptionVisible, boolean iconVisible) {}

    private final Settings settings;
    private final Services services;
    private final Texture fallback;
    private Texture thumbnail;
    private List<String> description;
    private Pack selected;

    public PackDisplayModule(Settings settings, Services services, Pack defaultPack) {
        this.settings = Objects.requireNonNull(settings);
        this.services = Objects.requireNonNull(services);
        Optional<BufferedImage> image = Objects.requireNonNull(defaultPack).image();
        if (image.isPresent()) {
            fallback = Objects.requireNonNull(services.registerDynamicTexture(
                    "default-pack-display-thumbnail", image.get()));
        } else {
            services.warning("Failed to load vanilla pack thumbnail");
            fallback = services.fallbackTexture();
        }
        thumbnail = fallback;
    }
    public Settings settings() { return settings; }
    public Texture thumbnail() { return thumbnail; }
    public Pack selected() { return selected; }
    public List<String> description() { return description; }

    public void setEnabled(boolean enabled, Pack selectedResourcePack, List<? extends Pack> allSelectedPacks) {
        settings.hud.enabled = enabled;
        if (enabled) refresh(selectedResourcePack, allSelectedPacks);
    }

    public void setOrder(Order order, Pack selectedResourcePack, List<? extends Pack> allSelectedPacks) {
        settings.packOrder = Objects.requireNonNull(order);
        refresh(selectedResourcePack, allSelectedPacks);
    }

    /** Call on enable, resource-pack event, and packOrder changes, as in m_17799. */
    public void refresh(Pack selectedResourcePack, List<? extends Pack> allSelectedPacks) {
        Pack pack = selectedResourcePack;
        if (settings.packOrder == Order.FIRST && !allSelectedPacks.isEmpty()) {
            pack = allSelectedPacks.get(allSelectedPacks.size() - 1);
        }
        // m_17800 dereferences the selected pack even though m_17801 accepts null.
        Objects.requireNonNull(pack, "selected resource pack (vanilla pack is a real pack)");
        Optional<BufferedImage> image = pack.image();
        thumbnail = image.isPresent() ? Objects.requireNonNull(services.registerDynamicTexture(
                "pack-display-thumbnail", image.get())) : fallback;
        description = readDescription(pack);
        selected = pack;
    }

    private List<String> readDescription(Pack pack) {
        if (pack == null || pack.name().equals("textures")) {
            return List.of(services.translation("defaultDescription"));
        }
        try {
            List<String> lines = pack.wrappedDescription(256);
            return lines == null ? null : List.copyOf(lines);
        } catch (IOException ignored) {
            return null;
        }
    }

    public String format(String text, boolean isDescription) {
        if (!settings.keepBold) text = text.replace("§l", "");
        if (!settings.keepItalic) text = text.replace("§o", "");
        if (!settings.keepUnderline) text = text.replace("§n", "");
        if (!settings.keepStrikethrough) text = text.replace("§m", "");
        if (!settings.keepObfuscated) text = text.replace("§k", "");
        Replacement replacement = isDescription ? settings.descriptionReplacement : settings.titleReplacement;
        return replacement == Replacement.FULL ? COLORS.matcher(text).replaceAll("") : text;
    }

    public Layout measure(HudCanvas canvas, float x, float y) {
        boolean showDescription = settings.packDescription && description != null && !description.isEmpty();
        String title;
        if (selected != null && !selected.name().equals("textures") && !selected.name().equals("vanilla")) {
            title = selected.name();
            if (!settings.packExtension) title = title.replace(".zip", "");
        } else title = services.translation("default");
        title = format(title, false);
        if (!settings.hud.background && settings.hud.brackets) title = "[" + title + "]";
        float width = canvas.textWidth(title);
        int fontHeight = (int) canvas.fontHeight();
        float contentHeight = fontHeight;
        if (showDescription || !settings.moveTitleDown && description != null) {
            contentHeight += description.size() * (fontHeight + 2.0f);
            if (showDescription) {
                // Original measures unfiltered description strings.
                for (String line : description) width = Math.max(width, canvas.textWidth(line));
            }
        }
        float height = Math.max(contentHeight, settings.hud.backgroundHeight) + 4.0f;
        boolean icon = settings.packIcon && thumbnail != null;
        width += 8.0f + (icon ? height : 0.0f);
        return new Layout(width, height, title, 4.0f + (icon ? x + height : x),
                y + (height - contentHeight) / 2.0f, showDescription, icon);
    }

    /** Paints in the original mover's unscaled coordinates. Lifecycle gating is the caller's job. */
    public Layout renderAt(Canvas canvas, float x, float y) {
        Layout layout = measure(canvas, x, y);
        HudSettings hud = settings.hud;
        if (hud.background) PackPainter.background(canvas, x, y, layout.width(), layout.height(), hud);
        if (layout.iconVisible()) canvas.texture(thumbnail, x, y, layout.height(), layout.height(), -1);
        boolean brackets = !hud.background && hud.brackets;
        if (settings.titleReplacement == Replacement.NONE) {
            if (brackets) {
                String middle = layout.title().substring(1, layout.title().length() - 1);
                float end = canvas.legacyText("[", layout.textX(), layout.textY(),
                        PackPainter.color(hud.bracketColorEffect, hud.bracketColor, layout.textY()), hud.textShadow);
                end = canvas.legacyText(middle, end, layout.textY(), -1, hud.textShadow);
                canvas.legacyText("]", end, layout.textY(),
                        PackPainter.color(hud.bracketColorEffect, hud.bracketColor, end + layout.textY()), hud.textShadow);
            } else canvas.legacyText(layout.title(), layout.textX(), layout.textY(), -1, hud.textShadow);
        } else PackPainter.text(canvas, layout.title(), layout.textX(), layout.textY(),
                settings.textColor, settings.textColorEffect, hud, brackets);
        if (layout.descriptionVisible()) {
            float lineY = layout.textY() + (int) canvas.fontHeight() + 2.0f;
            // Original calls C_02748.get(), not m_12771: description color ignores chroma.
            int color = settings.descriptionReplacement == Replacement.NONE ? -1 : settings.descriptionReplacementColor;
            for (String line : description) {
                canvas.legacyText(format(line, true), layout.textX(), lineY, color, hud.textShadow);
                lineY += (int) canvas.fontHeight() + 2;
            }
        }
        return layout;
    }

    /** Full mover entry point; renderAt remains available for an existing mover adapter. */
    public HudPlacement render(Canvas canvas, int viewportWidth, int viewportHeight) {
        if (!settings.hud.enabled) return null;
        Layout layout = measure(canvas, 0, 0);
        HudSettings hud = settings.hud;
        HudPlacement placement = HudPlacement.calculate(hud.anchor, viewportWidth, viewportHeight,
                layout.width(), layout.height(), hud.x, hud.y, hud.scale);
        if (hud.positionGridFactor > 0) placement = placement.pixelAligned(hud.positionGridFactor);
        canvas.push(0, 0, hud.scale);
        try { renderAt(canvas, placement.x(), placement.y()); }
        finally { canvas.pop(); }
        return new HudPlacement(placement.x(), placement.y(), placement.scale(), layout.width(), layout.height());
    }
}
