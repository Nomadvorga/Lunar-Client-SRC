# EventResourceLinks — exact annotation/resource evidence

Dependency-free full-JDK-21 source launcher. Run from `fabric-mod/`; use the
existing `.java-version` pin (21.0.11). No installation, downloads, target class
loading, annotation evaluation, or original client execution.

```sh
java -Xmx1200m tools/deobfuscation/EventResourceLinks.java --self-test
java -Xmx1200m tools/deobfuscation/EventResourceLinks.java --bytecode-dir build/deobfuscation/bytecode --annotation-dir docs/generated/class-annotations --lambda-sites docs/generated/lambda-links/invokedynamic-sites.csv --output docs/generated/event-resource-links
```

Use `& "$env:JAVA_HOME/bin/java.exe"` in PowerShell if needed. First generate
BytecodeIndex, ClassAnnotationIndex and LambdaLinks artifacts using their
documented commands. This join does not run those tools itself.
Gradle `eventResourceLinkChecks` runs the synthetic fixtures offline as part of
`check` / the project's existing `make test` after setup, without original inputs.

## Inputs and integrity

Seven explicit input files:

- BytecodeIndex `classes.csv`, `methods.csv`, `references.csv`.
- ClassAnnotationIndex `coverage.csv`, `annotations.csv`, `annotation-values.csv`.
- LambdaLinks `invokedynamic-sites.csv`.

Physical class entry/release/owner/hash must agree between the two classfile
indexes. Coverage entry sets must match exactly; a parsed annotation class must
match its bytecode class identity. Failed annotation coverage can be retained
only if its exact bytes were hashed and match; missing/different fingerprints
fail rather than mixing inputs from different JARs. Orphan/duplicate annotation
identities fail. SHA-256 of all seven files is checked before and after the join.

Class/annotation/coverage/member/reference schemas and CSV framing are checked;
the lambda table accepts extra columns but requires those used by the join.
UTF-8 decoding is strict. The 569 MB reference table is streamed; only matching
reference rows and relevant member declarations are retained.

The annotation, marker and resource base identities are exact original internal
names in the tool, justified by EventBus source `168–179` and the reviewed
`docs/deobfuscation/event-system-symbols.csv`. No simple-name or normalized-ID
matching occurs here. Literal annotation defaults and inherited/repeatable
expansion are not performed.

## Output

Output directory must be `docs/generated/event-resource-links` or a descendant.
Redirected paths and output hard-links aliasing inputs are rejected. Inputs are
read-only. The completion README is invalidated before table publication and
written last; a failed run can leave partial tables and must not be consumed.
This is per-file publication, not an atomic multi-file transaction or protection
against concurrent hostile filesystem changes.

All CSVs have unquoted headers, fully quoted UTF-8/LF data, stable lexicographic
row ordering, no timestamps or machine-specific paths. Names/descriptors/offsets
are structural evidence. No arbitrary literal payloads are emitted.

| Output | Meaning |
| --- | --- |
| `events.csv` | Every explicit TriggeredBy annotation or indexed marker descendant (excluding the marker declaration itself); class access/kind, visibility, direct value, resource owner and hierarchy paths/statuses |
| `resource-methods.csv` | Four slots per explicit resource: `<init>()V`, `onEnable()V`, `onDisable()V`, `isEnabled()Z`; exact or nearest indexed superclass declarations, access/Code and lookup path |
| `reference-sites.csv` | Code operands targeting symbolic event owners and/or occurring within selected exact resource member declarations; overlapping categories identified |
| `callback-handles.csv` | Static LambdaMetafactory implementation handles whose source site is inside a selected exact resource member; upstream declaration status retained |
| `README.md` | Counters, scope, input and four output hashes; completion marker |

There is no runtime activation/dispatch/execution/event-argument-binding claim;
all corresponding flags are false. No target physical variant is guessed for
symbolic event references. The lambda table is upstream evidence, not freshly
disassembled by this join.

## Hierarchy and method boundaries

Traversal includes superclass and interfaces to find an indexed path to the
event marker/resource base. `java/lang/Object` is terminal. Cross-owner steps
require exactly one physical class definition; missing, ambiguous, or cyclic
ancestry stays unknown. No multi-release overlay is selected. A direct metadata
edge to the exact target is retained as a static path, not JVM loadability proof.

Absent annotations on abstract marker bases/subinterfaces have distinct statuses;
they are not automatically classified as broken concrete events. Invisible
annotations never become runtime-visible links. Primitive/array/void class
values do not become resource owners.

Selected method lookup follows **class superclasses only**, not interface-default
resolution, access checks, receiver types, or dynamic dispatch. Constructors are
never inherited. Missing/ambiguous/duplicate declarations are retained as
statuses. Sharing a source method with a handle does not prove that handle was
passed to a specific event registration argument.

Bounds: 250,000 physical classes; 1,000,000 top-level annotations; 10,000 retained
value nodes per relevant annotation; 256 hierarchy depth; 5,000,000 CSV data rows
per file; 64 columns; 1 Mi characters per cell / 4 Mi per record; 100,000 retained
method keys; 250,000 selected reference rows; 100,000 selected handles. Hierarchy
search remains proportional to indexed classes/ancestry; no constant-memory claim.

Exit 0: completed static-evidence join, including explicit unresolved cases, or
passed fixtures. Exit 2: invalid invocation/schema/input, unsafe output, exceeded
bound, changing inputs or fatal I/O; no completed evidence from that run.

## Verification

Offline fixtures on this Windows workspace: **41 checks passed**, including
hard-link input preservation. Cases cover visibility, abstract vs concrete
missing annotation, cross-index hashes, missing/cyclic/ambiguous hierarchy,
constructor noninheritance, exact descriptors, callback context, false proof
flags, malformed/multiline CSV, deterministic outputs, and input hashes.
They test the join, not execution of original systems. Linux execution has not
been independently verified in this session.

Actual results and source-reviewed behavior:
`docs/deobfuscation/EVENT-RESOURCES.md` and the generated completion README.
