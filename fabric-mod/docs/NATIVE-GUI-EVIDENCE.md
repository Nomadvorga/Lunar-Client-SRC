# Native Lunar mod-browser and local HUD-settings recovery

## Identification and provenance

The mod-selection/settings browser is a **native Java screen**, separate from the
WebOSR `/hud` readout. This implementation follows the native screen's constants,
component construction and rendering calls. It is not based on an imagined FPS
options overlay or on the appearance of the web readout.

Source references below are relative to the project directory. To make the
obfuscated names unambiguous, these aliases denote exact directories:

```text
R = ../decompiled/render-complete/raw/com/moonsworth/lunar/client/
N = R/COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/
B = N/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/
C = R/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/
F = R/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/
```

| Original source | Concrete evidence |
| --- | --- |
| `N/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:38–51` | Constructs the browser container; `init()` centers a **492×303** window. |
| `B/OHICCRROROHOORIOHHOIHIHHIRCOHC.java:52–73,235–256` | MODS, SETTINGS, WAYPOINTS tabs; active Mods content; exit icon at `(width−24,8,16,16)`; tabs centered as a group with **8** gaps; profile rows **105×16**; editor button `(8,height−15.5,88,11)`. |
| Same file, `270–316` | Dark translucent panel and header, header separator at **32.5** with thickness **0.5**, 105-wide left profile sidebar, logo `(9,8)`, content `(110,42.5,width−115,height−48)`. |
| `B/CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java:102–129,233–308,462–467` | All/category filters; filter spacing **4**; category/search row at content Y+1, height **14**; two **14×14** view/sort controls on **16** pitches; remaining width for search; **3** columns, **8** card gaps; cards start at content Y+22; large **115×112**, compact **115×22**. |
| `B/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java:20–48` | Filter width is the **localized title-case** spaced caption's font width +16; drawing uppercases that caption. Blue category colors and green New category; height 14. This title-case/uppercase distinction is preserved. |
| `B/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.java:23–35,54–60` | Header caption width +16; letter spacing; 16-high tabs; original text and background ARGB values. |
| `B/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.java:23–37,58–85` | Large card, bottom 20-high enable strip, preceding 20-high Options row, 26×26 feature icon at `(centerX−13,centerY−40)`, gray title at centerY−3, corner radii and card outlines. |
| `B/RRHICHRIRRRCORIIIOICHIOIROCCRO.java:18–49` | Options row border, final 21-unit cog compartment, **9×9** cog, spaced OPTIONS caption. Clicking opens that mod's settings. |
| `B/COIRICIRIIORIRCORHOHICHOHHHRHO.java:18–19,63–67` | Green enabled and red disabled strip colors, hover endpoints, bottom-only rounded corners, spaced ENABLED/DISABLED labels, actual option mutation. |
| `B/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:21–36,46–61,95–118` and `B/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:36–40` | Compact row: body toggle, rightmost 22×22 settings hitbox, 10×10 feature icon at +6,+6, title at +20,+7, 9×9 cog and separator. |
| `B/COCIOCRRHIIRIROIHICIROOIIHCHIR.java:20,54–59` | Blue editor button, letter-spaced small bold caption. |
| `C/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHHIHHHCCHIORIOORIHOICHOORCOOR.java:23–25` and sibling `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:372–421` | Search frame; text inset **16**, Y+3 for a 14-high field, magnifier at +7,+4.5, subdued placeholder/text/icon alpha. |
| `R/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java:21–26` | Release category order New, Hud, Server, Mechanic; Dev is conditional and None hidden. All is prepended by browser code. |
| `R/util/HHCRICOHICCHRIORHROHRICHRCRRCH.java:122–123` | Search normalization: NFD decomposition, remove characters outside `[A-Za-z0-9.]`, lowercase. The port explicitly uses `Locale.ROOT`. |
| `F/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.java:51–67,95–117,155–157,180–185` | Roboto Bold 14 for labels, Bold 10 for editor/profile detail, Medium 13 for search, Light 22 for large card names. |
| `C/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:96–135,174–184` | Original **1048×1048**, 256-glyph Java AWT font atlas, anti-aliasing/fractional metrics, +8 glyph padding, +2 draw inset, half-scale integer advances. The native screen reproduces this algorithm from supplied TTFs. |
| Sibling font renderer `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:108–131,228` | Text origin X−1 and render scale **0.5**. |
| `C/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java:285–295,1342–1349` and `F/RRHICHRIRRRCORIIIOICHIOIROCCRO.java:143` | Default scale `2 / Minecraft GUI scale`; branding graphic is `logo/logo-branding-light-215x33.png`, drawn **107.5×16.5**. |

The independently registered web route is in
`R/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java:27`.
The native browser construction above has its own Java mod list and settings
navigation; it does not obtain its layout from `/hud`.

The [native control ownership map](deobfuscation/NATIVE-SETTINGS-CONTROLS.md)
separately records 13 option-factory-to-row mappings, render/input source sites,
and the main-menu `SETTINGS` route through its exact `Options` bridge interface.
The concrete route implementation and its connection to the general native
settings panel remain unproven; the local FPS header callback described below
does not establish that original route.

### Recovered colors used directly

- Panel outlines `0x601E1E1E`, `0x401E1E1E`; fill `0xB21A1818`.
- Header `0x36000000`; divider `0x20FFFFFF`; sidebar `0x20000000`/`0x40000000`.
- Card background `0x20575757` → hover `0x50676767`; outline `0x20E2E2E2`.
- Enabled `0xAF29D67A` → `0xFF29D67A`; disabled `0xAFDE2152` → `0xFFDE2152`.
- Category blue `0x805788D2` → `0xFF4F94FC`; New `0x804F9400` → `0xFF4F9400`.

## Resource packaging contract

The authorized graphics/font source is `tools/web-runtime/runtime/ui/`.
The screen resolves originals through Minecraft's resource manager at
`renderhud:lunar-ui/<original relative path>`. The integration owner can package
the following unchanged files under **`assets/renderhud/lunar-ui/`**:

```text
fonts/roboto-bold.ttf
fonts/roboto-light.ttf
fonts/roboto-medium.ttf
logo/logo-branding-light-215x33.png
icons/mainmenu/exit-17x17.png
icons/mainmenu/cog-20x20.png
icons/features/fps-52x52.png
icons/features/fps-20x20.png
icons/assets/magnifying-glass-12x12.png
icons/compact-menu-24x24.png
icons/large-menu-24x24.png
icons/sort_icons/alphabetical.png
icons/settings/arrow-left-32x32.png
icons/settings/reset-16x16.png
icons/settings/arrow-right-18x18.png
ui/components/hue_selector.png
ui/components/alpha_selector.png
icons/reset-settings-24x24.png
icons/reset-position-24x24.png
```

No Minecraft font JSON is needed: the screen reads the TTFs and uploads its own
native glyph textures, disposing of them when removed/reinitialized. Java AWT is
already in the JDK; no new dependency is introduced. The panorama uses the
existing `renderhud:textures/menu/panorama` cube faces. Missing optional PNG/TTF
resources have Minecraft text/glyph fallbacks. **Fallbacks change text metrics,
tab widths, icons and appearance**; resource packaging is necessary for fidelity.
Gradle packages these originals unchanged; `verifyDistribution` requires the
native settings adapter/layout and its back/reset graphics in the remapped JAR.

## Implementation and public integration APIs

Native implementation files:

- `src/client/java/dev/renderhud/client/LunarModsScreen.java`
- `src/main/java/dev/renderhud/menu/ModBrowserLayout.java`
- `src/test/java/dev/renderhud/menu/ModBrowserLayoutTest.java`
- `src/main/java/dev/renderhud/menu/NativeFpsSettings.java`
- `src/main/java/dev/renderhud/menu/NativeFpsSettingsLayout.java`
- `src/main/java/dev/renderhud/menu/LunarShapeGeometry.java`
- `src/test/java/dev/renderhud/menu/NativeFpsSettingsTest.java`
- `src/test/java/dev/renderhud/menu/NativeFpsSettingsLayoutTest.java`
- `docs/NATIVE-GUI-EVIDENCE.md`

```java
public LunarModsScreen(Screen parent, Runnable openHudEditor)
public LunarModsScreen(Screen parent, Runnable openHudEditor,
                       Consumer<String> openModuleSettings)
```

The integration owner opens this screen using `MinecraftClient.setScreen(...)`.
Options/cog and the header Settings button enter the native FPS page **in the
same screen instance**, without a WebOSR route/overlay. The Coordinates card's
options button enters the separate native `CoordinatesSettingsScreen`, with this
browser passed as its parent; toggle and settings writes use detached candidates
and the existing atomic config store. The blue Edit HUD Layout
button runs `openHudEditor`, whose return screen is this instance. Back/Esc in
FPS returns to the browser; Esc in the browser or the close icon returns exactly
to `parent`, which may be null. Reopening the same
screen retains its query, category and view, and rereads the live enabled state.

The FPS toggle serializes a **detached copy of every `HudSettings` field**,
changes only `enabled`, then calls
`RenderHudClient.instance().applyAndSave(copy)`. Rendering reads `settings()`
every frame. A failed save leaves the previous configuration active, logs the
error and displays a failure message. No bridge/provider state is fabricated.

`ModBrowserLayout` is independent of Minecraft: its public constructor accepts
viewport width/height, preferred scale, `View`, and a text-width function. Public
`Rect`, `Transform`, `Hit`, `Category`, `View`, `Target`, `Mod`, `fit`, `card`,
`cardSettings`, `cardToggle`, `hitTest`, `installedMods`, `visibleMods`,
`normalizeQuery`, and geometry accessors support deterministic interaction tests.
Drawing and input use the same inverse transform; a small viewport uniformly
downscales the unchanged 492×303 coordinate system and its outer one-unit border.

Search supports typing, click-to-place cursor, navigation/editing, selection and
clipboard through Minecraft's `TextFieldWidget` edit engine, with recovered-font
drawing. Ctrl+F/Tab focus search; typing also focuses it. Enter opens FPS settings
when FPS is among the visible results; a single non-FPS result opens its native
settings page. All and HUD show every installed local module when their queries match;
New/Server/Mechanic show an honest empty state. Hidden cards have no active
hitboxes. Compact view uses the recovered body-toggle/cog split. Sorting is
alphabetic and explicitly reports the local result count.

## Scope differences and remaining visual verification

- There are **ten implemented local browser modules: FPS HUD, Coordinates,
  Clock, Memory, Day Counter, Armor Status, Playtime, F3 Display, Direction HUD and Time Changer**. This is a capability browser, not a claim that
  other Lunar modules or arbitrary Fabric dependencies are implemented.
  Coordinates and the scalar HUDs are native-only local cards: they have
  toggle/persistence and separate native settings pages, but no web settings
  routes or full web editors. All eight local HUD modules are categorized as HUD, never
  spuriously New, Server or Mechanic.
- The original profile list is represented by one local configuration. The
  profile-save area contains a local-state caption. Waypoints is visibly dimmed
  with an unavailable tooltip. Services, staff tools, profile creation, hundreds
  of cards, card reordering and multi-module scrolling are not simulated.
- FPS settings reuse the existing model/validation/persistence; Coordinates uses
  `NativeCoordinatesSettings` and `CoordinatesSettingsScreen`, with the existing
  F7 page and child-state persistence. Clock, Memory and Day Counter use the
  shared `LocalHudSettingsScreen`; Armor Status uses `ArmorStatusSettingsScreen`.
  Playtime is scoped to elapsed time from the current client instance. F3 Display
  and Direction HUD use their source-derived state codecs and native settings
  pages. Time Changer currently updates a local world-time accessor override on
  `END_CLIENT_TICK` and uses its own atomic config; a render-scoped hook is not
  present in `src`. FPS and every advertised local module now open through the
  same Lunar-native settings shell; each page supplies only its source-backed
  option definition and existing persistence adapter. The FPS editor remains a
  separate native drag/release path. This is not a claim that the complete
  Lunar editor/module universe is present.
- Panel/header/sidebar/card/control positions and original ARGB endpoints are
  preserved. Rounded fills, outlines, circles and arrows use source-derived
  fractional mesh vertices through Minecraft's `DrawContext`/GUI buffer. Filled
  radii use the recovered clamp-then-half rule; outline radii use the recovered
  outward one-unit border rule. Hover endpoints are immediate, not animated.
  Tooltips use Minecraft. The dimming/panorama animation need a side-by-side
  in-game comparison. These are not pixel-identical claims.
- The font atlas supports the original 256-character range; unsupported input
  glyphs display `?`. UI labels here use recovered English strings rather than
  the original complete translation service.
- Resource packaging, navigation, live click/drag/save/reopen, font/PNG upload
  and screenshots at 1440×900 passed production smoke on Loader 0.19.5.
  Other GUI scales have geometry tests, not separate graphical smoke evidence.

## Checks

Using the project's Java 21 toolchain and project-local Gradle user home:

```powershell
$env:JAVA_HOME = '<installed JDK 21>'
$env:GRADLE_USER_HOME = "$PWD/.gradle-user"
.\gradlew.bat --offline --no-daemon compileClientJava test
.\gradlew.bat --offline --no-daemon check build
```

Both commands passed with JDK **21.0.11.10**, Gradle **8.14**, Fabric Loom
**1.9.2**, and the project-local `.gradle-user` on 2026-10-17. Final `check build`
compiled the native client, ran **357 JUnit cases**, passed `webBackendChecks`,
and produced the remapped mod and sources JARs. There were **0 failures, 0
errors, 0 skipped tests**. The existing
RenderHudClient deprecation note remains non-fatal. Reports are under
`build/reports/tests/test/` and `build/test-results/test/`.

Layout coverage includes
source dimensions, font-dependent caption sizing, inverse scale/hitbox mapping,
GUI-scale-three physical dimensions, portrait/tiny viewports, compact split-edge
clicks, every action region, hidden-card rejection, immutable installed state,
combined category/search filters, accents/punctuation and Turkish-locale search.
Existing HUD settings persistence tests also exercise config round trips and failed saves;
the screen's actual Minecraft callbacks are exercised by the separate production
smoke, not by JUnit. See `VALIDATION.md` and `evidence/production-0.2.3/`.

## FPS page correction in 0.2.3

The previous FPS OPTIONS callback opened the original **web** `lockerSettings`
overlay with a local category. That was the wrong UI family even though its
controls changed real settings. The normal OPTIONS flow now stays in the native
window, retaining browser category/view/search and using an independent settings
search. The 0.2.3 page adds the recovered GENERAL/COLORS hierarchy, conditional
rows, nested groups and source mesh geometry. Original web bridge handlers remain
for compatibility/backend tests, but are not used to render the native FPS page.

Additional source evidence (same aliases as above; widgets are under
`C/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/`):

| Source | Transferred evidence |
| --- | --- |
| `B/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java:62–70,252–279` | Back asset `arrow-left-32x32`, uppercase spaced title; 100×14 search, reset-settings/reset-position icons, description-height allowance; all within the existing content region. |
| Same file, `282–345` | Option area width minus30, X inset15; half-width components paired in two columns, full-width components flush the current pair; option-reported row height. |
| Same file, `410–462` | Header25 with `0x35000000`, body `0x20000000`, separator `0x20FFFFFF`, title +30,+7, description +6,+28.5, scissor and scrollbar for options. |
| Widget `IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.java:49–71` | Toggle row14, 30×10 rounded track at Y+2, 20×10 ON/OFF thumb with10-unit travel, 36-unit label inset, original green/red/outline colors. |
| Widget `IHIHROICRRHCROCIIIOOHIIHICORIH.java:106–170` | Full-width row14; label left, numeric value around first third, slider right, per-option reset. |
| Widget `IROOICRHIOHHCHCHOCCRCROCRRCOHR.java:122–175` | Slider track height `rowHeight/4`, color `-15066341`; blue round knob radius `rowHeight/3`, color `-11561732`. |
| Widget `CRIHCRIRROOHHOHCCHOCIICHHIRRHR.java:38–79,89–107` | Color hex input, expandable color row, hue/alpha UI; native saturation bitmap114×60. |
| `F/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.java:51–61,101–107,131–142,180–185` | Settings heading Bold18; option labels Light18; description Light12; values Bold10; ON/OFF Bold12, all half-scale atlases. |

### Deliberate local adaptations

- All **18 existing** FPS config fields remain supported by the adapter. The
  native page presents the source-derived visible hierarchy: reverse order,
  GENERAL with Text Shadow/Background, and COLORS with conditional color rows.
  Background expands into static dimensions and nested Border controls. Enabled
  remains on the mod card/F8; position and scale remain in the existing F9 editor.
  This is not a claim that every supplied Lunar version has this exact local FPS
  option set/order.
- Single-line English description/labels/help are local. No new keybind row,
  Zoom behavior, animated chroma, profiles or online operations were added.
- Numeric fields accept exact existing off-step values; slider dragging uses
  the prior web model's min/max/step. Config normalization is unchanged, including
  direct X/Y values above the slider's4096 maximum. Colors remain packed ARGB.
- Palette expansion is80 units, with the recovered114×60 SV plane, hue/opacity
  strips, hex entry and 12 working preset slots. The left chroma block is visibly
  disabled/static and animated chroma, recent and favorite colors are not claimed
  as implemented. This preserves existing color operations, not a pixel-identical
  color picker.
- Invalid numeric/color input stays in the editor without mutating config;
  Enter commits, Esc cancels. Failed save keeps prior live settings and reports
  the error. All other mutations use detached copies and the existing atomic
  `applyAndSave`; the FPS renderer and config schema were not changed.
- Scissor coordinates and input clipping share the same layout transform. Wheel
  scrolling or the proportional scrollbar handles expanded pickers; fixed header
  controls do not move. Closing a picker or filtering clamps the scroll offset.

Production smoke now clicks the source hierarchy toggles, drags the actual border
slider, types numeric/ARGB values (including an invalid number), uses HSV/opacity,
applies a preset, scrolls, filters, returns to the same browser and reopens. It
reads `config/renderhud.json` after mutations and restores its synthetic instance's
original settings.
`04-fps-settings.png` and `05-native-color-picker.png` are real game-framebuffer
captures. They establish the corrected UI flow and visible structure, **not a
pixel-diff against the user's Lunar reference**.
