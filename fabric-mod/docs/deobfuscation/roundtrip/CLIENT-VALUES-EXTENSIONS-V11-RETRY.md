# Client values extensions v11 retry — sealed handoff

**Outcome: one ordinary class identity passed the unchanged strict verifier; one separate enum trial failed and is retained.** This package is a coordinator-review proposal, not a global admission.

## Reservation gate

The committed reservation snapshot `decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json` was verified before use at SHA-256 `546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc`. It contains the frozen baseline of **622 identities (303 ordinary, 319 adapted)**, **43 unadmitted v10 proposal identities**, and **517 owner roots**. The original JAR and verifier pins matched the requested values; the verifier policy was `resolved-class-structure-v1`.

The sealed preflight source index `decompiled/roundtrip-candidates/client-values-extensions-v11/evidence/source-pool-index.json` was reused rather than rebuilt. All **182** indexed raw-source rows were rehashed and size-checked. Reservation filtering found no identity or owner-root conflict for the selected source; nested/owner closure was checked before compilation, and no peer tree was inspected.

## Accepted proposal

The accepted ordinary source unit is:

- `com/moonsworth/lunar/client/util/OICHIRCRICRRCCOCCIRIIOCOOHOHCR.class`
- raw source: `decompiled/render-complete/raw/com/moonsworth/lunar/client/util/OICHIRCRICRRCCOCCIRIIOCOOHOHCR.java`
- raw/candidate/compiler-input SHA-256: `bd7409455d2fc75f9ef6dffab5352e6d7a8dbd947bd13fcfaa625b3aed08e6f4`
- complete original and emitted closure: one class entry
- unchanged javac output: strict result **1 selected / 1 matched / 0 mismatched / 0 unresolved**

The complete source, compiler input, emitted class, original member, roundtrip report, strict report, compiler arguments, and native receipts are retained under this package and its isolated `fabric-mod/build/client-values-extensions-v11-retry` scratch. No adaptation was applied.

## Retained failed trial

The first registered trial compiled a separate utility enum with javac exit 0 but failed the unchanged strict verifier: **1 selected / 0 matched / 1 mismatched / 0 unresolved**. The differences include the compiler's enum switch lowering and generated nested enum helper metadata. It is not accepted, no transformation was attempted, and the raw report, strict report, emitted class, manifest, logs, and receipt remain under `evidence/native-output/trial01`.

## Native work and limits

There were two target roundtrip runs, two target javac invocations, and two unchanged strict verifier gates. No target class was loaded or executed, no native library was loaded, and no Git, download, delegation, shared-tool edit, guessed stub, bytecode graft, metadata removal, flag patch, or verifier weakening occurred.

Structural matching does not establish original source-text identity, whole-client build readiness, JVM-wide verification, runtime behavior, dependency/resource closure, native parity, or pixel parity. Whole-client readiness remains **UNKNOWN**.

## Package validation

`accepted-classes.json`, `result.json`, `protected-hashes.json`, this document, and the terminal `inventory.json` form the sealed handoff. Validate without launching target tools:

`node decompiled/roundtrip-candidates/client-values-extensions-v11-retry/validate.cjs`
