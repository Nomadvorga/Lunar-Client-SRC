//LUNAR-SHADER-DEFINITION-MARKER

const float FALL = 1.5;
const float DENSITY = 3.0;
const float STARS = 1.0;
const float CURTAINS = 1.0;
const float SWAY = 1.0;

const float LOOP = 24.0;
const vec2 ART_SIZE = vec2(176.0, 136.0);
const float ART_W = 96.0;
const float FALL_H = 136.0;

// falls per loop at FALL 1
const float BLUE_DOT_FALLS = 3.0;
const float DOT_FALLS = 4.0;
const float SQUARE_FALLS = 6.0;
const float STAR_FALLS = 8.0;

const float SWAY_MIN = 3.0;
const vec2 COPY_SHIFT = vec2(41.0, 59.0);

const vec2 CURTAIN_CELL = vec2(12.0, 17.0);
const vec2 CURTAIN_WRAP = vec2(8.0, 8.0);
const float CURTAIN_FALLS = 10.0;
const float CLEAR_FROM = 64.0;
const float CLEAR_AT = 104.0;

const float TAU = 6.2831853;

// x, y, kind (0 dot, 1 square, 2 star), color
const int FLAKE_COUNT = 105;
const vec4 FLAKES[105] = vec4[](
    // dots
    vec4(50.0, 1.0, 0.0, 0.0), vec4(37.0, 3.0, 0.0, 1.0), vec4(15.0, 5.0, 0.0, 0.0), vec4(57.0, 5.0, 0.0, 0.0),
    vec4(82.0, 5.0, 0.0, 1.0), vec4(88.0, 6.0, 0.0, 0.0), vec4(90.0, 12.0, 0.0, 2.0), vec4(75.0, 13.0, 0.0, 2.0),
    vec4(21.0, 14.0, 0.0, 2.0), vec4(68.0, 16.0, 0.0, 0.0), vec4(15.0, 17.0, 0.0, 1.0), vec4(30.0, 17.0, 0.0, 0.0),
    vec4(89.0, 18.0, 0.0, 1.0), vec4(76.0, 19.0, 0.0, 0.0), vec4(63.0, 20.0, 0.0, 1.0), vec4(5.0, 21.0, 0.0, 0.0),
    vec4(33.0, 26.0, 0.0, 1.0), vec4(2.0, 27.0, 0.0, 2.0), vec4(42.0, 27.0, 0.0, 2.0), vec4(79.0, 28.0, 0.0, 2.0),
    vec4(49.0, 30.0, 0.0, 0.0), vec4(18.0, 36.0, 0.0, 0.0), vec4(38.0, 36.0, 0.0, 0.0), vec4(47.0, 36.0, 0.0, 2.0),
    vec4(56.0, 36.0, 0.0, 1.0), vec4(77.0, 36.0, 0.0, 0.0), vec4(90.0, 36.0, 0.0, 2.0), vec4(67.0, 41.0, 0.0, 0.0),
    vec4(59.0, 43.0, 0.0, 0.0), vec4(90.0, 43.0, 0.0, 1.0), vec4(30.0, 44.0, 0.0, 1.0), vec4(81.0, 44.0, 0.0, 2.0),
    vec4(7.0, 47.0, 0.0, 0.0), vec4(44.0, 48.0, 0.0, 0.0), vec4(31.0, 52.0, 0.0, 0.0), vec4(39.0, 52.0, 0.0, 2.0),
    vec4(48.0, 56.0, 0.0, 0.0), vec4(42.0, 57.0, 0.0, 1.0), vec4(89.0, 57.0, 0.0, 0.0), vec4(75.0, 63.0, 0.0, 2.0),
    vec4(18.0, 67.0, 0.0, 2.0), vec4(2.0, 69.0, 0.0, 0.0), vec4(82.0, 69.0, 0.0, 2.0), vec4(67.0, 70.0, 0.0, 2.0),
    vec4(74.0, 70.0, 0.0, 0.0), vec4(7.0, 72.0, 0.0, 2.0), vec4(29.0, 72.0, 0.0, 1.0), vec4(13.0, 73.0, 0.0, 0.0),
    vec4(48.0, 75.0, 0.0, 0.0), vec4(88.0, 76.0, 0.0, 1.0), vec4(68.0, 78.0, 0.0, 0.0), vec4(56.0, 79.0, 0.0, 1.0),
    vec4(90.0, 81.0, 0.0, 2.0), vec4(32.0, 82.0, 0.0, 0.0), vec4(41.0, 83.0, 0.0, 2.0), vec4(22.0, 85.0, 0.0, 1.0),
    vec4(8.0, 87.0, 0.0, 1.0), vec4(91.0, 87.0, 0.0, 1.0), vec4(89.0, 93.0, 0.0, 0.0), vec4(74.0, 94.0, 0.0, 1.0),
    vec4(22.0, 96.0, 0.0, 1.0), vec4(82.0, 97.0, 0.0, 1.0), vec4(5.0, 98.0, 0.0, 0.0), vec4(75.0, 102.0, 0.0, 0.0),
    vec4(93.0, 102.0, 0.0, 2.0), vec4(3.0, 105.0, 0.0, 2.0), vec4(21.0, 105.0, 0.0, 0.0), vec4(91.0, 106.0, 0.0, 1.0),
    // squares
    vec4(7.0, 5.0, 1.0, 0.0), vec4(46.0, 6.0, 1.0, 0.0), vec4(2.0, 12.0, 1.0, 1.0), vec4(57.0, 18.0, 1.0, 1.0),
    vec4(51.0, 22.0, 1.0, 2.0), vec4(62.0, 29.0, 1.0, 0.0), vec4(89.0, 29.0, 1.0, 0.0), vec4(6.0, 33.0, 1.0, 0.0),
    vec4(30.0, 34.0, 1.0, 0.0), vec4(44.0, 42.0, 1.0, 0.0), vec4(78.0, 57.0, 1.0, 0.0), vec4(6.0, 59.0, 1.0, 0.0),
    vec4(18.0, 59.0, 1.0, 0.0), vec4(59.0, 60.0, 1.0, 0.0), vec4(41.0, 66.0, 1.0, 1.0), vec4(91.0, 70.0, 1.0, 1.0),
    vec4(22.0, 75.0, 1.0, 0.0), vec4(3.0, 80.0, 1.0, 0.0), vec4(46.0, 83.0, 1.0, 0.0), vec4(79.0, 84.0, 1.0, 0.0),
    vec4(62.0, 87.0, 1.0, 0.0), vec4(32.0, 89.0, 1.0, 0.0), vec4(5.0, 110.0, 1.0, 0.0),
    // stars
    vec4(19.0, 4.0, 2.0, 0.0), vec4(70.0, 4.0, 2.0, 0.0), vec4(40.0, 17.0, 2.0, 0.0), vec4(18.0, 23.0, 2.0, 0.0),
    vec4(70.0, 26.0, 2.0, 1.0), vec4(49.0, 43.0, 2.0, 0.0), vec4(15.0, 44.0, 2.0, 1.0), vec4(68.0, 46.0, 2.0, 0.0),
    vec4(24.0, 62.0, 2.0, 0.0), vec4(58.0, 68.0, 2.0, 1.0), vec4(12.0, 86.0, 2.0, 0.0), vec4(63.0, 93.0, 2.0, 0.0),
    vec4(12.0, 102.0, 2.0, 1.0), vec4(79.0, 104.0, 2.0, 0.0)
);

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

vec3 snowColor(float c) {
    if (c < 0.5) return vec3(1.0);
    if (c < 1.5) return vec3(32.0, 214.0, 199.0) / 255.0;
    return vec3(36.0, 159.0, 222.0) / 255.0;
}

vec3 darkColor(float i) {
    if (i < 0.5) return vec3(20.0, 16.0, 19.0) / 255.0;
    if (i < 1.5) return vec3(34.0, 28.0, 26.0) / 255.0;
    if (i < 2.5) return vec3(50.0, 43.0, 40.0) / 255.0;
    if (i < 3.5) return vec3(51.0, 57.0, 65.0) / 255.0;
    return vec3(74.0, 84.0, 98.0) / 255.0;
}

float darkIndex(vec3 c) {
    float best = -1.0;
    float dist = 0.05;
    for (int i = 0; i < 5; i++) {
        float d = length(c - darkColor(float(i)));
        if (d < dist) { dist = d; best = float(i); }
    }
    return best;
}

bool starPixel(vec2 l) {
    vec2 a = abs(l - 2.0);
    if (a.y < 0.5) return a.x < 0.5;
    if (a.y < 1.5) return a.x > 0.5;
    return a.x > 0.5 && a.x < 1.5;
}

float fallTravel(float falls, float u) {
    return falls * FALL_H * u;
}

float wrapNoise(vec2 g) {
    vec2 i = floor(g);
    vec2 f = g - i;
    f = f * f * (3.0 - 2.0 * f);
    vec2 i0 = mod(i, CURTAIN_WRAP);
    vec2 i1 = mod(i + 1.0, CURTAIN_WRAP);
    float a = hash12(i0);
    float b = hash12(vec2(i1.x, i0.y));
    float c = hash12(vec2(i0.x, i1.y));
    float d = hash12(i1);
    return mix(mix(a, b, f.x), mix(c, d, f.x), f.y);
}

float bayer2(vec2 a) {
    a = floor(a);
    return fract(a.x * 0.5 + a.y * a.y * 0.75);
}
float bayer4(vec2 a) {
    return bayer2(0.5 * a) * 0.25 + bayer2(a);
}

void main() {
    vec2 px = floor(uv * ART_SIZE);
    vec3 col = SAMPLE(Art, (px + 0.5) / ART_SIZE).rgb;

    if (px.x < ART_W) {
        float u = mod(TimeSeconds, LOOP) / LOOP;
        float dither = bayer4(px);

        // curtains
        float idx = darkIndex(col);
        if (idx >= 0.0 && idx < 3.5) {
            vec2 q = px - vec2(0.0, fallTravel(floor(CURTAIN_FALLS * FALL + 0.5), u));
            float sheet = 0.65 * wrapNoise(q / CURTAIN_CELL) + 0.35 * wrapNoise(q / CURTAIN_CELL * 2.0 + 7.0);
            sheet = smoothstep(0.4, 0.8, sheet);
            float far = 1.0 - smoothstep(CLEAR_FROM, CLEAR_AT, px.y);
            float veil = CURTAINS * far * 0.7 * sheet;
            float steps = floor(clamp(veil, 0.0, 1.0) * 2.0 + dither);
            col = darkColor(min(idx + steps, 4.0));
        }

        // snow
        for (int c = 0; c < 4; c++) {
            if (float(c) >= DENSITY) break;
            vec2 shift = float(c) * COPY_SHIFT;
            for (int i = 0; i < FLAKE_COUNT; i++) {
                vec4 f = FLAKES[i];
                vec2 seed = f.xy + float(c) * 17.3;
                bool star = f.z > 1.5;
                if (star && float(c) >= STARS) continue;
                float size = star ? 5.0 : f.z + 1.0;
                float h1 = hash12(seed);

                float falls = star ? STAR_FALLS : (f.z > 0.5 ? SQUARE_FALLS : (f.w > 1.5 ? BLUE_DOT_FALLS : DOT_FALLS));
                falls = max(1.0, floor((falls + floor(h1 * 2.0)) * FALL + 0.5));
                float y = floor(f.y + shift.y + fallTravel(falls, u));
                float ly = mod(px.y - y, FALL_H);
                if (ly >= size) continue;

                float h2 = hash12(seed + 31.7);
                float sways = SWAY_MIN + floor(h2 * 4.0);
                float phase = TAU * h1;
                float sx = floor(SWAY * sin(TAU * sways * u + phase) + 0.5) - floor(SWAY * sin(phase) + 0.5);
                float lx = mod(px.x - f.x - shift.x - sx, ART_W);
                if (lx >= size) continue;
                if (star && !starPixel(vec2(lx, ly))) continue;
                col = snowColor(f.w);
            }
        }
    }

    OUT_COLOR = vec4(col, 1.0);
}
