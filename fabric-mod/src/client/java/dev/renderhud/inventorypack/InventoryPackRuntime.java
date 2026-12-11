package dev.renderhud.inventorypack;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.inventorymod.InventoryEvents;
import dev.lunarmodules.modules.inventorymod.InventoryHud;
import dev.lunarmodules.modules.inventorymod.InventoryLifecycle;
import dev.lunarmodules.modules.inventorymod.InventoryMod;
import dev.lunarmodules.modules.inventorymod.InventoryPolicy;
import dev.lunarmodules.modules.inventorymod.InventorySearch;
import dev.lunarmodules.modules.inventorymod.Options;
import dev.lunarmodules.modules.packorganizer.AllowedState;
import dev.lunarmodules.modules.packorganizer.BooleanSetting;
import dev.lunarmodules.modules.packorganizer.OwnerLifecycle;
import dev.lunarmodules.modules.packorganizer.OwnerTraits;
import dev.lunarmodules.modules.packorganizer.PackOrganizer;
import dev.lunarmodules.modules.packorganizer.ProfileMigration;
import dev.lunarmodules.modules.packorganizer.Setting;
import dev.renderhud.inventorypack.inventory.InventoryMinecraftContext;
import dev.renderhud.inventorypack.settings.InventorySettingsLabels;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** Client-lifetime owner of portable feature identities, hosts, profiles and lifecycle observations. */
public final class InventoryPackRuntime {
    private static final Logger LOGGER = LoggerFactory.getLogger("renderhud-inventory-pack");
    private static InventoryPackRuntime instance;
    private final MinecraftClient client;
    private final InventoryPackEnvironment environment;
    private final InventoryPackConfig config;
    private final InventoryPackKeys keys;
    private final InventoryLifecycle.Runtime inventoryHost;
    private final ProfileMigration.SharedSteps sharedMigrations = new ProfileMigration.SharedSteps(() -> null);
    private final InventoryMod inventory;
    private final PackOrganizer packs;
    private final Set<String> protectedProfiles = new HashSet<>();
    private final List<String> packEncodingErrors = new ArrayList<>();
    private boolean initialized, loading = true, stopped, dirty;
    private long ticks, nextSaveTick, nextDiagnosticTick, nextSnapshotTick;
    private JsonObject savedSnapshot;
    private Connection connection;
    private String observedBrand;

    private InventoryPackRuntime(MinecraftClient client) {
        this.client = Objects.requireNonNull(client);
        environment = InventoryPackEnvironment.capture();
        config = new InventoryPackConfig(FabricLoader.getInstance().getConfigDir().resolve("renderhud-inventory-pack.json"));
        keys = new InventoryPackKeys(client);
        inventoryHost = new InventoryLifecycle.Runtime(System::currentTimeMillis, keys.inventoryRegistry());
        // The target is a production client, including a Loom development run. Export is a separate tool.
        inventoryHost.environment(false, false);
        inventoryHost.traits(InventoryPackTraits::create);
        inventoryHost.policyHost(new InventoryHost());
        inventoryHost.keyDispatcher().host(keys);
        inventoryHost.criteriaServer(() -> {
            var server = client.getCurrentServerEntry();
            return server == null ? null : () -> server.address;
        });
        inventoryHost.labels(new InventorySettingsLabels());
        inventoryHost.broadcaster(new InventoryLifecycle.Broadcast() {
            public void feature(String ownerId, boolean value) { requestSave(); }
            public void option(String ownerId, String settingId, Object value) { requestSave(); }
        });
        inventory = new InventoryMod(environment.versionOrdinal(), System::currentTimeMillis, Util::getMeasuringTimeMs);
        packs = new PackOrganizer(new PackHost(), keys.packRegistry(), sharedMigrations);
    }

    /** Called once by InventoryPackClient before installing hooks/callbacks. */
    public static synchronized InventoryPackRuntime initialize(MinecraftClient client) {
        if (instance != null) {
            if (instance.client != client) throw new IllegalStateException("Inventory/Pack belongs to a different Minecraft client");
            return instance;
        }
        InventoryPackRuntime runtime = new InventoryPackRuntime(client);
        instance = runtime; // Bridges called during registration see the same identities.
        runtime.initializeOwners();
        return runtime;
    }

    public static InventoryPackRuntime instance() {
        if (instance == null) throw new IllegalStateException("Inventory/Pack client entrypoint has not initialized");
        return instance;
    }

    /** Safe for mixins reached before Fabric's client entrypoints. */
    public static boolean isInitialized() { return instance != null && instance.initialized && !instance.stopped; }
    public boolean initialized() { return initialized && !stopped; }
    public InventoryMod inventory() { return inventory; }
    public PackOrganizer packs() { return packs; }
    public InventoryLifecycle.Runtime inventoryHost() { return inventoryHost; }
    public InventoryPackEnvironment environment() { return environment; }
    public InventoryPackKeys keys() { return keys; }
    public Path configurationPath() { return config.path(); }
    public boolean persistenceAvailable() { return config.writable() && protectedProfiles.isEmpty(); }

    private void initializeOwners() {
        try { config.load(); }
        catch (IOException failure) { LOGGER.error("Cannot read {}; using memory defaults and preserving the file", config.path(), failure); }
        inventory.initialize(inventoryHost);
        dev.renderhud.inventorypack.settings.InventoryProfileColors.install(inventory);
        packs.initialize();
        try { inventory.lifecycle().loadConfiguration(config.profile(InventoryMod.ID)); }
        catch (RuntimeException failure) { protectProfile(InventoryMod.ID, failure); }
        try { packs.loadRegistered(config.profile(PackOrganizer.ID)); }
        catch (RuntimeException failure) {
            protectProfile(PackOrganizer.ID, failure);
            // Finish the staged owner even if the host envelope rejected the input.
            if (packs.owner().stage() != OwnerLifecycle.Stage.COMPLETE) packs.finishRegistration();
        }
        for (String failure : packs.loadErrors()) protectProfile(PackOrganizer.ID, new IllegalArgumentException(failure));
        drainDiagnostics(true);
        keys.inventoryOptions(inventory);
        loading = false;
        initialized = true;
        if (persistenceAvailable()) {
            savedSnapshot = config.savedSnapshot();
            try { if (!Objects.equals(savedSnapshot, snapshot())) requestSave(); }
            catch (RuntimeException failure) {
                LOGGER.error("Cannot snapshot initial Inventory/Pack configuration", failure);
                requestSave();
            }
        }
        LOGGER.info("Inventory/Pack initialized for Minecraft {} (recovered ordinal {}), configuration {}",
                environment.minecraftVersion(), environment.versionOrdinal(), config.path());
    }

    /** Coalesces UI/input changes on the game thread; no disk or portable state access on callers' threads. */
    public void requestSave() {
        if (!client.isOnThread()) { client.execute(this::requestSave); return; }
        if (loading || stopped) return;
        if (!dirty) nextSaveTick = ticks + 10;
        dirty = true;
    }

    public void openSettings(Screen parent) {
        if (!client.isOnThread()) { client.execute(() -> openSettings(parent)); return; }
        if (initialized()) dev.renderhud.client.RenderHudClient.instance().openModuleSettings("inventory-mod", parent);
    }

    /** Fabric END_CLIENT_TICK. Hooks own C04508/inventory snapshots; this owns host observations and disk writes. */
    void tick() {
        if (!initialized()) return;
        ticks++;
        inventoryHost.onSkyblock(InventoryMinecraftContext.onSkyblock(client));
        if (connection != null && client.getNetworkHandler() == connection.handler) observeBrand(connection.handler.getBrand());
        keys.tick();
        // Locked slots, bindings and HUD placement also mutate outside option setters.
        if (ticks >= nextSnapshotTick && persistenceAvailable()) {
            nextSnapshotTick = ticks + 20;
            try { if (!Objects.equals(savedSnapshot, snapshot())) requestSave(); }
            catch (RuntimeException failure) {
                LOGGER.error("Cannot snapshot Inventory/Pack configuration; existing disk state is preserved", failure);
                nextSnapshotTick = ticks + 100;
            }
        }
        if (dirty && ticks >= nextSaveTick) flush();
        if (ticks >= nextDiagnosticTick) { drainDiagnostics(false); nextDiagnosticTick = ticks + 100; }
    }

    void joined(ClientPlayNetworkHandler handler) {
        if (!initialized() || connection != null && connection.handler == handler) return;
        if (connection != null) disconnected();
        connection = new Connection(handler);
        observedBrand = null;
        inventoryHost.joinServer(connection);
        inventory.lifecycle().refreshEnabled();
        packs.owner().updateEnabled();
        inventoryHost.events.post(InventoryEvents.C04398.class, InventoryEvents.C04398::new);
        applyPackCriteria();
        observeBrand(handler.getBrand());
    }

    void disconnected() {
        if (!initialized()) return;
        if (connection == null) { flush(); return; }
        inventoryHost.events.post(InventoryEvents.C04380.class, InventoryEvents.C04380::new);
        inventoryHost.leaveServer();
        inventoryHost.onSkyblock(false);
        AllowedState allowed = packs.owner().traits().get(OwnerTraits.ALLOWED);
        if (allowed != null) {
            allowed.clearCriteria(packs.owner());
            allowed.override(packs.owner(), Setting.OverrideKind.SERVER, null);
        }
        if (packs.enabledSetting.overrideKind() == Setting.OverrideKind.SERVER) {
            packs.enabledSetting.override(Setting.OverrideKind.SERVER, null);
        }
        for (Setting<?> setting : packs.settings.all()) {
            if (setting.overrideKind() == Setting.OverrideKind.SERVER) setting.override(Setting.OverrideKind.SERVER, null);
        }
        connection = null;
        observedBrand = null;
        inventory.lifecycle().refreshEnabled();
        packs.owner().updateEnabled();
        flush();
    }

    /** Observes vanilla's decoded brand after it changes; never replaces a payload receiver. */
    private void observeBrand(String brand) {
        if (brand == null || Objects.equals(observedBrand, brand)) return;
        observedBrand = brand;
        inventoryHost.events.post(InventoryEvents.C04386.class, () -> new InventoryEvents.C04386("minecraft:brand"));
        applyPackCriteria();
    }

    private void applyPackCriteria() {
        var server = client.getCurrentServerEntry();
        AllowedState allowed = packs.owner().traits().get(OwnerTraits.ALLOWED);
        if (server != null && allowed != null) allowed.applyCriteria(packs.owner(), server.address);
    }

    void stop() {
        if (!initialized()) return;
        disconnected();
        inventory.lifecycle().deactivate();
        drainDiagnostics(false);
        stopped = true;
    }

    /** Explicit flush for lifecycle boundaries; still compares direct payload mutations to the last disk state. */
    public void flush() {
        if (!client.isOnThread()) { client.execute(this::flush); return; }
        if (loading || stopped || !persistenceAvailable()) return;
        try {
            JsonObject next = snapshot();
            if (Objects.equals(next, savedSnapshot) && !dirty) return;
            config.save(next);
            savedSnapshot = next;
            dirty = false;
        } catch (IOException | RuntimeException failure) {
            LOGGER.error("Cannot save {}; changed state remains in memory (persistence available: {})", config.path(), persistenceAvailable(), failure);
            dirty = true;
            nextSaveTick = ticks + 100;
        }
    }

    private JsonObject snapshot() {
        Map<String, Map<String, Object>> profiles = new LinkedHashMap<>();
        if (!protectedProfiles.contains(InventoryMod.ID)) try { profiles.put(InventoryMod.ID, inventory.save()); }
        catch (RuntimeException failure) {
            protectProfile(InventoryMod.ID, failure);
            throw failure;
        }
        if (drainInventoryPersistenceFailures(false)) {
            var failure = new IllegalStateException("Inventory profile serialization reported a failure");
            protectProfile(InventoryMod.ID, failure);
            throw failure;
        }
        if (!protectedProfiles.contains(PackOrganizer.ID)) {
            packEncodingErrors.clear();
            try { profiles.put(PackOrganizer.ID, packs.save()); }
            catch (RuntimeException failure) {
                protectProfile(PackOrganizer.ID, failure);
                throw failure;
            }
            if (!packEncodingErrors.isEmpty()) {
                var failure = new IllegalStateException("Pack profile serialization failed: " + String.join("; ", packEncodingErrors));
                protectProfile(PackOrganizer.ID, failure);
                throw failure;
            }
        }
        return config.snapshot(profiles, environment);
    }

    private void protectProfile(String id, Throwable failure) {
        protectedProfiles.add(id);
        LOGGER.error("Cannot decode or encode portable profile {}; configuration writes are disabled to preserve disk state", id, failure);
    }

    private void drainDiagnostics(boolean duringLoad) {
        drainInventoryPersistenceFailures(duringLoad);
        Map<String, Options> options = Map.of(
                InventoryMod.ID, inventory.options,
                InventoryMod.Locking.ID, inventory.locking.options,
                InventoryMod.Binding.ID, inventory.binding.options,
                InventoryHud.ID, inventory.hud.options,
                InventorySearch.ID, inventory.search.options);
        options.forEach((id, store) -> {
            if (duringLoad) for (String error : store.errors()) {
                protectProfile(InventoryMod.ID, new IllegalArgumentException(id + ": " + error));
            }
            for (var failure : store.drainFrameworkFailures()) {
                if (duringLoad) protectProfile(InventoryMod.ID, failure.error());
                else LOGGER.error("Inventory setting operation failed for {}.{}", id, failure.id(), failure.error());
            }
            for (var failure : store.drainBroadcastFailures()) LOGGER.error("Inventory setting broadcast failed for {}", id, failure);
        });
        for (var failure : inventory.lifecycle().drainRegistrationFailures()) LOGGER.error("Inventory registration failed", failure);
        for (var failure : inventoryHost.drainBroadcastFailures()) LOGGER.error("Inventory host broadcast failed", failure);
        for (var failure : inventoryHost.events.drainFailures()) LOGGER.error("Inventory portable event listener failed", failure);
    }

    /** A portable save can return partial output and queue the error; reject that snapshot before writing. */
    private boolean drainInventoryPersistenceFailures(boolean duringLoad) {
        boolean failed = false;
        for (var failure : inventory.drainChildPersistenceFailures()) {
            failed = true;
            if (duringLoad) protectProfile(InventoryMod.ID, failure.error());
            else LOGGER.error("Inventory child profile operation failed for {}", failure.id(), failure.error());
        }
        for (var failure : inventory.lifecycle().drainConfigurationFailures()) {
            failed = true;
            if (duringLoad) protectProfile(InventoryMod.ID, failure);
            else LOGGER.error("Inventory configuration operation failed", failure);
        }
        return failed;
    }

    private static String translate(String key, Object... arguments) {
        String fallback = InventorySettingsLabels.translate(key, key);
        return arguments.length == 0 ? fallback : Text.translatableWithFallback(key, fallback, arguments).getString();
    }

    private final class InventoryHost implements InventoryPolicy.Host {
        private final InventoryPolicy.Recorder recorder = new InventoryPolicy.Recorder() {
            public boolean recording() { return false; }
            public InventoryPolicy.Session session() { throw new IllegalStateException("No Rewind recorder is installed"); }
        };
        public boolean clientPresent() { return !stopped; }
        public boolean managerPresent() { return inventoryHost != null; }
        public boolean rewinding() { return false; }
        public InventoryPolicy.Recorder recorder() { return recorder; }
        public void configurationChanged(Options.Setting setting) { requestSave(); }
    }

    private final class PackHost implements OwnerLifecycle.Runtime {
        public String translate(String path, String key, Object... arguments) {
            return InventoryPackRuntime.translate(path + "." + key, arguments);
        }
        public OwnerLifecycle.Server server() { return connection; }
        public Object resource(String location) { return Identifier.tryParse(location); }
        public boolean worldPresent() { return client.world != null; }
        public boolean replaying() { return false; }
        public boolean apolloAvailable() { return false; }
        public int versionOrdinal() { return environment.versionOrdinal(); }
        public int maximumVersionOrdinal() { return environment.maximumVersionOrdinal(); }
        public boolean hasModule(String name) { return false; } // Original module identities are not Fabric mod IDs.
        public boolean productionBuild() { return true; }
        public boolean metadataGeneration() { return false; }
        public ProfileMigration.SharedSteps migrations() { return sharedMigrations; }
        public void dirtySetting(BooleanSetting setting) { requestSave(); }
        public void postEnabled(OwnerLifecycle owner, boolean enabled) { requestSave(); }
        public void codecError(String message) {
            packEncodingErrors.add(message);
            LOGGER.error("Pack portable codec: {}", message);
        }
        public void caught(Throwable failure) {
            if (loading) protectProfile(PackOrganizer.ID, failure);
            else LOGGER.error("Pack portable host operation failed", failure);
        }
        public void graphDiagnostic(String message) { LOGGER.debug("Pack settings graph: {}", message); }
    }

    private static final class Connection implements OwnerLifecycle.Server {
        private final ClientPlayNetworkHandler handler;
        private Connection(ClientPlayNetworkHandler handler) { this.handler = Objects.requireNonNull(handler); }
    }
}
