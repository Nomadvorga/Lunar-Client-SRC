package dev.lunarmodules.modules.armorstatus;

import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.List;
import java.util.Locale;
import dev.lunarmodules.modules.armorstatus.Armorstatus.Anchor;
import dev.lunarmodules.modules.armorstatus.Armorstatus.Canvas;
import dev.lunarmodules.modules.armorstatus.Armorstatus.Enchantment;
import dev.lunarmodules.modules.armorstatus.Armorstatus.Inventory;
import dev.lunarmodules.modules.armorstatus.Armorstatus.Material;
import dev.lunarmodules.modules.armorstatus.Armorstatus.Placement;
import dev.lunarmodules.modules.armorstatus.Armorstatus.Slot;
import dev.lunarmodules.modules.armorstatus.Armorstatus.Stack;

/** ARMORSTATUS_PROTECTION_CHILD, including its scalar/list C_04338 renderer. */
public final class ArmorProtection {
    public static final String ID = "ARMORSTATUS_PROTECTION_CHILD";
    public static final class Settings {
        public boolean enabled, showArmorToughness, background = true, brackets = true,
                staticBackgroundWidth = true, staticBackgroundHeight = true, border, textShadow = true;
        public int backgroundWidth = 50, backgroundHeight = 20;
        public int textColor = -1, bracketColor = -1, backgroundColor = 1862270976, borderColor = -1627389952;
        public HudColor textColorEffect, bracketColorEffect, backgroundColorEffect, borderColorEffect;
        public float borderThickness = .5f;
        public final Placement placement = new Placement(0, -90, Anchor.BOTTOM_RIGHT);
        private final HudSettings hud = new HudSettings();
        public Settings() { hud.backgroundWidth = backgroundWidth; hud.backgroundHeight = backgroundHeight; }
        /** Original width/height setting callbacks publish both dimensions before the next frame. */
        public void setBackgroundSize(int width, int height) {
            backgroundWidth = width; backgroundHeight = height;
            placement.width = width; placement.height = height;
            hud.setBackgroundSize(width, height);
        }
    }
    public final Settings settings = new Settings();
    private final int version;
    private final TextHudRenderer renderer = new TextHudRenderer();
    private String protection = "", toughness = "";
    public ArmorProtection(int version) { this.version = version; }
    public String getId() { return ID; }
    public String protection() { return protection; }
    public String toughness() { return toughness; }
    public void setShowArmorToughness(boolean enabled, Inventory inventory, Locale locale) {
        settings.showArmorToughness = enabled; update(inventory, locale);
    }
    public void update(Inventory inventory, Locale locale) {
        if (inventory == null) return;
        float totalToughness = 0;
        int armor = 0, enchantment = 0;
        for (Slot slot : List.of(Slot.HELMET, Slot.CHESTPLATE, Slot.LEGGINGS, Slot.BOOTS)) {
            Stack stack = inventory.armor().get(version >= 29 ? 3 - slot.slotId : slot.slotId);
            if (stack == null) continue;
            if (stack.item().armorMaterial() != null) {
                armor += armorPoints(slot, stack.item().armorMaterial());
                if (version >= 6 && settings.showArmorToughness) totalToughness += stack.armorToughness();
            }
            for (Enchantment entry : stack.enchantments()) if (entry.protection()) {
                // Verified ixor in original javap: this is intentionally not exponentiation.
                enchantment = (int) (enchantment + Math.floor(((6 + entry.level()) ^ 2) * .75 / 3));
                break;
            }
        }
        if (version >= 6 && settings.showArmorToughness) toughness = "+" + totalToughness;
        float enchantedReduction = Math.min(Math.min(enchantment, 25) * .04f * .75f, .8f);
        float reduction = 1 - (1 - armor * .04f) * (1 - enchantedReduction);
        protection = String.format(locale, "%3.1f%%", reduction * 100);
    }
    public static int materialToughness(Material material) { return material == Material.DIAMOND ? 2 : material == Material.NETHERITE ? 3 : 0; }
    public static int armorPoints(Slot slot, Material material) {
        return switch (slot) {
            case HELMET -> switch (material) { case DIAMOND, NETHERITE -> 3; case LEATHER -> 1;
                case COPPER, CHAIN, IRON, GOLD, TURTLE, TURTLE_SCUTE -> 2; default -> 0; };
            case CHESTPLATE -> switch (material) { case DIAMOND, NETHERITE -> 8; case LEATHER -> 3;
                case COPPER -> 4; case CHAIN, GOLD -> 5; case IRON -> 6; default -> 0; };
            case LEGGINGS -> switch (material) { case DIAMOND, NETHERITE -> 6; case LEATHER -> 2;
                case COPPER, GOLD -> 3; case CHAIN -> 4; case IRON -> 5; default -> 0; };
            case BOOTS -> switch (material) { case DIAMOND, NETHERITE -> 3; case LEATHER, COPPER, CHAIN, GOLD -> 1;
                case IRON -> 2; default -> 0; };
            default -> 0;
        };
    }
    public List<String> lines(boolean preview) {
        String value = preview ? "80%" : protection;
        boolean list = version >= 6 && settings.showArmorToughness && (preview || !toughness.isEmpty());
        return list ? List.of(value, preview ? "+2.0" : toughness) : value.isEmpty() ? List.of() : List.of(value);
    }
    public boolean render(Canvas canvas, boolean preview, int vw, int vh, float pixelRatio) {
        if (!settings.enabled || lines(preview).isEmpty()) return false;
        Placement p = settings.placement;
        HudSettings hud = synchronizeSettings();
        hud.anchor = dev.lunarmodules.core.Anchor.valueOf(p.anchor.name());
        hud.x = p.x; hud.y = p.y; hud.scale = p.scale; hud.positionGridFactor = pixelRatio;
        draw(canvas, lines(preview), vw, vh);
        return true;
    }
    public Armorstatus.Size renderAt(Canvas c, boolean preview, float x, float y) {
        List<String> values = lines(preview);
        if (values.isEmpty()) return new Armorstatus.Size(settings.placement.width, settings.placement.height);
        HudSettings hud = synchronizeSettings();
        hud.anchor = dev.lunarmodules.core.Anchor.TOP_LEFT;
        hud.x = x - 2; hud.y = y - 2; hud.scale = 1; hud.positionGridFactor = 0;
        return draw(c, values, 0, 0);
    }
    private HudSettings synchronizeSettings() {
        HudSettings hud = settings.hud;
        hud.enabled = settings.enabled;
        hud.background = settings.background; hud.brackets = settings.brackets;
        hud.staticBackgroundWidth = settings.staticBackgroundWidth; hud.staticBackgroundHeight = settings.staticBackgroundHeight;
        if (hud.backgroundWidth != settings.backgroundWidth || hud.backgroundHeight != settings.backgroundHeight)
            settings.setBackgroundSize(settings.backgroundWidth, settings.backgroundHeight);
        hud.border = settings.border; hud.textShadow = settings.textShadow; hud.borderThickness = settings.borderThickness;
        hud.textColor = settings.textColor; hud.bracketColor = settings.bracketColor;
        hud.backgroundColor = settings.backgroundColor; hud.borderColor = settings.borderColor;
        hud.textColorEffect = settings.textColorEffect; hud.bracketColorEffect = settings.bracketColorEffect;
        hud.backgroundColorEffect = settings.backgroundColorEffect; hud.borderColorEffect = settings.borderColorEffect;
        return hud;
    }
    private Armorstatus.Size draw(Canvas canvas, List<String> values, int vw, int vh) {
        var p = values.size() == 1
                ? renderer.render(canvas, settings.hud, values.get(0), vw, vh).placement()
                : renderer.renderLines(canvas, settings.hud, values, vw, vh).placement();
        settings.placement.width = p.width(); settings.placement.height = p.height();
        return new Armorstatus.Size(p.width(), p.height());
    }
}
