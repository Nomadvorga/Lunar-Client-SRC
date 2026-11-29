package dev.renderhud.modules.lighting;

import dev.renderhud.core.LunarTranslations;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.text.Text;

import java.util.Objects;
import java.util.function.BooleanSupplier;

/**
 * Client adapter for the recovered owner. Settings changes call
 * {@link #applyNow()} explicitly; there is no per-tick GameOptions mutation.
 */
public final class LightingClientRuntime {
    private final MinecraftClient client;
    private final ClientLightingGammaBridge gamma;
    private final BooleanSupplier shadersActive;
    private LightingSettings settings;
    private boolean confirmationCompleted;

    public LightingClientRuntime(MinecraftClient client, LightingSettings settings,
                                 BooleanSupplier shadersActive) {
        this.client = Objects.requireNonNull(client, "client");
        this.settings = Objects.requireNonNull(settings, "settings").copy();
        this.settings.normalize();
        this.shadersActive = Objects.requireNonNull(shadersActive, "shadersActive");
        this.gamma = new ClientLightingGammaBridge();
    }

    public ClientLightingGammaBridge gammaBridge() {
        return gamma;
    }

    public LightingSettings settings() {
        return settings.copy();
    }

    public void updateSettings(LightingSettings next) {
        LightingSettings previous = settings;
        settings = Objects.requireNonNull(next, "next").copy();
        settings.normalize();
        if (client.world != null && previous.fullBright && !settings.fullBright) {
            LightingWarning.fullBrightDisabled(client);
        }
        if (client.world != null && previous.enabled && !settings.enabled && previous.fullBright) {
            LightingWarning.moduleDisabled(client);
        }
        if (settings.enabled) {
            if (LightingShaderFlow.enableAction(shadersActive.getAsBoolean()) == LightingShaderFlow.EnableAction.CONFIRM
                    && !confirmationCompleted) {
                showShaderConfirmation();
            } else {
                applyNow();
            }
        } else {
            disableNow();
        }
    }

    public void applyNow() {
        if (!settings.enabled) {
            disableNow();
            return;
        }
        gamma.setGammaOverride(LightingGamma.effectiveGamma(settings));
    }

    public void disableNow() {
        gamma.removeGammaOverride();
    }

    private void showShaderConfirmation() {
        client.setScreen(new ConfirmScreen(accepted -> {
            confirmationCompleted = true;
            if (LightingShaderFlow.confirmationAction(accepted) == LightingShaderFlow.ConfirmationAction.APPLY) {
                disableShadersIfPossible();
                applyNow();
            } else {
                settings.enabled = false;
                disableNow();
            }
            client.setScreen(null);
        }, Text.literal(LunarTranslations.translate("gui.lightingConfirm", "warning")),
                Text.literal(LunarTranslations.translate("gui.lightingConfirm", "lineOne"))) {
            @Override
            public void close() {
                super.close();
                if (!confirmationCompleted) {
                    settings.enabled = false;
                    disableNow();
                }
                confirmationCompleted = false;
            }
        });
    }

    /**
     * The adapter cannot own third-party shader state. Integrations may
     * replace this method or supply a detector/controller; vanilla has no
     * shader-pack toggle to call here.
     */
    protected void disableShadersIfPossible() {
        LightingShaderIntegration.disable();
    }
}
