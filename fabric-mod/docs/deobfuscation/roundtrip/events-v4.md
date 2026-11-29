# Events recovery cycle 4 — real nested enum and DebuggingEventBus frame closure

November 29, 2026. **Two newly matching postbuild classes, zero new ordinary
strict matches.** The complete original-name PRE/POST dispatch enum now passes
the unchanged `RecoveredClassVerifier` after candidate-only frame pruning. The
complete DebuggingEventBus implementation from the saved events-v2 JDK17
measurement also passes after its own candidate-only pruning. Its base and
cancellable events retain their two earlier matches.

The full EventBus still does **not** compile successfully. Its new source
configuration emits the actual nested pending record and enum, then javac exits
4 with one `cannot access io.sentry.Hint` diagnostic at the retained original
error-reporting call. The dispatcher and its lambda methods are not emitted.
Listener and pending record remain strict **UNRESOLVED**. Record representation
and original type-annotation policy have not been solved or weakened.

## Scope and all selections

Let `E` abbreviate
`com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO`, `D` abbreviate
`CRRRHIIOROHIIOHRHHHRHOHIHCROHC`, `P` abbreviate
`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, and `F` abbreviate
`OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`. Source/evidence lives under
`decompiled/roundtrip-candidates/events-v4/`; all new compiled classfiles,
compiler views, extracted inspection inputs and frame outputs live under
`fabric-mod/build/deobfuscation/roundtrip-agent-events-v4/`.

| Measurement | Source/compiler status | Selected | MATCH | MISMATCH | UNRESOLVED |
| --- | --- | ---: | ---: | ---: | ---: |
| 01 ordinary Listener native record | JDK17 exit 0 | 1 | 0 | 0 | 1 |
| 02 adapted full EventBus, all partial outputs | JDK17 exit 4; one missing real dependency | 2 | 0 | 1 | 1 |
| 02 inverse type restoration | Same two compiled outputs; no new compilation | 2 | 0 | 1 | 1 |
| 02 candidate-only frame pruning | Same two outputs; new strict gate | 2 | 1 | 0 | 1 |
| Saved DebuggingEventBus selection | Imported JDK17 result, no compiler/oracle replay | 3 | 2 | 1 | 0 |
| Saved DebuggingEventBus after pruning | Candidate-derived output; new strict gate | 3 | 3 | 0 | 0 |

Every emitted class is included at each measured stage, including both partial
outputs from the failed full-dispatcher compilation. No selected class is
missing from the original archive. `all-selected-statuses.json` contains all
new strict results and their returned differences; the imported three-class raw
selection has its complete saved `saved-debug-strict-report.json`. The ordinary
manifest `fabric-mod/tools/deobfuscation/roundtrip-batches/events-v4.json`
selects **only** the ordinary-compilable Listener record probe. It is an expected
strict failure, not a passing manifest or an adapted-dispatcher registration.

There were exactly **two** new target-source compiler invocations, below the
three-experiment maximum. Neither events-v3's completed 24-error plain trial nor
its 22-error alias trial was repeated. The third experiment was not used; no
missing Sentry type or method was fabricated to force a successful dispatcher.

## Experiment 1: complete Listener record without invented accessors

The new ordinary source is a complete native Java record whose two components
are named after the **existing** original methods, `priority()` and
`CCOHOHHOORIICIHOICHORCHOHORHOR()`. Actual JDK17 emits exactly the original six
physical method names/descriptors: constructor, three Object methods and these
two accessors. No absent original component accessor was introduced.

This is a representation probe, not faithful reconstruction of the obfuscated
fields. Its two component fields differ from the original obfuscated fields,
the ObjectMethods bootstrap labels differ, and Java emits a `Record` attribute
which the original lacks. The unchanged oracle explicitly returns
`UNRESOLVED: unsupported class attribute Record`. Complete original/candidate
field and method inventories, ASM opcode evidence and javap output remain in
`01-plain-listener-bytecode.json`, `record-inventory-validation.json` and the
corresponding logs. Unsupported parsing is never converted into zero differences.

## Experiment 2: full actual EventBus source context

The complete events-v3 EventBus source is copied into the new `adapted/` scope.
Its repaired dispatch, registration/removal, paired PRE/POST selection,
cancellation, pending replay, locking and logging bodies remain present. The
owned `setup.ps1`, `source-patches.json` and `source-before-after.json` preserve
the exact source derivation and original/new complete text.

Three explicit adaptations are made:

1. The nested pending class uses native record syntax with components named
   after its four existing accessors. Direct owner reads remain direct field
   reads, using the corresponding new component-field identities. The record
   emits exactly the original eight physical method names/descriptors. Its
   fields/bootstrap identities and new Record metadata are openly different;
   no extra original accessor is added.
2. `CompilationNamespaceView` aliases three exact original class identities into
   `recovery/eventsv4/`: the required dynamic-listener class and the two unused
   package/type collision definitions identified in events-v3. The required
   dependency remains present, with its actual members and annotations. Exactly
   four dynamic-listener source type uses change. All 17,432 original classes
   remain in the class-only view; no lookup exclusion or visibility change is
   requested. Forward/inverse canonical equality and all type visits are in
   the full namespace audit. Literal strings, methods and frames are not renamed
   or computed by this pass.
3. The existing `(Throwable, Class)V` handler receives `@lombok.SneakyThrows`,
   with the actual local Lombok 1.18.30 annotation processor explicitly enabled.
   Its original direct `throw throwable` statements remain; no helper method,
   cast-based throw or altered throws/generic contract is authored.

This one new configuration gets beyond the old Record/bootstrap source
diagnostics, emits `E/D$P` and `E/D$F`, then fails on the real `io.sentry.Hint`
dependency. The actual compiler cannot resolve `Hint` from its recorded
classpath. Attachment availability is not newly measured here. A filename
search finds no Sentry-named JAR in the repository or
the local Gradle cache; this is not a claim about the contents of every local JAR.
No network or Gradle invocation is used. The full EventBus dependency closure is
therefore **not** described as complete. Its two emitted nested classes use real
binary dependencies rather than stubs.

The fresh original javap preserves the direct-Throwable rethrows at PCs 23 and
39, absent Exceptions attribute, and original catch-all covering PCs 0–71 with
handler 74/rethrow 76. Lombok was requested in the real source experiment, but
no dispatcher class was generated. Consequently there is **no** new bytecode
proof that its sneaky-throw method or seven synthetic helper identities match,
nor a claim that later compiler phases are cleared. Synthetic-name restoration
is explicitly **NOT_APPLIED**, because no lambda-bearing dispatcher was emitted.

## Exact enum progress

Compiling the enum in its real enclosing source context restores the original
`InnerClasses` and `NestHost` facts that the events-v3 top-level `$` source could
not supply. Before pruning, the sole strict difference is `wrapEvents`'s
StackMapTable. All **94** opcode/operand facts across its eight physical methods
already agree, including `$values()`, static initialization, constructor and the
real supplier/Pair-based PRE/POST/BOTH behavior.

After inverse type restoration, one candidate-only `PruneDeadFrameLocals` pass
processes **both** emitted classes with uniform `compact` encoding. It changes
two enum frames and removes five dead local slots; the pending record is
byte-preserved by the frame pass. The tool's raw-byte guard allows only
StackMapTable attribute bytes/lengths to change, retains every emitted class and
checks idempotence. It does not read original code/frames, load target classes,
or compute new frames/maxima. A separate unchanged strict gate then reports:

- `E/D$F`: **MATCH**, all **137** strict parser facts equal, zero residual facts.
- `E/D$P`: **UNRESOLVED**, unsupported generated Record attribute.

The final enum SHA-256 is
`663192eb6afca35c3ab2619a506edddc238558adf2953a32891f51630c3f9660`;
its original SHA-256 is
`f251a6a9188262efc266192a6187f5d455e4e2c5617b0d8b51cb323baaeff940`.
This is a postbuild match from partial output of a failed adapted compilation,
not a successful full EventBus compilation or an ordinary source-only match.

## Complete DebuggingEventBus from protected prior measurement

`import-debug.ps1` revalidates every source/dependency/tool hash from the saved
events-v2 `debug-concrete-local/report.json`, its actual JDK17 compiler launcher,
all three emitted class hashes against the saved strict report, and exact
reported/emitted entry equality. It copies those bytes into a **new** owned build
directory and retains an origin receipt and before/after input protection.
The compiler and prior raw strict measurement are not rerun.

The new candidate-only pruning invocation processes all three saved classfiles.
Five DebuggingEventBus frames change and thirteen dead slots are pruned; the
base and cancellable events remain byte-identical through that pass. The raw
byte guard and idempotence checks pass. The new unchanged strict run gives
**3 MATCH / 0 MISMATCH / 0 UNRESOLVED**, including the complete DebuggingEventBus
constructor, listener-count map, pending replay, dispatch depth and class-name
helper. Its two companion matches were already known and are not counted as
new ordinary or new distinct postbuild progress here.

Across the two pruning invocations: **7 changed frames, 18 pruned local slots**.
There are two newly matching class identities: nested phase enum and complete
DebuggingEventBus. They add zero to the ordinary-compilation ledger.

## Evidence, failures and final seal

The evidence root is
`decompiled/roundtrip-candidates/events-v4/evidence/proof-01/`.

- `*-command.json`, `*-result.json`, `*-stdout.log`, `*-stderr.log` preserve
  actual executable hashes, arguments, outputs, compiler/verifier exit codes
  and failures. Target javac is actual **17.0.19**; tool launcher is actual
  **21.0.11**. Target options include `--release 17`, UTF-8, `-g:none`,
  `-implicit:none` and an empty source path; ordinary Listener uses `-proc:none`.
- `*-strict.json` retain every selected status and oracle difference. Only
  giant original-only names are omitted, with counts 17,431, 17,430 or 17,429
  retained. `*-bytecode.json` provides full physical method/field snapshots,
  every opcode/operand difference and the unchanged parser's complete facts
  where supported. Its ASM diagnostics never replace strict UNRESOLVED status.
- `namespace-view-*` and `namespace-restore-*` retain full textual audits;
  generated candidate bytes are never replaced by original inspection inputs.
- `frames-report.json` and `debug-frames-report.json` retain all class hashes,
  byte-preservation guards, changed frames, removed slots and idempotence.
- `final-result.json`, `all-selected-statuses.json`,
  `record-inventory-validation.json`, `build-artifact-inventory.json`,
  `protected-before.json`, `protected-after.json` and
  `preservation-assessment.json` retain the final result and input protections.
- `workflow-recoveries.json` records interrupted empty setup, one failed build
  of the new read-only helper (ambiguous Type import), and the PowerShell
  `Compare` alias correction. Missing checks were then performed once; no
  completed target compilation or strict invocation was replayed.
- `finalization-recovery.json` records the reporting-only timeout after record
  inventory validation and namespace-audit copies. `finalize.ps1 -Resume`
  skips those completed artifacts and continues the remaining report assembly;
  a stalled optional ZIP availability scan was stopped in only this agent's
  own reporting process and replaced with the actual saved compiler diagnostic
  and dependency hashes. No compiler, oracle or transform invocation is repeated.

The exact automatically generated root file `javac.20261129_191744.args` was
preserved byte-for-byte in this evidence root, hash
`b74ddb3ba93724e7cb2b72718ef15855adbabf8d7884de81da127f443662df24`,
with source path, byte identity and removal receipt. Only that authorized own
root occurrence was removed. No other root file is touched.

Executed owned stages were `setup.ps1`; `run.ps1 -Stage tools` (helper failure),
`tools-fix`, `plain`, `adapted`, `plain-verify`, `adapted-verify`, `restore`,
`frames-from-types`; `preserve-diagnostics.ps1`; `import-debug.ps1`;
`run.ps1 -Stage debug-frames`; and `finalize.ps1` with its reporting-only resume.
Commands and receipts are the
authoritative invocation record. Guards reject completed/uncertain calls; these
proof-01 stages must not be rerun in place.

`seal.ps1` is run **last**. Its final write is
`decompiled/roundtrip-candidates/events-v4/evidence/sha256-inventory.json`,
covering every authored source, script, document, manifest and evidence file
except that inventory itself. The build-output hash index is included in the
seal. The inventory is read back and all listed hashes checked without further
writes. Its path and SHA are returned to the coordinator, after which this agent
makes no changes.

The original archive remains SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
The strict verifier, measured prior inputs and original/raw/overlay/Fabric files
are preserved. No Git, network, Gradle, additional agent, target execution,
original opcode/frame grafting or verifier weakening is used. Strict matches
remain bounded structural results, not original-source identity, JVM execution,
behavioral equivalence or whole-client parity.
