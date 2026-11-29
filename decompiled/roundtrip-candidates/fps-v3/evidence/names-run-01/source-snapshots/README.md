# FPS v3 explicit synthetic-name postbuild experiment

This is a **separate postbuild pipeline proof** continuing the completed FPS v2
alias experiment. It is not an ordinary compilation-source batch, a plain-javac
match claim, or a runtime artifact. `runtime`, `fullclient`, and `sourceidentity`
remain false. No source or class from the completed v2 experiment is overwritten
or rebuilt, and no central compilation manifest is registered for this stage.

The input is every class emitted by the successful prior compilation **after**
its documented inverse type restoration:

```text
fabric-mod/build/deobfuscation/roundtrip-agent-fps-v2/alias-experiment/alias-run-01/restored-classes-02/
```

The output for this measured run is:

```text
fabric-mod/build/deobfuscation/roundtrip-agent-fps-v3/names-run-01/renamed-classes/
```

## Exact authorized identity mapping

Measured status: **NAME_RESTORED_STRICT_MISMATCH**, using one bounded real trial.

| Comparison | Selected | Match | Mismatch | Unresolved | All differing facts |
| --- | ---: | ---: | ---: | ---: | ---: |
| Prior type-restored input vs original | 1 | 0 | 1 | 0 | 56 |
| Prior type-restored input vs renamed output | 1 | 0 | 1 | 0 | 56 |
| Renamed output vs original | 1 | 0 | 1 | 0 | **1** |

The renamed output has SHA-256
`4ca83306877fd809fe0db1fd5930c420672ca4792809d50e3a0a6c27fb0fd00d`.
The unchanged oracle agrees on **83 of 84** selected facts after restoration.
All **23** fixture assertions pass; the independent fixture oracle matches all
**3 of 3** emitted fixture classes with no mismatch or unresolved class.

`method-names.tsv` pins the complete input class set by SHA-256 and declares one
owner/name/descriptor mapping:

```text
owner: com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
old: lambda$new$0
new: CHHOCHRCRRORIOIHOOCCCHIHRIHROC
descriptor: (Z)Ljava/lang/String;
exact original and generated access: 0x1002 (private | synthetic)
input SHA-256: cfb4a7a312c7ce3ef848a0e108374cd83975185d3b80fb6d4ac63d3fe062b528
```

`tools/MethodNameProvenance.java` is a separate read-only metadata derivation
process. It reads the untouched original and candidate using `SKIP_CODE |
SKIP_DEBUG | SKIP_FRAMES`, establishes the exact descriptor, access mask and
unique synthetic identity, and exports only metadata/hashes. The earlier v2
uncapped parser facts independently establish the matching 23 callback opcode
and operand facts and the differing frames. Neither provenance process supplies
original code or frames to the transformer.

The generic transformer is
`fabric-mod/tools/deobfuscation/RestoreSyntheticMethodNames.java`. Its complete
command accepts only a candidate class directory, explicit mapping, new output
directory, and new audit path. There is no original-JAR argument or lookup. It
uses the existing local ASM 9.8 dependencies, with byte-identical copies and cache
provenance saved under this scope. It never downloads dependencies or loads a
target class.

## Transformation boundary

The tool validates every class SHA, exact entry/owner association, complete class
coverage, source/destination bijection, synthetic source flags, exact access mask,
descriptor syntax and membership, and absence of existing destination collisions
before writing. Class count is limited to 4,096, mappings to 256, each class to
8 MiB, aggregate candidate bytes to 128 MiB, mapping to 1 MiB, and directory walk
depth to 32. Output and evidence must be new, separate from inputs; symbolic links
are rejected.

An exact typed ASM remapper visits declarations and references throughout **all**
emitted classes, including invokes, method handles, invokedynamic bootstrap
handles/arguments, and constant-dynamic handles. Field names, unrelated owners,
unmapped overloads, invokedynamic/constant-dynamic symbolic call-site names, and
String constants remain unchanged. No hierarchy or string matching is used.

`ClassReader -> ClassRemapper -> ClassWriter(0)` uses candidate bytes only.
There is no frame/max computation, instruction substitution, frame graft,
access-flag adjustment, or method-body import. Before output, inverse renaming of
each candidate-derived output must reproduce the input's ASM serialization.
Classes with no mapped visits are retained byte-for-byte. This serialization
audit supplements the independent strict oracle; it does not weaken that oracle
or turn a strict mismatch into a match.

## Reproduction and durable evidence

From the workspace root, with the already completed v2 build available:

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/fps-v3/reproduce.ps1 -Run names-reproduction-01
pwsh -NoProfile -File decompiled/roundtrip-candidates/fps-v3/audit-name-only-delta.ps1 -Run names-reproduction-01
pwsh -NoProfile -File decompiled/roundtrip-candidates/fps-v3/finalize-evidence.ps1 -Run names-reproduction-01
```

Use a new run label for a fresh authorized reproduction. Completed commands have
receipts and are retained rather than replayed; interrupted commands without
receipts fail closed. The measured run retains its initial failed helper compile
and the original failed source. The correction selects ASM 9.8's no-argument
`Remapper` constructor. This is not an FPS source trial or transformation trial.

`evidence/names-run-01/` retains exact command arguments, input hashes, exit codes,
stdout/stderr, source-to-pipeline association, metadata provenance, transformation
audit, complete emitted-class hash inventory, prior-artifact preservation checks,
fixtures, strict reports, and uncapped fact differences. Only the giant
`original_only` name lists are omitted from durable strict copies; their counts
and full report hashes remain. Full reports and every emitted class remain under
the new build directory. The original JAR and unchanged oracle are SHA-pinned.

Three measured comparisons use the same unchanged `RecoveredClassVerifier.java`:

1. The prior restored candidate against the untouched original (baseline).
2. That raw name-restoration input against the newly renamed candidate.
3. The renamed candidate against the untouched original.

`PipelineFacts.java` reads the exact unchanged parser's facts through reflection
on verifier tool classes, adding no normalization, renaming, clipping, or
40-difference display cap. All selected results, hashes, and differing facts are
retained. It never loads a target class.

Fixtures exercise descriptor-specific overloads, cross-class invokes, LDC method
handles, bootstrap and implementation handles, constant dynamics, matching string
literals, fields, unrelated members/owners, unchanged classes, duplicate sources
and destinations, destination collisions, missing pins, bad SHA values,
non-synthetic methods, incorrect access masks, absent/invalid descriptors, and
initializer names. An independent strict fixture comparison checks every emitted
fixture class against a separately tree-constructed expected result.

Actual selected counts, exact remaining differences, and output hashes are in
`evidence/names-run-01/summary.json`. The remaining candidate-derived frame repair
belongs to a separate experiment. This stage makes no frame changes.

## Exact frame-only handoff to agent 2

The sole remaining differing fact is:

```text
method/["CHHOCHRCRRORIOIHOOCCCHIHRIHROC","(Z)Ljava/lang/String;"]/Code/StackMapTable
```

At callback bytecode offsets **19** and **21**, the original's two full frames
contain locals `[this]`. The candidate retains the unused boolean parameter as
`[this, int]`: its first frame is `same_locals_1_stack_item` (frame type 83, offset
19), and its second is a full frame (offset delta 1). Both sides have identical
stacks: `[this]` at PC19 and `[this, java/lang/String]` at PC21. Stack/local limits
are **8/2** on both sides. The 23 opcode/operand facts agree with the original.
Any later dead-local pruning must derive changes from the candidate, and must
remain a separately measured postbuild proof. The v3 class is left intact for it.

`audit-name-only-delta.ps1` further accounts for every raw-to-renamed difference
from the already saved unchanged-parser reports. All **27** callback facts match
exactly across the two method identities, including its candidate frames,
declaration/flags, limits, exception table, and all 23 instruction facts. The only
two outside differences are the bootstrap-method fact and constructor
`invokedynamic` fact. This read-only accounting writes no target bytes and changes
neither oracle decisions nor comparison inputs.

The final preservation check verifies **190** protected files, including all
preexisting v2 scope and alias build artifacts, the original JAR, unchanged oracle,
and original compiler helper. The durable artifact inventory and byte-identical
source snapshots cover the new tool, scripts, mapping, reports, and documentation.
