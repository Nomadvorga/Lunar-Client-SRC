# Workstream 7 result: lifecycle-v5

**New ordinary MATCH entries: none. New adapted MATCH entries: 2.**

Exact new source-derived-adapted MATCH entries:

1. `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/COCIOCRRHIIRIROIHICIROOIIHCHIR.class`
2. `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/RHRIIIOICIOOICOHOIHHIIRORHORIR.class`

These are complete keybind-persistence and panel-state implementations, each
including its entire constructor/API/accessor set. Two complete source units
emit exactly two classfiles; both are compared at every measured stage. No
controller is selected. No prior accepted helper or binary dependency is counted.
Both identities are absent from the sealed 155 ordinary/23 adapted baseline.

| Selected class | Raw strict status | Final adapted strict status |
| --- | --- | --- |
| Keybind persistence, first exact entry above | MISMATCH: three StackMapTable facts | MATCH |
| Panel state, second exact entry above | MISMATCH: two StackMapTable facts | MATCH |

Both reports select 2 and report original_missing=0, unresolved=0, errors=0.
The raw gate exits 1 (0 MATCH/2 MISMATCH); the adapted gate exits 0
(2 MATCH/0 MISMATCH). Both raw failures and all exact facts survive unchanged in
`evidence/raw-strict.json`, the summary and the durable full-report ZIP. The final
adapted scope has no selected failures.

Sources are byte-identical to sealed v2 and raw CFR input sources. No source
repair was needed. This new two-unit proof applies the unchanged candidate-only
`PruneDeadFrameLocals` once using uniform compact encoding: 9 changed frames,
17 pruned local slots. Its input/output hashes, idempotence and non-StackMapTable
byte-preservation proof are linked to both strict reports. No original frames,
code, annotations or constant-pool data are grafted or stripped. Two observed,
hash-proven class/package lookup exclusions and the frame transform make the
classification adapted; no ordinary match is asserted.

Invocation counts: **1 target-source compiler, 1 helper-source compiler, 2 strict
oracle invocations**. Additional bounded operations: 1 candidate snapshot,
1 candidate-only transform, 4 static javap disassemblies, 3 version commands.
All complete with exit 0 except the expected raw strict gate exit 1. The source
budget is 3; only 1 is used, with 0 optional final registered-subset compilations.
No historical compiler, oracle, safety suite or blocked-controller experiment
was replayed. One failed `python` setup launch (exit 1, interpreter never started)
is preserved in `launcher-receipt.json`; installed `py -3 -B` completed setup.

Real full Temurin JDK 17.0.19 compiles the Java 17 target units and helpers;
Temurin Java 21.0.11 launches the unchanged oracle and liveness tool. All target
dependencies are real, existing local original-JAR/Guava/fastutil/Lombok inputs.
ASM is helper-only. Exact commands/options/exits and hashes are under
`evidence/commands/`, `inputs.json`, and `compiler-arguments.json`.

Final adapted class SHA256 values, in entry order:

- `51ea7125b9c2d1d8433474548e0a3ff8d734b55c73aea394cd0a5a107fa30639`
- `035e0e91054ccc1c30fc0dc6b39e97699ab0914752f0e033233f2e079676ac51`

Protected original JAR SHA256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Protected unchanged `RecoveredClassVerifier.java` SHA256:
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Before/after protection and prior lifecycle tree membership are verified in
`protected-hashes.json` during final seal.

Durable source/proof root: `decompiled/roundtrip-candidates/lifecycle-v5/`.
The ZIP `class-and-full-report-proof.zip` contains every raw/adapted class and
both full oracle reports, with SHA256
`afb17c27a84017a13403ef2f1c0bdafb0de631980f8e5536e13e8c01ba87c2c8`.
The complete selected summary is `evidence/summary.json`. The assigned document is
`fabric-mod/docs/deobfuscation/roundtrip/lifecycle-v5.md`. The terminal
`inventory.json` enumerates every durable owned artifact except itself; its SHA256
is returned in the final workstream message after sealing to avoid a self-hash
cycle. Ignored build output is confined to `fabric-mod/build/lifecycle-v5-settings/`;
no build-only class/report is required to preserve the proof.

No Git, delegation, old/shared/sibling edits, downloads, target class execution or
whole-client/runtime equivalence claim. All authorized writes finish before the
final response.
