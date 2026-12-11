package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.killsounds.*;
import dev.renderhud.deobfuscated.ModuleBridge;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Util;
import net.minecraft.util.math.Box;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import javax.sound.sampled.*;

final class KillSoundsBridge implements ModuleBridge {
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(r -> { Thread t = new Thread(r, "communication-killsounds"); t.setDaemon(true); return t; });
    private final Set<Clip> clips = ConcurrentHashMap.newKeySet();
    private boolean watching;
    private Object world;
    private final KillSounds.Diagnostics diagnostics = (text, error) -> { CommunicationModules.LOG.warn(text, error); };
    final KillSounds model = new KillSounds(CommunicationModules::directory, new KillSounds.Filesystem() {
        public boolean exists(Path p) { return Files.exists(p); }
        public boolean mkdir(Path p) { try { Files.createDirectories(p); return true; } catch (java.io.IOException e) { return false; } }
        public List<Path> list(Path p) throws java.io.IOException { try (var files = Files.list(p)) { return files.filter(Files::isRegularFile).toList(); } }
        public long size(Path p) throws java.io.IOException { return Files.size(p); }
    }, (uri, volume, repeat, sourceFlag) -> {
        if (CommunicationModules.smoke()) return null;
        Path file = Path.of(java.net.URI.create(uri));
        if (!file.toAbsolutePath().normalize().getParent().equals(CommunicationModules.directory().resolve("killsounds").toAbsolutePath().normalize())) throw new IllegalArgumentException("Kill sound must be in the configured folder");
        Clip clip = AudioSystem.getClip();
        try (AudioInputStream stream = AudioSystem.getAudioInputStream(file.toFile())) {
            clip.open(stream);
            if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                var gain = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
                gain.setValue(Math.clamp((float)(20 * Math.log10(volume)), gain.getMinimum(), gain.getMaximum()));
            } else if (volume != 1) throw new UnsupportedOperationException("Audio device has no volume control");
            clips.add(clip);
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    CommunicationEvidence.killPlaybackStopped(clip, event.getFramePosition());
                    clips.remove(clip); clip.close();
                }
            });
            CommunicationEvidence.killPlayback(file, clip);
            clip.start();
            return clip;
        } catch (Exception failure) { CommunicationEvidence.killPlaybackFailed(clip); clips.remove(clip); clip.close(); throw failure; }
    }, diagnostics, retry -> { if (CommunicationModules.CLIENT.isOnThread()) return true; CommunicationModules.CLIENT.execute(retry); return false; });
    final KillPatterns patterns = new KillPatterns(System::nanoTime);
    final KillEvents events = new KillEvents(model, patterns, System::nanoTime, task -> {
        var atEvent = CommunicationModules.CLIENT.world;
        CommunicationModules.CLIENT.send(() -> { if (enabled() && atEvent != null && CommunicationModules.CLIENT.world == atEvent) task.run(); });
    }, new KillEvents.Geometry() {
        public KillEvents.Box expand(KillEvents.Box b, double x, double y, double z) { return box(nativeBox(b).expand(x,y,z)); }
        public boolean intersects(KillEvents.Box a, KillEvents.Box b) { return nativeBox(a).intersects(nativeBox(b)); }
        public double jomlDistanceSquared(KillEvents.Vec a, KillEvents.Vec b) { return new org.joml.Vector3d(a.x(),a.y(),a.z()).distanceSquared(b.x(),b.y(),b.z()); }
    });
    KillSoundsBridge() { model.refresh(); }
    public String id() { return "kill-sounds"; }
    public String sourceId() { return KillSounds.ID; }
    public Object settings() { return model; }
    public boolean enabled() { return model.enabled; }
    public void enabled(boolean value) { model.enabled = value; if (value) startWatch(); }
    public JsonObject save() { return CommunicationModules.json(model.save()); }
    public void load(JsonObject data) { model.load(CommunicationModules.map(data)); }
    public String limitations() { return "Native melee/projectile hit/removal correlation, translated death messages and BEDWARS title gate. Server patterns/game identity require local data/provider. WAV/MP3 decoding depends on Java Sound providers; failures are reported. Smoke suppresses playback."; }
    void installEvents() {
        AttackEntityCallback.EVENT.register((player, world, hand, target, hit) -> {
            if (enabled() && world.isClient() && player == CommunicationModules.CLIENT.player && target instanceof PlayerEntity p) events.onMelee(true, player(p));
            return ActionResult.PASS;
        });
    }
    private void startWatch() {
        if (watching) return; watching = true;
        model.onProfileOpen((directory, kinds) -> {
            var watch = directory.getFileSystem().newWatchService();
            directory.register(watch, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY);
            return new KillSounds.PollingWatch() {
                public List<?> pollEvents() { List<Object> result = new ArrayList<>(); for (WatchKey key; (key = watch.poll()) != null;) { result.addAll(key.pollEvents()); key.reset(); } return result; }
                public void close() throws Exception { watch.close(); }
            };
        }, (action, initial, period) -> { var task = scheduler.scheduleAtFixedRate(action, initial, period, TimeUnit.SECONDS); return task::cancel; });
        reloadPatterns();
    }
    private void reloadPatterns() {
        Path file = CommunicationModules.directory().resolve(KillPatterns.FILE_NAME);
        if (Files.isRegularFile(file)) patterns.load(CommunicationModules.directory(), Files::readString, diagnostics);
        else { patterns.reload("[]", diagnostics); CommunicationModules.LOG.info("Kill Sounds server patterns unavailable: {}", file); }
    }
    public void tick(MinecraftClient c) { if (enabled() && !watching) startWatch(); if (world != c.world) { world = c.world; events.onWorldChange(); } }
    private static KillEvents.Box box(Box b) { return new KillEvents.Box(b.minX,b.minY,b.minZ,b.maxX,b.maxY,b.maxZ); }
    private static Box nativeBox(KillEvents.Box b) { return new Box(b.minX(),b.minY(),b.minZ(),b.maxX(),b.maxY(),b.maxZ()); }
    private KillEvents.Player player(PlayerEntity p) {
        var network = CommunicationModules.CLIENT.getNetworkHandler(); var tab = network == null ? null : network.getPlayerListEntry(p.getUuid());
        return new KillEvents.Player(p.getUuid(), tab == null ? null : tab.getDisplayName() == null ? "" : tab.getDisplayName().getString(), tab == null ? null : tab.getProfile().getName(), p.getDisplayName().getString(), p.hurtTime, box(p.getBoundingBox()));
    }
    private List<KillEvents.Player> players() { var w = CommunicationModules.CLIENT.world; return w == null ? List.of() : w.getPlayers().stream().map(this::player).toList(); }
    private static KillEvents.Vec vec(net.minecraft.util.math.Vec3d v) { return new KillEvents.Vec(v.x,v.y,v.z); }
    private KillEvents.Projectile projectile(Entity e) { return new KillEvents.Projectile(e.getId(), e instanceof PersistentProjectileEntity ? KillEvents.Weapon.ARROW : e instanceof FishingBobberEntity ? KillEvents.Weapon.ROD : KillEvents.Weapon.THROWABLE, vec(e.getPos()), vec(e.getVelocity()), box(e.getBoundingBox())); }
    void added(Entity e) {
        var local = CommunicationModules.CLIENT.player;
        if (enabled() && local != null && e instanceof ProjectileEntity p) events.onProjectileAdded(projectile(e), p.getOwner() == local, vec(local.getPos()));
    }
    void removed(Entity e) { if (enabled() && e instanceof ProjectileEntity) events.onProjectileRemoved(projectile(e), players()); }
    void hit(ProjectileEntity projectile, Entity hit) {
        if (enabled() && projectile.getWorld() == CommunicationModules.CLIENT.world)
            events.onProjectileEntityHit(projectile(projectile), hit instanceof PlayerEntity player ? player(player) : null, players());
    }
    void chat(Text text) {
        if (!enabled() || CommunicationModules.CLIENT.player == null) return;
        var content = text.getContent(); List<String> args = new ArrayList<>(); String key = "";
        if (content instanceof TranslatableTextContent t) { key = t.getKey(); for (Object a : t.getArgs()) args.add(a instanceof Text component ? component.getString() : null); }
        var state = CommunicationModules.server();
        events.onChat(() -> CommunicationModules.CLIENT.player == null ? null : player(CommunicationModules.CLIENT.player), new KillPatterns.Message(text.getString(), content instanceof TranslatableTextContent, key, args), state.hypixel(), state.gameType());
    }
    void title(Text title) { if (enabled()) events.onTitle(title.getString(), CommunicationModules.server().gameType()); }
    public void disconnected() { events.onWorldChange(); }
    public List<ModuleBridge.Action> actions() { return List.of(new ModuleBridge.Action("Kill sound files / preview", () -> CommunicationModules.CLIENT.setScreen(screen(CommunicationModules.CLIENT.currentScreen)))); }
    Screen screen(Screen parent) {
        return new CommunicationScreen(parent, "Kill Sounds") {
            KillSounds.Type type = KillSounds.Type.PLAYER_KILL;
            protected void init() {
                begin(); model.refresh();
                button("Module: " + enabled(), () -> { enabled(!enabled()); CommunicationModules.persist(KillSoundsBridge.this); clearAndInit(); });
                button("Type: " + type, () -> { type = KillSounds.Type.values()[(type.ordinal()+1)%KillSounds.Type.values().length]; clearAndInit(); });
                var setting = model.settings(type);
                button("Child enabled: " + setting.enabled, () -> { setting.enabled = !setting.enabled; CommunicationModules.persist(KillSoundsBridge.this); clearAndInit(); });
                button("File: " + setting.fileName(), () -> { if (!setting.choices().isEmpty()) { int i = setting.choices().indexOf(setting.fileName()); setting.fileName(setting.choices().get((i+1)%setting.choices().size())); CommunicationModules.persist(KillSoundsBridge.this); clearAndInit(); } });
                var volume = field("Volume 0..100", Integer.toString(setting.volume()));
                button("Save volume", () -> { setting.volume(Integer.parseInt(volume.getText())); CommunicationModules.persist(KillSoundsBridge.this); });
                button("Preview", () -> notice = model.preview(type) ? "Preview started: " + setting.fileName() : "No playable file; see log for decoder/device failure");
                button("Open sound folder", () -> model.openFolder(p -> Util.getOperatingSystem().open(p.toFile())));
                button("Reload server patterns", () -> { reloadPatterns(); notice = patterns.ruleCount() + " pattern rules loaded"; });
                if (patterns.ruleCount() == 0) notice = "No server pattern data; vanilla translated death messages remain available";
                done();
            }
        };
    }
    void close() { try { model.close(); } catch (Exception e) { diagnostics.failure("Closing kill sounds", e); } scheduler.shutdownNow(); for (Clip clip : clips) clip.close(); clips.clear(); }
}
