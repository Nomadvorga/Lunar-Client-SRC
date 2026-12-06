# Waila — batch 03 portable recovery

Java 17, JDK only. ID `WAILA`; original `super(false)` default is disabled. The
historical owner status remains **VERIFIED**. No original or native game code is
compiled or executed by the portable module or its tests.

## Source and method closure

Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_73/Waila`.
Owner source SHA-256:
`e2f740c39a1490a7cfa63f7758ec66572d997a6914107aa64257fda5136c0d7e`.
Exact original owner, constructor offset, source path and original status are in
[evidence/inventory.csv](evidence/inventory.csv) and
[evidence/ledger.tsv](evidence/ledger.tsv).

The source/helper closure is copied under [evidence/source](evidence/source),
with matching static original/mapped `javap -p -c -s` under
[evidence/javap](evidence/javap). `mapping.tiny`, `source-hashes.json`,
`original-class-hashes.json` and `original-binary.json` bind the evidence to the
same original binary. No copied reference Java is part of the portable source set.
The capture script lives at `../radio/evidence/capture.ps1` and writes only the two
assigned modules; it needs the historical local research artifacts for recapture.

| Source methods | Portable recovery |
| --- | --- |
| `Waila.<init>`, `m_17606(C_04508)V`, `m_17608(C_04582)V` | Exact options/defaults, editor/world/target branches, companion precedence, separate late always-show update, block/item/entity components and coordinates. |
| `m_17607`, `m_17609..m_17615` | Companion metadata, float break-time rounding, creative precedence, tool priority, above-block light flags, cosmetic scan/decay/cache/equality behavior, row construction and size publication. |
| `C_03325.m_15191` | Independent background/border branches, scale-only dispatcher coordinates and integer layout origin. |
| `WAILARow`, `WAILALayout`, `C_03327..C_03335` | Width/height caches, scaled row truncation, integer centering, vertical trailing gaps, rich/vanilla text, item and texture primitives, cosmetic preview offsets and tall-box normalization. |
| `C_04866.m_26386..m_26403` | Ordered Gecko/legacy/cape candidates, visibility/metadata/model/armor/Elytra filters, legacy/wings/cape transforms, broad/detail box policy, nearest/range/tie policy, companion boxes, spray intersection, normalization and IEEE slab arithmetic. |
| `C_02894.m_13546` | Portable spray translation/face rotation/offset order, with native face values as inputs. |
| `C_01874.m_08395..m_08398`, `m_08401..m_08403` | Gecko world/sneak scaling, native attachment/emote matrix insertion, handedness/flip decisions, conditional transform order, held-item matrix insertion, pet/item reflection and portable biped-to-bone synchronization in `GeckoBones`. |
| `C_01848.m_08198`, `C_01866.m_08198`, `C_02653.m_12284/6/8` | GUI preview transforms, availability gates, evaluator setup sequence, texture/model/dynamic identity selection, native texture capabilities, glint repeat, old/new render passes, native pose/GUI bind/endBatch and source cleanup order. |
| `C_01874.m_08414` and removal callback, `C_01871.C_01872.m_08225` | MiniMe cache identity and upload selection, per-skin removal/disposal, full 64/32-high pixel masks/copies and native red-blue swap. |
| `C_03326.m_17637` | Retained unused living-entity helper: deliberate double render, pose mutation/restoration, shadow gates and texture-unit restoration. The current owner never constructs this helper. |

## Preserved details

Coordinates/tool display default true; break-time/light/always-show default false.
Entities/cosmetics/sprays/companions default true. Background and text shadow are
true; background color is `0x80000000`; text white; border false with color
`0x9f000000` and thickness .5 (range .5–3). Vertical/horizontal spacing is 3
(range 1–10). All source option keys are retained as the field names in `Settings`.

The row width is `(int)(sumWidth*scale)`, while drawing starts at `(int)(x/scale)`
and updates each offset with `(int)(offset+elementWidth*scale)`. It deliberately
does not normalize those distinct operations. Horizontal children center by
integer halves. Vertical drawing starts at `y+1`; each child contributes height
plus one, including the last. Layout adds vertical spacing once and starts rows
at integer `spacing/2`. Published layout dimensions are available before anchor
placement, unlike Radio's previous-frame width.

Cosmetic scans occur at counter **10**, reset above 10, and stale cache clearing
occurs only on a decay call that starts at `<=-20`. NPC and no-target branches do
not introduce extra decay. Equality identities must represent original
`C_01848.equals` semantics, not player identity; an equal cached entry keeps the
original row/player/box. At `MC_VERSION<=25`, skin-model sneak is set between
Gecko and legacy traversal. `>=6` uses explicit component RGB sampled at original
element coordinates; actual text draw coordinates differ. Vanilla alpha clamps
to at least 4. Chroma uses actual font-returned endpoints and shadow correction.

The original Gecko GUI path pushes its transform before texture lookup and pops
only if the texture exists. The unmatched push/state on the absent-texture path
is deliberately preserved and tested, not silently repaired. Missing legacy
index reports once per entry. Legacy wings have an empty base preview branch.

## Required native and engine boundaries

| Boundary | Exact evidence and required inputs/operations |
| --- | --- |
| World, hit, entity, time/version data | `C_00318`, `C_00662`, `C_00121`, item-stack bridges, rich native components, local player creative state, Hypixel NPC classification, native vanilla object-mouse-over, companion and spray iteration order. No vanilla block/entity ray engine is invented. `Ray.fromView` retains the owner's five-unit view extension. |
| Font/components/translations | Native font metrics/draw result (`C_04834.m_26242`), original `gui.waila` and `gui.components` localization, and the baby translatable component with fallback `Baby $0`. Native rich styling is passed through `Component`, not flattened during ordinary draws. |
| Cosmetic scene and pose data | `C_04866.m_26386(C_00555,C_00675,C_00675,C_04862,BiFunction,Supplier):C_00694`; exact ordered model/evaluator snapshots, broad boxes, ordered bone/submesh boxes, native biped matrices from `C_02655.translateModern`, external emote animator bone matrices and game item matrices. The engine supplies evaluated bone geometry/poses; the portable code owns scene traversal, wrapper matrices and selection. For `Attachment.NONE`, call portable `GeckoBones.synchronize` with raw biped poses and native bone setter primitives before exposing the engine's posed box snapshots. It preserves the original rotation signs, mirrored arm offsets and nested boot lookup. Native evaluation of geometry from these bones remains required; this is not an implemented Gecko/Molang/emote engine. |
| GUI preview resources | `C_01866.m_08198(C_01880,C_00555,C_00424,FFFFI)V`, `C_01848.m_08198` and `C_02653.m_12284/6/8`: real resource/model availability; shared evaluator, profile seed, evaluator binding, animation and geometry primitives; biped-bone hidden flags; texture-image upload/player/animated capabilities; exact index/model/texture data and native mesh draws. `PreviewRenderer.Transform` carries ordered native metadata transform values and condition outcomes. Actual native mesh engines, buffers and glint shaders remain required. |
| MiniMe texture loader | `C_01871(C_00705,C_00705,C_00705,C_00450)` with FULL area; supply source skin file/native image, decoded `BufferedImage`, upload readiness, register/delete and UUID primitives. `MiniMe.loadAndCompose` implements file priority and the `MC_VERSION>=28` native-image gate/red-blue swap. Release decoded/composite images as `m_08222` does. Wire `playerRemoved(skinResource)` to the source `C_04524` player-removal callback. The original cache is shared/static; inject the same `PreviewRenderer` into Waila/other original consumers when integrating their shared state. |
| Canvas/render dispatcher | Native item renderer, named render-state methods, texture quads, gradients, matrices and version GUI-flush predicate. The shared host applies original debug/overlay/replay/phase gates and effective scale. `Input` contains opaque source version predicates explicitly; no guessed Minecraft release labels are attached. |

All required interfaces are explicit and have no production fallback/no-op
implementations. Missing cosmetic geometry fails with the original target named.
Native resources reported as absent follow the original skip/failure branches.
The native evaluator, game biped/item transforms and engine bone evaluation are
not reconstructed by using arbitrary cosmetic callbacks.

`Targeting.Transform` uses JDK float affine matrices, trigonometry and inversion.
It preserves the recovered operand/transform sequence, but does **not** establish
bit parity with JOML's property-specialized/FMA implementations. Non-affine
matrices fail explicitly. Native matrix/box/iteration inputs must match the
original version; rounding near edges can change the selected target. Native
GPU behavior, external engine internals and final pixels remain unverified.

## Resources and reproducible verification

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) contains the exact three bundled
icon paths, byte counts and SHA-256 hashes. Cosmetic/cape/skin/spray textures,
models, translated components and native game items/fonts are runtime inputs.
No guessed assets were copied into shared resources.

[verification/delivery.json](verification/delivery.json) records the joint selected
build, standalone per-module compilation/tests, extracted-source archive tests,
module working directories, JDK dependency results, source and log hashes.
The matching logs/results are durable files beside the receipt. Source/evidence
hash coverage is in `verification/source-manifest.json`. Generated `build/` paths
are plain historical text; source exports omit build output, JARs and classfiles.

From this directory:

```powershell
& ./verify-delivery.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

`WailaTest` uses deterministic snapshots and records commands for defaults, all
target families, source geometry, state/counter boundaries, missing services,
version gates, font endpoints, model/texture paths, pixel construction and native
cleanup commands. Tests do not open a game, invoke original/native engines,
contact services or establish pixel parity.
