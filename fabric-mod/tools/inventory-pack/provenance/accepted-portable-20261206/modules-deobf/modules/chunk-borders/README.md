# Chunk Borders

Java 17, standard JDK plus the shared `HudColor` functional interface. Public entry points are [ChunkBorders](src/main/java/dev/lunarmodules/modules/chunkborders/ChunkBorders.java), the recovered [LegacyLines](src/main/java/dev/lunarmodules/modules/chunkborders/LegacyLines.java) helper, and [ChunkBorderBackends](src/main/java/dev/lunarmodules/modules/chunkborders/ChunkBorderBackends.java) for concrete legacy/modern dispatch. ID `CHUNK_BORDERS`; constructor enablement default **false**; transient visibility default **true**.

## Authoritative evidence

The exact inventory row and unchanged ledger statuses, original owner, source/class hashes and original JAR hash are in [provenance.txt](evidence/provenance.txt). The authoritative research tree was `D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower`; no code from it was executed.

| Source owner/method | Portable behavior | Static evidence |
| --- | --- | --- |
| `p_62/p_09/p_40/ChunkBorders` constructor, `m_16551` | World event, origin and pass order | [source](reference/source/ChunkBorders.java), [original javap](evidence/ChunkBorders.javap.txt) |
| `m_16544`, `m_16545`, `m_16546` | Inner/outer corner and grid vertices | Same source/dump, [mapping](evidence/mapping.tiny) |
| `m_14963`, `m_14855`, `m_16547`, `m_16552` | Vanilla disable callback, local toggle, global F3+G listener | Same source/dump |
| `C_00424.m_01495`, `C_00373.m_01389`, `C_00388.m_01389` | Exact legacy/modern line dispatch, flag `false` | [C_00424](reference/source/C_00424.java), [C_00373](reference/source/C_00373.java), [C_00388](reference/source/C_00388.java) and matching `evidence/*.javap.txt` |
| `C_00329` constructor / `m_01174` / `m_01175` / `m_01176` / `end` | Legacy buffer formats, color/position order, width/state cleanup | [source](reference/source/C_00329.java), [javap](evidence/C_00329.javap.txt) |
| `C_00452.m_01541`, `C_00373.translate` | Legacy per-coordinate float casts | [C_00452](reference/source/C_00452.java), [javap](evidence/C_00452.javap.txt) |
| `C_02748.m_12772`–`m_12775`, `C_02697.m_09785` | Four independent color samples, clamp/round option math | [color source](reference/source/C_02748.java), [numeric source](reference/source/C_02697.java) |

[SHA256SUMS](evidence/SHA256SUMS) covers local sources, dumps, mappings, provenance and resource request. Tests hash these **local** files; research paths and original classfiles are not runtime/test dependencies. [consumers.tsv](evidence/consumers.tsv) is a static constant-pool/parent census of all **17,432** classes in the original JAR. It includes method-handle targets as method references, and does not imply that every reference executes. [CaptureEvidence.java](evidence/CaptureEvidence.java) is the research-only collector; the offline builder does not compile or execute it.

## Settings and state

| Exact key | Default | Source bounds/math |
| --- | --- | --- |
| `toggleChunkBorders` | `KEY_NONE` (bridge code 0), no modifiers | Typed keybind retains shift/control/alt |
| `grid`, `innerCorners`, `outerCorners` | `true` | Boolean |
| `gridSize` | `1.0f` | `[1,5]`, source precision operand **1** |
| `gridLineThickness`, `innerCornerThickness`, `outerCornerThickness` | `1.0f` | `[1,5]`, source precision operand **1** |
| `gridColor` | `0xffffff00` (yellow) | `HudColor` source-position samples at `0.0f` |
| `innerChunkCornerColor` | `0xff0000ff` (blue) | Same |
| `outerChunkCornerColor` | `0xffff0000` (red) | Same |

Numeric `set…` methods reproduce `Float.compare` clamp followed by `(float)Math.round(value*1)/1`, including NaN clamping. Public fields also allow an adapter to supply already resolved source/replay values; direct assignment intentionally bypasses the option setter. The positive-finite grid guard rejects values that could hang the original loop; it is an explicit portable input validation, not a replacement source branch.

`setEnabled` represents the effective enablement lifecycle callback and always writes vanilla `setRenderChunkBorder(false)` for either transition. It does not reset transient visibility. `onToggleKeybind` flips only transient visibility. The global F3+G listener is independent of module enablement: it requires DOWN, G, F3 pressed, the exact external predicate `RHIIHRCRCOIOROOIHHROHOORHIOOIH`, and an available enablement setting. It toggles that **setting's** current value, which may differ from effective module state. The caller dispatches resulting lifecycle callbacks.

The owner has no module-specific config serialization/reset override. Keep this Settings object persistent, apply the coordinator's shared option/config/replay framework using the exact keys, and do not serialize transient visibility as a new setting. `C_04277.m_16532()` defaults to true: shared replay/config/key events remain coordinator integration; there is no new local clock or inferred replay suppression. Native key registration must preserve the captured `C_02754`/`C_02706` eligibility and modifier semantics.

## World geometry and commands

`Frame.localPlayerBlockPosition` contains the exact native `C_00733.m_02093` floor results for the **local player's** X/Y/Z. Chunk lookup uses the **local player's world**; build limits use the separate **client world**. Those interfaces are deliberately separate. No render-view-entity or camera/player position substitution is made. `Frame.renderOrigin` is dispatcher **renderPos**, used both for negative translation and the split Y; it is not viewerPos. A missing dispatcher skips rendering. A missing player/world in an otherwise live callback fails rather than creating a fake chunk.

The module emits source `m_01244` → matrix push → translate by negative renderPos → **outer corners → grid → inner corners** → pop → `m_01243`. Legacy translation casts each negative double to float; modern translation retains doubles. The backend receives **absolute world vertices**, so it must apply the matrix translation exactly once.

Inner origins are `chunkX << 4`, `chunkZ << 4`. Outer loops are X-major, then Z, over the 3×3 chunk neighborhood with only the center excluded; repeated shared-edge vertices are retained. Every corner sequence is `(x,z)`, `(x+16,z)`, `(x+16,z+16)`, `(x,z+16)`. For source version **>7** and strict `minY < renderPosY < maxY`, all four lower halves precede all four upper halves. Equal build-height boundaries, outside values and NaN take the unsplit branch.

Grid step is **float** `gridSize/2.0f`, then promoted to double. Vertical offsets begin at step and are strictly `<16`; horizontal levels begin at min build height and are strictly `<max`. Each level has four source-ordered edges. Levels with `y % 16.0 == 0.0` use inner color only when inner corners are enabled; they still use **grid** line thickness. Each RGBA channel samples the color provider independently at zero and divides its byte by `255.0f`.

LegacyLines preserves initial `LINES/C_00353.f_00680` begin and query; first color sets the requested width, ends that buffer and begins `LINES/C_00353.f_00682`, overwriting the saved source capability query as the original does. These exact injected format identities are retained as `SOURCE_F00680/SOURCE_F00682`; their native layouts are not guessed ([format declarations](reference/source/C_00353.java), [original javap](evidence/C_00353.javap.txt)). Each vertex casts XYZ to float, supplies color, then ends the vertex. End sets the **requested** width again, calls `m_01601`, ends the buffer, and calls `m_01600` only when the saved query was true. The outer module finally **forces** `m_01243`; it does not restore the initial capability value. Other depth/blend/cull/light state is not invented or modified by this module API. Java try/finally also closes a started pass and balances matrices on a portable backend failure; the source only specifies normal-flow cleanup.

Use `ChunkBorderBackends.legacy(nativeCommands)` with `Frame.matrixPath=LEGACY`: it constructs LegacyLines itself, so buffer/width/query transitions remain in portable code. Its modern counterpart retains double translation and forwards the exact width/boolean to external `m_01659` bound to that native context. Both factories require a service, and a null modern line builder is an explicit failure. Tests run the geometry through both factories down to legacy native vertices and modern factory invocation.

## Native boundaries and integration request

`C_00471.m_01600/m_01601/m_01602/m_01639` are external state/width operations. Their exact IDs and ordering are preserved; no unsupported GL capability name is guessed. Modern line creation is **external** `C_00471.C_00473.m_01659(context,width,false)` ([original nested-interface javap](evidence/C_00471$C_00473.javap.txt)): geometry is fully emitted here, but the concrete buffer/render-type, shader, normal construction and GPU state of that native implementation are not in this JAR. The caller must provide a real backend; a live render with no backend fails. No native/client/original code ran, and there is no pixel-parity claim.

The only optional asset request is the feature-browser icons in [RESOURCE-REQUEST.txt](evidence/RESOURCE-REQUEST.txt), with original bundled paths and SHA-256. World rendering needs no texture. No shared sources, assets or tools need to change for compilation; coordinator supplies the actual version backend, config/replay event dispatch and optional icon capture.

## Verification

[ChunkBordersTest](src/test/java/dev/lunarmodules/modules/chunkborders/ChunkBordersTest.java) checks defaults, clamp/round behavior, all F3+G predicate combinations, enable/visibility persistence, pass toggles/order, negative origins, complete small-grid edge sequences, default counts, strict split limits/NaN, color samples, float promotion/casts, legacy buffer transitions and error cleanup. For min/max `0/16` and default settings, source-derived counts are **288** unsplit and **448** split line segments. No source-only preview/F1/replay filter was added to this world event.

Run the selected-three offline build from repository root:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('chunk-borders','hitbox','nametag') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/chunk-borders/build/verification"
```

Tests run with each module as its working directory and require only the archive-local evidence files. The durable [verification receipt](evidence/VERIFICATION.txt) records build/archive checks. Generated `build/` and JAR paths there are historical plain text, excluded from the source archive.
