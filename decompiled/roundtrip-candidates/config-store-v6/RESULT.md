# Config store v6 result

**BLOCKED — no defensible genuinely new source/compiler representation
hypothesis; zero compiler experiments and zero new identities.**

Workstream 6/15, November 29, 2026. The remaining store live-local frame fact is
preserved as MISMATCH. The original has `LinkedHashSet` in the collection local
at PCs 18 and 59, while the saved Set-capturing v5 javac candidate has `Set`.
Every other canonical store fact matched in the sealed v5 proof.

New static inspection connects both compiler paths: actual installed JDK17
`Code.java` writes the erased local-symbol type into the frame, and
`LambdaToMethod.java` constructs the capture parameter from that same erased
symbol type. Inferred/intersection/type-variable spellings do not supply an
evidenced way to decouple the two; a separate alias introduces instructions
absent from the original. The complete assessment is in
[source-representation-assessment.md](source-representation-assessment.md).
This bounded conclusion is not universal source/compiler impossibility.

| New measurement/accounting | Result |
| --- | ---: |
| Target compiler experiments | 0 / 3 |
| Final passing complete-source subset compilations | 0 / 1 |
| Target oracle / transformer / fixture / interpreter invocations | 0 |
| New emitted target classes | 0 |
| New ordinary identities | 0 |
| New adapted identities excluding ordinary | 0 |
| New completely proven source units | 0 |
| Baseline after this workstream | 192 ordinary + 41 adapted = 233 union |

Deduplication uses the actual fifth-cycle ordinary union including its manual
proof index, and the 41-entry nonordinary adapted index. The store is absent
from both; the accepted dispatcher and anonymous registry are not recounted.
No registered manifest is created because no compiler experiment is admitted.

The full historical failure proof is retained byte-identically under
`evidence/historical/`: sixteen selected reports, sixteen complete class ZIPs
and inventories, forty-four stage-class observations, fifteen failing selected
scope observations, and twenty-six non-MATCH class observations. The last full
v5 scope remains 2 MATCH / 1 MISMATCH / 0 UNRESOLVED. These statuses are carried
from authentic saved reports and were not remeasured. Each retained class digest
was checked against its report, its archive inventory and the current original.
All emitted anonymous/nested/synthetic scope members remain present.

The four historical inverse namespace `audit.jsonl` streams remain explicitly
unavailable; no absent bytes were reconstructed or claimed verified. Earlier
accepted source closures are carried only to preserve complete historical
evidence, without compiling or selecting them as new work.

The original JAR, strict oracle, all consumed sealed config-v4/v5 proof inputs,
baseline indices, dependency catalog and actual installed JDK inputs are pinned
in the 536-file before/after protection set. `protected-hashes.json` confirms
unchanged bytes. `evidence/commands/` and `invocation-inventory.json` preserve
the actual audit commands, observed exits and limits; no target compilation or
oracle failure is hidden behind the empty experiment register.

All writes are confined to this new subtree and its matching
[Fabric doc](../../../fabric-mod/docs/deobfuscation/roundtrip/config-store-v6.md).
`inventory.json` is the terminal SHA-256 inventory of every durable owned
artifact, including the Fabric doc, except itself. No runtime, JVM verification,
source-text identity or whole-client equivalence claim is made.
