package dev.renderhud.deobfuscated.navigation;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.modules.directionhud.DirectionHud;
import dev.lunarmodules.modules.markers.Markers;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.legacy.LegacyDisplayModules;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.entity.Entity;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.Formatting;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/** Synthetic local owners; the registered DirectionBridge, snapshot, textures and GPU remain real. */
public final class CompassRuntimeEvidence {
    private CompassRuntimeEvidence() {}
    public static void contribute(ModuleEvidence.Plan plan, MinecraftClient client) {
        var scenes = new Scenes(plan, client); scenes.contribute();
        ClientLifecycleEvents.CLIENT_STOPPING.register(ignored -> scenes.restore());
    }

    private static final class Scenes {
        static final int A = 0xff28d89a, B = 0xffe84ba6, C = 0xff6756e4;
        final ModuleEvidence.Plan plan;
        final MinecraftClient client;
        final DirectionHud.Settings direction = LegacyDisplayModules.direction().settings;
        final JsonArray samples = new JsonArray();
        final JsonArray icons = new JsonArray();
        final List<Waypoint> points = new ArrayList<>();
        JsonObject savedDirection, savedWaypoints, savedMarkers;
        boolean visibility, restored;
        float yaw, pitch;
        Team team, previousTeam;
        OtherClientPlayerEntity teammate;
        CompletableFuture<Void> commands;
        Scenes(ModuleEvidence.Plan plan, MinecraftClient client) { this.plan = plan; this.client = client; }
        void contribute() {
            scene("strip-waypoints", this::begin, () -> {
                var snapshot = CompassMarkers.snapshot();
                plan.assertThat("compass-live-waypoint-owner", snapshot.waypointsEnabled() && snapshot.waypoints().size() >= 3,
                        "Live native owner supplied three deliberately added local waypoints");
                pixel("strip-east", 112, 98, A, true); pixel("strip-south", 182, 98, B, true);
                pixel("strip-west", 252, 98, C, true);
            });
            scene("strip-yaw", () -> client.player.setYaw(90), () -> {
                pixel("rotated-south", 112, 98, B, true); pixel("rotated-west", 182, 98, C, true);
            });
            scene("waypoint-gates", () -> {
                client.player.setYaw(0); points.get(0).visible = false; points.get(1).dimension = -1;
            }, () -> {
                pixel("invisible-waypoint", 112, 98, A, false); pixel("wrong-dimension", 182, 98, B, false);
                pixel("remaining-waypoint", 252, 98, C, true);
            });
            scene("waypoint-owner-hidden", () -> NavigationModules.waypoints.owner.visible = false, () -> {
                pixel("owner-hidden", 252, 98, C, false);
                plan.assertThat("compass-hidden-live-snapshot", !CompassMarkers.snapshot().waypointsEnabled(), "Global Waypoints visibility gates compass markers");
            });
            scene("round-waypoints", () -> {
                NavigationModules.waypoints.owner.visible = true;
                points.get(0).visible = true; points.get(1).dimension = 0;
                direction.hudStyle = DirectionHud.Style.COMPASS;
            }, () -> {
                pixel("round-east", 168, 166, A, true); pixel("round-south", 106, 228, B, true);
                pixel("round-west", 44, 166, C, true);
            });
            scene("round-category-hidden", () -> direction.showWaypoints = false, () -> {
                pixel("round-category-gate", 168, 166, A, false);
            });
            scene("native-teammate", this::addTeammate, () -> {
                var users = CompassMarkers.snapshot().users();
                plan.assertThat("compass-scoreboard-policy", users.size() == 1 && users.getFirst().userId().equals(teammate.getUuidAsString())
                                && !CompassMarkers.snapshot().teamViewEnabled(),
                        "Disposable native scoreboard teammate; no Lunar friends, party or Apollo membership is inferred");
                int face;
                var skin = teammate.getSkinTextures().texture();
                try (var stream = client.getResourceManager().getResource(skin).orElseThrow().getInputStream(); var image = NativeImage.read(stream)) {
                    face = image.getColorArgb(12, 12);
                }
                pixel("native-avatar-face", 151.5, 96, face, true);
                pixel("native-team-line", 151.5, 118, 0xffffffff, true);
            });
            scene("invisible-teammate", () -> teammate.setInvisible(true), () -> {
                plan.assertThat("compass-invisible-native-filter", CompassMarkers.snapshot().users().isEmpty(), "Native isInvisibleTo filter removed the fixture teammate");
                pixel("invisible-team-line", 151.5, 118, 0xffffffff, false);
            });
            scene("local-marker", () -> {
                removeTeammate();
                direction.teammates = DirectionHud.MarkerPosition.NONE;
                direction.externalMarkers = DirectionHud.MarkerPosition.BELOW;
                var settings = NavigationModules.markers.owner.settings;
                settings.enabled = true; settings.visibleDuration = 120; settings.dingVolumeSelf = 0;
                settings.chatNotify = false; settings.lunarNotify = false; settings.dangerMarkerColor = 0xffffffff;
                commands = EvidenceWorld.commands(client, List.of("tp @a 2.5 64 -0.5 0 23"));
            }, () -> {
                var marker = NavigationModules.markers.owner.markers().getFirst();
                plan.assertThat("compass-local-marker-source", marker.description.flag() == Markers.Flag.DANGER
                                && CompassMarkers.snapshot().external().getFirst().icon().equals("lunar:markers/danger.png"),
                        "Actual local marker raycast supplied its imported flag icon");
                // The live raycast can select an entity or block. Project its
                // actual position with the recovered strip equation.
                float offset = DirectionHud.stripOffset(new DirectionHud.Entity(client.player.getX(), client.player.getZ(), client.player.getYaw()),
                        marker.pos.x(), marker.pos.z(), 280, DirectionHud.normalize(client.player.getYaw()), 140);
                icon("danger-icon", "lunar:markers/danger.png", 179.5 + offset, 132.5, 5, 5);
            }, true);
            plan.scene("compass-restore", List.of("direction-hud", "waypoints", "markers"), "native-compass-fixture-restoration",
                    "Remove owned waypoint/team/entity/marker fixtures and restore settings", this::restore, () -> restored, () -> {
                        plan.assertThat("compass-settings-restored", savedDirection.equals(PortableSettings.save(direction))
                                        && savedWaypoints.equals(PortableSettings.save(NavigationModules.waypoints.settings()))
                                        && savedMarkers.equals(PortableSettings.save(NavigationModules.markers.settings())),
                                "Three complete settings objects restored without saving fixture preferences");
                        plan.assertThat("compass-fixtures-removed", points.isEmpty() && teammate == null && team == null,
                                "Only owned local waypoint, native scoreboard and entity fixtures removed");
                        Path output = output(); Files.createDirectories(output);
                         var result = new JsonObject(); result.addProperty("restored", restored); result.add("samples", samples); result.add("icons", icons);
                        Files.writeString(output.resolve("pixels.json"), result.toString());
                    });
        }
        void scene(String name, ModuleEvidence.CheckedAction enter, ModuleEvidence.CheckedAction verify) {
            scene(name, enter, verify, false);
        }
        void scene(String name, ModuleEvidence.CheckedAction enter, ModuleEvidence.CheckedAction verify, boolean marker) {
            plan.scene("compass-" + name, List.of("direction-hud", "waypoints", "markers"), "native-live-snapshot-registered-compass-framebuffer",
                    "Registered compass painter: " + name, enter, () -> {
                        if (commands == null || !commands.isDone()) return false;
                        commands.join();
                        if (marker && NavigationModules.markers.owner.markers().isEmpty()) NavigationModules.markers.place(Markers.Flag.DANGER);
                        return client.currentScreen == null && (!marker || !NavigationModules.markers.owner.markers().isEmpty());
                    }, verify);
        }
        void begin() {
            savedDirection = PortableSettings.save(direction);
            savedWaypoints = PortableSettings.save(NavigationModules.waypoints.settings());
            savedMarkers = PortableSettings.save(NavigationModules.markers.settings());
            visibility = NavigationModules.waypoints.owner.visible;
            yaw = client.player.getYaw(); pitch = client.player.getPitch();
            direction.enabled = true; direction.hudStyle = DirectionHud.Style.NORMAL;
            direction.anchor = Anchor.TOP_LEFT; direction.x = 40; direction.y = 100; direction.scale = 1; direction.width = 280;
            direction.colorEffects.clear(); direction.background = true; direction.backgroundColor = 0xff11131b;
            direction.border = false; direction.showMarkerValue = false; direction.showMarker = false;
            direction.waypoints = DirectionHud.MarkerPosition.ABOVE;
            direction.teammates = DirectionHud.MarkerPosition.NONE; direction.externalMarkers = DirectionHud.MarkerPosition.NONE;
            NavigationModules.waypoints.owner.settings.enabled = true; NavigationModules.waypoints.owner.visible = true;
            NavigationModules.waypoints.owner.settings.waypointBeams = false;
            NavigationModules.waypoints.owner.settings.highlightWaypointBlock = false;
            point("Compass east", 20.5, .5, A); point("Compass south", .5, 20.5, B); point("Compass west", -19.5, .5, C);
            commands = EvidenceWorld.commands(client, List.of("tp @a 0.5 64 0.5 0 2"));
            client.setScreen(null);
        }
        void point(String name, double x, double z, int color) {
            var point = NavigationModules.waypoints.playerLocation();
            point.name = name; point.location = new Waypoint.Vec3(x, 64, z); point.renderConfig.color.value = color;
            point.renderConfig.showText = false;
            NavigationModules.waypoints.manager.waypoints.add(point); points.add(point);
        }
        void addTeammate() {
            direction.hudStyle = DirectionHud.Style.NORMAL; direction.waypoints = DirectionHud.MarkerPosition.NONE;
            direction.teammates = DirectionHud.MarkerPosition.ABOVE;
            previousTeam = client.player.getScoreboardTeam();
            var scoreboard = client.world.getScoreboard();
            team = scoreboard.addTeam("rh_compass_" + UUID.randomUUID().toString().substring(0, 6)); team.setColor(Formatting.WHITE);
            team.setShowFriendlyInvisibles(false);
            teammate = new OtherClientPlayerEntity(client.world, new GameProfile(UUID.fromString("1bc973d2-0788-41f5-a671-70d50077c161"), "CompassFixture"));
            teammate.setId(-200000001); teammate.setPosition(20.5, 64, 20.5);
            client.world.addEntity(teammate);
            scoreboard.addScoreHolderToTeam(client.player.getNameForScoreboard(), team);
            scoreboard.addScoreHolderToTeam(teammate.getNameForScoreboard(), team);
        }
        void removeTeammate() {
            if (teammate != null) { client.world.removeEntity(teammate.getId(), Entity.RemovalReason.DISCARDED); teammate = null; }
            if (team != null) {
                var scoreboard = client.world.getScoreboard(); scoreboard.removeTeam(team); team = null;
                if (previousTeam != null) scoreboard.addScoreHolderToTeam(client.player.getNameForScoreboard(), previousTeam);
            }
        }
        void pixel(String name, double x, double y, int expected, boolean present) throws Exception {
            try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) {
                int px = (int) Math.floor((x + .25) * image.getWidth() / client.getWindow().getScaledWidth());
                int py = (int) Math.floor((y + .25) * image.getHeight() / client.getWindow().getScaledHeight());
                int actual = image.getColorArgb(px, py);
                var sample = new JsonObject(); sample.addProperty("name", name); sample.addProperty("x", px); sample.addProperty("y", py);
                sample.addProperty("expected", expected); sample.addProperty("actual", actual); sample.addProperty("present", present); samples.add(sample);
                plan.assertThat("compass-pixel-" + name, near(actual, expected) == present,
                        "Framebuffer " + px + "," + py + ": expected " + Integer.toHexString(expected) + " present=" + present + ", actual=" + Integer.toHexString(actual));
                Files.createDirectories(output()); image.writeTo(output().resolve(name + ".png"));
            }
        }
        void icon(String name, String resource, double x, double y, double width, double height) throws Exception {
            try (var stream = client.getResourceManager().getResource(net.minecraft.util.Identifier.of(resource)).orElseThrow().getInputStream();
                 var icon = NativeImage.read(stream); var frame = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) {
                double scale = (double) frame.getWidth() / client.getWindow().getScaledWidth();
                int checked = 0, matched = 0;
                for (int py = (int) Math.ceil(y * scale); py < (y + height) * scale; py++)
                    for (int px = (int) Math.ceil(x * scale); px < (x + width) * scale; px++) {
                        int ix = Math.clamp((int) (((px + .5) / scale - x) / width * icon.getWidth()), 0, icon.getWidth() - 1);
                        int iy = Math.clamp((int) (((py + .5) / scale - y) / height * icon.getHeight()), 0, icon.getHeight() - 1);
                        int expected = icon.getColorArgb(ix, iy);
                        if ((expected >>> 24) < 250) continue;
                        checked++; if (near(frame.getColorArgb(px, py), expected)) matched++;
                    }
                plan.assertThat("compass-" + name, checked >= 3 && matched >= checked * .8,
                        "Opaque imported flag texels at the projected compass position: " + matched + "/" + checked);
                var receipt = new JsonObject(); receipt.addProperty("name", name); receipt.addProperty("resource", resource);
                receipt.addProperty("x", x * scale); receipt.addProperty("y", y * scale);
                receipt.addProperty("width", width * scale); receipt.addProperty("height", height * scale);
                receipt.addProperty("checked", checked); receipt.addProperty("matched", matched); icons.add(receipt);
                Files.createDirectories(output()); frame.writeTo(output().resolve(name + ".png"));
            }
        }
        static boolean near(int a, int b) {
            for (int shift : new int[]{0, 8, 16, 24}) if (Math.abs((a >>> shift & 255) - (b >>> shift & 255)) > 3) return false;
            return true;
        }
        Path output() { return Path.of(System.getProperty("renderhud.evidence.output")).resolve("compass"); }
        void restore() {
            if (savedDirection == null || restored) return;
            removeTeammate(); NavigationModules.waypoints.manager.waypoints.removeAll(points); points.clear();
            NavigationModules.markers.owner.clearKeyPressed();
            PortableSettings.load(direction, savedDirection);
            PortableSettings.load(NavigationModules.waypoints.settings(), savedWaypoints);
            PortableSettings.load(NavigationModules.markers.settings(), savedMarkers);
            NavigationModules.waypoints.owner.visible = visibility;
            client.player.setYaw(yaw); client.player.setPitch(pitch); restored = true;
        }
    }
}
