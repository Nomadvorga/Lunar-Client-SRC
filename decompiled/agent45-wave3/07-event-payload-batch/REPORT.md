# Event payload batch 07 — recovery report

## Outcome

**Locally qualified:** 17 new ordinary Apollo event-support interfaces, each with a complete singleton original owner closure. Coordinator admission is intentionally not performed by this task.

| Gate | Result |
|---|---|
| Admission baseline | admissions-020: 336 ordinary, 346 adapted, 682 union |
| Exact overlap | 0 selected identities; 0 selected owner roots |
| Original-JAR closure | 17/17 singleton owners; 0 nested entries |
| JDK 17 compilation | exit 0; Java 8 target; exactly 17 emitted classes |
| Current strict verifier | 17 selected, 17 MATCH, 0 MISMATCH, 0 UNRESOLVED; exit 0 |
| Historical strict verifier | 17 selected, 17 MATCH, 0 MISMATCH, 0 UNRESOLVED; exit 0 |
| Negative controls | parser rejection and direct structural mismatch both fail closed under both verifiers |

## Selected entries

- `com/lunarclient/apollo/evnt/v1/CharacterAbilityMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/CloseGuiMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/EventGameOverviewMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/EventOverviewMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/EventPlayerMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/EventPlayerStatusMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/EventStatusOverviewMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/EventTeamStatusMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/OpenGuiMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/OverrideCharacterAbilityMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/OverrideCharacterCosmeticMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/OverrideCharacterMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/OverrideCharacterSuitResourcesMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/OverrideCosmeticResourcesMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/OverrideHeartTextureMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/ResetHeartTextureMessageOrBuilder.class`
- `com/lunarclient/apollo/evnt/v1/UpdateCosmeticsMessageOrBuilder.class`

## Evidence and reproducibility

- Frozen selection and exclusions: [`selection.json`](selection.json), [`evidence/exclusions.json`](evidence/exclusions.json).
- Existing raw CFR sources copied without edits under `sources/cfr/`; raw/readable SHA-256 values are recorded per unit.
- Original static metadata and descriptors: [`evidence/original-metadata.json`](evidence/original-metadata.json) and [`commands/003-original-javap.json`](commands/003-original-javap.json).
- Compiler receipt and result: [`commands/004-javac-selected.json`](commands/004-javac-selected.json), [`evidence/compile-result.json`](evidence/compile-result.json).
- Positive strict reports: [`evidence/current-strict.json`](evidence/current-strict.json) and [`evidence/historical-strict.json`](evidence/historical-strict.json); summary [`evidence/strict-result.json`](evidence/strict-result.json).
- Negative controls: [`evidence/negative-controls.json`](evidence/negative-controls.json); both input class sets are retained and cross-checked against the actual reports in [`evidence/negative-control-inputs.json`](evidence/negative-control-inputs.json).
- Source, original, emitted and negative-control file hashes checked against the receipts and strict reports: [`evidence/artifact-integrity.json`](evidence/artifact-integrity.json).
- Protected-input recheck: [`evidence/input-pins-before.json`](evidence/input-pins-before.json) and [`evidence/input-pins-after.json`](evidence/input-pins-after.json).
- Complete task-owned file inventory: [`inventory.json`](inventory.json).

## Execution notes

The task controller initially needed a source-path field correction and a directory-output receipt correction. Both were fixed before the successful recorded compilation. The first negative probe was rejected as UNRESOLVED for an unsupported minor classfile version; a separate access-flag mutation then produced the intended direct MISMATCH. A preliminary access-flag offset assertion was corrected to walk the constant pool before the recorded direct-control runs. Compiler and verifier diagnostics are preserved in the actual command logs.

The shared dispatch progress log changed during this task. Its before/after hashes are retained; all 102 other pinned inputs are unchanged, including the original JAR, admission/reservation manifests, raw/readable sources and compiler/verifier files. The progress log is not used by the recovery gates.

## Limits

- Structural MATCH under the unchanged current and historical resolved-class-structure-v1 verifiers; not source-text identity, runtime equivalence, JVM verification, dependency-resolution proof, or whole-client readiness.
- All seventeen selected owners are top-level interfaces with exactly one original class entry and no nested, NestHost, NestMembers, EnclosingMethod, or InnerClasses owner references.
- The source is existing CFR raw/readable material; raw and readable bytes are identical for every selected unit. No Vineflower output or source repair was used.
- The supplier ZIP is task-owned and excludes all seventeen selected entries. The selected compilation emitted exactly the registered singleton closure.
- No client, target, recovered class, native implementation, or runtime behavior was loaded or executed. The original JAR was read statically only.
- This task does not modify coordinator admissions; the 17 ordinary identities remain pending coordinator review.

No existing admissions, sealed trees, coordinator ledgers, shared tools, or other task directories were modified.
