# Task 02 — independent audit of the adapted number-format candidate

Status: **AUDIT_PASS_ADAPTED_PENDING_COORDINATOR_REVIEW**. This task writes no admission and changes no shared source, tool, ledger, reservation, or upstream seal.

## Selected identity and baseline

- Selected owner: com/moonsworth/lunar/client/util/ORHCIRRHIIIOHOCOOIOIRORIOCCICR
- Selected entry: com/moonsworth/lunar/client/util/ORHCIRRHIIIOHOCOOIOIRORIOCCICR.class
- Baseline: [baseline021.json](evidence/baseline021.json), independently reconstructed as **705 identities: 359 ordinary + 346 adapted**.
- The selected owner is absent from the admitted 705 identities. The original archive closure is exactly one class, and its original member hash is pinned in [closure-and-provenance.json](evidence/closure-and-provenance.json).
- Historical reservation snapshots were read and pinned. None contains this owner or entry. The pending upstream Task50 proposal remains explicitly audited; no reservation is released.

## Compiler and closure controls

- Source is the unchanged 4,358-byte readable source, with the same hash as the navigation/raw origin.
- Compiler: JDK 17.0.19 javac, --release 17, -proc:none, -implicit:none, -g:none, UTF-8, explicit empty sourcepath.
- Classpath contains only the two genuine original helper classes and pinned Lombok 1.18.30. The selected implementation is excluded; no supplier credit is taken.
- The raw clean-view compile emitted exactly the one-class owner closure and reproduced the recorded raw bytes: **3,644 bytes**, SHA-256 8bd21f8e9941983b17da3b05cdedce898eed7888d5d819ee8ec63c89d9472444.
- Inputs and dependency origins are recorded in [closure-and-provenance.json](evidence/closure-and-provenance.json), with before/after pin comparisons in [inputs-before.json](evidence/inputs-before.json) and [inputs-after.json](evidence/inputs-after.json).

## Reproduced adaptation and gates

- Candidate-only unchanged PruneDeadFrameLocals was compiled with JDK 21.0.11 and local ASM 9.8 copies, then run from the raw output only.
- Adaptation changed **11 frame records / 11 local slots** and emitted exactly the one-class closure.
- It is idempotent, consulted neither original class bytes nor original frames, did not compute frames/maxs, and retained the non-frame bytes. The independent byte parser reports **PASS**: [independent-nonframe-audit.json](evidence/independent-nonframe-audit.json).
- Final adapted bytes are **3685 bytes**, SHA-256 0b61fc247a078f0fce9d8287c37d19e7add03361ad7db6f5c3d77513616d9c86. The adapted artifact is not classified as ordinary untouched javac output.
- Both unchanged verifier source copies were independently compiled from their pinned hashes. The raw result is the retained negative control (**MISMATCH; 8 differences**) under both versions. The final result is **MATCH with zero differences** under both versions: [strict-summary.json](evidence/strict-summary.json).
- Verifier scope is the exact selected .class entry; no target class is loaded or executed. The original JAR is used only as a static archive input.

## Reproducibility and seal

- Every compiler, adapter, byte-audit, verifier, and static javap command has a retained receipt and stdout/stderr log in [commands-index.json](evidence/commands-index.json).
- The completed owned tree is sealed by [inventory.json](inventory.json), excluding only that inventory itself. The repository's unchanged seal verifier was run after inventory generation against both explicit owned roots.
- Qualifications: structural matching is under the unchanged resolved-class-structure policy; no original source identity, full JVM verification, runtime behavior, whole-client readiness, or admission is claimed.
