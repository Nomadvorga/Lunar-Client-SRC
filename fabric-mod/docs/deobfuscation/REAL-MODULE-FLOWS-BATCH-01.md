# Exact deobfuscated flows — batch 01

This document replaces the previous approximate Fabric runtime. It records
what the readable decompiled Lunar sources actually do. It deliberately does
not claim that a generic Fabric substitute is 1:1.

## Crosshair

### Owners

- Apollo declaration: `com.lunarclient.apollo.mods.impl.ModCrosshair`.
- Native parent: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.
- Native child renderer: the same file above, with its generated child id supplied by `create(...)` at lines 342-350.
- Child image/texture lifecycle: `decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java`.
- Legacy Apollo migration: `decompiled/render-complete/readable/com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.

### Native option contract

The child renderer, not the Apollo declaration alone, exposes these native
runtime fields:

- `crosshairMode`: `SIMPLE`, `PRESET`, `CUSTOM`.
- `crosshairThickness`: `1..5`, default `1`.
- `crosshairWidth`: `0..16`, default `4`.
- `crosshairHeight`: `0..16`, default `4`.
- `crosshairGap`: `0..8`, default `0`.
- `crosshairDot`: default `true`.
- `dotSize`: `1..15`, default `3`.
- `crosshairOutline`: default `false`.
- `outlineColor`: packed default `0x88000000`.
- `outlineThickness`: `0..1`, default `0.5`.
- `color`: packed default `0xFFFFFFFF`.
- `crosshairColorVanilla`: default `true`.
- `customScale`: default `false`.
- `crosshairScale`: native scale enum, default `NORMAL`.
- dynamic bow/attack, health shift, and spectator visibility flags.

The old Apollo options are migrated into this native schema by the separate
legacy adapter. `crosshairSize` becomes both `crosshairWidth` and
`crosshairHeight` at adapter lines 81-84; `crosshairThickness` becomes
`dotSize = thickness * 3` at lines 85-87. The adapter also maps dynamic
friendly/enemy colors and preserves `custom_crosshair`. Those are not the same
field names or geometry as the first approximate port.

### Exact render behavior

The child renderer:

1. Rejects spectator rendering unless `visibleInSpectator` is enabled.
2. Loads a generated texture named `lunar:custom_crosshair_<id>`.
3. Generates a `111x111` SIMPLE bitmap using the exact integer loops from
   `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:263-290`.
4. Generates a `37x37` preset/custom bitmap from a 1369-entry bit mask.
5. Generates a separate outline bitmap using `outlineThickness`, then deletes
   old textures on disable or teardown.
6. Applies native scale and dynamic bow/attack/health adjustments before
   drawing a textured quad. It does not draw four generic GUI rectangles.

The screenshot supplied by the user is therefore a valid failure report: the
previous implementation used four `DrawContext.fill` arms and omitted the
texture generation, native scale, preset/custom mask, and lifecycle.

## Chunk Borders

### Owner

`decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.

### Exact behavior

- The module owns `toggleChunkBorders`, and the source handles the F3+G key
  chord only on the supported version branch.
- It obtains the current player chunk, world minimum/maximum build heights,
  render position, and a world-render buffer from native providers.
- `grid` draws the current chunk boundary at `x << 4` and `z << 4`.
- `gridSize` controls the spacing of the repeated vertical grid lines.
- `gridLineThickness` controls the line buffer thickness.
- `innerCorners` loops the surrounding 3x3 chunk ring, excluding the current
  chunk, using `innerCornerThickness` and `innerChunkCornerColor`.
- `outerCorners` draws the outer ring using `outerCornerThickness` and
  `outerChunkCornerColor`.
- When the camera is inside the build height, the source splits vertical lines
  at camera Y; otherwise it submits the full-height variant.
- On disable it calls the native `setRenderChunkBorder(false)` bridge. This is
  an ownership handoff with Minecraft's debug chunk-border state, not a
  standalone arbitrary box renderer.

The earlier implementation's single generic `VertexRendering.drawBox` for the
current chunk and two surrounding boxes was not equivalent and is not kept.

## Cooldowns

### Owner

`decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java`.

### Exact behavior

- The module stores two maps keyed by item name: a message-fed map and a
  native fallback map.
- Each entry has a duration, an icon provider, and an optional protobuf
  `CooldownStyle` containing four optional colors.
- There are explicit add, remove, and reset operations.
- Entries are removed when their native expiry test reports completion.
- The renderer supports `VERTICAL`/horizontal layout and a configurable text
  position; it computes dimensions from the actual icon and text metrics.
- In `VERTICAL` mode the renderer uses the native fallback map; if that map is
  empty it creates the built-in `CombatTag` (30,000 ms) and `EnderPearl`
  (12,000 ms) entries. In non-vertical mode it uses the message-fed map when
  that map is non-empty and otherwise also falls back. They are not proof that
  a generic Minecraft item cooldown HUD is the correct replacement.

The previous local `ItemCooldownManager` overlay was invented behavior and is
not retained.

## Hitbox

### Owner

`decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.

### Exact behavior

- The module uses the entity render dispatcher's debug bounding-box state.
- It synchronizes the module with the vanilla debug flag and calls the native
  `setDebugBoundingBox(boolean)` bridge on enable/disable.
- The source family predicates are ordered as `Player`, `Item`, `ExpOrb`,
  `ItemFrame`, `Firework`, `WitherSkull`, `Snowball`, `Fireball`, `Arrow`,
  `Projectile`, `Monster`, `Passive`, `Other`, with a legacy `Mob` group.
- Each family has `Show`, `LineWidth`, `LineColor`, and `LookVector` fields.
- `maxDistanceToggle` and `maxDistance` are tested against the player block
  position using squared distance.
- `hitboxLinePattern` is an enum with exact values `SOLID`, `DASHED`, and
  `DOTTED`, including native factors/pattern masks.

The earlier implementation drew every selected entity through a generic
`VertexRendering.drawBox` call and did not preserve debug-state ownership or
line patterns. It is removed.

## Lighting

### Owner

`decompiled/render-complete/readable/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HHIICHROIRHHCIRCIIOCOOHICCRIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.

### Exact behavior

- The source owns a gamma override provider, not a persistent options-file
  mutation.
- Full Bright applies native gamma override `100.0f`.
- Non-full-bright applies the native `brightnessBoost` value.
- Disable removes the gamma override and emits the original warning paths.
- Enabling while shader configuration is active opens the native confirmation
  screen. Confirming disables the active shader path before applying gamma;
  cancelling disables the module.
- The full-bright keybind is `fullBrightToggle` and changes the native option,
  then re-applies the override.

The earlier implementation wrote Minecraft's `GameOptions.getGamma()` value
every tick and treated `brightnessBoost / 10` as a replacement. That is not
the Lunar behavior and is removed.

## Evidence boundary

The audit still reports these five modules as `STATIC_REVIEW_PARTIAL` with
`runtimeProof=false`; the audit flag is not silently upgraded by adding a
Fabric class. The source-backed adapters are now wired into the local runtime,
but exact parity still requires visual/runtime evidence for event ordering,
native bridge ownership, and the remaining Apollo message/provider inputs.
