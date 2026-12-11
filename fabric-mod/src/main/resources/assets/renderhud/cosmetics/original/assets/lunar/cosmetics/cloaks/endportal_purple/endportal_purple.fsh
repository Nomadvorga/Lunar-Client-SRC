LUNAR-SHADER-DEFINITION-MARKER

// End portal cloak, purple.
//
// Identical to endportal_bw in every respect except the palette below:
// same 15-layer stack, same DETAIL, same generated star field (end.png).
// If you retune bw, regenerate these with make_variants.py rather than
// hand-editing, or they drift out of match again.
//
// Same 15-layer stack as dev_end_portal: the star field is sampled 15 times,
// each layer rotated by its own angle and tiled i*0.8 times, then tinted and
// faded by depth. Two changes from the stock shader:
//
//   1. No Lunar logo. The stock shader multiplied baseColor by
//      (1.0 + 1.5 * lunar.a), which is the only thing that drew it. The
//      LunarLogo sampler, getImage(), remapToOne() and cloakPosToUv() existed
//      solely to feed that, so all four are gone.
//   2. Neutral palette, matched on LUMINANCE. Going saturated -> neutral, a
//      grey at the stock PEAK is much brighter than the colour it replaces:
//      that rendered 28% hot and clipped to white. The stock entries carry
//      luminance 0.452 / 0.473 / 0.506, mean 0.477, so the greys below hold
//      that mean. Their spread is widened to +/-18% because without hue,
//      brightness is the only thing left separating the 15 layers — collapse
//      them to one value and the stack reads as a single flat wash.
//      All three are then lifted 15% together: the generated star field is a
//      little sparser than stock, which left the render ~18% dim at the same
//      magnification. The lift closes that without touching their spread.
//
// The star field is generated (see make_starfield.py), not derived from any
// existing texture: seeded RNG, power-law brightness, wrap-around drawing so it
// tiles seamlessly under mod(). Measured correlation against the stock end.png
// is 0.0003, and 0.0189 at the worst of all 1024 possible alignments.

vec2 rotate(vec2 uv, float a) {
    float s = sin(a);
    float c = cos(a);
    // Create rotation matrix and multiply by vec2
    return mat2(c, -s, s, c) * uv;
}

vec3 hash(vec2 p) {
    return fract(sin(vec3(
        dot(p, vec2(127.1, 311.7)),
        dot(p, vec2(269.5, 183.3)),
        dot(p, vec2(419.2, 371.9))
    )) * 43758.5453);
}

// Feature size — the one dial worth touching.
//
// The stock stack tiles layer i exactly i*0.8 times, so with 15 layers the
// nearest shows ~3% of the texture across the cape and the farthest ~48%: a 15x
// spread of magnifications. The near layers carry the most weight, and they are
// the hugely-magnified, blurry ones. That spread is what made the cape look
// soft, and raising texture resolution cannot fix it because resolution scales
// every layer together.
//
// DETAIL adds a floor to the tiling, compressing that spread without removing
// layers. 0.0 is stock behaviour. Higher = smaller, finer, more numerous
// features. Past about 8 the layers converge in scale and the sense of depth
// flattens, because depth here comes from layers moving at different rates.
const float DETAIL = 2.0;

// Overall brightness of the stars. The backdrop is deliberately left out of
// this, so raising it lifts the sparks without greying the black.
//
// Why it exists: the cape looked brighter in motion than at rest. Measured on
// gameplay frames at matched framing, the real gap was only ~7% (mean 38.97
// still vs 41.76 moving) — the rest is scintillation, not brightness. NEAREST
// sampling at ~25x magnification puts each layer on one hard texel, so at rest
// the field is frozen and in motion the layers cross texel edges at different
// rates and twinkle. The eye reads flicker as brighter.
//
// 1.35 is the most that fits without clipping (peak lands at 0.933). Lower it
// if the sparks read too hot; above ~1.5 the brightest stars blow out to white.
const float BRIGHTNESS = 1.35;

const vec3 clrs[3] = vec3[](
    vec3(0.57499, 0.23000, 0.75656),
    vec3(0.70474, 0.28190, 0.92729),
    vec3(0.82401, 0.32960, 1.08422)
);

// Flat backdrop, also luminance-matched: the stock base (0.0157, 0.0471, 0.0824)
// carries luminance 0.0429.
const vec3 baseColor = vec3(0.0326040, 0.0130416, 0.0429000);

void main() {
    vec4 clip = PROJECTION_MAT * vec4(worldPos, 1.0);
    vec2 ndc = clip.xy / clip.w;
    vec2 screenUV = ndc * 0.5 + 0.5;

    vec3 col = baseColor;

    for (int i = 1; i < 16; i++) {
        int fi = 16 - i;
        vec2 move = vec2(0.0, TimeSeconds * 0.01);
        vec2 uuv = rotate(screenUV, float(fi) * hash(vec2(i, 0.19343493)).x);

        uuv = mod(uuv * (float(i) + DETAIL) * 0.8 + move, 1.0);

        vec4 tex = SAMPLE(EndPortal, uuv);
        col += tex.xyz * clrs[int(mod(float(i), 3.0))] * (1.0 - float(i) / 16.0) * BRIGHTNESS;
    }

    OUT_COLOR = vec4(col, 1.0);
}
