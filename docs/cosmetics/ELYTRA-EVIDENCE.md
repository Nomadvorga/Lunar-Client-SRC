# Recovered cloak-to-elytra conversion evidence

The authoritative factory is `com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` in `lunar-original.jar`. Its nested load task implements pixel conversion. Available CFR sources are under `decompiled/render-complete/readable`; the archive bytecode confirms the recovered constants, branches, integer division and copy offsets.

[elytra-source-manifest.json](elytra-source-manifest.json) records the original archive SHA-256, class-entry hashes, available source hashes and disassembly hashes for **12 evidence groups / 14 classes**. `tools/cosmetics-recovery/Build-ElytraEvidence.ps1 -Disassemble` reproduces the manifest and dumps. Original classes are inspected, never executed. This work is separate from the cloth worker's eligibility-only helper described at `fabric-mod/src/main/java/dev/renderhud/cosmetics/cloth/RECOVERY.md:93`.

| Evidence group | Original behavior recovered |
| --- | --- |
| `elytra-factory` | Outer source lines 60–101: global option, player bridge, first equipped exact CLOAK entry, category visibility, source availability, shader exclusion, cosmetic-ID cache, loading fallback, optional source-animator consumer, frame bind and generated texture identifier. Nested source lines 109–219: clear regions, input copy, animated scale/frame handling, output allocation, additive copy offsets, metadata/height forwarding and resolution parameter 32. |
| `elytra-setting` | Setting source line 98 is `showCloakOnElytra`, default true. Getter at lines 723–725 supplies the factory's first gate. |
| `elytra-cosmetic-manager` | Source lines 865–879 select index zero among exact CLOAK categories from the worn list. Shader map fields/getter and population connect the exclusion to a shader program resource, rather than arbitrary animated textures. |
| `elytra-category-policy` | Source lines 136–140 recurse through parent visibility before checking the category's own show flag. The factory checks category visibility, not a fabricated per-product rendering flag. |
| `elytra-shader-resource` | Record contains shader `program`, `renderWidth`, and `renderHeight`. Its presence in the manager map causes the factory to preserve the incoming elytra texture. |
| `elytra-image-reader` | Factory input is decoded by the original image utility. Source lines 35–85 dispatch WebP to the Luciad ImageIO reader; lines 87–113 separately expose ABGR packing when requested by the upload bridge. Portable conversion uses unambiguous straight ARGB ints or RGBA bytes. |
| `elytra-webp-reader` | `WebPReader.read` bytecode creates `DirectColorModel(32,0x00ff0000,0x0000ff00,0x000000ff,0xff000000)` for alpha input, a `DataBufferInt`, and a nonpremultiplied `BufferedImage`. The opaque path uses 24-bit masks. WebP codec native calls are not executed during this recovery; existing verified PNG/RGBA derivatives supply test pixels. No readable CFR source was available for these two classes, so their evidence is archive bytes plus `javap`. |
| `elytra-load-task` | Source lines 72–76 apply the factory conversion hook, replace animation metadata with the source cloak's metadata, preserve original source height through the override, then apply the quality helper. This confirms the postprocess is part of the original output path. |
| `elytra-quality` | Source lines 20–27,72–87: LOW with nonsliced input invokes the proportional resize. Width is compared against `17*resolution`, the target width is `22*resolution`, and height uses integer ceiling division with long multiplication. The factory's resolution override is 32. |
| `elytra-animation-clock` | Source lines 21–60: remembers default frame ticks and explicit frame-list presence; no-list frame count is original atlas height divided by metadata height. Custom lists expose the bridge's sequence length/index lookup. Clock increments at most one sequence slot after `ticks*50ms`, wraps, resets `lastUpdated` to the observed time, and discards missed-frame overshoot. Initial `lastUpdated` is zero. |
| `elytra-metadata-bridge` | Interface names and signatures provide frame height/width/count/time and indexed time/index lookups. The version-specific implementation is absent; custom-list JSON semantics are not invented. A native adapter can preserve the original bridge's behavior through `CloakElytraAnimation.Metadata`. |
| `elytra-async-texture` | Source lines 60–78 gate readiness and tick the animator. Lines 123–175 construct the animator, derive physical slices from the preserved original height, and upload contiguous output frames. Lines 337–347 select `physicalFrameIndex % uploadedFrameCount`. |

## Exact image regions

All coordinates below are **cloak units multiplied by the integer scale**. The clear helper's endpoints are inclusive on both axes:

```text
(0,10)..(0,16)  (1,12)..(1,16)  (2,14)..(2,16)
(1,16)..(4,16)  (1,0)..(7,0)    (7,1)..(10,1)
(8,2)..(10,2)   (9,3)..(10,5)   (10,1)..(10,9)
```

The copy helper's upper source endpoints are exclusive. Destination offsets are **added to the original source coordinates**, not substituted for source minima:

| Source region `[min,max)` | Destination additive offset | Destination region `[min,max)` |
| --- | --- | --- |
| `(0,1)..(1,9)` | `(35,1)` | `(35,2)..(36,10)` |
| `(1,1)..(11,17)` | `(35,1)` | `(36,2)..(46,18)` |
| `(8,0)..(11,1)` | `(23,0)` | `(31,0)..(34,1)` |
| `(12,10)..(13,16)` | `(10,1)` | `(22,11)..(23,17)` |

Every output starts as a blank transparent `64*scale` by `32*scale` canvas per frame. Source is first drawn onto a separate blank `TYPE_INT_ARGB` image. Clearing and copying then use `setRGB`/`getRGB`, preserving copied pixels exactly after that initial draw. There is no invented wing UV remapping, mirroring, tint, fallback geometry or blending with vanilla template pixels.

## Java2D arithmetic dependency

The original calls Java2D drawing rather than specifying its arithmetic in Lunar bytecode. The portable adapter reproduces the observed integer ARGB software path, including partial-alpha rounding and nearest-neighbor fixed-point coordinates. AWT exists only in tests. The full actual 9433 output is compared to the reconstructed Java2D reference using the locally installed runtime; [elytra-check.json](elytra-check.json) records its version. Compilation targets Java 21 with `--release 21`; the local execution runtime is Temurin 25.0.4.

Two pixel effects are material. Drawing onto blank ARGB passes channels through 8-bit premultiply/unpremultiply tables, so partially transparent RGB values can change by one or more units; fully transparent RGB becomes zero. Nearest-neighbor transform steps use truncated 32-bit fractional increments, so exact-boundary selection can differ from an ideal rational pixel-center formula. Focused fixtures caught both behaviors before actual-asset validation. Production implements the necessary arithmetic, and tests compare its complete output against AWT at source scales 1,2,8,9,11,16,32,33 with multiple frames and varied alpha values.

Supporting JDK source is pinned to OpenJDK's `jdk-21+35` tag, independently of Lunar provenance. These files were inspected without executing any original client class:

| JDK dependency source | SHA-256 | Relevant lines |
| --- | --- | --- |
| [AlphaMath.c](https://raw.githubusercontent.com/openjdk/jdk21u/jdk-21%2B35/src/java.desktop/share/native/libawt/java2d/loops/AlphaMath.c) | `44a1b36b76db4d10cf5dc94617c9ca45f99d3462f20bbe903f64acc3c29142f8` | 33–60, table increments and 24-bit rounding |
| [TransformHelper.c](https://raw.githubusercontent.com/openjdk/jdk21u/jdk-21%2B35/src/java.desktop/share/native/libawt/java2d/loops/TransformHelper.c) | `f844e31a531e0483b6cfc4b1dd15cf9e94b19e3f05b0190eaaa4ae1083db3318` | 127–156,448–453, source pixel centers and fixed-point steps |
| [GraphicsPrimitiveMgr.h](https://raw.githubusercontent.com/openjdk/jdk21u/jdk-21%2B35/src/java.desktop/share/native/libawt/java2d/loops/GraphicsPrimitiveMgr.h) | `6267a18b230db92ce908df7fd9d071bd8018921257422e9cc3f6d6a1e3156222` | 562–566, `DblToLong` and 32-bit fraction extraction |

This supports the portable emulation; it does not establish that every JVM implementation or drawing backend yields bitwise-identical results.

## Actual 9433 receipt

`ElytraAssetCheck` loads cosmetic 9433 from the actual local catalog, reads every resource in `entry.availability().assets()` through `catalog.readAsset`, and hashes the original WebP and `.mcmeta`. It uses `catalog.readTexture` for the existing PNG derivative, verifies the PNG bytes and compares decoded RGBA to the importer's recorded original WebP RGBA digest `8af07de474e1a454fbc1bc3be973fb6fd288602ae23cb244bad3b27d7600eb5e`.

Metadata is exactly `{ "animation": {"frametime":4,"width":704,"height":544} }`. Source is 704×5440, so the original frame count is 10, scale is 32 and source stride is 544. Conversion builds a 2048×10240 canvas; LOW resizing produces 704×3520, split into ten 704×352 frames. Each frame contains 18,150 nontransparent pixels. Final concatenated RGBA digest is `a0cd57a6d9ddcc4c8173cf5d134787d383fefd893623b1a4a15cdf927ca18eeb`.

[elytra-asset-check.json](elytra-asset-check.json) records all ten source frame hashes, all ten output/reference frame hashes, original dependency hashes, exact output dimensions and four-tick clock samples. **69 asset assertions** pass, including equality of all **2,478,080 output pixels**, immutable source pixels, RGBA round trips, frame masking and actual animation selection. **293 focused assertions** cover copy/mask boundaries, static/animated sizing, alpha/resize comparison, all 64 eligibility combinations in loading/ready states, frame modulo and wall-clock behavior.

No mod build, installation, game launch or native screenshot comparison was performed. Native ownership of upload/readiness/cache/disposal, Minecraft elytra equipment/wing pose and actual rendered fidelity remains explicit in [ELYTRA-API.md](ELYTRA-API.md).
