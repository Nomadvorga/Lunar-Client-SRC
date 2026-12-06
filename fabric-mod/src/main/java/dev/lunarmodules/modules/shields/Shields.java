package dev.lunarmodules.modules.shields;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.DoubleSupplier;
import java.util.function.LongSupplier;
import dev.lunarmodules.core.ChromaColor;

/** Source status remains MISMATCH (code-length); see evidence/ledger.tsv. */
public final class Shields {
    public static final String ID = "SHIELDS", SHIELD = "minecraft:shield";
    public static final String BREAK = "minecraft:item.shield.break", BLOCK = "minecraft:item.shield.block";
    public record Configuration(boolean enabled, boolean enableShieldColors, boolean animateColorTransition,
            int shieldActiveColor, int shieldInactiveColor, boolean shieldInactiveSound,
            boolean shieldUseSound, boolean ignore5Ticks, boolean betterBlocking,
            ColorEffects activeEffects, ColorEffects inactiveEffects) {
        public Configuration(boolean enabled, boolean colors, boolean animate, int active, int inactive,
                             boolean inactiveSound, boolean useSound, boolean ignore5, boolean better) {
            this(enabled, colors, animate, active, inactive, inactiveSound, useSound, ignore5, better, ColorEffects.defaults(), ColorEffects.defaults());
        }
        public static Configuration defaults() { return new Configuration(false, true, false, 0xff00ff00, 0xffff0000, true, true, true, true); }
    }
    public record ColorEffects(boolean chroma, int chromaSpeed, ChromaColor.Type chromaType, float saturation, float brightness) {
        public static ColorEffects defaults() { return new ColorEffects(false, 40, ChromaColor.Type.WAVE, 1.0F, 1.0F); }
    }
    public record ColorFrame(float scaledWidth, float scaledHeight, LongSupplier sourceNanos) {}
    public record Position(double x, double y, double z) {}
    public record Box(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {}
    public enum Hand { MAINHAND, OFFHAND }
    public interface Item { String registryName(); int maxUseDuration(); boolean axe(); }
    public interface Entity {
        UUID id(); Position position(); boolean alive();
    }
    public interface Player extends Entity {
        boolean blocking(); boolean usingItem();
        Item equipment(Hand hand);
        String mainHandRenderRegistryName(); String offHandRenderRegistryName();
        void setUseItem(Item item); void setUseItemRemaining(int ticks);
        /** Native C_00799.bridge$canShieldBeAttacked; implementation is absent in this artifact. */
        boolean canShieldBeAttacked(double x, double y, double z);
    }
    public interface World {
        /** Must return the native query order and native AABB intersection result. */
        List<? extends Entity> entities(Box box);
        List<? extends Player> players();
        void playSound(double x, double y, double z, String id, float volume, float pitch, boolean distanceDelay);
    }
    /** Global/rewind world and local client's sound world are distinct source lookups. */
    public record Context(Player localPlayer, World world, World localPlayerSoundWorld, boolean screenMatchesC02163) {}
    public enum CosmeticType { SHIELDS, HAND, OTHER }
    public record RenderVisibility(boolean spectator, boolean invisible, boolean invisibleToPlayer, boolean heldItemCosmetic) {}
    private final int versionOrdinal;
    private final boolean sourceSupportPredicate;
    private final DoubleSupplier random;
    private Configuration configuration = Configuration.defaults();
    private final Map<UUID, Integer> inactiveTicks = new HashMap<>(), useTicks = new HashMap<>();
    // Storage hook only: original does not read/write this field except its generated accessors.
    private int nativeRenderState = -1;

    public Shields(int versionOrdinal, boolean sourceSupportPredicate, DoubleSupplier random) {
        this.versionOrdinal = versionOrdinal; this.sourceSupportPredicate = sourceSupportPredicate; this.random = Objects.requireNonNull(random);
    }
    public boolean enabled() { return configuration.enabled() && sourceSupportPredicate; }
    public Configuration save() { return configuration; }
    public void load(Configuration value) { configuration = Objects.requireNonNull(value); }
    public void resetConfiguration() { load(Configuration.defaults()); }
    public boolean legacyEventsRegistered() { return versionOrdinal < 29; }
    public boolean soundOptionsVisible() { return versionOrdinal <= 28; }
    public int nativeRenderState() { return nativeRenderState; }
    public void nativeRenderState(int value) { nativeRenderState = value; }
    public Map<UUID, Integer> inactiveTicks() { return Map.copyOf(inactiveTicks); }
    public Map<UUID, Integer> useTicks() { return Map.copyOf(useTicks); }
    private void mark(UUID id, int ticks) {
        if (ticks != 5 || !configuration.ignore5Ticks()) inactiveTicks.merge(id, ticks, Math::max);
    }
    /** m_17221: identity of the local entity, not UUID equality. */
    public void entityStatus(Context c, Entity entity, int status) {
        if (!enabled() || !legacyEventsRegistered()) return;
        if (entity != c.localPlayer() && entity instanceof Player p && p.blocking()) {
            if (status == 30 || status == 29) mark(p.id(), status == 30 ? 100 : 5);
            if (configuration.shieldInactiveSound() && status == 30) sound(c, BREAK, entity.position());
        }
    }
    public void soundEvent(Context c, String sound, double x, double y, double z) {
        if (!enabled() || c.world() == null) return;
        if (BREAK.equals(sound) || BLOCK.equals(sound)) {
            List<Player> players = nearby(c, x, y, z, 0.5);
            if (!players.isEmpty()) mark(players.get(0).id(), BREAK.equals(sound) ? 100 : 5);
        }
    }
    /** m_17239/m_17240: decrement, discard prior boxed value, then remove new value <= 0. */
    private static void decrement(Map<UUID, Integer> values) {
        values.entrySet().removeIf(e -> { int old = e.getValue(); e.setValue(old - 1); return e.getValue() <= 0; });
    }
    public void tick(Context c) {
        if (!enabled()) return;
        decrement(inactiveTicks); decrement(useTicks);
        if (configuration.betterBlocking() && c.world() != null) {
            for (Player p : c.world().players()) if (p != c.localPlayer()) {
                if (p.usingItem() && versionOrdinal > 1) {
                    Item main = p.equipment(Hand.MAINHAND);
                    boolean mainShield = SHIELD.equals(main.registryName());
                    if (hasShieldRenderState(p) && (mainShield || main.maxUseDuration() == 0)) {
                        p.setUseItem(p.equipment(mainShield ? Hand.MAINHAND : Hand.OFFHAND));
                        int ticks = useTicks.computeIfAbsent(p.id(), id -> 72000);
                        p.setUseItemRemaining(ticks);
                    } else useTicks.remove(p.id());
                } else useTicks.remove(p.id());
            }
        }
    }
    public boolean hasShieldRenderState(Player p) {
        if (versionOrdinal < 5) return false;
        // Source obtains both render states before testing registry names.
        String main = p.mainHandRenderRegistryName(), off = p.offHandRenderRegistryName();
        return SHIELD.equals(main) || SHIELD.equals(off);
    }
    private List<Player> nearby(Context c, double x, double y, double z, double radius) {
        Box box = new Box(x - radius, y - radius, z - radius, x + radius, y + radius, z + radius);
        List<Player> result = new ArrayList<>();
        for (Entity e : Objects.requireNonNull(c.world(), "native world query required").entities(box))
            if (e != c.localPlayer() && e instanceof Player p && p.blocking() && p.alive() && hasShieldRenderState(p)) result.add(p);
        return result;
    }
    public void preAttack(Context c, Entity target) {
        if (!enabled() || !legacyEventsRegistered() || !configuration.shieldUseSound() || c.localPlayer() == null) return;
        Player local = c.localPlayer();
        if (!local.equipment(Hand.MAINHAND).axe()) {
            Position pos = local.position();
            if (target instanceof Player p && p.canShieldBeAttacked(pos.x(), pos.y(), pos.z())) sound(c, BLOCK, p.position());
        }
    }
    public void areaEvent(Context c, double x, double y, double z, float sourceM25124) {
        if (!enabled() || !legacyEventsRegistered() || !configuration.shieldUseSound() || c.world() == null) return;
        double diameter = sourceM25124 * 2.0F; // float multiplication precedes widening.
        for (Player p : nearby(c, x, y, z, diameter + 0.5))
            if (p.canShieldBeAttacked(x, y, z)) sound(c, BLOCK, p.position());
    }
    private void sound(Context c, String id, Position p) {
        float pitch = (float) (0.8F + random.getAsDouble() * 0.4F);
        Objects.requireNonNull(c.localPlayerSoundWorld(), "local player's sound world required").playSound(p.x(), p.y(), p.z(), id, 1.0F, pitch, false);
    }
    /** m_17229 itself has no enabled gate. Its cosmetic consumer supplies that gate. */
    public int shieldColor(Context c, UUID id) {
        return shieldColor(c, id, null);
    }
    public int shieldColor(Context c, UUID id, ColorFrame frame) {
        if (c.localPlayer() == null || !configuration.enableShieldColors() || c.localPlayer().id().equals(id)) return -1;
        if (c.screenMatchesC02163()) return -1;
        boolean inactive = inactiveTicks.containsKey(id);
        float factor = inactive ? 1.0F : 0.0F;
        if (inactive && configuration.animateColorTransition()) factor = Math.min(1.0F, Math.max(0.3F, inactiveTicks.get(id) / 50.0F));
        // Java argument evaluation preserves inactive sample before active sample, both at 0.0F.
        return blend(sample(configuration.shieldInactiveColor(), configuration.inactiveEffects(), frame),
                     sample(configuration.shieldActiveColor(), configuration.activeEffects(), frame), factor);
    }
    private static int sample(int argb, ColorEffects effects, ColorFrame frame) {
        if (!effects.chroma()) return argb & 0x00ffffff | 0xff000000;
        Objects.requireNonNull(frame, "C_02748 chroma needs source nanoseconds and scaled resolution");
        return new ChromaColor(effects.chromaType(), effects.chromaSpeed(), 1.0F, effects.saturation(), effects.brightness(),
                frame.scaledWidth(), frame.scaledHeight(), frame.sourceNanos()).at(0.0F);
    }
    /** C_04929.m_26616: first color weighted by factor, opaque alpha, truncating channels. */
    public static int blend(int first, int second, float factor) {
        float other = 1.0F - factor;
        int r = (int) ((first >> 16 & 255) * factor + (second >> 16 & 255) * other);
        int g = (int) ((first >> 8 & 255) * factor + (second >> 8 & 255) * other);
        int b = (int) ((first & 255) * factor + (second & 255) * other);
        return 0xff000000 | r << 16 | g << 8 | b;
    }
    /** Recovered C_01857.m_08268 consumer; white sentinel is not a generated shield texture. */
    public int cosmeticTint(Context c, CosmeticType type, UUID id) {
        return cosmeticTint(c, type, id, null);
    }
    public int cosmeticTint(Context c, CosmeticType type, UUID id, ColorFrame frame) {
        if (type == CosmeticType.SHIELDS && enabled()) {
            int color = shieldColor(c, id, frame); if (color != -1) return color;
        }
        return -1;
    }
    /** C_01857.shouldRender/m_08269. Mesh/texture selection belongs to the supplied cosmetic. */
    public static boolean shouldRenderCosmetic(RenderVisibility v, CosmeticType type) {
        return !v.spectator() && ((!v.invisible() && !v.invisibleToPlayer()) || (v.heldItemCosmetic() && type != CosmeticType.HAND));
    }
    public static UnsupportedOperationException missingNativeShieldRenderer() {
        return new UnsupportedOperationException("Version-native shield equip/mesh/texture consumer and C_00799.bridge$canShieldBeAttacked implementation are absent; portable remote use-item state, tint and cosmetic selection are implemented");
    }
    /** Explicit boundary for callers requesting the unrecovered version-native shield renderer. */
    public void renderNativeShield() { throw missingNativeShieldRenderer(); }
}
