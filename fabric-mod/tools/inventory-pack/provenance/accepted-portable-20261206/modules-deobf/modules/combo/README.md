# Combo

Java 17 extraction of inventory ID `combo`, preserving native ID `COMBO`.
[ComboModule.java](src/main/java/dev/lunarmodules/modules/combo/ComboModule.java)
ports the three distinct event handlers and real translated HUD drawing.

## Source provenance

Authoritative artifact: `D:/projects/Lunar-client-crack/lunar-original.jar`.
Selected `inventory/modules.csv` source, SHA-256 checked against the inventory:

```text
original owner:
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
mapped owner:
com/moonsworth/lunar/client/p_62/p_09/p_87/Combo
selected source:
D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower/com/moonsworth/lunar/client/p_62/p_09/p_87/Combo.java
sha256:
9c2a65ad0bc886fbed3a9c0edaf29497bb12bc0e39491be01edf45faa9a2d9c2
```

`ledger.tsv:5140` records `VERIFIED`, one class, allowances `block-layout` and
`synthetic-names`. Class/member mappings are at `mapping.tiny:41674`.
Original-JAR `javap -p -c` independently confirmed all three event handlers and
the translated value supplier, including identity, integer overflow, remembered
rejected timestamps and the timeout toggle.

The [reference manifest](../../reference/batch-01/manifest.json) records exact
copied source packages, original classfiles and fresh root disassemblies.
Shared source statuses are `COMPILE_ERROR` for `C_04309` and `MISMATCH` for
`C_04338`; their frame ordering was checked in the original bytecode.

| Mapped method | Original name / evidence | Behavior |
| --- | --- | --- |
| `<init>()V` | selected source lines 21–39 | Disabled default; `(-10,90)` TOP_RIGHT; dimensions `(10,18,22,46,56,62)`; three separate subscriptions |
| `m_19840()V` | `OOIRIIHOCOCOCHOIRHRIHIHCORIRHH`, bytecode offsets 10–25 | Present player with `bridge$wasJustHurt()` clears count alone |
| `m_19841(C_04539)V` | `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, source lines 55–72 | Player entity only, matching the local player's optional last attacker by object identity |
| synthetic `m_19842(...)V` | original overloaded `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, bytecode offsets 0–55 | Require changed last-attacker time, store it before checking `Math.abs(time-ticksExisted)<=4`, then increment |
| synthetic `m_19843(C_04595)V` | `HRIIORRRCCIIHRRIOHOHHIHROCIOHI`, bytecode offsets 9–65 | Absent attacker or age `>=80`: clear only if old toggle true, then invert toggle |
| synthetic `m_19844(Z)Ljava/lang/String;` | `CHHOCHRCRRORIOIHOOCCCHIHRIHROC` | Replay key `combo`; displayed zero uses `noCombo` with zero arguments, otherwise `combo` with displayed integer |

Native fields `RIRIRIRCCHCOOORCCHHCICROIIRRHI`,
`OICIIORRHRHRCOROIIROCIRCRHOCOI`, `IHIIRICIRHRIRIOROCOIOHCRHHRIRR`
map to `f_11389`, `f_11390`, `f_11391`, now `combo`, `timeoutToggle`,
`lastAttackerTick`. The initial Java defaults are preserved, including zero
already being the first deduplication timestamp.

## Events and typed inputs

`PlayerSnapshot` carries exactly the original bridge reads: optional last
attacker, last-attacker time, ticks existed, and was-just-hurt. Null local player
preserves the source early-return branch. Use stable entity wrappers:
`lastAttacker == status.entity` must reflect native object identity, even when
different wrappers compare equal. `PlayerEntity` represents original
`com/moonsworth/lunar/p_23/p_87/p_40/C_00777`, not every living entity.

`onEntityStatus` accepts the original `C_04539` entity-plus-byte event. It does
not count raw mouse clicks, a generic attack command, or arbitrary hurt events.
The source never filters the status byte; both 0 and negative bytes remain
valid when the other conditions pass. Event owner:

```text
com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/COOCOOOHIOOOOCHRIRIRORHOHIOCHR
```

Mapped source `p_67/p_10/p_87/p_10/C_04539.java:7` defines its payload;
`m_25033()` returns the entity and `m_25034()` the byte. `mapping.tiny:53160`
and `ledger.tsv:5939` (`VERIFIED`) record its identity. Shields' unrelated
`m_17221` checks status 29/30, supporting the entity-status interpretation.
No ordinary native constructor producer for this event was found in the inspected
mapped sources or original-JAR Java callsites. Exact injection phase and
game-version bridge semantics remain explicit adapter boundaries.

`onTick` corresponds to `C_04508`, original owner:

```text
com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC
```

`onTimeoutEvent` corresponds to `C_04595`, original owner:

```text
com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/OICHIRCRICRRCCOCCIRIIOCOOHOHCR
```

Those payload-free classes are `VERIFIED` at ledger lines 5909 and 5928.
An inspected Java producer is `C_02695.m_12484(C_04369)V`, selected source
lines 162–172: in its platform render path, it dispatches `C_04595` when wall
time since the prior dispatch is at least 1000 ms. This is producer evidence,
not permission to replace every native producer with a newly invented timer.
The adapter supplies the actual event at source phase/priority 100.
`C_03666.m_19516` can dispatch two `C_04508` events during replay stepping.

The timeout toggle is not reset by a fresh hit, a recent attacker, no local
player, or player hurt. Hurt/timeout do not clear the remembered timestamp.
Arithmetic uses Java `int` subtraction and `Math.abs`, including the MIN_VALUE
overflow branch. Module reenable/world changes do not add invented resets.

## Rendering, providers and fidelity boundary

`Translations.translate` supplies the module's `noCombo` / `combo` catalog
entries and interpolation. `ReplayValues.value` supplies interception with key
`combo`, before selecting the translation. The provider can implement the
original `C_03143.m_15998` live update/recording and playback map lookup;
`ReplayValues.LIVE` explicitly selects live operation. No guessed English
literal or replay count is embedded in the module.

`render` calls the real shared `TextHudRenderer` and common API/core classes.
They supply actual backgrounds, borders, separate bracket colors, text shadows,
source anchors/scale and text placement. Common defaults/ranges are scale 1
(0.25–5), background/brackets/static dimensions/text shadow true, border false,
text/bracket colors -1, background 1862270976, border -1627389952, border
thickness 0.5 (0.5–3). Font rendering/metrics and chroma sampling are canvas/core
dependencies. No module-specific common-renderer extension is needed.

The root mover `C_04309.m_24295` computes placement at bytecode offset 35 and
invokes drawing at offset 55. The painter `C_04338.m_15191` updates dimensions
at offset 348. Thus anchoring uses the previous frame's dimensions, initially
zero, while painting uses the newly measured dimensions. With a 320-pixel
viewport and default -10 X offset, Combo first draws at X=308, then X=252 once
the previous width is 56. A change to 54-pixel text width settles at X=254 on
the following frame. The shared renderer supplies this stateful behavior.

All local event/arithmetic/translation/render branches are implemented. Remaining
boundaries are exact native status/tick producer injection and bridge meanings,
shared effective-enabled/subscription ordering, localization/replay providers,
and common grid/DPI/visibility integration. This module exposes these inputs
rather than substituting a generic successful-hit counter. Original/native
client execution and paired pixel comparison were not performed.

## Verification

[ComboModuleTest.java](src/test/java/dev/lunarmodules/modules/combo/ComboModuleTest.java)
compiled with the real shared sources using `javac --release 17` and passed
**46 checks**. Fixtures cover initial zero timestamp, absent/non-player/equal-
but-distinct entities, identity matches, inclusive +/-4 versus rejected +/-5,
remembered rejected timestamps, unfiltered status bytes, Java int overflow,
hurt reset scope, 79/80 age boundary, two-event toggle and persistence, replay
translation selection, and real canvas commands with source top-right placement
on first, settled and width-changing frames.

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
java -cp $out dev.lunarmodules.modules.combo.ComboModuleTest
```
