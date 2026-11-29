# Bounded class-declaration annotation index (schema 1)

`ClassAnnotationIndex.java` is a standalone, dependency-free **full JDK 21 source
launcher**. It reads the explicitly supplied original JAR and extracts only the
class-declaration `RuntimeVisibleAnnotations` and `RuntimeInvisibleAnnotations`
attributes. It never loads or executes target classes and never resolves target
types against the host classpath.

This is **not complete coverage of annotations of all kinds**. Field, method,
parameter, type-use, record-component and Code annotations are outside its scope.

## Setup, offline test, and run

Run from the `fabric-mod` project root. Use the existing `.java-version` pin
(`21.0.11`); both the runtime and a full JDK's `javac`/`javap` tools are required.
Other runtime feature versions are rejected. No Gradle invocation, dependency
download, installation, external executable for extraction, or target JAR is
needed for the self-test.

Single offline test command:

```sh
java -Xmx1200m tools/deobfuscation/ClassAnnotationIndex.java --self-test
```

Read the explicit original JAR:

```sh
java -Xmx1200m tools/deobfuscation/ClassAnnotationIndex.java --jar ../lunar-original.jar --output docs/generated/class-annotations
```

Help:

```sh
java tools/deobfuscation/ClassAnnotationIndex.java --help
```

On PowerShell, use `& "$env:JAVA_HOME/bin/java.exe"` in place of `java` when
necessary to select JDK 21. On a clean Linux machine, the same commands work with
a full JDK 21 and the project files; there are no system-library dependencies.
Distribution consists of this source launcher and its dedicated documentation
at their project-relative locations. There is no service to deploy or target
code to build. The existing project runtime pin and build configuration are not
changed by this tool.

The only accepted normal output location is exactly
`docs/generated/class-annotations` (an absolute spelling of that same location
is also accepted). There are no prefix filters or runtime-version selectors.
Exactly four files are published there:

* `annotations.csv`
* `annotation-values.csv`
* `coverage.csv`
* `report.json`

Exit codes:

| Code | Meaning |
| --- | --- |
| **0** | All archive classes parsed, including an empty valid archive; or self-test passed. |
| **1** | Partial coverage. Every class has a coverage row; failed classes contribute **no annotation or value rows**. The report is published with `complete: false`. |
| **2** | Invalid invocation/JDK/input, invalid ZIP container, global bound exceeded, changing input, output I/O/guard failure, or fatal tool failure. Do not consume an exit-2 run as a completed extraction. |

## Scope and interpretation

* Every physical non-directory entry whose name ends in `.class` is included,
  including dependencies, annotation declarations, `module-info`, `package-info`,
  and all physical multi-release variants. `release=0` means a base entry.
  `META-INF/versions/N/...` retains its original entry and numeric release, with
  a canonical decimal `N` in `9..65535`. No manifest flag or runtime overlay is
  used, and no version replaces another.
* Only the two named attributes in the class attribute table are interpreted.
  Field and method attribute **envelopes** have their name-index kind and length
  checked, then their complete payloads are skipped. This includes `Code`; its
  instructions, exception table, and nested attributes are never visited.
  Other class attributes, including `Record`, bootstrap tables, signatures and
  type annotations, are bounded opaque payloads too.
* All 17 Java 21 constant-pool tags are decoded structurally: Utf8, Integer,
  Float, Long, Double, Class, String, Fieldref, Methodref, InterfaceMethodref,
  NameAndType, MethodHandle, MethodType, Dynamic, InvokeDynamic, Module and
  Package. Reference indices/kinds, wide slots, tag-version gates, method-handle
  reference kinds and applicable descriptors are checked. Dynamic entries'
  bootstrap **table** indices are retained structurally but not resolved against
  the opaque bootstrap attribute. This is not a full JVM verifier.
* CP Utf8 uses strict classfile **modified UTF-8**, including encoded NUL and
  UTF-16 surrogate pairs. Redacted strings can contain unpaired surrogates;
  exported structural identifiers cannot. Structural identifiers have additional
  bounded character/path restrictions; unusual unsupported names fail explicitly.
* Duplicate annotation attributes of the same visibility, duplicate element
  names, invalid CP kinds/indices, malformed descriptors, unknown value tags,
  trailing bytes and truncation fail the entire class. Annotations may name
  absent external types: no definition, retention, member type, enum membership,
  or annotation applicability is inferred or resolved.
* There is no inherited-annotation expansion, default-value expansion, repeatable
  annotation flattening or dependency resolution. Repeatable containers remain
  ordinary top-level annotations with nested values. Numeric constants are
  skipped structurally; primitive and string literal payloads are never exported.

## CSV contracts

CSVs are UTF-8 with LF line endings, the exact unquoted headers below, and fully
quoted data cells with doubled embedded quotes. Use a CSV reader. Empty cells
mean unavailable/not applicable, not an inferred default. Class names use JVM
internal slash notation; descriptors retain JVM descriptor syntax.

Entries are ordered by Java's locale-independent string comparison. Duplicate
entry coverage rows are ordered by uncompressed SHA-256 and byte size. Inside a
class, annotation attributes, annotation indices and element pairs retain their
classfile order; arrays retain index order. ZIP central-directory ordering does
not affect CSV bytes. Repacking a JAR necessarily changes the report's required
input SHA-256 (and potentially input size); determinism excludes those provenance
fields when comparing different JAR containers.

### `annotations.csv`

```text
entry,release,class,visibility,annotation_index,annotation_descriptor
```

One row per **top-level** class annotation. `visibility` is exactly `visible` or
`invisible`. `annotation_index` is zero-based **within its attribute**, restarting
at zero for the other visibility. Nested annotations do not create rows here.
An annotation with no explicit elements still creates its top-level row.

### `annotation-values.csv`

```text
entry,release,class,visibility,annotation_index,annotation_descriptor,element_path,value_kind,referenced_descriptor,enum_constant
```

Join the first six columns to `annotations.csv`. `annotation_descriptor` always
names the **root top-level annotation**, including on all nested/array rows.

| `value_kind` | Exported information |
| --- | --- |
| `byte`, `char`, `double`, `float`, `int`, `long`, `short`, `boolean`, `string` | Kind only; `referenced_descriptor` and `enum_constant` are empty. No literal payload. |
| `class` | Exact symbolic class descriptor in `referenced_descriptor`, including primitive descriptors, arrays, or `V` for `void.class`; empty enum constant. |
| `enum` | Object descriptor in `referenced_descriptor` and symbolic enum member name in `enum_constant`. |
| `annotation` | Container row whose `referenced_descriptor` names the nested annotation; descendants still use the root descriptor in column six. |
| `array` | Container row with both reference columns empty, including for empty arrays; children use zero-based `[n]` suffixes. |

Member path segments preserve ASCII letters, digits, `_` and `$`. All other
UTF-16 code units are encoded as `%XXXX` with four uppercase hex digits, including
`%` itself. A dot separates nested annotation member segments; `[n]` indexes an
array. Therefore encoded names cannot collide with nesting/index delimiters.

Examples (symbolic, not additional output rows):

| Root annotation | `element_path` | `value_kind` | `referenced_descriptor` |
| --- | --- | --- | --- |
| `Lexample/TriggeredBy;` for `@TriggeredBy(Resource.class)` | `value` | `class` | `Lexample/Resource;` |
| `Lexample/Outer;` | `nested` | `annotation` | `Lexample/Inner;` |
| `Lexample/Outer;` | `nested.type` | `class` | `Lexample/Resource;` |
| `Lexample/Outer;` | `items` | `array` | empty |
| `Lexample/Outer;` | `items[0]` | `annotation` | `Lexample/Inner;` |
| `Lexample/Outer;` | `items[0].type` | `class` | `[Ljava/lang/String;` |

### `coverage.csv`

```text
entry,release,class,sha256,bytes,status,failure_code,failure
```

Exactly one row per physical archive class, even for duplicate names. Status is
`parsed` or `failed`. SHA-256 and byte size describe the exact uncompressed class
bytes when the read completed; they are blank if reading failed. Failed rows
have a blank class name, a stable bounded failure code and a controlled message
(possibly a structural byte offset), never an external exception message or
literal dump. A failure after reading annotations still exports **none** of that
class's annotation/value rows.

Every occurrence of a duplicate physical class name fails as `duplicate_entry`.
A separately bounded sequential ZIP pass hashes each physical occurrence, avoiding
ambiguous name-based `ZipFile` lookups. No duplicate wins. Invalid, absolute,
redirecting or overlong archive paths receive a bounded
`invalid-entry-name-sha256-...` label rather than raw unsafe path text. Invalid
multi-release paths fail and have a blank release.

## Bounds, report, and output guards

| Boundary | Limit |
| --- | --- |
| Input JAR | 8 GiB |
| ZIP central directory | 64 MiB, checked before `ZipFile` allocation; single-disk ZIP and ZIP64 supported |
| Aggregate archive entry names | 16 Mi UTF-16 code units |
| Archive entries / class entries | 1,000,000 / 250,000 |
| Expanded input per pass | 16 GiB; class streams in the normal pass, all streams in a necessary duplicate pass |
| Retained uncompressed class | 64 MiB; oversized classes are stream-hashed, then failed |
| Classfile major | 45..65 (through Java 21); modern minor 0 or 65535 |
| Structural identifier / descriptor | 4,096 UTF-16 code units |
| Physical multi-release version | Canonical decimal 9..65535 |
| Annotation recursion depth | 64 inclusive, root depth 0; each value/annotation parser descent increments depth |
| Annotation structure nodes per class | 100,000, including annotation, array and value nodes |
| Element path | 8,192 UTF-16 code units |
| Buffered output cells per class | 32 Mi UTF-16 code units total |

Classfile `u2`/`u4` structures are checked before reads/slices. Per-class bounds
produce failed coverage; archive-wide bounds are fatal. `report.json` records
these bounds, stable counts, value kinds, failure/unsupported-kind histograms,
opaque attribute counts by scope, original JAR SHA-256/size and CSV hashes/sizes.
Attribute/kind totals include only successfully parsed classes. Known opaque
attribute names use a fixed Java 21 allowlist; others aggregate as
`<unrecognized>`. Code-internal attributes are not counted.

The report hashes the three CSVs. The report's own SHA-256 is printed on stdout,
avoiding a self-referential hash. Generated CSV/JSON artifacts contain no run
timestamps, elapsed times, host/CLI paths or primitive/string literal values.
Symbolic names/descriptors, structural counts, indices and hashes are intentional.

Output is confined to the dedicated directory. Existing ancestor symlinks,
Windows junctions/reparse redirection, non-regular targets, input hard-link
aliases, and non-task files are rejected before publishing. Unix providers also
reject all multiply linked output files. For providers without link counts,
exclusive staging and **replacement rather than truncation** preserve unrelated
hard-link targets. The JAR is only opened read-only and its SHA-256 is checked
again before publication. No original sources are read or modified.

Publication uses same-directory exclusive staging and atomic file replacement
where supported, with replacement fallback. It is per-file, not a four-file
transaction: an exit-2 publication failure can leave a mixture of generations.
An earlier report may remain after a fatal run; consume only a successful exit
0/1 report whose CSV hashes match. Concurrent hostile mutation of filesystem
ancestors is outside the guard model. Cleanup removes only the exclusive staging
directory's four known artifacts, never recursively deletes existing output.

## Offline fixture evidence

`--self-test` writes only beneath
`build/deobfuscation/annotation-self-test/run-*`, retaining synthetic source,
compiled classes, JARs and generated fixture outputs for inspection. It uses
`javac --release 21 -proc:none` and independently checks real annotation output
with JDK `javap -v -p` in memory. No target classes are loaded or executed.

Coverage includes:

* Runtime-visible/invisible and multiple top-level annotations; zero-based
  per-attribute indices; direct class-valued members; every element tag.
* Nested annotations, annotation arrays, primitive/string/class arrays, empty
  arrays, primitive/void/array class descriptors, enum symbols and escaped paths.
* Modified UTF-8 NUL/supplementary text and malformed encodings; redaction checked
  against text that `javap` independently sees.
* All Java 21 CP tags, including module/package, lambda handles/method types,
  InvokeDynamic and hand-built Dynamic entries; CP index/kind/wide-slot errors.
* Every truncated prefix of a compact fixture; malformed attributes/lengths,
  descriptors, duplicate annotation attributes/elements, trailing bytes, unknown
  tags, nesting boundary/excess and node excess. Hand-built nested arrays cover
  structural cases Java annotation source syntax cannot express.
* Every archive class, physical releases 9 and 21, reversed ZIP order (also for
  duplicates), independent duplicate hashes, single-disk ZIP64 equivalence,
  oversized/out-of-bounds central directories, empty/invalid archives and bad paths.
* Failed-class row rollback, deterministic reruns, input preservation and output
  scope/foreign-file/link guards. Symbolic-link tests explicitly report unavailable
  checks on systems that deny link creation; Windows also tests a real junction.
* Real source-launcher subprocess exit codes 0, 1 and 2 in an isolated synthetic
  project, keeping the self-test entirely inside its fixture boundary.

Verified on full JDK 21.0.11: **552 checks**, **478 expected malformed/guard
rejections**, `javap` cross-check passed. Two symbolic-link creation checks were
unavailable on the Windows test host; hard-link and junction checks passed.

## Extraction evidence for the supplied original

The real command above exited **0**. Input size: **58,984,756 bytes**.

| Counter | Result |
| --- | ---: |
| Archive entries | 18,610 |
| Class entries / parsed / failed | 17,432 / 17,432 / 0 |
| Non-class entries | 1,178 |
| Physical multi-release classes | 0 |
| Top-level class annotations | 2,717 |
| Visible / invisible | 2,483 / 234 |
| Value rows, including containers | 3,832 |
| Unsupported kinds | 0 |

Value kinds: annotation 191, array 1,090, boolean 4, class 330, enum 1,819,
int 181, string 217. Other element kinds have zero real rows; they are covered
by synthetic tests. `report.json` lists the opaque attribute counts and scope.

SHA-256 evidence:

```text
original JAR          6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
annotations.csv       b7d47e5eef61f30306698a35122304d4281f52998fefdff8af93045bddac3354
annotation-values.csv 91f1c6b65b44883112c4b0d3577cb5abe4866be6317a13af5eaba20a8715343c
coverage.csv          eb669fd5c623656fac45cce579f0ee17e96de00dcd45c4ca05fcaee91134f3ad
report.json           a3b9607f106efea5af597b02d785c9231142f546241c53cf5164d48037e7af24
```

These hashes identify the recorded extraction, not arbitrary future inputs.
