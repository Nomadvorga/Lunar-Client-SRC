package dev.renderhud.deobfuscated.postprocessing.world;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.postprocessing.world.mixin.DebugRendererAccessor;
import dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages;
import dev.renderhud.deobfuscated.settings.RecoveredSettingsSchema;
import dev.renderhud.menu.NativeModuleSettings;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/** Real user-page transactions followed by completed-frame reads of the ordinary native painters. */
public final class WorldStyleEvidence {
    private static final List<String> OWNERS = List.of("block-outline", "hitbox", "chunk-borders", "crosshair");
    private static final Set<Suite> ACTIVE = new LinkedHashSet<>();
    private static final BlockPos TARGET = new BlockPos(80, 101, 84), WALL = new BlockPos(88, 102, 108);
    private static boolean installed;
    private WorldStyleEvidence() {}

    public static void install() {
        if (installed || !ModuleEvidence.enabled()) return;
        installed = true;
        ModuleEvidence.register(plan -> {
            for (Style style : Style.values()) new Suite(plan, MinecraftClient.getInstance(), style).contribute();
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            for (Suite suite : List.copyOf(ACTIVE)) try { suite.restore(); }
            catch (Exception failure) { System.err.println("WORLD_STYLE_RESTORE_FAILED " + failure); }
        });
    }

    private enum Style {
        BLOCK("block-outline", "block-outline", "blockOutlineColor", "blockOutlineWidth"),
        HITBOX("hitbox", "hitbox", "hitboxPassiveLineColor", "hitboxPassiveLineWidth"),
        GRID("chunk-grid", "chunk-borders", "gridColor", "gridLineThickness"),
        INNER("chunk-inner", "chunk-borders", "innerChunkCornerColor", "innerCornerThickness"),
        OUTER("chunk-outer", "chunk-borders", "outerChunkCornerColor", "outerCornerThickness"),
        CROSSHAIR("crosshair", "crosshair", "NORMAL.color", "NORMAL.crosshairWidth");
        final String name, module, color, width;
        Style(String name, String module, String color, String width) {
            this.name = name; this.module = module; this.color = color; this.width = width;
        }
        boolean chunks() { return module.equals("chunk-borders"); }
        double x() { return chunks() ? 88.5 : 80.5; }
        double z() { return chunks() ? 88.5 : 80.5; }
        float yaw() { return chunks() ? -45 : 0; }
    }

    private static final class Suite {
        final ModuleEvidence.Plan plan;
        final MinecraftClient client;
        final Style style;
        final String prefix;
        final Map<String, OwnerState> owners = new LinkedHashMap<>();
        final Map<ModuleBridge, Boolean> enablement = new LinkedHashMap<>();
        final List<FileState> files = new ArrayList<>();
        final List<String> writes = new ArrayList<>();
        final List<Suite> predecessors = new ArrayList<>();
        final Map<BlockPos, BlockState> blocks = new LinkedHashMap<>(); // accessed only on the server thread
        final UUID cowId = UUID.randomUUID();
        CompletableFuture<Void> prerequisite = CompletableFuture.completedFuture(null);
        CompletableFuture<Void> fixture = CompletableFuture.completedFuture(null), restoration;
        NativeModuleSettings.Page page;
        WorldStylePixels.Frame baseline, first, second, wide;
        CameraPose fixedCamera, originalCamera;
        Vec3d position, velocity;
        float yaw, pitch;
        Perspective perspective;
        Screen screen;
        Entity cameraEntity;
        boolean hudHidden, bobView, debugHud, dispatcherHitboxes, vanillaChunks, chunksVisible;
        int fov, ticks;
        double fovEffects;
        boolean prepared, closed, nativeRestored;
        volatile boolean fixtureRestored;

        Suite(ModuleEvidence.Plan plan, MinecraftClient client, Style style) {
            this.plan = plan; this.client = client; this.style = style;
            prefix = "style-world-" + style.name + "-";
        }
        void contribute() {
            plan.scene(prefix + "disabled", List.of(style.module), "server-fixture-user-page-disabled-framebuffer",
                    "Fixed native camera and integrated-server geometry; complete disabled framebuffer baseline", this::queue,
                    this::baselineReady, () -> {
                        baseline = capture(); fixedCamera = CameraPose.read(client);
                        assertThat("baseline-disabled", !owner().enabled(), "Native owner disabled; real world framebuffer captured");
                        assertThat("baseline-fixture", fixtureReady(), "Server blocks/entity synchronized; native camera in the reserved fixture");
                    });
            scene("color-a-thin", "User page RGB A with source-minimum line width (1); crosshair arm width 2", () -> {
                requireBaseline(); edit(style.color, "FFFF00FF"); edit(style.width, style == Style.CROSSHAIR ? "2" : "1");
                owner().enabled(true); ticks = 0;
            }, () -> {
                first = capture(); assertPage(style.color, WorldStylePixels.COLOR_A);
                assertPage(style.width, style == Style.CROSSHAIR ? 2 : 1);
                int actual = WorldStylePixels.colored(baseline, first, WorldStylePixels.COLOR_A, area(first));
                assertThat("a-visible", actual >= minimum(), "Actual new RGB A pixels=" + actual + "; page writes=" + writes);
            });
            scene("color-b-thin", "Change only the actual user color control; same native camera, geometry and width", () -> {
                requireFrame(first, "color-a-thin"); edit(style.color, "FF00FF80"); ticks = 0;
            }, () -> {
                second = capture(); assertPage(style.color, WorldStylePixels.COLOR_B);
                assertPage(style.width, style == Style.CROSSHAIR ? 2 : 1);
                var pixels = WorldStylePixels.recolor(baseline, first, second, area(second));
                assertThat("color-framebuffer", pixels.passes(minimum()),
                        "RGB A must disappear and RGB B replace the same line geometry; tolerance=56/channel, 2px alignment: " + pixels);
            });
            scene("color-b-wide", "Change only the actual user width control: native lines 1 to 3; crosshair arms 2 to 12", () -> {
                requireFrame(second, "color-b-thin"); edit(style.width, style == Style.CROSSHAIR ? "12" : "3"); ticks = 0;
            }, () -> {
                wide = capture(); assertPage(style.color, WorldStylePixels.COLOR_B);
                assertPage(style.width, style == Style.CROSSHAIR ? 12 : 3);
                var pixels = WorldStylePixels.width(baseline, second, wide, area(wide));
                boolean passed = style == Style.CROSSHAIR ? pixels.longer(minimum(), 12) : pixels.thicker(minimum());
                assertThat("width-framebuffer", passed,
                        "More requested-color pixels must follow the same geometry, with stable background; " + style.width + ": " + pixels);
            });
            if (style == Style.CROSSHAIR) scene("color-b-thick", "Crosshair thickness control 1 to 3, retaining RGB B and arm width 12", () -> {
                requireFrame(wide, "color-b-wide"); edit("NORMAL.crosshairThickness", "3"); ticks = 0;
            }, () -> {
                var thick = capture(); assertPage("NORMAL.crosshairThickness", 3); assertPage(style.width, 12);
                var pixels = WorldStylePixels.width(baseline, wide, thick, area(thick));
                assertThat("thickness-framebuffer", pixels.thicker(minimum()), "Native generated crosshair texture must become visibly thicker: " + pixels);
            });
            plan.scene(prefix + "restore", List.of(style.module), "world-style-complete-owner-file-camera-restoration",
                    "Restore full four-owner state, exact config bytes/existence, native debug flags, fixture blocks/entity and camera",
                    this::restore, this::restoreReady, () -> {
                        restoration.join();
                        for (var entry : owners.entrySet()) assertThat("restore-owner-" + entry.getKey(), entry.getValue().matches(),
                                "Complete source codec, reflected settings and enablement restored");
                        for (FileState file : files) assertThat("restore-file-" + files.indexOf(file), file.matches(),
                                "Exact original config bytes/existence restored: " + file.path);
                        assertThat("restore-enablement", enablement.entrySet().stream().allMatch(e -> e.getKey().enabled() == e.getValue()),
                                "All isolated modules recovered their incoming enablement");
                        assertThat("restore-fixture", fixtureRestored && client.world != null && !fixtureCowPresent(),
                                "Server fixture blocks and temporary entity restored");
                        assertThat("restore-native-flags", RecoveredWorldModules.CHUNKS.isVisible() == chunksVisible
                                        && client.getEntityRenderDispatcher().shouldRenderHitboxes() == dispatcherHitboxes
                                        && ((DebugRendererAccessor) client.debugRenderer).renderhud$getChunkBorder() == vanillaChunks,
                                "Transient chunk visibility and actual vanilla dispatcher/debug flags restored");
                        assertThat("restore-camera", restoredPlayer() && client.options.getPerspective() == perspective
                                        && client.options.hudHidden == hudHidden && client.options.getFov().getValue() == fov
                                        && client.options.getBobView().getValue() == bobView
                                        && client.options.getFovEffectScale().getValue().equals(fovEffects)
                                        && client.getDebugHud().shouldShowDebugHud() == debugHud && client.getCameraEntity() == cameraEntity
                                        && originalCamera.matches(CameraPose.read(client)),
                                "Native player position/rotation, camera owner, perspective, FOV, bobbing and HUD state restored");
                        ACTIVE.remove(this);
                    });
        }
        void scene(String suffix, String description, ModuleEvidence.CheckedAction enter, ModuleEvidence.CheckedAction verify) {
            plan.scene(prefix + suffix, List.of(style.module), "user-recovered-settings-page-native-painter-framebuffer-pair",
                    description, enter, this::ready, verify);
        }
        void queue() throws Exception {
            List<CompletableFuture<Void>> pending = new ArrayList<>();
            for (Suite previous : List.copyOf(ACTIVE)) {
                previous.restore(); pending.add(previous.restoration); predecessors.add(previous);
            }
            prerequisite = CompletableFuture.allOf(pending.toArray(CompletableFuture[]::new));
            ACTIVE.add(this);
        }
        boolean baselineReady() {
            if (!prepared) {
                if (!prerequisite.isDone()) return false;
                prerequisite.join();
                for (Suite previous : predecessors) if (previous.prepared && !previous.restoreReady()) return false;
                ACTIVE.removeAll(predecessors);
                try { prepare(); } catch (Exception failure) { throw new IllegalStateException("Cannot prepare " + prefix, failure); }
            }
            return ready();
        }
        void prepare() throws Exception {
            if (client.player == null || client.world == null || !client.isInSingleplayer() || client.getServer() == null
                    || !client.world.getRegistryKey().equals(World.OVERWORLD))
                throw new IllegalStateException("World style evidence requires the dedicated integrated-server fixture");
            for (String id : OWNERS) {
                owners.put(id, new OwnerState(bridge(id)));
                Path file = FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable").resolve(id + ".json");
                files.add(new FileState(file)); files.add(new FileState(file.resolveSibling(file.getFileName() + ".tmp")));
            }
            PortableModuleRegistry.instance().entries().forEach(b -> enablement.put(b, b.enabled()));
            position = client.player.getPos(); velocity = client.player.getVelocity(); yaw = client.player.getYaw(); pitch = client.player.getPitch();
            perspective = client.options.getPerspective(); screen = client.currentScreen; cameraEntity = client.getCameraEntity();
            hudHidden = client.options.hudHidden; bobView = client.options.getBobView().getValue(); fov = client.options.getFov().getValue();
            fovEffects = client.options.getFovEffectScale().getValue(); debugHud = client.getDebugHud().shouldShowDebugHud();
            dispatcherHitboxes = client.getEntityRenderDispatcher().shouldRenderHitboxes();
            vanillaChunks = ((DebugRendererAccessor) client.debugRenderer).renderhud$getChunkBorder();
            chunksVisible = RecoveredWorldModules.CHUNKS.isVisible();
            originalCamera = CameraPose.read(client);
            // Publish preparation only once all snapshots exist, before the first mutation.
            prepared = true;
            enablement.keySet().forEach(b -> b.enabled(false));
            client.setScreen(null); client.setCameraEntity(client.player);
            client.options.hudHidden = false; client.options.setPerspective(Perspective.FIRST_PERSON);
            client.options.getBobView().setValue(false); client.options.getFov().setValue(70); client.options.getFovEffectScale().setValue(0d);
            if (debugHud) client.getDebugHud().toggleDebugHud();
            EvidenceWorld.releaseInputs(client);
            page = RecoveredModuleSettingsPages.create(style.module);
            if (page == null) throw new IllegalStateException("Missing production settings page for " + style.module);
            page.resetAll(); writes.add("resetAll()"); owner().enabled(false);
            configure();
            if (style.chunks() && !RecoveredWorldModules.CHUNKS.isVisible()) RecoveredWorldModules.CHUNKS.onToggleKeybind();
            var server = client.getServer();
            fixture = server.submit(() -> {
                var world = server.getOverworld();
                Map<BlockPos, BlockState> desired = new LinkedHashMap<>();
                for (BlockPos pos : BlockPos.iterate(78, 99, 78, 98, 99, 100)) desired.put(pos.toImmutable(), Blocks.GRAY_CONCRETE.getDefaultState());
                for (BlockPos pos : BlockPos.iterate(70, 99, 108, 106, 114, 108)) desired.put(pos.toImmutable(), Blocks.GRAY_CONCRETE.getDefaultState());
                if (style == Style.BLOCK) desired.put(TARGET, Blocks.STONE.getDefaultState());
                for (BlockPos pos : desired.keySet()) {
                    if (world.getBlockEntity(pos) != null) throw new IllegalStateException("Reserved style fixture intersects a block entity at " + pos);
                    blocks.put(pos, world.getBlockState(pos));
                }
                desired.forEach((pos, state) -> world.setBlockState(pos, state, 3));
            }).thenCompose(unused -> {
                List<String> commands = new ArrayList<>();
                commands.add("tp " + client.player.getUuid() + " " + style.x() + " 100 " + style.z() + " " + style.yaw() + " 0");
                if (style == Style.HITBOX) commands.add("summon minecraft:cow 80.5 100 85.5 {NoAI:1b,NoGravity:1b,Silent:1b,Invulnerable:1b,PersistenceRequired:1b,UUID:[I;"
                        + (int) (cowId.getMostSignificantBits() >>> 32) + "," + (int) cowId.getMostSignificantBits() + ","
                        + (int) (cowId.getLeastSignificantBits() >>> 32) + "," + (int) cowId.getLeastSignificantBits() + "]}");
                return EvidenceWorld.commands(client, commands);
            });
        }
        void configure() throws Exception {
            if (style.chunks()) {
                edit("grid", Boolean.toString(style == Style.GRID));
                edit("innerCorners", Boolean.toString(style == Style.INNER));
                edit("outerCorners", Boolean.toString(style == Style.OUTER));
                if (style == Style.GRID) edit("gridSize", "4");
            } else if (style == Style.CROSSHAIR) {
                edit("NORMAL.enabled", "true"); edit("FRIENDLY.enabled", "false"); edit("ENEMY.enabled", "false");
                edit("NORMAL.crosshairMode", "SIMPLE"); edit("NORMAL.crosshairColorVanilla", "false");
                edit("NORMAL.crosshairDot", "false"); edit("NORMAL.crosshairHeight", "6");
                edit("NORMAL.crosshairThickness", "1"); edit("NORMAL.crosshairGap", "1");
            }
            edit(style.color, "FFFF00FF"); edit(style.width, style == Style.CROSSHAIR ? "2" : "1");
        }
        void edit(String path, String encoded) throws Exception {
            page.tick(); var option = option(path);
            if (!page.enabled(option.id()) || !RecoveredSettingsSchema.visible(style.module, option.id(), page))
                throw new IllegalStateException("User control is hidden/disabled: " + style.module + ":" + path);
            page.update(option.id(), encoded); page.tick();
            Object wanted = option.kind() == NativeModuleSettings.Kind.COLOR ? (int) Long.parseUnsignedLong(encoded, 16) : encoded;
            requireValue(path, wanted);
            JsonObject disk = JsonParser.parseString(Files.readString(FabricLoader.getInstance().getConfigDir()
                    .resolve("renderhud-portable").resolve(style.module + ".json"))).getAsJsonObject();
            if (!owner().save().equals(disk.getAsJsonObject("settings"))) throw new IllegalStateException("User page did not persist its current owner: " + path);
            writes.add(option.id() + "=" + encoded);
        }
        NativeModuleSettings.Option option(String path) {
            return page.options().stream().filter(o -> RecoveredSettingsSchema.decoded(o.id()).equals(path)).findFirst()
                    .orElseThrow(() -> new IllegalStateException("Production user page lacks " + style.module + ":" + path));
        }
        void requireValue(String path, Object expected) {
            Object actual = page.value(option(path).id());
            boolean same = actual instanceof Number ? new BigDecimal(actual.toString()).compareTo(new BigDecimal(expected.toString())) == 0
                    : String.valueOf(actual).equals(String.valueOf(expected));
            if (!same) throw new AssertionError("User page value " + path + ": expected " + expected + ", actual " + actual);
        }
        void assertPage(String path, int expected) {
            page.tick(); requireValue(path, expected);
            assertThat("page-" + path.replace('.', '-'), true, "Production RecoveredModuleSettingsPages.update committed " + path + "=" + expected
                    + "; painter pixels are asserted independently");
        }
        boolean ready() {
            if (!prepared || closed) throw new IllegalStateException("Select the complete " + prefix + " scene group, including disabled and restore");
            if (!fixture.isDone()) return false;
            fixture.join();
            if (!RecoveredWorldModules.backendFailure(style.module).isEmpty())
                throw new AssertionError("Native renderer suspended: " + RecoveredWorldModules.backendFailure(style.module));
            if (style.chunks() && owner().enabled() && !RecoveredWorldModules.CHUNKS.isVisible())
                throw new AssertionError("Chunk owner enabled but its transient visibility gate is closed after NativePage edits");
            return fixtureReady() && ++ticks >= 16;
        }
        boolean fixtureReady() {
            if (client.player == null || client.world == null || client.currentScreen != null || client.getOverlay() != null) return false;
            if (Math.abs(client.player.getX() - style.x()) > .01 || Math.abs(client.player.getY() - 100) > .01
                    || Math.abs(client.player.getZ() - style.z()) > .01 || Math.abs(client.player.getYaw() - style.yaw()) > .05
                    || Math.abs(client.player.getPitch()) > .05 || !client.world.getBlockState(WALL).isOf(Blocks.GRAY_CONCRETE)) return false;
            if (style == Style.BLOCK) return client.world.getBlockState(TARGET).isOf(Blocks.STONE)
                    && client.crosshairTarget instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().equals(TARGET);
            if (style == Style.HITBOX) {
                for (Entity entity : client.world.getEntities()) if (entity.getUuid().equals(cowId)) return entity instanceof CowEntity;
                return false;
            }
            return true;
        }
        WorldStylePixels.Frame capture() {
            if (fixedCamera != null && !fixedCamera.matches(CameraPose.read(client)))
                throw new AssertionError("Camera moved between paired native framebuffer captures: " + fixedCamera + " -> " + CameraPose.read(client));
            try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) {
                int[] pixels = new int[image.getWidth() * image.getHeight()];
                for (int y = 0; y < image.getHeight(); y++) for (int x = 0; x < image.getWidth(); x++) pixels[y * image.getWidth() + x] = image.getColorArgb(x, y);
                return new WorldStylePixels.Frame(image.getWidth(), image.getHeight(), pixels);
            }
        }
        WorldStylePixels.Area area(WorldStylePixels.Frame frame) {
            if (style != Style.CROSSHAIR) return new WorldStylePixels.Area(frame.width() / 10, frame.height() / 12,
                    frame.width() * 9 / 10, frame.height() * 3 / 4, (int) (12 * client.getWindow().getScaleFactor()));
            int radius = (int) Math.ceil(24 * client.getWindow().getScaleFactor());
            return new WorldStylePixels.Area(frame.width() / 2 - radius, frame.height() / 2 - radius,
                    frame.width() / 2 + radius, frame.height() / 2 + radius, 0);
        }
        int minimum() { return style == Style.CROSSHAIR ? 16 : 60; }
        void requireBaseline() { requireFrame(baseline, "disabled"); }
        void requireFrame(WorldStylePixels.Frame frame, String scene) {
            if (frame == null || !prepared || closed) throw new IllegalStateException("Missing actual preceding framebuffer: " + prefix + scene);
        }
        void assertThat(String suffix, boolean passed, String detail) { plan.assertThat(prefix + suffix, passed, detail); }
        ModuleBridge owner() { return bridge(style.module); }

        void restore() throws Exception {
            if (closed) return;
            closed = true;
            if (!prepared) { restoration = prerequisite; ACTIVE.remove(this); return; }
            List<Exception> failures = new ArrayList<>();
            for (OwnerState owner : owners.values()) attempt(failures, owner::restore);
            enablement.forEach((bridge, enabled) -> attempt(failures, () -> bridge.enabled(enabled)));
            attempt(failures, () -> {
                if (RecoveredWorldModules.CHUNKS.isVisible() != chunksVisible) RecoveredWorldModules.CHUNKS.onToggleKeybind();
                client.getEntityRenderDispatcher().setRenderHitboxes(dispatcherHitboxes);
                ((DebugRendererAccessor) client.debugRenderer).renderhud$setChunkBorder(vanillaChunks);
                client.options.setPerspective(perspective); client.options.hudHidden = hudHidden;
                client.options.getBobView().setValue(bobView); client.options.getFov().setValue(fov); client.options.getFovEffectScale().setValue(fovEffects);
                if (client.getDebugHud().shouldShowDebugHud() != debugHud) client.getDebugHud().toggleDebugHud();
                client.setCameraEntity(cameraEntity);
            });
            for (FileState file : files) attempt(failures, file::restore);
            var server = client.getServer();
            restoration = fixture.handle((unused, error) -> null).thenCompose(unused -> {
                if (server == null) return CompletableFuture.completedFuture(null);
                return server.submit(() -> {
                    var world = server.getOverworld();
                    var cow = world.getEntity(cowId); if (cow != null) cow.discard();
                    blocks.forEach((pos, state) -> world.setBlockState(pos, state, 3));
                    fixtureRestored = world.getEntity(cowId) == null
                            && blocks.entrySet().stream().allMatch(e -> world.getBlockState(e.getKey()).equals(e.getValue()));
                    if (!fixtureRestored) throw new IllegalStateException("Integrated-server style fixture was not fully restored");
                }).thenCompose(ignored -> EvidenceWorld.commands(client, List.of("tp " + client.player.getUuid() + " "
                        + position.x + " " + position.y + " " + position.z + " " + yaw + " " + pitch)))
                        .thenCompose(ignored -> server.submit(() -> {
                            var player = server.getPlayerManager().getPlayer(client.player.getUuid());
                            if (player != null) player.setVelocity(velocity);
                        }));
            });
            baseline = null; first = null; second = null; wide = null;
            if (!failures.isEmpty()) {
                Exception failure = failures.getFirst();
                failures.stream().skip(1).forEach(failure::addSuppressed);
                throw failure;
            }
        }
        boolean restoreReady() {
            if (restoration == null || !restoration.isDone()) return false;
            restoration.join();
            if (!prepared) throw new IllegalStateException("No complete incoming state for " + prefix + " restoration");
            if (fixtureCowPresent()) return false;
            if (!restoredPlayer()) return false;
            if (!nativeRestored) {
                client.player.setVelocity(velocity); client.setScreen(screen); nativeRestored = true;
                return false;
            }
            return originalCamera.matches(CameraPose.read(client));
        }
        boolean fixtureCowPresent() {
            if (client.world != null) for (Entity entity : client.world.getEntities())
                if (entity.getUuid().equals(cowId)) return true;
            return false;
        }
        boolean restoredPlayer() {
            return client.player != null && position != null && client.player.getPos().squaredDistanceTo(position) < .0001
                    && Math.abs(client.player.getYaw() - yaw) < .05 && Math.abs(client.player.getPitch() - pitch) < .05;
        }
    }
    private record CameraPose(Vec3d position, float yaw, float pitch) {
        static CameraPose read(MinecraftClient client) {
            var camera = client.gameRenderer.getCamera(); return new CameraPose(camera.getPos(), camera.getYaw(), camera.getPitch());
        }
        boolean matches(CameraPose other) {
            return position.squaredDistanceTo(other.position) < .000004 && Math.abs(yaw - other.yaw) < .05 && Math.abs(pitch - other.pitch) < .05;
        }
    }
    private record OwnerState(ModuleBridge bridge, JsonObject codec, JsonObject fields, boolean enabled) {
        OwnerState(ModuleBridge bridge) { this(bridge, bridge.save().deepCopy(), PortableSettings.save(bridge.settings()).deepCopy(), bridge.enabled()); }
        void restore() {
            bridge.load(codec.deepCopy()); PortableSettings.load(bridge.settings(), fields.deepCopy()); bridge.changed(); bridge.enabled(enabled);
        }
        boolean matches() { return bridge.enabled() == enabled && bridge.save().equals(codec) && PortableSettings.save(bridge.settings()).equals(fields); }
    }
    private record FileState(Path path, byte[] bytes) {
        FileState(Path path) throws Exception { this(path, Files.exists(path) ? Files.readAllBytes(path) : null); }
        void restore() throws Exception {
            if (bytes == null) Files.deleteIfExists(path);
            else { Files.createDirectories(path.getParent()); Files.write(path, bytes); }
        }
        boolean matches() throws Exception { return bytes == null ? !Files.exists(path) : Files.isRegularFile(path) && Arrays.equals(bytes, Files.readAllBytes(path)); }
    }
    private static ModuleBridge bridge(String id) {
        var bridge = PortableModuleRegistry.instance().find(id);
        if (bridge == null) throw new IllegalStateException("Missing installed native style owner: " + id);
        return bridge;
    }
    private static void attempt(List<Exception> failures, ModuleEvidence.CheckedAction action) {
        try { action.run(); } catch (Exception failure) { failures.add(failure); }
    }
}
