# Profile storage batch 41 — recovery report

## Outcome

**No class qualified for recovery or admission.** This task investigated three
static profile metadata/settings storage candidates. The original-JAR closures,
source copies, compiler receipts, and both strict-verifier families are preserved
under this task directory and its isolated build directory. No shared admission
ledger, reservation snapshot, verifier, or other task directory was modified.

| Gate | Result |
|---|---|
| Admission baseline | `admissions-020`: 336 ordinary, 346 adapted, 682 union |
| Exact admission/reservation overlap | 0 exact entries; 0 owner-root hits; admission-chain hash errors 0 |
| Original-JAR closure | 3/3 candidates are singleton closures; 0 nested entries |
| Original static evidence | `jar tf`, extraction, and `javap -p -c -s` receipts preserved for all 3 owners |
| Config-root utility compilation | JDK 17 exit 1; 0 emitted classes; unresolved profile-adapter symbols and CFR `ImmutableList.of` generic inference |
| Profile metadata holder compilation | JDK 17 exit 0; singleton emitted; all strict runs mismatch |
| Abstract settings loader compilation | JDK 17 exit 1; 0 emitted classes; unresolved nested adapter/type/method symbols |
| Historical compiler negative control | JDK 8 exit 1; 0 emitted classes; original dependency classfiles are version 61, while JDK 8 expects version 52 |
| Strict verifier execution | Current and historical verifiers ran unchanged; target classes were not loaded or executed |
| Recovered/admitted classes | **0 / 3** |

## Candidates

### 1. Config-root utility

Owner: `com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO`

The original class is a singleton closure with 7,118 bytes and SHA-256
`f8630b31341d81f951e1535ecfe91e91f6e1549608aa768302fea092a0a93512`.
The unchanged readable source was copied into the task source tree and inspected
against the original static listing. Isolated JDK 17 compilation emitted no
class. The preserved diagnostics identify missing nested profile-adapter symbols
and a decompiler-produced `ImmutableList.of` expression whose `(Object)` casts
cannot satisfy Guava's inferred `String` element type. This candidate was not
sent to a strict verifier because there was no emitted class.

Evidence: `evidence/original-closures-final.json`,
`evidence/javap/config-root-utility-final.txt`, and
`evidence/commands/config-root-utility-compile.json`.

### 2. Profile metadata holder

Owner:
`com.moonsworth.lunar.client.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`

The original class is a singleton closure with 7,114 bytes and SHA-256
`cb5643ad3ed83b628cb358e2856637b46187c02f53def768900a2de489047404`.
The original readable source copy is preserved at
`evidence/source-copies/profile-metadata-holder.java`. The task source includes
the recorded bytecode-shaped `Object` dispatch variant used for the final
adaptation probes; the original source hash remains separately pinned in
`evidence/source-inputs-final.json`.

JDK 17 compilation succeeded and emitted exactly one class. The initial
singleton run, two bytecode-shaped source variants, and a JDK 21 compiler probe
were all checked with the unchanged current and historical strict verifiers.
Every run selected one class, matched zero, mismatched one, and resolved zero.
The JDK 21 probe also mismatched under both verifiers. The mismatch evidence is
retained; it includes stack-map/control-flow differences and residual class
structure differences. The holder therefore remains unadmitted and is not
counted as recovered.

Primary evidence:

- Original static listing: `evidence/javap/profile-metadata-holder.txt`.
- Original closure and hashes: `evidence/original-closures-final.json`.
- Compiler receipts: `evidence/commands/compile-retry.json`,
  `evidence/commands/profile-metadata-adapted-compile.json`,
  `evidence/commands/profile-metadata-adapted-v2-compile.json`, and
  `evidence/commands/profile-metadata-jdk21-compile.json`.
- Strict summaries: `evidence/commands/verifier-harness-retry-stdout.json`,
  `evidence/commands/verifier-adapted-stdout.json`,
  `evidence/commands/verifier-adapted-v2-stdout.json`, and
  `evidence/commands/verifier-jdk21-stdout.json`.

### 3. Abstract settings loader

Owner:
`com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`

The original class is a singleton closure with 10,651 bytes and SHA-256
`193054a7bb18796c92baf6ddff5c374282162789144741af46151057525600c3`.
The copied readable source was compiled with the original JAR and the local
annotation/collection dependencies. Both attempts emitted no class. The final
diagnostics preserve five concrete blockers: a nested adapter package/type
collision, construction of an abstract adapter, and unresolved adapter methods
and fields. No source stub or verifier adaptation was introduced, and no strict
verifier invocation was possible for this candidate.

Evidence: `evidence/original-closures-final.json`,
`evidence/javap/abstract-settings-loader-final.txt`,
`evidence/commands/abstract-settings-loader-compile-retry.json`, and
`evidence/commands/abstract-settings-loader-compile-retry-stderr.txt`.

## Ownership and exclusions

The exact candidate entries were checked against every reachable v10 admission
ledger contribution and the v8 baseline index. They were also checked against
the v11 reservation snapshot's admitted entries, proposal-only entries, and
reserved owner roots. All checks were empty, and the previous-ledger hash chain
validated without error. The complete machine-readable result is
`evidence/ownership-check-final.json`.

Only static source/class metadata and compiler/verifier files were used. No
client, recovered class, target class, native implementation, resource profile,
account/session payload, or runtime behavior was loaded or executed. The
original JAR was read statically only. The complete task-owned inventory is
`inventory.json`.

## Limits

- A strict structural mismatch is not a behavioral or runtime equivalence claim.
- Compilation success alone is not recovery; the profile metadata holder failed
  both unchanged strict verifiers.
- The preserved source adaptations are experiments and are not admission inputs.
- No coordinator admission was written by this task.
