# Coordinates original-name roundtrip batch

Status: **COMPILE_BLOCKED**, measured 2026-11-29. Four complete candidate source
files preserve the Coordinates owner and its owned helpers. They are evidence
candidates, not a compiled or bytecode-equivalent recovery. No target class was
loaded or executed.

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

## Inputs and release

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

## Measured compilation and blockers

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
settings and biome-resource dependencies. Renaming classes, filtering/rewriting
the original JAR, or changing shared owners was outside the assigned scope.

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

## Durable evidence and reproduction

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

Run from the repository root:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/coordinates/verify.ps1
```

The script recreates the proof and durable compact evidence. It refuses stale
nonempty compiler output directories. On a future successful compile it invokes
the existing verifier with a 512 MiB heap; compilation and strict equivalence
remain separate checks.
