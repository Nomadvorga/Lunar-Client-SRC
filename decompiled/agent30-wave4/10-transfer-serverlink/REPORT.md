# Wave4 Task 10 — transfer/serverlink

## Outcome

**Locally qualified:** six new ordinary complete source owners, pending coordinator admission.
No admission ledger, shared source, dispatch file, or prior sealed proposal was modified.

| Gate | Result |
|---|---|
| Scope | `com/lunarclient/apollo/transfer/v1` and `com/lunarclient/apollo/serverlink/v1` only |
| Baseline | `admissions-021.json`: 359 ordinary, 346 adapted, 705 union |
| Selection disjointness | Six selected owner roots are absent from the reconstructed admitted head and terminal proposal/reservation roots |
| Source provenance | Existing CFR readable/raw bytes copied unchanged; all six raw/readable pairs byte-identical |
| Original closure | Six singleton owner closures; no nested entries, missing entries, or extra owner entries |
| Isolated compilation | JDK 8 `javac 1.8.0_492`, `-source 1.8 -target 1.8 -proc:none -implicit:none`, empty sourcepath; exit 0; exactly six emitted classes |
| Current strict verifier | 6 selected, 6 MATCH, 0 mismatched, 0 unresolved; exit 0 |
| Historical strict verifier | 6 selected, 6 MATCH, 0 mismatched, 0 unresolved; exit 0 |
| Negative controls | Minor-version parser probes fail closed; access-flag structural mismatch probes reject under both verifiers |
| Admission | Pending; this task did not append or edit admissions |

## Selected owners

```text
com/lunarclient/apollo/transfer/v1/PingDataOrBuilder.class
com/lunarclient/apollo/transfer/v1/PingRequestOrBuilder.class
com/lunarclient/apollo/transfer/v1/PingResponseOrBuilder.class
com/lunarclient/apollo/transfer/v1/TransferRequestOrBuilder.class
com/lunarclient/apollo/transfer/v1/TransferResponseOrBuilder.class
com/lunarclient/apollo/serverlink/v1/ServerLinkOrBuilder.class
```

Per-owner source, original, emitted-class hashes, exact closure lists, classification and dependency links are in `result.json` and `selection.json`. The original archive is pinned as:

```text
SHA-256 6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

## Evidence map

- `result.json` — machine-readable status, selected entries, hashes, compiler provenance, both strict gates, negative controls and limits.
- `selection.json` — baseline reconstruction, admitted/pending/reservation disjointness and singleton closure selection.
- `selected-entries.txt` — exact selected class entries.
- `evidence/original-metadata.json` — static original-JAR entry sizes, hashes and closure facts.
- `evidence/source-integrity.json` — readable/raw/task-copy hash cross-checks.
- `evidence/dependency-provenance.json` — exact JAR/JDK compile-time suppliers from the verbose `javac` trace; suppliers are not recovery outputs.
- `evidence/original-javap.txt` and `evidence/emitted-javap.txt` — static original/emitted inspection; receipts are in `evidence/commands/javap.json`.
- `evidence/current-strict.json` and `evidence/historical-strict.json` — unchanged verifier reports.
- `evidence/negative-*.json` — fail-closed parser and structural controls; command receipts are under `evidence/commands/`.
- `evidence/input-pins-before.json` and `evidence/input-pins-after.json` — protected input hash recheck.
- `inventory.json` — complete task-owned inventory excluding only itself.
- `build-inventory.json` — complete optional build-root inventory excluding only itself.

## Commands and provenance

The successful compile receipt is `evidence/commands/javac-selected-attempt-03.json`; its verbose companion and supplier trace are `javac-selected-attempt-03.verbose.*`. A deliberately rejected first invocation is preserved in `javac-selected.json` with its actual exit 2 and diagnostic; it is not a qualification gate.

The compiler classpath was the exact original JAR for static dependency lookup. The verbose trace records the actual original-JAR suppliers (`protobuf` interfaces and referenced transfer types) and JDK platform suppliers. `-implicit:none` emitted only the six selected interfaces. No dependency class was counted as a recovered owner.

Both strict verifiers were run unchanged from their pinned source files. Their source hashes are the required current and historical pins recorded in `result.json`. The positive reports were run against `fabric-mod/build/agent30-wave4/10-transfer-serverlink/classes-attempt-03/` and retained with exit/output receipts.

## Limits and non-actions

- Structural MATCH is not source-text identity, byte identity, JVM type-flow proof, runtime equivalence, native equivalence, or whole-client readiness.
- Original-JAR/JDK compiler suppliers are lookup-only and are excluded from recovery counts.
- The package scope was not broadened to `apollo/module`; historical module-path reservations are documented as distinct evidence.
- No target/client/native code, recovered class, runtime behavior, network, service, dependency installation, nested agent, destructive Git operation, admission edit, commit or push was performed.
