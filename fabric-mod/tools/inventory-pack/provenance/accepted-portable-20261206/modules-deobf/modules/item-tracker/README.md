# Item Tracker: portable batch03 recovery

This Java 17 module contains recovered inventory aggregation, difference processing, settings callbacks, popup lifetime and HUD geometry. Native inventory/font/event integrations are explicit inputs. It is not an installed client modification and does not establish runtime or pixel parity.

## Authority and behavior

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. `evidence/inventory-row.csv` marks the original owner `VERIFIED`. `evidence/named-index.json` maps every captured named owner to the original owner, class hash, original JDK17 javap dump and dump hash. `evidence/source-hashes.json` records the captured source hashes. Original and dependency bytecode were inspected statically; neither was executed.

Named sources below live under `evidence/source/com/moonsworth/lunar/client/`:

| Portable behavior | Source authority |
| --- | --- |
| Owner defaults, event registration, reset, tick gates, cooldown and expiry | `p_62/p_09/p_31/ItemTracker.java.txt`: constructor, `reset`, `m_16310`, `load`; `original-28.javap.txt` |
| Popup accumulation, old/new inventory comparison and inventory slot traversal | Same owner: `m_16311`–`m_16314` |
| Slot parser and option callback behavior | Same owner: `m_16315`, `m_14855`; `p_13/p_45/p_66/p_23/C_02067` selection callbacks (`original-18.javap.txt`) |
| `InventorySnapshot` totals, filtered totals, additions, copy and removal | `p_62/p_09/p_31/C_03181.java.txt`: constructor, `keySet`, `m_16305`–`m_16307`, `remove`; `original-26.javap.txt` |
| HUD row/preview drawing | `ItemTracker.C_03184` inside the owner; numeric format/capitalization helper closure in the named index |
| Initial duration callback | `p_54/C_02712.m_12599`; callback executes immediately when registered |

The constructor initializes a 100-tick duration and 10-tick cooldown. Reset/load use 20 cooldown ticks. Main inventory, offhand and armor are scanned in order with slot IDs starting at 1, including null slots. Names use root-locale lowercase keys; the first display spelling is retained in a 42-entry FIFO cache. Aggregate differences preserve source traversal and insertion ordering, cancellation, ignored-slot checks and age-to-exact-zero expiry. Dirty scans wait for no current screen, and player/skyblock gates retain the source state transitions.

The ignore-selection removal callback runs before replacement of the option value. The resulting stale ignored flag persists until reload, as in the source. The HUD preserves the six-row limit, upward rows for bottom anchors, formatting control characters, locale-sensitive K/M counts, `Math.abs(Integer.MIN_VALUE)` overflow, two preview rows and scale-only shared dispatch. There is no tracker background fill.

`InventorySnapshot` uses JDK storage plus the statically inspected fastutil open-addressed traversal, copy capacity, rehash and shift deletion. `evidence/dependency.json` identifies local fastutil 8.5.15 by SHA-256. The original distribution's unbundled dependency version is unproven; traversal equivalence is conditional on that implementation. The empty historical `fastutil-*.javap.txt` files are failed inspection remnants and are not evidence; the successful dumps have the `dependency-` prefix.

## Integration and limits

Provide `Inventory` with native snapshot order, raw/unformatted display keys, rendered display names and counts. Null native stacks must be represented by null list entries. Wire dirty events and ticks in the recovered order; `Tick` carries current-screen, player and external skyblock/hidden-option predicates. The module does not read an inventory, contact a server or register native events itself.

Implement shared `HudCanvas` using native text measurement, font drawing and matrix operations. `HudPlacement`/`HudPositionState` supply shared position and scale behavior; bitmap font output and live window dispatch require adapters. Missing required services fail explicitly. `State` is an immutable portable settings transport, not the original JSON option framework or settings GUI. Native resource lookup is unnecessary (`RESOURCE-REQUEST.json` is empty).

## Independent verification and export

From this module directory in PowerShell 7:

```powershell
& ./Verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' -ExportSource
```

The script compiles only this module plus shared API/core/render using Java 17, explicit source files, an empty external classpath/sourcepath and no implicit compilation. `ItemTrackerTest` and `SharedHudTest` execute with assertions and recording services. `jdeps` must find only JDK modules. Durable logs/receipts live in `verification/runs/<id>/` and `verification/latest.json`; generated classes and JARs stay under `build/standalone/<id>/`.

The export includes source/tests/docs/evidence and bundled `_shared` sources. It is extracted and rebuilt with `-RequireBundledShared`, which forbids repository-source fallback and checks all source-manifest hashes. The extracted JAR must have the same SHA-256 as the standalone JAR; entry timestamps are fixed. Extracted logs and receipts are also copied outside `build/`. Neither build uses original/research classes or dependency JARs.

Fixtures cover defaults, immediate/selection callbacks, parser errors, filtering and movement, aggregation/cancellation/expiry, event gates, collision copy/removal traversal and popup order, FIFO eviction, HUD placement/formatting, preview geometry and render restoration after font failure. These are source/bytecode-derived portable assertions, not execution comparisons against the original client. `AUDIT.md` describes edge checks, `evidence/final-integrity.json` records static integrity, and `verification/batch03-final.json` records the exact-three build.
