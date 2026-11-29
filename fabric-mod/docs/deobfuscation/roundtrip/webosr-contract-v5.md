# WebOSR function callback and completion contracts — cycle 5

November 29, 2026; workstream 10. This adds a source-backed static functional
slice: function binding → Java callback routing → direct/queued invocation →
promise completion → unbinding and wrapper teardown. **15 contract checks,
3 positive controls and 12 negative controls pass.** Eight exact historical
compiler-source files and 42 selected original methods support the slice.
No target Java, JNI, native library, browser or client was loaded or executed.

The separate wrapper's saved strict result remains **35 MATCH / 0 MISMATCH /
2 UNRESOLVED, all 37 selected, selected scope FAIL**. It was copied byte-for-byte;
no wrapper compiler, bytecode transformation or strict oracle was rerun. New
ordinary MATCH entries: **none**. New adapted MATCH entries: **none**. New
main-JAR MATCH entries: **none**.

Owned durable evidence is under
[`decompiled/roundtrip-candidates/webosr-contract-v5/`](../../../../decompiled/roundtrip-candidates/webosr-contract-v5/)
(`W/`). Start with [RESULT](../../../../decompiled/roundtrip-candidates/webosr-contract-v5/RESULT.md),
[audit result](../../../../decompiled/roundtrip-candidates/webosr-contract-v5/evidence/audit-result.json),
[complete method witnesses](../../../../decompiled/roundtrip-candidates/webosr-contract-v5/evidence/bytecode-witnesses.json),
and [exact call instructions](../../../../decompiled/roundtrip-candidates/webosr-contract-v5/evidence/exact-call-witnesses.json).

## Evidence rules and boundary

Three kinds of evidence are kept distinct:

- **Supported static fact:** preserved source plus original class instructions,
  descriptors, fields, branches, or exception tables support a statement about
  the Java implementation. This does not assert that a path ran.
- **Exact call witness:** an original Java invocation instruction, with caller,
  descriptor, bytecode offset, resolved constant-pool callee, original class
  SHA-256, and saved `javap` line. There are **153 invocation sites: 144 ordinary
  invocation instructions and nine `invokedynamic` bootstrap sites**. These
  include reflection, conversion and helper calls; they are not 153 JNI calls.
- **Unresolved native semantics:** a native declaration or Java callback
  interface cannot prove DLL registration, callback execution, return meaning,
  reference retention, attachment, thread, or object ownership. The list of
  witnessed native-to-Java callback executions is deliberately empty.

The slice starts with a caller holding a `Browser`, a `WebEngine`, and a
`FunctionBus`. `WebEngine.createBrowser(BrowserConfig)` declares a `Browser`
return. `Browser(long)`, `WebEngine(long)`, and `PromiseJS(long)` are private Java
constructors. The slice does not prove which native operation constructs them,
whether creation returns null, or that a handle is a native pointer. Source
references below are relative to `W/sources/com/moonsworth/webosr/`; `J:` means
line numbers in the hash-bound historical
`webosr-v3/evidence/original/original-javap.txt`. `@` denotes bytecode offsets.
All selected method bodies are retained as decoded evidence, not only the short
witnesses quoted here.

## Functional path and exact call witnesses

| Phase | Supported Java contract | Source and exact original evidence |
| --- | --- | --- |
| Declare binding | `Browser.bindFunction(String, FunctionJS)` and `unbindFunction(String)` are public instance native methods returning `void`. The Browser Java body stores no callback reference and supplies no wrapper-level handle check. | `wrappers/Browser.java:64-71`; J:6801-6815; declarations only, **no Java caller of these two native APIs is claimed**. |
| Callback ABI | `FunctionJS.invoke(PromiseJS, Browser, String, String[])` returns `void`; FunctionBus implements it. Java callback return values instead come from a subscribed method and are converted into promise completion. | `handler/FunctionJS.java`; J:1488-1492; erased descriptor retained in witnesses. Native delivery into this interface remains unresolved. |
| Subscribe | `subscribe` discovers public methods with `Class.getMethods`, keeps those with `@CallbackJS`, skips instance methods when given only a Class, and obtains MethodHandles with `Lookup.unreflect`. Access failure becomes RuntimeException. Existing cache contents are merged; reflection continues after a cache hit. Routines are keyed by annotation value. | `javascript/FunctionBus.java:45-119`; `subscribe@106` → `Class.getMethods`, `@137` → `Method.getAnnotation`, `@158` → `Modifier.isStatic`, `@187` → `Lookup.unreflect`; J:5055-5284. |
| Route | If the first string argument names a known child or routine, it replaces the target and is removed from the argument array. A child takes precedence over a routine with the same key. A missing routine returns without resolving or rejecting the promise. | `FunctionBus.java:122-144,207-209`; `invoke@36` → `Arrays.copyOfRange`, `@73` → child `invoke`; `@95 ifnonnull 99`, `@98 return`; J:5419-5519. |
| Build arguments | Too few ordinary JS arguments fail. Too many fail unless a `String[]` parameter exists. Instance receiver is prepended when needed; exact Browser and PromiseJS parameter types receive the supplied objects. A String array consumes the remaining strings; other parameters use `stringToObject`. Conversion occurs before either dispatch branch. | `FunctionBus.java:166-201`; `buildInvocationParameters@7 if_icmpge 32`, `@36 ifne 71`, `@46 if_icmple 71`, `@247` → `stringToObject`, `@273` → `PromiseJS.bindBridgeCodec`; J:5575-5715. |
| Dispatch | **`async=true` invokes immediately on the calling thread.** `async=false` adds a Runnable to the shared queue. No executor or new thread is created by this method. The annotation default is false. | `CallbackJS.java:11-16`; `FunctionBus.java:145-163`; `invoke@130 getfield async`, `@133 ifeq 172`, `@143` → `MethodHandle.invokeWithArguments`, `@186` → `ArrayBlockingQueue.add`; J:5487-5519,4036-4055. |
| Service queue | The queue is static, bounded at 4096, and drained by poll/run until empty. A WebEngine records its constructing thread as owner. `invokeIteration` drains only when owner equals current thread, then calls native iteration. A non-owner still reaches native iteration. An exception escaping a Runnable prevents that iteration call on that invocation. | `FunctionBus.java:25,30-35`; `WebEngine.java:16-27`; `<clinit>@4 sipush 4096`; `consumeMainActorQueue@3` → poll, `@15` → run, `@20 goto 0`; `invokeIteration@10 ifeq 16`, `@13` → consume, `@17` → `invokeIteration0`; J:5001-5022,6336-6348,7593-7630. |
| Complete callback | An explicit PromiseJS parameter suppresses automatic completion. Otherwise declared `void` uses `PromiseJS.resolve()`. A non-void null result calls `_resolve((String)null)`; a non-null result is serialized using the method's declared return type, then `_resolve(String)`. | `FunctionBus.java:211-224`; `completePromiseIfNeeded@4 ifeq 8`, `@7 return`, `@27/@43` → `_resolve(String)`, `@40` → `objectToString`, `@50` → `resolve()`; J:5812-5860. |
| Reject/fail | Direct and queued invocation wrap caught Throwables in RuntimeException. Invalid argument construction wraps IllegalArgumentException. These paths contain no automatic `PromiseJS.reject` call. Queue insertion is outside the direct-call Throwable handler. | `FunctionBus.java:139-163`; `invoke` exception ranges `[99,113) →116 IllegalArgumentException` and `[136,157) →160 Throwable`; lambda range `[0,18) →21 Throwable`; J:5516-5519,6296-6321. |
| Tear down | `NativeHandle.close` calls virtual destroy only if handle is nonzero, then writes zero on normal return. Browser and WebEngine supply protected native destroy. PromiseJS has its own completion lifecycle and does not extend NativeHandle or implement AutoCloseable. | `NativeHandle.java:6-22`; Browser.java:70-71; WebEngine.java:39-42; PromiseJS.java:8; `close@6 ifeq 18`, `@10` → destroy, `@15 putfield handle`, `@18 return`; J:85-112. |

The `invokedynamic` Runnable site is not mistaken for a direct native callback.
The preserved [bootstrap excerpts](../../../../decompiled/roundtrip-candidates/webosr-contract-v5/evidence/static-excerpts.json)
(J:6350-6383) connect the queued Runnable to `lambda$invoke$0` and the bridge codec
to `objectToString`. The lambda itself has exact `invokeWithArguments@5` and
`completePromiseIfNeeded@15` witnesses. Those mappings have source and saved
bytecode support; the audit's executable predicates check selected call/branch
sites and exception tables, not every BootstrapMethods attribute.

## Promise call, return and lifecycle contract

`PromiseJS` stores a **private volatile long handle** and ordinary codec/type
references. A successful completion means the native invocation returned
normally to Java; it does not prove JavaScript completion semantics.

| Public Java entry | Native call and descriptor | Ordered operations after normal native return |
| --- | --- | --- |
| `_resolve(String)` | `resolve0(Ljava/lang/String;)V` at @21 | @26 writes handle zero; @30 clears codec/type; @33 returns. |
| `resolve()` | `resolve1()V` at @20 | @25 writes zero; @29 clears; @32 returns. |
| `reject(String)` | `reject0(Ljava/lang/String;)V` at @21 | @26 writes zero; @30 clears; @33 returns. |
| `reject()` | `reject1()V` at @20 | @25 writes zero; @29 clears; @32 returns. |

All four native methods are private instance native, flags `0x0102`, returning
void. Every public entry first tests the Java handle against zero and throws
`IllegalStateException("Future already completed")` when zero. None has an
exception handler. Thus a native exception leaves the Java handle and codec
references as they were on entry to that native call. The wrapper neither clears
in a finally block nor marks completion before JNI. This is visible at
`PromiseJS.java:36-70`, J:7284-7416. It must not be generalized into a safe retry
guarantee: native partial side effects are unknown.

`resolve(T)` first checks the handle, sends null through `_resolve(String)`,
otherwise uses a codec when both codec and type are bound, otherwise accepts a
String, otherwise throws `IllegalStateException("No type serializer for ...")`.
The codec wins even for a String. An exception from the codec occurs before the
native resolve and does not complete the Java promise. Binding the codec itself
has no completed-handle guard; clearing writes both references to null.
Source: `PromiseJS.java:17-34,72-80`; J:7208-7282,7418-7451.

A volatile handle does **not** make completion atomic or synchronized.
The codec and type fields are not volatile. There is no synchronized method,
monitorenter/monitorexit, CAS, or pre-call claim step in the decoded PromiseJS
methods. Concurrent or reentrant completions can observe a nonzero handle before
the first call clears it. Sequential repeated calls after a normal completion
hit the guard. Native callbacks, reentrancy and races were not executed.

Null-valued completion (`resolve0(null)`) and no-value completion (`resolve1()`)
are distinct Java/JNI entry points. The same distinction exists for rejection.
It does not establish JS null versus undefined, error text behavior, string
encoding, native ownership transfer, or when native resources are freed.

## Conversion and ownership limits that matter to this slice

The preserved converters accept String; primitive/boxed integer, double,
boolean, float, long, short, byte and character types; enums; and UUID. Enum
input compares each constant's `toString()` case-insensitively; output uses
`Enum.toString()`. Character input requires length one. Unsupported types throw
IllegalArgumentException; this is not a general JSON/object codec. These facts
come from the complete original `stringToObject`/`objectToString` method bodies
and `FunctionBus.java:226-306`. They are readable static findings; the bounded
predicate checker is not a behavioral interpreter of every conversion.

For PromiseJS parameters, subscription records
`parameter.getParameterizedType().getClass()` as the bridge value type
(`subscribe@302` then `@305`, source line 95). This is the reflection Type
object's implementation class, **not proof of extraction of generic T**. The
original expression remains intact in the actual preserved source. No
speculative serializer or generic-type repair was made.

The Java-side ownership observations are narrower than a native ownership
contract:

- Children, routines and caches are normal strong Java maps; cached receiver
  pairs retain subscribed instances. A cache hit does not skip discovery.
  `unregisterChild` removes the named child reference. There is no Java
  unsubscribe/clear-all API in this FunctionBus source.
- The queue is static across FunctionBus and WebEngine instances. Its Runnable
  captures the bus, pair, argument array, and promise; Browser parameters are
  retained through that array when present. An engine's owner check does not
  partition the shared queue by engine. Claiming one queue per browser would be
  wrong.
- Browser Java has no reference field for the bound FunctionJS. Whether native
  bind retains a JNI global reference, how unbind releases it, and whether it can
  race with queued callbacks remain unknown.
- `NativeHandle.handle` is private and nonvolatile. Close is unsynchronized,
  clears only after successful destroy, and performs no explicit callback-map
  removal or queue cancellation. There is no evidence that closing Browser or
  WebEngine completes/cancels pending PromiseJS objects. Native cascading
  destruction, aliases, and engine/browser destruction order remain unresolved.

Duplicate String arrays or a String array before later ordinary arguments are
not rejected during subscription. A String array consumes all remaining strings
during parameter assembly, so subsequent ordinary conversion can encounter an
array access failure. Duplicate PromiseJS parameters are explicitly rejected.
Null inputs and cyclic child registrations are not validated into safe defaults.
These source-level limitations are preserved, not repaired or tested by running
the target.

## Audit implementation and controls

[`W/audit.mjs`](../../../../decompiled/roundtrip-candidates/webosr-contract-v5/audit.mjs)
is a new offline Node tool, not a Java/JNI runner. It checks source lineage and
sealed inputs, verifies the complete saved 37-entry report, reads the original
JAR as a bounded ZIP with CRC/length checks, and parses class bytes with the
unchanged cycle-4 `bridge-exceptions.mjs` **parseClass export only**. That tool's
transformation function is not invoked. A new bounded instruction decoder
resolves constant-pool fields/methods and branch targets; unsupported opcodes or
ambiguous/missing members fail closed. All 42 selected methods' flags and
instruction offset/opcode sequences are cross-checked against saved javap.
The complete sources remain exact historical compiler inputs, not newly authored
stand-ins. No candidate class bytes or ignored build directories are needed.

The 15 predicates check the specific contract sites reported in
`audit-result.json`; they are not a general Java semantics prover. Native
declaration agreement alone cannot pass the dispatch, branch, ordering,
exception-table and lifecycle checks. No new inventory of the prior 56 native
declarations or nine headers is presented as a recovery gain.

[Controls](../../../../decompiled/roundtrip-candidates/webosr-contract-v5/evidence/controls.json)
are part of the same successful audit invocation:

- Positive: original byte/source contracts; CRLF parser acceptance (PromiseJS
  method-count check); saved complete strict scope retaining both failures.
- Negative: inverted async branch in an actual in-memory class-byte copy;
  completion reordered before JNI in the decoded model; invented cleanup
  handler; queue `offer` substituted for `add`; missing-routine return removed;
  owner guard inverted; manual promise auto-completion inserted; volatile bit
  removed in an actual in-memory class-byte copy; source identity substituted;
  callback descriptor changed; unresolved record promoted in a report copy;
  truncated archive bytes.

Every negative is rejected at its expected predicate. Semantic-model controls
deliberately bypass outer identity hashes so a generic hash failure cannot hide a
missing contract check. Two controls mutate real class bytes, then parse/decode
them again. None loads those bytes into a JVM. The audit uses Node v22.22.3;
runtime executable SHA-256 is recorded without personal filesystem paths.

## Historical carry, protected inputs and final artifacts

The original WebOSR archive is SHA-256
`9e327094bbb1b96b5d064e6b69abcbeb186f2bb38aa469a63883f2b7c6895392`.
The main JAR remains
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the unchanged verifier remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Thirty-five inputs, including both archives, verifier, saved sources/reports,
historical seals, static evidence and all ten DLLs, have before/after hash checks.
DLLs were only hashed. Existing historical inventory path bases are respected.

The full two nonmatch objects are retained in `evidence/unresolved.json` and the
complete unchanged `evidence/saved-strict-report.json`:
`handler/FileSystem$Payload` and `javascript/FunctionBus$MethodInstancePair`, both
`UNRESOLVED: unsupported class attribute Record`. No new attempts were made on
them. Including the latter's source declaration does not promote its status.

The historical 35 matches include candidate-only frame/bridge adaptations from
cycle 4. This work carries their report and exact source-hash links without
repeating compilers, adapters or the oracle and without relabeling them as
ordinary javac matches. Full interpretation of those adaptation chains remains
in the sealed cycle-4 evidence. `evidence/no-replay-receipt.json` states exactly
what is carried; no old generated candidate class bytes were copied.

`evidence/invocations.json` records every new capture/audit/evidence command and
exit. Two initial capture failures (historical relative-path handling, then DLL
subdirectory selection) occurred before capture wrote evidence; both are
retained. The corrected capture, audit and excerpt preservation succeeded.
These are static tool-development invocations, **zero compiler experiments**.

`protected-hashes.json` is the final preservation result. `inventory.json` is the
terminal hash inventory of every durable owned artifact and this doc, excluding
itself; its hash is returned separately to avoid self-reference. There are no
new `.class`, JAR or DLL artifacts. `verify-seal.mjs` performs only read-only
artifact, source, input, report, control and excerpt consistency checks after
sealing; it never repeats the contract audit or any historical measurement.
No Git, delegation, downloads, native/client
execution, original-source alteration, shared edit, or historical replay was
performed. Completion flags remain `sourceComplete=false`,
`runtimeComplete=false`, `fullClientComplete=false`.
