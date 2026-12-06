# Waypoints

Portable Java 17 implementation of inventory owner
`com/moonsworth/lunar/client/p_62/p_09/p_06/Waypoints` (`WAYPOINTS`).
The owner source is historically `VERIFIED`. Helper ledger statuses, including
`MISMATCH` for `Waypoint2`, `WaypointGroup`, `C_02902`, `C_03039`, `C_02784`,
`C_02771`, and UI/JSON helpers, remain unchanged in `evidence/provenance.txt`.
Their original disassemblies are retained; compilation of this port does not
promote any ledger status. Original JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

## Implemented behavior

`Waypoints` ports `m_15105..20`: defaults and bounds, add/toggle key policy,
death throttling and oldest-death trimming, render filtering and distance cache,
world-event label-cache reset, labels, first-character icons, beams, rings and
highlighted blocks. Rendering emits ordered native primitive commands through
`Backend`; it does not silently select a substitute renderer. Projection ports
`C_04818.m_26194..95`; JOML matrix transforms and captured camera/matrices remain
inputs. `DisplayScale` ports `C_04817`, including Unicode/version/custom scale
branches. Animated colors use shared `ChromaColor` with the supplied source clock.

The cone has 60 vertices and the ring 312; the block has 48 fill vertices and
12 directed outline edges. Float-before-camera-subtraction, the 8,192-entry trig
table, beam clamp order, label rounding, border rectangle order and asymmetric
bordered Y rounding are retained. Source asymmetries are intentional: label
eligibility uses the member's `showText`, group visibility is not a separate
`shouldRender` condition, and the transient toggle does not gate block highlights.
An empty label with icons enabled can still fail at `charAt(0)`. The death handler
has no death-option check of its own; the source bus supplies module enablement.

`WaypointManager` ports `C_02902.m_13610..36`: dimension/server/world identity
policy, duplicate rejection, identity removal and forced-item handling, groups,
nested server/world/name persistence, partial decode retention, save suppression,
error reporting, UI publication, coordinate regex matching and local chat-command
policy. `C_02857.m_13018()` defaults false, so normal saves produce fresh JSON.
Stages 0 and 13 of the manager migration are implemented; the exact five color
aliases come from bundled `assets/conversion/V0toV1/options.json`. No invented
default dimension or legacy flat/data-list conversion is added. The two
server-waypoint send methods have empty original bytecode; no packet is fabricated.

`WaypointImporters` ports `C_03039..48` in original order: Badlion, JourneyMap,
VoxelMap, Xaero, Skytils, Coleweight. Discovery, parsing and failure policy are
local algorithms over injected filesystem fixtures. Xaero accepts `dim%` folders
with the original signed-number regex. Skytils retains the source path-concatenation
defect and encoded-prefix requirement. Builder/group defaults share one render
config, so importers may mutate previously imported defaults. Compressed Badlion
retains signed-offset integer decoding, string/bitset initialization, and the
explicit unfinished-format diagnostic followed by an empty result.

## Integration and evidence

See [NATIVE-BOUNDARIES.md](NATIVE-BOUNDARIES.md) for exact primitive targets,
missing version bodies and coordinator ownership. `evidence/members.tsv` gives
mapped and original method names/descriptors; `evidence/mapping.tiny` preserves
the original mapping blocks. `reference/source/`, `evidence/*.javap.txt`,
`consumers.tsv`, `provenance.txt` and `SHA256SUMS.txt` retain the source/static
classfile/ledger/hash closure (60 classes; census of 17,432 original classfiles).
`RESOURCE-REQUEST.txt` lists exact bundled paths/hashes; no shared resources are
copied by this module. Adventure owns actual component-tree traversal; portable
chat policy supplies per-node click ranges/commands, not a guessed component engine.

## Offline verification

From this directory:

```powershell
pwsh -File ./evidence/VerifyPortable.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

The script builds only `waypoints`, `worldedit-cui`, `item-customizer` with
`--release 17` and a private `waypoints/build/verification` output root. It then
creates/extracts a source-only archive, repeats all four suites from the module
directories with an empty external classpath, compares compiled class bytes,
and compiles/tests each module independently. No original/research path is needed
for those tests. Evidence reproduction is separate and static:

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/java.exe' ./evidence/CaptureBatch03.java 'D:/Lunar-Client-SRC-deobf-work-20261202' ../.. '../../../lunar-original.jar' 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe'
pwsh -File ./evidence/GenerateStaticTables.ps1
pwsh -File ./evidence/BuildBoundaryCatalog.ps1
```

Only the new collector/JDK tools execute; reference classes are never loaded.
Durable [verification](evidence/VERIFICATION.txt), [build receipt](evidence/BUILD-RECEIPT.json),
[test output](evidence/TEST-OUTPUT.txt), and [content manifest](evidence/CONTENT-MANIFEST.json)
are outside `build/`. Recorded commands and deterministic geometry tests establish
portable behavior, not client runtime compatibility or pixel parity.
