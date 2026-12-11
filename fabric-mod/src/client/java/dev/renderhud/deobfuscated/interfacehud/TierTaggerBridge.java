package dev.renderhud.deobfuscated.interfacehud;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.lunarmodules.modules.tiertagger.TierData;
import dev.lunarmodules.modules.tiertagger.TierTagger;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

public final class TierTaggerBridge extends HudBridge {
    public static class Colors {
        public int HT1 = -12470, LT1 = -2772139, HT2 = -5983289, LT2 = -7828075, HT3 = -2258871, LT3 = -5019600;
        public int HT4 = -10134663, LT4 = -10134663, HT5 = -10134663, LT5 = -10134663;
        Map<String, Integer> values() { return Map.of("HT1", HT1, "LT1", LT1, "HT2", HT2, "LT2", LT2, "HT3", HT3, "LT3", LT3, "HT4", HT4, "LT4", LT4, "HT5", HT5, "LT5", LT5); }
    }
    public static final class Options extends Colors {
        public boolean enabled;
        public TierData.Source tierSource = TierData.Source.MCTIERS_COM;
        public String gameMode = "none";
        public final TierTagger.Settings policy = new TierTagger.Settings();
    }
    private static final Gson GSON = new Gson();
    private static final Logger LOG = LoggerFactory.getLogger("renderhud-tier-tagger");
    private static final Pattern UUID_IN_PATH = Pattern.compile("(?i)[0-9a-f]{8}-?[0-9a-f]{4}-?[0-9a-f]{4}-?[0-9a-f]{4}-?[0-9a-f]{12}");
    // Exact ordinal sequence read from decompiled/genesis/versions.conf, including disabled legacy entries.
    private static final List<String> VERSIONS = List.of("1.7.10", "1.8.9", "1.9.4", "1.10.2", "1.11.2", "1.12.2", "1.16.1", "1.16.5", "1.17", "1.17.1", "1.18.1", "1.18.2", "1.19-pre3", "1.19", "1.19.2", "1.19.3", "1.19.4", "1.20", "1.20.1", "1.20.2", "1.20.3", "1.20.4", "1.20.5", "1.20.6", "1.21", "1.21.1", "1.21.2", "1.21.3", "1.21.4", "1.21.5", "1.21.6", "1.21.7", "1.21.8", "1.21.9", "1.21.10", "1.21.11", "26.1", "26.1.1", "26.1.2", "26.2", "26.3");
    private final Options options = new Options();
    private Path metadataFile = FabricLoader.getInstance().getGameDir().resolve("offline/multiver/tier-tagger.json");
    private Path dataRoot = FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable/tier-data");
    private final ExecutorService executor = Executors.newSingleThreadExecutor(task -> { Thread thread = new Thread(task, "renderhud-local-tiers"); thread.setDaemon(true); return thread; });
    private TierTagger module;
    private Object world;
    TierTaggerBridge() { super("tier-tagger", TierTagger.ID); rebuild(); syncOptions(); }
    private void rebuild() {
        var metadata = new TierData.Metadata(28, id -> { int ordinal = VERSIONS.indexOf(id); return ordinal < 0 ? OptionalInt.empty() : OptionalInt.of(ordinal); }, 28, LOG::info);
        // The local provider file is optional. Leave the empty metadata model intact when absent.
        if (Files.exists(metadataFile)) metadata.initialize(ignored -> Files.readString(metadataFile, StandardCharsets.UTF_8),
                failure -> LOG.error("Cannot read local tier metadata {}", metadataFile, failure));
        var providers = new EnumMap<TierData.Source, TierData.Provider>(TierData.Source.class);
        Path profileRoot = dataRoot;
        for (var source : TierData.Source.values()) {
            // Transport only reads a user-provided local payload. URL is used solely as the source's UUID lookup key.
            var http = new TierData.Http(request -> localResponse(profileRoot, source, request), "fabric-1.21.4", LOG::info,
                    (millis, timeout) -> { throw new UnsupportedOperationException("Remote/async tier transport is disabled"); });
            providers.put(source, new TierData.Provider(source, metadata, 28, true, http, executor, System::currentTimeMillis, LOG::info));
        }
        module = new TierTagger(28, metadata, providers, System::currentTimeMillis, () -> {});
        module.phase(TierTagger.Phase.COMPLETE);
    }
    private CompletableFuture<TierData.Response> localResponse(Path profileRoot, TierData.Source source, TierData.Request request) {
        try {
            var match = UUID_IN_PATH.matcher(request.url());
            if (!match.find()) throw new IllegalArgumentException("Provider request does not contain a UUID");
            String compact = match.group().replace("-", "");
            UUID id = UUID.fromString(compact.substring(0, 8) + "-" + compact.substring(8, 12) + "-" + compact.substring(12, 16) + "-" + compact.substring(16, 20) + "-" + compact.substring(20));
            Path file = profileRoot.resolve(source.name()).resolve(id + ".json");
            if (!Files.isRegularFile(file)) return CompletableFuture.completedFuture(new TierData.Response(404, ""));
            return CompletableFuture.completedFuture(new TierData.Response(200, Files.readString(file, StandardCharsets.UTF_8)));
        } catch (Exception failure) { return CompletableFuture.failedFuture(failure); }
    }
    @Override public Object settings() { return options; }
    @Override public boolean enabled() { return options.enabled; }
    @Override public List<String> settingChoices(String path) {
        if (!path.equals("gameMode")) return List.of();
        var modes = module.provider().modes().stream().map(TierData.Mode::apiName).toList();
        return modes.isEmpty() ? List.of(TierData.Mode.NONE.apiName()) : modes;
    }
    @Override public String settingUnavailableReason(String path) {
        return path.equals("gameMode") && module.provider().modes().isEmpty()
                ? "Load local tier metadata to select a game mode." : "";
    }
    @Override public void enabled(boolean value) { options.enabled = value; module.setEnabled(value); }
    @Override public String limitations() { return "Only user-provided local provider payloads are read. Metadata: offline/multiver/tier-tagger.json; profiles: config/renderhud-portable/tier-data/SOURCE/UUID.json. Missing metadata/API/data produces no fabricated tiers. Native label layout is Minecraft's."; }
    @Override public void changed() {
        if (module.enabled() != options.enabled) module.setEnabled(options.enabled);
        if (module.source() != options.tierSource) { module.setSource(options.tierSource); options.gameMode = module.mode().apiName(); }
        if (!module.mode().apiName().equals(options.gameMode)) module.setMode(module.provider().find(options.gameMode).orElse(TierData.Mode.NONE));
        module.configure(next -> {
            var policy = options.policy;
            next.tierDisplayMode = policy.tierDisplayMode; next.shownStatistic = policy.shownStatistic; next.mcTiersFormat = policy.mcTiersFormat;
            next.suffix = policy.suffix; next.separateNametag = policy.separateNametag; next.showRetired = policy.showRetired;
            next.showGmIcons = policy.showGmIcons; next.showRegion = policy.showRegion;
            next.switchTierSource = policy.switchTierSource; next.switchGameMode = policy.switchGameMode;
            next.colors.clear(); next.colors.putAll(options.values());
        });
    }
    @Override public JsonObject save() {
        var json = GSON.toJsonTree(module.save()).getAsJsonObject(); json.addProperty("enabled", options.enabled); return json;
    }
    @Override public void load(JsonObject json) {
        Map<String, Object> values = GSON.fromJson(json, new TypeToken<Map<String, Object>>() {}.getType());
        module.phase(TierTagger.Phase.LOADING_CONFIG); module.load(values);
        // load() already resolves the persisted source and mode. Replaying the source
        // selector here would add an unsaved remembered-mode entry and replace that mode.
        module.phase(TierTagger.Phase.COMPLETE);
        options.enabled = json.has("enabled") && json.get("enabled").getAsBoolean(); module.setEnabled(options.enabled);
        syncOptions();
    }
    private void syncOptions() {
        options.tierSource = module.source(); options.gameMode = module.mode().apiName();
        PortableSettings.load(options.policy, GSON.toJsonTree(module.save()).getAsJsonObject());
        var colors = new JsonObject(); module.settings().colors.forEach(colors::addProperty); PortableSettings.load(options, colors);
    }
    @Override public void tick(MinecraftClient client) {
        if (world != client.world) { module.worldReset(); world = client.world; }
        if (enabled()) module.pump();
    }
    @Override public void disconnected() { module.worldReset(); world = null; }
    public void close() { module.setEnabled(false); module.clearCaches(); executor.shutdownNow(); }
    record LocalFiles(Path metadata, Path profiles) {}
    LocalFiles localFiles() { return new LocalFiles(metadataFile, dataRoot); }
    void evidenceFiles(LocalFiles files) {
        if (!dev.renderhud.deobfuscated.evidence.ModuleEvidence.enabled()) throw new IllegalStateException("Local evidence override is opt-in only");
        var config = save(); module.worldReset(); metadataFile = files.metadata(); dataRoot = files.profiles(); rebuild(); load(config);
    }
    void input(int key, int scan, int action, boolean mouse) {
        var client = MinecraftClient.getInstance();
        if (!enabled() || action != GLFW.GLFW_PRESS || client.currentScreen != null) return;
        if (NativeBindings.matches(options.policy.switchTierSource, key, scan, mouse)) cycle(true);
        if (NativeBindings.matches(options.policy.switchGameMode, key, scan, mouse)) cycle(false);
    }
    private void cycle(boolean source) {
        var client = MinecraftClient.getInstance();
        var message = source ? module.cycleSource(client.player != null, s -> s.id) : module.cycleMode(client.player != null, s -> s.id);
        message.ifPresent(value -> { if (client.player != null) client.player.sendMessage(NativeHudText.unwrap(value.body()), false); });
        syncOptions(); PortableModuleRegistry.instance().save(this);
    }
    @Override public List<Action> actions() {
        return List.of(new Action("Cycle tier source", () -> cycle(true)), new Action("Cycle game mode", () -> cycle(false)),
                bind("Bind tier source", true), bind("Bind game mode", false),
                new Action("Reload local metadata and profiles", () -> { var config = save(); module.worldReset(); rebuild(); load(config); }),
                new Action("Clear tier caches", () -> module.clearCaches()));
    }
    private Action bind(String label, boolean source) {
        return new Action(label, () -> {
            var client = MinecraftClient.getInstance(); client.setScreen(new BindingScreen(client.currentScreen, (id, modifiers) -> {
                if (source) options.policy.switchTierSource = id; else options.policy.switchGameMode = id;
                PortableModuleRegistry.instance().save(this);
            }));
        });
    }
    record Lines(List<Text> lines, Text main) {}
    Lines decorate(PlayerEntity player, List<Text> lines, Text main) {
        var client = MinecraftClient.getInstance();
        var team = player.getScoreboardTeam();
        var fact = new TierTagger.Player(player.getUuid(), player.getGameProfile().getName(), player == client.player, false, false, team == null ? null : team.getName());
        var nativeNodes = new java.util.IdentityHashMap<TierTagger.Text, Text>();
        var converted = new ArrayList<TierTagger.Text>();
        TierTagger.Text selected = null;
        for (var line : lines) { var value = NativeHudText.tier(line); nativeNodes.put(value, line); converted.add(value); if (line == main) selected = value; }
        var event = new TierTagger.NametagEvent(fact, converted, selected);
        // External Hypixel classification is unavailable; no server-name heuristic is substituted.
        module.onNametag(event, false);
        var result = event.lines.stream().map(value -> nativeNodes.containsKey(value) ? nativeNodes.get(value) : NativeHudText.unwrap(value)).toList();
        int index = event.lines.indexOf(event.name());
        return new Lines(result, index < 0 ? main : result.get(index));
    }
}
