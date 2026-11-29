# FPS recovery cycle 2

**Current manifest result: `COMPILE_FAILED`, 3 javac errors, 1 selected original
class, 0 emitted classes, 0 compared classes, 0 verified matches.** This is a
diagnostic reduction from the reproduced ten-error first-cycle baseline, not
compiled, structural, source-text, or behavioral parity.

The selected original owner remains:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

Its SHA-256 is
`592ae2bb2c161e73eb61b13353e02e08ee980d104a3ab1ae13b774adcc3cdb61`;
its major version is 61, with one field, four physical methods, and no owned
helper classes. The prior source and provenance were copied into the new
`decompiled/roundtrip-candidates/fps-v2/` scope. First-cycle sources, manifest,
documentation, reproducer, and evidence remain byte-identical to the preserved
copies; the comparison hashes are in `evidence/evidence.json`.

## Bounded results

All five runs used the actual **javac 17.0.19**, a **JDK21 launcher**, release 17,
`-proc:none -implicit:none -g:none`, UTF-8, an empty sourcepath, and 768 MiB JVM
heap caps through the unchanged `OriginalRoundtrip.java`. Output is exclusively
below `fabric-mod/build/deobfuscation/roundtrip-agent-fps-v2/`.

| Attempt | Change | Errors | Emitted | Compared |
| --- | --- | ---: | ---: | ---: |
| `baseline-01` | Copied first-cycle source and one-entry lookup filter | 10 | 0 | 0 |
| `hud-filter-02` | Add one proven unused import-package collision class | 4 | 0 | 0 |
| `wildcard-import-03` | Settings on-demand import experiment, rejected | 4 | 0 | 0 |
| `qualified-type-04` | Remove failed settings import; qualify existing parameter | 3 | 0 | 0 |
| `baseline-replay-05` | Replay immutable baseline source and baseline manifest | 10 | 0 | 0 |

The current result is `qualified-type-04`; the later baseline replay is a
control, not the current candidate. Both the exact manifest used by
`baseline-01` and its complete failure are retained. A separate baseline replay
manifest points at immutable baseline sources and was exercised successfully
in the sense of reproducing the same ten-error compilation failure.

## Retained lookup and source corrections

The first-cycle source-package ancestor exclusion remains:

```text
com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
```

Exactly one additional original class is hidden from compiler lookup:

```text
com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
```

This is a real 837-byte original command abstraction, SHA-256
`92531e745361ef5b4882c3f6a8b9418cd07bf03ed0b52296fdc6b278cd269332`.
It prevents javac from resolving the package containing the anchor, renderer,
and renderer-options classes. FPS's original constant pool, hierarchy, field
and method descriptors, and instructions do not use this command type. The
shared superclass has an unrelated overload accepting it; the FPS constructor
instead targets the original `(RHRIIIOICIOOICOHOIHHIIRORHORIR,Object)Object`
overload at PC57/CP32. That unused command-overload parameter type need not be
resolved for the selected FPS operations. The controlled unchanged-source run
removes exactly six diagnostics. Its declaration and the superclass overload
are preserved in the javap evidence. Original JAR and dependency bytes remain
unchanged; this is a lookup-only exclusion.

The retained source edit deletes the failed single-type settings import and
spells the existing settings parameter with its exact original fully qualified
type. The original settings method descriptor and CP10/CP30 prove that identity.
No statements, fields, inheritance, or modifiers changed, and no method was added
or removed.
This removes only the duplicate import diagnostic; the settings type still
fails to resolve. The rejected wildcard experiment is preserved with its source
snapshot, hash, command, and full four-error failure.

Current source SHA-256:
`f5da77b5cc06ed7bb1cad59bb64ba93dc30ddf21b6a47b59ea14d57b6922af38`.
Current manifest SHA-256:
`6e72c37fe2a5ddb03d8a76e237c9e0f27f0bb9918925e2ba3cf6c88a2bdc4a54`.

## Exact remaining blockers

1. The existing settings method's exact parameter type cannot be resolved
   through the class/package collision at
   `com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`.
   That colliding 6,393-byte class has SHA-256
   `c104217d2c40a7942950426ad64083f150c73e9668f30b60562a473d0714c1ea`.
   Its actual Boolean option type is required by the FPS-owned field, `new`,
   constructor call, and `reverseOrder` accessor (CP9/24/28/29). It was therefore
   **not hidden**. The settings group's actual class exists and is separately
   hashed; changing its parameter to another type would change the descriptor.
2. javac says the FPS class does not override
   `RRHOIIORCCIIIOHRICCCOIRCCORIII()`. The original inherited implementation is:

   ```text
   owner: com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
   name: RRHOIIORCCIIIOHRICCCOIRCCORIII
   descriptor: ()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
   flags: 0x1001 ACC_PUBLIC | ACC_SYNTHETIC
   ```

   The obligation owner is
   `com/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/RRHICHRIRRRCORIIIOICHIOIROCCRO`,
   with the same name/descriptor and flags `0x0401 ACC_PUBLIC | ACC_ABSTRACT`.
   The implementation executes `aload_0`, invokes
   `HRCHIIOIOHCCICORIOHHCRROCCOHIH()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC;`
   at PC1, and returns at PC4. The nonsynthetic delegate has flags
   `0x0001 ACC_PUBLIC` and returns the existing field. Its return interface
   extends the required return interface. Neither method is referenced by FPS.
   No new FPS override or abstract-class change was introduced. Agent10 can
   use `evidence/synthetic-blocker.json` and the fresh JDK17 javap excerpts.
3. javac also emits the existing `void` versus generic `T` return diagnostic
   for the settings method. Its independence from the unresolved parameter type
   has not been established; the exact full diagnostic is retained.

The original FPS callback
`CHHOCHRCRRORIOIHOOCCCHIHRIHROC(Z)Ljava/lang/String;` has flags
`0x1002 ACC_PRIVATE | ACC_SYNTHETIC`. CFR's inlined lambda remains unchanged;
its exact emitted identity and metadata have not been measured.

## Reproduction and durable proof

From the repository root, each command chooses a new output directory:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/fps-v2/reproduce.ps1
pwsh -NoProfile -File decompiled/roundtrip-candidates/fps-v2/reproduce.ps1 -Baseline
```

The reproducer invokes the actual JDK21 `java.exe` with `-Xmx768m` and
`OriginalRoundtrip.java`, passing the actual JDK17 `javac.exe`; it never invokes
Gradle or target classes. The unchanged coordinator invokes the unchanged
strict verifier after successful compilation. The reproducer additionally
compares every emitted class if a future failed compilation emits partial
output. In all five measured runs there were zero emitted classes, so the
strict verifier did not execute. Differences are `null` because unmeasured,
not because a match was observed.

Under `decompiled/roundtrip-candidates/fps-v2/evidence/`:

- `evidence.json` retains all five command argument arrays, actual compiler
  arguments, all input hashes, all selected statuses and null differences,
  exact diagnostics, exclusion justifications, and preservation checks.
- `baseline-manifest.json`, `baseline-report.json`, `baseline-compile.log`,
  `baseline-sources/`, and `baseline-replay-*` preserve the baseline and replay.
- Per-attempt reports, complete logs, compiler argument files, and source
  snapshots retain the rejected experiment and current failure.
- `original-entry-hashes.json`, fresh original/interface javap output, compact
  superclass javap excerpts, and `synthetic-blocker.json` retain original proof.
- `strict-comparison.json` explicitly reports no comparison; `prior/` preserves
  first-cycle provenance. `collect-evidence.ps1` validates the retained snapshots
  against the measured report hashes and rebuilds the aggregate evidence.

The original archive SHA-256 remains
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
It contains 18,610 ZIP entries and 17,432 unique class entries: one intended
selected original, 17,431 unselected originals, and 17,432 originals absent from
the empty emitted set. No giant original-only name list is retained. The strict
verifier SHA-256 remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
No original/dependency bytes, first-cycle artifacts, shared tools, Fabric code,
or other-agent artifacts were modified. No network, client runtime, nested
agents, bytecode/frame patches, or remapping were used.
