# Input controls v6 result

**TWO_COMPLETE_NEW_ADAPTED_INPUT_SOURCE_UNITS_MATCH**

New ordinary: **0**. New adapted: **2**. Two complete new source units emit two
classes; all emitted classes are retained and compared. Exact entries:

```
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class
com/moonsworth/lunar/client/util/RRIIHIRHRCOROIRHHIRRIROHCOCRRH.class
```

Trial 01 and Trial 02 ordinary outputs each compile successfully and then fail
strict comparison: 0 MATCH / 2 MISMATCH / 0 UNRESOLVED. Both complete failed
scopes remain preserved. Trial 02 plus unchanged candidate-only compact frame
pruning: **2 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 missing / 0 errors**.
The source repairs recover the original instruction facts; only frame pruning
produces the final adapted matches. There are 33 changed frames and 65 removed
dead local slots, with non-frame bytes preserved and idempotence confirmed.

Frozen baseline: 192 ordinary + 41 adapted = 233, with zero entry overlap.
The historical 92 option holders and annotation dependencies add zero gains.
Two source compiler hypotheses used of three; optional final subset unused.
19 measured children include two raw oracle exit-1 failures and a preserved
snapshot-path rejection (exit 2), followed by one corrected-path snapshot.
No completed compiler, transformation or strict comparison is replayed.

See `evidence/summary.json`, `invocation-inventory.json`, all complete strict/
all-fact reports, `source-closure.json`, source snapshots/patches, exact dependency
view receipt and `all-build-outputs.zip` with read-back class hashes.
Matching Fabric document:
`fabric-mod/docs/deobfuscation/roundtrip/input-controls-v6.md`.
No registered manifest is created; this is authentic manual adapted evidence.

Original JAR, strict oracle and sealed proof/tool/dependency hashes are verified
before/after in `protected-hashes.json`; terminal `inventory.json` includes this
result, every owned durable artifact and the new Fabric doc, excluding itself.
No original target classes are archived or loaded. The complete selected Java
closure does not establish recursive client sources, controller/event delivery,
settings/HUD/render integration, native behavior, JVM verification, exact source
text or runtime/client equivalence. 17,430 original entries remain unselected.
No old/shared/sibling edits, target loading, stubs, downloads, Git or delegation.
