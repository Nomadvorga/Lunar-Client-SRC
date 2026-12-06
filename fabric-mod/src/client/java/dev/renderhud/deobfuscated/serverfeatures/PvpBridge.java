package dev.renderhud.deobfuscated.serverfeatures;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.lunarmodules.core.HudRenderGate;
import dev.lunarmodules.modules.pvpinfo.*;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

final class PvpBridge implements ModuleBridge {
    public static final class Options {
        public PvpInfo.TimePeriod timePeriod = PvpInfo.TimePeriod.SESSION;
        public boolean resetOnWorldChange;
    }
    private final Options options = new Options();
    final PvpStatistics statistics = new PvpStatistics(LocalDate::now);
    PvpStatEvents events = new PvpStatEvents(statistics);
    final PvpInfo module = new PvpInfo(statistics);
    private final Set<Integer> seenArrows = new HashSet<>();
    private ClientWorld world;
    private int pendingAttack = -1, pendingAttackTick;
    int lastRenderedChildren;
    private final PvpStatistics.Persistence persistence = new StatisticsFile();

    PvpBridge() { statistics.initialize(persistence); }
    @Override public String id() { return "pvp-info"; }
    @Override public String sourceId() { return PvpInfo.ID; }
    @Override public Object settings() { return options; }
    @Override public boolean enabled() { return module.isEnabled(); }
    @Override public void enabled(boolean value) { module.setEnabled(value); }
    @Override public void changed() { module.timePeriod = options.timePeriod; module.resetOnWorldChange = options.resetOnWorldChange; }
    @Override public List<Action> actions() { return List.of(new Action("Reset local session", module::resetSession)); }
    @Override public String limitations() {
        return "Local native statistics; attack accuracy counts aimed player swings, not server acceptance. "
                + "Combo requires a matching authoritative player-attack damage packet within four local ticks of the aimed swing. W-tap flag, rod accuracy and pearl distance have no recovered native input. "
                + "Arrow hits need observed ownership/collision or an authoritative damage packet. Original runtime/pixel equivalence is unverified.";
    }
    @Override public JsonObject save() { var value = PortableSettings.save(options); value.addProperty("enabled", enabled()); return value; }
    @Override public void load(JsonObject value) {
        PortableSettings.load(options, value);
        if (value.has("enabled")) enabled(value.get("enabled").getAsBoolean());
        changed();
    }
    List<ModuleBridge> children() {
        List<ModuleBridge> result = new ArrayList<>();
        for (PvpInfo.Child child : module.children()) result.add(new ModuleBridge() {
            public String id() { return "pvp-info-" + child.kind.name().toLowerCase(Locale.ROOT); }
            public String sourceId() { return child.kind.id(); }
            public Object settings() { return Map.of("display", child.settings, "position", child.position); }
            public boolean enabled() { return child.position.enabled; }
            public void enabled(boolean value) { child.position.enabled = value; }
            public void changed() {
                child.scale(Math.max(.25f, Math.min(5, child.position.scale)));
                child.settings.borderThickness(Math.max(.5f, Math.min(3, child.settings.borderThickness)));
            }
            public String limitations() { return PvpBridge.this.limitations(); }
        });
        return result;
    }
    @Override public void tick(MinecraftClient client) {
        if (world != client.world) {
            world = client.world; seenArrows.clear(); events = new PvpStatEvents(statistics); module.worldChanged();
            pendingAttack = -1;
        }
        if (world == null || client.player == null) return;
        for (Entity entity : world.getEntities()) if (entity instanceof PersistentProjectileEntity arrow
                && ServerFeatureModules.isArrow(arrow) && !seenArrows.contains(arrow.getId()) && arrow.getOwner() == client.player) {
            seenArrows.add(arrow.getId());
            events.projectileOwner(arrow.getId(), true, true, arrow.getX(), arrow.getZ(), client.player.getX(), client.player.getZ());
        }
    }
    @Override public void disconnected() { persist(); world = null; seenArrows.clear(); pendingAttack = -1; events = new PvpStatEvents(statistics); }
    void persist() { statistics.close(persistence); }
    void attack(MinecraftClient client) {
        HitResult target = client.crosshairTarget;
        pendingAttack = target instanceof EntityHitResult hit && hit.getEntity() instanceof PlayerEntity ? hit.getEntity().getId() : -1;
        pendingAttackTick = client.player.age;
        events.attack(target == null ? PvpStatEvents.Hit.NULL : switch (target.getType()) {
            case BLOCK -> PvpStatEvents.Hit.BLOCK;
            case MISS -> PvpStatEvents.Hit.MISS;
            case ENTITY -> ((EntityHitResult) target).getEntity() instanceof PlayerEntity ? PvpStatEvents.Hit.PLAYER : PvpStatEvents.Hit.OTHER_ENTITY;
        });
    }
    void confirmedAttack(Entity target, PlayerEntity self) {
        if (target instanceof PlayerEntity && target.getId() == pendingAttack && Math.abs(self.age - pendingAttackTick) <= 4) {
            events.entityFeedback(true, true, pendingAttackTick, self.age);
            pendingAttack = -1;
        }
    }
    void used(PlayerEntity player, ItemStack stack) {
        events.usedItem(true, Registries.ITEM.getId(stack.getItem()).toString(), player.isCreative(), false);
        if (stack.isOf(Items.SPLASH_POTION) || stack.isOf(Items.LINGERING_POTION)) potion(stack);
    }
    void consumed(ItemStack stack) {
        var food = stack.get(DataComponentTypes.FOOD);
        events.finishedFood(true, true, Registries.ITEM.getId(stack.getItem()).toString(), food == null ? null : (float) food.nutrition());
        if (stack.isOf(Items.POTION)) potion(stack);
    }
    private void potion(ItemStack stack) {
        var contents = stack.get(DataComponentTypes.POTION_CONTENTS);
        boolean healing = false;
        if (contents != null) for (var effect : contents.getEffects()) if (effect.getEffectType().equals(StatusEffects.INSTANT_HEALTH)) healing = true;
        events.potion(true, true, !stack.isEmpty(), true, contents != null, healing);
    }
    @Override public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
        double scale = client.getWindow().getScaleFactor();
        var pointer = new PvpInfo.Pointer(client.currentScreen != null, (float)(client.mouse.getX() / scale), (float)(client.mouse.getY() / scale));
        var frame = new HudRenderGate.Frame(false, client.getDebugHud().shouldShowDebugHud(), false, false, false, false, false, false, false, true);
        try (var canvas = new ServerHudCanvas(context)) {
            lastRenderedChildren = 0;
            for (PvpInfo.Child child : module.children()) if (child.render(canvas, TRANSLATIONS, new PvpInfo.Version(28, false), pointer,
                    context.getScaledWindowWidth(), context.getScaledWindowHeight(), frame) != null) lastRenderedChildren++;
        }
    }
    private static final PvpInfo.Translations TRANSLATIONS = new PvpInfo.Translations() {
        public String timePeriod(PvpInfo.TimePeriod period) { return words(period.name()); }
        public String text(String child, String key) {
            return switch (key) {
                case "meleeInfo" -> "Melee Info"; case "healthInfo" -> "Health Info"; case "projectileInfo" -> "Projectile Info";
                case "meleeAccuracy" -> "Melee Accuracy: "; case "regennedHealth" -> "Recovered Health: "; case "healthPotionsUsed" -> "Health Potions Used: ";
                case "eggs" -> "Eggs"; case "snowballsUsed" -> "Snowballs Used: ";
                default -> words(key.replaceAll("([a-z])([A-Z])", "$1 $2")) + ": ";
            };
        }
    };
    private static String words(String text) {
        StringJoiner out = new StringJoiner(" ");
        for (String word : text.toLowerCase(Locale.ROOT).split("[ _]+")) out.add(Character.toUpperCase(word.charAt(0)) + word.substring(1));
        return out.toString();
    }
    private static final class StatisticsFile implements PvpStatistics.Persistence {
        private static final Gson JSON = new GsonBuilder().setPrettyPrinting().create();
        private final Path directory = FabricLoader.getInstance().getConfigDir().resolve("renderhud-serverfeatures/pvp-info");
        private boolean readable = true;
        public Map<String, ?> read(String fileName) {
            Path file = directory.resolve(fileName);
            if (!Files.exists(file)) return Map.of();
            try {
                Map<String, Object> value = JSON.fromJson(Files.readString(file), new TypeToken<Map<String, Object>>() {}.getType());
                Objects.requireNonNull(value, "Null statistics document");
                StatisticsDocument.validate(value);
                // The accepted decoder parses dates after JSON decoding; validate before touching live state.
                new PvpStatistics(LocalDate::now).initialize(value);
                return value;
            } catch (Exception failure) {
                readable = false;
                ServerFeatureModules.LOG.error("Could not read local PvP statistics; preserving the existing file", failure);
                return Map.of();
            }
        }
        public void write(String fileName, Map<String, Object> document) {
            if (!readable) return;
            try {
                Files.createDirectories(directory);
                Path temporary = Files.createTempFile(directory, "statistics-", ".json.tmp");
                try {
                    Files.writeString(temporary, JSON.toJson(document));
                    try { Files.move(temporary, directory.resolve(fileName), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
                    catch (AtomicMoveNotSupportedException ignored) { Files.move(temporary, directory.resolve(fileName), StandardCopyOption.REPLACE_EXISTING); }
                } finally { Files.deleteIfExists(temporary); }
            } catch (Exception failure) { ServerFeatureModules.LOG.error("Could not save local PvP statistics", failure); }
        }
    }
}
