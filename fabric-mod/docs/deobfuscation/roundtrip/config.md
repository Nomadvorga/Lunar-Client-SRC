# Config original-name roundtrip candidates

The unchanged final `config` manifest compiles **ConfiguredModuleManager** with actual **javac 17.0.19** and generates one original-name class. The unchanged `OriginalRoundtrip` coordinator, launched with **JDK 21.0.11**, returns `VERIFICATION_FAILED`: the unchanged `RecoveredClassVerifier` reports **MISMATCH**. This is a source-compilation recovery result, not proof of original bytecode or runtime parity.

The original manager and **JsonConfigStoreContract** class headers both have major version 61, so the manifest uses Java **17**, rather than the initial release-8 example. The latest run uses `C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe` to launch the coordinator and `C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe` as its concrete compiler. The coordinator records `javac 17.0.19`, uses `--release 17`, `-J-Xmx768m`, `-proc:none`, `-implicit:none`, `-encoding UTF-8`, `-g:none`, and an explicitly empty sourcepath. It ran once in the new output directory `actual-jdk17-coordinator/`; no Gradle build was used.

The prior direct Temurin **JDK 25.0.4** `--release 17` attempt remains historical evidence. Its commands, class hash, errors, and strict result have not been overwritten. The coordinator's explicit encoding/debug flags also differ from that earlier invocation, so the new class-file hash is not attributed solely to compiler version.

## Files

- Manifest: `fabric-mod/tools/deobfuscation/roundtrip-batches/config.json`.
- Hashes, exact commands, results, repairs, and limitations: `decompiled/roundtrip-candidates/config/evidence/evidence.json`.
- Latest actual-JDK17 coordinator command, compiler argument-file content, actual versions, provenance/hashes, comparison with JDK25, diagnostics, selected strict results, and all retained differences: `decompiled/roundtrip-candidates/config/evidence/actual-jdk17-comparison.json` (omits the large original-only entry list).
- Historical JDK25 selected verifier results: `decompiled/roundtrip-candidates/config/evidence/selected-verification.json`.
- Historical JDK25 compiler command records and real diagnostics: `decompiled/roundtrip-candidates/config/evidence/compiler-checks.json`.
- Manager source: `decompiled/roundtrip-candidates/config/sources/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.
- Contract source: `decompiled/roundtrip-candidates/config/sources/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java`.
- All compiler, bytecode-inspection, and verifier artifacts: `fabric-mod/build/deobfuscation/roundtrip-agent-config/`.

## Source provenance and repair

Both sources retain their original package, class, and member names and originate from `decompiled/render-complete/raw/`. Neither raw source was modified. The manager has one substantive decompiler repair: the first loop variable in `IOHICCCIICRHRCRRRHROIHCOCIOICI()Z` is declared as the module contract `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` instead of `Object`.

The original method's bytecode performs `checkcast` to that contract at offset **25**, then invokes its lifecycle-metadata setter at offset **36**. This is direct evidence for the repaired type; `Object` cannot call that member. The full original disassembly is `manager.original.javap.txt` in the artifact root. Other manager changes are its provenance comment and omission of two redundant same-package imports. The contract changes only its provenance comment.

No defaults, migrations, stub dependencies, or business-logic rewrites were added. JSON version handling, save merge policy, lifecycle assignments, callbacks, catches, file I/O, and attachment error reporting remain as decompiled.

## Compilation results

| Check | Exit | Result |
| --- | ---: | --- |
| Original manager and contract `javap` | 0 each | Both original-name classes inspected; Java 17 confirmed. |
| Historical JDK25 combined manager + contract compile | 1 | Five missing-Sentry errors; no classes generated in `attempt-1/classes`. |
| Historical JDK25 manager-only compile | 0 | One class generated; unchecked/unsafe operations warning. |
| Historical JDK25 final manifest compile | 0 | One class generated in `classes/`; unchecked/unsafe operations warning. |
| Historical JDK25 strict verifier | 1 | Selected 1, matched 0, mismatched 1, unresolved 0, errors 0. |
| Actual JDK17 final manifest compile through coordinator | 0 | `javac 17.0.19`; one class generated in `actual-jdk17-coordinator/classes/`; unchecked/unsafe warning only. |
| Actual JDK17 strict verifier through JDK21 coordinator | 1 | Selected 1, matched 0, mismatched 1, unresolved 0, errors 0; coordinator exit 1 / `VERIFICATION_FAILED`. |

The classpath contains the untouched `lunar-original.jar` and the existing repository dependency `fabric-mod/tools/production-smoke/libraries/com/google/guava/guava/33.3.1-jre/guava-33.3.1-jre.jar`. Gson and the Error Prone annotation are already present in the original JAR. There are no generated or downloaded dependency classes.

The final generated class entry is:

```text
com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
```

Its actual-JDK17 SHA-256 is `0fda5e336df3c6019f6fa4699d188bfa222f32b01042ad163777e0af332fe55c`. The historical JDK25 output SHA-256 remains `08c0d21f4bf26c7de0d2ad0687cff4df28b6fa3fc081e5dfc8765719c42455f8`. The corresponding original class SHA-256 is `d036ab3f3cd16b04e1c72682a1cafef61dc56d7f861411615f32540145b56219`.

## Contract blocker

`JsonConfigStoreContract` imports `io.sentry.Attachment` and `io.sentry.Hint`, and its original exception-reporting method constructs an attachment hint. Those classes are absent from the original JAR. No Sentry-named dependency JAR was found in the repository, including hidden local caches. The combined compile reports five errors at these imports and the attachment-reporting expression.

The contract source remains available, with its actual body preserved, but is excluded from the final manifest so the selected manager can compile. This does not claim that the contract has no further errors after dependency resolution. Its source was not simplified and error reporting was not replaced. The complete historical failed invocation and diagnostics are retained in `attempt-1/command.json`, `attempt-1/javac.log`, and durable `evidence/compiler-checks.json`. The actual-JDK17 run kept the same manager-only manifest and did not retry the excluded contract.

## Strict verification and limits

The exact final summary is:

```text
selected=1 matched=0 mismatched=1 original_missing=0 unresolved=0 original_only=17431 errors=0 selected_scope=FAIL
```

The latest full build report is `actual-jdk17-coordinator/class-equivalence.json`; `actual-jdk17-coordinator/report.json` records the coordinator status and exact compiler version. The durable `evidence/actual-jdk17-comparison.json` retains selected results, original counts/JAR hash, all 40 reported differences, exact invocation and compiler arguments, diagnostics, and input/tool/executable hashes, omitting the large original-only entry list. Every retained difference triple (`fact`, `original`, `recompiled`) is identical to the historical JDK25 report. This observation is limited to the first 40 retained facts and does not establish equality of unreported facts or of the generated class files.

The remaining differences are concrete:

- Four original synthetic helpers have different names in the candidate. By descriptor and bootstrap target, the original `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IHRRIHORRHOCOIOROOCIHROHHCOIRH): Boolean` corresponds to `lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR$0`; `HHOROIOROHOCRHCRCCCHORRCIORIRI(CRRRHIIOROHIIOHRHHHRHOHIHCROHC): boolean` to `lambda$ROIOOIHCHOICRHIOIICRIIHCOCCORR$1`; `CRIHCRIRROOHHOHCCHOCIICHHIRRHR(HRIIORRRCCIIHRRIOHOHHIHROCIOHI): void` to `lambda$IOHICCCIICRHRCRRRHROIHCOCIOICI$2`; and the three-argument `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OHICCRROROHOORIOHHOIHIHHIRCOHC, CRRRHIIOROHIIOHRHHHRHOHIHCROHC, Boolean): void` to `lambda$HRIOHIIRHHRHHCRORHHIIIICCRRICC$3`. Implementation handles at bootstrap indices 0, 2, 3, and 5 reference these different names. Exact original-name declaration/code/stack-map facts are consequently absent under those names; this does not imply the callback code disappeared.
- In the JSON writer `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject)`, original byte offset 68 is `ifne 83`, while the candidate has `ifeq 74` at 68 followed by `goto 22` at 71. The original exception table has one `Exception` range `[41,83)` with handler 86; the candidate has `[41,71)` and `[74,86)` with handler 89. The strict retained instruction differences include canonical indices 11 and 26 through 33; these indices are not byte offsets.
- The same writer has five stack-map frames in each class, but their locals, frame kinds, and positions differ. Original: full frame at offset 22 with `[top, JsonObject, Iterator]`, same frame at 83, exception-stack frame at 86, same frame at 93, and chop at 96. Candidate: append `Iterator` at 22 while retaining the typed receiver, append module-contract/`JsonObject` locals at 74, full exception frame at 89 with typed receiver/module locals, then chop frames at 96 and 99.

These observations come from the strict report and the inspected original/candidate verbose disassemblies. No generic metadata normalization, synthetic-method renaming, verifier relaxation, or generated-class patching was applied. Candidate sources, manifest, and shared tools retain their pre-run hashes.

During the historical JDK25 work, one initial verifier launch failed because PowerShell split the temporary-directory option from its value; no verification occurred in that attempt. Its command and log remain under `manager-only/`. The actual-JDK17 coordinator run completed its compile and strict comparison without that launch error.

The original JAR SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. The verifier also checked that the JAR did not change during verification. No target classes were loaded or executed. Compilation against the original contract does not establish recovery of that contract or other original dependencies. No whole-JAR or runtime equivalence claim is made.

No additional DTO fallback was needed because the assigned manager compiled. Module packages, native module base, event bus, HUD/UI, shared tooling, Fabric runtime, original trees, and Git were not edited.
