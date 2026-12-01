# Lunar render source recovery

This folder contains a source-recovery workspace for `lunar-original.jar`.
It is intended for authorized analysis only.

## What is included

The runnable Fabric 1.21.4 test mod is in **`fabric-mod/`**. See
`fabric-mod/README.md` for installation, F8/F9 controls, build and tests.

Original web menu/GUI recovery is in **`ui-recovery/`**. It includes preserved
local bundles, ZIP/index checks, readable JS/CSS, route/component and Java-bridge
evidence, and a network-isolated browser preview. See `ui-recovery/README.md`.
The Fabric project now integrates the preserved menu in Minecraft and has a
source-derived Java module window/FPS settings; the isolated preview itself is
not that integration. Pixel-perfect parity is still unverified.

- decompiled HUD/world render source in `decompiled/render-complete/`;
- original render assets and settings in `decompiled/render-assets/`;
- repeatable PowerShell extraction, decompilation and verification scripts;
- `RENDER-RECOVERY.md` with exact commands and fidelity limits.
- `fabric-mod/docs/deobfuscation/README.md` with whole-JAR bytecode coverage,
  all-source native traces, 89 registry-linked module candidates, 3 unmatched
  inventory IDs, and exact reproducible extraction commands;
- `fabric-mod/docs/deobfuscation/CORE-SYSTEMS.md` with reviewed common-system
  behavior and 53 descriptive aliases checked against exact JVM declarations.
- `fabric-mod/docs/deobfuscation/EVENT-RESOURCES.md` with class annotations,
  explicit event/resource bindings, static lambda implementation handles and
  25 additional JVM-verified descriptive aliases.
- `fabric-mod/docs/deobfuscation/HUD-PLACEMENT.md` with all ten common anchor
  formulas and the corrected FPS/Coordinates render transform, plus
  `fabric-mod/docs/deobfuscation/HUD-EVENT-FLOWS.md` with seven reviewed static
  Class/callback bindings. Module-wide source offsets remain evidence candidates,
  not a claim that all module HUDs are implemented.
- `fabric-mod/docs/deobfuscation/HUD-SCALE.md` with recovered scale/grid branches,
  high-DPI/settings callback evidence and limited Fabric resolution/cache/grid wiring;
- `fabric-mod/docs/deobfuscation/HUD-EDITOR.md` with the original input/drag/snap/
  reanchor/save route, not a runtime editor port;
- `fabric-mod/docs/deobfuscation/HUD-MODULE-OFFSETS.md` with F3 Display, Direction
  HUD and Armor Status geometry/default/load contracts, not implemented modules.

The full behavioral deobfuscation of every module/system is **not complete**.
Indexes and constructor links do not certify runtime dispatch or activation;
all 48 readable sources with syntax errors retain explicit diagnostics.

## Quick verification

```powershell
pwsh -File .\verify-render-recovery.ps1
```

## Source repair and round-trip checks

Reviewed fixes are maintained separately in `decompiled/recovered-overlay/`,
with per-file hashes, bytecode evidence and limitations in
`decompiled/recovered-overlay-evidence/`. The original decompiler output is
preserved. Materialize and independently parse the combined source tree from
`fabric-mod/`:

```powershell
java -Xmx1500m tools/deobfuscation/SourceRecovery.java `
  --source-root ../decompiled/render-complete/readable `
  --overlay-root ../decompiled/recovered-overlay `
  --evidence-dir ../decompiled/recovered-overlay-evidence `
  --output ../decompiled/recovered
```

The resulting `decompiled/recovered/sources/` is accompanied by exact before/after
diagnostics and a SHA-256 source manifest. Syntax and provenance checks do not
certify compilation or behavioral equivalence. See
`fabric-mod/tools/deobfuscation/SOURCE-RECOVERY.md` for schema and safety checks.

Original-name recompilation candidates are kept separately in
`decompiled/roundtrip-candidates/`. The bounded batch runner compiles them with an
explicit JDK and compares every emitted class against the unchanged original
JAR. See `fabric-mod/docs/deobfuscation/ORIGINAL-ROUNDTRIP.md` for commands,
compiler lookup exclusions and the distinction between a scoped structural match
and whole-client parity. UI byte checks are documented in
`ui-recovery/docs/FIDELITY-CHECK.md`.
Current acceleration tooling and the correction of earlier unsupported readiness
estimates are documented in
`fabric-mod/docs/deobfuscation/roundtrip/ACCELERATION-RESEARCH.md`. The current
coordinator-verified structural confirmation covers 705 of 17,432 original classes
(359 ordinary + 346 adapted, approximately 4.04%); whole-client readiness remains unknown. The latest
append-only admission is
`decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json`.
Incremental
ninth-cycle admissions are recorded in
`fabric-mod/docs/deobfuscation/roundtrip/NINTH-CYCLE-ADMISSIONS.md`.
The latest sealed fifteen-workstream checkpoint and deduplicated progress ledger are
indexed in `fabric-mod/docs/deobfuscation/roundtrip/EIGHTH-CYCLE.md`. Ordinary
compilation, adapted class proofs and the separate WebOSR archive retain distinct
evidence. The durable source selection under
`decompiled/roundtrip-candidates/verified-source-bundle-v8/` covers the
preceding 251 ordinary plus 198 adapted identities, with 363 lexical source units
and explicit historical source-version qualifications. New eighth-cycle additions
remain in their separate candidate scopes. The earlier
`decompiled/verified-source-bundles/fourth-cycle-baseline/` archive and all earlier
checkpoints are preserved.

To rebuild the outputs, follow the commands in `RENDER-RECOVERY.md` and pass
the path to a local CFR JAR with `-CfrJar`. No global dependencies or secrets
are required.

## Important limitation

These are decompiled and evidence-labelled sources. They are not guaranteed to
be the original source text. The raw output, original assets and bytecode
fallback should be used when checking visual or behavioral fidelity.
