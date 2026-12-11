// LUNAR-SHADER-DEFINITION-MARKER

float ellipseFalloff(vec2 pixel, vec2 center, vec2 radius, float softness) {
    vec2 offset = (pixel - center) / radius;
    float distanceSquared = dot(offset, offset);
    float falloff = 1.0 - smoothstep(0.0, 1.0, distanceSquared);
    return pow(falloff, softness);
}

float sampledWhiteMask(vec2 sampleUv) {
    vec4 pixel = SAMPLE(CreepySmile, clamp(sampleUv, vec2(0.0), vec2(1.0)));
    float luminance = dot(pixel.rgb, vec3(0.2126, 0.7152, 0.0722));
    return smoothstep(0.20, 0.85, luminance) * pixel.a;
}

void main() {
    vec4 basePixel = SAMPLE(CreepySmile, uv);
    float baseLuminance = dot(basePixel.rgb, vec3(0.2126, 0.7152, 0.0722));
    float core = smoothstep(0.20, 0.85, baseLuminance) * basePixel.a;
    vec2 sourcePixel = uv * vec2(176.0, 136.0);
    vec2 sourceTexel = 1.0 / vec2(176.0, 136.0);

    float expandedCore = core;
    expandedCore = max(expandedCore, sampledWhiteMask(uv + vec2(sourceTexel.x * 1.75, 0.0)));
    expandedCore = max(expandedCore, sampledWhiteMask(uv - vec2(sourceTexel.x * 1.75, 0.0)));
    expandedCore = max(expandedCore, sampledWhiteMask(uv + vec2(0.0, sourceTexel.y * 1.75)));
    expandedCore = max(expandedCore, sampledWhiteMask(uv - vec2(0.0, sourceTexel.y * 1.75)));
    expandedCore = max(expandedCore, sampledWhiteMask(uv + sourceTexel * 1.25));
    expandedCore = max(expandedCore, sampledWhiteMask(uv - sourceTexel * 1.25));
    expandedCore = max(expandedCore, sampledWhiteMask(uv + vec2(sourceTexel.x, -sourceTexel.y) * 1.25));
    expandedCore = max(expandedCore, sampledWhiteMask(uv + vec2(-sourceTexel.x, sourceTexel.y) * 1.25));

    float velocitySum = dot(abs(VelocitySmooth), vec3(1.0));
    float veloMul = clamp(velocitySum * 0.125, 0.0, 1.0);
    float redAmount = smoothstep(0.0, 0.45, veloMul);
    float glowScale = mix(0.72, 1.18, veloMul);

    float leftEyeInner = ellipseFalloff(
        sourcePixel, vec2(31.5, 56.0), vec2(11.0, 9.0) * glowScale, 1.15
    );
    float rightEyeInner = ellipseFalloff(
        sourcePixel, vec2(65.0, 55.5), vec2(11.0, 9.0) * glowScale, 1.15
    );
    float smileInner = ellipseFalloff(
        sourcePixel, vec2(47.0, 75.0), vec2(34.0, 23.0) * glowScale, 1.30
    );

    float leftEyeOuter = ellipseFalloff(
        sourcePixel, vec2(31.5, 56.0), vec2(22.0, 18.0) * glowScale, 1.60
    );
    float rightEyeOuter = ellipseFalloff(
        sourcePixel, vec2(65.0, 55.5), vec2(22.0, 18.0) * glowScale, 1.60
    );
    float smileOuter = ellipseFalloff(
        sourcePixel, vec2(47.0, 75.0), vec2(47.0, 34.0) * glowScale, 1.75
    );
    float faceAura = ellipseFalloff(
        sourcePixel, vec2(47.5, 70.0), vec2(57.0, 47.0) * glowScale, 2.10
    );

    float innerHalo = max(max(leftEyeInner, rightEyeInner), smileInner);
    float outerHalo = max(max(leftEyeOuter, rightEyeOuter), smileOuter);
    float halo = innerHalo * 0.42 + outerHalo * 0.20 + faceAura * 0.08;
    halo *= 1.0 - expandedCore * 0.45;

    vec3 movingRed = vec3(1.0, 0.0, 0.004);

    float emissiveLuminance = max(baseLuminance, expandedCore * 0.32);
    vec3 recoloredWhite = movingRed * emissiveLuminance;
    vec3 baseColor = mix(basePixel.rgb, recoloredWhite, redAmount);
    vec3 finalColor = baseColor + movingRed * halo * redAmount;

    OUT_COLOR = vec4(finalColor, basePixel.a);
}
