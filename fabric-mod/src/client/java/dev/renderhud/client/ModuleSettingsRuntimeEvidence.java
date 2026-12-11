package dev.renderhud.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.hud.AdditionalHudModules;
import dev.renderhud.deobfuscated.hud.KeystrokesBridge;
import dev.renderhud.deobfuscated.settings.DeobfuscatedSettingsCatalog;
import dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages;
import dev.renderhud.deobfuscated.settings.RecoveredSettingsSchema;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import dev.renderhud.menu.ModBrowserLayout.Rect;
import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.menu.NativeModuleSettings.Kind;
import dev.renderhud.menu.NativeModuleSettings.Option;
import dev.renderhud.menu.NativeModuleSettings.Page;
import dev.renderhud.menu.NativeModuleSettingsLayout;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import org.lwjgl.glfw.GLFW;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/**
 * Opt-in, real-client settings transactions. A successful transaction proves an installed owner's
 * page setter, disk codec and reload read, never that a HUD painter used the setting. No gameplay
 * action, resource-pack selection, chat submission or supplemental Save button is invoked here.
 * All methods that touch game state run on the Minecraft client thread.
 */
public final class ModuleSettingsRuntimeEvidence {
    public static final String PROPERTY = "renderhud.moduleSettingsRuntimeEvidence";
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
    private static final Set<String> NATIVE_IDS = Set.of("inventory-mod", "slot-locking", "slot-binding",
            "inventory-hud", "inventory-search", "pack-organizer");
    private static final Set<Runner> ACTIVE = new LinkedHashSet<>();
    private static boolean installed;
    private static boolean stoppingHook;
    private static Runner standalone;
    private ModuleSettingsRuntimeEvidence() { }

    public static List<String> registeredIds() {
        Set<String> ids = new LinkedHashSet<>();
        PortableModuleRegistry.instance().entries().forEach(bridge -> ids.add(bridge.id()));
        DeobfuscatedSettingsCatalog.nativeIds().stream().sorted().forEach(ids::add);
        return List.copyOf(ids);
    }

    /**
     * Call once after module installation. With ModuleEvidence enabled this contributes one bounded
     * scene per registered root. Otherwise it waits for a joined world and advances on client ticks.
     * The default standalone run does not stop Minecraft; .stop=true opts into scheduleStop().
     */
    public static synchronized void install() {
        if (installed || !Boolean.getBoolean(PROPERTY)) return;
        installed = true;
        stoppingHook();
        if (ModuleEvidence.enabled()) {
            ModuleEvidence.register(plan -> contribute(plan, MinecraftClient.getInstance()));
            return;
        }
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getOverlay() != null || client.textRenderer == null) return;
            if (Boolean.parseBoolean(System.getProperty(PROPERTY + ".requireWorld", "true"))
                    && (client.player == null || client.world == null)) return;
            try {
                if (standalone == null) standalone = start(client, output(client), registeredIds());
                standalone.tick();
                if (standalone.finished() && Boolean.getBoolean(PROPERTY + ".stop")) client.scheduleStop();
            } catch (Throwable failure) {
                failure.printStackTrace();
                if (standalone != null) standalone.close();
            }
        });
    }

    private static synchronized void stoppingHook() {
        if (stoppingHook) return;
        stoppingHook = true;
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            for (Runner runner : List.copyOf(ACTIVE)) runner.close();
        });
    }

    /** Alternative to install(): root may explicitly add these scenes to its existing contributor. */
    public static void contribute(ModuleEvidence.Plan plan, MinecraftClient client) {
        if (!Boolean.getBoolean(PROPERTY)) return;
        List<String> ids = registeredIds();
        Path directory = output(client);
        check(!Files.exists(directory.resolve("result.json")), "Refusing stale aggregate evidence output: " + directory);
        Map<String, JsonObject> reports = new LinkedHashMap<>();
        Runner[] active = new Runner[1];
        for (String id : ids) {
            plan.scene("990-settings-runtime-" + id, List.of(id), "settings-live-owner-disk-reload",
                    "Actual page updates and synthetic native Screen input; owner/config restoration; no pixel assertion",
                    () -> {
                        if (active[0] != null && !active[0].finished()) active[0].close();
                        active[0] = start(client, directory.resolve("modules").resolve(id), List.of(id));
                    },
                    () -> {
                        active[0].tick();
                        return active[0].finished();
                    },
                    () -> {
                        Runner runner = active[0];
                        try {
                            JsonObject report = runner.report();
                            reports.put(id, report);
                            writeBatch(directory, ids, reports, false);
                            plan.assertThat("settings-runtime:" + id, runner.passed(),
                                    runner.output.resolve("result.json") + "; owner/disk/input checks only");
                        } finally { runner.close(); }
                    });
        }
        plan.scene("991-settings-runtime-coverage", ids, "settings-matrix-coverage-receipt",
                "Aggregate registered union and independently accounted unavailable/unsupported controls",
                () -> {
                    if (active[0] != null && !active[0].finished()) active[0].close();
                    writeBatch(directory, ids, reports, true);
                }, () -> true,
                () -> plan.assertThat("settings-runtime:registered-union", reports.size() == ids.size()
                                && ids.size() == integer("expectedUnion", 99, 1, 10000)
                                && reports.values().stream().allMatch(report -> report.get("passed").getAsBoolean()),
                        "Reports=" + reports.size() + "; live union=" + ids.size() + "; " + directory));
    }

    /** Reusable runner: caller ticks it and must close it on its own timeout/cancellation path. */
    public static Runner start(MinecraftClient client, Path output, List<String> ids) throws Exception {
        if (!Boolean.getBoolean(PROPERTY)) throw new IllegalStateException("Enable -D" + PROPERTY + "=true");
        if (Boolean.getBoolean("renderhud.lunarSettingsEvidence"))
            throw new IllegalStateException("LunarSettingsEvidence and the settings matrix both own the screen; select one runner");
        if (!client.isOnThread()) throw new IllegalStateException("Settings evidence requires the Minecraft client thread");
        stoppingHook();
        for (Runner runner : ACTIVE) if (!runner.finished())
            throw new IllegalStateException("Another settings matrix owns the screen: " + runner.output);
        Runner runner = new Runner(client, output, ids);
        ACTIVE.add(runner);
        return runner;
    }

    private static Path output(MinecraftClient client) {
        String shared = System.getProperty("renderhud.evidence.output");
        Path fallback = shared == null ? client.runDirectory.toPath().resolve("module-settings-runtime")
                .resolve(Instant.now().toString().replace(':', '-') + "-" + UUID.randomUUID().toString().substring(0, 8))
                : Path.of(shared).resolve("module-settings-runtime");
        return Path.of(System.getProperty(PROPERTY + ".output", fallback.toString())).toAbsolutePath().normalize();
    }

    public static final class Runner implements AutoCloseable {
        private final MinecraftClient client;
        private final Path output;
        private final List<String> ids, liveUnion;
        private final JsonArray modules = new JsonArray(), failures = new JsonArray();
        private final long started = System.nanoTime();
        private final String artifactSha256;
        private int index;
        private ModuleRun active;
        private boolean finished, restored = true;

        private Runner(MinecraftClient client, Path output, List<String> ids) throws Exception {
            this.client = client;
            this.output = output.toAbsolutePath().normalize();
            this.ids = List.copyOf(ids);
            liveUnion = registeredIds();
            if (ids.isEmpty() || new LinkedHashSet<>(ids).size() != ids.size() || !liveUnion.containsAll(ids))
                throw new IllegalArgumentException("Expected distinct registered ids: " + ids);
            if (Files.exists(this.output.resolve("result.json")))
                throw new IllegalStateException("Refusing stale evidence output: " + this.output);
            var origins = FabricLoader.getInstance().getModContainer("renderhud").orElseThrow().getOrigin().getPaths();
            artifactSha256 = origins.size() == 1 && Files.isRegularFile(origins.getFirst())
                    ? dev.renderhud.deobfuscated.evidence.EvidenceFileHash.sha256(origins.getFirst()) : "development-directory";
            String expected = System.getProperty(PROPERTY + ".artifactSha256",
                    System.getProperty("renderhud.evidence.artifactSha256"));
            if (expected != null && !expected.equals(artifactSha256))
                throw new IllegalStateException("Loaded mod SHA-256 differs from expected artifact");
            Files.createDirectories(this.output);
            write();
            System.out.println("MODULE_SETTINGS_RUNTIME_START " + this.output + " roots=" + ids.size());
        }

        public boolean finished() { return finished; }
        public boolean passed() {
            if (!finished || !restored || !failures.isEmpty() || index != ids.size()
                    || liveUnion.size() != integer("expectedUnion", 99, 1, 10000)) return false;
            for (JsonElement module : modules) if (!module.getAsJsonObject().get("passed").getAsBoolean()) return false;
            return true;
        }
        public Path resultPath() { return output.resolve("result.json"); }

        /** One option per work unit, with both wall time and unit bounds to leave frames/ticks running. */
        public void tick() {
            if (finished) return;
            if (!client.isOnThread()) throw new IllegalStateException("tick must run on the client thread");
            try {
                if (System.nanoTime() - started > integer("timeoutSeconds", 900, 5, 3600) * 1_000_000_000L)
                    throw new IllegalStateException("Matrix deadline at module " + index);
                long until = System.nanoTime() + integer("workMillis", 20, 1, 250) * 1_000_000L;
                int count = integer("optionsPerTick", 8, 1, 512);
                for (int i = 0; i < count && !finished; i++) {
                    if (active == null) {
                        if (index == ids.size()) { finished = true; write(); ACTIVE.remove(this); break; }
                        // Publish the object before preparation so finally can restore partial fixtures.
                        active = new ModuleRun(client, ids.get(index));
                        try { active.prepare(); }
                        catch (Throwable failure) { active.fail("prepare", failure); active.complete(); }
                    }
                    if (!active.done) active.advance();
                    if (active.done) {
                        restored &= active.restored;
                        modules.add(active.receipt());
                        System.out.println("MODULE_SETTINGS_RUNTIME_MODULE " + active.id + " options="
                                + active.options.size() + " failures=" + active.failures.size());
                        active = null; index++; write();
                    }
                    if (System.nanoTime() >= until) break;
                }
            } catch (Throwable failure) {
                failures.add(problem("runner", failure));
                close();
            }
        }

        public JsonObject report() {
            JsonObject report = object("schemaVersion", 1, "runner", "ModuleSettingsRuntimeEvidence",
                    "finished", finished, "passed", passed(), "restored", restored,
                    "minecraft", "1.21.4", "runtimeNamespace", FabricLoader.getInstance().getMappingResolver().getCurrentRuntimeNamespace(),
                    "development", FabricLoader.getInstance().isDevelopmentEnvironment(), "artifactSha256", artifactSha256,
                    "gameDir", client.runDirectory.getAbsolutePath(), "configDir", FabricLoader.getInstance().getConfigDir().toString(),
                    "worldJoined", client.world != null && client.player != null,
                    "elapsedMillis", (System.nanoTime() - started) / 1_000_000,
                    "registeredUnionCount", liveUnion.size(), "expectedUnionCount", integer("expectedUnion", 99, 1, 10000),
                    "selectedCount", ids.size(), "completedCount", modules.size(), "pixelProof", false,
                    "inputProvenance", "Programmatic actual Screen mouseClicked/mouseReleased/mouseScrolled/keyPressed/charTyped; synthetic input",
                    "coverage", "Every discovered root/child/group option is accounted separately as passed, failed, unavailable or unsupported. "
                            + "Passed targeted options have changed page.update -> installed owner -> disk -> contrasting state -> owner reload -> fresh page read receipts. "
                            + "Native controls are an independent receipt. No settings receipt proves drawn pixels.");
            report.add("registeredIds", GSON.toJsonTree(liveUnion)); report.add("selectedIds", GSON.toJsonTree(ids));
            report.add("modules", modules.deepCopy()); report.add("failures", failures.deepCopy());
            report.add("limitations", GSON.toJsonTree(List.of(
                    "No framebuffer, physical-input, network-service or original-client fidelity assertion",
                    "Native input is unavailable for options hidden by actual node predicates; direct owner checks do not count as native input",
                    "Only documented collection creation/selection actions are invoked; arbitrary module actions are inventoried without executing them",
                    "Configured bounded collection rows/selections are added when needed; all discovered real child routes are traversed",
                    "Item registry membership toggles are all inventoried and attempted; dynamic child option graphs come from the bounded baseline fixture",
                    "A process kill cannot execute Java finally; ordinary completion, exceptions, cancellation and CLIENT_STOPPING run restoration")));
            return report;
        }

        private void write() throws Exception { writeJson(resultPath(), report()); }

        /** Restoration runs before a finished receipt, including after an assertion/input exception. */
        @Override public void close() {
            if (finished) { ACTIVE.remove(this); return; }
            if (active != null) {
                if (!active.done) {
                    active.fail("cancelled", new IllegalStateException("Runner closed before all options completed"));
                    active.complete();
                }
                restored &= active.restored; modules.add(active.receipt()); active = null;
            }
            if (index != ids.size()) failures.add(problem("incomplete", new IllegalStateException("Completed " + index + "/" + ids.size())));
            finished = true;
            try { write(); } catch (Throwable failure) { failure.printStackTrace(); }
            ACTIVE.remove(this);
        }
    }

    private record Target(List<String> route, Option option, boolean visibleAtDiscovery) { }
    private record Probe(String encoded, Object expected) { }

    private static final class ModuleRun {
        final MinecraftClient client;
        final String id;
        final JsonArray options = new JsonArray(), pages = new JsonArray(), actions = new JsonArray();
        final JsonArray fixtures = new JsonArray(), failures = new JsonArray(), restoration = new JsonArray();
        final List<Target> targets = new ArrayList<>();
        final List<FileState> files = new ArrayList<>();
        final Set<String> seenPages = new LinkedHashSet<>(), represented = new LinkedHashSet<>();
        final Map<String, Target> declared = new LinkedHashMap<>();
        Owner owner;
        JsonObject original, baseline;
        Screen previous;
        LunarModsScreen screen;
        int cursor;
        boolean done, restored;

        ModuleRun(MinecraftClient client, String id) { this.client = client; this.id = id; }

        void prepare() throws Exception {
            previous = client.currentScreen;
            owner = NATIVE_IDS.contains(id) ? new InventoryOwner() : new BridgeOwner(id);
            original = owner.snapshot();
            // Synthetic native input also updates browser recency, so restore that exact file too.
            Set<Path> paths = new LinkedHashSet<>(owner.paths());
            paths.add(FabricLoader.getInstance().getConfigDir().resolve("renderhud-ui.json"));
            for (Path path : paths) files.add(new FileState(path));
            Page root = resolve(List.of());
            check(root != null && root.id().equals(id), "Registered root did not resolve: " + id);
            if (owner.available()) seedFixtures(root);
            baseline = owner.snapshot();
            collect(List.of(), new LinkedHashSet<>(), 0);
            for (var entry : declared.entrySet()) if (!represented.contains(entry.getKey())) targets.add(entry.getValue());
            int limit = integer("maxOptionsPerModule", 20000, 1, 100000);
            check(targets.size() <= limit, "Discovered options exceed explicit bound " + limit + ": " + targets.size());
            screen = new LunarModsScreen(previous, () -> { });
            client.setScreen(screen);
            screen.openModuleSettings(resolve(List.of()));
        }

        Page resolve(List<String> route) {
            Page page = RecoveredModuleSettingsPages.create(id);
            check(page != null, "No live settings factory for registered id " + id);
            page.tick();
            for (String action : route) {
                page = page.childPage(action);
                check(page != null, "Real child route vanished: " + route);
                page.tick();
            }
            return page;
        }

        private String key(List<String> route, String option) {
            // Ordinary child option ids are already absolute owner paths. Item selection ids are
            // registry ids, shared between held/dropped selection pages, so retain those scopes.
            return route.contains("child:selectedItems") ? String.join("/", route) + "|" + option : option;
        }

        private void collect(List<String> route, Set<String> ancestors, int depth) {
            check(depth < integer("maxDepth", 32, 1, 128), "Child page depth bound exceeded");
            Page page = resolve(route);
            check(!ancestors.contains(page.id()), "Cyclic childPage graph: " + page.id());
            if (!seenPages.add(page.id())) return;
            check(seenPages.size() <= integer("maxPagesPerModule", 2048, 1, 10000), "Child page count bound exceeded");
            Set<String> nextAncestors = new LinkedHashSet<>(ancestors); nextAncestors.add(page.id());
            List<Option> currentOptions = List.copyOf(page.options());
            Map<String, Option> byId = new LinkedHashMap<>();
            for (Option option : currentOptions) {
                check(byId.putIfAbsent(option.id(), option) == null, "Duplicate option id " + page.id() + ":" + option.id());
                declared.putIfAbsent(key(route, option.id()), new Target(route, option, false));
            }
            JsonObject receipt = object("id", page.id(), "route", route, "declaredOptions", currentOptions.size());
            receipt.add("declaredOptionIds", GSON.toJsonTree(currentOptions.stream().map(Option::id).toList()));
            JsonArray groups = new JsonArray(); receipt.add("groups", groups);
            Set<String> items = new LinkedHashSet<>();
            collectNodes(page, List.copyOf(page.nodes()), route, true, 0, groups, items, byId, nextAncestors, depth);
            receipt.add("representedOptionIds", GSON.toJsonTree(items)); pages.add(receipt);
        }

        private void collectNodes(Page page, List<NativeModuleSettings.Node> nodes, List<String> route,
                                  boolean parentVisible, int groupDepth, JsonArray groups, Set<String> items,
                                  Map<String, Option> byId, Set<String> ancestors, int pageDepth) {
            check(groupDepth < 64, "Group nesting bound exceeded");
            for (var node : nodes) {
                boolean visible = parentVisible && node.visible(page);
                if (node instanceof NativeModuleSettings.Group group) {
                    groups.add(object("id", group.id(), "visible", visible, "depth", groupDepth,
                            "expandedByDefault", group.expandedByDefault()));
                    collectNodes(page, group.children(), route, visible, groupDepth + 1, groups, items, byId, ancestors, pageDepth);
                } else if (node instanceof NativeModuleSettings.Item item) {
                    check(byId.containsKey(node.id()), "Node has no declared option: " + page.id() + ":" + node.id());
                    items.add(node.id());
                    if (represented.add(key(route, node.id()))) targets.add(new Target(route, item.option(), visible));
                } else if (node instanceof NativeModuleSettings.Action) {
                    Page child = page.childPage(node.id());
                    JsonObject action = object("page", page.id(), "route", route, "id", node.id(),
                            "visible", visible, "childPage", child == null ? null : child.id(),
                            "status", child == null ? "inventoried-not-invoked" : "traversed-real-childPage");
                    actions.add(action);
                    if (child != null) {
                        List<String> childRoute = new ArrayList<>(route); childRoute.add(node.id());
                        collect(List.copyOf(childRoute), ancestors, pageDepth + 1);
                    } else if (byId.containsKey(node.id()) && represented.add(key(route, node.id())))
                        targets.add(new Target(route, byId.get(node.id()), visible));
                }
            }
        }

        /** Only source-owned, reversible collection actions are used; no fabricated owner documents. */
        private void seedFixtures(Page root) {
            int count = integer("fixtureRows", 2, 1, 4);
            if (Set.of("item-counter", "keystrokes", "stopwatch", "auto-text-actions", "auto-text-hotkey", "item-customizer").contains(id))
                fixtures.add(object("kind", "dynamic-fixture-bound", "minimumChildrenPerFamily", count,
                        "existingChildrenRetained", true, "maximumExtraItemSelectionsDuringScalarProbe", 1,
                        "registryMembershipToggles", "all enumerated options are attempted",
                        "dynamicChildOptions", "all children discovered in the bounded baseline fixture"));
            if (id.equals("item-counter")) {
                var counter = AdditionalHudModules.itemCounter();
                check(counter != null, "Installed ItemCounter owner is unavailable");
                for (String item : counter.catalog().keySet()) {
                    if (counter.children().size() >= count) break;
                    if (!counter.children().containsKey(item)) {
                        counter.select(item, true);
                        check(counter.children().containsKey(item), "ItemCounter fixture selection did not create its installed child");
                        fixtures.add(object("action", "ItemCounter.select", "item", item, "source", "installed source owner method"));
                    }
                }
                root.tick();
            }
            if (id.equals("keystrokes")) {
                var keys = KeystrokesBridge.instance().module();
                while (keys.customChildren().size() < count) {
                    int before = keys.customChildren().size();
                    keys.addCustom();
                    check(keys.customChildren().size() == before + 1, "Keystrokes fixture did not add a child");
                    fixtures.add(object("action", "Keystrokes.addCustom", "source", "installed source owner method"));
                }
                root.tick();
            }
            if (id.equals("stopwatch")) {
                var watches = AdditionalHudModules.stopwatch();
                long clock = System.currentTimeMillis();
                while (watches.timers().size() < count) {
                    while (watches.timers().containsKey("STOPWATCH_TIMER_" + clock)) clock++;
                    var timer = watches.addTimer(clock++);
                    fixtures.add(object("action", "StopwatchModule.addTimer", "child", timer.id(), "source", "installed source owner method"));
                }
                while (watches.stopwatches().size() < count) {
                    while (watches.stopwatches().containsKey("STOPWATCH_" + clock)) clock++;
                    var watch = watches.addStopwatch(clock++);
                    fixtures.add(object("action", "StopwatchModule.addStopwatch", "child", watch.id(), "source", "installed source owner method"));
                }
                // Fixture creation schedules a later production save. Drain it now; each test
                // explicitly uses that same registry save path, and finish restores exact bytes.
                watches.takeSaveRequests();
                root.tick();
            }
            if (id.equals("auto-text-actions") || id.equals("auto-text-hotkey")) {
                long rows = childActions(root.nodes()).stream().filter(value -> value.startsWith("child:actions.")
                        || value.startsWith("child:options.")).count();
                for (long index = rows; index < count && root.enabled("native:addRow"); index++) {
                    root.performAction("native:addRow"); root.tick();
                    long after = childActions(root.nodes()).stream().filter(value -> value.startsWith("child:actions.")
                            || value.startsWith("child:options.")).count();
                    check(after == index + 1, "Actual collection add action did not add a real child route");
                    fixtures.add(object("action", "native:addRow", "source", "actual root.performAction", "ordinal", index,
                            "childRoutesAfter", after));
                }
                root.tick();
            }
            if (!id.equals("item-customizer")) return;
            for (String scope : List.of("CUSTOM_HELD_ITEMS", "CUSTOM_DROPPED_ITEMS")) {
                Page child = root.childPage("child:" + scope);
                check(child != null, "Missing ItemCustomizer fixture scope " + scope);
                Page selection = child.childPage("child:selectedItems");
                check(selection != null, "Missing installed item selection page " + scope);
                int selected = 0;
                for (Option option : selection.options()) if (Boolean.TRUE.equals(selection.value(option.id()))) selected++;
                for (Option option : selection.options()) {
                    if (selected >= count) break;
                    if (!Boolean.TRUE.equals(selection.value(option.id())) && selection.enabled(option.id())) {
                        selection.update(option.id(), "true"); selection.tick(); selected++;
                        check(Boolean.TRUE.equals(selection.value(option.id())), "Item selection fixture update was rejected");
                        fixtures.add(object("scope", scope, "option", option.id(), "value", true,
                                "source", "actual childPage(selectedItems).update"));
                    }
                }
                root.tick();
            }
        }

        void advance() {
            if (cursor == targets.size()) { complete(); return; }
            Target target = targets.get(cursor++);
            Option option = target.option();
            JsonObject receipt = object("id", option.id(), "kind", option.kind().name(), "label", option.label(),
                    "route", target.route(), "coverageKey", key(target.route(), option.id()),
                    "min", option.min(), "max", option.max(), "step", option.step(), "choices", option.choices(),
                    "visibleAtDiscovery", target.visibleAtDiscovery(), "status", "failed");
            JsonArray direct = new JsonArray(); receipt.add("direct", direct);
            options.add(receipt);
            try {
                if (!owner.available()) {
                    receipt.addProperty("status", "unavailable");
                    receipt.addProperty("reason", "Installed owner persistence is unavailable; no settings were mutated");
                    receipt.add("native", object("status", "unavailable", "reason", "Owner persistence unavailable"));
                    return;
                }
                owner.restore(baseline); Page page = resolve(target.route());
                receipt.add("before", scalar(page.value(option.id())));
                if (!page.enabled(option.id())) {
                    receipt.addProperty("status", "unavailable");
                    receipt.addProperty("reason", "Actual Page.enabled(id) is false in this runtime/fixture");
                    receipt.add("native", object("status", "unavailable", "reason", "Actual Page.enabled(id) is false"));
                    return;
                }
                if (option.kind() == Kind.ACTION) {
                    receipt.addProperty("status", "unsupported"); receipt.addProperty("reason", "Action is not a scalar mutation");
                    receipt.add("native", object("status", "unsupported", "reason", "Arbitrary actions are inventoried without invoking them"));
                    return;
                }
                if (option.kind() == Kind.KEYBIND) {
                    receipt.addProperty("status", "unsupported");
                    receipt.addProperty("reason", "Binding requires owning capture API; generic Page.update is not its public boundary");
                } else {
                    List<Probe> probes = probes(page, option);
                    if (probes.size() < 2) {
                        receipt.addProperty("status", "unsupported");
                        receipt.addProperty("reason", "No pair of distinct valid values exists in the recovered option domain");
                    } else {
                        for (Probe probe : probes) {
                            JsonObject attempt = object("requested", probe.encoded(), "expected", scalar(probe.expected()), "passed", false);
                            direct.add(attempt);
                            try {
                                owner.restore(baseline); page = resolve(target.route());
                                if (same(page.value(option.id()), probe.expected())) {
                                    Probe contrast = probes.stream().filter(candidate -> !same(candidate.expected(), probe.expected())).findFirst().orElseThrow();
                                    page.update(option.id(), contrast.encoded()); page.tick();
                                }
                                JsonObject before = owner.snapshot();
                                Object oldValue = page.value(option.id());
                                check(!same(oldValue, probe.expected()), "Setter precondition could not establish contrasting value");
                                page.update(option.id(), probe.encoded()); page.tick();
                                Object actual = page.value(option.id());
                                attempt.add("actual", scalar(actual));
                                check(same(actual, probe.expected()), "Page.update normalized/rejected requested value: actual=" + actual + ", requested=" + probe.encoded());
                                roundtrip(target, actual, oldValue, before, attempt);
                                attempt.addProperty("passed", true);
                            } catch (Throwable failure) { attempt.addProperty("failure", failure.toString()); fail(option.id(), failure); }
                        }
                        receipt.addProperty("status", allPassed(direct) ? "passed" : "failed");
                    }
                }
                if (Boolean.parseBoolean(System.getProperty(PROPERTY + ".nativeInput", "true")))
                    receipt.add("native", nativeInput(target));
                else receipt.add("native", object("status", "unsupported", "reason", "Native input explicitly disabled by property"));
            } catch (Throwable failure) { receipt.addProperty("failure", failure.toString()); fail(option.id(), failure); }
            finally {
                try { if (baseline != null && owner.available()) owner.restore(baseline); }
                catch (Throwable failure) { fail("option-restore:" + option.id(), failure); complete(); }
            }
        }

        private void roundtrip(Target target, Object actual, Object oldValue, JsonObject before, JsonObject receipt) throws Exception {
            JsonObject expectedOwner = owner.snapshot();
            List<String> changed = new ArrayList<>(); diff("", before, expectedOwner, changed);
            receipt.add("changedOwnerPaths", GSON.toJsonTree(changed));
            check(!changed.isEmpty(), "Page changed its value but installed owner snapshot did not change");
            JsonObject disk = owner.saveAndRead();
            receipt.addProperty("diskSha256", sha256(Files.readAllBytes(owner.primaryPath())));
            receipt.addProperty("ownerPayloadSha256", sha256(expectedOwner.toString().getBytes(StandardCharsets.UTF_8)));
            receipt.addProperty("owner", owner.identity());
            receipt.addProperty("savedEnvelopeVerified", true);
            owner.restore(before);
            Page contrasting = resolve(target.route());
            Object contrast = contrasting.value(target.option().id());
            receipt.add("contrastingRead", scalar(contrast));
            check(same(contrast, oldValue) && !same(contrast, actual), "Contrasting owner load did not replace the mutated page value");
            // No field snapshot is layered over this load: a missing codec member must fail.
            owner.loadDisk(disk);
            Page reloaded = resolve(target.route());
            Object read = reloaded.value(target.option().id());
            receipt.add("reloaded", scalar(read));
            check(same(read, actual), "Fresh page read after actual disk payload reload differs: " + read + " / " + actual);
            check(owner.diskMatches(disk), "Owner save after reload differs from the saved disk payload");
            receipt.addProperty("loadedDiskPayload", true);
            receipt.addProperty("freshPageReadVerified", true);
        }

        private JsonObject nativeInput(Target target) {
            JsonObject receipt = object("status", "failed", "synthetic", true);
            Option option = target.option();
            try {
                owner.restore(baseline); Page page = resolve(target.route());
                if (!page.enabled(option.id())) return object("status", "unavailable", "reason", "Page.enabled became false");
                if (!visible(page, page.nodes(), option.id(), true))
                    return object("status", "unavailable", "reason", "Actual node/ancestor predicate hides this option; no native-input pass claimed");
                if (option.id().length() > 128)
                    return object("status", "unsupported", "reason", "Option id exceeds actual native search maximum 128");
                if (client.currentScreen != screen) client.setScreen(screen);
                screen.openModuleSettings(page);
                if (!reveal(option.id()))
                    return object("status", "unsupported", "reason", "Actual searched row could not be brought inside native viewport");
                Object oldValue = page.value(option.id());
                JsonObject before = owner.snapshot();
                Object expected;
                if (option.kind() == Kind.TOGGLE) {
                    expected = !Boolean.TRUE.equals(oldValue); click(row(option.id()).control());
                    receipt.addProperty("input", "Screen.mouseClicked/mouseReleased(toggle)");
                } else if (option.kind() == Kind.CHOICE) {
                    String current = encoded(oldValue);
                    int currentIndex = -1;
                    for (int i = 0; i < option.choices().size(); i++) if (option.choices().get(i).equalsIgnoreCase(current)) currentIndex = i;
                    expected = option.choices().get(Math.floorMod(Math.max(0, currentIndex) + 1, option.choices().size()));
                    if (same(oldValue, expected)) return object("status", "unsupported", "reason", "Choice has a single reachable value");
                    click(row(option.id()).choiceNext());
                    receipt.addProperty("input", "Screen.mouseClicked/mouseReleased(choiceNext)");
                } else if (option.kind() == Kind.KEYBIND) {
                    int key = bindingKey(oldValue, GLFW.GLFW_KEY_F8) ? GLFW.GLFW_KEY_F9 : GLFW.GLFW_KEY_F8;
                    click(row(option.id()).control());
                    check(screen.keyPressed(key, 0, 0), "Actual native binding handler did not consume function key");
                    // Clear the native shell's one-character suppression after synthetic key capture.
                    screen.charTyped('\0', 0); page.tick();
                    expected = page.value(option.id());
                    check(bindingKey(expected, key), "Native binding read does not name the requested function key: " + expected);
                    receipt.addProperty("requestedKey", key);
                    receipt.addProperty("input", "Screen.mouseClicked + Screen.keyPressed(function key)");
                } else if (option.kind() == Kind.COLOR || option.kind() == Kind.NUMBER || option.kind() == Kind.SLIDER || option.kind() == Kind.TEXT) {
                    Probe probe = probes(page, option).stream().filter(candidate -> !same(candidate.expected(), oldValue)).findFirst().orElse(null);
                    if (probe == null) return object("status", "unsupported", "reason", "No distinct valid native edit value");
                    expected = probe.expected();
                    click(row(option.id()).value());
                    TextFieldWidget field = field("valueField", TextFieldWidget.class);
                    check(field.isFocused(), "Actual value editor did not focus");
                    for (char character : probe.encoded().toCharArray()) screen.charTyped(character, 0);
                    if (probe.encoded().isEmpty()) screen.keyPressed(GLFW.GLFW_KEY_BACKSPACE, 0, 0);
                    screen.keyPressed(GLFW.GLFW_KEY_ENTER, 0, 0);
                    receipt.addProperty("input", "Screen.mouseClicked(value) + charTyped + keyPressed(Enter)");
                } else return object("status", "unsupported", "reason", "No scalar native control");
                page.tick(); Object actual = page.value(option.id());
                receipt.add("before", scalar(oldValue)); receipt.add("expected", scalar(expected)); receipt.add("actual", scalar(actual));
                check(!same(actual, oldValue), "Native event left owner value unchanged");
                check(same(actual, expected), "Native event differs from requested value");
                roundtrip(target, actual, oldValue, before, receipt);
                receipt.addProperty("status", "passed");
            } catch (Throwable failure) { receipt.addProperty("failure", failure.toString()); fail("native:" + option.id(), failure); }
            return receipt;
        }

        private List<Probe> probes(Page page, Option option) {
            Object before = page.value(option.id());
            List<Probe> probes = new ArrayList<>();
            switch (option.kind()) {
                case TOGGLE -> { probes.add(new Probe("true", true)); probes.add(new Probe("false", false)); }
                case CHOICE -> { for (String choice : option.choices()) probes.add(new Probe(choice, choice)); }
                case COLOR -> {
                    boolean alpha = permission(page, option.id() + ".alphaAllowed", false);
                    probes.add(new Probe("FF1357B9", 0xFF1357B9));
                    probes.add(new Probe(alpha ? "80DA3C81" : "FFDA3C81", alpha ? 0x80DA3C81 : 0xFFDA3C81));
                }
                case NUMBER, SLIDER -> {
                    check(before instanceof Number, "Numeric option returned non-number " + option.id());
                    var range = RecoveredSettingsSchema.range(id, option.id());
                    boolean bounded = option.kind() == Kind.SLIDER || option.min() != option.max() || range != null;
                    double min = range != null ? range.min() : option.min(), max = range != null ? range.max() : option.max();
                    boolean integral = range != null ? range.integral() : integral(before);
                    double step = range != null ? range.step() : option.kind() == Kind.SLIDER ? option.step() : integral ? 1 : .25;
                    if (bounded) {
                        for (double fraction : new double[]{.35, .7}) {
                            double value = min + (max - min) * fraction;
                            if (step > 0) value = Math.round(value / step) * step;
                            if (integral) value = Math.round(value);
                            value = Math.clamp(value, min, max);
                            addNumber(probes, value, integral);
                        }
                        if (probes.size() < 2) { addNumber(probes, min, integral); addNumber(probes, max, integral); }
                    } else {
                        double current = ((Number) before).doubleValue(), delta = integral ? 1 : .25;
                        addNumber(probes, current + delta, integral);
                        addNumber(probes, current > delta ? current - delta : current + delta * 2, integral);
                    }
                }
                case TEXT -> {
                    int max = (int) Math.min(option.max(), 64);
                    if (max > 0) {
                        probes.add(new Probe("runtime-evidence-a".substring(0, Math.min(max, 18)), "runtime-evidence-a".substring(0, Math.min(max, 18))));
                        String second = max == 1 ? "b" : "b-runtime-evidence".substring(0, Math.min(max, 18));
                        probes.add(new Probe(second, second));
                    }
                }
                default -> { }
            }
            return probes;
        }

        private static void addNumber(List<Probe> probes, double value, boolean integral) {
            check(Double.isFinite(value), "Numeric probe overflow");
            String text = integral ? BigDecimal.valueOf(value).setScale(0, RoundingMode.HALF_UP).toPlainString()
                    : BigDecimal.valueOf(value).setScale(6, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
            Probe probe = new Probe(text, new BigDecimal(text));
            if (probes.stream().noneMatch(candidate -> same(candidate.expected(), probe.expected()))) probes.add(probe);
        }

        private boolean reveal(String id) throws Exception {
            click(layout().search());
            TextFieldWidget search = field("searchField", TextFieldWidget.class);
            screen.keyPressed(GLFW.GLFW_KEY_END, 0, 0);
            int length = search.getText().length();
            for (int i = 0; i < length; i++) screen.keyPressed(GLFW.GLFW_KEY_BACKSPACE, 0, 0);
            for (char character : id.toCharArray()) screen.charTyped(character, 0);
            check(search.getText().equals(id), "Synthetic search did not reach actual field");
            for (int i = 0; i < 8; i++) {
                var found = layout().row(id);
                if (found.isEmpty()) return false;
                Rect bounds = found.get().bounds(), viewport = layout().viewport();
                if (bounds.y() >= viewport.y() && bounds.bottom() <= viewport.bottom()) return true;
                double distance = bounds.y() < viewport.y() ? bounds.y() - viewport.y() : bounds.bottom() - viewport.bottom();
                Rect physical = layout().transform().toViewport(viewport);
                screen.mouseScrolled(physical.x() + physical.width() / 2, physical.y() + physical.height() / 2,
                        0, -Math.copySign(Math.max(1, Math.ceil(Math.abs(distance) / 14)), distance));
            }
            return false;
        }

        private NativeModuleSettingsLayout layout() { return screen.moduleSettingsLayout(); }
        private NativeModuleSettingsLayout.Row row(String id) { return layout().row(id).orElseThrow(() -> new IllegalStateException("Invisible actual control " + id)); }
        private void click(Rect rect) {
            check(rect != null && rect.width() > 0 && rect.height() > 0, "Missing native input rectangle");
            Rect point = layout().transform().toViewport(rect);
            double x = point.x() + point.width() / 2, y = point.y() + point.height() / 2;
            screen.mouseClicked(x, y, 0); screen.mouseReleased(x, y, 0);
        }
        private <T> T field(String name, Class<T> type) throws Exception {
            Field field = LunarModsScreen.class.getDeclaredField(name); field.setAccessible(true);
            return type.cast(field.get(screen));
        }

        void fail(String where, Throwable failure) { failures.add(problem(id + ":" + where, failure)); }

        void complete() {
            if (done) return;
            try {
                // Closing the shell can save browser recency; do it before exact-byte restoration.
                if (screen != null && client.currentScreen != previous) client.setScreen(previous);
            } catch (Throwable failure) { fail("screen-restore", failure); }
            try {
                if (owner != null && original != null) {
                    if (owner.available()) owner.restore(original);
                    boolean match = jsonEquivalent(owner.snapshot(), original);
                    restoration.add(object("kind", "installed-owner", "owner", owner.identity(), "passed", match));
                    check(match, "Original complete owner settings/enablement were not restored");
                }
            } catch (Throwable failure) { fail("owner-restore", failure); }
            finally {
                // Restore scheduler state even if reloading the original owner throws. Otherwise
                // a deferred save can replace the exact file bytes restored immediately below.
                if (owner != null) try {
                    owner.finishRestore();
                    boolean matches = owner.bookkeepingRestored();
                    restoration.add(object("kind", "persistence-bookkeeping", "fields", owner.bookkeepingFields(), "passed", matches));
                    check(matches, "Persistence scheduler/envelope bookkeeping was not restored");
                } catch (Throwable failure) { fail("bookkeeping-restore", failure); }
                for (FileState file : files) {
                    try {
                        file.restore();
                        boolean matches = file.matches();
                        restoration.add(object("kind", "exact-config-bytes", "path", file.path.toString(), "passed", matches,
                                "originalExists", file.bytes != null,
                                "originalSha256", file.bytes == null ? null : sha256(file.bytes)));
                        check(matches, "Exact original file bytes/existence were not restored: " + file.path);
                    } catch (Throwable failure) { fail("file-restore:" + file.path, failure); }
                }
            }
            restored = owner != null && original != null && !restoration.isEmpty();
            for (JsonElement value : restoration) restored &= value.getAsJsonObject().get("passed").getAsBoolean();
            // A failed restore must never be hidden by a later matching file receipt.
            for (JsonElement failure : failures) if (failure.getAsJsonObject().get("location").getAsString().contains("restore")) restored = false;
            done = true;
        }

        JsonObject receipt() {
            Map<String, Integer> counts = new LinkedHashMap<>();
            int nativePassed = 0, nativeUnavailable = 0, nativeUnsupported = 0, nativeFailed = 0;
            for (JsonElement entry : options) {
                JsonObject option = entry.getAsJsonObject(); counts.merge(option.get("status").getAsString(), 1, Integer::sum);
                if (option.has("native")) switch (option.getAsJsonObject("native").get("status").getAsString()) {
                    case "passed" -> nativePassed++;
                    case "unavailable" -> nativeUnavailable++;
                    case "unsupported" -> nativeUnsupported++;
                    default -> nativeFailed++;
                }
            }
            JsonObject result = object("id", id, "finished", done, "passed", done && restored && failures.isEmpty() && cursor == targets.size(),
                    "restored", restored, "plannedOptions", targets.size(), "accountedOptions", options.size(),
                    "owner", owner == null ? null : owner.identity(), "persistenceAvailable", owner != null && owner.available(), "counts", counts,
                    "allTargetedOptionsPassed", options.asList().stream().map(JsonElement::getAsJsonObject)
                            .filter(option -> targeted(option.get("kind").getAsString()))
                            .allMatch(option -> option.get("status").getAsString().equals("passed")),
                    "nativePassed", nativePassed, "nativeUnavailable", nativeUnavailable,
                    "nativeUnsupported", nativeUnsupported, "nativeFailed", nativeFailed, "pixelProof", false);
            result.add("pages", pages.deepCopy()); result.add("options", options.deepCopy()); result.add("actions", actions.deepCopy());
            result.add("fixtures", fixtures.deepCopy()); result.add("failures", failures.deepCopy()); result.add("restoration", restoration.deepCopy());
            return result;
        }
    }

    private interface Owner {
        JsonObject snapshot();
        void restore(JsonObject snapshot);
        JsonObject saveAndRead() throws Exception;
        void loadDisk(JsonObject disk);
        boolean diskMatches(JsonObject disk);
        Path primaryPath();
        List<Path> paths();
        String identity();
        default boolean available() { return true; }
        default void finishRestore() { }
        default boolean bookkeepingRestored() { return true; }
        default List<String> bookkeepingFields() { return List.of(); }
    }

    private static final class BridgeOwner implements Owner {
        final ModuleBridge bridge;
        final Path path;
        final List<FieldState> bookkeeping = new ArrayList<>();
        BridgeOwner(String id) {
            bridge = PortableModuleRegistry.instance().find(id);
            check(bridge != null, "No installed portable owner for " + id);
            path = FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable").resolve(id + ".json");
            if (id.equals("stopwatch")) bookkeeping.add(new FieldState(AdditionalHudModules.stopwatch(), "saveRequests"));
            if (id.equals("time-changer") || id.equals("lighting"))
                for (String field : List.of("dirty", "nextSave")) bookkeeping.add(new FieldState(bridge, field));
        }
        public JsonObject snapshot() {
            return object("codec", bridge.save().deepCopy(), "fields", PortableSettings.save(bridge.settings()).deepCopy(), "enabled", bridge.enabled());
        }
        public void restore(JsonObject snapshot) {
            bridge.load(snapshot.getAsJsonObject("codec").deepCopy());
            PortableSettings.load(bridge.settings(), snapshot.getAsJsonObject("fields").deepCopy());
            bridge.enabled(snapshot.get("enabled").getAsBoolean()); bridge.changed();
        }
        public void finishRestore() {
            restoreBookkeeping(bookkeeping);
        }
        public boolean bookkeepingRestored() { return bookkeeping.stream().allMatch(FieldState::matches); }
        public List<String> bookkeepingFields() { return bookkeeping.stream().map(FieldState::name).toList(); }
        public JsonObject saveAndRead() throws Exception {
            PortableModuleRegistry.instance().save(bridge);
            JsonObject disk = JsonParser.parseString(Files.readString(path, StandardCharsets.UTF_8)).getAsJsonObject();
            check(disk.get("schemaVersion").getAsInt() == 1 && bridge.sourceId().equals(disk.get("sourceId").getAsString()), "Wrong portable disk envelope");
            check(diskMatches(disk), "Written disk payload differs from installed bridge.save()");
            return disk;
        }
        public void loadDisk(JsonObject disk) { bridge.load(disk.getAsJsonObject("settings").deepCopy()); }
        public boolean diskMatches(JsonObject disk) { return jsonEquivalent(bridge.save(), disk.getAsJsonObject("settings")); }
        public Path primaryPath() { return path; }
        public List<Path> paths() { return List.of(path, path.resolveSibling(path.getFileName() + ".tmp")); }
        public String identity() { return bridge.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(bridge)); }
    }

    private static final class InventoryOwner implements Owner {
        final InventoryPackRuntime runtime = InventoryPackRuntime.instance();
        final List<FieldState> bookkeeping = new ArrayList<>();
        final boolean available;
        InventoryOwner() {
            available = runtime.persistenceAvailable();
            for (String field : List.of("dirty", "savedSnapshot", "nextSaveTick", "nextSnapshotTick", "protectedProfiles", "packEncodingErrors"))
                bookkeeping.add(new FieldState(runtime, field));
            Object config = reflected(runtime, "config");
            for (String field : List.of("envelope", "writable")) bookkeeping.add(new FieldState(config, field));
        }
        public boolean available() { return available; }
        public JsonObject snapshot() {
            return object("INVENTORY_MOD", GSON.toJsonTree(runtime.inventory().save()), "PACK_ORGANIZER", GSON.toJsonTree(runtime.packs().save()));
        }
        public void restore(JsonObject snapshot) {
            runtime.inventory().load(profile(snapshot.getAsJsonObject("INVENTORY_MOD")));
            runtime.packs().load(profile(snapshot.getAsJsonObject("PACK_ORGANIZER")));
        }
        public JsonObject saveAndRead() throws Exception {
            runtime.requestSave(); runtime.flush();
            JsonObject disk = JsonParser.parseString(Files.readString(primaryPath(), StandardCharsets.UTF_8)).getAsJsonObject();
            check(disk.get("schemaVersion").getAsInt() == 1 && disk.has("profileVersion"), "Wrong Inventory/Pack disk envelope");
            check(diskMatches(disk), "Shared config payload differs from installed Inventory/Pack owner profiles");
            return disk;
        }
        public void loadDisk(JsonObject disk) {
            JsonObject modules = disk.getAsJsonObject("modules").deepCopy();
            int version = disk.get("profileVersion").getAsInt();
            for (String key : List.of("INVENTORY_MOD", "PACK_ORGANIZER")) {
                JsonObject profile = modules.getAsJsonObject(key);
                check(profile != null, "Missing shared owner profile " + key);
                if (!profile.has("version")) profile.addProperty("version", version);
            }
            restore(modules);
        }
        public boolean diskMatches(JsonObject disk) {
            JsonObject modules = disk.getAsJsonObject("modules"), current = snapshot();
            return jsonEquivalent(modules.get("INVENTORY_MOD"), current.get("INVENTORY_MOD"))
                    && jsonEquivalent(modules.get("PACK_ORGANIZER"), current.get("PACK_ORGANIZER"));
        }
        public void finishRestore() { restoreBookkeeping(bookkeeping); }
        public boolean bookkeepingRestored() { return bookkeeping.stream().allMatch(FieldState::matches); }
        public List<String> bookkeepingFields() { return bookkeeping.stream().map(FieldState::name).toList(); }
        public Path primaryPath() { return runtime.configurationPath(); }
        public List<Path> paths() { return List.of(primaryPath()); }
        public String identity() { return runtime.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(runtime)); }
    }

    /** Match the production config decoder's exact decimal/boolean/map types, avoiding Gson Doubles. */
    private static Map<String, Object> profile(JsonObject object) {
        Map<String, Object> result = new LinkedHashMap<>();
        object.entrySet().forEach(entry -> result.put(entry.getKey(), decoded(entry.getValue())));
        result.putIfAbsent("version", 26);
        return result;
    }
    private static Object decoded(JsonElement value) {
        if (value.isJsonNull()) return null;
        if (value.isJsonObject()) {
            Map<String, Object> map = new LinkedHashMap<>();
            value.getAsJsonObject().entrySet().forEach(entry -> map.put(entry.getKey(), decoded(entry.getValue()))); return map;
        }
        if (value.isJsonArray()) { List<Object> list = new ArrayList<>(); value.getAsJsonArray().forEach(item -> list.add(decoded(item))); return list; }
        JsonPrimitive scalar = value.getAsJsonPrimitive();
        return scalar.isBoolean() ? scalar.getAsBoolean() : scalar.isNumber() ? scalar.getAsBigDecimal() : scalar.getAsString();
    }

    private static final class FileState {
        final Path path;
        final byte[] bytes;
        FileState(Path path) throws Exception { this.path = path; bytes = Files.exists(path) ? Files.readAllBytes(path) : null; }
        void restore() throws Exception {
            if (bytes == null) Files.deleteIfExists(path);
            else { Files.createDirectories(path.getParent()); Files.write(path, bytes); }
        }
        boolean matches() throws Exception { return bytes == null ? !Files.exists(path) : Files.isRegularFile(path) && Arrays.equals(bytes, Files.readAllBytes(path)); }
    }

    /** Evidence-only, named persistence fields; does not replace production load/save APIs. */
    private static final class FieldState {
        final Object owner, value;
        final Field field;
        FieldState(Object owner, String name) {
            this.owner = owner;
            try {
                field = owner.getClass().getDeclaredField(name); field.setAccessible(true);
                value = copied(field.get(owner));
            } catch (ReflectiveOperationException failure) { throw new IllegalStateException("Cannot snapshot bookkeeping " + name, failure); }
        }
        String name() { return owner.getClass().getName() + "." + field.getName(); }
        @SuppressWarnings("unchecked")
        void restore() {
            try {
                Object current = field.get(owner);
                if (value instanceof Collection<?> collection && current instanceof Collection<?>) {
                    Collection<Object> target = (Collection<Object>) current;
                    target.clear(); target.addAll(collection);
                } else field.set(owner, copied(value));
            } catch (ReflectiveOperationException failure) { throw new IllegalStateException("Cannot restore bookkeeping " + name(), failure); }
        }
        boolean matches() { return Objects.equals(value, reflected(owner, field.getName())); }
        private static Object copied(Object value) {
            if (value instanceof JsonElement json) return json.deepCopy();
            if (value instanceof Set<?> set) return new LinkedHashSet<>(set);
            if (value instanceof List<?> list) return new ArrayList<>(list);
            return value;
        }
    }
    private static Object reflected(Object owner, String name) {
        try {
            Field field = owner.getClass().getDeclaredField(name); field.setAccessible(true); return field.get(owner);
        } catch (ReflectiveOperationException failure) { throw new IllegalStateException("Cannot read bookkeeping " + name, failure); }
    }
    private static void restoreBookkeeping(List<FieldState> states) {
        RuntimeException failure = null;
        for (FieldState state : states) try { state.restore(); }
        catch (RuntimeException problem) {
            if (failure == null) failure = problem; else failure.addSuppressed(problem);
        }
        if (failure != null) throw failure;
    }
    private static boolean targeted(String kind) {
        return Set.of("COLOR", "NUMBER", "SLIDER", "TOGGLE", "CHOICE").contains(kind);
    }
    private static boolean bindingKey(Object value, int key) {
        if (value instanceof Number number) return number.intValue() == key;
        String normalized = encoded(value).toLowerCase(java.util.Locale.ROOT);
        String function = key == GLFW.GLFW_KEY_F8 ? "f8" : "f9";
        return Arrays.asList(normalized.split("[^a-z0-9]+", -1)).contains(function);
    }

    private static List<String> childActions(List<NativeModuleSettings.Node> nodes) {
        List<String> result = new ArrayList<>();
        for (var node : nodes) {
            if (node instanceof NativeModuleSettings.Group group) result.addAll(childActions(group.children()));
            else if (node instanceof NativeModuleSettings.Action) result.add(node.id());
        }
        return result;
    }
    private static boolean visible(Page page, List<NativeModuleSettings.Node> nodes, String id, boolean parent) {
        for (var node : nodes) {
            boolean shown = parent && node.visible(page);
            if (node instanceof NativeModuleSettings.Group group) {
                if (visible(page, group.children(), id, shown)) return true;
            } else if (node.id().equals(id) && shown) return true;
        }
        return false;
    }
    private static boolean permission(Page page, String key, boolean fallback) {
        try { Object value = page.value(key); return value instanceof Boolean bool ? bool : fallback; }
        catch (IllegalArgumentException absent) { return fallback; }
    }
    private static boolean integral(Object value) {
        return value instanceof Byte || value instanceof Short || value instanceof Integer || value instanceof Long
                || value instanceof BigDecimal decimal && decimal.scale() <= 0;
    }
    private static boolean same(Object a, Object b) {
        if (a instanceof Number x && b instanceof Number y) {
            double left = x.doubleValue(), right = y.doubleValue();
            if (!Double.isFinite(left) || !Double.isFinite(right)) return false;
            if (integral(a) && integral(b)) return new BigDecimal(x.toString()).compareTo(new BigDecimal(y.toString())) == 0;
            return Math.abs(left - right) <= Math.max(1e-6, Math.max(Math.abs(left), Math.abs(right)) * 1e-6);
        }
        return Objects.equals(a instanceof Enum<?> value ? value.name() : a, b instanceof Enum<?> value ? value.name() : b);
    }

    /**
     * Exact JSON value comparison at the persistence boundary. Gson promotes a Float primitive
     * to double for equals(), but writes Float.toString(): 1.9125f becomes JSON 1.9125, whose parsed
     * double differs from the widened float. Compare the serialized decimal tokens with BigDecimal
     * instead. This admits alternate spellings such as 1/1.0/1e0, never an epsilon, float rounding,
     * or double conversion. Keys, array order, primitive types and every decimal digit remain checked.
     * Missing members differ from explicit null; non-finite numbers are never valid payload values.
     */
    static boolean jsonEquivalent(JsonElement left, JsonElement right) {
        if (left == null || right == null) return left == right;
        if (left.isJsonNull() || right.isJsonNull()) return left.isJsonNull() && right.isJsonNull();
        if (left.isJsonObject() && right.isJsonObject()) {
            JsonObject a = left.getAsJsonObject(), b = right.getAsJsonObject();
            if (!a.keySet().equals(b.keySet())) return false;
            for (String key : a.keySet()) if (!jsonEquivalent(a.get(key), b.get(key))) return false;
            return true;
        }
        if (left.isJsonArray() && right.isJsonArray()) {
            JsonArray a = left.getAsJsonArray(), b = right.getAsJsonArray();
            if (a.size() != b.size()) return false;
            for (int i = 0; i < a.size(); i++) if (!jsonEquivalent(a.get(i), b.get(i))) return false;
            return true;
        }
        if (!left.isJsonPrimitive() || !right.isJsonPrimitive()) return false;
        JsonPrimitive a = left.getAsJsonPrimitive(), b = right.getAsJsonPrimitive();
        if (a.isNumber() && b.isNumber()) {
            try { return new BigDecimal(a.getAsString()).compareTo(new BigDecimal(b.getAsString())) == 0; }
            catch (NumberFormatException invalid) { return false; }
        }
        if (a.isBoolean() && b.isBoolean()) return a.getAsBoolean() == b.getAsBoolean();
        return a.isString() && b.isString() && a.getAsString().equals(b.getAsString());
    }
    private static String encoded(Object value) { return value instanceof Enum<?> enumeration ? enumeration.name() : String.valueOf(value); }
    private static boolean allPassed(JsonArray attempts) {
        if (attempts.isEmpty()) return false;
        for (var attempt : attempts) if (!attempt.getAsJsonObject().get("passed").getAsBoolean()) return false;
        return true;
    }
    private static void diff(String path, JsonElement before, JsonElement after, List<String> result) {
        if (jsonEquivalent(before, after)) return;
        if (before != null && after != null && before.isJsonObject() && after.isJsonObject()) {
            Set<String> keys = new LinkedHashSet<>(before.getAsJsonObject().keySet()); keys.addAll(after.getAsJsonObject().keySet());
            for (String key : keys) diff(path.isEmpty() ? key : path + "." + key,
                    before.getAsJsonObject().get(key), after.getAsJsonObject().get(key), result);
        } else result.add(path);
    }
    private static JsonObject problem(String location, Throwable failure) { return object("location", location, "failure", failure.toString()); }
    private static void check(boolean condition, String message) { if (!condition) throw new AssertionError(message); }
    private static JsonElement scalar(Object value) {
        if (value == null) return JsonNull.INSTANCE;
        if (value instanceof JsonElement json) return json.deepCopy();
        if (value instanceof Enum<?> choice) return new JsonPrimitive(choice.name());
        return GSON.toJsonTree(value);
    }
    private static JsonObject object(Object... entries) {
        JsonObject result = new JsonObject();
        for (int i = 0; i < entries.length; i += 2) result.add((String) entries[i], scalar(entries[i + 1]));
        return result;
    }
    private static int integer(String suffix, int fallback, int min, int max) {
        int value = Integer.getInteger(PROPERTY + "." + suffix, fallback);
        if (value < min || value > max) throw new IllegalArgumentException(PROPERTY + "." + suffix + " outside " + min + ".." + max);
        return value;
    }
    private static String sha256(byte[] bytes) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
    private static void writeJson(Path file, JsonObject value) throws Exception {
        Files.createDirectories(file.getParent());
        Path temporary = file.resolveSibling(file.getFileName() + ".tmp");
        Files.writeString(temporary, GSON.toJson(value) + "\n", StandardCharsets.UTF_8);
        Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
    }
    private static void writeBatch(Path output, List<String> ids, Map<String, JsonObject> reports, boolean finished) throws Exception {
        JsonArray modules = new JsonArray(); boolean passed = finished && reports.size() == ids.size()
                && ids.size() == integer("expectedUnion", 99, 1, 10000);
        for (String id : ids) {
            JsonObject report = reports.get(id);
            if (report == null) continue;
            passed &= report.get("passed").getAsBoolean();
            modules.add(object("id", id, "file", "modules/" + id + "/result.json", "passed", report.get("passed").getAsBoolean()));
        }
        JsonObject batch = object("schemaVersion", 1, "runner", "ModuleSettingsRuntimeEvidence.Batch", "finished", finished,
                "passed", passed, "registeredUnionCount", ids.size(), "expectedUnionCount", integer("expectedUnion", 99, 1, 10000), "pixelProof", false);
        batch.add("registeredIds", GSON.toJsonTree(ids)); batch.add("modules", modules);
        writeJson(output.resolve("result.json"), batch);
    }
}
