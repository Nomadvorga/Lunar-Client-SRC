# Recompiled class comparison

`tools/deobfuscation/RecoveredClassVerifier.java` is an offline, JDK-only comparator for original classfiles and classfiles recompiled from recovered Java. It reads bytes; it never defines, loads, initializes, reflects on, or executes a target class. Compiler fixtures use the JDK compiler with annotation processing disabled. This work does not change Fabric runtime code, existing tools, Gradle configuration, or the recovered source overlay.

A `MATCH` means exact equality under the documented `resolved-class-structure-v1` policy for one selected class. It is **not** proof of original source identity, arbitrary behavioral equivalence, JVM loadability, complete source recovery, or whole-client parity. Even a successful selected scope leaves every original-only entry unverified.

## CLI and integration contract

Run from `fabric-mod`, using JDK 17 or newer:

```powershell
java tools/deobfuscation/RecoveredClassVerifier.java --original ../lunar-original.jar --recompiled build/deobfuscation/apollo-recompile/classes --output build/deobfuscation/apollo-recompile/equivalence.json
java tools/deobfuscation/RecoveredClassVerifier.java --self-test
```

The original input can instead be a directory. The recompiled input must be a directory; **every** `.class` beneath it is selected, including generated and nested classes. Match by exact slash-separated relative entry name. There is no dependency discovery, package-prefix inference, name remapping, original-JAR class loading, or multi-release runtime overlay. A `META-INF/versions/N/...` entry is a distinct entry, not an alias for a base class. Original JAR duplicates/unsafe entry paths are reported as global errors, including outside the selected scope. An entry's internal class name must agree with its logical entry path.

Exit codes are stable:

| Exit | Meaning |
| --- | --- |
| `0` | Nonempty selected scope has only `MATCH` results, with no global errors; or self-tests pass. |
| `1` | At least one `MISMATCH`, `ORIGINAL_MISSING`, or `UNRESOLVED`; an empty selection; or a recorded global error. |
| `2` | Invalid CLI arguments, fatal filesystem/archive I/O, or self-test/tool failure. A report is not guaranteed on fatal failure. |

Do not infer success from the presence of an old JSON file: check the current process exit status and parse the current report. Reports are staged in the destination directory and moved into place atomically where the filesystem supports it; otherwise a completed staged file is moved with replacement. The output must not overlap either input tree or overwrite the original JAR. The tool does not alter either input.

JSON schema version `1`:

| Field | Meaning |
| --- | --- |
| `schema_version`, `tool`, `policy` | `1`, `RecoveredClassVerifier`, `resolved-class-structure-v1`. |
| `selected_scope_matches` | True only under the exit-0 comparison condition above. |
| `whole_original_jar_proven` | Always false. |
| `target_classes_loaded_or_executed` | Always false. |
| `original_jar_sha256` | SHA-256 of the original JAR, checked again after comparison; empty for an original directory. |
| `original_class_entries` | Number of unique original class entry names. |
| `selected`, `matched`, `mismatched`, `original_missing`, `unresolved` | Selected-entry counters. |
| `original_only_count`, `original_only` | Count and sorted exact names of original classes absent from the recompiled scope. These entries are retained but not parsed or verified. |
| `errors` | Global comparison errors; any entry causes failure. |
| `results` | One row per selected relative class entry, sorted by entry name. |
| `ignored`, `limits`, `scope` | Explicit comparison policy and scope disclosures. |

Each result contains `entry`, `status`, `original_sha256`, `recompiled_sha256`, `reason`, and `differences`. Status is one of `MATCH`, `MISMATCH`, `ORIGINAL_MISSING`, or `UNRESOLVED`. Hashes can be empty if input reading failed or an original is absent. Unsupported or malformed classes are `UNRESOLVED`, even when the two files are byte-identical. `MISMATCH` retains the first 40 differing canonical facts; each displayed value is limited to 300 characters. The actual comparison uses the full fact, not the clipped diagnostic. Reports include literal constant data in mismatch diagnostics and entry names; they are not a secret-redaction tool.

## Comparison policy

The bounded reader, modified-UTF-8 decoding, typed constant-pool checks, instruction walk, and branch/handler boundary checks follow the approach inspected in `BytecodeIndex.java`. This is a standalone implementation: it does not modify, launch, compile against, or require that tool. Unlike the inventory index's redacted numeric/string values and opaque attributes, the comparator retains constant values and refuses unimplemented attributes.

Compared structures:

- Classfile major/minor version, class name, superclass, access flags, and ordered interfaces.
- All fields and methods by exact name plus descriptor, access flags, and supported declaration attributes. Synthetic members are included. Missing, extra, or changed descriptors fail. Member declaration order is ignored.
- Every decoded instruction and operand, including immediate constants, local slots and increments, array types/dimensions, switch keys, invocation kinds and argument counts, and member/type references. Reserved opcodes and invalid operands fail closed.
- Constant-pool references resolved to typed symbolic values: owner/name/descriptor, class and string contents, method types, method-handle kinds and targets, and integer/long/float/double raw bits. Floating signed zero and NaN payload bits are not collapsed. Unused pool entries are validated but not compared.
- Branches, switch destinations, exception table ranges and handlers, stack map frame locations, and uninitialized-object locations represented by instruction ordinal. Exception handler order is preserved because it determines precedence.
- Exact `max_stack` and `max_locals`. Stack maps retain frame operations, verification types, and resolved object types. Compact/extended encodings of same and same-locals-one-stack frames are normalized. Other alternative frame encodings may conservatively mismatch.
- `ConstantValue`, `Signature`, `Exceptions`, `Synthetic`, `Deprecated`, `InnerClasses`, `EnclosingMethod`, `NestHost`, `NestMembers`, `PermittedSubclasses`, and `MethodParameters`.
- Runtime-visible/invisible declaration and parameter annotations, annotation defaults, and recursively typed annotation elements. Annotation list/element order is strict.
- `BootstrapMethods`, invokedynamic call sites, and acyclic `CONSTANT_Dynamic`, including the bootstrap method handle and recursively resolved arguments. Bootstrap table order is normalized by sorting resolved rows; duplicate rows remain significant. Bootstrap indices and CP indices do not determine equality.

Ignored differences are limited to `SourceFile`, `SourceDebugExtension`, `LineNumberTable`, `LocalVariableTable`, `LocalVariableTypeTable`, unused constant-pool entries, pool numbering, member declaration order, `ldc` versus `ldc_w`, and switch padding. Structured debug tables are still read and checked for valid pool types, ranges, and local slots. Class versions and nondebug attributes must match even if a different compiler emits equivalent behavior.

Support/refusal boundaries:

- Nonpreview classfile versions 45 through 69 are accepted (45 also permits minor versions 1–3). Later versions and preview minor versions are unresolved.
- Every unrecognized attribute is unresolved, including type annotations, `Record`, module structures, legacy `StackMap`, and vendor extensions. There is no opaque-attribute equality shortcut.
- Legacy `jsr`/`ret`, cyclic dynamic-constant/bootstrap graphs, excessive recursion, truncated input, reserved tags/opcodes, bad branch targets, invalid exception ranges, and invalid stack map structures are unresolved.
- Class inputs and canonical/report JSON are bounded at 64 MiB; recursive structures have a depth bound of 128. Bounds are conservative refusals, not successful comparisons.
- This is not a full JVM verifier: it does not perform operand-stack type flow, linkage/dependency resolution, access-control verification, or class-loader/module-environment analysis. Native implementation bodies, resources, packaging/signatures, agents/instrumentation, reflection enumeration order, and VM/layout-dependent behavior are outside the claim. Original-directory snapshots are not globally hashed or locked. Inputs should be quiescent during a run.
- Strict structural mismatches can result from compiler-generated helper methods, stack/local allocation, class versions, annotation metadata, or a different but equivalent instruction sequence. The tool does not rewrite either class to force agreement.

## Executed evidence

All generated compiler classes, fixtures, and standalone proofs are under `build/deobfuscation/recompile-proof`. The parent-provided 92-holder comparison additionally writes the explicitly requested `build/deobfuscation/apollo-recompile/equivalence.json`. No target code is executed by any proof command.

The following commands use the installed compiler/runtime paths for reproducibility; ordinary `java`/`javac` on a suitable JDK work as well.

```powershell
$jdk21 = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin'
$jdk8 = 'C:\Program Files\Eclipse Adoptium\jdk-8.0.492.9-hotspot\bin'
$proof = 'build/deobfuscation/recompile-proof'
& "$jdk21/javac.exe" --release 17 -Xlint:all -Werror -d "$proof/tool" tools/deobfuscation/RecoveredClassVerifier.java
& "$jdk21/java.exe" -cp "$proof/tool" RecoveredClassVerifier --self-test
```

Self-test fixtures compile Java sources with annotation processing disabled; supplemental classfile mutations/writers cover structures Java source syntax cannot directly emit. The tool invokes the JDK compiler only for these fixtures and never starts a fixture's main method, class initializer, bootstrap method, or other target code.

Three unmodified, nonobfuscated decompiled enum sources were selected independently of the recovered overlay:

```powershell
& "$jdk8/javac.exe" -proc:none -implicit:none -g:none -encoding UTF-8 `
  -sourcepath "$proof/empty-sourcepath" -d "$proof/real-jdk8" `
  ../decompiled/render-complete/raw/com/lunarclient/apollo/module/title/TitleType.java `
  ../decompiled/render-complete/raw/com/lunarclient/apollo/api/ApiRequestType.java `
  ../decompiled/render-complete/raw/com/lunarclient/apollo/client/mod/LunarClientModType.java
& "$jdk21/java.exe" -cp "$proof/tool" RecoveredClassVerifier `
  --original ../lunar-original.jar --recompiled "$proof/real-jdk8" `
  --output "$proof/real-jdk8-equivalence.json"
```

JDK 8 compiler version was `javac 1.8.0_492`. The original `TitleType` is classfile major version 52. Using a compiler that emits the same enum strategy avoids introducing a synthetic helper solely due to compiler-generation differences. The source files are not edited or executed.

The parent independently compiled its Apollo holder scope with `javac --release 8` and supplied `build/deobfuscation/apollo-recompile/classes`. Its compilation is separate evidence, not performed or inferred by this tool. Comparator command:

```powershell
& "$jdk21/java.exe" -cp "$proof/tool" RecoveredClassVerifier `
  --original ../lunar-original.jar --recompiled build/deobfuscation/apollo-recompile/classes `
  --output build/deobfuscation/apollo-recompile/equivalence.json
```

Completed standalone outcomes:

```text
# javac --release 17 -Xlint:all -Werror ...
compile_exit=0
# RecoveredClassVerifier --self-test
self-test: PASS (40 checks; target classes never loaded or executed)
self_test_exit=0

# javac 1.8.0_492: the three untouched enum sources above
compile_exit=0
# RecoveredClassVerifier: original JAR versus real-jdk8
selected=3 matched=3 mismatched=0 original_missing=0 unresolved=0 original_only=17429 errors=0 selected_scope=MATCH
verify_exit=0
```

All three selected entries matched despite different raw classfile hashes:

| Entry | Result |
| --- | --- |
| `com/lunarclient/apollo/api/ApiRequestType.class` | `MATCH` |
| `com/lunarclient/apollo/client/mod/LunarClientModType.class` | `MATCH` |
| `com/lunarclient/apollo/module/title/TitleType.class` | `MATCH` |

The original JAR has 17,432 unique class entries. Its SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. `real-source-hashes.json` records the exact three source SHA-256 values; `real-jdk8-equivalence.json` records both original and rebuilt hashes for each selected entry and all 17,429 original-only entry names.

The 40 self-tests cover debug-only changes; actual CP-index reordering; an `ldc`/`ldc_w` boundary crossing with branch, switch-padding, and stack-map relocation; changed integer/long/floating/string constants; changed branches, descriptors, access, catch types, switch keys, and handler precedence; invokedynamic/lambda/concat bootstraps; dynamic constants with recursively resolved arguments; declaration and parameter annotations; malformed and unsupported structures; exact scoped JAR/directory comparisons; missing/empty scopes; original-only retention; identical unsupported input; and JSON escaping. Cyclic constants, record attributes, invalid branches/handlers/frames, reserved opcodes, preview versions, truncation, unknown attributes, and legacy subroutines are explicitly refused. Every check name is retained in `self-test/self-test.json` and `self-test.log`.

Three separate JVM CLI invocations (not just in-process assertions) exercised failure exit statuses:

```text
# --original .../self-test/baseline/classes --recompiled .../self-test/constant/classes
selected=1 matched=0 mismatched=1 original_missing=0 unresolved=0 original_only=0 errors=0 selected_scope=FAIL
mismatch_exit=1
# --original .../self-test/missing-original --recompiled .../self-test/baseline/classes
selected=1 matched=0 mismatched=0 original_missing=1 unresolved=0 original_only=0 errors=0 selected_scope=FAIL
missing_exit=1
# --original .../self-test/baseline/classes --recompiled .../self-test/unsupported/classes
selected=1 matched=0 mismatched=0 original_missing=0 unresolved=1 original_only=0 errors=0 selected_scope=FAIL
unresolved_exit=1
```

Their full invocations use the same `java -cp "$proof/tool" RecoveredClassVerifier` prefix, the input paths above relative to `$proof`, and outputs `$proof/cli-mismatch.json`, `$proof/cli-missing.json`, and `$proof/cli-unresolved.json`. Per-command stdout is retained in adjacent `.log` files and actual exit statuses in `cli-exits.txt`.

Read-back parsed the completed reports with PowerShell `ConvertFrom-Json` and checked result counts, original-only list length, selected-scope success/failure flags, and the 40-test manifest:

```text
readback=PASS original_sha256=6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441 selected=3 matched=3 original_only=17429 self_tests=40 cli_negative_reports=3
```

The parent-provided Apollo holder scope completed with a strict failure:

```text
selected=92 matched=77 mismatched=15 original_missing=0 unresolved=0 original_only=17340 errors=0 selected_scope=FAIL
verify_exit=1
apollo_readback=PASS selected=92 matched=77 mismatched=15 unresolved=0 original_only=17340 original_sha256=6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

The 15 mismatches contain **73 added `Deprecated` marker attributes** (72 field markers and one class marker) in the rebuilt files; the original side lacks those marker attributes. Every retained differing fact was checked to be exactly an absent-to-present `/Deprecated` marker, and no class reached the 40-difference cap. Thus there were no instruction, declaration, annotation-value, exception-handler, or other supported-metadata differences in this particular run beyond the marker additions. The comparator deliberately retains the strict failure; this classification is not a separate behavioral-equivalence proof. No holder sources or generated classfiles were altered to remove the discrepancy.

| Mismatching holder (`com.lunarclient.apollo.mods.impl`) | Added marker attributes |
| --- | ---: |
| `ModCrosshair` | 11 |
| `ModDirectionHud` | 1 |
| `ModHitbox` | 4 |
| `ModMotionBlur` | 1 |
| `ModNametag` | 1 |
| `ModOverlayMod` | 2 |
| `ModPackDisplay` | 3 |
| `ModParticleChanger` | 6 |
| `ModPing` | 14 |
| `ModScrollableTooltips` | 2 |
| `ModSkyblock` | 4 |
| `ModStopwatch` | 15 |
| `ModTab` | 1 |
| `ModUhcOverlay` | 7 |
| `ModWaypoints` | 1 |

`build/deobfuscation/apollo-recompile/equivalence.json` contains the full 92-entry results and all 17,340 original-only entry names. `build/deobfuscation/recompile-proof/apollo-mismatches.json` retains the complete mismatch diagnostics and `apollo-classification.json` records the checked classification. The compiled Apollo scope and its input sources remain the parent's work.

Proof files under `build/deobfuscation/recompile-proof` include `tool-compile.log`, `tool-exit.txt`, `self-test.log`, `self-test/self-test.json`, `jdk8-version.txt`, `jdk21-version.txt`, `real-jdk8-compile.log`, `real-jdk8-verifier.log`, `real-jdk8-exit.txt`, `real-jdk8-equivalence.json`, `real-jdk8-readback.json`, `real-source-hashes.json`, the three `cli-*.json`/`.log` pairs, `cli-exits.txt`, `readback.log`, `apollo-verifier.log`, `apollo-exit.txt`, `apollo-readback.log`, `apollo-mismatches.json`, and `apollo-classification.json`.

## Separate compiler-metadata roundtrip

`tools/deobfuscation/RestoreCompilerMetadata.java` is a separate JDK-only tool. The strict verifier and its `resolved-class-structure-v1` policy remain unchanged. The plain-javac 77-match/15-mismatch report above is retained at `build/deobfuscation/apollo-recompile/equivalence.json`; the roundtrip writes a distinct output tree and distinct reports.

This step reproduces **only the presence pattern of zero-length `Deprecated` marker attributes** from the original artifact. It does not edit Java sources, remove or invent `@Deprecated` annotations, rewrite constant-pool entries, change instructions, or erase arbitrary compiler metadata. Runtime-visible/invisible annotation bytes are retained exactly even when their contents differ from the original. A new source compilation alone still has the documented 77/15 strict result.

Restoration CLI (JDK 17+, from `fabric-mod`):

```powershell
java tools/deobfuscation/RestoreCompilerMetadata.java --original <jar-or-directory> --recompiled <classes-directory> --output <new-or-empty-classes-directory> --report <json>
java tools/deobfuscation/RestoreCompilerMetadata.java --self-test
```

The tool selects exactly the recompiled tree's relative `.class` entries and copies classfiles only. For each input marker it requires an exact original class and a matching site identified by owner, kind (`class`, `field`, or `method`), name, and descriptor. Constructors are method sites and overload descriptors are significant. If the original site contains the marker, it is retained. If the original site exists without the marker, exactly that six-byte zero-body attribute header is removed and that declaration's two-byte attribute count is decremented. If a marked site cannot be matched, restoration fails. Missing markers are never added. Unknown attribute payloads remain opaque and are copied byte-for-byte.

The original input and rebuilt input are read-only. Physical path ancestors are resolved before overlap checks, and output must be a distinct new or empty directory; a populated output tree is refused. The JSON report must be outside both inputs and the class output. Malformed parsed structures, nonzero-length markers, duplicate declarations/attributes, duplicate archive entry names, unsafe paths, missing original entries, and input/output overlap fail. Preflight covers the full selected batch before a private staging directory is published. Classfiles are bounded at 64 MiB and total input/reference preflight bytes at 512 MiB. Opaque payloads and JVM type flow/linkage are not validated by this helper; subsequent strict verification remains required.

Exit `0` means the transformation completed or self-tests passed; it **never** means equivalence. Exit `2` means an invalid invocation, malformed/ambiguous input, path refusal, or fatal failure. Check the exit status and current report together: publication and report writing are separate filesystem operations, so a later report I/O failure can leave a published but unverified class directory.

Restoration report schema version `1` contains `tool`, `policy` (`remove-only-added-zero-length-Deprecated-v1`), `complete`, original JAR SHA-256, input/output paths, selected/changed/unchanged class counts, total marker removals, and per-class `results`. Each class records original/recompiled/output hashes, exact removed and retained sites, marker counts, a constant-pool hash, preserved complete `Code`-attribute hashes by method, and `only_expected_bytes_changed`. Unchanged source spans and all retained attribute bytes are checked independently after editing. Its `output_equivalence_verified` is always `false`, and `equivalence_status` is always `UNVERIFIED_REQUIRES_STRICT_COMPARATOR`. That report records only the restoration; a later strict comparator report supplies its own separate result.

Roundtrip commands for the parent-provided 92-holder scope:

```powershell
& "$jdk21/javac.exe" --release 17 -Xlint:all -Werror -d "$proof/tool" tools/deobfuscation/RestoreCompilerMetadata.java
& "$jdk21/java.exe" -cp "$proof/tool" RestoreCompilerMetadata --self-test
& "$jdk21/java.exe" -cp "$proof/tool" RestoreCompilerMetadata `
  --original ../lunar-original.jar --recompiled build/deobfuscation/apollo-recompile/classes `
  --output build/deobfuscation/apollo-recompile/original-metadata/classes `
  --report build/deobfuscation/apollo-recompile/original-metadata/restoration.json
& "$jdk21/java.exe" -cp "$proof/tool" RecoveredClassVerifier `
  --original ../lunar-original.jar --recompiled build/deobfuscation/apollo-recompile/original-metadata/classes `
  --output build/deobfuscation/apollo-recompile/original-metadata/equivalence.json
```

Executed results:

```text
# RestoreCompilerMetadata compilation: --release 17 -Xlint:all -Werror
compile_exit=0
# RestoreCompilerMetadata --self-test
self-test: PASS (32 checks; target classes never loaded or executed)
self_test_exit=0
# RestoreCompilerMetadata: all 92 parent-provided classes
selected=92 changed=15 unchanged=77 removed_deprecated_markers=73 output_equivalence=UNVERIFIED
restore_exit=0
# Unchanged RecoveredClassVerifier: the separate original-metadata/classes output
selected=92 matched=92 mismatched=0 original_missing=0 unresolved=0 original_only=17340 errors=0 selected_scope=MATCH
strict_verifier_exit=0
```

The 32 restoration self-tests compile an offline Java fixture with class, field, constructor, overloaded-method, and runtime-visible `@Deprecated` annotations. Tests retain original-present markers, remove exactly the original-absent markers at four independently selected sites, compare the output with independently prepared expected bytes, preserve all nonmarker attributes and annotation bytes, preserve constant-pool bytes and complete `Code` attributes, keep missing markers missing, preserve opaque class/Code subattributes, exercise JAR and directory inputs, and refuse malformed markers/code, truncation, duplicate attributes/archive entries, unmatched marked sites, path overlap, and populated outputs. A failed malformed-input preflight is checked to publish no output. The full check list is in `build/deobfuscation/recompile-proof/metadata-self-test/self-test.json`; individual fixture runs stay in that directory under `run-*`.

A separate actual CLI refusal was also executed:

```powershell
& "$jdk21/java.exe" -cp "$proof/tool" RestoreCompilerMetadata `
  --original ../lunar-original.jar --recompiled build/deobfuscation/apollo-recompile/classes `
  --output build/deobfuscation/apollo-recompile/classes `
  --report "$proof/metadata-overlap-must-not-exist.json"
```

```text
RestoreCompilerMetadata: input/output overlap
overlap_exit=2 no_report_created=True
```

The plain-javac and restored results must be kept distinct:

| Actual strict-comparator input | Strict matches | Strict mismatches | Process exit |
| --- | ---: | ---: | ---: |
| Parent's plain `apollo-recompile/classes` | 77 | 15 | 1 |
| Separate `apollo-recompile/original-metadata/classes`, after the recorded marker-only transformation | 92 | 0 | 0 |

Read-back parsed all three Apollo reports and the 32-test manifest. It cross-checked every original/recompiled/output class hash against the plain and restored strict reports and the actual input/output files. All 92 original input class hashes remained unchanged. Exactly 15 classes lost 438 bytes total (six bytes for each of 73 marker headers); the other 77 copies are byte-identical to their recompiled inputs. The transformation recorded and checked 184 complete `Code`-attribute hashes and each class's unchanged constant pool. **None of the 92 output classfiles has the same raw SHA-256 as its original JAR classfile**; the result is equality under the strict comparator's documented policy, not raw classfile identity.

The unchanged verifier source SHA-256 remains `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. The preserved plain-javac failure report SHA-256 remains `b5e27fcbe39caa0fbaf6aa463bd44603ea5383d9b86fefdf9ceabbc20624d997`.

The new artifacts are:

- `build/deobfuscation/apollo-recompile/original-metadata/restoration.json`: transformation details and per-site removals; still explicitly unverified as an equivalence report.
- `build/deobfuscation/apollo-recompile/original-metadata/equivalence.json`: the unchanged strict comparator's 92-match selected-scope result, including all 17,340 original-only unverified entry names.
- `build/deobfuscation/recompile-proof/metadata-self-test.log`, `metadata-tool-exit.txt`, `metadata-restore.log`, `metadata-equivalence.log`, `metadata-roundtrip-exits.txt`, `metadata-overlap-refusal.log`, `metadata-overlap-exit.txt`, and `metadata-readback.json`: logs, statuses, and the checked hash/count read-back. Successful compilation emitted no diagnostics.

A passing subset cannot establish recovery or parity for the remaining original classes. A strict match after this explicitly recorded metadata transformation does not mean plain-javac classfiles matched, raw classfile bytes are equal, original source text was recovered, or the full mod/client was recovered.
