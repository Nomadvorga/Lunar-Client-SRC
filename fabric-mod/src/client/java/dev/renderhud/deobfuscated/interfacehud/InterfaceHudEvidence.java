package dev.renderhud.deobfuscated.interfacehud;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.bossbar.Bossbar;
import dev.lunarmodules.modules.nametag.Nametag;
import dev.lunarmodules.modules.scoreboard.Scoreboard;
import dev.lunarmodules.modules.tab.Tab;
import dev.lunarmodules.modules.tiertagger.TierData;
import dev.lunarmodules.modules.tiertagger.TierTagger;
import dev.lunarmodules.modules.titles.TitlesModule;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.interfacehud.mixin.BossBarHudAccess;
import dev.renderhud.deobfuscated.interfacehud.mixin.InGameHudAccess;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/** Opt-in fixtures and observations of actual native paint callbacks. Never supplies framebuffer pixels. */
final class InterfaceHudEvidence {
    private static final boolean ACTIVE = ModuleEvidence.enabled();
    private static long bossbarFrames, scoreboardFrames, titleFrames, tabFrames, cowPasses, cowCancellations, playerPasses;
    private static boolean cowShadow;
    private static boolean tabOwnGreen;
    private static boolean tierSelfLabelFixture;
    private static long selfLabelAdmissions;
    private static String scoreboardTitle = "";
    private static int scoreboardRows;
    private static UUID cowId;
    private static InterfaceNameHooks.Lines playerLines;
    private InterfaceHudEvidence() {}
    static void install() {
        if (!ACTIVE) return;
        ModuleEvidence.register(InterfaceHudEvidence::contribute);
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> tierSelfLabelFixture = false);
    }
    static boolean admitSelfLabel(Entity entity) {
        if (!ACTIVE || !ModuleEvidence.enabled() || !tierSelfLabelFixture) return false;
        var client = MinecraftClient.getInstance(); var camera = client.gameRenderer.getCamera();
        if (client.player == null || entity != client.player || client.getCameraEntity() != client.player
                || client.options.getPerspective().isFirstPerson() || !camera.isThirdPerson() || camera.getFocusedEntity() != client.player
                || !MinecraftClient.isHudEnabled() || entity.isInvisibleTo(client.player) || entity.hasPassengers()) return false;
        selfLabelAdmissions++;
        return true;
    }
    static void bossbarPainted() { if (ACTIVE) bossbarFrames++; }
    static void scoreboardPainted(Scoreboard.Layout layout) {
        if (ACTIVE) { scoreboardFrames++; scoreboardTitle = layout.objective().displayName().plainText(); scoreboardRows = layout.rows().size(); }
    }
    static void titlePainted() { if (ACTIVE) titleFrames++; }
    static void tabPainted() { if (ACTIVE) tabFrames++; }
    static void tabNamePainted(Text text) {
        if (ACTIVE && MinecraftClient.getInstance().player != null)
            tabOwnGreen |= coloredName(text, MinecraftClient.getInstance().player.getGameProfile().getName(), 0x55ff55);
    }
    private static boolean coloredName(Text text, String name, int rgb) {
        return text.getStyle().getColor() != null && text.getStyle().getColor().getRgb() == rgb && text.copyContentOnly().getString().contains(name)
                || text.getSiblings().stream().anyMatch(child -> coloredName(child, name, rgb));
    }
    static void labelCancelled(Entity entity) { if (ACTIVE && entity instanceof CowEntity && entity.getUuid().equals(cowId)) cowCancellations++; }
    static void labelDrawn(Entity entity, InterfaceNameHooks.Lines lines, boolean shadow) {
        if (!ACTIVE) return;
        if (entity instanceof CowEntity && entity.getUuid().equals(cowId)) { cowPasses++; cowShadow = shadow; }
        if (entity instanceof PlayerEntity && entity == MinecraftClient.getInstance().player) {
            playerPasses++; playerLines = lines;
        }
    }
    private static final class Fixture {
        CompletableFuture<Void> commands = CompletableFuture.completedFuture(null);
        long baseline;
        final Map<ModuleBridge, JsonObject> before = new IdentityHashMap<>();
        Perspective perspective;
        Entity camera;
        boolean hudHidden;
        NametagBridge.Visibility visibility;
        TierTaggerBridge.LocalFiles tierFiles;
        final UUID labelCow = UUID.randomUUID();
        final String bossId = "renderhud:interface_" + UUID.randomUUID().toString().substring(0, 8);
        void prepare(MinecraftClient client) {
            tierSelfLabelFixture = false;
            if (before.isEmpty()) {
                for (var bridge : List.of(InterfaceHudModules.bossbar(), InterfaceHudModules.scoreboard(), InterfaceHudModules.tab(), InterfaceHudModules.titles(), InterfaceHudModules.nametag(), InterfaceHudModules.tiers())) before.put(bridge, bridge.save());
                perspective = client.options.getPerspective(); camera = client.getCameraEntity(); hudHidden = client.options.hudHidden;
                visibility = InterfaceHudModules.nametag().visibility(); tierFiles = InterfaceHudModules.tiers().localFiles();
                cowId = labelCow;
                InterfaceHudModules.tiers().enabled(false); // Synthetic key dispatch must not activate a user's Tier cycling binding.
            }
            client.setScreen(null); client.options.hudHidden = false; client.setCameraEntity(client.player);
            client.options.setPerspective(Perspective.FIRST_PERSON); client.player.setYaw(0); client.player.setPitch(-6);
        }
        boolean synchronizedState() { if (!commands.isDone()) return false; commands.join(); return true; }
        void commands(MinecraftClient client, List<String> values) {
            var batch = new ArrayList<String>(); batch.add("tp @a 0.5 64 0.5 0 -6"); batch.addAll(values);
            commands = EvidenceWorld.commands(client, batch);
        }
    }
    private static List<CowEntity> cows(MinecraftClient client, UUID id) {
        return client.world.getEntitiesByClass(CowEntity.class, client.player.getBoundingBox().expand(24), entity -> entity.getUuid().equals(id));
    }
    private static String nbtUuid(UUID id) {
        return "[I;" + (int)(id.getMostSignificantBits() >> 32) + "," + (int)id.getMostSignificantBits() + "," + (int)(id.getLeastSignificantBits() >> 32) + "," + (int)id.getLeastSignificantBits() + "]";
    }
    private static boolean separateTier(MinecraftClient client) {
        if (playerLines == null || playerLines.values().size() < 2) return false;
        var lines = playerLines.values();
        return lines.get(playerLines.mainIndex()).getString().contains(client.player.getGameProfile().getName())
                && java.util.stream.IntStream.range(playerLines.mainIndex() + 1, lines.size()).anyMatch(i -> lines.get(i).getString().equals("HT3 EU"));
    }
    private static boolean bossSynchronized(MinecraftClient client) {
        return ((BossBarHudAccess)client.inGameHud.getBossBarHud()).interfacehud$bosses().values().stream().anyMatch(boss ->
                boss.getName().getString().equals("Synthetic boss event · Interface HUD") && boss.getColor() == BossBar.Color.PURPLE
                        && boss.getStyle() == BossBar.Style.NOTCHED_10 && Math.abs(boss.getPercent() - .65f) < .01f);
    }
    private static void contribute(ModuleEvidence.Plan plan) {
        var client = MinecraftClient.getInstance(); var fixture = new Fixture();
        plan.scene("600-interface-bossbar", List.of("bossbar"), "integrated-server-boss-event-synthetic-fixture",
                "Server command creates a real purple notched bossbar at 65%; native packet sync and source painter, not an editor sample",
                () -> {
                    fixture.prepare(client); var bridge = InterfaceHudModules.bossbar(); bridge.load(PortableSettings.save(new Bossbar.Settings(28)));
                    fixture.baseline = bossbarFrames;
                    fixture.commands(client, List.of("bossbar add " + fixture.bossId + " {\"text\":\"Synthetic boss event · Interface HUD\",\"color\":\"light_purple\"}",
                            "bossbar set " + fixture.bossId + " color purple", "bossbar set " + fixture.bossId + " style notched_10", "bossbar set " + fixture.bossId + " max 100",
                            "bossbar set " + fixture.bossId + " value 65", "bossbar set " + fixture.bossId + " players @a"));
                }, () -> fixture.synchronizedState() && bossbarFrames > fixture.baseline && bossSynchronized(client),
                () -> plan.assertThat("interface-bossbar-native-paint", bossbarFrames > fixture.baseline && bossSynchronized(client), "Actual BossBarHud callback painted the synchronized purple notched native boss at 65%"));
        plan.scene("610-interface-scoreboard", List.of("scoreboard"), "integrated-server-scoreboard-synthetic-fixture",
                "Server objective with three real scores and rich display name is synchronized and painted by the accepted source policy",
                () -> {
                    fixture.prepare(client); InterfaceHudModules.scoreboard().load(PortableSettings.save(new Scoreboard.Settings()));
                    fixture.baseline = scoreboardFrames;
                    fixture.commands(client, List.of("scoreboard objectives add rh_iface dummy {\"text\":\"Synthetic Interface scores\",\"color\":\"aqua\",\"bold\":true}",
                            "scoreboard players set Evidence_A rh_iface 17", "scoreboard players set Evidence_B rh_iface 9", "scoreboard players set Evidence_C rh_iface 3", "scoreboard objectives setdisplay sidebar rh_iface"));
                }, () -> fixture.synchronizedState() && scoreboardFrames > fixture.baseline && scoreboardTitle.equals("Synthetic Interface scores") && scoreboardRows == 3,
                () -> {
                    var board = client.world.getScoreboard(); var objective = board.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
                    plan.assertThat("interface-scoreboard-native-three-scores", objective != null && objective.getName().equals("rh_iface") && board.getScoreboardEntries(objective).size() == 3 && scoreboardFrames > fixture.baseline && scoreboardRows == 3,
                            "Native client board contains the three server scores and the portable painter rendered this objective in native sidebar callback");
                });
        plan.scene("620-interface-titles", List.of("titles"), "integrated-server-title-packets-synthetic-fixture",
                "Actual title/subtitle packets with native 0/600/0 tick state; source subtitle-first painter consumes the synchronized GUI",
                () -> {
                    fixture.prepare(client); InterfaceHudModules.titles().load(PortableSettings.save(new TitlesModule.Settings()));
                    fixture.baseline = titleFrames;
                    fixture.commands(client, List.of("title @a times 0 600 0", "title @a subtitle {\"text\":\"Real packet state · synthetic fixture\",\"color\":\"yellow\"}",
                            "title @a title {\"text\":\"Interface HUD\",\"color\":\"aqua\",\"bold\":true}"));
                }, () -> fixture.synchronizedState() && titleFrames > fixture.baseline && ((InGameHudAccess)client.inGameHud).interfacehud$titleTimer() > 0,
                () -> plan.assertThat("interface-title-native-gui-paint", titleFrames > fixture.baseline && ((InGameHudAccess)client.inGameHud).interfacehud$title().getString().equals("Interface HUD"), "Real InGameHud title/timer state reached the source painter"));
        plan.scene("630-interface-tab", List.of("tab"), "integrated-server-list-objective-with-synthetic-key-input",
                "Real listed player, server list scores and vanilla list layout; source key dispatch is explicitly injected and own-name highlighting is active",
                () -> {
                    fixture.prepare(client); InterfaceHudModules.tab().load(PortableSettings.save(new Tab.Settings()));
                    var settings = (Tab.Settings)InterfaceHudModules.tab().settings(); settings.tabKeybind = Tab.Key.KEY_TAB; settings.toggleKeyTab = false;
                    settings.highlightOwnName = true; settings.nameColor = 0xff55ff55; settings.hidePingIfOver500 = false;
                    InterfaceHudModules.tab().disconnected(); fixture.baseline = tabFrames; tabOwnGreen = false;
                    fixture.commands(client, List.of("title @a clear", "scoreboard objectives setdisplay list rh_iface", "scoreboard players set @a rh_iface 11"));
                    InterfaceNameHooks.key(client.getWindow().getHandle(), GLFW.GLFW_KEY_TAB, 0, GLFW.GLFW_PRESS, 0, false);
                }, () -> fixture.synchronizedState() && tabFrames > fixture.baseline && tabOwnGreen
                        && client.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.LIST) != null
                        && client.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.LIST).getName().equals("rh_iface"),
                () -> plan.assertThat("interface-tab-native-render", tabFrames > fixture.baseline && tabOwnGreen && client.getNetworkHandler().getListedPlayerListEntries().stream().anyMatch(entry -> entry.getProfile().getId().equals(client.player.getUuid())),
                        "Native PlayerListHud.render completed and its name draw received the actual local player's rich text highlighted green by the source setting"));
        plan.scene("640-interface-nametag-cow", List.of("nametag"), "integrated-server-named-cow-synthetic-fixture",
                "Server-spawned cow has native rich custom name; actual label font callbacks apply source shadow/opacity",
                () -> {
                    fixture.prepare(client); InterfaceHudModules.tab().disconnected(); InterfaceHudModules.nametag().load(PortableSettings.save(new NametagBridge.Options()));
                    InterfaceHudModules.nametag().evidenceVisibility(new NametagBridge.Visibility(false, false));
                    var settings = (NametagBridge.Options)InterfaceHudModules.nametag().settings(); settings.policy.nametagShadow = true; settings.policy.nametagBackgroundOpacity = .6f; InterfaceHudModules.nametag().changed();
                    fixture.baseline = cowPasses;
                    fixture.commands(client, List.of("summon minecraft:cow 0.5 64 4.5 {UUID:" + nbtUuid(fixture.labelCow) + ",NoAI:1b,Silent:1b,PersistenceRequired:1b,CustomName:'{\"text\":\"Synthetic rich cow\",\"color\":\"aqua\",\"bold\":true}',CustomNameVisible:1b}"));
                }, () -> fixture.synchronizedState() && cowPasses > fixture.baseline,
                () -> plan.assertThat("interface-nametag-native-label", cowPasses > fixture.baseline && cowShadow && cows(client, fixture.labelCow).stream().anyMatch(cow -> cow.getCustomName() != null && cow.getCustomName().getString().equals("Synthetic rich cow")),
                        "Real synchronized cow UUID/custom name reached native TextRenderer passes with the source shadow flag"));
        plan.scene("650-interface-nametag-hide", List.of("nametag"), "native-name-event-cancellation-on-server-cow",
                "Source visibility toggle cancels actual native label events for the real server cow",
                () -> {
                    fixture.prepare(client); fixture.baseline = cowCancellations;
                    var settings = (NametagBridge.Options)InterfaceHudModules.nametag().settings();
                    settings.policy.toggleNametagsKeybind = new Nametag.Keybind(GLFW.GLFW_KEY_F8, false, false, false);
                    InterfaceNameHooks.key(client.getWindow().getHandle(), GLFW.GLFW_KEY_F8, 0, GLFW.GLFW_PRESS, 0, false);
                }, () -> cowCancellations > fixture.baseline,
                () -> plan.assertThat("interface-nametag-source-cancel", cowCancellations > fixture.baseline, "HEAD cancellation was observed before native matrix/font work, not inferred from a settings toggle"));
        plan.blocked("tier-tagger", "production self-label visibility and live remote Tier profile coverage",
                "The Tier scene uses synthetic local provider data and an evidence-only local self-label admission. It verifies native world label/text painting, but ordinary production self-label rendering and live remote Tier profiles remain unproved.");
        plan.scene("660-interface-tier-local-profile", List.of("tier-tagger"), "explicitly-synthetic-local-provider-data-and-local-self-label-admission",
                "Synthetic local metadata/profile HT3 is read by source provider/cache. An evidence-only hasLabel admission exposes the real local player's native world label in third person; no production self-label visibility or online tier service claim",
                () -> {
                    fixture.prepare(client);
                    InterfaceHudModules.nametag().evidenceVisibility(new NametagBridge.Visibility(false, false));
                    var folder = FabricLoader.getInstance().getGameDir().resolve("module-evidence-fixtures/interfacehud-" + UUID.randomUUID());
                    var metadata = folder.resolve("offline/multiver/tier-tagger.json"); var profiles = folder.resolve("tier-data");
                    Files.createDirectories(metadata.getParent()); Files.createDirectories(profiles.resolve("MCTIERS_COM"));
                    Files.writeString(metadata, "{\"mctiers\":{\"gameModeData\":{\"evidence\":{\"icon\":\"E\",\"color\":\"#55FF55\"}},\"fallbackGameModes_com\":{\"evidence\":\"Synthetic Evidence\"},\"fallbackGameModes_io\":{\"evidence\":\"Synthetic Evidence\"}}}", StandardCharsets.UTF_8);
                    Files.writeString(folder.resolve("SYNTHETIC-FIXTURE.txt"), "Opt-in ModuleEvidence fixture. HT3 EU and the evidence game mode are synthetic local data. Local self-label admission is synthetic, limited to this scene and the real local player in third person. Native world label/text painting remains real. No production self-label visibility, online tier lookup or rank claim.\n", StandardCharsets.UTF_8);
                    var profile = new JsonObject(); profile.addProperty("name", client.player.getGameProfile().getName()); profile.addProperty("region", "EU"); profile.addProperty("overall", 42);
                    profile.addProperty("syntheticEvidenceFixture", true);
                    var ranking = new JsonObject(); ranking.addProperty("tier", 3); ranking.addProperty("pos", 0); var rankings = new JsonObject(); rankings.add("evidence", ranking); profile.add("rankings", rankings);
                    Files.writeString(profiles.resolve("MCTIERS_COM").resolve(client.player.getUuid() + ".json"), profile.toString(), StandardCharsets.UTF_8);
                    var bridge = InterfaceHudModules.tiers(); bridge.evidenceFiles(new TierTaggerBridge.LocalFiles(metadata, profiles));
                    var settings = PortableSettings.save(new TierTagger.Settings()); settings.addProperty("tierSource", TierData.Source.MCTIERS_COM.name()); settings.addProperty("gameMode", "evidence");
                    settings.addProperty("shownStatistic", TierTagger.Statistic.TIER.name()); settings.addProperty("showGmIcons", false); settings.addProperty("showRegion", true); settings.addProperty("separateNametag", true); settings.addProperty("enabled", true);
                    bridge.load(settings); fixture.baseline = playerPasses; playerLines = null; selfLabelAdmissions = 0;
                    fixture.commands(client, List.of("kill " + fixture.labelCow));
                    client.setCameraEntity(client.player); client.options.setPerspective(Perspective.THIRD_PERSON_FRONT);
                    tierSelfLabelFixture = true;
                }, () -> {
                    if (!fixture.synchronizedState()) return false;
                    return tierSelfLabelFixture && selfLabelAdmissions > 0 && playerPasses > fixture.baseline && separateTier(client);
                }, () -> plan.assertThat("interface-tier-local-data-native-label", tierSelfLabelFixture && selfLabelAdmissions > 0
                                && playerPasses > fixture.baseline && separateTier(client) && client.getCameraEntity() == client.player
                                && client.gameRenderer.getCamera().getFocusedEntity() == client.player && client.gameRenderer.getCamera().isThirdPerson(),
                        "Synthetic HT3 came from an explicitly written local provider payload through FetchCache/pump and was drawn as a separate rich native player label line. Evidence-only local self-label admission in third person; no production visibility or remote service claim"));
        plan.scene("670-interface-fixture-cleanup", List.of(), "interface-fixture-cleanup", "Restore adapter settings, camera and normal local Tier file roots; remove only fixtures in this dedicated world",
                () -> {
                    tierSelfLabelFixture = false;
                    client.setCameraEntity(fixture.camera == null ? client.player : fixture.camera); client.options.setPerspective(fixture.perspective);
                    client.options.hudHidden = fixture.hudHidden;
                    InterfaceHudModules.tab().disconnected(); InterfaceHudModules.tiers().evidenceFiles(fixture.tierFiles);
                    fixture.before.forEach(ModuleBridge::load);
                    InterfaceHudModules.nametag().evidenceVisibility(fixture.visibility);
                    fixture.commands = EvidenceWorld.commands(client, List.of("bossbar remove " + fixture.bossId, "scoreboard objectives remove rh_iface", "title @a clear", "kill " + fixture.labelCow));
                }, () -> fixture.synchronizedState() && cows(client, fixture.labelCow).isEmpty()
                        && !bossSynchronized(client) && client.world.getScoreboard().getNullableObjective("rh_iface") == null
                        && ((InGameHudAccess)client.inGameHud).interfacehud$titleTimer() == 0,
                () -> plan.assertThat("interface-fixture-restored", !tierSelfLabelFixture && client.getCameraEntity() == (fixture.camera == null ? client.player : fixture.camera)
                        && InterfaceHudModules.tiers().localFiles().equals(fixture.tierFiles) && InterfaceHudModules.nametag().visibility().equals(fixture.visibility),
                        "Normal settings, visibility and file roots restored; synthetic evidence payload files remain isolated and labelled"));
    }
}
