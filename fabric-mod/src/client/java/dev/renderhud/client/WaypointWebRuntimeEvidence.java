package dev.renderhud.client;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.lunarmodules.modules.waypoints.WaypointManager;
import dev.renderhud.client.web.WebOsrBackend;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.navigation.LunarWaypointPages;
import dev.renderhud.deobfuscated.navigation.NavigationModules;
import dev.renderhud.deobfuscated.navigation.WaypointCatalogModel;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.ScreenTexts;
import org.lwjgl.glfw.GLFW;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/** Original frozen React waypoint editor, native WebOSR input and the real persisted navigation owner. */
public final class WaypointWebRuntimeEvidence {
    private WaypointWebRuntimeEvidence() {}

    public static void contribute(ModuleEvidence.Plan plan) {
        var scenes = new Scenes(plan); scenes.contribute();
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            try { scenes.restore(); }
            catch (Exception failure) { throw new IllegalStateException("Web waypoint restoration failed", failure); }
        });
    }

    private static final class Scenes {
        static final String NAME = "Runtime web waypoint", RENAMED = "Edited web waypoint";
        static final String NAME_INPUT = "document.querySelector('input[placeholder=\"Enter waypoint name...\"]')";
        static final String HEX_INPUT = "document.querySelector('input[placeholder=\"#000000\"]')";
        static final String EDIT_READY = "['Edit Waypoint','Name','Group','Coordinates','Dimension','Display Options',"
                + "'Show Text','Show Beam','Highlight Block','Show Distance','Created today','Delete','Save']"
                + ".every(t=>document.body.textContent.includes(t))";
        static final int EDIT_COLOR = 0xFF3366CC;
        final ModuleEvidence.Plan plan;
        final MinecraftClient client = MinecraftClient.getInstance();
        final Map<Path, byte[]> files = new LinkedHashMap<>();
        MenuController menus;
        WaypointManager manager;
        ModuleBridge bridge;
        JsonObject settings;
        JsonObject originalOwner, beforeOwner;
        byte[] beforeDisk;
        List<Waypoint> beforeWaypoints;
        List<Waypoint.Group> beforeGroups;
        List<Waypoint> originalWaypoints;
        List<Waypoint.Group> originalGroups;
        Map<String, Integer> dimensions;
        int sort, deaths;
        String loaded;
        Waypoint created;
        CompletableFuture<String> evaluation;
        String script;
        String currentScene, lastDom = "null", lastInput = "null";
        boolean readinessDump, waitingDump;
        long readinessStarted;
        boolean restored;
        LunarModsScreen parent;
        Screen stagedScreen, deleteSource;
        Waypoint.Vec3 currentLocation;
        int currentDimension;
        int originalColor;

        Scenes(ModuleEvidence.Plan plan) { this.plan = plan; }

        void contribute() {
            scene("catalog-tab", () -> {
                save();
                parent = new LunarModsScreen(null, () -> {});
                client.setScreen(parent);
                // Use the screen's actual measured layout so font metrics cannot shift the tab click.
                var field = LunarModsScreen.class.getDeclaredField("layout"); field.setAccessible(true);
                var layout = (dev.renderhud.menu.ModBrowserLayout) field.get(parent);
                var rect = layout.transform().toViewport(layout.headerTabs().get(2));
                parent.mouseClicked(rect.x() + rect.width() / 2, rect.y() + rect.height() / 2, 0);
                parent.mouseReleased(rect.x() + rect.width() / 2, rect.y() + rect.height() / 2, 0);
                menus = ((LunarMenuScreen) client.currentScreen).controller();
            }, () -> condition("document.body.textContent.includes('Waypoints') && !document.body.textContent.includes('Create Waypoint')"),
                    () -> plan.assertThat("waypoint-web-tab-route", client.currentScreen instanceof LunarMenuScreen
                            && menus.bridge().bootstrap().toString().contains("/navigator"),
                            "Actual native WAYPOINTS tab opens the frozen original Navigator"));
            scene("catalog-parent", () -> client.currentScreen.close(), () -> client.currentScreen == parent,
                    () -> plan.assertThat("waypoint-web-parent-navigation", client.currentScreen == parent,
                            "Closing original Navigator returns to the same native MODS parent"));
            scene("open-create", () -> {
                LunarWaypointScreenOpener.open(null, LunarWaypointPages.addAt(12.5, 65, -7.25));
                menus = ((LunarMenuScreen) client.currentScreen).controller();
            }, () -> condition("document.body.textContent.includes('Create Waypoint') && !!document.querySelector('input[placeholder=\"Enter waypoint name...\"]')"), () -> {
                plan.assertThat("waypoint-web-original-create", client.currentScreen instanceof LunarMenuScreen,
                        "The original bundled /configure_waypoint component is rendered by the game's embedded WebOSR engine");
                dump("create");
            });
            input("name", NAME_INPUT, NAME);
            input("x", axis("x"), "23.5");
            input("y", axis("y"), "68");
            input("z", axis("z"), "-11.25");
            click("beam-toggle", "Show Beam", () -> plan.assertThat("waypoint-web-staged", manager.waypoints.size() == originalWaypoints.size(),
                    "Native browser text/coordinate/checkbox input remains staged until Create"));
            click("create-save", "Create", () -> {
                created = manager.waypoints.stream().filter(value -> value.name.equals(NAME)).findFirst()
                        .orElseThrow(() -> new IllegalStateException("Created name missing: " + diagnostics()));
                plan.assertThat("waypoint-web-create-owner", created.location.equals(new Waypoint.Vec3(23.5, 68, -11.25))
                                && !created.renderConfig.showBeam && !created.handledByServer,
                        "Original Create button committed native browser input to the real owner: " + manager.ui(created));
                plan.assertThat("waypoint-web-create-disk", diskContains(NAME), "Original Create button wrote waypoints.json");
                assertOwnerDisk("create");
            });
            scene("open-edit", () -> {
                LunarWaypointScreenOpener.open(null, new WaypointCatalogModel(NavigationModules.waypointHost()).editor(created));
                menus = ((LunarMenuScreen) client.currentScreen).controller();
            }, () -> condition(EDIT_READY), () -> {
                plan.assertThat("waypoint-web-original-edit", client.currentScreen instanceof LunarMenuScreen,
                        "Edit Waypoint modal contains Name, Group, Coordinates, Dimension, Display Options, Delete and Save"); dump("edit");
            });
            input("rename", NAME_INPUT, RENAMED);
            click("color-open", "Change", () -> {});
            scene("color-picker", () -> {}, () -> condition(HEX_INPUT + " && document.body.textContent.includes('Chroma')"
                    + " && document.body.textContent.includes('Favorites')"), () -> {
                originalColor = created.renderConfig.color.value;
                plan.assertThat("waypoint-web-original-color-picker", client.currentScreen instanceof LunarMenuScreen,
                        "Native Change click opened the frozen Color/Chroma picker with HEX input and palette");
                dump("color-picker");
            });
            input("color-hex", HEX_INPUT, "#FF3366CC");
            // Click the actual picker cross, located through its original read-only component props.
            clickElement("color-close", control("typeof p.onClickOutside==='function' && p.isOpen!==undefined",
                    "typeof p.onMouseDown==='function' && p['data-no-drag'] && p.children && !Array.isArray(p.children)"), () -> {});
            scene("color-staged", () -> {}, () -> condition("!" + HEX_INPUT + " && " + EDIT_READY), () -> {
                plan.assertThat("waypoint-web-color-staged", created.renderConfig.color.value == originalColor,
                        "HEX edits remain in the original mounted form until Save");
            });
            // Use the original dimension dropdown and menu option; introspection only locates DOM nodes.
            clickElement("dimension-open", dimensionControl(), () -> {});
            clickElement("dimension-nether", dimensionOption("-1"), () -> {});
            scene("dimension-staged", () -> {}, () -> condition(formValue("dimension") + "==='-1'"), () ->
                    plan.assertThat("waypoint-web-dimension-staged", created.dimension == 0,
                            "Original Dimension menu changed the draft only; owner remains in Overworld"));
            clickElement("set-current", leaf("Set to current"), () -> {} , () -> {
                Waypoint player = NavigationModules.waypointHost().playerLocation();
                if (player == null) throw new IllegalStateException("Set to current requires the live player");
                currentLocation = rounded(player.location);
                currentDimension = player.dimension;
            });
            scene("current-coordinates", () -> {}, () -> condition("[" + axis("x") + "," + axis("y") + "," + axis("z")
                    + "].every(e=>e && Number.isFinite(Number(e.value))) && " + formValue("dimension") + "===" + json(Integer.toString(currentDimension))), () -> {
                // The next scene captures and compares actual field values after React has handled the click.
                plan.assertThat("waypoint-web-current-staged", created.location.equals(new Waypoint.Vec3(23.5, 68, -11.25)),
                        "Set to current stages coordinates without committing the owner");
            });
            values("current-values", "JSON.stringify([" + axis("x") + "," + axis("y") + "," + axis("z") + "].map(e=>Number(e.value)))", () -> {
                var values = JsonParser.parseString(evaluation.join()).getAsJsonArray();
                plan.assertThat("waypoint-web-set-current-values", values.size() == 3
                                && near(values.get(0).getAsDouble(), currentLocation.x())
                                && near(values.get(1).getAsDouble(), currentLocation.y())
                                && near(values.get(2).getAsDouble(), currentLocation.z()),
                        "Actual X/Y/Z fields equal the live player rounded by the original button: expected=" + currentLocation
                                + ", actual=" + values);
            });
            values("edit-before-save", draftSnapshot(), () -> {
                lastInput = evaluation.join();
                JsonObject draft = JsonParser.parseString(lastInput).getAsJsonObject();
                plan.assertThat("waypoint-web-save-dom-name", RENAMED.equals(draft.get("name").getAsString()),
                        "Exact settled DOM name immediately before Save: " + lastInput + "; " + diagnostics());
                dump("edit-before-save");
            });
            click("edit-save", "Save", () -> {
                plan.assertThat("waypoint-web-edit-identity", manager.waypoints.contains(created) && created.name.equals(RENAMED),
                        "Original Save must retain identity and the full renamed DOM value. " + diagnostics());
                plan.assertThat("waypoint-web-edit-color", colorNear(created.renderConfig.color.value, EDIT_COLOR),
                        "Original native HEX input persisted through Save: expected=FF3366CC, actual="
                                + Integer.toHexString(created.renderConfig.color.value));
                plan.assertThat("waypoint-web-edit-location", created.location.equals(currentLocation) && created.dimension == currentDimension,
                        "Set to current coordinates/dimension persisted: " + manager.ui(created));
                plan.assertThat("waypoint-web-edit-disk", diskContains(RENAMED) && !diskContains(NAME), "Rename persisted without a duplicate old key");
                assertOwnerDisk("edit");
            });
            scene("reopen-edit", () -> {
                openEditor();
            }, () -> condition(EDIT_READY + " && " + NAME_INPUT + ".value===" + json(RENAMED)), () -> {
                plan.assertThat("waypoint-web-reopened-owner", created.name.equals(RENAMED)
                                && colorNear(created.renderConfig.color.value, EDIT_COLOR),
                        "Reopened original editor reads persisted owner name and HEX color: " + diagnostics());
                remember();
            });
            input("cancel-rename", NAME_INPUT, "Unsaved web waypoint");
            clickElement("cancel-close", editorClose(), () -> {
                plan.assertThat("waypoint-web-cancel-close", client.currentScreen == null,
                        "Native click on the original modal X closes the unsaved editor");
                assertUnchanged("cancel");
            });
            scene("duplicate-open", () -> {
                LunarWaypointScreenOpener.open(null, LunarWaypointPages.addAt(99, 72, -99));
                menus = ((LunarMenuScreen) client.currentScreen).controller();
            }, () -> condition("document.body.textContent.includes('Create Waypoint') && " + NAME_INPUT), () -> {});
            input("duplicate-fixture-name", NAME_INPUT, NAME);
            click("duplicate-fixture-create", "Create", () -> {
                plan.assertThat("waypoint-web-duplicate-fixture", manager.waypoints.stream().anyMatch(w -> w != created
                                && w.name.equals(NAME) && w.server.equals(created.server) && w.world.equals(created.world)),
                        "Second native Create supplies a real conflicting name in the same connection/world");
                assertOwnerDisk("duplicate-fixture");
            });
            scene("duplicate-edit", () -> {
                openEditor(); stagedScreen = client.currentScreen; remember();
            }, () -> condition(EDIT_READY), () -> {});
            input("duplicate-name", NAME_INPUT, NAME);
            click("duplicate-save", "Save", () -> {});
            scene("duplicate-retained", () -> {}, () -> condition(EDIT_READY + " && "
                    + NAME_INPUT + ".value===" + json(NAME)), () -> {
                plan.assertThat("waypoint-web-duplicate-mounted", client.currentScreen == stagedScreen,
                        "Rejected duplicate-name Save retains the same mounted Edit draft and typed name");
                assertUnchanged("duplicate"); dump("duplicate-rejected");
            });
            scene("duplicate-cancel", () -> {
                // Real native Escape also exercises parent cancellation after failed validation.
                if (client.currentScreen != null) client.currentScreen.keyPressed(GLFW.GLFW_KEY_ESCAPE, 0, 0);
            }, () -> client.currentScreen == null, () -> assertUnchanged("duplicate-cancel"));
            scene("delete-reopen", () -> {
                NavigationModules.waypointHost().settings().confirmDelete = true;
                openEditor(); deleteSource = client.currentScreen; remember();
            }, () -> condition(EDIT_READY + " && " + NAME_INPUT + ".value===" + json(RENAMED)), () -> {});
            click("delete", "Delete", () -> {
                plan.assertThat("waypoint-web-delete-confirmation", client.currentScreen instanceof ConfirmScreen,
                        "Original Delete button opens the real native ConfirmScreen");
                assertUnchanged("delete-pending");
            });
            confirm("delete-cancel", false);
            scene("delete-cancel-return", () -> {}, () -> condition(EDIT_READY), () -> {
                plan.assertThat("waypoint-web-delete-cancel-parent", client.currentScreen == deleteSource,
                        "Native No mouse click returns to the same original editor");
                assertUnchanged("delete-cancel");
            });
            click("delete-again", "Delete", () -> plan.assertThat("waypoint-web-delete-confirmation-again",
                    client.currentScreen instanceof ConfirmScreen, "Second Delete opens native confirmation again"));
            confirm("delete-accept", true);
            scene("delete-committed", () -> {}, () -> client.currentScreen == null, () -> {
                plan.assertThat("waypoint-web-delete-owner", !manager.waypoints.contains(created), "Original Delete button removed the real waypoint");
                plan.assertThat("waypoint-web-delete-disk", !diskContains(RENAMED), "Deletion persisted to waypoints.json");
                assertOwnerDisk("delete");
            });
            scene("restore", this::restore, () -> restored, () -> {
                plan.assertThat("waypoint-web-restored-owner", manager.waypoints.equals(java.util.Set.copyOf(originalWaypoints))
                                && manager.groups.equals(java.util.Set.copyOf(originalGroups)) && settings.equals(bridge.save())
                                && originalOwner.equals(owner()) && dimensions.equals(manager.dimensions)
                                && sort == manager.sortIndex && deaths == manager.totalDeaths.get()
                                && java.util.Objects.equals(loaded, manager.loadedWorld),
                        "Original owner objects and full settings codec restored after web input checks");
                for (var entry : files.entrySet()) plan.assertThat("waypoint-web-restored-" + entry.getKey().getFileName(),
                        java.util.Arrays.equals(entry.getValue(), Files.readAllBytes(entry.getKey())), "Original configuration bytes restored");
            });
        }

        void scene(String id, ModuleEvidence.CheckedAction enter, java.util.function.BooleanSupplier ready,
                   ModuleEvidence.CheckedAction verify) {
            plan.scene("waypoint-web-" + id, List.of("waypoints"), "live-world-original-frozen-web-ui-native-browser-input",
                    "Original Waypoint modal: " + id,
                    () -> {
                        evaluation = null; script = null; currentScene = id;
                        readinessDump = false; waitingDump = false; readinessStarted = System.nanoTime();
                        enter.run();
                        // Preserve owner/disk evidence even if WebOSR never becomes ready to answer a DOM probe.
                        String host = diagnostics();
                        CompletableFuture.runAsync(() -> writeSnapshot(id + "-readiness-host", host));
                    }, () -> {
                        // Request diagnostics before readiness can time out; callbacks must never join the UI thread.
                        if (menus != null && menus.web() != null && menus.web().isReady()) {
                            if (!readinessDump) { readinessDump = true; dump(id + "-readiness-start"); }
                            if (!waitingDump && System.nanoTime() - readinessStarted > 5_000_000_000L) {
                                waitingDump = true; dump(id + "-readiness-waiting");
                            }
                        }
                        return ready.getAsBoolean();
                    }, () -> {
                        try { verify.run(); }
                        catch (Exception | AssertionError failure) {
                            dump(id + "-verification-failure");
                            System.err.println("WAYPOINT_WEB_FAILURE " + id + " " + diagnostics());
                            throw failure;
                        }
                    });
        }

        void input(String id, String selector, String text) {
            int[] phase = {0}, cursor = {0}, codes = text.codePoints().toArray();
            scene(id, () -> { phase[0] = 0; cursor[0] = 0; script = point(selector); }, () -> {
                if (phase[0] == 0) {
                    if (!pointerReady()) return false;
                    clickPoint(); phase[0] = 1; return false;
                }
                if (phase[0] == 1) {
                    var web = menus.web();
                    web.key(GLFW.GLFW_KEY_LEFT_CONTROL, 0, GLFW.GLFW_PRESS, GLFW.GLFW_MOD_CONTROL);
                    key(GLFW.GLFW_KEY_A, GLFW.GLFW_MOD_CONTROL);
                    web.key(GLFW.GLFW_KEY_LEFT_CONTROL, 0, GLFW.GLFW_RELEASE, 0);
                    // All tested fields are single-line. This native selection also covers a prefilled rename.
                    key(GLFW.GLFW_KEY_HOME, 0);
                    web.key(GLFW.GLFW_KEY_LEFT_SHIFT, 0, GLFW.GLFW_PRESS, GLFW.GLFW_MOD_SHIFT);
                    key(GLFW.GLFW_KEY_END, GLFW.GLFW_MOD_SHIFT);
                    web.key(GLFW.GLFW_KEY_LEFT_SHIFT, 0, GLFW.GLFW_RELEASE, 0);
                    phase[0] = 2; return false;
                }
                if (cursor[0] < codes.length) {
                    // One native CHAR per client tick lets the original controlled input commit every update.
                    menus.web().character(codes[cursor[0]++], 0); return false;
                }
                return true;
            }, () -> {});
            values(id + "-value", "(()=>{const e=" + selector
                    + ";return JSON.stringify(e?{value:e.value,selectionStart:e.selectionStart,selectionEnd:e.selectionEnd,"
                    + "focused:document.activeElement===e}:null);})()", () -> {
                lastInput = evaluation.join();
                var value = JsonParser.parseString(lastInput);
                plan.assertThat("waypoint-web-input-" + id, value.isJsonObject()
                                && text.equals(value.getAsJsonObject().get("value").getAsString()),
                        "Settled original DOM value after native mouse/selection/CHAR input: expected=" + json(text)
                                + ", actual=" + lastInput + "; " + diagnostics());
            });
        }

        void click(String id, String text, ModuleEvidence.CheckedAction verify) {
            clickElement(id, leaf(text), verify);
        }

        void clickElement(String id, String selector, ModuleEvidence.CheckedAction verify) {
            clickElement(id, selector, verify, () -> {});
        }

        void clickElement(String id, String selector, ModuleEvidence.CheckedAction verify, ModuleEvidence.CheckedAction before) {
            // Dispatch in ready(), then allow the coordinator's four settled ticks for React + host persistence.
            boolean[] sent = {false};
            scene(id, () -> { sent[0] = false; before.run(); script = point(selector); }, () -> {
                if (sent[0]) return true;
                if (!pointerReady()) return false;
                clickPoint(); sent[0] = true; return false;
            }, verify);
        }

        void values(String id, String javascript, ModuleEvidence.CheckedAction verify) {
            scene(id, () -> script = javascript, () -> {
                if (menus == null || menus.web() == null || !menus.web().isReady()) return false;
                if (evaluation == null) { evaluation = menus.web().evaluate(script); return false; }
                return evaluation.isDone();
            }, verify);
        }

        void key(int key, int modifiers) {
            menus.web().key(key, 0, GLFW.GLFW_PRESS, modifiers);
            menus.web().key(key, 0, GLFW.GLFW_RELEASE, modifiers);
        }

        void openEditor() {
            if (created == null) throw new IllegalStateException("No created waypoint to reopen: " + diagnostics());
            LunarWaypointScreenOpener.open(null, new WaypointCatalogModel(NavigationModules.waypointHost()).editor(created));
            menus = ((LunarMenuScreen) client.currentScreen).controller();
        }

        void confirm(String id, boolean accept) {
            boolean[] sent = {false};
            scene(id, () -> sent[0] = false, () -> {
                if (sent[0]) return true;
                if (!(client.currentScreen instanceof ConfirmScreen screen)) return false;
                String caption = (accept ? ScreenTexts.YES : ScreenTexts.NO).getString();
                var button = screen.children().stream().filter(ButtonWidget.class::isInstance).map(ButtonWidget.class::cast)
                        .filter(value -> value.active && value.visible && caption.equals(value.getMessage().getString()))
                        .findFirst().orElse(null);
                if (button == null) return false;
                double x = button.getX() + button.getWidth() / 2.0, y = button.getY() + button.getHeight() / 2.0;
                screen.mouseClicked(x, y, 0); screen.mouseReleased(x, y, 0);
                sent[0] = true; return false;
            }, () -> plan.assertThat("waypoint-web-" + id + "-native-mouse", !(client.currentScreen instanceof ConfirmScreen),
                    "Real ConfirmScreen " + (accept ? "Yes" : "No") + " button received mouse press/release"));
        }

        boolean pointerReady() {
            if (menus == null || menus.web() == null || !menus.web().isReady()) return false;
            if (evaluation == null) { evaluation = menus.web().evaluate(script); return false; }
            if (!evaluation.isDone()) return false;
            String value = evaluation.join();
            if (value == null || value.equals("null")) { evaluation = null; return false; }
            return true;
        }

        void clickPoint() {
            var point = JsonParser.parseString(evaluation.join()).getAsJsonObject();
            int x = point.get("x").getAsInt(), y = point.get("y").getAsInt();
            menus.web().mouseMove(x, y, 0);
            menus.web().mouseButton(WebOsrBackend.MouseButton.LEFT, true, x, y, 0);
            menus.web().mouseButton(WebOsrBackend.MouseButton.LEFT, false, x, y, 0);
        }

        boolean condition(String js) {
            if (menus == null || menus.web() == null || !menus.web().isReady()) return false;
            if (evaluation == null) { evaluation = menus.web().evaluate("JSON.stringify(Boolean(" + js + "))"); return false; }
            if (!evaluation.isDone()) return false;
            boolean result = "true".equals(evaluation.join());
            if (!result) evaluation = null;
            return result;
        }

        void save() throws Exception {
            bridge = PortableModuleRegistry.instance().find("waypoints"); settings = bridge.save().deepCopy();
            manager = NavigationModules.waypointHost().manager();
            originalOwner = owner();
            originalWaypoints = List.copyOf(manager.waypoints); originalGroups = List.copyOf(manager.groups);
            dimensions = new LinkedHashMap<>(manager.dimensions); sort = manager.sortIndex;
            deaths = manager.totalDeaths.get(); loaded = manager.loadedWorld;
            Path config = client.runDirectory.toPath().resolve("config");
            if (Files.isDirectory(config)) try (var paths = Files.walk(config)) {
                for (Path path : paths.filter(Files::isRegularFile).toList()) files.put(path, Files.readAllBytes(path));
            }
            NavigationModules.waypointHost().settings().confirmDelete = false; bridge.enabled(true);
        }

        boolean diskContains(String text) throws Exception {
            Path file = client.runDirectory.toPath().resolve("config/renderhud-portable/navigation/waypoints.json");
            return Files.exists(file) && Files.readString(file).contains(new Gson().toJson(text));
        }

        Path waypointFile() {
            return client.runDirectory.toPath().resolve("config/renderhud-portable/navigation/waypoints.json");
        }

        JsonObject owner() {
            return new Gson().toJsonTree(manager.save()).getAsJsonObject();
        }

        void remember() throws Exception {
            beforeOwner = owner();
            beforeWaypoints = List.copyOf(manager.waypoints); beforeGroups = List.copyOf(manager.groups);
            beforeDisk = Files.exists(waypointFile()) ? Files.readAllBytes(waypointFile()) : null;
        }

        void assertUnchanged(String stage) throws Exception {
            byte[] disk = Files.exists(waypointFile()) ? Files.readAllBytes(waypointFile()) : null;
            plan.assertThat("waypoint-web-" + stage + "-unchanged", beforeOwner.equals(owner())
                            && manager.waypoints.equals(java.util.Set.copyOf(beforeWaypoints))
                            && manager.groups.equals(java.util.Set.copyOf(beforeGroups))
                            && java.util.Arrays.equals(beforeDisk, disk),
                    "Cancellation/rejection preserves owner codec, object identities and exact disk bytes. " + diagnostics());
        }

        void assertOwnerDisk(String stage) throws Exception {
            var disk = JsonParser.parseString(Files.readString(waypointFile()));
            plan.assertThat("waypoint-web-" + stage + "-owner-disk", owner().equals(disk),
                    "Complete persisted waypoint codec equals the live manager. " + diagnostics());
        }

        String diagnostics() {
            JsonObject result = new JsonObject();
            result.addProperty("scene", currentScene);
            result.addProperty("screen", client.currentScreen == null ? null : client.currentScreen.getClass().getName());
            result.addProperty("createdName", created == null ? null : created.name);
            result.addProperty("createdIdentity", created == null ? null : Integer.toHexString(System.identityHashCode(created)));
            JsonArray names = new JsonArray();
            if (manager != null) {
                for (Waypoint waypoint : manager.waypoints) {
                    JsonObject value = new JsonObject();
                    value.addProperty("name", waypoint.name); value.addProperty("server", waypoint.server);
                    value.addProperty("world", waypoint.world);
                    value.addProperty("identity", Integer.toHexString(System.identityHashCode(waypoint)));
                    value.addProperty("sameCreated", waypoint == created); names.add(value);
                }
                result.add("manager", owner());
            }
            result.add("managerNamesAndIdentities", names);
            try { result.addProperty("disk", Files.exists(waypointFile()) ? Files.readString(waypointFile()) : null); }
            catch (Exception failure) { result.addProperty("diskError", failure.toString()); }
            result.addProperty("lastInput", lastInput); result.addProperty("lastDom", lastDom);
            return result.toString();
        }

        void dump(String stage) {
            if (menus == null || menus.web() == null || !menus.web().isReady()) return;
            String host = diagnostics();
            menus.web().evaluate("JSON.stringify({text:document.body.innerText,inputs:Array.from(document.querySelectorAll('input'))"
                            + ".map(e=>({value:e.value,placeholder:e.placeholder,type:e.type,focused:document.activeElement===e,"
                            + "selectionStart:e.selectionStart,selectionEnd:e.selectionEnd})),draft:JSON.parse(" + draftSnapshot()
                            + "),width:innerWidth,height:innerHeight})")
                    .handle((value, failure) -> {
                        JsonObject snapshot = new JsonObject(); snapshot.addProperty("stage", stage);
                        snapshot.add("host", JsonParser.parseString(host));
                        if (failure != null) snapshot.addProperty("evaluationError", failure.toString());
                        else {
                            lastDom = value;
                            snapshot.add("dom", value == null ? com.google.gson.JsonNull.INSTANCE : JsonParser.parseString(value));
                        }
                        return snapshot.toString();
                    }).thenAcceptAsync(value -> writeSnapshot(stage + "-dom", value));
        }

        void writeSnapshot(String stage, String value) {
            try {
                String output = System.getProperty("renderhud.evidence.output");
                if (output == null) { System.out.println("WAYPOINT_WEB_SNAPSHOT " + value); return; }
                Files.writeString(Path.of(output).resolve("waypoint-web-" + stage + ".json"), value + "\n");
            } catch (Exception failure) { System.err.println("WAYPOINT_WEB_SNAPSHOT_WRITE " + stage + " " + failure); }
        }

        void restore() throws Exception {
            if (manager == null || restored) return;
            client.setScreen(null);
            manager.waypoints.clear(); manager.waypoints.addAll(originalWaypoints);
            manager.groups.clear(); manager.groups.addAll(originalGroups);
            manager.dimensions.clear(); manager.dimensions.putAll(dimensions); manager.sortIndex = sort;
            manager.totalDeaths.set(deaths); manager.loadedWorld = loaded; bridge.load(settings.deepCopy());
            Path config = client.runDirectory.toPath().resolve("config");
            if (Files.isDirectory(config)) try (var paths = Files.walk(config)) {
                for (Path path : paths.filter(Files::isRegularFile).toList()) if (!files.containsKey(path)) Files.delete(path);
            }
            for (var entry : files.entrySet()) Files.write(entry.getKey(), entry.getValue());
            restored = true;
        }
    }

    private static String json(String value) { return new Gson().toJson(value); }

    private static String axis(String axis) {
        int index = switch (axis) { case "x" -> 1; case "y" -> 2; case "z" -> 3;
            default -> throw new IllegalArgumentException("Unknown coordinate " + axis); };
        // Preserve the known c-run Name/X/Y/Z DOM order in the original waypoint form.
        return "Array.from(document.querySelectorAll('input')).filter(e=>e.getBoundingClientRect().width>0)[" + index + "]";
    }

    private static Waypoint.Vec3 rounded(Waypoint.Vec3 location) {
        return new Waypoint.Vec3(round(location.x()), round(location.y()), round(location.z()));
    }

    private static double round(double value) {
        return java.math.BigDecimal.valueOf(value).setScale(2, java.math.RoundingMode.HALF_UP).doubleValue();
    }

    private static boolean near(double actual, double expected) { return Math.abs(actual - expected) < 0.000001; }

    private static boolean colorNear(int actual, int expected) {
        // The original HEX -> HSV -> RGB path can round a channel by one byte.
        for (int shift : new int[]{0, 8, 16, 24})
            if (Math.abs((actual >>> shift & 255) - (expected >>> shift & 255)) > 1) return false;
        return true;
    }

    private static final String DIMENSION_PROPS = "Array.isArray(p.options) && ['-1','0','1']"
            + ".every(v=>p.options.some(o=>o.value===v)) && typeof p.onChange==='function'";

    /** Read frozen component props solely to locate DOM controls or inspect the committed tree. */
    private static String reactProbe(String body) {
        return "(()=>{"
                + "const visible=e=>e instanceof Element&&e.getBoundingClientRect().width>0&&e.getBoundingClientRect().height>0;"
                + "let root=null;for(const e of document.querySelectorAll('body *')){"
                + "const k=Object.keys(e).find(k=>k.startsWith('__reactFiber$'));if(!k)continue;"
                + "root=e[k];while(root.return)root=root.return;"
                + "if(root.stateNode&&root.stateNode.current)root=root.stateNode.current;break;}"
                + "function below(n,test){if(!n)return null;const p=n.memoizedProps;"
                + "if(p&&test(p,n))return n;for(let c=n.child;c;c=c.sibling){const found=below(c,test);if(found)return found;}return null;}"
                + "function host(n){if(!n)return null;if(visible(n.stateNode))return n.stateNode;"
                + "for(let c=n.child;c;c=c.sibling){const e=host(c);if(e)return e;}return null;}"
                + "const find=test=>below(root,test);" + body + "})()";
    }

    private static String control(String scopePredicate, String targetPredicate) {
        return reactProbe("const scope=find((p,n)=>" + scopePredicate + ");"
                + "const target=below(scope,(p,n)=>" + targetPredicate + ");return host(target);");
    }

    private static String dimensionControl() {
        return control(DIMENSION_PROPS, "typeof p.onMouseDown==='function' && p.size==='lg' && p.stretch===true");
    }

    private static String dimensionOption(String value) {
        String label = switch (value) { case "-1" -> "Nether"; case "0" -> "Overworld"; case "1" -> "End";
            default -> throw new IllegalArgumentException("Unknown original dimension " + value); };
        return control(DIMENSION_PROPS, "typeof p.onClick==='function' && p.selected!==undefined"
                + " && host(n) && host(n).textContent.trim()===" + json(label));
    }

    private static String formValue(String value) {
        if (!value.equals("dimension")) throw new IllegalArgumentException("Unknown original form field " + value);
        return reactProbe("const n=find((p,n)=>" + DIMENSION_PROPS + ");return n?n.memoizedProps.value:null;");
    }

    private static String editorClose() {
        return control("p.title==='Edit Waypoint' && typeof p.onClick==='function'",
                "typeof p.onMouseDown==='function' && p.children && p.children.type==='svg'");
    }

    private static String draftSnapshot() {
        return reactProbe("const input=document.querySelector('input[placeholder=\"Enter waypoint name...\"]');"
                + "const name=find((p,n)=>p.placeholder==='Enter waypoint name...'&&typeof p.onChange==='function');"
                + "const dimension=find((p,n)=>" + DIMENSION_PROPS + ");"
                + "const display=find((p,n)=>p.waypointColor&&typeof p.setWaypointText==='function');"
                + "const props=name&&name.memoizedProps,alternate=name&&name.alternate&&name.alternate.memoizedProps;"
                + "return JSON.stringify({name:input?input.value:null,activeFormName:props?props.value:null,"
                + "alternateFormName:alternate?alternate.value:null,dimension:dimension?dimension.memoizedProps.value:null,"
                + "color:display?display.memoizedProps.waypointColor.hex:null,"
                + "coordinates:Array.from(document.querySelectorAll('input')).filter(e=>e.getBoundingClientRect().width>0)"
                + ".slice(1,4).map(e=>e.value)});");
    }

    private static String leaf(String text) {
        return "Array.from(document.querySelectorAll('body *')).find(e=>e.textContent.trim()===" + new Gson().toJson(text)
                + "&&!Array.from(e.children).some(c=>c.textContent.trim()===" + new Gson().toJson(text)
                + ")&&e.getBoundingClientRect().width>0)";
    }
    private static String point(String element) {
        return "(()=>{const e=" + element + ";if(!e)return null;const r=e.getBoundingClientRect();return JSON.stringify({x:Math.round(r.x+r.width/2),y:Math.round(r.y+r.height/2)});})()";
    }
}
