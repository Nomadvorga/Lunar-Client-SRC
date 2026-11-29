# Exact invokedynamic → lambda implementation-handle evidence

`LambdaLinks.java` is an independent, dependency-free **JDK 21 source launcher**.
It joins the existing BytecodeIndex CSVs without invoking another tool, loading
input classes, evaluating bootstraps, or using Gradle. It streams the entire
`references.csv` record by record; the supplied table is **569,468,608 bytes**.

An emitted link means **a Code operand's bootstrap metadata contains an exact
LambdaMetafactory implementation MethodHandle**. It does not mean the lambda,
implementation method, bootstrap, or surrounding method was invoked or executed.
All six runtime proof flags are always `false`.

## Setup, offline test, run, deploy

Run from `fabric-mod` using its existing full-JDK pin, `.java-version`:
**Temurin 21.0.11+10**. Put that JDK's `bin` on `PATH`; the launcher checks that
the Java feature version is 21. No installation, dependencies, network access,
additional lockfile, or client compilation is required.

Single offline test command:

```sh
java -Xmx1200m tools/deobfuscation/LambdaLinks.java --self-test
```

Full join of the supplied original-JAR index:

```sh
java -Xmx1200m tools/deobfuscation/LambdaLinks.java --bytecode-dir build/deobfuscation/bytecode --module-traces docs/generated/native-module-traces.csv --output docs/generated/lambda-links
```

```sh
java tools/deobfuscation/LambdaLinks.java --help
```

All three extraction options are mandatory. Unknown, repeated, empty, or
incomplete options fail. CLI output must be `docs/generated/lambda-links` or a
descendant. Self-test fixtures and reports are isolated under
`build/deobfuscation/lambda-self-test/`; each test run gets a fresh fixture
directory and a small `self-test-result.json` at that root.

Deployment consists of copying the six generated files together. Consumers need
neither the JAR nor a JDK. On Linux, run `sha256sum -c SHA256SUMS` from the copied
directory. Regeneration needs the five explicit CSV inputs and JDK 21.

Exit **0** means the static-evidence run completed, including explicit unresolved
cases, or all self-tests passed. Exit **2** means invalid CLI/CSV, exceeded bounds,
input changes, unsafe paths, or fatal I/O. Do not consume an exit-2 run. Completion
requires a successfully published `report.json` and matching `SHA256SUMS`.
Failed parsing can leave a previous completed report; publication failures can
leave partial data files. The completion markers are invalidated before data
publication, and the manifest is written last.

## Exact joins and recognition

The consumed schemas are the existing BytecodeIndex schema-1 headers for
`classes.csv`, `methods.csv`, `bootstrap-linkage.csv`, and `references.csv`, plus
the complete NativeModuleTrace CSV header. Inputs require exact header order and
width, strict UTF-8, and strict CSV quoting. Duplicate/reordered/unknown headers,
BOMs, bad quoting, bare-CR record separators, and truncated records fail.
LF and CRLF records and properly quoted embedded newlines are supported.

1. Retain every reference row whose opcode is `invokedynamic` **or** whose kind
   is `invoke_dynamic`. A discrepancy is an explicit malformed site, not a
   silently excluded row. Ordinary invokes, handles loaded by `ldc`, and unused
   bootstrap metadata do not become invokedynamic sites.
2. Join **`(physical entry, source_class, bootstrap_index)`**. Indexes are local
   to a classfile, not archive-global. Physical multi-release entries remain
   separate. Two Code sites using the same bootstrap remain two site rows.
3. Require exactly one `bootstrap_handle`, kind `method_handle`, reference kind
   `invokeStatic`, exact owner **`java/lang/invoke/LambdaMetafactory`**, and exact
   name **`metafactory`** or **`altMetafactory`**. Require the corresponding exact
   JDK descriptor below. Similar owners, arbitrary factories with the same name,
   and unknown LambdaMetafactory names/descriptors never yield an implementation
   target.
4. Require zero-based static **argument index 1** to be a direct method
   MethodHandle: `invokeStatic`, `invokeVirtual`, `invokeSpecial`,
   `invokeInterface`, or `newInvokeSpecial`. Preserve its exact owner, name,
   method descriptor, and kind. Constructor handles require `<init>` and a
   void-returning descriptor; other method handles cannot name special methods.
   Field handles and dynamic constants are not substituted for method handles.
5. Check argument indexes, duplicates, CP-index bounds, and the known method-type
   arguments at indexes 0 and 2. `metafactory` requires exactly three arguments.
   `altMetafactory` requires at least four and an integer-kind flags argument at
   index 3. **Its flags, marker/bridge counts, and numeric values were redacted
   upstream.** Only the known prefix is checked; optional-extension layout,
   flag semantics, type adaptation, access, and successful JVM linkage remain
   unverified. The row explicitly records that restricted validation scope.
6. Preserve missing groups/handles/arguments, ambiguous handles, duplicate or
   noncontiguous arguments, wrong kinds, and malformed descriptors as statuses
   and/or `linkage_issues`. Do not select one ambiguous handle or fabricate a
   target. Structural CSV corruption is fatal; semantic linkage failures remain
   in completed evidence.

The descriptor constants are checked against the **host JDK 21 declarations**
in the offline self-test, independently of the CSV fixtures:

```text
metafactory:
(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;

altMetafactory:
(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;
```

Non-lambda families distinguish exact bootstrap owners
`java/lang/invoke/StringConcatFactory`, `java/lang/runtime/ObjectMethods`, and
other owners. Family classification alone does not validate a bootstrap or imply
execution. Unknown LambdaMetafactory names have their own family; malformed and
missing sites/groups remain explicit. JSON histograms include **all observed**
sites; absent histogram categories have zero observations.

## Declaration and module boundaries

Source methods are checked by exact entry/class/name/descriptor, unique
declaration, presence of Code, and in-range offset. This checks consistency with
the input tables; it is not a fresh disassembly or instruction-boundary verifier.

Implementation declarations require exact **owner/name/descriptor**:

- A target with the same owner as the source must match the **exact source
  physical entry**, even when another version declares that method.
- A different owner must have **exactly one physical class entry** in the
  supplied class table, then exactly one matching method there. Multiple owner
  entries remain ambiguous even if only one declares the signature. There is
  no base-version preference, same-release guess, or runtime overlay.
- Missing owners are `UNRESOLVED_OWNER_ABSENT_EXTERNAL_OR_UNINDEXED`.
  Missing exact methods are
  `UNRESOLVED_NO_EXACT_DECLARATION_INHERITANCE_NOT_RESOLVED`; a possible inherited
  declaration is never promoted to an exact match. Duplicate exact declarations
  and multiple physical owners have distinct unresolved statuses. The original
  implementation-handle metadata remains in the row in all these cases.

Module labels describe the **site's source owner**, using only equality with a
native candidate owner or the binary nested prefix **`candidateOwner + '$'`**.
Similar text prefixes do not match. Superclasses, interfaces, inherited support
classes, target-owner relationships, and transitive callers do not assign a
module. A class shared by competing candidates stays unassigned with explicit
ambiguity evidence. Input trace status and match evidence remain in the row;
even `UNIQUE_CANDIDATE` is a candidate label, not runtime ownership.

NativeModuleTrace CSV candidate names are source names. A top-level dotted name
is converted to an internal owner **only when its exact source path independently
agrees**. Nested/local source names lacking exact binary evidence are retained
as `UNRESOLVED_SOURCE_TO_BINARY_IDENTITY` in the module summary. The tool does
not guess `$` substitutions for them. Repeated module IDs with distinct
candidates are supported; duplicate candidate rows fail.

## Generated schema and provenance

All CSVs are UTF-8, LF-terminated, with unquoted headers and fully quoted data
cells. Embedded quotes are doubled. Empty metadata cells mean unavailable or not
applicable. Names use JVM internal notation and descriptors remain exact.

| File | Contents |
| --- | --- |
| `invokedynamic-sites.csv` | Every observed dynamic site, including non-lambda and unresolved rows. Source entry/class/method/descriptor, Code offset, classfile debug line, CP index, bootstrap index, invoked name/descriptor, source-site status; bootstrap family/status/issues/scope/counts and exact handle metadata; implementation argument index and exact target owner/name/descriptor/kind; declaration status/entry/count/physical context; module ID/candidate owner/association evidence/trace status/match evidence; six false runtime proof flags. |
| `bootstrap-groups.csv` | Every static group keyed by entry/class/index, observed-site count, the same static-linkage fields, and false proof flags. Zero-site groups are retained and may be unused or condy metadata, not executions. |
| `module-summary.csv` | Every supplied candidate/unmatched row, including zero-site candidates; source-to-binary mapping status, physical-owner count, exact/nested source-site counts, implementation-handle and exact-declaration site counts, false proof flags. |
| `report.json` | Schema/tool/JDK identity; completion and input-preservation status; all row/group/site counts; family/linkage/declaration/source/module histograms; input/output sizes and SHA-256; bounds and interpretation. |
| `README.md` | Standalone report guide, actual counts, input/data hashes, limits, commands, and unresolved boundaries. |
| `SHA256SUMS` | SHA-256 of the three CSVs, README, and JSON; excludes itself to avoid self-reference. |

`target_declaration_entry` records the physical context inspected even when that
entry has no exact method. `target_declaration_count` counts exact declaration
rows in that context; for ambiguous physical owners it counts matching rows
across all contexts without choosing one. Non-lambda sites have
`NOT_APPLICABLE_NO_IMPLEMENTATION_HANDLE` rather than an invented target.

Sites sort by the entire original reference row, entry first, using Java string
ordering. Numeric fields therefore sort lexicographically; sort offsets
numerically to reconstruct instruction order. Groups sort by entry/class/index;
modules by ID/owner/mapping status. Independent runs are byte-identical. Changing
input row order preserves data CSV contents, but appropriately changes input
hashes and therefore JSON/README/manifest hashes.

The five consumed inputs are hashed before parsing, before publication, and
again before publishing the completion report. Hashes prove preservation of
those CSV bytes, not independent authenticity/completeness of the original JAR
or unconsumed upstream reports. `module-traces.csv` is a logical report label for
the explicitly supplied native-module trace file. No absolute input paths,
timestamps, elapsed times, string-concat recipes, `getId` literals, other string
payloads, or numeric literal payloads are exported.

Output ancestors and known output files reject symlink/junction redirection.
Existing outputs are preflighted against **all five inputs** using physical file
identity, including hard links and the JSON/README/manifest targets. Outputs
cannot alias each other or contain inputs. Only the six known task-owned output
files are replaced; other directory contents are not deleted.

Bounds: **1,048,576 chars/cell; 4,194,304 chars/record; 64 columns;
250,000 physical classes; 250,000 bootstrap groups; 1,000,000 linkage rows;
500,000 invokedynamic sites; 10,000 module rows; 1,000,000 retained method
declarations**. Exceeding a bound fails, never truncates. Memory grows with those
bounded indexes and retained sites; only relevant source/implementation method
declarations are retained. The large reference table is never loaded wholesale.
No recursive bootstrap/condy evaluation is performed (`bootstrap_dynamic_depth=0`).

## Recorded checks and supplied-data result

Offline fixtures: **PASS, 606 assertions, 39 observed dynamic rows**. They cover
exact physical-entry/class/index joins; repeated indexes across classes and
multi-release entries; two sites sharing a bootstrap; wrong bootstrap
owner/name/descriptor/kind; both metafactories; malformed/missing/duplicate
arguments and handles; missing, overloaded, duplicate, inherited, external, and
multi-entry targets; constructor handles; exact/nested/similar-prefix/inherited
module cases; source/binary ambiguity; CSV/UTF-8/header errors; deterministic
outputs and reordered inputs; literal/path exclusion; output hashes; all false
runtime flags; hard-link/traversal guards; and input preservation.

The optional symlink-creation fixture was **unavailable under the local Windows
account**; its exercise status is explicitly recorded in `self-test-result.json`.
Hard-link and traversal tests passed. The same self-test attempts the symlink
fixture on Linux, without requiring the original data.

Full supplied-data join: **PASS with `-Xmx1200m`**:

| Observation | Count |
| --- | ---: |
| Reference rows streamed | 1,139,661 |
| Physical class rows | 17,432 |
| Method rows streamed | 227,207 |
| Static bootstrap rows / groups | 47,198 / 12,821 |
| Observed invokedynamic sites | **14,723** |
| `metafactory` sites | 9,583 |
| `altMetafactory` sites | 36 |
| String-concat sites | 3,608 |
| ObjectMethods sites | 1,496 |
| Other/unrecognized/malformed/missing-linkage sites | 0 |
| Static implementation-handle sites | **9,619** |
| Exact physical target declarations | **9,236** |
| Unresolved target owners absent/external/unindexed | **383** |
| Exact source Code declarations | 14,723 |
| Module-associated source sites | **1,104** |
| Exact candidate / binary-nested source sites | 1,037 / 67 |
| Unassigned source sites | **13,619** |
| Module trace rows | 92 |

These are **site counts**, not distinct implementation methods, lambdas executed,
registered events, or recovered module behavior. The 36 alternate-metafactory
sites retain prefix-only validation. The 383 absent target owners stay unresolved;
no JDK/external lookup or inherited fallback fills them in. All runtime proof
flags remain false.
