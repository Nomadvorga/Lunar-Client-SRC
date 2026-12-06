package dev.lunarmodules.modules.saturation;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.List;
import java.util.Objects;
import java.util.random.RandomGenerator;

/** Saturation overlay, AppleSkin tooltip, food helper, and numeric HUD child. */
public final class SaturationModule {
    public static final String ID = "SATURATION";
    public static final String HUD_CHILD_ID = "SATURATION_HUD_CHILD";
    public static final String APPLESKIN = "lunar:icons/features/appleskin_icons.png";
    public static final String ICONS = "textures/gui/icons.png";
    private static final String FOOD_PREFIX = "textures/gui/sprites/hud/food_";
    public static final HudSize NUMBER_SIZE = new HudSize(10, 18, 22, 40, 56, 62);

    public static final class Settings {
        public boolean enabled = true;
        public boolean showSaturationOverlay = true, showAppleskinTooltip = true;
        public boolean showHeldItemHunger = true, showHeldItemSaturation = true;
        public final HudSettings numberHud = new HudSettings(-10, 70, Anchor.TOP_RIGHT, NUMBER_SIZE);
        public Settings() { numberHud.bracketsOverride = false; }
    }
    public record FoodValues(int hunger, float saturation) {}
    /** Food values come from bridge$getHealing(stack) and bridge$getSaturation(stack). */
    public record FoodComponent(FoodValues values, boolean canEatWhenFull, boolean givesBadEffect) {
        public FoodComponent { Objects.requireNonNull(values); }
    }
    /** Null tag/component overrides represent missing lunar compounds; no synthesized data. */
    public record Item(boolean empty, boolean customLore, FoodComponent food,
                       FoodValues legacyLunarOverride, FoodValues componentLunarOverride,
                       Boolean consumableBadEffect) {}
    /** canEatNormally/canEatWhenFull are bridge$canEat(false/true), including game state. */
    public record Player(float foodLevel, float saturation, boolean riding,
                         boolean canEatNormally, boolean canEatWhenFull) {}
    public record Input(int mcVersion, int scaledWidth, int scaledHeight, int guiTicks,
                        Player player, Item heldItem, boolean inSkyblock,
                        boolean skyblockEnabled, boolean skyblockHungerChildEnabled) {
        public Input { Objects.requireNonNull(player); }
    }
    public interface Services {
        boolean apolloSaturationModuleLoaded();
        /** Corresponds to Apollo m_09066("saturation", "Override"). */
        void saturationOverrideUsed();
        /** Dispatch C_04500 for EACH saturation render call and return its cancellation. */
        boolean saturationOverlayCancelled();
    }
    public interface Canvas extends HudCanvas {
        /** Source pixel UVs and texture dimensions; draw width/height are independent. */
        void texture(String resource, float x, float y, float u, float v,
                     float width, float height, float textureWidth, float textureHeight, int argb);
        /** m_19900: m_01245, m_01253, SRC_ALPHA / ONE_MINUS_SRC_ALPHA. */
        void beginOverlay();
        /** m_19901: m_01247, m_01252, m_01498. */
        void endOverlay();
        void flush();
        void bindTexture(String resource);
        /** Tooltip m_01241 / m_01240, separate from the overlay state sequence. */
        void beginTooltip();
        void endTooltip();
        /** Translate then scale, as C_00396.m_01446 followed by m_01447. */
        void pushTooltip(float x, float y, float scale);
    }
    public record Tooltip(int width, int height, String hungerMultiplier, String saturationMultiplier,
                          int hungerIcons, int saturationIcons, FoodValues base, FoodValues current,
                          boolean badEffect, int mcVersion) {}

    private final Settings settings;
    private final TextHudRenderer numberRenderer = new TextHudRenderer();
    private float pulse, alpha;
    private byte direction = 1;
    private int hungerOffset = 39;
    public SaturationModule() { this(new Settings()); }
    public SaturationModule(Settings settings) { this.settings = Objects.requireNonNull(settings); }
    public Settings settings() { return settings; }
    public float pulse() { return pulse; }
    public float heldAlpha() { return alpha; }
    /** External HUD integration may change the protected source offset. Default is exactly 39. */
    public void hungerOffset(int offset) { hungerOffset = offset; }

    public void tick() {
        if (!settings.enabled) return;
        pulse += direction * 0.125f;
        if (pulse >= 1.5f) direction = -1;
        else if (pulse <= -0.5f) direction = 1;
        alpha = Math.max(0, Math.min(1, pulse)) * 0.65f;
    }
    private void resetPulse() { pulse = alpha = 0; direction = 1; }

    public FoodValues foodValues(Item item, int mcVersion, Services services) {
        FoodValues base = item.food() == null ? new FoodValues(0, 0) : item.food().values();
        FoodValues override = mcVersion >= 22 ? item.componentLunarOverride() : item.legacyLunarOverride();
        if (override != null && services.apolloSaturationModuleLoaded()) {
            services.saturationOverrideUsed();
            return override;
        }
        return base;
    }
    public boolean badEffect(Item item, int mcVersion) {
        if (item.food() == null) return false;
        return mcVersion < 26 ? item.food().givesBadEffect() : Boolean.TRUE.equals(item.consumableBadEffect());
    }
    public boolean canEat(Item item, Player player) {
        if (item == null || item.empty() || item.food() == null) return false;
        return item.food().canEatWhenFull() ? player.canEatWhenFull() : player.canEatNormally();
    }

    public void render(Canvas canvas, Input input, Services services, RandomGenerator random) {
        if (!settings.enabled) return;
        Player player = input.player();
        int right = input.scaledWidth() / 2 + 91;
        int y = input.scaledHeight() - hungerOffset;
        boolean hideInSkyblock = input.inSkyblock() && input.skyblockEnabled() && input.skyblockHungerChildEnabled();
        if (settings.showSaturationOverlay && !player.riding() && !hideInSkyblock) {
            drawSaturation(canvas, input, services, random, 0, player.saturation(), right, y, 1);
        }
        Item held = input.heldItem();
        if (!canEat(held, player)) {
            resetPulse();
            return;
        }
        FoodValues food = foodValues(held, input.mcVersion(), services);
        if (settings.showHeldItemHunger && !player.riding()) {
            drawHunger(canvas, input, random, food.hunger(), (int) player.foodLevel(), right, y, alpha,
                    badEffect(held, input.mcVersion()));
        }
        int futureFood = (int) player.foodLevel() + food.hunger();
        float futureSaturation = player.saturation() + food.saturation();
        float addition = futureSaturation > futureFood ? futureFood - player.saturation() : food.saturation();
        if (settings.showHeldItemSaturation && !player.riding()) {
            drawSaturation(canvas, input, services, random, addition, player.saturation(), right, y, alpha);
        }
        if (input.mcVersion() < 19) canvas.bindTexture(ICONS);
    }

    private float jitter(float y, Input input, RandomGenerator random) {
        Player player = input.player();
        if (player.saturation() <= 0 && input.guiTicks() % (player.foodLevel() * 3.0f + 1.0f) == 0.0f) {
            y += random.nextInt(3) - 1;
        }
        return y;
    }
    private static int white(float alpha) { return (int) (alpha * 255.0f) << 24 | 0xffffff; }
    private static String foodSprite(String amount, boolean bad) {
        return FOOD_PREFIX + amount + (bad ? "_hunger" : "") + ".png";
    }
    private void drawHunger(Canvas canvas, Input input, RandomGenerator random,
                            int added, int food, int right, int y, float opacity, boolean bad) {
        if (added <= 0) return;
        canvas.beginOverlay();
        int endFood = Math.max(0, Math.min(20, food + added));
        int first = Math.max(0, food / 2);
        int end = (int) Math.ceil(endFood / 2.0f);
        for (int i = first; i < end; i++) {
            String texture = ICONS;
            int u = 52, backgroundU = 25, v = 27, dimension = 256;
            int x = right - i * 8 - 9;
            int iconY = (int) jitter(y, input, random);
            if (input.mcVersion() >= 19) {
                texture = foodSprite("full", bad);
                u = backgroundU = v = 0;
                dimension = 9;
            } else if (bad) { u += 36; backgroundU += 108; }
            if (i * 2 + 1 == endFood) {
                if (input.mcVersion() >= 19) texture = foodSprite("half", bad);
                else u += 9;
            }
            canvas.texture(texture, x, iconY, backgroundU, v, 9, 9, dimension, dimension, white(opacity * 0.25f));
            canvas.texture(texture, x, iconY, u, v, 9, 9, dimension, dimension, white(opacity));
            canvas.flush();
        }
        canvas.endOverlay();
    }
    private void drawSaturation(Canvas canvas, Input input, Services services, RandomGenerator random,
                                float added, float current, int right, int y, float opacity) {
        if (current + added < 0.0f || services.saturationOverlayCancelled()) return;
        canvas.beginOverlay();
        float total = Math.max(0, Math.min(current + added, 20.0f));
        int end = (int) Math.ceil(total / 2.0f);
        int first = added != 0.0f ? (int) Math.max(current / 2.0f, 0) : 0;
        for (int i = first; i < end; i++) {
            float iconY = jitter(y, input, random);
            float amount = total / 2.0f - i;
            int u = amount >= 1.0f ? 27 : amount > 0.5 ? 18 : amount > 0.25 ? 9 : 0;
            canvas.flush();
            canvas.texture(APPLESKIN, right - i * 8 - 9, iconY, u, 0, 9, 9, 256, 256, white(opacity));
        }
        canvas.endOverlay();
    }

    /** Null means no tooltip component. The original inserts a component at index 1. */
    public Tooltip tooltip(HudCanvas canvas, Item item, int mcVersion, Services services) {
        if (!settings.enabled || item == null || item.customLore()) return null;
        FoodValues base = foodValues(item, mcVersion, services);
        // C_04873.m_26445 currently delegates directly to m_26444, including override reporting.
        FoodValues current = foodValues(item, mcVersion, services);
        int hunger = Math.max(base.hunger(), current.hunger());
        float saturation = Math.max(base.saturation(), current.saturation());
        int hungerIcons = (int) Math.ceil(Math.abs(hunger) / 2.0f);
        if (hungerIcons == 0 || !settings.showAppleskinTooltip) return null;
        String hungerText = hungerIcons > 10 ? "x" + (hunger < 0 ? -1 : 1) * hungerIcons : null;
        int saturationIcons = (int) Math.ceil(Math.abs(saturation) / 2.0f);
        String saturationText = saturationIcons <= 10 && saturationIcons != 0 ? null
                : "x" + (saturation < 0 ? -1 : 1) * saturationIcons;
        float hungerWidth = hungerText == null ? hungerIcons * 9 : 10 + canvas.textWidth(hungerText);
        float saturationWidth = saturationText == null ? saturationIcons * 9 : 10 + canvas.textWidth(saturationText);
        int width = (int) Math.ceil(Math.max(hungerWidth, saturationWidth));
        return new Tooltip(width, 20, hungerText, saturationText, hungerIcons > 10 ? 1 : hungerIcons,
                saturationIcons > 10 ? 1 : saturationIcons, base, current, badEffect(item, mcVersion), mcVersion);
    }

    public <T> void insertTooltip(List<T> lines, T component) {
        if (component != null && !lines.isEmpty()) lines.add(1, component);
    }

    public void renderTooltip(Canvas canvas, Tooltip tooltip) {
        Objects.requireNonNull(tooltip);
        canvas.beginTooltip();
        int x = (tooltip.hungerIcons() - 1) * 9;
        int actual = tooltip.current().hunger(), base = tooltip.base().hunger();
        boolean bad = tooltip.badEffect();
        for (int i = 0; i < tooltip.hungerIcons() * 2; i += 2) {
            String texture = ICONS;
            int u, v, dimension;
            boolean dim = false;
            if (tooltip.mcVersion() >= 19) {
                texture = foodSprite("empty", bad); u = v = 0; dimension = 9;
            } else {
                v = 27; dimension = 256;
                if (actual < 0) u = 43;
                else if (actual > base && base <= i) u = 133;
                else if (actual > i + 1 || base == actual) u = 16;
                else if (actual == i + 1) u = 124;
                else { dim = true; u = 34; }
            }
            canvas.texture(texture, x, 0, u, v, 9, 9, dimension, dimension, dim ? -2130706433 : -1);
            if (tooltip.mcVersion() < 19) {
                int baseU = (bad ? 106 : 70) + (base - 1 == i ? 9 : 0);
                canvas.texture(ICONS, x, 0, baseU, 27, 9, 9, 256, 256, 1090519039);
            }
            if (actual > i) {
                if (tooltip.mcVersion() >= 19) texture = foodSprite(actual - 1 == i ? "half" : "full", bad);
                else u = (bad ? 88 : 52) + (actual - 1 == i ? 9 : 0);
                canvas.texture(texture, x, 0, u, v, 9, 9, dimension, dimension, -1);
            }
            x -= 9;
        }
        if (tooltip.hungerMultiplier() != null) {
            canvas.pushTooltip(x + 18, 0, 0.75f);
            canvas.text(tooltip.hungerMultiplier(), 2, 2, -5592406, false);
            canvas.pop();
        }
        x = (tooltip.saturationIcons() - 1) * 7;
        float signed = tooltip.current().saturation();
        float magnitude = Math.abs(signed);
        for (int i = 0; i < tooltip.saturationIcons() * 2; i += 2) {
            float amount = (magnitude - i) / 2.0f;
            float u = amount >= 1 ? 21 : amount > 0.5 ? 14 : amount > 0.25 ? 7 : amount > 0 ? 0 : 28;
            canvas.texture(APPLESKIN, x, 10, u, signed >= 0 ? 27 : 34, 7, 7, 256, 256,
                    magnitude <= i ? -2130706433 : -1);
            x -= 7;
        }
        if (tooltip.saturationMultiplier() != null) {
            canvas.pushTooltip(x + 14, 10, 0.75f);
            canvas.text(tooltip.saturationMultiplier(), 2, 1, -5592406, false);
            canvas.pop();
        }
        canvas.endTooltip();
    }

    public String numberValue(boolean preview, Player player) {
        return preview ? "0" : player == null ? null : Integer.toString((int) Math.ceil(player.saturation()));
    }

    /** Child enabled flag defaults false; preview still requires the SATURATION parent. */
    public TextHudRenderer.Layout renderNumber(HudCanvas canvas, boolean preview, Player player,
                                               int viewportWidth, int viewportHeight) {
        if (!settings.enabled || !preview && !settings.numberHud.enabled) return null;
        String value = numberValue(preview, player);
        if (value == null) return null;
        // Source C_04307.m_24287(false) forces brackets off independently of the option.
        settings.numberHud.bracketsOverride = false;
        return numberRenderer.render(canvas, settings.numberHud, value, viewportWidth, viewportHeight);
    }
}
