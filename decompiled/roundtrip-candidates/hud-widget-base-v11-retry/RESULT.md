# HUD widget/base v11 retry: blocked zero-addition result

**Date:** 2026-11-30  
**Outcome:** blocked; **0 ordinary + 0 adapted classes accepted**.  
**Scope:** shared HUD widget/base/layout helpers, excluding concrete HUD modules and editor-specific units.

## Candidate and scope screening

The authoritative v11 reservation snapshot is `decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json` (SHA-256 `546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc`). It supersedes the earlier v10 reservation discrepancy. Screening covered 32 relevant HUD rows: 22 reserved owner roots, 8 blocked by unsupported type-annotation metadata, 1 out-of-scope concrete owner, and 1 in-scope shared layout helper selected for a bounded recovery attempt. The 622 admitted identities, 43 pending v10 proposal identities, and all 517 reserved source-owner roots (including nested entries) remained excluded.

Selected owner:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI
```

The exact recovered input is retained unchanged at `decompiled/roundtrip-candidates/hud-widget-base-v11-retry/input/src/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java` (9,273 bytes, SHA-256 `9fcab1330c2d2c8b6229e1d21c45bdcac72a4b0f688fac2caf1c74c070e6f5d5`). Its original dependency closure is one class, with supported classfile attributes. The selected class is a shared layout decorator; no other statically available owner was within this assignment's shared widget/base/layout scope.

Pinned inputs:

| Input | SHA-256 |
| --- | --- |
| Original JAR | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Unchanged verifier source | `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87` |
| Reservation snapshot | `546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc` |

Verifier policy is `resolved-class-structure-v1`. Whole-JAR javac was not usable for this candidate because obfuscated class/package name collisions left dependencies unresolved and emitted no classes. The candidate work used a reversible, compiler-only namespace view; it did not load or execute target classes.

## Final attempt and blocker

Trial 07 used the pinned JDK 17 compiler and the single-pass, legal temporary namespace view while preserving original simple names. `javac` exited **0** and emitted exactly the complete one-class closure (5,581 bytes; SHA-256 `7a2b3fd7db4752479d56adffaead5d7047c8150493f8f25ef59cdf7e642330ef`). The unchanged namespace restorer then exited **2** with:

```text
REJECTED: inverse/forward generated canonical identity failed
```

The restorer was not bypassed or modified, and no restored output was produced. Therefore no candidate in original names was available for acceptance verification.

A subsequent unchanged verifier run on the raw compiler output was retained strictly as a **non-acceptance diagnostic**. That input still contains temporary namespace types; it reported selected 1, matched 0, mismatched 1, unresolved 0, original-missing 0, and exit 1. It is not a restored-candidate strict result and does not establish an outcome about the recovered class under original names.

| Stage | Exit | Result |
| --- | ---: | --- |
| Trial 01–04 and 06 compiler attempts | 1 each | 0 emitted classes each |
| Trial 05 wrapper | — | Stopped before compiler launch; retained wrapper evidence |
| Trial 07 javac | 0 | Complete one-class raw closure emitted |
| Trial 07 namespace restore | 2 | Rejected by canonical identity guard; no restored classes |
| Trial 07 raw-namespace verifier diagnostic | 1 | 0 match / 1 mismatch; diagnostic-only, temporary names remain |

Prior failed-attempt evidence is preserved. The whole-JAR compile and current trial-03 invocation were not repeated unchanged. No class was accepted; `accepted-classes.json` is empty and `result.json` reports zero additions. Strict verification of a restored candidate remains blocked pending a reversible mapping that passes the existing identity guard.

## Evidence and scope limits

- `evidence/` retains source/dependency snapshots, namespace configurations, commands and outputs, all compiler diagnostics, failed attempts, the full raw-namespace diagnostic report, and the unchanged strict-verifier empty-scope run.
- `protected-hashes.json` pins the original JAR, verifier, reservation snapshot, selected source, namespace tool and final trial-07 compiler inputs.
- `terminal-inventory.json` lists the one raw emitted class, no restored or accepted classes, and all recorded attempt outcomes.
- No shared tool was edited, no target/client/native class was loaded or executed, no download was performed, and no Git operation was performed. Changes remain uncommitted and unpushed for coordinator review.
- A peer retry script was opened during initial inspection; no peer artifact influenced source selection or compilation.
- This proposal adds **zero** classes. It does not change the admitted baseline or establish whole-client readiness.
