**BOSSBAR — portable Java 17 logic and composite HUD renderer.** The entry point is
[Bossbar.java](src/main/java/dev/lunarmodules/modules/bossbar/Bossbar.java).
Keep one module instance across frames: its 182×16 initial dimensions and later
dimensions participate in the following frame's anchor calculation. It depends
only on Java 17 and the shared `Anchor`/`HudPlacement` types.

The inventory maps original owner
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
to `com/moonsworth/lunar/client/p_62/p_09/p_09/Bossbar`. The ledger reports
`VERIFIED`, allowing block layout and synthetic names. Evidence is retained in
[inventory.json](refs/inventory.json), [mapping-unit.tiny](refs/mapping-unit.tiny),
[ledger-unit.tsv](refs/ledger-unit.tsv), [mapped-source.java.txt](refs/mapped-source.java.txt),
[original-owner.javap.txt](refs/original-owner.javap.txt), and
[original-renderer.javap.txt](refs/original-renderer.javap.txt).
The authoritative JAR SHA-256 is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
The mapped source hash is the inventory's
`1e048a141093c11d7b8a752d10776a6cc0e307a25e4ccd88aea88e21e60584fa`.
The [geometry audit](refs/geometry-audit.md) records constructors, anchors,
transforms, padding policies, text/bar spacing and the supporting methods.

The implemented paths follow these owners and methods:

- `Bossbar.<init>`, `m_14855`: exact option names/defaults and conditional bar color.
  `enabled=true` follows `super(true)` through `C_04270.m_17863`,
  `C_04305.m_24270`, and `C_04293.<init>`.
- `Bossbar.m_15230(C_04505)`: enabled-handler vanilla cancellation, including when
  both painting options are off. `interceptVanilla` represents the host's enabled
  subscription; it does not create a new event bus.
- `Bossbar$C_03062.<init>`, `m_15233`: top-center `(0,1)`, initial 182×16 size,
  scale 1 with range 0.5–1.5, Minecraft GUI scale enabled.
- `C_03062.m_15193`, `m_15236`, `m_15237`: list order, lifetime predicate,
  nameless positive-lifetime bars, conditional inclusion, decrement during
  selection, permanent `-1` lifetime, preview bypass. Reuse/copy back `Boss`
  counters when adapting snapshots; painting alone never ages bosses.
- `C_03062.m_15191`, `m_15234`: replay gate, exact preview atlas selection,
  duplicate 182×5 background passes, **183px** foreground, literal
  `EnderDragon`, centered native font, text-color interception, and 182×18 size.
- `C_03062.m_15235`: rich native names, three separate RGB color samples,
  required progress/style bridge call at `y+9`, 19px row stride, shadowed text,
  color resets, and **16px per boss** reported height. Depth translation is
  absent below ordinal 22, −600 at 22–29, float 0.015 at 30, and 1.5 at 31+.
- `C_04309.m_21899/m_21901`, `C_04336.m_21893`: all ten shared anchor choices,
  two-pixel edge insets, bottom-center offsets, persistent prior size,
  and explicit host GUI scale divisor. Original `C_04309` bytecode initializes
  both anchor bases to 2; the recovered switch omits those default arms.
  `HudPlacement` preserves them. `m_21896` rounds to integers with Minecraft GUI
  scaling enabled, otherwise to the required `Canvas.positionGridFactor()`.
- `Rewind.m_19064`, `C_03684.m_19686`: the replay/UI/hide/options truth table.

| Option | Original default |
| --- | --- |
| `renderBar`, `renderBossText` | `true`, `true` |
| `customBossBar` | `false` |
| `barColor` | `-898574` for Lunar version ordinal ≤1; `-1` otherwise |
| `useMinecraftGUIScale` | `true` |
| `x`, `y`, `scale`, `anchor` | `0`, `1`, `1`, `TOP_CENTER` |

`Canvas` is a local composite rendering extension: it requires texture regions,
depth, rich text metrics/drawing, state restoration, and the native boss-bar
operation. No component is flattened to a string. `ColorSource` can sample the
shared `HudColor`/`ChromaColor` at the supplied unscaled `x+y`; `STATIC_COLORS`
represents the original non-chroma defaults. The shared plain-text renderer is
not suitable for this composite HUD. The coordinator supplies
`resources/assets/lunar/icons/icons.png` (resource ID `lunar:icons/icons.png`).
Vanilla `textures/gui/icons.png` and `textures/gui/bars.png` remain host assets.

The unresolved rendering boundary is exactly `C_00760.m_02130(matrix,x,y,r,g,b)`:
the authoritative JAR contains the interface, not its version implementation.
[original-boss-bridge.javap.txt](refs/original-boss-bridge.javap.txt) and
[class-reference-scan.txt](refs/class-reference-scan.txt) preserve that evidence.
`Canvas.bossBar` must implement native progress interpolation, actual bar
color/overlay textures and clipping using the provided `Boss`/`BarState`.
The port deliberately does not invent a progress clamp, sprite table, or native
style mapping. `Input.bossTextColor` is the result of
`C_00652.m_01846().getBossTextColor(0xFFFFFF)` (or its actual white default),
and `mcVersion` is the Lunar ordinal, not a guessed protocol version.
Host font rasterization, vanilla visibility dispatch, GUI grid measurement, and
GL state are integration responsibilities. These are fidelity limits, not completed
native renderer implementations.

The coordinator's [manifest](../../reference/batch-01/manifest.json) records the
source, owner/nested classfile, and owner disassembly hashes. Local evidence also
retains the nested renderer disassembly. Anchor bytecode and its incomplete
recovered switch are captured in the sibling owned
[scoreboard evidence](../scoreboard/refs/original-hud-position.javap.txt).

[BossbarTest.java](src/test/java/dev/lunarmodules/modules/bossbar/BossbarTest.java)
is a standalone `main`. It checks original bytecode evidence before testing
lifetimes, option precedence, preview textures, bridge payloads, RGB sampling,
layout, depth, replay truth tables, vanilla cancellation, and exceptional state
restoration. It does not execute any original/client/native class and does not
claim pixel parity for the absent version painter.
Regression fixtures cover all ten anchors at noninteger scale, fractional
absolute drawing coordinates, and consecutive frames with retained dimensions.

From the repository root, build all three owned modules with:

```powershell
& modules-deobf/tools/build.ps1 -Modules @('bossbar','scoreboard','tab') `
  -OutputRoot "$PWD/modules-deobf/modules/tab/build/verification"
```

The builder compiles with `--release 17`, runs the three module mains plus the
shared HUD suite, and writes a uniquely named result directory. Tests locate
their local `refs` from repository/module working directories, or accept the
absolute module directory as their sole argument.
