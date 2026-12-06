package dev.renderhud.deobfuscated.visual;

import dev.lunarmodules.modules.hitcolor.HitColor;
import net.minecraft.client.MinecraftClient;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/** Optional observations from other native modules; no duplicate module execution. */
public final class VisualEnvironment {
    private static Supplier<HitColor.OverlayState> overlay = () -> new HitColor.OverlayState(false, false);
    private static BooleanSupplier skyblock = () -> false;
    private static BooleanSupplier hideFoliage = () -> false;
    private VisualEnvironment() {}
    public static void overlayState(Supplier<HitColor.OverlayState> observation) { overlay = Objects.requireNonNull(observation); }
    public static HitColor.OverlayState overlayState() { return overlay.get(); }
    public static void skyblockPredicate(BooleanSupplier observation) { skyblock = Objects.requireNonNull(observation); }
    public static boolean skyblock() { return skyblock.getAsBoolean(); }
    public static void hiddenFoliage(BooleanSupplier observation) { hideFoliage = Objects.requireNonNull(observation); }
    public static boolean hiddenFoliage() { return hideFoliage.getAsBoolean(); }
    public static int width() { return MinecraftClient.getInstance().getWindow().getScaledWidth(); }
    public static int height() { return MinecraftClient.getInstance().getWindow().getScaledHeight(); }
}
