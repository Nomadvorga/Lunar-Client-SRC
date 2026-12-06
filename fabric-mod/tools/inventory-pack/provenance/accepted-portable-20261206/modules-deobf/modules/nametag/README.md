# Nametag

[Nametag](src/main/java/dev/lunarmodules/modules/nametag/Nametag.java), [NametagRenderCache](src/main/java/dev/lunarmodules/modules/nametag/NametagRenderCache.java) and [EmoteNametag](src/main/java/dev/lunarmodules/modules/nametag/EmoteNametag.java) implement the bundled owner/event/helper behavior. Java 17; standard JDK plus shared `HudColor`. ID `NAMETAG`; constructor enablement default **true**. This preserves native components through a required typed component service; there is no approximate font, flattened name string, substitute nameplate or guessed billboard renderer.

## Authoritative source and consumer closure

Inventory selects `com/moonsworth/lunar/client/p_62/p_09/p_75/Nametag2`. [provenance.txt](evidence/provenance.txt) records its exact inventory row, unchanged **VERIFIED** source status, obfuscated owner, source/class hashes and original binary/mapping/ledger hashes. Historical research source path: `D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower`. [SHA256SUMS](evidence/SHA256SUMS) covers local source and static evidence; neither original classes nor reference source are executed by build/tests.

| Source method/helper | Recovered behavior | Evidence |
| --- | --- | --- |
| `Nametag2` constructor / `m_17791` / `m_17792` | Priority MAX_VALUE name events, cancellation and own-color mutation | [source](reference/source/Nametag2.java), [original javap](evidence/Nametag2.javap.txt), [mapping](evidence/mapping.tiny) |
| `m_17772`, `m_17773` | Visibility and version-predicate opacity math | Same |
| `m_14855`, keybind callbacks, `m_17793` | Chat notices, transient hides, cached literal-name pattern/color callback | Same |
| `C_04494.m_24943/m_24944` | Main-line selection/replacement with index fallback | [source](reference/source/C_04494.java), [javap](evidence/C_04494.javap.txt) |
| `C_04472.m_24886`, `C_04474.m_24896` | Vehicle-chain player lookup, modified flag | [source](reference/source/C_04472.java), [original lookup javap](evidence/C_04472.javap.txt), [modern event javap](evidence/C_04472$C_04474.javap.txt) |
| `C_02946.m_14200/m_14201`, reload / onDisable / close | Exact version-index-1 render-cache invalidation | [source](reference/source/C_02946.java), [javap](evidence/C_02946.javap.txt) |
| `EmoteController.renderLegacy` name subpath | Animated head minus float-cast viewer position, `+0.7f`, `-0.3f`, list/single selection | [source](reference/source/EmoteController.java), [javap](evidence/EmoteController.javap.txt) |
| `C_00231.m_00889/m_00890`, `C_00239`, `C_00142.m_00736` | Actual external name compositor/cache factory | [name bridge](reference/source/C_00231.java), [cache bridge](reference/source/C_00239.java), [factory bridge](reference/source/C_00142.java) and matching javap |

[consumers.tsv](evidence/consumers.tsv) is a static constant-pool and class-parent census of **all 17,432 original JAR classfiles**. It includes EmoteController and C_02946 consumers. No class implements native name compositor `C_00231` or cache `C_00239`; their concrete version implementations are absent. The ordinary/modern events are consumed here, but the native code that emits/composites their final names is not present. A concrete missing implementation class name is not fabricated.

## Settings and transient state

| Exact key | Default | Meaning |
| --- | --- | --- |
| `nametagBackgroundOpacity` | `1.0f` | Float `[0,1]`, source precision operand 0 |
| `toggleNametagsKeybind`, `togglePlayerNametagsKeybind` | `KEY_NONE` (0), no modifiers | Typed keybinds retain shift/control/alt |
| `nametag` | `true` | Exposed for external native renderer; not a new visibility filter |
| `nametagShadow` | `false` | Native render/cache shadow option |
| `toggleNametags` | `true` | **Chat notice switch**, not all-name visibility |
| `hideNametagsInF1` | `false` | Uses native hide-GUI state |
| `replaceOwnNametagColor` | `false` | Gates ordinary event replacement; modern branch differs below |
| `ownNametagColor` | `-1` | Source opacity disabled; replacement is RGB only |

`setNametagBackgroundOpacity` clamps via `Float.compare`, retaining unrounded fractional floats and NaN→1 behavior. Direct fields accept already resolved native/replay values. Color providers use the shared source-clock/effect contract and sample zero **per matching replacement**, not once per frame.

Transient all-name/player-name hides both start false. Keybind callbacks require a world, flip only their own transient flag, and optionally publish the **exact original English message**. Both source keybind flags `m_12548(true)` and `m_12547(true)` are recorded; coordinator retains the native shared key dispatch, eligibility, cooldown and modifier policy. Enabled/disabled transitions do not clear hide flags or pattern cache. Only the enabled subscription's C_04380 event clears the pattern.

The owner has no module-specific settings reset/load/save override or private file format. Persist exact keys through the coordinator's config framework, preserve these objects and transient states, and do not serialize transient hides as invented settings. Shared `C_04277.m_16532()` defaults true; config and keybind replay/event cadence remains coordinator integration, with no local time source or extra replay/preview suppression.

## Event behavior and exact calculations

`shouldRender` returns true immediately while disabled. Otherwise hide-in-F1 plus native hide-GUI returns false, then all-name hide wins, then player-only hide applies **only** to `instanceof C_00416`. Primary event replacement uses **UUID equality** with the local player, not object identity. Hidden primary names are cancelled and receive a **new empty mutable line list**. Main line is cached explicit component or first list item; replacement selects `max(0,indexOf(mainLine))`, and leaves other components and XYZ untouched. Source null/empty-list assumptions are not papered over with fake content.

Own-name matching caches `Pattern.compile(localPlayerName,Pattern.LITERAL)` and remains **case-sensitive**, matches literal substrings, and keeps the original name until C_04380 reset. The typed `Components<C>` operation must reproduce immutable Adventure `Component.replaceText` coloring, retaining component styles/fonts/decorations/click/hover data. It receives the original compiled pattern and a lazy RGB supplier. Missing service fails explicitly only on a path requiring replacement; there is no flattened-string fallback.

At source version **>=16**, the modern event uses recovered `C_04472.m_24886`: a directly supplied player returns **null** (original bytecode `9: ifne 40`, `40: aconst_null`). A player reached by following a vehicle is returned. Hidden modern names are cancelled but their list is **not cleared**. For the local player by **object identity**, every line is replaced and the modified flag is set, even when `replaceOwnNametagColor` is **false**. Both asymmetries are verified from original javap and intentionally preserved.

Opacity uses the exact unknown predicate `OICOHIHIOROHRIRIIHCHOCOHHCCHOH`: multiplier `1.0f` when true, otherwise `0.25f`. Enabled result is setting × multiplier; disabled result is just multiplier. It is not converted to an assumed version label, packed alpha, or guessed background rectangle.

`NametagRenderCache` exists only for source version index **1**, via required `C_00142.m_00736` native cache. First tick snapshots state without freeing. Later ticks free **once** if unicode, effective shadow (`enabled && nametagShadow`), computed opacity, or external `m_08663().m_13956().m_14095().get()` changes. Float `!=` includes NaN behavior. Reload and onDisable each free; source `close()` does nothing. Other versions allocate no cache and subscribe no cache ticks. Module enablement does not stop this manager's global tick observation.

The known legacy emote name subpath is also portable: after the emote system has selected a valid animation and native `C_00474.m_01678(player)` plus module visibility pass, obtain its animated head position. Compute **float** `headX-(float)viewerX`, `headY-(float)viewerY+0.7f`, `headZ-(float)viewerZ`, then promote to doubles for C_00231. This is **viewerPos**, distinct from Chunk Borders renderPos. Preserve native float argument `-0.3f` and flags `false,true`. If the external name-override feature is enabled and UUID exists, pass that exact component list to `m_00889`; otherwise pass the native display component to `m_00890`. The emote armature evaluation itself belongs to the separate animation subsystem; this port accepts its head result lazily after the same predicates, rather than approximating its pose.

## Precise native boundaries and coordinator needs

`C_00231.m_00889/m_00890` are a required typed boundary bound to **original C_00536 font**; EmoteNametag exposes those exact list/single calls after the recovered coordinate math. `renderNativeName()` explicitly rejects an absent general compositor. `C_00239.m_01123/free` and factory `C_00142.m_00736` are the missing native cache implementation; only its observed invalidation lifecycle is recovered. The version-specific event emitters, own-name option interpretation, text glyph metrics/rounding, line/background dimensions, billboard matrix order, depth/blend/cull passes, text shadow rasterization and native state cleanup cannot be recovered from these interfaces. They are neither hidden behind a claim of complete rendering nor supplied with guessed defaults.

Coordinator must supply the evidenced version compositor/cache and Adventure component operation, maintain actual entity identity/native fonts and emit the original events at their priorities. No new shared source API is required to compile. Optional UI icons with bundled paths and SHA-256 are in [RESOURCE-REQUEST.txt](evidence/RESOURCE-REQUEST.txt); no geometry/font assets were invented or copied into shared resources. No originals, client or native code were executed. There is **no pixel-parity claim**.

## Verification

[NametagTest](src/test/java/dev/lunarmodules/modules/nametag/NametagTest.java) covers exact defaults, numeric bounds, visibility/F1/disabled gates, key messages/world absence, opaque styled component preservation at the boundary, literal/cached/multiple matches and per-match color, main-line index fallback, UUID-vs-identity distinctions, version 15/16, direct-player/vehicle asymmetry, modern flag behavior, first/subsequent cache ticks, all cache change sources, NaN, reload/disable/close and missing services. The emote fixture checks exact promoted float XYZ, fixed native arguments and single/list selection.

Run the selected-three offline command in [Chunk Borders README](../chunk-borders/README.md#verification), with private root `modules/chunk-borders/build/verification`. Tests read local evidence from each module directory and also run from extracted source. Durable [VERIFICATION.txt](evidence/VERIFICATION.txt) records the actual result; generated build/JAR paths are historical plain text, excluded from the source archive.
