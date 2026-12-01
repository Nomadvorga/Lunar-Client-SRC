# Task 13 — Identifier and resource-handle recovery

## Result

**One new complete singleton source owner passes fresh strict structural comparison as ordinary, unmodified compiler output.** The direct Identifier bridge was also inspected and compiled, but remains dependency/namespace blocked. No shared admission or source was edited.

Recovered owner, preserving its original binary identity:

```text
com/moonsworth/lunar/client/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO
```

This enum owns the `HATS` and `BODYWEAR` cosmetic-index resource handles. It has four fields, six methods, and no nested class entries. It is neither a font owner nor a native texture renderer. The selected source was copied byte for byte from raw CFR navigation output; no bodies, identifiers, annotations, or descriptors were changed. The second candidate is the Identifier bridge named in `RESOURCE-LOADING.md`; it is not counted as recovered.

## Admission selection

Read the wave instructions, main deobfuscation guide, and `RESOURCE-LOADING.md`. Reconstructed the admitted set from the pinned 502-entry v8 class index, all contributions in v9 `admissions-008.json`, and the sixteen v10 contributions through `admissions-016.json`. The reconstructed set contains **663 unique identities** with no duplicates. Contribution hashes were checked where the admission records supply them. Both the chosen cosmetic-handle owner and the direct Identifier bridge are absent. The already admitted resource-stream bridge was rejected as a recovery target.

`evidence/selection.json` retains 44 manifest pins, the exact admission snapshot, original JAR class count of 17,432, membership checks, and the bounded source-selection results. This selection check is not a rerun or independent re-audit of historical recovery measurements.

## Source, original, and emitted bytes

| Item | SHA-256 |
| --- | --- |
| Original `lunar-original.jar` (58,984,756 bytes) | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Selected raw source and identical source fork | `f7d193a851d4e667fae7f8a32eb09870bdbc955a765c4e4bc94ac985a53ef4aa` |
| Original selected class (2,663 bytes, major 61) | `1591a454bef197e60a117ccbec3afabff335f9ed362848d0b2701082ec3537fe` |
| Passing raw JDK 17 class (2,557 bytes) | `e70141bb0f5ee850fa53066baed41eef53ebbf2aaeb019556fc459a02d54dc4a` |

The original SHA-256 written at `RESOURCE-LOADING.md:4` differs from the actual archive digest. This task uses the measured archive hash above, also stated by the main README and all fresh compiler/verifier receipts.

Source fork:

```text
sources/com/moonsworth/lunar/client/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java
```

Durable raw compiler bytes: `evidence/cosmetic-resource-handles-jdk17.class`. Its original archive entry and full owner-relative identity are recorded in `evidence/identities.json`; the build output retains the original directory hierarchy.

The original and emitted owner closures each contain exactly the selected `.class` entry, with no `$` nested members. Every field and method identity, including enum-generated members, is listed with its full descriptor in `evidence/identities.json` and `result.json`. Both original and candidate `javap -v -p -c -s` output are retained.

## Actual compiler and strict checks

Used the repository's existing `OriginalRoundtrip.java`, `OriginalSourceCompiler.java`, and `RecoveredClassVerifier.java` without editing them. The verifier source used here hashes to `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`; this is the current repository tool, not a claim to have replayed the historical admission oracle bytes. Its policy is `resolved-class-structure-v1`.

| Attempt | Compiler | Compile exit | Strict result |
| --- | --- | --- | --- |
| Direct Identifier bridge 01 | javac 21.0.11 | 1; zero emissions | Not run: compile failed |
| Cosmetic resource handles 01 | javac 21.0.11 | 0; one emission | 0 MATCH / 1 MISMATCH / 0 UNRESOLVED; verifier exit 1 |
| Cosmetic resource handles 02 | javac 17.0.19 | 0; one emission | **1 MATCH / 0 MISMATCH / 0 UNRESOLVED; verifier exit 0** |

The failed JDK 21 comparison is retained. Its only two differing structural facts are extra `MethodParameters` attributes on `<init>(Ljava/lang/String;I)V` and `valueOf(Ljava/lang/String;)L<original-owner>;`. Compiling the identical source with the locally available JDK 17 resolves both differences. No attribute stripping, namespace adapter, frame rewriting, or other class transformation was used for the passing owner.

All target compiles use `-proc:none -implicit:none -encoding UTF-8 -g:none --release 17`, an empty source path, an explicit single source file, and a separate class output directory. The original selected identity is explicitly hidden from the compiler's classpath lookup; the worker receipt confirms that the exclusion was observed. The selected source cannot silently be satisfied by its original class.

The cosmetic-handle classpath consists only of `lunar-original.jar` and the existing genuine `decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar` (hash `14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998`). Lombok annotation processing is disabled. The original Identifier bridge remains an external compile-time dependency, not newly recovered support source.

`evidence/attempts/` retains the complete native reports, diagnostics, compiler argv files, and strict JSON reports for all three attempts. The ignored build tree additionally retains compiler-worker/verifier classes and actual emitted classes. `evidence/compiler-environment.json` pins the JDK 17 and 21 launchers, module images, release metadata, and `ct.sym`. The finalizer rechecked source equality, input hashes, emission closure, selected-class exclusion, diagnostic counters, strict row hashes, and the saved candidate bytes.

## Original bytecode resource evidence

For the recovered owner, `<init>(Ljava/lang/String;I)V` loads `lunar` at bytecode offset 7, obtains `name()` at 10, loads `Locale.ROOT` at 13, lowercases at 16, applies the `cosmetics/indexes/\u0001.json` concat recipe at 19, calls the original Identifier `create(String,String)` factory at 24, and writes `location` at 27. `getLocation()` reads that field at offset 1 and returns at 4. Source evidence is the copied file at lines 17–24; original bytecode evidence is `evidence/cosmetic-resource-handles-javap.txt:148-185` and the bootstrap recipe at lines 232–235.

The two statically derived names are `lunar:cosmetics/indexes/hats.json` and `lunar:cosmetics/indexes/bodywear.json`. They are constructed identifiers only. This task did not check their bundled-file presence or prove a successful load, consumer activation, or runtime result. No dynamic texture registration name was treated as a bundled path, and no target enum initializer or factory was executed.

## Direct Identifier bridge blockers

Original owner:

```text
com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHHIHHHCCHIORIOORIHOICHOORCOOR
```

Its original class is a singleton closure, major 61, 3,668 bytes, SHA-256 `07fd1ed1f208387b7dd282c30ab35507dc6a767e645aaf053baaabe09b244e55`. Its untouched source fork hashes to `9d7c3b5aaf24b35f2043d6bf66458b5a1ce66fe3502e451eba19a0ef3dbd4180`.

The real isolated compile produced four diagnostics and zero target classes:

1. The annotation class `.../COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO` shares its name with the package containing `.../ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`. Javac resolves the import through the annotation type and fails to find the exception; the construction also resolves to an abstract type. Original `create(String,String)` bytecode explicitly constructs the slash-separated exception at offset 0.
2. `org/apache/commons/lang3/StringUtils` is absent from the original JAR, and no genuine commons-lang JAR was found by the repository filename search. Original method `ICIRCOCOCIOCCCOHHIHHOIRHICRCHC(Ljava/lang/String;)Z` calls `StringUtils.isEmpty(Ljava/lang/CharSequence;)Z` at offset 10. The compile reports both the missing package and unresolved use.

See the full saved `identifier-bridge-attempt01/compile.log` and `evidence/identifier-bridge-javap.txt`. No source stub, guessed method body, removed annotation, or weakened comparator was used. The next bridge attempt needs a genuine local commons-lang3 dependency and the existing candidate-only namespace workflow with exact inverse restoration, followed by a full unchanged-oracle comparison. No bridge recovery is claimed.

## Commands and owned outputs

Executed from `D:/projects/Lunar-client-crack`:

```powershell
node decompiled/agent45-wave2/13-identifier-recovery/inspect.cjs
node decompiled/agent45-wave2/13-identifier-recovery/prepare.cjs
node decompiled/agent45-wave2/13-identifier-recovery/run.cjs identifier-bridge
node decompiled/agent45-wave2/13-identifier-recovery/run.cjs cosmetic-resource-handles
node decompiled/agent45-wave2/13-identifier-recovery/run.cjs cosmetic-resource-handles 02
node decompiled/agent45-wave2/13-identifier-recovery/finalize.cjs
node decompiled/agent45-wave2/13-identifier-recovery/seal.cjs
```

The scripts retain exact native argv, compiler options, paths, hashes, and exits. `prepare.cjs` statically lists the original JAR, extracts only the two selected original class entries, and invokes `javap`. An initial absolute-path `javap` form returned `class not found`; `evidence/identifier-bridge-javap-path-failed.txt` preserves that diagnostic. Classpath plus exact binary name then succeeded. A Python availability probe also failed; no Python dependency was installed. Read-only orientation/summary commands were also used. The first two driver invocations used the initial `run.cjs` revision; later runner changes only add a distinct attempt number and JDK 17 compiler choice, with native invocation receipts preserved separately. The initial driver revision was reconstructed from its authored patch after the runs into `evidence/scripts/run-attempt01.cjs`; its SHA-256 equals the recorded pre-run hash. The JDK 17 driver revision is also preserved in that directory. This preservation does not assert earlier archive timing.

All additions are confined to these owned roots:

```text
decompiled/agent45-wave2/13-identifier-recovery/
fabric-mod/build/agent45-wave2/13-identifier-recovery/
```

The exact file/hash inventory is `inventory.json`. Principal durable additions are this report, `result.json`, the copied source files and manifests, the five workflow scripts, original/candidate bytecode evidence, manifests/hashes, compiler environment pins, and the three complete saved attempt reports. The inventory also enumerates each individual build artifact. Nothing was committed or admitted.

## Qualifications and next action

There is new proof: one fresh original-name, complete-owner source compile and strict structural match using raw compiler bytes. Those bytes are not byte-identical to the original class. Structural matching under the saved policy is not proof of original source text, runtime equivalence, JVM type-flow verification, resource existence, a standalone client build, or whole-client readiness. The verifier's ignored debug/encoding facts and full limitations remain in the strict reports.

No network, nested agents, target/client/native execution, dependency installation, shared output regeneration, shared edits, or tracking/admission changes occurred. The original JAR and navigation sources were not modified. The ordinary candidate is ready for independent review before any coordinator admission; the direct Identifier bridge remains blocked as stated above.
