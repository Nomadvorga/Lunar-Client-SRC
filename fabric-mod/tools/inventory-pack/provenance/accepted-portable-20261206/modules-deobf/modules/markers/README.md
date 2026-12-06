# Markers — batch03 portable implementation

Java 17 / JDK only. The recovered target selection, mapping closure, marker
manager, sharing policy, label construction, animation and drawing commands are
implemented in `src/main/java/dev/lunarmodules/modules/markers/`. Native game,
font, GPU, component and transport implementations remain required adapters.
Compilation and recorded commands do not establish client or pixel parity.

## Authority and local evidence

Original mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_57/Markers`.
The [inventory extract](evidence/inventory.csv) records registration constructor
offset `920`, source SHA-256
`9a772b130038e42a0558c73f75f3d9baa69eabeec0cbe0f8bffeb022aa65d94f`
and historical original-unit status `VERIFIED`; this status is not changed by
the portable tests. The statically inspected original JAR SHA-256 is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

The local `evidence/` contains 71 recovered source files and static disassemblies
for 97 original classes, including nested classes. See [source hashes](evidence/source-sha256.txt),
[class hashes](evidence/original-class-hashes.json), [Tiny mappings](evidence/mapping.tiny),
[ledger](evidence/ledger.tsv), and [method/descriptor index](evidence/methods.tsv).
`javap/` filenames use mapped class names; their contents are disassemblies of
the original obfuscated classes. The index resolves both names and gives exact
original descriptors and disassembly line numbers. Evidence sources are never
compiled or executed by the verification scripts.

| Original methods / helper | Portable implementation and retained behavior |
| --- | --- |
| `Markers.<init>`, `m_16942`–`m_16947`, `m_16951` | Defaults, callbacks, cooldown, key hold/release, world clearing, middle-button removal, separate projection/overlay phases, lazy team set |
| `Markers.m_16948`–`m_16950`; `C_00148.getTextContent`; `C_00713.getTextWithoutFormattingCodes` | Sound request, rich chat component, recursion flag, flatten-then-strip plain Lunar notification |
| `C_03269.m_17092`–`m_17096` | Actual selection, age/expiry, duplicate/cap pruning, broadcast request and first-description receive policy |
| `C_04863.C_04864`, `C_04866.m_26379`, `m_26381`, `m_26383`, `m_26384`, `m_26396`, `m_26397`, `m_26401` | Endpoints, block and chunk DDA, local slab intersection, zero-volume expansion, entity selection and unloaded-chunk stop |
| `C_03235`–`C_03266`, including all `p_10/p_10` helpers | `MarkerMappings.java`: original tables, state adapters, dynamic helper ordering, version branches, NBT policy and fallback/error behavior |
| `C_03230.m_17004`–`m_17012` and nested records; `C_03271`–`C_03273` | Typed description/source/player data, lazy native lookups, JSON schema, teams and float payload construction |
| `C_03267.m_17068`–`m_17086`; `C_04818`; `C_02030`, `C_02034`, `C_02038` | Projection policy, hover/birth timers, exact marker vertices, compact/expanded labels, item/head/entity rendering and texture vertices |
| `C_02282`; `C_02167.f_05482` | `MarkerWheel.java`: `/marker_wheel`, native route options, reference-identity key release, close-before-place callback and flag metadata |

All listed owner/helper sources are under `evidence/source/` with their full
mapped package paths. `evidence/port-mappings.ps1` reproduces the mechanical
mapping helper port from those local files. `evidence/capture.ps1` is an optional
static recapture utility for the coordinator; standalone verification does not
run it or require its research/original paths.

## Settings, state and ordering

`MARKERS` defaults enabled. Volumes are `.5f`, visible duration `20` seconds
(range 5–120), scale `1f` (range .5–2), animation and text shadow enabled,
background/compact/chat/Lunar notification disabled. Owner HEAD/ALWAYS,
description ICON/HOVER, coordinates NEVER, distance HOVER; suffix is `'s Marker`.
The four ARGB marker defaults and background default are literal recovered
values in `Settings`. Both keybinds default `KEY_NONE`. Middle-click removal is
enabled. Apollo and Hypixel party sharing default true, scoreboard/color/friends
false, and the parent team-members option true.

The active sharing set starts empty and is populated by `setSharing` and
`setTeamMembers`, matching the original callback lifecycle. Bind option changes
through these methods, rather than assigning the related public fields alone.
UI hiding predicates and lowercase persisted display-mode IDs are exposed.
Common setting serialization/event registration remain coordinator integration.

Four successful placements are permitted before `size > 3` blocks placement.
Cooldown timestamps expire at `>= 5000ms`; wheel hold opens at `> 200ms`.
The manager samples the injected game/replay clock independently for expiry;
animation samples the injected wall clock, including the start-at-zero sentinel
and unclamped backwards-clock arithmetic. Marker expiry uses `>= duration`.
Notification/sound delivery precedes pruning and broadcasting; cooldown is
recorded only after successful publication. Broadcast construction occurs before
the websocket-presence gate. No transport is invoked without that gate.

Pruning retains the original same-owner squared-distance threshold
`1.8225000000000002`, prefers initialized invisible/expired entries over the
oldest entry when the list exceeds 12, then removes index zero until capped.
Receive distance is calculated using float operands against native player block
coordinates and permits squared distance `<= 1048576f`. Dimension, packet-listener
and Hypixel internal-server checks precede source-team matching. The receiver
iterates the **source** teams; a nonempty local active set is a separate gate.

The JSON field names, enum IDs, omission rules and HTML escaping are retained.
The bytecode-confirmed `C_03265` serializer condition is preserved: ordinary
nonempty state is omitted. The receiver can still decode supplied state. Player
state uses the original colon split and failure behavior; it is not repaired.
The JDK codec targets these payload schemas; it does not claim all of Gson's
lenient malformed-input or exception-message behavior. Outer protobuf encoding
and network delivery are native/external integration.

## Geometry and renderer integration

`MarkerRaycast` computes `floor(renderDistance*16*sqrt(3)/16)*16`, derives the
source ray endpoints, performs epsilon `-1e-7` DDA with Z-first ties, traverses
chunks in X/Z only and stops at the first traversed chunk with an eligible hit.
Entity boxes expand by `.2f`, or `max(.5f,.2f)` when all three dimensions are zero.
The final entity-vs-block comparison uses entity eye position. Boats/minecarts,
dropped items, players, special/lava blocks and source-version block exclusions
retain separate paths. The marker block builder leaves `C_04864.f_16064` null,
so `C_04866`'s optional symmetric-cell probes are **not** enabled on this path.

Call `updateProjection` in original `C_04371` phase, then `render` in overlay
`C_04370` phase. Native dispatcher/replay gates and consistent frame snapshots
are caller responsibilities. Projection retains camera subtraction, float cast,
model then projection transforms, perspective divide and `w <= 0` rejection.
Negative projected X/Y are allowed; only X/Y beyond the scaled viewport maxima
are rejected. Version `<=5` adds render-view eye height. Solidity is cached once
at floors `(x,y+.5,z)`.

Screen placement uses `round(screen*factor)/factor`, inverse native GUI scale,
then `(scale+.05f)*(1+hoverEase*.25f)-distance/325f`, divided by factor and
multiplied by two. Hover requires age `>1000ms` and strict bounds
`5/nativeGuiScale`. Marker radius is `3`; danger preserves its `1.5f` radius and
sqrt(3) apex. Info/interest glyph offsets, rotated squares, all nested transforms,
label row spacing, background vertices, alpha interpolation, font widths and
native text endpoints remain explicit commands. Coordinate and distance labels
truncate toward zero as recovered. Head UVs use explicit z0; mob icon quads
capture the current global texture z. The painter must implement the numbered
native states and the exact pipeline/BATCHED calls, not reinterpret the geometry.

## Required native integrations and assets

See [native boundaries](NATIVE-BOUNDARIES.md) for targets, descriptors, failure
semantics and caller obligations. The main remaining integrations are native
world/block clipping and entity snapshots; registry/NBT/item models; native
floor/fraction/vector equality; JOML transforms; fonts/components/skins/GPU;
team/session discovery; clocks/event registration/WebOSR; and typed sound/chat/
protobuf transport effects. Required services have no production no-op fallback.

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) lists exact original bundled
paths, sizes and SHA-256 values for all four `lunar:markers/*.png` wheel icons,
all dynamic `lunar:mobs/*.png` candidates, and the bundled
`minecraft:textures/skins/wide/steve.png` fallback. Assets are requested, not
copied into shared resources. Runtime profile skins, item models and native fonts
remain inputs. `C_03084` mob aliases and resource-presence checks are retained.

## Verification and delivery

From this module directory, with the exported `api/core/render` source siblings:

```powershell
& ./verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

The verifier builds only shared sources plus this module and its standalone main
test, uses empty sourcepath/classpath for the main compile, runs from this module
directory and rejects non-JDK dependencies. `MarkersTest` exercises mappings,
codec quirks, lifecycle/cooldown/team ordering, DDA/slab/target policy, geometry,
labels, wheel callbacks, timers, skins and missing services. Fixtures are finite
test doubles; they are not implementations of missing native algorithms.

Durable receipts: [standalone](verification/standalone.json),
[exact-three build](verification/exact-three.json),
[extracted source](verification/extracted-source.json), and
[completed delivery](verification/receipt.json). Payload hashes are in
`verification/payload-sha256.txt`. Build outputs and JAR paths in receipts are
historical generated paths and may be absent in a source export.

`verify-batch03.ps1` reproduces the exact-three private build, the three isolated
module tests, a source ZIP containing only the assigned module directories and
read-only shared source copies, hash-checked extraction, and all three tests from
the extracted directories. It writes only inside the three owned directories.
No evidence/client/native class is executed, and no dependency is downloaded.
No runtime/pixel parity, real transport or original-ledger promotion is claimed.
