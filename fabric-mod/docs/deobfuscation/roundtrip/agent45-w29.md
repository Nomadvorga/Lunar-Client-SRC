# Agent45 w29 round-trip handoff

## Scope and pins

- Worktree: `C:\Users\PC\AppData\Local\Temp\opencode\Lunar-client-crack-45` only.
- Worker shard: `w29`; `agent45-control.cjs list w29` reported 107 source files.
- Shard SHA-256: `e46c4349a5c960b2670f589b1a6be58a855c3309fe5549973fb32a3bd71261df`.
- Reservation snapshot SHA-256: `af37d322c8a5b8e2261497c0d062dde77fb491685804393e9dd592e066bee288`.
- Original JAR: `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Unchanged strict verifier SHA-256: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`; policy `resolved-class-structure-v1`.
- Unchanged round-trip runner is recorded in `decompiled/roundtrip-candidates/agent45/w29/evidence/tool-sources/OriginalRoundtrip.java`.
- Every compile/verification launch below was routed through `agent45-control.cjs run w29`; the helper source and hashes are retained in `evidence/tool-sources/`.
- The original JAR was the sole classpath entry. All runs used an empty source path, `-proc:none`, `-implicit:none`, and no source or classfile rewriting.

## Accepted recoveries

Three complete source units passed compilation and strict selected-scope verification. Each generated exactly one class entry, so the preserved `classes/` directory is the complete emitted closure for that unit.

| Source owner / batch | Source SHA-256 | Compile | Verifier | Strict result | Evidence |
| --- | --- | ---: | ---: | --- | --- |
| `com/lunarclient/common/v1/UuidOrBuilder.class` / `w29-uuid-or-builder` | `df4e17a17f49049d61b0cdacf2d582fcf8bc7d804af687098022e83acf909aa6` | 0 | 0 | `STRUCTURAL_MATCH`; selected 1, matched 1, mismatched 0, original_missing 0, unresolved 0 | `evidence/roundtrips/uuid-or-builder/` |
| `com/lunarclient/apollo/chat/v1/DisplayLiveChatMessageMessageOrBuilder.class` / `w29-display-live-chat-or-builder` | `cd3b41b10476b47aaa20c0e882047b45d882ac9ad32262a0a85f09a5329490ce` | 0 | 0 | `STRUCTURAL_MATCH`; selected 1, matched 1, mismatched 0, original_missing 0, unresolved 0 | `evidence/roundtrips/display-live-chat-or-builder/` |
| `com/lunarclient/apollo/packetenrichment/v1/RayTraceResultOrBuilder.class` / `w29-ray-trace-result-or-builder` | `a8b082ed2893abf83a2d57fbe79824990ded56b0decbe59ffc5540da0b2c638d` | 0 | 0 | `STRUCTURAL_MATCH`; selected 1, matched 1, mismatched 0, original_missing 0, unresolved 0 | `evidence/roundtrips/ray-trace-result-or-builder/` |

The complete unchanged `report.json`, `class-equivalence.json`, compiler arguments, compiler/version logs, verifier compile/log files, generated classes, empty source path, verifier classes, manifests, and helper invocation records are retained for each accepted unit. The strict reports retain the complete original-only count of 17,431; these are selected-scope matches, not whole-JAR parity claims.

## Preserved failed trials

`software/bernie/geckolib3/core/builder/RawAnimation.java` was claimed and tested, but is not an accepted recovery. All three attempts compiled with exit 0 and failed the unchanged strict verifier with exit 1; no failure is hidden.

1. `evidence/failures/raw-animation-java8/`: Java release 8; mismatch included class version 52 versus original 60, plus `equals` control-flow/stack-map differences.
2. `evidence/failures/raw-animation-java16-if/`: Java release 16 with explicit conditional returns; only the remaining stack-map encoding differed.
3. `evidence/failures/raw-animation-java16-scoped/`: Java release 16 with the narrowed local scope; the remaining stack-map encoding still differed.

The failed source snapshots are retained under `evidence/failures/raw-animation/`; their original manifest paths are also preserved in the candidate source snapshots and copied manifests. The failed reports and strict reports are complete and unchanged.

## Evidence and qualification

- Candidate root: `decompiled/roundtrip-candidates/agent45/w29/`.
- Accepted source snapshots are under `sources/`; the three accepted class closures are under `evidence/roundtrips/`.
- Coordination pins, claims, final selection, and dependency proof are under `evidence/coordination/`.
- The final selection record is `evidence/coordination/selection.json`; its SHA-256 is `f6ff6df576f65c6cd619755f0efcfbfb69319f3b1c7476c120a7343ee8797377`.
- Authentic dependency proof is `evidence/coordination/dependency-proof.json`; it records the unchanged original JAR, empty source path, no hidden classes, and each selected original/recompiled class hash.
- No target classes were loaded or executed. No runtime behavior, source-text identity, or whole-client parity is claimed.
- The terminal candidate seal is `evidence/seal.json`; it covers the candidate tree except the seal file itself and records the canonical tree hash and every sealed file hash.
