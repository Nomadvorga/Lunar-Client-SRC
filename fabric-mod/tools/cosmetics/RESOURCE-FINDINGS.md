# Cosmetic resource handoff

The resource worker's implementation is confined to `tools/cosmetics`, `dev/renderhud/cosmetics/catalog`, its standalone test namespace, and packaged `assets/renderhud/cosmetics`. No menu, renderer, Gradle or other worker files were changed.

## Final public/local inventory

- **5,860** original cosmetic records in **20** categories.
- **5,856** complete local asset sets, **4** conservatively partial, **0** metadata-only entries after public import.
- **13,773** exact original files, **609,694,527 bytes** (approximately 581 MiB).
- **1,256** GEO JSON files, **273** legacy OBJ files, **1,253** animation JSON files, **271** BOBJ model/animation files, **79** particle schemes. Base/JIT copies are preserved independently.
- **6,493** lossless PNG derivatives, retaining texture sprite atlases and the original `.mcmeta` timing/frame sizes.
- PNG derivative bytes after exact-pixel optimization: **1,127,833,524** (approximately 1.05 GiB), down from **1,532,238,770**. Largest dimensions are **2,048 wide** and **16,320 tall**. Render consumers should load selected assets on demand and retain the atlas frame metadata; loading the entire texture inventory is unnecessary.
- **184** original emote definitions, explicitly `resource-inventory-only` pending renderer support.
- Source index validation: **zero SHA-1/length mismatches**.

All five screenshot examples have actual texture/model/animation payloads: **9433 Lunar Purple**, **7249 Purple Shoes**, **5650 Earmuffs (Purple)**, **5596 Small Particles (Purple)**, **5594 Flame Hands (Purple)**.

The four partial products are **9357 Triceratops Shield**, **9344 Prehistoric Spear**, **6652 Seashell Shield**, **6644 Umbrella Shield**. Main geometry, texture and animations are present, but display JSON `textures.particle` fields refer to unindexed PNGs:

```
lunar:cosmetics/models/gek/dev/bodywear/prehistoric/triceratops_shield.png
lunar:cosmetics/models/gek/backpacks/prehistoric_spear/prehistoric_spear.png
lunar:cosmetics/models/gek/dev/bodywear/seashell_shield/seashell_shield.png
lunar:cosmetics/models/gek/dev/bodywear/umbrella_shield/umbrella_shield.png
```

## Public endpoint evidence

The original JAR JIT manager class

```
com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
```

loads `lunar:jit_index`, maps relative resource paths to their index hashes, and constructs `https://textures.lunarclientcdn.com/file/<sha1>`. Source inspection used `javap -c -p`; no original class was executed. The authorized public downloader made **13,033 HTTP 200 downloads** plus reused **612 index-matching local assets** across **13,645 indexed paths / 603,436,937 bytes**. There were no failed requests. Requests used no authentication/cookies, with redirects disabled and bounded concurrency. `public-downloads.json` records each request path/hash/URL/status/length/SHA-256/fetch time and source-index hash. Product URLs were never guessed.

The local catalog came from `.lunarclient/textures/assets/lunar/cosmetics.json`. The original JAR contains 955 assets but contributes only cosmetic icons and shaders; icons are not treated as product art. Before public expansion only eight full cosmetic sets were cached. Public resources have now been downloaded into the repository; the runtime never accesses the CDN or the installation cache.

## Shared reader API (ready)

`dev.renderhud.cosmetics.catalog.CosmeticCatalog` uses Gson and the JDK only:

```java
CosmeticCatalog catalog = CosmeticCatalog.load();
List<CosmeticCatalog.Entry> entries = catalog.entries(); // all 5860
List<CosmeticCatalog.Entry> complete = catalog.availableEntries();
CosmeticCatalog.Entry item = catalog.entry(5650).orElseThrow();
boolean localBytesComplete = item.available();
List<String> slots = item.slots();
JsonObject original = item.metadata(); // detached original data, no ownership claims
JsonObject withAvailability = item.toJson();
byte[] definition = catalog.readAsset(item.resource());
CosmeticCatalog.Asset texture = catalog.asset("lunar:cosmetics/cloaks/lunarpurp.webp");
String textureId = texture.textureResource(); // renderhud:cosmetics/decoded/assets/lunar/...png
byte[] png = catalog.readTexture(texture.id());
```

`asset(String)` returns an immutable record or `null`; `entry(int)` returns `Optional<Entry>`. `readAsset` returns exact original bytes and verifies length/SHA-256; `readTexture` returns/checks the PNG derivative. `openAsset`/`openTexture` provide unhashed streams for trusted packaged resources. `lunar:` resources resolve exact base assets, then JIT fallback. `Entry.availability().assets()` is the dependency closure; for legacy hat/bodywear families it includes actual source-indexed shared OBJ geometry. `snapshot()`, `summary()`, `emotes()` and entry JSON values are detached copies.

## Schema

`src/main/resources/assets/renderhud/cosmetics/catalog.json` is schema version 1. `sources` captures provenance; `assets` indexes relative packaged paths, kinds, sizes and hashes; `cosmetics` preserves every original public field and adds `availability: {status,primaryAsset,assets,missing}`; `emotes` preserves definitions with inventory status. Each WebP asset's optional `decodedPng` has `resourcePath`, `sha256`, `bytes`, `width`, `height`. Asset completeness does not claim ownership or implemented renderer features.

All bytes are under `assets/renderhud/cosmetics/original/assets/...`, with derivatives under `decoded/assets/...`; no extra Gradle resource rule is necessary. Reproducible commands are in [README.md](README.md).

## Validation

- `node --test tools/cosmetics/import-cosmetics.test.cjs`: **5 tests passed**, covering reference/path safety, indexed public source selection, conditional model dependencies, deterministic fixture import, source hash checks and modified-file rejection.
- `node tools/cosmetics/import-cosmetics.cjs --verify`: **passed** across every manifest-listed original and PNG derivative (byte length and SHA-256), and all catalog dependency IDs.
- The pure Java reader compiles independently with `javac --release 21` and Gson 2.11.0. Its standalone `CosmeticCatalogCheck` **passed 58,576 checks**, verifying catalog integrity/immutability, every complete set's bytes, all imported original/PNG hashes, namespace resolution and modified-file rejection.

## Texture audit follow-up

The root requested a source animation audit and a lossless PNG size reduction. [TEXTURE-ANIMATION-GUIDANCE.md](TEXTURE-ANIMATION-GUIDANCE.md) contains the native/packaging handoff; `texture-audit.json` contains the exhaustive per-container/source metadata report. All **6,493 original WebPs** were inspected and **none** contains actual encoded WebP animation. **2,386** are multi-frame sprite atlases governed by original `.mcmeta`; every atlas remains present in full. There is one nonintegral source layout, **5381 Scratch Wings (Face)** (80×160 image, 64×64 cells), preserved and documented without altering source metadata.

`png-lossless.cjs` and `optimize-textures.cjs` stage exact-pixel PNG compression outside packaged resources and preserve all resource IDs. The optimizer verifies SHA-256 of canonical RGBA8 before/after, including hidden RGB under zero alpha. Publication updates only smaller PNG byte streams, the derivative index/provenance, `SHA256SUMS`, and the catalog (last); original WebPs/metadata remain untouched. Root must pause packaging/hash readers during the short publication batch and reload a cached catalog afterward. No unlisted PNG backups are placed in resources.

The expanded Node checks pass **9 tests**. Independent FFmpeg decoding matched the original WebP, old PNG, optimized PNG and the tool's canonical pixel hash for a large `kanjigalaxy1` atlas and purple earmuffs. Final optimization byte counts and per-image proof are recorded in `png-optimization.json` after publication.

The completed optimization reduces **6,433 of 6,493 PNG files**, uses exact palettes for **3,912**, and has **zero RGBA8 pixel hash mismatches**. It saves **404,405,246 bytes (26.3931%)**. Exact originals plus PNG derivatives total **1,737,528,051 bytes** before catalog/inventory overhead. All original WebP/mcmeta bytes and all texture paths remain stable.

Publication is complete; `TEXTURE-PUBLISHING` is cleared. All **20,266** original/decoded files are listed in `SHA256SUMS`, with **zero unlisted files or duplicate inventory paths**. `TEXTURE-OPTIMIZATION-RESULT.json` records the final byte counts and hashes:

```
catalog.json                 13dbc94f32ab20f7024e349ee653be515f0e50f13d55c5401206dca4d26787cd
SHA256SUMS                   86256ce45e361f04d066f038802baaacefb698f4495c78a8352ee988d31f8159
decoded-textures.json        e98f15fed6bce93909f02f9355e57f5e6dc048d92221b6262408b28839ab12db
png-optimization.json        6a5172de3e1a3b8348fc2d2ef677205eb066f8901f69b7346c27f5e3adfba9a5
texture-audit.json           7b976678520db067612a5ebb8424514c932d28ddcb1b62083e477a6149cbdca7
```
