# Wave4 Task15 — TNT countdown and staffmod

## Outcome

**Locally qualified:** three new ordinary Apollo OrBuilder interfaces, each with a complete singleton original owner closure. Coordinator admission is intentionally not performed by this task.

| Gate | Result |
|---|---|
| Admission baseline | admissions-021: 359 ordinary, 346 adapted, 705 union |
| Exact admission/pending overlap | 0 selected identities; 0 selected owner roots |
| Original-JAR closure | 3/3 singleton owners; 0 nested or reverse owner references |
| JDK 17 compilation | exit 0; Java 8 target; exactly 3 emitted classes |
| Current strict verifier | 3 selected, 3 MATCH, 0 MISMATCH, 0 UNRESOLVED; exit 0 |
| Historical strict verifier | 3 selected, 3 MATCH, 0 MISMATCH, 0 UNRESOLVED; exit 0 |
| Negative controls | parser rejection and direct structural mismatch fail closed under both verifiers |

## Selected entries

- `com/lunarclient/apollo/staffmod/v1/DisableStaffModsMessageOrBuilder.class`
- `com/lunarclient/apollo/staffmod/v1/EnableStaffModsMessageOrBuilder.class`
- `com/lunarclient/apollo/tntcountdown/v1/SetTntCountdownMessageOrBuilder.class`

## Evidence

- Frozen selection and exact exclusion reconstruction: [`selection.json`](selection.json), [`evidence/exclusions.json`](evidence/exclusions.json).
- Existing raw/readable CFR sources and hashes: [`sources/`](sources/), [`selection.json`](selection.json).
- Original static metadata, singleton closures and original bytes: [`evidence/original-metadata.json`](evidence/original-metadata.json), [`evidence/original-static/`](evidence/original-static/).
- Genuine supplier slice and isolated compiler receipt: [`evidence/dependencies/`](evidence/dependencies/), [`commands/004-javac-selected.json`](commands/004-javac-selected.json), [`evidence/compile-result.json`](evidence/compile-result.json).
- Positive strict reports: [`evidence/current-strict.json`](evidence/current-strict.json), [`evidence/historical-strict.json`](evidence/historical-strict.json), and [`evidence/strict-result.json`](evidence/strict-result.json).
- Retained negative probes: [`evidence/negative-controls.json`](evidence/negative-controls.json) and the four verifier reports.
- Protected-input recheck and artifact hashes: [`evidence/input-pins-before.json`](evidence/input-pins-before.json), [`evidence/input-pins-after.json`](evidence/input-pins-after.json), [`evidence/artifact-integrity.json`](evidence/artifact-integrity.json).
- Complete task-owned file inventory: [`inventory.json`](inventory.json).

## Limits

- Structural MATCH under both unchanged current and historical resolved-class-structure-v1 verifiers; not source-text identity, runtime equivalence, JVM-wide verification, dependency-resolution proof or whole-client readiness.
- Each selected top-level interface has exactly one original and emitted owner entry, with no nested, NestHost, NestMembers, EnclosingMethod or reverse InnerClasses owner references.
- Compiler input is unchanged existing CFR raw material; raw and readable source bytes are identical. No source repair, frame patching, byte substitution or Vineflower output was used.
- The supplier archive is a task-owned slice of genuine original-JAR declarations and excludes all three selected entries; the isolated compiler used an empty sourcepath.
- No target, recovered class, client, native implementation or runtime behavior was loaded or executed; original-JAR access was static only.
- This task does not modify admissions or reservations; the three ordinary identities remain pending coordinator review.

No existing admissions, sealed trees, coordinator ledgers, shared tools, or other task directories were modified.
