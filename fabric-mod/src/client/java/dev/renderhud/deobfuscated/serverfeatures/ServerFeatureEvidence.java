package dev.renderhud.deobfuscated.serverfeatures;

import com.google.gson.JsonObject;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.modules.hypixelbedwars.Hud;
import dev.lunarmodules.modules.hypixelbedwars.Resources;
import dev.lunarmodules.modules.hypixelmod.HypixelMod;
import dev.lunarmodules.modules.pvpinfo.PvpStatistics;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

/** Offline contributor: actual native attack/health behavior, honest external-provider blockers. */
final class ServerFeatureEvidence {
    private ServerFeatureEvidence() {}
    static void install() { if (ModuleEvidence.enabled()) ModuleEvidence.register(ServerFeatureEvidence::contribute); }
    private static void contribute(ModuleEvidence.Plan plan) {
        var client = MinecraftClient.getInstance();
        var pvp = ServerFeatureModules.pvp;
        List<JsonObject> childSettings = new ArrayList<>();
        List<Boolean> childEnabled = new ArrayList<>();
        boolean[] originalEnabled = {false}; float[] pitch = {0}; float[] baseline = {0};
        plan.scene("800-serverfeatures-local-pvp-hud", List.of("pvp-info"), "native-local-statistics",
                "Actual local PvP HUD; child panels deliberately expanded and positioned by evidence fixture", () -> {
                    originalEnabled[0] = pvp.enabled(); pitch[0] = client.player.getPitch(); pvp.enabled(true);
                    int index = 0;
                    for (var bridge : pvp.children()) { childSettings.add(bridge.save()); childEnabled.add(bridge.enabled()); }
                    for (var child : pvp.module.children()) {
                        child.position.enabled = true; child.settings.minimizeStats = false;
                        child.position.anchor = Anchor.TOP_LEFT; child.position.x = 10; child.position.y = 15 + 80 * index++;
                    }
                    client.setScreen(null);
                    pvp.lastRenderedChildren = 0;
                }, () -> client.currentScreen == null && pvp.lastRenderedChildren == 3,
                () -> plan.assertThat("local-pvp-three-native-panels", pvp.lastRenderedChildren == 3, "Accepted child renderers reached the real native canvas"));
        plan.scene("810-serverfeatures-local-pvp-miss", List.of("pvp-info"), "injected-native-attack-input",
                "Harness points the real player into the sky and presses the actual attack key; server acceptance is not inferred", () -> {
                    baseline[0] = pvp.statistics.session().value(PvpStatistics.Metric.MELEE_ACCURACY).failures();
                    client.player.setPitch(-89); client.options.attackKey.setPressed(true);
                    KeyBinding.onKeyPressed(InputUtil.fromTranslationKey(client.options.attackKey.getBoundKeyTranslationKey()));
                }, () -> pvp.statistics.session().value(PvpStatistics.Metric.MELEE_ACCURACY).failures() > baseline[0], () -> {
                    client.options.attackKey.setPressed(false);
                    plan.assertThat("local-pvp-native-miss-recorded", pvp.statistics.session().value(PvpStatistics.Metric.MELEE_ACCURACY).failures() > baseline[0],
                            "Minecraft doAttack swing hook updated session accuracy; no direct stat injection");
                });
        plan.scene("815-serverfeatures-health-baseline", List.of("pvp-info"), "server-seeded-health-fixture",
                "Synchronize full health before the real damage fixture", () -> {
                    client.options.attackKey.setPressed(false);
                    client.player.setPitch(pitch[0]);
                    var server = client.getServer(); var id = client.player.getUuid();
                    server.execute(() -> {
                        var player = server.getPlayerManager().getPlayer(id);
                        if (player != null) player.setHealth(player.getMaxHealth());
                    });
                }, () -> client.player.getHealth() >= client.player.getMaxHealth(), () -> {});
        plan.scene("820-serverfeatures-local-pvp-health", List.of("pvp-info"), "server-seeded-damage-fixture",
                "Integrated server deliberately damages the real survival player; native health synchronization updates local statistics", () -> {
                    client.player.setPitch(pitch[0]);
                    baseline[0] = pvp.statistics.session().value(PvpStatistics.Metric.LOST_HEALTH).get();
                    var id = client.player.getUuid();
                    client.getServer().execute(() -> {
                        var player = client.getServer().getPlayerManager().getPlayer(id);
                        if (player == null) throw new IllegalStateException("Missing real PvP evidence player");
                        float before = player.getHealth();
                        boolean accepted = player.damage(player.getServerWorld(), player.getDamageSources().generic(), 2);
                        System.out.println("MODULE_EVIDENCE_PVP_DAMAGE accepted=" + accepted + " before=" + before
                                + " after=" + player.getHealth() + " absorption=" + player.getAbsorptionAmount()
                                + " regen=" + player.timeUntilRegen);
                    });
                }, () -> pvp.statistics.session().value(PvpStatistics.Metric.LOST_HEALTH).get() > baseline[0],
                () -> plan.assertThat("local-pvp-authoritative-health-recorded", pvp.statistics.session().value(PvpStatistics.Metric.LOST_HEALTH).get() > baseline[0],
                        "Actual server damage arrived through ClientPlayerEntity.updateHealth"));
        Text[] translated = {Text.translatable("block.minecraft.stone"), Text.translatable("block.minecraft.dirt")};
        plan.scene("830-serverfeatures-native-style-fixture", List.of("team-view"), "native-component-fixture",
                "Generated native text validates complete Style identity and translation payloads; no remote team data is seeded", () -> {
                    var first = ServerText.team(translated[0]); var second = ServerText.team(translated[1]);
                    client.setScreen(new FixtureScreen("Team View native text fixture", List.of(
                            Text.literal("Generated labels; remote membership and world markers are unavailable."),
                            Text.literal("Same RGB, normal").styled(style -> style.withColor(0x55ff55)),
                            Text.literal("Same RGB, bold").styled(style -> style.withColor(0x55ff55).withBold(true)),
                            ServerText.nativeText(first), ServerText.nativeText(second)), context -> {}));
                }, () -> client.currentScreen instanceof FixtureScreen, () -> {
                    var plain = ServerText.team(Text.literal("A").setStyle(Style.EMPTY.withColor(0x55ff55)));
                    var bold = ServerText.team(Text.literal("B").setStyle(Style.EMPTY.withColor(0x55ff55).withBold(true)));
                    var same = ServerText.team(Text.literal("C").setStyle(Style.EMPTY.withColor(0x55ff55)));
                    plan.assertThat("team-view-native-style-identity", plain.color().equals(bold.color())
                            && !plain.styleIdentity().equals(bold.styleIdentity()) && plain.styleIdentity().equals(same.styleIdentity()),
                             "Equal RGB with different bold state remains unequal; full native Style values are retained");
                    var first = ServerText.team(translated[0]); var second = ServerText.team(translated[1]);
                    plan.assertThat("team-view-native-translation-payload", ServerText.nativeText(first).getContent().equals(translated[0].getContent())
                                    && ServerText.nativeText(second).getContent().equals(translated[1].getContent()),
                            "Structurally equal portable snapshots retain their distinct original translation payloads");
                    plan.assertThat("serverfeatures-local-location-absent", ServerFeatureModules.location() == null && !ServerFeatureModules.bedwars.module.bedwars,
                            "Vanilla integrated-server data is not promoted to Hypixel/Apollo location");
                    plan.assertThat("serverfeatures-smoke-dispatch-blocked", ServerFeatureModules.smoke(), "Command and request execution paths reject evidence launches");
                });
        Text[] transformed = new Text[1];
        plan.scene("832-serverfeatures-hypixel-components", List.of("hypixel-mod"), "generated-native-component-policy-fixture",
                "Generated party text goes directly through the accepted source policy and native text backend; no live Hypixel event is claimed", () -> {
                    var module = ServerFeatureModules.hypixel.module;
                    var saved = PortableSettings.save(module.settings);
                    try {
                        PortableSettings.load(module.settings, PortableSettings.save(new HypixelMod.Settings()));
                        module.settings.shortChannelNames = true;
                        var input = Text.literal("Party > ").styled(style -> style.withColor(0x55ff55))
                                .append(Text.literal("Fixture member").styled(style -> style.withItalic(true)));
                        var event = new HypixelMod.ChatEvent(input, input.getString(), false);
                        module.chat(event, System.currentTimeMillis(), false);
                        transformed[0] = (Text)event.component;
                        client.setScreen(new FixtureScreen("Hypixel component policy fixture", List.of(
                                Text.literal("Generated input; source chat policy is invoked without a live Hypixel connection."),
                                Text.literal("Before: ").append(input), Text.literal("After: ").append(transformed[0])), context -> {}));
                    } finally { PortableSettings.load(module.settings, saved); }
                }, () -> transformed[0] != null && client.currentScreen instanceof FixtureScreen, () -> {
                    plan.assertThat("hypixel-native-short-channel", transformed[0].getString().equals("P > Fixture member"), "Accepted component transformer shortened the generated channel label");
                    plan.assertThat("hypixel-native-style-retained", transformed[0].getStyle().getColor().getRgb() == 0x55ff55
                            && transformed[0].getSiblings().getFirst().getStyle().isItalic(), "Native root color and sibling italic Style survived the transform");
                });
        int[][] resourceCounts = new int[2][];
        plan.scene("834-serverfeatures-bedwars-resource-fixture", List.of("hypixel-bedwars"), "live-inventory-source-scanner-fixture",
                "Accepted resource scanner reads actual synchronized inventory; fixture draws source lines with the native canvas while the live Hypixel gate remains closed", () -> {
                    var resources = ServerFeatureModules.bedwars.module.resources;
                    var inventory = ServerFeatureModules.bedwars.inventory();
                    int[] saved = resources.inventory.clone(), chest = resources.enderChest.clone(); boolean active = resources.active;
                    List<Hud.Line> lines;
                    try {
                        resources.active = true; resources.scan(inventory); resourceCounts[0] = resources.inventory.clone();
                        lines = resources.lines(false);
                    } finally {
                        resources.active = active; System.arraycopy(saved, 0, resources.inventory, 0, saved.length);
                        System.arraycopy(chest, 0, resources.enderChest, 0, chest.length);
                    }
                    resourceCounts[1] = new int[4];
                    var items = List.of("iron_ingot", "gold_ingot", "diamond", "emerald");
                    for (var stack : inventory.main()) { int slot = items.indexOf(stack.item()); if (slot >= 0) resourceCounts[1][slot] += stack.size(); }
                    var options = new Resources.Settings(); var position = new Hud.Position(12, 92, Anchor.TOP_LEFT);
                    client.setScreen(new FixtureScreen("Bedwars resource scanner fixture", List.of(
                            Text.literal("Counts use the real local inventory. Source scanner activation is deliberate fixture input."),
                            Text.literal("Live location and Bedwars gates remain absent; this is partial behavior evidence.")), context -> {
                        try (var canvas = new ServerHudCanvas(context)) { Hud.composite(canvas, options, position, lines, context.getScaledWindowWidth(), context.getScaledWindowHeight()); }
                    }));
                }, () -> resourceCounts[0] != null && client.currentScreen instanceof FixtureScreen, () -> {
                    plan.assertThat("bedwars-real-inventory-source-counts", java.util.Arrays.equals(resourceCounts[0], resourceCounts[1]), "Source scanner counts match independently summed synchronized main inventory");
                    plan.assertThat("bedwars-local-native-gates-closed", !ServerFeatureModules.hideFood() && !ServerFeatureModules.hideArmor()
                            && !ServerFeatureModules.hardcoreHearts() && ServerFeatureModules.location() == null, "Fixture did not fabricate a live Hypixel location or alter vanilla HUD gates");
                });
        plan.scene("840-serverfeatures-restore-pvp", List.of(), "fixture-cleanup", "Restore PvP panel settings after evidence", () -> {
            int index = 0;
            for (var bridge : pvp.children()) { if (index < childSettings.size()) { bridge.load(childSettings.get(index)); bridge.enabled(childEnabled.get(index)); } index++; }
            pvp.enabled(originalEnabled[0]); client.player.setPitch(pitch[0]); client.options.attackKey.setPressed(false);
            client.setScreen(null);
        }, () -> true, () -> {});
        plan.blocked("team-view", "real provider/world marker evidence", "Offline fixture has no Hypixel location, Apollo teams or remote positions; native Style fixture is partial evidence only");
        plan.blocked("hypixel-mod", "live Hypixel protocols", "No live server, level service or party service is provisioned; level-head lines need the shared nametag host; smoke sends no commands/uploads");
        plan.blocked("hypixel-bedwars", "live Bedwars behavior and legacy model hooks", "No real Bedwars location/timer server or metadata; legacy bed/wool bake geometry and height-limit wool darkening are unavailable");
        plan.blocked("pvp-info", "full metric coverage", "Native miss and health scenes do not exercise confirmed player combos, all consumables or arrow outcomes; w-tap/rod/pearl-distance inputs remain unavailable");
    }

    /** Native fixture page, deliberately labeled and never presented as a live server screen. */
    private static final class FixtureScreen extends Screen {
        private final List<Text> lines;
        private final java.util.function.Consumer<DrawContext> painter;
        private FixtureScreen(String title, List<Text> lines, java.util.function.Consumer<DrawContext> painter) {
            super(Text.literal(title)); this.lines = lines; this.painter = painter;
        }
        @Override public boolean shouldPause() { return false; }
        // render() supplies the backdrop; skip the late vanilla blur and darkening.
        @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

        @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
            context.fill(0, 0, width, height, 0xdd101820);
            context.drawTextWithShadow(textRenderer, title, 12, 12, 0xffffffff);
            int y = 30;
            for (var line : lines) { context.drawTextWithShadow(textRenderer, line, 12, y, 0xffffffff); y += 14; }
            painter.accept(context); super.render(context, mouseX, mouseY, delta);
        }
    }
}
