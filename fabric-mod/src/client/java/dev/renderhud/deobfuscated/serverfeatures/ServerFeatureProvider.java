package dev.renderhud.deobfuscated.serverfeatures;

import dev.lunarmodules.modules.hypixelmod.HypixelMod;
import dev.lunarmodules.modules.teamview.TeamView;
import net.minecraft.client.MinecraftClient;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

/** Optional real service, discovered through the renderhud-server-features Fabric entrypoint. */
public interface ServerFeatureProvider {
    String name();
    boolean available(MinecraftClient client);
    default HypixelMod.Location location(MinecraftClient client) { return null; }
    /** null means no party provider; an empty set means a provider reports no party. */
    default Set<String> partyNames(MinecraftClient client) { return null; }
    default TeamView.Remote self(MinecraftClient client) { return null; }
    default List<TeamView.Remote> teammates(MinecraftClient client) { return List.of(); }
    default String data(String relativePath) throws Exception { return null; }
    /** Only called by the explicit Fetch level data settings action. */
    default HypixelMod.Session levelSession(MinecraftClient client) { return null; }
    default CompletionStage<String> request(HypixelMod.Request request) {
        return CompletableFuture.completedFuture(null);
    }
}
