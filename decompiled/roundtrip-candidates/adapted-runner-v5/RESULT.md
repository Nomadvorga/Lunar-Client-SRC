# Workstream 13 — adapted runner v5

Status: **IMPLEMENTED AND FIXTURE-VALIDATED**, November 29, 2026.

New ordinary main-JAR MATCH entries: **0** (`[]`).
New adapted main-JAR MATCH entries: **0** (`[]`).
Real-client pipeline trials: **0**. Old real pipelines replayed: **0**.
No new client classes, whole-client parity, runtime equivalence, raw inverse
class-file equality, or source-text identity are claimed.

## Delivered files

- `fabric-mod/tools/deobfuscation/Run-AdaptedRoundtripV5.ps1`
- `fabric-mod/tools/deobfuscation/Test-AdaptedRoundtripV5.ps1`
- `fabric-mod/docs/deobfuscation/roundtrip/adapted-runner-v5.md`
- This owned candidate directory: new synthetic Java fixtures, supplemental
  envelope controls, preservation helper, historical failed-test source, exact
  selected reports/specifications, full trial archive, invocation accounting,
  protected hashes, and terminal inventory.

Existing runner, test, Java adapters, strict verifier, source overlays,
decompilation outputs, runtime code, manifests, and other workstreams were not
edited. No Git, subagents, network, Gradle, downloads, or target/fixture class
execution was used. Only the fixture builder and fixed offline tools executed.

## Implementation boundary

The new runner permits only the ordered subset `RestoreNamespace`,
`RestoreCapturedFieldNames`, `RestoreSyntheticMethodNames`,
`PruneDeadFrameLocals`. It accepts data-only pinned specifications and source
derivations. Unknown fields, duplicate JSON keys, arbitrary stage scripts,
unsupported stages, repetitions, and reordered stages fail closed.

Namespace preparation builds a pinned explicit lookup view before compilation.
It checks full view class inventory, original archive/class hashes, canonical
forward/inverse identities, and exact owner/name/descriptor/before/after flags
for the sole authorized synthetic-bit visibility change. Candidate restoration
uses no original class bytes, applies no visibility changes, retains every
emitted class, and proves a converse candidate-only transform with a separate
unchanged strict comparison. Namespace reserialization is not raw-byte identity.

Captured-field restoration pins the full candidate inventory and each exact
owner, old/new name, descriptor, flags, and owner SHA. Every unrelated old pool
entry and post-pool byte must be preserved, with independent normalized forward
and inverse identities and a separate inverse CLI plus strict gate. An inverse
can retain appended unused pool entries; this is not raw inverse pool equality.
The existing generic name inverse and frame raw-preservation gates remain active.

Every emitted final class must pass the unchanged strict oracle, with complete
coverage and no mismatches, errors, missing originals, or unresolved entries.
There is no alternate acceptance path for a fresh run. Compiled receipts and
sealed evidence imports are explicitly carried attestations. Hashes bind trusted
review inputs; they do not authenticate a supplied JDK or prove prose source
derivation automatically.

## Measurements and experiments

**27 fresh passing checks; 0 carried checks.** The three positive checks are a
fresh four-stage compilation, the compiled-input four-stage path, and immutable
zero-command receipt import. The other 24 checks are negative controls. Some
freshly tested paths carry earlier compiler/proof evidence with explicit labels.

| Invocation | Command and unique output | Outcome |
| --- | --- | --- |
| 1 | `Test-AdaptedRoundtripV5.ps1 -BuildOutput fabric-mod/build/adapted-runner-v5-evidence/trial-01` | Exit 1; 0 completed checks; 2 successful source compiler calls; driver singleton-inventory count failed with `FIXTURE_CLASS_CLOSURE`. |
| 2 | `Test-AdaptedRoundtripV5.ps1 -BuildOutput fabric-mod/build/adapted-runner-v5-evidence/trial-02` | Exit 0; 24 fresh checks; 3 source compiler calls, including the runner's source compilation. |
| 3 | Owned `Test-EnvelopeControls.ps1 -Trial trial-03` | Exit 0; 3 fresh preflight controls; 0 compiler/adapter calls. |

Host-source compilations total **3**; lookup Token-source compilations total
**2**. The first two source calls belong to the retained failed driver attempt.
Initial failing test source SHA-256:
`9a581718cbede49d70d5404192a798ed645376416987f8917cf8a293cda3ab04`.
The retained reconstructed bytes match its original pre-run pin exactly; no
experiment was replayed to recover them.

`invocations.json` records **103 actual unique child invocations**, their
arguments, executable hashes, and exit codes: **5** fixture-source compiler
invocations, **15** fixed-tool compiler invocations, **83** Java invocations,
including **22** strict-oracle comparisons. There are **90 zero exits** and
**13 nonzero exits**. Of the latter, **3** are explicitly allowed frame-only
preservation comparisons and **10** are expected adapter/final-oracle rejections.
The reused-output case reads an existing receipt with 15 prior commands; it
executes **0** new child commands. Unique command records, rather than that
observed-receipt field, determine the totals.

The main suite covers source/oracle/spec/archive/class SHA drift, exact namespace
visibility flags, namespace alias collisions, exact capture flags/descriptor/
owner, captured destination collisions, unsupported operations, arbitrary command
fields, incorrect stage ordering, missing namespace pairing, omitted emitted
nested classes, incomplete capture pins, stale capture pins, reused outputs, and
strict final mismatch. The three envelope controls reject duplicate keys,
unknown modes, and a stale empty output directory. Each allocated failed run
retains all generated class hashes and files, has status `FAILED`, and publishes
no success seal. Failed captured stages stop after the single completed namespace
stage and execute no later adapter or final gate.

## Complete selected fixture outcomes

Both positive four-stage paths select exactly these two fixture classes and
report `selected=2`, `matched=2`, no missing/unresolved/errors, and
`selected_scope_matches=true`:

| Fixture-only entry | Final status | Final SHA-256 |
| --- | --- | --- |
| `v5original/FixtureHost.class` | MATCH | `bf4182f40b5b5eed07cc2a49200e4ca922468cebe6bbf79645ad84334601475b` |
| `v5original/FixtureHost$Inner.class` | MATCH | `a707a3a562a6e1c1fd6f3ba01a919c35bae18ef7d941fba1421e4301ec16dee4` |

The lookup view retains three selected dependency/fixture entries. It clears only
`v5original/Token.number()I` access `0x1001 -> 0x0001`. Token is lookup data and is
not claimed as a candidate source recovery. Candidate namespace restoration and
its independent converse comparison cover both emitted classes.

The captured rule is exactly owner `v5original/FixtureHost$Inner`,
`this$0 -> capture$host`, descriptor `Lv5original/FixtureHost;`, flags `1010`,
candidate owner SHA
`2dbc4f35dad27c80d46d1000641040058a07b09ce2560d420475dcc7945cec2f`.
It changes one declaration and one exact Fieldref; all unrelated raw bytes pass.
The method stage restores `lambda$value$0 -> lambda$sourceBound$0`, descriptor
`(I)I`, flags `100a`. The final frame stage changes **2** frames.

The complete strict-final negative scope is preserved, including its passing
member, in `selected-evidence/negative-final-strict.json`:

| Fixture-only entry | Negative final status | Complete failure facts |
| --- | --- | --- |
| `v5original/FixtureHost$Inner.class` | MATCH | None. |
| `v5original/FixtureHost.class` | MISMATCH | `method/["lambda$sourceBound$0","(I)I"]/Code/StackMapTable`; `method/["value","(Lv5original/Token;)I"]/Code/StackMapTable`. |

There are no selected real-client classes or real-client failure observations in
this workstream. It contributes nothing to either the frozen 155 ordinary or 23
adapted baseline identities; fixture matches are deliberately excluded.

## Durable evidence and protected inputs

- `selected-evidence/`: 23 exact report/specification/receipt copies plus a
  source-path/hash copy receipt, readable without executing anything.
- `evidence/trials.zip`: **1,454** files, including all **865** generated
  `.class` occurrences, stored in non-loose form. Helper/tool/inverse occurrences
  are included and are not recovery counts.
- Archive SHA-256:
  `e48d8c752a43eb91fea077b2e6eaa54d0ed2b0164d05ac2edc1f5876ba2a4ba8`.
- `evidence/archive-members.json`: every archive member's path/SHA/size; all
  member bytes were read back and verified after archive closure.
- `evidence/trials.json` and three `*-tests.json` copies: preserved initial
  failure and final 27-check results. Original build paths remain provenance;
  relocation is not reexecution.
- `historical/`: exact initial test source and its no-replay reconstruction
  receipt. The only source correction was singleton-array preservation.
- `invocations.json`: unique per-process accounting, including expected exits.
- `protected-baseline.json` and `protected-hashes.json`: all **8** protected
  baseline files unchanged before/after measurements.

Main JAR SHA-256 remains
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Strict verifier source SHA-256 remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
Current runner SHA-256:
`0d4b49b6a2be8ee2005c1a0d160e04bfa9ab94ada39605474b93cdd89ea081e4`.
Current main test SHA-256:
`21cef781f2e6d34a71176d61a9016a3b293c23f0524535216463baf4a4235eac`.
All fixed tool source, JDK runtime/executable, ASM/dependency, source, specification,
class, and command/log hashes are retained in the manifest/receipts/archive.

`inventory.json` is written last and enumerates every durable owned artifact
except itself, including the two new tools and new roundtrip document. Its final
SHA-256 is supplied in the handoff rather than embedded here, avoiding circular
hashes. Ignored build files are durable only through their preserved archive copy.
All writes and archive verification complete before the final handoff.
