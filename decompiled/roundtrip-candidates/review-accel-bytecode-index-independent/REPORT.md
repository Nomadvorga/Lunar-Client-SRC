# Independent BytecodeIndex audit

**Scope:** read-only audit of the published `fabric-mod/tools/deobfuscation/BytecodeIndex.java` and its performance fixture. All newly generated files for this audit are under this review directory. No Git command was run, and the supplied/original JAR was not opened or hashed.

## Conclusion

- The current source-launcher self-test passes on the pinned Temurin JDK **21.0.11+10**. Its fresh run reported 7 fixture class entries, 3,472 instructions, 59 reference sites, all 17 constant-pool tags, 8 switch alignments, 17 rejected malformed cases, and a `javap` oracle pass.
- The synthetic performance fixture passed its repeated-output fingerprint check. This is useful evidence for repeatability and a limited expected-output comparison, but it is **not an independently established old-versus-new semantic comparison**: no old implementation, old/new receipt pair, or provenance for the embedded baseline fingerprint was available in the reviewed materials.
- No throughput improvement or memory reduction is established by the available evidence. The fresh synthetic run reported `parse_median_seconds=0.803` and `index_median_seconds=0.166` for different workloads; it did not run an old implementation or collect heap/RSS data. The `-Xmx512m` used for the run is a ceiling, not a measurement of memory consumed.
- **Finding — duplicate selected class names make partial outputs order-dependent (P2).** Reversing two physical ZIP members with the same name but different valid class bytes changes which one is emitted as parsed. Both runs return partial coverage, but their `classes.csv`, `coverage.csv`, `inheritance.csv`, `methods.csv`, and `references.csv` hashes differ. The CLI records one parsed row and one `duplicate selected class entry name` failure row for the repeated path. Downstream readers must reject `complete=false`; the tool should preferably mark every member of a duplicate-name group failed and emit no metadata for any of them.
- The stated 64 MiB class and 1 MiB manifest read limits are enforced. They do **not** establish a strict archive-wide heap bound: the implementation materializes and sorts the entire ZIP entry list, retains selected names, and buffers each class's parsed rows before writing. There is no explicit archive-entry-count or aggregate-name/metadata limit, and no memory profile was captured.

## Fresh isolated checks

All checks used copied source files and synthetic data under this directory; no target/client code was run.

| Check | Result |
| --- | --- |
| Source-launcher `BytecodeIndex.java --self-test` | PASS; exit 0; 7 class entries, 3,472 instructions, 59 references, 17 invalid cases rejected, 8 switch alignments, 17 CP tags, independent `javap` check. |
| `BytecodeIndexPerfFixture` | PASS; 96 classes, 768 unused UTF entries per class, 8,192 code bytes per class, 261,046-byte synthetic JAR; 7 repeated runs with 5 measured samples; output fingerprint matched the fixture's embedded expected fingerprint. |
| Repeated fixture timing | Parser-only median: 0.803 s for each sample's 96 × 8 parse operations. Index median: 0.166 s for a 96-entry archive pass including archive/input and artifact hashing and output. These are not a before/after comparison and are not directly comparable workloads. |
| Duplicate-member ZIP probe | Forward/reversed archives each selected 2 entries, parsed 1 and failed 1. Reversing member order changed the accepted internal class from `Other` to `Probe`; CSV equality was false. |
| CLI duplicate-member result | Exit 1, `complete=false`; coverage contains one `parsed` row and one failed duplicate-name row for `same.class`. |

The self-test and performance fixture were run from the copied `tools/deobfuscation` source in the review directory. The performance run used `-Xmx512m`; the duplicate probe used `-Xmx256m`. Timings are one local synthetic run, not a production benchmark.

## Implementation observations

### Bounds and memory

`BytecodeIndex.java:128-132` obtains all ZIP entries into a list and sorts them, then creates a set for selected names. `BytecodeIndex.java:163-175` bounds each selected class payload at 64 MiB, including a `MAX_CLASS_BYTES + 1` read when the ZIP size is absent or misleading. The manifest read at lines 189-197 is capped at 1 MiB plus one byte. The output writers stream rows to CSV, but `Data` retains the current class's row lists and sorts them before writing (`287-320`).

Consequently, payload-size caps are real but do not bound total heap as a function of archive size: central-directory/list/set memory and per-class decoded rows remain additional costs. The 96-class timing fixture is too small and has no heap instrumentation to close that gap. The documented `-Xmx2G` run setting is a caller-selected heap cap, not proof of a measured peak.

### Input and output safety

The indexer opens the named JAR with `ZipFile`, reads selected class entry streams and the manifest boolean only, and hashes the full input before and after indexing (`122-205`). Class input streams are closed. The synthetic tests exercise read-only input hashing and repeat-output equality. Most non-class resource bodies are not read. ZIP enumeration is not streaming or independently bounded by entry count.

Table rows are written as parsing proceeds, but fatal output/hash/publication failures are not transactionally rolled back; the documentation correctly warns not to consume outputs from fatal exit 2 runs. A failed class produces partial coverage and exit 1, not a whole-run fatal error. This matters for duplicate names: the current check occurs while iterating the sorted entries (`167-182`), after an earlier same-name entry may already have been parsed and emitted.

### Semantic and malformed-input evidence

The fresh self-test checks classfile parsing, reference extraction and offsets against `javap`, all Java 21 constant-pool tags, modified UTF-8 cases, deterministic repeated reports, entry-order independence for its unique-name fixture, prefix/multi-release accounting, redaction, switches and several truncated/invalid bytecode structures. The separate synthetic performance fixture verifies that repeated output hashes match one embedded fingerprint and remain stable within the run.

This evidence is a focused regression suite, not a JVM verifier or fuzz campaign. The implementation deliberately treats several attribute families as opaque and does not perform stack/type verification, as documented in `BYTECODE-INDEX.md`. The historical saved full-input summary records 17,432/17,432 parsed classes and zero failures for the named input SHA, but it is not a fresh independent rerun of that JAR in this audit.

### Duplicate-name reproduction

The isolated probe placed two different valid classfiles under the same ZIP path, `same.class`, then reversed their local/central-directory order. Forward order emitted the `Other` class metadata; reverse order emitted `Probe`. Each invocation reported `selected=2 parsed=1 failed=1` and exit 1, but the parsed row's content depended on archive order. The failed duplicate is visible and the report says incomplete, so this finding does not claim a complete report was falsely published. It does show that partial metadata for an ambiguous physical path is selected arbitrarily and that the output is not order-invariant for duplicate inputs.

Recommended handling: identify duplicate selected names before parsing and report every member in each duplicate group as failed, with no class/reference/declaration rows for those members. Add a reversed-order duplicate fixture asserting that both orders produce equivalent explicit failures and no accepted metadata for the duplicated name.

## Limits of this audit

- No old implementation or paired old/new benchmark receipt was found in the saved evidence reviewed. The fixture's constant fingerprint is a useful expected-output guard but its generation provenance is not independently established here.
- No before/after throughput, allocation, heap peak, RSS, GC, or full-input memory comparison was performed. The fresh timing is synthetic and does not support a speedup claim.
- The supplied/original JAR was not opened; saved full-input result and artifact hashes were read as historical evidence only.
- No production archive throughput, archive-wide entry-count stress, class-size-limit stress, ZIP corruption campaign, or high-volume malformed-input campaign was run.

## Files and hashes

`INPUT-HASHES.sha256` records SHA-256 digests for the reviewed source/docs/saved evidence, copied audit source, and synthetic input archives. `OUTPUT-HASHES.sha256` records the fresh self-test result, the performance fixture's measured run, and both duplicate-order runs' outputs (including the CLI partial-coverage report).
