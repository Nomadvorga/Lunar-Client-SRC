# Item Physics

Java 17 / standard JDK recovery of `ITEM_PHYSICS`. Original unit status remains **VERIFIED**; this is source and render-command verification, not pixel parity.

## Provenance

- Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_65/ItemPhysics`.
- Original owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OIHIOOCCCHCCROOIHIRCOIIRRRHRCC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
- Authoritative source SHA-256: `cdfbfacd5b8b53c62a77aaa78149ff6d36db12a9b9b82647b41374942620bf5c`.
- Exact inventory row, original source status and allowances: [inventory](evidence/inventory.json), [ledger](evidence/ledger.tsv).
- [Complete owner source](evidence/com_moonsworth_lunar_client_p_62_p_09_p_65_ItemPhysics.java), [original-bytecode disassembly](evidence/com_moonsworth_lunar_client_p_62_p_09_p_65_ItemPhysics.original.javap.txt), [mapped-bytecode disassembly](evidence/com_moonsworth_lunar_client_p_62_p_09_p_65_ItemPhysics.mapped.javap.txt).
- [Owner/helper SHA-256 and original class byte counts](evidence/hashes.json), [original JAR provenance](evidence/provenance.json), [local evidence integrity manifest](evidence/manifest.sha256), [consumer scan](evidence/consumer-scan.txt). Both disassemblies use static `javap -p -c -s`; no original classes were run.

## Implemented behavior

The main class is [ItemPhysics](src/main/java/dev/lunarmodules/modules/itemphysics/ItemPhysics.java). It does not depend on another portable module.

| Original method | Portable behavior |
| --- | --- |
| constructor / `m_14855` | Default disabled; key `rotationSpeed`, default `0.5F`, declared range `0.1F..4.0F`; event priorities are the base `handle` priority 100. |
| `m_17245` | Tick-driven weak entity map; world loss clears before checking pause; pause freezes; missing weak targets are removed; NaN positions retain and freeze their entry. |
| `m_17245` airborne | Compute `sqrt(mx*mx + my*my + mz*mz)`, cap `speed*100` at 30, then `*0.2 + previousSpeed*0.8`; add this smoothed value times the configured float speed to the double angle. Angles are not reduced modulo 360. |
| `m_17245` grounded | Preserve exact 0/180, otherwise snap to 180 only in strict `(90,270)`; all other angles snap to 0; current and previous become equal and smoothed speed becomes zero. |
| `m_17246` | New `java.util.Random(entityId)` for every height event; `0.035F` or exact enum branch `-0.08F`, plus `nextFloat()*0.01F`; add `0.125F` only for present world and identity-equal native block `m_01014`. |
| `m_17247` | Cancel the source event first; specialized Euler `(90,0,0)`, then `(0,0,(float)yaw)`, then `(lerp(previous,current,partialTicks),0,0)` if the lazily resolved item-entity state exists. Preserve float narrowing after double interpolation; partial ticks are not clamped. |
| `m_17248` | Halve the event spread; use native model `bridge$renderSeed()` only for numeric source version `>1`, preserving the old event seed at version 1. |
| `m_14963` | Disabling clears the map. Both enabling and disabling invalidate a present active turbo entity cache at version `>=8`; no cache action for older versions. |

`save/load/resetConfiguration` use an immutable typed configuration snapshot. The numeric range is metadata; raw source values are not silently clamped. `sourceEnablementCallback` reproduces forced load-time `m_14963` calls, including when the boolean is unchanged. Ordinary `setEnabled/load` dispatch the callback on a transition. There is no owner-specific save/load/reset geometry, subscription cleanup, GPU allocation or texture ownership to invent.

Tick cadence is supplied by the source event dispatcher. No wall-clock delta, guessed FPS conversion, preview tick, or replay pause is inserted. A replay adapter must supply the actual source event order and entity snapshots; normal game pause is an explicit input to this owner's tick.

## Native boundaries and limits

- `Entity` supplies actual item-entity position/motion/on-ground values. `World.entityById` must return only an instance of the original item-entity bridge `C_00766`; a non-item native entity maps to an empty optional. Preserve entity IDs and identity lifetime. Reusing an ID does not force eager replacement of an existing weak entry.
- The height hook receives the exact equality to `X_00011.IOOHHIHIRCOIRRCRROCHIOHIHHRCCH` and the block identity comparison, without assigning an unverified Minecraft version or block name.
- `EulerMatrix` is the source `C_00355.m_01157` specialization. The source `C_00373` old matrix applies X/Y/Z rotations, while `C_00388` supplies the modern specialization. The surrounding renderer owns push/pop, coordinates and subsequent item mesh draw. This handler intentionally has no extra stack scope, translation, lighting, texture, or blend operations.
- `RotationEvent` preserves cancellation ordering. The static consumer scan finds event declarations/listeners, not the version-native dropped-item compositor that creates and consumes these hooks. Native placement and item geometry are not reconstructed from guessed vanilla formulas.
- Missing required world/matrix services fail explicitly on the corresponding used path. An absent optional turbo cache remains absent exactly as in the original.
- Native event registration, feature/server support, global event/rewind policies and model rendering belong to integration. No custom preview or replay branch exists in this owner.

## Verification and integration request

[ItemPhysicsTest](src/test/java/dev/lunarmodules/modules/itemphysics/ItemPhysicsTest.java) is a standalone `public static void main` suite. Its expected values come from copied source operands and bytecode: exact strict snap boundaries, source float widening, two-tick smoothing, negative/NaN/infinite angles, seeded height offset, pause/world precedence, version seed/cache gates, cancellation/matrix order, typed configuration and unavailable services. It reads only this module's `evidence` directory; there is no runtime dependency on the original JAR or research path.

Use the existing offline builder from the repository root:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('item-physics','one-seven-visuals','shields') -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' -OutputRoot "$PWD/modules-deobf/modules/item-physics/build/verification"
```

Durable results and exact historical build paths are recorded in `verification/receipt.json` and `verification/test.log`. The archive check recompiles each module against only the shared foundation and runs from the extracted module directory; see `verification/archive-test.log`. Generated build/JAR paths are plain text, not source-archive links.

No shared code changes are required. Coordinator must connect the four source events, native matrix/entity/model hooks, and optional turbo cache service. Optional feature icons and their exact hashes are in [resource requests](RESOURCE-REQUESTS.tsv); no shared resource or first-batch file was edited.
