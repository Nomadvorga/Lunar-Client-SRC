# Bijective compiler namespace view and inverse restoration

The reusable offline tool is
`fabric-mod/tools/deobfuscation/CompilationNamespaceView.java`. The measured proof
is `decompiled/roundtrip-candidates/compiler-namespace-view/evidence/run-03/`.
Its result is **`TOOL_TESTED_REAL_RESTORE_STRICT_MISMATCH`**: **113 assertions
passed, zero skipped**, followed by a bounded real view and inverse restoration
of every selected generated class. No original-name source-only `MATCH`, new FPS
compilation, runtime artifact, or runtime equivalence is claimed.

The prior fixed-FPS experiment remains unchanged. Its tool, source, specification,
proof, and build output are read-only inputs here. The reusable tool replaces the
fixed-name implementation for future compiler-view experiments; it does not
retroactively change the old experiment's status or any recovery manifest.

## CLI and local classpath

Both operations require exactly these four options, in any order:

```text
CompilationNamespaceView build-view --config FILE --input ORIGINAL.jar --output NEWDIR --tool-source CompilationNamespaceView.java
CompilationNamespaceView restore    --config FILE --input GENERATED_CLASS_DIR --output NEWDIR --tool-source CompilationNamespaceView.java
```

Success exits 0 and prints the summary and artifact-inventory SHA-256 values.
Rejection exits 2 with `REJECTED:` and publishes no output directory. A successful
output directory is a new, atomically published bundle:

```text
build-view: NEWDIR/view.jar, audit.jsonl, summary.json, artifacts.json
restore:    NEWDIR/classes/<internal-name>.class, audit.jsonl, summary.json, artifacts.json
```

Output parents must already exist, and even an empty preexisting output directory
is rejected. Neither operation changes existing input files or classpath JARs.
The tool has no download or target-class-loading functionality. JDK 17+ is
required; the measured source compilation used javac 17.0.19 and execution used
JDK 21.0.11, with a 768 MiB heap cap.

The three ASM 9.8 dependencies are byte-identical copies of the locally cached
copies in the prior experiment. No network request or download was used:

| JAR below `decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/` | SHA-256 |
| --- | --- |
| `asm-9.8.jar` | `876eab6a83daecad5ca67eb9fcabb063c97b5aeb8cf1fca7a989ecde17522051` |
| `asm-commons-9.8.jar` | `3301a1c1cb4c59fcc5292648dac1d7c5aed4c0f067dfbe88873b8cdfe77404f4` |
| `asm-tree-9.8.jar` | `14b7880cb7c85eed101e2710432fc3ffb83275532a6a894dc4c4095d49ad59f1` |

For the measured run, the complete Windows tool classpath is:

```text
fabric-mod/build/deobfuscation/compiler-namespace-view/run-03/tool-classes;decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-9.8.jar;decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-commons-9.8.jar;decompiled/roundtrip-candidates/compiler-namespace-view/dependencies/asm-tree-9.8.jar
```

Resolve those entries relative to the repository root, or use absolute paths.
Only this tool's classes and ASM belong on its execution classpath. Original or
generated target classes are parsed as data and must not be added to that
classpath. The tool records the actual loaded tool-class and dependency JAR
locations and hashes. `--tool-source` records the source separately; it is not a
claim that source/binary equivalence can be established by hashing alone. The
reproduction script compiles that exact source and records the command.

## Strict configuration

The machine-readable schema is
`decompiled/roundtrip-candidates/compiler-namespace-view/config.schema.json`.
The command implements the schema's structural constraints and additional JVM,
hash, collision, and filesystem checks without downloading a schema validator.
Minimal shape, using schematic names and placeholder hashes:

```json
{
  "schemaVersion": 1,
  "originalJarSha256": "<64 lowercase hex characters>",
  "aliases": [
    {
      "original": "original/package/Type",
      "temporary": "compiler/view/Type",
      "originalClassSha256": "<64 lowercase hex characters>"
    }
  ],
  "visibility": [
    {
      "owner": "original/package/Owner",
      "name": "alreadyPublicSyntheticMethod",
      "descriptor": "(Loriginal/package/Type;)V",
      "expectedOriginalClassSha256": "<64 lowercase hex characters>"
    }
  ],
  "classEntries": [
    "original/package/Type.class",
    "original/package/Owner.class"
  ]
}
```

`aliases` is required and nonempty. Names are exact JVM internal class names,
not binary names, descriptors, simple-name guesses, or package-prefix rules.
Different simple names are supported and tested. Original names and temporary
names must each be unique, and their sets must be disjoint. This rejects chains,
cycles, identity aliases, conflicting originals, and many-to-one mappings. Every
original definition must exist at its root entry and match its pinned class
hash. Every class entry in the original archive, including omitted classes and
multi-release definitions, is checked for a temporary definition collision.

`visibility` is optional. Each entry identifies one exact original
owner/name/descriptor and pins the original owner's bytes. The method must
already be **public and synthetic**, have real code, be declared on a class, and
be non-bridge, non-abstract, and non-native. Constructors and class initializers
are not permitted. The only allowed change is
`access & ~ACC_SYNTHETIC` (XOR `0x1000`) in the dependency view. Public visibility
is already present; private/protected/package methods cannot be exposed. Every
declared entry must be found exactly once. Overloads remain distinct and retain
their names. No visibility adaptation is applied during generated restoration.

Without `classEntries`, **all class entries** are transformed and individually
checked. An explicit list bounds an experiment; every listed entry must exist,
and all alias definitions and visibility owners must be included. Every other
original class is omitted and explicitly audited. This option does not pretend
to discover a complete compiler dependency closure. The measured three-class
view is not claimed sufficient to compile FPS by itself.

Unknown/missing keys, duplicate JSON keys, duplicate list identities, malformed
hashes, invalid complete method descriptors, void parameters, void arrays,
trailing descriptor data, and more than 255 parameter slots fail closed. JSON
uses integer `schemaVersion: 1`, UTF-8, a 1 MiB size cap and a nesting limit.

## Transformation and identity checks

The pipeline uses ASM `ClassReader -> ClassRemapper -> new ClassWriter(0)`.
Only the exact type-name map is overridden. ASM remaps class definitions,
supertypes, interfaces, fields, method descriptors, generic signatures,
annotations and class-valued annotation members, instruction operands, array
types, exception references, frames, nest/inner metadata, method handles,
invokedynamic bootstrap handles/arguments, and constant-dynamic typed values.
Literal strings are returned unchanged, including strings that spell internal
names or descriptors, annotation text, and bootstrap string arguments. There is
no textual replacement of arbitrary UTF-8 constants, package-prefix rewrite,
method rename, stub generation, or class loading.

Every transformed dependency entry is inverse type-mapped, then only its
declared synthetic bit is restored for verification. The original and this
inverse are deterministically ASM-reserialized; serialization must be stable
under a second pass, and both canonical byte sequences must be identical. Each
entry reports both canonical hashes and the boolean identity result. Exact
member and access-flag inventories must agree after inverse type mapping apart
from the declared single-bit dependency changes. Duplicate/mapped member
identities fail closed. An existing temporary *reference* without a temporary
definition also fails if it would make the transformation non-bijective.

`ClassWriter(0)` neither computes frames nor reuses the original constant pool.
Serialization may normalize constant-pool layout, offsets, and attribute
encoding. Raw byte identity with the original is deliberately not claimed.
Identity means canonical class serialization after reversing only the declared
type/flag adaptation. Unknown custom class/member/code/record attributes are
rejected for transformed classes because their opaque type references cannot
be safely remapped. Unselected classes are hashed and inventoried, not adapted.

Restore walks a fresh generated input directory, applies the inverse type map
to **every generated class**, and writes a new `classes/` directory. It receives
no original-class source of code or frames and never opens the original JAR.
The original-JAR and class hashes in its configuration are provenance, not data
lookup paths. `visibility` and `classEntries` are explicitly ignored by restore.
The generated bytes' flags and method names remain authoritative. Reapplying
the forward map must reproduce the generated input's canonical serialization;
no temporary typed reference may remain. Generated flags must be identical
after accounting for type identities. A test physically makes the fixture
original JAR unavailable while restoring successfully.

## Archive and filesystem boundaries

All paths are checked before writing. CLI parent traversal, symlink/junction
ancestors, input-tree links, nonregular inputs, unsafe ZIP paths, exact duplicate
ZIP entries, Unix symlink ZIP entries, mapped output collisions, and input/output
or tool/output overlap are rejected. Generated path/internal-name mismatches,
non-class generated files, duplicate member identities, and case-folding class
collisions are rejected. Omitted resources may have case-variant names; each
physical entry is still hashed and audited. No resource or manifest is copied
to a compiler view. Other compiler dependency JARs remain untouched.

The tool bounds individual inflated entries/classes to 64 MiB, total inflated
input to 2 GiB, and inventories to 100,000 entries. It rejects encrypted,
multi-disk, ZIP64, trailing-data, or inconsistent-central-directory archives.
These are supported-format limits, not silent truncations. Multi-release class
paths are recognized; all aliased versions must satisfy the same explicit hash
pin, and visibility owners cannot occur in multiple versions. Experiments
requiring distinct version-specific pins need a future schema rather than
implicit authorization.

All writes first enter a private sibling staging directory. Only a successful
fully verified bundle is published with `ATOMIC_MOVE`, without
`REPLACE_EXISTING`; unsupported atomic moves fail. Staging is removed after
failure. These checks assume the local filesystem is not being adversarially
changed concurrently; they are not a sandbox for racing external writers.
Originals and candidates are never overwritten. Successful bundles include
hashes of every output except the self-excluded artifact inventory, whose hash
is printed on stdout. Input JAR/config/source/tool/dependency hashes and
generated input inventories are rechecked before publication.

## Executed tests and bounded real measurement

The source fixture includes three aliases with changed simple names and an
unaliased nested class. Actual javac emits its generics, annotations, overloads,
arrays, lambda bootstrap handle, and frames. The test builder adds one
synthetic-bit fixture and a constant-dynamic instruction with class, handle,
and string bootstrap arguments. Nothing from the target or fixture is loaded.

The full per-assertion ledger is `evidence/run-03/test-results.json` under the
candidate scope. All **113 assertions pass with zero skips**, including:

- multi-alias definitions and all-entry audit; array and generic references;
  annotation type/array values and unchanged strings; method overload identity;
  lambda and constant-dynamic typed handles/arguments;
- one declared synthetic bit, optional visibility, inverse restoration of every
  generated class, unchanged generated synthetic flags, and restore with the
  original archive physically unavailable;
- missing/duplicate/conflicting originals, duplicate temporary names,
  identity/cyclic/overlapping aliases, existing temporary classes, dangling
  temporary references, mapped field collisions, and inverse collisions;
- wrong archive/class/visibility hashes; missing/non-synthetic methods;
  bridge/private/abstract/native/interface rejection; descriptor edge cases;
  duplicate JSON keys, unknown keys, empty aliases, and incomplete selection;
- actual CLI-process exit-2 checks for unknown mode/option, duplicate option,
  and missing arguments; stale output, overlap, traversal, malformed class,
  non-class input, wrong generated path, Windows junction input/output paths,
  ZIP traversal, ZIP duplicate, ZIP symlink, and case-colliding class entries;
- absence of any published output for each negative case and absence of stale
  private staging directories after the suite.

Measured real scope:

| Stage | Scope | Result |
| --- | --- | --- |
| New original dependency view | Option + base + FPS, 3 classes | All 3 forward/inverse identities pass; 37 typed visits; exactly one `0x1000` delta |
| Explicit omissions | 17,429 classes + 1,178 resource/directory entries | Every entry SHA-256 audited; no omitted entry copied |
| Saved successful javac FPS output | Every generated class: 1 | Read-only prior input, no recompilation |
| New inverse restoration | Every generated class: 1 | 7 inverse typed visits; identity passes; zero generated flag changes |
| Unchanged strict oracle, raw | 1 selected | 0 match, 1 mismatch, 0 unresolved |
| Unchanged strict oracle, restored | 1 selected | 0 match, 1 mismatch, 0 unresolved |

The exact existing oracle still sees the original obfuscated callback name
versus javac's `lambda$new$0`, bootstrap references, and frame facts. No helper
renaming, oracle weakening, frame grafting, or original-code patching occurs.
Its existing first-40-difference display cap is unchanged. Durable reports omit
only the enormous `original_only` names list and preserve its count; exact full
reports remain hashed below the build directory. This result is an adapted
compiler-view proof, separate from ordinary source-only `MATCH` evidence.

Selected hashes:

| Artifact | SHA-256 |
| --- | --- |
| Original JAR | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Reusable tool source | `ae4d90d535e32b2c04692029a92a0fb256f3d70f2495408e9b1bf2ebff4e64a8` |
| New bounded view JAR | `7e388576790809815ec99b29065bd93c6ea42e3467a077b3ab3b0d0dd5aa5a3e` |
| Exhaustive input-entry audit | `7725efb9dfd67b503eb0f944d35fd373bb09482dd7047ded057dddcceec7678f` |
| Saved successful source | `15704515d71133bd5f3f468302b7f518ed2a5a7901866f5d03fb737eef8faac3` |
| Saved raw generated FPS | `428dfca5992b30e3f898a59345442479ef3df311857fa303ec92eae48a3f397d` |
| Newly restored FPS | `cfb4a7a312c7ce3ef848a0e108374cd83975185d3b80fb6d4ac63d3fe062b528` |
| Unchanged strict oracle source | `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991` |

All selected original/view/canonical class hashes and the exact flag delta are
in `evidence/run-03/real-view/selected-entry-audit.json`; raw/restored class
hashes and the generated identity are in
`evidence/run-03/real-restored/audit.jsonl`. Command receipts include executable,
input, stdout/stderr, elapsed-time and exit-code evidence. Both strict
comparisons exited 1 for their measured mismatch; all other final-run stages
exited 0. **102 protected original/oracle/prior-experiment artifacts were
hash-checked unchanged.** No Git operation or nested agent was used.

## Reproduction and evidence retention

From the repository root, choose a fresh run label:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/compiler-namespace-view/reproduce.ps1 -Run reproduction-01
pwsh -NoProfile -File decompiled/roundtrip-candidates/compiler-namespace-view/finalize.ps1 -Run reproduction-01
```

The script refuses existing run directories. It verifies the pinned original,
unchanged oracle, prior successful source/raw class, and local dependencies;
compiles the tool/fixtures/tests; executes the offline suite; builds the bounded
real view; restores every saved generated class; and runs the unchanged oracle
against both raw and restored directories. It writes generated JARs/classes and
exhaustive audit/full oracle reports only under
`fabric-mod/build/deobfuscation/compiler-namespace-view/<run>/`. Durable compact
reports, all selected hashes, commands, preservation checks and artifact
inventories are under the owned candidate scope's `evidence/<run>/`.
The finalizer independently checks the test ledger, every recorded build
artifact and protected input hash, actual ZIP entry count, selected canonical
identities, all generated identities, and process/strict results. It adds an
immutable `finalization.json` and `final-artifact-inventory.json`, including the
tool source, schema, documentation and all owned durable files.

Failed development runs are retained transparently: `run-01` is a javac failure
from using an ASM constructor not present in 9.8; `run-02` passed 106 assertions
and then rejected the original's case-variant license resource. Both defects
were corrected before the successful final `run-03`. They are not reported as
successful complete proofs. A new fresh run is required after an interruption;
the script does not overwrite or silently replay an existing run directory.
