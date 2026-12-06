package dev.lunarmodules.modules.crosshair;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

/** Crosshair plus the three original child modules and their generated textures. */
public final class Crosshair implements AutoCloseable {
    public static final String ID = "CROSSHAIR";
    public enum State { NORMAL, FRIENDLY, ENEMY;
        public String id() { return "CROSSHAIR_" + name(); }
    }
    public enum Mode { SIMPLE, PRESET, CUSTOM;
        public String id() { return "crosshairMode" + name().charAt(0) + name().substring(1).toLowerCase(java.util.Locale.ROOT); }
    }
    public enum Scale {
        SMALL(1), NORMAL(2), LARGE(3), AUTO(4);
        public final int scale;
        Scale(int value) { scale = value; }
    }
    public enum Blend { VANILLA_INVERT, NORMAL }
    public enum TargetKind { NONE, PLAYER, LIVING, OTHER }
    public record Target(TargetKind kind, boolean friend, boolean invisibleToPlayer, boolean hostile) {
        public static Target none() { return new Target(TargetKind.NONE, false, false, false); }
    }
    /** Opaque external gates are named by source predicate to avoid guessing replay/UI semantics. */
    public record Visibility(boolean hudCacheRenderPass, boolean replayEntityHidden, boolean replayActive,
                             boolean blockingLunarScreen, boolean externalHudHidden,
                             int thirdPersonView, boolean showInF5) {}
    public record Player(boolean present, boolean spectator, boolean hasHealth, float health,
                         boolean screenOpen, boolean heldBow, boolean heldEmpty,
                         int ticksUsingItem, int maxItemUseDuration, int mcVersion, float swingProgress) {}
    public record Frame(int width, int height, float guiScale, long wallMillis,
                        Visibility visibility, Player player, Target target) {}
    public interface TextureServices {
        void upload(String resource, BufferedImage pixels);
        void delete(String resource);
        void draw(HudCanvas canvas, String resource, float x, float y, float width, float height,
                  int argb, Blend blend);
        /** Original outline work runs off-thread, followed by a render-thread upload. */
        void worker(Runnable work);
        void renderThread(Runnable work);
    }
    public static final class Settings {
        public boolean enabled;
        public Mode crosshairMode = Mode.SIMPLE;
        public int crosshairThickness = 1, crosshairWidth = 4, crosshairHeight = 4, crosshairGap;
        public boolean crosshairDot = true;
        public int dotSize = 3;
        public boolean crosshairOutline;
        public int outlineColor = -2013265920;
        public float outlineThickness = 0.5f;
        public int color = -1;
        public boolean crosshairColorVanilla = true, customScale;
        public Scale crosshairScale = Scale.NORMAL;
        public boolean healthColorShift;
        public int healthShiftColor = -65536, healthShiftThreshold = 5;
        public boolean crosshairDynamicBow, crosshairDynamicAttack, visibleInSpectator = true;
        public HudColor colorEffect, outlineEffect, healthShiftEffect;
    }
    public record Range(double defaultValue, double min, double max) {}
    public static final Map<String, Range> RANGES = Map.ofEntries(
        Map.entry("crosshairThickness", new Range(1,1,5)), Map.entry("crosshairWidth", new Range(4,0,16)),
        Map.entry("crosshairHeight", new Range(4,0,16)), Map.entry("crosshairGap", new Range(0,0,8)),
        Map.entry("dotSize", new Range(3,1,15)), Map.entry("outlineThickness", new Range(.5,0,1)),
        Map.entry("healthShiftThreshold", new Range(5,1,20)));
    public boolean enabled;
    private final EnumMap<State, Child> children = new EnumMap<>(State.class);
    private final TextureServices textures;
    public Crosshair(TextureServices textures) {
        this.textures = Objects.requireNonNull(textures);
        for (State state : State.values()) children.put(state, new Child(state));
        child(State.NORMAL).settings.enabled = true;
    }
    public Child child(State state) { return children.get(state); }
    /** The vanilla crosshair render event is denied whenever the parent module is enabled. */
    public boolean denyVanillaCrosshair() { return enabled; }
    public State select(Target target) {
        boolean enemy = child(State.ENEMY).settings.enabled, friendly = child(State.FRIENDLY).settings.enabled;
        if (enemy || friendly) {
            if (target.kind() == TargetKind.PLAYER) {
                if (friendly && target.friend()) return State.FRIENDLY;
                if (enemy && !target.friend() && !target.invisibleToPlayer()) return State.ENEMY;
            } else if (target.kind() == TargetKind.LIVING) {
                if (enemy && target.hostile()) return State.ENEMY;
                if (friendly && !target.hostile()) return State.FRIENDLY;
            }
        }
        return State.NORMAL;
    }
    public boolean visible(Visibility visibility) {
        return !visibility.hudCacheRenderPass() && !visibility.replayEntityHidden()
            && (visibility.replayActive() || !visibility.blockingLunarScreen() && !visibility.externalHudHidden())
            && (visibility.thirdPersonView() == 0 || visibility.showInF5());
    }
    public boolean render(HudCanvas canvas, Frame frame) {
        if (!enabled || !visible(frame.visibility())) return false;
        Child child = child(select(frame.target()));
        if (!child.settings.enabled) child = child(State.NORMAL);
        return child.settings.enabled && child.render(canvas, frame,
            (int)Math.round(frame.width() / 2.0), (int)Math.round(frame.height() / 2.0), false);
    }
    @Override public void close() { children.values().forEach(Child::resetTextures); }
    public Map<String,Object> save() {
        Map<String,Object> config = new LinkedHashMap<>();
        config.put("enabled", enabled);
        for (State state : State.values()) config.put(state.id(), child(state).save());
        return config;
    }
    public void load(Map<String,?> config, long now) {
        if (config.get("enabled") instanceof Boolean value) enabled = value;
        for (State state : State.values()) if (config.get(state.id()) instanceof Map<?,?> values) {
            Map<String,Object> childConfig = new LinkedHashMap<>();
            values.forEach((key,value) -> childConfig.put(key.toString(),value));
            child(state).load(childConfig, now);
        }
    }

    public final class Child {
        public final State state;
        public final Settings settings = new Settings();
        private final boolean[] bitmap = new boolean[1369];
        private volatile BufferedImage cached;
        private final TextureSlot main, outline;
        private Child(State state) {
            this.state = state;
            String resource = "lunar:custom_crosshair_" + state.id().toLowerCase(java.util.Locale.ROOT);
            main = new TextureSlot(resource, this::image, false);
            outline = new TextureSlot(resource + "_outline", this::outlineImage, true);
        }
        public boolean[] bitmap() { return bitmap.clone(); }
        public void bitmap(boolean[] value, long now) {
            if (value.length != 1369) throw new IllegalArgumentException("37 by 37 bitmap required");
            System.arraycopy(value, 0, bitmap, 0, 1369); reload(now);
        }
        public boolean loadCustom(String code, long now) {
            boolean[] value = CrosshairBitmap.decode(code);
            if (value == null) return false;
            bitmap(value, now); return true;
        }
        public void preset(int index, long now) {
            loadCustom(CrosshairBitmap.PRESETS.get(index), now);
            settings.crosshairMode = Mode.PRESET; reload(now);
        }
        public String saveCustom() { return CrosshairBitmap.encode(bitmap); }
        public void copyFromNormal(long now) {
            Child normal = child(State.NORMAL);
            boolean enabled = settings.enabled;
            loadSettings(saveSettings(normal.settings), settings);
            settings.enabled = enabled;
            settings.colorEffect = normal.settings.colorEffect;
            settings.outlineEffect = normal.settings.outlineEffect;
            settings.healthShiftEffect = normal.settings.healthShiftEffect;
            System.arraycopy(normal.bitmap, 0, bitmap, 0, bitmap.length); reload(now);
        }
        public void setEnabled(boolean value, long now) {
            settings.enabled = value;
            if (value) reload(now); else resetTextures();
        }
        public void resetTextures() { main.reset(); outline.reset(); cached = null; }
        public void reload(long now) {
            main.reload(now);
            if (settings.crosshairOutline && settings.outlineThickness > 0) outline.reload(now);
            else { outline.reset(); cached = null; }
        }
        public boolean render(HudCanvas canvas, Frame frame, float x, float y, boolean preview) {
            Player player = frame.player();
            if (!settings.visibleInSpectator && player.present() && player.spectator()) return false;
            if (!main.available(frame.wallMillis())) return false;
            float scale = scale(frame, preview);
            Blend blend;
            int color;
            if (settings.healthColorShift && player.present() && player.hasHealth()
                && player.health() < settings.healthShiftThreshold) {
                blend = Blend.NORMAL; color = sample(settings.healthShiftEffect, settings.healthShiftColor);
            } else if (settings.crosshairColorVanilla) { blend = Blend.VANILLA_INVERT; color = -1; }
            else { blend = Blend.NORMAL; color = sample(settings.colorEffect, settings.color); }
            // HudCanvas scales before translating; preserve the source's translate-then-scale.
            canvas.push(x / scale, y / scale, scale);
            try {
                textures.draw(canvas, main.resource, -18, -18, 37, 37, color, blend);
                if (settings.crosshairOutline && settings.outlineThickness > 0 && outline.available(frame.wallMillis()))
                    textures.draw(canvas, outline.resource, -19, -19, 39, 39, sample(settings.outlineEffect,settings.outlineColor), Blend.NORMAL);
            } finally { canvas.pop(); }
            return true;
        }
        public float scale(Frame frame, boolean preview) {
            float scale = preview ? (settings.customScale ? settings.crosshairScale.scale : frame.guiScale()) / 2f
                : settings.customScale ? settings.crosshairScale.scale / frame.guiScale() : 1;
            Player player = frame.player();
            if (player.present() && !player.screenOpen()) {
                if (settings.crosshairDynamicBow && player.heldBow() && !player.heldEmpty() && player.ticksUsingItem() > 0) {
                    float ticks = player.ticksUsingItem();
                    if (player.mcVersion() <= 5) ticks = player.maxItemUseDuration() - ticks;
                    scale += 1 - Math.min(1, ticks / 20f);
                }
                if (settings.crosshairDynamicAttack && player.swingProgress() != 0) scale += 1 - player.swingProgress();
            }
            return scale;
        }
        public BufferedImage image() {
            BufferedImage image;
            if (settings.crosshairMode != Mode.SIMPLE) {
                image = new BufferedImage(37, 37, BufferedImage.TYPE_INT_ARGB);
                for (int i = 0; i < 1369; i++) if (bitmap[i]) image.setRGB(i % 37, i / 37, -1);
            } else {
                image = new BufferedImage(111, 111, BufferedImage.TYPE_INT_ARGB);
                int ceil = (int)Math.ceil(settings.crosshairThickness * 3 / 2f - .5f);
                int floor = (int)Math.floor(settings.crosshairThickness * 3 / 2f - .5f);
                if (settings.crosshairDot) {
                    if (settings.dotSize == 1) pixel(image, 0, 0);
                    else {
                        int a = (int)Math.ceil(settings.dotSize / 2f - .5f), b = (int)Math.floor(settings.dotSize / 2f - .5f);
                        for (int x = -a; x <= b; x++) for (int y = -a; y <= b; y++) pixel(image, x, y);
                    }
                }
                for (int t = -floor; t <= ceil; t++) {
                    int gap = settings.crosshairGap * 3;
                    for (int n = 1; n <= settings.crosshairWidth * 3; n++) {
                        pixel(image, -n - gap - floor, t); pixel(image, n + gap + ceil, t);
                    }
                    for (int n = 1; n <= settings.crosshairHeight * 3; n++) {
                        pixel(image, t, -n - gap - floor); pixel(image, t, n + gap + ceil);
                    }
                }
            }
            cached = image; return image;
        }
        public BufferedImage outlineImage() {
            float spread = settings.outlineThickness * .8f + .2f;
            BufferedImage source = cached;
            if (source == null) source = image();
            cached = null;
            int a = (int)Math.ceil((1 - spread) * 25), b = 25 + (int)Math.floor(spread * 25);
            BufferedImage image = new BufferedImage(975, 975, BufferedImage.TYPE_INT_ARGB);
            Graphics2D graphics = image.createGraphics();
            int[][] offsets = {{a,a},{a,b},{b,a},{b,b},{25,a},{25,b},{a,25},{b,25}};
            for (int[] offset : offsets) graphics.drawImage(source, offset[0], offset[1], 925 + offset[0], 925 + offset[1],
                0, 0, source.getWidth(), source.getHeight(), null);
            graphics.dispose();
            BufferedImage center = new BufferedImage(975, 975, BufferedImage.TYPE_INT_ARGB);
            graphics = center.createGraphics();
            graphics.drawImage(source, 25, 25, 950, 950, 0, 0, source.getWidth(), source.getHeight(), null);
            graphics.dispose();
            for (int x = 0; x < 975; x++) for (int y = 0; y < 975; y++)
                if (center.getRGB(x, y) == -1) image.setRGB(x, y, 0);
            return image;
        }
        public Map<String,Object> save() {
            Map<String,Object> result = saveSettings(settings);
            result.put("customCrosshair", saveCustom()); return result;
        }
        public void load(Map<String,?> config, long now) {
            loadSettings(config, settings);
            if (config.get("customCrosshair") instanceof String code) {
                boolean[] value = CrosshairBitmap.decode(code);
                if (value != null) System.arraycopy(value, 0, bitmap, 0, 1369);
            }
            reload(now);
        }
    }
    private static void pixel(BufferedImage image, int x, int y) {
        x += 55; y += 55;
        if (x >= 0 && x < 111 && y >= 0 && y < 111) image.setRGB(x,y,-1);
    }
    private final class TextureSlot {
        private final String resource;
        private final Supplier<BufferedImage> generator;
        private final boolean asynchronous;
        private boolean loaded, dirty = true;
        private volatile boolean generating;
        private long requested = -1;
        TextureSlot(String resource, Supplier<BufferedImage> generator, boolean asynchronous) {
            this.resource = resource; this.generator = generator; this.asynchronous = asynchronous;
        }
        void reload(long now) { requested = now; updateRequest(now); }
        void updateRequest(long now) {
            if (requested != -1 && !generating && (!asynchronous || now - requested >= 500)) {
                requested = -1; dirty = true;
            }
        }
        void reset() {
            requested = -1; dirty = true; generating = false;
            if (loaded) { textures.delete(resource); loaded = false; }
        }
        boolean available(long now) {
            if (!generating) {
                updateRequest(now);
                if (dirty) {
                    dirty = false; generating = true;
                    if (asynchronous) textures.worker(() -> {
                        BufferedImage pixels = generator.get();
                        textures.renderThread(() -> upload(pixels));
                    });
                    else upload(generator.get());
                }
            }
            return loaded && !generating && requested == -1;
        }
        void upload(BufferedImage pixels) {
            if (generating) try {
                if (loaded) { textures.delete(resource); loaded = false; }
                textures.upload(resource, pixels); loaded = true;
            } finally { generating = false; }
        }
    }
    private static Map<String,Object> saveSettings(Settings settings) {
        Map<String,Object> result = new LinkedHashMap<>();
        for (var field : Settings.class.getFields()) try {
            if(field.getType()==HudColor.class)continue;
            Object value = field.get(settings);
            if (value instanceof Mode mode) value = mode.id();
            else if (value instanceof Enum<?> option) value = option.name().toLowerCase(java.util.Locale.ROOT);
            result.put(field.getName(), value);
        } catch (IllegalAccessException error) { throw new AssertionError(error); }
        return result;
    }
    private static void loadSettings(Map<String,?> config, Settings settings) {
        for (var field : Settings.class.getFields()) if (config.containsKey(field.getName())) try {
            if(field.getType()==HudColor.class)continue;
            Object value = config.get(field.getName());
            if (field.getType() == Mode.class) {
                for (Mode mode : Mode.values()) if (mode.id().equals(value) || mode.name().equals(value)) field.set(settings, mode);
            } else if (field.getType() == Scale.class) field.set(settings, Scale.valueOf(value.toString().toUpperCase(java.util.Locale.ROOT)));
            else if (field.getType() == float.class) field.setFloat(settings, ((Number)value).floatValue());
            else if (field.getType() == int.class) field.setInt(settings, ((Number)value).intValue());
            else field.set(settings, value);
        } catch (ReflectiveOperationException error) { throw new IllegalArgumentException(field.getName(), error); }
    }
    private static int sample(HudColor effect,int configured) {return effect==null?configured:effect.at(0);}
}
