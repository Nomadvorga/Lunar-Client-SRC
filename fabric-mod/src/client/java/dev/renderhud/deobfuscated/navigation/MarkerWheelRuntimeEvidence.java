package dev.renderhud.deobfuscated.navigation;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.markers.Markers;
import dev.renderhud.client.LunarMenuScreen;
import dev.renderhud.client.MenuController;
import dev.renderhud.client.web.WebOsrBackend;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.movement.MovementEvidenceWin32Input;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.lwjgl.glfw.GLFW;

import java.awt.event.KeyEvent;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/** Frozen original wheel with native WebOSR pointer input and owned Win32/GLFW key messages. */
public final class MarkerWheelRuntimeEvidence {
    private MarkerWheelRuntimeEvidence() {}
    private static boolean ownsPointerInput;
    /** The fixture sends native WebOSR events directly; desktop movement is unrelated input. */
    public static boolean ownsPointerInput() { return ownsPointerInput; }
    public static void contribute(ModuleEvidence.Plan plan, MinecraftClient client) {
        var scenes = new Scenes(plan, client); scenes.contribute();
        ClientLifecycleEvents.CLIENT_STOPPING.register(ignored -> scenes.restore());
    }
    private static final class Scenes {
        final ModuleEvidence.Plan plan;
        final MinecraftClient client;
        JsonObject settings;
        Screen parent;
        Screen originalParent;
        MovementEvidenceWin32Input input;
        MenuController menus;
        CompletableFuture<String> evaluation;
        CompletableFuture<Void> commands;
        boolean restored;
        String vanillaMenu;
        int pointerX, pointerY;
        int requestedSegment;
        int opening;
        long releasedSince;
        long lastDiagnostic;
        String sceneName;
        boolean positioned;
        Scenes(ModuleEvidence.Plan plan, MinecraftClient client) { this.plan = plan; this.client = client; }
        void contribute() {
            scene("open-click", () -> { begin(); prepareOpen(0); }, this::ready, () -> {
                plan.assertThat("wheel-original-four-icons", menus.bridge().route().equals("/marker_wheel") && menus.error() == null,
                        "Original frozen wheel rendered all four .segment-hover nodes and relative markers/*.png images");
            });
            scene("click-force", () -> {
                menus.web().mouseButton(WebOsrBackend.MouseButton.LEFT, true, pointerX, pointerY, 0);
                menus.web().mouseButton(WebOsrBackend.MouseButton.LEFT, false, pointerX, pointerY, 0);
            }, this::closed, () -> {
                assertFlag("click-held-key", Markers.Flag.NORMAL);
                 plan.assertThat("wheel-click-while-held", NavigationModules.markerKeyDown(), "force=true click placed while native GLFW G state remained held");
                release();
            });
            scene("reopen-release", () -> prepareOpen(1), this::ready, () -> {});
            scene("release-selection", this::release, this::closed, () -> assertFlag("physical-release", Markers.Flag.DANGER));
            scene("reopen-escape", () -> prepareOpen(2), this::ready, () -> {});
            scene("escape-cancel", () -> client.currentScreen.keyPressed(GLFW.GLFW_KEY_ESCAPE, 0, 0), this::closed, () -> {
                plan.assertThat("wheel-escape-no-placement", NavigationModules.markers.owner.markers().isEmpty(), "Escape cancels the hovered wheel without placing through passive cleanup");
                release();
            });
            scene("reopen-after-cancel", () -> prepareOpen(3), this::ready, () -> {
                plan.assertThat("wheel-stale-cleanup-no-placement", NavigationModules.markers.owner.markers().isEmpty(),
                        "Previous cancellation's passive cleanup cannot place in a new active session");
            });
            scene("release-after-cancel", this::release, this::closed, () -> assertFlag("repeated-session", Markers.Flag.INTEREST));
            scene("open-without-hover", () -> prepareOpen(-1), this::ready, () -> {});
            scene("release-without-hover", this::release, this::closed, () -> {
                plan.assertThat("wheel-empty-selection", NavigationModules.markers.owner.markers().isEmpty(), "No original segment was ever hovered; release closes without a mark callback");
            });
            scene("native-fallback", () -> {
                vanillaMenu = System.getProperty("renderhud.vanillaMenu");
                System.setProperty("renderhud.vanillaMenu", "true");
                NavigationModules.markers.owner.clearKeyPressed(); NavigationModules.markers.openMarkerMenu();
            }, () -> client.currentScreen instanceof NavigationMarkerScreen, () -> {
                plan.assertThat("wheel-native-fallback-flags", client.currentScreen.children().stream().filter(ButtonWidget.class::isInstance).count() == 4,
                        "Unsupported web host uses the native four-flag picker");
            });
            scene("native-fallback-place", () -> {
                client.currentScreen.children().stream().filter(ButtonWidget.class::isInstance).map(ButtonWidget.class::cast)
                        .filter(button -> button.getMessage().getString().equals("Info")).findFirst().orElseThrow().onPress();
            }, this::closed, () -> assertFlag("native-fallback", Markers.Flag.INFO));
            scene("restore", this::restore, () -> restored, () -> {
                plan.assertThat("wheel-restored", settings.equals(PortableSettings.save(NavigationModules.markers.settings()))
                                 && !NavigationModules.markerKeyDown() && client.currentScreen == originalParent,
                        "Owned key released, original marker settings and caller restored");
                Path output = Path.of(System.getProperty("renderhud.evidence.output")).resolve("marker-wheel");
                Files.createDirectories(output); var result = new JsonObject(); result.addProperty("restored", true);
                 result.addProperty("input", "Frozen original React component; WebOSR native mouse; synthetic Win32 key messages target the owned HWND and update the real GLFW key state, without global keyboard injection");
                Files.writeString(output.resolve("restored.json"), result.toString());
            });
        }
        void scene(String name, ModuleEvidence.CheckedAction enter, java.util.function.BooleanSupplier ready, ModuleEvidence.CheckedAction verify) {
            plan.scene("wheel-" + name, List.of("markers"), "frozen-original-wheel-native-input-lifecycle", "Original wheel: " + name,
                    () -> { sceneName = name; evaluation = null; enter.run(); }, () -> {
                        boolean result = ready.getAsBoolean();
                        if (!result && System.nanoTime() - lastDiagnostic > 2_000_000_000L) {
                            lastDiagnostic = System.nanoTime();
                            System.out.println("WHEEL_WAIT " + sceneName + " stage=" + opening + " focus=" + client.isWindowFocused()
                                    + " held=" + NavigationModules.markerKeyDown() + " parent=" + (parent == null ? "null" : parent.getClass().getSimpleName())
                                    + " current=" + (client.currentScreen == null ? "null" : client.currentScreen.getClass().getSimpleName())
                                     + " eval=" + (evaluation == null ? "null" : evaluation.isDone() ? evaluation.join() : "pending")
                                     + " route=" + (menus == null ? "null" : menus.bridge().route())
                                     + " error=" + (menus == null ? "null" : menus.error())
                                     + " hold=" + NavigationModules.markers.owner.heldSince());
                        }
                        return result;
                    }, verify);
        }
        void begin() throws Exception {
            settings = PortableSettings.save(NavigationModules.markers.settings());
            originalParent = client.currentScreen;
            client.setScreen(null); parent = client.currentScreen;
            vanillaMenu = System.getProperty("renderhud.vanillaMenu");
            input = new MovementEvidenceWin32Input(client.getWindow().getHandle());
            ownsPointerInput = true;
            var s = NavigationModules.markers.owner.settings;
            s.enabled = true; s.dingVolumeSelf = 0; s.chatNotify = false; s.lunarNotify = false; s.visibleDuration = 120;
            commands = EvidenceWorld.commands(client, List.of("tp @a 2.5 64 -0.5 0 23"));
        }
        void prepareOpen(int segment) {
            NavigationModules.markers.owner.clearKeyPressed();
            release();
            requestedSegment = segment; opening = 1; releasedSince = 0;
        }
        void position(int segment) {
            menus = ((LunarMenuScreen) client.currentScreen).controller();
            int width = client.getWindow().getFramebufferWidth(), height = client.getWindow().getFramebufferHeight();
            pointerX = width / 2 + (segment == 1 ? 120 : segment == 3 ? -120 : 0);
            pointerY = height / 2 + (segment == 0 ? -120 : segment == 2 ? 120 : 0);
            positioned = false;
        }
        boolean ready() {
            if (commands == null || !commands.isDone()) return false;
            commands.join();
            if (opening == 1) {
                if (NavigationModules.markerKeyDown()) { releasedSince = 0; return false; }
                // Win32 posts are asynchronous. Keep key-up observable across normal
                // navigation ticks before queueing the next down, including after Escape.
                // Posting up/down in adjacent scene callbacks can hide that edge from
                // the hold dispatcher and correctly leave the held key consumed.
                if (releasedSince == 0) releasedSince = System.nanoTime();
                if (System.nanoTime() - releasedSince < 150_000_000L) return false;
                System.out.println("WHEEL_KEY " + input.key(KeyEvent.VK_G, true, false));
                opening = 2; return false;
            }
            if (opening == 2) {
                if (!(client.currentScreen instanceof LunarMenuScreen)) return false;
                opening = 0; position(requestedSegment);
            }
            if (!(client.currentScreen instanceof LunarMenuScreen) || menus.web() == null || !menus.web().isReady()) return false;
            if (evaluation == null) {
                evaluation = menus.web().evaluate("JSON.stringify(document.querySelectorAll('.segment-hover').length===4"
                        + "&&Array.from(document.querySelectorAll('img[src^=\"markers/\"]')).filter(e=>e.complete&&e.naturalWidth>0).length===4)");
                return false;
            }
            if (!evaluation.isDone()) return false;
            if (!"true".equals(evaluation.join())) { evaluation = null; return false; }
            if (!positioned) {
                positioned = true;
                // Native WebOSR input, without warping the desktop's shared cursor.
                if (requestedSegment >= 0) menus.web().mouseMove(pointerX, pointerY, 0);
                if (Boolean.getBoolean("renderhud.evidence.wheelTrace")) System.out.println("WHEEL_POINTER fixture segment="
                        + requestedSegment + " x=" + pointerX + " y=" + pointerY);
                return false;
            }
            return true;
        }
        boolean closed() { return client.currentScreen == parent; }
        void assertFlag(String name, Markers.Flag expected) {
            var markers = NavigationModules.markers.owner.markers();
            plan.assertThat("wheel-" + name, markers.size() == 1 && markers.getFirst().description.flag() == expected,
                    "Expected one " + expected + " local marker; actual=" + markers.stream().map(marker -> marker.description.flag()).toList());
        }
        void release() { if (input != null) System.out.println("WHEEL_KEY " + input.key(KeyEvent.VK_G, false, true)); }
        void restore() {
            if (settings == null || restored) return;
            ownsPointerInput = false;
            release(); client.setScreen(originalParent); NavigationModules.markers.owner.clearKeyPressed();
            PortableSettings.load(NavigationModules.markers.settings(), settings);
            if (vanillaMenu == null) System.clearProperty("renderhud.vanillaMenu"); else System.setProperty("renderhud.vanillaMenu", vanillaMenu);
            restored = true;
        }
    }
}
