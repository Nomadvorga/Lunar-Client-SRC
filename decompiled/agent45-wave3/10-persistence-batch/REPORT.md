# Task 10 — persistence/profile/settings helpers

Date: **2026-12-01**. Final status: **SUPPORTED ZERO RESULT**. No source unit or class identity was recovered, admitted, or reserved.

## Scope and preservation

This was a bounded static-recovery screen for the persistence/profile/settings helper scope. The current admission head was independently reconstructed from `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-020.json`: **336 ordinary**, **346 adapted**, **682 total**. The original input was `lunar-original.jar`, with **17,432** class entries and SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Readable sources were copied into task-owned evidence paths without changing the supplied sources. Each screened owner was extracted from the original JAR, its exact owner closure was enumerated, and fresh original-JAR `javap -p -s -c -v` output was retained. Dependency suppliers are recorded as compile evidence only and are not counted as recovered classes. The exact source/class hashes, descriptors, symbolic references, closures, commands, compiler streams, and verifier receipts are retained under `evidence/`.

The collection harness writes only beneath this task directory. `evidence/inputs/protected-check.json` reports **28 pinned inputs checked, changed: []**, status `PASS`, qualified as applying to this collection run. No target/client/native class was executed, no network or installation was used, and no shared admission, documentation, seal, or Git state was modified by this task.

## Candidate disposition

| Candidate | Disposition | Evidence |
| --- | --- | --- |
| Profile metadata holder | Excluded: existing Task 41 ownership | `evidence/sibling-observations/41-profile-storage/inputs.json`, `closure.json`; readable source SHA-256 `611d052bd5413012a9fd7d62792d82d9bf5781027c3e1b4bf42ec2843bfed472`; Task 41 emitted singleton SHA-256 `603719bc326551fcdda9edab6a89a2296a975f80461dc6412d1dc6913d2ec33e` and records it as not admitted. The local original class closure and `javap` snapshot are also retained under `evidence/candidates/profile/` and `evidence/commands/`. |
| Prior settings-root owner (Task 23 slot 22) | Excluded: prior task ownership and strict-verifier mismatch | `evidence/sibling-observations/23-profile-persistence/original-owner-closures.json`, `input-pins.json`, and the preserved Task 23 `evidence/strict-results.json`. Its emitted singleton is SHA-256 `7c8ff4f94fdc9dc2823de83f488c197d9ad32375d47ac9df86d36ef694f8dbdf`; both current and historical strict rows report exit `1`, selected `1`, matched `0`, mismatched `1`. It was not re-counted or re-admitted here. |
| Utility data-root helper | Not compilable; no class emitted | Source SHA-256 `bfb3b6c00e923334ba10c9f9d5a9ae116d651d2dd89b4327f3257462f88e746b`; original class SHA-256 `f8630b31341d81f951e1535ecfe91e91f6e1549608aa768302fea092a0a93512`; singleton closure, no admission overlap. Isolated JDK 17 `javac` exited `1` and emitted no classes. Diagnostics record unresolved nested client types and an `ImmutableList.of` generic-inference error; see `evidence/commands/compile-data-root.stderr.txt`. |
| Resource traversal helper | Not compilable; no class emitted | Source SHA-256 `b4a58674819afe337ba9110f86af6011f9d80290d8403fb3bdf9fcc625ecfe26`; original class SHA-256 `bca837bcc38b2791ac42d499c7c51c3aa5750d12e81a2d5bf18b31fe056bb8b3`; singleton closure, no admission overlap. The readable source exits with one uncaught `IOException` diagnostic from `Files.createDirectories`. Original bytecode statically shows the missing `Throwable` exception-table wrapper at `evidence/commands/javap-resource-traversal.stdout.txt:477-517`. A separately preserved wrapper/rethrow repair (SHA-256 `362b36ad3bd6bbf966d0938c2abc93432ac94e34d947652960647159641fda84`) also exits `1`: javac rejects `throw throwable` as an unreported checked exception. See `repair-rationale.json` and `compile-resource-traversal-repaired.stderr.txt`. |
| `optionsLC.txt` owner | Not compilable; no class emitted | Source SHA-256 `7a7761827d27591edeeb37b1f2abbf8e2d6688d04fc0a19cfd0b1c7283969a6e`; original class SHA-256 `1773f3bffb2a915ae8c6125c9df95dd50dec0fee0966f7ebe236778021e08dc7`; singleton closure, no admission overlap. Isolated JDK 17 `javac` exited `1` with **14 errors**, including unresolved nested types, missing `io.sentry.SentryEvent`, and `ImmutableList` generic-inference failures. See `evidence/commands/compile-optionslc.stderr.txt`. |

The four locally enumerated candidate closures are complete under the exact-owner-plus-`$*` rule. The prior Task 23 owner is preserved as an exclusion rather than treated as a fifth current candidate. No dependency supplier was counted as recovery.

## Compilation and verifier gates

All current candidates were compiled in isolation with the pinned JDK 17 compiler using the recorded command form:

```text
javac --release 17 -proc:none -implicit:none -encoding UTF-8 -sourcepath <task-owned empty-sourcepath> -classpath <lunar-original.jar; pinned Lombok; Guava; Gson; Error Prone annotations> -d <task-owned output> <task-owned source>
```

The compiler executable is pinned in `evidence/compile-summary.json` (JDK 17 `javac`, SHA-256 `988446ceec6e33ce0420ddf2489bb13d3a2278b4c8745309123dfa8f2c0dd0ce`). Per-candidate argument vectors, exit codes, stdout/stderr hashes, and empty emission lists are in `evidence/commands/compile-*.json`; the complete invocation index is `evidence/commands/index.json`.

Both unchanged strict verifier sources were compiled and run only against synthetic controls. Results are preserved in `evidence/strict-summary.json`:

* Current and historical identity controls: exit `0`, selected `1`, matched `1`, mismatched `0`.
* Current and historical mutation controls: exit `1`, selected `1`, matched `0`, mismatched `1`.
* Current and historical empty-input controls: exit `1`, selected `0`, matched `0`, mismatched `0`, with the expected no-recompiled-class error.

No candidate strict-verifier run was possible or claimed because none of the candidate compilations emitted a class file. The controls validate the unchanged verifier gate only; they are not recovery results.

## Result and reproducibility

`result.json` records zero recovered source units, zero recovered identities, zero ordinary identities, zero adapted identities, zero admissions, and zero reservations. `evidence/owner-closures.json` preserves original-JAR class bytes and static reference catalogs; `evidence/compile-summary.json` preserves the bounded compile screen; `evidence/strict-summary.json` preserves the negative controls; and `evidence/inputs/` preserves input pins and the protected-input check.

The complete task-owned file/hash inventory is `inventory.json`. This is a supported bounded zero-result, not a claim that no other source recovery is possible outside this task's screened candidates.
