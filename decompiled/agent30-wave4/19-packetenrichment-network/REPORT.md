# Wave4 Task19 — packet enrichment / network

Status: **QUALIFIED — 6 ordinary singleton owners**.

## Scope and selection

This task stayed within `com/lunarclient/apollo/packetenrichment` and
`com/lunarclient/apollo/network`. The protocol package
`com/lunarclient/apollo/packetenrichment/v1` was treated separately from the
module API package `com/lunarclient/apollo/module/packetenrichment`.

The selected owners are complete one-class original-JAR closures, each compiled
in its own isolated output directory:

- `com/lunarclient/apollo/packetenrichment/v1/MissOrBuilder`
- `com/lunarclient/apollo/packetenrichment/v1/PacketInfoOrBuilder`
- `com/lunarclient/apollo/packetenrichment/v1/EntityHitOrBuilder`
- `com/lunarclient/apollo/packetenrichment/v1/BlockHitOrBuilder`
- `com/lunarclient/apollo/packetenrichment/v1/PlayerInfoOrBuilder`
- `com/lunarclient/apollo/packetenrichment/v1/PlayerAttackMessageOrBuilder`

Each owner has exactly one original class entry and exactly one emitted class
entry. `NetworkTypes` and `ApolloNetworkManager` were excluded: the current
admission/reservation evidence identifies them as already admitted or reserved.
No network-package owner was therefore selected.

## Eligibility reconciliation

The admission baseline is
`decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json`
(359 ordinary + 346 adapted = 705). The full append-only chain was traversed
through its predecessor records. The cycle-v11 reservation snapshot and
cycle-index-v8 were also compared. All 32 scoped owner roots and their 57
original class entries are reconciled in `evidence/scope-reconciliation.json`.
`ApolloNetworkManager` and `NetworkTypes` are excluded by the admitted/current
reservation evidence; the six selected protocol owners have no admitted,
pending, reserved-owner, or cycle-index overlap. The complete gate is recorded
in `evidence/eligibility.json` and `admission-check.json`.

Earlier packet-enrichment references were classified conservatively.
`agent45-wave2/41-dependency-frontier/discovery.json` is a static dependency
frontier, not a source-owner recovery. The protobuf workstream attempted the
`Direction` enum and `Miss` implementation closure, but produced no accepted
entries and did not select any of the six OrBuilder owners. Apollo API work
covered module/packetenrichment and network implementation owners, not these
protocol v1 interfaces. The runtime workstream selected only `NetworkTypes`,
which is excluded here.

## Compiler and verification

Sources were copied byte-identically from
`decompiled/render-complete/readable` into the task-owned `sources/` tree. Each
was compiled with Temurin JDK 17.0.19 `javac`, `--release 8`, `-proc:none`,
`-implicit:none`, an empty sourcepath, and the genuine original JAR as the only
classpath archive. Per-owner compiler receipts, stdout/stderr, output hashes,
and tool hashes are under `evidence/compile/` and `evidence/toolchain/`.

The unchanged current verifier
(`fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java`) and unchanged
historical verifier
(`decompiled/roundtrip-candidates/verified-source-bundle-v6/payload/evidence/cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991/RecoveredClassVerifier.java`)
were each run against the combined six-class output. Both results are:

- selected: 6
- matched: 6
- mismatched: 0
- unresolved: 0
- original missing: 0
- target classes loaded/executed: false

Reports, command receipts, and hashes are under `evidence/strict/`. The original
JAR SHA-256 is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

## Evidence and boundaries

`original-package-inventory.json` records all 57 class entries in the two task
package roots and the six selected entries. `selection.json`, `result.json`,
`evidence/scope-reconciliation.json`, `evidence/eligibility.json`, the compiler
receipts, strict reports, and `inventory.json` provide the durable provenance
and hashes.

No admissions, shared sources, shared tools, prior seals, or dispatch files were
modified. No target/client/native class was loaded or executed; no dependency
was installed and no network/service was used. Structural MATCH is limited to
the selected classfiles and does not establish source-text identity, raw class
byte identity, runtime behavior, linkage, or whole-client readiness.
`whole_client_readiness` remains UNKNOWN.
