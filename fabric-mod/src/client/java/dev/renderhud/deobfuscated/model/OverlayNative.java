package dev.renderhud.deobfuscated.model;

import dev.lunarmodules.modules.overlaymod.OverlayMod;
import dev.lunarmodules.modules.overlaymod.TextureImage;
import net.fabricmc.loader.api.FabricLoader;
import dev.renderhud.deobfuscated.visual.VisualEnvironment;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.PlantBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.util.Identifier;
import org.slf4j.LoggerFactory;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.CompletionStage;

public final class OverlayNative {
    private static final AtomicBoolean reload = new AtomicBoolean();
    private static boolean reloading;
    private OverlayNative() {}
    public static final class Services implements OverlayMod.Services {
        public void updateTextures(Set<String> names) { if (!names.isEmpty()) reload.set(true); }
        public void reloadChunks() { MinecraftClient c = MinecraftClient.getInstance(); c.execute(() -> { if (c.worldRenderer != null) c.worldRenderer.reload(); }); }
        public void submit(Runnable task) { MinecraftClient.getInstance().execute(task); }
        public boolean clearTurboEntityCacheRequired() { return false; }
        public void clearTurboEntityCache() { throw new UnsupportedOperationException("No Lunar Turbo entity cache in Fabric"); }
        public void warning(String message) { LoggerFactory.getLogger("renderhud-model").warn(message); }
    }
    public static void tick(MinecraftClient client) {
        if (!reloading && reload.getAndSet(false)) {
            reloading = true;
            client.reloadResources().whenComplete((ignored, failure) -> client.execute(() -> {
                reloading = false;
                if (failure != null) LoggerFactory.getLogger("renderhud-model").error("Overlay resource reload failed", failure);
            }));
        }
    }
    public static void reloaded(CompletionStage<?> future) {
        // An update requested by this service already loaded fresh pixels. Observing it again loops.
        if (!reloading) ModelModules.OVERLAY.resourceReload(future);
    }
    public static boolean skyblock() { return VisualEnvironment.skyblock(); }
    /** Called before native mipmap generation; native atlas animation/upload consumes these pixels. */
    public static void sprite(Identifier id, NativeImage image) {
        var owner = ModelModules.OVERLAY;
        if (!owner.isEnabled() || !owner.registeredTextures().contains(id.toString())) return;
        TextureImage pixels = new TextureImage(id.toString(), id.getNamespace() + ":textures/" + id.getPath() + ".png",
                image.getWidth(), image.getHeight(), image.copyPixelsArgb());
        if (owner.process(id.toString(), pixels)) for (int y = 0; y < image.getHeight(); y++) for (int x = 0; x < image.getWidth(); x++) image.setColorArgb(x, y, pixels.get(x, y));
    }
    public static void boundary() {
        var c = MinecraftClient.getInstance();
        ModelModules.OVERLAY.renderBoundary(FabricLoader.getInstance().isModLoaded("sodium"), c != null, c.worldRenderer != null);
    }
    public static boolean hideArmor(EquipmentSlot slot, EntityRenderState state) {
        OverlayMod.Armor armor = switch (slot) { case HEAD -> OverlayMod.Armor.HELMET; case CHEST -> OverlayMod.Armor.CHEST; case LEGS -> OverlayMod.Armor.LEGGINGS; case FEET -> OverlayMod.Armor.BOOTS; default -> null; };
        if (armor == null) return false;
        var c = MinecraftClient.getInstance();
        boolean self = state instanceof PlayerEntityRenderState p && c.player != null && p.id == c.player.getId();
        return ModelModules.OVERLAY.hideArmor(armor, new OverlayMod.Wearer(state instanceof PlayerEntityRenderState, self));
    }
    public static boolean foliage(BlockState state) { return ModelModules.OVERLAY.hideFoliage() && (state.getBlock() instanceof LeavesBlock || state.getBlock() instanceof PlantBlock); }
    public static boolean glint(ModelTransformationMode mode) { return ModelModules.OVERLAY.cancelGlint(mode == ModelTransformationMode.GUI); }
    public static float overlayAlpha(Identifier id, float alpha) {
        var owner = ModelModules.OVERLAY; if (!owner.isEnabled()) return alpha;
        if (id.getPath().contains("powder_snow_outline")) return alpha * owner.settings.frostOverlay.get();
        if (id.getPath().contains("pumpkin")) return alpha * owner.settings.pumpkinOverlay.get();
        return alpha;
    }
}
