package dev.renderhud.client;

import dev.renderhud.core.HudScalePolicy;
import dev.renderhud.core.HudScaleSettings;
import dev.renderhud.core.OriginalScaledResolution;
import dev.renderhud.core.OriginalScaledResolutionCache;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;

import java.util.Objects;
import java.util.Optional;

/**
 * Captures the Minecraft window/settings lifecycle that feeds the recovered
 * scaled-resolution constructor and the common HUD transform. The original
 * client used a native bridge; this adapter keeps the same snapshot boundary
 * without pretending that a Fabric option is a Lunar native setting object.
 */
final class MinecraftHudScaleRuntime {
    private static final int RECOVERED_INTERNAL_VERSION = 7;

    private final OriginalScaledResolutionCache resolutionCache = new OriginalScaledResolutionCache();
    private HudScaleSettings settings;
    private HudScalePolicy.Decision decision = new HudScalePolicy.Decision(1.0f, 2);
    private OriginalScaledResolution.Inputs lastInputs;

    MinecraftHudScaleRuntime(HudScaleSettings settings) {
        this.settings = Objects.requireNonNull(settings, "settings").copy();
        this.settings.normalize();
    }

    HudScalePolicy.Decision refresh(MinecraftClient client) {
        Objects.requireNonNull(client, "client");
        Window window = client.getWindow();
        int framebufferWidth = Math.max(1, window.getFramebufferWidth());
        int framebufferHeight = Math.max(1, window.getFramebufferHeight());
        int logicalHeight = Math.max(1, window.getHeight());
        double deviceScale = HudScalePolicy.deviceScale(true, framebufferHeight, logicalHeight);
        boolean highDpi = settings.highDpiScale;
        OriginalScaledResolution.Inputs inputs = new OriginalScaledResolution.Inputs(
                framebufferWidth,
                framebufferHeight,
                guiScale(client),
                forceUnicodeFont(client),
                RECOVERED_INTERNAL_VERSION,
                highDpi,
                deviceScale);
        OriginalScaledResolution resolution = resolutionCache.refresh(inputs);
        HudScalePolicy.ScreenContext screen = client.currentScreen == null
                ? HudScalePolicy.ScreenContext.NONE
                : client.currentScreen instanceof HudEditorScreen
                ? HudScalePolicy.ScreenContext.HUD_EDITOR
                : HudScalePolicy.ScreenContext.OTHER;
        decision = HudScalePolicy.resolve(new HudScalePolicy.Inputs(
                settings.mode,
                true,
                true,
                true,
                resolution.scaleFactor(),
                screen,
                RECOVERED_INTERNAL_VERSION,
                HudScalePolicy.highDpiActive(false, RECOVERED_INTERNAL_VERSION, true, true, highDpi),
                deviceScale));
        lastInputs = inputs;
        return decision;
    }

    HudScalePolicy.Decision decision() {
        return decision;
    }

    Optional<OriginalScaledResolution> resolution() {
        return resolutionCache.current();
    }

    HudScaleSettings settings() {
        return settings;
    }

    void replaceSettings(HudScaleSettings next) {
        settings = Objects.requireNonNull(next, "next").copy();
        settings.normalize();
        lastInputs = null;
        resolutionCache.invalidate();
    }

    void stop() {
        lastInputs = null;
        resolutionCache.invalidate();
        decision = new HudScalePolicy.Decision(1.0f, 2);
    }

    private static int guiScale(MinecraftClient client) {
        return Math.max(0, client.options.getGuiScale().getValue());
    }

    private static boolean forceUnicodeFont(MinecraftClient client) {
        return client.options.getForceUnicodeFont().getValue();
    }
}
