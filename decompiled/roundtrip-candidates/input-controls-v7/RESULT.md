# Seventh-cycle input controls result

November 29, 2026. Assignment 8 of exactly 15.

**FOUR_COMPLETE_NEW_INPUT_SOURCE_UNITS_MATCH_THREE_ORDINARY_ONE_ADAPTED**

New ordinary: **3**. New adapted excluding ordinary: **1**. New union: **4**.
Complete passing source units: **4** — three wholly ordinary, one wholly adapted,
zero mixed or incomplete. No concurrent-cycle cumulative total is asserted.

## Exact accepted identities

Ordinary:

```text
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class
```

Adapted:

```text
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class
```

These recover the input integer constants (1, 3, 22 and 24), mouse movement
delivery contract, keybinding access/clash contract and keyboard lookup/control
contract. The integer constants are not asserted to be modifier masks. Exact
source originals/candidates, class hashes, ordinary/adapted qualification and
complete emitted closures are in `evidence/summary.json` and
`evidence/source-closure.json`.

## Complete measurements and retained failure

One new target compiler hypothesis was run once, with exit **0**, on four
unchanged CFR sources. It emits exactly four expected classes, with no nested,
anonymous or additional separate synthetic outputs. Every class is selected,
archived and strictly compared at both stages.

| Complete scope | MATCH | MISMATCH | UNRESOLVED | Missing | Strict exit |
| --- | ---: | ---: | ---: | ---: | ---: |
| H1 raw ordinary output | 3 | 1 | 0 | 0 | 1 |
| H1 candidate-only compact pruning | 4 | 0 | 0 | 0 | 0 |

The full raw strict scope **fails** and is retained in
`evidence/trial-01-raw-strict-full.json`, with its complete all-differences report,
compiler output and exit receipt. There are no compiler-scope failures. The three
ordinary units are individual complete matches from this successful compiler
run, not a claim that the full raw strict scope passes. No subset compiler run
or report removes the enclosing failed raw scope.

The keyboard interface alone differs in one StackMapTable fact in the default
key-name lookup method. All instruction and other facts agree. The unchanged
candidate-only `PruneDeadFrameLocals` compact stage changes **one frame and one
dead receiver slot**, preserving every non-frame byte and proving idempotence.
The other **three class files are byte-identical no-ops** and are retained in both
stages. The final all-facts report has zero residuals across all four classes.
Frame positions in parser facts are instruction ordinals; the pruning audit's
PC 16 is a bytecode offset. The keyboard interface remains **adapted**, not an
ordinary compiler match.

## Compiler, dependencies, sources and commands

Actual compiler: `C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe`
(17.0.19). Tool JVM: installed Temurin 21.0.11. Target options:
`-J-Xmx768m --release 17 -proc:none -implicit:none -g:none -encoding UTF-8`,
explicit empty sourcepath, exact-entry dependency JAR, and four explicit source
snapshot filenames. There are **zero source changes**, namespace/name/member
adaptations, CP insertions, original frame grafts or original instruction copies.

The compile-only dependency view retains exactly four unchanged donor entries:
the accepted key enum, genuine clash descriptor record and its source-kind enum,
and local Lombok 1.18.30's Generated annotation. Selected original target code is
absent from the classpath. Donor ownership, duplicates, multi-release ambiguity
and exact byte read-back are checked in `evidence/dependency-view.json`.
The record is only a genuine binary dependency, not a source recovery claim.
ASM 9.8 is used only by unchanged offline tools. No whole donor JAR is appended
to the target classpath. No downloads, stubs or fabricated annotations are used.

`evidence/invocation-inventory.json` records all **18 measured subprocesses**,
exact argv/cwd/input hashes/exits and raw stdout/stderr files. They comprise two
version checks, one unchanged-tool compile, eight static javap inspections, one
target compile, two strict checks, two complete fact exports, one candidate
snapshot and one pruning pass. The raw strict exit 1 is expected failure evidence.
An earlier read-only `python` Store-alias exit 1 and a missing orientation file
read are preserved in `evidence/bootstrap-receipts.json`; neither started a
target compiler, and neither completed target work was replayed.

The actual owned orchestration invocations, all foreground and exit 0, are:

```powershell
& 'C:/Users/PC/.local/bin/python3.12.exe' 'decompiled/roundtrip-candidates/input-controls-v7/run.py' setup
& 'C:/Users/PC/.local/bin/python3.12.exe' 'decompiled/roundtrip-candidates/input-controls-v7/run.py' trial
& 'C:/Users/PC/.local/bin/python3.12.exe' 'decompiled/roundtrip-candidates/input-controls-v7/run.py' adapt
& 'C:/Users/PC/.local/bin/python3.12.exe' 'decompiled/roundtrip-candidates/input-controls-v7/finalize.py'
```

Compiler hypotheses: **1 of at most 3**. Optional complete passing final-subset
compiles: **0 of 1**. No blind compiler/debug sweep was attempted. No registered
coordinator manifest/report is fabricated; this is authentic manual evidence.

## Selection, exclusions and qualifications

The raw source inventory summary and frozen source-version/class inventories
were inspected. Exact final deduplication checks all **204 ordinary + 126 adapted
= 330** frozen identities, all **92 historical holders**, and prior selected
source owners. Overlap is zero. Exact holder-list validation was a late check;
initial selection used the disjoint bridge-vs-Apollo-holder namespace exclusion.
The accepted KeyVersionPair/key enum, old callbacks/base and render composite are
not compiled or counted. The prior composite's fourteen frame residuals and
missing CONSTANT_Class/pruner rejection are carried by read-only disposition;
they are not retried. Other assignments' owners are not edited.

The neighboring mouse-control interface is deferred because its real ichor
annotation is absent from the main original archive. Other local/remote locations
for that annotation were not exhaustively searched. No source annotation was
removed or substituted. No unsupported Record or type-annotation source was
selected. Historical unavailable configuration JSONL remains unavailable and was
not reconstructed. There are 17,428 unselected original
class entries; this does not close recursive client source dependencies.

## Durable evidence and seal

`evidence/all-build-outputs.zip` preserves every fresh build file, including all
raw and pruned target classes, all unchanged offline-tool compiler outputs,
candidate hash snapshot and audit. Its inventory checks every ZIP entry and
SHA-256 against the build output, including the three no-op stage class copies.
Selected original target class bytes are not archived; genuine dependency bytes
remain separately labeled in the exact-entry dependency view.

`protected-hashes.json` verifies original/oracle, consumed sealed evidence/raw
source/tool/dependency inputs and installed JDK executable/modules/release bytes
with explicit before/after timing. Initial orientation reads precede the first
pins; target measurements follow them. The exact holder list has a separately
labeled late pre-inspection pin. Owned orchestration helper pins are after-only
current pins, not retroactively claimed independent before-measurement pins.

The only written scopes are the NEW `input-controls-v7/` tree, the matching NEW
`fabric-mod/docs/deobfuscation/roundtrip/input-controls-v7.md`, and the unique
ignored `fabric-mod/build/input-controls-v7-proof/` tree. `inventory.json` is the
last durable write: every owned durable artifact and matching document are listed
with repository-relative forward-slash paths and SHA-256, excluding only the
inventory itself. Read-only verification follows. **No background mutations
remain.** No Git command, delegation, network/download, client loading/execution
or old/shared/sibling file modification was performed.

This is unchanged strict structural equality evidence, not source-text identity,
JVM verification, linkage/loading, input delivery, native integration, settings or
HUD integration, runtime behavior, or whole-client equivalence.
