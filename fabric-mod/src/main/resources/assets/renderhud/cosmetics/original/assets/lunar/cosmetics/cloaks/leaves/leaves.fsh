//LUNAR-SHADER-DEFINITION-MARKER

void main() {
    vec4 l = SAMPLE(Leaves, uv);
    OUT_COLOR = vec4(l.xyz * BiomeColor, l.a);
}