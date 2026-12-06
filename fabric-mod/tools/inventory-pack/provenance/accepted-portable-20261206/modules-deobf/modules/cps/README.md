# CPS

Java 17 extraction of inventory ID `cps`, preserving native ID `CPS`.
[CpsModule.java](src/main/java/dev/lunarmodules/modules/cps/CpsModule.java) includes
the actual text and separator renderer;
[ClickCounter.java](src/main/java/dev/lunarmodules/modules/cps/ClickCounter.java)
ports the original shared click-list listener.

## Source provenance

Authoritative artifact: `D:/projects/Lunar-client-crack/lunar-original.jar`.
The selected source's SHA-256 was verified against `inventory/modules.csv`:

```text
original owner:
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/COCIOCRRHIIRIROIHICIROOIIHCHIR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
mapped owner:
com/moonsworth/lunar/client/p_62/p_09/p_13/Cps
selected source:
D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower/com/moonsworth/lunar/client/p_62/p_09/p_13/Cps.java
sha256:
887a1da8768820f52416dfa8219f44f2b4522c3d7240d8f58b3f0360d8b7103e
```

`ledger.tsv:4539` is `VERIFIED` for two classes, with allowances `block-layout`,
`bridge-flag`, `synthetic-names`. The nested original renderer is
`<original owner>$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, mapped `Cps$C_03076`.
`mapping.tiny:32103` and `:32115` contain these class/member mappings.

The helper mapped `com/moonsworth/lunar/client/p_49/p_23/C_02671` has original
owner:

```text
com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

Its selected source is the `src/vineflower/` path for that mapped owner;
`ledger.tsv:4160` records `VERIFIED` with `synthetic-names` and
`mapping.tiny:26440` maps its methods. Original-JAR static `javap -p -c` was
also inspected for this helper and the full nested CPS renderer.

The [reference manifest](../../reference/batch-01/manifest.json) records the
copied source packages, exact original classfiles and fresh root disassemblies.
Shared `C_04309`/`C_04338` sources have `COMPILE_ERROR`/`MISMATCH` status;
their frame ordering was verified from the root disassemblies. In
`C_04309.m_24295`, bytecode offset 35 places the HUD before offset 55 draws it;
`C_04338.m_15191` updates width/height at offset 348. The shared renderer thus
anchors using the previous frame's dimensions, initially zero. The separator
uses that frame's origin with the newly measured dimensions, as the source hook does.

| Evidence | Implementation |
| --- | --- |
| `Cps` lines 20–30 | `rightClick=false`, `showCPSText=true`, `reverseText=false`, `ignoreCancelledClicks=false`, `lineColor=-14671840`; changing rightClick clears shared right history |
| `C_03076.<init>/m_15369`, source lines 48–55 | `(10,103)` TOP_LEFT; dimensions `(10,18,22,40,56,62)` |
| `C_02671.m_12343(C_04449)V`, original name `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | Only no-screen `DOWN`; button 0 adds raw left, and adds filtered left only for a present non-using player; button 1 adds right |
| `C_02671.m_12342`, `m_12350(J)Z` | Prune on `C_04508` only; strict `timestamp < System.currentTimeMillis()-1000`; predicate clock read per element |
| `m_12345` / `m_12348` | Clear raw left only / clear right only; accepted-left history survives raw-left clearing |
| `C_03076.m_15366(Z)Ljava/lang/String;`, original name `ORHCIRRHIIIOHOCOOIOIRORIOCCICR` | Exact two-space separator, optional label/space, reverse order, `leftCPS` then `rightCPS` interception even if right is hidden |
| `C_03076.m_15428(...;FFZ)V`, original name `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | After-text separator uses HUD width / `2.04F`, remeasures unbracketed text, raw live left count width, optional reversed label width; 1x9 line and shadow |
| `C_02748.m_12801/m_12802`, `C_02046.m_09605` | Optional color provider receives the original two endpoint positions; second Y endpoint uses rectangle width 1, not height 9; gradient corner order preserved |

The separator's shadow is `(x+0.25, y+height/2-4, 1,9,1862270976)`;
the actual line is `(x-0.5, y+height/2-4.5,1,9,lineColor)`.
`C_04338.m_15191` invokes the hook after the shared background and text.
The port retains absolute-coordinate float arithmetic for these expressions.

## Runtime and rendering contract

Deliver the original mouse event through `ClickCounter.MouseEvent` plus an
actual screen/player/item-use snapshot. `cancelled` and modifiers are carried
but not consulted: the native option called `ignoreCancelledClicks` selects the
non-using-player list; it does not test event cancellation. Right clicks count
without a player and during item use. GUI clicks and releases do not count.
Lists are not opportunistically pruned by getters or rendering. Default time
is wall-clock milliseconds, deliberately independent of Momentum/replay time.

`C_04449` is the cancellable mouse event (`m_24828` button, `m_24829` second
integer, `m_24830` UP/DOWN). Its original owner is:

```text
com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC
```

No ordinary Java constructor producer for native mouse injection was found
in the inspected mapped source; it is an explicit adapter boundary. Dispatch the
event at the matching native phase and priority 100. The source event bus does
not skip cancelled events. No synthesized click/attack-success event is used.

`C_02658.m_12311` makes the native listener a shared singleton, with subscription
ownership managed by dependencies. Inject the same `ClickCounter` into all
consumers when integrating CPS with keystrokes or other CPS users; otherwise
history resets will cease to be shared. Subscribe it while original effective
dependency ownership is active. Disabling it does not itself clear history.
Replay stepping can produce two `C_04508` callbacks in
`C_03666.m_19516`, source lines 89–91: do not deduplicate those callbacks.

`Labels.cps()` supplies localized `C_02295.f_05888` (translation key `cps`).
`ReplayValues.value(key, live)` is called in source order. Integration should
provide `C_03143.m_15998` semantics: live state/recording update, then playback
lookup with live fallback. `ReplayValues.LIVE` explicitly selects live operation.
Rendering repeats both replay calls when rightClick is enabled, while the
separator's left width intentionally remains based on the live counter.

The common `TextHudRenderer` paints actual content/background/brackets/border,
including native dimensions and scalar text placement; the local render method
then draws the separator. Dependencies are the shared API/core/render packages.
`lineColorEffect` uses the shared typed `HudColor` service; the source default
is the integer color above. Native common HUD defaults/ranges remain the shared
ones: scale 1 (0.25–5), background/brackets/static dimensions/text shadow true,
border false, text and bracket colors -1, background 1862270976, border
-1627389952, thickness 0.5 (0.5–3). Font metrics, chroma sampling implementation,
gradient backend, visibility/enabled gates, grid/DPI and event subscription
belong to shared/adapter services. No extra common renderer hook is required.

All local click, formatting and separator branches are implemented. Remaining
integration boundaries are the native input/tick injection phase, shared listener
ownership, localization catalog, and replay recorder/player providers. Client,
native code, and paired visual frames were not executed.

## Verification

[CpsModuleTest.java](src/test/java/dev/lunarmodules/modules/cps/CpsModuleTest.java)
compiled with the actual shared classes under `javac --release 17` and passed
**59 checks**. Evidence-derived fixtures exercise screen/release/button/player/
item-use/cancellation branches, exact 1000/1001 ms expiry, backwards timestamps,
per-element clock reads, independent clear methods, both rightClick transitions,
translation/reverse/label combinations, replay call ordering and repeated
measurement, live/replay separator differences, and real drawing geometry,
shadow/brackets/color-provider paths.

The coordinator's offline builder also passed with the current shared sources:
`& ./modules-deobf/tools/build.ps1 -Modules @('momentum','cps','combo')` from
the repository root. The build report `../../build/runs/20261204-174643-9672ebb2/result.json`
records Java 17 compilation and four passing suites (three modules plus
`SharedHudTest`), with no original classes executed or dependencies downloaded.
All recorded source hashes still matched after the build.

Run from this directory in PowerShell (JDK 17+):

```powershell
$root = (Resolve-Path ../..).Path
$out = Join-Path $PWD 'build/test-classes'
New-Item -ItemType Directory -Force $out | Out-Null
$sources = @('api','core','render') | ForEach-Object {
    Get-ChildItem "$root/$_/src/main/java" -Recurse -Filter *.java | ForEach-Object FullName
}
$sources += Get-ChildItem ./src -Recurse -Filter *.java | ForEach-Object FullName
javac --release 17 -d $out $sources
java -cp $out dev.lunarmodules.modules.cps.CpsModuleTest
```
