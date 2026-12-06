package dev.lunarmodules.modules.glintcolorizer;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.*;
import java.util.function.IntConsumer;
import java.util.function.LongSupplier;
import javax.imageio.ImageIO;

/** Recovered legacy glint renderer. Source provenance remains MISMATCH (see evidence). */
public final class GlintColorizer implements AutoCloseable {
    public static final String ID = "GLINT_COLORIZER";
    public static final int EVENT_PRIORITY = 115;
    public static final String ALPHA_TEXTURE = "lunar:dynamic/alpha_glint_texture";
    public enum Kind { EQUIPPED_ARMOR, ITEM, GUI }
    public record Version(int sourceMcVersion, boolean equalsX00011IOOHHIHIRCOIRRCRROCHIOHIHHRCCH) {
        public String originalTexture() { return sourceMcVersion >= 16
                ? "textures/misc/enchanted_glint_item.png" : "textures/misc/enchanted_item_glint.png"; }
        public boolean special() { return equalsX00011IOOHHIHIRCOIRRCRROCHIOHIHHRCCH; }
    }
    public record Frame(float scaledWidth, float scaledHeight, LongSupplier sourceNanos, LongSupplier systemMillis) {}
    public interface Entity { boolean implementsC00777(); int ticksExisted(); }
    /** Preserve native model/item-state identities even when this owner only uses the draw callback. */
    /** Native C_00576 payload, including its model/camera-transform identity. */
    public interface ItemModel {}
    /** Native C_00468 payload, whose exact item/layer state is retained by the adapter. */
    public interface ItemState {}
    public record ShaderIntegration(boolean present, boolean hasShaders, boolean shadowPass,
                                    Optional<Boolean> customItemsUseGlint) {
        public ShaderIntegration { Objects.requireNonNull(customItemsUseGlint); }
    }
    /** C_04496.m_24948 native emission gate; callers apply it at the original hook site. */
    public static boolean nativeGlintAllowed(ShaderIntegration state) {
        return !state.present || ((!state.hasShaders || !state.shadowPass) && state.customItemsUseGlint.orElse(true));
    }
    public static final class Event {
        public final Kind kind;
        public final IntConsumer draw;
        public final ItemModel model;
        public final Entity entity;
        public final ItemState itemState;
        public final boolean contextM01393;
        public final float contextPartialTicks;
        public boolean cancelled;
        public Event(Kind kind, IntConsumer draw, ItemModel model, Entity entity, ItemState itemState,
                     boolean contextM01393, float partialTicks, boolean cancelled) {
            this.kind = Objects.requireNonNull(kind); this.draw = draw; this.model = model;
            this.entity = entity; this.itemState = itemState; this.contextM01393 = contextM01393;
            this.contextPartialTicks = partialTicks; this.cancelled = cancelled;
        }
    }
    /** Primitive commands preserve recovered order. Source-named state calls are not guessed GL toggles. */
    public sealed interface Command permits Step, BindTexture, TextureParameter, Blend, BlendSeparate,
            DepthMask, DepthFunction, MatrixMode, Scale, Translate, Rotate, Color4 {}
    public enum Step implements Command {
        RAW_GL_PUSH_MATRIX, RAW_GL_POP_MATRIX, PUSH, POP, LOAD_IDENTITY,
        M_01252, M_01245, M_01241, M_01240, M_01247
    }
    public record BindTexture(String identity) implements Command {}
    public record TextureParameter(int target, int name, int value) implements Command {}
    public record Blend(int source, int destination) implements Command {}
    public record BlendSeparate(int sourceRgb, int destRgb, int sourceAlpha, int destAlpha) implements Command {}
    public record DepthMask(boolean enabled) implements Command {}
    public record DepthFunction(int function) implements Command {}
    public record MatrixMode(int mode) implements Command {}
    public record Scale(float x, float y, float z) implements Command {}
    public record Translate(double x, double y, double z) implements Command {}
    public record Rotate(float degrees, float x, float y, float z) implements Command {}
    public record Color4(float red, float green, float blue, float alpha) implements Command {}
    @FunctionalInterface public interface Backend { void execute(Command command); }
    @FunctionalInterface public interface Resource { InputStream inputStream() throws Exception; }
    public interface Textures {
        /** null means resource manager returned no resource. No synthetic image is substituted. */
        Resource resource(String identity);
        /** Native load result is ignored by source. Identity can be null after a failed load plus reload. */
        boolean loadTexture(String identity, BufferedImage pixels);
        void releaseTexture(String identity);
    }
    /** Source fields f_09045/f_09046 are global; share one instance per native runtime. */
    public static final class TextureState implements AutoCloseable {
        private boolean attempted;
        private String identity = ALPHA_TEXTURE;
        private Textures owner;
        private String uploadedIdentity;
        private boolean uploaded;
        private String failure;
        public boolean attempted() { return attempted; }
        public String identity() { return identity; }
        public String failure() { return failure; }
        @Override public void close() {
            if (uploaded) Objects.requireNonNull(owner).releaseTexture(uploadedIdentity);
            uploaded = false; owner = null;
        }
    }
    public static final class Settings {
        public boolean showGlint = true, useLunarEquation = true, overrideItemGlint = true, overrideArmorGlint = true;
        public ColorOption itemGlintLunarColor = new ColorOption(-865854977);
        public ColorOption itemGlintVanillaColor = new ColorOption(-8372020);
        public ColorOption armorGlintLunar = new ColorOption(-865854977);
        public ColorOption armorGlintVanilla = new ColorOption(-8372020);
        public ColorOption glintColor = new ColorOption(-8372020);
        public boolean colorsDisabled() { return !showGlint; }
        public boolean lunarColorDisabled() { return !useLunarEquation; }
        public boolean vanillaColorDisabled() { return useLunarEquation; }
    }
    private final Version version;
    private final TextureState textureState;
    private Settings settings = new Settings();
    private boolean enabled;
    public GlintColorizer(Version version, TextureState textureState) {
        this.version = Objects.requireNonNull(version); this.textureState = Objects.requireNonNull(textureState);
    }
    public Settings settings() { return settings; }
    public TextureState textureState() { return textureState; }
    public void setEnabled(boolean value) { enabled = value; }
    public boolean enabled() { return enabled; }
    public boolean overrideItemGlint() { return settings.overrideItemGlint; }
    public boolean useLunarEquation() { return settings.useLunarEquation; }
    public boolean overridesItem(Event event) {
        return enabled && settings.overrideItemGlint && (event.kind == Kind.GUI || event.kind == Kind.ITEM);
    }
    public boolean overridesArmor(Event event) {
        return enabled && settings.overrideArmorGlint && event.kind == Kind.EQUIPPED_ARMOR
                && event.entity != null && event.entity.implementsC00777();
    }
    public int itemColor(boolean lunar, Frame frame) {
        return color(lunar ? settings.itemGlintLunarColor : settings.itemGlintVanillaColor, frame);
    }
    public int nativeGlintColor(Frame frame) { return color(settings.glintColor, frame); }
    private int color(ColorOption option, Frame frame) { return option.at(0, frame.scaledWidth, frame.scaledHeight, frame.sourceNanos); }
    public void onRender(Event event, Frame frame, Backend backend, Textures textures) {
        if (!enabled || event.cancelled) return; // enabled event subscription in C_04291
        if (!settings.showGlint) { event.cancelled = true; return; }
        if (event.contextM01393 || event.draw == null) return;
        if (overridesItem(event)) {
            if (settings.useLunarEquation && alphaTexture(textures) != null) renderLunarItem(backend, textures, frame, event.draw, itemColor(true, frame));
            else renderVanillaItem(backend, frame, event.draw, itemColor(false, frame));
            event.cancelled = true;
        } else if (overridesArmor(event)) {
            float time = event.entity.ticksExisted() + event.contextPartialTicks;
            Runnable draw = () -> event.draw.accept(-1);
            if (settings.useLunarEquation && alphaTexture(textures) != null)
                renderLunarArmor(backend, textures, frame, draw, time, color(settings.armorGlintLunar, frame));
            else renderVanillaArmor(backend, draw, time, color(settings.armorGlintVanilla, frame));
            event.cancelled = true;
        }
    }
    /** Public equivalents of m_16500 and m_16501; deliberately not gated by module enablement. */
    public void renderLunarItem(Backend b, Textures textures, Frame frame, IntConsumer draw, int argb) {
        Objects.requireNonNull(draw);
        bindFiltered(b, alphaTexture(textures));
        emit(b, Step.RAW_GL_PUSH_MATRIX);
        emit(b, new BlendSeparate(0, 771, 0, 771));
        int darkness = darknessAlpha(argb);
        if (darkness > 10) itemPass(b, frame, draw, darkness << 24);
        if (version.special()) { emit(b, new BindTexture(version.originalTexture())); emit(b, new Blend(770, 1)); itemPass(b, frame, draw, halfAlpha(argb)); }
        else { emit(b, new BlendSeparate(770, 1, 1, 1)); itemPass(b, frame, draw, argb); }
        emit(b, Step.RAW_GL_POP_MATRIX);
    }
    public void renderLunarArmor(Backend b, Textures textures, Frame frame, Runnable draw, float time, int argb) {
        Objects.requireNonNull(draw);
        bindFiltered(b, alphaTexture(textures)); emit(b, Step.RAW_GL_PUSH_MATRIX);
        emit(b, new BlendSeparate(0, 771, 0, 771));
        int darkness = darknessAlpha(argb);
        if (darkness > 10) armorPass(b, draw, time, darkness << 24);
        if (version.special()) { emit(b, new BindTexture(version.originalTexture())); emit(b, new Blend(770, 1)); armorPass(b, draw, time, halfAlpha(argb)); }
        else { emit(b, new BlendSeparate(770, 1, 1, 1)); armorPass(b, draw, time, argb); }
        emit(b, Step.RAW_GL_POP_MATRIX);
    }
    public void renderVanillaItem(Backend b, Frame frame, IntConsumer draw, int argb) {
        Objects.requireNonNull(draw);
        bindFiltered(b, version.originalTexture());
        emit(b, new Blend(version.special() ? 770 : 768, 1)); itemPass(b, frame, draw, version.special() ? halfAlpha(argb) : argb);
    }
    public void renderVanillaArmor(Backend b, Runnable draw, float time, int argb) {
        bindFiltered(b, version.originalTexture());
        emit(b, new Blend(version.special() ? 770 : 768, 1)); armorPass(b, draw, time, version.special() ? halfAlpha(argb) : argb);
    }
    public static int darknessAlpha(int argb) {
        float[] hsb = Color.RGBtoHSB(argb >> 16 & 255, argb >> 8 & 255, argb & 255, null);
        return (int) ((1.0f - hsb[2] * hsb[2]) * 255.0f) * (argb >> 24 & 255) / 255;
    }
    private static int halfAlpha(int argb) { return (argb >> 24 & 255) / 2 << 24 | argb & 0xFFFFFF; }
    private static void bindFiltered(Backend b, String identity) {
        emit(b, new BindTexture(identity)); emit(b, new TextureParameter(3553, 10241, 9729)); emit(b, new TextureParameter(3553, 10240, 9729));
    }
    private void itemPass(Backend b, Frame frame, IntConsumer draw, int argb) {
        emit(b, Step.M_01252); emit(b, Step.M_01245); emit(b, new DepthMask(false)); emit(b, new DepthFunction(514));
        emit(b, Step.M_01241); emit(b, new MatrixMode(5890)); emit(b, Step.PUSH);
        float scale = version.special() ? .125f : 8.0f;
        emit(b, new Scale(scale, scale, scale));
        float first = (float) (Objects.requireNonNull(frame.systemMillis).getAsLong() % 3000L) / 3000.0f / scale;
        emit(b, new Translate(first, 0, 0)); emit(b, new Rotate(-50, 0, 0, 1)); draw.accept(argb);
        emit(b, Step.POP); emit(b, Step.PUSH); emit(b, new Scale(scale, scale, scale));
        float second = (float) (frame.systemMillis.getAsLong() % 4873L) / 4873.0f / scale;
        emit(b, new Translate(-second, 0, 0)); emit(b, new Rotate(10, 0, 0, 1)); draw.accept(argb);
        emit(b, Step.POP); emit(b, new MatrixMode(5888)); emit(b, new Blend(770, 771));
        emit(b, Step.M_01240); emit(b, new DepthFunction(515)); emit(b, new DepthMask(true));
    }
    private static void armorPass(Backend b, Runnable draw, float time, int argb) {
        Objects.requireNonNull(draw);
        emit(b, Step.M_01245); emit(b, new DepthFunction(514)); emit(b, new DepthMask(false));
        for (int pass = 0; pass < 2; pass++) {
            emit(b, Step.M_01241);
            float factor = .76f;
            emit(b, new Color4((argb >> 16 & 255) / 255.0f * factor,
                    (argb >> 8 & 255) / 255.0f * factor, (argb & 255) / 255.0f * factor, (argb >> 24 & 255) / 255.0f));
            emit(b, new MatrixMode(5890)); emit(b, Step.LOAD_IDENTITY);
            float scale = .33333334f; emit(b, new Scale(scale, scale, scale));
            emit(b, new Rotate(30.0f - pass * 60.0f, 0, 0, 1));
            emit(b, new Translate(0, time * (.001f + pass * .003f) * 20.0f, 0));
            emit(b, new MatrixMode(5888)); draw.run(); emit(b, new Color4(1, 1, 1, 1));
        }
        emit(b, new MatrixMode(5890)); emit(b, Step.LOAD_IDENTITY); emit(b, new MatrixMode(5888));
        emit(b, Step.M_01240); emit(b, new DepthMask(true)); emit(b, new DepthFunction(515)); emit(b, Step.M_01247);
    }
    /** C_01868.m_08352..57: specialized cosmetic path uses scale .25, only first scrolling layer. */
    public void renderLegacyCosmeticLunar(Backend b, Textures textures, Frame frame, IntConsumer draw) {
        if (version.sourceMcVersion > 5) throw new UnsupportedOperationException("C_01868.m_08352 max=5");
        Objects.requireNonNull(draw);
        emit(b, Step.M_01252); emit(b, Step.M_01245); emit(b, new DepthMask(false)); emit(b, new DepthFunction(514));
        emit(b, Step.M_01241); emit(b, new BindTexture(alphaTexture(textures))); emit(b, new BlendSeparate(0, 771, 0, 771));
        emit(b, new MatrixMode(5890)); emit(b, Step.PUSH);
        float scale = .25f; float offset = (float) (frame.systemMillis.getAsLong() % 3000L) / 3000.0f / scale;
        emit(b, new Scale(scale, scale, scale)); emit(b, new Translate(offset, 0, 0)); emit(b, new Rotate(-50, 0, 0, 1));
        int argb = itemColor(true, frame); int darkness = darknessAlpha(argb);
        if (darkness > 10) draw.accept(darkness << 24);
        if (version.special()) { emit(b, new BindTexture(version.originalTexture())); emit(b, new Blend(770, 1)); }
        else emit(b, new BlendSeparate(770, 1, 1, 1));
        draw.accept(version.sourceMcVersion == 0 ? halfAlpha(argb) : argb);
        emit(b, Step.POP); emit(b, new MatrixMode(5888)); emit(b, new Blend(770, 771)); emit(b, Step.M_01240);
        emit(b, new DepthFunction(515)); emit(b, new DepthMask(true)); emit(b, Step.M_01247);
    }
    public Color legacyCosmeticVanillaColor(Frame frame) {
        return enabled && settings.overrideItemGlint ? new Color(itemColor(false, frame)) : new Color(.38f, .19f, .608f, 1.0f);
    }
    public boolean legacyCosmeticUsesLunar() { return enabled && settings.useLunarEquation; }
    /** C_01868.m_08355..57: two cosmetic layers, separate blend alpha (1,0). */
    public void renderLegacyCosmeticVanilla(Backend b, Frame frame, IntConsumer draw) {
        if (version.sourceMcVersion > 5) throw new UnsupportedOperationException("C_01868.m_08355 max=5");
        Objects.requireNonNull(draw);
        int cosmeticColor = legacyCosmeticVanillaColor(frame).getRGB();
        // C_01858.m_08276 applies the opaque java.awt.Color before the setup calls.
        emit(b, new Color4((cosmeticColor >> 16 & 255) / 255.0f, (cosmeticColor >> 8 & 255) / 255.0f,
                (cosmeticColor & 255) / 255.0f, (cosmeticColor >>> 24) / 255.0f));
        emit(b, new DepthMask(false)); emit(b, new DepthFunction(514)); emit(b, Step.M_01241);
        emit(b, new BindTexture("textures/misc/enchanted_item_glint.png")); emit(b, Step.M_01245);
        emit(b, new BlendSeparate(768, 1, 1, 0)); emit(b, new MatrixMode(5890)); emit(b, Step.PUSH);
        float scale = .25f;
        float first = (float) (frame.systemMillis.getAsLong() % 3000L) / 3000.0f / scale;
        emit(b, new Scale(scale, scale, scale)); emit(b, new Translate(first, 0, 0)); emit(b, new Rotate(-50, 0, 0, 1));
        draw.accept(cosmeticColor);
        emit(b, Step.POP); emit(b, Step.PUSH); emit(b, new Scale(scale, scale, scale));
        float second = (float) (frame.systemMillis.getAsLong() % 4873L) / 4873.0f / .25f;
        emit(b, new Translate(-second, 0, 0)); emit(b, new Rotate(10, 0, 0, 1));
        draw.accept(cosmeticColor);
        emit(b, Step.POP); emit(b, new MatrixMode(5888)); emit(b, new Blend(770, 771)); emit(b, Step.M_01240);
        emit(b, new DepthFunction(515)); emit(b, new DepthMask(true)); emit(b, Step.M_01247);
    }
    public String alphaTexture(Textures textures) {
        if (!textureState.attempted) {
            Objects.requireNonNull(textures, "C_00570/C_00446 texture services required");
            textureState.attempted = true;
            // Resource lookup is outside the source ImageIO try/catch; native lookup errors propagate.
            Resource resource = textures.resource(version.originalTexture());
            if (resource == null) {
                // Original explicitly calls String.valueOf(Object) before its concat bootstrap.
                textureState.failure = "Couldn't find item glint resource: " + String.valueOf((Object) version.originalTexture());
                textureState.identity = null; return null;
            }
            BufferedImage original;
            try {
                // Source does not close the resource stream here; the native resource service owns it.
                original = ImageIO.read(resource.inputStream());
            } catch (Exception exception) {
                textureState.failure = exception.toString(); textureState.identity = null; return null;
            }
            BufferedImage pixels = alphaPixels(original, version.special());
            textures.loadTexture(textureState.identity, pixels); // boolean deliberately ignored
            textureState.owner = textures; textureState.uploadedIdentity = textureState.identity; textureState.uploaded = true;
        }
        return textureState.identity;
    }
    public static BufferedImage alphaPixels(BufferedImage input, boolean special) {
        BufferedImage result = new BufferedImage(input.getWidth(), input.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for (int x = 0; x < input.getWidth(); x++) for (int y = 0; y < input.getHeight(); y++) {
            int pixel = input.getRGB(x, y);
            int gray = ((pixel >> 16 & 255) + (pixel >> 8 & 255) + (pixel & 255)) / 3 & 255;
            result.setRGB(x, y, special ? gray << 24 | 0xFFFFFF : gray << 24 | gray << 16 | gray << 8 | gray);
        }
        return result;
    }
    /** Only an enabled <=5 resource-reload subscriber resets the attempt flag, never the nullable identity. */
    public void onResourceReload() { if (enabled && version.sourceMcVersion <= 5) textureState.attempted = false; }
    public void resetOptions() { settings = new Settings(); enabled = false; }
    public Properties save() {
        Properties p = new Properties(); put(p, "enabled", enabled); put(p, "showGlint", settings.showGlint);
        put(p, "useLunarEquation", settings.useLunarEquation); put(p, "overrideItemGlint", settings.overrideItemGlint);
        put(p, "overrideArmorGlint", settings.overrideArmorGlint);
        settings.itemGlintLunarColor.save(p, "itemGlintLunarColor"); settings.itemGlintVanillaColor.save(p, "itemGlintVanillaColor");
        settings.armorGlintLunar.save(p, "armorGlintLunar"); settings.armorGlintVanilla.save(p, "armorGlintVanilla"); settings.glintColor.save(p, "glintColor");
        return p;
    }
    public void load(Properties p) {
        enabled = bool(p, "enabled", enabled); settings.showGlint = bool(p, "showGlint", settings.showGlint);
        settings.useLunarEquation = bool(p, "useLunarEquation", settings.useLunarEquation);
        settings.overrideItemGlint = bool(p, "overrideItemGlint", settings.overrideItemGlint);
        settings.overrideArmorGlint = bool(p, "overrideArmorGlint", settings.overrideArmorGlint);
        settings.itemGlintLunarColor = ColorOption.load(p, "itemGlintLunarColor", settings.itemGlintLunarColor);
        settings.itemGlintVanillaColor = ColorOption.load(p, "itemGlintVanillaColor", settings.itemGlintVanillaColor);
        settings.armorGlintLunar = ColorOption.load(p, "armorGlintLunar", settings.armorGlintLunar);
        settings.armorGlintVanilla = ColorOption.load(p, "armorGlintVanilla", settings.armorGlintVanilla);
        settings.glintColor = ColorOption.load(p, "glintColor", settings.glintColor);
    }
    /** Disables this subscriber. The shared TextureState owner closes once at runtime disposal. */
    @Override public void close() { enabled = false; }
    private static void emit(Backend b, Command command) { Objects.requireNonNull(b, "C_00424/GL11 backend required").execute(command); }
    private static void put(Properties p, String k, Object value) { p.setProperty(k, value.toString()); }
    private static boolean bool(Properties p, String k, boolean old) { return Boolean.parseBoolean(p.getProperty(k, Boolean.toString(old))); }
}
