package dev.renderhud.deobfuscated.model;

import dev.lunarmodules.modules.shields.Shields;
import dev.renderhud.deobfuscated.model.mixin.LivingUseAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.lang.ref.WeakReference;

public final class ShieldNative {
    private static final Map<PlayerEntity, WeakReference<Player>> players = new WeakHashMap<>();
    private ShieldNative() {}
    private static Player player(PlayerEntity p) {
        var reference = players.get(p); Player view = reference == null ? null : reference.get();
        if (view == null) { view = new Player(p); players.put(p, new WeakReference<>(view)); }
        return view;
    }
    private static Shields.Entity entity(Entity e) { return e instanceof PlayerEntity p ? player(p) : new EntityView(e); }
    public static Shields.Context context() {
        var c = MinecraftClient.getInstance();
        return new Shields.Context(c.player == null ? null : player(c.player), c.world == null ? null : new World(),
                c.player == null ? null : new World(), false);
    }
    public static void tick() { ModelModules.SHIELDS.tick(context()); }
    public static void status(Entity e, int status) { if (e != null) ModelModules.SHIELDS.entityStatus(context(), entity(e), status); }
    public static void sound(String id, double x, double y, double z) { ModelModules.SHIELDS.soundEvent(context(), id, x, y, z); }
    public static int tint(PlayerEntity p) {
        var c = MinecraftClient.getInstance();
        return ModelModules.SHIELDS.cosmeticTint(context(), Shields.CosmeticType.SHIELDS, p.getUuid(),
                new Shields.ColorFrame(c.getWindow().getScaledWidth(), c.getWindow().getScaledHeight(), System::nanoTime));
    }
    private record Item(ItemStack stack, PlayerEntity owner) implements Shields.Item {
        public String registryName() { return Registries.ITEM.getId(stack.getItem()).toString(); }
        public int maxUseDuration() { return stack.getMaxUseTime(owner); }
        public boolean axe() { return stack.getItem() instanceof AxeItem; }
    }
    private record EntityView(Entity nativeEntity) implements Shields.Entity {
        public UUID id() { return nativeEntity.getUuid(); }
        public Shields.Position position() { return new Shields.Position(nativeEntity.getX(), nativeEntity.getY(), nativeEntity.getZ()); }
        public boolean alive() { return nativeEntity.isAlive(); }
    }
    private static final class Player implements Shields.Player {
        private final PlayerEntity nativePlayer;
        Player(PlayerEntity p) { nativePlayer = p; }
        public UUID id() { return nativePlayer.getUuid(); }
        public Shields.Position position() { return new Shields.Position(nativePlayer.getX(), nativePlayer.getY(), nativePlayer.getZ()); }
        public boolean alive() { return nativePlayer.isAlive(); }
        public boolean blocking() { return nativePlayer.isBlocking(); }
        public boolean usingItem() { return nativePlayer.isUsingItem(); }
        public Shields.Item equipment(Shields.Hand hand) { return new Item(hand == Shields.Hand.MAINHAND ? nativePlayer.getMainHandStack() : nativePlayer.getOffHandStack(), nativePlayer); }
        public String mainHandRenderRegistryName() { return Registries.ITEM.getId(nativePlayer.getMainHandStack().getItem()).toString(); }
        public String offHandRenderRegistryName() { return Registries.ITEM.getId(nativePlayer.getOffHandStack().getItem()).toString(); }
        public void setUseItem(Shields.Item item) { ((LivingUseAccessor) nativePlayer).model$activeItem(((Item) item).stack()); }
        public void setUseItemRemaining(int ticks) { ((LivingUseAccessor) nativePlayer).model$remaining(ticks); }
        public boolean canShieldBeAttacked(double x, double y, double z) { throw new UnsupportedOperationException("Original canShieldBeAttacked has no executable implementation; no pre-attack/area listener is registered"); }
    }
    private static final class World implements Shields.World {
        public List<? extends Shields.Entity> entities(Shields.Box b) {
            var world = MinecraftClient.getInstance().world;
            return world == null ? List.of() : world.getOtherEntities(null, new Box(b.minX(), b.minY(), b.minZ(), b.maxX(), b.maxY(), b.maxZ())).stream().map(ShieldNative::entity).toList();
        }
        public List<? extends Shields.Player> players() {
            var world = MinecraftClient.getInstance().world;
            return world == null ? List.of() : world.getPlayers().stream().map(ShieldNative::player).toList();
        }
        public void playSound(double x, double y, double z, String id, float volume, float pitch, boolean delay) {
            var c = MinecraftClient.getInstance();
            if (c.world != null) c.world.playSound(x, y, z, Registries.SOUND_EVENT.get(Identifier.of(id)), SoundCategory.PLAYERS, volume, pitch, delay);
        }
    }
}
