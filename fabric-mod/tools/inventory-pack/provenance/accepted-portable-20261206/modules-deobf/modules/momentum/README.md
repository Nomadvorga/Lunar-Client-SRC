# Momentum

Java 17 extraction of inventory ID `momentum`, preserving native ID `MOMENTUM`.
Implementation: [MomentumModule.java](src/main/java/dev/lunarmodules/modules/momentum/MomentumModule.java).

## Source provenance

The authoritative artifact is `D:/projects/Lunar-client-crack/lunar-original.jar`.
`inventory/modules.csv` selects the `vineflower` source below; its SHA-256 was
checked against the inventory and matches:

```text
original owner:
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HHOROIOROHOCRHCRCCCHORRCIORIRI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
mapped owner:
com/moonsworth/lunar/client/p_62/p_09/p_34/Momentum
selected source:
D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower/com/moonsworth/lunar/client/p_62/p_09/p_34/Momentum.java
sha256:
425e52a2ee5c5905ec43440ea849c87a37471000e0a4f3ca7ac056eea024b0ff
```

`D:/Lunar-Client-SRC-deobf-work-20261202/ledger.tsv:4648` records `VERIFIED`,
one class, allowance `synthetic-names`. The rounding helper `C_03187` is
separately `VERIFIED` at ledger line 4647. The readable port is a structural
adaptation; those ledger results describe the selected references.

The workspace's [reference manifest](../../reference/batch-01/manifest.json)
also identifies the exact copied sources, original classfiles and fresh root
disassemblies used here. The shared `C_04309` source has `COMPILE_ERROR` status
and `C_04338` has `MISMATCH` status, so shared frame ordering was checked in
their original bytecode rather than inferred from decompiler output.

| Evidence | Preserved behavior |
| --- | --- |
| `Momentum.<init>()`, selected source lines 20–30 | `false` enabled; option keys/defaults; period 8 with inclusive range 1–50; `(70,46)` TOP_LEFT; HUD `(10,18,22,50,56,62)` |
| `Momentum.m_16368(Z)Ljava/lang/String;`, original name `HHICRHICCCHHHHCHIRORCOHIOIOOOH` | Position minus last-tick position; divisor is double `0.05000000074505806` obtained from `0.05F`; optional omission of Y |
| Same method, original bytecode offsets 159–215 | Gate `(clock-last) >= (1.0/period)*1000.0`; average `(old+speed)/2`; a second clock read stores the update time; no catch-up loop |
| `C_03187` lines 6–10, 30–31 | `nearest/#`, `1Decimal/#.#`, `2Decimal/#.##`, `3Decimal/#.###`; native `DecimalFormat` HALF_EVEN and optional trailing digits |
| `C_04834.m_26246()J` | Live `System.nanoTime()/1000000`; replay `bridge$getSystemTime()` |
| `C_04338.m_15191`, `m_19109`, `m_15365`, `m_19110`; `C_04309.m_21899/m_21901` | Real common string drawing, placement, background, border, bracket colors, text shadow and scalar vertical divisor `1.88F` |
| `C_04309.m_24295`, original bytecode offsets 35 then 55; `C_04338.m_15191` offset 348 | Placement uses the previous frame's dimensions before drawing updates them; initial dimensions are zero |

Mapping evidence is in `mapping.tiny:34059` through the next class owner.
The rounding helper's original owner is the same package with final class name
`OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` (`mapping.tiny:34073`). The two state fields
`OCCHRRIHRHOOHCRHCOOROCCCOOICCR` / `COCCRHOCIIROROHOIHIHIHIHHOIOOC`
map to `f_08936/f_08937` and now `lastAverageMillis/averageVelocity`.

The reference unit `C_04834` has a ledger compile error unrelated to this clock.
Its original owner is `com/moonsworth/lunar/client/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC`.
The clock was therefore independently checked with static original-JAR `javap
-p -c`: original method `CHICIHRHOIIHOOCCRRIIOCRHRICHCO()J` offsets 14–35
select game time or `nanoTime`, then divide by `1000000L`.

The root method calls `org.joml.Math.sqrt(D)D`. Static inspection of the existing
local `decompiled/roundtrip-candidates/render-math-v11/dependencies/joml-1.10.5.jar`
shows that overload forwarding directly to `java.lang.Math.sqrt(D)D`; the port
uses that JDK operation without a JOML runtime dependency. The original JAR does
not bundle JOML, and the reference manifest does not establish its runtime version.

## Runtime and rendering contract

`Input` carries the actual local player's current/last-tick positions; null
player preserves the source zero-velocity branch. `clock(...)` constructs the
source live/replay clock from explicit providers. The overload taking milliseconds
and a `Locale` provides deterministic fixtures. Enum-default formatting captures
the process format locale at enum initialization, as the reference enum does.

`useGroundSpeed`, `useAverageVelocity`, `rounding`, and the clamped
`setAveragingPeriod` preserve the native option names. Turning averaging off, a
missing player, a backwards clock, or a gap spanning multiple sample periods
does not reset the stored average/time. There is no invented module lifecycle
reset. The preview argument in the original value supplier is unused.

`render` computes the real value and invokes the coordinator's
`dev.lunarmodules.render.TextHudRenderer`, using `HudCanvas`, `HudSettings`,
`HudSize`, `Anchor`, and its real color/border/placement services. This module
needs no special common-renderer extension. Common defaults/ranges are scale
1 (0.25–5), background/brackets/static dimensions/text shadow true, border false,
text and bracket colors -1, background 1862270976, border -1627389952, border
thickness 0.5 (0.5–3). Font metrics and gradient drawing belong to the canvas.

The caller owns effective-enabled state, original debug/editor/world visibility
gates, GUI/DPI scale conversion, placement grid factor, and event registration.
These are explicit shared/adapter dependencies. The module's painter remains
callable while its stored default `enabled` option is false, following CONTRACT.
Native client execution and pixel comparison were not performed. No local
velocity, averaging, or formatting branch remains unsupported.

## Verification

[MomentumModuleTest.java](src/test/java/dev/lunarmodules/modules/momentum/MomentumModuleTest.java)
has a public static main. It compiled against the real shared sources with
`javac --release 17` and passed **56 checks** using only the portable classes.
Fixtures cover the promoted tick divisor, XYZ/ground/absent-player paths,
124/125 ms boundaries, fractional 333/334 ms boundaries, first-sample half
weight, no catch-up, retained state, two clock reads, replay clock selection,
clamped period, all rounding modes and locale, and actual canvas geometry/draws.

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
java -cp $out dev.lunarmodules.modules.momentum.MomentumModuleTest
```
