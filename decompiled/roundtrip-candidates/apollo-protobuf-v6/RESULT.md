# Apollo protobuf v6 — terminal result

Date: 2026-11-29. Sixth-cycle workstream 3/15.

**New ordinary entries: `[]` (0). New adapted entries: `[]` (0). Complete matching source units: 0.** No registered passing manifest was created.

| New target compiler experiment | Sources | Original closure | Emitted | Compiler / runner / strict exits | MATCH / MISMATCH / UNRESOLVED |
| --- | ---: | ---: | ---: | --- | --- |
| `raw-enums` | 8 | 16 | 16 | 0 / 1 / 1 | 0 / 16 / 0 |
| `field-initializers` | 8 | 16 | 16 | 0 / 1 / 1 | 0 / 16 / 0 |
| `raw-messages` | 4 | 12 | 0 | 1 / 1 / not invoked | no selected class output |

Exactly three exploratory target compiler invocations were made. The optional final passing-subset compilation was not used because no complete source closure passes. Scripts retain internal failure exits in their receipts even when evidence capture itself exits successfully.

## Complete scope and failures

The eight new protobuf enums are `evnt/v1/{CharacterType,GuiType}`, `limb/v1/{ArmorPiece,BodyPart}`, `packetenrichment/v1/Direction`, `player/v1/EmbeddedCheckoutSupport`, `staffmod/v1/StaffMod`, and `title/v1/TitleType`, all under `com/lunarclient/apollo/`. Each original and emitted closure is exactly the outer class and its anonymous `$1` enum-map implementation. All 16 classfiles were preserved and compared in both trials, with no sibling omitted.

Every enum outer fails on its `forNumber(int)` StackMapTable and the `valueOf(int)` Deprecated attribute; the original has no Deprecated attribute while javac retains the source annotation and emits that attribute. Every anonymous sibling fails on InnerClasses ordering. The second experiment moves the existing enum-map anonymous expression to the field initializer, preserving the original static instruction order as its source hypothesis; it does not fix the failures. All annotations and original/candidate metadata remain intact. No further enum experiment was made.

The four new small message implementation units are `packetenrichment/v1/Miss`, `title/v1/ResetTitlesMessage`, `cosmetic/v1/ResetSpraysMessage`, and `stopwatch/v1/ResetTimersMessage`. Each has three inventoried original classes: outer, `$1` parser and `$Builder`. The batch emits zero classes. Javac reports seven checked-exception errors in `Miss`: three never-thrown catch diagnostics and four unreported checked throws. The other three units were not individually compiled or strictly measured. No exception declarations were fabricated: original verbose disassembly has no Exceptions attributes. The initial proposal to recover lost checked-exception declarations was rejected after that inspection.

## Evidence and limits

Actual compiler: installed JDK8 `javac 1.8.0_492`, executable SHA256 `37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30`. Installed JDK21 launches the unchanged runner and strict verifier. The only target classpath archive is genuine `lunar-original.jar`; no donor, stub, download, implicit source compilation or annotation processor is used.

All 12 raw source identities and 28 original class entries are recorded before their trials. The 192 ordinary, 41 adapted, manual ordinary, and historical 92-holder exclusions are checked. Existing descriptors, accessor contracts, ComponentOrBuilder, and prior Record/type-annotation failures are not recompiled.

`evidence/archive-readback.json` validates 28 original entry hashes, 20 archived source snapshots, all 32 emitted class observations, and both full strict report archives. Compact reports drop only the full `original_only` name array and preserve every other property. The failed message batch has no class archive because its output is empty.

`protected-hashes.json` records 235 before/after input records, all unchanged: selected raw sources, prior source inventories, shared tools, baseline indexes, prior/coordination docs, original JAR, compiler, launcher and disassembler. Preliminary read-only discovery searches and the unselected `common/v1/Uuid.java` inspection were not separately prehashed; they are not compiler inputs or accepted evidence. This is an explicit reconnaissance audit limit, not a claim of a repository-wide pre-work snapshot.

The only source repair is in `evidence/field-initializer-repairs.json`; there are no classfile adaptations. No metadata stripping, original code/frame copying, fake dependencies, target class loading, serialization tests, runtime equivalence claim, Git commands, downloads, delegation or writes outside the owned subtree, new document and unique build directories occurred. The strict policy remains `resolved-class-structure-v1`; no structural equality was obtained.

The matching Fabric note is `fabric-mod/docs/deobfuscation/roundtrip/apollo-protobuf-v6.md`. `evidence/invocation-inventory.json` binds commands and exits to source snapshots, compiler arguments, dependency and tool hashes, reports and archives. `evidence/source-dispositions.json` preserves every failed source scope. `evidence/exact-new-entries.json` explicitly contains empty ordinary/adapted lists. The terminal `inventory.json` includes every owned durable artifact except itself and includes the Fabric note; the optional registered manifest is absent and explained.

Handoff is sealed by `seal.ps1`; no background task or post-handoff write remains.
