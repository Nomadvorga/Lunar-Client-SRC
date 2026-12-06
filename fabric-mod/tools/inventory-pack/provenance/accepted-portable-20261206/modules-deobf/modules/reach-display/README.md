**Reach Display — `REACH_DISPLAY`**

Java 17 implementation: [ReachDisplayModule.java](src/main/java/dev/lunarmodules/modules/reachdisplay/ReachDisplayModule.java). The module captures attack/status events, formats the confirmed distance, paints the ordinary text HUD, and exposes the original player-highlight predicate through a typed world-render callback.

The mapped owner is `com/moonsworth/lunar/client/p_62/p_09/p_84/ReachDisplay`. Its original owner is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RIHCHRHCOIHIIOIRIHOROCOCCCROHH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

[ReachDisplay.java](reference/ReachDisplay.java) is the unchanged source snapshot (`VERIFIED`, allowing the ledger's block-layout/synthetic-name differences). Its SHA-256 is `254719f1243b0356fb29b28faf02f92be19c00ddb92b18689796ce017ea1c9d9`. [original-javap.txt](reference/original-javap.txt) was obtained statically with `javap -classpath lunar-original.jar -c -p <original-owner>`. Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. The coordinator's [batch manifest](../../reference/batch-01/manifest.json) preserves source, classfile, and disassembly provenance. No original classes were executed.

| Evidence | Implemented behavior |
| --- | --- |
| `m_18303(EventPreAttackEntity)` | Capture entity ID, supplied event distance, and local-player tick count. An attack alone does not change the displayed distance. |
| `m_18304(C_04539)` | Accept status `2`, matching entity ID, and `ticks - sentTime <= 4`; use `Math.min(interactionRange, capturedDistance)`. The source has neither a lower distance clamp nor a nonnegative-age check. |
| Constructor's `C_04595` lambda | At age `>=80` ticks, or without a player, clear only when the alternating flag is already true; toggle that flag. Attacks/status updates do not reset it. |
| Constructor's HUD supplier | English `DecimalFormat("#.##")`; hide exact zero; otherwise concatenate the translated blocks suffix, or trim/capitalize it and prepend `": "` in reverse mode. |
| `m_18305`, [C_04826](reference/C_04826.java) | Enabled + highlight option, nonnull candidate/local/pointed entity, different local UUID, NPC pass, and pointed UUID equality. No additional reach/distance test. |
| [C_04338](reference/C_04338.java), shared `TextHudRenderer` | Persistent HUD state, centered text by default, brackets without a background, static dimensions only with background, outside border only within the background branch. |

`StringUtil.capitalize` is `substring(0,1).toUpperCase() + substring(1)`. Numeric formatting always uses English symbols; capitalization uses the supplied/default locale, including the source's exception on an empty trimmed translation. The NPC predicate rejects a team containing case-sensitive `npc` or starting `CIT-`, unsupported UUID versions, blank/space-containing names, and `§`. UUID v4 passes; v1 passes only on Hypixel; a player marked self passes the NPC helper.

| Setting | Default / original bounds |
| --- | --- |
| `hud.enabled` | `false` |
| `reverseOrder`, `hideZero`, `highlightAttackablePlayers` | All `false` |
| `highlightColor` | RGBA `(0,1,0,0.3)`, packed ARGB `0x4d00ff00` with the original rounding |
| `hud.x`, `hud.y`, `hud.anchor`, `hud.scale` | `70`, `106`, `TOP_LEFT`, `1` |
| `HUD_SIZE` | Height min/default/max `10/18/22`; width `40/65/72` |
| `background`, `brackets`, `staticBackgroundWidth`, `staticBackgroundHeight`, `textShadow` | All `true` |
| `backgroundWidth`, `backgroundHeight`, `border` | `65`, `18`, `false` |
| `textColor`, `bracketColor`, `backgroundColor`, `borderColor` | `-1`, `-1`, `1862270976`, `-1627389952` |
| `borderThickness`, `textAlignment` | `0.5` (source range `0.5..3`), `CENTER` |

Settings are typed mutable storage; the host settings UI/persistence layer owns the original validation controls. Shared `HudColor` effects, policy overrides, position grid, and anchoring are available through the persistent `HudSettings`. The module retains a single `TextHudRenderer`; reusing the module preserves first-frame and subsequent-frame placement.

The shared renderer follows `C_04309`'s scale-only dispatcher: `canvas.push(0,0,scale)` followed by absolute unscaled font/background coordinates. CENTER keeps `originX + width/2 - textWidth/2` in source order. Relative `Layout.textX/textY` are helper metrics and cannot always reconstruct the exact absolute float arguments. General HUD x/y offsets, all anchors, scale and explicit position grid flow through the persistent settings. Segmented text keeps the font bridge's absolute returned cursor and applies the source shadow correction there.

Host integration requires `LocalPlayer` snapshots (ticks, UUID, interaction range), `PlayerProvider` (local/pointed player and Hypixel status), and the exact `shared_info/blocks` translation including its spacing. Dispatch `onPreAttack`, `onEntityStatus`, and `onTimerEvent` at the corresponding original event boundaries. The timer consumes `C_04595` events, not every game tick. A replay-related one-second dispatch path is preserved in [Ping's C_02695 reference](../ping/reference/C_02695.java), with additional replay emitters; the host owns scheduling and original event gating.

`render` is a low-level painter using the supplied `HudCanvas` font/drawing backend. The host owns enabled/visibility/editor gates. `renderPlayerHighlight` calls the mandatory `PlayerHighlightRenderer` only when the recovered predicate passes. The original call site selecting the world render pass was not established, so this callback is an explicit integration boundary: no world mesh, render state, or hook installation is claimed. The game font, team snapshot extraction, and client event dispatcher are also adapter responsibilities. There is no unresolved pure-logic compilation blocker.

[ReachDisplayModuleTest.java](src/test/java/dev/lunarmodules/modules/reachdisplay/ReachDisplayModuleTest.java) derives expected fixtures from the methods above. It covers inclusive tick bounds, status/ID rejection, range cap, negative age/distance, the alternating reset, number/capitalization/zero formatting, HUD painting, NPC/highlight decisions, and first/settled/right-anchor placement after text width changes. Regressions additionally exercise every anchor and alignment with fractional positive/negative offsets, non-unit scale, explicit position grid, background/bracket modes, and width changes across three persistent frames. A deterministic quantizing font fixture verifies absolute draw arguments, returned cursor/shadow correction and actual `absoluteX+absoluteY` color samples. These tests use the shared renderer without editing shared files or claiming native font measurements.

From the repository root, run the coordinator's offline builder:

```powershell
& modules-deobf/tools/build.ps1 -Modules @('reach-display','ping','server-address') -OutputRoot 'modules-deobf/modules/ping/verification/build'
```

Verified run: `20261204-182406-32dc96cf`, compilation with `--release 17`, **30,108 Reach assertions passed**. All three module suites and the shared HUD suite passed. The saved result report `../ping/verification/build/runs/20261204-182406-32dc96cf/result.json` records source hashes and the portable JAR `../ping/verification/build/runs/20261204-182406-32dc96cf/lunar-modules-portable.jar` in that original checkout run; the durable [verification receipt](../ping/verification/result.json) includes coordinate-review evidence. Only the new portable tests were executed; no client/native code, network requests, downloads, commits, or shared-file edits were performed by this worker.
