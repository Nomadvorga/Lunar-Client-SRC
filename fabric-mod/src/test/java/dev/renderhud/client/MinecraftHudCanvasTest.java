package dev.renderhud.client;

import dev.renderhud.core.FpsHudLayout;
import dev.renderhud.core.HudAnchor;
import dev.renderhud.core.HudPlacement;
import dev.renderhud.core.HudSettings;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MinecraftHudCanvasTest {
    @ParameterizedTest
    @CsvSource({
            "1, -1.25, 1.25, -1, 1",
            "2, -1.25, 1.25, -1, 1.5",
            "3, -1.25, 1.25, -1.3333334, 1.3333334",
            "4, -1.25, 1.25, -1.25, 1.25",
            "5, -1.25, 1.25, -1.2, 1.2",
            "6, -1.25, 1.25, -1.1666666, 1.3333334",
            "3, 0.8333333, -0.16666667, 0.6666667, -0.33333334"
    })
    void constructorUsesActualMinecraftGuiGridForPreScaleAlignment(
            int guiScale, float x, float y, float expectedX, float expectedY) {
        var canvas = new MinecraftHudCanvas(null, null, guiScale);
        var placement = new HudPlacement(x, y, 2.5f, 56, 18);

        var aligned = canvas.align(placement);

        // Half-ties round toward positive infinity. The last row also requires
        // double products: float multiplication would turn both values into ties.
        assertEquals(expectedX, aligned.x());
        assertEquals(expectedY, aligned.y());
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.NEGATIVE_INFINITY, -1, 0, 0.5, 1.5, 2.5,
            2.9999999999999996, 3.0000000000000004, Double.NaN,
            Double.POSITIVE_INFINITY, 2147483648.0})
    void constructorRejectsInvalidMinecraftGuiFactorsWithoutRoundingOrTruncation(double guiScale) {
        assertThrows(IllegalArgumentException.class, () -> new MinecraftHudCanvas(null, null, guiScale));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 6})
    void alignedMeasuredBoundsMatchTheScaleFirstMinecraftMatrixWithoutChangingSettings(int guiScale) {
        var settings = new HudSettings();
        settings.x = 71;
        settings.y = -49;
        settings.scale = 1.3;
        settings.backgroundWidth = 61;
        settings.backgroundHeight = 21;
        var placement = FpsHudLayout.measure(settings, 40, 9, 320, 180).placement();
        var canvas = new MinecraftHudCanvas(null, null, guiScale);

        var aligned = canvas.align(placement);

        assertEquals(placement.width(), aligned.width());
        assertEquals(placement.height(), aligned.height());
        assertEquals(placement.scale(), aligned.scale());
        assertEquals(71, settings.x);
        assertEquals(-49, settings.y);
        assertEquals(1.3, settings.scale);

        MatrixStack matrices = new MatrixStack();
        MinecraftHudCanvas.push(matrices, aligned.x(), aligned.y(), aligned.scale());
        var matrix = matrices.peek().getPositionMatrix();
        var origin = matrix.transformPosition(new Vector3f());
        var corner = matrix.transformPosition(new Vector3f(aligned.width(), aligned.height(), 0));
        assertEquals(aligned.screenX(), origin.x, 0.00002f);
        assertEquals(aligned.screenY(), origin.y, 0.00002f);
        assertEquals(aligned.screenX() + aligned.screenWidth(), corner.x, 0.00002f);
        assertEquals(aligned.screenY() + aligned.screenHeight(), corner.y, 0.00002f);
        matrices.pop();
    }

    @ParameterizedTest
    @ValueSource(floats = {0.25f, 0.75f, 1, 1.3f, 2.5f, 5})
    void actualMinecraftMatrixScalesTheAnchorBeforeLocalDrawingAndRestoresParent(float scale) {
        MatrixStack matrices = new MatrixStack();
        matrices.translate(3, 7, 11);
        Matrix4f parent = new Matrix4f(matrices.peek().getPositionMatrix());
        var placement = HudPlacement.calculate(HudAnchor.TOP_LEFT, 320, 180, 56, 18, 70, -46, scale);

        MinecraftHudCanvas.push(matrices, placement.x(), placement.y(), scale);
        var matrix = matrices.peek().getPositionMatrix();
        var origin = matrix.transformPosition(new Vector3f());
        var corner = matrix.transformPosition(new Vector3f(56, 18, 0));
        assertEquals(3 + 70 + 2 * scale, origin.x, 0.00005f);
        assertEquals(7 - 46 + 2 * scale, origin.y, 0.00005f);
        assertEquals(11, origin.z);
        assertEquals(56 * scale, corner.x - origin.x, 0.00005f);
        assertEquals(18 * scale, corner.y - origin.y, 0.00005f);
        matrices.pop();
        assertEquals(parent, matrices.peek().getPositionMatrix());
    }
}
