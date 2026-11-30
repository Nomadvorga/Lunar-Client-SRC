# w22 recovery result

**Status: PARTIAL_SUCCESS — one structural match, one unresolved owner.** Work was limited to the w22 shard; both identities were claimed before compilation. The JAR and verifier source matched their supplied pins.

## Accepted identity

`com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/RHRIIIOICIOOICOHOIHHIIRORHORIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` compiled from the byte-exact raw-source copy and passed the unchanged strict verifier: selected 1, matched 1, mismatched 0, unresolved 0, original-missing 0. The complete emitted owner closure contains exactly this one class. Full reports, compiler args, inputs and logs are retained under `evidence/trials/03-bridge-size/`.

## Unresolved owner

`com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` did not compile. The initial attempt records a genuine package/class clash and unresolved return type. A follow-up used the existing compiler's observed lookup exclusion but still failed because the authentic return-type interface source was outside the selected owner set. No stubs or guessed dependencies were introduced. Exact invocation, helper exit, complete input hashes and logs are retained in trial evidence.

The first attempt's exact manifest bytes were reconstructed from the saved report hash and rehashed to the same value; the explicit-exclusion manifest is also preserved. Reports and outputs remain separated by attempt.

No target code was loaded or executed, no downloads were performed, and no shared tools or verifier policy were changed. Structural match is not behavioral equivalence, source-text identity or whole-client parity.
