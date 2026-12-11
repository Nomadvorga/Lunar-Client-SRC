//LUNAR-SHADER-DEFINITION-MARKER



const vec2 TEX_SIZE = vec2(176.0, 136.0);
const float TAU = 6.28318531;

const float FOIL_SATURATION = 1.3;
const float PEARL_STRENGTH = 0.6;
const float GLARE_STRENGTH = 0.7;
const float GLITTER_DENSITY = 0.045; // fraction of 2x2 cells that are facets
const float GLITTER_STRENGTH = 1.0;

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

vec2 hash22(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * vec3(0.1031, 0.1030, 0.0973));
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.xx + p3.yz) * p3.zy);
}


vec3 hueRotate(vec3 c, float angle) {
    const vec3 k = vec3(0.57735027);
    float s = sin(angle);
    float co = cos(angle);
    return c * co + cross(k, c) * s + k * dot(k, c) * (1.0 - co);
}

vec3 spectrum(float t) {
    return 0.5 + 0.5 * cos(TAU * (t + vec3(0.0, 0.333, 0.667)));
}

vec3 boostSaturation(vec3 c, float amount) {
    float luma = dot(c, vec3(0.2126, 0.7152, 0.0722));
    return mix(vec3(luma), c, amount);
}

float ellipse(vec2 p, vec2 center, vec2 radius) {
    return 1.0 - smoothstep(0.7, 1.0, length((p - center) / radius));
}


float facetGlint(vec2 cell, vec2 tilt, float time) {
    if (hash12(cell) > GLITTER_DENSITY) {
        return 0.0;
    }

    vec2 facet = hash22(cell + 19.19) * 2.0 - 1.0;
    float align = 1.0 - smoothstep(0.0, 0.3, length(tilt * 2.5 - facet));

    float seed = hash12(cell + 7.7);
    float twinkle = pow(0.5 + 0.5 * sin(time * (1.2 + 1.8 * seed) + seed * TAU * 8.0), 12.0);
    return max(align, twinkle * 0.7);
}

float glitter(vec2 cell, vec2 tilt, float time) {
    float arms = facetGlint(cell + vec2(1.0, 0.0), tilt, time)
        + facetGlint(cell - vec2(1.0, 0.0), tilt, time)
        + facetGlint(cell + vec2(0.0, 1.0), tilt, time)
        + facetGlint(cell - vec2(0.0, 1.0), tilt, time);

    return facetGlint(cell, tilt, time) + 0.45 * smoothstep(0.5, 1.0, arms);
}

void main() {
    vec4 base = SAMPLE(Main, uv);
    vec2 px = uv * TEX_SIZE;
    float time = TimeSeconds;

    const vec3 V = vec3(0.0, 0.0, 1.0);
    vec3 N = normalize(normal);
    vec2 tilt = reflect(-V, N).xy;
    float ndv = abs(dot(N, V));


    float sweep = dot(px, vec2(0.55, 0.85)) / TEX_SIZE.y;
    float phase = sweep * 0.6 + dot(tilt, vec2(1.3, 0.9)) + time * 0.06;

    float maxC = max(base.r, max(base.g, base.b));
    float minC = min(base.r, min(base.g, base.b));
    float whiteness = 1.0 - smoothstep(0.03, 0.14, maxC - minC);


    vec3 foil = boostSaturation(hueRotate(base.rgb, phase * TAU), FOIL_SATURATION);


    vec3 film = spectrum(phase * 1.5);
    vec3 pearl = base.rgb * mix(vec3(1.0), 0.8 + 0.3 * film, PEARL_STRENGTH);

    vec3 col = mix(foil, pearl, whiteness);


    float glarePos = dot(uv, vec2(0.8, 0.5))
        - (0.45 + dot(tilt, vec2(0.9, -0.7)) + 0.3 * sin(time * 0.35));
    float glare = exp(-glarePos * glarePos * 30.0);
    vec3 sheen = boostSaturation(col, 1.5) * 1.08 + 0.04;
    col = mix(col, sheen, glare * GLARE_STRENGTH);


    vec2 cell = floor(px * 0.5);
    float sparkle = glitter(cell, tilt, time) * GLITTER_STRENGTH * mix(1.0, 0.45, whiteness);
    col += mix(vec3(1.0), spectrum(phase + hash12(cell + 3.3)), 0.35) * sparkle;


    col += spectrum(phase + 0.5) * pow(1.0 - ndv, 3.0) * 0.2;

    // Keep the eyes as painted.
    float eyes = max(
        ellipse(px, vec2(46.5, 66.5), vec2(3.0, 4.0)),
        ellipse(px, vec2(71.5, 69.5), vec2(3.5, 4.5))
    );
    col = mix(col, base.rgb, eyes);

    OUT_COLOR = vec4(col, base.a);
}
