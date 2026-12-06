# 2D Items — batch 02 portable dispatch

Java 17, standard JDK only. Entry point:
[`TwoDimensionalItems`](src/main/java/dev/lunarmodules/modules/twoditems/TwoDimensionalItems.java),
ID `2D_ITEMS`, valid package `dev.lunarmodules.modules.twoditems`.
The recoverable event owner is implemented. The actual sprite/model compositor
is absent from the supplied bridge closure and remains explicitly incomplete.

## Source and exact boundary evidence

Mapped owner:
[`com/moonsworth/lunar/client/p_62/p_09/p_71/C_03317`](evidence/source/com/moonsworth/lunar/client/p_62/p_09/p_71/C_03317.java).
[`inventory-row.csv`](evidence/inventory-row.csv) retains original owner and
unchanged `VERIFIED` source status. Owner SHA-256:
`d18906391cadb7f32fe02b70946f77a300278338896dff939d5f54910241fde4`.
Original JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Local [`sources.json`](evidence/sources.json), [`mapping.tiny`](evidence/mapping.tiny),
[`ledger.tsv`](evidence/ledger.tsv), [`C_03317.javap.txt`](evidence/bytecode/C_03317.javap.txt)
and [`C_00460.javap.txt`](evidence/bytecode/C_00460.javap.txt) provide portable
source/bytecode evidence. The latter confirms **both renderer defaults consist
only of `0: return`**. [`consumer-search.json`](evidence/consumer-search.json)
records the source-wide bridge search; no concrete implementation was found.
This is a limit of the supplied closure, not proof about an external game build.

## Implemented methods and sequence

| Original owner/bridge | Portable behavior |
| --- | --- |
| `C_03317` constructor, `getId`, `m_14855`, `getRenderingOptions` | Initially disabled; `renderingOptions` defaults to `SPRITE`; enum IDs `sprite`/`model`; save/load by source key |
| Constructor's capability registration | `available(sourceVersionPredicate)` preserves the unknown `X_00011.IOOHHIHIRCOIRRCRROCHIOHIHHRCCH` result as a typed input |
| Constructor `C_04597` listener | Disabled, source-skip and ItemPhysics gates; cancel original event before dispatch |
| `C_00424.m_01490` / `C_00460.m_01567` | Modern specialized dispatch with exact matrix, consumers, entity and double XYZ arguments; no extra owner matrix push |
| `C_00424.m_01491` / `C_00460.m_01566` | Legacy push, native renderer call with source partial ticks, pop; `finally` also restores stack if the backend fails |
| `C_03318.id` / `toString` | `Locale.ROOT` lowercase IDs; `WordUtils.capitalize(name())` leaves uppercase display labels `SPRITE`/`MODEL` unchanged |

The recovered owner does **not** branch on the selected rendering mode. A real
version implementation must consume `renderingOptions()` through its module
binding, as the original owner exposes the setting externally. No guessed
billboard transforms, model quads, lighting, camera-facing rotations or vanilla
fallback are supplied.

## Required integration

Provide `VersionRenderer.modern(...)` and `legacy(...)` for the two absent
`C_00460` implementations, plus real item/matrix/vertex-consumer wrappers and
the source matrix capability. `MissingVersionRenderer` throws
`UnsupportedOperationException` naming `m_01566/m_01567` on either path.
The event is already cancelled when that failure occurs. Callers should resolve
backend availability before enabling the feature.

[`resource-request.json`](evidence/resource-request.json) is empty: no owned
bundled texture is referenced by the recovered event dispatcher. Game item
sprites/models are version/resource-manager inputs. Shared code, resources,
tools and inventories were not changed. No native/client classes were executed.

## Verification

[`TwoDimensionalItemsTest`](src/test/java/dev/lunarmodules/modules/twoditems/TwoDimensionalItemsTest.java)
exercises defaults, IDs/persistence, capability and disabled/skip/ItemPhysics
gates, exact event arguments, cancellation, modern specialization, legacy matrix
order, unchanged owner dispatch for MODEL, explicit unavailable-renderer failures
and stack restoration. It reads the copied original bridge bytecode from this
module's `evidence` directory and needs no research tree or original classfiles.

From this module's working directory:

```powershell
& ../overlay-mod/evidence/verify-portable.ps1
```

This runs the existing selected-three builder with JDK17 and private output under
the overlay module, then repeats from an extracted source archive. The builder
runs each test in its own module directory. Exact passing counts, JDK/dependency
results, source and bundled-asset hashes are retained in
[`verification.json`](evidence/verification.json) and
[`archive-verification.json`](evidence/archive-verification.json), with
[`verification.log`](evidence/verification.log) and
[`archive-verification.log`](evidence/archive-verification.log).
Generated paths in these receipts are historical strings, not source links.
Dispatch tests do not establish native compositor or pixel parity.
