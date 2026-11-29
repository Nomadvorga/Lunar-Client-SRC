package dev.renderhud.modules.freelook;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FreelookCameraTest {
    private static final class Host implements FreelookCamera.Host {
        boolean fixed;
        float yaw = 180.0f;
        float pitch = 10.0f;
        int view = 0;
        int terrainUpdates;

        @Override public boolean cameraFixedToPlayer() { return fixed; }
        @Override public float playerYaw() { return yaw; }
        @Override public float playerPitch() { return pitch; }
        @Override public int thirdPersonView() { return view; }
        @Override public void setThirdPersonView(int next) { view = next; }
        @Override public void scheduleTerrainUpdate() { terrainUpdates++; }
    }

    @Test
    void startStoresRotationSwitchesPerspectiveAndStopRestores() {
        FreelookCamera camera = new FreelookCamera(new FreelookSettings());
        Host host = new Host();
        host.view = 2;

        assertTrue(camera.start(host));
        assertTrue(camera.active());
        assertEquals(FreelookMode.THIRD.perspective, host.view);
        assertEquals(180.0f, camera.yaw());
        assertEquals(10.0f, camera.pitch());

        camera.stop(host);
        assertFalse(camera.active());
        assertEquals(2, host.view);
    }

    @Test
    void startRefusesWhileCameraIsFixedToPlayer() {
        FreelookCamera camera = new FreelookCamera(new FreelookSettings());
        Host host = new Host();
        host.fixed = true;

        assertFalse(camera.start(host));
        assertFalse(camera.active());
        assertEquals(0, host.view);
    }

    @Test
    void mouseAppliesOwnerDivisionAndDefaultSigns() {
        FreelookCamera camera = new FreelookCamera(new FreelookSettings());
        Host host = new Host();
        camera.start(host);

        assertTrue(camera.mouse(16.0, 8.0, true, host));
        assertEquals(182.0f, camera.yaw());
        assertEquals(11.0f, camera.pitch());
        // The owner cancels the event so the player look direction never changes.
        assertEquals(10.0f, host.pitch);
    }

    @Test
    void mouseClampsPitchAndNormalizesYaw() {
        FreelookCamera camera = new FreelookCamera(new FreelookSettings());
        Host host = new Host();
        host.yaw = 359.0f;
        camera.start(host);

        camera.mouse(16.0, 10_000.0, true, host);
        assertEquals(1.0f, camera.yaw());
        assertEquals(FreelookCamera.PITCH_LIMIT, camera.pitch());
        assertEquals(FreelookCamera.PITCH_LIMIT, camera.clampPitch(5_000.0f));
    }

    @Test
    void mouseInvertFlagsFlipDeltaSigns() {
        FreelookSettings settings = new FreelookSettings();
        settings.invertYaw = true;
        settings.invertPitch = true;
        FreelookCamera camera = new FreelookCamera(settings);
        Host host = new Host();
        camera.start(host);

        camera.mouse(16.0, 8.0, true, host);
        assertEquals(178.0f, camera.yaw());
        assertEquals(9.0f, camera.pitch());
    }

    @Test
    void mouseIgnoredWhenInactive() {
        FreelookCamera camera = new FreelookCamera(new FreelookSettings());
        Host host = new Host();

        assertFalse(camera.mouse(16.0, 8.0, true, host));
        assertEquals(0, host.terrainUpdates);
    }

    @Test
    void normalizeYawWrapsIntoHalfOpenCircle() {
        assertEquals(0.0f, FreelookCamera.normalizeYaw(360.0f));
        assertEquals(359.5f, FreelookCamera.normalizeYaw(-0.5f));
        assertEquals(180.0f, FreelookCamera.normalizeYaw(-180.0f));
    }

    @Test
    void parseFallsBackToOwnerDefaultMode() {
        assertEquals(FreelookMode.THIRD, FreelookMode.parse("thirdPerson"));
        assertEquals(FreelookMode.FORWARD, FreelookMode.parse("forward"));
        assertEquals(FreelookMode.THIRD, FreelookMode.parse("unknown"));
    }
}
