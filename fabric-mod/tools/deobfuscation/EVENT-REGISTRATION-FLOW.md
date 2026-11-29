# Original-Code event registration argument flow

`EventRegistrationFlow.java` is a standalone, dependency-free **JDK 21 source
launcher**. It binds a registration invocation's exact `Class` and callback
arguments by interpreting the **original classfile Code operand stack, locals,
and normal control-flow graph**. A nearby class literal or implementation handle
is never evidence of an argument binding.

`PROVEN_STATIC_ARGUMENT_BINDING` means that every conservatively explored
entry-normal-CFG path reaching that instruction has the same symbolic Class
literal and the same exact LambdaMetafactory producer. It does **not** prove that
the source method, invocation, bootstrap, callback, registration, activation, or
event dispatch executes. All seven runtime proof columns are always `false`.

## Setup, offline test, run, deploy

Run from `fabric-mod`, using the existing `.java-version` pin, **21.0.11**.
The recorded runs used full **Temurin 21.0.11+10**. Put its `bin` directory on
`PATH`; the launcher rejects other Java feature versions. No installation,
dependency download or target class loading is involved in direct source launch.
The launcher and its embedded fixtures are the complete tool source; no new
dependency lockfile is needed. The bounded `eventRegistrationFlowChecks` Gradle
task is also part of `check`; it launches only the synthetic self-test with a
1500 MiB maximum heap.

Single offline test command, independent of the supplied JAR and CSVs:

```sh
java -Xmx1500m tools/deobfuscation/EventRegistrationFlow.java --self-test
```

Offline Gradle verification, with `JAVA_HOME` pointing to full Temurin
21.0.11+10 and the existing dependency cache populated:

```sh
GRADLE_USER_HOME="$PWD/.gradle-user" ./gradlew --offline --no-daemon eventRegistrationFlowChecks
```

PowerShell equivalent:

```powershell
$env:GRADLE_USER_HOME = "$PWD/.gradle-user"
& "$env:JAVA_HOME/bin/java.exe" -Xmx1500m tools/deobfuscation/EventRegistrationFlow.java --self-test
.\gradlew.bat --offline --no-daemon eventRegistrationFlowChecks
```

These fixture commands consume no original JAR, bytecode tables or lambda CSV.
Do not run `clean`; it removes the large bytecode tables. The README documents
the combined two-task invocation and `check --dry-run` wiring check.

Analyze the explicitly supplied original JAR and existing metadata:

```sh
java -Xmx1500m tools/deobfuscation/EventRegistrationFlow.java --jar ../lunar-original.jar --bytecode-dir build/deobfuscation/bytecode --lambda-sites docs/generated/lambda-links/invokedynamic-sites.csv --output docs/generated/event-registration-flow
```

```sh
java tools/deobfuscation/EventRegistrationFlow.java --help
```

All four extraction options are required. Empty, repeated, incomplete, and
unknown options fail. CLI output must be **exactly**
`docs/generated/event-registration-flow`, relative to the project root, or its
equivalent absolute path. A descendant or traversal to another directory fails.
Self-tests use fresh fixture directories only under
`build/deobfuscation/event-registration-flow-self-test/`, with a small
`self-test-result.json` at that root.

For deployment, copy the nine generated files together. Report consumers need
neither Java nor the original archive. From the copied output directory on Linux:

```sh
sha256sum -c SHA256SUMS
```

Regeneration needs the launcher, full JDK 21, the original JAR, and the four
consumed CSV files. It works on a clean Linux JDK without third-party libraries.
The existing project Dockerfile/runtime configuration is not part of this tool's
execution path.

Exit **0** means a completed static report, including explicit unresolved and
failed coverage rows, or passing self-tests. Exit **2** means invalid CLI/input,
index/JAR inconsistency, unsafe output, exceeded input-index bounds, changed
inputs, or fatal I/O. Completion requires both `report.json` and a matching
`SHA256SUMS`. Consult the coverage tables even for an exit-0 report.

## Explicit inputs and original-bytecode validation

The only consumed files are:

1. `--jar`: the archive explicitly named by the caller;
2. `--bytecode-dir/classes.csv`;
3. `--bytecode-dir/methods.csv`;
4. `--bytecode-dir/references.csv`;
5. `--lambda-sites`: the supplied invokedynamic metadata table.

CSV is streamed with strict UTF-8 and quoting, unique headers, required named
columns, exact record width, LF/CRLF support, and bounded cells/records/rows.
Properly quoted embedded newlines are accepted. BOMs, malformed UTF-8, bare CR,
and malformed quoting fail. Additional metadata columns are accepted and are not
interpreted. `references.csv` is never loaded wholesale.

Every physical `.class` archive entry must occur exactly once in `classes.csv`,
with the same SHA-256. A separate bounded decoder checks class owner, access,
superclass, interfaces, and **every method's exact name/descriptor/access/Code
presence/length** against those CSV declarations. Mismatches fail the run rather
than mixing indexes. Physical multi-release entries stay distinct; there is no
runtime overlay or base-version preference. Duplicate archive entries fail.

An initial archive pass establishes which declarations are structurally decoded
before hierarchy evidence is used. A structurally failed class cannot provide
hierarchy proof. Failed classes and their indexed methods/call sites remain in
coverage; their values cannot be reconstructed from reference-table adjacency.
The second pass decodes original instructions, branches, switches, exception
tables, debug lines, constant-pool references, and BootstrapMethods.

The reference table supplies a static-site retention inventory. The fresh Code
scan also discovers recognized sites absent from that inventory. Each retained
reference must match the original invocation PC, opcode, CP index, owner, name,
and descriptor before a binding is attempted. Unconfirmed indexed sites are
explicitly unanalysed. Original-only and index-only counts appear in the report.

## Exact registration catalog

Owners come from `docs/deobfuscation/core-system-symbols.csv` and
`docs/deobfuscation/event-system-symbols.csv`. Their readable source bodies were
reviewed under `../decompiled/render-complete/readable/`. These catalogs and
sources informed the embedded exact catalog; they are not extra runtime inputs.
`api-declarations.csv` expands every owner and descriptor and verifies all **16**
catalog slots against original declarations.

In the table, `O = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`,
`Q = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`,
`C = java.lang.Class`, `U = java.util.function.Consumer`, and
`R = java.lang.Runnable`. Every signature returns `void`.

| Declaration alias | Exact method and ordered arguments | Operation |
| --- | --- | --- |
| NativeModuleBase | `handle(C,U)`, `O(C,U,int)` | REGISTER |
| NativeModuleBase | `Q(C,R)`, `Q(C,R,int)` | REGISTER_RUNNABLE |
| ModuleSubscriptionScope | `handle(C,U)`, `O(C,U,int)` | REGISTER |
| DynamicResourceBase | `handle(C,U)`, `O(C,U,int)` | REGISTER |
| DeferredListenerBatch | `O(U,int,C)` | DEFERRED_ADD |
| EventBus | `Q(C,U)`, `Q(C,U,int)` | REGISTER |
| EventBus | `O(C,R)`, `O(C,R,int)` | REGISTER_RUNNABLE |
| EventBus | `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(C,U)` | UNREGISTER |
| EventBus, private helper | `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(C,U,int)` | REGISTER_INTERNAL |
| EventBus, private helper | `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(C,U)` | UNREGISTER_INTERNAL |

Source review ranges: NativeModuleBase **224–241**;
ModuleSubscriptionScope **142–155**; DynamicResourceBase **169–174**;
DeferredListenerBatch **24–26, 62–67**; EventBus **42–107**.
The identically named two-argument removal and three-argument private
registration helpers have different descriptors and different operations.

Invocation CP owners can be concrete subclasses. Recognition first requires the
exact method shape, then follows the unique physical superclass chain and stops
at its **first exact declaration**. A concrete override or hidden static method
outside the catalog is an `OTHER_EXACT_DECLARATION`, not a base-API match.
Inherited private declarations and static calls to instance APIs are rejected.
Missing/ambiguous physical owners, cycles/depth bounds, interface hierarchy and
maximally-specific-interface fallback remain unresolved. Interface defaults are
not silently substituted for the five catalog owners.

This is **declared-method resolution evidence**, not proof of virtual override
selection, `invokespecial` execution semantics, access checks, receiver type, or
runtime dispatch. `api-candidates.csv` retains all catalog-shaped invocation
operands, including excluded unrelated/shadowing declarations.

## Value and CFG semantics

- Stack values have explicit `I`, `F`, `J`, `D`, or reference categories.
  Category-2 values occupy two local slots and two stack units. Local overwrites
  invalidate overlapping wide values; a wide tail cannot be loaded as a value.
- Constants, loads/stores, all six dup forms, swap/pop, fields, arrays, ordinary
  invokes, invokedynamic, casts, conversions/arithmetic, branches, switches,
  wide locals, allocation, monitor operations, and returns have checked category
  effects. Arithmetic/conversion results have unknown symbolic values.
- A worklist reaches a monotone CFG fixed point. Every conditional successor and
  every switch target is explored, without assuming branch predicates. Loop
  backedges participate in the same merge. No first-visit or incomplete-frame
  result is emitted as proof.
- A merge retains a Class or callback fact only when its complete symbolic value
  is identical on every incoming analysed frame. Differing producers remain
  unknown even if their implementation handles happen to match. Undefined or
  incompatible locals become unusable; incompatible stack height/categories fail
  the method. Final site arguments are read **after** convergence.
- An exact Class literal requires an internal unique physical owner (or exact
  source physical context). External or ambiguous element classes remain unknown.
  Primitive-array Class literals are structural literals. There is no external
  class lookup, reflection, or class initialization.
- Parameters, all fields including final/static fields, array elements, ordinary
  call returns, new objects, dynamic constants, and unsupported symbolic
  calculations are unknown. There is no heap tracking, wrapper inlining, caller
  substitution, constructor execution, or interprocedural return analysis.
- Strings are always unknown/redacted. Original string/concat recipes and numeric
  constant inventories are not exported. An integer is emitted **only** when it
  reaches the exact recognized explicit priority argument unchanged and invariant.
  No default priority is inferred for a two-argument call. A wrapper's own `100`
  can be reported only at its actual three-argument invocation.
- Any exception-handler table makes the **entire method**
  `EXCEPTION_FLOW_UNANALYSED`, including calls before the protected region. No
  normal-only result is promoted across an ignored catch/finally path.
- `jsr`/`ret`, malformed/reserved instructions, stack/local errors, malformed CFG,
  unsupported categories, and frame/iteration bounds invalidate the whole method's
  bindings. Unreachable instructions remain in static coverage without a frame.
  This is a bounded abstract interpreter, not a complete JVM verifier.

Partial argument facts can be retained when the method analysis is complete:
for example an invariant Class with a field-sourced callback. A joint proof
requires both exact facts. Unknown priority does not invalidate an otherwise
exact Class/callback pair; its own status remains unresolved.

### Exact LambdaMetafactory linkage

Bootstrap resolution is local to the **physical source entry** and bootstrap
index. The bootstrap handle must be `invokeStatic` on exact owner
`java/lang/invoke/LambdaMetafactory`, with exact `metafactory` or
`altMetafactory` name and JDK descriptor. Static arguments 0 and 2 must be method
types; argument 1 must be a direct method MethodHandle of kind 5–9. Constructor
handles require `<init>` and void return. Alternate-metafactory flags and optional
marker/bridge counts are checked from original CP integers, without exporting
those integers. Unknown flags or malformed layouts remain unknown.

The producer must return the exact supported Consumer or Runnable interface,
with matching SAM name/descriptor. Its physical entry/class/source method/
descriptor/PC, CP/bootstrap indexes, invoked name/descriptor, implementation
owner/name/descriptor/kind, and exact-source/static-handle metadata must agree
with the supplied lambda-sites row. There is no archive-global index or
simple-name lookup. A missing or mismatched row yields an explicit unknown.
The callback producer identity includes the original instruction PC, not just
the implementation method. Captured values, type adaptation, successful JVM
bootstrap linkage, and implementation execution remain unproven. Upstream target
declaration status is retained separately from argument binding.

## Outputs and preservation

All CSVs have unquoted headers, fully quoted UTF-8 data cells, LF termination,
exact JVM internal names/descriptors, and decimal structural offsets. Debug lines
come from the original LineNumberTable, not the readable source's line numbers.

| Artifact | Contents |
| --- | --- |
| `registration-sites.csv` | Source physical entry/class/method/descriptor/PC/debug line; original opcode/CP operand; operation and API/declaration/hierarchy evidence; zero-based argument indexes; Class value/status/reason; callback producer PC/CP/bootstrap and implementation handle; priority/status; joint dataflow status/reason; seven false proof flags. Includes unresolved hierarchy candidates explicitly labelled as such. |
| `api-candidates.csv` | Every exact catalog-shaped invocation operand in the supplied reference inventory, including unrelated/shadowing declarations and hierarchy boundaries. |
| `api-declarations.csv` | Every embedded catalog slot, ordered argument positions and original declaration/access evidence. |
| `class-coverage.csv` | Every physical archive class, SHA-256, byte size, parse/index status, method/site totals and failure reason. |
| `method-coverage.csv` | Every method, including no-Code/failed/zero-site methods, instruction count, site count, CFG status, visits, steps and reason. |
| `boundaries.csv` | Every failed/unresolved method and every site lacking a joint Class/callback proof. |
| `report.json` | Completion/preservation flags, coverage/status/reason/API histograms, bounds, and hashes/sizes of all five inputs and seven data/guide artifacts. |
| `README.md` | Self-contained generated usage, interpretation, actual counts and input hashes. |
| `SHA256SUMS` | Hashes of the six CSVs, README and report; excludes itself to avoid self-reference. |

Classes are processed by physical entry, methods in original declaration order,
and registration rows by exact physical-entry/method/descriptor/PC key. PC keys
sort lexicographically; sort their numeric column when reconstructing instruction
order. Candidate rows preserve the supplied inventory order. Runs on unchanged
inputs are byte-identical. No timestamps or machine-specific input paths are
exported.

`recognized_api_sites` and the `api:*`/`operation:*` histograms count recognized
instruction sites, including retained sites whose source class cannot be decoded.
`site:*` histograms describe dataflow status across retained registration rows,
including unresolved hierarchy candidates. The `recognized_sites` columns in
class/method coverage are legacy names for **all retained site rows in that
scope**, including hierarchy candidates; they are not the same filter as the
report's `recognized_api_sites`.

Inputs are hashed before parsing, after analysis, before publication and again
after publication. Existing output ancestors/files reject symlinks/junctions;
physical-identity checks reject hard links to **any** consumed input or between
known outputs. Inputs cannot live inside the output directory. Only nine known
output files are replaced; other directory contents are not deleted.

All output is staged in a fresh owned subdirectory. Completion markers are
invalidated before replacement; the manifest is moved last. Publication is not a
transactional directory rename: an I/O failure may leave partial data, which must
not be consumed without valid completion markers/hashes. A failed prepublication
run may leave a previous completed report. A detected postpublication input
change removes both completion markers.

Bounds: class **64 MiB**, classfile major **45–65**, Code **65,535 bytes**;
**4,096** locals/stack slots each, **2,000,000** potential frame cells per method,
**200,000** worklist steps, superclass depth **128**; **250,000** indexed physical
classes, **1,000,000** methods, **500,000** lambda/registration sites; CSV
**1,048,576 chars/cell**, **4,194,304 chars/record**, **64 columns**,
**2,000,000 records/file**. Exceeded method bounds are unresolved; exceeded
input/index bounds are fatal. No bootstrap/condy evaluation occurs.

## Recorded validation and supplied-data result

Offline self-tests: **PASS — 341 assertions**, **26 registration fixture sites**,
compiled with the host JDK 21 compiler. The independent host `javap` tool checks
fixture invocation PCs/CP indexes/opcodes and category-2 instructions in memory;
no original javap dump or original literals are written.

Fixtures cover multiple Class/callback values in one method, unrelated nearby
values, positional batch arguments, stores/loads, identical/differing branch
merges, different producers with identical handles, loop invariants and changing
loops, switches, try/catch, parameter/field/external/interprocedural unknowns,
overloads, inherited and overridden/static/interface owners, physical bootstrap
index reuse across classes, alternate metafactory, Runnable/captured callbacks,
category-2 local overlap and dup forms, malformed/truncated Code and classfiles,
unreachable/unanalysed static-site retention, metadata mismatch, deterministic
artifacts, input preservation, manifest hashes, malformed CSV/UTF-8, and hard-link
and traversal guards. The optional symlink-creation fixture was **unavailable**
under this Windows account; the self-test records that boundary and attempts it
on Linux as well.

Integration reproduced and fixed an operation-histogram defect: the malformed-
class fixture retained **26 recognized sites** but counted only **one** operation
because the counter ran only during successful class processing. Operation
aggregation now visits all retained recognized sites, like the API histogram.
The added regression assertion failed before the fix and passes afterward; the
failed-class fixture now counts **26 operations**: **23 REGISTER**,
**1 REGISTER_RUNNABLE**, **1 UNREGISTER** and **1 DEFERRED_ADD**.
Class failure still prevents all argument proofs from
that class. Full Temurin 21.0.11+10 with `-Xmx1500m` passes the corrected fixture.

The supplied report has **zero structurally failed classes**, so this fix does
not change its counts or artifacts and did not require regeneration. Integration
verified all eight manifest hashes, all seven report artifact hashes, all 16
catalog declaration statuses and all **8,596** false runtime-proof cells. The
following original-input run/determinism results are the delivered evidence;
full-input extraction was not repeated during integration.

Original-JAR run: **PASS**, SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Two consecutive final-catalog runs produced identical eight-artifact manifests
(and identical manifest bytes). The registration table SHA-256 is
`440bb167abcb543283cbda0b9c11e22d295fced82aad971ded6754bde7f7902b`;
the report SHA-256 is
`89af9aa7cf46defeab8e5475d47f9168fb5db197f1a5c1d47077eeb1621f204a`.

| Observation | Count |
| --- | ---: |
| Physical classes attempted / structurally failed | 17,432 / 0 |
| Methods attempted | 227,207 |
| Code methods with complete normal-CFG fixed point | 209,514 |
| No-Code methods | 12,834 |
| Methods wholly unresolved due to exception handlers | 4,859 |
| Original instructions decoded | 3,846,454 |
| Reference rows streamed / lambda metadata rows | 1,139,661 / 14,723 |
| Catalog declarations verified | 16 |
| Recognized API call sites | **1,114** |
| Additional unresolved hierarchy candidates | **114** |
| Registration table rows | **1,228** |
| Joint static Class/callback bindings | **1,037** |
| Unresolved-argument rows / exception-method site rows | 39 / 39 |
| Hierarchy-status rows outside exception methods | 113 |
| Independently exact Class / callback / explicit priority arguments | 1,048 / 1,039 / 36 |
| Original-only / unconfirmed index-only sites | 0 / 0 |

Recognized calls comprise **1,084 REGISTER**, **12 REGISTER_RUNNABLE**,
**1 DEFERRED_ADD**, **2 REGISTER_INTERNAL**, **13 UNREGISTER**, and
**2 UNREGISTER_INTERNAL**. The batch add is parameter-sourced and remains
unresolved. The exception-site count includes one unresolved hierarchy candidate.
The exact disjoint cross-tabulation from `registration-sites.csv` is:

| `dataflow_status` | Recognized API sites | Additional hierarchy candidates | All retained rows |
| --- | ---: | ---: | ---: |
| `PROVEN_STATIC_ARGUMENT_BINDING` | 1,037 | 0 | 1,037 |
| `UNRESOLVED_ARGUMENTS` | 39 | 0 | 39 |
| `UNRESOLVED_METHOD` | 38 | 1 | 39 |
| `UNRESOLVED_API_HIERARCHY` | 0 | 113 | 113 |
| **Total** | **1,114** | **114** | **1,228** |

Recognition comes from `api_status=EXACT_DECLARATION` (**90**) or
`EXACT_SUPERCLASS_DECLARATION` (**1,024**), with a populated API alias and catalog
operation. The 114 candidates have `operation=UNRESOLVED_CATALOG_CANDIDATE`, an
empty alias, and API statuses **111 INTERFACE_FALLBACK_UNRESOLVED**, **2
INTERFACE_HIERARCHY_UNSUPPORTED**, **1 MISSING_OR_AMBIGUOUS_PHYSICAL_OWNER**.
One of the 111 fallback candidates is `init`, PC **138**, in an exception-handler
method. In `process`, whole-method failure is applied before `bind` can assign
`UNRESOLVED_API_HIERARCHY`, so this row has
`dataflow_status=UNRESOLVED_METHOD`, `reason=EXCEPTION_FLOW_UNANALYSED`, while
retaining its unresolved `api_status`. Consequently **114** candidates and
**113** hierarchy dataflow statuses are consistent, not a missing site.

There are **77 = 39 + 38** recognized calls without a joint binding, plus all
**114** candidates: **191** unbound retained rows. `boundaries.csv` has **5,050**
rows: **4,859 METHOD** boundaries and **191 REGISTRATION_SITE** boundaries; these
are different granularities, not distinct failed instructions. The broader
`api-candidates.csv` has **1,264 = 1,114 + 114 + 36** rows. Its 36
`OTHER_EXACT_DECLARATION` rows are excluded unrelated/shadowing declarations;
none are silently counted as recognized calls or additional hierarchy candidates.

Reproduce the two CSV groupings in PowerShell from the project root:

```powershell
Import-Csv docs/generated/event-registration-flow/registration-sites.csv | Group-Object operation,dataflow_status,api_status | Sort-Object Name | Format-Table Count,Name -AutoSize
Import-Csv docs/generated/event-registration-flow/api-candidates.csv | Group-Object status | Sort-Object Name | Format-Table Count,Name -AutoSize
```

| API declaration alias | Recognized calls | Joint bindings |
| --- | ---: | ---: |
| NativeModuleBase | 897 | 862 |
| DynamicResourceBase | 128 | 127 |
| EventBus, including labelled internal helpers/removal | 85 | 45 |
| ModuleSubscriptionScope | 3 | 3 |
| DeferredListenerBatch | 1 | 0 |

These are static instruction-site counts, not distinct event types, active
modules, registered runtime listeners or resolved runtime dispatch targets.
Interface defaults, exceptions, mutable/heap values, wrappers, external types and
interprocedural values remain explicit boundaries. All runtime proof flags are
false; this stage does not claim that all registration runtime targets are resolved.
