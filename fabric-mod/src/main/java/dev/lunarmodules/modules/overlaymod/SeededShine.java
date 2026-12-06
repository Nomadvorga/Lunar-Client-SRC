package dev.lunarmodules.modules.overlaymod;

import java.util.Random;

/** Recovered four-octave toxi PerlinNoise path; its interpolation uses the sine LUT. */
final class SeededShine {
    private static final float[] SINE = new float[1440];
    static {
        float step = (float)(Math.PI / 180.0) * 0.25f;
        for (int i = 0; i < SINE.length; i++) SINE[i] = (float)Math.sin(i * step);
    }
    private final float[] values = new float[4096];
    SeededShine(String name) {
        Random random = new Random(name.hashCode());
        for (int i = 0; i < values.length; i++) values[i] = random.nextFloat();
    }
    private static float smooth(float value) { return 0.5f * (1.0f - SINE[(int)((value + 0.5f) * 720) % 1440]); }
    float noise(float x, float y) {
        if (x < 0) x = -x;
        if (y < 0) y = -y;
        int ix = (int)x, iy = (int)y, iz = 0;
        float fx = x - ix, fy = y - iy, fz = 0, result = 0, amplitude = 0.5f;
        for (int octave = 0; octave < 4; octave++) {
            int offset = ix + (iy << 4) + (iz << 8);
            float sx = smooth(fx), sy = smooth(fy);
            float a = values[offset & 4095];
            a += sx * (values[offset + 1 & 4095] - a);
            float b = values[offset + 16 & 4095];
            b += sx * (values[offset + 16 + 1 & 4095] - b);
            a += sy * (b - a);
            offset += 256;
            b = values[offset & 4095];
            b += sx * (values[offset + 1 & 4095] - b);
            float c = values[offset + 16 & 4095];
            c += sx * (values[offset + 16 + 1 & 4095] - c);
            b += sy * (c - b);
            a += smooth(fz) * (b - a);
            result += a * amplitude;
            amplitude *= 0.5f;
            if (amplitude < 0.001f) break;
            ix <<= 1; fx *= 2; iy <<= 1; fy *= 2; iz <<= 1; fz *= 2;
            if (fx >= 1) { ix++; fx--; }
            if (fy >= 1) { iy++; fy--; }
            if (fz >= 1) { iz++; fz--; }
        }
        return result;
    }
}
