package dev.renderhud.deobfuscated.legacy;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.lunarmodules.modules.armorstatus.ArmorProtection;
import dev.lunarmodules.modules.armorstatus.Armorstatus;
import dev.lunarmodules.modules.coordinates.Coordinates;
import dev.lunarmodules.modules.cooldowns.Cooldowns;
import dev.lunarmodules.modules.crosshair.Crosshair;
import dev.lunarmodules.modules.directionhud.DirectionHud;
import dev.lunarmodules.modules.keystrokes.Keystrokes;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.hud.KeystrokesBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Native providers for the multi-child portable painters, including their own saved child graphs. */
public final class LegacyDisplayModules {
    private static final Gson JSON = new Gson();
    private static final Coordinates COORDINATES = new Coordinates();
    private static final DirectionHud DIRECTION = new DirectionHud();
    private static final Armorstatus ARMOR = new Armorstatus(LegacyModules.VERSION, false);
    private static final Cooldowns COOLDOWNS = new Cooldowns();
    private static final LegacyTextures TEXTURES = new LegacyTextures();
    private static final Crosshair CROSSHAIR = new Crosshair(TEXTURES);
    private static final Map<Armorstatus.Stack, ItemStack> STACKS = new IdentityHashMap<>();
    private static Armorstatus.Inventory inventory;
    private static boolean installed;
    private LegacyDisplayModules() {}
    public static Coordinates coordinates() { return COORDINATES; }
    public static DirectionHud direction() { return DIRECTION; }
    public static Armorstatus armor() { return ARMOR; }
    public static Crosshair crosshair() { return CROSSHAIR; }
    public static Keystrokes keystrokes() { return KeystrokesBridge.instance().module(); }
    public static Cooldowns cooldowns() { return COOLDOWNS; }
    static Cooldowns.ItemRegistry cooldownItems() { return ITEMS; }
    static ItemStack nativeStack(Armorstatus.Stack stack) { return STACKS.getOrDefault(stack, ItemStack.EMPTY); }
    static Map<String, Object> map(JsonObject value) { return JSON.fromJson(value, new TypeToken<Map<String, Object>>() {}.getType()); }

    static void install() {
        if (installed) return;
        LegacyModules.register(new CoordinatesBridge());
        LegacyModules.register(new DirectionBridge());
        LegacyModules.register(new ArmorBridge());
        LegacyModules.register(new CooldownsBridge());
        LegacyModules.register(new CrosshairBridge());
        LegacyModules.register(new LegacyDebugBridge());
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            CROSSHAIR.close(); TEXTURES.close(); STACKS.clear();
        });
        installed = true;
    }
    private abstract static class DisplayBridge<T> extends LegacyBridge<T> {
        DisplayBridge(String id, String source, T options) { super(id, source, options); }
        protected boolean visible(MinecraftClient client) {
            return enabled() && client.player != null && client.world != null
                    && (client.currentScreen == null || client.currentScreen instanceof ChatScreen);
        }
    }
    private static Coordinates.Player coordinatePlayer(MinecraftClient client) {
        var p = client.player;
        return p == null ? null : new Coordinates.Player(p.getX(), p.getBoundingBox().minY, p.getY(), p.getZ(), p.getYaw());
    }
    static String biome(MinecraftClient client) {
        var value = client.world.getBiome(client.player.getBlockPos());
        return value.getKey().map(key -> Text.translatable("biome." + key.getValue().getNamespace() + "." + key.getValue().getPath()).getString()).orElse("");
    }
    private static final class CoordinatesBridge extends DisplayBridge<Coordinates.Settings> {
        CoordinatesBridge() { super("coordinates", Coordinates.ID, COORDINATES.settings); }
        public boolean enabled() { return options.enabled; }
        public void enabled(boolean value) { options.enabled = value; }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
            if (!visible(client)) return;
            try (var canvas = new LegacyCanvas(context, id())) {
                COORDINATES.render(canvas, new Coordinates.GameProvider() {
                    public Coordinates.Player player() { return coordinatePlayer(client); }
                    public Float viewYaw() { var camera = client.getCameraEntity(); return camera == null ? null : camera.getYaw(); }
                    public Coordinates.RenderCounts renderCounts() {
                        return new Coordinates.RenderCounts(client.worldRenderer.getCompletedChunkCount(), (int) client.worldRenderer.getChunkCount());
                    }
                    public Coordinates.Biome biome() {
                        // The recovered per-biome preset table has no native counterpart in this batch.
                        int color = options.children.get(Coordinates.Child.BIOME).textColor;
                        return new Coordinates.Biome(LegacyDisplayModules.biome(client), color);
                    }
                    public String translateBiomeLabel() { return LegacyHudModules.label("coordinates", "biome"); }
                }, new Coordinates.Frame(context.getScaledWindowWidth(), context.getScaledWindowHeight(), false, client.currentScreen instanceof ChatScreen));
                canvas.painted();
            }
        }
        public List<Action> actions() { return List.of(new Action("Copy coordinates", () -> {
            var client = MinecraftClient.getInstance();
            COORDINATES.copyAction(false, client.world != null, coordinatePlayer(client)).ifPresent(result -> {
                client.keyboard.setClipboard(result.clipboard()); client.inGameHud.setOverlayMessage(Text.literal(result.notification()), false);
            });
        }), new Action("Match child colors to X", () -> COORDINATES.matchColors(Coordinates.Child.X))); }
        public String limitations() { return "Portable aggregate/six-child painter, native player/minY/chunk counts/biome and clipboard. Missing recovered biome preset colors use the configured biome text color. copyCoords numeric key dispatch still needs a recovered ordinal-to-key contract; the Copy action is active."; }
    }
    private static DirectionHud.Entity directionEntity(Entity entity) {
        return entity == null ? null : new DirectionHud.Entity(entity.getX(), entity.getZ(), entity.getYaw());
    }
    private static final class DirectionBridge extends DisplayBridge<DirectionHud.Settings> {
        DirectionBridge() { super("direction-hud", DirectionHud.ID, DIRECTION.settings); }
        public boolean enabled() { return options.enabled; }
        public void enabled(boolean value) { options.enabled = value; }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
            if (!visible(client)) return;
            try (var canvas = new LegacyCanvas(context, id())) {
                DIRECTION.render(canvas, new DirectionHud.Frame(context.getScaledWindowWidth(), context.getScaledWindowHeight(), false,
                        client.options.playerListKey.isPressed(), directionEntity(client.player), directionEntity(client.getCameraEntity())),
                        dev.renderhud.deobfuscated.navigation.CompassMarkers::snapshot);
                canvas.painted();
            }
        }
        public String limitations() { return "All four portable compass painters use native yaw and imported textures. Live Waypoints, local marker flags and visible native scoreboard teammates supply the recovered marker painters. Lunar friends, advertised remote positions and Apollo Team View require their transports; native scoreboard membership is a Fabric integration policy."; }
    }
    public static final class ArmorSettings {
        public final Armorstatus.Settings owner = ARMOR.settings;
        public final Map<Armorstatus.Slot, Armorstatus.ChildSettings> children = ARMOR.children();
        public final dev.lunarmodules.modules.armorstatus.ArmorProtection.Settings protection = ARMOR.protection.settings;
    }
    private static final Armorstatus.ItemProvider ARMOR_PROVIDER = new Armorstatus.ItemProvider() {
        public Armorstatus.Inventory inventory() { return inventory; }
        public Armorstatus.Stack previewItem(Armorstatus.Slot slot) {
            return stack(new ItemStack(switch (slot) {
                case HELD_ITEM -> Items.DIAMOND_SWORD; case HELMET -> Items.DIAMOND_HELMET;
                case CHESTPLATE -> Items.DIAMOND_CHESTPLATE; case LEGGINGS -> Items.DIAMOND_LEGGINGS;
                case BOOTS -> Items.DIAMOND_BOOTS; case OFF_HAND_HELD_ITEM -> Items.SHIELD;
            }));
        }
    };
    private static Armorstatus.Stack stack(ItemStack value) {
        String id = Registries.ITEM.getId(value.getItem()).toString();
        String path = Registries.ITEM.getId(value.getItem()).getPath();
        Armorstatus.Material material = value.contains(DataComponentTypes.EQUIPPABLE) ? material(path) : null;
        var enchantments = new ArrayList<Armorstatus.Enchantment>();
        for (var entry : value.getEnchantments().getEnchantmentEntries())
            enchantments.add(new Armorstatus.Enchantment(entry.getKey().matchesKey(Enchantments.PROTECTION), entry.getIntValue()));
        var result = new Armorstatus.Stack(new Armorstatus.Item(id, value.isEmpty(), value.isIn(net.minecraft.registry.tag.ItemTags.ARROWS),
                value.isOf(Items.BOW), material), value.getName().getString(), value.getCount(), value.getDamage(), value.getMaxDamage(), value.getMaxCount(),
                value.getMaxDamage() > 0, value.isDamageable(), value.isDamaged(), material == null ? 0 : ArmorProtection.materialToughness(material), enchantments);
        STACKS.put(result, value.copy());
        return result;
    }
    private static Armorstatus.Material material(String path) {
        String prefix = path.contains("_") ? path.substring(0, path.indexOf('_')) : path;
        return switch (prefix) {
            case "diamond" -> Armorstatus.Material.DIAMOND; case "netherite" -> Armorstatus.Material.NETHERITE;
            case "leather" -> Armorstatus.Material.LEATHER; case "iron" -> Armorstatus.Material.IRON;
            case "golden" -> Armorstatus.Material.GOLD; case "chainmail" -> Armorstatus.Material.CHAIN;
            case "turtle" -> Armorstatus.Material.TURTLE; default -> Armorstatus.Material.UNKNOWN;
        };
    }
    private static final class ArmorBridge extends DisplayBridge<ArmorSettings> {
        ArmorBridge() { super("armor-status", Armorstatus.ID, new ArmorSettings()); }
        public boolean enabled() { return ARMOR.settings.enabled; }
        public void enabled(boolean value) { ARMOR.settings.enabled = value; }
        public void tick(MinecraftClient client) {
            STACKS.clear();
            if (client.player == null) { inventory = null; return; }
            var nativeInventory = client.player.getInventory();
            inventory = new Armorstatus.Inventory(nativeInventory.main.stream().map(LegacyDisplayModules::stack).toList(),
                    nativeInventory.armor.stream().map(LegacyDisplayModules::stack).toList(),
                    nativeInventory.offHand.stream().map(LegacyDisplayModules::stack).toList(), stack(client.player.getMainHandStack()));
            var metrics = new Armorstatus.Metrics() {
                public float textWidth(String text) { return client.textRenderer.getWidth(text); }
                public float fontHeight() { return client.textRenderer.fontHeight; }
            };
            ARMOR.onTick(ARMOR_PROVIDER, metrics);
            ARMOR.onInventoryChanged(ARMOR_PROVIDER, Locale.getDefault());
        }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
            if (!visible(client) || inventory == null) return;
            try (var canvas = new LegacyCanvas(context, id())) {
                ARMOR.render(canvas, ARMOR_PROVIDER, new Armorstatus.Frame(false, client.currentScreen instanceof ChatScreen),
                        context.getScaledWindowWidth(), context.getScaledWindowHeight());
                canvas.painted();
            }
        }
        public void disconnected() { STACKS.clear(); inventory = null; }
        public String limitations() { return "Portable group/slot/protection painters with native component-preserving item copies and enchantments. Armor material/toughness map vanilla equipment identities; custom attribute-component toughness overrides and original legacy GL equivalence are unproved."; }
    }
    private static final Cooldowns.ItemRegistry ITEMS = new Cooldowns.ItemRegistry() {
        public Cooldowns.Item byId(int id) { return null; } // Original numeric item IDs are not modern registry raw IDs.
        public Cooldowns.Item byName(String name) {
            Identifier id = Identifier.tryParse(name);
            return id != null && Registries.ITEM.containsId(id) ? new Cooldowns.Item(id.toString(), new ItemStack(Registries.ITEM.get(id))) : null;
        }
    };
    private static final class CooldownsBridge extends DisplayBridge<Cooldowns.Settings> {
        CooldownsBridge() { super("cooldowns", Cooldowns.ID, COOLDOWNS.settings); }
        public boolean enabled() { return options.enabled; }
        public void enabled(boolean value) { options.enabled = value; }
        public void tick(MinecraftClient client) { COOLDOWNS.tick(System.currentTimeMillis()); }
        public void disconnected() { COOLDOWNS.clear(); }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
            if (!visible(client) || client.currentScreen != null) return;
            try (var canvas = new LegacyCanvas(context, id())) {
                COOLDOWNS.renderAtViewport(canvas, canvas, ITEMS, System.currentTimeMillis(), false,
                        context.getScaledWindowWidth(), context.getScaledWindowHeight(), client.getWindow().getScaleFactor());
                canvas.painted();
            }
        }
        public String limitations() { return "Portable entry store/expiry/ring/item/texture painters. Native callers can add typed entries via cooldowns(); no Apollo receiver or original numeric item-ID mapping is supplied."; }
    }
    private static final class CrosshairBridge extends DisplayBridge<Map<String, Crosshair.Settings>> {
        CrosshairBridge() { super("crosshair", Crosshair.ID, crosshairOptions()); }
        public boolean enabled() { return CROSSHAIR.enabled; }
        public void enabled(boolean value) { CROSSHAIR.enabled = value; }
        public void changed() { for (var state : Crosshair.State.values()) CROSSHAIR.child(state).reload(System.currentTimeMillis()); }
        public JsonObject save() {
            var result = JSON.toJsonTree(CROSSHAIR.save()).getAsJsonObject();
            result.add("effects", PortableSettings.save(options)); return result;
        }
        public void load(JsonObject value) {
            CROSSHAIR.load(map(value), System.currentTimeMillis());
            if (value.has("effects")) PortableSettings.load(options, value.getAsJsonObject("effects"));
        }
        public String limitations() { return "All three source crosshair children, bitmap/preset/simple generation, outline worker, health/bow/attack scale and native invert blend. Friendship uses vanilla scoreboard teams; no Lunar friend service is available. Native vanilla crosshair cancellation must use denyVanillaCrosshair()."; }
        public List<Action> actions() {
            return List.of(new Action("Normal: next preset", () -> CROSSHAIR.child(Crosshair.State.NORMAL).preset(
                    (presetIndex++ % dev.lunarmodules.modules.crosshair.CrosshairBitmap.PRESETS.size()), System.currentTimeMillis())),
                    new Action("Copy normal to friendly", () -> CROSSHAIR.child(Crosshair.State.FRIENDLY).copyFromNormal(System.currentTimeMillis())),
                    new Action("Copy normal to enemy", () -> CROSSHAIR.child(Crosshair.State.ENEMY).copyFromNormal(System.currentTimeMillis())));
        }
        private int presetIndex;
    }
    private static Map<String, Crosshair.Settings> crosshairOptions() {
        var result = new LinkedHashMap<String, Crosshair.Settings>();
        for (var state : Crosshair.State.values()) result.put(state.name(), CROSSHAIR.child(state).settings);
        return result;
    }
    public static boolean denyVanillaCrosshair() { return LegacyModules.replaces("crosshair") && CROSSHAIR.denyVanillaCrosshair(); }
    public static void renderCrosshair(DrawContext context, float partialTick) {
        var client = MinecraftClient.getInstance(); var p = client.player;
        if (!LegacyModules.replaces("crosshair") || p == null || client.world == null) return;
        var held = p.getMainHandStack(); var target = client.targetedEntity;
        var kind = target == null ? Crosshair.TargetKind.NONE : target instanceof PlayerEntity ? Crosshair.TargetKind.PLAYER
                : target instanceof LivingEntity ? Crosshair.TargetKind.LIVING : Crosshair.TargetKind.OTHER;
        var frame = new Crosshair.Frame(context.getScaledWindowWidth(), context.getScaledWindowHeight(), (float) client.getWindow().getScaleFactor(),
                System.currentTimeMillis(), new Crosshair.Visibility(false, false, false, client.currentScreen != null, client.options.hudHidden,
                client.options.getPerspective().ordinal(), false), new Crosshair.Player(true, p.isSpectator(), true, p.getHealth(), client.currentScreen != null,
                held.isOf(Items.BOW), held.isEmpty(), p.getItemUseTime(), held.getMaxUseTime(p), LegacyModules.VERSION, p.getHandSwingProgress(partialTick)),
                new Crosshair.Target(kind, target != null && p.isTeammate(target), target != null && target.isInvisibleTo(p), target instanceof HostileEntity));
        try (var canvas = new LegacyCanvas(context, "crosshair")) {
            CROSSHAIR.render(canvas, frame); canvas.painted();
        }
    }
}
