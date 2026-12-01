# Read-only deobfuscation tools

Run from the `fabric-mod/` directory with the project's pinned **full JDK
21.0.11+10**. No additional libraries, installation or account credentials are
required. Source launchers do not load/execute the supplied client classes.
Do not point them at private profiles or logs.

## Offline tests

```sh
java tools/deobfuscation/BytecodeIndex.java --self-test
java tools/deobfuscation/NativeModuleTrace.java --self-test
java tools/deobfuscation/LinkEvidence.java --self-test
java -Xmx1200m tools/deobfuscation/ClassAnnotationIndex.java --self-test
java -Xmx1200m tools/deobfuscation/MemberAnnotationIndex.java --self-test
java -Xmx1200m tools/deobfuscation/LambdaLinks.java --self-test
java -Xmx1200m tools/deobfuscation/EventResourceLinks.java --self-test
java -Xmx1200m tools/deobfuscation/HudOffsetIndex.java --self-test
java -Xmx1500m tools/deobfuscation/EventRegistrationFlow.java --self-test
java -Xmx1500m tools/deobfuscation/SourceRecovery.java --self-test
```

These are also `bytecodeIndexChecks`, `nativeModuleTraceChecks`,
`deobfuscationLinkChecks`, `classAnnotationChecks`, `memberAnnotationChecks`, `lambdaLinkChecks`,
`eventResourceLinkChecks`, `hudOffsetIndexChecks` (1200 MiB heap) and
`eventRegistrationFlowChecks` (1500 MiB heap) in Gradle `check`, and therefore included in the
project's normal `make test` after dependency setup. They use synthetic local
fixtures, not the original JAR/source tree or any network service. Event-flow
fixtures/results stay under `build/deobfuscation/event-registration-flow-self-test/`.
HUD fixtures temporarily use `docs/generated/hud-offsets/.self-test-*/`, removed
in `finally`, without replacing extraction artifacts. Other fixture outputs stay
under `build/deobfuscation/`.

Run just the two new tasks offline from the project root, using the pinned full
JDK and already-populated project-local Gradle dependency cache:

```sh
# JAVA_HOME must point to full Temurin 21.0.11+10.
GRADLE_USER_HOME="$PWD/.gradle-user" ./gradlew --offline --no-daemon hudOffsetIndexChecks eventRegistrationFlowChecks
GRADLE_USER_HOME="$PWD/.gradle-user" ./gradlew --offline --no-daemon check --dry-run
```

Equivalent PowerShell commands (with `JAVA_HOME` set to that JDK):

```powershell
$env:GRADLE_USER_HOME = "$PWD/.gradle-user"
& "$env:JAVA_HOME/bin/java.exe" -Xmx1200m tools/deobfuscation/HudOffsetIndex.java --self-test
& "$env:JAVA_HOME/bin/java.exe" -Xmx1500m tools/deobfuscation/EventRegistrationFlow.java --self-test
.\gradlew.bat --offline --no-daemon hudOffsetIndexChecks eventRegistrationFlowChecks
.\gradlew.bat --offline --no-daemon check --dry-run
```

The dry run checks task wiring; it does not execute the full `check` suite.
Do not run `clean` before verification: it removes the large bytecode tables.

The separate `sourceRecoveryChecks` task is also included in `check`. It checks
the provenance-validated source-overlay materializer with synthetic fixtures;
the original client JAR is not a test dependency. See
[SOURCE-RECOVERY.md](SOURCE-RECOVERY.md) for the actual recovery command,
evidence schema and parser-versus-compilation limits.

The ordinary mod build and offline tests do not regenerate research artifacts.
Reproducing the actual extraction separately requires the supplied read-only
JAR and readable sources at the relative paths below.

## Full extraction

### Orchestrated audit

`DeobfuscationAudit.java` is the reproducible coordinator for the extractors
below. It runs them in dependency order, keeps each stage log, validates the
cross-artifact joins, creates one dossier and one bounded review task per
module, and preserves unresolved/static-only boundaries. It does not load or
execute original client classes and does not overwrite `docs/generated`.

Run a full audit when the supplied original JAR and readable sources are
available:

```sh
java -Xmx2G tools/deobfuscation/DeobfuscationAudit.java \
  --jar ../lunar-original.jar \
  --source-root ../decompiled/render-complete/readable \
  --apollo-root ../decompiled/render-complete/readable/com/lunarclient/apollo \
  --registry ../decompiled/render-complete/readable/com/lunarclient/apollo/mods/Mods.java \
  --asset-root ../decompiled/render-assets \
  --output build/deobfuscation/audit
```

The output contains `run-manifest.json`, stage logs, normalized artifacts,
`modules/<module>/module.{json,md}`, `unresolved.csv`, and
`modules/<module>/next-task.json`. Claims in dossiers are evidence-bounded;
`runtimeProof` remains false for static analysis. The optional asset index
reports ownership as unresolved unless a source/bytecode reference proves it.

To inspect one decompiled file without running the full pipeline:

```sh
java tools/deobfuscation/DeobfuscationAudit.java \
  --file ../decompiled/render-complete/raw/com/lunarclient/common/v1/Direction.java \
    --reference-file ../decompiled/render-complete/readable/com/lunarclient/common/v1/Direction.java \
    --source-root ../decompiled/render-complete/raw \
    --jar ../lunar-original.jar \
    --bytecode-dir build/deobfuscation/bytecode \
    --output build/deobfuscation/audit/direction
```

This verifies package/type identity, enum constants, conservative method and
field facts, `return this.value`, numeric switch mappings, raw/readable
differences, and exact JAR class-entry presence. It does not claim that the
source is a perfect decompilation or that the original class executed.

The orchestrator has its own offline fixture command and Gradle
`deobfuscationAuditChecks` task:

```sh
java tools/deobfuscation/DeobfuscationAudit.java --self-test
```

The full audit is intentionally separate from normal `make test`: it requires
the separately supplied original JAR/decompiled inputs. The self-test is
offline and is included in Gradle `check`.

### Review result verifier

An autonomous reviewer can return a JSON result for a generated
`modules/<module>/next-task.json`. `ReviewResultVerifier.java` checks the task
and module identity, rejects `runtimeProof=true`, and verifies every explicit
`path`/`artifact` evidence reference stays inside the audit root and exists:

```sh
java tools/deobfuscation/ReviewResultVerifier.java \
  --task build/deobfuscation/audit/full/modules/coordinates-<hash>/next-task.json \
  --result build/deobfuscation/review-results/coordinates.json \
  --audit-root build/deobfuscation/audit/full \
  --output build/deobfuscation/review-verified/coordinates
```

Its offline fixture is `deobfuscationReviewChecks` in Gradle `check`. Accepted
results remain review evidence; they do not edit source code, add module cards,
or promote a static claim to original runtime behavior.

### Module behavior index

`ModuleBehaviorIndex.java` is the next semantic-audit layer. It joins each
native owner to exact `methods.csv` and `references.csv` rows and scans the
corresponding readable source for conservative lifecycle/render/input/config/
network/resource tokens. It produces method, reference, source-fact and
per-owner summary CSVs. These are static candidates only; virtual dispatch,
activation, reflection and execution remain unresolved.

Its offline fixture is `moduleBehaviorChecks` in Gradle `check`. The full audit
invokes it automatically and copies its output under
`build/deobfuscation/audit/full/artifacts/module-behavior/`.

```sh
java -Xmx2G tools/deobfuscation/BytecodeIndex.java --jar ../lunar-original.jar --output build/deobfuscation/bytecode
java -Xmx1200m tools/deobfuscation/NativeModuleTrace.java --source-root ../decompiled/render-complete/readable --options-csv docs/generated/module-options.csv --json docs/generated/native-module-traces.json --csv docs/generated/native-module-traces.csv
java -Xmx1200m tools/deobfuscation/LinkEvidence.java --bytecode-dir build/deobfuscation/bytecode --module-traces docs/generated/native-module-traces.csv --symbols docs/deobfuscation/core-system-symbols.csv --output docs/generated/deobfuscation-links
java -Xmx1200m tools/deobfuscation/ClassAnnotationIndex.java --jar ../lunar-original.jar --output docs/generated/class-annotations
java -Xmx1200m tools/deobfuscation/MemberAnnotationIndex.java --jar ../lunar-original.jar --output docs/generated/member-annotations
java -Xmx1200m tools/deobfuscation/LambdaLinks.java --bytecode-dir build/deobfuscation/bytecode --module-traces docs/generated/native-module-traces.csv --output docs/generated/lambda-links
java -Xmx1200m tools/deobfuscation/EventResourceLinks.java --bytecode-dir build/deobfuscation/bytecode --annotation-dir docs/generated/class-annotations --lambda-sites docs/generated/lambda-links/invokedynamic-sites.csv --output docs/generated/event-resource-links
java -Xmx1200m tools/deobfuscation/HudOffsetIndex.java --source-root ../decompiled/render-complete/readable --module-traces docs/generated/native-module-traces.csv --output docs/generated/hud-offsets
java -Xmx1500m tools/deobfuscation/EventRegistrationFlow.java --jar ../lunar-original.jar --bytecode-dir build/deobfuscation/bytecode --lambda-sites docs/generated/lambda-links/invokedynamic-sites.csv --output docs/generated/event-registration-flow
java -Xmx1200m tools/deobfuscation/LinkEvidence.java --bytecode-dir build/deobfuscation/bytecode --module-traces docs/generated/native-module-traces.csv --symbols docs/deobfuscation/event-system-symbols.csv --output docs/generated/deobfuscation-links/events
```

In PowerShell, `java` may be replaced by `& "$env:JAVA_HOME/bin/java.exe"`.
Original inputs are never deployment dependencies of `render-hud-0.2.3.jar`.
The large bytecode tables are regenerable ignored build outputs (about 704 MB
for this JAR); `clean` removes them. Extraction commands need those inputs,
not only the committed summaries.

1. **BytecodeIndex:** class/field/method/inheritance inventory, decoded Code
   instruction operands, exception handlers, separate bootstrap linkage and
   explicit coverage/failures. See [BYTECODE-INDEX.md](BYTECODE-INDEX.md).
2. **NativeModuleTrace:** attempts every readable Java source; preserves parser
   errors, candidate-ID routes, native key/state shapes, exact lexical method
   owners and bridge invocation sites. See [NATIVE-MODULES.md](NATIVE-MODULES.md).
3. **LinkEvidence:** streams the reference CSV, verifies reviewed aliases against
   exact physical declarations, joins native candidates to constructor operands,
   and retains unmatched inventory rows. Details follow.
4. **ClassAnnotationIndex:** separate bounded class-declaration visible/invisible
   annotation decoder. Field/method/type-use annotations stay opaque. See
   [CLASS-ANNOTATIONS.md](CLASS-ANNOTATIONS.md).
5. **MemberAnnotationIndex:** bounded field/method declaration annotation,
   method-parameter annotation and `AnnotationDefault` decoder. A shortened
   parameter table is retained as `parameter_attribute[n]`; JVMS does not
   guarantee that table index aligns with a formal parameter descriptor. Type-use,
   record-component and Code annotations remain opaque. See
   [MEMBER-ANNOTATIONS.md](MEMBER-ANNOTATIONS.md).
6. **LambdaLinks:** all observed invokedynamic sites joined to exact bootstrap
   metadata/implementation handles, with unresolved targets retained. See
   [LAMBDA-LINKS.md](LAMBDA-LINKS.md).
7. **EventResourceLinks:** fingerprint-checked event annotations/hierarchy,
   resource method declarations and selected reference/handle sites. See
   [EVENT-RESOURCE-LINKS.md](EVENT-RESOURCE-LINKS.md).
8. **HudOffsetIndex:** attempted parse-only source inventory with exact lexical
   ownership, raw field syntax, anchor/delegation candidates and render numeric
   facts. See [HUD-OFFSETS.md](HUD-OFFSETS.md).
9. **EventRegistrationFlow:** original-Code normal-CFG fixed-point argument
   binding for exact registration/removal APIs, with hierarchy/exception/value
   boundaries retained. See [EVENT-REGISTRATION-FLOW.md](EVENT-REGISTRATION-FLOW.md).

### HUD/event-flow integration verification

Full Temurin 21.0.11+10 offline fixtures pass **63 HUD assertions** (11 sources,
eight modules) and **341 event-flow assertions** (26 registration fixture sites,
including an independent host `javap` oracle). The event-flow symlink fixture is
`UNAVAILABLE` under the recorded Windows account; hard-link guards are exercised.
The additional event-flow assertion catches an operation-histogram defect for
retained sites in structurally failed classes; all recognized sites now contribute
to the histogram even when argument analysis is impossible.

The supplied HUD artifacts contain **5,226** source attempts (**48** with syntax
errors), **92** modules (**28** placement-candidate / **61** no-placement /
**3** no-native-candidate), **78** placement occurrences and **1,612** numeric
facts. Raw field facts (**1,620**) are not placement evidence; runtime HUD
restoration claims remain **zero**.

The event table's **1,228** rows are **1,114** recognized API sites plus **114**
unresolved hierarchy candidates. Its disjoint dataflow statuses are **1,037**
joint bindings, **39** unresolved arguments, **39** unresolved methods and **113**
unresolved hierarchies. The 39 unresolved-method rows comprise **38 recognized
sites plus one hierarchy candidate**. Thus recognized sites without joint
bindings total **77**, and all unbound retained rows total **191**. The broader
API-candidate inventory has **1,264** rows, including **36** excluded unrelated/
shadowing declarations. All seven runtime proof flags remain false. See the
event-flow guide for the exact cross-tabulation and hierarchy reasons.

Integration audits verified the HUD CSV/report row counts and all eleven guide
hashes, plus all eight event manifest hashes, seven report artifact hashes and
8,596 false runtime-proof cells. These are audits of supplied artifacts; full
original-input extraction was not repeated during integration. The histogram
fix does not change these supplied counts: their structurally failed class count
is zero, so regeneration was unnecessary.

## LinkEvidence contracts

All four CLI arguments are required. Unknown/duplicate arguments fail. The
output must be `docs/generated/deobfuscation-links` or a descendant of that
task-owned directory. Redirected output paths and targets aliasing read-only
input files are rejected. Invalid evidence fails rather than inventing a match;
outputs are not transactionally published, so discard partial output after a
failed run and rerun with valid inputs before consuming it.

Inputs:

- Bytecode directory: `classes.csv`, `methods.csv`, `fields.csv`, `references.csv`
  with BytecodeIndex headers. The large references table is streamed.
- Module traces: `moduleId`, `candidateClass`, `source`, `status`. Module IDs
  must be nonempty/unique; a candidate must have an exact top-level source
  identity. Nested/local candidate binary names are not guessed.
- Symbol catalog: `kind,owner,name,descriptor,alias,source,startLine,endLine`.
  Class rows use JVM internal owners and empty name/descriptor. Member rows
  refer to a **preceding class alias** in their owner column, with exact member
  name/descriptor; empty source inherits the class source. Aliases are unique
  identifier-shaped descriptive labels; paths/ranges must be portable/valid.
  Exactly one physical bytecode declaration must match each alias. Source
  ranges/alias meanings are reviewed manually, not certified by the join.

Outputs (all CSV fields quoted, LF, UTF-8, no timestamps/absolute paths):

| File | Meaning |
| --- | --- |
| `module-constructions.csv` | Actual `invokespecial <init>` operands targeting candidates; exact registry owner/method/descriptor separated from other callers |
| `module-coverage.csv` | Sorted inventory rows, bytecode presence and constructor counts; unmatched retained; behavioral completion false |
| `core-system-links.csv` | Operands with an exact reviewed source/target **member**; class-only aliases do not expand to every unnamed member |
| `verified-symbols.csv` | Expanded owners, exact descriptors, source ranges, one declaration each; meaning evidence manual; original-name recovery false |
| `README.md` | Counts, SHA-256 of all six input files, interpretation limits |

Fixture assertions include multiline/escaped/malformed CSV, exact registry
owner/name/descriptor rejection, wrong member descriptor rejection, unmatched
preservation, duplicate-ID rejection, all input hashes preserved, and repeated
byte-identical output. No fixture result asserts original runtime behavior.

## Current evidence and deployment

Start at `docs/deobfuscation/README.md` for actual coverage and limitations,
`docs/deobfuscation/CORE-SYSTEMS.md` for reviewed behavior, and
`docs/generated/deobfuscation-links/README.md` for actual input fingerprints.
The CSV/JSON/Markdown artifacts are the portable deliverables; the tools
can regenerate the large local index. Original JAR/assets are not newly copied
or licensed for redistribution by this analysis.

Static constructors can be gated/unreachable. ID matching, exact declaration
validation and Code operands are not resolved virtual dispatch, runtime
activation or complete behavioral deobfuscation. Annotation/generic attributes
remain explicitly opaque in BytecodeIndex; ClassAnnotationIndex separately
decodes class-declaration annotations and MemberAnnotationIndex decodes bounded
member/parameter annotations and defaults. Type-use, record-component and Code
annotations remain opaque. Full source parsing also includes recovered error
trees, never silently repaired sources.
