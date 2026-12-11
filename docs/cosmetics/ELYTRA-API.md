# Cloak-to-elytra API for native integration

The original pixel conversion is now available in the separate main package `dev.renderhud.cosmetics.elytra`. Native/root can wire it into the Fabric ElytraFeature mixin. The model, cloth, render and shared packages were not changed. Conversion produces the original texture canvas and cutout pixels; native code supplies Minecraft's normal elytra geometry and its existing UVs.

## Conversion and frame upload

```java
import dev.renderhud.cosmetics.elytra.*;

// Source pixels must be decoded from catalog.readTexture(entry.resource()).
// Validate original dependency bytes using catalog.readAsset(...) and entry.availability().assets().
ElytraImage cloak = new ElytraImage(width, height, straightArgbPixels); // 0xAARRGGBB
// Alternative input: ElytraImage.fromRgba(width, height, rgbaBytes), byte order R,G,B,A.

var metadata = CloakElytraAnimation.decodeVertical(mcmetaJson, cloak.width());
var clock = new CloakElytraAnimation(metadata, cloak.height());
var atlas = CloakElytraConverter.convertAnimated(cloak, clock.frameCount());

// Run conversion once per source/metadata and upload each frame once.
ElytraImage firstFrame = atlas.frame(0);
int frameWidth = atlas.frameWidth();
int frameHeight = atlas.frameHeight();
int[] argb = firstFrame.argb();
byte[] rgba = firstFrame.rgba();

// Update an injected wall-clock animator on the texture tick, then select its uploaded frame.
int frameIndex = clock.update(nowMillis);
// Original AsyncTexture uses frameIndex % atlas.frameCount().
ElytraImage selected = atlas.frameForAnimation(frameIndex);
```

`ElytraImage` is immutable. Its arrays, `frame(...)`, and `frameForAnimation(...)` return detached copies; cache/upload frame results before rendering. Do not allocate or reconvert pixels on each draw. Use one animation clock per cached texture, advancing it once per texture tick, and reuse the selected frame for every player/pass using that texture. Upload a whole frame with its full 2:1 canvas; its recovered transparent areas are part of the conversion. A stacked atlas can also be retained for inspection, but vanilla elytra drawing should bind a single uploaded frame.

For an unanimated cloak, call `CloakElytraConverter.convertStatic(cloak)`. The original aspect test uses float width/height with double bounds `[1.9,2.1]`: divide source width by 64 inside that interval, otherwise by 22. Animated input always divides width by 22, takes the source animator's frame count, and uses integer `sourceHeight/frameCount` as source frame stride. Every output frame initially measures `64*scale` by `32*scale`.

Animated conversion also implements the factory's forced LOW postprocess, which the parent loader applies **after** conversion. With a fixed resolution parameter of 32, raw output wider than `17*32` is resized to width `22*32` and proportional ceiling height. This behavior is independent of the player's cloak quality preference. Static conversion retains full output resolution. The converter includes the original clear regions, additive destination offsets, alpha rounding through blank ARGB intermediates and nearest-neighbor scaling semantics. It has no AWT, Minecraft, OpenGL, filesystem or network dependency; only the optional JSON metadata helper uses Gson.

## Actual cosmetic 9433

Load `lunar:cosmetics/cloaks/lunarpurp.webp` and its `.webp.mcmeta` from the entry's actual dependency closure. `catalog.readAsset(entry.resource())` verifies the original WebP bytes; `catalog.readTexture(...)` returns the verified existing PNG derivative. The check additionally matches decoded pixels against the catalog's recorded original WebP RGBA digest.

| Property | Exact recovered result |
| --- | --- |
| Source atlas | 704×5440 |
| Source metadata | `frametime: 4`, `width: 704`, `height: 544` |
| Physical frames / source scale | 10 / 32 |
| Raw converted frame | 2048×1024 |
| Raw converted atlas | 2048×10240 |
| Final converted frame after LOW | **704×352** |
| Final converted atlas | 704×3520 |
| Final atlas RGBA SHA-256 | `a0cd57a6d9ddcc4c8173cf5d134787d383fefd893623b1a4a15cdf927ca18eeb` |

Source `.mcmeta` dimensions describe the **input**, so split the output using `atlas.frameHeight()` instead of applying source frame height 544 to the output. Keep the original four-tick timing. The original clock uses milliseconds, begins with `lastUpdated=0`, advances at most one slot per update and discards missed-frame overshoot. An initial update with the current epoch time therefore advances once. `frame()` reads without advancing. Sharing or explicitly synchronizing with a source cloak clock is a native lifecycle decision; independently created clocks are not promised identical phase.

`decodeVertical` supports explicit vertical frame height, optional frame time (default 1), matching atlas width, and empty/absent `frames`. Nonempty custom frame lists, interpolation, and horizontal atlases are rejected by that convenience decoder. For an existing source animation object, implement `CloakElytraAnimation.Metadata`: `frameHeight()`, `defaultFrameTicks()`, `sequenceLength()`, `frameIndex(slot)`, `hasFrameTime(index)`, and `frameTicks(index)`. The portable clock preserves the observed original call sequence: per-frame time lookup receives the current **physical frame index**, and explicit sequence length supplies `frameCount`. The original metadata bridge's implementation was not present in this archive, so JSON custom-list lookup semantics are not inferred here.

## Eligibility and fallback

```java
var inputs = new CloakElytraPolicy.Inputs(
        showCloakOnElytra, playerBridge, cloakEquipped,
        categoryVisible, sourceTexturePresent, shaderCloak);
var reason = CloakElytraPolicy.eligibility(inputs);
var action = CloakElytraPolicy.action(inputs, convertedTextureReady);
```

| Input | Original meaning |
| --- | --- |
| `showCloakOnElytra` | Original setting `showCloakOnElytra`, default **true** |
| `playerBridge` | Entity implements the original player bridge exposing worn cosmetics |
| `cloakEquipped` | First exact `CLOAK` category entry, slot index zero, exists in worn cosmetics |
| `categoryVisible` | That cloak's category `canShowCosmetic()`, including parent visibility |
| `sourceTexturePresent` | Cosmetic manager returns the source cloak texture |
| `shaderCloak` | Resource is present in the original shader/program cloak map |

The factory checks these inputs in that order. `eligibility` returns the first failed reason. A failure keeps the exact incoming elytra texture (vanilla or another existing selection). Eligible input with no ready converted texture returns `REQUEST_CONVERSION`; retain the incoming texture while loading, then use `USE_CONVERTED_TEXTURE` once upload is ready. The original factory caches by cosmetic ID, requests loading for absent/unready entries, forwards the source animator to an optional consumer, binds the converted animation frame, and returns the generated texture resource. Native code owns caching, asynchronous work, upload, disposal and source readiness.

`convertedResource(sourceResource)` reproduces the generated identifier `lunar:elytra_` plus the source **path**, dropping its namespace. `vanillaTemplate(originalMcVersion)` reports the original template lookup: `textures/entity/elytra.png` before original version 26 and `textures/entity/equipment/wings/elytra.png` from 26 onward. The template's image pixels are not copied into the output; the factory constructs a blank ARGB canvas and copies only cloak pixels. The portable converter therefore needs only decoded cloak pixels.

The mixin should replace the texture selected for an already-rendered elytra. Native Minecraft rendering still decides equipment presence, visibility and wing pose. The factory adds no separate entitlement or ownership rule beyond the supplied worn-cosmetic selection. Cloth deformation is independent of this texture conversion.

## Validation and provenance

Run `./tools/cosmetics-recovery/Check-Elytra.ps1 -ActualAssets` without Gradle. Current results: **293 focused assertions**, **69 actual-asset assertions**, and **all 2,478,080 output pixels** across ten 9433 frames equal the test-only independent AWT reconstruction. Per-frame input/output hashes and timing samples are in [elytra-asset-check.json](elytra-asset-check.json). Source/test/tool hashes are in [elytra-check.json](elytra-check.json).

[ELYTRA-EVIDENCE.md](ELYTRA-EVIDENCE.md) explains the source/bytecode mapping; `elytra-source-manifest.json` links the original archive entries and `javap` dumps. Original classes were inspected without execution. Native Fabric compilation and rendered screenshot fidelity remain integration checks for root/native. No Gradle build, game launch or installation was performed by this worker.
