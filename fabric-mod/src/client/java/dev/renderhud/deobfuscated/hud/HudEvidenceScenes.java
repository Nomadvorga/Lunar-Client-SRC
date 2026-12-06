package dev.renderhud.deobfuscated.hud;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.modules.itemcounter.ItemCounter;
import dev.lunarmodules.modules.keystrokes.Keystrokes;
import dev.lunarmodules.modules.potioneffects.PotionEffects;
import dev.lunarmodules.modules.stopwatch.StopwatchModule;
import dev.lunarmodules.modules.totemcounter.TotemCounterModule;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HorseScreen;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Only enabled by the evidence launcher. Receipts come from the normal native render callbacks. */
final class HudEvidenceScenes {
    private static final Map<String, Object> FRAMES = new HashMap<>();
    private static long foodTooltipDraws;
    private HudEvidenceScenes() { }
    static void rendered(String id, Object result) {
        if (ModuleEvidence.enabled() && result != null) FRAMES.put(id, result);
    }
    static void foodTooltipDrawn() {
        if (ModuleEvidence.enabled()) foodTooltipDraws++;
    }
    static void install() {
        if (ModuleEvidence.enabled()) ModuleEvidence.register(HudEvidenceScenes::contribute);
    }
    private static void only(MinecraftClient client, String... ids) {
        if (client.player != null) client.player.closeHandledScreen();
        client.setScreen(null);
        client.options.hudHidden = false;
        var wanted = List.of(ids);
        for (var bridge : PortableModuleRegistry.instance().entries()) {
            boolean enabled = wanted.contains(bridge.id());
            if (bridge.enabled() != enabled) bridge.enabled(enabled);
        }
        FRAMES.clear();
    }
    private static void contribute(ModuleEvidence.Plan plan) {
        var client = MinecraftClient.getInstance();
        plan.scene("hud-potion-effects-live", List.of("potion-effects"), "server-seeded-effects",
                "Native speed and strength effects delivered by the integrated server; portable list, icons and durations",
                () -> {
                    only(client, "potion-effects");
                    AdditionalHudModules.potions().settings.x = 18;
                    AdditionalHudModules.potions().settings.y = 110;
                    EvidenceWorld.commands(client, List.of("effect clear @a", "effect give @a minecraft:speed 300 1", "effect give @a minecraft:strength 300 0"));
                }, () -> client.player.hasStatusEffect(StatusEffects.SPEED) && FRAMES.get("potion-effects") instanceof PotionEffects.RenderResult r && r.effects().size() >= 2,
                () -> {
                    var frame = (PotionEffects.RenderResult) FRAMES.get("potion-effects");
                    plan.assertThat("hud-potion-native-render", frame.visible() && frame.size().width() > 0 && frame.size().height() > 0,
                            "Normal HUD callback painted synchronized native effects, without editor preview");
                });
        plan.scene("hud-item-counter-live", List.of("item-counter"), "server-seeded-inventory",
                "Real player inventory contains 32 diamonds and 8 pearls; source counter children and grouped icons",
                () -> {
                    only(client, "item-counter");
                    var module = AdditionalHudModules.itemCounter();
                    module.settings.itemCounterGrouped = true;
                    module.settings.placement.x = 18; module.settings.placement.y = 110;
                    module.select("minecraft:diamond", true); module.select("minecraft:ender_pearl", true);
                    module.children().get("minecraft:diamond").setEnabled(true);
                    module.children().get("minecraft:ender_pearl").setEnabled(true);
                    module.onInventoryChanged();
                    EvidenceWorld.commands(client, List.of("item replace entity @a inventory.0 with minecraft:diamond 32", "item replace entity @a hotbar.3 with minecraft:ender_pearl 8"));
                }, () -> FRAMES.containsKey("item-counter") && AdditionalHudModules.itemCounter().children().get("minecraft:diamond").count() == 32,
                () -> {
                    var module = AdditionalHudModules.itemCounter();
                    plan.assertThat("hud-counter-native-stack-counts", module.children().get("minecraft:ender_pearl").count() == 8,
                            "Source matchers counted real synchronized native stacks");
                    plan.assertThat("hud-counter-rendered", ((ItemCounter.RenderResult) FRAMES.get("item-counter")).visible(), "Grouped painter executed in the normal HUD callback");
                });
        plan.scene("hud-saturation-live", List.of("saturation"), "server-seeded-food-and-native-player",
                "Held apple, native FOOD/CONSUMABLE components, hunger overlay and numeric saturation child",
                () -> {
                    only(client, "saturation");
                    AdditionalHudModules.saturation().settings().numberHud.enabled = true;
                    client.player.getInventory().selectedSlot = 2;
                    EvidenceWorld.commands(client, List.of("item replace entity @a hotbar.2 with minecraft:apple 16", "effect give @a minecraft:hunger 5 10"));
                }, () -> client.player.getMainHandStack().isOf(Items.APPLE) && FRAMES.containsKey("saturation"),
                () -> plan.assertThat("hud-saturation-native-components", AdditionalHudModules.foodItem(client.player.getMainHandStack()).food().values().hunger() == 4,
                        "Real apple component feeds the portable hunger/saturation renderer"));
        final long[] foodTooltipBaseline = new long[1];
        plan.scene("hud-food-native-tooltip", List.of("saturation"), "native-tooltip-screen-over-real-inventory-stack",
                "Native item tooltip for the synchronized held apple includes the saturation TooltipComponent; evidence-only screen",
                () -> {
                    foodTooltipBaseline[0] = foodTooltipDraws;
                    client.setScreen(new Screen(Text.literal("Evidence: native food tooltip")) {
                        @Override public boolean shouldPause() { return false; }
                        @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
                            super.render(context, mouseX, mouseY, delta);
                            context.drawTextWithShadow(textRenderer, Text.literal("Native tooltip — real held apple"), 20, 20, -1);
                            context.drawItemTooltip(textRenderer, client.player.getMainHandStack(), width / 2, height / 2);
                        }
                    });
                }, () -> client.currentScreen != null && client.player.getMainHandStack().isOf(Items.APPLE)
                        && foodTooltipDraws > foodTooltipBaseline[0], () -> {
                    plan.assertThat("hud-food-tooltip-real-stack", client.player.getMainHandStack().getTooltipData().orElse(null) instanceof AdditionalHudModules.FoodTooltipData,
                            "ItemStack hook supplied food data for the native TooltipComponent pipeline");
                    plan.assertThat("hud-food-tooltip-native-painter", foodTooltipDraws > foodTooltipBaseline[0],
                            "Native TooltipComponent.drawItems completed the portable painter after scene entry: baseline="
                                    + foodTooltipBaseline[0] + ", completed=" + foodTooltipDraws);
                });
        plan.scene("hud-totem-inventory-live", List.of("totem-counter"), "server-seeded-totems",
                "Real main inventory and offhand totems feed the source HUD count",
                () -> {
                    only(client, "totem-counter");
                    AdditionalHudModules.totems().hudSettings().totemHudType = TotemCounterModule.HudType.COUNT;
                    EvidenceWorld.commands(client, List.of("effect clear @a", "item replace entity @a inventory.4 with minecraft:totem_of_undying", "item replace entity @a weapon.offhand with minecraft:totem_of_undying"));
                }, () -> client.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) && FRAMES.containsKey("totem-counter"),
                () -> plan.assertThat("hud-totem-count-rendered", FRAMES.get("totem-counter") != null && client.player.getInventory().getStack(13).isOf(Items.TOTEM_OF_UNDYING),
                        "Inventory and offhand arrived through native synchronization and were painted by the source HUD"));
        plan.scene("hud-totem-pop-native-status", List.of("totem-counter"), "server-damage-and-entity-status",
                "Server lethal damage consumes an actual offhand totem; entity status 35 increments the source pop counter",
                () -> {
                    FRAMES.clear();
                    AdditionalHudModules.totems().resetCounters(message -> { });
                    AdditionalHudModules.totems().hudSettings().totemHudType = TotemCounterModule.HudType.POPS;
                    EvidenceWorld.commands(client, List.of("execute as @a run damage @s 100 minecraft:generic"));
                }, () -> AdditionalHudModules.totems().pops(client.player.getUuid()) == 1 && FRAMES.containsKey("totem-counter"),
                () -> plan.assertThat("hud-totem-status-hook", client.player.isAlive() && client.player.getOffHandStack().isEmpty(),
                        "Native server damage consumed the totem and the status mixin updated the recovered counter"));
        final dev.lunarmodules.modules.stopwatch.Timer[] timer = new dev.lunarmodules.modules.stopwatch.Timer[1];
        final dev.lunarmodules.modules.stopwatch.RunningStopwatch[] stopwatch = new dev.lunarmodules.modules.stopwatch.RunningStopwatch[1];
        plan.scene("hud-stopwatch-native-key", List.of("stopwatch"), "native-keyboard-callback-local-fixture",
                "Native Keyboard.onKey drives source timer and stopwatch bindings; elapsed and countdown HUD children",
                () -> {
                    only(client, "stopwatch");
                    var module = AdditionalHudModules.stopwatch();
                    module.reset();
                    timer[0] = module.addTimer(System.currentTimeMillis());
                    stopwatch[0] = module.addStopwatch(System.currentTimeMillis() + 1);
                    timer[0].settings().hud.x = -110; timer[0].settings().hud.y = 110;
                    stopwatch[0].settings().hud.x = -30; stopwatch[0].settings().hud.y = 110;
                    timer[0].settings().startStopTimerKey = new StopwatchModule.KeyBind("key.keyboard.f6", false, false, false);
                    stopwatch[0].settings().stopwatchKeybind = new StopwatchModule.KeyBind("key.keyboard.f6", false, false, false);
                    client.keyboard.onKey(client.getWindow().getHandle(), GLFW.GLFW_KEY_F6, 0, GLFW.GLFW_PRESS, 0);
                    client.keyboard.onKey(client.getWindow().getHandle(), GLFW.GLFW_KEY_F6, 0, GLFW.GLFW_RELEASE, 0);
                }, () -> timer[0].running() && stopwatch[0].running() && FRAMES.containsKey("stopwatch"),
                () -> plan.assertThat("hud-stopwatch-key-render", stopwatch[0].elapsed(System.currentTimeMillis()) > 0 && ((List<?>) FRAMES.get("stopwatch")).size() == 2,
                        "Native keyboard hook started both children and normal HUD renderer produced both layouts"));
        plan.scene("hud-keystrokes-native-bindings", List.of("keystrokes"), "native-idle-input-and-source-layout",
                "Actual rebound key names and physical GLFW input; idle grouped movement, mouse and space children",
                () -> {
                    only(client, "keystrokes");
                    var settings = KeystrokesBridge.instance().module().settings;
                    settings.x = 18; settings.y = 110; settings.position = Anchor.TOP_LEFT;
                    settings.leftCPS = true; settings.rightCPS = true;
                }, () -> FRAMES.containsKey("keystrokes"),
                () -> {
                    var frame = (Keystrokes.Layout) FRAMES.get("keystrokes");
                    plan.assertThat("hud-keystrokes-native-layout", frame.boxes().size() >= 7 && frame.width() > 0 && frame.height() > 0,
                            "Normal native render path produced movement, mouse and space boxes");
                    plan.assertThat("hud-keystrokes-rebound-key", KeystrokesBridge.instance().binding(Keystrokes.Key.W).physicalKey().equals(client.options.forwardKey.getBoundKeyTranslationKey()),
                            "Source key binding reads the actual Minecraft option");
                });
        plan.scene("hud-pack-display-live", List.of("pack-display"), "native-enabled-resource-packs",
                "Actual enabled resource-pack profile name, native description and thumbnail through the source painter",
                () -> {
                    only(client, "pack-display");
                    AdditionalHudModules.packDisplay().settings().packDescription = true;
                    AdditionalHudModules.packDisplay().settings().hud.x = -18;
                    AdditionalHudModules.packDisplay().settings().hud.y = 110;
                }, () -> FRAMES.containsKey("pack-display") && AdditionalHudModules.packDisplay().selected() != null,
                () -> plan.assertThat("hud-pack-selected-native", !client.getResourcePackManager().getEnabledProfiles().isEmpty(),
                        "Portable PackDisplay consumed actual enabled native profiles"));
        plan.scene("hud-horse-native-inventory", List.of("horse-stats"), "server-seeded-tame-horse",
                "Real server horse attributes and normal HorseScreen; native tail hook paints recovered stats",
                () -> {
                    only(client, "horse-stats");
                    EvidenceWorld.commands(client, List.of("effect clear @a", "summon minecraft:horse 1 64 1 {Tame:1b,NoAI:1b,Tags:[\"hud_evidence_horse\"]}",
                            "execute as @a run ride @s mount @e[type=minecraft:horse,tag=hud_evidence_horse,limit=1]"));
                }, () -> {
                    if (client.currentScreen instanceof HorseScreen) return FRAMES.containsKey("horse-stats");
                    if (client.player.hasVehicle()) client.player.openRidingInventory();
                    return false;
                }, () -> plan.assertThat("hud-horse-native-hook-render", client.currentScreen instanceof HorseScreen && FRAMES.get("horse-stats") != null,
                        "Server-backed horse inventory opened normally and source stats renderer executed"));
        plan.scene("hud-fixture-cleanup", List.of(), "local-fixture-cleanup", "Close horse screen, dismount and clear temporary effects",
                () -> {
                    only(client);
                    EvidenceWorld.commands(client, List.of("execute as @a run ride @s dismount", "kill @e[tag=hud_evidence_horse]", "effect clear @a", "effect give @a minecraft:instant_health 1 10"));
                }, () -> !client.player.hasVehicle() && client.currentScreen == null,
                () -> plan.assertThat("hud-fixture-cleaned", client.player.isAlive(), "Dedicated evidence world remains playable after HUD scenes"));
    }
}
