# Source-derived module batch 02

Batch 02 continues the batch-01 discipline: every constant, default and
behavior is copied from the deobfuscated Apollo declarations and native client
owners in `decompiled/render-complete/readable/`, never invented.

## Modules in this batch

1. `freelook` — full option contract plus the complete camera state machine.
2. `toggle-sneak` — option contract only.
3. `nick-hider` — option contract only.
4. `weather-changer` — option contract only.

## Freelook

Sources:

- Apollo declaration `com/lunarclient/apollo/mods/impl/ModFreelook.java`:
  enabled=true, invertPitch=false, invertYaw=false, toggleKeyFreelook=false,
  smoothCamera=true, mode=thirdPerson.
- Native owner `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/
  CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CCIHRCIHIIRIRCCRORROORHRRRICCC/
  OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java` and its mode enum
  `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.

Recovered behavior, ported to `dev.renderhud.modules.freelook.FreelookCamera`:

- The owner key is Left Alt (`KEY_LMENU`, binding id `freelook`).
- `start` refuses while the camera is fixed to the player; it stores the player
  yaw/pitch and the current third-person view value, then writes the configured
  mode's perspective (firstPerson=0, thirdPerson=1, forward=2).
- Mouse deltas are divided by 8 (`ROTATION_DIVISOR`); yaw sign flips on
  `invertYaw`. The pitch sign branch is chosen by game version; the modern
  branch applies `invertPitch ? -1 : 1` and the legacy branch `invertPitch ? 1 : -1`.
- Pitch is clamped to ±90 and yaw is normalized into [0, 360) after each delta;
  a terrain update is scheduled; the event is consumed so the player look never
  changes.
- Any perspective change event stops freelook; `stop` restores the saved
  third-person view value.

The pure state machine is ported and unit-tested; the client-source-set wiring
(a Camera mouse mixin, a Left Alt keybinding and the perspective host) is the
remaining piece before freelook runs in game.

## Toggle-Sneak / Nick-Hider / Weather-Changer

Their Apollo declarations (`ModToggleSneak`, `ModNickHider`,
`ModWeatherChanger`) are present, but the native client owners are outside the
render dependency graph this workspace decompiled. Per the one-to-one gates,
only the option contracts are ported:

- `ModToggleSneak`: enabled=true, toggleSprint=true, sprintKeybindOverride=false,
  toggleSneak=false, sneakKeybindOverride=false, toggleSneakContainer=false,
  doubleTap=true, flyBoost=true, flyBoostAmount=4 in [2, 8].
- `ModNickHider`: enabled=false, hideName=true, hideRealName=true,
  hideOthersNames=false, customSuffix=false, hideLobbyId=false,
  hideOwnSkin=true, useRealSkin=true, hideOthersSkin=false.
- `ModWeatherChanger`: enabled=false, rainStrength=1.0 in [0, 1],
  rainColor=white (Apollo declares `new Color(255, 255, 255)`; stored as a
  packed RGB int), thunderStorm=false, playThunderSound=true,
  lightningFreq=1.0 in [1, 20], lightningRadiusXz=128.0 in [8, 512],
  lightningOffsetY=0.0 in [-64, 64].

Runtime behavior for these three is intentionally not implemented yet; it stays
listed in `REMAINING-MODULE-FLOWS.md` until the owners are recovered.

## LunarTranslations restore

The previous session left `dev.renderhud.core.LunarTranslations` referenced by
`FpsHudLayout`, `PingHudLayout`, `LocalHudRenderData` and its own test, but the
class file itself was missing (8 compile errors). The class is restored with
bundles under `assets/renderhud/translations/en_US.properties` and
`ru_RU.properties`. Marker semantics follow the original cached replacement
builder: `$0`/`%1$s` receive arguments, a bare `%` is consumed without output,
`${player}` renders the literal `null` of a missing argument. Label spacing is
source-exact: `shared_info.ms` and `shared_info.blocks` carry a leading space,
`shared_info.cps` does not (the CPS layout appends its own).

## Registry

`LocalModuleRegistry` now lists `freelook`, `nick-hider`, `toggle-sneak` and
`weather-changer` when the local runtime reports them.

## Checks

`./gradlew test` — BUILD SUCCESSFUL; the suite includes the new
`FreelookCameraTest` (8 assertions) and `Batch02ConfigStoresTest`
(4 persistence cases) plus the restored `LunarTranslationsTest`.
