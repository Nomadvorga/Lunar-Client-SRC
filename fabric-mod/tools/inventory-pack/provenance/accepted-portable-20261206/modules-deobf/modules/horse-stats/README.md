# Horse stats

Portable Java 17 implementation of `HORSE_STATS` in
`dev.lunarmodules.modules.horsestats.HorseStatsModule`, with typed horse/screen
inputs and actual rectangle/text/texture rendering.

Selected source:
`com/moonsworth/lunar/client/p_62/p_09/p_76/HorseStats.java`, SHA-256
`c485c740b44cfee29f3d4ba9d998d01667852faa6ca37bfc7e60bace94751561`.
Exact original owner:
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RCORHCHCCORHIOICHIHCOOHHHOOHHH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
The selected unit is VERIFIED in the original ledger. Unchanged source, inventory
row, ledger evidence, full original/member mapping and fresh static original-JAR
`javap -c -p -s` are retained in [reference/](reference/).

| Source method / owner | Implemented behavior |
| --- | --- |
| `HorseStats.<init>`, `getId`, `m_14855` | enabled=true; `textColor=-12566464`, `speedColor=-13801265`, `jumpColor=-15552755`, `healthColor=-3199699`; speed/jump/health colors belong to `barsColor`. |
| `HorseStats.m_17795` | Only the actual horse inventory screen (`instanceof p_23.p_45.p_66.p_10.C_00511`); obtain its bridge horse; prepare context; draw health, jump, speed in that call order; average their clamped fractions and format score with one decimal. No separate rider/mounted check exists in this method. |
| `HorseStats.m_17796` | Float cast before clamp; raw health range 15–30, jump range 0.4–1.0, speed range 0.1125–0.3375; health display=maxHealth/2; other display values are bridge-converted. Both non-chest and chest geometries, colors, text and real textures are implemented. |
| `p_23.p_87.C_00759` | `bridge$getJumpHeight`, `bridge$getJumpHeightRaw`, `bridge$getSpeed`, `bridge$getSpeedRaw`, `bridge$hasChest` contracts, copied unchanged. |
| `p_23.p_45.p_20.p_40.C_00396.m_01433`, `m_01436`, `m_01438`, `m_01449` | Rectangles with integer endpoints, integer text coordinates, 12x12 full textures, and context preparation callback, translated to required local canvas operations. |

The unchested layout uses `left=screenWidth/2-8`, `top=screenHeight/2-65`.
Each stat's row is `top+2+17*index` (speed 0, jump 1, health 2), with an
84x2 bar starting at `left+2,row+10`. Background is `-1340071904`. The text uses
actual translated printf format strings, configured text color and no shadow.
The score is centered over the 88px region, prefixed with the source literal
`Score: `, at integer-truncated `top-11.5`.

Chest layout draws compact stats from right to left. Width is
`(int)(fontWidth(oneDecimalValue)+8+4)`, gap 3, bar height 1 and background
`-12566464`. The icon is drawn **after** the number, at exactly the number's x
and two pixels above it; the module preserves this overlapping source order.
Resource IDs are `lunar:horse_stats/health_boost.png`,
`lunar:horse_stats/jump_boost.png`, and `lunar:horse_stats/speed.png`.
The unprefixed score sits to the left of the accumulated compact stat widths.
All source fractional-to-integer truncations and NaN behavior remain intact.

These three original icons are provided once by the coordinator under
`../../resources/assets/lunar/horse_stats/`, hash-checked in
`../../verification/resources.json` and included by the shared offline builder.
This module does not duplicate them.

`Horse` requires both raw and converted jump/speed values. This is a real fidelity
boundary: scanning every original JAR class for the bridge method names finds
only the bridge interface and this module caller. Their platform-specific
conversion implementations are absent from this JAR. There is no evidenced
polynomial or raw-to-speed constant to port. The adapter must supply the actual
`bridge$getJumpHeight()` and `bridge$getSpeed()` outputs as well as their raw
attributes; the portable module never substitutes a guessed formula. Health's
division by two and normalization of all three raw attributes are implemented
locally. `reference/horse-bridge-scan.txt` records the static scan result.

`Input.horseInventoryScreen` must reflect the real screen bridge type, independent
of the player's riding state. Only that true branch requires a nonnull horse.
`Locale` is explicit for deterministic execution; a host supplies
`Locale.getDefault()` to match source `String.format`. `Translations` supplies
the original health/jump/speed format strings. `HudColor` effects are sampled at
offset 0 exactly, and text colors do not use the scalar HUD's minimum-alpha rule.

`Canvas.prepareHorseStats` represents the original pre-draw context operation;
`texture` must draw the real full-resource image. They are required adapter
methods, not optional no-ops. The portable code has no game/native imports or
runtime dependency on a client. A real game screen bridge, translations, horse
attribute conversion provider, font and GPU/texture backend are still integration
work. Recording tests establish draw commands and arithmetic, not screenshot or
native render-state parity.

Run from repository root:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('saturation','pack-display','horse-stats') -OutputRoot ./modules-deobf/modules/saturation/.build/offline
```

`HorseStatsModuleTest` checks the exact source defaults, normalization endpoints,
clamps/NaN, raw-versus-converted values, both bar layouts, health-to-hearts
conversion, score placement, icon paths/order, locale, color sampling, disabled
state and the actual screen gate. Final test output is retained in
`verification/`. Original client/native classes are never executed.
