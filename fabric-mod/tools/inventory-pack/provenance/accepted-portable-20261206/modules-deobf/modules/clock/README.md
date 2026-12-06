# Clock

Java 17 portable implementation: [`ClockModule`](src/main/java/dev/lunarmodules/modules/clock/ClockModule.java).
It retains `SimpleDateFormat`, a lazily allocated reusable `Date`, and the
original cached display string. Rendering uses the shared text HUD API.

## Source evidence

The inventory-selected, VERIFIED Vineflower source is preserved unchanged in
[`reference/C_03309.java`](reference/C_03309.java).

* Original owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
* Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_67/C_03309`.
* Selected input: `D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower/com/moonsworth/lunar/client/p_62/p_09/p_67/C_03309.java`.
* Selected source SHA-256: `e4c6e93c3cfaf7aa5ee1409cf121d7aa60614a4e6511edd0ef8ceb0316e482f8` (copied file hash verified).
* [`reference/original-javap.txt`](reference/original-javap.txt) is a read-only
  `javap -p -c` disassembly from the authoritative `lunar-original.jar`.

The constructor offsets 0–129 establish disabled-by-default, the three patterns
`h:mm`, `h:mm a`, `HH:mm`, `militaryTime=false`, `showAmPm=true`, position
`(-10,10)`, `TOP_RIGHT`, `HudSize(10,18,22,46,56,62)`, and registration of
`C_04595` with `m_17468`. `getId()` returns `CLOCK`.

`m_17468` (original method `ICOIIRIRRICCHHCCHRIHCHIROCOOHO(event)`, offsets
0–120) reuses a Date, assigns `m_24080("time", System.currentTimeMillis())`, then
selects military format first, AM/PM second, and plain 12-hour format last.
The renderer supplier returns `""` while the cached string is null.
`m_16367` returns the literal module-card preview `[09:45 AM]`.
`m_14855` installs a non-eager listener only on `showAmPm`; that listener calls
`m_17468(null)`. The AM/PM option's UI predicate is militaryTime.
`C_02712.m_12569/m_09793` prove equal-value assignment does not notify listeners.

Shared replay/translation base behavior was traced through
`C_04270.m_24080` and `C_03143.m_15998`. Clock has **no translation-template
call**: localized AM/PM and numerals come from Java date formatting. Shared
rendering is `C_04338.m_15193/m_15191`, anchor math is
`C_04309.m_21899/m_21901`, and colors/brackets are `C_02748.m_12797`.

## Implemented behavior and integration

The default constructor captures `Locale.getDefault(FORMAT)` and the default
timezone at construction, as the original `SimpleDateFormat` instances do.
The deterministic constructor accepts a `Locale`, cloned `TimeZone`, wall-clock
`LongSupplier`, and a typed `ValueProvider`. Both `tick(Inputs)` and `update(Inputs)`
are deterministic event entry points; `tick()`/`update()` use the supplied clock.
Every event updates and intercepts time, even within the same minute.

`value()` reads the cache, initially empty. `render` only paints that cache; it
does not read time, format dates or invoke replay interception. Settings setters
retain the original asymmetry: changing militaryTime waits for an event;
changing showAmPm refreshes immediately using the injected wall clock and replay
provider. Reassigning the same AM/PM value does nothing. The callback remains
active when the AM/PM option is hidden by militaryTime. A Settings instance has
one module owner; constructing the portable module represents the original
ready/options-initialized lifecycle phase, with the non-eager callback installed.
`preview()` exposes the original module-card preview, independently of HUD state.

The replay provider receives module ID `CLOCK`, key `time`, and a signed long
epoch time. It supplies recorded time and/or records live changes in the shared
adapter. The `LIVE` provider is explicit passthrough. `lastTimeMillis()` provides
a read-only view of the current Date state. Code and callbacks are intended for
one client thread, matching mutable `SimpleDateFormat`/Date ownership in the source.

No unresolved Clock-specific formatting or cache branch remains. An adapter must
wire the original `C_04595` event at its actual cadence/phase; the module does not
invent a scheduler or equate rendering with that event. Replay storage/recording,
global enablement/game visibility, font/GPU primitives and shared color effects
are external services. Date locale text and timezone transition tables depend
on the host JDK's installed data, just as the original formatter depends on its JDK.
GPU pixel parity has not been measured.

## Verification

From repository root:

```powershell
pwsh -NoProfile -File modules-deobf/modules/clock/test.ps1
```

The script compiles shared API/core/render plus this module and standalone
`ClockModuleTest.main` using `javac --release 17`, then runs it with the installed
JDK. Reference fixtures cover initial suppression, midnight/noon, unpadded and
padded hours, all formatting branches, exact preview, stale military cache,
changed/same AM/PM callbacks, hidden-option callbacks, replay time/key, no render
refresh, lack of minute throttling, cached painting, locale/timezone capture,
cloned timezone ownership, US/Chinese AM/PM strings, half-hour offsets, and both
New York DST transitions. Tests restore process defaults after locale/timezone fixtures.
