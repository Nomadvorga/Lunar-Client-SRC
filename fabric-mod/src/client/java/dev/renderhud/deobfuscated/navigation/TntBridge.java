package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.tntcountdown.TntCountdownModule;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.TntEntity;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

final class TntBridge extends NavigationBridge {
    final TntCountdownModule owner = new TntCountdownModule();
    private final Set<TntEntity> seen = Collections.newSetFromMap(new IdentityHashMap<>());
    private Object world;
    public static final class FuseOptions { public int adjustFuseTime; }
    private final FuseOptions fuse = new FuseOptions();
    TntBridge() { super("tnt-countdown", TntCountdownModule.ID); }
    public Object settings() { return java.util.Map.of("options", owner.settings(), "fuse", fuse); }
    public com.google.gson.JsonObject save() {
        var result = dev.renderhud.deobfuscated.PortableSettings.save(settings());
        // Root map serialization visits portable-package beans only; this owned facade
        // still needs its explicit persisted node.
        result.add("fuse", dev.renderhud.deobfuscated.PortableSettings.save(fuse));
        return result;
    }
    public boolean enabled() { return owner.settings().enabled; }
    public void enabled(boolean value) { if (enabled() != value) { owner.setEnabled(value); seen.clear(); } }
    public void changed() {
        fuse.adjustFuseTime = Math.clamp(fuse.adjustFuseTime, -80, 80); owner.settings().adjustFuseTime(fuse.adjustFuseTime);
        if (!enabled()) { owner.cleanup(); seen.clear(); }
    }
    public String limitations() { return "Live TNT tracked-data fuse and portable depth-tested countdown labels. Late-observed TNT uses its actual remaining fuse as its initial maximum, avoiding a reset to 80 ticks. Apollo fuse packets and legacy Bedwars detection are unavailable. No local explosion simulation is changed."; }
    private TntCountdownModule.Environment environment() {
        return new TntCountdownModule.Environment(NavigationModules.MODERN_CAPABILITIES, null, false, TntCountdownModule.SOLID_COLORS);
    }
    public void tick(MinecraftClient client) {
        if (world != client.world) { disconnected(); world = client.world; }
        if (!enabled() || client.world == null) { if (!enabled()) { owner.cleanup(); seen.clear(); } return; }
        seen.removeIf(TntEntity::isRemoved);
        for (var entity : client.world.getEntities()) if (entity instanceof TntEntity tnt && !tnt.isRemoved() && tnt.getFuse() > 0 && seen.add(tnt)) {
            // Source spawn writes are supplied an observed baseline: enabling mid-fuse must
            // not restart a live entity. Adapter lifetime is the actual entity reference.
            observe(owner, new LiveTnt(tnt), environment());
        }
        owner.onTick(environment());
    }
    void world(WorldRenderContext context, NavigationWorldCanvas canvas) {
        if (!enabled()) return;
        canvas.evidence(id());
        var camera = context.camera(); var p = camera.getPos();
        owner.render(canvas, new TntCountdownModule.Camera(p.x, p.y, p.z, camera.getYaw(), camera.getPitch(), false, false), false);
    }
    public void disconnected() { owner.cleanup(); seen.clear(); world = null; }
    static void observe(TntCountdownModule owner, TntCountdownModule.TntEntity entity, TntCountdownModule.Environment environment) {
        int previous = owner.defaultFuse();
        owner.defaultFuse(entity.snapshot().fuse());
        try { owner.onTntSpawn(entity, environment); }
        finally { owner.defaultFuse(previous); }
    }
    private static final class LiveTnt implements TntCountdownModule.TntEntity {
        private final TntEntity entity;
        private int maximum;
        LiveTnt(TntEntity entity) { this.entity = entity; maximum = entity.getFuse(); }
        public TntCountdownModule.EntitySnapshot snapshot() {
            return new TntCountdownModule.EntitySnapshot(entity.getUuid(), entity.getId(), entity.getX(), entity.getY(), entity.getZ(),
                    entity.getFuse(), maximum, entity.isRemoved());
        }
        public void setMaximumFuse(int ticks) { maximum = ticks; }
        public void setFuse(int ticks) { if (entity.getFuse() != ticks) entity.setFuse(ticks); }
    }
}
