# Saturation

Portable Java 17 logic and rendering for `SATURATION` and its source-owned
`SATURATION_HUD_CHILD`. Main class:
`dev.lunarmodules.modules.saturation.SaturationModule`.

The selected inventory source is
`com/moonsworth/lunar/client/p_62/p_09/p_90/Saturation.java`, SHA-256
`07b1fda7d1545e4092d963cbad1c94e96e6266464d1a3eb9e2057b491d8f5582`.
Its exact original owner is
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RRIRRIHICRHRRHORRCIRIRRCRHHROR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`.
The ledger marks it VERIFIED with the allowances preserved in
[reference/ledger.tsv](reference/ledger.tsv). The reference directory contains
unchanged selected source, the child and food helper, inventory row, class/member
mapping, and static `javap -c -p -s` output from `lunar-original.jar`.

| Source owner / method | Implemented behavior |
| --- | --- |
| `p_90.Saturation.<init>`, `getId`, `m_14855` | Parent enabled=true; exact ID; `appleSkinOptions` contains `showSaturationOverlay`, `showAppleskinTooltip`, `showHeldItemHunger`, `showHeldItemSaturation`, all true. |
| `Saturation.m_19892`, `m_19899` | Stateful 0.125 pulse, turn at 1.5/-0.5, clamp times 0.65, reset to zero/direction +1 only when held food cannot be eaten. |
| `Saturation.m_19897` | Actual-food overlay, held hunger and saturation previews, riding checks, three-part Skyblock suppression of the actual overlay only, offset 39, legacy icon rebind. |
| `Saturation.m_19898`, `m_19902`, `m_19903` | 20-point clamps, floor/ceiling icon bounds, 8px spacing/9px sprites, fractional saturation atlas thresholds, bad-effect/version 19 sprites, cancellation per saturation call, per-icon tick-modulus jitter and independent opacity layers. |
| `Saturation.m_19893`–`m_19896` | Tooltip insertion at index 1 of a nonempty list, custom-lore exclusion, two food reads, 20px component, signed oversized multipliers, `x0`, original width vs 7px saturation-spacing distinction, all legacy hunger layer choices and modern sprites. |
| `util.C_04873.m_26442`–`m_26446` | Food/bridge-canEat gate; original food values; Apollo lunar override and report; version 22 legacy-tag/data-component switch; version 26 food/consumable bad-effect switch. `m_26445` really delegates to `m_26444` in this JAR. |
| `p_90.SaturationHudChild.<init>`, `m_19891` | Numeric child's own disabled default, -10/70 TOP_RIGHT position, size `(10,18,22,40,56,62)`, preview `0`, null missing-player value, integer ceiling. Its inherited `brackets=true` option is overridden by the forced-false `C_04307.m_24287(false)` policy. |

The number renderer uses the actual shared `TextHudRenderer`, including its
background, outside border, shadow, anchor, scale, text alignment and color-effect
sampling. A persistent settings object and persistent renderer retain the source
mover's previous-frame dimensions. The forced bracket policy is enforced on
that same object. No shared renderer edits are needed.

`Player` carries actual bridge food level, saturation, riding state and the two
`bridge$canEat(false/true)` results. `Item` carries the actual optional food,
custom-lore/empty flags, lunar overrides from the two data storage forms and
optional consumable bad-effect result. The module performs version selection,
eligibility, override reporting and all display arithmetic itself. It never
guesses creative-mode rules or supplies pretend player/item values.

Call `tick()` on the source tick phase. Call `render(canvas,input,services,random)`
on the source hunger HUD phase. Inject a real `RandomGenerator` (e.g.
`ThreadLocalRandom.current()`) or a deterministic one for verification.
`tooltip` produces a typed component description; `renderTooltip` paints it, and
`insertTooltip` performs the original list insertion. The number child has its
own `numberHud.enabled`; `renderNumber` also enforces its parent and preview gates.

`Canvas.texture` must draw the supplied texture region, source-pixel UVs and
ARGB without adding a replacement icon. `beginOverlay`/`endOverlay`, `flush`,
`bindTexture`, and the distinct tooltip state callbacks represent actual source
render operations. `pushTooltip` translates and then scales, unlike the shared
HUD's scale-before-translation `push`. All are required methods, with no silent
default rendering. `Services` supplies Apollo availability/reporting and the
actual cancellable saturation event. A real host must also supply localization,
font metrics, texture assets and the correct event dispatch phase.

The original AppleSkin image is provided once by the coordinator at
`../../resources/assets/lunar/icons/features/appleskin_icons.png`; its checked
hash is recorded in `../../verification/resources.json`. The offline builder
packages this shared resource. Vanilla food icons/sprites come from the target
game resource provider.

`p_13.p_45.C_02046.m_09553` was also checked against the fresh shared original
bytecode because its overall source unit is marked MISMATCH. The retained
`reference/texture-helper.javap.txt` proves its version-30 integer blit branch.
Overlay positions, source UVs and 9px extents here are integral already; the
portable texture command preserves the same region across that branch.

The numeric child accepts a nullable `Player`; an adapter maps either a missing
player or missing bridge food-stats object to null. Original overlay handlers
are called only in a valid player HUD phase and require a nonnull snapshot.
Generic event registration, Lunar configuration serialization, and Minecraft/GPU
adapters are external integration boundaries. Recording-canvas verification is
not a claim of screenshot or GPU-state parity.

Build and run the three owned modules with the shared offline builder, keeping
its artifacts inside this owned directory:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('saturation','pack-display','horse-stats') -OutputRoot ./modules-deobf/modules/saturation/.build/offline
```

`SaturationModuleTest` uses reference-derived fixed fixtures for pulse endpoints,
icon UV thresholds, clamp/cancellation/riding/Skyblock/canEat gates, legacy and
modern held previews, per-icon jitter, future-food saturation caps, Apollo and
component-version boundaries, signed/zero tooltip layouts, insertion, and the
real shared numeric renderer. Final output is retained in `verification/`.
Only the newly written portable code and recording fixtures execute; original
client/native classes do not execute.
