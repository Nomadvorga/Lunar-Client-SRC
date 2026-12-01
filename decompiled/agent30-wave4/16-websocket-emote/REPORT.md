# Task16 — websocket emote recovery report

## Outcome

**Locally qualified:** six new ordinary emote/v1 `OrBuilder` interfaces with complete singleton original owner closures. No coordinator admission was performed.

| Gate | Result |
|---|---|
| Admission baseline | admissions-021: 359 ordinary, 346 adapted, 705 union |
| Exact overlap | 0 admitted, pending, reserved-root, or prior-identity overlaps |
| Original-JAR closure | 6/6 singleton owners; 0 nested entries |
| JDK 17 compilation | exit 0; Java 8 target; exactly 6 emitted classes |
| Current strict verifier | 6 selected, 6 MATCH, 0 MISMATCH, 0 UNRESOLVED |
| Historical strict verifier | 6 selected, 6 MATCH, 0 MISMATCH, 0 UNRESOLVED |
| Negative controls | unsupported minor version rejected; access mutation is a direct mismatch under both verifiers |

## Selected entries

- `com/lunarclient/websocket/emote/v1/EquippedEmoteOrBuilder.class`
- `com/lunarclient/websocket/emote/v1/LoginRequestOrBuilder.class`
- `com/lunarclient/websocket/emote/v1/RecommendedJamOrBuilder.class`
- `com/lunarclient/websocket/emote/v1/StopEmotePushOrBuilder.class`
- `com/lunarclient/websocket/emote/v1/UseEmoteRequestOrBuilder.class`
- `com/lunarclient/websocket/emote/v1/UseEmoteResponseOrBuilder.class`

## Evidence

- Four prior owners excluded: `RefreshEmotesPushOrBuilder`, `StopEmoteRequestOrBuilder`, `StopEmoteResponseOrBuilder`, `UpdateEquippedEmotesResponseOrBuilder`.
- Reconciliation: [`evidence/reconciliation.json`](evidence/reconciliation.json).
- Existing CFR source copies and hashes: `sources/cfr/`, `selection.json`, `evidence/artifact-integrity.json`.
- Original owner metadata and genuine dependency slice: `evidence/original-metadata.json`, `evidence/dependencies/`.
- Compiler/verifier/negative command receipts and logs: `commands/`.
- Positive reports: `evidence/current-strict.json`, `evidence/historical-strict.json`.
- Negative-control outcomes: `evidence/negative-controls.json`.
- Protected input hashes: `evidence/input-pins-before.json`, `evidence/input-pins-after.json`.
- Complete inventory: `inventory.json`.

## Limits

- Both unchanged strict verifiers MATCH all six selected entries.
- All six owners are top-level interfaces with singleton original closures; references in InnerClasses attributes do not constitute owned nested classes.
- Existing CFR raw/readable bytes were used unchanged; no source repair or alternate decompilation.
- No client, recovered class, native implementation, or runtime behavior was loaded or executed.
- Coordinator admission was not performed; the six ordinary identities remain pending review.

No existing admissions, shared tools, or other task trees were modified.
- Complete original emote-package inventory, owner-dollar closures, sizes, and hashes: [`evidence/emote-package-inventory.json`](evidence/emote-package-inventory.json).
