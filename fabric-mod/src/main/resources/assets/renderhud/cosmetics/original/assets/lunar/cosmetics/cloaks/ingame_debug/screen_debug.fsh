LUNAR-SHADER-DEFINITION-MARKER

void main() {
    vec4 clip = PROJECTION_MAT * vec4(worldPos, 1.0);
    vec2 ndc = clip.xy / clip.w;
    vec2 screenUV = ndc * 0.5 + 0.5;

    OUT_COLOR = vec4(screenUV, 1.0, 1.0);
}