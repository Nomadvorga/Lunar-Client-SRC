package dev.renderhud.deobfuscated.postprocessing.world;

import com.google.gson.JsonObject;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.passive.CowEntity;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;

/** Real server damage, native camera hooks, native line submissions and HUD vignette behavior. */
final class RecoveredWorldEvidence {
    private static final List<String> IDS = List.of("hurt-cam", "damage-tint", "chunk-borders", "hitbox");
    private RecoveredWorldEvidence() {}
    static void install() { if (ModuleEvidence.enabled()) ModuleEvidence.register(plan -> new Scenes(plan).contribute()); }

    private static final class Scenes {
        final ModuleEvidence.Plan plan;
        final MinecraftClient client = MinecraftClient.getInstance();
        final Map<String, JsonObject> saved = new LinkedHashMap<>();
        final UUID cowUuid = UUID.randomUUID();
        CompletableFuture<Void> task = CompletableFuture.completedFuture(null);
        long hurtBefore, yawBefore, damageBefore, ticksBefore, soundsBefore, chunksBefore, linesBefore, callsBefore, cowBefore;
        float health, yaw, pitch;
        double x, y, z;
        String gameMode;
        UUID playerUuid;
        int food;
        float saturation;
        boolean visible;

        Scenes(ModuleEvidence.Plan plan) { this.plan = plan; }
        void contribute() {
            plan.blocked("hitbox", "original injected geometry equivalence",
                    "The recovered binary omits the version-injected hitbox geometry consumer. Native scenes exercise recovered admission/settings with explicitly new AABB/look/pattern rendering; original geometry equivalence remains unverified.");
            scene("world-010-recovered-fixture", IDS, "Isolate recovered camera, vignette, borders and hitboxes in integrated-server world",
                    () -> {
                        if (client.player == null || client.interactionManager == null || client.getServer() == null)
                            throw new IllegalStateException("Recovered world evidence requires the integrated-server fixture");
                        visible = RecoveredWorldModules.CHUNKS.isVisible();
                        IDS.forEach(id -> { saved.put(id, bridge(id).save().deepCopy()); bridge(id).enabled(false); });
                        client.setScreen(null);
                        health = client.player.getHealth(); yaw = client.player.getYaw(); pitch = client.player.getPitch();
                        x = client.player.getX(); y = client.player.getY(); z = client.player.getZ();
                        playerUuid = client.player.getUuid();
                        gameMode = client.interactionManager.getCurrentGameMode().getName();
                        food = client.player.getHungerManager().getFoodLevel(); saturation = client.player.getHungerManager().getSaturationLevel();
                        task = EvidenceWorld.commands(client, List.of("gamemode survival @a", "tp @a 0.5 64 0.5 0 5",
                                "kill @e[tag=recovered-world-evidence]",
                                "summon minecraft:cow 0.5 64 5.5 {NoAI:1b,Silent:1b,PersistenceRequired:1b,Tags:[\"recovered-world-evidence\"],UUID:[I;"
                                        + (int) (cowUuid.getMostSignificantBits() >>> 32) + "," + (int) cowUuid.getMostSignificantBits() + ","
                                        + (int) (cowUuid.getLeastSignificantBits() >>> 32) + "," + (int) cowUuid.getLeastSignificantBits() + "]}"));
                    }, () -> client.player != null && client.currentScreen == null,
                    () -> plan.assertThat("world-recovered-real-fixture", client.getServer() != null && client.world != null,
                            "Native world and integrated-server entities; no CPU renderer substitute"));

            scene("world-020-hurt-disabled-shake", List.of("hurt-cam"), "Actual server damage exercises recovered zero-strength camera hook",
                    () -> {
                        configure("hurt-cam", "enabled", "true", "disableHurtCam", "true", "oldCameraTilt", "true");
                        hurtBefore = RecoveredWorldModules.hurtCalls; yawBefore = RecoveredWorldModules.yawCalls;
                        task = EvidenceWorld.commands(client, List.of("execute as @a run damage @s 1 minecraft:generic"));
                    }, () -> RecoveredWorldModules.hurtCalls > hurtBefore && RecoveredWorldModules.yawCalls > yawBefore,
                    () -> plan.assertThat("world-hurt-native-zero", RecoveredWorldModules.lastHurtIntensity == 0
                                    && RecoveredWorldModules.lastAppliedTiltYaw == 0,
                            "Vanilla tiltViewWhenHurt option read consumed recovered HurtCam.intensity()=0 after real damage"));
            scene("world-021-hurt-scaled-shake", List.of("hurt-cam"), "Actual damage exercises recovered intensity and old-camera yaw option",
                    () -> {
                        configure("hurt-cam", "disableHurtCam", "false", "hurtShakingIntensity", ".35", "oldCameraTilt", "false");
                        hurtBefore = RecoveredWorldModules.hurtCalls; yawBefore = RecoveredWorldModules.yawCalls;
                        task = EvidenceWorld.commands(client, List.of("execute as @a run damage @s 1 minecraft:generic"));
                    }, () -> RecoveredWorldModules.hurtCalls > hurtBefore && RecoveredWorldModules.yawCalls > yawBefore,
                    () -> plan.assertThat("world-hurt-native-scale", Math.abs(RecoveredWorldModules.lastHurtIntensity - .35f) < .0001
                                    && Float.compare(RecoveredWorldModules.lastAppliedTiltYaw, RecoveredWorldModules.lastNativeTiltYaw) == 0,
                            "Native camera option read applied portable .35 multiplier; no preview-only invocation"));

            scene("world-030-damage-tint-low-health", List.of("damage-tint"), "Source tick cache and heartbeat drive a real native vignette at server-set low health",
                    () -> {
                        bridge("hurt-cam").enabled(false);
                        configure("damage-tint", "enabled", "true", "vignetteIntensity", "1", "showVignetteBelow", "100",
                                "vignetteColor.hex", "ffff0000", "vignetteColor.chroma", "false", "heartbeatAudio", "true", "heartbeatAudioVolume", "1");
                        damageBefore = RecoveredWorldModules.damageDraws; ticksBefore = RecoveredWorldModules.damageTicks;
                        soundsBefore = RecoveredWorldModules.heartbeatSounds;
                        task = serverHealth(6, true);
                    }, () -> client.player.getHealth() <= 6 && RecoveredWorldModules.damageDraws > damageBefore
                            && RecoveredWorldModules.damageTicks > ticksBefore && RecoveredWorldModules.heartbeatSounds > soundsBefore,
                    () -> {
                        plan.assertThat("world-damage-tick-health-cache", RecoveredWorldModules.DAMAGE.state().healthFraction() > 0
                                        && RecoveredWorldModules.DAMAGE.state().healthFraction() <= .31,
                                "Portable tick cache=" + RecoveredWorldModules.DAMAGE.state().healthFraction());
                        plan.assertThat("world-damage-native-quad", RecoveredWorldModules.damageDraws > damageBefore
                                        && (RecoveredWorldModules.lastDamageArgb & 0xffffff) != 0xffffff,
                                "Native source-vertex quad submitted with complemented ARGB=" + Integer.toHexString(RecoveredWorldModules.lastDamageArgb));
                        plan.assertThat("world-damage-native-heartbeat", RecoveredWorldModules.heartbeatSounds > soundsBefore,
                                "Portable cadence requested and native sound manager accepted heartbeat; audible device output is not asserted");
                    });
            scene("world-031-damage-tint-threshold", List.of("damage-tint"), "Recovered below-health threshold suppresses native vignette despite low player health",
                    () -> { configure("damage-tint", "showVignetteBelow", "10", "heartbeatAudio", "false"); damageBefore = RecoveredWorldModules.damageDraws; },
                    () -> true, () -> plan.assertThat("world-damage-threshold-no-quad", RecoveredWorldModules.damageDraws == damageBefore,
                            "Low-health ratio above configured .10 threshold; actual native draw counter unchanged"));

            scene("world-040-chunk-native-lines", List.of("chunk-borders"), "Recovered source builds actual outer/grid/inner geometry submitted through native line shader",
                    () -> {
                        bridge("damage-tint").enabled(false);
                        configure("chunk-borders", "enabled", "true", "grid", "true", "gridSize", "1", "gridLineThickness", "2",
                                "innerCorners", "true", "outerCorners", "true", "gridColor", "-256", "gridColor.chroma", "false",
                                "innerChunkCornerColor", "-16776961", "innerChunkCornerColor.chroma", "false",
                                "outerChunkCornerColor", "-65536", "outerChunkCornerColor.chroma", "false");
                        if (!RecoveredWorldModules.CHUNKS.isVisible()) RecoveredWorldModules.CHUNKS.onToggleKeybind();
                        chunksBefore = RecoveredWorldModules.chunkFrames; linesBefore = RecoveredWorldModules.chunkLines;
                    }, () -> RecoveredWorldModules.chunkFrames >= chunksBefore + 3,
                    () -> {
                        plan.assertThat("world-chunk-native-geometry", RecoveredWorldModules.chunkLines > linesBefore + 100,
                                "Recovered policy emitted " + (RecoveredWorldModules.chunkLines - linesBefore) + " lines to native RENDERTYPE_LINES");
                        chunkColors(-256, -16776961, -65536);
                    });
            scene("world-041-chunk-visibility", List.of("chunk-borders"), "Recovered transient visibility toggle suppresses actual world draw submissions",
                    () -> { RecoveredWorldModules.CHUNKS.onToggleKeybind(); chunksBefore = RecoveredWorldModules.chunkFrames; },
                    () -> true, () -> plan.assertThat("world-chunk-transient-hidden", !RecoveredWorldModules.CHUNKS.isVisible()
                                    && RecoveredWorldModules.chunkFrames == chunksBefore,
                             "Portable visible flag changed; module remains enabled and native frames stopped"));
            scene("world-042-chunk-recolored", List.of("chunk-borders"), "Changed preferences reach all three native line color passes",
                    () -> {
                        configure("chunk-borders", "gridColor", "-16711936", "innerChunkCornerColor", "-65281", "outerChunkCornerColor", "-16711681");
                        if (!RecoveredWorldModules.CHUNKS.isVisible()) RecoveredWorldModules.CHUNKS.onToggleKeybind();
                        chunksBefore = RecoveredWorldModules.chunkFrames;
                    }, () -> RecoveredWorldModules.chunkFrames >= chunksBefore + 3,
                    () -> chunkColors(-16711936, -65281, -16711681));

            scene("world-050-hitbox-native-passive", List.of("hitbox"), "Recovered classifier admits actual server cow and native renderer submits its configured AABB/look lines",
                    () -> {
                        bridge("chunk-borders").enabled(false);
                        NativeWorldBackend.observedEntity = cow().getUuid();
                        configure("hitbox", "enabled", "true", "maxDistanceToggle", "false", "hitboxPassiveShow", "true",
                                "hitboxPassiveLookVector", "true", "hitboxPassiveLineColor", "-1", "hitboxPassiveLineColor.chroma", "false",
                                "hitboxPassiveLineWidth", "2", "hitboxLinePattern", "DASHED");
                        client.player.setYaw(0); client.player.setPitch(5);
                        callsBefore = NativeWorldBackend.observedCalls; cowBefore = cowDraws();
                    }, () -> cowDraws() > cowBefore,
                    () -> {
                        CowEntity cow = cow();
                        var config = RecoveredWorldModules.HITBOX.classify(NativeWorldBackend.facts(cow));
                        plan.assertThat("world-hitbox-source-admission", "Passive".equals(config.type())
                                        && config.shouldRender(NativeWorldBackend.facts(client.player), NativeWorldBackend.facts(cow)),
                                "Actual native cow passed recovered ordered classifier and local-player distance/show policy");
                        plan.assertThat("world-hitbox-native-callback", NativeWorldBackend.observedCalls > callsBefore && cowDraws() > cowBefore,
                                "Native debug callback and configured line shader draw completed; geometry is explicitly a new native adapter");
                    });
            scene("world-051-hitbox-hidden-family", List.of("hitbox"), "Recovered Show filter cancels native cow hitbox without falling through to vanilla",
                    () -> { configure("hitbox", "hitboxPassiveShow", "false"); callsBefore = NativeWorldBackend.observedCalls; cowBefore = cowDraws(); },
                    () -> NativeWorldBackend.observedCalls > callsBefore,
                    () -> plan.assertThat("world-hitbox-hidden-no-native-lines", cowDraws() == cowBefore,
                            "Native callbacks continue while recovered Passive.show=false prevents draw submission"));
            scene("world-052-hitbox-source-distance", List.of("hitbox"), "Recovered integer block-distance filter suppresses real cow beyond radius one",
                    () -> { configure("hitbox", "hitboxPassiveShow", "true", "maxDistanceToggle", "true", "maxDistance", "1"); callsBefore = NativeWorldBackend.observedCalls; cowBefore = cowDraws(); },
                    () -> NativeWorldBackend.observedCalls > callsBefore,
                    () -> plan.assertThat("world-hitbox-source-radius-no-draw", cowDraws() == cowBefore
                                    && !RecoveredWorldModules.HITBOX.classify(NativeWorldBackend.facts(cow())).shouldRender(
                                            NativeWorldBackend.facts(client.player), NativeWorldBackend.facts(cow())),
                            "Actual cow outside one-block inclusive source integer radius; native draw counter unchanged"));

            scene("world-090-restore-recovered", IDS, "Restore preferences, transient visibility, native dispatcher flag, health and camera",
                    () -> {
                        NativeWorldBackend.observedEntity = null;
                        saved.forEach((id, settings) -> bridge(id).load(settings));
                        if (RecoveredWorldModules.CHUNKS.isVisible() != visible) RecoveredWorldModules.CHUNKS.onToggleKeybind();
                        client.player.setYaw(yaw); client.player.setPitch(pitch);
                        task = EvidenceWorld.commands(client, List.of("kill @e[tag=recovered-world-evidence]", "gamemode " + gameMode + " @a",
                                "tp @a " + x + " " + y + " " + z + " " + yaw + " " + pitch))
                                .thenCompose(ignored -> serverHealth(health, false));
                    }, () -> true, () -> saved.forEach((id, settings) -> plan.assertThat("world-restore-" + id,
                            bridge(id).save().equals(settings), "Restored runtime preferences without saving synthetic evidence configuration")));
        }

        CompletableFuture<Void> serverHealth(float value, boolean lowHealthFixture) {
            var server = client.getServer();
            if (server == null) throw new IllegalStateException("Integrated server required");
            var uuid = playerUuid;
            return server.submit(() -> {
                var player = server.getPlayerManager().getPlayer(uuid);
                if (player == null) throw new IllegalStateException("Missing real server player");
                player.setHealth(value);
                player.getHungerManager().setFoodLevel(lowHealthFixture ? 10 : food);
                player.getHungerManager().setSaturationLevel(lowHealthFixture ? 0 : saturation);
            });
        }
        long cowDraws() { return NativeWorldBackend.observedDraws; }
        void chunkColors(int grid, int inner, int outer) {
            var actual = NativeWorldBackend.chunkColors;
            for (var expected : java.util.Map.of(dev.lunarmodules.modules.chunkborders.ChunkBorders.Pass.GRID, grid,
                    dev.lunarmodules.modules.chunkborders.ChunkBorders.Pass.INNER_CORNERS, inner,
                    dev.lunarmodules.modules.chunkborders.ChunkBorders.Pass.OUTER_CORNERS, outer).entrySet())
                plan.assertThat("world-chunk-color-" + expected.getKey(), actual.getOrDefault(expected.getKey(), java.util.Set.of()).contains(expected.getValue()),
                        "Actual native vertex colors for " + expected.getKey() + ": " + actual.get(expected.getKey()));
        }
        CowEntity cow() {
            for (var entity : client.world.getEntities()) if (entity instanceof CowEntity cow && cow.getUuid().equals(cowUuid)) return cow;
            throw new IllegalStateException("Server-seeded cow missing from real client world");
        }
        void configure(String id, String... pairs) {
            JsonObject values = bridge(id).save();
            for (int i = 0; i < pairs.length; i += 2) values.addProperty(pairs[i], pairs[i + 1]);
            bridge(id).load(values);
        }
        ModuleBridge bridge(String id) {
            var bridge = PortableModuleRegistry.instance().find(id);
            if (bridge == null) throw new IllegalStateException("Missing recovered native owner: " + id);
            return bridge;
        }
        void scene(String id, List<String> modules, String description, ModuleEvidence.CheckedAction enter, BooleanSupplier ready, ModuleEvidence.CheckedAction verify) {
            plan.scene(id, modules, "server-fixture-recovered-native-hooks", description, enter, () -> {
                if (!task.isDone()) return false;
                task.join();
                for (String module : IDS) if (!RecoveredWorldModules.backendFailure(module).isEmpty())
                    plan.assertThat("world-" + module + "-backend-healthy", false, RecoveredWorldModules.backendFailure(module));
                return client.player != null && ready.getAsBoolean();
            }, () -> {
                for (String module : modules) plan.assertThat(id + "-" + module + "-backend-healthy",
                        RecoveredWorldModules.backendFailure(module).isEmpty(), "No native backend suspension");
                verify.run();
            });
        }
    }
}
