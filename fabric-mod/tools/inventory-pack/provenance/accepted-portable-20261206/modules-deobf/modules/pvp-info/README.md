# PvP Info — batch 02 composite HUD and statistics

Java 17, standard JDK plus existing `api`/`core` sources. Entry point:
[`PvpInfo`](src/main/java/dev/lunarmodules/modules/pvpinfo/PvpInfo.java), ID
`PVP_INFO`. Parent defaults: disabled, `SESSION`, world-change reset false.
Three persistent children are returned in source order: melee, health, projectile.
Rendering, stat arithmetic, caches and relevant event consumers are portable;
native font/GPU/event bindings and file/profile transport remain external.

## Provenance

Mapped owner:
[`com/moonsworth/lunar/client/p_62/p_09/p_55/PvpInfo`](evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_55/PvpInfo.java).
[`inventory-row.csv`](evidence/inventory-row.csv) preserves the original owner
and unchanged `VERIFIED` status. Owner SHA-256:
`53e147058d12cc37ab7872959a2739b8343e595cda066e604cfd042a34b8580c`.
Original JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Source/helper hashes, mappings, ledger extracts and static bytecode are local in
[`sources.json`](evidence/sources.json), [`mapping.tiny`](evidence/mapping.tiny),
[`ledger.tsv`](evidence/ledger.tsv) and [`bytecode`](evidence/bytecode).

All three title builders contain a corrupted control character in decompiled
source. Inspection of actual classfile UTF8 constants establishes `U+00A7 U+006C`
(`§l`); the port uses `"\u00a7l"`. See
[`title-prefix-constants.json`](evidence/title-prefix-constants.json).
No original class was executed to resolve this discrepancy.

## Implemented method coverage

| Original owner / helper | Portable implementation |
| --- | --- |
| `PvpInfo` constructor, `m_16909`, `m_14854`, `m_16910`, option/reset callbacks | Persistent ordered children, enabled world-change reset, manual session reset and six source period IDs |
| [`C_03222`](evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_55/p_10/C_03222.java), inner `C_03223.m_16927`–`m_16931` | Persistent minimization/size state, icon reservation and alignment, strict hover tests, panel/icon painting and child dimension override |
| [`PvpInfoMeleeChild`](evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_55/p_10/PvpInfoMeleeChild.java), health/projectile siblings | Titles, exact stat order and translation keys, conditional rows, independent rod-version predicates and source visibility gates |
| [`C_04654`](evidence/source/com/moonsworth/lunar/client/p_76/C_04654.java), `C_04651/52/55` | Segmented rows, widths/padding, 10-pixel row height, left/center/right placement, background/border colors and glyph painting |
| `C_04309` placement/hover and `C_04336` position persistence | Existing `HudPlacement`, `HudPositionState`, `HudRenderGate`; child retains double grid-rounded hover origin before painter float cast; offsets save/load/reset/properties |
| `C_02046.m_09549/m_09552`, `C_00371.m_01347` | `iconGeometry`: four source-order 18x18 vertices, native HUD Z, full UVs, white color, `f_00749/lunar_gui_texture_color` and BATCHED submission identity |
| [`C_02923`](evidence/source/com/moonsworth/lunar/client/p_61/p_67/p_28/C_02923.java) load/save/init, `m_13916`–`m_13924`, close | [`PvpStatistics`](src/main/java/dev/lunarmodules/modules/pvpinfo/PvpStatistics.java): concurrent daily map, session reset, inclusive aggregation, historical caches and `statistics.json` payload |
| `C_02921/22/24/25/26/27/28` | Counts, max records, float amounts, success/failure ratios, exact formatting, merge rules and all metric keys |
| [`C_02691`](evidence/source/com/moonsworth/lunar/client/p_49/p_66/C_02691.java), [`C_02693`](evidence/source/com/moonsworth/lunar/client/p_49/p_66/C_02693.java) relevant stat consumers | [`PvpStatEvents`](src/main/java/dev/lunarmodules/modules/pvpinfo/PvpStatEvents.java): melee/wTap, combos, damage/health, food/healing potions, projectile ownership/hits/removal, item usage |

## Geometry, state and time semantics

Children start disabled and minimized with `(50,50)` offsets, `TOP_RIGHT`, scale1
and previous dimensions zero. Placement uses previous dimensions before this
frame publishes its new size. Panels have padding3 on each side and 10-pixel
rows. Heading padding4 applies for RIGHT. An icon reserves width18 whenever
minimization or icon display is enabled; its position depends on alignment.
The painter pushes **scale only**, then uses absolute unscaled coordinates.

Icon hover uses strict inequalities and scaled icon extents. The source's
panel-hover fallback adds **unscaled width/height** to screen origin; this
unusual behavior is preserved. Grid rounding retains double origin for hover,
separate from float painter coordinates. Minimization is persistent across
frames. `minimizeStats=false` forces the expanded panel.

Rows advance by measured segment widths. Animated glyphs instead advance by the
native font endpoint, subtracting one for shadow, and strip format codes as in
the source. Text alpha has a minimum4. Background sample operand order and
border's doubled thickness/full-child color bounds are retained. The canvas
must override native `drawText` and `gradient` methods for real endpoint/gradient
behavior. Push/pop is restored when a native icon/font backend throws.

`PvpStatistics` takes a deterministic `Supplier<LocalDate>`. Initialization
caches week/month/year/all-time totals through yesterday, using inclusive lower
bounds `minusWeeks(1)`, `minusMonths(1)`, `minusYears(1)`. Selection merges the
current day's object with these cached totals; they are not recomputed at
midnight. Session is not persisted. `initialize(Persistence)` reads the exact
`statistics.json` document shape and `close(Persistence)` writes it at application
shutdown. The coordinator supplies JSON/file transport; map roundtrips are
tested without third-party libraries. Flat option/position codecs are exposed;
full profile and animated-color serialization remain coordinator work.

## Assets and required integration

The original JAR contains these assets; exact requests are in
[`resource-request.json`](evidence/resource-request.json):

| Original bundled path | SHA-256 |
| --- | --- |
| `assets/lunar/icons/features/pvp_info_health_child-18x18.png` | `370ff4e5f886356ca120ca4076d4683bdf74f0da5be068d123151a1c95d713bf` |
| `assets/lunar/icons/features/pvp_info_melee_child-18x18.png` | `d918aa916f73305f327e35e7c4f8059e918e34c550c7f6756a8c8a7898b225f7` |
| `assets/lunar/icons/features/pvp_info_projectile_child-18x18.png` | `bd46930bc32b28cf0ac591aacd9a2f66c7484c6aad69226519932d4816d280fa` |

At the recorded input check, all three are **absent** from the coordinator's
43-asset shared batch02 capture and shared resources directory. They are not
bundled by this owner. [`input-receipt.json`](evidence/input-receipt.json) records
that state. Coordinator must capture them at these paths/hashes and provide
translation/font/icon/gradient backends, GUI depth and original matrix policy.
For icon drawing bind source `C_00371.f_00749`, its SMOOTH texture-color type and
version pipeline; the four vertices/UVs/order are already implemented locally.

Bind shared HUD gates and actual event inputs. The rod row uses unknown source
predicate `RHIIHRCRCOIOROOIHHROHOORHIOOIH()` while rod-only visibility independently
checks `MC_VERSION<=1`; no Minecraft version names are guessed. Creative-pearl,
healing-item and projectile subtype predicates also remain explicit native
inputs. The scan found no supplied updater of rod accuracy or total pearl
distance, and no setter of `C_02693.f_06819` to true. Those metrics/flag are
preserved as data/input boundaries, with no invented event source; see
[`consumer-search.json`](evidence/consumer-search.json).

No shared code, reference, resources or inventory was edited. This module does
not supply a JSON parser, live event bus, native fonts or GPU implementation.

## Verification

[`PvpInfoTest`](src/test/java/dev/lunarmodules/modules/pvpinfo/PvpInfoTest.java)
covers defaults, inclusive periods and midnight cache behavior, persistence,
event thresholds/consumption, row/glyph ordering, real-stat preview, debug/replay/
phase gates, previous dimensions, panel/icon positions and UVs, strict hover and
fractional double rounding, animated color samples/endpoints, range boundaries
and matrix restoration after backend failure.

From this module's working directory:

```powershell
& ../overlay-mod/evidence/verify-portable.ps1
```

This selects only these three modules in the existing JDK17 offline builder,
then repeats from a source ZIP extracted under the overlay owner's private
build output. Tests use this module as working directory and only copied local
evidence. Durable exact results/counts and source/resource hashes are in
[`verification.json`](evidence/verification.json),
[`archive-verification.json`](evidence/archive-verification.json),
[`verification.log`](evidence/verification.log) and
[`archive-verification.log`](evidence/archive-verification.log).
Generated artifact/result locations are historical plain-text receipt fields.
These tests establish portable behavior, not runtime or pixel parity.
