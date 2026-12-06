# Shulker Preview — batch03 portable implementation

Java 17 / JDK only. `ShulkerPreview.java` implements recovered tooltip gates,
container caching/lifecycle, exact texture/header/item geometry, native command
ordering/restoration and tooltip cancellation. Game components, item models,
fonts and GPU primitives remain required native inputs.

## Authority and evidence

Owner: `com/moonsworth/lunar/client/p_62/p_09/p_68/ShulkerPreview`.
[Inventory](evidence/inventory.csv) records constructor registration offset
`410`, historical original-unit status `VERIFIED`, source SHA-256
`519f8fba16c5c686d8140e1c129d3891c7de9f53c2145f40f26c4c255325c126`.
Original JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Portable compilation does not alter that original ledger status.

`evidence/` contains 12 recovered source files and disassemblies of 16 original
classes. See [source hashes](evidence/source-sha256.txt),
[original class hashes](evidence/original-class-hashes.json),
[mapping](evidence/mapping.tiny), [ledger](evidence/ledger.tsv),
and [method/descriptor index](evidence/methods.tsv). Disassembly filenames use
mapped names; contents and indexed descriptors come from the original classes.
Evidence is not executable test input.

| Original method/helper | Portable behavior |
| --- | --- |
| `ShulkerPreview.<init>`, `m_14855` | Enabled default, two exact support tokens, tooltip priority 200, container lifecycle callback, key setting visibility |
| `m_17472` | Hovered-stack/item-block/optional-block/shulker checks, key/always gate, data-component cache and cancel-after-success |
| `m_17473`; `C_02046.m_09553/m_09552` | Tint correction, global texture-z assignment, two source UV strips, legacy quad vertices vs version-30 native blit, title branch |
| `m_17474`; `C_00424.m_01491` callbacks | Begin native item state, saved/restored renderer z, unbounded nine-column item grid, exact cleanup/blend order |
| `C_00273.f_00635`; `C_00243.bridge$items`; `C_00124.bridge$getColor`; `C_00418` | Typed native container/color/item-render boundaries with captured source and original descriptors |

Sources are under `evidence/source/` with full mapped package paths. Static
recapture/index scripts reside in the sibling Markers evidence directory;
offline compilation/tests do not require the research tree or original JAR.

## Defaults, cache and drawing

ID `SHULKER_PREVIEW`, enabled true, `alwaysPreview=false`, `previewKey=KEY_TAB`,
`coloredShulkerPreview=true`. `Settings.previewKeyHidden()` mirrors the source
UI callback when always-preview is selected. Native support is supplied as the
actual result of the constructor's two `X_00011` predicates; the tokens are
exposed in `SUPPORT_PREDICATES`, without guessed release names.

`Stack` adapters preserve native equality/hashCode for the HashMap cache. A
missing native container component caches an empty result. A present component
snapshots **list structure** while retaining the native stack references,
including null slots, matching `toArray`. `onContainerEvent` is the original
`C_04533` clear event. Do not replace it with per-frame clearing or invent a
cache expiry. The native hovered-list/component extraction remains an input.

The tooltip origin is `(event.x+8,event.y-8)`. Texture is exactly
`minecraft:textures/gui/container/shulker_box.png`, atlas 256×256. Draw strip one
at origin with UV `(0,0)..(256,74)`, strip two at y+74 with UV
`(0,160)..(256,166)`. Global texture z is assigned 400 and then **0**, rather
than restoring an arbitrary previous value. Colored black `-16777216` becomes
`-14342875`; uncolored is `-1`. The legacy four-vertex meshes and normalized UVs
are local. At version `>=30` the recovered helper uses native modern blit;
that branch is explicit and does not use the legacy global texture z.

The title matrix pass preserves native `m_01252`, translate z400 and text at
`(origin.x+8,origin.y+6)` in white with shadow. Version `>=30` uses native GUI
`m_01702` through the required optional GUI context; the older branch calls the
native font bridge. Items use native begin state, translate z400, save item
renderer z, assign 400, native `m_01498`, then each nonnull stack at
`(origin.x+8+(i%9)*18,origin.y+20+(i/9)*18-2)` with effects true. There is no
invented 27-slot clamp. Cleanup restores the saved item z, performs the native
end callback, blend SRC_ALPHA/ONE_MINUS_SRC_ALPHA, `m_01498`, then pop.
Cancellation is set only after background and item passes finish. Native
exceptions propagate; the port does not invent successful cancellation or
exception cleanup that the original lacks.

## Required native integrations and assets

[NATIVE-BOUNDARIES.md](NATIVE-BOUNDARIES.md) lists precise targets/descriptors.
Required inputs are native stack/block/container equality and data components,
support/key/tooltip lifecycle hooks, item rendering/z, matrix/GPU state, fonts,
and version-30 GUI context. The painter is required once the tooltip gates pass;
missing native services fail instead of silently drawing a substitute.

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) records that the exact shulker
texture is not present in the inspected original JAR. It must come from the
target native game resource pack; its unknown hash is left null. Native item
models/textures and font resources remain inputs. No similar texture is copied,
and no shared resource/API/tool/inventory files were edited.

## Offline verification

From this module directory, with exported shared source siblings:

```powershell
& ./verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

`ShulkerPreviewTest` checks defaults/UI/support/key/hover gates, cached list and
missing-component behavior, lifecycle clear, title, all texture UV/vertex data,
version 29/30 branches, black/white tint, item wrapping/null slots/index27,
native z restoration, matrix and blend order, cancellation and missing painter.
Standalone builds use only JDK17, shared source and this module, and run the
test in the module directory. Test doubles record commands; no native renderer
or evidence class is executed.

Durable [standalone](verification/standalone.json),
[exact-three build](verification/exact-three.json),
[extracted source](verification/extracted-source.json), and
[completed receipt](verification/receipt.json) live outside `build/`.
`verification/payload-sha256.txt` hashes the source/evidence/docs/scripts.
The sibling Markers `verify-batch03.ps1` also compiles/tests this module after
hash-checked source-archive extraction without research/original-JAR inputs.
Generated build/JAR paths in receipts are historical and may be absent in a
source export. No runtime/pixel parity, original-code execution, dependency
download, real network, commit or push is part of this verification.
