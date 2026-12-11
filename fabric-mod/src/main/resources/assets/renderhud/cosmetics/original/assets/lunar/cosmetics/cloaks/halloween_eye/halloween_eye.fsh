//LUNAR-SHADER-DEFINITION-MARKER

vec2 remap(vec2 v, vec2 remappedPos, vec2 remappedSize) {
    return v * remappedSize + remappedPos;
}

vec2 remapToOne(vec2 v, vec2 currentPos, vec2 currentSize) {
    return (v - currentPos) / currentSize;
}

vec4 getImage(sampler2D image, vec2 imagePos, float imageSize) {
    vec2 size = vec2(imageSize, imageSize * OutSize.x / OutSize.y);

    vec2 uvDx = dFdx(uv);
    vec2 uvDy = dFdy(uv);
    vec3 posDx = dFdx(worldPos);
    vec3 posDy = dFdy(worldPos);

    float det = uvDx.x * uvDy.y - uvDx.y * uvDy.x;
    if (abs(det) < 1e-12) {
        return vec4(0.0);
    }

    vec3 posU = (posDx * uvDy.y - posDy * uvDx.y) / det;
    vec3 posV = (posDy * uvDx.x - posDx * uvDy.x) / det;

    vec2 centerUv = imagePos + size * 0.5;
    vec2 offset = uv - centerUv;
    vec3 center = worldPos - posU * offset.x - posV * offset.y;

    if (length(center) < 1e-6) {
        return vec4(0.0);
    }

    vec3 toCamera = normalize(-center);

    vec3 down = posV - toCamera * dot(posV, toCamera);
    if (length(down) < 1e-6) {
        return vec4(0.0);
    }

    down = normalize(down);
    vec3 right = normalize(cross(toCamera, down));
    if (dot(right, posU) < 0.0) {
        right = -right;
    }

    float denom = dot(worldPos, toCamera);
    if (abs(denom) < 1e-6) {
        return vec4(0.0);
    }

    vec3 hit = worldPos * (dot(center, toCamera) / denom);
    vec3 relative = hit - center;

    vec2 imageExtent = max(
        vec2(length(posU), length(posV)) * size,
        vec2(1e-6)
    );

    vec2 flatUv = (uv - imagePos) / size;

    vec2 facingUv = vec2(
        dot(relative, right),
        dot(relative, down)
    ) / imageExtent + 0.5;

    float strength = 0.3;
    vec2 sampleUv = mix(flatUv, facingUv, strength);

    if (any(lessThan(sampleUv, vec2(0.0))) ||
        any(greaterThan(sampleUv, vec2(1.0)))) {
        return vec4(0.0);
    }

    return SAMPLE(image, sampleUv);
}

vec2 cloakPosToUv(float x, float y) {
    return vec2(x / 22.0, y / 17.0);
}

void main() {
    vec4 m = SAMPLE(Main, uv);

    float alpha = m.a > 0.9 ? 1.0 : 0.0;
    vec3 clr = m.xyz + vec3(0.949) * (1.0 - alpha);

    vec2 uvDx = dFdx(uv);
    vec2 uvDy = dFdy(uv);
    float det = uvDx.x * uvDy.y - uvDx.y * uvDy.x;

    vec3 tangent = (
        dFdx(worldPos) * uvDy.y -
        dFdy(worldPos) * uvDx.y
    ) * sign(det);

    tangent /= max(length(tangent), 1e-6);

    vec3 n = normal / max(length(normal), 1e-6);
    float horizontal = -tangent.z;

    vec2 eyePos = cloakPosToUv(
        3.8 - horizontal * 1.3,
        6.5 + n.y
    );

    vec4 e = getImage(Eye, eyePos, 0.2);
    clr = mix(clr, e.xyz, (1.0 - alpha) * e.a);

    OUT_COLOR = vec4(clr, 1.0);
}