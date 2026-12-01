# Independent F3 helper review and numeric utility probe

The accepted proposal contains one ordinary class from one complete singleton
source owner: the F3 profiler-list entry helper in Task03. It is not a complete
F3 module. Shared admission is a separate append-only operation; the measured
`accepted-classes.json` remains a pre-admission snapshot.

## Measured outcomes

`run-01` preserves the initial direct-javac F3 failure. The coordinator initially
omitted the worker's lookup-only namespace exclusions, so javac reported a
class/package name collision. No target class was emitted by that invocation.

The independent numeric utility probe compiled unchanged CFR source, but both
unchanged verifier versions returned one MISMATCH, with eight StackMapTable
differences. Its raw output, exact diagnostics and both reports remain in
`run-01`. It contributes zero admitted identities. No frame adapter was tried.

`run-02` independently compiled the unchanged `OriginalSourceCompiler` helper,
then used JDK17 and the worker's exact three original CLASS_PATH exclusions.
The helper changes lookup visibility only: it does not rewrite class names,
dependency bytes or candidate bytes. The original JAR supplied dependency
interfaces; those suppliers contribute zero recovered identities. The source
is byte-identical to Task03's readable compiler input. The one emitted class
reproduced the worker raw output SHA-256
`1f3fe7dae28a2dcba44e4d8885c5b35195e04a4dd39ea0072c097f96fcdc41a5`.

The coordinator independently hashed both selected original archive entries
and checked each original owner for nested `$` companions: both are singleton
closures. Only the successful F3 owner enters the proposal. Both unchanged
verifiers report one selected class, one MATCH, zero MISMATCH, zero UNRESOLVED
and zero original-missing entries for it:

- Historical source: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
- Current source: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.

Across the two attempts, actual measurements comprise three target-source
compiler invocations (one failed F3 probe, one successful numeric probe, one
successful F3 replay), four strict comparisons (two numeric MISMATCH and two
F3 MATCH), four verifier compilations and one compiler-worker compilation.
No selected target class or native library was loaded or executed.

## Evidence and limits

Each attempt retains command receipts, stdout/stderr, original owner closures,
input pins, raw compiler output references and strict reports. The original
JAR remains pinned to
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Input pins are rehashed after each attempt and again before admission.

The admission driver must reconstruct the 667-identity chain through record017,
verify its hash links and reject duplicate identities before appending record018.
It seals this entire review tree and both isolated build attempts, including
the failed probes. The original worker tree is preserved unchanged.

`resolved-class-structure-v1` equality is not byte identity, original source-text
identity, JVM verification/linkage proof, runtime equivalence or standalone
client readiness. Namespace filtering is a compiler lookup qualification, not
a restored dependency or a post-compiler target adapter. Whole-client readiness
remains UNKNOWN. The Apollo API nine and other adapted proposals remain separate.
