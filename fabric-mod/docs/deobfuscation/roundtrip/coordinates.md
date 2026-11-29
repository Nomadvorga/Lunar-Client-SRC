# Coordinates original-name roundtrip batch

Current manifest status: **COMPILE_FAILED**, measured 2026-11-29 with the shared
`OriginalRoundtrip` lookup-filter worker, JDK 21 launcher and real JDK 17 compiler.
The full four-source / 12-original-class scope is retained. The latest bounded
attempt reports **79 errors and zero emitted target classes**. Strict comparison
was not run; no target class was loaded or executed.

## Latest bounded lookup-filter follow-up

The current Coordinates manifest adds seven exact `hiddenClasspathClasses`
entries and the existing local
`decompiled/roundtrip-candidates/hud-editor/dependencies/lombok-1.18.30.jar`.
The JAR is only a read dependency; no other agent's files were changed. Every
exclusion is an exact original `.class` entry equal to a strict ancestor package
prefix of an original class/package referenced by these sources, corroborated by
an actual prior javac package/class-resolution diagnostic. No wildcard exclusion,
JAR rewrite, generated-byte patch or source rename was used.

Durable current evidence is under
`decompiled/roundtrip-candidates/coordinates/evidence/lookup-filter-jdk17/`:

- `preflight.json`: seven excluded original entry hashes, package witnesses,
  source references, diagnostic lines/reasons, real Lombok JAR/annotation hashes,
  and links/hashes for the previous manifest/evidence/report snapshots.
- `invocation.json`: exact central command, tool/source/dependency hashes and
  matching before/after input hashes.
- `central-report.json` and `result.json`: actual compiler status, all 12 original
  entry hashes and per-entry `NOT_EMITTED_COMPILE_FAILED` statuses, commands,
  limits, artifact hashes and explicit strict/runtime limitations.
- `diagnostics.json`: all **79** error headings with source locations, symbol,
  inheritance/constructor details and full-log line references. No failures were
  removed from the selected scope.

The worker observed all seven requested exclusions. The previous package-clash
and missing-Lombok diagnostics are absent. Lookup filtering is still insufficient:

1. The biome child declares a nested member with the enclosing class's exact
   simple name. Original NestHost/InnerClasses metadata confirms that spelling;
   the current compiler still rejects its declaration at source line 50.
2. The hidden settings prefix
   `com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`
   is also the biome `presetBiomeColor` field's required type. Hiding it exposes a
   missing-type error at source line 17. The filter cannot supply both meanings.
3. The generic renderer retains the original synthetic adapter
   `RHOIROOICIIRHHIHICCHOCCHIOHROO(Z)Ljava/lang/Object;`, whose original flags are
   `0x1001 ACC_PUBLIC, ACC_SYNTHETIC` (not `ACC_BRIDGE`). Its source `@Override`
   at line 189 still fails while its renderer superclass is unresolved at line
   116. No synthetic emission parity is asserted or isolated from that unresolved
   inheritance. Shared inherited contracts, erasure/return-type clashes,
   enclosing-instance/constructor errors and unresolved mode/GENERAL/COLOR names
   also remain in the complete diagnostic record.

No candidate source was changed in this follow-up. All 12 raw/readable/candidate
source hashes checked against the historical evidence match. The unchanged
strict verifier was not invoked because compilation failed. The two emitted
compiler-worker infrastructure classes are separately labelled in `result.json`;
they are not recovered targets or strict matches.

Full output is preserved under
`fabric-mod/build/deobfuscation/roundtrip-agent-coordinates/lookup-filter-jdk17-20261129T133216327Z-078b7933/`.
One central batch attempt was made; no follow-up builds or decompiler experiments
were run. To reproduce later, use a fresh output directory from `fabric-mod`:

```powershell
& 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe' -Xmx768m tools/deobfuscation/OriginalRoundtrip.java --workspace-root .. --manifest tools/deobfuscation/roundtrip-batches/coordinates.json --output build/deobfuscation/roundtrip-agent-coordinates/<NEW-unique-folder> --javac 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
```

The previous manifest and first-attempt evidence/provenance/report are preserved
byte-for-byte under `evidence/pre-lookup-filter/`. The sections below describe
that historical unfiltered attempt, whose error counts are not the current
manifest's result.

## Ownership and scope

`fabric-mod/docs/generated/native-module-traces.csv`, row with
`id=coordinates`, identifies this owner by native literal `COORDINATES`:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/
  CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/
    CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
```

The line breaks above are presentation only. `HUD-EVENT-FLOWS.md` identifies
the owner, generic coordinate child, biome child and direction child. The
original JAR inventory confirms **12 physical classes**, comprising these four
top-level classes and eight nested/anonymous classes. The four source filenames,
under that exact package below the manifest source root, are:

- `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java` — Coordinates owner and combined renderer.
- `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java` — generic coordinate child and its render/color helpers.
- `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` — biome child and its renderer/factory subclass.
- `CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java` — direction child and its renderer/factory subclass.

The shared HUD renderer/editor/base, FPS/F3, lifecycle, configuration and event
owners were not edited. The biome dynamic resource is referenced through the
original JAR and is not a Coordinates-owned candidate.

## Historical inputs and release

- Manifest: `fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates.json`.
- Candidates: `decompiled/roundtrip-candidates/coordinates/sources/`.
- Seed: the four existing `decompiled/render-complete/raw/` files, copied without
  modifying raw, readable, overlay or JAR inputs.
- Original JAR SHA-256:
  `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- Original archive class count: **17,432**; selected owned classes: **12**.
- All 12 selected class headers have **major 61 / Java 17**. The manifest uses
  `release: 17` pursuant to the original-class release requirement; the proposed
  release-8 example does not describe these original bytes. The owner also
  invokes `java/util/List.of`.
- Real repository dependencies: Fastutil 8.5.15, Guava 33.3.1-jre and Gson 2.11.0
  from `fabric-mod/tools/production-smoke/libraries/`, at the manifest's exact paths.
- Compiler used: Temurin `javac 25.0.4`, targeting release 17. All Java tools use
  a 512 MiB maximum heap.

## Exact source repairs retained

Only the following spelling/local-binding repairs were applied to the copies:

1. Replaced eight CFR `(Parent parameter)` annotations with inferred lambda
   parameters. The original LambdaMetafactory instantiated method types name the
   settings-container nested class, not a type named `Parent`. The durable
   evidence records its exact JVM descriptor and original constant-pool operands.
2. Renamed the owner's innermost border-settings lambda local to avoid reusing
   the enclosing lambda parameter's source name. The original callbacks are
   separate synthetic methods, each using its own parameter. No member was renamed.
3. Removed the conflicting module-children `HRIIORRRCCIIHRRIOHOHHIHROCIOHI`
   import and fully qualified its single local declaration. The bytecode's
   child-color propagation method uses `checkcast #70` at PC 7 and
   `invokeinterface #187 getChildren` at PC 16; the biome getter has a different,
   explicitly recorded return descriptor.

The reproducer checks that each candidate is exactly its raw seed plus this
whitelist, ignoring CRLF/LF and terminal empty lines. All four checks passed.
Algorithms, constants, defaults, preview values, rendering branches and original
annotations were retained. In particular, the generic child renderer's existing
`ORHCIRRHIIIOHOCOOIOIRORIOCCICR(boolean)` null return is original bytecode
(`aconst_null; areturn`), not an inserted stub.

## Historical unfiltered compilation and blockers

| Attempt | Explicit sources | javac exit | Errors | Emitted classes |
| --- | ---: | ---: | ---: | ---: |
| Unchanged raw seed | 4 | 1 | 155 | 0 |
| Repaired candidates | 4 | 1 | 146 | 0 |
| Candidate owner alone | 1 | 1 | 40 | 0 |

These are real javac attribution results, not parse-only checks. Each attempt
uses `--release 17 -proc:none -implicit:none`, an existing empty `-sourcepath`,
only explicitly listed sources, the original JAR and the real manifest dependencies.
Diagnostics are capped at 1,000 errors; none of these counts reached that cap.

The owner-only attempt independently confirms
`compiler.err.pkg.clashes.with.class.of.same.name`. The original JAR contains
the class ending in
`OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class`, while the
Coordinates package starts with that exact binary prefix followed by `/`.
javac resolves the prefix as a class and rejects the package/import paths.
Other genuine original class/package collisions also appear in renderer,
settings and biome-resource dependencies. The later follow-up authorizes only
lookup filtering; renaming classes, rewriting the original JAR or changing
shared owners remains outside the assigned scope.

The biome child also has an original nested member with exactly its enclosing
class's simple name:
`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`. Its original
InnerClasses metadata and both class definitions are retained as evidence;
javac reports `compiler.err.already.defined` for the decompiled Java spelling.
Missing `lombok.Generated` is another measured classpath error. The annotation
is present in original method metadata and was not removed or replaced by a stub.
Remaining attribution/override/constructor errors are in the full log and are
not claimed to be independent algorithm defects.

The owned-package class-access census found **zero enums and zero interfaces**,
so no real owned enum/contract fallback exists in this package. The mode enum
and shared HUD contracts are outside this batch.

Compilation emitted no classes. The unchanged `RecoveredClassVerifier` was
therefore **not run**; there are **zero strict MATCH claims**, and strict status
is `NOT_RUN_COMPILE_BLOCKED`. This is not a measured strict mismatch. No runtime
test was performed.

## Historical evidence and reproducer

`decompiled/roundtrip-candidates/coordinates/evidence/coordinates-evidence.json`
contains the original archive count/JAR hash, all 12 selected original entry
hashes, per-entry `COMPILE_BLOCKED` status, null recompiled hashes, unassessed
empty difference arrays, every input/source/dependency hash, source repair
checks/provenance, actual compile counts, diagnostic samples, commands and limits.
It deliberately omits the archive-wide original-only name list.

Full javap dumps for all 12 selected classes, package-prefix evidence, compiler
argument files/logs, before/after input hashes and measured result JSON remain
only under `fabric-mod/build/deobfuscation/roundtrip-agent-coordinates/`.
The verification run confirmed every hashed input remained unchanged.

The historical unfiltered harness is retained at:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/coordinates/verify.ps1
```

Do not use this legacy harness for the current filtered manifest: it does not
implement `hiddenClasspathClasses`, and its classpath follows the current
manifest. The exact historical manifest is in `evidence/pre-lookup-filter/`.
The central command above is the current integration entry point. The read-only
`capture-lookup-filter-evidence.ps1` collects the completed latest attempt without
recompiling or modifying its full artifacts.
