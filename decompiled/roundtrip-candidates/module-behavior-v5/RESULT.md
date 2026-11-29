# Workstream 14 result: module-behavior-v5

Status: **PASS_STATIC_WITNESSES — deliverable complete; module behavior remains OPEN.**

The final source/bytecode contract covers FPS and Coordinates registration, selected settings/defaults, lifecycle/subscriptions, shared render and copy-input paths, Apollo boundaries, configuration/migration, recording and SERVER override distinctions. All six behavior-completion rows remain false for both modules and all 11 unresolved rows are retained.

| Measure | Final result |
|---|---|
| Selected classes | 38 |
| Complete method witnesses | 484 |
| Witness instructions | 12,318 |
| Input pins | 91 |
| Reviewed statements / typed edges | 22 / 24 |
| Setting records / literal-symbol-color checks | 63 / 141 |
| Highlighted instruction sites / source excerpts | 132 / 143 |
| Checker tests / rejection controls | 48 / 40 PASS |
| New ordinary MATCH identities | `[]` |
| New adapted MATCH identities | `[]` |
| Carried adapted scopes, no replay | FPS 1/1; Coordinates 3/3 |
| Compiler / strict-oracle invocations | 0 / 0 |
| Target code loading / execution | none |
| Explicit protected inputs | both unchanged |

## Durable paths

- `contract.json`: authoritative contract and exact owner/method/descriptor/PC/instruction witnesses.
- `witness-index.md`: identity and highlighted-instruction navigation.
- `settings-ledger.md`: all 63 reviewed defaults and source/bytecode binding routes.
- `dependency-edges.json`: 24 typed static dependency edges with exact sites.
- `completion-matrix.md`: six categories and 11 explicit unresolved boundaries.
- `audit.py`: bounded, executable standard-library offline checker and self-tests.
- `evidence/check-2-report.json`, `evidence/self-test-2-report.json`: final passes.
- `evidence/validation-summary.json`, `evidence/commands/`: every recorded assembly/check/test attempt, exit code and identity pins.
- `evidence/capture-provenance.json`: two one-time captures, without fabricated retrospective exit receipts.
- `evidence/historical/`, `evidence/no-replay-receipts.json`: hash-bound carried strict selected results.
- `protected-hashes.json`: before/after protected measurements and final input-pin agreement.
- `inventory.json`: terminal inventory of every durable owned artifact except itself, including the unique documentation file.
- `fabric-mod/docs/deobfuscation/roundtrip/module-behavior-v5.md`: full reviewed narrative and typed route tables.

## Experiments and failures

Prepare and seven-class extension each ran once earlier in this workstream; their durable catalogs and decoded witnesses are retained and never replayed. Capture invocation success is carried from session history; raw capture exit/stdout receipts were not retained, and no exit code is reconstructed.

All new measured attempts remain in evidence/commands: assemble-1 exit 1 (incorrect lifecycle-stage method selector, corrected against captured operands); assemble-2 and assemble-3 exit 0; check-1/check-2 exit 0; self-test-1/self-test-2 exit 0. The final accepted hashes are those in check-2/self-test-2 and validation-summary.json. There were no new compiler/oracle scopes, emitted classes or selected structural failures. No giant indexing, old experiment replay, Java target loading/execution, Git operation or subagent call occurred.

Source-derived models test 24 enabled-state cases, 512 combined visibility cases, eight individual-child cases and nine numeric examples. They do not establish executed target behavior. An actual in-memory opcode change and an operand-only constant-pool mutation with unchanged Code bytes are rejected. No altered target bytes are saved or executed.

## Limits and remaining work

Selected static consistency does not close startup/feature/version/server eligibility, real callback production/linkage/dispatch, native provider/resource behavior, all virtual/anonymous settings, full reset/close cleanup, the complete migration chain, replay application, input/clipboard delivery, network transport or visual output. Human-readable aliases and unnamed predicates remain naming aids. Unknown attribute semantics, JVM verification and whole-client/general semantic equivalence are outside this checker. Historical FPS and Coordinates structural scopes remain separate from these new static checks and add no new MATCH identities.

## Integrity and terminal seal

Both protected before/after SHA-256 pairs are equal: archive `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; verifier `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. All 91 input pins agree at finalization. No neighboring source, shared tool or sealed evidence is changed.

The inventory excludes only itself and is written after this result and every other owned artifact. Its SHA-256 is emitted by the terminal seal and supplied in the final handoff response; embedding it in an inventoried RESULT.md would make the checksum circular. Verify the seal with a read-only inventory/hash check. Do not rerun finalize.py or mutate this sealed scope. All writes complete synchronously.
