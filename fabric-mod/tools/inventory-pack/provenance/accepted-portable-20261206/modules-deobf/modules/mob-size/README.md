# Mob Size (`MOB_SIZE`)

Java 17/JDK-only implementation in [`MobSizeModule`](src/main/java/dev/lunarmodules/modules/mobsize/MobSizeModule.java), package `dev.lunarmodules.modules.mobsize`. It implements entity option discovery, NPC filtering, multiplicative scale events, label-height correction and render-section invalidation. There are no shared/other-module dependencies and no client classes on the runtime classpath.

## Source and evidence

The exact owner is [`MobSize`](evidence/source/MobSize.java), with locally saved [inventory](evidence/inventory.csv), [ledger](evidence/ledger.tsv), [mapping extract](evidence/mapping.tiny.txt), [provenance](evidence/provenance.json), [class hashes](evidence/class-hashes.json), [helper hashes](evidence/helper-hashes.json) and [evidence manifest](evidence/files.json). Recorded owner status remains `VERIFIED`. Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

| Path | Authoritative saved evidence | Portable behavior |
| --- | --- | --- |
| Constructor, registry filtering, options, scale/label listeners, naming | [`MobSize`](evidence/source/MobSize.java), [`javap`](evidence/bytecode/MobSize.javap.txt), `m_16553–56`, `m_14855` | Constructor, `initializeMobOptions`, `onScale`, `onLabel`, `displayOptionId` |
| NPC identity/team rules | [`C_04826`](evidence/source/C_04826.java), [`javap`](evidence/bytecode/C_04826.javap.txt), `m_26210–11` | `isNpc`, `invalidPlayerIdentity` |
| Entity reset, set and multiplication | [`C_04570`](evidence/source/C_04570.java), [`C_04571 bytecode`](evidence/bytecode/C_04570$C_04571.javap.txt) | `ScaleEvent` |
| Label coordinates and source entity height | [`C_04494`](evidence/source/C_04494.java), [`javap`](evidence/bytecode/C_04494.javap.txt) | `LabelEntity`, `LabelEvent` |
| Dummy player exclusion | [`C_00416`](evidence/source/C_00416.java), [`javap`](evidence/bytecode/C_00416.javap.txt), `m_01486` | `dummySelf || dummyMannequin` |
| Skyblock predicate | [`C_04237`](evidence/source/C_04237.java), [`javap`](evidence/bytecode/C_04237.javap.txt), `m_23931` | Required context predicate: current Skyblock location is not `C_04033.NONE` |
| Turbo-manager active check, section queue order/deduplication | [`C_02891`](evidence/source/C_02891.java), [`C_02893`](evidence/source/C_02893.java), [`queue bytecode`](evidence/bytecode/C_02893.javap.txt), `m_13463`, `m_13486` | Change callback and `SectionInvalidationQueue` |
| Comparable clamp and changed-value notifications | [`C_02697`](evidence/source/C_02697.java), [`C_02712`](evidence/source/C_02712.java), corresponding bytecode | `FloatOption` |

The naming branch calls external Apache `WordUtils.capitalizeFully` in the source. That external library implementation is not bundled in the recovered source/JAR; its relevant behavior is implemented locally using default-locale lowercase, `Character.isWhitespace(char)` and `Character.toTitleCase(char)`, with locale fixtures. No external dependency is downloaded or linked.

## Settings and events

The module starts disabled. `playerSize` and `otherPlayerSize` default to `1f`, range `.5f–1f`. `changeNpcSize` and `playerSizeSkyblockOnly` default to false. Each eligible entity type gets a separate `1f`, `.5f–1f` option, named with the exact source regex/aliases and sorted by option ID. Comparable Float clamping includes NaN→maximum. Identical clamped assignments do not notify.

The constructor snapshots the native registry. It excludes the literal ID `Mob`, all player subclasses and nonliving classes. `initializeMobOptions()` is the distinct original UI/options initialization stage; call it before loading per-mob settings. Runtime scaling performs an **exact runtime-class lookup**, while change callbacks refresh every assignable entity. Subclass behavior is not generalized between these paths. Reinitializing options recreates them, matching the source stage rather than silently retaining old options.

`ScaleEvent` construction resets the entity's lunar scale to `1f` independently of the event's initial scale. Multiplication updates event scale and entity scale with separate `old * factor` operations; setting scale replaces both. Player scale skips dummy-self/mannequin actors. Unless `changeNpcSize` is true, NPCs are excluded. Self uses `playerSize`; others use `otherPlayerSize`.

NPC rules preserve the native `C_00555` team-only path: lowercase `npc` anywhere or `CIT-` at the beginning identifies an NPC, case sensitively. Self is never an NPC. UUID version 4 is accepted, version 1 only on Hypixel; accepted versions still reject a literal space, blank name or `§`. Other UUID versions are NPCs.

The Skyblock-only gate applies to **both mobs and players, and label correction**. Labels use the exact operation sequence `oldY - (double)height * (1.0F - lunarScale)`, with float subtraction before widening. The adapter supplies native height widened as in `MobSize.m_16555`; there is no GUI/HUD offset normalization or guessed label scale transform.

At version `>=8`, changing a mob option refreshes every assignable world entity if the world exists and turbo-entity manager is active. Each refresh enqueues the native render-section position with `priority=false`. The callback runs even when this module is disabled or the Skyblock gate is false. The included persistent `SectionInvalidationQueue` preserves `C_02893.m_13486` deduplication and add-first/add-last behavior; it does not move duplicates to a new priority position. Native draining/rebuilding is the renderer's responsibility.

`save/load/reset` is a portable Properties API with recovered setting IDs and dynamic option IDs. It is not Lunar's full profile JSON codec. Missing properties keep current values. Reset restores default flags/options, with numeric callbacks for changed options. There are no source-owned texture/GPU allocations or cleanup hooks to invent.

## Native integration boundaries

`NativeContext` supplies integer version, exact Skyblock/Hypixel predicates, nullable native world and nullable active turbo renderer. Entity interfaces adapt the native registry classes, UUID/name/team/player-kind flags, lunar scale storage and section positions. Adapter registry classes and runtime entities must preserve native class identity and inheritance; wrapping every species in one shared runtime class would change both exact lookup and assignable refresh behavior. `TurboEntities.enqueueSection` is the native `C_02893.m_13486(entity.m_01485(), false)` endpoint; the queue algorithm is available locally, while actual section rebuilds remain in the native renderer.

The native event bus registers listeners only after module/Apollo/parent admission; [`C_04291`](evidence/source/C_04291.java) records that behavior. `settings.enabled` is the effective admission value for the portable `onScale/onLabel` convenience methods. The adapter must not dispatch rejected events. There is no owner-specific preview branch, replay clock or random state. Preview/dummy actors retain the exact source exclusions, and admitted replay frames use the supplied native snapshots/event order.

No shared API change is required. The coordinator must supply registry/entity adapters and event/render-manager wiring. [`RESOURCE-REQUEST.json`](RESOURCE-REQUEST.json) lists both original catalog icons and their SHA-256; they are catalog assets, not world geometry. This owner does not modify shared assets/tools/root references.

## Verification

From this module directory, including in an extracted source archive:

```powershell
& ./verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

[`MobSizeTest`](src/test/java/dev/lunarmodules/modules/mobsize/MobSizeTest.java) derives fixtures from saved operands/control flow: defaults/clamps, registry exclusions, dynamic naming and aliases/locale, event reset/multiplication, exact-class lookup, NPC identity/team boundaries, disabled/Skyblock/dummy branches, version `7/8` invalidations, callback deduplication/priority, float-before-double label arithmetic and persistence/reset callbacks. The standalone script needs only this module and JDK 17 and verifies local evidence hashes before compiling only portable sources/tests.

Executed results and build paths are in [`verification/receipt.json`](verification/receipt.json) and [`verification/VERIFICATION.md`](verification/VERIFICATION.md). They establish tested portable behavior/commands, not native execution or pixel parity.
