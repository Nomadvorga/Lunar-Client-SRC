# Event payload extensions v11 retry — zero-addition handoff

**Result: zero accepted identities and zero fully verified source units.** The original sealed v11 zero-result handoff remains unchanged. This separate retry found one source-complete, reservation-clear event-payload candidate and compiled it, but the pinned unchanged strict verifier reported a structural mismatch after a bounded source-only correction. No class is admitted.

## Scope and reservations

- Baseline remains 303 ordinary + 319 adapted = 622 identities. The exact original JAR, current reservation snapshot, verifier source and `resolved-class-structure-v1` policy are pinned in `protected-hashes.json`.
- The selected candidate is a single original class with no nested classes in its original closure. Its owner and emitted identity do not overlap admitted identities, unadmitted v10 proposal identities, or any of the 517 reserved owner roots.
- The original source bytes are saved unchanged under `sources/` (SHA-256 `d23f433c0e5da0b5f5e1ea5a9d4b15b184b133af02868326c96801d5e9b25124`). It declares a string channel and byte-array payload and constructs that payload from event resource/buffer accessors.
- Required direct lookup suppliers were present in the existing namespace view. The first compile attempts exposed a binary-name/package collision in the supplier graph. A retry-local, class-only namespace view added one exact alias for lookup; it did not add any candidate source or emit a reserved class. The unmodified candidate then compiled and was restored to original type names before comparison.

## Trial results

Four bounded target compiler invocations were made, all with Java 17, `--release 17`, annotation processing and implicit compilation disabled, and an empty source path:

1. Base view without Netty: exit 1, 0 classes.
2. Base view with the locked Netty buffer/common JARs: exit 1, 0 classes; the supplier package/type collision remained.
3. Retry-local isolated namespace view plus the unchanged source: exit 0, 1 emitted class. The exploratory comparison through an existing compiled verifier reported 0 matches and 1 mismatch; it is retained as non-authoritative because that launcher was not source-pinned.
4. A separate source copy changed only the local declaration `Object object` to `String object`, removing the redundant cast shown by the exploratory report. Compilation and type-name restoration each exited 0 and emitted one class. The current pinned verifier source launcher exited 1 with 0 matches, 1 mismatch, 0 unresolved, and 0 missing: one StackMapTable frame retains the resource local type where the original frame has TOP. No further source edits or bytecode transformations were attempted.

Both complete strict reports, compiler arguments/results/logs, namespace-view audit/artifact inventory, restored class stages, dependency hashes, and the isolated repair are preserved under `evidence/` and `build/`. The final verifier run used the pinned verifier and original JAR; no target classes were loaded or executed. A mismatch is not an accepted class, and no partial admission is claimed.

## Terminal status

- New ordinary: 0
- New adapted: 0
- New distinct identities: 0
- New complete verified units: 0
- Pinned strict verifier: 1 source-launcher invocation; 0 matches, 1 mismatch, 0 unresolved, 0 missing.
- Exploratory pre-pinned verifier launcher: 2 invocations retained for diagnosis only; neither is used for admission.
- Target compiler: 4 invocations; the latter two compile one class each, but neither strict comparison passes.
- Target execution/loading: none
- Shared tool changes, downloads, peer-output inspection, Git operations, and background writes: none

The existing candidate-only frame tool was compiled from its pinned source but not run: its unchanged implementation requires every output destination to be below `fabric-mod/build`, which would violate this retry's write boundary. The failed snapshot attempt and its exit are recorded; no frame output was produced.

`inventory.json` hashes every file in this retry tree except itself. The sealed prior handoff's inventory SHA-256 remains `578edf44802676dc76be265e8e0fc474fb89a44bfd01fd9b81fce3867300ee8f`.
