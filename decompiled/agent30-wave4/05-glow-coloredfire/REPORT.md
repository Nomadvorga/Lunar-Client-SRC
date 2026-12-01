# Wave4 Task05 — glow / coloredfire

Status: **QUALIFIED — 6 ordinary singleton owners**.

This task stayed inside `com/lunarclient/apollo/glow` and
`com/lunarclient/apollo/coloredfire`. The module API roots under
`com/lunarclient/apollo/module/{glow,coloredfire}` were not entered: they are
outside this task's package roots and the corresponding module owners are
already present in the admission/reservation evidence.

## Selected owners

Each selected owner is a complete one-class original-JAR closure. The exact
source, original entry, emitted class, compiler receipt, hashes, and both
strict receipts are recorded in `selection.json`.

| owner | original closure | classfile result |
| --- | --- | --- |
| `com/lunarclient/apollo/glow/v1/OverrideGlowEffectMessageOrBuilder` | `OverrideGlowEffectMessageOrBuilder.class` | release-8 compile, current MATCH, historical MATCH |
| `com/lunarclient/apollo/glow/v1/ResetGlowEffectMessageOrBuilder` | `ResetGlowEffectMessageOrBuilder.class` | release-8 compile, current MATCH, historical MATCH |
| `com/lunarclient/apollo/glow/v1/ResetGlowEffectsMessageOrBuilder` | `ResetGlowEffectsMessageOrBuilder.class` | release-8 compile, current MATCH, historical MATCH |
| `com/lunarclient/apollo/coloredfire/v1/OverrideColoredFireMessageOrBuilder` | `OverrideColoredFireMessageOrBuilder.class` | release-8 compile, current MATCH, historical MATCH |
| `com/lunarclient/apollo/coloredfire/v1/ResetColoredFireMessageOrBuilder` | `ResetColoredFireMessageOrBuilder.class` | release-8 compile, current MATCH, historical MATCH |
| `com/lunarclient/apollo/coloredfire/v1/ResetColoredFiresMessageOrBuilder` | `ResetColoredFiresMessageOrBuilder.class` | release-8 compile, current MATCH, historical MATCH |

## Baseline and disjointness

- Baseline: `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json`, 359 ordinary + 346 adapted = 705 identities. Its path, byte length, and SHA-256 are pinned in `admission-check.json`.
- The refreshed reservation snapshot is `decompiled/agent45-wave2/42-reservation-refresh/attempt-02/reserved-inputs-refreshed.json`: 663 admitted identities, 9 pending proposal entries, and 524 reserved owner roots. None of the six selected exact entries or owner roots is admitted, pending, or reserved there.
- The prior Task43 reservation-owner scan records `GlowModule`, `GlowModuleImpl`, `ColoredFireModule`, and `ColoredFireModuleImpl`; these are module roots outside this task's package groups and were excluded rather than treated as protocol owners.
- No admission, shared source, verifier, dispatch, or prior worker tree was changed.

`evidence/admission-scan/scan.json` contains the independent reconciliation
receipt. It walks the complete append-only admission chain to `admissions-021`
and reconstructs all 705 admitted class identities, then checks the refreshed
pending entries and reserved owner roots. It also records hashes for 500
reservation/proposal/pending JSON snapshots found below `decompiled`, plus the
four historical module-owner rows from the earlier reservation-owner gate.
There were zero selected-entry or selected-owner hits in those checks.

## Source and compiler provenance

Sources were copied unchanged from the existing readable CFR supplier at
`decompiled/render-complete/readable`. The six release-8 compiler receipts are
under `evidence/compile-release8/`. They record the exact JDK 17.0.19
`javac.exe` hash, `--release 8`, `-proc:none`, `-implicit:none`, empty
sourcepath, read-only `lunar-original.jar` classpath, output directory, exit,
diagnostic log, and emitted class hash. The original JAR SHA-256 is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

The classpath dependency provenance is explicit in `selection.json`: only
`lunar-original.jar` was used for genuine symbol resolution; dependency
classes were not staged or counted as recovered owners. The selected
interfaces import only protobuf/common API symbols and have singleton
owner-dollar closures.

## Decompiler evidence

`evidence/vineflower/` contains bounded per-owner Vineflower invocations over
the exact original class entries, using the pinned local
`decompiled/tools/vineflower/vineflower-1.12.0.jar` (SHA-256
`1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d`). The
Vineflower output is comparison evidence only; the supplied recovery source
remains the unchanged readable CFR source recorded in `selection.json`.

## Strict gates

The combined qualified output is
`fabric-mod/build/agent30-wave4/05-glow-coloredfire/qualified-classes`.
Both verifier sources were rehashed before execution and left unchanged:

- current verifier: SHA-256
  `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`;
- historical verifier: SHA-256
  `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

`evidence/strict-release8/combined-summary.json` records both actual commands:
each selected 6, matched 6, mismatched 0, unresolved 0, exited 0, and reports
`target_classes_loaded_or_executed: false`. Per-owner strict reports and
command receipts are retained beside the combined reports.

## Rejected probes and controls

- The first release-17 compilation of the generated-message classes was
  retained under `evidence/compile/`; all six failed with the existing CFR
  renaming/bridge incompatibilities and emitted no classes. It was not repaired
  by guessed methods or stubs.
- The six release-17 `OrBuilder` probes compiled but were rejected by both
  strict gates solely because `javac --release 17` emitted class major 61 while
  the original entries are major 52. Their receipts and reports remain under
  `evidence/compile/` and `evidence/strict/`.
- `evidence/negative-control/control.json` records a deliberate classfile-major
  mutation. Both unchanged verifiers rejected it (selected 1, matched 0,
  mismatched 1, exit 1), confirming the negative control.

## Boundaries

This is six ordinary structural recoveries, not source-text identity, byte
identity of the original JAR, runtime/linkage proof, native/client execution,
or whole-client readiness. No target/client/native classes were initialized or
executed; no network, installation, service, nested agent, admission write,
shared edit, or destructive Git operation was performed. `inventory.json` is
the complete owned-root inventory for both the task root and its task-owned
build root. The final seal check is rerun after the inventory is regenerated.
