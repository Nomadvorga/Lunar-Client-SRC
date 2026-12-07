package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.waypoints.Projection;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class WaypointProjectionTest {
    private static final int WIDTH = 1920;
    private static final int HEIGHT = 1080;
    private static final double CENTER_X = WIDTH / 2.0;
    private static final double CENTER_Y = HEIGHT / 2.0;

    @Test
    void cameraTurnMovesFixedWaypointOppositeTheTurn() {
        Projection.Screen centered = projectAtYaw(0, 0, 0, 0, 0, 10);
        Projection.Screen turnRight = projectAtYaw(0, 0, 0, 0, 0, 10, 30);
        Projection.Screen turnLeft = projectAtYaw(0, 0, 0, 0, 0, 10, -30);

        assertEquals(CENTER_X, centered.x(), 1e-3);
        assertTrue(turnRight.x() < CENTER_X, "a right camera turn moves the fixed waypoint left on screen");
        assertTrue(turnLeft.x() > CENTER_X, "a left camera turn moves the fixed waypoint right on screen");
    }

    @Test
    void worldCoordinatesAreMadeRelativeToTheCameraExactlyOnce() {
        Projection.Screen originCamera = projectAtYaw(0, 0, 0, 0, 0, 12);
        Projection.Screen translatedCamera = projectAtYaw(120, 64, -35, 120, 64, -23);

        assertNotNull(originCamera);
        assertNotNull(translatedCamera);
        assertEquals(originCamera.x(), translatedCamera.x(), 1e-3);
        assertEquals(originCamera.y(), translatedCamera.y(), 1e-3);
        assertEquals(CENTER_X, translatedCamera.x(), 1e-3);
        assertEquals(CENTER_Y, translatedCamera.y(), 1e-3);
    }

    private static Projection.Screen projectAtYaw(
            double cameraX, double cameraY, double cameraZ,
            double waypointX, double waypointY, double waypointZ) {
        return projectAtYaw(cameraX, cameraY, cameraZ, waypointX, waypointY, waypointZ, 0);
    }

    private static Projection.Screen projectAtYaw(
            double cameraX, double cameraY, double cameraZ,
            double waypointX, double waypointY, double waypointZ, float yawDegrees) {
        // In 1.21.4 GameRenderer builds the view rotation from the conjugated
        // camera rotation (yaw - 180 degrees); yaw 0 looks down +Z. This is the positionMatrix
        // transform supplied to WorldRenderContext, not a world translation.
        Matrix4f view = new Matrix4f().rotationY((float) Math.toRadians(yawDegrees - 180));
        Matrix4f projectionMatrix = new Matrix4f().perspective(
                (float) Math.toRadians(70), (float) WIDTH / HEIGHT, 0.05f, 1000f);
        return new Projection(
                value -> transform(view, value),
                value -> transform(projectionMatrix, value),
                cameraX, cameraY, cameraZ, WIDTH, HEIGHT)
                .project(waypointX, waypointY, waypointZ);
    }

    private static Projection.Vec4 transform(Matrix4f matrix, Projection.Vec4 value) {
        Vector4f transformed = matrix.transform(new Vector4f(value.x(), value.y(), value.z(), value.w()));
        return new Projection.Vec4(transformed.x, transformed.y, transformed.z, transformed.w);
    }
}
