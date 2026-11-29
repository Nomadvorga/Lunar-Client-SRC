# Text HUD and F3 Display fidelity pass (2026-11-08)

Readable paths are relative to
`decompiled/render-complete/readable/com/moonsworth/lunar/client/`.
`MOD/` stands for `OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/`.

## Feature text and translations

Lunar never hard-codes HUD strings. Modules call
`OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:282-297`, which
resolves `<FEATURE_ID>.info.<key>` (`.../CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java:40-47`)
and builds a cached template with `util/HHCRICOHICCHRIORHROHRICHRCRRCH.java:19,94-120`.
Segment and argument rules are in
`COIRICIRIIORIRCORHOHICHOHHHRHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,CRRRHIIOROHIIOHRHHHRHOHIHCROHC}.java`.

Port: `core/LunarTranslations` reads the bundled original
`translations/<lang>.json` (packaged as `assets/renderhud/web/lang/`) and copies
the regex, segment split and argument appending exactly, including the original
behaviour of swallowing a bare `$`/`%`. Unknown `${name}` variables print `null`, as
in the source when the variable is missing; Lunar's global variable table is not
ported. Language comes from the Minecraft language code when a bundled file
exists, otherwise `en_US`. Lunar's own language setting is not reproduced.

| Module | Source | Before | After |
| --- | --- | --- | --- |
| FPS | `MOD/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:18` + `FPS.info` | reverse `FPS 60` | `FPS: 60` (`reverse` = `FPS: $0`) |
| Memory | `MOD/IHIHROICRRHCROCIIIOOHIIHICORIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:84-96` | `>=75%` used `highMemoryColor` (green) | `>=75%` uses `lowMemColor` (red, "Low Free RAM"), `>=50%` medium, else `highMemColor` |
| Memory | same, line 90 | GB with `Locale.ROOT` | `String.format` default locale |
| Day Counter | `MOD/COOCOOOHIOOOOCHRIRIRORHOHIOCHR/...java:53-54` | ticks clamped at 0 | plain `ticks / 24000`, `day`/`days` keys |
| Clock | `MOD/OOOIOHCCCRHHIIRHHIORRIOIRORICO/...java:18-20,41` | `DateTimeFormatter` | `SimpleDateFormat` (`h:mm`, `h:mm a`, `HH:mm`) |
| Playtime | `util/IIOHIHHOIRROOCCRCRIRCRCRCCCRRI.java` (`CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String,long,...)`) | total hours (`25:00:00`) | hours `% 24` (`1:00:00`) for every hour format |
| Playtime | same, `CHRCRHIHIIIHCRIHHOHHCCCHHHICOC` | `0m5s` under a minute | `5.0s` (rounded to tenths) |
| Coordinates | `COORDINATES.info.biome` | literal `Biome` | translation |

The Playtime option enum offered by Lunar (`timeDisplayOption`) has 13 values;
`EASY_DYNAMIC_1` and `COMPACT_DYNAMIC` exist only in the formatter. The native
settings page now offers the same 13; stored configs with the other two still load.

## Settings pages for Clock, Memory, Day Counter and Playtime

Builder: `IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.
Categories are matched by name and kept in insertion order (lines 50-60, 186-201, 250).
`OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ROHRORIOICHORHHHCRCIIRRHCCCOIR.java:98-101`
runs the module's own options first, then its features, so the text element's
GENERAL/COLOR entries are appended after the module's categories. The HUD element
base (`OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:30,57-58`)
inserts `scale` at index 0, above every category.

Shared text entries (`OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC.java:316-344`):
- GENERAL: Text Shadow; Show Brackets (hidden while Show Background is on);
  Show Background with children Static Background Width, Static Background Height
  (hidden while background is off), Background Width/Height (hidden unless their
  static toggle is on) and a Border toggle holding Border Thickness.
- COLOR: Text Color, Bracket Color, Background Color, Border Color. The last three
  depend on Show Brackets, Show Background and Border, which hides them while the
  toggle is off (dependency handling in the builder, lines 321-353).
- `COCIOCRR…(supplier)` means "hidden while true"
  (`util/RCRCIRCCHIIHOCCRRICHICCCRHRHIH` tri-state for style flags).

Per-module (labels are `settings.<lunarId>` from the bundled `en_US.json`):

| Module | Order | Module entries | Text style |
| --- | --- | --- | --- |
| Clock | SETTINGS, GENERAL, COLOR | `militaryTime` (24 Hour Format), `showAmPm` hidden while 24-hour | default style, static width 46-62 |
| Memory | SETTINGS, COLOR, GENERAL | `displayMode`; COLOR starts with `colorBasedOnUsage` holding `lowMemColor`/`medMemColor`/`highMemColor`; Text Color hidden while it is on | `width=FALSE` |
| Day Counter | SETTINGS, GENERAL, COLOR | `useWorldType` (Use Day Cycle Time) | `width=FALSE` |
| Playtime | SETTINGS, GENERAL, COLOR | `timeDisplayOption` (Display Option, 13 values) | `width=FALSE` |

`width=FALSE` (Memory/Day Counter inner classes, Playtime constructor) removes Static
Background Width and Background Width from the page, and the renderer always uses
text width + 8 (`...OHICCRROROHOORIOHHOIHIHHIRCOHC.java:383-393`). The port previously drew
a fixed 56/80 px background for these three; `LocalHudLayout` now matches.

Port adaptations: an `enabled` row stays first in SETTINGS because the native page
has no header toggle and the in-game smoke test drives it. Port field ids
(`memoryDisplayMode`, `lowMemoryColor`, `playtimeDisplayOption`, ...) are kept for
config compatibility; only the labels come from the Lunar ids. The FPS page still
omits `scale`, which differs from the source order above.

## F3 Display

Owner `MOD/CRHICOOOCRHRIIHHOHHCRHICHIHROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.

- Children, colours and element sets: factory `IORRHOHOIIIHHCRCHHCIRIHHHRCOHR` (lines 229-248).
  Elements render in enum declaration order (`EnumSet`, child class line 400-402),
  e.g. Player Info is Position, Chunk, Biome, Light.
- Element ids/display/reduced-info flags: `.../CRHICOOOCRHRIIHHOHHCRHICHIHROC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java`.
- Providers and exact strings: owner static block lines 284-368 and
  `.../CRHICOOOCRHRIIHHOHHCRHICHIHROC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java`
  (truncating decimal formatter lines 278-317, `XYZ` 3/5/3 places with double
  spaces, `Facing: South +Z (yaw / pitch)`, `Client Light: max (sky sky, block block)`,
  `RAM Usage` + value line, `Java `, `CPU: `, `Display: WxH (vendor)`).
- Target block/fluid: `.../CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,CIOOHHCHIIHOOIIRRIIHHRCOICOIOC}.java`
  (20-block pick, id value line, property lines; empty fluid hidden while `showEmpty` is false).
- Child defaults: `overrideDisplayOptions=true`, own `textShadow=true`,
  `background=true`, `backgroundColor=0x55000000`, label colour from the factory and
  value colour from `matchColors` (owner lines 393-405).
- Drawing: `.../CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java:46-108`:
  per-line background `(x-1, y-1) .. (x-1+w+2, y-1+fontHeight)`, segments alternate
  label/value colours, alignment from the anchor side (`autoAlign`, child class line 406-408),
  child width at least 40 and empty height one font line (lines 274-280).
- Visibility in game: F3 open or `alwaysShow` (child class lines 358-379);
  `onlyMoversInF3` only affects the editor preview. Previously the port showed F3
  Display permanently when `onlyMoversInF3` was off.
- Port bug fixed: F3 state was read by reflecting `showDebugScreen`, which does not
  exist in Yarn 1.21.4 (the method is `shouldShowDebugHud`) and is remapped in
  production, so F3 Display was never visible.

Not verifiable from the supplied JAR (bridge/mixin jars are absent):
- suppression of the vanilla debug text. The port cancels `DebugHud#drawLeftText`
  and `drawRightText` while F3 Display is enabled, based on the feature description
  "Allows you to move and customize the F3 Debug Screen";
- the bridge string preceding the GL version (`CRRRHIIOROHIIOHRHHHRHOHIHCROHC` field 2);
  the port prints `GlDebugInfo.getVersion()` only;
- which entity (player or camera) the bridge uses; the port uses the player.

Still not ported: per-child settings pages and persistence, enter/exit slide
animation, profiler pie chart data, the HUD-manager rule that hides other HUD
modules while F3 is open.
