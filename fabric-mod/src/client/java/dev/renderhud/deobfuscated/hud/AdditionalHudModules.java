package dev.renderhud.deobfuscated.hud;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.modules.horsestats.HorseStatsModule;
import dev.lunarmodules.modules.itemcounter.ItemCounter;
import dev.lunarmodules.modules.packdisplay.PackDisplayModule;
import dev.lunarmodules.modules.potioneffects.PotionEffects;
import dev.lunarmodules.modules.saturation.SaturationModule;
import dev.lunarmodules.modules.stopwatch.StopwatchModule;
import dev.lunarmodules.modules.totemcounter.TotemCounterModule;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import dev.renderhud.core.LunarTranslations;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PotionItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.ResourcePack;
import net.minecraft.resource.ResourcePackProfile;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.slf4j.LoggerFactory;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

/** Typed live-state adapters: each painter and its policies remain in the imported readable module. */
public final class AdditionalHudModules {
    public static final int VERSION = 28;
    private static final Gson GSON = new Gson();
    private static final TotemCounterModule TOTEMS = new TotemCounterModule(() -> true);
    private static final PotionEffects POTIONS = new PotionEffects(VERSION);
    private static final SaturationModule SATURATION = new SaturationModule();
    private static final HorseStatsModule HORSES = new HorseStatsModule();
    private static final StopwatchModule STOPWATCH = new StopwatchModule();
    private static ItemCounter counter;
    private static PackDisplayModule packDisplay;
    private static boolean packResourcesDirty = true;
    private static List<ResourcePackProfile> previousPackProfiles = List.of();
    private static PackDisplayModule.Order previousPackOrder;
    private static boolean installed;
    private static final List<String> EFFECT_NAMES = List.of("", "speed", "slowness", "haste", "mining_fatigue",
            "strength", "instant_health", "instant_damage", "jump_boost", "nausea", "regeneration", "resistance",
            "fire_resistance", "water_breathing", "invisibility", "blindness", "night_vision", "hunger", "weakness",
            "poison", "wither", "health_boost", "absorption", "saturation", "glowing", "levitation", "luck",
            "unluck", "slow_falling", "conduit_power", "dolphins_grace", "hero_of_the_village", "bad_omen",
            "darkness", "trial_omen", "raid_omen", "wind_charged", "weaving", "oozing", "infested");
    private AdditionalHudModules() {}

    public static TotemCounterModule totems() { return TOTEMS; }
    public static PotionEffects potions() { return POTIONS; }
    public static SaturationModule saturation() { return SATURATION; }
    public static HorseStatsModule horses() { return HORSES; }
    public static StopwatchModule stopwatch() { return STOPWATCH; }
    public static ItemCounter itemCounter() { return counter; }
    public static PackDisplayModule packDisplay() { return packDisplay; }

    public static void install() {
        if (installed) return;
        installed = true;
        PortableModuleRegistry registry = PortableModuleRegistry.instance();
        registry.register(new PotionBridge());
        registry.register(new SaturationBridge());
        registry.register(new TotemBridge());
        registry.register(new HorseBridge());
        registry.register(new StopwatchBridge());
        registry.register(KeystrokesBridge.instance());
        counter = new ItemCounter(new ItemRegistry());
        registry.register(new CounterBridge());
        HudEvidenceScenes.install();
        net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback.EVENT.register(data ->
                data instanceof FoodTooltipData food ? new FoodTooltipComponent(food) : null);
        // Pack images and dynamic textures require initialized Minecraft resources.
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            var profiles = selectedPacks(client);
            if (profiles.isEmpty()) return;
            var vanilla = profiles.stream().filter(p -> p.getId().equals("vanilla")).findFirst().orElse(profiles.getFirst());
            packDisplay = new PackDisplayModule(new PackDisplayModule.Settings(), new PackServices(client), new NativePack(client, vanilla));
            registry.register(new PackBridge());
            refreshPacks(client);
        });
        net.fabricmc.fabric.api.resource.ResourceManagerHelper.get(net.minecraft.resource.ResourceType.CLIENT_RESOURCES)
                .registerReloadListener(new net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener() {
                    public Identifier getFabricId() { return Identifier.of("renderhud", "pack_display"); }
                    public void reload(net.minecraft.resource.ResourceManager manager) { packResourcesDirty = true; }
                });
        net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.GAME.register((message, overlay) -> TOTEMS.onChat(message.getString()));
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.CLIENT_STOPPING.register(client -> DesktopNotifications.close());
    }

    public static RegistryEntry<StatusEffect> statusEffect(int id) {
        if (id <= 0 || id >= EFFECT_NAMES.size()) return null;
        return Registries.STATUS_EFFECT.getEntry(Identifier.ofVanilla(EFFECT_NAMES.get(id))).orElse(null);
    }
    private static int sourceEffectId(RegistryEntry<StatusEffect> effect) {
        String id = Registries.STATUS_EFFECT.getId(effect.value()).getPath();
        return EFFECT_NAMES.indexOf(id);
    }
    private static PotionEffects.Effect effect(StatusEffectInstance value) {
        var type = value.getEffectType();
        return new PotionEffects.Effect(sourceEffectId(type), type.value().getTranslationKey(), value.getDuration(),
                value.getAmplifier(), type.value().getColor(), value.isInfinite(), true,
                !type.value().isBeneficial(), -1);
    }
    private static final class PotionProvider implements PotionEffects.EffectProvider {
        private final MinecraftClient client;
        PotionProvider(MinecraftClient client) { this.client = client; }
        public Collection<PotionEffects.Effect> activeEffects() { return client.player.getStatusEffects().stream().map(AdditionalHudModules::effect).toList(); }
        public String translate(String key) { return Text.translatable(key).getString(); }
        public String vanillaDuration(PotionEffects.Effect value) {
            var entry = statusEffect(value.id());
            return entry == null ? "" : StatusEffectUtil.getDurationText(new StatusEffectInstance(entry,
                    (int) value.durationTicks(), value.amplifier()), 1, 20).getString();
        }
        public boolean usesModernIcons() { return true; }
        public PotionEffects.Effect createPreview(int id, String name, int ticks, int amplifier) {
            var type = statusEffect(id);
            if (type == null) throw new IllegalArgumentException("Unknown preview effect " + id);
            return effect(new StatusEffectInstance(type, ticks, amplifier));
        }
    }
    private static final class PotionBridge implements ModuleBridge {
        public String id() { return "potion-effects"; }
        public String sourceId() { return PotionEffects.ID; }
        public Object settings() { return POTIONS.settings; }
        public boolean enabled() { return POTIONS.settings.enabled; }
        public void enabled(boolean value) { POTIONS.settings.enabled = value; }
        public void tick(MinecraftClient client) { POTIONS.onTick(); }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
            try (var canvas = new HudModuleCanvas(context)) {
                var result = POTIONS.render(canvas, new PotionProvider(client), new PotionEffects.Frame(client.currentScreen instanceof ChatScreen, false),
                        context.getScaledWindowWidth(), context.getScaledWindowHeight(), (float) client.getWindow().getScaleFactor());
                HudEvidenceScenes.rendered(id(), result);
            }
        }
        public String limitations() { return "Native status-effect IDs are mapped explicitly to recovered exclusion IDs. Native inventory and HUD icon suppression are supplied by targeted mixins; original font/pixel equivalence is unproved."; }
    }
    private static final SaturationModule.Services SATURATION_SERVICES = new SaturationModule.Services() {
        public boolean apolloSaturationModuleLoaded() { return false; }
        public void saturationOverrideUsed() { throw new IllegalStateException("No Apollo saturation override is installed"); }
        public boolean saturationOverlayCancelled() { return false; }
    };
    private static final class SaturationBridge implements ModuleBridge {
        private final Random random = new Random();
        private int ticks;
        public String id() { return "saturation"; }
        public String sourceId() { return SaturationModule.ID; }
        public Object settings() { return SATURATION.settings(); }
        public boolean enabled() { return SATURATION.settings().enabled; }
        public void enabled(boolean value) { SATURATION.settings().enabled = value; }
        public void tick(MinecraftClient client) { ticks++; SATURATION.tick(); }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
            var player = client.player;
            var food = player.getHungerManager();
            ItemStack held = player.getMainHandStack();
            var item = foodItem(held);
            var input = new SaturationModule.Input(VERSION, context.getScaledWindowWidth(), context.getScaledWindowHeight(), ticks,
                    new SaturationModule.Player(food.getFoodLevel(), food.getSaturationLevel(), player.hasVehicle(), player.canConsume(false), player.canConsume(true)),
                    item, false, false, false);
            try (var canvas = new HudModuleCanvas(context)) {
                SATURATION.render(canvas, input, SATURATION_SERVICES, random);
                SATURATION.renderNumber(canvas, false, input.player(), context.getScaledWindowWidth(), context.getScaledWindowHeight());
                HudEvidenceScenes.rendered(id(), input);
            }
        }
        public String limitations() { return "Live food/consumable components, harmful-effect detection, food tooltip and numeric child are adapted. Apollo/Skyblock overrides are absent; original RNG/font/pixels are unproved."; }
    }
    public static final class TotemSettings {
        public final TotemCounterModule.Settings owner = TOTEMS.settings();
        public final TotemCounterModule.HudSettings hud = TOTEMS.hudSettings();
    }
    public static final class CounterSettings {
        public final ItemCounter.Settings owner;
        public final Map<String, ItemCounter.ChildSettings> children = new LinkedHashMap<>();
        CounterSettings(ItemCounter value) { owner = value.settings; }
    }
    public static final class StopwatchSettings {
        public final StopwatchModule.Settings owner = STOPWATCH.settings();
        public final Map<String, dev.lunarmodules.modules.stopwatch.Timer.Settings> timers = new LinkedHashMap<>();
        public final Map<String, dev.lunarmodules.modules.stopwatch.RunningStopwatch.Settings> stopwatches = new LinkedHashMap<>();
    }
    private static final class TotemBridge implements ModuleBridge {
        private final TotemSettings settings = new TotemSettings();
        private float width = 24, height = 24;
        public String id() { return "totem-counter"; }
        public String sourceId() { return TotemCounterModule.ID; }
        public Object settings() { return settings; }
        public boolean enabled() { return TOTEMS.enabled(); }
        public void enabled(boolean value) { TOTEMS.settings().enabled = value; }
        public JsonObject save() {
            var result = ModuleBridge.super.save();
            result.addProperty("resetKey", TOTEMS.settings().resetCountersKeybind.id());
            return result;
        }
        public void load(JsonObject values) {
            ModuleBridge.super.load(values);
            if (values.has("resetKey")) TOTEMS.settings().resetCountersKeybind = new TotemCounterModule.Keybind(values.get("resetKey").getAsString());
        }
        public List<Action> actions() { return List.of(
                new Action("Reset totem pops", () -> TOTEMS.resetCounters(message -> {
                    var player = MinecraftClient.getInstance().player;
                    if (player != null) player.sendMessage(Text.literal(message), false);
                })),
                new Action("Bind reset key", () -> {
                    var client = MinecraftClient.getInstance();
                    client.setScreen(new KeyCaptureScreen(client.currentScreen, (key, modifiers) -> {
                        TOTEMS.settings().resetCountersKeybind = new TotemCounterModule.Keybind(key); persist(this);
                    }));
                })); }
        public void disconnected() { TOTEMS.onWorldReset(); }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
            var player = totemPlayer(client);
            var hud = TOTEMS.hudSettings();
            var origin = HudPlacement.calculate(hud.anchor, context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                    width, height, hud.x, hud.y, hud.scale).pixelAligned(client.getWindow().getScaleFactor());
            try (var canvas = new HudModuleCanvas(context)) {
                var result = TOTEMS.render(canvas, new TotemCounterModule.HudFrame(origin.x(), origin.y(), hud.scale, player));
                width = result.width(); height = result.height();
                HudEvidenceScenes.rendered(id(), result);
            }
        }
        @Override public PortableHudEditor hudEditor() {
            var hud = TOTEMS.hudSettings();
            var binding = PortableHudEditor.binding(
                    () -> new PortableHudEditor.State(hud.anchor, hud.x, hud.y, hud.scale, hud.enabled),
                    (anchor, x, y) -> { hud.anchor = anchor; hud.x = x; hud.y = y; },
                    value -> hud.scale = value, value -> hud.enabled = value);
            return (client, context, counter) -> {
                if (client.player == null || !enabled() || !hud.enabled) return List.of();
                var placement = HudPlacement.calculate(hud.anchor, context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                        width, height, hud.x, hud.y, hud.scale).pixelAligned(client.getWindow().getScaleFactor());
                try (var canvas = new HudModuleCanvas(context)) {
                    var result = TOTEMS.render(canvas, new TotemCounterModule.HudFrame(placement.x(), placement.y(), hud.scale,
                            totemPlayer(client)));
                    width = result.width(); height = result.height();
                    return PortableHudEditor.painted("hud", new HudPlacement(placement.x(), placement.y(), hud.scale,
                            result.width(), result.height()), binding);
                }
            };
        }
        public String limitations() { return "Live inventory count, entity-status 35 pop events and reset key are adapted. Name/tab decoration is composed by the interface HUD adapter; original font/pixel equivalence is unproved."; }
    }
    private static TotemCounterModule.Player totemPlayer(MinecraftClient client) {
        var inv = client.player.getInventory();
        return new TotemCounterModule.Player(client.player.getUuid(), new TotemCounterModule.Inventory(
                inv.main.stream().map(AdditionalHudModules::totemStack).toList(),
                inv.armor.stream().map(AdditionalHudModules::totemStack).toList(),
                inv.offHand.stream().map(AdditionalHudModules::totemStack).toList()));
    }
    private static TotemCounterModule.Stack totemStack(ItemStack value) {
        return new TotemCounterModule.Stack(value.isOf(Items.TOTEM_OF_UNDYING) ? TotemCounterModule.Item.TOTEM_OF_UNDYING : TotemCounterModule.Item.OTHER, value.getCount());
    }
    public static void entityStatus(Entity entity, byte status) {
        if (entity instanceof net.minecraft.entity.player.PlayerEntity && status == 35) TOTEMS.onTotemPop(entity.getUuid());
        if (entity == MinecraftClient.getInstance().player && status == 3) TOTEMS.onLocalPlayerDeath();
    }
    private static final class HorseBridge implements ModuleBridge {
        public String id() { return "horse-stats"; }
        public String sourceId() { return HorseStatsModule.ID; }
        public Object settings() { return HORSES.settings(); }
        public boolean enabled() { return HORSES.settings().enabled; }
        public void enabled(boolean value) { HORSES.settings().enabled = value; }
        public String limitations() { return "HorseScreen tail hook supplies native horse attributes and recovered speed/jump conversion; native stat icons/font still need original-client visual comparison."; }
    }
    public static void horseScreen(DrawContext context, net.minecraft.entity.passive.AbstractHorseEntity horse) {
        double jump = horse.getAttributeValue(net.minecraft.entity.attribute.EntityAttributes.JUMP_STRENGTH);
        double speed = horse.getAttributeValue(net.minecraft.entity.attribute.EntityAttributes.MOVEMENT_SPEED);
        double jumpHeight = -0.1817584952 * jump * jump * jump + 3.689713992 * jump * jump + 2.128599134 * jump - 0.343930367;
        var snapshot = new HorseStatsModule.Horse(horse.getMaxHealth(), (float) jumpHeight, jump,
                (float) (speed * 42.157787584), speed, horse instanceof net.minecraft.entity.passive.AbstractDonkeyEntity donkey && donkey.hasChest());
        try (var canvas = new HudModuleCanvas(context)) {
            var result = HORSES.render(canvas, new HorseStatsModule.Input(true, context.getScaledWindowWidth(), context.getScaledWindowHeight(), snapshot, Locale.getDefault()),
                    key -> translation("HORSE_STATS", key, switch (key) { case "health" -> "Health: %.1f"; case "jump" -> "Jump: %.1f"; default -> "Speed: %.1f"; }));
            HudEvidenceScenes.rendered("horse-stats", result);
        }
    }
    private static final class StopwatchBridge implements ModuleBridge {
        private final StopwatchSettings view = new StopwatchSettings();
        public String id() { return "stopwatch"; }
        public String sourceId() { return StopwatchModule.ID; }
        public Object settings() {
            view.timers.clear(); STOPWATCH.timers().forEach((id, child) -> view.timers.put(id, child.settings()));
            view.stopwatches.clear(); STOPWATCH.stopwatches().forEach((id, child) -> view.stopwatches.put(id, child.settings()));
            return view;
        }
        public List<Action> actions() { return List.of(new Action("Timers and stopwatches", () -> {
            var client = MinecraftClient.getInstance();
            client.setScreen(new HudCollectionScreen(client.currentScreen, "Timers and stopwatches", () -> {
                List<HudCollectionScreen.Row> rows = new ArrayList<>();
                STOPWATCH.timers().forEach((id, timer) -> rows.add(new HudCollectionScreen.Row(timer.settings().timerName,
                        timer.running() ? timer.paused() ? "Paused" : "Running" : "Stopped", List.of(
                        new Action(timer.running() ? "Stop" : "Start", () -> { timer.startStopKey(System.currentTimeMillis(), false, enabled() && timer.settings().hud.enabled); persist(this); }),
                        new Action("Pause", () -> { timer.pauseKey(System.currentTimeMillis(), false); persist(this); }),
                        new Action("Duration", () -> client.setScreen(new TimerDurationScreen(client.currentScreen, timer, () -> persist(this)))),
                        new Action("Keys", () -> client.setScreen(new HudCollectionScreen(client.currentScreen, "Timer keys", () -> List.of(
                                keyRow("Start / stop", timer.settings().startStopTimerKey, bind -> timer.settings().startStopTimerKey = bind, this),
                                keyRow("Pause", timer.settings().pauseTimerKey, bind -> timer.settings().pauseTimerKey = bind, this)), List.of()))),
                        new Action("Delete", () -> { STOPWATCH.removeTimer(id); persist(this); })))));
                STOPWATCH.stopwatches().forEach((id, stopwatch) -> rows.add(new HudCollectionScreen.Row(stopwatch.settings().stopwatchName,
                        stopwatch.running() ? "Running" : "Stopped", List.of(
                        new Action(stopwatch.running() ? "Stop" : "Start", () -> { stopwatch.toggleKey(System.currentTimeMillis(), false, enabled() && stopwatch.settings().hud.enabled); persist(this); }),
                        new Action("Reset", () -> { stopwatch.reset(); persist(this); }),
                        new Action("Key", () -> client.setScreen(new KeyCaptureScreen(client.currentScreen, (key, modifiers) -> {
                            stopwatch.settings().stopwatchKeybind = keyBind(key, modifiers); persist(this);
                        }))),
                        new Action("Delete", () -> { STOPWATCH.removeStopwatch(id); persist(this); })))));
                return rows;
            }, List.of(new Action("Add timer", () -> { STOPWATCH.addTimer(System.currentTimeMillis()); persist(this); }),
                    new Action("Add stopwatch", () -> { STOPWATCH.addStopwatch(System.currentTimeMillis()); persist(this); }))));
        })); }
        public boolean enabled() { return STOPWATCH.settings().enabled; }
        public void enabled(boolean value) { STOPWATCH.setEnabled(value); }
        public JsonObject save() { return StopwatchSettingsCodec.save(STOPWATCH); }
        public void load(JsonObject value) { StopwatchSettingsCodec.load(STOPWATCH, value); }
        public void changed() {
            if (!enabled()) STOPWATCH.setEnabled(false);
            STOPWATCH.timers().values().forEach(timer -> { if (!timer.settings().hud.enabled) timer.setEnabled(false); });
            STOPWATCH.stopwatches().values().forEach(stopwatch -> { if (!stopwatch.settings().hud.enabled) stopwatch.setEnabled(false); });
        }
        public void tick(MinecraftClient client) {
            var effects = STOPWATCH.tick(stopwatchInput(client), (key, arguments) -> {
                String translated = LunarTranslations.feature("features.STOPWATCH.settings", key, arguments);
                if (!translated.equals(key)) return translated;
                return key.equals("notificationTitle") ? "Timer finished" : arguments.length > 0 ? String.valueOf(arguments[0]) : key;
            }, new StopwatchModule.NotificationVisibility(DesktopNotifications.available(), true));
            for (var effect : effects) switch (effect.kind()) {
                case SOUND -> { if (client.player != null) client.player.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1, 1); }
                case INGAME_NOTIFICATION -> { if (client.player != null) client.player.sendMessage(Text.literal(effect.title() + ": " + effect.description()), false); }
                case DESKTOP_NOTIFICATION -> DesktopNotifications.show(effect.title(), effect.description());
            }
            if (STOPWATCH.takeSaveRequests() > 0) PortableModuleRegistry.instance().save(this);
        }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
            try (var canvas = new HudModuleCanvas(context)) {
                var result = STOPWATCH.render(canvas, stopwatchInput(client), new StopwatchModule.ChildStateProvider() {
                    public boolean overridePresent(String id) { return false; }
                    public boolean effectiveEnabled(String id) { return stopwatchChildEnabled(id); }
                }, context.getScaledWindowWidth(), context.getScaledWindowHeight());
                HudEvidenceScenes.rendered(id(), result);
                STOPWATCH.renderTitle(canvas, text -> text.replace('&', '\u00a7'), new StopwatchModule.TitleRenderInput(counter.getTickDelta(false), false, 1, null),
                        context.getScaledWindowWidth(), context.getScaledWindowHeight());
            }
        }
        public String limitations() { return "Source timers/stopwatches, child editors, keyboard dispatch, titles, sound/chat and asynchronous system-tray notifications are adapted. Desktop notifications require a supported non-headless AWT desktop; original notification UI/font equivalence is unproved."; }
    }
    private static StopwatchModule.Input stopwatchInput(MinecraftClient client) {
        return new StopwatchModule.Input(System.currentTimeMillis(), client.player != null, false, Locale.getDefault());
    }
    private static final class CounterBridge implements ModuleBridge {
        private final CounterSettings view = new CounterSettings(counter);
        public String id() { return "item-counter"; }
        public String sourceId() { return ItemCounter.ID; }
        public Object settings() {
            view.children.clear(); counter.children().forEach((id, child) -> view.children.put(id, child.settings));
            return view;
        }
        public List<Action> actions() { return List.of(new Action("Choose counted items", () -> {
            var client = MinecraftClient.getInstance();
            client.setScreen(new HudCollectionScreen(client.currentScreen, "Choose counted items", () ->
                    counter.catalog().entrySet().stream().map(entry -> {
                        boolean selected = counter.settings.itemCounterCountedItems().contains(entry.getKey());
                        return new HudCollectionScreen.Row(entry.getValue().label(), entry.getKey(), List.of(new Action(selected ? "Remove" : "Count", () -> {
                            counter.select(entry.getKey(), !selected);
                            if (!selected) counter.children().get(entry.getKey()).setEnabled(true);
                            counter.onInventoryChanged(); persist(this);
                        })));
                    }).toList(), List.of()));
        })); }
        public boolean enabled() { return counter.settings.enabled; }
        public void enabled(boolean value) { counter.settings.enabled = value; counter.onInventoryChanged(); }
        public JsonObject save() {
            JsonObject result = PortableSettings.save(counter.settings);
            JsonObject children = new JsonObject();
            counter.children().forEach((id, child) -> children.add(id, PortableSettings.save(child.settings)));
            result.add("selectedChildren", children);
            return result;
        }
        public void load(JsonObject values) {
            PortableSettings.load(counter.settings, values);
            if (values.has("selectedChildren")) {
                JsonObject selected = values.getAsJsonObject("selectedChildren");
                for (String id : List.copyOf(counter.children().keySet())) if (!selected.has(id)) counter.select(id, false);
                selected.entrySet().forEach(entry -> {
                    if (!counter.catalog().containsKey(entry.getKey())) throw new IllegalArgumentException("Unknown counted item " + entry.getKey());
                    counter.select(entry.getKey(), true);
                    PortableSettings.load(counter.children().get(entry.getKey()).settings, entry.getValue().getAsJsonObject());
                });
            }
            counter.onInventoryChanged();
        }
        public void tick(MinecraftClient client) {
            counter.onInventoryChanged();
            counter.onTick(() -> client.player == null ? null : inventory(client));
        }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter ticks) {
            try (var canvas = new HudModuleCanvas(context)) {
                var result = counter.render(canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight(), (float) client.getWindow().getScaleFactor());
                HudEvidenceScenes.rendered(id(), result);
            }
        }
        public String limitations() { return "Live main/armor/offhand inventory, registered item identities and potion descriptors. Legacy potion damage catalogs are retained but do not substitute for modern components. Counted-item and child editor use source save/load operations."; }
    }
    private static ItemCounter.Inventory inventory(MinecraftClient client) {
        var value = client.player.getInventory();
        return new ItemCounter.Inventory(value.main.stream().map(AdditionalHudModules::stack).toList(), value.armor.stream().map(AdditionalHudModules::stack).toList(), value.offHand.stream().map(AdditionalHudModules::stack).toList());
    }
    private static ItemCounter.Item item(Item value) { return new ItemCounter.Item(Registries.ITEM.getId(value).toString(), value instanceof PotionItem); }
    private static ItemCounter.Stack stack(ItemStack value) {
        if (value.isEmpty()) return null;
        var potion = value.get(DataComponentTypes.POTION_CONTENTS);
        String type = potion == null ? null : potion.potion().flatMap(RegistryEntry::getKey).map(key -> key.getValue().toString()).orElse(null);
        return new ItemCounter.Stack(item(value.getItem()), value.getDamage(), value.getCount(), value.getName().getString(), type);
    }
    private static final class ItemRegistry implements ItemCounter.RegistryProvider {
        public Collection<ItemCounter.Item> items() { return Registries.ITEM.stream().map(AdditionalHudModules::item).toList(); }
        public Collection<String> potionTypes() { return Registries.POTION.getIds().stream().map(Object::toString).toList(); }
        public ItemCounter.Stack createStack(String id, int damage, String potion) {
            var value = new ItemCounter.Stack(item(Registries.ITEM.get(Identifier.of(id))), damage, 1, id, potion);
            ItemStack nativeValue = HudModuleCanvas.nativeStack(value);
            return new ItemCounter.Stack(value.item(), damage, 1, nativeValue.getName().getString(), potion);
        }
        public String translatePotionSuffix(String key) { return Text.translatable(key).getString(); }
        public boolean modernRegistry() { return true; }
        public boolean legacyPotionFormat() { return false; }
    }
    private static List<ResourcePackProfile> selectedPacks(MinecraftClient client) { return List.copyOf(client.getResourcePackManager().getEnabledProfiles()); }
    private static void refreshPacks(MinecraftClient client) {
        if (packDisplay == null) return;
        var profiles = selectedPacks(client);
        if (!packResourcesDirty && profiles.equals(previousPackProfiles) && previousPackOrder == packDisplay.settings().packOrder) return;
        // Native profiles are ordered from lowest to highest priority. Required mod resources
        // are implementation packs, not the player's selected texture pack.
        var visible = profiles.stream().filter(p -> !p.getId().equals("vanilla")
                && (!p.isRequired() || p.getSource() == net.minecraft.resource.ResourcePackSource.SERVER)).toList();
        if (visible.isEmpty()) visible = profiles.stream().filter(p -> p.getId().equals("vanilla")).toList();
        if (visible.isEmpty()) return;
        var packs = visible.stream().map(p -> new NativePack(client, p)).toList();
        packDisplay.refresh(packs.getFirst(), packs);
        previousPackProfiles = profiles;
        previousPackOrder = packDisplay.settings().packOrder;
        packResourcesDirty = false;
    }
    /** Both gameplay and editor consume the same selected pack and reload lifecycle. */
    public static PackDisplayModule preparePackDisplay(MinecraftClient client) {
        refreshPacks(client);
        return packDisplay;
    }
    private static final class NativePack implements PackDisplayModule.Pack {
        private final MinecraftClient client;
        private final ResourcePackProfile profile;
        NativePack(MinecraftClient client, ResourcePackProfile profile) { this.client = client; this.profile = profile; }
        public String name() { return profile.getId().equals("vanilla") ? "vanilla" : profile.getDisplayName().getString(); }
        public Optional<BufferedImage> image() {
            try (ResourcePack pack = profile.createResourcePack()) {
                var supplier = pack.openRoot("pack.png");
                if (supplier == null) return Optional.empty();
                try (var input = supplier.get()) { return Optional.ofNullable(ImageIO.read(input)); }
            } catch (IOException failure) { return Optional.empty(); }
        }
        public List<String> wrappedDescription(int width) {
            List<String> result = new ArrayList<>();
            for (var line : client.textRenderer.wrapLines(profile.getDescription(), width)) {
                StringBuilder text = new StringBuilder();
                line.accept((index, style, codePoint) -> { text.appendCodePoint(codePoint); return true; });
                result.add(text.toString());
            }
            return result;
        }
    }
    private static final class PackServices implements PackDisplayModule.Services {
        private final MinecraftClient client;
        PackServices(MinecraftClient client) { this.client = client; }
        public PackDisplayModule.Texture registerDynamicTexture(String name, BufferedImage image) {
            Identifier id = Identifier.of("renderhud", "portable/pack-display/" + name);
            var nativeImage = new net.minecraft.client.texture.NativeImage(image.getWidth(), image.getHeight(), false);
            for (int y = 0; y < image.getHeight(); y++) for (int x = 0; x < image.getWidth(); x++) nativeImage.setColorArgb(x, y, image.getRGB(x, y));
            var texture = new net.minecraft.client.texture.NativeImageBackedTexture(nativeImage);
            client.getTextureManager().registerTexture(id, texture);
            texture.upload();
            return new PackDisplayModule.Texture(id.toString());
        }
        public PackDisplayModule.Texture fallbackTexture() {
            return new PackDisplayModule.Texture("minecraft:textures/misc/unknown_pack.png");
        }
        public String translation(String key) { return AdditionalHudModules.translation("PACK_DISPLAY", key, key.equals("default") ? "Default" : "Minecraft default resources"); }
        public void warning(String message) { LoggerFactory.getLogger("renderhud-pack-display").warn(message); }
    }
    private static final class PackBridge implements ModuleBridge {
        public String id() { return "pack-display"; }
        public String sourceId() { return PackDisplayModule.ID; }
        public Object settings() { return packDisplay.settings(); }
        public boolean enabled() { return packDisplay.settings().hud.enabled; }
        public void enabled(boolean value) {
            packDisplay.settings().hud.enabled = value;
            if (value) refreshPacks(MinecraftClient.getInstance());
        }
        public void changed() { refreshPacks(MinecraftClient.getInstance()); }
        public void tick(MinecraftClient client) {
            refreshPacks(client);
        }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
            refreshPacks(client);
            try (var canvas = new HudModuleCanvas(context)) {
                var result = packDisplay.render(canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight());
                HudEvidenceScenes.rendered(id(), result);
            }
        }
        public String limitations() { return "Actual enabled resource packs, thumbnails and native wrapped descriptions feed the portable painter. Pack names use native display names; original rich description serialization/font behavior remains a conformance boundary."; }
    }
    private static String translation(String module, String key, String fallback) {
        String result = LunarTranslations.translate("features." + module + ".settings", key);
        return result == null || result.equals(key) || result.startsWith("features.") ? fallback : result;
    }
    private static void persist(ModuleBridge bridge) { PortableModuleRegistry.instance().save(bridge); }
    private static HudCollectionScreen.Row keyRow(String name, StopwatchModule.KeyBind key,
                                                  java.util.function.Consumer<StopwatchModule.KeyBind> apply, ModuleBridge owner) {
        return new HudCollectionScreen.Row(name, key.value(), List.of(new ModuleBridge.Action("Bind", () -> {
            var client = MinecraftClient.getInstance();
            client.setScreen(new KeyCaptureScreen(client.currentScreen, (value, modifiers) -> { apply.accept(keyBind(value, modifiers)); persist(owner); }));
        })));
    }
    private static StopwatchModule.KeyBind keyBind(String value, int modifiers) {
        return new StopwatchModule.KeyBind(value, (modifiers & org.lwjgl.glfw.GLFW.GLFW_MOD_SHIFT) != 0,
                (modifiers & org.lwjgl.glfw.GLFW.GLFW_MOD_CONTROL) != 0, (modifiers & org.lwjgl.glfw.GLFW.GLFW_MOD_ALT) != 0);
    }
    private static boolean stopwatchChildEnabled(String id) {
        var timer = STOPWATCH.timers().get(id);
        var stopwatch = STOPWATCH.stopwatches().get(id);
        return STOPWATCH.settings().enabled && (timer != null && timer.settings().hud.enabled || stopwatch != null && stopwatch.settings().hud.enabled);
    }
    public static void key(int key, int scan, int action, int modifiers) {
        if (key == org.lwjgl.glfw.GLFW.GLFW_KEY_UNKNOWN) return;
        var client = MinecraftClient.getInstance();
        String value = net.minecraft.client.util.InputUtil.fromKeyCode(key, scan).getTranslationKey();
        boolean down = action != org.lwjgl.glfw.GLFW.GLFW_RELEASE;
        STOPWATCH.key(new StopwatchModule.KeyInput(value, down, (modifiers & 1) != 0, (modifiers & 2) != 0,
                (modifiers & 4) != 0, client.currentScreen != null), System.currentTimeMillis(), new StopwatchModule.ChildStateProvider() {
            public boolean overridePresent(String id) { return false; }
            public boolean effectiveEnabled(String id) {
                return stopwatchChildEnabled(id);
            }
        });
        if (TOTEMS.enabled() && client.player != null && client.currentScreen == null && down
                && TOTEMS.settings().resetCountersKeybind.id().equals(value)) TOTEMS.resetCounters(message -> client.player.sendMessage(Text.literal(message), false));
    }
    public static boolean hasCustomLore(ItemStack stack) {
        var lore = stack.get(DataComponentTypes.LORE);
        return lore != null && !lore.lines().isEmpty();
    }
    public static SaturationModule.Item foodItem(ItemStack stack) {
        var component = stack.get(DataComponentTypes.FOOD);
        var food = component == null ? null : new SaturationModule.FoodComponent(
                new SaturationModule.FoodValues(component.nutrition(), component.saturation()), component.canAlwaysEat(), false);
        var consumable = stack.get(DataComponentTypes.CONSUMABLE);
        boolean harmful = consumable != null && consumable.onConsumeEffects().stream()
                .filter(effect -> effect instanceof net.minecraft.item.consume.ApplyEffectsConsumeEffect)
                .map(effect -> (net.minecraft.item.consume.ApplyEffectsConsumeEffect) effect)
                .flatMap(effect -> effect.effects().stream()).anyMatch(effect -> !effect.getEffectType().value().isBeneficial());
        return new SaturationModule.Item(stack.isEmpty(), hasCustomLore(stack), food, null, null, harmful);
    }
    public record FoodTooltipData(SaturationModule.Item item) implements net.minecraft.item.tooltip.TooltipData {}
    private static final class FoodTooltipComponent implements net.minecraft.client.gui.tooltip.TooltipComponent {
        private final SaturationModule.Tooltip tooltip;
        FoodTooltipComponent(FoodTooltipData data) {
            tooltip = SATURATION.tooltip(new dev.lunarmodules.api.HudCanvas() {
                public float textWidth(String text) { return MinecraftClient.getInstance().textRenderer.getWidth(text); }
                public float fontHeight() { return MinecraftClient.getInstance().textRenderer.fontHeight; }
                public void push(float x, float y, float scale) { throw new UnsupportedOperationException(); }
                public void pop() { throw new UnsupportedOperationException(); }
                public void fill(float x, float y, float width, float height, int argb) { throw new UnsupportedOperationException(); }
                public void text(String text, float x, float y, int argb, boolean shadow) { throw new UnsupportedOperationException(); }
            }, data.item(), VERSION, SATURATION_SERVICES);
        }
        public int getHeight(net.minecraft.client.font.TextRenderer font) { return tooltip == null ? 0 : tooltip.height(); }
        public int getWidth(net.minecraft.client.font.TextRenderer font) { return tooltip == null ? 0 : tooltip.width(); }
        public void drawItems(net.minecraft.client.font.TextRenderer font, int x, int y, int width, int height, DrawContext context) {
            if (tooltip == null) return;
            try (var canvas = new HudModuleCanvas(context)) {
                canvas.push(); canvas.translate(x, y, 0);
                SATURATION.renderTooltip(canvas, tooltip);
                canvas.pop();
            }
            HudEvidenceScenes.foodTooltipDrawn();
        }
    }
}
