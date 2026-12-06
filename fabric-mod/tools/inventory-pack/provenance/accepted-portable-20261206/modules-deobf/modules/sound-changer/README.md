# Sound Changer

Portable Java 17 implementation of `SOUND_CHANGER`, owned by
`com/moonsworth/lunar/client/p_62/p_09/p_44/SoundChanger`.
The original inventory and ledger status remains **MISMATCH**.

## Implemented behavior

`SoundChanger` starts disabled and unloaded. Initialization uses the supplied
native registered-sound set, retaining uncategorized entries while omitting
their sliders. It implements dotted category splitting, underscore/word
capitalization, independent modern/legacy mapping caches, partial-result
retention on malformed mapping data, recursive category renaming by source
depth, native HashMap root iteration, groups-before-options sorting and
preorder option traversal. Mapping branch selection is the original unknown
version predicate, not a guessed release label.

Sliders default to 100 and clamp UI input to `[0,100]`. The entry callback uses
`value * 0.01F`, calls the native engine before committing its runtime value,
and runs only when the registry exists and this module is enabled. Ordinary
unchanged values do not dispatch; reload forces Integer callbacks in option
traversal order. The raw entry setter preserves its original lack of clamping.
This is sound-engine control, not a recovered sound mixer or decoder.

Profile persistence implements `sound_settings.txt`, create-then-write-`{}`
ordering, the loaded save gate, per-option codec failures, default omission,
unknown-key retention and version 26 output. Integer decoding performs
`Number.intValue()` before range validation; invalid persisted values preserve
the prior option rather than clamping. Group values require booleans. An I/O
read error still reaches `loaded=true`; initial creation failure returns early;
malformed JSON and migration errors retain the original uncaught boundary.

The applicable migration stages are V0 (`C_02784`) and stage index 23
(`C_02783`). V0 renames the old enabled key and, only when `options` is absent,
renames each registered `<location>_nr`, overwriting an existing destination.
Stage 23 converts string-valued numeric/group options in the root and nested
`options`; it applies for starting versions `<=23`. Negative versions fail;
future versions skip migration. All 26 migrator sources and javap are captured:
the other stages target other module types or HUD components this owner lacks.
The original bundled V0 conversion dictionaries are requested for coordinator
integration; the known Sound Changer enabled spelling is grounded in the
feature dictionary. Its dynamic registered sound option IDs have no entries
in that static options dictionary.

## Original evidence

| Original methods | Responsibility | Evidence |
| --- | --- | --- |
| `SoundChanger.m_16590..m_16593`, `m_14855` | Registry, mappings, groups and sliders | [source](evidence/source/SoundChanger.java), [javap](evidence/bytecode/SoundChanger.javap.txt) |
| `C_03197` constructor, `setVolume` | Category arithmetic and guarded engine callback | [source](evidence/source/C_03197.java), [javap](evidence/bytecode/C_03197.javap.txt) |
| `C_03198.m_16607..m_16612`, `C_03199` | Mapping caches, parsing and recursion | [source](evidence/source/C_03198.java), [javap](evidence/bytecode/C_03198.javap.txt) |
| `C_02716.m_12640..m_12643`, `C_04345` | Native option ordering/traversal | [groups](evidence/source/C_02716.java), [traversal](evidence/source/C_04345.java) |
| `SoundChanger.load`, `m_09395`, `m_16594` | Persistence and profile path | [source](evidence/source/SoundChanger.java), [javap](evidence/bytecode/SoundChanger.javap.txt) |
| `C_02788.m_12948`, `C_02784.m_12924`, `C_02783` | Version loop, overwrite and codec migration | [loop](evidence/source/C_02788.java), [V0](evidence/source/C_02784.java), [stage 23](evidence/source/C_02783.java) |
| `C_02712`, `C_02697`, `Codec`, `JsonOps` | Option dispatch, defaults, int/boolean decoding | [option](evidence/source/C_02712.java), [range](evidence/source/C_02697.java), [codec](evidence/source/Codec.java), [JSON operations](evidence/source/JsonOps.java) |

[owners.json](evidence/owners.json) maps original class identities and pins
source/class-entry hashes; mapping/ledger extracts and static original javap
accompany every owner. [provenance.json](evidence/provenance.json) pins the
original JAR, mapping and ledger. [RECONCILIATION.md](evidence/RECONCILIATION.md)
documents the exact 14-versus-13-instruction mismatch in `m_16594`: explicit
`String.valueOf(Object)` before `File.separator`, retained by `settingsPath`.
The original status has not been promoted because portable tests pass.

## Integration and verification

[INTEGRATION-REQUEST.md](INTEGRATION-REQUEST.md) lists the native sound registry,
engine, version predicate, standard options UI, resource and profile adapters.
No engine, filesystem, file opener or event installation is provided by default.
The module builds the actual option tree; rendering of standard shared sliders,
groups and the `openSoundFile` button remains the existing client UI's job.
There is no custom HUD/world renderer in this owner.
[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) requests exact icons, mappings
and V0 dictionary paths/hashes; assets remain uncopied.

Run from this directory:

```powershell
& ./verification/verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

Both standalone suites use in-memory files and a captured engine. They cover
defaults, tree ordering, mapping/cache failures, numeric operands, callback
order, persistence, migration boundaries, malformed data, lifecycle and missing
services. Evidence classes are read as text, never compiled or loaded.
[verification/FINAL-RECEIPT.json](verification/FINAL-RECEIPT.json) records durable
selected-build, independent-module, extracted-source and integrity results.
Generated paths are historical plain strings. Native runtime and audio parity
have not been tested or claimed.
