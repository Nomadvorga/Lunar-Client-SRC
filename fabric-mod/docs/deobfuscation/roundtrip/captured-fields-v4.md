# Captured fields v4: exact candidate-only field identity

Measured November 29, 2026. **One real trial used; zero fresh target compilations.**
The unchanged `RecoveredClassVerifier` compares every class in the saved
coordinates-v3 direction closure. Before this stage: **0 MATCH, 3 MISMATCH**.
After the one authorized anonymous captured-field rename: **1 MATCH, 2 MISMATCH**,
with **0 missing, 0 unresolved, 0 errors and 17,429 original-only classes**.
The anonymous helper now matches the original's strict canonical facts. The
complete selected closure still **FAILS** parity; no subset promotion is claimed.

## Owned paths and immutable inputs

Only these new paths were authored:

- `fabric-mod/tools/deobfuscation/RestoreCapturedFieldNames.java`;
- `decompiled/roundtrip-candidates/captured-fields-v4/**`;
- this document;
- build artifacts beneath `fabric-mod/build/deobfuscation/roundtrip-agent-captured-fields-v4/`.

No Git, network, Gradle, subagents, client loading/execution, target-source
compilation, original/prior/shared-file writes or coordinates-v4 edits were used.
The source model was read-only `RestoreSyntheticMethodNames.java`. Input class
bytes were copied from the already generated
`roundtrip-agent-coordinates-v3/trial-02-direction-alias/restored-classes/`.
`coordinates-v3.md` and the saved commands/hashes establish that all three emitted
classes belong to this closure. No current coordinates-v4 handoff was required.

The original JAR is used only by the read-only comparison harness after restoration;
it is not an argument, dependency or input of the transformer. The transformer
also succeeds on standalone ASM-generated fixtures without an original JAR.
The unchanged verifier source is copied byte-identically into the owned tools
folder and compiled as tooling, never modified or relaxed.

## Mapping and implementation

`RestoreCapturedFieldNames` accepts a candidate directory, explicit TSV, new output
directory and new audit JSON. The `captured-field-names-v1` contract requires an
exact SHA pin for **every** generated class. Every field rule contains
`owner + oldName + newName + descriptor + exactFlags + candidateSHA256`.
Rules must name an existing final synthetic instance field with exactly matching
flags. Duplicate/non-bijective sources or destinations, declaration/reference
collisions, missing/extra pins, wrong SHA, wrong descriptor and wrong access fail
before any output write. Unmapped captured fields remain unchanged.

The real trial authorizes exactly:

```text
owner:      <prefix>CRRRHIIOROHIIOHRHHHRHOHIHCROHC$1
old name:   val$string3
new name:   OHHHHIOIRHIRORIHOOIOIORHIOOHIO
descriptor: Ljava/lang/String;
flags:      1010 (ACC_FINAL | ACC_SYNTHETIC)
SHA-256:    905b06218224277b9953ebf8c71eb78949052989da72b40823c28d601b0cb49e
```

The exact common prefix is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/
```

The durable `real-trial/mapping.tsv` includes the other two class pins as well.
The original name/access were already independently recorded in coordinates-v3
evidence; the restorer does not infer them from original bytecode.

The output is a raw constant-pool/declaration patch. It appends only needed UTF8
and NameAndType entries, changes the authorized declaration `name_index`, and
changes only exact matching Fieldref links. It never overwrites an existing UTF8
or shared NameAndType. Thus strings and method identities stay intact even when
sharing storage/spelling. Typed GET/PUT instructions, field handles and recursive
condy/bootstrap field handles use the same exact owner/name/descriptor identity.
Dynamic constant/call-site names remain untouched.

There is no virtual dispatch assumption or inherited-owner remapping. A selected
subclass-symbolic reference resolving to a renamed ancestor is rejected; an exact
declaring-owner reference works. Hidden fields and descriptor overloads remain
separate. Unknown external hierarchy is never loaded or guessed.

Every selected class passes an independent raw authorized-difference audit and
full normalized ASM forward, inverse, raw-inverse and inverse/forward identity
gates before writing. The raw audit proves all other CP entries and all other
post-pool bytes unchanged: flags/access, member order, literal data, instruction
bytes, frames, maxima, exception ranges and attributes. The independent ASM
visitor uses `ClassWriter(0)` with no COMPUTE flags. Unknown attributes fail closed
in class, field, method, Code and record contexts. No original code/frames are
copied. `SPEC.md` retains the bounded input/validation contract and limitations.

## One real trial: whole selected closure

These exact class suffixes follow the prefix above:

| Suffix | All raw differing facts | All restored differing facts | Restored strict status |
| --- | ---: | ---: | --- |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC$1.class` | 4 | 0 | MATCH |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class` | 111 | 111 | MISMATCH |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | 277 | 277 | MISMATCH |

The four helper differences were two declaration keys and constructor PUTFIELD /
getter GETFIELD facts. Both instructions share one raw CP Fieldref; the audit
counts one declaration identity and one CP Fieldref identity, not two references.
There are now **388 differing canonical fact keys** across the closure, down from
392; these are not independent semantic-defect counts. The outer and renderer
retain all prior mismatches and are **byte-identical** to the saved input classes.

The unchanged verifier also compares raw versus restored candidates directly:
**3 selected, 2 MATCH, 1 MISMATCH**, with no missing/unresolved/errors. That mismatch
is expected because it reports the authorized helper identity changes. The
separate complete-fact predictor requires **ONLY authorized field identity
differences**, across every fact of all three selected classes; it passes.

| Class | Input SHA-256 | Output SHA-256 |
| --- | --- | --- |
| Anonymous `$1` | `905b06218224277b9953ebf8c71eb78949052989da72b40823c28d601b0cb49e` | `261d9f5c44e9d035bdf9ef39dd30af98d8e98989ebdefdd80b4b02a616204ec2` |
| Outer | `c47a9fc878995a9a81547db9fbe3ca7cfb211480208ce8266f627c4d33f0f429` | same |
| Renderer | `2cfd0987a397df23036ea100dd8aed1ee54907814e880c26d7ff15c292650ea2` | same |

The helper remains raw-byte-different from the original, whose SHA is
`a3c74f1bba04ab80329bf76fedc9ae8849106d50d0029fb9b1527faf7c2548aa`.
MATCH is the unchanged verifier's structural result, not byte equality or runtime
equivalence. The renderer's `this$0` was deliberately not authorized in this trial.

## Fixtures, negative checks and recorded recovery

The primary suite has **24 passed checks**: three positive cases covering every
class/fact, twenty fail-closed cases, and one raw-gate flags sensitivity check.
Coverage includes inherited references with exact declaring owners, rejected
subclass-owner aliases, hidden fields, same-name/different-descriptor fields,
capture collisions, GETFIELD/PUTFIELD, field handles, nested condy, invokedynamic,
unchanged literal/call-site/condy/method names, malformed classes/specs, wrong SHA,
missing class/source mapping, wrong flags, non-synthetic/static captures,
duplicate/non-bijective mappings and unknown attributes in all five contexts.

Supplementary evidence adds **8 passed negative checks** for mapped instance
GETSTATIC/PUTSTATIC, static field handles, pre-existing destination references,
duplicate/extra pins and a rule-SHA mismatch. Two additional sensitivity checks
change a literal or instruction and require rejection by both the independent raw
gate and unchanged oracle. These supplementary checks do not repeat the real trial
or prior completed tests and do not change the measured transformer.

The first fixture transformation passed all transformer gates, but its supplementary
oracle predictor initially failed: verifier `class/bootstrap-methods` facts are
sorted JSON strings inside a JSON array. The adapter had not decoded that envelope.
Only owned `OracleBridge.java` / fixture recovery logic changed. The saved successful
transformed fixture was reused, not transformed again; all other fixtures ran once.
Initial failed command/logs and recovery compile/run logs remain durable. The
unchanged verifier and transformer were not altered. No real trial had started
at that failure. Server restarts before tool creation interrupted an initial
protected-snapshot attempt before it produced a file; the completed snapshot is
retained. No completed test/trial was replayed after a restart.

## Durable proof and seal

Evidence root: `decompiled/roundtrip-candidates/captured-fields-v4/`.

- `tools/`: authored fixture/oracle/trial tools plus byte-identical verifier and
  transformer snapshots; root transformer is also independently inventoried.
- `dependencies/`, `dependencies.json`: unchanged trusted local ASM 9.8 JARs,
  source/witness paths, sizes and SHA-256; no downloads.
- `commands/`: executable SHA, exact argument arrays, stdout/stderr and exit codes.
- `fixtures/`, `supplementary/`: exact candidate bytes, authorizations and positive /
  negative results; failures create neither restored directory nor audit.
- `real-trial/`: all three candidate/restored classes, exact mapping/audit, complete
  unchanged strict reports (including original-only inventories), uncapped full
  fact differences, expected authorized-only oracle proof, single-trial marker and
  honest whole-closure failure result.
- `protected-before.json`, `protected-after.json`: 648 prior/shared/input records
  and their final hash comparisons, excluding concurrent coordinates-v4 scope.
- `out-of-scope-protected-changes.json`: four observed changes outside this agent's
  write scope: `snapshot-integrity-v4.md`, `MaterializeVerifiedSources.ps1`,
  `Run-AdaptedRoundtrip.ps1` and `TypeAnnotationAudit.java`. Their exact paths and
  before/after hashes are retained; no reversion or write to those files occurred.
  Thus the blanket claim that all 648 protected files stayed unchanged is **false**;
  644 are unchanged and the direct trial inputs/verifier/dependencies are unchanged.
  The initial strict protection finalization rejects these deltas. Recovery reuses
  that completed hash pass and documents the exceptions for coordinator review;
  it does not repeat a test or real trial or assert who authored the other changes.
- `selected-summary.json`, `build-artifact-inventory.json`, `final-proof.json`:
  compact measured results, exact build hashes and completion/protection proof.
- `final-sha256-inventory.json`: every authored root tool/document, scope file and
  build artifact, with path/size/SHA. **Only the inventory itself is excluded.**
  Its path and SHA in the coordinator handoff are the final seal. No writes follow.

Pinned identities:

```text
Restorer:   5c22aaa3ceae789dc619e8d8609be69a4cf335324cba64ee131e58b4e639ff7b
Verifier:   cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991
Original:   6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
ASM:        876eab6a83daecad5ca67eb9fcabb063c97b5aeb8cf1fca7a989ecde17522051
ASM tree:   14b7880cb7c85eed101e2710432fc3ffb83275532a6a894dc4c4095d49ad59f1
ASM commons:3301a1c1cb4c59fcc5292648dac1d7c5aed4c0f067dfbe88873b8cdfe77404f4
```

**Source-text identity proven = false; runtime tested = false; full-client parity
= false; whole selected closure parity = false.** This isolated field identity
stage recovers the saved anonymous helper's strict facts and preserves the remaining
failure honestly. The coordinator owns review, commit and push.
