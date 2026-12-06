# Scrollable Tooltips: portable batch03 recovery

This Java 17 module implements the recovered tooltip owner/controller, wheel routing, identity/reset policy, animation, line shifting, transformer order and geometry cache. It emits a typed layout for an explicit native tooltip compositor. It does not register a client hook or establish runtime or pixel parity.

## Authority and recovered behavior

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. The captured inventory marks the original owner `VERIFIED`. `evidence/named-index.json` maps named owners to original owners, class hashes, JDK17 `javap -p -c -s` dumps and dump hashes. `evidence/source-hashes.json`, `mapping.tiny.txt` and `ledger.tsv.txt` retain the source provenance. No original class was executed.

All source paths below are relative to `evidence/source/com/moonsworth/lunar/client/`:

| Portable behavior | Captured authority |
| --- | --- |
| Module defaults, option mutual exclusion, keys and tooltip scale | `p_62/p_09/p_48/ScrollableTooltips.java.txt` and `C_03208` constructor; `original-24.javap.txt` for the controller |
| Wheel routing, special-item/screen gates, prefix removal, hover identity and reset | `p_62/p_09/p_48/C_03208.java.txt`: `m_16743`–`m_16751` |
| Scale → top alignment → ordinary clamp | `p_62/p_09/p_48/p_10/C_03211`, `C_03213`, `C_03212`, common `C_03210`; original dumps `28`, `30`, `29` respectively |
| Accumulated targets, six-scaled-pixel margin and scale controller | `p_62/p_09/p_48/C_03214.java.txt`: `m_16766`–`m_16774`; `original-31.javap.txt` |
| 100 ms linear animation and retargeting | `p_62/p_09/p_92/p_87/p_60/C_04222.java.txt`: `getValue`, `m_23795`–`m_23799`; locate original dump in named index |
| Native event geometry and configured-scale cache | `p_67/p_10/p_23/C_04435.java.txt`, nested `C_04436` and `C_04437`, especially `C_04437.updateCache`; event owner dump `original-44.javap.txt` |

Scale-key priority, optional horizontal/vertical inversion, integer `displayHeight / 100`, reciprocal scale-down, zero-wheel line increment, 100 ms accumulating animations, configured-scale float cache multiplication and integer-truncated offsets are retained. Line mode removes the prefix in place and keeps the final line. The native special-item exclusion uses the literal numeric version gate `>= 8`.

Stack and item comparison uses identity. An identical stack wins over a slot change; otherwise the same item can retain controller state when slots match or both are absent. Reset intentionally retains hovered/slot identity and the pending line-shift flag. Backward clock movement extrapolates the source linear animation; no monotonic correction was added.

## Required integration

- Provide the native `bridge$getSystemTime` equivalent to the constructor. Test clocks are deterministic; the module never sleeps or starts a timer.
- Forward native stack/item identities, the original special-item predicate, current-screen exclusions and hovered slot into `Hover`/`Screen`. `hoveredItem` can receive the native current-or-rewind screen; current screen alone drives wheel/slot checks. These are distinct source lookups.
- Supply `View` from native scaled/display dimensions and the exact source MC version code, and `Keys` from the configured native bindings. Wheel cancellation is input; accepting a wheel does not introduce an extra cancellation side effect.
- Call `beforeLines` at the source pre-layout event, then `layout` at priority `99`, preserving event order. The supplied list is deliberately mutated in line mode. Layout/cache updates still happen when modification is bypassed; configured scale is included exactly as in the source.
- Implement the required `TooltipHook` with the version's native tooltip event/compositor and call `apply`. It receives recovered geometry and configured base scale. The interface does not silently render a replacement tooltip; a null compositor fails explicitly. Font measurement, item image drawing, matrix/compositor setup and final rasterization remain native.

`Properties` save/load is a portable transport with callback ordering, not the original option JSON schema, settings UI or event bus. No runtime assets are requested (`RESOURCE-REQUEST.json` is empty). The portable class compiles without game or third-party classes; integration still requires the stated native services.

## Independent verification and source export

From this module directory in PowerShell 7:

```powershell
& ./Verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' -ExportSource
```

The script compiles only this module plus shared API/core/render with `--release 17`, an empty external classpath/sourcepath and no implicit sources. It runs `ScrollableTooltipsTest` and `SharedHudTest`, then checks JDK-only dependencies with `jdeps`. Durable test logs and receipts live in `verification/runs/<id>/` and `verification/latest.json`; generated classes/JARs stay in `build/standalone/<id>/`.

The source export contains module source/tests/docs/evidence and `_shared` snapshots. Its extracted verifier requires those bundled sources and verifies every `SOURCE-MANIFEST.json` hash before compiling. The extracted and standalone JAR hashes must match using fixed JAR timestamps. Extracted receipts/logs are copied outside `build/`. No original JAR, research tree, native code or real configuration is used by either test run.

Fixtures cover option callbacks, identity and slot transitions, wheel gates/axis priority, integer wheel scaling, line removal/clamp, special-item version gates, transformer ordering, target retiming, backward time, reset-retained state, configured-scale cache arithmetic and required compositor/clock failures. See `AUDIT.md`, `evidence/final-integrity.json` and `verification/batch03-final.json` for audit and build receipts.
