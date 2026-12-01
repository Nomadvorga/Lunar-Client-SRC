# Wave4 Task06 — limb and nickhider recovery

## Outcome

Recovered six complete, previously unselected singleton OrBuilder owners from the assigned Apollo limb and nickhider package groups. All six were ordinary raw-source compilations and matched under both unchanged strict structural verifiers. No target/client/native code was loaded or executed, and no admission records were changed.

Owners: `HideArmorPiecesMessageOrBuilder`, `HideBodyPartMessageOrBuilder`, `ResetArmorPiecesMessageOrBuilder`, `ResetBodyPartMessageOrBuilder`, `OverrideNickHiderMessageOrBuilder`, `ResetNickHiderMessageOrBuilder`.

## Eligibility and scope

- Admission baseline: `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-021.json`, SHA-256 `83fa9d8e4b45133df20b31ee3de35dcf1ab42a910ba914cddef23ff4e46fcf0a`; 359 ordinary + 346 adapted = 705 identities. The complete linked admission chain and its accepted contribution manifests were reconciled. None of the six exact class entries appears in the admitted chain.
- Pending proposals and historical reservations were checked in `decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json` and `decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json`. There is no selected-entry or selected-owner overlap. The later snapshot contains 43 pending v10 proposal entries; none is in these package groups.
- The earlier utilities attempt result lists unrelated selected targets. Its occurrences of these interfaces are retained only in strict-verifier `original_only` rows, which are not selected attempts. The utilities recovery result likewise has no selected-owner overlap. See `evidence/eligibility-audit.json`.
- `ArmorPiece` and `BodyPart` were excluded as previously attempted; their recorded complete closures mismatched in both attempts.
- Scope stayed within `com/lunarclient/apollo/limb/v1` and `com/lunarclient/apollo/nickhider/v1`.

## Sources and closures

The six task-owned Java sources are unchanged copies of `decompiled/render-complete/raw` inputs. Raw and task-source SHA-256 values, sizes, complete original singleton closures, original class hashes, and classfile major versions are recorded in `evidence/source-inventory.json` and `evidence/dependency-provenance.json`. Each original closure contains exactly its one top-level interface class.

Original archive: `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Compile-time external symbols were supplied by that archive only; direct non-JDK dependency classes are itemized with hashes in dependency provenance. The JDK8 platform runtime supplier and hash are recorded there. No stubs, donors, or generated substitutes were used.

## Compilation and strict verification

- Compiler: JDK8 `javac 1.8.0_492`; process receipt: `evidence/compile.command.json`; exit 0. Source/target 8, UTF-8, `-g:none`, `-proc:none`, `-implicit:none`, empty sourcepath, original archive compile-time classpath. The six output hashes are in `result.json`.
- Current verifier: `fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java`; source SHA-256 `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.
- Pinned historical verifier: source SHA-256 `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
- Both actual verifier receipts exited 0. Each report records selected=6, matched=6, mismatched=0, unresolved=0, original_missing=0, errors=0, selected_scope_matches=true, and target_classes_loaded_or_executed=false. Full reports and stdout/stderr are under `evidence/`.

A structural match is not byte identity, original source text, runtime equivalence, full dependency closure, or whole-client readiness.

## Owned artifacts and seal

All source, class, evidence, report, result, and build files in this task directory are listed with exact byte counts and SHA-256 values in `inventory.json`. Verify completeness and integrity from the repository root with:

```powershell
node fabric-mod/tools/deobfuscation/VerifyRecoverySeal.cjs . decompiled/agent30-wave4/06-limb-nickhider/inventory.json decompiled/agent30-wave4/06-limb-nickhider
```

The completed invocation and tool provenance are recorded in `evidence/seal-check.command.json`; it exited 0 with `INTEGRITY_AND_COMPLETENESS_PASS`.

The seal verifies file integrity and explicit ownership completeness only; it is not an additional compiler or source-fidelity claim.
