# Independent audit — Apollo API v10

**Audit mode:** read-only review of saved evidence. No `javac`, oracle/verifier, transformation, target execution, download, or Git operation was run. No file in `decompiled/roundtrip-candidates/apollo-api-v10` was modified.

## Recommendation

**Admission recommendation: 0 classes and 0 source units at this handoff.** Do not partially promote the proposal.

The saved material supports a plausible **9 adapted classes in 5 complete source units** under the stated structural policy, but the handoff is not currently admissible because the candidate identities remain reserved/pending and the durable raw-emission package is inconsistent with its own compiler-output inventory. The adapted result must remain a pending proposal until those blockers are resolved by the coordinator.

## Claimed scope, checked closures

The claimed source units are:

- `com/lunarclient/apollo/module/cosmetic/options/CosmeticOptions.java`
- `com/lunarclient/apollo/module/cosmetic/options/BodyOptions.java`
- `com/lunarclient/apollo/module/cosmetic/options/CloakOptions.java`
- `com/lunarclient/apollo/module/cosmetic/options/HatOptions.java`
- `com/lunarclient/apollo/module/cosmetic/options/PetOptions.java`

The claimed class closure is complete according to `accepted-classes.json`, `selection.json`, `h1-emitted-inventory.json`, `h1-adapted-emitted-inventory.json`, and `terminal-validation.json`:

- `CosmeticOptions.class`
- `BodyOptions.class`
- `BodyOptions$BodyOptionsBuilder.class`
- `CloakOptions.class`
- `CloakOptions$CloakOptionsBuilder.class`
- `HatOptions.class`
- `HatOptions$HatOptionsBuilder.class`
- `PetOptions.class`
- `PetOptions$PetOptionsBuilder.class`

All nine original members are major 52, present in `lunar-original.jar`, and all five source owners have their expected owner/nested closure. No partial or mixed source unit is claimed.

## Positive evidence confirmed

- Raw source and compiler-input snapshots are byte-identical for all five units. The saved source hashes and sizes agree with `selection.json`, `accepted-classes.json`, the selected-source archive, the compiler-input archive, and the protected observations.
- The saved target compiler receipt is a real Temurin JDK 8 `javac` 1.8.0_492 process, exit 0, with the saved `-source 8 -target 8 -proc:none -implicit:none -encoding UTF-8 -g:none` arguments, empty source path, and the five saved compiler-input files.
- The target compiler class path contains only the genuine local `lombok-1.18.30.jar` supplier. The saved supplier member is `lombok/Generated.class`; the original archive and selected implementations are excluded from that class path.
- The saved adaptation receipt uses the candidate-only `PruneDeadFrameLocals` policy with the saved JDK 21 toolchain and ASM 9.8 dependencies. The saved report says original code/frames were not consulted, and namespace/name transforms were not invoked.
- The adapted emission inventory and `h1-all-adapted-emissions.zip` agree for all nine classes. The saved adapted strict report is complete: selected 9, MATCH 9, MISMATCH 0, unresolved 0, errors empty. The nine independent byte-audit reports also pass, with constant pools and non-frame bytes preserved.
- The raw strict report is complete and internally coherent for the compiler output: selected 9, MATCH 5, MISMATCH 4, unresolved 0. Each mismatch is a builder `build()` `StackMapTable` fact. The before/after preservation report has the same 5/4 split, as expected for the adaptation.

These positives establish only the saved structural result under the named policy; they do not establish source-text identity, JVM verification, runtime linkage/behavior, dependency closure beyond the compile supplier, or whole-client readiness.

## Blocker 1 — reservation and current-ledger state

The latest inspected admission ledger is `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-014.json`, at 314 ordinary, 321 adapted, 635 total. It has no `apollo-api-v10` contribution, and the nine candidate identities do not appear in the admitted contribution manifests.

That absence is not availability. The saved reservation-owner gate at `decompiled/roundtrip-candidates/apollo-api-extensions-v11/evidence/reservation-owner-gate.json` explicitly marks every one of the five owners as reserved, with all nine nested/owner entries in `accepted_or_reserved_classes`, disposition `EXCLUDED_V9_V10_ACCEPTED_OR_RESERVED`, and prior reason `PENDING_V10_API_PROPOSAL` at stage `apollo-api-v10`.

The gate's aggregate snapshot reports v10 current union 622, while the latest admission record reports 635. This snapshot lag means the reservation ledger needs a coordinator refresh before any release or disjointness conclusion. I therefore treat all nine identities as reserved and recommend zero admission, not an overlap-free promotion.

## Blocker 2 — durable raw-emission archive is not the saved compiler output

`evidence/h1-emitted-inventory.json` records the actual JDK8 output hashes and durable paths. The build-output archive `all-prefixed-build-files.zip` also retains those expected `h1-raw` hashes. However, the separately claimed durable raw tree `emissions/h1-raw` and `evidence/archives/h1-all-raw-emissions.zip` contain different bytes for **all nine** raw entries, not merely the four frame-different builders.

Examples, with the same discrepancy repeated across the full nine-class closure:

| entry | h1 compiler-output hash | durable raw-emission hash |
|---|---|---|
| `BodyOptions.class` | `7de7a408e89a9c93694ca748f362faac300f0e70bdbc81b0d2343ff864cf5259` | `5390087357ca15ba5fa622c94bf6e51afaa7c6519a16d14ebc86006bf3f4853e` |
| `BodyOptions$BodyOptionsBuilder.class` | `024325715a62354688b331c9a76aa92ff6ad3845232ce2700de2f1f18a4508e0` | `187cf45098c65e264219fdb2d7c839559a3b0854da6215e6d61861e6fc90abd6` |
| `CloakOptions.class` | `0aaeca3f8ca0160b191e60154b03fd46db43d45cf04dafea013057d1456fe124` | `6865c84bc6d171032402f71f06b9b1e524f759b0f7352f17261c5d0aecc6a8f1` |
| `CloakOptions$CloakOptionsBuilder.class` | `83cfd9428f57f23ddd7e5f4d4da2959df39aea8b3f9bc4cbe2642ff7ec5c0017` | `d162316f4c205c74a03238f215cc296188b802280a73e993e391d21471619ed7` |
| `CosmeticOptions.class` | `0c1516c218504a1c275f77329daa824afe9a1ac3129fe7a40108c40cfc4878d5` | `7258cde75d6109175970a1aeed0ce2050ad90ea1c7b4ca435bacd4e300b05b83` |
| `HatOptions.class` | `6d14e4d2774ab577878f9ec48cb0c880dadf81b00ce12394cf35507f686cbb33` | `548e7c2f687665937e79016ad9c8761c19ef440d55b8091a96b100264841ba28` |
| `HatOptions$HatOptionsBuilder.class` | `3f22a15e756ddf1a37cd4599bee5a6eb5fa383a10cc6d2f927a7c584833500df` | `af7284dcfec92bb48a089c9eecdc7f46e20e1d11d94b3df1fac87a4330b80b81` |
| `PetOptions.class` | `3c520e469daa8e0351882db1f1b4eda171cc0428187799f6de481bc56acdadb5` | `88343741285150c4580f051f153c5f67a67a820126f1e76f461652137e74e2f5` |
| `PetOptions$PetOptionsBuilder.class` | `fae57922a3c7a5e086210a7b49a122cc3d5d296ff08f9c81f0c6ddbf42ee203a` | `857cfd2c2fe1fdbf44925d50079984f165e47e61db880fa4ec83798926d7d5fa` |

The adapted durable tree/archive does match its adapted inventory and strict report, so this is specifically a raw-stage evidence-integrity blocker. It cannot be dismissed as the expected four `StackMapTable` changes: the discrepancy also affects the five classes that were raw strict matches and changes all raw class sizes substantially.

## Required resolution before reconsideration

1. Coordinator must reconcile the nine reserved identities against the latest append-only admission ledger and explicitly release or consume the reservation; do not infer release from the absence of an admitted contribution.
2. Reconcile the raw durable emission tree/archive with the saved JDK8 output inventory, or clearly seal a corrected raw-stage package without overwriting this review or the candidate handoff. Recheck the complete nine-entry raw archive membership and hashes against the saved raw verifier input.
3. Preserve the existing adapted qualifications: candidate-only frame adaptation, four raw frame mismatches, 9/9 adapted structural matches, no source-text/runtime/whole-client claim, and no partial owner promotion.

Until those conditions are met, **0/9 classes and 0/5 source units are recommended for admission**.
