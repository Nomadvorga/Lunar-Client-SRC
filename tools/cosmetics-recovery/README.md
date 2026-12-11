# Cosmetic model recovery checks

Run from the repository root with JDK 21+ and an existing Gson 2.10+ jar (the script finds the repository's cached Gson 2.11 jar by default):

```powershell
./tools/cosmetics-recovery/Check-Models.ps1
./tools/cosmetics-recovery/Check-Models.ps1 -ActualAssets
./tools/cosmetics-recovery/Build-Evidence.ps1 -Disassemble
```

The first command compiles only the portable model package and its focused standalone check to a unique folder under the approved OpenCode temporary directory. It writes `docs/cosmetics/model-check.json` with source hashes. The second also compiles the existing catalog reader and checks every actual packaged GEO, animation JSON and OBJ resource using catalog-verified original bytes. It writes `docs/cosmetics/asset-decode-check.json` with resource IDs, hashes, counts and errors. No Gradle task, game, installation or network access is involved.

`Build-Evidence.ps1` hashes 17 decompiled sources and their corresponding original archive entries into `docs/cosmetics/source-manifest.json`. `-Disassemble` also saves four `javap -c -p` dumps under `tools/cosmetics-recovery/bytecode`. This inspects original classes without executing them. `docs/cosmetics/SOURCE-EVIDENCE.md` explains each role and the limits of the adapter; `MODEL-API.md` is the native renderer handoff.

Latest results: **109 focused assertions**, **1,256 actual GEO**, **1,253 animation JSON**, **273 OBJ**, **zero decode failures**. Successful animation decoding retains Molang/pre-post/easing/controller boundaries; it does not prove runnable animation or visual fidelity. Native integration and runtime acceptance belong to root/native rendering workers.

## All-catalog portable Gecko runtime

```powershell
./tools/cosmetics-recovery/Build-RuntimeEvidence.ps1 -Disassemble
./tools/cosmetics-recovery/Check-Models.ps1 -ActualAssets
./tools/cosmetics-recovery/Check-RuntimeCorpus.ps1
./tools/cosmetics-recovery/Scan-RuntimeHelpers.ps1
node ./tools/cosmetics-recovery/Verify-RuntimeCorpus.cjs
```

The runtime checks pass **107 independent runtime assertions** and **1,542 actual-asset assertions**. `Check-RuntimeCorpus.ps1` compiles in an isolated temporary directory and audits all **1,516** Gecko products at six requested times across explicit preview/world fixtures, including isolated probes for every declared state and a separate sampling pass over every animation asset. It writes `docs/cosmetics/RUNTIME-CORPUS-COVERAGE.json` and a source/catalog/report hash receipt. **1,255** products execute with synthetic inputs; **52** definition, **139** runtime and **70** companion simulation blocks remain explicit. The separate GUI/wide minimal-input probe passes **693** products with `Queries.preview(true, false)` alone; it does not certify input sufficiency in other contexts. See [coverage notes](../../docs/cosmetics/RUNTIME-CORPUS-COVERAGE.md), [runtime API](../../docs/cosmetics/RUNTIME-API.md) and [handoff](../../docs/cosmetics/RUNTIME-HANDOFF.md).

`Build-RuntimeEvidence.ps1` records **17 evidence groups / 51 original classes**. `Scan-RuntimeHelpers.ps1` searches all **17,432** original archive classes and **5,226** readable sources for the 19 Lunar function names found in the corpus, recording candidate hashes and the source-tree digest. The recovered native light callback remains caller-owned; the remaining 18 helpers are unsupported. Original classes are inspected without execution.

`Verify-RuntimeCorpus.cjs` independently checks raw asset bytes and report accounting, including every catalog product, raw state declaration, clip/channel sample count and expected time. It checks current source receipt hashes and writes `runtime-corpus-verification.json` plus `RUNTIME-UNSUPPORTED-PRODUCTS.json`, a smaller index of the **261** blocked IDs/reasons bound to the full report hash. This is an inventory/integrity check without a game or native rendering.

## Separate cloak-to-elytra recovery

```powershell
./tools/cosmetics-recovery/Check-Elytra.ps1 -ActualAssets
./tools/cosmetics-recovery/Build-ElytraEvidence.ps1 -Disassemble
```

`Check-Elytra.ps1` compiles only the new portable `cosmetics/elytra` package, its standalone tests and the read-only catalog accessor. It passes **293 focused assertions**, **69 actual-asset assertions** and compares all **2,478,080 output pixels** for the ten actual cosmetic 9433 frames to a test-only AWT reconstruction. Receipts are `docs/cosmetics/elytra-check.json` and `elytra-asset-check.json`. It targets Java 21 and records the actual installed execution runtime. No Gradle, game launch or installation is involved.

`Build-ElytraEvidence.ps1` records **12 evidence groups / 14 original classes**, matching archive/source hashes and reproducible disassembly hashes in `docs/cosmetics/elytra-source-manifest.json`. [ELYTRA-API.md](../../docs/cosmetics/ELYTRA-API.md) is the native upload/eligibility/frame-clock handoff; [ELYTRA-EVIDENCE.md](../../docs/cosmetics/ELYTRA-EVIDENCE.md) explains exact clear/copy coordinates, quality resizing and provenance. Pixel conversion runs without AWT; only the test reference uses Java2D.
