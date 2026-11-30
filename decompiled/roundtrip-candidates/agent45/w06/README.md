# w06 recovery package

This candidate contains three shard-pinned Apollo interfaces and their strict structural round-trip evidence. `evidence/strict-report.json` is the complete verifier report; `evidence/roundtrip-summary.json` records source, closure and original/recompiled byte hashes. Original and generated class bytes are retained under `evidence/original-classes/` and `evidence/recompiled-classes/`. Compiler stdout/stderr and the failed first attempt are retained. `evidence/controlled-run-record.json` records exits and controlled invocations.

Strict result: 3 selected classes, all 3 structurally matched, 0 mismatches, 0 unresolved. Each claimed source root has a complete one-class JAR/compiler closure. This result is limited to those three classes and is not whole-JAR or runtime proof.
