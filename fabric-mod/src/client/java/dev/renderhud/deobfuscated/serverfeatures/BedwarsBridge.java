package dev.renderhud.deobfuscated.serverfeatures;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lunarmodules.modules.hypixelbedwars.*;
import dev.lunarmodules.modules.hypixelmod.HypixelMod;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreHolder;

import java.util.*;

final class BedwarsBridge implements ModuleBridge {
    final HypixelBedwars module;
    private long lastScan, lastInterval;
    private long lastServerTime = Long.MIN_VALUE;
    private Object screen, player;
    HypixelBedwars.Title title;
    private final PriorityQueue<Scheduled> tasks = new PriorityQueue<>(Comparator.comparingLong(Scheduled::at));
    private record Scheduled(long at, Runnable run) {}
    BedwarsBridge() {
        module = new HypixelBedwars(new HypixelBedwars.Services() {
            public String read(String path) throws Exception { return ServerFeatureModules.data(path); }
            public java.util.concurrent.Executor loader() { return Runnable::run; }
            public void failure(String operation, Throwable error) { ServerFeatureModules.LOG.warn(operation, error); }
            public void submit(Runnable task) { MinecraftClient.getInstance().execute(task); }
            public void reloadChunks() { var client = MinecraftClient.getInstance(); if (client.world != null) client.worldRenderer.reload(); }
            public String translate(String child, String key) { return switch (key) { case "team" -> "Team"; case "timers" -> "Timers"; case "upgrades" -> "Upgrades"; case "traps" -> "Traps"; case "none" -> "None"; default -> key; }; }
            public void registerTrapColors(HypixelBedwars value) { /* native title hooks consult trapColor directly */ }
            public void drawTitle(HypixelBedwars.TitleDraw draw) { /* source Titles compositor is unavailable; native title colors are hooked instead */ }
        }, 28, List.of(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID()));
        module.resources.start(this::schedule, this::inventory);
    }
    @Override public String id() { return "hypixel-bedwars"; }
    @Override public String sourceId() { return HypixelBedwars.ID; }
    @Override public Object settings() { return module.settings; }
    @Override public boolean enabled() { return module.settings.enabled; }
    @Override public void enabled(boolean value) { module.settings.enabled = value; module.effectiveEnabled(value); }
    @Override public void changed() { module.effectiveEnabled(enabled()); }
    @Override public String limitations() {
        return "Native inventory, scoreboard, chat, HUD, modern bed color selection and passive badlion:timers input. "
                + "Hypixel location and optional bedwars.json must be supplied by a real provider, local data file or locraw. "
                + "Legacy bed/wool bake geometry, height-limit wool darkening and source Titles compositor remain unavailable. "
                + "Editor UUIDs are generated samples as in the source constructor; original runtime/pixel equivalence is unverified.";
    }
    @Override public List<Action> actions() { return List.of(new Action("Reset Bedwars session", () -> module.stats.resetSession(System.currentTimeMillis()))); }
    List<ModuleBridge> children() {
        return List.of(child("stats", Stats.ID, module.stats.options, module.stats.position),
                child("height-limit", Height.ID, module.height.options, module.height.position),
                child("resources", Resources.ID, module.resources.options, module.resources.position),
                child("upgrades", Upgrades.ID, module.upgrades.options, module.upgrades.position),
                child("team", Team.ID, module.team.options, module.team.position),
                child("timers", Timers.ID, module.timers.options, module.timers.position));
    }
    private ModuleBridge child(String suffix, String source, Hud.Options options, Hud.Position position) {
        return new ModuleBridge() {
            public String id() { return "hypixel-bedwars-" + suffix; }
            public String sourceId() { return source; }
            public Object settings() { return Map.of("display", options, "position", position); }
            public boolean enabled() { return options.enabled; }
            public void enabled(boolean value) { options.enabled = value; module.settingsChanged(); }
            public void changed() { module.settingsChanged(); position.scale = Math.max(.25f, Math.min(5, position.scale)); options.borderThickness = Math.max(.5f, Math.min(3, options.borderThickness)); }
            public String limitations() { return BedwarsBridge.this.limitations(); }
            public List<Action> actions() {
                if (!suffix.equals("upgrades")) return List.of();
                List<Action> actions = new ArrayList<>();
                module.upgrades.definitions.keySet().stream().sorted().forEach(name -> actions.add(new Action(
                        "Toggle displayed upgrade: " + name, () -> module.upgrades.displayed(name, module.upgrades.excludedItems.contains(name)))));
                actions.add(new Action("Show all upgrades", module.upgrades::reset));
                return actions;
            }
            public JsonObject save() {
                var value = PortableSettings.save(settings());
                if (suffix.equals("upgrades")) value.add("upgradeFilter", JsonParser.parseString(module.upgrades.save()));
                return value;
            }
            public void load(JsonObject value) {
                PortableSettings.load(settings(), value);
                if (suffix.equals("upgrades") && value.has("upgradeFilter")) {
                    module.upgrades.reset(); module.upgrades.load(value.get("upgradeFilter").toString());
                }
                changed();
            }
        };
    }
    void location(HypixelMod.Location location) {
        module.location(location == null ? null : new HypixelBedwars.Location(location.server(), location.gametype(), location.mode(), location.map(), location.lobbyname()), System.currentTimeMillis());
    }
    void joined() {
        lastServerTime = Long.MIN_VALUE;
        module.stats.joined(); module.team.localPlayerSpawn(); module.timers.localPlayerSpawn(System.currentTimeMillis(), System.nanoTime());
    }
    void serverTime(long time) {
        // World-time packets arrive in batches. Preserve observed tick count, not invented intermediate timing.
        if (lastServerTime != Long.MIN_VALUE && module.inGame()) {
            long delta = time - lastServerTime;
            if (delta > 0 && delta <= 100) for (int i = 0; i < delta; i++) module.timers.serverStep(System.currentTimeMillis());
        }
        lastServerTime = time;
    }
    @Override public void disconnected() {
        module.stats.disconnect(System.currentTimeMillis()); module.timers.disconnect(); module.team.clear(); module.upgrades.clear();
        module.brand(false, System.currentTimeMillis()); module.location(null, System.currentTimeMillis());
        module.resources.active = false; Arrays.fill(module.resources.inventory, 0); Arrays.fill(module.resources.enderChest, 0);
        player = screen = null;
        title = null; lastServerTime = Long.MIN_VALUE;
    }
    @Override public void tick(MinecraftClient client) {
        long now = System.currentTimeMillis();
        // Run on the client thread; preserve the recovered resource scanner's 500/100ms scheduling.
        for (int budget = 0; budget < 16 && !tasks.isEmpty() && tasks.peek().at <= now; budget++) tasks.remove().run.run();
        if (player != client.player) { player = client.player; if (player != null) joined(); }
        if (screen != client.currentScreen) {
            if (screen instanceof HandledScreen<?>) module.resources.screen(true, this::schedule, this::inventory);
            screen = client.currentScreen;
            if (screen instanceof HandledScreen<?>) module.resources.screen(false, this::schedule, this::inventory);
        }
        module.globalTick(now, title);
        if (now - lastInterval >= 50) { module.timers.interval(now); lastInterval = now; }
        if (!enabled() || !ServerFeatureModules.hypixel.isHypixel() || client.player == null || client.world == null) return;
        module.stats.tick(statsSnapshot(), now); module.upgrades.tick();
        if (now - lastScan >= 500) {
            module.team.tick(teamSnapshot()); lastScan = now;
            var objective = client.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
            for (var entity : client.world.getEntities()) if (entity instanceof ArmorStandEntity stand && stand.hasCustomName())
                module.stats.armorStand(stand.getCustomName().getString(), stand.getCustomName().getContent() instanceof net.minecraft.text.PlainTextContent,
                        objective == null ? null : objective.getDisplayName().getString());
        }
    }
    private void schedule(Runnable task, long delay) { tasks.add(new Scheduled(System.currentTimeMillis() + delay, task)); }
    private Stats.Snapshot statsSnapshot() {
        var client = MinecraftClient.getInstance();
        boolean armor = false;
        if (client.player != null) for (var slot : List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET))
            armor |= !client.player.getEquippedStack(slot).isEmpty();
        return new Stats.Snapshot(client.player != null, client.world != null, armor,
                client.player == null ? "" : client.player.getGameProfile().getName(), "",
                ServerSnapshots.players(client).stream().map(entry -> entry.getProfile().getName()).toList());
    }
    Resources.Inventory inventory() {
        var client = MinecraftClient.getInstance();
        List<Resources.Stack> main = new ArrayList<>(), slots = new ArrayList<>();
        if (client.player != null) for (int i = 0; i < 36; i++) main.add(stack(client.player.getInventory().getStack(i)));
        boolean handled = client.currentScreen instanceof HandledScreen<?>;
        if (handled) for (var slot : ((HandledScreen<?>) client.currentScreen).getScreenHandler().slots) slots.add(stack(slot.getStack()));
        return new Resources.Inventory(client.player != null, main, handled, handled ? client.currentScreen.getTitle().getString() : null, slots);
    }
    private static Resources.Stack stack(ItemStack stack) { return new Resources.Stack(Registries.ITEM.getId(stack.getItem()).getPath(), stack.getCount()); }
    private Team.Snapshot teamSnapshot() {
        var client = MinecraftClient.getInstance();
        Map<String, Integer> health = new HashMap<>(); Map<UUID, Boolean> hats = new HashMap<>(); List<Team.Info> players = new ArrayList<>();
        var board = client.world == null ? null : client.world.getScoreboard();
        var objective = board == null ? null : board.getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
        for (var entry : ServerSnapshots.players(client)) {
            var profile = entry.getProfile();
            if (objective != null) { var score = board.getScore(ScoreHolder.fromProfile(profile), objective); if (score != null) health.put(profile.getName(), score.getScore()); }
            var team = entry.getScoreboardTeam();
            players.add(new Team.Info(profile.getName(), profile.getId(), team == null ? null : team.decorateName(net.minecraft.text.Text.literal(profile.getName())).getString(), entry.getSkinTextures().texture().toString()));
            var entity = client.world == null ? null : client.world.getPlayerByUuid(profile.getId());
            if (entity != null) hats.put(profile.getId(), entity.isPartVisible(PlayerModelPart.HAT));
        }
        return new Team.Snapshot(client.world != null, client.player != null, client.player == null ? 20 : client.player.getMaxHealth(),
                client.player == null ? null : client.player.getUuid(), client.getNetworkHandler() != null, board != null, objective != null,
                board != null && board.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR) != null,
                ServerSnapshots.sidebar(client).stream().map(net.minecraft.text.Text::getString).toList(), players, health, hats);
    }
    void chat(String message, boolean cancelled) {
        var client = MinecraftClient.getInstance();
        if (client.player == null) return;
        if (!cancelled) module.stats.chat(message, this::statsSnapshot, System::currentTimeMillis, Runnable::run);
        module.upgrades.chat(message, cancelled, client.player.getDisplayName().getString(), System.currentTimeMillis());
    }
    @Override public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
        if (!ServerFeatureModules.hypixel.isHypixel()) return;
        int width = context.getScaledWindowWidth(), height = context.getScaledWindowHeight(); long now = System.currentTimeMillis();
        try (var canvas = new ServerHudCanvas(context)) {
            module.stats.render(canvas, width, height, now, Locale.getDefault(), true);
            module.height.render(canvas, width, height, false, client.player.getY(), true);
            module.resources.render(canvas, width, height, false, true);
            module.upgrades.render(canvas, width, height, false, true);
            module.team.render(canvas, width, height, false, teamSnapshot(), 28, true);
            module.timers.render(canvas, width, height, false, now, false, true);
        }
    }
}
