# Overlay Mod — batch 02 portable implementation

Java 17, standard JDK only. Public entry point:
[`OverlayMod`](src/main/java/dev/lunarmodules/modules/overlaymod/OverlayMod.java),
ID `OVERLAY_MOD`, initially disabled. Texture algorithms, processor state and
reload scheduling are implemented here. Connecting them to Minecraft remains
coordinator/version work; this is not a runtime or pixel-parity claim.

## Provenance

Authoritative mapped owner:
[`com/moonsworth/lunar/client/p_62/p_09/p_35/OverlayMod`](evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_35/OverlayMod.java).
Original owner and unchanged `VERIFIED` source status are in
[`inventory-row.csv`](evidence/inventory-row.csv). Owner source SHA-256:
`4c67ffd5ed6ddda72e27517ccfc7c222e6af1229a9dfb7fe5825ded1369abedf`.
The statically inspected original JAR SHA-256 is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Local [`sources.json`](evidence/sources.json), [`mapping.tiny`](evidence/mapping.tiny),
[`ledger.tsv`](evidence/ledger.tsv), and [`bytecode`](evidence/bytecode) retain
helper provenance and `javap -p -c -s` evidence, including nested classes.
[`input-receipt.json`](evidence/input-receipt.json) records source-hash checks
and coordinator snapshot state. Evidence was copied/inspected, never executed.
The research-dependent capture scripts are maintenance tools; tests do not run them.

## Recovered method coverage

| Original methods / helpers | Portable implementation |
| --- | --- |
| Owner constructor, `m_14855`, `m_16384`, `m_15415`, `m_16385`, `m_14963` | Exact option keys, scalar defaults/ranges, availability flag, migration suffix and confirmation order, enable/disable processor transitions |
| Owner `m_16386`–`m_16390`, resource `C_04506` listener | Coalesced one-tick changes, ten-tick slider reset, world-absent pause, texture update before chunk reload, successful future completion then required game-thread submission |
| Owner `m_16391`–`m_16393`, `m_16394`–`m_16418`, getters | Glint cancellation, living death-time gate, first-person shield Y delta, armor/self filtering, portal policy, arrows, shadow, fire/fishing scalar arithmetic and other hook values |
| [`C_03188`](evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_35/C_03188.java) `updateState`, `m_16373`–`m_16381` | [`TextureOutlines`](src/main/java/dev/lunarmodules/modules/overlaymod/TextureOutlines.java), CTM method tables, eight edge/corner bits, frame coordinates, thickness scaling, brightening and seeded shine |
| [`C_03189`](evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_35/C_03189.java) `updateState`, `process` | Clear/colored/tinted glass registration, animated strips, alpha threshold, sampled outlines and warning branches |
| [`C_03191`](evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_35/C_03191.java) constructor, `updateState`, `m_16372`, `process` | Ore registration/version gates, deepslate/ancient top names, stone predicate, fixed/sampled colors, coal fallback and optional shine |
| [`C_02834`](evidence/source/com/moonsworth/lunar/client/p_61/p_28/C_02834.java), [`C_02836`](evidence/source/com/moonsworth/lunar/client/p_61/p_28/C_02836.java) `m_13130`–`m_13141`, disable | [`TextureProcessorRegistry`](src/main/java/dev/lunarmodules/modules/overlaymod/TextureProcessorRegistry.java): buffered updater installation, deduplication, reverse dispatch, selected/all/name updates, removals, normalization and Sodium dirty-flag consumption |
| [`C_04767`](evidence/source/com/moonsworth/lunar/client/util/p_28/C_04767.java) indexing/update helpers | [`ConnectedTextureMetadata`](src/main/java/dev/lunarmodules/modules/overlaymod/ConnectedTextureMetadata.java): native property arrays become a portable CTM index; identity caching, first-entry wins, filters, resource-name conversion and version/config gates |
| [`C_02835`](evidence/source/com/moonsworth/lunar/client/p_61/p_28/p_10/C_02835.java) `m_13121`–`m_13124` | [`TextureResourceResolver`](src/main/java/dev/lunarmodules/modules/overlaymod/TextureResourceResolver.java): blockstate/model traversal, resource-stack documents, CTM paths, particle exclusion, source path-splitting quirks and per-name update failures |
| `PerlinNoise`, `SinCosLUT`, `C_04929.m_26617` | [`SeededShine`](src/main/java/dev/lunarmodules/modules/overlaymod/SeededShine.java), source-over ARGB with source float constant and truncation; no external noise library |

[`TextureImage`](src/main/java/dev/lunarmodules/modules/overlaymod/TextureImage.java)
owns copied ARGB pixels, dimensions, sprite name and resource identity. It does
not own a native texture or an upload handle. `process` mutates this portable
image; the required updater must load the original pixels again when restoring.

## Behavior and lifecycle

All settings are exposed by `settings.options()`, with exact source keys and
typed values. `settings.save/load` handles a flat option payload; profile wrapping
and color-effect serialization belong to the coordinator. Glint IDs are `all`,
`inventoryOnly`, `none`. Portal IDs are the source strings `Always`,
`Skyblock Only`, `Never`, distinct from their translation keys.

Glass processes frames last to first. Only alpha **greater than 25** is changed;
outline width is disabled at texture width <=4 and for names containing
`glass_pane_`. Empty samples use RGB238. Sampled glass/ore channels brighten
before and after averaging using integer truncation of division by **0.9**.
Ore stone detection uses average <=165 and per-channel tolerance <=15, with red
halved only for the recovered nether-name predicate. Unsampled coal uses RGB32;
other ores use RGB0. Shine seeds `Random` with the sprite name hash and retains
4096 random floats, four octaves and the original sine-LUT arithmetic.

Call `tick(worldPresent)` at the original tick cadence. Slider edits reset delay
to ten; ordinary edits require at least one tick and cannot shorten an existing
delay. Call `resourceReload(future)` for the successful-completion/game-thread
handoff and call `renderBoundary(...)` for Sodium's deferred chunk reload.
`close()` disables this module and requests restoration by unregistering its
processors. `TextureProcessorRegistry` also exposes the standalone bootstrap
path for an updater installed later; `OverlayMod` requires its updater service
at construction.

## Native limits and coordinator requests

- Supply `Services` for actual atlas update/upload, chunk invalidation,
  game-thread submission, Turbo entity-cache handling and warnings. All portable
  transforms and their ordering remain in this module. Feed resource-stack JSON
  documents and raw OptiFine properties to the portable resolver/index.
- Preserve CTM resource-completion priority `MAX_VALUE` before Overlay's
  `MIN_VALUE` listener. The source updater installation must run on the game thread.
- Install actual mixin/version consumers for hook values. The supplied source
  scan found no concrete callers for fire height, XP override, headless horse,
  custom fishing line/width, fire-overlay disable or pumpkin/spyglass/frost
  getters. [`consumer-search.json`](evidence/consumer-search.json) records all
  10,830 scanned Java files and the narrower matched hook search. This does not
  establish absence from external version modules. No missing geometry is guessed.
- `lunar:barrier_outline` is registered and its image-space transform is
  implemented, but no matching original JAR entry was found. See
  [`barrier-resource-search.json`](evidence/barrier-resource-search.json).
  Its runtime producer/base image is unresolved; no substitute asset was created.
- [`resource-request.json`](evidence/resource-request.json) is empty because no
  owned bundled asset was found. Vanilla/pack texture inputs remain external.
  Shared APIs/tools/resources/reference/inventory were not edited.

## Verification

[`OverlayModTest`](src/test/java/dev/lunarmodules/modules/overlaymod/OverlayModTest.java)
covers defaults/ranges and disabled fallbacks, hook predicates and transforms,
CTM masks/pixels, strip geometry, alpha25/26, width4, sampled/fixed colors, ore
registration, barrier edges, seeded noise operands, option/UI callbacks,
one/ten-tick reload timing, failed resource future, registry buffering/reversal,
Sodium flag consumption, CTM indexing and blockstate/model lookup failures.

Run from this module directory or repository root with the same script:

```powershell
& ./evidence/verify-portable.ps1
# From repository root instead:
& ./modules-deobf/modules/overlay-mod/evidence/verify-portable.ps1
```

The script uses installed JDK17 and the existing builder, selecting only these
three modules. It also packages/extracts a source snapshot without builds, JARs
or classfiles and repeats the build/tests. Builder tests run from each module's
directory and read only local evidence. Durable results and exact counts are in
[`verification.json`](evidence/verification.json),
[`verification.log`](evidence/verification.log),
[`archive-verification.json`](evidence/archive-verification.json), and
[`archive-verification.log`](evidence/archive-verification.log).
Generated output lives under `modules/overlay-mod/build/verification`; historical
artifact/result paths are plain strings in the receipts. These tests validate
portable behavior/commands, not Minecraft or rendered pixels.
