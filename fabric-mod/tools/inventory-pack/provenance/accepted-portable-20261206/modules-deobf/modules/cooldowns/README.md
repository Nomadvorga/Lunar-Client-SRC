Portable Java 17 implementation of `COOLDOWNS` in [Cooldowns.java](src/main/java/dev/lunarmodules/modules/cooldowns/Cooldowns.java). It includes process-wide entries, editor examples, strict expiry, vertical/horizontal placement, four text positions, optional per-entry Apollo color overrides, real item/texture operations, source ring vertices, and compact dynamic time formatting.

The authoritative original owner is `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC`, mapped to `com/moonsworth/lunar/client/p_62/p_09/p_62/Cooldowns2`. The parent and package ledger rows are `VERIFIED`. [provenance.json](reference/provenance.json) retains SHA-256 values for the authoritative JAR and mapping/ledger. Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

The [class mapping](reference/class-mapping.tsv), [member mappings](reference/mapping-extract.tiny), [ledger extract](reference/ledger-extract.tsv), [mapped sources](reference/mapped), and `reference/*.javap.txt` retain package evidence, including both visual entry subclasses. Bytecode inspection used static `javap -p -c -constants` against `lunar-original.jar`. The coordinator's [batch manifest](../../reference/batch-01/manifest.json) includes original package classfiles and shared helpers. No original class, client, or native rendering code was executed.

| Portable behavior | Original mapped evidence |
| --- | --- |
| Enabled/default options and colors | `Cooldowns2` constructor and field initializers |
| Shared map mutations, numeric/named item resolution | `Cooldowns2.m_17195` through `m_17200` |
| Tick cleanup | `Cooldowns2.m_17193`, `m_17194`; `C_03284.m_17188` |
| Anchor `(0,0) BOTTOM_CENTER_L`, preview selection, examples, layout/color sampling | `Cooldowns2.C_03287` constructor, `m_15191`, `m_17210`, `m_15193` |
| Entry size, icon-before-time guard, ring layers, text placement | `C_03284.m_17183` through `m_17187` |
| Actual item/effect rendering and z restoration | `p_10/C_03286.m_17185` |
| Resource-location icons | `p_10/C_03285.m_17185`; `client/p_13/p_45/C_02046.m_09560` |
| Ring triangle and partial-quad geometry | `client/p_13/p_45/C_02046.m_09569`, `m_09570` |
| Original trigonometric lookup | `client/util/C_04798.m_26115`, `sin`, table initializer |
| Compact dynamic text | `client/util/C_04822.C_04824.COMPACT_DYNAMIC`, `m_26206` |
| Anchor and frame ordering | shared `client/p_62/p_66/C_04309.m_21899`, `m_21901`, `m_24295` |

Defaults are enabled, VERTICAL, text RIGHT, anchor `BOTTOM_CENTER_L`, offset `(0,0)`, scale 1, and colors start `-1722197671`, end `-1710619`, edge `-12566464`, text `-1`. Mode IDs are `vertical` / `horizontal`; text IDs are `left`, `right`, `above`, and `below`. The four `HudColor` effects sample once per rendered frame at position zero before entry dispatch, preserving the original default color sampling. Nullable style components override only their corresponding sampled colors.

Expiry is `startTime < now - length`, retaining equality for a tick. Drawing emits the actual visual first, then suppresses ring/text when remaining time is zero or negative. The default constructor uses a static `HashMap`; the explicit-map constructor permits controlled adapter/test ownership. Editor examples use `CombatTag` / `30000` / `golden_sword` and `EnderPearl` / `12000` / `ender_pearl`, and regenerate only when the entire examples map is empty. Live entry order remains `HashMap` iteration order.

Entry dimensions use the actual font width of `23h59m`: LEFT/RIGHT are `(46+width)×42`, ABOVE/BELOW are `max(42,width)×(46+fontHeight)`. Module layout rounds each cell up and inserts four pixels between entries. Text shadow is always enabled. Below one minute, the formatter rounds to tenths without reselecting the minute branch, so `59950` ms produces `60.0s` and `60000` ms produces `1m0s`.

`CooldownsTest.spacingAudit()` verifies [C_03284.m_17183–m_17187](reference/mapped/C_03284.java), [C_03286.m_17185](reference/mapped/p_10/C_03286.java), and [C_03287.m_17210](reference/mapped/Cooldowns2.java). Each 40-unit icon region starts at entry origin `(+1,+1)`. LEFT adds `textWidth("23h59m")+4` to icon x; ABOVE adds `fontHeight+4` to icon y. Ring center is icon origin `(+20,+20)`, with outer edge radius 21 fitting the 42-unit region. RIGHT text starts at entry `x+46`, BELOW at `y+46`; LEFT/RIGHT baseline is ring center y minus `fontHeight/2`, with no additional baseline correction. The 22.4-unit item is centered in the 40-unit icon region, so its ordinary origin is entry `(+9.8,+9.8)`. Simple/advanced textures center using their actual dimensions and retain their UVs.

For font height 9 and reference text width 36, two entries occupy `82×88` vertically or `168×42` horizontally. With reference width 37.5, cells ceil from 83.5 to 84 before the four-unit gap, producing width 172 for two horizontal entries. The renderer uses `push(0,0,effectiveScale)` and computes entry/icon/text/ring positions from absolute unscaled x/y, matching `C_04309.m_24295` and `C_03287.m_17210` arithmetic. Shared edge 2 and `BOTTOM_CENTER_L`'s `+30` remain in `HudPlacement`; scalar text padding 4 / baseline `1.88f` / multiline `+1` are not invoked by this specialized renderer. Tests exercise nonzero fractional origins, scale 1.5/2, all icon/text positions, cell rounding, and retained placement sizes.

Item rendering preserves the 40-pixel icon region, centered 22.4-pixel item extent, scale 1.4, and z level -200. Texture entries retain simple-icon dimensions or advanced width/height/UVs. SVG skips are explicit in the original helper and retained. Ring layers include the two same-radius partial passes with colors `872415231` and `855638016`, the full end-color ring, the start-color partial ring, and edge radii `21/20` and `17/16`. Full rings use 32 segments, partial rings use the exact degree loop, float `length / 3.95f` offset, and original int cast of length. Cosine uses the original 8192-entry half-period lookup, avoiding replacement with a different trigonometric approximation.

`renderAtViewport(...)` uses shared `HudPlacement`, the prior rendered dimensions, and an explicit pixel grid factor. Placement resolves before size changes, as in `C_04309`; retain the module instance across frames. `settings.scale` is effective scale after the host global divisor. The lower-level `render(...)` accepts already resolved unscaled coordinates. The host applies common `HudRenderGate` dispatch rules before rendering; cooldowns retains the default renderer phase and uses its editor flag to select examples. These composite drawings use `HudCanvas` directly rather than constructing scalar text settings or temporary renderers.

`RenderServices.item` must draw the actual item and effects, with source lighting/depth operations and prior z restoration. `texture` must draw real resource textures; `triangles` and `quad` must honor the supplied coordinates, winding, color, and source pipeline. `ItemRegistry` must resolve actual numeric IDs and the two fallback item identities. No production dummy registry or rectangle replacement is supplied. Wall/game milliseconds are explicit inputs; callers must use the original game system-time domain consistently for creation, ticks, and rendering. Font width/height, GPU state, and native item registry/effects are backend obligations.

`save()` / `load()` preserve portable settings and positions in maps. The map flattens the original nested Gson `options` representation and stores scalar ARGB. Runtime `HudColor` / `ChromaColor` objects are supplied separately; a native config adapter must persist/rebuild chroma metadata. Live timers are intentionally runtime state. Apollo message decoding, native item stack construction, settings widgets, and event registration are host integration work. Pixel-for-pixel native rendering and live game behavior have not been executed or compared.

[CooldownsTest.java](src/test/java/dev/lunarmodules/modules/cooldowns/CooldownsTest.java) is a standalone main test with fixtures from source constants/control flow. It checks time boundaries, all four layouts, strict expiry, visual-before-time behavior, numeric-ID rejection, actual item identity/scale/z commands, all ring layers/counts, style overrides, preview identities/durations, spacing, advanced UVs, source SVG skipping, config round trips, shared color sampling, and previous-frame anchor placement. Test services record commands; they do not provide a production backend.

Run the offline builder from the repository root:

```powershell
& modules-deobf/tools/build.ps1 -Modules @('keystrokes','crosshair','cooldowns') `
    -OutputRoot modules-deobf/modules/keystrokes/build/verification
```

Each unique run stores `--release 17` compilation results, the three module main-test logs, shared tests, the portable JAR with shared batch assets, hashes, and `result.json`. The build pointer `../keystrokes/build/verification/latest.json` identifies the last successful run in the original checkout. The builder downloads no dependencies and never loads the original client.
