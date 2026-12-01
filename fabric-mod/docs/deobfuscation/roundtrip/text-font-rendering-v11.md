# Text/font rendering v11 recovery — zero result

**ZERO RESULT: 0 new ordinary classes, 0 adapted classes, 0 complete accepted source units.**

Assignment date: 2026-11-30. This scope examined one new font/text-layout/glyph-rendering source unit. Render-resource, render-math, HUD, and accepted or reserved v9/v10 owners were excluded. The current admissions reference was v10 admission 008 with 622 admitted identities; the selected closure was disjoint from the recorded admission and reservation sets at preflight.

## Selection and expected closure

Selected CFR source: `decompiled/roundtrip-candidates/text-font-rendering-v11/sources/com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java` (SHA-256 `d3487f03c894181f785812f19736023f81ffff046881348741098338f608fe2a`, 34877 bytes). Its expected complete emitted closure was three original entries:

- `com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` — original 25498 bytes, SHA-256 `20714de99640df1eb4e0bb4ac01fe63f27fdb8f8cc2af74c8713262209f5e59e`
- `com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` — original 2329 bytes, SHA-256 `2df4c050de3bc9b9043efe32a7dab29953868667b03850917ab0254cdc2af415`
- `com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` — original 3507 bytes, SHA-256 `9372de34b09db42f5db66d37908be3c79c60c7036d0f33586f118bd131e1cc14`

The source is a byte-identical candidate copy of the recorded raw CFR source. No adapted source, source repair, stub, graft, target implementation, or generated class was accepted.

## Official unchanged roundtrip

The official manifest `decompiled/roundtrip-candidates/text-font-rendering-v11/original-roundtrip.json` was run with the existing `OriginalRoundtrip.java` runner, existing `OriginalSourceCompiler.java` lookup-only worker, JDK 17 javac, original JAR, and unchanged `RecoveredClassVerifier.java`. The invocation used the explicit three-class class/package collision exclusions already recorded in the manifest.

| Stage | Exit/status | Result |
| --- | ---: | --- |
| javac version | 0 | `javac 17.0.19` |
| target compilation | 1 | `COMPILE_FAILED` |
| generated class entries | — | 0 |
| strict verifier | not invoked | compilation failed before comparison |

The complete report, compiler arguments, worker artifacts, and compiler diagnostics are preserved under `evidence/official-roundtrip/`. Diagnostics show a package/class name collision, unresolved referenced bridge/resource types in the bounded classpath, and non-compilable CFR output involving duplicate nested names and malformed or undeclared locals. These are source/dependency boundaries, not reasons to weaken checks.

Because compilation failed, no class reached the unchanged strict verifier and no class can be described as structurally matched. The result is zero rather than a partial or individual-class promotion.

## Evidence and controls

- Original archive SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Candidate source, manifest, runner, compiler worker, verifier, coordination, admission, reservation, and index inputs are hash-recorded in `protected-hashes.json`.
- The full official failed run is copied into the owned evidence tree; its report records `COMPILE_FAILED`, compile exit 1, zero generated entries, no strict verification exit, no classfile rewriting, and no target class loading or execution.
- No downloads, Git commands, target/client execution, runtime tests, bytecode rewriting, source grafting, stubs, weakened checks, shared-tool edits, or peer-tree inspection were used.

## Terminal totals

| Metric | Count |
| --- | ---: |
| New ordinary classes | 0 |
| New adapted classes | 0 |
| Total additions | 0 |
| Complete accepted source units | 0 |
| Source units attempted | 1 |
| Expected closure entries | 3 |
| Generated closure entries | 0 |

The machine-readable result is `RESULT.json`; the empty admission set is `accepted-classes.json`. The terminal inventory SHA-256 is delivered separately in the handoff to avoid a circular self-hash.
