# TimeChanger — batch02 portable implementation

The Java 17 implementation includes every recovered module event, key/time policy, option callback, fog override and historical migration. It is JDK-only. Minecraft world/event integration and visual parity remain untested native boundaries.

## Source identity and evidence

- ID: `TIME_CHANGER`.
- Exact named owner: `com/moonsworth/lunar/client/p_62/p_09/p_58/TimeChanger`.
- Exact original owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCCCRIOCCCOCOHHROCOICRIIHCICIC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
- [Inventory](evidence/inventory-extract.csv), [upstream ledger](evidence/ledger-extract.tsv), [local source](evidence/source/TimeChanger.java), [original static disassembly](evidence/javap/TimeChanger.txt), [member mapping](evidence/TimeChanger.mapping.tiny).
- [Fixture-to-method ledger](evidence/fixture-origin.md), [static fixtures](evidence/fixtures.properties), [owner/helper hashes and original-JAR owner-consumer scan](evidence/provenance.json).

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Upstream source comparison status is preserved; portable compilation does not change that status or establish native parity. Original classes/client/natives were not executed.

## Defaults and behavior

[TimeChanger.java](src/main/java/dev/lunarmodules/modules/timechanger/TimeChanger.java) implements source `m_17112`–`m_17120`, `m_14963`, `m_14855` and the explicit `C_02778` migration.

| Option | Default / range |
| --- | --- |
| Enabled | false |
| `timeChangerTime` | 12000; 0..24000 |
| `horizonYLevel` | 63; 0..63 |
| `useRealTime` | false |
| `increaseTime`, `decreaseTime` | unmodified `KEY_RBRACKET`, `KEY_LBRACKET` |
| `timePassage`, `speed` | false, 1; speed0..20 |
| `overworldSky` | `default`; IDs `default`, `nether`, `end` |

Registration order is `C_04589.C_04591`, `C_04592`, `C_04579`, `C_04508`, then `C_04551.C_04553` only when `MC_VERSION > 5`. Source priority is100. These are opaque event identities; no tick frequency or debounce is invented.

Each delivered `C_04508` polls held increase, then decrease, then passage, then applies world time with false. A screen suppresses keybind polling but does not suppress passage or final application. Modifiers match the source's left Shift, control helper, left Alt and physical configured key checks. Extra modifiers do not inhibit a binding. No world still permits option changes. Programmatic time changes clamp to0..24000; passage can notify at the clamped maximum, then notify again when wrapping to0. Changed-time callbacks apply with true before the final false apply. `initializeUi(world)` performs the source's immediate newly-registered-listener invocation.

Configured world time is `option+18000`, with a single subtraction of24000 when the sum reaches the maximum. It is deliberately not modulo-normalized. Enabling applies with true; disabling invokes real world reset only for version≥36 and a present world. Neither lifecycle transition clears the real-time cache. `C_04591` applies to its event world, `C_04579` is cancelled, and `C_04592` receives the horizon integer converted to double.

The wall-clock path preserves the strict `<3600L` millisecond cache, initial cache0/last0, three separate clock reads on refresh, local hour−6 with `<=0`→+24, and truncating `(seconds+minutes*60)/3.6`. In particular 06:00 yields24000 and 06:30 yields24500, without an added modulo. The deterministic constructor accepts a wall clock and local timezone; production defaults use wall time and the system timezone. This clock is not replay time.

Fog applies only to dimension0 and a nondefault sky: Nether `(0.2F,0.03137255F,0.03137255F)` or End `(0.627451F,0.5019608F,0.627451F)`. Exact float operands are retained. Old-version, absent-world, disabled, default-sky and other-dimension branches leave fog untouched.

## Configuration, UI and boundaries

`settings()` holds persisted values; `effectiveSettings()` can receive a complete external replay/server override snapshot. Overrides are never saved. UI descriptors preserve IDs/order, real-time hiding of configured time and passage, and nested speed visibility. Display translation and actual widgets are supplied by the client settings integration.

`saveOptions()` returns the original sparse options object, including nested keybind values/modifiers and lowercase sky IDs. `loadOptions()` loads time before `useRealTime`, so the time callback observes the previous real-time option. Missing/null keys reset to defaults. Codec-invalid values retain their prior raw option, other options continue loading, and errors are available via `loadErrors()`. Invalid persisted time is not silently clamped. Reset restores raw defaults without clearing an effective override or the clock cache. `migrateLegacyOptions()` performs the recovered +24000 migration explicitly; the caller must select the actual historical profile version rather than applying it to every load.

The required `World` interface is the actual [C_00165 boundary](evidence/source/C_00165.java): dimension ID, `setWorldTime(long,boolean)`, and `resetWorldTime()`. The original bridge has an empty default reset body; the port requires an implementation and does not pretend that empty body restores the server's world time. Real Minecraft adapters must supply the correct boolean semantics and actual reset.

The native integration must supply real event emission/order, world availability, version number, key identity/validation/physical state/current-screen/control helper, and actual event cancellation/horizon/fog mutation. Native binding registration, UI widgets, persistence envelopes, per-option replay/server interception and translations belong to the client framework; portable option maps and typed effective snapshots are provided. No HUD, geometry, texture, shader, random algorithm, or owned render resource exists in this owner. No additional shared API change or asset capture is requested. [resources-request.json](evidence/resources-request.json) is intentionally empty.

## Verification

[TimeChangerTest](src/test/java/dev/lunarmodules/modules/timechanger/TimeChangerTest.java) is a standalone main using module-relative fixtures. It covers defaults, disabled/enabled and version boundaries5/35/36, held keys and modifiers, callback/application order, clamp/wrap, no-world updates, horizon/cancellation/fog, time conversion, the3600 ms cache boundary/backward clock/three reads, zones, config errors, overrides, reset and migration. Fixtures are from the original operands/control flow, not from executing original code.

Use the selected-three command from repository root:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('toggle-sneak','time-changer','weather-changer') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/toggle-sneak/build/verification"
```

The toggle-sneak module's `evidence/verify.ps1` also tests an extracted source archive using only portable/shared sources, the unchanged builder, local evidence and captured icon assets. The builder runs every standalone main from its module working directory; no absolute research-tree fixture path or original compiled class is needed.

[Durable receipt](evidence/verification.json), [selected-three result](evidence/verification/selected3-result.json), [extracted-source result](evidence/verification/source-archive-result.json), [test log](evidence/verification/test.log). Historical generated JAR/archive paths are plain strings in the receipts; `build/` contents are excluded source outputs. Tests establish portable event/data behavior, not working Minecraft hooks or pixel parity.
