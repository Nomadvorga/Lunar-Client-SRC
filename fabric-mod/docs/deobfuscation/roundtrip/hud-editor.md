# HUD editor primitives: original-name roundtrip candidates

The batch contains the original direction enum and ten-anchor enum. It adds no
geometry, port code or stubs. The direction enum has a completed selected-scope
strict match. The anchor enum compiles with the integrated classpath filter but
retains one strict stack-map mismatch. The two-class batch is **not a match**.
The coordinator's unchanged `OriginalRoundtrip.java` now compiles both sources
using the manifest's explicit lookup exclusion. Its final two-class result is
`VERIFICATION_FAILED`; the separate candidate-local direction manifest returns
`STRUCTURAL_MATCH` with the same compiler and oracle.

All paths below are repository-relative. Define the exact internal owner prefix:

```text
H = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
D = H/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
A = H/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
```

Expand `H` literally. The selected entries are `D.class` and `A.class`.

| Entry | Original SHA-256 | Strict result after scoped compilation |
| --- | --- | --- |
| D | `4230961b57146d6a4fb5ef05a00699e23abc91cf4dde1b7a9dce5adab1a4e158` | MATCH |
| A | `ff9a8dba8adafdec9bf7ec8531ac8e9e1be1a5b74a963b7d7efacadbb579d062` | MISMATCH: final `fromId` stack-map frame |

## Sources and evidence

Candidates reside under `decompiled/roundtrip-candidates/hud-editor/sources/`.
The batch manifest is
`fabric-mod/tools/deobfuscation/roundtrip-batches/hud-editor.json`.
Both original classfiles have minor version 0, **major version 61**; therefore
the manifest uses **release 17**, rather than the example release 8. Compiling
to release 8 would itself differ from the supplied original classfile version.

The shared manifest still selects both classes. Its only integration change is
one proven `hiddenClasspathClasses` entry:

```text
com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
```

The byte-identical pre-update manifest is preserved at
`decompiled/roundtrip-candidates/hud-editor/evidence/hud-editor-manifest-before-filter.json`
with SHA-256
`d5094d30092b4419fb24f9eb0765b95e29e1f8e887025d01ac6acad8fccb55bb`.
The updated manifest SHA-256 is
`d07f587028281d813f91047d0dd2bb078e78c3839fc52d30d8001d6af67ffb81`.
The optional one-class manifest is
`decompiled/roundtrip-candidates/hud-editor/hud-direction.json`; no additional
shared manifest allocation was used.

Recovery used the unchanged `render-complete/raw` and `render-complete/readable`
files at these exact original owner paths, the three HUD documentation files,
and `javap -v -p -c -s` on `lunar-original.jar`. PCs below are decimal offsets
inside the named method's original Code, not file offsets:

| Owner / method | Original Code PCs | Recovered fact |
| --- | --- | --- |
| D `<clinit>()V` | 0–81 | TOP/BOTTOM/MIDDLE/LEFT/RIGHT order; `top`/`bottom`/`middle`/`left`/`right` IDs |
| D constructor | 0–11 | Enum superclass initialization followed by final `id` assignment; `lombok.Generated` retained |
| D `id()` | 0–4 | Direct field return |
| D `values`, `valueOf`, `$values` | 0–9, 0–9, 0–34 | Compiler-generated enum methods; no replacements or extra API |
| A `<clinit>()V` | 0–220 | All ten IDs and ordered direction arguments |
| A bottom-center L/R setup | 148–189 | L uses RIGHT/BOTTOM; R uses LEFT/BOTTOM |
| A constructor | 0–23 | `id`, `horizontal`, `vertical` writes and retained generated annotation |
| A `id`, `toString`, getters | 0–4 each | Direct original field reads; generated getter annotations retained |
| A `fromId(String)` | 0–41 | Ordered array iteration; input `String.equals(id)`; first match or null |
| A `fromId` StackMapTable | frame at PC 40 | Original full frame has no locals; rebuilt chop frame retains the input String |

Candidate edits are source presentation and unambiguous name resolution:
removed CFR banners/empty trailing static blocks, renamed local parameters,
expressed the original `ifeq`/early-return loop as a positive `if`, and fully
qualified the direction field/signature types with static imports for its
constants. Qualification is necessary because the implemented original
interface also defines an inherited nested type named
`OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`. No IDs, order, owner names, method descriptors,
null handling, annotations or math were changed.

The existing local Gradle cache supplied the real `lombok-1.18.30.jar`; a
byte-identical copy is under this candidate's `dependencies/` directory and is
listed in the manifest. It supplies the original CLASS-retained `Generated`
annotation. Annotation processing is disabled. This is not a stub dependency.

## Checks and retained failures

Full classfiles, diagnostics and verifier reports are under
`fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor/` (P below).
A compact durable copy is at
`decompiled/roundtrip-candidates/hud-editor/evidence/evidence.json`; it retains
the original entry count/JAR hash, every selected entry's hashes/status/differences,
compiler/verifier commands, method PCs, input hashes and limitations, without
the large original-only name lists. The pre-integration durable evidence is
preserved as `evidence/evidence-before-integrated-filter.json` within the
candidate. P contains historical `evidence.json` and the current
`integrated-evidence.json`. Raw/readable/overlay/JAR and shared tools remain
untouched. No applicable `AGENTS.md` was found in this workspace or its parent
directories. No Fabric build, runtime changes, Git changes or nested agents
were used.

| Check | Result / retained artifact under P |
| --- | --- |
| Initial direct javac compile | Exit 1, 24 errors; `compile-attempt-1.log` |
| Initial filtered compile | Exit 1, 20 errors from inherited nested-type shadowing; `compile-attempt-2.log` |
| Qualified two-enum filtered compile | Exit 0; `compile-attempt-3.log`, `classes-attempt-3/` |
| Unchanged verifier on both compiled classes | Exit 1: selected 2, matched 1, mismatched 1, unresolved 0; `verifier-attempt-3.json` |
| Independently compiled D only | Exit 0; `compile-direction.log`, `classes-direction/` |
| Unchanged verifier on D only | Exit 0: selected 1, matched 1, mismatched 0, unresolved 0; `verifier-direction.json` |
| Historical direct javac on the current Java sources | Exit 1; unfiltered class/package collision; `compile-attempt-4.log` |
| Integrated shared two-class manifest, explicit one-class exclusion | Compile exit 0; verifier exit 1; selected 2, matched 1, mismatched 1; `integrated-hud-editor-jdk17/report.json` |
| Integrated candidate-local direction manifest, same exclusion | Compile/verifier exit 0; selected 1, matched 1; `integrated-hud-direction-jdk17/report.json` |

The original JAR contains a class whose binary name is the selected source
package name. Ordinary javac rejects that package with `clashes with class of
same name`. The historical experiment `CompileHudEditor.java` is now preserved
at `decompiled/roundtrip-candidates/hud-editor/tools/CompileHudEditor.java`,
byte-identical to its P copy (SHA-256
`64578e75a3c5b2b559c5774c2ee174622dd75f90c9186f7e73f3f228d54a61fb`).
That experiment configured three exact parent-class exclusions, while its logs
observed only `H`. The integrated shared and direction manifests request only
that one proven exclusion; both current compile logs observe exactly it.

The coordinator's `OriginalSourceCompiler.java` implements the lookup filter.
Neither shared tool was edited here. The original JAR/classpath bytes stay
unchanged, and no generated classfile rewriting or target loading/execution
occurs. The historical unfiltered javac error is no longer the integrated
manifest's compile result: its current compilation succeeds.

Historical compilation used Temurin JDK 17.0.19, `--release 17`, `-proc:none`,
`-implicit:none`, and an empty `-sourcepath`, in a JVM bounded to 512 MiB.
The unchanged `RecoveredClassVerifier.java` ran separately with `-Xmx512m`.
The complete compiler invocations are recorded as JSON beside each log;
`verifier-direction-command.json` records the standalone passing verification.
The original disassemblies were produced with the installed JDK 25 javap,
bounded to 256 MiB; version outputs are retained.

The final integrated runs launch `OriginalRoundtrip.java` with Temurin JDK
21.0.11 and explicitly select
`C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe`.
With the filter enabled, the coordinator runs its compiler worker on the
selected JDK 17's sibling Java launcher/ToolProvider compiler. The reported
compiler is `javac 17.0.19`. Compile and verifier JVMs are bounded to 768 MiB;
flags include `--release 17`, `-proc:none`, `-implicit:none`, `-encoding UTF-8`,
`-g:none`, and empty sourcepath. Full commands and selected results are in the
durable evidence; full reports and generated classes stay in the two new P
output directories named above. Input hashes, including shared tools and both
unchanged Java sources, were checked.

The anchor failure is exactly
`method/["fromId","(Ljava/lang/String;)L` + expanded `A` +
`;"]/Code/StackMapTable`: the original final frame is tag 255/full_frame with
empty locals; javac emits tag 248/chop_frame retaining the original String
parameter. Both historical and integrated verification report no other
differing facts for A. The Java sources were not changed for integration;
no additional source-shape experiment was adopted. No frame
rewriting, verifier weakening or successful-equivalence claim was substituted.

The completed D proof is strict structural equality under
`resolved-class-structure-v1`, not source identity or general JVM behavioral
equivalence. It leaves 17,431 original-only class entries unverified. The full
two-class candidate scope still fails strictly. The integrated one-class
direction manifest provides a reproducible completed strict unit; the shared
manifest continues to retain the anchor failure honestly.
