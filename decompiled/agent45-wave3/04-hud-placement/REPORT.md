# HUD placement, scale, and grid-helper recovery

## Outcome

**Blocked; zero new admissions.** Original-JAR static evidence and owner/nested-class closures were recorded for all nine scoped owners. The admitted placement contract and anchor enum were excluded from new recovery because they already overlap the frozen head020 baseline. Of the seven non-overlapping owners, six isolated CFR source compilations failed before emitting classfiles. The remaining scaled-resolution class compiled only after the exact dependency namespace alias, restored to the original namespace, and failed the unchanged strict verifier on two `StackMapTable` facts. Independent offline frame recomputation did not change its bytes and did not clear the strict failure.

No target class was loaded or executed. CFR output was preserved; Vineflower was not used. No admission, shared documentation, sealed tree, original JAR, or unrelated artifact was modified.

## Baselines and evidence scope

- Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Frozen head020 SHA-256: `a31129c17912d7a34500b12271e510f9dc003e8b191c8af17d27a31a9b5f8305`; **336 ordinary + 346 adapted = 682 identities**.
- Original bytecode inspection: nine `javap -c -p -s` runs, all exit 0. Complete class-entry hashes, closure membership, baseline overlap, receipt paths, and output hashes: [original-closure-inventory.json](evidence/original-closure-inventory.json).
- Nine owner closures contain **32 original class entries**. The two already-admitted owners are explicitly excluded; seven non-overlapping owner candidates remain blocked or rejected.
- Isolated owner compilation summary and exact result/log hashes: [owner-roundtrips/summary.json](evidence/owner-roundtrips/summary.json).

## Owner status

| Owner | Original closure | Status | Blocker / disposition |
|---|---:|---|---|
| `placement-base` | 2 | `COMPILE_FAILED` | Package/class namespace collision; dependent symbols unresolved. |
| `placement-contract` | 1 | `EXCLUDED_ADMITTED_OVERLAP` | Already present in head020; not reconsidered. |
| `placement-render-subclass` | 5 | `COMPILE_FAILED` | Package/class namespace collision; owner/nested symbols unresolved. |
| `placement-anchor-enum` | 1 | `EXCLUDED_ADMITTED_OVERLAP` | Already present in head020; not reconsidered. |
| `scale-owner` | 1 | `COMPILE_FAILED` | Missing Guava plus numerous unavailable/misrecovered nested types and signatures. |
| `scale-settings` | 17 | `COMPILE_FAILED` | Namespace collision and extensive unresolved/misrecovered closure. |
| `scale-ratio` | 2 | `COMPILE_FAILED` | Namespace collision and extensive unresolved/misrecovered closure. |
| `scale-utility` | 2 | `COMPILE_FAILED` | Missing project/external dependencies and decompiler type/shape errors. |
| `scaled-resolution` | 1 | `STRICT_MISMATCH` | Namespace-view compile/restore succeeded, but the unchanged strict gate rejects two stack-map facts. |

All six owner compile attempts emitted zero classfiles. Exact diagnostics remain in the corresponding `fabric-mod/build/agent45-wave3/04-hud-placement/roundtrip-*/compile.log` files; per-owner hashes and compiler result hashes are in the owner-roundtrip summary and [recovery-inventory.json](recovery-inventory.json).

## Scaled-resolution analysis

The plain source roundtrip was preserved as `COMPILE_FAILED` with four unresolved references and zero emitted classes. The isolated namespace-view workaround aliases only the exact scaled-resolution ratio dependency; candidate compilation and restoration each exited 0, emitting/restoring one class. The unchanged strict verifier then reported `selected=1 matched=0 mismatched=1 unresolved=0` (exit 1).

The only differing strict facts are:

1. `<init>(Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO;II)V` `Code/StackMapTable`.
2. `RRRHHRIRCHOHIRORRCRCHIROOHCHRO(D)I` `Code/StackMapTable`.

The independent offline recomputation guard reports `frame_erased_reserialization_equal=true`, `class_bytes_changed=false`, with raw and recomputed SHA-256 both `32e608e04324feafa88978833a173da2c3a25f4d8a879f797839212afeb72149`. A fresh unchanged-verifier run on that output again returned exit 1, `selected=1 matched=0 mismatched=1`. This diagnostic does not establish source identity or admission and does not justify changing the strict gate.

Receipts and reports: [initial strict report](evidence/scaled-resolution-namespace/strict.json), [recomputation report](evidence/scaled-resolution-namespace/recompute-confirmation.json), [confirmation strict report](evidence/scaled-resolution-namespace/recompute-confirmation-strict.json), and command receipts in [evidence/commands](evidence/commands/).

## Closure inventory and admissions

The complete nine-owner original closure inventory is [evidence/original-closure-inventory.json](evidence/original-closure-inventory.json); it enumerates every original class entry and SHA-256, including nested classes, and records the exact two head020 overlaps. The consolidated [recovery-inventory.json](recovery-inventory.json) joins those closures to source hashes, compile outcomes/log hashes, strict reports, and explicit exclusions. **No new owner passed the unchanged strict verifier; head020 remains at 682 identities.**

Prior HUD editor measurements, HUD math evidence, or widget attempts are supporting/blocked evidence only and were not used as new admissions. The previously recorded widget canonical-identity rejection is not treated as a recovery result.

## Reproduction and receipts

- Static owner evidence: `evidence/commands/{placement-base,placement-contract,placement-render-subclass,placement-anchor-enum,scale-owner,scale-settings,scale-ratio,scale-utility,scaled-resolution}.json`.
- Six isolated compilations: `evidence/owner-roundtrips/*.command.json`; outputs and log hashes in `evidence/owner-roundtrips/summary.json`.
- Scaled-resolution namespace workflow: `run-scaled-resolution-namespace.ps1`; compilation, restoration, and strict-verifier receipts in `evidence/commands/`.
- Frame recomputation used the existing offline diagnostic tool and left output bytes unchanged. Confirmation compile, recompute, and strict-verifier receipts: `recompute-confirm-compile.json`, `recompute-confirm.json`, and `recompute-confirm-strict.json`.
- Machine-readable outcome: [result.json](result.json). File hashes for the task-owned evidence and isolated build outputs are in [artifact-manifest.json](artifact-manifest.json), which excludes itself and is reproducible with [write-artifact-manifest.ps1](write-artifact-manifest.ps1).

## Limitations

- No candidate passed the unchanged strict verifier, so source/class recovery is not admitted.
- Strict structural matching would not itself prove source-text identity, whole-client parity, runtime equivalence, or JVM verification.
- Prior math/editor measurements and the admitted contract/enum were not counted as new recovered owners.
- No shared or sealed data was rewritten, and the original JAR and strict verifier source remained unchanged.
