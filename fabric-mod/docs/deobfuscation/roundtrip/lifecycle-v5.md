# Lifecycle v5: two complete settings implementations pass the adapted strict gate

November 29, 2026. Workstream 7 continues the supported settings neighbors of
[lifecycle-v4](lifecycle-v4.md) and [lifecycle-v3](lifecycle-v3.md).
**New ordinary matches: 0. New adapted matches: 2.** Both complete compilation
units pass the unchanged `RecoveredClassVerifier`, policy
`resolved-class-structure-v1`, after the unchanged candidate-only frame-liveness
transform. Both raw failures are retained. The two annotation-blocked controllers
are excluded and were not compiled or compared again.

Let `P` abbreviate
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC`.

| Complete selected class entry | Useful retained implementation | Raw strict | Adapted strict |
| --- | --- | --- | --- |
| `P/COCIOCRRHIIRIROIHICIROOIIHCHIR.class` | Keybind settings: validity predicate, JSON load/save, category filtering, getters and full constructor | MISMATCH: 3 StackMapTable facts | MATCH |
| `P/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/RHRIIIOICIOOICOHOIHHIIRORHORIR.class` | Panel settings: panel-index JSON load/save, float positions, integer index and reset accessors, constructor | MISMATCH: 2 StackMapTable facts | MATCH |

The selected closure contains **two entire source files and every emitted class**.
It emits exactly two classfiles, no nested/anonymous/synthetic classfiles. Every
emitted class is retained and compared at both raw and adapted stages. The final
whole selected set reports selected=2, matched=2, mismatched=0, unresolved=0,
original_missing=0, errors=0. There are 17,430 unselected original entries. Binary
interfaces and other dependencies are not additional recovered sources.

## What is new and what remains unchanged

V2 recorded these implementations as supported failures in larger support scopes.
Those saved reports were read and hashed, not rerun. This new complete two-unit
closure measures the previously untested candidate-only frame-liveness pipeline.
Its exact source files are byte-identical to both the sealed v2 candidates and
their raw CFR inputs under `decompiled/render-complete/raw/`. No source repair was
necessary: the raw strict verdicts identify only five method StackMapTable facts.
No prior successful helper, historical option-holder proof, or controller is
selected or claimed again.

One uniform `PruneDeadFrameLocals --encoding compact` pass changes **9 frames and
prunes 17 local slots**: 6 frames/9 slots in keybind settings, 3 frames/8 slots in
panel settings. Its candidate-only analysis removes dead local types and emits
compact frame encoding. Hash-linked receipts establish idempotence and byte
preservation outside StackMapTable attribute data and its enclosing lengths.
Instruction bytes, annotation bytes, flags, members, signatures and constant-pool
bytes are preserved. The transformer receives candidate classes, a hash-pinned
candidate snapshot, and its own unchanged source; it receives no original class,
original code or original frames. It performs no hierarchy lookup, target class
loading, frame/max computation, or metadata stripping.

The strict oracle then independently compares both transformed classes against
the untouched original JAR. Its two MATCH verdicts are structural acceptance
under the existing policy. They do not prove original Java source identity,
general behavioral equivalence, JVM verification or runtime/client equivalence.

## Compiler binding and honest adapted classification

The real original JAR and the existing local Guava 33.3.1-jre, fastutil 8.5.15 and
Lombok 1.18.30 JARs form the entire target classpath. ASM 9.8 core/tree/analysis
are helper-only dependencies; ASM commons is also pinned on the helper classpath.
There are no downloads, fabricated dependencies, generated annotation substitutes
or fake accessors.

The unchanged `OriginalSourceCompiler` uses two lookup-only exclusions:

- `P/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`
- `com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`

Each exact class also names a package prefix needed by this closure. Both requested
exclusions are observed in the compiler log. Original class bytes are not rewritten;
the hidden classes and real package witnesses are hash-pinned in the evidence.
Because this pipeline uses a compiler lookup adaptation and a postcompile frame
transform, both new identities are explicitly **source-derived-adapted**. No
ordinary matching manifest or ordinary-ledger claim is created.

The source compiler is the actual full installed Temurin JDK 17.0.19 compiler,
launched through `jdk-17.0.19.10-hotspot/bin/java.exe` and its real
`ToolProvider.getSystemJavaCompiler()`. The unchanged helper sources are compiled
once with the actual `javac.exe` from that same JDK. Source options are
`--release 17 -proc:none -implicit:none -g:none -encoding UTF-8`, an empty
sourcepath and exactly two explicit source files. Java 21.0.11 launches the oracle,
candidate-only liveness tool and snapshot tool. Executable identities, versions,
source/dependency hashes and exact argument arrays are retained.

## Bounded invocation history and all selected statuses

| New operation | Invocations | Exit results |
| --- | ---: | --- |
| Target-source compiler, full two-unit closure | 1 | 0 |
| Unchanged helper-source compiler | 1 | 0 |
| Strict oracle, raw full emitted scope | 1 | 1; 0 MATCH, 2 MISMATCH, 0 UNRESOLVED |
| Strict oracle, adapted full emitted scope | 1 | 0; 2 MATCH, 0 MISMATCH, 0 UNRESOLVED |
| Candidate input snapshot / uniform frame transform | 1 / 1 | 0 / 0 |
| Static javap disassemblies, original/adapted selected classes | 4 | all 0 |
| Compiler/JVM version commands | 3 | all 0 |

The default three-source-experiment budget uses one experiment. No optional final
registered subset, safety-suite replay, historical compiler/oracle invocation,
controller retry, or dropped output occurs. A failed `python` launcher returned
exit 1 before starting an interpreter; `py -3 -B` used the existing installation
and completed setup. That launch failure is separately preserved and is not a
compiler experiment. Collection and sealing invoke no compiler or oracle.

`evidence/baseline-dedup.json` checks both selected identities against the sealed
155 ordinary and 23 non-overlapping adapted fourth-cycle identities: zero
overlap. The old six lifecycle support matches and 92 metadata-restored option
holder proofs are not counted. All raw failures survive in `raw-strict.json` and
the terminal summary; the adapted result has no selected failure.

## Durable evidence and final hashes

All following paths are relative to
`decompiled/roundtrip-candidates/lifecycle-v5/`:

- `sources/`, `selection.json`, `evidence/source-provenance.json` and
  `evidence/source-derivation.json`: complete sources, exact closure, input hashes,
  inherited no-replay links and raw/v2/candidate byte equality.
- `evidence/raw-strict.json`, `evidence/adapted-strict.json`: every exact selected
  status, original/generated SHA256 and failure fact; no additional filtering of
  the oracle's own difference values.
- `evidence/frame-pruning.json`, `frame-preservation-proof.json`,
  `raw-input-snapshot.tsv`: complete frame changes and candidate-byte invariants.
- `evidence/commands/`, `commands-index.json`, `compiler-arguments.json`,
  `compiler-worker.args`, `inputs.json`, and `disassembly/`: exact invocations,
  exits, logs, argument bytes, real toolchain/dependency identities and bytecode.
- `class-and-full-report-proof.zip`: every raw/adapted emitted class plus both
  unchanged full strict reports; archive contents were read back and SHA-checked.
  This preserves proof outside ignored build output without loose classfiles.
- `evidence/summary.json`, `RESULT.md`: claims, all selected failures and invocation
  limits. `protected-hashes.json`: before/after protected hashes and sealed prior
  lifecycle membership check. `inventory.json`: terminal inventory of every owned
  durable artifact, including this document, excluding only itself.

Build-only artifacts are confined to `fabric-mod/build/lifecycle-v5-settings/`.
The original JAR remains SHA256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
The unchanged oracle source remains SHA256
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
The final adapted class hashes are
`51ea7125b9c2d1d8433474548e0a3ff8d734b55c73aea394cd0a5a107fa30639`
(keybind) and
`035e0e91054ccc1c30fc0dc6b39e97699ab0914752f0e033233f2e079676ac51`
(panel). The proof ZIP SHA256 is
`afb17c27a84017a13403ef2f1c0bdafb0de631980f8e5536e13e8c01ba87c2c8`.

`run.py` refuses reuse of existing trial output and does not replay completed
commands. `finalize.py collect` and `finalize.py seal` only collect/validate saved
evidence. Seal writes the terminal inventory last and reads its contents back.
No Git, delegation, network, Gradle, shared/sibling/old-file edits, annotation
stripping, target loading or execution was used.
