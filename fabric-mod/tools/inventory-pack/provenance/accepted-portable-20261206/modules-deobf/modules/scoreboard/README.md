**SCOREBOARD — portable Java 17 selection, formatting, layout, and rendering.**
The entry point is [Scoreboard.java](src/main/java/dev/lunarmodules/modules/scoreboard/Scoreboard.java).
Keep the instance between frames because prior dimensions affect anchor
placement. Shared dependencies are `dev.lunarmodules.core.Anchor` and `HudPlacement`.

Original owner
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCIOHOHIHCHRRCORCCHRICCRRHICII/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
maps to `com/moonsworth/lunar/client/p_62/p_09/p_27/Scoreboard`.
The inventory/ledger status is **MISMATCH**, and is not promoted to verified.
The authoritative JAR hash is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the recovered source hash is
`d2e207edc92417c70089e97d4abb957c004333d9123a3143d909916091a591a1`.
See [inventory.json](refs/inventory.json), [ledger-unit.tsv](refs/ledger-unit.tsv),
[mapping-unit.tiny](refs/mapping-unit.tiny), and [mapped-source.java.txt](refs/mapped-source.java.txt).
The [geometry audit](refs/geometry-audit.md) records constructors, all anchors,
transforms, row/text spacing, background extents and border expansion.

The original method set was inspected directly with `javap -p -c -s` against
`lunar-original.jar`, independently of recovered Java. In
[original-owner.javap.txt](refs/original-owner.javap.txt), four static methods
with original names `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`,
`OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`, `CRRRHIIOROHIIOHRHHHRHOHIHCROHC`, and
`CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` all read the inherited `mc` field and return it.
Mapping names are `m_16181`–`m_16184`. The ledger's missing `m_16181/m_16182`
versus extra `access$000/access$100` methods are compiler-generated accessor
naming differences; they contain no additional scoreboard algorithm. The fifth
ledger difference concerns the nested preview title's explicit
`String.valueOf` sequence. The original renderer disassembly confirms the
legacy title `§c§bLunar§r §lClient`. This port reproduces that value without
claiming bytecode equivalence or ignoring the unit's mismatch status.

The implemented source paths and evidence boundaries are:

- `Scoreboard.<init>`, `m_14855`: source option keys/defaults, general/color
  groups, and default enablement through `C_04270/C_04305/C_04293`.
- `Scoreboard$C_03156.m_15193`: font and hide gates before preview; team color
  slot `3+color`; the source's special-version slot-1 branch; the narrow
  `ArrayIndexOutOfBoundsException` fallback; slot 1 fallback; cached objective.
- `C_03156.m_15191`: native or factory-produced preview objective; source
  `Set.of("Steve","Alex","Villager","Enderman")` zero-score preview inputs;
  raw `bridge$getSortedScores` order; null/`#` filtering; the exact
  **unfiltered-count** skip when filtered rows exceed 15; measured versus drawn
  score components; truncated width arithmetic; bottom-up row positions; separate
  header/body backgrounds; text shadow; border; header on the last rendered row;
  and final `rows*fontHeight+10` dimensions. Empty rows render no header/fills.
- `C_03156.m_16185`: team formatting first, then NickHider + hideLobbyID +
  Hypixel gate, original literal regex, first component child, and the additional
  first-child step for ordinal >5. A matching malformed component tree still
  fails at `get(0)` as the original does; no invented replacement string.
- `C_04309.m_21899/m_21901`: all ten anchor choices, default middle-right `(0,0)`,
  scale 1 (0.25–5), two-pixel edge inset, and persistent prior dimensions.
  The recovered switch omits the default top/left bases; original bytecode
  starts each at 2. Shared `HudPlacement` preserves those defaults and the
  original double-viewport arithmetic. `m_21896` aligns placement to the
  required native `Canvas.positionGridFactor()` before drawing.
- `C_03684.m_19685`, `Rewind.m_19064`: replay rendering truth table.
- `C_02748.m_12801/m_12805/m_12811`, `C_02046.m_09606/m_09607`,
  `C_04929.m_26627/m_26601`, `C_04725.lerp`: spatial color sampling, four actual
  border quads extending **2×thickness** outside, clamped vertex interpolation,
  and original channel rounding. Both background endpoint color calls are
  retained even though width is used for both endpoint offsets. Border color
  sampling uses the prior HUD dimensions; `ColorSource.animated(key)` selects
  the original four-sample chroma branch, preserving its endpoint float order.
  With chroma off the border uses the configured color directly, as `get()` does.
  The source's background alpha expression is
  `min(175, alpha/255)`, not an invented opacity cap of 175/255.

The nested HUD's authoritative code is retained in
[original-renderer.javap.txt](refs/original-renderer.javap.txt). Geometry,
color, and lerp helper source snapshots and their original disassemblies are
also in `refs/`; the shared geometry source itself is a mismatch unit, so these
specific helper operations were checked against the original bytecode.
[original-hud-position.javap.txt](refs/original-hud-position.javap.txt) retains
the anchor defaults which were missing from its recovered switch. The
coordinator's [manifest](../../reference/batch-01/manifest.json) independently
records the exact source, owner/nested classfile, and owner disassembly hashes.

| Option | Original default |
| --- | --- |
| `enabled` | `true` |
| `numbers`, `hideScoreboard`, `textShadow`, `border` | all `false` |
| `backgroundColor`, `headerColor` | both `1342177280` (`0x50000000`) |
| `borderColor` | `-1627389952` (`0x9F000000`) |
| `borderThickness` | `0.5`, range `0.5`–`3.0` |
| `x`, `y`, `scale`, `anchor` | `0`, `0`, `1`, `MIDDLE_RIGHT` |

The original option is counterintuitive: **`numbers=false` draws the score**.
When true it suppresses scores and adjusts width with the source's −9 cap/+4
branches. Width still measures `": "` plus the measured native score component
even when scores will be hidden. Do not normalize these behaviors in an adapter.

Typed `Board`, `Objective`, `Team`, `Text`, and `PreviewFactory` boundaries retain
native score ordering, component trees/styles, version-aware score number
formats, and team display formatting. `Canvas` is the local rich-text/gradient
extension; it preserves integer native font height and never flattens a component
for drawing. `ColorSource` accepts a host/shared `HudColor`/`ChromaColor` sampler;
`STATIC_COLORS` covers the exact original defaults. No shared scalar renderer is
substituted for this composite.

The precise unresolved integration paths are native `bridge$getSortedScores`
and `bridge$formatString` implementations, version font rasterization, actual
component translation, and construction of the preview scoreboard. Those are
required typed services, not guessed comparators, team-string concatenation,
or invented sample entries. `specialDisplaySlotVersion` must be supplied from
the exact native comparison against external version-enum constant
`X_00011.IOOHHIHIRCOIRRCRROCHIOHIHHRCCH`; that enum class is absent from the
authoritative JAR, so no Minecraft-version label is guessed here. The host must
invoke this custom HUD in its original enabled/visibility pipeline and handle
vanilla scoreboard replacement; this owner contains no cancellable scoreboard
event registration to recreate. Full visual parity remains unverified.

[ScoreboardTest.java](src/test/java/dev/lunarmodules/modules/scoreboard/ScoreboardTest.java)
is a standalone `main` which checks the original accessor method set, then
selection gates/fallbacks, filtering/trim quirks, measured/drawn component
identity, ordering, widths, geometry, border interpolation, name trees, replay,
preview factory inputs, and persistent placement. It executes no original class.
Geometry fixtures also cover every anchor at noninteger scale, native font
heights other than nine, fractional border thickness, and scale-only dispatch.

From the repository root:

```powershell
& modules-deobf/tools/build.ps1 -Modules @('bossbar','scoreboard','tab') `
  -OutputRoot "$PWD/modules-deobf/modules/tab/build/verification"
```

Tests can also receive the absolute module directory as their sole argument to
find `refs`. Build results and the Java 17 artifact are in the unique run folder
reported by the builder.
