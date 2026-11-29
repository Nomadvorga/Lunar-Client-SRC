package dev.renderhud.client;

import dev.renderhud.modules.zoom.ZoomSettings;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ZoomRuntimeTest {
    private static final class FakeHost implements ZoomRuntime.Host {
        boolean smoothCamera;
        int terrainUpdates;

        @Override public boolean smoothCamera() { return smoothCamera; }
        @Override public void setSmoothCamera(boolean enabled) { smoothCamera = enabled; }
        @Override public void scheduleTerrainUpdate() { terrainUpdates++; }
    }

    private static ZoomRuntime runtime(FakeHost host, ZoomSettings settings) {
        ZoomRuntime runtime = new ZoomRuntime(host);
        runtime.updateSettings(settings);
        return runtime;
    }

    @Test
    void holdZoomDividesFovAndRestoresTheVanillaSmoothCamera() {
        FakeHost host = new FakeHost();
        ZoomSettings settings = new ZoomSettings();
        settings.smoothZoom = false;
        ZoomRuntime zoom = runtime(host, settings);

        zoom.key(true, 1_000);
        assertEquals(17.5f, zoom.fov(70, 0, false));
        assertTrue(host.smoothCamera);
        zoom.key(false, 1_100);
        assertEquals(70f, zoom.fov(70, 0, false));
        assertFalse(host.smoothCamera);
        assertFalse(zoom.applied());
    }

    @Test
    void toggleKeepsZoomAfterATapAndReleasesOnTheNextPress() {
        FakeHost host = new FakeHost();
        ZoomSettings settings = new ZoomSettings();
        settings.toggleKeyZoom = true;
        ZoomRuntime zoom = runtime(host, settings);

        zoom.key(true, 1_000);
        zoom.key(false, 1_000 + ZoomRuntime.TAP_MILLIS);
        assertTrue(zoom.active());
        zoom.key(true, 2_000);
        zoom.key(false, 2_050);
        assertFalse(zoom.active());

        zoom.key(true, 3_000);
        zoom.key(false, 3_000 + ZoomRuntime.TAP_MILLIS + 1);
        assertFalse(zoom.active());
    }

    @Test
    void smoothZoomEasesByThreeQuartersPerTick() {
        FakeHost host = new FakeHost();
        ZoomRuntime zoom = runtime(host, new ZoomSettings());

        zoom.key(true, 0);
        zoom.fov(70, 0, false);
        zoom.tick();
        assertEquals(70f * (1f + (0.25f - 1f) * 0.75f), zoom.fov(70, 1, false), 1e-4);
        assertEquals(70f, zoom.fov(70, 0, false), 1e-4);
    }

    @Test
    void variableZoomScrollsOnlyWhileAppliedAndIsClamped() {
        FakeHost host = new FakeHost();
        ZoomSettings settings = new ZoomSettings();
        settings.variableZoom = true;
        settings.smoothZoom = false;
        ZoomRuntime zoom = runtime(host, settings);

        assertFalse(zoom.scroll(1, false));
        zoom.key(true, 0);
        zoom.fov(70, 0, false);
        assertFalse(zoom.scroll(1, true));
        for (int i = 0; i < 40; i++) assertTrue(zoom.scroll(1, false));
        assertEquals(10f, zoom.scrollFactor());
        for (int i = 0; i < 40; i++) zoom.scroll(-0.1, false);
        assertEquals(0.35f, zoom.scrollFactor(), 1e-6);
        assertEquals(70f / (4 * 0.35f), zoom.fov(70, 0, false), 1e-3);

        zoom.key(false, 5_000);
        zoom.fov(70, 0, false);
        assertEquals(1f, zoom.scrollFactor());
    }

    @Test
    void openingAScreenEndsTheZoom() {
        FakeHost host = new FakeHost();
        ZoomRuntime zoom = runtime(host, new ZoomSettings());
        zoom.key(true, 0);
        zoom.fov(70, 0, false);
        zoom.screenOpened();
        zoom.screenChanged();
        assertFalse(zoom.active());
        assertEquals(70f, zoom.fov(70, 0, true));
    }
}
