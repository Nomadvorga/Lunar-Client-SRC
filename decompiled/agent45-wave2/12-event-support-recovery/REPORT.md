# Task 12 — native event support recovery

**One newly verified ordinary candidate identity, one complete source-owner closure.** Fresh isolated javac and the unchanged strict verifier both exited 0. The full emitted scope is **1 MATCH, 0 MISMATCH, 0 UNRESOLVED, 0 missing originals**. This is a candidate for coordinator review, not an admission or runtime-delivery claim.

## Identity and accounting

```text
com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
```

- Current admitted baseline was reconstructed from the v8 class index, all v9 admitted contribution manifests and v10 admissions 001–016: **331 ordinary + 332 adapted = 663 distinct identities**. Referenced hashes, totals and duplicate checks pass; the normalized list is in `evidence/current-admitted-identities.json`.
- The full original closure is exactly one class; there are no `owner$...` nested identities. Its original identity, descriptors and member names are preserved.
- New candidates: **1 ordinary, 0 adapted, 1 distinct identity, 1 complete source unit**. Candidate overlap with the current admission set: **0**. The three lookup suppliers are not counted.
- All **11** already admitted `events-payload-v10` identities remain in the 663 baseline and are not recounted. No existing candidate/admission was edited. Newly admitted by this task: **0**; current admitted total remains **663**. A separate successful admission would produce a proposed total of **664**.
- The v11 reservation snapshot has no direct owner or class reservation for this candidate. That snapshot's older 622 baseline is not used as today's admission count.

## Why this owner is an event payload

The existing native event registration index `fabric-mod/docs/generated/event-registration-flow/registration-sites.csv` has two exact class-literal bindings for this owner. Both retain `PROVEN_STATIC_ARGUMENT_BINDING`, `EXACT_LAMBDA_PRODUCER` and `EXACT_PHYSICAL_DECLARATION`. Full untruncated records are copied to `evidence/selection.json`:

- The native module callback registration invokes `handle(Ljava/lang/Class;Ljava/util/function/Consumer;)V` at constructor bytecode offset **404**, with callback producer offset **399**.
- The dynamic resource callback registration invokes the same descriptor at constructor bytecode offset **51**, with callback producer offset **46**.

All runtime evidence flags remain false. These rows select an actual native event payload, not an arbitrary data holder. Its descriptive block-break/progress label is an alias; no original unobfuscated class name is asserted.

The older event inventory had excluded this source under `SOURCE_PACKAGE_COLLISION_PARENT_EXCLUDED`. This task did not reuse the earlier channel-payload retry or its StackMap mismatch. It selected a distinct one-class event with an independent fresh compiler/verifier run.

## Bounded recovery and original bytecode

The readable navigation source is copied byte-for-byte to `sources/com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java`. **No source edits, renamed identities, invented bodies, frame adapters or target bytecode transformations were needed.** The repair is compiler-input isolation: use a class-only dependency directory with the three exact original classfiles for the event superclass, position parameter interface and its interface parent. Unrelated package-parent classes that trigger Java name lookup collisions, and the target class itself, are absent from the compiler classpath. Each supplier's original hash and materialized hash are recorded in `evidence/selection.json` and `result.json`.

Fresh static `javap -v -p -c -s` on the original JAR confirms major version **61**, three private final fields and four methods (`evidence/original-javap-stdout.log`):

- `<init>(ILcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;I)V`: superclass constructor call at **1**, field stores at **6**, **11**, **16**, and return at **19**. Source constructor lines **19–24** retain that order.
- `RICIOCCIHHCOCCHHIOIHICHOIORIOC()I`: field load at **1**, integer return at **4**; source lines **27–29**.
- `CCRHHHHRHRHCIHHHCIHCCIROOOOIIO()Lcom/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;`: field load at **1**, reference return at **4**; source lines **32–34**.
- `getProgress()I`: field load at **1**, integer return at **4**; source lines **37–39**.

All four methods retain `lombok.Generated` declaration annotations. The original method code and structural metadata are compared by the unchanged strict verifier, rather than inferred from parsing alone.

## Exact fresh measurements

| Measurement | Result |
| --- | --- |
| Target compiler | Eclipse Temurin javac 21.0.11, one invocation, exit 0 |
| Target release | `--release 17`, matching original major 61 |
| Source units / emitted classes | 1 / 1 |
| Lookup suppliers | 3 exact original JAR classfiles, no generated API stubs |
| External repository dependency | `decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar` |
| Strict verifier | `resolved-class-structure-v1`, one invocation, exit 0 |
| Full strict scope | 1 selected, 1 MATCH, 0 MISMATCH, 0 UNRESOLVED, 0 original missing |
| Original-only classes | 17,431, not verified by this subset |
| Byte-identical classes | 0 |
| Source/bytecode adapters | 0 / 0 |
| Target execution, network, nested agents | 0 / 0 / 0 |

The complete compiler arguments are in `decompiled/agent45-wave2/12-event-support-recovery/evidence/h1-compile-result.json`: `-J-Xmx512m --release 17 -proc:none -implicit:none -g:none -encoding UTF-8`, an empty source path, the three-class supplier directory plus the repository Lombok JAR, and exactly one explicit source input. Both compiler diagnostic logs are retained. The original JAR is never a compiler classpath entry.

Hashes:

- Original JAR: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Original candidate class (1,216 bytes): `469c1f3afe3267e07941931923e74f8b7af48edb3b99e45dea49f2b0f390415e`.
- Navigation/compiler source (unchanged): `3df22477b9955e989f8f5f8d15c66b0c0aa9255ce17194ce5bf714c9929fdb4f`.
- Raw emitted candidate (1150 bytes): `8057ae0ec1cc3087b743b3167e44758984e90d98eff2b3c2bd701a5570e53495`.
- Unchanged verifier source: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.

## Commands and evidence

Commands actually run for the successful measurement are preserved with executable, complete argument array, cwd, UTC timestamps, native exit, stdout and stderr in `evidence/commands.json` and the individual `*-command.json` / `*-result.json` files:

1. JDK 21 `java -version` and `javac -version`.
2. JDK 21 `javap -v -p -c -s -classpath lunar-original.jar <exact-owner>`.
3. JDK 21 isolated `javac` invocation described above.
4. JDK 21 `javap -v -p -c -s` of the fresh raw class.
5. JDK 21 source-launch of the unchanged `fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java --original lunar-original.jar --recompiled <owned-h1-raw> --output <owned-report>`.

The orchestrator command was `node decompiled/agent45-wave2/12-event-support-recovery/recover.cjs`. Preparation also ran `inspect.cjs` three times: two early schema-assumption failures (before target compilation), followed by a selection inventory with the correct 663 union but provisional incomplete pipeline labels (313 ordinary/240 adapted). Those labels were normalized and exact 331 ordinary/332 adapted assertions added before the successful recovery invocation independently rebuilt the baseline and ran javac. These preparatory issues are recorded in `result.json`; neither failure is hidden as a compiler failure. Repository-only read/search tools and initial `git status --short` were used for orientation. No Git mutation was run.

Key evidence:

- `evidence/input-pins.json`: consumed repository inputs and hashes, recorded before target compilation.
- `evidence/current-admitted-identities.json`: complete 663-identity deduplication/accounting.
- `evidence/event-selection-audit.json`: old native-event inventory joined with the current admitted set.
- `evidence/selection.json`: exact owner/closure, native registration rows, source hash and original supplier lineage.
- `evidence/h1-emitted.json`: fresh emitted identities and full closure equality.
- `evidence/h1-raw-strict-full.json`: unabridged strict report.
- `evidence/toolchain-pins.json`: actual version output and tool executable hashes.
- `evidence/validation.json`: input hashes rechecked unchanged and result/closure reconciled.
- `accepted-classes.json`: one qualified candidate identity, explicitly pending coordinator admission.
- `inventory.json`: exact generated file list/hashes across the two owned paths, excluding only itself.

Packaging/validation commands: `node decompiled/agent45-wave2/12-event-support-recovery/finalize.cjs` and the read-only `node decompiled/agent45-wave2/12-event-support-recovery/audit.cjs`. The audit checks output-inventory completeness/hashes, consumed-input stability, exact emitted closure, compiler lineage, source byte preservation, the full strict result and current-baseline non-overlap. These packaging commands do not repeat javac or the strict verifier.

## Changed files and limits

All new files are under `decompiled/agent45-wave2/12-event-support-recovery/` and `fabric-mod/build/agent45-wave2/12-event-support-recovery/`; `inventory.json` enumerates the exact paths. Existing dirty work, sealed candidates, admissions, shared sources and generated indexes are untouched. Original supplier classes and original evidence are clearly separated from raw compiler output. No private profiles or credentials were accessed.

The verifier compares strict resolved structure, with its documented debug/pool/order normalizations. A structural MATCH is not byte identity, original-source identity, JVM type-flow verification, runtime behavior, event registration/activation/delivery, standalone client buildability or whole-client readiness. Whole-client readiness remains **UNKNOWN**.

**Next action:** independently review this one-class raw compiler lineage for a separate coordinator admission. No remaining blocker was found for this bounded closure; do not update the admission ledger based solely on this worker's report.
