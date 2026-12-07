package dev.renderhud.client;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.core.HudPlacement;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.evidence.OwnCodeAccess;
import dev.renderhud.deobfuscated.navigation.NavigationEvidence;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/** Real movement screen input, owner persistence and repaint checks in the isolated evidence world. */
public final class NativeHudEvidence {
    private static final List<String> IDS = List.of("fps", "coordinates", "direction-hud", "armor-status", "cooldowns",
            "keystrokes", "totem-counter", "item-counter", "stopwatch", "audio-subtitles", "waila");

    private NativeHudEvidence() {}

    public static void contribute(ModuleEvidence.Plan plan) {
        var scenes = new Scenes(plan);
        scenes.contribute();
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            try { scenes.restore(); }
            catch (Exception failure) { throw new IllegalStateException("HUD evidence restoration failed", failure); }
        });
    }

    private static final class Scenes {
        final ModuleEvidence.Plan plan;
        final MinecraftClient client = MinecraftClient.getInstance();
        final PortableModuleRegistry registry = PortableModuleRegistry.instance();
        final Map<ModuleBridge, JsonObject> saved = new LinkedHashMap<>();
        final Map<String, byte[]> files = new LinkedHashMap<>();
        HudEditorScreen editor;
        PortableHudEditor.State moved;
        HudPlacement before;
        String featureId;
        boolean subtitles, restored;
        CompletableFuture<Void> commands;

        Scenes(ModuleEvidence.Plan plan) { this.plan = plan; }

        void contribute() {
            for (String id : IDS) {
                plan.scene("delivery-hud-" + id + "-drag", List.of(id), "live-world-editor-with-synthetic-mouse-input",
                        "Recovered painter supplies the selectable box; real mouse handlers move and persist its owning module",
                        () -> open(id), () -> client.currentScreen == editor && !elements(id).isEmpty(), () -> drag(id));
                plan.scene("delivery-hud-" + id + "-reload", List.of(id), "live-world-editor-after-config-reload",
                        "Reload the saved owner document and reopen the real editor; verify both placement state and painted bounds",
                        () -> reload(id), () -> client.currentScreen == editor && !elements(id).isEmpty(), () -> {
                            var element = elements(id).stream().filter(value -> value.id().equals(featureId)).findFirst().orElseThrow();
                            plan.assertThat("delivery-" + id + "-reloaded-placement", moved.equals(element.live().get()),
                                    "Anchor, offsets, scale and enabled state survive owner load and screen reopen: " + moved);
                            plan.assertThat("delivery-" + id + "-repainted-position", Math.abs(before.screenX() - element.drawn().screenX()) > 2
                                            || Math.abs(before.screenY() - element.drawn().screenY()) > 2,
                                    "Recovered painter drew the moved HUD at " + element.drawn());
                        });
            }
            plan.scene("delivery-waila-chat", List.of("waila"), "server-target-with-moved-hud-in-chat",
                    "The moved WAILA owner renders the real chest target while vanilla ChatScreen is open",
                    () -> {
                        editor.close();
                        commands = EvidenceWorld.commands(client, List.of("tp @a 2.5 64 -0.5 0 23"));
                        client.setScreen(new ChatScreen(""));
                        NavigationEvidence.resetWailaChat();
                    }, () -> commands.isDone() && NavigationEvidence.wailaChatPlacement() != null,
                    () -> {
                        commands.join();
                        var placement = NavigationEvidence.wailaChatPlacement();
                        var hud = (dev.lunarmodules.core.HudSettings) ((Map<?, ?>) registry.find("waila").settings()).get("hud");
                        var expected = dev.lunarmodules.core.HudPlacement.calculate(hud.anchor,
                                client.getWindow().getScaledWidth(), client.getWindow().getScaledHeight(),
                                placement.width(), placement.height(), hud.x, hud.y, hud.scale);
                        plan.assertThat("delivery-waila-chat-shared-owner", client.currentScreen instanceof ChatScreen
                                        && Math.abs(placement.x() - expected.x()) < .01 && Math.abs(placement.y() - expected.y()) < .01,
                                "Actual chat HUD placement matches the editor's persisted owner: " + placement);
                    });
            plan.scene("delivery-hud-restore", IDS, "live-world-hud-evidence-restoration",
                    "Restore all owner settings and their original configuration bytes after movement checks",
                    this::restore, () -> restored, () -> {
                        for (var entry : saved.entrySet()) if (IDS.contains(entry.getKey().id()))
                            plan.assertThat("delivery-restored-owner-" + entry.getKey().id(), entry.getValue().equals(entry.getKey().save()),
                                    "Full owner codec, including dynamic children, restored after movement checks");
                        for (var entry : files.entrySet()) plan.assertThat("delivery-restored-file-" + entry.getKey(),
                                entry.getValue() == null ? !Files.exists(file(entry.getKey()))
                                        : java.util.Arrays.equals(entry.getValue(), Files.readAllBytes(file(entry.getKey()))),
                                "Original config bytes restored after synthetic input");
                    });
        }

        void open(String id) throws Exception {
            if (saved.isEmpty()) {
                for (var bridge : registry.entries()) saved.put(bridge, bridge.save().deepCopy());
                for (String module : IDS) files.put(module, Files.exists(file(module)) ? Files.readAllBytes(file(module)) : null);
                subtitles = client.options.getShowSubtitles().getValue();
                client.options.getShowSubtitles().setValue(true);
            }
            for (var bridge : registry.entries()) bridge.enabled(bridge.id().equals(id));
            if (id.equals("stopwatch")) dev.renderhud.deobfuscated.hud.AdditionalHudModules.stopwatch().addStopwatch(System.currentTimeMillis());
            if (id.equals("item-counter")) {
                var counter = dev.renderhud.deobfuscated.hud.AdditionalHudModules.itemCounter();
                String key = counter.catalog().keySet().stream().filter(value -> value.equals("minecraft:diamond")).findFirst().orElseThrow();
                counter.select(key, true);
                counter.children().get(key).setEnabled(true);
                counter.onInventoryChanged();
            }
            RenderHudClient.instance().openHudEditor();
            if (!(client.currentScreen instanceof HudEditorScreen screen)) throw new IllegalStateException("Public HUD editor route failed");
            editor = screen;
        }

        void drag(String id) throws Exception {
            var element = elements(id).getFirst();
            featureId = element.id(); before = element.drawn();
            var initial = element.live().get();
            double[] point = editor.smokeDragPoint(element);
            double x = point[0], y = point[1];
            double dx = x > editor.width * .65 ? -47 : 47, dy = y > editor.height * .65 ? -31 : 31;
            editor.mouseClicked(x, y, 0);
            editor.mouseDragged(x + dx, y + dy, 0, dx, dy);
            editor.mouseReleased(x + dx, y + dy, 0);
            moved = element.live().get();
            plan.assertThat("delivery-" + id + "-mouse-drag", !initial.equals(moved),
                    "Screen handlers changed recovered owner from " + initial + " to " + moved);
            JsonObject disk = JsonParser.parseString(Files.readString(file(id))).getAsJsonObject();
            plan.assertThat("delivery-" + id + "-saved-owner", registry.find(id).save().equals(disk.getAsJsonObject("settings")),
                    "Release wrote the owning module's full registry codec");
        }

        void reload(String id) throws Exception {
            editor.close();
            var bridge = registry.find(id);
            JsonObject disk = JsonParser.parseString(Files.readString(file(id))).getAsJsonObject().getAsJsonObject("settings");
            bridge.load(saved.get(bridge).deepCopy());
            bridge.load(disk);
            RenderHudClient.instance().openHudEditor();
            editor = (HudEditorScreen) client.currentScreen;
        }

        @SuppressWarnings("unchecked")
        List<HudEditorElements.Element> elements(String id) {
            if (editor == null) return List.of();
            try {
                return ((List<HudEditorElements.Element>) OwnCodeAccess.field(editor, "elements")).stream()
                        .filter(element -> element.moduleId().equals(id) && element.live() != null).toList();
            } catch (Exception failure) { throw new IllegalStateException(failure); }
        }

        Path file(String id) { return client.runDirectory.toPath().resolve("config/renderhud-portable/" + id + ".json"); }

        void restore() throws Exception {
            if (saved.isEmpty() || restored) return;
            client.setScreen(null);
            for (var entry : saved.entrySet()) entry.getKey().load(entry.getValue().deepCopy());
            for (var entry : files.entrySet()) {
                if (entry.getValue() == null) Files.deleteIfExists(file(entry.getKey()));
                else Files.write(file(entry.getKey()), entry.getValue());
            }
            client.options.getShowSubtitles().setValue(subtitles);
            restored = true;
        }
    }
}
