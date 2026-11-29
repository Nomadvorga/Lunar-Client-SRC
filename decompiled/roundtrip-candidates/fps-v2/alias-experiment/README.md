# FPS reversible compilation alias experiment

**Separate pipeline result: `COMPILE_SUCCESS_RESTORED_STRICT_MISMATCH`.** Actual
JDK17 compilation succeeds and emits one FPS class. All emitted classes were
inverse-remapped into a new directory, then both raw and restored outputs were
compared against `lunar-original.jar` by the same unchanged strict oracle:

| Stage | Selected | Matches | Mismatches | Unresolved |
| --- | ---: | ---: | ---: | ---: |
| Raw alias output | 1 | 0 | 1 | 0 |
| Restored original-type output | 1 | 0 | 1 | 0 |

This is compiler-adaptation proof, **not a plain original-name javac match**.
The original v2 manifest, sources, documentation, and evidence are unchanged;
its prior three-error result remains authoritative for that unadapted pipeline.
No central manifest or runtime configuration was added. Neither compile-view
JAR nor raw alias output is a runtime deliverable.

## Exact reversible adaptation

`spec.properties` permits one bijective internal type-name binding only:

```text
com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    -> recovery/compileview/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
```

The simple name is preserved. The original required Boolean Option owner is
mapped by exact internal type identity, not by textual package-prefix
replacement. `ClassReader -> ClassRemapper -> ClassWriter(0)` consistently maps
its class definition, descriptors, signatures, instructions, handles, and other
ASM-recognized type references throughout a new **class-only** compile view.
String values are explicitly left unchanged. No target class is loaded or run.

The view contains all **17,432 original class entries** and no resources or
manifest; 1,178 non-class ZIP entries are omitted. Exactly **528 classes** have
mapped type visits, totaling 12,612 visits. All 17,432 serialized class bytes
differ from their original raw bytes because ASM serialization also normalizes
constant-pool layout. This is disclosed in the exhaustive per-entry hash audit;
unchanged-byte claims are not made for the compile view.

Every class passes a structural reversibility check: inverse type mapping and
restoration of the sole authorized flag yield the same ASM serialization as
the original class. This check preserves the original instructions and frames;
it does not compute frames or graft original code/frames onto compiler output.

Exactly one compile-view method has its synthetic bit cleared:

```text
owner: com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
name: RRHOIIORCCIIIOHRICCCOIRCCORIII
descriptor: ()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
original access: 0x1001 ACC_PUBLIC | ACC_SYNTHETIC
view access:     0x0001 ACC_PUBLIC
```

The original owner hash is
`63d8d597c90723e02ad1814426594d9b66bc2efaa0faf6e04ed7ac6f6dc4f973`;
its view hash is
`e81bc56d8c090a2fd9eb06c124089de2df2eda2eda82e629c285f0fecbb71025`.
Class/member/parameter/inner-class/module access inventories and the inverse
serialization audit establish that **no other flag changes** occur. The original
JAR is never overwritten. No generated class receives this visibility change.

The two existing namespace-prefix lookup exclusions are retained through the
unchanged `OriginalSourceCompiler` worker. That worker's log statement
`classfile_rewriting=false` describes the worker's own lookup operation: this
separate experiment explicitly performs the documented remapping outside it.

## Two bounded source experiments

1. `sources/` copies v2 and changes exactly its two qualified Boolean Option
   type uses, the field declaration and `new` expression, to the alias. v2 has
   no Option import to replace. The longer, actual settings-group canonical
   parameter name is preserved byte-for-byte. Compilation exits 1 with exactly
   one error and zero emitted classes: the settings-registration varargs call
   is ambiguous between the array-only overload and the overload taking a
   setting plus a varargs tail. The complete failure remains saved.
2. `experiments/02/sources/` adds one bytecode-proven source clarification:
   explicitly construct the one-element
   `HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>[]` passed to the existing registration call.
   The original FPS settings method creates that array at PCs 1-11 and invokes
   exactly its array-only descriptor at PC12/CP30. This corrects CFR's ambiguous
   varargs spelling, without adding a method, changing the settings parameter,
   or guessing behavior. Actual javac **17.0.19** then exits **0**, with zero
   errors and one emitted class. No third source experiment was used.

The compiler has an empty sourcepath and uses `--release 17 -proc:none
-implicit:none -g:none -encoding UTF-8`; its classpath is only the documented
compile view plus the existing real Fastutil dependency. JDK21 launches the
offline helper and unchanged oracle. Every Java/javac/javap process uses a
768 MiB heap cap. Existing helper/worker/view steps were retained by receipts
for the second source trial, not rerun.

## Measured residual differences

The selected owner remains the original FPS owner, with one field and four
methods. The generated callback is still named
`lambda$new$0(Z)Ljava/lang/String;`, access `0x1002`, while the original requires
`CHHOCHRCRRORIOIHOOCCCHIHRIHROC(Z)Ljava/lang/String;`, also access `0x1002`.
No callback method was renamed and no missing helper was fabricated.

The unchanged oracle retains its first 40 differing facts per class. Both full
original reports are preserved in the ignored build directory, and all selected
results/differences are copied into durable reports with only the giant
`original_only` names list removed; its exact count is **17,431** for each.

A separate read-only fact-export tool invokes the **exact unchanged parser**
from a compiled copy of the unchanged oracle. It does not change the oracle's
decision, policy, classes, or bytecode. It exposes all **62 raw** and **56
restored** differing facts without the display cap or value clipping.

All 56 restored differences are accounted for by:

- 27 original callback facts absent under its original method name;
- 27 generated callback facts present under `lambda$new$0`;
- the bootstrap-method and constructor `invokedynamic` facts referencing the
  different callback method identity.

For explanation only, a read-only correspondence of the two callback bodies
shows **all 23 opcode/operand facts agree**, as do access flags, exception tables,
and stack/local limits. Their StackMapTable facts differ. The original has two
full frames omitting the unused boolean local; javac retains that local and
uses a compact first frame. The actual method names and frame bytes are left
unchanged, and the strict result remains **MISMATCH**. This correspondence is
not a renamed comparison or a runtime-equivalence claim.

The restored field descriptor, settings parameter, and all other canonical
facts outside those callback identities and bootstrap references agree with
the original under the unchanged parser. Inverse restoration changes seven
structural type visits and no generated flags, method names, or logic; applying
the forward type binding again reproduces the raw class's ASM serialization.

## Hashes and durable evidence

| Artifact | SHA-256 |
| --- | --- |
| Untouched original JAR | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Compile-only view JAR | `ed809783d1b96f93aa6bc1d849dda7554511cb3cc09908c0f55a1785fab30dc7` |
| Original selected FPS class | `592ae2bb2c161e73eb61b13353e02e08ee980d104a3ab1ae13b774adcc3cdb61` |
| Raw emitted FPS class | `428dfca5992b30e3f898a59345442479ef3df311857fa303ec92eae48a3f397d` |
| Restored emitted FPS class | `cfb4a7a312c7ce3ef848a0e108374cd83975185d3b80fb6d4ac63d3fe062b528` |
| Successful second source | `15704515d71133bd5f3f468302b7f518ed2a5a7901866f5d03fb737eef8faac3` |
| Unchanged strict oracle | `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991` |

`dependencies/` contains byte-identical copies of the discovered real local ASM
9.8 `asm`, `asm-commons`, and `asm-tree` JARs. Exact cache paths and source/copy
SHA-256 values are retained in `evidence/dependencies.json`; no downloads occur.

The measured run's durable directory is `evidence/alias-run-01/`:

- `pipeline-evidence.json`: both source statuses, counts, exact diagnostics,
  adaptation limits, selected comparisons, all selected hashes and metadata;
- numbered `*-command.json`, `*-result.json`, and stdout/stderr logs: exact
  commands, arguments, input hashes, actual exit codes, and outputs;
- `view/view-classes.jsonl`: exhaustive original/view entry hashes, mapping
  visits, flag changes, byte lengths, and inverse-audit results for all classes;
- `view/flag-changes.json`: exhaustive single-bit change with exact method and
  class hashes; `restore-02/`: every raw/restored class's hashes and metadata;
- `raw-02-strict.json`, `restored-02-strict.json`: unchanged oracle results;
  `inspection/*-all-differences.json`: every differing exact-parser fact;
- `callback-correlation-readonly.json`: explanatory correspondence and the
  unmodified frame differences; inspection javap logs retain the original,
  raw, and restored disassembly;
- `inputs-final.json`, `build-outputs-final.json`, and
  `preservation-final.json`: final hashes and checks of all **63** preexisting
  v2 artifacts. `evidence/artifact-inventory.json` hashes durable experiment files.

All generated JARs/classes and the full original-only lists stay below
`fabric-mod/build/deobfuscation/roundtrip-agent-fps-v2/alias-experiment/alias-run-01/`.

For a fresh, explicitly requested reproduction, choose a new run label:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/fps-v2/alias-experiment/reproduce.ps1 -Run alias-reproduction-01 -SourceExperiment 2
pwsh -NoProfile -File decompiled/roundtrip-candidates/fps-v2/alias-experiment/inspect.ps1 -Run alias-reproduction-01
pwsh -NoProfile -File decompiled/roundtrip-candidates/fps-v2/alias-experiment/finalize-evidence.ps1 -Run alias-reproduction-01
```

The scripts refuse to repeat a command whose receipt is missing after an
interruption, and retain completed commands rather than replaying them. This
investigation used two source experiments, no Gradle, Git, network, runtime
client, new agents, shared edits, absent methods, stubs, oracle weakening,
helper renaming, or original-code/frame patching.
