# Wave4 Task18 — modsetting and option

Status: **QUALIFIED_4_ORDINARY_SINGLETON_OWNERS**. Qualified complete owners: **4**; ordinary identities: **4**; adapted identities: **0**.

## Scope and selection

The original JAR scope contains 43 class entries across 23 owner roots. Four unchanged `modsetting/v1` OrBuilder interfaces were selected. Each selected owner has a complete singleton original owner-dollar closure, no identity overlap with the 705-entry `admissions-021.json` baseline, and no conflicting reservation/prior-owner disposition. Generated message implementations and `SchemaProto` were not selected; option/config owners were excluded according to the existing reservation/prior-owner gate and are retained in `evidence/reservation-gate.json`.

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

## Compilation and strict verification

- Isolated JDK 8 `javac` exit: **0**; emitted classes: **4**.
- Current unchanged verifier: **4/4 MATCH**, 0 mismatches, 0 unresolved; exit **0**.
- Historical unchanged verifier: **4/4 MATCH**, 0 mismatches, 0 unresolved; exit **0**.
- Negative control: both unchanged verifiers reject a one-byte-tampered class; exit **1** with `UNRESOLVED`/truncated class structure.

Exact source, original-closure, output, supplier, command, and verifier hashes are recorded under `evidence/`; owned inventories are `inventory.json` and `build-inventory.json`.

No target/client/native code was executed, no recovered class was loaded or initialized, and no admissions were written. Structural MATCH is not original-byte identity, source-text identity, behavioral equivalence, complete JVM verification, runtime activation, or whole-client readiness.
