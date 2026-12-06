package dev.lunarmodules.modules.serveraddress;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import javax.imageio.ImageIO;

/** SERVER_ADDRESS; values, icon lifecycle and the specialized string/texture painter. */
public final class ServerAddressModule {
    public static final String ID = "SERVER_ADDRESS";
    public static final HudSize HUD_SIZE = new HudSize(10, 18, 22, 40, 56, 62);
    public static final TextureId UNKNOWN_SERVER = new TextureId("minecraft", "textures/misc/unknown_server.png");
    public static final class Settings {
        public final HudSettings hud = new HudSettings(70, 66, Anchor.TOP_LEFT, HUD_SIZE);
        public boolean serverIcon = true;
        public Settings() { hud.staticBackgroundWidthOverride = text -> false; }
    }
    public record ServerData(String serverIP, String base64Icon) {}
    public interface ServerProvider {
        ServerData currentServer();
        /** Null unless the hosted-world context has an owner. */
        String hostedWorldOwner();
    }
    @FunctionalInterface public interface Labels { String playersWorld(); }
    @FunctionalInterface public interface ReplayValues {
        String intercept(String moduleId, String key, String liveValue);
        static ReplayValues live() { return (module, key, value) -> value; }
    }
    public record TextureId(String namespace, String path) {
        public TextureId { Objects.requireNonNull(namespace); Objects.requireNonNull(path); }
    }
    @FunctionalInterface public interface IconDecoder { Optional<BufferedImage> decodeBase64(String encoded); }
    public interface TextureService {
        void delete(TextureId texture);
        TextureId uploadDynamic(String name, BufferedImage image);
    }
    /** Full-image UV rectangle, in the active HudCanvas transform. No hidden texture fallback. */
    public interface TextureCanvas extends HudCanvas {
        void texture(TextureId texture, float x, float y, float width, float height, int argb);
    }

    /** Local byte decoding only. No URL, filesystem, size coercion, or image download path. */
    public static final class ImageIoIconDecoder implements IconDecoder {
        private final Consumer<IOException> errors;
        public ImageIoIconDecoder(Consumer<IOException> errors) { this.errors = Objects.requireNonNull(errors); }
        @Override public Optional<BufferedImage> decodeBase64(String encoded) {
            // Netty's standard decoder accepts these whitespace characters, not data-URL prefixes.
            String compact = encoded.replace(" ", "").replace("\t", "").replace("\r", "").replace("\n", "");
            byte[] bytes = Base64.getDecoder().decode(compact);
            try (ByteArrayInputStream input = new ByteArrayInputStream(bytes)) {
                return Optional.ofNullable(ImageIO.read(input));
            } catch (IOException error) {
                errors.accept(error);
                return Optional.empty();
            }
        }
    }

    public record Layout(HudPlacement placement, String text, float textX, float textY, TextureId icon) {}
    public final Settings settings;
    private TextureId dynamicTexture;
    private BufferedImage pendingImage;
    private float previousWidth;
    private float previousHeight;

    public ServerAddressModule() { this(new Settings()); }
    public ServerAddressModule(Settings settings) { this.settings = Objects.requireNonNull(settings); }
    public String getId() { return ID; }
    public TextureId dynamicTexture() { return dynamicTexture; }
    public boolean hasPendingImage() { return pendingImage != null; }

    /** m_15366: raw IP is not normalized, port-stripped, masked or lower-cased. */
    public String value(ServerProvider server, Labels labels, ReplayValues replay, boolean editorPreview) {
        try {
            String address = server.currentServer().serverIP();
            String owner = server.hostedWorldOwner();
            return replay.intercept(ID, "ip", owner != null ? owner + labels.playersWorld() : address);
        } catch (NullPointerException absentContext) {
            return replay.intercept(ID, "ip", editorPreview ? "na.lunar.gg" : "");
        }
    }

    public void onEnabledChanged(boolean enabled, ServerProvider server, IconDecoder decoder) {
        settings.hud.enabled = enabled;
        if (enabled) refreshIcon(server, decoder);
    }
    /** C_04398, distinct from the render/tick upload event. */
    public void onServerChanged(ServerProvider server, IconDecoder decoder) { refreshIcon(server, decoder); }

    private void refreshIcon(ServerProvider server, IconDecoder decoder) {
        ServerData data = server.currentServer();
        if (data != null && data.base64Icon() != null && !data.base64Icon().isEmpty()) {
            decoder.decodeBase64(data.base64Icon()).ifPresent(image -> pendingImage = image);
        } else {
            // Original clears this reference without deleting it and without clearing pendingImage.
            dynamicTexture = null;
        }
    }

    /** C_04508: delete the previous resource, upload pending image, then consume it. */
    public void onTick(TextureService textures) {
        if (pendingImage != null) {
            if (dynamicTexture != null) textures.delete(dynamicTexture);
            dynamicTexture = textures.uploadDynamic("server-icon-thumbnail", pendingImage);
            pendingImage = null;
        }
    }

    /** C_04380 intentionally leaves pendingImage intact, as the original bytecode does. */
    public void onDisconnect(TextureService textures) {
        if (dynamicTexture != null) {
            textures.delete(dynamicTexture);
            dynamicTexture = null;
        }
    }

    public Layout render(TextureCanvas canvas, ServerProvider server, Labels labels, ReplayValues replay,
                         boolean editorPreview, int viewportWidth, int viewportHeight) {
        String text = value(server, labels, replay, editorPreview);
        if (text == null || text.isEmpty()) return null;
        HudSettings hud = settings.hud;
        boolean brackets = hud.effectiveBrackets();
        String rendered = brackets ? "[" + text + "]" : text;
        float stringWidth = canvas.textWidth(rendered);
        float height = hud.backgroundHeight;
        float width = stringWidth + 8 + (settings.serverIcon ? height : 0);
        // The original anchor is resolved before this renderer updates its measured dimensions.
        HudPlacement origin = place(hud, previousWidth, previousHeight, viewportWidth, viewportHeight);
        HudPlacement placement = new HudPlacement(origin.x(), origin.y(), origin.scale(), width, height);
        previousWidth = width;
        previousHeight = height;
        float textAreaX = settings.serverIcon ? height : 0;
        float textAreaWidth = width - textAreaX;
        float textX = textAreaX + switch (hud.textAlignment) {
            case LEFT -> hud.effectiveBackground() ? 4 : 0;
            case CENTER -> textAreaWidth / 2 - stringWidth / 2;
            case RIGHT -> textAreaWidth - (hud.effectiveBackground() ? 4 : 0) - stringWidth;
        };
        float textY = height / 1.88F - canvas.fontHeight() / 2 + 0.5F;
        float absoluteAreaX = placement.x();
        float absoluteAreaWidth = width;
        if (settings.serverIcon) {
            absoluteAreaX += height;
            absoluteAreaWidth -= height;
        }
        float absoluteX = switch (hud.textAlignment) {
            case LEFT -> absoluteAreaX + (hud.effectiveBackground() ? 4.0f : 0.0f);
            case CENTER -> absoluteAreaX + absoluteAreaWidth / 2.0f - stringWidth / 2.0f;
            case RIGHT -> absoluteAreaX + absoluteAreaWidth - (hud.effectiveBackground() ? 4.0f : 0.0f) - stringWidth;
        };
        TextureId icon = settings.serverIcon ? (dynamicTexture == null ? UNKNOWN_SERVER : dynamicTexture) : null;
        canvas.push(0, 0, placement.scale());
        try {
            if (hud.effectiveBackground()) {
                float iconWidth = settings.serverIcon ? height : 0.0f;
                ServerAddressPainter.background(canvas, hud, placement,
                        absoluteAreaX - iconWidth, absoluteAreaWidth + iconWidth);
            }
            if (icon != null) canvas.texture(icon, absoluteAreaX - height, placement.y(), height, height, -1);
            ServerAddressPainter.text(canvas, hud, rendered, absoluteX, placement.y() + textY);
        } finally { canvas.pop(); }
        return new Layout(placement, rendered, textX, textY, icon);
    }

    private static HudPlacement place(HudSettings settings, float width, float height, int vw, int vh) {
        HudPlacement result = HudPlacement.calculate(settings.anchor, vw, vh, width, height,
                settings.x, settings.y, settings.scale);
        return settings.positionGridFactor > 0 ? result.pixelAligned(settings.positionGridFactor) : result;
    }
}
