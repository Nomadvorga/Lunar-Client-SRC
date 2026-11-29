# Apollo option/common support v5

November 29, 2026. Workstream 2 adds **30 new ordinary strict matches from
30 complete source units**, with **zero adapted additions**. The final manifest is
`fabric-mod/tools/deobfuscation/roundtrip-batches/apollo-options-v5.json`:

```text
selected=30 matched=30 mismatched=0 original_missing=0 unresolved=0 original_only=17402 errors=0 selected_scope=MATCH
```

Manifest SHA256:
`68d2a210957d67fdb86c815c426438845c10ba9ac072a43cda1c51029e4b6d3a`.

The complete source closure and all generated siblings were checked for every
selected file. These particular 31 investigated files each have one original
class and emit one class; there are no discarded nested, anonymous, or synthetic
sibling classfiles. Enum synthetic members remain inside their compared class.

The accepted scope consists of 10 protobuf common descriptor holders, 18 common
protobuf accessor contracts, the common `Icon` base, and the option-support
`ConfigTarget` enum. Descriptor-holder source includes descriptor data, extension
registration overloads, field-accessor construction and static initialization;
it is not counted merely as an empty declaration. The accessor contracts cover
color, cuboids, entity IDs, icons, block/player locations, profiles, sounds,
UUIDs and versions. Generated message implementations and the protobuf runtime
remain original binary dependencies. No serialization implementation, option
container implementation, new math-method parity or target runtime equivalence
is claimed.

## Selection and exclusions

The coordination README and all four earlier Apollo public notes were read.
`selection.json` freezes 31 previously untested raw source units after checking
all source copies in the sealed Apollo v1-v4 scopes. It records every raw and
candidate SHA256, exact original entry, original class SHA256 and class major.
All 31 originals are major 52 and were fully disassembled before compilation.

All **31 candidate files, including the excluded one, remain byte-identical to
raw**. There were no source repairs, annotation removal, metadata manipulation,
lookup views or candidate-only generic transformations. The 155 ordinary and
23 adapted fourth-cycle identity inventories were read and hash-bound; all 30
new identities have zero overlap with both inventories. No historical
`com/lunarclient/apollo/mods/impl` holder or module/API source was selected.

Previously measured option interfaces/containers and annotation-blocked common
values were not retried. The old `Ranges` frame failure and other unchanged
completed measurements were not replayed. Configurate-dependent sources remain
outside this selection at the previously documented missing-local-dependency
boundary; no dependencies were fabricated or downloaded.

## Actual measurements

Exactly **one new exploratory compiler experiment** and **one final registered
subset** were executed, below the shared maximum of three exploratory experiments
plus one new final subset. Each compiler and strict invocation ran once.

| Trial | Sources | Compiler exit | Runner exit | Strict exit | Emitted/compared | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: |
| `raw-support` | 31 | 0 | 1 | 1 | 31 | 30 | 1 | 0 |
| `registered` | 30 | 0 | 0 | 0 | 30 | 30 | 0 | 0 |

The complete rejected observation is:

```text
entry: com/lunarclient/apollo/common/v1/ComponentOrBuilder.class
status: MISMATCH
fact: class/Deprecated
original: <absent>
recompiled: true
original SHA256: 255a9aad2382aa99fbb7a95e33bbedaffc88b5c33c4c778255f50a199c0c969b
recompiled SHA256: 8d470d54fd00824958797c7b6c38ff1f90c154699ee326539ebe74e9bd043161
```

Its raw source annotation is preserved. This was a new supported-parser
measurement with a real attribute difference, not an unsupported-annotation
retry. The source, class bytes, exact original/candidate disassembly, full strict
report and mismatch are retained. The final subset excludes the entire failed
source. No matching fragment of that source is counted.

Actual compiler:

```text
C:/Program Files/Eclipse Adoptium/jdk-8.0.492.9-hotspot/bin/javac.exe
javac 1.8.0_492
SHA256 37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30
```

Installed JDK21 launches the unchanged `OriginalRoundtrip.java` runner. Its real
JDK8 compiler arguments include `-source 8 -target 8 -proc:none -implicit:none
-encoding UTF-8 -g:none`, an empty sourcepath and a 768 MB compiler heap. The
classpath contains only `lunar-original.jar` and the existing local
`decompiled/roundtrip-candidates/events/dependencies/lombok-1.18.30.jar`, with
annotation processing disabled. Lombok supplies `Generated` on `ConfigTarget`.
No release-emulation compiler was substituted.

Protected hashes checked before and after measurements:

```text
lunar-original.jar
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441

RecoveredClassVerifier.java
cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991

OriginalRoundtrip.java
63d7507081512b07ef3a75ca6e31990f6dda38d5fc3199b2fc398333a0cc6a0a

lombok-1.18.30.jar
14151b47582d570b4de16a147ece3bdbd19ace4aee5bde3a5578c87db9ecb998
```

The compiler, JDK21 launcher and JDK8 disassembler identities are also recorded
before/after in the candidate's `protected-hashes.json`.

## Exact accepted entries

All paths below are exact original JAR entries. `evidence/accepted-entries.json`
and `evidence/evidence.json` retain the original and recompiled SHA256 for each.

```text
com/lunarclient/apollo/common/icon/Icon.class
com/lunarclient/apollo/common/v1/AdvancedResourceLocationIconOrBuilder.class
com/lunarclient/apollo/common/v1/BlockLocationOrBuilder.class
com/lunarclient/apollo/common/v1/ColorOrBuilder.class
com/lunarclient/apollo/common/v1/ColorProto.class
com/lunarclient/apollo/common/v1/ComponentProto.class
com/lunarclient/apollo/common/v1/Cuboid2DOrBuilder.class
com/lunarclient/apollo/common/v1/Cuboid3DOrBuilder.class
com/lunarclient/apollo/common/v1/CuboidProto.class
com/lunarclient/apollo/common/v1/EntityIdOrBuilder.class
com/lunarclient/apollo/common/v1/EntityidProto.class
com/lunarclient/apollo/common/v1/IconOrBuilder.class
com/lunarclient/apollo/common/v1/IconProto.class
com/lunarclient/apollo/common/v1/ItemStackIconOrBuilder.class
com/lunarclient/apollo/common/v1/LocationOrBuilder.class
com/lunarclient/apollo/common/v1/LocationProto.class
com/lunarclient/apollo/common/v1/LunarClientVersionOrBuilder.class
com/lunarclient/apollo/common/v1/MinecraftVersionOrBuilder.class
com/lunarclient/apollo/common/v1/PlayerLocationOrBuilder.class
com/lunarclient/apollo/common/v1/ProfileOrBuilder.class
com/lunarclient/apollo/common/v1/ProfileProto.class
com/lunarclient/apollo/common/v1/ResourceLocationIconOrBuilder.class
com/lunarclient/apollo/common/v1/SimpleResourceLocationIconOrBuilder.class
com/lunarclient/apollo/common/v1/SimpleResourceLocationSoundOrBuilder.class
com/lunarclient/apollo/common/v1/SoundOrBuilder.class
com/lunarclient/apollo/common/v1/SoundProto.class
com/lunarclient/apollo/common/v1/UuidOrBuilder.class
com/lunarclient/apollo/common/v1/UuidProto.class
com/lunarclient/apollo/common/v1/VersionProto.class
com/lunarclient/apollo/util/ConfigTarget.class
```

## Durable evidence and execution receipts

Owned root: `decompiled/roundtrip-candidates/apollo-options-v5/`.

- `sources/`: all 31 exact candidate raw copies; compile only the final manifest.
- `selection.json`: source provenance, full original closures, prior-tested
  exclusions, baseline inventory identities and no-overlap guards.
- `evidence/original-jdk8-verbose.txt` and `preparation-invocations.json`: original
  disassembly and its exact command and exit code.
- `evidence/trials/{raw-support,registered}/`: manifest, source-input hashes,
  exact invocation receipt, runner/compiler/verifier logs and exits, expanded
  compiler arguments, source runner report, compact strict report, full strict
  report archive, complete emitted-class archive, candidate disassembly and
  exact emitted entry hashes. The compact JSON omits only the full report's
  `original_only` name array while preserving its count and all selected facts.
- `evidence/registration-basis.json`: complete-source selection and the complete
  failed result, before the final manifest measurement.
- `evidence/source-dispositions.json`: all 31 source dispositions and attempts.
- `evidence/archive-readback.json`: every one of the **61 emitted observations**
  read back from durable ZIP bytes and checked against its strict report hash;
  both full strict reports read back and compact property preservation checked.
- `evidence/evidence.json`: final counts, exact accepted original/candidate
  hashes, complete failed observations, all experiments and limits.
- `protected-hashes.json`, `RESULT.md` and terminal `inventory.json`: protected
  input stability, handoff and every durable owned file's path/size/SHA256.
  The inventory excludes itself and includes this documentation and the new
  manifest. Its SHA256 is returned to the coordinator after sealing.

The executed sequence from the repository root was:

```powershell
& './decompiled/roundtrip-candidates/apollo-options-v5/prepare.ps1'
& './decompiled/roundtrip-candidates/apollo-options-v5/measure.ps1' -Trial raw-support
& './decompiled/roundtrip-candidates/apollo-options-v5/register.ps1'
& './decompiled/roundtrip-candidates/apollo-options-v5/measure.ps1' -Trial registered
& './decompiled/roundtrip-candidates/apollo-options-v5/finalize.ps1'
& './decompiled/roundtrip-candidates/apollo-options-v5/seal.ps1'
```

These are completed evidence receipts, not instructions to replay sealed trials.
The scripts refuse to overwrite completed or partial measurements. The final
measurement used fresh `fabric-mod/build/apollo-options-v5-registered`; the raw
measurement used `fabric-mod/build/apollo-options-v5-raw-support`. Ignored build
outputs are not required for durable evidence because all selected output bytes
and reports have preserved copies outside build.

Writes were restricted to this new candidate subtree, this new note, the new
manifest and the two uniquely owned build directories. There were no Git
commands, subagents, network requests, downloads, target execution/loading,
classfile rewriting, metadata stripping, stubs, oracle changes or edits to old,
shared, module/API, runtime or historical-holder sources.

The acceptance claim is unchanged `resolved-class-structure-v1` equality under
its documented debug/constant-pool policy. It does not establish byte-identical
classfiles, source identity, JVM type-flow or dependency-linkage validity,
whole-client parity or runtime equivalence. Original-only entries are unverified.
