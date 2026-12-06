package dev.renderhud.deobfuscated;

import dev.renderhud.deobfuscated.hud.AdditionalHudModules;
import dev.renderhud.deobfuscated.communication.CommunicationModules;
import dev.renderhud.deobfuscated.interfacehud.InterfaceHudModules;
import dev.renderhud.deobfuscated.legacy.LegacyModules;
import dev.renderhud.deobfuscated.model.ModelModules;
import dev.renderhud.deobfuscated.movement.MovementModules;
import dev.renderhud.deobfuscated.navigation.NavigationModules;
import dev.renderhud.deobfuscated.postprocessing.PostProcessingModules;
import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import dev.renderhud.deobfuscated.visual.VisualModules;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;

import java.util.concurrent.ConcurrentLinkedQueue;

/** Explicit startup for live adapters around the imported readable implementations. */
public final class DeobfuscatedModulesClient implements ClientModInitializer {
    private volatile boolean stopping;
    private final ConcurrentLinkedQueue<ClientPlayNetworkHandler> disconnects = new ConcurrentLinkedQueue<>();
    private ClientPlayNetworkHandler activeConnection;

    @Override public void onInitializeClient() {
        // Run before family shutdown listeners while the render context is still current.
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            stopping = true;
            disconnectModules();
            activeConnection = null;
            disconnects.clear();
        });
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            // A replacement connection must never inherit state from the preceding session.
            drainDisconnects();
            if (activeConnection != null && activeConnection != handler) disconnectModules();
            activeConnection = handler;
        });
        AdditionalHudModules.install();
        LegacyModules.install();
        ModelModules.install();
        MovementModules.install();
        VisualModules.install();
        NavigationModules.install();
        CommunicationModules.install();
        InterfaceHudModules.install();
        ServerFeatureModules.install();
        PostProcessingModules.install();
        dev.renderhud.deobfuscated.evidence.RuntimeModuleCoverage.install();
        dev.renderhud.deobfuscated.evidence.ModuleEvidence.install();
        dev.renderhud.client.LunarSettingsEvidence.install();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            drainDisconnects();
            for (ModuleBridge bridge : PortableModuleRegistry.instance().entries()) bridge.tick(client);
        });
        HudRenderCallback.EVENT.register((context, counter) -> {
            var client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null || client.options.hudHidden) return;
            for (ModuleBridge bridge : PortableModuleRegistry.instance().entries())
                if (bridge.enabled()) bridge.renderHud(client, context, counter);
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            // Fabric can report channelInactive on a Netty thread; some owners release GL resources.
            // Vanilla disconnect cancels client tasks, so use an independent identity-bearing inbox.
            if (!stopping) disconnects.add(handler);
        });
    }

    private void drainDisconnects() {
        com.mojang.blaze3d.systems.RenderSystem.assertOnRenderThread();
        ClientPlayNetworkHandler handler;
        while ((handler = disconnects.poll()) != null) {
            if (!stopping && handler == activeConnection) {
                disconnectModules();
                activeConnection = null;
            }
        }
    }

    private static void disconnectModules() {
        com.mojang.blaze3d.systems.RenderSystem.assertOnRenderThread();
        for (ModuleBridge bridge : PortableModuleRegistry.instance().entries()) bridge.disconnected();
    }
}
