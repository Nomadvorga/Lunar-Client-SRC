# Task 25 — module event batch recovery report

## Outcome

**Qualified locally:** one new ordinary event-registration owner with a complete singleton original closure. The owner is not added to coordinator admissions by this task.

| Gate | Result |
|---|---|
| Admission baseline | `admissions-020`: 336 ordinary, 346 adapted, 682 identities |
| Prior event-family exclusions | Audited; 680 class entries and 673 owner roots retained |
| Reservation audit | Cycle-v9 and cycle-v11 snapshots checked; selected owner has no overlap |
| Source availability | Existing readable and raw sources present; byte-identical; no source edits |
| Original closure | 1/1 singleton owner; no nested entries |
| Isolated compilation | JDK 21 `javac`, `--release 17`; exit 0; exactly 1 emitted class |
| Unchanged strict verifier | 1 selected, 1 matched, 0 mismatched, 0 unresolved; exit 0 |
| Coordinator admission | Pending; no admission ledger was modified |

## Selected owner

```text
com/moonsworth/lunar/client/util/HCHOIHIRCROIOHHRHIOIOIOORRRIRC.class
```

The owner has one static registration-index row classified as `REGISTER` with exact declaration metadata. The index records static evidence only; activation, execution, and runtime delivery remain explicitly unproven.

Important hashes:

- Readable source SHA-256: `f886eb0920f94f164f7828d455361a74f977236ee7593678be22fd308f2467bb`
- Original class SHA-256: `7ab1f4415914f576a0cc5929a158511e3d64c9b3189d9e5c67277b298e447cb7`
- Emitted class SHA-256: `f310186d34200961375c7c5af8ecc74f5715f8818822a6e4d0349302d1fedd7f`
- Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`

## Compilation and suppliers

The source was compiled in the isolated directory:

```text
fabric-mod/build/agent45-wave3/25-module-event-batch/attempt-05/
```

The compiler classpath contains only task-owned exact original classfile suppliers, the pinned local Lombok dependency, and an existing repository Fastutil 8.5.15 JAR. The original JAR was not used as a compiler classpath entry. Imported EventBus nested classes were supplied together so the compiler could resolve the complete owner closure of that dependency without emitting or counting those suppliers.

Fastutil provenance is retained in `evidence/selection.json` and the command receipts:

- Path: `fabric-mod/tools/production-smoke/libraries/it/unimi/dsi/fastutil/8.5.15/fastutil-8.5.15.jar`
- SHA-256: `cffeb6673bdf1e6e4377d684df2f55ac359cf5cf6df613e05e62deeea500936a`
- Size: 23,730,770 bytes

## Evidence map

- `result.json` — final machine-readable outcome, baseline, hashes, emitted identities, verifier summary, suppliers, and limits.
- `evidence/selection.json` — candidate qualification, admission/reservation checks, registration row, supplier metadata, and dependency pins.
- `evidence/inspection.json` — admission reconstruction and candidate inspection.
- `evidence/reservation-audit.json` — candidate-level reservation audit and checked snapshots.
- `evidence/current-admitted-identities.json` — reconstructed 682-identity head.
- `evidence/prior-event-exclusions.json` — prior event-family exclusion union.
- `evidence/original-javap-stdout.log` — original `javap -v -p -c -s` output.
- `evidence/raw-javap-stdout.log` — isolated emitted-class `javap -v -p -c -s` output.
- `evidence/strict.json` — unchanged `RecoveredClassVerifier` report.
- `evidence/commands.json` plus per-command receipts and logs — exact commands, exit codes, output hashes, and diagnostics.
- `evidence/original/` — task-owned copy of the selected original class bytes.
- `sources/readable/` and `sources/raw/` — task-owned copies of both existing source forms.
- `inventory.json` and `build-inventory.json` — task-owned and build-owned file inventories with hashes.

## Preserved failed attempt

The first isolated compile was retained under `evidence/attempt-01/`. It failed closed because the initial supplier set omitted the external Fastutil `Pair` type. A second attempt then exposed the imported EventBus nested-class requirement. The successful attempt-05 run supplies the complete imported nested closure and records both dependency corrections without overwriting the failed diagnostics.

## Limits and non-actions

- The verifier result is structural matching, not byte identity, source identity, runtime equivalence, or whole-client readiness.
- Static registration evidence does not prove class initialization, activation, event delivery, or runtime ownership.
- Supplier classes are lookup-only and are not counted as new identities.
- No client, target, recovered class, native implementation, or runtime behavior was executed.
- No network access, dependency installation, shared admission edit, commit, or push was performed.
- The pending wave-2 owner remains separate and was not recounted.
