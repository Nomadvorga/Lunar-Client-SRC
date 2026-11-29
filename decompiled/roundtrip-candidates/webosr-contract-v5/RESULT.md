# Workstream 10 result — WebOSR callback contracts v5

**Complete: one bounded source/bytecode-backed functional slice**, covering
Browser function binding declarations, FunctionJS delivery ABI, FunctionBus
routing/arguments/direct and queued dispatch, WebEngine queue service,
return-to-PromiseJS completion and rejection, and wrapper teardown/ownership.
Native-side behavior is explicitly unresolved.

- New ordinary MATCH entries: `[]`.
- New adapted MATCH entries: `[]`.
- New main-JAR MATCH entries: `[]`.
- Historical separate-JAR scope reused unchanged: 37 selected, 35 MATCH,
  0 MISMATCH, 2 UNRESOLVED; selected scope remains FAIL.
- Complete selected failures: `com/moonsworth/webosr/handler/FileSystem$Payload.class`
  and `com/moonsworth/webosr/javascript/FunctionBus$MethodInstancePair.class`;
  both `unsupported class attribute Record`. Full objects are preserved.
- New wrapper/compiler/oracle/transform invocations: **0/0/0/0**.
- Target Java class loading/execution, JNI/native/browser/client execution: **none**.

The new offline Node audit passed **15 contract predicates, 3 positive controls
and 12 negative controls**, with eight exact historical source files and
42 selected original methods. It retains **153 invocation sites**: 144 ordinary
Java invocation instructions and nine bootstrap call sites. These are static
instruction witnesses, not observed runtime calls or 153 native calls. Native
callback execution witnesses: **none**.

Useful findings: async=true invokes on the incoming caller's thread; async=false
uses a static bounded queue shared across engines; only queue draining is gated
by the engine owner thread; an escaping queued error skips native iteration for
that call; unknown routines do not complete the promise; explicit PromiseJS
parameters suppress automatic completion; four JNI completion methods clear
handles only after normal native return; neither volatile handle nor base close
provides atomic completion; unbinding/closing does not have a proven Java-side
queue-cancellation contract. No speculative repair was made.

The doc/source paths below are relative to repository root. Evidence paths and
the final inventory/protected-hashes paths are relative to this candidate directory.

- `fabric-mod/docs/deobfuscation/roundtrip/webosr-contract-v5.md`: full contract,
  exact source/Javap/offset anchors, call versus declaration distinctions,
  ownership/error cases and unresolved native assumptions.
- `decompiled/roundtrip-candidates/webosr-contract-v5/sources/`: all eight exact
  historical compiler sources used as backing, including the actual FunctionBus
  and PromiseJS overlays; no replacement/stub source.
- `evidence/source-backing.json`: old selected source SHA, compiler-input SHA
  and exact preserved payload SHA links.
- `evidence/bytecode-witnesses.json`, `evidence/exact-call-witnesses.json`,
  `evidence/static-excerpts.json`: complete decoded selected methods,
  constant-pool callees, code hashes, exact saved Javap anchors and bootstrap
  excerpts.
- `evidence/audit-result.json`, `evidence/controls.json`: predicate results,
  all positive/negative controls, exact successful command and runtime identity.
- `evidence/saved-strict-report.json`, `evidence/no-replay-receipt.json`,
  `evidence/unresolved.json`: unchanged complete 35/37 historical report, explicit
  carry/no-replay limitations and both complete selected failures.
- `evidence/invocations.json`: all new scoped command outcomes, including two
  pre-write capture failures and their path-handling corrections.
- `protected-hashes.json`: all **35 protected inputs unchanged**, including the
  main JAR, separate WebOSR JAR, verifier, original static/source evidence and ten
  DLLs (hashing only).
- `inventory.json`: terminal SHA-256 inventory of every durable owned file plus
  the assigned doc, excluding itself. Its own SHA-256 is supplied in the final
  handoff separately to avoid a self-hash cycle.
- `verify-seal.mjs`: read-only final artifact/receipt consistency verification;
  it does not replay the contract audit or any historical measurement.

The new audit reuses only the sealed cycle-4 parseClass export unchanged. Two
negative controls mutate actual in-memory class bytes before reparsing; the
other semantic controls deliberately bypass outer identity guards and must fail
the specific predicate, not an unrelated hash check. No modified class is
loaded, executed or persisted. The audit is bounded and does not interpret all
Java semantics. The converters, generic PromiseJS type capture, potential
String-array placement failures and callback/native ownership gaps are
documented honestly.

No historical compiler/fixture/oracle suite was replayed. No attempt was made
on an unchanged unsupported record. No old/shared/runtime/original file was
edited, no Git or delegation ran, and no claim of new main-JAR recovery,
whole-wrapper equivalence or runtime/client completeness is made.
`sourceComplete=false`, `runtimeComplete=false`, `fullClientComplete=false`.
