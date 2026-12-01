# Independent audit: Run-OriginalRoundtrip process-overhead optimization

Date: 2026-11-30
Scope: read-only audit of `fabric-mod/tools/deobfuscation/Run-OriginalRoundtrip.ps1` and saved synthetic evidence. No project javac, strict oracle, transforms, target execution, downloads, or shared edits were performed.

## Verdict

**Behavioral retention: supported for expected file inputs by static comparison; optimized-wrapper replay coverage is unverified.** The published change is narrowly limited to file hashing and JSON text acquisition. Direct comparison with the saved pre-optimization fixture shows no change to input validation, source snapshot checks, command arguments, launcher-log paths, `$LASTEXITCODE` capture, report/status classification, summary invariants, or final exit behavior. Exact exception diagnostics are not preserved by the replacement file APIs. The saved mixed pass/fail run identifies the pre-optimization wrapper, so it establishes baseline behavior rather than a passing replay of the published script.

**Safe syntax: PASS.** A PowerShell `System.Management.Automation.Language.Parser.ParseFile` check of the current script produced 1,307 tokens and 0 parse errors. This is a parser-only check; it does not invoke the project pipeline.

**Whole-wrapper performance: NOT MEASURED.** I found no saved start/end timing, duration, or whole-wrapper benchmark receipt for this optimization. Existing saved roundtrip directories retain logs, reports, summaries, and hashes, but not a comparable elapsed-time measurement for old versus new wrapper versions. Therefore no honest percentage or wall-clock gain can be stated. The parser-only Node benchmark in `review-accel-strict-json-independent` is not evidence of a PowerShell whole-wrapper gain and is intentionally not used as one.

## Static equivalence review

The current script is 144 lines. Compared with the saved pre-optimization fixture, the only functional substitutions are:

- `Get-FileHash -Algorithm SHA256` -> `Get-Sha256`, which opens the file, computes SHA-256 over the stream, formats the digest as lower-case hex, and disposes both stream and hash object in `finally` blocks.
- `Get-Content -Raw | ConvertFrom-Json` -> `ConvertFrom-Json -InputObject ([IO.File]::ReadAllText(...))` for manifests, reports, and class-equivalence results.

The following contract points remain present and in the same control flow:

- Parameter and batch-name validation: lines 1-18 and 40-49.
- Workspace/executable resolution and JDK-side `javac` existence check: lines 34-57.
- Runner-source and wrapper-script hashing, source snapshot copy, and snapshot hash comparison: lines 58-67.
- Toolchain hashes for Java, runner `javac`, and every coordinator class: lines 68-81.
- Manifest parsing and release-specific compiler selection: lines 87-91.
- Exact Java invocation, unchanged arguments, per-batch launcher log redirection, and immediate native exit capture: lines 92-95.
- Default `TOOL_ERROR` row, report existence check, schema/batch identity validation, status/result-field retention, and original-JAR hash collection: lines 96-106.
- Successful-batch class-equivalence parsing and MATCH accumulation only when report status and process exit are both successful: lines 107-114.
- Missing-report failure path and row retention: lines 115-120.
- Single-original-hash and source-unchanged invariants: lines 122-124.
- Summary fields, batch rows, summary path, and final exit 1/0 classification: lines 125-144.

The direct hash helper preserves digest values for the expected byte inputs. It does not promise byte-identical exception wording to `Get-FileHash` if a file is missing or unreadable; the failure remains terminating under `$ErrorActionPreference = 'Stop'`. Likewise, `File.ReadAllText` preserves the expected UTF-8/BOM JSON inputs used by these fixtures, while exact behavior for legacy, BOM-less non-UTF-8 JSON would depend on the prior PowerShell host encoding. No such input was found in the saved roundtrip fixtures.

The substitutions remove PowerShell cmdlet/pipeline work. Neither removed cmdlet launched a child process; the runner compilation and per-batch Java process invocations remain unchanged. No reduction in child-process count is established by this change. The wrapper's own recorded SHA-256 necessarily differs between revisions, even when all behavior and other inputs agree.

## Independent read-only checks

`verify-readonly.ps1` in this review directory parses the wrapper, extracts and defines only its hash helper, reads existing files, and writes only `check-results.json` beside itself. It never invokes the wrapper or Java tools. Run command: `pwsh -NoProfile -NonInteractive -File decompiled/roundtrip-candidates/review-accel-roundtrip-orchestrator-independent/verify-readonly.ps1` from the workspace root. The completed invocation returned exit 0 under PowerShell 7.6.10:

- Syntax: 1,307 tokens, 0 parse errors.
- SHA-256: 3/3 direct-helper digests equal `Get-FileHash` for the published wrapper, current coordinator source, and saved synthetic JAR.
- JSON: 40/40 deserialized values equal between the old and new read expressions, covering current manifests and the selected historical run's reports, comparisons, summary, and toolchain. Equality is checked through compressed JSON serialization at depth 100.
- Provenance: saved run's wrapper hash matches the pre-optimization copy and does not match the published script; pinned self-test receipt has 10 passes.

`check-results.json` records per-file checks and SHA-256 pins for the inputs plus every file in the selected historical run, including commands, compiler arguments, logs, reports, summaries, coordinator snapshots, and generated classes. The small pins summary is in `pins.json`. None of these checks measures wrapper elapsed time or supplies missing optimized-wrapper replay coverage.

## Saved synthetic pass/fail evidence inspected

The saved self-test run at `fabric-mod/build/deobfuscation/roundtrip-self-test-18222474843740290416/.../20261129-165042-5ecc92a9` contains three batches:

- `fixture-copy`: `STRUCTURAL_MATCH`, process exit 0, compile exit 0, verification exit 0, selected/matched 1/1.
- `fixture-different`: `VERIFICATION_FAILED`, process exit 1, compile exit 0, verification exit 1, selected/matched 1/0, mismatched 1.
- `fixture-match`: `STRUCTURAL_MATCH`, process exit 0, compile exit 0, verification exit 0, selected/matched 1/1.

Its saved summary has `selected_batches=3`, `matched_batches=2`, `all_selected_batches_match=false`, one unique structurally matched class, and `tool_sources_unchanged=true`. The three launcher logs are present and contain the corresponding status lines. The saved fixture reports retain compiler/verifier command arrays, input hashes, original-JAR hash, compile/verification exits, and status. The wrapper's list of copied report properties still includes `error`; this does not establish that every saved fixture report contains an error field. These records demonstrate baseline success and failure classification; they were inspected, not replayed. The saved `toolchain.json` has `runner_script_sha256=0a5bde9b32c92b990fb40aade40b805d95e1365bedd414734820107279f66257`, matching the saved pre-optimization copy and differing from the published script.

The saved isolated join fixture reports `passed=6`, `failed=0`, and `target_classes_executed=false`; its checks cover mixed pass/failure retention, duplicate-run rejection, existing-output rejection, incompatible-original rejection, and mutated-class rejection. The pinned `roundtrip-self-test-18222474843740290416/self-test.json` receipt reports **10** passed checks and `whole_client_parity=false`. Two other self-test directories inspected earlier reported 13; that count does not belong to the pinned receipt. These are historical contract/fixture records, not performance measurements or replay coverage of the published wrapper.

## Limitations and audit hygiene

- No project compiler, strict oracle, transform, target, or wrapper replay was run.
- No downloads or shared-file edits were made.
- A read-only Git status/history discovery command was accidentally issued at the start despite the task restriction; no Git write operation occurred. This review directory is the only directory written by this audit.
- No dedicated saved syntax receipt specifically naming `Run-OriginalRoundtrip.ps1` was located; the parser-only syntax result above is the safe syntax check used for this audit.
- The first isolated-helper probe invoked the function definition in a child scope, then failed three helper calls with command-not-found errors; its null hashes were invalid results and are not counted as equivalence checks. The later checked script uses dot-sourcing for the extracted definition and terminates on errors. Earlier discovery attempts also had missing-path/quoting errors; those command failures are not evidence of wrapper failures. `rg` was unavailable; those discovery invocations returned exit 1. No further Git command was issued.
