# Block Outline

Java 17 portable implementation of source ID `BLOCK_OUTLINE` (`super(false)`).
The entry point is [BlockOutline.java](src/main/java/dev/lunarmodules/modules/blockoutline/BlockOutline.java),
with [settings](src/main/java/dev/lunarmodules/modules/blockoutline/BlockOutlineSettings.java),
[geometry](src/main/java/dev/lunarmodules/modules/blockoutline/BlockOutlineGeometry.java), and
[typed integration interfaces](src/main/java/dev/lunarmodules/modules/blockoutline/BlockOutlineBoundary.java).
It depends only on the standard JDK and shared `ChromaColor`/`HudColor`.

## Source and bytecode

The exact original class is
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
It maps to `com/moonsworth/lunar/client/p_62/p_09/p_23/BlockOutline`.
The inventory's source SHA-256 is
`656875d561266d83dbba8b0e38ae1a8db98c3b34d5d9b02e781bdf5119004a73`.
Its existing `VERIFIED` source status is preserved; this is not a native-runtime parity rating.

| Recovered path | Local evidence | Portable implementation |
| --- | --- | --- |
| Constructor, ID, defaults, priority-100 registrations; `m_16001` cadence | [owner source](evidence/source/BlockOutline.java), [original javap](evidence/bytecode/BlockOutline.java.javap.txt) | `settings`, `attach`, `onTraversalEvent` |
| `m_16002` cancellation, foliage guard, overlay-before-outline | [owner source](evidence/source/BlockOutline.java), [utility](evidence/source/C_04834.java), [OverlayMod](evidence/source/OverlayMod.java) | `onSelection`, portable `enabled && hideFoliage` predicate |
| `m_16003` through `m_16007`: static/rainbow/blend/destination blend | [owner](evidence/source/BlockOutline.java), [clamped lerp](evidence/source/C_04725.java), [color sampling](evidence/source/C_02748.java) | `colors`, pass state sequence |
| `m_16008/09`: legacy/modern, accurate/bounds paths | [owner](evidence/source/BlockOutline.java), [event types](evidence/source/C_04585.java) | `pass`, `renderModernOverlay` |
| `m_16027` through `m_16036`: all edge/quad vertices, normals, offsets, radial gradient | [helper source](evidence/source/C_03147.java), [original javap](evidence/bytecode/C_03147.java.javap.txt), [24-vertex fixture](evidence/fixtures/overlay-selectors.csv) | `BlockOutlineGeometry` |
| `m_16037`: neighbor shape, camera subtraction, native shape join | [helper](evidence/source/C_03147.java), [voxel API](evidence/source/C_00173.java) | `multiBlock` |
| Pipeline recipes, layering, blend, shader/snippet inheritance | [C_00371](evidence/source/C_00371.java), [C_00372](evidence/source/C_00372.java), [builder](evidence/source/C_00369.java), [render-type builder](evidence/source/C_00357.java), [blend operands](evidence/source/C_00285.java) | `Pipeline.recipe`, `Snippet.recoveredFallback` |
| Legacy buffer/state; modern buffer transform/quantization | [C_00329](evidence/source/C_00329.java), [C_00335](evidence/source/C_00335.java), [C_00336](evidence/source/C_00336.java), [state delegate](evidence/source/C_00348.java) | legacy command sequence; distinct overlay and event matrix endpoints |
| UI callbacks/visibility and old config migration | [owner](evidence/source/BlockOutline.java), [C_02779](evidence/source/C_02779.java), [alpha utility](evidence/source/C_04929.java) | settings callbacks/visibility and `migrateLegacyOverlayValue` |

[owners.json](evidence/owners.json) records copied source hashes and original class hashes;
[provenance.json](evidence/provenance.json) records original JAR, mapping, and ledger hashes.
Every captured class has local `.mapping.txt`, `.ledger.txt`, and original `javap -p -c -s`
evidence. [The inventory row](evidence/inventory-row.csv) is copied without changing root inventory.
[capture.ps1](evidence/capture.ps1) is an optional static recapture tool requiring the research inputs;
compilation and tests do not invoke it or use those paths.

## Settings and lifecycle

All source option keys are preserved. Both main modes start `STATIC`.

| Key(s) | Default/range |
| --- | --- |
| `enabled`, `blockOutline`, `blockOverlay` | false, true, false |
| `blockOutlineWidth` | `2f`, clamped `1f..10f`, no decimal rounding |
| `blockOutlineColor`, `blockOutlineColorEnd` | `0x66000000` (AWT black, alpha .4) |
| `blockOverlayColor`, `blockOverlayColorEnd` | `0x1a000000` (AWT black, alpha .1) |
| `blockOutlineInterpolateAlpha`, `blockOverlayInterpolateAlpha` | false |
| `blockOutlineAccurate`, `blockOverlayAccurate` | true |
| `blockOutlineTraversal`, `blockOverlayTraversal` | false |
| `blockOutlineTraversalSpeed`, `blockOverlayTraversalSpeed` | independent `1f`, clamped `.15f..5f` |
| `blockOutlineSide`, `blockOutlineShowHiddenFoliage`, `blockOutlineMultiBlock`, `showInSpectator` | false, true, true, false |
| Each color's `chroma`, `chromaSpeed`, `chromaType` | false, `40` (`1..100`), `WAVE` |

Outline modes are `STATIC`, `RAINBOW`, `BLEND`; overlay also has `INVERTED`, `DARKEN`.
Their original IDs are `outlineModeStatic`, `outlineModeRainbow`, `outlineModeBlend`,
`outlineModeInverted`, `outlineModeDarken`, including the overlay's `outline` prefix.
Selecting RAINBOW sets the primary color's chroma flag; leaving it does not clear the flag.
UI visibility helpers retain the source predicates. These are not runtime drawing gates.

`save/load/reset` use a portable `Properties` transport with exact option keys and dotted
color-child keys. Load updates present values, and numeric setters use boxed-Float
comparison semantics (including NaN clamping high). This is not a Gson/UI-config importer;
the adapter owns that transport and any unquantized picker editing state. For the old
`C_02779` migration only, `migrateLegacyOverlayValue` multiplies the packed alpha by `.25f`
and truncates; apply it once when the external migration framework selects that version.

The module retains the two traversal counters across option loads and disable/enable.
`onTraversalEvent` runs once per delivered `C_04508`, increments each counter, and resets
at `>= 60f*itsSpeed`. No guessed wall-clock cadence is substituted. Partial ticks are
queried only when blend traversal or unequal-alpha interpolation needs them. The folded
fraction and clamped lerp retain source operand order. Color channel accessors each sample
independently; use a deterministic, source-equivalent nanosecond provider and scaled resolution.
Replay timing belongs to that provider. The owner has no preview or replay branch.

`attach` returns no implicit game installation: the required installer binds selection and
traversal hooks at priority 100 and returns one closeable registration. Duplicate attachment
fails; `close` closes the registration once. The host must retain the source framework's
effective event-subscription gates (including server/parent policy), documented in captured
[C_04291](evidence/source/C_04291.java). Public entry points also guard `settings.enabled`.

## Rendering and required integration

The source version index `<=5` selects the legacy AABB event; `>=6` selects the shape/pose
event. Supply those exact indexes/types. Unknown named version predicates in pipeline
construction are explicit boolean inputs; no Minecraft release labels were inferred.

The module emits the 12 ordered box edges or four selected-side edges, preserves the
second mouse-hit lookup in the bounds helper, and filters native voxel edges by exact
endpoint-plane equality. Axis exclusion maps DOWN/UP to FORWARD, NORTH/SOUTH to NONE,
and WEST/EAST to BACKWARD. Modern accurate outlines compute endpoint differences in
double, cast to float, multiply/add in float, take square root, and divide in float.
Position and normal matrices passed to line vertices are those of the selection event.
Zero-length edges retain NaNs rather than inventing a normal.

Overlays emit the recovered 24 ordered vertices or four face vertices. Full boxes expand
by double `5e-4` before float conversion; selected faces convert first, then offset by
float `5e-4f`. Simple box gradients select R/alpha by X, G by Y, and B by Z. Accurate
multi-AABB gradients use distance from whole-shape minimum divided by whole diagonal;
this ratio is not clamped. SOUTH starts at min-X in both ordinary and radial paths,
confirmed by original bytecode `m_16033` offsets 1230/1243 and saved source.
Modern overlay matrices come from the renderer context for each vertex, independently
of the selection event. Modern colors truncate `channel*255f` to int, including original
`255f` inverted/darken operands producing `65025` before the native sink. Legacy overlay
finish orders setup/draw/clear; modern BATCHED finish does not flush the buffer.

Modern accurate gradient outlines preserve the source early return after `end()`:
`CONTEXT_01253` is skipped, while the outer FLAT shade call still occurs. Static and bounds
outlines call both context state methods. There is no added try/finally state restoration;
the observable source sequence is retained. Inverted/darken passes retain explicit blend
operands and `CONTEXT_01245/01247`. Native IDs remain named by method, not guessed GL state.

The following services are required and have no no-op or visual fallback:

- Native voxel `bounds`, `toAabbs`, `forAllEdges`, `forAllAxisEdgesExclude`, `move`, and
  `join` at `C_00173`, plus world/block multi-block direction and camera position. The
  portable module computes neighbor coordinates and camera subtraction; native join
  topology and callback edge order remain the version implementation's responsibility.
- Native matrix and buffer sinks. `C_00388.m_01389` reaches
  `C_00471.C_00473.m_01659(context,width,false)`. The modern bounds primitive
  `C_00337.m_01177` and default-color `m_01174` are separate from per-vertex `m_01180`.
  Bounds drawing requires `ModernSegmentLines`; missing support throws explicitly.
- Native state targets: `CONTEXT_01245 -> C_00471.m_01603`, `01247 -> m_01604`,
  `01252 -> m_01610`, `01253 -> m_01611`, and legacy `m_01600/01601/01602/01639`.
  [The static scan](evidence/closure-scan.json) inspected 17,432 class headers and found
  zero concrete implementations of `C_00471` or its `C_00473` subinterface in this JAR.
  [Nested API bytecode](evidence/bytecode/C_00471$C_00473.javap.txt) identifies the exact target.
- External `org.joml.Vector3d.length()` and `org.joml.Math.fma(DDD)D`. There are zero
  `org/joml/` entries in the JAR. Accurate radial drawing requires explicit
  `JomlPrimitives`; float channel subtraction, widening, division, and narrowing remain
  portable. `JdkMath.SEPARATE/FUSED` are deterministic fixture policies, not an assertion
  about the absent JOML runtime. The adapter must establish its actual arithmetic.
- Overlay render types and pipelines from `Pipeline.recipe`. All use POSITION_COLOR,
  QUADS, LEQUAL depth, depth write false, VIEW_OFFSET_Z_LAYERING, buffer size 256,
  and the source three false flags. Generic blend uses SRC_ALPHA/ONE_MINUS_SRC_ALPHA
  for color and alpha; inverted uses DST_COLOR/ONE_MINUS_DST_COLOR; darken reverses them.
  Preserve inherited defaults represented by null booleans. On versions defining vanilla
  snippets, supply native `f_00789`; otherwise `Snippet.recoveredFallback` retains shaders
  and ModelViewMat/ProjMat/ColorModulator uniforms. `core/rendertype_gui_overlay` is a
  pipeline **location**, not a shader override. Native snippet sampler/define entries,
  color masks, polygon mode, and both `m_01334` operands are retained when inherited;
  the recovered fallback leaves those fields unset/zero as in the source builder.

The owner only exposes raw `showInSpectator`; its absent game-side consumer must apply
the appropriate selection-event gate. No spectator, preview, or camera logic was guessed.
Static scans cannot resolve reflection, generated classes, or external native consumers.

## Verification and coordinator requests

[BlockOutlineTest](src/test/java/dev/lunarmodules/modules/blockoutline/BlockOutlineTest.java)
has deterministic checks for defaults/persistence/callbacks, traversal boundaries and speed
changes, per-channel sampling, all edge branches, full 24-vertex fixture, every face,
offset cast order, normals/NaNs, radial policies, both version paths, foliage and multiblock,
pipeline/uniform operands, real state order, early returns, cleanup, and missing services.
Original reference classes are read as text/data only and never compiled or executed.

Run only the assigned three with the shared offline builder, from repository root:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('block-outline','hit-color','hurt-cam') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/block-outline/build/verification"
```

[verify-portability.ps1](evidence/verify-portability.ps1) separately compiles each module
with only its needed shared color sources, runs it from its module directory, creates a
source ZIP excluding all `build/` directories, extracts it, and repeats compilation/tests
from the extracted module directories. It writes only the three owned module directories.
See durable [build receipt](verification/build-result.json), [test log](verification/test.log),
and [portability receipt](verification/portability.json). Generated artifacts are historical
paths inside these receipts; generated build/JAR files are not source-document hyperlinks.

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) lists two optional menu icons and SHA-256
hashes; neither was listed in the coordinator's captured batch-02 receipt when checked.
There is no module world texture to substitute. No shared API change is requested.
The coordinator owns game hook installation, external native services, menu icon capture,
and runtime validation. Passing portable tests establishes command/arithmetic coverage,
not Minecraft runtime or pixel parity.
