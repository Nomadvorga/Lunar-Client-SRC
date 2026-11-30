# Agent45 w33 source recovery

## Scope and pins

- Checkpoint: 652 accepted classes.
- Source shard: `decompiled/render-complete/raw` (w33 only; 120 assigned source files).
- Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Verifier SHA-256: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.
- Strict comparison: unchanged `resolved-class-structure-v1`.
- Each selected source is preserved byte-for-byte from its assigned raw source path. Its exact SHA-256 is recorded in `decompiled/roundtrip-candidates/agent45/w33/source-lock.json` and in the individual report inputs.

## Reserved candidates and results

Three complete source identities were claimed with the owner-reservation helper before compilation. Every round trip used an isolated manifest, the original JAR as the only classpath dependency, and no hidden-class exclusions.

| Candidate | Original source SHA-256 | Java 8 strict result | Entries |
|---|---|---|---|
| `com/lunarclient/apollo/staffmod/v1/EnableStaffModsMessageOrBuilder.class` | `9070950549a626a14d24bf4fe81241e58258fa3df1612f9c97c1e32f4bc0755d` | `STRUCTURAL_MATCH` | selected 1, matched 1, mismatched 0, unresolved 0, original missing 0 |
| `com/lunarclient/websocket/cosmetic/v2/EquippedCosmeticOrBuilder.class` | `5aa2c19deae49adfa1d97204f8155df50e8d41f3169f284fad6a12033c235c03` | `STRUCTURAL_MATCH` | selected 1, matched 1, mismatched 0, unresolved 0, original missing 0 |
| `com/lunarclient/apollo/packetenrichment/v1/ChatProto.class` | `1f05f869e39006a163938110da384ffe2aabf51bb4fd91048edcef9349f4a5ed` | `STRUCTURAL_MATCH` | selected 1, matched 1, mismatched 0, unresolved 0, original missing 0 |

All three successful reports use the pinned original JAR and report `selected_scope_matches: true`; each also retains the complete `original_only` count of 17,431. These are strict per-class structural matches, not a claim of whole-client parity, source-text identity, or runtime testing.

## Attempts and retained evidence

A first fresh pass with javac 17 completed compilation but failed strict verification for all three entries: the classfile version was 61 instead of 52; the generated protobuf descriptor additionally differed in `InnerClasses` ordering. These outcomes were retained unchanged. Fresh javac 8.0.492 passes then compiled each source with the manifest's Java 8 release and passed the unchanged strict verifier. No verifier or source transformation was made.

`decompiled/roundtrip-candidates/agent45/w33/evidence/original-roundtrip/` contains all six complete tool output trees, including source/compiler inputs, argfiles, class outputs, strict JSON reports and logs. `evidence/helper-calls/` contains the exact helper invocations, arguments, actual process exits and helper logs. `evidence/tool-inputs/` and `evidence/runner-classes/` preserve the runner/verifier inputs and runner class files. The immutable source lock and per-file evidence hash index are alongside the candidate.