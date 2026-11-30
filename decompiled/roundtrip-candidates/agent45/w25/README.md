# Agent45 w25 round-trip

Three claimed protobuf interface owners were compiled from their pinned `decompiled/render-complete/raw` sources, against the original JAR as the sole classpath. Compilation used JDK 25.0.4 with `--release 8`, processing and implicit compilation disabled, and no target loading or execution. The original classfile verifier and `resolved-class-structure-v1` policy were used unchanged.

- Compile exit: 0.
- Strict verifier exit: 0; exact full JSON report retained at `evidence/strict-report.json`.
- Selected results: 3 matches, 0 mismatches, 0 missing, 0 unresolved; this is a selected-scope result, not a whole-JAR proof.
- Generated output closure: 3 classfiles, all recorded in `evidence/output-closure.json`.
- All source, original JAR and verifier pins, genuine classpath dependencies, exact tool invocations, exits, reports and logs are included in the evidence.
- No unsuccessful compiler or verifier attempt was observed.

`evidence/terminal-seal.json` records SHA-256 pins for all files in this worker output, along with the unchanged strict report hash and verification summary. Scratch recovery inputs are under `recovery-45/w25` and are not included in the published worker artifact.
