# Task09: native LIGHTING settings owner recovery attempt

**Status: BLOCKED_NATIVE_LIGHTING_SETTINGS_OWNER. No new recovery or equivalence proof.** Two original identities were selected; neither is in admissions-016's 663-identity union. Both target compiler attempts failed and emitted **zero classes**. Both unchanged strict comparator runs rejected the empty selection (exit 1). Nothing was admitted.

## Scope and original identities

This bounded attempt owns only `decompiled/agent45-wave2/09-lighting-recovery/` and `fabric-mod/build/agent45-wave2/09-lighting-recovery/attempt-01/`. It selected the native LIGHTING settings/lifecycle owner and its complete anonymous confirmation subclass closure. Generic renderer and shader providers remain dependencies, outside this recovery. The source still contains its existing calls to those providers.

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

- `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HHIICHROIRHHCIRCIIOCOOHICCRIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1.class`
  SHA-256 `4f4c809c364a5d82d5e7446366d71785230e1c23db7aad978151ca0cb7781892`; 1848 bytes; major 61; 2 methods.
- `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HHIICHROIRHHCIRCIIOCOOHICCRIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`
  SHA-256 `cf0f1639eec069c0eb55d8454e844314c89afb63f71207e56a833cd173cba431`; 17174 bytes; major 61; 20 methods.

The original owner has four fields and 20 methods, including 12 ACC_SYNTHETIC implementations; its anonymous helper has one synthetic captured-outer field and two methods. Original-name sources were forked from both raw and readable CFR navigation trees. The compiler source SHA-256 is `f829d2d94803a13b202507ff58ff40ac1b6677ea791631294548e492516e5009`; no candidate wording or method-body changes were made. It remains a navigation-source candidate, not a recovered compiled source unit. The archive closure, descriptors, attribute hashes and byte counts are in `attempt-01/evidence/original-closure.json`.

## Measurements and exact emissions

| Measurement | Exit | Target classes emitted / selected | Meaning |
| --- | ---: | ---: | --- |
| JDK 8 javac 1.8.0_492 | 1 | 0 emitted | Initial compiler unsuitable for classfile major 61; also reports package clash. |
| Unchanged strict, direct JDK 8 output | 1 | 0 selected | Rejected: no recompiled .class entries selected. |
| JDK 21 javac 21.0.11, --release 17 | 1 | 0 emitted | Nine namespace, attribution and dependency errors. |
| Unchanged strict, direct Java 17 output | 1 | 0 selected | Rejected: no recompiled .class entries selected. |

**Precise emitted target class list: [] for both attempts.** The verifier's own compiler emissions are listed separately, with hashes, under `result.json:evidence.toolEmissions` and the complete file inventory; they are not target recoveries. Both strict reports retain all 17,432 original-only entry names, zero matches, zero selected mismatches and the explicit empty-selection error. Zero mismatches here is not a passing scope.

Exact compiler inputs/options and every native child argv, cwd, start/end time, numeric exit and stdout/stderr file are in `attempt-01/evidence/invocations.json` and the individual `*.command.json` / logs. Both javacs used -proc:none -implicit:none -g:none -encoding UTF-8, a separate empty sourcepath and the original JAR as the only classpath input. The corrected compiler also used --release 17. The source was not implicitly supplemented. The unchanged verifier source is hash-pinned, explicitly compiled once under JDK 21 --release 17, then run twice only against the two isolated output directories.

## Precise blockers and source fidelity limits

The version-correct diagnostics are in `attempt-01/evidence/javac-direct21.stderr.log`:

- Source line 4: the native module-category class has the same name as the package prefix; event/builder/other module paths at lines 10, 104 and 89 subsequently fail resolution.
- Lines 52 and 80: classfiles for `io.netty.buffer.ByteBuf` and `com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` are missing from this classpath.
- Lines 14 and 104: abstract RRHOIIORCCIIIOHRICCCOIRCCORIII() and a generic return conflict remain unresolved. It is not established whether these persist after namespace/dependency repair. No guessed implementations were added.
- The original anonymous captured field is named IHHORHOOCCOOIOOHRCHIHCOIHHIOOH, with ACC_FINAL|ACC_SYNTHETIC, rather than an identity certified by CFR's enclosing-instance syntax. Twelve original synthetic implementation names/flags are likewise explicit bytecode requirements. No generated-name mismatch is claimed without actual emission.

The reusable existing `decompiled/roundtrip-candidates/compiler-namespace-view/README.md` and unchanged CompilationNamespaceView source were inspected. No namespace transform or inverse restore was run, and no new shader/renderer provider or dependency stub was built. The JDK 8 hypothesis is retained as a failed attempt; it is not evidence against Java 17 compilability.

## Original-Code boundaries recorded

`attempt-01/evidence/bytecode-boundaries.json` carries full owner names, descriptors, offsets and navigation-source line ranges. The saved full javap evidence confirms:

- Constructor ()V operands at offsets 10-62: fullBright=true; brightnessBoost Float arguments 1,1,10; fullBrightToggle KEY_NONE,true. These do not prove downstream range interpretation or persistence.
- The settings-builder method binds two sections and four listeners at offsets 4-77; the keybind Runnable's original synthetic implementation negates fullBright, invokes its setter at 25, and applies gamma at 29.
- The original private synthetic confirmation consumer CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ZLjava/lang/Boolean;)V sets the handled flag at 2 before reading the response at 6; rejection invokes setEnabled(false) at 23; normal acceptance reaches the apply helper at 64; its normal continuation displays null at 71.
- The anonymous helper's close()V calls superclass close at 1, checks the handled flag at 8/11, conditionally disables at 28, then resets the flag at 38 on the normal path. There is no finally/exception handler protecting that reset. This resolves a bounded original close/callback-flag relationship, not runtime dispatch or exception behavior of providers.

Prior guides described gamma and confirmation behavior in source terms. This attempt adds pinned original-class closure and exact Code offsets for the selected settings and confirmation helper, while leaving previous-gamma ownership, second-override restoration, world-transition ordering and activation unproved. The original source remains unchanged.

## Provenance, failures and preservation

Two admission-screen driver failures preceded the compiler measurements: 674 overinclusive referenced names, then 644 names after two manifest schemas were initially omitted. The final screen follows explicit admission predecessor/baseline/contribution records, checks available reference hashes, reads only declared accepted class rows, and reconstructs exactly 663 identities with zero selected overlap. Both initial driver sources and the precise diagnostics/exits are retained. Those two failure stderr records are transcript-derived, not independent raw-stream captures. No target compiler or comparator ran during either failed screen.

`attempt-01/evidence/input-pins.json` records original JAR, compiler launchers, verifier source and orientation inputs. `preservation.json` rehashes every listed protected input, admission-manifest input and source after measurement; all listed hashes are unchanged. Pins follow initial orientation reads, so no retrospective pre-read guarantee is claimed. This is not a whole-workspace change audit.

All created files are enumerated with SHA-256 and sizes in `inventory.json`, including the permitted isolated build outputs. The inventory excludes only itself. Root `REPORT.md` and `result.json` are the handoff. Commands actually run, native commands and compiler diagnostics are retained in the result/evidence; no existing successful native call was replayed. No nested agent, network, Git mutation, client, recovered target class, native library or service was launched. No Fabric behavior, shared tool, admission, sealed candidate or other worker tree was changed.

## Next action and proof limit

Supply hash-pinned repository-local dependency inputs for the two missing types; use the existing CompilationNamespaceView tooling in a new owned attempt to resolve only demonstrated class/package collisions with an auditable inverse identity map. Re-evaluate inherited contracts, preserve original synthetic names/flags and the complete owner+$1 closure, then compile and rerun the unchanged full emitted-scope strict comparator. Do not reconstruct generic shader or renderer providers assigned to task37.

No source-text identity, JVM verification/linkage, runtime parity, standalone build or whole-client readiness is established. **Recovered identities: 0; strict matches: 0; admissions: 0. Whole-client readiness: UNKNOWN.**
