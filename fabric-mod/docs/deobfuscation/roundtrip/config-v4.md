# Config v4: setting-store and migration support

November 29, 2026. Three bounded source experiments select six original sources
adjacent to the already proved configuration manager. The manager is neither
selected nor recompiled. The final **entire seven-class emitted set** gives
**4 MATCH, 2 MISMATCH, 1 UNRESOLVED**, zero missing entries and zero oracle errors.
The selected scope **fails**. These are separate adapted measurements; they add
**zero** entries to the ordinary-compilation ledger.

The final protected-set equality check also **fails**: an unrelated shared
`TypeAnnotationAudit.java` changed during the work. All other 263 protected files
retain their original hashes. This source was neither edited by config-v4 nor
used by its recorded commands; the evidence retains both observed hashes and
does not claim that all 264 protected files stayed unchanged.

The work continues [THIRD-CYCLE](THIRD-CYCLE.md), [config-v3](config-v3.md) and
[lifecycle-v3](lifecycle-v3.md). All authored files are new and confined to
`decompiled/roundtrip-candidates/config-v4/`, this document and the optional
ordinary `tools/deobfuscation/roundtrip-batches/config-v4.json`. Generated outputs
are confined to `fabric-mod/build/deobfuscation/roundtrip-agent-config-v4/`.

## Scope and compiler experiments

For this table only, `M` means
`com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/`;
`S` means `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/`.
The manifests and evidence retain every full internal name.

| Original source/class | Implemented support | Final strict result |
| --- | --- | --- |
| `S/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` | Recursive setting collection, profile file selection, initialization, close/save, versioned load/write, setting construction | MISMATCH, 21 exact differing facts |
| `M/ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | Version iteration, migration caching, historical module/setting identifiers, recursive name alternatives | MISMATCH, 26 exact differing facts |
| `M/ICOIIRIRRICCHHCCHRIHCHIROCOOHO$1` | Ordered registry of all 26 original migration constructors | MATCH |
| `M/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` | Migration application and module/setting name/value contracts | MATCH |
| `M/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | Migration context query contract for module and setting identifiers | MATCH |
| `M/CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | Current-version context, identifier queries and setter/getter | UNRESOLVED: original `RuntimeInvisibleTypeAnnotations` |
| `M/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/COOCOOOHIOOOOCHRIRIRORHOHIOCHR` | Preserve explicit enabled value; infer enabled from nonempty options for its original module type | MATCH after name/frame passes |

Exactly six distinct target source owners are used. There are twelve physical
target source files: six frozen byte-identical raw copies in `plain/sources/`
and six separate files in `adapted/sources/`. Diagnostic Java is tooling, not a
seventh target. No fourth source experiment was attempted.

| Experiment | Compiler input | Measured outcome |
| --- | --- | --- |
| 01, plain | Six unmodified original-name decompiled sources; original/local real dependencies | 57 javac errors, no classes |
| 02, lookup | Same six source files; three exact lookup-only collision exclusions | javac `ClassCastException` in `TransTypes.visitApply`, no classes |
| 03, adapted | Audited five-type compiler view, two type-binding source substitutions, one local-declaration repair | Compilation succeeds; all seven raw classes: 3 MATCH / 3 MISMATCH / 1 UNRESOLVED |

Each target compilation uses **actual Temurin javac 17.0.19**, under the unchanged
`OriginalRoundtrip.java` coordinator launched with **Java 21.0.11**. Its worker
uses the Java 17 launcher beside that javac. Helpers and the unchanged strict
verifier run on Java 21. Compile inputs use `-proc:none -implicit:none -g:none
--release 17`, UTF-8, an empty sourcepath and explicit source lists. Exact commands,
compiler arguments, actual diagnostics and version receipts are retained.

## Dependency completeness and source changes

Real dependencies are the original JAR, existing Guava 33.3.1-jre, fastutil 8.5.15
and Lombok 1.18.30. Existing local ASM 9.8 core/tree/commons/analysis JARs are used
only for offline tooling. Nothing was downloaded and annotation declarations were
not replaced.

The ordinary Savable interface from config-v3 is explicitly excluded: real
`io.sentry.Attachment` and `io.sentry.Hint` are absent. No stub, reporting-body
deletion or replacement dependency was introduced. The selected setting store
uses the real binary Savable contract already present in the original JAR; this
does not claim that the Savable source or its disk I/O/error-reporting body has
been recovered.

The unchanged `CompilationNamespaceView.java` builds a compiler-only view of all
17,432 real original classes. It aliases three type/package collisions and the
setting builder/factory types. Every class passes its forward/inverse canonical
identity check; no class is omitted and no access flag is changed. All seven
generated classes are then inverse-restored, with inverse/forward identity audits.
The original JAR remains explicit on the coordinator classpath; exact original
alias names are lookup-hidden so fallback cannot undo the compiler view. The view
is never a runtime replacement.

`adapted/source.patch` contains the complete source delta from the frozen plain
inputs. The setting-store builder import and factory expression bind to the two
temporary compiler types. Their exact original identities are restored after
compilation. The migration dispatcher removes CFR's unused duplicate integer:

```diff
-        int n;
-        int n2 = n = jsonObject.has("version") ? jsonObject.get("version").getAsInt() : 0;
+        int n = jsonObject.has("version") ? jsonObject.get("version").getAsInt() : 0;
```

The original stores the version once into slot 2 at PC 22 and initializes the
loop index in slot 3 at PC 33. The final dispatch method `(Object, JsonObject)Z`
has every exact method fact equal, including instructions, limits, handlers and
frames. This is a diagnostic method-level result inside a mismatching class;
there is no successful compiled baseline for the two failed earlier experiments.

## Read/write and lifecycle evidence

After inverse type restoration and candidate-only frame pruning, the setting
store's loader `(JsonObject, boolean)V` has **42 exact instruction facts**, and
the writer has **31**. Their complete method facts also agree, including frames,
handlers and maxima. Its `load`, writer wrapper, `init`, `close`, file-path
selection, child traversal and setting construction methods are exact as well.
The remaining store facts belong only to its collection helper, the helper's
typed invokedynamic linkage, one `add` call and BootstrapMethods. This advances
the lifecycle/persistence support without claiming a whole-class match.

For the concrete migration, inverse-restored diagnostics have 35 differences;
restoring its single exact synthetic method name leaves two frame facts;
pruning resolves both. Its strict result is MATCH. The registry anonymous class
and the two migration contracts already match in the raw adapted output and
remain MATCH throughout. None is counted twice.

The unchanged `RestoreSyntheticMethodNames.java` applies exactly three typed
rules: the migration callback and two dispatcher forwarding callbacks. Every
emitted class is pinned and retained, and candidate inverse serialization passes.
Two one-to-many mappings are blocked because javac shares an identical `true`
predicate between two call sites where the original has distinct helpers. The
store's callback is also blocked: original capture type is `Set`, candidate is
`LinkedHashSet`. No descriptor, helper count or body is rewritten to hide this.
`effective-name-decisions.json` distinguishes final blocked decisions from the
exporter's preliminary per-site eligibility records.

One invocation of unchanged `PruneDeadFrameLocals.java` uses its predetermined
`uniform-compact-v1` policy on all seven classes. It changes **32 frames**, prunes
**68 local slots**, and passes its raw-byte preservation and idempotence guards.
An independent unchanged-oracle comparison of named candidate versus pruned
candidate confirms that only StackMapTable facts differ across the entire set.
Neither transformer takes original instructions or frames as input.

## Remaining barriers and stop

The dispatcher still differs in assignment/null-test lowering, `ArrayList`
versus `List` invocation, positive/negative predicate branch layout, one frame
fact and deduplicated predicate identity. The store retains `LinkedHashSet`
versus `Set` invocation/capture identity and its synthetic name. Full, uncapped
original/candidate facts and all residual values are retained: dispatcher
**64 → 30 → 26** and store **27 → 27 → 21** differences across restored, named
and final stages. These counts never turn a failing strict result into a pass.

The context remains UNRESOLVED because the unchanged oracle rejects an original
method type-annotation attribute. It also has the deduplicated-helper issue.
Original annotations were neither removed nor recreated using fabricated APIs.
Future source changes are documented only as a handoff; the three-experiment
budget is exhausted.

Two failed read-only diagnostic-tool executions are retained: an ambiguous
one-to-many mapping was rejected, then JSON serialization rejected a Java Set
after writing the mapping. The fixed exporter blocks ambiguities and serializes
a List. A fresh successful export reproduced the retained mapping byte-for-byte
before any name transformation. Tool repair patches and all three receipts are
saved. These were not target-source experiments or repeated completed checks.

## Durable evidence and seal

Under `decompiled/roundtrip-candidates/config-v4/evidence/`:

- `cycle-summary.json`, `trial-*.json`, `strict-*.json`: compact selected actual
  reports, retaining every emitted result and each failure.
- `commands/`, `compiler/`, `adapted/source.patch` (in the parent scope): exact
  commands, logs, arguments, source changes and complete original/final javap.
- `*-uncapped-facts.json`, `restored-facts-and-name-correspondence.json`,
  `exact-method-contracts.json`, `residual-handoff.json`: exact parser facts,
  full differences, metadata blockers and next-cycle source guidance.
- `class-bytes/*-all-seven.zip`: byte-identical raw, restored, named and final
  candidate outputs. The ignored build directory is not the only bytecode copy.
- Namespace summaries/selected audit, restoration audit, name audit, `pruning.json`
  and `preservation-gate.json`: all-stage provenance and preservation evidence.
- `protected-before.json`, `protected-after.json`: all 264 protected files,
  including original JAR, old v3 histories, raw inputs, shared tools and concrete
  JDK/dependency binaries. `protected-delta.json` records one changed file:
  `fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java` (48,321 to 48,436 bytes).
  The other 263 entries are unchanged, including all measured inputs and invoked
  shared tools. No recorded command names the drifted tool and no invoked shared
  source references it. The initial equality assertion failed; the original
  baseline was retained and the source was not restored or modified. Attribution
  of that separate change is not established. `finalization-recovery.json` records
  the recovery; `validation.json` explicitly reports output checks passing with
  protected-set equality failing.
- `build-artifacts.json`: complete isolated-build inventory; `final-sha-inventory.json`
  is the last authored write and inventories owned sources/scripts/document/
  manifest/evidence, excluding itself. Its path and SHA-256 are returned as the seal.

`run.py` records the commands and refuses completed receipts/stale outputs;
`finalize.py` collects existing measurements and seals them. Do not replay a
completed experiment in its existing paths. The ordinary manifest intentionally
retains the failing plain scope. No Git command, network operation, Gradle build,
target/client execution, nested subagent, shared-tool edit or old-file edit was
performed. Full JVM verification, runtime equivalence, source-text identity and
whole-client parity remain unproven.
