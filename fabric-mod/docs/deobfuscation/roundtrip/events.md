# Original-name event source roundtrip

The `events` batch selects three original-name Java sources. They compile with
Temurin javac 17.0.19, `--release 17`, `-proc:none`, `-implicit:none`, an empty
source path, and the real dependencies listed in the unchanged batch manifest.
All nine inspected original event-related classfiles have major version 61.

The unchanged `RecoveredClassVerifier` reports **two structural matches and one
mismatch**. The coordinator's `OriginalRoundtrip.java` was also run against the
manifest and reports `VERIFICATION_FAILED`. This is a bounded partial recovery;
compilation is not a claim of semantic parity or original source-text identity.

| Original class / descriptive alias | Result |
| --- | --- |
| `.../OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` / base event | Compiles; structural `MATCH` |
| `.../OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` / cancellable event | Compiles; structural `MATCH`, including the original `lombok.Generated` method annotations |
| `.../OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` / DebuggingEventBus | Compiles after bytecode-directed repairs; structural `MISMATCH` in three `StackMapTable` facts |

## Evidence and reproduction

Durable evidence is in
`decompiled/roundtrip-candidates/events/evidence/`:

- `evidence.json`: original JAR, classfile, raw source, candidate source and
  dependency hashes; actual commands, exit codes, repairs and limitations.
- `verifier-result.json`: every selected entry's original/recompiled hashes,
  status, and complete returned differences. The large `original_only` list is
  omitted; its count and the original class count/JAR hash are retained.
- `coordinator-result.json`: the actual coordinator report and compiler command.
- `bytecode-references.txt`: focused original-bytecode excerpts supporting the
  selected sources and every substantive DebuggingEventBus repair.
- `changed-files.json`: the exact durable files written within the assigned scope.

Complete generated classes, disassemblies, logs and failed-attempt diagnostics
are confined to
`fabric-mod/build/deobfuscation/roundtrip-agent-events/`.
The checked-in evidence records the exact standalone compiler/verifier commands
and the coordinator command. A fresh coordinator run can use:

```powershell
& 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\java.exe' `
  -Xmx768m fabric-mod/tools/deobfuscation/OriginalRoundtrip.java `
  --workspace-root 'D:/projects/Lunar-client-crack' `
  --manifest fabric-mod/tools/deobfuscation/roundtrip-batches/events.json `
  --output fabric-mod/build/deobfuscation/roundtrip-agent-events/recheck `
  --javac 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe' `
  --timeout-seconds 180
```

The output directory must be fresh. Exit code 1 is the recorded expected outcome
for this manifest because DebuggingEventBus still differs structurally.

## Bytecode-directed repairs

DebuggingEventBus's inherited pre/post enum shadows the imported base event type.
Its deque field and dispatch-begin parameter now explicitly name the original
base event, matching their original generic signatures. The listener-count map
is declared using `Object2IntMap` to reproduce the original `invokeinterface`
instruction. The count filter and pending-change branches use the original
bytecode's conditional and join structure. No method body was invented.

The final strict report's only returned DebuggingEventBus differences are the
`StackMapTable` facts for the constructor, listener-count method and private
event-name method. Original frames drop dead locals or retain concrete types;
javac emits different frame forms/types. The verifier remains unchanged and
these differences remain failures. No frame copying, metadata transformation,
classfile replacement or verifier weakening was performed.

## Retained blockers

Original-name, unmodified raw snapshots remain under `events/blocked/`:

- **EventBus**: javac rejects the decompiled explicit `extends Record`, along
  with type/package shadowing, generic capture errors, a duplicate lambda-local
  name and an `Object` indexed as an array. The bounded three-source failed
  compile retained 30 diagnostics and reported additional errors. Bytecode also
  contains renamed synthetic lambda helpers; no replacement implementation was
  guessed.
- **Listener record** (`ICOIIRIRRICCHHCCHRIHCHIROCOOHO`): javac rejects explicit
  `extends Record`; CFR's bootstrap pseudo-expressions are not Java record
  syntax. The original obfuscated fields, renamed accessors and bootstrap data
  require further evidence-based recovery.
- **DynamicEventMarker** and **TriggeredByAnnotation**: the original JAR has
  classes whose names collide with these package names. The four-source compile
  fails with two `package ... clashes with class of same name` diagnostics.
- **DebuggingEventBus raw snapshot**: retained to show the initial three-error
  erasure/override failure and the exact candidate delta. Its repaired candidate
  is in `sources/`; its remaining blocker is strict frame fidelity, not javac.

The local Lombok dependency is an unchanged copy of the existing real
`hud-editor/dependencies/lombok-1.18.30.jar`, pinned by SHA-256 in evidence.
Fastutil 8.5.15 is the existing repository production-smoke dependency. Annotation
processing is disabled. Nothing is wired into the Fabric runtime. No original
raw/readable source, original JAR, lifecycle/module/config/HUD source, shared tool
or Git state was changed.
