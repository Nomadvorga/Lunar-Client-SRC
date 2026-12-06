# Minimap: portable batch03 recovery

This module implements the recovered map sampler, worker orchestration, region codec, HUD and full-view logic in Java 17. Rendering produces typed native commands and explicit vertices; deterministic tests use recording services. This is a portable recovery, not an installed client modification or evidence of runtime or pixel parity.

## Authority and recovered behavior

The original JAR SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. The captured inventory marks the original owner `VERIFIED`; that describes the research owner's provenance, not a runtime certification of these new classes. `evidence/named-index.json` maps named owners to original owners, class hashes, original javap dump names and dump hashes. `evidence/gui-index.json` adds the widget/font/native rendering closure with its source and dump hashes. Original dumps were produced with JDK17 `javap -p -c -s`; no original class was executed.

All named-source paths below are relative to `evidence/source/com/moonsworth/lunar/client/`. Original bytecode is the authority when a decompiler expression is ambiguous.

| Portable code | Captured owner and methods |
| --- | --- |
| `Minimap` defaults, lifecycle, time, zoom and HUD | `p_62/p_09/p_15/Minimap.java.txt`: constructor, `m_14963`, `m_15446`–`m_15459`, inner `C_03080.m_15191`; `original-32.javap.txt` via the named index |
| `MapEngine` | `p_62/p_09/p_15/C_03082.java.txt`: `setup`, `clear`, `reset`, `m_15506`–`m_15517`; `original-37.javap.txt` |
| `MapSampler` and tile colors | `p_62/p_09/p_15/p_66/C_03096.java.txt`: `m_15567`–`m_15572`; `C_03097.java.txt`: `m_15575`–`m_15580`; adjacent `C_03098` column holder |
| `RegionCodec` | `p_62/p_09/p_15/C_03095.java.txt`: `m_15560`–`m_15565`; `original-50.javap.txt` |
| `MapMarkers` | `p_62/p_09/p_15/p_10/C_03083`, `C_03087`, nested `p_10/p_66/C_03088`–`C_03090`, and `p_10/p_10/C_03084`–`C_03086`: provider filtering, projection, ordering, icon and tooltip drawing |
| `FullView` | `p_13/p_87/C_02142.java.txt`: `m_09233`, `m_09234`, `m_10079`–`m_10085`, `close`, input callbacks; `C_02143.java.txt`: constructor, `init`, `m_09127`, `m_09130`, empty `close`; `original-19` and `original-21` dumps |
| `FullViewWidgets` and `MapGuiGeometry` | `p_13/p_45/p_66/C_02050`, `C_02066`, `C_02084`, `C_02087`; `p_13/p_45/p_10/C_02030`, `C_02036`, `C_02038`; `C_02028.m_09233/m_09208`; `C_02046.m_09546/m_09565/m_09634` |
| `MapDrawing`, `MapMask` | `p_13/p_45/C_02046` primitive helper paths, `util/C_04798` trigonometric table, `util/p_60/C_04841.m_26303`–`m_26306`; native bridge closure in `gui-index.json` |

The implementation retains the 16×16 tile layout, shade/channel version gates, nether surface search, fluid blending, zlib 256-int records, signed local record coordinates, legacy storage fallback, incremental decode commits, worker/display handoff, texture allocation and upload order, mask UVs, square/circle HUDs, footer fitting, compass/player/entity/waypoint/provider ordering, full-view shell, controls, menu geometry, hover colors, pan/zoom, waypoint dragging and callbacks.

The literal crosshair operands, empty key-triggered close, first-chunk-only region membership, outgoing relative chunk lookup and chunk-key removal from loaded-region keys are retained. See `AUDIT.md` for evidence and failure behavior. The 125 ms widget color transitions and source float-division cosine table are local logic, not host UI callbacks.

## Integration contract

- Supply `MapSampler.World/Chunk/Block` for native terrain, heightmaps, block map colors and dimensions. No world or chunk is fetched by this module itself.
- Supply `MapEngine.CacheFactory` backed by the host's Guava engine. The constructor passes `8192L`, `5L`, `TimeUnit.MINUTES`; the adapter must retain Guava's monotonic ticker, access expiry and cache operations. The deterministic test cache is not a production substitute.
- Supply `MapEngine.Worker` or explicitly own a `SingleWorker`. Clear/reset retain the worker; callers must close a `SingleWorker` when its lifetime ends. Worker callbacks and render-thread `flush` must follow the recovered dispatch order. Tests establish deterministic scheduling, not race freedom in the original client.
- Implement `MapEngine.Textures`, `MapMask.Targets` and every `MapDrawing.Canvas` operation with the demonstrated texture, framebuffer, matrix, pipeline, state, text/component and batch primitives. Pipeline/state identifiers intentionally retain their source names. Supply version predicates, native distance callbacks, entity identities/skins and the external waypoint/provider data used by `Minimap.Frame`.
- `RegionCodec.Storage` supplies only `exists`, `mkdirs` and `open`; `Handle` supplies the exact `RandomAccessFile` length/seek/truncate/read/write/close primitives. The codec owns directory/existence checks, `"rw"` mode on both paths, truncation before scanning, per-record writes, the final count seek/write, incremental read commits and try-with-resources exception suppression. A failed operation retains any bytes/cursor changes already applied; there is no rollback or whole-region write callback. `FileStorage` is a thin JDK implementation, and `FileStorage.forProfile(profileDirectory)` locally resolves the `minimap` child. Construction performs no I/O; `MapEngine.openStorage` assigns the root before calling `mkdirs("")`, whose boolean result is ignored. Select a scratch root for tests and an explicitly provided profile directory for integration.
- Wire recovered module events to owner methods. For full-view drawing call `renderShell`, then `renderControls` in the native child phase; pass the native GUI grid to `initialize(..., guiGrid)`. Dispatch context-menu consumption and button callbacks before map pointer input. The shell does not create a native screen.
- Supply `FullView.GuiFonts` using the exact source font identities; `GuiFonts.draw` returns the native endpoint. `FullView.Actions` carries typed waypoint operations. `persistWaypoints` must call the external stores in source order (`m_13190`, then `m_13626`). The separately owned Crosshair renderer is required only when its enabled branch is selected.
- Translation, animated HUD colors and original settings/event/profile frameworks remain external. `save/load` is an explicit portable map transport and is not the original option JSON schema or option UI.

`RESOURCE-REQUEST.json` lists exact bundled mob/icon/font paths, sizes and SHA-256 requests. Original assets are not copied into the portable JAR or archive. The fallback also references `minecraft:textures/gui/icons.png`, which is a game asset rather than a Lunar JAR resource. Font measurements, rasterization, framebuffer allocation and resource resolution require real adapters. No native rendering or visual equivalence claim is made.

`LongPositions` reproduces the statically inspected fastutil 8.5.15 bucket traversal. `evidence/dependency.json` records the local dependency and its hash; the original distribution's unbundled fastutil version is unproven. A host with a different implementation may traverse differently. No dependency JAR is required to compile or test this module.

## Verification and source export

From this module directory in PowerShell 7:

```powershell
& ./Verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' -ExportSource
```

The script compiles shared API/core/render plus only this module with `--release 17`, an empty external classpath/sourcepath and no implicit sources. It runs `MinimapTest` and `SharedHudTest`, scans the JAR with `jdeps`, and writes durable logs and a receipt to `verification/runs/<id>/` and `verification/latest.json`. Build products stay under this module's `build/standalone/<id>/`.

`-ExportSource` creates `minimap-source.zip` containing module source/tests/docs/evidence and `_shared` source snapshots. It extracts the archive into the owned build directory, verifies every `SOURCE-MANIFEST.json` entry, and invokes the extracted script with `-RequireBundledShared`. That compile cannot fall back to repository shared sources. The original JAR, research tree and dependency JAR are never on either compile or runtime classpath. The extracted and repository standalone JAR hashes must match; JAR entry times are fixed for that comparison. Extracted receipts and logs are copied outside `build/` into the parent durable run receipt directory.

Tests cover settings, sampling/color operands, worker/texture order, cache policy requests, lifecycle, mask and primitive vertices, markers, HUD geometry, pending pan, signed-coordinate quirks, waypoint operations, shell/menu/button geometry, hover timing and required-service failures. `RegionStorageTest`, invoked by `MinimapTest`, injects failures at every transferred byte of a two-record save/read, tests failures before/after primitive mutations, checks partial headers/records/cursors and close suppression, and verifies manager sequencing and retained state. A JDK `RandomAccessFile` round trip and truncation/EOF check uses a temporary directory inside this module's private build output, then removes its scratch files. No evidence classes, original client libraries, game/native backend or real user configuration is executed or changed. `evidence/STORAGE-CONTROL-FLOW.md` maps these tests and operations to bytecode offsets.

The storage sequence and primitive adapter are recovered locally. Compression uses the JDK's supplied deflater/inflater and the original nested stream-close order, including explicit writer closes; like the source, it does not add explicit `Deflater.end`/`Inflater.end` calls. Compression bytes across different JDK/zlib versions, filesystem hole contents, actual OS failure timing and crash durability are properties of those engines; the codec adds no normalization, transaction, retry, `sync` or fsync operation.

`verification/batch03-final.json` records the final exact-three build and cross-module integrity checks. `evidence/final-integrity.json` is the durable static recheck; the earlier `provenance.json` describes the initial capture and intentionally does not count later GUI/dependency additions.
