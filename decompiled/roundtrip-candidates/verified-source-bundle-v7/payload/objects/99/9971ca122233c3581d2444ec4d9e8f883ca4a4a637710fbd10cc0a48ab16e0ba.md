# Apollo protobuf v6: bounded negative result

November 29, 2026. Sixth-cycle workstream 3/15 adds **zero ordinary classes, zero adapted classes and zero complete matching source units**. The exact new entry lists are both empty. No passing manifest was registered.

Owned evidence: `decompiled/roundtrip-candidates/apollo-protobuf-v6/`.

## New scope and measurements

The coordination README, FIFTH-CYCLE report and Apollo options v5 note were read before work. The source selection excludes the sealed 192 ordinary identities (including manual ordinary entries), all 41 adapted identities, the historical 92 option holders, previous Apollo sources, accepted descriptors/accessor interfaces, ComponentOrBuilder, and previous Record/type-annotation failures. Selection and original-entry hashes are durable in `selection.json` and `implementation-selection.json`.

| Experiment | Source units | Original closure | Emitted and compared | Compiler / runner / verifier exits | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | --- | ---: | ---: | ---: |
| `raw-enums` | 8 | 16 | 16 | 0 / 1 / 1 | 0 | 16 | 0 |
| `field-initializers` | 8 | 16 | 16 | 0 / 1 / 1 | 0 | 16 | 0 |
| `raw-messages` | 4 | 12 | 0 | 1 / 1 / not invoked | — | — | — |

These are exactly three new target compiler experiments, followed by no final passing-subset compilation. No complete source subset passes, so no failed source fragment or referenced dependency is counted. No historical compiler, transformation or oracle result was replayed.

The eight enum sources, relative to `com/lunarclient/apollo/`, are:

```text
evnt/v1/CharacterType.java
evnt/v1/GuiType.java
limb/v1/ArmorPiece.java
limb/v1/BodyPart.java
packetenrichment/v1/Direction.java
player/v1/EmbeddedCheckoutSupport.java
staffmod/v1/StaffMod.java
title/v1/TitleType.java
```

Each enum source has exactly two original and emitted classes: the enum and its anonymous `$1` `Internal.EnumLiteMap` implementation. Every emitted nested/anonymous/synthetic output was included in the strict scope. Both trials fail each enum on the `forNumber(int)` StackMapTable and the `valueOf(int)` Deprecated attribute, and each `$1` helper on InnerClasses order. The original first switch frame drops the integer parameter while javac retains it. The original deprecated method retains its annotation but has no Deprecated attribute; the candidate javac output has that attribute. No annotation or metadata was removed.

The second trial tests a concrete source representation hypothesis: initialize the anonymous map at its field declaration rather than the trailing static block, preserving map initialization before `VALUES` in the compiled static sequence. This source-only change does not remove the strict mismatches. Exact old/new source expressions and hashes are retained in `evidence/field-initializer-repairs.json`; raw and changed source bytes are separately archived.

The four small generated implementation sources are:

```text
packetenrichment/v1/Miss.java
title/v1/ResetTitlesMessage.java
cosmetic/v1/ResetSpraysMessage.java
stopwatch/v1/ResetTimersMessage.java
```

Each has outer, `$1` parser and `$Builder` original classes. Original disassembly has no Record/type-annotation barrier and no declared Exceptions attributes. The proposed checked-exception declaration repair was therefore rejected before compilation; inventing `throws` clauses is unsupported by these originals. One genuinely new raw four-source batch measures representability against the actual original protobuf dependencies. Javac reports seven errors in the first source `Miss`: three checked exceptions never thrown by the corresponding try bodies and four unreported checked throws. It emits no classes. The three remaining units were not independently compiled or strictly evaluated, so the diagnostic result is a batch failure rather than four individual implementation mismatches. No parser, builder or serialization implementation is recovered.

## Tool and dependency chain

Actual installed compiler:

```text
C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe
javac 1.8.0_492
SHA256 37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30
```

Installed JDK21 launches the unchanged `OriginalRoundtrip.java` and verifier. Compiler arguments are `-source 8 -target 8 -proc:none -implicit:none -encoding UTF-8 -g:none`, an empty sourcepath and a 768 MB compiler heap; actual expanded argument files are archived. The only classpath archive is the original genuine JAR, which contains the required protobuf types. No target classes are loaded or executed by these inspection/verification tools.

Protected identities include:

```text
lunar-original.jar
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441

RecoveredClassVerifier.java
cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991

OriginalRoundtrip.java
63d7507081512b07ef3a75ca6e31990f6dda38d5fc3199b2fc398333a0cc6a0a
```

`protected-hashes.json` compares 235 before/after input records, all unchanged. Its scope covers selected raw source bytes, sealed prior source inventories, indexes including manual ordinary evidence, shared tools, consumed prior/coordination documentation, original JAR, compiler, Java launcher and disassembler. Preliminary read-only discovery searches and inspection of the unselected `common/v1/Uuid.java` were not separately prehashed and are not relied on as measured proof. No repository-wide pre-work snapshot is claimed.

## Durable proof and handoff

`evidence/trials/<trial>/` contains each actual manifest, source hashes and ZIP snapshots, invocation command, runner/compiler/version logs, argument file, exact report, and all emitted class bytes. Successful compilations also retain verifier logs, compact selected reports, full strict report ZIPs, candidate disassembly and command/exit receipts. The failed message batch has no verifier or emitted class archive because it emitted zero classes. Complete original disassemblies and preparation commands are preserved.

`evidence/archive-readback.json` validates 28 original class hashes, all 20 trial source snapshots, all 32 emitted observations and both compressed strict reports. The compact form is checked to omit only the original-only name array. `evidence/source-dispositions.json` retains all twelve source-unit outcomes and full differences, `evidence/invocation-inventory.json` binds compiler/dependency/source/report/archive chains, and `evidence/exact-new-entries.json` explicitly records both empty gain lists. `RESULT.md`, `protected-hashes.json` and terminal `inventory.json` complete the handoff. The inventory includes this new documentation, all owned durable artifacts except itself, and an explicit absent-manifest reason.

Executed measurement commands, from the repository root:

```powershell
& './decompiled/roundtrip-candidates/apollo-protobuf-v6/prepare.ps1'
& './decompiled/roundtrip-candidates/apollo-protobuf-v6/measure.ps1' -Trial raw-enums
& './decompiled/roundtrip-candidates/apollo-protobuf-v6/prepare-implementations.ps1'
& './decompiled/roundtrip-candidates/apollo-protobuf-v6/restore-field-initializers.ps1'
& './decompiled/roundtrip-candidates/apollo-protobuf-v6/measure.ps1' -Trial field-initializers
& './decompiled/roundtrip-candidates/apollo-protobuf-v6/register-message-experiment.ps1'
& './decompiled/roundtrip-candidates/apollo-protobuf-v6/measure.ps1' -Trial raw-messages
& './decompiled/roundtrip-candidates/apollo-protobuf-v6/finalize.ps1'
& './decompiled/roundtrip-candidates/apollo-protobuf-v6/seal.ps1'
```

These commands are receipts, not instructions to replay completed experiments. The scripts refuse existing completed/partial trial directories. Unique ignored outputs are `fabric-mod/build/apollo-protobuf-v6-{raw-enums,field-initializers,raw-messages}`.

No classfile transformations, metadata stripping, code/frame copying, fake dependencies, dependency downloads, target loading, Git commands or delegation occurred. Writes are confined to the new candidate subtree, this new note and those unique build outputs. Existing adapted tools and all prior evidence remain read-only. There is no serialization, runtime, JVM type-flow, linkage, original source-text or whole-client equivalence claim. The unchanged strict oracle reports structural mismatches; this workstream makes no gain to the 192 ordinary / 41 adapted baseline.
