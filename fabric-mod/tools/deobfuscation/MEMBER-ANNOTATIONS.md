# Member annotation index

`MemberAnnotationIndex.java` is a bounded, read-only class-file extractor. It
decodes field and method declaration annotations, method parameter annotations,
and method `AnnotationDefault` values. It does not load or execute target
classes, resolve annotation types, expand defaults, or flatten repeatable
annotations. Literal primitive/string payloads are checked but not exported.

## Run and test

Run from `fabric-mod/` with the pinned full JDK 21.0.11+10:

```sh
java -Xmx1200m tools/deobfuscation/MemberAnnotationIndex.java --jar ../lunar-original.jar --output docs/generated/member-annotations
java -Xmx1200m tools/deobfuscation/MemberAnnotationIndex.java --self-test
```

The self-test uses synthetic fixtures under `build/deobfuscation/`; it does not
read the original JAR. `memberAnnotationChecks` runs it as part of Gradle
`check`. Exit status is `0` for complete class coverage, `1` for partial class
coverage, and `2` for fatal/invalid invocation. Output is restricted to the
dedicated generated directory or an audit-owned directory; an output directory
with unrelated files is rejected.

## Artifacts

All CSV fields are quoted, UTF-8, and emitted in stable order. The report records
the input JAR fingerprint, counters, opaque attribute counts, limits, boundaries,
and hashes of the four CSV files. Its own hash is printed to stdout to avoid
self-reference.

| File | Contents |
| --- | --- |
| `member-annotations.csv` | Annotation declarations with physical entry/release, owner, member descriptor, location, visibility, and annotation index/type |
| `member-annotation-values.csv` | Redacted symbolic element values; primitive/string payloads are omitted |
| `annotation-defaults.csv` | Symbolic method annotation defaults |
| `member-coverage.csv` | Per-class fingerprint, parse status, and bounded failure diagnostic |
| `report.json` | Input/output hashes, counters, opaque attributes, parser limits, and interpretation boundaries |

`location` distinguishes member declarations and parameter annotations. A
parameter-annotation attribute whose table is shorter than the method descriptor
is recorded as `parameter_attribute[n]`. JVMS 21 does not guarantee that this
table index aligns with a formal parameter, so the extractor deliberately does
not guess that mapping. Type-use, class-declaration, record-component, and Code
annotations remain opaque; use `ClassAnnotationIndex` for class-declaration
annotations.

## Current extraction

For the supplied JAR (SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`), the
dedicated output at `docs/generated/member-annotations/` contains 17,432 of
17,432 parsed classes, 23,987 annotations, 4,047 parameter annotations, 6,998
value rows, and 270 default rows; there were no failed classes. These are
structural index counts, not proof that any annotated member was reached at
runtime.
