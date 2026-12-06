package dev.renderhud.deobfuscated.evidence;

import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

import java.awt.GraphicsEnvironment;

/** Opt-in desktop input for the disposable evidence client, before vanilla forces AWT headless. */
public final class EvidenceDesktopBootstrap implements PreLaunchEntrypoint {
    @Override public void onPreLaunch() {
        if (!Boolean.getBoolean("renderhud.moduleEvidence")
                && !Boolean.getBoolean("renderhud.inventoryPackEvidence")) return;
        System.setProperty("java.awt.headless", "false");
        // GraphicsEnvironment caches this decision. Initialize it before Main.main sets
        // the property to true, so later Robot input can use the real Windows desktop.
        if (GraphicsEnvironment.isHeadless()) throw new IllegalStateException(
                "Evidence requires a graphical desktop before the first AWT initialization");
        System.out.println("MODULE_EVIDENCE_DESKTOP graphical AWT initialized before vanilla Main");
    }
}
