# Task 42 — owned reservation refresh

Status: **REFRESH_COMPLETE_API_NINE_RESERVED_TERMINAL_GAPS_EXPLICIT**. The independently reconstructed admitted baseline is **663 identities: 331 ordinary and 332 adapted**. This task adds **0 identities** and changes no admission or shared reservation file. Whole-client readiness remains **UNKNOWN**.

## Reconstruction and set findings

The sealed cycle-index-v8 class index supplies 502 identities (279 ordinary, 223 adapted). All eight cumulative v9 checkpoints reconstruct to 598 (286 ordinary, 312 adapted), checking previous-ledger links, baseline hashes, append-only contribution prefixes and each contribution's terminal manifest binding. V10 admissions 001–016 add 65 distinct identities (45 ordinary, 20 adapted). Every previous-ledger digest/available byte length, contribution digest, contribution classification/count and current total was checked. Every contribution has zero overlap with the prior admitted set; the ordinary/adapted sets are disjoint. Identity rows and provenance are in `admitted-identities.json`.

The stale v11 snapshot is still the exact SHA-256-pinned 622-admitted/43-proposal snapshot ending at admission 008. Its admitted identity set equals the independently rebuilt checkpoint 008, and its 43 proposal-only entries reconstruct from the same ten terminal v10 manifests. 0 of its 46 pinned inputs show current drift.

| Comparison | Count |
| --- | ---: |
| Stale admitted identities | 622 |
| Current admitted identities | 663 |
| Admitted since stale checkpoint | 41 |
| Old proposal reservations now admitted | 34 |
| Old proposal reservations still pending | 9 |
| Current admissions absent from stale exact reservations | 7 |
| Stale exact reservations | 665 |
| Stale reservations intersect current admitted set | 656 |
| Refreshed exact reservations (663 admitted + 9 pending) | 672 |
| Stale / refreshed source-owner roots | 517 / 524 |

All old exact reservations and owner roots are retained. The seven newly represented reservations are the already admitted v11 retry contributions: network-protocol four, input-controls one, render-resource one and client-values one. The 34 old pending reservations consumed by later admissions are apollo-runtime-v10 one, client-values-v10 five, render-resource-v10 seventeen and events-payload-v10 eleven. `overlap-disjoint.json` contains exact intersection/difference lists, per-admission zero-overlap results and root comparisons.

## Positive candidate manifests

| Scope | Direct claims | Already admitted overlap | Disjoint, unadmitted |
| --- | ---: | ---: | ---: |
| apollo-api-v10 | 9 | 0 | 9 |
| apollo-runtime-v10 | 1 | 1 | 0 |
| client-values-v10 | 5 | 5 | 0 |
| events-payload-v10 | 11 | 11 | 0 |
| hud-editor-v10 | 1 | 1 | 0 |
| hud-modules-v10 | 1 | 1 | 0 |
| input-controls-v10 | 2 | 2 | 0 |
| lifecycle-settings-v10 | 2 | 2 | 0 |
| render-resource-v10 | 17 | 17 | 0 |
| client-values-extensions-v11-retry | 1 | 1 | 0 |
| input-controls-extensions-v11-retry | 1 | 1 | 0 |
| network-protocol-v11-retry | 4 | 4 | 0 |
| render-resource-extensions-v11-retry | 1 | 1 | 0 |

Worker-level PENDING statuses are historical claims; their coordinator admission links determine current membership. In particular, all eleven events-payload-v10 identities are admitted by admission 016, not remaining gains. Across 38 bounded v10/v11 scopes, 16 have zero direct claims and 9 have no accepted-class manifest. No attempted/emitted/expected closure was counted as accepted.

## Exact unresolved API reservation

The only positive unadmitted proposal is **apollo-api-v10: nine adapted claims in five source owners**, with **0 exact identity overlap and 0 owner-root overlap** against the 663 admitted identities. These are reservations, not additions or released work. The shorthand “API nine” refers to this nine-class v10 proposal; the historical apollo-api-v9 contribution remains a distinct zero-admission block. The exact reserved entries are:

- `com/lunarclient/apollo/module/cosmetic/options/BodyOptions.class`
- `com/lunarclient/apollo/module/cosmetic/options/BodyOptions$BodyOptionsBuilder.class`
- `com/lunarclient/apollo/module/cosmetic/options/CloakOptions.class`
- `com/lunarclient/apollo/module/cosmetic/options/CloakOptions$CloakOptionsBuilder.class`
- `com/lunarclient/apollo/module/cosmetic/options/CosmeticOptions.class`
- `com/lunarclient/apollo/module/cosmetic/options/HatOptions.class`
- `com/lunarclient/apollo/module/cosmetic/options/HatOptions$HatOptionsBuilder.class`
- `com/lunarclient/apollo/module/cosmetic/options/PetOptions.class`
- `com/lunarclient/apollo/module/cosmetic/options/PetOptions$PetOptionsBuilder.class`

The five source owners are BodyOptions, CloakOptions, CosmeticOptions, HatOptions and PetOptions under `com/lunarclient/apollo/module/cosmetic/options/`. Preserve all nested classes. The independently recomputed absence of admitted overlap resolves only the set question: task 42 does not consume or release their reservation.

The saved independent API audit reports a raw-stage integrity discrepancy for all nine durable raw-emission entries versus the h1 compiler-output inventory, while the saved adapted full-scope strict result is 9 MATCH / 0 MISMATCH / 0 UNRESOLVED. The saved raw result is 5 MATCH / 4 MISMATCH. This audit and its evidence-pins file were pinned here; the three saved strict-report file hashes were checked against that review. Raw/adapted archive byte/seal auditing was deliberately not repeated: task 43 owns the repair and task 44 the seal audit. A complete corrected, separately owned package and coordinator review remain prerequisites. No partial source-owner admission is recommended.

## Other unresolved terminal cases

- `hud-editor-layout-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT; no saved result status.
- `hud-modules-extensions-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT; no saved result status.
- `input-controls-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT; no saved result status.
- `lifecycle-settings-extensions-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT; no saved result status.
- `lifecycle-settings-extensions-v11-retry`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT; no saved result status.
- `network-protocol-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT; no saved result status.
- `render-math-v11`: MISSING_IDENTITY_MANIFEST_SAVED_RESULT_PRESENT; ZERO_ADDITION_HANDOFF.
- `render-math-v11-retry`: MISSING_IDENTITY_MANIFEST_SAVED_RESULT_PRESENT; SEALED_ZERO_ADDITION_HANDOFF.
- `render-resource-extensions-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT; no saved result status.

Manifest seal-binding limitations, distinct from missing identity manifests:

- `hud-widget-base-v11-retry`: NO_EXHAUSTIVE_FILE_ROWS.
- `network-protocol-v11-retry`: NO_EXHAUSTIVE_FILE_ROWS.
- `text-font-rendering-v11`: NO_EXHAUSTIVE_FILE_ROWS.
- `text-font-rendering-v11-retry`: NO_EXHAUSTIVE_FILE_ROWS.

For missing/zero manifests, do not infer that attempted or active source owners are available. The exact file-presence observations, saved root statuses, failure reasons and next actions are retained in `candidate-comparison.json` and `unresolved-cases.json`. This is bounded root-manifest accounting, not an exhaustive active-work reservation registry.

## Inputs, commands and validation

All 152 input files have current SHA-256 and byte lengths in `input-hashes.json` and were re-read unchanged before publication. Input pins include all chain/contribution manifests, relevant terminal inventories/results, the stale snapshot/generator, saved API review/report files, the original JAR and verifier source. Existence observations were also rechecked, and v11 root-directory discovery was stable. The owned script is pinned as an input. Earlier orientation reads preceded these pins; no historical timing protection is claimed.

- Original JAR: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Current verifier source: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`; policy `resolved-class-structure-v1`; never invoked.
- Stale snapshot: `546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc`.
- Admission 016: `06f504203e1337499b140a8fcb1720fe2086888f4fc1ef6aeb5ac00307642d90`.
- Node: v22.22.3; executable SHA-256 `780f44f2c53c108bae261ada21a525b4bfe733c020ac85e41bfe94479090ac9b`.

Actual exploratory shell commands were five offline PowerShell here-strings piped to `node` plus one piped to `python -`. The Python alias failed (exit 1); the first Node probe stopped at a nonexistent historical API manifest after printing the requested ledger data (exit 1); four subsequent Node probes exited 0. These probes only read bounded repository metadata. Exact purposes and outcomes are in `result.json`. No Python dependency was installed.

Reproduction commands from the repository root:

```powershell
node decompiled/agent45-wave2/42-reservation-refresh/audit.cjs
node decompiled/agent45-wave2/42-reservation-refresh/audit.cjs --verify
```

Creation refuses existing outputs rather than overwriting a completed attempt; use a new owned attempt directory for another generation. The generator performs 1336 assertion checks and verifies its complete owned inventory/input hashes before successful exit. The second command is a separate read-only verification; its actual tool result confirms completion, rather than a manufactured future receipt. `inventory.json` is the last durable write and binds every owned artifact except itself.

No compiler, java/javap, adapter, strict verifier, target/client/native code, network, nested agent, Git, admission or shared edit was run. No task43/task44 output was inspected. No new class-recovery proof was obtained; the new proof is independent identity reconstruction and set/hash reconciliation only. Source-text identity, runtime equivalence, JVM verification, standalone buildability and whole-client readiness remain unproved.

## Exact changed files and next action

- `decompiled/agent45-wave2/42-reservation-refresh/REPORT.md`
- `decompiled/agent45-wave2/42-reservation-refresh/admitted-identities.json`
- `decompiled/agent45-wave2/42-reservation-refresh/audit.cjs`
- `decompiled/agent45-wave2/42-reservation-refresh/candidate-comparison.json`
- `decompiled/agent45-wave2/42-reservation-refresh/input-hashes.json`
- `decompiled/agent45-wave2/42-reservation-refresh/inventory.json`
- `decompiled/agent45-wave2/42-reservation-refresh/overlap-disjoint.json`
- `decompiled/agent45-wave2/42-reservation-refresh/reserved-inputs-refreshed.json`
- `decompiled/agent45-wave2/42-reservation-refresh/result.json`
- `decompiled/agent45-wave2/42-reservation-refresh/unresolved-cases.json`

Coordinator can review this owned refreshed snapshot without modifying the stale shared evidence. Preserve the nine API identities and their five whole-owner reservations pending tasks 43/44 and coordinator admission. Obtain or explicitly close missing terminal handoffs before treating their owner domains as available. Refresh again if an input pin or admission boundary changes.
