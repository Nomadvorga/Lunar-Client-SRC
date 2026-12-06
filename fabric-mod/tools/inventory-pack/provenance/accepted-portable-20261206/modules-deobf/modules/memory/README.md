# Memory

Java 17 portable implementation: [`MemoryModule`](src/main/java/dev/lunarmodules/modules/memory/MemoryModule.java).
It provides typed heap snapshots/providers, exact percentage/MB/GB arithmetic,
replay percentage interception, translated text, and the original specialized
HUD width and color policies using the shared text painter.

## Source evidence

The inventory-selected, VERIFIED Vineflower unit, including its display enum
and specialized renderer, is preserved unchanged in
[`reference/Memory.java`](reference/Memory.java).

* Original owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IHIHROICRRHCROCIIIOOHIIHICORIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
* Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_47/Memory`.
* Selected input: `D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower/com/moonsworth/lunar/client/p_62/p_09/p_47/Memory.java`.
* Selected source SHA-256: `f07d53cc871e37b5159e2006a1bd1389644dcc7c8ada8328f41323414bd51cc8` (copied file hash verified).
* Read-only original-JAR disassembly is retained as
  [`reference/original-javap.txt`](reference/original-javap.txt),
  [`reference/original-renderer-javap.txt`](reference/original-renderer-javap.txt),
  and [`reference/original-text-hud-javap.txt`](reference/original-text-hud-javap.txt).

Constructor and `m_14855` establish disabled-by-default and the options in order:
`displayMode=PERCENTAGE`, `colorBasedOnUsage=false`, `lowMemColor=-65536`,
`medMemColor=-256`, `highMemColor=-16711936`. Enum IDs are `percentage`,
`megabytes`, `gigabytes`. `getId()` returns `MEMORY`.

Renderer `C_03207` (original nested owner suffix
`$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`) constructor establishes position `(-10,50)`,
`TOP_RIGHT`, and a text-color UI predicate tied to colorBasedOnUsage.
`m_15369` establishes `HudSize(10,18,22,46,56,62)`.

`C_03207.m_15366` / original `ORHCIRRHIIIOHOCOOIOIRORIOCCICR(boolean)`:

* Offsets 0–18: total minus free bytes, and max bytes, in Runtime API order.
* Offsets 20–48: `(int)(used * 100L / max)` using Java long arithmetic, then
  `m_24080("memory", percentage)`, stored for rendering.
* Percentage appends `%`; MB uses separate integer divisions by `1048576L`;
  GB uses `String.format("%.2f/%.2f GB", used / 1.073741824E9, max / 1.073741824E9)`.
* Offsets 181–185: `m_24092("memory", formattedString)` with exactly one argument.

`C_03207.m_15364` / original string draw method selects lowMemColor for usage
`>=75`, medMemColor for `>=50`, highMemColor otherwise, or the ordinary textColor
when usage coloring is off. The selected setting's complete color/chroma behavior
is used, and bracketColor remains independent.

`C_03207.m_15370` returns `C_04307.m_24280().m_24285(false).m_24292()`.
`C_04307.m_24285` sets the static-width policy, and `C_04906.FALSE` bypasses the
user predicate. Thus width is **always measured text + 8 with a background**;
neither backgroundWidth nor staticBackgroundWidth can force fixed width.
The saved staticBackgroundWidth option still defaults true and both width options
are unavailable in the original settings UI. Brackets are applied only when
background is off, and then width is the bracketed text's measured width.
Other dimension, background, scalar placement, anchor and bracket primitives
come from `C_04338`, `C_04309`, and `C_02748` in the shared renderer.

## Implemented behavior and integration

`Inputs(totalMemory, freeMemory, maxMemory)` supplies deterministic bytes;
`Inputs.currentRuntime()` samples the portable host Runtime in source order.
Adapters can provide a typed `InputProvider`. `value` obtains, formats and caches
the text and intercepted percentage; `render` performs that step and paints;
`renderCached` paints the prior result without another heap/replay/translation call.
Null/empty translated text does not paint. The original preview boolean has no
effect on heap values.

`ValueProvider` receives module ID `MEMORY`, key `memory`, and the integer
percentage. Only percentage is replaced during replay. MB/GB strings continue
to display live byte counts, while their usage color follows the recorded
percentage. `TranslationProvider` receives `MEMORY`, `memory`, and the final
formatted string. No English localization template is guessed. Source overflow,
signed truncation, int narrowing, percentages outside 0–100, and division by zero
are retained. Percentage calculation occurs before every display-mode branch.
GB formatting uses the current FORMAT locale on every call; a deterministic
locale overload is available for tests and replay adapters.

The module installs `hud.staticBackgroundWidthOverride = text -> false` to
represent the source's forced-FALSE policy. The shared painter evaluates this
policy with the same displayed/bracketed text as the original.
Usage colors expose optional `HudColor` effects in addition to their exact ARGB
defaults. `renderCached` passes the selected ARGB/effect to the shared
`render(canvas, settings, value, width, height, textColor, textColorEffect)`
overload while retaining the persistent `settings.hud` object. It preserves the
ordinary textColor/effect and independent bracket/background/border providers.
The shared renderer keys previous-frame dimensions by that persistent HUD:
`C_04309.m_24295` calculates placement before `C_04338.m_15191` updates width and
height. A new right-anchored HUD therefore first places using zero width, then
each frame uses the preceding painted width. Mode changes and usage-color
toggles retain this history; current width still controls the background drawn
on that frame.
`C_04309.m_24295` pushes and scales without translating the HUD origin. The
shared painter therefore calls `canvas.push(0, 0, scale)` and supplies absolute
unscaled coordinates to text and background drawing. Centered text preserves
the source operation order `x + width / 2 - textWidth / 2`; its scalar baseline
is `y + (height / 1.88f - fontHeight / 2 + 0.5f)`. Returned Layout textX/textY
remain relative helpers for compatibility with callers.

No unresolved Memory-specific arithmetic, mode, threshold or rendering-policy
branch remains. The adapter/shared layer owns localization resources/cache,
replay recording/storage, real game heap collection if different from the host,
enablement/game visibility, font metrics, color-effect generation and GPU
primitives. Pixel parity with the original client has not been measured.

## Verification

From repository root:

```powershell
pwsh -NoProfile -File modules-deobf/modules/memory/test.ps1
```

The script compiles shared API/core/render plus this module and standalone
`MemoryModuleTest.main` using `javac --release 17`, then runs it with the installed
JDK. Fixtures cover exact defaults/keys/enum IDs, integer truncation and long
overflow, zero max in every mode, both unit divisors and rounding, US/German and
current-default locale formatting, replay-only percentage replacement, live MB/GB
during replay, thresholds at 49/50/74/75 and outside 0–100, custom colors/effects,
independent brackets, per-glyph animated colors, dynamic width despite saved
fixed-width options, original padding, dynamic/static height, and cached painting.
Repeated-frame TOP_RIGHT fixtures assert the preceding-width anchor coordinates
and scale-only canvas pushes across percentage/MB/GB width changes, unchanged
frames, and usage-color toggles in both directions. They record actual font-call
coordinates and compare them with source-ordered absolute centered X and scalar
baseline Y, while separately verifying the returned relative Layout helpers.
The regression first failed
against the per-frame settings copies (`x=308` instead of the expected second-frame
`x=282`), confirming it detects lost placement history.
