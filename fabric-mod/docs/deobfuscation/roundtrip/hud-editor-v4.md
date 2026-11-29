# HUD editor v4: five new candidate-only frame matches

November 29, 2026. **Five previously mismatching HUD classes now pass the
unchanged strict oracle through the existing postbuild frame-liveness pass.**
Two bounded experiments selected two saved v2 classes and three saved v3
classes. Both original comparisons exited 0: **5 MATCH, 0 MISMATCH,
0 UNRESOLVED, 0 original-missing**, with no residual strict facts.

These are **five new adapted-pipeline matches and zero new ordinary-javac
matches**. No candidate source compilation or prior strict proof was repeated.
No ordinary v4 manifest was created. The v2/v3 ordinary manifests, results and
class bytes remain unchanged. No layout helper was added.

All paths below are relative to the repository root. Durable evidence is under
`decompiled/roundtrip-candidates/hud-editor-v4/evidence/`; build output is under
`fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v4/`.

## Exact selected scope

Define the original binary-name prefixes:

```text
H = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
C = H/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

Append `.class` to each owner in this table. These aliases describe roles;
they do not rename any class, field or method.

| Alias | Original binary owner | Saved ordinary status | New postbuild strict status |
| --- | --- | --- | --- |
| anchor | `H/ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | v2 MISMATCH, `fromId` frame only | MATCH |
| size | `H/OOOIOHCCCRHHIIRHHIORRIOIRORICO` | v2 MISMATCH, `equals` frames only | MATCH |
| value | `C/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` | v3 MISMATCH, `get` frames only | MATCH |
| generic | `C/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | v3 MISMATCH, width/height frames only | MATCH |
| contract | `H/HRIIORRRCCIIHRRIOHOHHIHROCIOHI` | v3 MISMATCH, scale/eligibility frames only | MATCH |

The first experiment imports exact candidate bytes from
`fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2/final/classes`.
The second imports exact candidate bytes from
`decompiled/roundtrip-candidates/hud-editor-v3/proof-workspace/fabric-mod/build/trial-05-final/classes`.
Every saved byte array is required to match its saved strict-report SHA before
staging. Every saved compiler-report input, including all five source inputs
per historical batch, is also hash-checked. The five selected source snapshots
are exact copies of those earlier candidates; source changes are empty.

The saved strict reports are pinned to these hashes:

| Historical report | SHA-256 |
| --- | --- |
| v2 `final/class-equivalence.json` | `98033c262b4adb11273d36e60d9bfec095461dffae9b6dca59a5efeb830b2d54` |
| v3 `trial-05-final/class-equivalence.json` | `27e4a2cc7314373417c358eb56566d83bf31a8cb9d4162c4d3e3e62274f18b93` |

`saved-class-provenance.json` accounts for **all ten emitted entries** in
those two historical runs, including any nested/synthetic entries had they
existed; each saved directory and its report contain exactly five entries.
Five entries are selected for new transformations. The four prior matches
(v2 direction, component interface and null-safe delegate; v3 vector) are
neither rerun nor counted again. The v3 context remains a historical
UNRESOLVED entry for `RuntimeInvisibleTypeAnnotations`, independently blocked
by synthetic-member and annotation differences. It is not selected or promoted.

The optional layout helper was not attempted. The retained v3 notes show an
unresolved package/class namespace collision with its required draw context;
this work does not supply new dependency-complete evidence that would justify
another source compilation. `RestoreSyntheticMethodNames` was unnecessary for
the five frame-only targets and was not invoked.

## New measurements and gates

| New experiment | Selected | Transform invocations | MATCH / MISMATCH / UNRESOLVED | Changed frames | Pruned local slots |
| --- | ---: | ---: | --- | ---: | ---: |
| `experiment-01-size-anchor` | 2 | 1 | 2 / 0 / 0 | 8 | 10 |
| `experiment-02-component-geometry` | 3 | 1 | 3 / 0 / 0 | 6 | 6 |
| Disjoint aggregate | 5 | 2 | 5 / 0 / 0 | 14 | 16 |

Only `uniform-compact-v1`, already established before this work, is used. There
are no source-specific frame encodings or variants chosen against originals.
Each transform receives only saved candidate classes, an independently
captured candidate SHA manifest and the identical tool-source snapshot. No
original JAR, original frame mapping, hierarchy oracle or original instruction
input is passed to the transformer. Original comparisons occur after candidate
output is fixed and the preservation gates have succeeded.

Both new raw-to-pruned strict gates exit **1 as expected** because frame facts
change. Every differing fact ends in `/StackMapTable`; all selected classes
are resolved and present. Independently, the unchanged transform's raw-byte
guard permits only StackMapTable payloads and their enclosing attribute
lengths to change. Instructions, constant pool, stacks, handlers, maxima and
all other bytes are preserved. All five classes pass the internal idempotence
check. The in-process idempotence check is not an additional policy experiment.

The independent `StackMapFrameAudit` reports no changed operand stacks, missing
frame positions or unavailable/unaligned units for either preservation gate.
The new original comparisons then both exit **0**. Their independent expanded
frame audits find **12/12** equal explicit frame pairs for size/anchor and
**18/18** for component geometry, with zero local, stack or position differences.
Every generated output class is in its strict result set; nothing emitted in
the selected scope is omitted. The two comparisons leave 17,430 and 17,429
original-only entries respectively, outside their selected scopes.

Full strict reports, audits, commands, exits, logs and transformed candidate
classes are retained per experiment. The aggregate is a disjoint union of
these two new measurements, not an invented third combined verifier run.

## Exact selected candidate hashes

| Alias | Saved ordinary candidate SHA-256 | New pruned candidate SHA-256 |
| --- | --- | --- |
| anchor | `e0316d2cc7b0f9a13bb1668b74f6d3198ac58370358c307382f63068b8f218b2` | `16dd59e165c905226c4622238152bb036c75b494b6f8e58e9956b7a143c0d518` |
| size | `181d1e879fa344f667966c286e9285e5c401e395c17eab7e1da56453b15df853` | `d8c0b791d55158e58481d158a97307b8c389eb8e2b2a83b21c0488055949bf44` |
| value | `d7615afc9ef42d987a5d68bc2aefc2bc5f4c1d2b0583ba65337d887f10d5e2a6` | `9cb1d813b87cad90f3ab2fcf8d7a83888f24b46c84585e9b47d445242ff86bfa` |
| generic | `f4b50dd35d1479189c036ddaf3b8295ff511361bb02e7fc2221f625d8b359296` | `3cd9403e96a69dbb5f1b03f076df1a17034c6fa457b3a461a5b6e84036597f49` |
| contract | `6e380d9c2d1e15b880bc424e829834ff0cc94f3e7731d0c71425a2001e899bf6` | `5e65be2a2d933213fb4983b32ddb673dea1c7bfd9e8e4d309de7d5701c62e83a` |

Original entry hashes, non-StackMap byte-guard hashes and all strict results are
included in `summary.json`, `saved-class-provenance.json` and the experiment
reports. No original class bytes were copied into candidate or evidence output.

## Toolchain and protected inputs

The new run compiles only the unchanged pruning tool, strict oracle and frame
audit, using actual Temurin **javac 17.0.19** with `--release 17`,
`-proc:none -implicit:none -encoding UTF-8`. All tool launches and strict/audit
processes use Temurin **Java 21.0.11**:

```text
C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe
C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe
```

These are tool compilations, not client-source compilations. The runner records
executable hashes, complete argument arrays and exits. ASM 9.8 core/tree and
analysis are taken from existing local dependencies/cache and hash-checked;
Gradle itself is never invoked. Each pruning report records the actual Java
version/home and loaded ASM dependency hashes.

| Protected identity | SHA-256 |
| --- | --- |
| Original `lunar-original.jar` | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Unchanged `RecoveredClassVerifier.java` | `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991` |
| Proven `PruneDeadFrameLocals.java` | `432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6` |
| Unchanged `StackMapFrameAudit.java` | `4527531b63017f3f4e44c415d24bedcaf92b239df5f0c18efe99423a1c36aaf3` |

The existing exact-tool 39-case synthetic safety report is carried forward by
SHA (`65842b30c9c6307a12b6dccb586a9e6218f38d7cc9d628eabb26ba1e6b89ec08`).
It was historically executed on Java 25.0.4 and is not presented as a newly
executed Java21 safety run. The new HUD transformations and gates above really
ran on Java21. No old F3/FPS/config safety or strict proof was replayed.

The before/after protection map checks **410 distinct files**, all unchanged:
the original, used shared tools and cached dependencies, toolchain executables,
the v2/v3 candidate trees, selected saved build trees, manifests, documentation,
THIRD-CYCLE and this runner. `protected-check.json` has an empty change list.
The final sealing pass rechecks these hashes and every recorded build artifact
without another compiler, transformer, audit or oracle execution.

## Commands, retained artifacts and finalization

The executed top-level command was:

```powershell
& ./decompiled/roundtrip-candidates/hud-editor-v4/tools/Invoke-NewFrameProof.ps1
```

This is a historical command, not an instruction to repeat the measurements.
The runner refuses existing evidence or a nonempty build directory; every
external process writes its command receipt before launch and its exit receipt
after completion. One restart interrupted authoring before any file existed.
Another interrupted initial directory creation, leaving only an empty build
directory and no command/evidence records. This state was inspected before
continuing. Neither event repeated a compiler or proof. A read-only PowerShell
preflight parse error is also retained in the incident record.

| Durable path under the v4 candidate tree | Contents |
| --- | --- |
| `tools/Invoke-NewFrameProof.ps1` | Exact bounded runner, saved-byte/import gates and process receipts |
| `tools/Seal-Evidence.ps1` | Final read-only input/build checks, inventory and last seal write |
| `evidence/summary.json` | Complete selected aggregate, original/input/output hashes, counts and limits |
| `evidence/saved-class-provenance.json` | All ten upstream emitted entries and explicit dispositions |
| `evidence/hud-editor-v*-saved-*-report.json` | Byte-identical historical compiler/strict reports; not new runs |
| `evidence/source-snapshots/` | Five unmodified previously compiled candidate source files |
| `evidence/source-changes.json` | Empty candidate source changes; zero source compiles and ordinary additions |
| `evidence/tool-sources/` | Byte-identical proven pruning/oracle/audit sources actually compiled |
| `evidence/carried-forward-synthetic.json` | Exact prior 39-case report, explicitly not reexecuted |
| `evidence/experiment-01-size-anchor/` | All new commands/exits/logs, pruning proof, full strict reports/audits, raw and pruned candidate classes |
| `evidence/experiment-02-component-geometry/` | Same complete evidence for all three selected geometry classes |
| `evidence/protected-{before,after}.json`, `protected-check.json` | 410-file protection check |
| `evidence/build-artifact-inventory.json` | Every generated build artifact with SHA-256 and length |
| `evidence/final-check.json` | Seal-time protected/build/output checks and all five selected results |
| `evidence/artifact-inventory.json` | Every owned source/tool/evidence file and this document, excluding the inventory and seal themselves |
| `evidence/FINAL-SEAL.json` | Last write, hashes of the completed inventory, document and final check |

The last finalization command is `tools/Seal-Evidence.ps1` in this owned tree.
Its returned seal path/SHA is the coordinator handoff. The seal cannot contain
its own hash; that SHA is reported separately. No authored, evidence, document
or build file is changed after sealing. No ordinary manifest is introduced.
The coordinator retains responsibility for the verified block commit and push.

This work writes only the new v4 candidate tree, this document and the allotted
v4 build tree. No originals, shared tools, foreign scopes or coordinator files
were edited. No Git, network, Gradle, nested-agent or target-client execution
was used. A MATCH retains the unchanged `resolved-class-structure-v1` meaning;
it does not establish plain-javac equality, source-text identity, full JVM
reference-type verification, runtime equivalence or a complete HUD editor.
