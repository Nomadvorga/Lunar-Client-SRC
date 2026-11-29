# Bounded bytecode evidence index (schema 1)

`BytecodeIndex.java` is a dependency-free **JDK 21 source launcher** for the
explicitly supplied, read-only original JAR. It decodes classfiles and the actual
instruction stream in every `Code` attribute. Its result is evidence for tracing
systems and modules: symbolic calls, field accesses, types, declarations, and
inheritance. Behavioral names and module semantics still need investigation.

## Setup, test, and run

Run from the `fabric-mod` project root with the project's pinned JDK 21.0.11
(`.java-version`). There are no downloads, Gradle tasks, libraries, or installation
steps for this tool. A full JDK is needed for fixture compilation and `javap`.

Single offline test command, with no original JAR required:

```sh
java -Xmx2G tools/deobfuscation/BytecodeIndex.java --self-test
```

Index the explicitly supplied original:

```sh
java -Xmx2G tools/deobfuscation/BytecodeIndex.java --jar ../lunar-original.jar --output build/deobfuscation/bytecode
```

Optional repeated prefixes form an OR filter on slash-separated **logical archive
paths without `.class`**, case-sensitively. A versioned entry has its
`META-INF/versions/N/` prefix removed for this match. Prefixes are sorted and
deduplicated in the report. For example:

```sh
java -Xmx2G tools/deobfuscation/BytecodeIndex.java --jar ../lunar-original.jar --output build/deobfuscation/bytecode/client --prefix com/moonsworth/lunar/client/ --prefix com/lunarclient/apollo/
java tools/deobfuscation/BytecodeIndex.java --help
```

On PowerShell, substitute `& "$env:JAVA_HOME/bin/java.exe"` for `java` if needed.
Use the full unfiltered run for archive-wide coverage claims.

Normal CLI output directories must be `build/deobfuscation/bytecode` or its
descendants. The command also regenerates the small stable summary at
`docs/generated/deobfuscation-bytecode-summary.json`, including for filtered and
partial runs; always check its `prefixes`, `complete`, and coverage counters.
The detailed `report.json` uses `output: "."` relative to its own directory;
the summary uses the workspace-relative output directory. No timestamps,
elapsed times, host paths, input filenames, or literal values enter either JSON.
Elapsed indexing time is printed on the console, excluding source-launcher
compilation and including input/output hashing and summary publication.

Existing task-owned output files are replaced on each run. Input classes are
never loaded or executed, the JAR is opened only for reading, and its SHA-256 is
checked before and after indexing. The tool reads class entries and only the
manifest's `Multi-Release` boolean; it does not inspect user installations,
account/profile stores, decompiled sources, or other resource contents.
Output ancestor redirection is rejected.

Exit codes:

* **0**: every selected class parsed, or self-tests passed.
* **1**: partial coverage. Successful classes have full rows; each failed class
  has a coverage/failure record. Failed classes contribute no metadata/reference
  rows or parsed-class instruction totals.
* **2**: CLI error, invalid archive/container, input changing during the run,
  output I/O failure, or another fatal tool error. A fatal run can leave unfinished
  output files; only a successfully published `report.json`/summary with matching
  CSV hashes is a completed report. Previous summaries can remain after a fatal
  run. Do not consume outputs from an exit-2 run.

## Selection, bounds, and interpretation

* Default: **all `.class` archive entries**, including libraries, inner classes,
  module descriptors, and every multi-release variant. There is no package
  whitelist, host-JDK overlay, or automatic exclusion of libraries.
* Each physical archive `entry` is the identity. `release=0` means base entry;
  a versioned entry records its numeric release. The manifest boolean and both
  total/selected versioned-entry counts are reported. No version wins over another.
* Prefix-skipped classes are listed as `skipped_prefix` and are **not read**;
  their hash/size/class columns are empty. A bad selected multi-release path or
  duplicate selected entry name is an explicit failure.
* Classfiles are bounded at **64 MiB** uncompressed; `Code` lengths at 1..65,535;
  manifest parsing at 1 MiB. Major versions 45..65 are accepted, including the
  preview minor for modern versions. Newer major versions and unknown CP tags or
  reserved opcodes fail explicitly rather than being approximated.
* All Java 21 CP tags are structurally decoded: Utf8 (strict **modified UTF-8**,
  including encoded NUL and UTF-16 surrogate pairs), numeric/wide constants,
  Class, String, Fieldref, Methodref, InterfaceMethodref, NameAndType, MethodHandle,
  MethodType, Dynamic, InvokeDynamic, Module, and Package. Literal contents are
  not exported. An unpaired surrogate in an exported structural identifier is an
  explicit unsupported-class failure; unpaired surrogates in redacted literals
  do not require exporting that text.
* Instruction decoding handles both switch formats and all four alignments,
  zero padding, sorted lookup keys, signed branches, `wide` locals/`iinc`/`ret`,
  `multianewarray`, invocation reserved operands, and CP operand kinds. Truncated
  structures, non-instruction branch targets, invalid local indexes, malformed
  decoded descriptors/UTF, and invalid handler/line ranges fail explicitly.
* Length-delimited attributes outside the indexing schema (including signatures,
  annotations, local variables, stack maps, records, module/nest metadata) are
  bounded opaque payloads, **counted per class**. Their internal semantics are
  not interpreted or verified. This is not a complete JVM verifier: no operand
  stack/type analysis, access/linkage resolution, or stack-map verification.
* Every decoded instruction is counted, including instructions without reference
  operands. `references.csv` includes **only reference-bearing instructions**,
  including unreachable code. A CP entry by itself never produces a call site.
  Declarations, exception handlers, and bootstrap structures have separate tables.
* Symbolic target owners are exactly the CP operand owners. Virtual/interface
  dispatch is unresolved. Native/abstract methods have declarations but no `Code`.
  Reflection, native implementations, decrypted names, resource-driven callbacks,
  and runtime-generated code cannot be inferred from these tables.
* A loaded MethodHandle/MethodType is a literal reference, not an invocation of its
  member. Bootstrap handles and arguments are **static linkage**, not proven
  runtime execution. Condy/bootstrap cycles are represented by indexes without
  recursion (`bootstrap_dynamic_depth=0`); no bootstrap method is executed.

## CSV schema and joins

All CSVs are UTF-8, LF-terminated, with an unquoted header and fully quoted data
cells; embedded quotes are doubled. Use a CSV parser, not comma splitting.
Rows are sorted first by physical archive entry, then lexicographically by all
cells using Java string ordering (numeric cells are decimal **strings** for this
ordering). Sort `offset` numerically when reconstructing instruction order.
Empty cells mean unavailable/not applicable, never an inferred default.
Names use JVM internal slash notation; descriptors are JVM descriptors;
access flags are raw hexadecimal bitmasks.

| File | Columns / meaning |
| --- | --- |
| `classes.csv` | `entry,release,class,minor,major,access,super,interfaces,sha256,bytes,fields,methods,code_methods,instructions,opaque_attributes`. Hash is of the exact uncompressed classfile bytes. Interfaces use `;` in declaration order. |
| `fields.csv` | `entry,class,name,descriptor,access,constant_kind`. ConstantValue reports only kind (`integer/float/long/double/string_redacted`), never value. |
| `methods.csv` | `entry,class,name,descriptor,access,has_code,max_stack,max_locals,code_bytes,instructions,line_entries,declared_exceptions`. Exceptions use `;` in declaration order. Code-specific sizes are blank when absent. |
| `inheritance.csv` | `entry,class,kind,target`. `extends` is the raw superclass pointer (including Object for an interface); `implements` is a class's interface entry; `extends_interface` is an interface's parent interface entry. |
| `references.csv` | `entry,source_class,source_method,source_descriptor,offset,opcode,kind,cp_index,target_owner,target_name,target_descriptor,line,bootstrap_index,handle_kind,dimensions`. One row per reference-bearing instruction. |
| `bootstrap-linkage.csv` | `entry,source_class,bootstrap_index,role,argument_index,cp_index,kind,handle_kind,target_owner,target_name,target_descriptor,nested_bootstrap_index`. One `bootstrap_handle` row plus one `argument` row per static argument, including kind-only redacted/numeric arguments. Argument indexes are zero-based; blank for the bootstrap handle. |
| `exception-handlers.csv` | `entry,source_class,source_method,source_descriptor,start_pc,end_pc,handler_pc,catch_type`. Half-open protected range; blank catch type is a catch-all/finally entry. This is metadata, not an instruction reference. |
| `coverage.csv` | `entry,release,status,class,sha256,bytes,reason`. Exactly one row per class entry: `parsed`, `failed`, or `skipped_prefix`. Failed rows retain hash/size when reading completed; otherwise blank with explicit reason. |
| `failures.csv` | `entry,sha256,bytes,reason`. One row per selected failed class; header-only on a complete run. Diagnostics include structural positions/indexes, not raw constant strings. |

Reference details:

* `offset` is zero-based from the start of the method's `Code` byte array.
  `line` is the greatest LineNumberTable start offset not greater than the site;
  absent debug information stays blank. Equal starts across line tables choose
  the smallest line deterministically. A line is classfile debug metadata, not a
  guarantee of correspondence to a separately decompiled source.
* `kind`: `invoke`, `invoke_dynamic`, `field_read`, `field_write`, `type`,
  `class_literal`, `primitive_array`, `method_handle_literal`,
  `method_type_literal`, or `dynamic_constant`.
* Dynamic/invokedynamic sites have blank owner and their own NameAndType name and
  descriptor; `bootstrap_index` joins to `(entry, bootstrap_index)` in the static
  linkage table. It is **not** the lambda body or a resolved call target.
* MethodHandle targets show the referenced member and symbolic `handle_kind`
  (`getField`..`invokeInterface`). They retain the handle CP index.
* Class/type targets use the CP class name (possibly an array descriptor) as
  owner; their descriptor is that type, with blank member name. For `anewarray`,
  this is the operand's element type, not a synthesized allocated-array type.
  `dimensions` records the `multianewarray` operand. Primitive `newarray` uses a
  normalized array descriptor, dimensions 1, and **cp_index=0** (no CP operand).
* No `ldc` String/numeric values, string-concat recipes, annotation values,
  ConstantValue contents, or `getId` return literals are emitted.

Use `(entry, source_class, source_method, source_descriptor)` to join reference
sites to method declarations; descriptors distinguish overloads. Target fields
and methods can be joined symbolically to declarations, accounting for inherited
members and the possibility that the target is external to this archive. Always
keep `entry`/`release` when dealing with multi-release duplicates.

`report.json` and the summary have `schema_version`, input JAR SHA-256/byte size,
selection/prefix policy, manifest boolean, coverage/declaration/instruction
counters, reference-kind/opcode histograms, limits, and CSV SHA-256/byte sizes.
The `wide` opcode counts one instruction; `wide/iload`, `wide/istore`, etc. are
additional subtype counters, so exclude keys containing `/` when summing the
opcode histogram against `instructions`. There are no per-run timestamps or
wall-clock values in reproducible artifacts.

## Offline fixture evidence

`--self-test` compiles synthetic Java inside
`build/deobfuscation/self-test/work`, packages it locally, and indexes it twice.
It covers all 17 defined Java 21 CP tags, field/invocation/type sites, class and
interface inheritance, category-2 invokeinterface argument slots, lambda
bootstrap/implementation handles, numeric wide CP slots, modified UTF-8
NUL/surrogates, dynamic constants and nested bootstrap indexes, and an unused CP
method reference that must never appear as execution.

The JDK's independent `javap` checks the compiled fixture's instruction count,
opcode histogram (including wide instructions), and every emitted reference
offset/opcode. Separate binary fixtures test both switches at all four
alignments, absent debug lines, malformed/truncated inputs, reserved opcodes,
invalid wide locals, branch-into-operand, missing bootstrap tables, invalid array
operands, and trailing bytes. Tests also check byte-identical repeat reports/CSVs,
CSV independence from ZIP entry order, prefix/multi-release accounting, read-only
input hashes, literal redaction, and explicit partial coverage.

Latest result: **PASS**, 7 fixture class entries, 3,472 instructions, 59 reference
sites, 17 rejected invalid cases, 8 switch-alignment cases, 17 CP tags, independent
`javap` oracle passed. The local result is
`build/deobfuscation/self-test/work/self-test-result.json`.

## Supplied-JAR coverage and strongest mapping pointers

The unfiltered original run parsed **17,432 / 17,432** classes, with **0 failed**
and **0 prefix-skipped**. It found 64,012 fields, 227,207 methods (214,373 with
Code), **3,846,454 instructions**, **1,139,661 instruction-reference sites**, and
**47,198 static bootstrap-linkage rows**. There were 18,610 ZIP entries, including
1,178 non-class entries and no directory entries. Although the manifest declares
multi-release, there are **0 physical versioned class entries**. There are 141,301
opaque attributes. These counts do not claim recovered behavior.

Input: 58,984,756 bytes; SHA-256:

```text
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

Start at `docs/generated/deobfuscation-bytecode-summary.json` for provenance,
then `build/deobfuscation/bytecode/coverage.csv` and `failures.csv` for coverage.
For system mapping, the most useful primary tables are **`references.csv` +
`methods.csv` + `inheritance.csv`**, with `bootstrap-linkage.csv` for lambda and
dynamic linkage joins. In the supplied JAR, many actual client identifiers live
under `com/moonsworth/lunar/client/` and remain obfuscated; retain those identifiers
until independently mapped. Named Apollo option declarations alone do not label
these runtime systems.

Concrete instruction evidence in the unfiltered CSV (header is line 1):

* `references.csv:739225-739226`: `getFps()I`, offsets **1** and **6**, actual
  `getfield` reads of `frames:I` and `time:J`, debug line **340**. Source/owner is
  the class ending in
  `RHRIIIOICIOOICOHOIHHIIRORHORIR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
* `references.csv:753515`: another distinct `getFps()I`, offset **1**, reads
  `fps:I`, debug line **29**. Its class ends in
  `ROOHICICCOOOCHOHCCRCCIRHCHOHCI/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.

These establish concrete symbolic accesses, not an assertion that either class
is the FPS HUD. Use their full owners/descriptors from the CSV to find callers,
field writers, superclass/interface declarations, and adjacent methods. Likewise,
join any `invoke_dynamic` site's bootstrap index to the static handle arguments
before proposing a callback relation. Preserve the instruction offset and
classfile hash in subsequent mapping evidence; CSV line numbers are convenience
pointers tied to this input hash and schema.
