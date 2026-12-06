# Hypixel Mod — portable recovery

Java 17/JDK-only recovery of `HYPIXEL_MOD` and its persistent `HYPIXEL_TPS`
child. Original mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_70/HypixelMod`.
The historical parent remains **MISMATCH / code-length**. Passing portable tests
does not promote that status or establish native/pixel parity.

## Recovered behavior

- `HypixelMod.m_17506..m_17514`: format-resource loading, five-position color
  formatting, every-fourth-event levelhead batches, UUID/name/pending caches,
  UUID-v1 signed overflow, response-time settings, nametag insertion, recursive
  autocomplete aliases and party/player candidates, chat suppression and transforms.
- Original IDs/defaults and option strings, message-length validator, entire-handler
  autoGG cooldown return, autoTip/autoWho ordering, MOTD suppression, tab suffix
  removal and partial disconnect cleanup are retained.
- `ComponentLogic`: `C_00148.getTextContent`, `getFirstTextComponent`,
  `containsColoredText`, and `startsWith` traversal. A node's own color is tested;
  prefixes do not use flattened text. Actual Adventure matching/transformation
  and native translated text remain explicit engine calls.
- `Locraw`: `C_02673` scheduling (initial 50, minimum 20, retries 10/20/30 ticks),
  outgoing-command postponement, automated-response suppression, JSON location
  updates, SkyBlock enum mapping/transitions and rich-status payloads. Time is an
  input, and commands/events are captured service requests.
- `Tps`: original warmup, rolling samples, locale formatting, empty-location
  gate, disabled default, `BOTTOM_CENTER_L` origin and shared `TextHudRenderer`.
  Rendering uses `push(0,0,scale)` and absolute unscaled coordinates.

## Evidence and disputed paths

- [Parent source](reference/client_p_62_p_09_p_70_HypixelMod.java.txt) and
  [original disassembly](reference/client_p_62_p_09_p_70_HypixelMod.javap.txt).
- [Mismatch reconciliation](MISMATCH-RECONCILIATION.md) explains both historical
  differences and original early-return layout; the portable code explicitly
  preserves the `String.valueOf(Object)` conversions.
- [Local source/class hashes](reference/hashes.json), [inventory provenance](reference/provenance.json),
  [mapping](reference/mapping-extract.tiny), [ledger](reference/ledger-extract.tsv),
  [UTF-8 classfile constants](reference/constant-pool.json).
- [Native/shared boundaries](BOUNDARIES.md) and [resource request](RESOURCE-REQUEST.json).

The source hash is `690381af688b003d3a0a62b7421daea6e66981db2d97c62590171449ef6638a8`;
the original JAR hash is recorded in provenance. In `hashes.json`, `kind=class`
hashes the original class bytes, **not** the `.javap.txt` file. Text transcript
hashes are in the durable evidence manifest. The classfile scanner never loads
original classes. UTF-8 decoding establishes Mystery Box prefix U+2726, formatting
U+00A7, and a separate literal `?` for the levelhead query prefix. Earlier console
replacement characters are not authoritative constants.

## Verification

From this module directory:

```powershell
& ./verify/RunTests.ps1
```

From the repository root, select only the assigned three modules:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('hypixel-mod','hypixel-bedwars','quickplay') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/hypixel-mod/build/verification"
& ./modules-deobf/modules/hypixel-mod/verify/VerifyPortable.ps1
```

The latter exports sources/evidence plus shared API/core/render sources, extracts
them under the owned private build root, compiles each module independently with
empty external classpath/sourcepath, runs from each extracted module directory,
and verifies relative evidence hashes/links without original binary or research
paths. [Durable receipt](verification/receipt.json), [test log](verification/test.log),
and [evidence manifest](verification/evidence-files.json) survive omission of `build/`.
Generated build/archive locations in receipts are historical paths, not source-export links.

All transport/chat/resource/font/game behavior is injected. Tests use local JSON,
fake clocks, opaque component fixtures, captured requests and recorded canvas
commands. No original/client/native code is executed, no network/chat is sent,
and no dependencies are downloaded. Bundled autocomplete is absent; an adapter
must supply the exact requested asset. Native integration and visual comparison
remain unverified. No shared edits are requested.
