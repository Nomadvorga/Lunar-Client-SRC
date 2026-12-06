package dev.renderhud.deobfuscated.serverfeatures;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.teamview.TeamView;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;

import java.util.*;

final class TeamViewBridge implements ModuleBridge {
    final TeamView module = new TeamView();
    private long refreshAt;
    @Override public String id() { return "team-view"; }
    @Override public String sourceId() { return TeamView.ID; }
    @Override public Object settings() { return module.settings(); }
    @Override public boolean enabled() { return module.enabled(); }
    @Override public void enabled(boolean value) { module.setEnabled(value); }
    @Override public void disconnected() { module.reset(); refreshAt = 0; }
    @Override public String limitations() {
        return "Native rich tab/sidebar text and world markers preserve complete Style identity. "
                + "Hypixel membership requires an actual location. Apollo positions/party membership require an available provider. "
                + "No remote teammate data is fabricated; absent teamview.json rules and original shader/pixel equivalence remain unverified.";
    }
    @Override public void changed() { module.reset(); refreshAt = 0; }
    @Override public JsonObject save() { var value = PortableSettings.save(settings()); value.addProperty("enabled", enabled()); return value; }
    @Override public void load(JsonObject value) {
        PortableSettings.load(settings(), value);
        if (value.has("enabled")) enabled(value.get("enabled").getAsBoolean());
        changed();
    }
    @Override public void tick(MinecraftClient client) {
        long now = System.currentTimeMillis();
        if (now < refreshAt) return;
        refreshAt = now + 500;
        var location = ServerFeatureModules.location();
        List<TeamView.TabPlayer> tab = new ArrayList<>();
        TeamView.TabPlayer self = null;
        for (var entry : ServerSnapshots.players(client)) {
            var player = new TeamView.TabPlayer(entry.getProfile().getId(), ServerText.team(ServerSnapshots.tab(client, entry)));
            tab.add(player);
            if (client.player != null && player.id().equals(client.player.getUuid())) self = player;
        }
        Set<String> party = null;
        for (var provider : ServerFeatureModules.providers(client)) { party = provider.partyNames(client); if (party != null) break; }
        var input = new TeamView.TeamInputs(client.player != null, client.world != null,
                ServerFeatureModules.hypixel.isHypixel() && location != null,
                location == null ? null : new TeamView.Location(location.gametype(), location.mode(), location.map(), location.lobbyname()),
                party == null ? null : List.copyOf(party), client.getNetworkHandler() != null, self, tab,
                ServerSnapshots.sidebar(client).stream().map(ServerText::team).toList());
        module.refresh(input, ServerFeatureModules::data, failure -> ServerFeatureModules.LOG.warn("Team View rules unavailable", failure));
    }
    void renderWorld(MinecraftClient client, WorldRenderContext context) {
        var camera = context.camera();
        var position = camera.getPos();
        TeamView.Remote self = null;
        List<TeamView.Remote> remotes = List.of();
        for (var provider : ServerFeatureModules.providers(client)) {
            self = provider.self(client);
            if (self != null) { remotes = List.copyOf(provider.teammates(client)); break; }
        }
        var frame = new TeamView.Frame(true, true, !camera.isReady(), true, true, false, false,
                position.x, position.y, position.z, client.player.getPitch(), client.player.getYaw(), client.options.getPerspective().ordinal(),
                context.tickCounter().getTickDelta(false), camera.getYaw(), camera.getPitch(), client.options.getViewDistance().getValue(),
                ServerFeatureModules.hypixel.isHypixel(), self, remotes);
        TeamView.World world = new TeamView.World() {
            public TeamView.Player byId(UUID id) { return snapshot(client.world.getPlayerByUuid(id), client); }
            public TeamView.Player byName(String name) {
                for (var player : client.world.getPlayers()) if (player.getGameProfile().getName().equals(name)) return snapshot(player, client);
                return null;
            }
        };
        try (var canvas = new TeamWorldCanvas(client, context)) { module.render(frame, world, canvas); }
    }
    private static TeamView.Player snapshot(PlayerEntity player, MinecraftClient client) {
        if (player == null) return null;
        return new TeamView.Player(player.getUuid(), player.getGameProfile().getName(), ServerText.team(player.getDisplayName()),
                new TeamView.Vec(player.getX(), player.getY(), player.getZ()), new TeamView.Vec(player.prevX, player.prevY, player.prevZ),
                player == client.player, player.isSneaking(), player.isInvisibleTo(client.player), player.isInvisible());
    }
}
