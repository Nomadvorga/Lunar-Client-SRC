**TAB — portable Java 17 settings, key logic, ping and cosmetic render hooks,
with an explicit native list-layout boundary.** The entry point is
[Tab.java](src/main/java/dev/lunarmodules/modules/tab/Tab.java).
There are no external library or shared-renderer dependencies.

Original owner
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HCCHCOOHHRCRCCOROCHHCHRIIRCIRR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
maps to `com/moonsworth/lunar/client/p_62/p_09/p_24/Tab`.
Its ledger status is `VERIFIED` with block-layout and synthetic-name allowances.
The authoritative JAR hash is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the mapped source hash is
`8d7e5432ef6c9a83ede50e03d501a425c9a9c5bb34ff9bb9b26096ae42648b39`.
Use the actual inventory record in [inventory.json](refs/inventory.json) as the
source-hash authority. Also see [mapping-unit.tiny](refs/mapping-unit.tiny),
[ledger-unit.tsv](refs/ledger-unit.tsv), [mapped-source.java.txt](refs/mapped-source.java.txt),
and the independently generated [original-owner.javap.txt](refs/original-owner.javap.txt).
The [geometry audit](refs/geometry-audit.md) distinguishes recovered cosmetic and
ping offsets from the absent native compositor's row/column and text/icon gaps.

The recovered implementations are:

- `Tab.<init>`, `m_14855`: exact settings/defaults and typed configurable key ID,
  default `KEY_TAB`. The host binds it to its player-list key and preserves
  `m_12547(false)` key-dispatch policy. Enabled defaults true via
  `C_04270/C_04305/C_04293`.
- `m_14855` key callbacks (press `m_16080`, release `m_16079` in mapping): screen gate, first
  press activation, repeated press writing the key-framework timestamp to zero,
  and exact release-argument/toggle behavior. This does **not** guess that the
  framework setter is a direct release action. Original `C_02706.m_12558` is
  a plain long-field setter, retained in `refs/key-helper-*`.
- `C_03631.m_19294`: replay-recorder player-list state is `active` when enabled,
  native player-list key state otherwise (`playerListKeyState`). Visibility and
  event timing remain owned by the host.
- `Tab.m_16046`: native small ping font, decimal conversion, right alignment,
  dynamic/static color, shadowed `m_09487` versus unshadowed `m_09493(false,true)`
  rendering, and push/pop. This hook itself does not test ping hiding.
- `m_16047`: negative and zero pings hidden; Skyblock's ping 1 hidden; enabled
  `hidePing`; strict `>500` option **outside** enabled. These precedence details
  are preserved rather than combined into a single enabled gate.
- `m_16048`: `<65`, `<120`, `<250`, and remaining dynamic colors, with negative
  values using `pingNumberColor`.
- `m_16049/m_16050/m_16051`: exact enabled + feature-flag NPC predicate,
  move-self predicate, and right-icons predicate. The unknown native NPC
  classification itself is not replaced with a UUID/name heuristic.
- `m_16042/m_16043`: independent general-logo/general-badge option gates,
  fixed size 8, and badge-only x+1 offset. Neither wrapper tests enabled.
- `m_16044`: GUI-scale/size-based 16/24/32/100 logo resource selection,
  actual tint, optional plus texture, and original `round(v*pixelScale)/pixelScale`
  snapping of the plus size and coordinates. Its static form bypasses general
  option gates exactly as the original does.
- `m_16045`, `C_02862.m_13301`: badge lookup, required texture service,
  animated-image readiness/used marking, animation update, C_04714-specific
  upload, texture draw, decoration-state restoration, and badge-only immediate
  flush. An unready texture skips its draw while the outer badge hook returns
  true, as the original does. Source/helper bytecode is retained in `refs/`.

| Setting | Original default |
| --- | --- |
| `enabled` | `true` |
| `pingRow` | `false` |
| `headerColor`, `footerColor`, `backgroundColor` | `-2147483648` each |
| `rowsColor` | `536870912` |
| `highlightOwnName`, `disableHeader`, `disableFooter`, `hideNPC` | `false` each |
| `nameColor`, `nameShadow` | `-65536`, `true` |
| `pingNumberShadow`, `hidePing` | `false`, `false` |
| `hidePingIfOver500` | `true` |
| `dynamicPingColor`, `displayPingAsNumber` | `false`, `false` |
| `pingNumberColor`, `lowPingNumberColor` | `-171`, `-11141291` |
| `mediumPingNumberColor`, `highPingNumberColor`, `extremePingNumberColor` | `-171`, `-43691`, `-5636096` |
| `showLunarIconsOnRight`, `moveSelfToTop` | `false`, `false` |
| `displayPlayerHead` | `true` |
| `tabKeybind`, `toggleKeyTab` | `KEY_TAB`, `false` |

The original owner is a collection of hooks, **not the native list compositor**.
A read-only scan of every class entry in the authoritative JAR finds four class
references to this owner: module registry, general options, this module, and the
replay recorder. [class-reference-scan.txt](refs/class-reference-scan.txt) stores
the exact entries. None provides the native list ordering or layout algorithm.
The inventory's package has no nested tab HUD class. Thus no source evidence
here establishes native spectator/team/name comparator details, NPC filtering
order, self relocation, player limit/column counts, rich display-name formatting,
header/footer wrapping, row-color interception, highlight placement, head UV/
upside-down rules, icon placement, numeric objective formatting, or animated
hearts/blink/timing/compact-health layout. Claiming those algorithms from generic
Minecraft behavior would exceed this evidence.

The coordinator's [manifest](../../reference/batch-01/manifest.json) independently
records the exact source, owner classfile, and owner disassembly hashes. Local
scans describe direct symbolic owner references; they cannot establish behavior
inside separate native/version dependencies or reflection-loaded integrations.

`VersionLayoutProvider.compose` is therefore a **required external implementation**
of that missing original version compositor. It receives raw typed players and
the recovered option predicates/name settings, and supplies typed ordered columns,
rich text, header/footer panes, head placements, score variants, icon slots, and
explicit texture/UV heart glyphs. `renderPlayerList` throws
`UnsupportedOperationException` if it is missing. There is no generic-table
fallback, guessed sort, invented column limit, fake NPC predicate, or no-op heart
branch. This provider has not been implemented from missing evidence and is the
principal unresolved path; list layout and full tab visual parity remain
**incomplete** until it is supplied from the original version integration.

Given that provider, the integration painter draws real component objects,
player heads, header/body/row/footer fills, number or textured-heart scores,
cosmetic textures, numeric ping or the provided vanilla ping sprites, and handles
the recovered disabling predicates. Its traversal preserves supplied columns
and entry order. This is a rendering implementation for a supplied native layout,
not proof of a recovered layout algorithm. `Canvas` is an explicit local
extension for these rich/texture/head/font/state operations, with required native
rich-text measurement, line height and wrapping for the layout provider. `Policy`
includes module enablement so the adapter can preserve its version's interception
rules, plus the raw numeric-ping and visibility settings needed to reserve ping
space. `Canvas.mcVersion()` supplies the native ordinal: the portable texture
hook preserves float destinations below 30 and independently rounds x/y/width/
height at 30+, after plus-overlay snapping. The canvas must still reproduce
`C_02046.m_09547`'s native pipeline and original UV/bridge arguments. Native sprite assets,
skins, translations, font rasterization, key dispatch and animated texture
resource ownership remain host dependencies. `ColorSource` can use the shared
deterministic `HudColor`/`ChromaColor`; `STATIC_COLORS` represents the exact
non-chroma defaults.

[TabTest.java](src/test/java/dev/lunarmodules/modules/tab/TabTest.java) is a
standalone main testing original-bytecode thresholds, all setting defaults,
key transitions and framework timestamp setter, enabled/feature precedence,
ping draw flags/alignment/colors, cosmetic resolutions/plus snapping, badge
readiness/update/upload, and failure-state restoration. A clearly marked adapter
fixture verifies rich component identity, actual heads/heart sprites, supplied
column order, panel fills and missing-compositor failure. That fixture is
explicitly **not** an oracle for native list or heart-layout fidelity.

Run from the repository root:

```powershell
& modules-deobf/tools/build.ps1 -Modules @('bossbar','scoreboard','tab') `
  -OutputRoot "$PWD/modules-deobf/modules/tab/build/verification"
```

The builder uses `--release 17`, executes only portable module/shared test mains,
and writes unique run output. No original/client/native code is executed, and no
dependencies are downloaded. Tests also accept the absolute module directory as
their sole argument for locating `refs`.
