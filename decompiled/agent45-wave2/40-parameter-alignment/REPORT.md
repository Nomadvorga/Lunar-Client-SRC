# Task 40: shortened parameter annotation tables

Status: **COMPLETE — bounded original-JAR ambiguity investigation and synthetic regression checks**.

**No new original annotation-to-formal-parameter alignment was proved. All 26 affected annotation rows remain ambiguous, with null formal indices.** New proof was obtained for the constructor roles of hidden parameters and for the unchanged parser's conservative handling of controlled synthetic inputs. No shared extractor, generated output, admission, sealed candidate, or other worker tree was changed.

## Original inputs and measured scope

Read the wave instructions, deobfuscation README, current `MemberAnnotationIndex.java` parameter-attribute branch, its guide and saved outputs before investigating. Task 38 and Task 39 reports were inspected as read-only background; their tests and trees were not run or modified. The first inspection artifacts (`analyze.cjs`, `inspection.json`, and `constructor-evidence.json`) are retained unchanged. Subsequent evidence is in `attempt-02/`.

The original JAR was freshly SHA-256 checked against the saved report:

```text
lunar-original.jar
bytes: 58984756
SHA-256: 6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
```

All four published CSV sizes and hashes matched their saved report. The selected original classes additionally matched their exact `member-coverage.csv` class hashes. The existing index's **17,432 parsed classes and 4,047 parameter annotations are preexisting coverage**, not a new whole-JAR extraction. This task selected every nonempty annotation row already labeled `parameter_attribute[n]`, read the ZIP directory, and inflated only its 17 affected physical classes. It did not search the whole JAR for shortened attributes containing no annotations.

| Fresh bounded measurement | Count |
| --- | ---: |
| Shortened-table annotation rows | 26 |
| Original physical classes | 17 |
| Original constructors / shortened attributes | 25 / 25 |
| Selected `MethodParameters` attributes | 0 |
| Selected constructors with LocalVariableTable entries | 0 |
| Enum classes / constructors / annotation rows | 14 / 22 / 23 |
| Enum constructors proved directly / through delegation | 14 / 8 |
| Enclosing-instance classes / constructors / annotation rows | 3 / 3 / 3 |
| Signatures corroborating the descriptor suffix after the hidden prefix | 23 |
| Proven annotation-to-formal mappings | **0** |
| Explicitly ambiguous annotation rows | **26** |

Every affected attribute is `RuntimeInvisibleParameterAnnotations`. `attempt-02/parameter-tables.json` records all 25 exact owner/name/descriptors, attribute names, byte offsets, payload lengths/hashes, descriptor counts, `num_parameters`, annotated table entries, and classification. `attempt-02/constructor-evidence.json` records the class hashes, flags, own `InnerClasses` entry, fields, method attributes, signatures, local-slot identities, and symbolic original Code with bytecode offsets. Primitive/string annotation payloads and unrelated original string constants are not persisted in these evidence files.

## What the original bytecode establishes

For each of the 22 enum constructors, descriptor parameters 0 and 1 are `Ljava/lang/String;` and `I`. Straight-line argument-origin tracking proves that locals 1 and 2 are passed unchanged as the first two arguments either to `java/lang/Enum.<init>(Ljava/lang/String;I)V` or to another exact constructor of the same owner. The eight delegation chains terminate in a directly checked enum-super call. The extractor refuses unimplemented instructions before this leading call rather than guessing a stack state. Full chains and exact constructor descriptors/bytecode offsets are in `attempt-02/constructor-role-proofs.json`.

For each of the three non-static member classes, its own `InnerClasses` entry identifies the enclosing owner. Descriptor parameter 0 has that owner's type. Original bytecode `aload_0; aload_1; putfield` stores it at offset **2** into a matching `ACC_FINAL | ACC_SYNTHETIC` field (`0x1010`). This proves the enclosing-instance role; there is no observed synthetic/mandated **parameter flag**, because `MethodParameters` is absent.

Two concrete examples expose the distinction:

* `net/kyori/adventure/text/event/ClickEvent$Action.<init>(Ljava/lang/String;ILjava/lang/String;ZLjava/lang/Class;)V` has a three-entry invisible table with `NotNull` annotations at attribute indices 0 and 2. Offset **3** calls `Enum.<init>(Ljava/lang/String;I)V` with locals 1 and 2. Its signature erases to `(Ljava/lang/String;ZLjava/lang/Class;)V`. This strongly supports the familiar source-suffix interpretation, under which the rows would refer to formal indices 2 and 4, but does not authenticate the annotation table's omission policy. The rows stay ambiguous.
* `net/kyori/adventure/translation/AbstractTranslationStore$Translation.<init>(Lnet/kyori/adventure/translation/AbstractTranslationStore;Ljava/lang/String;)V` has one invisible table entry bearing `NotNull`. Offset **2** stores local 1 to synthetic final `this$0`. Later code null-checks the String argument. The one table entry still does not explicitly bind itself to formal index 1; bytecode behavior and a nullness annotation are independent evidence. No mapping is promoted.

The JAR lacks an independently authenticated producer/obfuscator contract tying these shortened table indices to descriptor positions. Neither a hidden-prefix role, a generic `Signature`, an annotation name, nor the matching count difference supplies that missing relation. The shared parser's policy at lines 417–429 remains appropriate: preserve the attribute index.

## Machine-readable mapping

* `attempt-02/resolved.json`: `count: 0`, empty `mappings`.
* `attempt-02/ambiguous.json`: all **26** rows, uniquely identified by input CSV line and complete member identity. Every `formal_parameter_index` and `local_variable_slot` is null. Each row includes class hash, exact attribute and byte offset, visibility, table/annotation indices, annotation descriptor, reason codes, and a JSON pointer into the original constructor evidence.

The ambiguous file also records unrestricted descriptor candidates, conditional ranges for an explicitly assumed order-preserving omission model, and a conventional hidden-prefix candidate. Those candidates are labeled **unproven assumptions**, kept separate from the null mapping fields, and must not be consumed as resolved facts. No ordering model, annotation applicability rule, source-level parameter name, or synthetic-parameter exclusion was silently imposed.

## Fresh regression evidence

The current, unchanged `MemberAnnotationIndex.java` was freshly compiled together with the owned `ParameterRegression.java`. Only this tooling/test harness was executed. It reads classfiles as bytes and invokes the parser API; it does not define, reflect on, initialize, or call original or fixture classes.

| Check | Result |
| --- | --- |
| Exact shortened rows from the 17 original selected classes, independently decoded and compared with the unchanged parser | **17 passed** |
| javac fixtures compiled with and without `-parameters` | **14 class cases passed** |
| Narrow synthetic table/flag mutations | **13 cases passed** |
| Total unchanged-parser case outcomes | **44 passed, 0 failed** |
| Additional explicit compiler/structure assertions | **5 passed** |
| Protected inspected inputs and initial artifacts before/after/final | **15 unchanged** |

The 14 compiled class cases include four annotation-class cases with empty parameter inventories; they are not counted as parameter-bearing methods. Ten compiled class cases have parameter-bearing constructors/methods. The fixture methods are never executed.

The synthetic checks cover visible/invisible tables independently, full-table formal indexing, empty table slots, zero-entry attributes, prefix/suffix shortening, unequal visible/invisible counts, synthetic-first/middle/last and mandated-first `MethodParameters` flags, long/double local-slot widths, excessive table counts (expected `parameter_count`), and a truncated table (expected `truncated`). Every shortened annotation remains in `parameter_attribute[n]` even when flags are present. The parser's opaque treatment of `MethodParameters` is characterized, not advertised as metadata validation.

A controlled javac local-class constructor has descriptor `(LParameterFixtures;Ljava/lang/String;Ljava/lang/String;)V`. With `-parameters`, its outer argument is mandated, its explicit middle String is ordinary, and its captured final String is synthetic. Both annotation tables contain just the explicit source parameter. Thus **right-aligning that one-entry table chooses formal index 2, while the known fixture source parameter is formal index 1**. This is a concrete compiler-generated counterexample to unconditional right alignment, not a claim that the original constructors share this exact capture pattern.

A second structural witness keeps either the first or last equally annotated row of the same three-parameter fixture. These two shortening histories produce byte-identical synthetic classfile data, including identical unchanged Code and `MethodParameters`. The unchanged parser accepts both and retains their table indices. This illustrates the information loss; the mutants are bounded parser fixtures, not asserted JVM-verified executable classes or reconstructed original producer histories.

Static `javap` independently disassembles the synthetic enum/member/local fixtures and one flag mutation. A separate final check disassembles all 17 original classes and matches all 25 selected constructors' exact descriptors, annotation table counts, absent `MethodParameters`, signatures where present, and every decoded instruction offset/mnemonic. Its receipts preserve command arguments, stdout fingerprints and sanitized comparison results; raw original javap output is deliberately not saved because it contains unrelated literal constants. See `attempt-02/original-javap-checks.json` for the measured instruction count.

## Actual execution and reproduction

Working directory: `D:/projects/Lunar-client-crack`.

Preparation used read-only file/directory tools, `git status --short`, `Get-Command`, the pinned Java version command, bounded PowerShell CSV summaries, and two initial static javap views of `ClickEvent$Action`. A `python --version` availability probe failed because Python is unavailable; Python was not installed or used. No initial artifact was discarded.

Core commands actually run:

```powershell
& 'C:/Program Files/nodejs/node.exe' 'decompiled/agent45-wave2/40-parameter-alignment/analyze.cjs'
& 'C:/Program Files/nodejs/node.exe' 'decompiled/agent45-wave2/40-parameter-alignment/attempt-02/reproduce.cjs'
& 'C:/Program Files/nodejs/node.exe' 'decompiled/agent45-wave2/40-parameter-alignment/finalize.cjs'
```

The reproduction script records each exact executable/argument array, stdout, stderr and exit code under `attempt-02/commands/`. It ran Node/Java/javac version checks; compiled the unchanged parser and owned harness with `--release 21 -encoding UTF-8 -proc:none -implicit:none`; compiled fixtures twice with `-g:none`, once additionally with `-parameters`; executed `ParameterRegression` with `-Xmx256m`; and ran static synthetic javap. The finalizer's 17 original static javap receipts are recorded separately. The pinned JDK is Temurin **21.0.11+10-LTS**. Exact executable/source/input hashes are in `attempt-02/input-hashes.json`.

The scripts refuse completed/existing attempt destinations. For another reproduction, copy the owned scripts to a new attempt, update their owned attempt/build paths, and preserve these outputs. Do not rerun them onto delivered files or run the shared extractor CLI, whose normal output tree is shared.

All created paths, including owned build classes and synthetic mutants, are enumerated by root `result.json` and hashed by `FILES.json` (the inventory omits its own self-hash). Original bounded-reader outputs are in `attempt-02/constructor-evidence.json`; no original classes were emitted or regenerated.

## Proven and unproven boundary

Proved here: exact selected original input fingerprints and raw table structure; 22 enum and three enclosing-instance parameter-role classifications; all reported unchanged-parser and synthetic structural checks; independent static original instruction/metadata cross-checks.

**Not proved:** any original shortened annotation row's formal alignment, original compiler history, source identity, whole-JAR annotation validation, general JVM verification, static reachability beyond the recorded constructor paths, runtime activation, or whole-client readiness. The initial bounded reader and synthetic mutants are not full classfile verifiers. The independent bytecode check compares offsets/mnemonics, not every symbolic operand; the role-proof script separately checks the specific invocation/store symbols it relies on.

No network, dependency installation, nested agent, Gradle build, target/native execution, original-class loading, shared edit, or admission was performed. The dirty workspace was preserved.

Next action: retain `parameter_attribute[n]` for these rows. Resolve only after obtaining an independently authenticated producer convention or original source/metadata that directly binds a table entry to its formal parameter; metadata flags or a count difference alone are insufficient.
