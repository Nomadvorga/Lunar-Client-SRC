# Hypixel Bedwars — portable recovery

Java 17/JDK-only recovery of `HYPIXEL_BEDWARS`, mapped
`com/moonsworth/lunar/client/p_62/p_09/p_66/HypixelBedwars`. The historical parent
unit is **VERIFIED**. Native integration and pixel parity remain unverified.

## Implemented closure

The parent retains its six persistent children and defaults. Only the timers
child starts disabled. Data loading attempts `hypixel/bedwars.json` once;
brand/location transitions preserve cache/reload/reset ordering. Trap alerts
retain the minimum 6500ms lifetime, raw title comparisons, exact sound-version
predicates, custom color selection and cross-module Titles request payloads.

| Portable class | Original recovered methods / helpers | Retained details |
| --- | --- | --- |
| `HypixelBedwars` | parent `m_17373..m_17386`, settings/location consumers | IDs, one-shot load, deferred reload, brand/game/lobby flags, hardcore/food/armor hooks, practice and trap/title policies |
| `Stats` | `HypixelBedwarsStatsChild`, `C_03291`, `C_03292` | armor activation, ordered regex classification, colon exclusion, strictly >1000ms roster refresh, accumulated opponent history, unusual partial resets, ratios/times and HUD groups |
| `Height` | `HypixelBedwarsHeightLimitChild` and anonymous consumers | original parent callback receiver, map normalization/title, distance thresholds, classic/compact layout and darkening sentinel |
| `Resources` | `HypixelBedwarsResourceCounterChild` | 500ms recurring/100ms screen scheduling, partial-count failure behavior, exact ender-chest subtraction, icons and preview values |
| `Upgrades` | `HypixelBedwarsUpgradeDisplayChild`, `C_03306`/`C_03307` | cost arrays, Roman lookup failure, ordered purchases/traps, forge indexing, exclusion persistence, global chat listener and source-specific preview behavior |
| `Team` | `HypixelBedwarsTeamDisplayChild`, member/HUD helpers | scoreboard discovery, name-length ordering, max-health accumulation, skin/hat/version policy, NORMAL/TEXT/MINIMAL shapes and native font-returned endpoint arithmetic |
| `Timers` | `HypixelBedwarsTimersChildHud`, `C_03299`, `C_04802`, `C_02692`, `C_04822` | seven messages, captured UTF-8 packets, map cache, expire-after-write 15 minutes, registry quirks, tick-clock correction/interpolation and source duration formatting |
| `Beds` | `C_03296`, `C_03297` | map/mode/alias color arrays, octants, practice overrides, state/model caches, five quads, exact UV rotations, height-limit texture substitution and version-index registration |
| `Hud` | `C_04309`, `C_04342`, `C_04649..C_04655`, `C_02748` | constructor anchors, raw offsets, scale-only push, composite casts/padding/alignment, color draw endpoints, backgrounds/borders and explicit native matrix/item primitives |

Height is `TOP_RIGHT (0,140)`; resources `TOP_RIGHT (-115,0)`; stats/team
`TOP_RIGHT (0,0)`; upgrades/timers `TOP_LEFT (0,0)`. Height/resources/stats measure
current backgrounds while placement uses previous dimensions. Team/upgrades/
timers also use previous dimensions for backgrounds. Composite size starts at
6, adds row heights with per-step integer casts and measures `max(6+row.width)`.
Left padding is full, centered padding uses integer `padding/2`, right adds none.

Timers preserve `(long)(ticks/20.0*1000.0)`, sync −550ms and display +1550ms.
They are not wall deadlines: the original countdown combines correction, tick
steps and clamped interpolation. Nonrepeating expiry removes only the map entry;
its countdown remains registered. Duplicate IDs similarly do not implicitly
destroy unreachable old clocks. Cleanup reaches only clocks still in the map.
These source quirks are intentional.

## Evidence

- [Parent source](reference/client_p_62_p_09_p_66_HypixelBedwars.java.txt) and
  [original disassembly](reference/client_p_62_p_09_p_66_HypixelBedwars.javap.txt).
- [Height callback proof](HEIGHT-CALLBACK-PROOF.md),
  [native/shared boundary report](BOUNDARIES.md), [resource request](RESOURCE-REQUEST.json).
- [Provenance](reference/provenance.json), [source/class hashes](reference/hashes.json),
  [mapping](reference/mapping-extract.tiny), [ledger](reference/ledger-extract.tsv),
  [UTF-8 original constants](reference/constant-pool.json).

Parent source SHA-256: `08e5024d5079b24574699faec2aaa0a56f754238620c9ab8968aa06bf2831670`.
Class hashes describe original bytes, not text transcripts; the durable evidence
manifest hashes the actual local text. Original classfile decoding confirms
U+2764 hearts, U+2B06 upgrade arrows, U+2714 check marks and U+00A7 formatting.
Console replacement `?` characters from an earlier transcript were corrected;
they do not override original constant-pool values.

## Verify and integrate

From this module directory:

```powershell
& ./verify/RunTests.ps1
```

The selected-three builder and source-archive verifier are documented in the
Hypixel Mod delivery. [Durable receipt](verification/receipt.json),
[test log](verification/test.log), [evidence manifest](verification/evidence-files.json).
Each standalone test is run from its own module directory and independently
from extracted sources without an original binary/research classpath. Generated
build/archive paths are recorded as historical text; `build/` is not exported.

Adapters must supply true event gates/version indices, clocks, game snapshots,
localization, the original three preview UUID inputs, data-root contents and
native rendering/model services. No version labels, original classes, live
network/chat, skins or missing data/assets are guessed. Native model baking is
an explicit boundary; recovered quads, sprites, flags, transforms and cache
policy are local. Tests capture commands/titles/scheduling/vertices/draws and do
not execute the original/client/native code or touch real profiles/configs.
Shared code changes requested: none.
