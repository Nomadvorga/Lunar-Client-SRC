# Task 42 — final owned reservation refresh

**PASS. Current admitted baseline: 663 identities, 331 ordinary and 332 adapted.** This task adds no recovery identities, admissions or reservation releases. Final refreshed reservation union: **672 exact identities across 524 source-owner roots**, comprising the 663 admissions and nine pending API claims. Whole-client readiness remains UNKNOWN.

This final attempt supersedes the first attempt's four inventory-schema reader limitations. The original files are retained unchanged. Their identity counts were correct; the initial reader recognized only files/rows arrays, while four inventories use terminalPackageFiles, durable_files or artifacts. All 29 existing candidate identity manifests now have one matching terminal-inventory hash/length row. No full candidate seal audit was performed. Use this attempt's files and verification command for the final handoff.

## Independently reconstructed admissions

The cycle-index-v8 sealed baseline is 502 identities (279 ordinary, 223 adapted). All eight cumulative v9 checkpoints were reconstructed, verifying baseline digests, previous-ledger links, append-only prefixes and disjoint contribution totals, to the v9 baseline of 598 (286 ordinary, 312 adapted). V10 admissions 001–016 were then reconstructed from their exact SHA-256-bound manifests, checking every prior ledger/count and contribution/current count. These add 65 identities: 45 ordinary and 20 adapted. Every contribution is disjoint from prior admissions; ordinary and adapted sets are disjoint. The second fresh reconstruction agrees with every first-attempt identity, classification and admission provenance record.

The eleven events-payload-v10 identities are all admitted by admission 016, not pending additions. The historical apollo-api-v9 zero-admission block is separate from the nine pending classes in apollo-api-v10.

| Set comparison | Count |
| --- | ---: |
| Stale admitted baseline at admission 008 | 622 |
| Current admitted baseline at admission 016 | 663 |
| New admissions since stale baseline | 41 |
| Stale proposal reservations now admitted | 34 |
| Stale proposal reservations still unadmitted | 9 |
| Stale exact reserved set | 665 |
| Stale reservations intersect current admissions | 656 |
| Current admissions absent from stale reservations | 7 |
| Refreshed exact reservation set | 672 |
| Stale / refreshed owner roots | 517 / 524 |
| API proposal overlap with admitted identities / owner roots | 0 / 0 |

All stale reservations are retained. The 34 consumed proposal reservations are apollo-runtime-v10 one, client-values-v10 five, render-resource-v10 seventeen and events-payload-v10 eleven. Seven admitted identities were outside the stale reservation union: network-protocol-v11-retry four, input-controls-extensions-v11-retry one, render-resource-extensions-v11-retry one and client-values-extensions-v11-retry one. Exact overlap/difference and owner-root lists are in overlap-disjoint.json. The old snapshot's 46 original pins showed no drift.

## Remaining candidate accounting

| Scope with positive claims | Claims | Admitted overlap | Disjoint/unadmitted |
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

A bounded review covered 38 v10/v11 candidate scopes: 13 positive manifests, 16 zero-claim manifests and nine missing identity manifests. Twelve positive scopes are entirely admitted; only apollo-api-v10 retains positive unadmitted claims. Saved worker PENDING labels do not override later coordinator admission records. Attempted, emitted and expected closure arrays were not treated as candidate admissions. All 29 existing manifests match their inventory binding, including the four corrected schema observations.

## Exact unresolved API cases

The five reserved source owners under com/lunarclient/apollo/module/cosmetic/options are BodyOptions, CloakOptions, CosmeticOptions, HatOptions and PetOptions. Preserve their full owner/nested closures. Their exact nine unadmitted entries are:

- `com/lunarclient/apollo/module/cosmetic/options/BodyOptions.class`
- `com/lunarclient/apollo/module/cosmetic/options/BodyOptions$BodyOptionsBuilder.class`
- `com/lunarclient/apollo/module/cosmetic/options/CloakOptions.class`
- `com/lunarclient/apollo/module/cosmetic/options/CloakOptions$CloakOptionsBuilder.class`
- `com/lunarclient/apollo/module/cosmetic/options/CosmeticOptions.class`
- `com/lunarclient/apollo/module/cosmetic/options/HatOptions.class`
- `com/lunarclient/apollo/module/cosmetic/options/HatOptions$HatOptionsBuilder.class`
- `com/lunarclient/apollo/module/cosmetic/options/PetOptions.class`
- `com/lunarclient/apollo/module/cosmetic/options/PetOptions$PetOptionsBuilder.class`

These nine adapted proposal identities have zero identity and zero source-owner-root overlap with the 663 admitted classes. This set result does not release or consume their reservations. The saved independent API audit still reports a raw-stage integrity blocker: all nine durable raw-emission entries disagree with the h1 compiler-output inventory. The saved raw structural report is 5 MATCH/4 MISMATCH and the saved adapted report 9 MATCH/0 MISMATCH/0 UNRESOLVED; the three report hashes were checked against the saved independent review. Current raw/archive bytes were not re-audited here. Task43 owns API repair, task44 the seal audit; their work was not inspected. Coordinator review and explicit reservation consumption/release remain necessary.

The following nine scope directories lack accepted-classes.json and remain explicit terminal-handoff observations:

- `hud-editor-layout-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT.
- `hud-modules-extensions-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT.
- `input-controls-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT.
- `lifecycle-settings-extensions-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT.
- `lifecycle-settings-extensions-v11-retry`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT.
- `network-protocol-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT.
- `render-math-v11`: ZERO_ADDITION_HANDOFF.
- `render-math-v11-retry`: SEALED_ZERO_ADDITION_HANDOFF.
- `render-resource-extensions-v11`: NO_TERMINAL_IDENTITY_MANIFEST_OR_RESULT.

Some initial attempts have later zero-result retries; render-math initial/retry have saved zero-addition results. Their absent formal identity manifests do not add classes or prove source-owner availability. Exact saved statuses, zero-result reasons, missing paths and final schema bindings are in candidate-comparison.json and unresolved-cases.json. No unresolved manifest seal-binding row remains. Full seal and proof-integrity reviews remain outside this accounting task.

## Hashes, execution and verification

This final attempt pins and rechecks 162 repository inputs and original owned artifacts, plus 140 presence observations. Earlier artifact files remain byte-identical. The new attempt is separately inventoried; the first attempt's old flat-tree completeness command is historical because this subdirectory is now additional. The final script performs 2124 assertions and verifies its complete output inventory before returning success. A separate read-only --verify tool call confirms the final handoff.

- Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Verifier source SHA-256: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`; unchanged policy resolved-class-structure-v1, never invoked.
- Stale shared reservation snapshot SHA-256: `546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc`.
- Admission 016 SHA-256: `06f504203e1337499b140a8fcb1720fe2086888f4fc1ef6aeb5ac00307642d90`.

Actual final commands from repository root:

```powershell
node decompiled/agent45-wave2/42-reservation-refresh/attempt-02/audit.cjs
node decompiled/agent45-wave2/42-reservation-refresh/attempt-02/audit.cjs --verify
```

The generator writes only fresh owned files and refuses an existing attempt. The earlier first-attempt generation and --verify both returned 0/PASS. Five initial Node schema probes (one exit 1 at a nonexistent historical API filename, four exit 0), one unavailable Python-alias probe (exit 1), and the final four-schema diagnostic Node probe (exit 0) are retained in result.json command records. No dependency was installed. Earlier orientation reads preceded audit pins; current hashes are not retrospective first-read or historical execution protection.

No compiler, java/javap, transform, strict verifier, target/client/native execution, network, Git, nested agent, admission, shared edit or task43/task44 tree read occurred. No new class-recovery proof was obtained. New evidence is independent identity reconstruction, link/hash verification and exact conservative reservation reconciliation. Source-text identity, behavior, JVM verification, standalone buildability and whole-client readiness remain unproved.

## Files and next action

- `decompiled/agent45-wave2/42-reservation-refresh/attempt-02/REPORT.md`
- `decompiled/agent45-wave2/42-reservation-refresh/attempt-02/admitted-identities.json`
- `decompiled/agent45-wave2/42-reservation-refresh/attempt-02/audit.cjs`
- `decompiled/agent45-wave2/42-reservation-refresh/attempt-02/candidate-comparison.json`
- `decompiled/agent45-wave2/42-reservation-refresh/attempt-02/input-hashes.json`
- `decompiled/agent45-wave2/42-reservation-refresh/attempt-02/inventory.json`
- `decompiled/agent45-wave2/42-reservation-refresh/attempt-02/overlap-disjoint.json`
- `decompiled/agent45-wave2/42-reservation-refresh/attempt-02/reserved-inputs-refreshed.json`
- `decompiled/agent45-wave2/42-reservation-refresh/attempt-02/result.json`
- `decompiled/agent45-wave2/42-reservation-refresh/attempt-02/unresolved-cases.json`

The original task42 files remain unchanged and are pinned as provenance. Coordinator should use this final attempt's refreshed snapshot, keep the API nine/five-owner reservation pending tasks43/44 and independent admission review, and obtain or explicitly close missing terminal handoffs before reusing their owner domains. Recheck all pins and the admission boundary before selection; no shared reservation file was changed.
