# Separate WebOSR wrapper recovery — cycle 4

November 29, 2026. The unchanged `RecoveredClassVerifier` now reports **35 MATCH,
0 MISMATCH, 2 UNRESOLVED**, selecting **all 37 classes** from the separate
preserved `webosr.jar`. All five cycle-3 mismatches are closed by the adapted
candidate pipeline. No previous match is lost. Both record results remain
explicitly unresolved, so the selected scope still fails; neither full wrapper
parity nor runtime equivalence is claimed.

The original input remains
`fabric-mod/tools/web-runtime/runtime/webosr.jar`, SHA-256
`9e327094bbb1b96b5d064e6b69abcbeb186f2bb38aa469a63883f2b7c6895392`.
The verifier remains SHA-256
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
The unchanged policy is `resolved-class-structure-v1`. These five additional
postbuild matches contribute **zero** to the 17,432-class main-JAR metric.
There is no new ordinary-compilation gain: the new plain-javac batch is still
30 MATCH / 5 MISMATCH / 2 UNRESOLVED.

Durable artifacts are under `decompiled/roundtrip-candidates/webosr-v4/` (`W/`).
Review the [final original strict report](../../../../decompiled/roundtrip-candidates/webosr-v4/evidence/reports/experiment-03-original-to-final.json),
[readable copy](../../../../decompiled/roundtrip-candidates/webosr-v4/evidence/readable-reports/experiment-03-original-to-final.json),
[summary and provenance](../../../../decompiled/roundtrip-candidates/webosr-v4/evidence/report.json),
[safety gates](../../../../decompiled/roundtrip-candidates/webosr-v4/evidence/safety-gates.json),
and [all selected hashes](../../../../decompiled/roundtrip-candidates/webosr-v4/evidence/final-selected-classes.json).

## Three bounded experiments

| Experiment | Source compilation | Strict original comparison, all 37 |
| --- | --- | --- |
| 1 — existing frame pass on saved cycle-3 classes | None; all 37 reused after SHA validation | 33 MATCH / 2 MISMATCH / 2 UNRESOLVED |
| 2 — one FunctionBus source experiment, followed by the same proven frame pass | All 27 sources; all 37 classes emitted | 34 MATCH / 1 MISMATCH / 2 UNRESOLVED |
| 3 — synthetic bridge Exceptions metadata | None; experiment-2 output reused by SHA | 35 MATCH / 0 MISMATCH / 2 UNRESOLVED |

Exactly one new wrapper compilation, two applications of the already-proven
fixed frame policy to distinct candidate batches, and one bridge-attribute
transformation ran. These are three hypotheses/experiments, not three compiler
invocations. The experiment-2 plain-javac comparison is preserved separately.
No compiler namespace or synthetic-name restoration stage was necessary.

The actual compiler is **Temurin javac 17.0.19 with `--release 16`**, explicitly
**not an actual-JDK-16 compiler proof**. All class versions remain major 60,
minor 0. Compilation used `-proc:none -implicit:none -g:none -encoding UTF-8`,
an empty user classpath/sourcepath, and `-h` for all nine JNI headers. Neither
the original JAR nor copied original classes supplied compiler dependencies.
The frame tool runs on actual JDK 25 using its existing cached compiled tool
classes; that launcher is distinct from the actual JDK17 wrapper compiler.

The cycle-3 report and 37 saved compiled class hashes are preserved in
`W/evidence/reports/baseline-v3.json` and `saved-37-provenance.json`.
Every new source compiler input is linked to the cycle-3 raw/overlay source and
its recorded SHA in `experiment-02-source-linkage.json`. The original 27-source
compiler command is copied as `compiler-baseline.json`; each newly executed
command has an exact command record, start time, exit record and log under
`W/evidence/commands/`. All strict reports are preserved without schema edits
under `reports/`; formatted derivatives are clearly separate under
`readable-reports/`. No completed compiler, transform or oracle call was
repeated after the server interruptions.

## Five targeted classes

| Class below `com/moonsworth/webosr/` | Candidate change and result |
| --- | --- |
| `NativeHandle` | Fixed candidate-only liveness removes the dead receiver at the `close()` return frame. MATCH. |
| `input/Modifiers` | Same policy prunes the dead original array local in `toMask`. MATCH. |
| `javascript/FunctionBus` | Source slot/control-flow restoration plus the same frame policy. MATCH. |
| `wrappers/NativeFuture` | Remove only the `Exceptions` attributes of the two validated public synthetic bridge `get` methods. MATCH. |
| `wrappers/PromiseJS` | Same frame policy removes the dead receiver in `resolve(Object)`. MATCH. |

The candidate-only frame pass is the unchanged
`fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java`, SHA-256
`432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6`.
It accepts no original code/frame input and uses only `uniform-compact-v1`.
The full experiment-2 batch changes 95 frames and prunes 231 local slots.
Its per-class raw-byte guard permits only StackMapTable payloads and enclosing
length changes, and its internal idempotence checks pass for all 37 entries.
The unchanged raw-to-pruned verifier sees only StackMapTable differences in
resolvable classes. Its two Record results remain unresolved even in that gate;
the byte guard covers those entries, so zero unresolved in the gate is not
claimed. Instructions, constants, stacks, handlers, maxima and other attributes
are protected. The first saved-class experiment changed 96 frames / 250 slots;
its earlier output and complete reports remain retained as a separate result.

`FunctionBus` changes are in
`W/source-overlay/com/moonsworth/webosr/javascript/FunctionBus.java`. The exact
[source delta](../../../../decompiled/roundtrip-candidates/webosr-v4/evidence/FunctionBus-v3-to-v4.patch)
and [bytecode-anchored provenance](../../../../decompiled/roundtrip-candidates/webosr-v4/evidence/source-provenance.json)
retain the old/new source hashes, original javap source hash and numbered
excerpts. Changes are limited to:

- Allocate `Class` before cache-map locals; use separately assigned scoped
  instance/class cache maps instead of assignment inside the null predicate.
- Remove the duplicated boolean assignment; declare `MethodHandle` after the
  callback/static checks, matching the original local allocation order.
- Use widening `Map` casts on concrete `HashMap` receivers to reproduce original
  `invokeinterface` calls while retaining concrete frame types. No runtime
  checkcast is introduced by these source upcasts.
- Express the enum match as a positive predicate with an immediate return,
  removing the decompiler's extra conditional/unconditional jump combination.

The native/reflective behavior was not speculatively repaired. In particular,
`parameter.getParameterizedType().getClass()` remains unchanged. Native methods,
routine names, string constants and callback contracts are preserved.

The narrow new `W/bridge-exceptions.mjs` accepts only a candidate class and
requires the NativeFuture owner, both exact erased descriptors, exact flags
`0x1041` (public/bridge/synthetic), and both expected exception lists. It removes
26 bytes total, adjusts only the two method attribute counts, preserves every
Code attribute byte-for-byte and checks class framing. The receipt records all
four byte edits, removed-attribute hashes and before/after SHA values. Static
finalization independently reconstructs the final bytes from that receipt.
The unchanged experiment-3 gate reports only the two expected `Exceptions`
differences; the other 36 class files are byte-identical to experiment-2 output.
This is an explicit candidate metadata adaptation, not ordinary javac output.

## Unresolved records and unchanged JNI boundary

`handler/FileSystem$Payload` and `javascript/FunctionBus$MethodInstancePair`
remain `UNRESOLVED: unsupported class attribute Record`. Their complete final
objects are retained in `W/evidence/unresolved.json`; Record attributes were
neither stripped nor worked around, and the verifier was not modified.

Static declaration comparison covers all 37 final classes and preserves
versions, class flags, hierarchy, field declarations and method names,
descriptors and flags. This supplemental check does not replace strict failure
or establish record-component correctness.

All **56 native declarations across nine owners** preserve their names,
descriptors and flags. All **nine newly generated JNI headers** are byte-identical
to their saved cycle-3 counterparts. Both header sets and the inherited complete
JNI boundary inventory are durable; `W/evidence/jni-unchanged.json` records
every native method, final/original class hashes, header hashes and all ten DLL
hashes. The DLLs were only hashed. Original inputs, verifier, frame source,
cached frame-tool classes and ASM dependencies match their before hashes;
`protected-after.json` distinguishes additional final-only platform observations
from actual historical before/after checks.

No target class loading/execution, JNI/DLL execution, CEF/browser/client launch,
network, Git, Gradle or nested agent ran. No original/shared tool, registration,
manifest or other workstream file was edited. Coordinator commit/push remains
outside this workstream.

## Paths, recovery and final seal

All generated binary classes and temporary compiler inputs are confined to
`fabric-mod/build/deobfuscation/roundtrip-agent-webosr-v4/`:

- `experiment-01-saved37-classes/`: first saved-byte frame experiment.
- `experiment-02/all-classes/`: sole new plain-javac 37-class batch.
- `experiment-02-classes/`: source-adjusted, frame-pruned batch.
- `experiment-03-classes/`: selected final candidate batch.

The source and measurement entrypoints are `W/run.mjs init`,
`W/experiment-02.mjs` and `W/experiment-03.mjs`, executed with Node from the
repository root. They reject existing measurement destinations. These describe
the completed runs and are not commands to replay during handoff. The two
initial server interruptions preceded any command start record or binary output;
only identical static prefix files were recovered. Every actual measurement now
has a start/exit/report chain.

`node W/finalize.mjs` performs only static saved-report, source, byte, JNI and
protected-input checks and writes durable evidence. It executes no compiler,
oracle or candidate. `node W/seal.mjs` is the final write: it inventories every
authored script/source/evidence file under W and this document, excluding only
the seal inventory itself. The resulting
`W/evidence/artifacts-seal.json` records exact file sizes and SHA-256 values;
its own SHA is returned to the coordinator separately to avoid a self-hash
cycle. No authored file is changed after that seal.

Meaningful reports, diagnostics, source diff, commands and headers are outside
ignored build directories. Generated classes/JARs/DLLs are not copied into the
durable handoff. Final flags remain `sourceComplete=false`,
`runtimeComplete=false`, `fullClientComplete=false`. Structural matches do not
prove raw-byte identity, exact source recovery, JVM runtime equivalence,
native/browser parity or complete client recovery.
