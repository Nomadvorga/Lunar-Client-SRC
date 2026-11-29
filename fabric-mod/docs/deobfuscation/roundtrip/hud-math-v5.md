# HUD math v5: ten new finite method checks

November 29, 2026. One new offline trial passes **6,098 comparisons, zero
mismatches, and 39 controls**. It covers **ten entry methods absent from the
v4 measurement**: HUD-size `equals` and `canEqual`, and eight literal-return
defaults in the HUD contract interface. The interface is a new class for this
method-parity work. The old vector/constructor/setter/hash schedule is not run.

This is `partial_puremethod_parity` only. New ordinary class `MATCH` entries:
**0**. New adapted class `MATCH` entries: **0**. No target is compiled, defined,
loaded, instantiated or executed by the JVM. There is no new strict-oracle
invocation, exhaustive proof, JVM verification or runtime/whole-client claim.

## Exact scope and authentic inputs

Paths are relative to the repository root. Define:

```text
H = com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/
S = H + OOOIOHCCCRHHIIRHHIORRIOIRORICO
C = H + HRIIORRRCCIIHRRIOHOHHIHROCIOHI
P = decompiled/roundtrip-candidates/hud-math-v5
B = fabric-mod/build/hud-math-v5-measurement
```

Original bytes are read from the unchanged `lunar-original.jar`, SHA-256
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Candidate inputs are authentic, previously generated source-derived outputs:

| Input | Saved location / SHA-256 |
| --- | --- |
| S candidate | `fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2/final/classes/S.class`, expanding S |
| C candidate | `decompiled/roundtrip-candidates/hud-editor-v3/proof-workspace/fabric-mod/build/trial-05-final/classes/C.class`, expanding C |
| S original class | `6196ff22e89a6d8e6317c19da2cf04aa2bc071fcda17a9c95dc65a047f942bf3` |
| S candidate class | `181d1e879fa344f667966c286e9285e5c401e395c17eab7e1da56453b15df853` |
| C original class | `04da9b3b920f1535e13bb46b1ada20ff5dd469a90e0109142019da7859f6bd6c` |
| C candidate class | `6e380d9c2d1e15b880bc424e829834ff0cc94f3e7731d0c71425a2001e899bf6` |
| S candidate source | `72fe15bd828112d740884edf696b27532cf2c13b5b33f4c242060d604964af03` |
| C candidate source | `7d5987b778332b314a48e5133405f76dd9c9e62ea42e329127f2163bba73903e` |

For each owner, the wrapper checks candidate and original class hashes against
the historical selected strict row, then checks the candidate source against
the exact input in its successful historical compiler report. This is a
source-to-compiler-report-to-generated-class chain, not a claim based on source
text alone. `P/inputs/provenance.json` records exact paths, hashes and receipts.
Source snapshots are byte-identical `.java.txt` copies. Original and candidate
class bytes are retained inside `target-inputs.zip`, never as loose classes.
The complete prior compiler/strict reports are in `prior-reports.zip`; readable
compact reports retain **every selected result**, omitting only original-only
entry lists. Historical report truncations are preserved as received.

No old compiler, oracle or fixture run was replayed to recover a result. The
previous resolution-helper source has no authentic saved candidate class; it
remains excluded. No missing candidate or dependency was synthesized.

## New entry allowlist

S has exactly these two new entries:

```text
equals(Ljava/lang/Object;)Z
canEqual(Ljava/lang/Object;)Z
```

Its six old `()I` getters are dependencies of `equals`, each restricted to
`aload_0 / getfield / ireturn` with its own exact owner/field/descriptor mapping.
They are not standalone comparisons or new entry methods. No S constructor,
setter, hash function, factory or string conversion is evaluated.

C has exactly these eight new entries. Each executes its literal body directly;
no implementation instance, interface lookup or virtual override is modeled.

| Method | Descriptor | Expected return |
| --- | --- | --- |
| `IROCICCHIROCIHROICHOHIHIIRIHOC` | `()Z` | true |
| `CRROORHOCCCIHHRRRRIRIRRCRORORI` | `()F` | raw `3f000000` (0.5f) |
| `HOOOORIHOOCROHICRCIHOIHRHHOHOH` | `()F` | raw `3fc00000` (1.5f) |
| `RICRRCRCOHHIROCOICRCIOOCCCORCI` | `()Z` | false |
| `OHCOCROIRIIHCHIIRRRIHHHRCCHCRI` | `()Z` | true |
| `ROCOHHCROOHRIRCHICOHIHCRCIHHCO` | `()Z` | true |
| `HIRHCOIIOORROHHOOIHOOROHOCCHOC` | `()Z` | false |
| `HIOCRRICHHIRIIIOICHCIIIIOORCIO` | `()Z` | false |

This adds equality/type filtering and literal-default evidence. It does not add
an arithmetic, layout or scale-application algorithm.

## Closed preflight and evaluation

`fabric-mod/tools/deobfuscation/PureHudMathParityV5.java` reuses the unchanged
v4 classfile parser, value encoding, SHA and JSON helpers. It never calls the
old evaluator, schedule, fixtures or main. The exact read-only helper SHA is
`895f093fb3ed2ef55fda382154caa05f944b712eae627d00220329ee63efd574`.
Both helper sources are compiled on a helper-only classpath; no target bytecode
or dependency archive appears on the execution classpath.

All **32 bodies** (16-method closure on each side) preflight before real
evaluation. A full scan checks every opcode and operand, including unreachable
instructions. A typed worklist checks initialized locals, stack categories,
return types, exact merge states and instruction-boundary branch targets.
Unreachable code, handlers, unimplemented instructions, class initialization,
unexpected owner/header/field inventory and excess declared resources fail
closed. Unknown instructions are never treated as no-ops.

The allowlists are hardcoded by exact owner, complete method descriptor and
per-method opcode set. `equals` alone can invoke same-owner `canEqual` or one
of six mapped getters. These callees execute in the interpreter with the same
step budget. Type tests and casts admit only S. Literal defaults admit only
the expected primitive literal/return grammar. Getter and `canEqual` grammars
are separately constrained. There are no host target method calls.

The reference domain has null (token 0), two distinct **exact S** objects
(tokens 1 and 2), and one foreign token (3). The two read-only objects each
contain six full-width signed integers. Object identity, integer equality,
null/type tests, cast behavior and isolated same-owner calls are modeled;
subclasses and overriding are excluded. Contract literals use an isolated
receiver token without invoking or instantiating an implementation. Both full
size states are recorded and checked unchanged for every comparison.

| Resource | Hard limit | Observed real maximum |
| --- | ---: | ---: |
| Classfile bytes / constant-pool slots | 65,536 / 512 | Both pinned classes fit |
| Selected Code bytes / preflight states | 512 / 512 | All selected bodies pass |
| Locals / stack words | 4 / 8 | All selected bodies pass |
| Steps per entry including callees | 256 | 84 |
| Call depth | 4 | 2 |
| Calls including entry | bounded by steps | 14 |
| Size objects / fields per object / writes | 2 / 6 / 0 | 2 / 6 / 0 |

Budget/refusal/internal errors abort the proof. Only explicit interpreter target
exceptions can become compared exception types; incidental host exceptions are
not swallowed. All actual real-method exception outcomes are null.

No arithmetic opcode is admitted, so this extension makes no new arithmetic
overflow/cast/rounding assertion. Size comparisons use signed 32-bit values
without floating conversion. Float returns use raw bits. Three synthetic
literal-transport controls distinguish positive/negative zero, different quiet
NaN payloads and NaN signs; there are no real-method NaN arithmetic inputs.

## Measured cases, controls and independent checks

The fixed seed is `4855444d41544835`. There are 290 new size tuples: 14 uniform
edges, 84 single-field edges and 192 seeded tuples. Edges include both signed
int extrema, neighboring extrema, alternating bits and values beyond exact
single-precision integer representation. Negative dimensions and inconsistent
bounds are accepted as equality inputs; no validity or reachability is inferred.

For each tuple: self, null, foreign, distinct-equal, each of six single-field
differences in both directions, and all-fields-different give **17 equality
comparisons**. Four argument-token kinds give **four `canEqual` comparisons**.
The eight contract defaults are each measured once rather than inflating the
count with repeated constant evaluations.

| Entry scope | Comparisons |
| --- | ---: |
| S `equals` | 4,930 |
| S `canEqual` | 1,160 |
| C eight literal defaults | 8 |
| Total / failures | **6,098 / 0** |

The 39 new controls comprise 32 fail-closed preflight refusals, a typed backedge
stopped after 256 completed instructions, a call-depth guard, an accepted
equality-result mutation detected as unequal, three raw-float pair controls,
and an accepted scale-literal mutation detected as unequal. Refusals include
forbidden invokes/owners, allocation, invokedynamic, static access, writes,
monitors, throws, arithmetic, unreachable unsupported operations, a foreign
cast/type test, wrong getter field, missing closure, invalid branches, truncated
instructions, wrong stack/local types, handlers and resource excess. Mutants
exist only in synthetic in-memory models; pinned target inputs are unchanged.

`P/tools/Check-Evidence.mjs` independently reconstructs all 290 tuples and the
ordered 6,098-case schedule using a separately implemented Java Random LCG.
It recomputes expected equality/type/default results, unchanged states, every
method count, recorded control result, resource maximum and coverage union
from saved JSONL. It checks source/input/evidence hashes and finds **zero
overlap with the old v4 entry-method identities**. It never interprets target
code. Its check passes with SHA-256
`8bdaa31fb07a87d0e7eca2b3bfe9bd768c300c15a44d13eca97c2bb65fa48832`.

Coverage is deliberately incomplete: on each side, S `equals` PCs **29 and
30** and branch edge **26 -> 29** are unvisited. An exact S argument cannot
reject `canEqual`; exercising that path would require excluded overriding
behavior. Every other selected instruction and branch edge is observed. The
full missed-path lists and both sides' visited sets are retained. This does
not make the finite input domain exhaustive.

## Structural failures retained

There is no new strict measurement. The frozen ordinary S candidate retains
its prior `equals` StackMapTable mismatch. The frozen ordinary C candidate
retains its prior scale-helper and component-eligibility StackMapTable
mismatches. The historical v4 adapted proofs for these class identities are
separate and are not rerun or counted. Interpreter results do not remove or
promote any structural fact. The archived reports and readable compact reports
retain the entire historical selected sets, including other failures.

## Commands, artifacts and protection

The new actual commands, run once from the repository root, are:

```powershell
& ./decompiled/roundtrip-candidates/hud-math-v5/tools/Invoke-Evidence.ps1
& 'C:/Program Files/nodejs/node.exe' ./decompiled/roundtrip-candidates/hud-math-v5/tools/Check-Evidence.mjs
& ./decompiled/roundtrip-candidates/hud-math-v5/tools/Seal-Evidence.ps1
```

The wrapper compiles **evidence helpers only** with installed JDK21.0.11
`javac --release 17 -proc:none -implicit:none -g:none -encoding UTF-8`, then
runs the new helper with Java21 `-Xint -Xmx128m`. Exact argument arrays,
executable hashes, logs and exit codes are retained. Helper compile,
measurement and independent-check exits are all **0**. There are zero target
source compiler experiments, zero strict comparisons and zero old fixture
suite invocations. The unavailable `rg`/Python discovery checks are recorded
as pre-measurement authoring incidents, not experiments.

| Durable path under P | Contents |
| --- | --- |
| `inputs/provenance.json`, `target-inputs.zip`, source snapshots | Authentic byte/source chain and all four pinned class inputs |
| `inputs/prior-reports.zip`, `*-strict-selected-complete.json` | Exact prior reports and all selected results; no replay |
| `evidence/run-01/*-command.json`, `*-exit.json`, `*.log` | Actual helper compile/measurement commands and outcomes |
| `evidence/run-01/preflight.json` | Full selected instructions, resolved operands, raw bytes and Code hashes |
| `evidence/run-01/comparisons.zip` | Exact `comparisons.jsonl` member with every input/outcome/state/trace set |
| `evidence/run-01/negative-controls.json`, `coverage.json`, `report.json` | All 39 controls, missed paths and measured report |
| `evidence/run-01/evidence-helper-classes.zip`, generated helper inventory | Complete helper compiler output; no target compilation |
| `evidence/independent-*` | Cross-language saved-evidence check, command, exit and log |
| `evidence/durable-evidence.json` | Compressed-member hashes and preserved helper-output verification |
| `protected-hashes.json` | Before/after/final hashes of 18 protected inputs, all unchanged |
| `RESULT.md`, `inventory.json` | Handoff and terminal inventory of every durable owned artifact except itself |

The report's `comparisons.jsonl` hash refers to the identically named member
inside `comparisons.zip`; the loose 24.5 MB copy is removed after independent
checking and verified compression. The ignored B output is not claimed as
durable without its preserved archive/copy. Inventory paths are repository
relative and also cover the new Java tool and this document. The inventory is
written last; its hash is returned by sealing rather than embedded in an
inventoried file, avoiding a circular hash dependency.

Measured new helper SHA-256:
`2fbe5061bd5ca9fe8c1a974163f550bfb0db10b22c94adffc86b102598dfdc7b`.
Measured report SHA-256:
`76371e48a23e8b9def39fd286fb5e3e8631f5b4ed004b14b19770a6bebd00b1d`.

The original JAR, unchanged strict verifier, unchanged old interpreter,
historical sources/classes/reports, prior documentation and used JDK tools
are protected before/after the trial and checked again at sealing. The strict
verifier remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Writes are confined to P, the new Java tool, this document and B. No Git,
subagents, network, downloads, sibling/old edits, original-byte mutation,
attribute stripping or strict-policy changes occurred.
