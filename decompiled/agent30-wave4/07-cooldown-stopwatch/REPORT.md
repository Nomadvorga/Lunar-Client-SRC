# Task 07 — cooldown/stopwatch protocol recovery

## Outcome

Six complete, disjoint ordinary source owners passed both unchanged strict
structural verifier gates:

- `com/lunarclient/apollo/cooldown/v1/ResetCooldownsMessageOrBuilder`
- `com/lunarclient/apollo/cooldown/v1/RemoveCooldownMessageOrBuilder`
- `com/lunarclient/apollo/stopwatch/v1/ResetStopwatchesMessageOrBuilder`
- `com/lunarclient/apollo/stopwatch/v1/ResetStopwatchMessageOrBuilder`
- `com/lunarclient/apollo/stopwatch/v1/ResetTimerMessageOrBuilder`
- `com/lunarclient/apollo/stopwatch/v1/RemoveTimerMessageOrBuilder`

The six owners each have a singleton original `$` closure: one owner class and
no nested classes. They are ordinary raw/readable CFR source copies, with no
source transformations and no dependencies counted as recovered owners.
Coordinator admission remains pending; this task did not edit any admission
ledger.

## Baseline and exclusions

- Admission head: `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json`.
- Reconstructed baseline: 705 identities = 359 ordinary + 346 adapted.
- Chain reconstruction and hashes: `evidence/admission-chain.json`.
- Scope/exclusion survey: `evidence/scope-survey.json`.
- Original archive: `lunar-original.jar`, SHA-256
  `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- The selected owners have no baseline-owner, reservation, pending-proposal,
  or prior-source overlap in the bounded survey.
- `ResetTimersMessage` was retained as excluded prior work because earlier
  manifests/source copies referenced it; it was not selected. Its sibling
  `ResetTimersMessageOrBuilder` was not selected either because the bounded
  selection was limited to the six listed owners.

## Source and closure provenance

- Sources: `sources/ordinary/`; unchanged raw snapshots: `sources/raw/`.
- Source hashes, raw/readable equality, and completeness:
  `evidence/source-provenance.json`.
- Extracted original closures and per-entry hashes:
  `evidence/original-closure.json`.
- All selected original classes are Java class-file major version 52.
- Compiler supplier provenance and empty-sourcepath plan:
  `evidence/compiler-plan.json`.

## Compilation

JDK 21.0.11.10-hotspot `javac`, `--release 8`, `-proc:none`,
`-implicit:none`, `-g:none`, `-encoding UTF-8`, empty source path, and the
original JAR as the only class path. The compiler exited 0 and emitted six
selected classes under `build/ordinary-jdk21-release8/`.

Exact receipt and verbose compiler log:
`evidence/commands/07-javac-jdk21-release8.command.json` and its adjacent log.
The only loaded suppliers shown in the verbose log are genuine protobuf
classes from `lunar-original.jar`; dependency classes are not counted as
recovery.

## Strict verification

Both unchanged verifier sources passed the selected scope:

| Gate | Verifier source SHA-256 | Selected | MATCH | MISMATCH | UNRESOLVED | Exit |
| --- | --- | ---: | ---: | ---: | ---: | ---: |
| Current | `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87` | 6 | 6 | 0 | 0 | 0 |
| Historical | `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991` | 6 | 6 | 0 | 0 | 0 |

Reports: `evidence/strict-current.json` and `evidence/strict-historical.json`.
Exact command receipts: `evidence/commands/08-current-verifier.command.json`
and `evidence/commands/09-historical-verifier.command.json`.

## Negative control and retained failures

The one-byte tampered control was rejected by both unchanged verifiers. Each
returned exit 1 and `selected_scope=FAIL`; the parser classified the mutated
class as `UNRESOLVED` rather than accepting it as a match. Reports:
`evidence/negative-current.json` and `evidence/negative-historical.json`.

Discovery attempts 01–03 are retained under `evidence/commands/`; they exited
1 while the admission contribution schema handling was being bounded. Attempts
04–05 completed the final 705-identity survey. No existing source, verifier,
admission record, or shared seal was modified.

## Limits

The verifier establishes strict structural equality for the six selected
entries only. It does not establish byte identity, source identity, runtime
behavior, target/client execution, whole-client readiness, or coordinator
admission.
