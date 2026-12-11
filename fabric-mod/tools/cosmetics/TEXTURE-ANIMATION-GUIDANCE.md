# Packaging and texture animation handoff

## Verified animation format

`node tools/cosmetics/audit-textures.cjs` inspects every original RIFF WebP container and checks the `VP8X` animation flag and `ANIM`/`ANMF` chunks. Its source/hash-linked output is `texture-audit.json`.

- **6,493 WebP containers inspected; zero encoded animated WebPs; zero ANIM/ANMF chunks.** Each source encodes one image. The existing FFmpeg `-frames:v 1` conversion has therefore not dropped encoded WebP frames in this inventory.
- **2,394 original `.mcmeta` files**, of which **2,386** describe multiple image tiles in a sprite atlas. These atlases remain full-size PNGs; every frame tile remains available.
- **2,393 metadata files** specify `animation.width`, `animation.height`, `animation.frametime`. One specifies only `frametime`; use the original default frame-sizing policy for that case. No source metadata is rewritten.
- The updated decoder refuses future WebPs containing an animation flag/ANIM/ANMF rather than silently keeping the first frame. Such future inputs require a compositor that honors frame rectangles, disposal, blending, durations and loop count.
- An `animated` product label alone is not proof of a multi-image WebP container: model bone animation JSON and texture-strip metadata are separate sources of motion.
- **Source metadata anomaly:** `lunar:cosmetics/models/gek/wings/scratch_wings_face/scratch_wings_face.webp` (**5381 Scratch Wings (Face)**) is **80×160**, but its exact source `.mcmeta` declares **64×64** cells / `frametime: 5`. This layout is nonintegral. Byte completeness remains true, but native animation should report/reject the invalid cell layout or apply an explicitly source-supported policy; do not silently resize or invent 80×80 frame metadata.

## Native rendering

Resolve the original `.mcmeta` using `catalog.readAsset(textureOriginalId + ".mcmeta")`; a `renderhud:...png` identifier has no automatic association with the retained original WebP's metadata. `NativeImage`/a manually registered texture does not advance strip animation by itself.

Use `animation.width` and `animation.height` for the frame cell, and `frametime` in Minecraft ticks (20 ticks per second). For an explicit frame sequence honor each frame's index/time and `interpolate` when present. Derive columns and rows from atlas size and frame size; reject nonintegral layouts. Atlas frame index is in row-major order. The current source's explicit-width/height layouts are recorded per asset in `texture-audit.json`.

The single metadata file with only `frametime` belongs to `stpday_backpack_gold_2026.webp`: **128×5,248**, **41** default 128×128 frames, one tick per frame. Observed valid atlases have up to **78 frames** and frame times **1–10 ticks**. The largest explicit cell is **1,024×1,024**.

The PNG maximum is **2,048 pixels wide / 16,320 tall**. **493** atlases exceed **4,096** in one dimension, **62** exceed **8,192**, and none exceed **16,384**. Query `GL_MAX_TEXTURE_SIZE` on the actual device. For an oversized atlas, keep the decoded atlas in CPU memory and upload the current frame into a frame-sized GPU texture; alternatively page/chunk the strip with correct frame offsets. Do not resize an animation strip merely to fit the GPU, since that changes its texels and UV interpretation.

Load selected cosmetics on demand and share identical resources. Avoid registering all 6,493 atlases as GPU textures. Full atlas RGBA memory is `width * height * 4`; a 704×16,320 strip alone uses roughly **43.8 MiB** before GPU mipmaps. Palette PNG compression reduces disk size, not the decoded RGBA memory.

## Why PNG bytes are large

Original WebPs total **475,320,582 bytes**; initial PNGs total **1,532,238,770 bytes**. Every initial FFmpeg PNG used 8-bit RGBA (color type 6), even textures with a small exact palette. Lossless WebP's image-specific prediction/backreferences also compress many long strips substantially better than PNG DEFLATE. The largest initial PNG is roughly 13.2 MiB.

The PNGs already use Paeth row filtering (representative complex strips have Sub on the first row and Paeth thereafter). More compression is not a fix for missing row filters. Exact duplicate PNG payloads occur at **108 extra paths**, totaling **9,390,024 bytes** before optimization, under 1% of the PNG footprint. Their identities are retained to avoid unnecessary alias/path changes; runtime consumers can still share decoded data by hash.

`png-lossless.cjs` preserves exact RGBA8 pixels, including RGB in transparent pixels. It selects a smaller result among the original bytes, stronger DEFLATE with existing row filters, or an exact palette with at most 256 original RGBA values. It independently decodes the chosen PNG and compares dimensions plus SHA-256 of canonical RGBA8 bytes before accepting the result. No lossy quantization, alpha reduction, resizing, frame removal or source WebP changes occur.

The completed optimization verifies **all 6,493** before/after pixel hashes with **zero mismatches**. It reduces **6,433** files; **3,912** use exact palettes. PNG bytes fall from **1,532,238,770** to **1,127,833,524**, a saving of **404,405,246 bytes (26.3931%)**, approximately **385.7 MiB**. Original files plus PNG derivatives now total **1,737,528,051 bytes** (about **1.62 GiB**), before manifest/checksum overhead and other mod resources. File/resource identities remain stable; no duplicate optimized files are added under resources.

## Publication and packaging

`node tools/cosmetics/optimize-textures.cjs --stage` writes candidates under `build/cosmetics-png-optimization`, outside packaged resources. It records per-file before/after PNG hashes, dimensions, exact pixel hashes, method and byte reduction in `optimization.json`.

`node tools/cosmetics/optimize-textures.cjs --publish` preserves every resource ID/path. It verifies the original catalog/index generation and every candidate, then replaces reduced PNGs with atomic file renames, writes updated decoded index and `SHA256SUMS`, and atomically switches `catalog.json` last. A short-lived `tools/cosmetics/TEXTURE-PUBLISHING` marker guards the batch; consumers must pause packaging/hash reads during this batch and reload their cached catalog after publication. Original WebPs and `.mcmeta` are untouched. Previous PNG bytes are backed up outside resources in the staging directory, so no unlisted derivative files are added to the JAR.

Root's distribution check can continue auditing `SHA256SUMS` and current manifest paths. ZIP64 may still be required by archive entry count (including the rest of the mod), independently of byte reduction. A large assembled source resource tree also requires enough build heap and disk space for copies. Do not recompress or omit imported originals to conceal that footprint; the exact WebPs are the compact authoritative source.

## Optional future reduction through the original WebP decoder

The original JAR already contains the `com.luciad.imageio.webp` decoder/reader classes. `javap -c -p` shows `WebP.decode(...)` is a JNI decoder, and `NativeLibraryUtils.loadLibrary()` calls `System.loadLibrary("webp-imageio" + architectureBits)`. Known local original libraries are:

```
.lunarclient/offline/multiver/natives/42d4a988d9c5d564/webp-imageio64.dll   919,045 bytes
.lunarclient/offline/multiver/natives/42d4a988d9c5d564/webp-imageio32.dll   753,368 bytes
```

If the native worker later integrates and verifies this original decoder, a Windows distribution could decode the exact authoritative WebPs on demand and avoid packaging the PNG derivative inventory altogether. That is a larger reduction than PNG recompression. It requires renderer/loading work, an explicit packaging policy, verified decoder/source provenance and appropriate native binaries for every supported platform. The resource worker has not loaded the DLL, changed runtime dependencies, removed PNGs or changed the existing all-platform PNG path.
