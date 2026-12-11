# Offline local cosmetic assets

These tools preserve **actual asset files** from a local cache and the public first-party content-addressed CDN. They do not log in, grant ownership, replace missing art, or imply that every recorded model format is rendered. The game runtime is entirely offline. See [RESOURCE-FINDINGS.md](RESOURCE-FINDINGS.md).

## Reproduce the import

Requires Node.js 18+; the importer has no npm dependencies. From the repository root:

```powershell
node fabric-mod/tools/cosmetics/import-cosmetics.cjs `
  --lunar-root C:/Users/PC/.lunarclient `
  --jar lunar-original.jar
```

Only `textures/assets/lunar/{cosmetics,emotes,particles,badges,shaders/cloaks}`, their public indexes, and `jit/assets/lunar-jit/{cosmetics,downloaded_index.json}` are inspected. No profile databases, credentials, logs, or account files are opened. Symlinks are not followed. The original JAR contributes cosmetic category icons/shaders.

The original JAR's JIT manager constructs the public endpoint `https://textures.lunarclientcdn.com/file/<sha1>` using hashes from `lunar:jit_index`. Expand the import to every selected source-indexed public resource, then rebuild:

```powershell
node fabric-mod/tools/cosmetics/fetch-public-assets.cjs
node fabric-mod/tools/cosmetics/import-cosmetics.cjs
```

The downloader sends no cookies or credentials, follows no redirects, limits concurrency to 12, verifies exact indexed byte length and SHA-1 before saving, and writes `public-downloads.json` receipts. It never requests guessed product URLs. The completed run has **13,033 successful HTTP 200 downloads** and **612 already present index-matching assets**, **603,436,937 indexed bytes**, with zero failed/integrity-error requests. Files from the public index, cache and JAR are listed individually with source-relative paths, SHA-1, SHA-256 and HTTP provenance where applicable.

To additionally create lossless PNG derivatives usable by native Minecraft texture loaders:

```powershell
$ffmpeg = (Get-Command ffmpeg).Source
node fabric-mod/tools/cosmetics/decode-textures.cjs $ffmpeg
node fabric-mod/tools/cosmetics/import-cosmetics.cjs
```

The parallel decoder resumes unchanged conversions using `decoded-textures.json` and verifies existing PNG hashes. The full sprite atlas is retained, as are the original `.mcmeta` frame sizes/times. Original WebP/geometry/animation/model files are never rewritten. The catalog records conversion tool version, derived PNG dimensions and hashes. PNGs are **decoded source textures**, not generated art. `import-cosmetics.cjs --ffmpeg ...` also supports direct serial decoding for small cache-only imports.

Output is `fabric-mod/src/main/resources/assets/renderhud/cosmetics/`:

- `catalog.json`: original public metadata plus local availability and asset provenance.
- `original/assets/...`: exact bytes from the selected local caches/JAR.
- `decoded/assets/...`: optional PNG derivatives of WebP textures, preserving sprite atlases.
- `SHA256SUMS`: SHA-256 inventory of originals and derivatives.

The importer is additive: it does not recursively delete an output directory. Only manifest-listed files are used at runtime. Source paths in the manifest are relative, not machine-specific home paths.

## Availability

- `complete`: primary resource and every declared model, texture and animation dependency are present locally.
- `partial`: a primary resource exists but declared dependencies are missing.
- `metadata-only`: a real catalog record exists, but its primary resource is not cached.

The expanded source has **5,860 cosmetic records in 20 categories**, **5,856 complete cosmetic sets**, **4 partial entries** and **0 metadata-only entries**. The five screenshot examples are all complete. Category icons are marked `kind: "icon"`, not product textures. There are **13,773 original asset files / 609,694,527 bytes**, including **1,256 GEO geometry files**, **273 legacy OBJ files** and **1,253 animation JSON files** (base/JIT copies retained independently), plus **6,493 decoded WebP textures**.

The four partial entries are **9357 Triceratops Shield**, **9344 Prehistoric Spear**, **6652 Seashell Shield** and **6644 Umbrella Shield**. Each has its main model, texture and animation, but a display JSON's `textures.particle` refers to a PNG path absent from the source index. Exact unresolved paths are recorded in `availability.missing`. They remain conservatively partial; no similarly named image is substituted.

The source also contains 184 emote definitions, 271 BOBJ model/animation files and 79 particle scheme files (including one under cosmetics). These bytes and metadata are preserved as an inventory. Emotes are explicitly tagged `resource-inventory-only`: catalog presence is not a claim of complete native emote support or per-emote dependency resolution.

## Animation audit and lossless PNG optimization

See [TEXTURE-ANIMATION-GUIDANCE.md](TEXTURE-ANIMATION-GUIDANCE.md) for the native renderer/packaging handoff. The exhaustive original-container audit found zero encoded multi-frame WebPs. Animated textures use sprite atlases and original `.mcmeta`, not ANIM/ANMF WebP frames. Future encoded animation is rejected by the decoder until a multi-frame compositor is implemented.

```powershell
node fabric-mod/tools/cosmetics/audit-textures.cjs
node fabric-mod/tools/cosmetics/optimize-textures.cjs --stage
# Pause packaging/hash readers and reload their catalog after this batch:
node fabric-mod/tools/cosmetics/optimize-textures.cjs --publish
node fabric-mod/tools/cosmetics/import-cosmetics.cjs --verify
```

Staging stays under `fabric-mod/build/cosmetics-png-optimization`. Publication keeps all PNG paths stable, preserves source WebPs/metadata, updates PNG hashes and derivative provenance, and writes the catalog last. `png-optimization.json` records both canonical RGBA8 pixel hashes and PNG byte hashes. Only strictly smaller pixel-identical files replace the current PNGs. No duplicate/unlisted PNGs are added to packaged resources; previous derivatives are backed up outside resources. Subsequent imports preserve recorded optimization/audit provenance from `decoded-textures.json`.

## Shared Java API

`dev.renderhud.cosmetics.catalog.CosmeticCatalog` uses Gson/JDK only. It is independent of Minecraft and UI code.

```java
CosmeticCatalog catalog = CosmeticCatalog.load(); // cached bundled catalog
List<CosmeticCatalog.Entry> everyRecord = catalog.entries();
List<CosmeticCatalog.Entry> localSets = catalog.availableEntries();
CosmeticCatalog.Entry earmuffs = catalog.entry(5650).orElseThrow();
JsonObject originalMetadata = earmuffs.metadata(); // detached, no ownership flags
JsonObject includingAvailability = earmuffs.toJson();
byte[] originalModelJson = catalog.readAsset(earmuffs.resource());
CosmeticCatalog.Asset texture = catalog.asset("lunar:cosmetics/cloaks/lunarpurp.webp");
String minecraftTextureId = texture.textureResource(); // renderhud:cosmetics/decoded/...png
byte[] png = catalog.readTexture(texture.id());
```

- `entry(int)` returns `Optional<Entry>`.
- `asset(String)` returns the matching immutable asset record or `null`.
- `lunar:` references automatically fall back to their real `lunar-jit:` cached copy; model JSON references need not be rewritten.
- `readAsset` returns original bytes and checks length/SHA-256; `readTexture` returns/checks the decoded PNG when available.
- `openAsset` and `openTexture` provide streams without hashing, for trusted packaged resources.
- `Asset.textureResource()` returns a Minecraft-compatible PNG identifier, or `null` when no PNG is available.
- `Entry.slots()` retains source compatibility slots. `Entry.available()` is an asset completeness flag, **not ownership**.
- `snapshot()`, `summary()`, `emotes()`, `Entry.metadata()` and `Entry.toJson()` return detached JSON copies.

## Verification

```powershell
node --test fabric-mod/tools/cosmetics/import-cosmetics.test.cjs
node --test fabric-mod/tools/cosmetics/png-lossless.test.cjs
node fabric-mod/tools/cosmetics/import-cosmetics.cjs --verify
```

`src/test/java/dev/renderhud/cosmetics/catalog/CosmeticCatalogCheck.java` is a standalone Java check, requiring only the compiled catalog class, Gson and the resource directory. No Minecraft process or network access is required.
