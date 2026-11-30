# Render/resource extensions v11 retry

**Sealed proposal: 1 ordinary class from 1 complete source unit; 0 adapted classes.** The known baseline remains **622** identities: 303 ordinary and 319 adapted. Whole-client readiness remains unknown. The candidate is pending independent coordinator review; global totals were not changed.

## Selection and reservation

The authoritative v11 reservation snapshot was verified before selection:

- `decompiled/roundtrip-candidates/cycle-v11-coordination/reserved-inputs.json`
- SHA-256: 546ffb162d46a0ebc34923ecadccbd43c76afbc7f8557c95ecb7492db69c98fc
- 622 admitted entries, 43 unadmitted v10 proposal entries, and 517 reserved owner roots, including nested classes

The selected owner and its direct declaration dependency have no exact admitted/proposal identity or reserved-root hit. No active v11 peer tree was inspected. The prior `render-resource-extensions-v11` output remains separate and was not used as candidate output.

Selected owner: `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`

Role: shader uniform bridge. Raw and candidate source SHA-256: `d6e37667c004a662caffc5853e57258e739ba0038e73c0060f2907e396b21523`. The source is copied byte-for-byte from the raw CFR output; no source edits were made.

## Official roundtrip and strict verification

The unchanged `OriginalRoundtrip.java` process used JDK 17.0.19, `--release 17`, `-proc:none`, `-implicit:none`, UTF-8, empty sourcepath, the original JAR classpath, and lookup hiding for the selected implementation. Its target compiler exited **0** and emitted exactly one class with no nested closure. The unchanged verifier source pin is `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`, policy `resolved-class-structure-v1`.

Strict result: **1 MATCH / 0 MISMATCH / 0 UNRESOLVED / 0 ORIGINAL_MISSING**, verifier exit **0**. The original class SHA-256 is `0874b148522613440307c7cfce136164ac69be93008dac502c210054a0bbda02`; the emitted accepted class SHA-256 is `b6ebc0ecb7d904486892f6ecd1bbb594df990b26bb7575848b5f04639c83ca75`. The complete original roundtrip output, compiler arguments, worker/verifier classes, logs, report and full strict JSON are retained in `evidence/original-roundtrip/run/`.

No namespace restoration, member-name transformation, frame transformation, byte grafting, metadata removal or flag patching was used. The output is ordinary, not adapted. The accepted complete-scope archive and full build snapshot include member SHA-256 readback records.

## Evidence and limitations

Direct imported declaration suppliers, original-member hashes, ordered classpath, selected-class lookup exclusion, source/compiler hashes, command receipts, raw emissions and archives are machine-readable under `evidence/`. The supplied original JAR SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

This is a structural recovery proposal only. It does not establish original source text/comments, runtime behavior, transitive runtime closure, Fabric linkage, JVM verification, native/GL behavior, pixel parity or whole-client readiness. Hashes and pins recorded after first read/use do not prove historical protection timing. No Git, download, delegation, target/client/native execution, active-peer inspection or shared-tool edit occurred.

`inventory.json` is written last and covers the complete candidate tree, uniquely scoped scratch tree and matching document, excluding only itself.
