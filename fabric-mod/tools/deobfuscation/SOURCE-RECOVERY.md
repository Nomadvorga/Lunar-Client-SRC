# Evidenced source recovery

`SourceRecovery.java` applies reviewed syntax repairs to a separate copy of the
supplied decompilation. It never rewrites the original raw/readable trees and
never loads or runs a class from the client JAR.

Run from `fabric-mod/`, with a full JDK 21 or newer:

```powershell
java -Xmx1500m tools/deobfuscation/SourceRecovery.java `
  --source-root ../decompiled/render-complete/readable `
  --overlay-root ../decompiled/recovered-overlay `
  --evidence-dir ../decompiled/recovered-overlay-evidence `
  --output ../decompiled/recovered
```

The output contains the complete selected `sources/` tree, `source-manifest.json`,
`summary.json` and a generated README. The manifest records SHA-256 hashes and
actual `JavacTask.parse()` diagnostics before and after selection for every
source. Parsing explicitly targets Java 21 and does not perform type attribution.
An unresolved original file remains in the output with its diagnostics.

Exit codes:

- `0`: all selected sources parsed without syntax errors and provenance checks
  passed. This is **not** a compilation or equivalence certificate.
- `1`: evidence validation/materialization succeeded, but original files with
  unresolved syntax errors remain. Consult the manifest.
- `2`: a validation, input/output, compiler or evidence failure occurred.

For the default `SYNTAX` repair kind, an overlay is accepted only if its original
has parser errors and the selected file has none. A `DECOMPILER_BODY` repair may
target a syntax-valid original only if the selected AST has fewer explicit
`throw new IllegalStateException("Decompilation failed")` constructs. This lets
reviewed recovery replace real CFR failure bodies without mislabelling it as a
syntax correction. The before/after AST counts are recorded in the manifest and
summary; they are marker counts, not a complete inventory of semantic defects.

For both kinds, hashes must match the evidence entry and repair descriptions and
limitations must be present. Overlays cannot add unknown source paths. All
accepted overlay entries must be `REPAIRED`. `UNRESOLVED` entries cannot have an
overlay or recovered hash.

## Repair evidence

Files in `decompiled/recovered-overlay-evidence/group-N.json` use this schema:

```json
{
  "schema": "source-repair-evidence-v1",
  "group": 0,
  "files": [{
    "source": "com/example/Original.java",
    "originalSha256": "<64 hexadecimal digits>",
    "recoveredSha256": "<64 hexadecimal digits, or null if unresolved>",
    "status": "REPAIRED",
    "repairKind": "SYNTAX",
    "repairs": [{
      "description": "The precise change and why the decompiler emitted invalid Java.",
      "evidence": ["Original owner, method descriptor, Code offsets, or alternate source evidence."]
    }],
    "limitations": ["Remaining unresolved type/name/behavior boundaries."]
  }]
}
```

Evidence descriptions are retained for review. The tool validates their
presence and source identity; it cannot establish the truth of arbitrary prose.
Review the original bytecode before accepting a new repair. Original obfuscated
class/member names remain unless an individual repair explains a necessary
change. A syntactically valid file may still contain symbol collisions, missing
dependencies, invalid generic inference, illegal access or decompiler fallback
bodies.

## Safe regeneration and checks

All inputs and the output must be separate. The tool rejects symbolic links in
the selected trees, escaping relative paths, duplicate evidence paths and
unknown evidence sources. On regeneration, previous source files must still
match the existing manifest; unrecognized files or manually changed source files
cause a failure before writes. It never deletes a pre-existing output tree.
After materialization it reads every generated source back and checks its hash.

JSON object keys and source paths are sorted, and the reports contain no wall
clock timestamps or absolute input paths. Given identical inputs and JDK
version, repeated reports are deterministic. A failed I/O operation during the
copy phase can leave a partial output: filesystem writes are not transactional.

```powershell
java tools/deobfuscation/SourceRecovery.java --self-test
```

The fixtures exercise real parser diagnostics, byte-exact unchanged copies,
deterministic generation, hash/evidence failures, changed-output protection,
duplicate records, path escape, unrepaired syntax, explicit unresolved state,
failed-decompiler-body recovery, rejection of the wrong repair kind, and a
missing dependency that intentionally remains outside parser-only checks.
The source candidate index is also asserted by its sorted relative-path keys;
no candidate is discarded based on source contents. The same self-test is
wired into Gradle `sourceRecoveryChecks` and `check`.

## Source indexing latency check

`sources(Path)` uses a streaming `Files.walkFileTree` visitor rather than
materializing every visited path with `Files.walk(...).toList()`. It still
visits every directory entry, rejects symbolic links, validates every selected
relative path, and retains every `.java` candidate in the same sorted
`TreeMap`; this is an indexing implementation change, not a heuristic
candidate filter.

For an isolated synthetic tree containing 25,200 files (1,200 Java
candidates and 24,000 non-Java noise files), 15 warmed samples on JDK 25 gave:

| implementation | median indexing time |
| --- | ---: |
| previous `Files.walk(...).toList()` traversal | 589.781 ms |
| streaming `walkFileTree` traversal | 322.324 ms |

That is a 267.457 ms / 45.35% median reduction for this noise-heavy fixture.
The benchmark compared the complete sorted candidate maps and the recovery
metadata/materialized bytes from baseline and optimized class copies; all were
identical for the synthetic three-source recovery fixture. The built-in
self-test passed with 23 assertions.

The measurement is not a project-wide runtime promise: filesystem cache,
directory shape, Java version, storage, and the ratio of non-Java entries can
change the result. The correctness bound is structural: traversal still
examines every entry and keeps the existing `.java` suffix rule, symlink
rejection, relative-path validation, sorted ordering, evidence association,
parser diagnostics, hashes, and output metadata. No uncertain source-content
heuristic is used, and no candidate or evidence row is pruned.

Bytecode round-trip comparison is a separate check. Passing syntax checks does
not establish that the source compiles, that a recompiled class matches the
original, or that the entire mod is recovered one-to-one.

`WaypointBodyChecks.java --source <recovered-importer.java>` separately extracts
the recovered Badlion profile ZIP-reading method into a JDK-only wrapper and
tests artificial ZIP files. It substitutes only the logger and never loads the
original importer or reads real profiles. The optional research check requires
the separately supplied recovered source and is therefore not a dependency of
the ordinary mod build. Its report retains the exact tested method/source hashes
and the distinction between method-fixture execution and whole-class parity.
