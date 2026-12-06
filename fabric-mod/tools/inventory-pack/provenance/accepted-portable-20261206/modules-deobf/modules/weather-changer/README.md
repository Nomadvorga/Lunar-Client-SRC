# WeatherChanger — batch02 portable implementation

The Java 17 implementation covers all behavior recovered from the available module owner and color/config helpers. The original JAR does not expose a recoverable direct version consumer that implements precipitation/lightning rendering; this remains an explicit native integration limitation, not a guessed weather effect.

## Source identity and evidence

- ID: `WEATHER_CHANGER`.
- Exact named owner: `com/moonsworth/lunar/client/p_62/p_09/p_50/WeatherChanger`.
- Exact original owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IICICHCOORCHOCOHHHRIICIRCOOROC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
- [Inventory](evidence/inventory-extract.csv), [upstream ledger](evidence/ledger-extract.tsv), [source](evidence/source/WeatherChanger.java), [original static disassembly](evidence/javap/WeatherChanger.txt), [member mapping](evidence/WeatherChanger.mapping.tiny).
- [Fixture origin and consumer findings](evidence/fixture-origin.md), [static fixture file](evidence/fixtures.properties), [provenance, exact helper owners/hashes and consumer scan](evidence/provenance.json).

Original JAR SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. The upstream comparison status remains unchanged. Evidence was copied/read statically with `javap -p -c -s`; original classes/client/natives were not executed.

## Implemented behavior

[WeatherChanger.java](src/main/java/dev/lunarmodules/modules/weatherchanger/WeatherChanger.java) implements the constructor/options, mode enum/translation, `m_14855` UI, `m_16797` and `m_16798`, inherited option maps, effective overrides, and recovered color behavior.

| Option | Default / range |
| --- | --- |
| Enabled | false |
| `weatherMode` | `clear`; enum IDs/order `natural,clear,rain,snow` |
| `rainStrength` | 1F; 0F..1F |
| `rainColor` | white ARGB−1; chromafalse, speed40 in1..100, type`wave` |
| `thunderStorm`, `playThunderSound` | false, true |
| `lightningFreq` | 1F; 1F..20F |
| `lightningRadiusXZ` | 128F; 8F..512F |
| `lightningOffsetY` | 0F; −64F..64F |

`rainStrength()` intentionally returns0 only for CLEAR. It does not check enabled and does not replace NATURAL with incoming native strength. `precipitationActive(nativeStrength)` first checks enabled, then returns true for RAIN/SNOW even with configured strength0, true for NATURAL only when incoming strength>0, and false for CLEAR. The strict comparison retains negative-zero/NaN behavior.

The constructor registers no events, and no lifecycle cleanup/reset-world/render resource ownership is present. `setEnabled` consequently does not invent world writes or scheduling. UI hides rain strength/color only for CLEAR; thunder's child controls depend on thunder itself, independently of mode.

Rain color uses the source's normalized RGB→integer RGB→HSB operations, alpha and the shared recovered WAVE/SHIFT arithmetic. Chroma receives scaled resolution and a required source/replay-aware nanosecond provider; wall time is not substituted. Fixed colors do not require a clock. Enum display names use a required `settings` translation provider.

## Config and native limitation

Typed settings enforce recovered valid ranges. `settings()` is persisted state and `effectiveSettings()` can be a complete external replay/server snapshot; that snapshot is never saved. `saveOptions()` returns a sparse original options object, including nested color children and lowercase `wave/shift` IDs. Primitive color values and `Integer.decode` strings are supported. Missing/null parent options reset their raw value; color children are visited only in the original nested-object path. Invalid codec values retain the prior raw value, errors are exposed by `loadErrors()`, and loading continues for other options. Explicit full option reset includes color children and does not remove an external override.

The entire original-JAR owner-name scan in [provenance.json](evidence/provenance.json) finds four direct consumers only: this module, its mode enum, its [compiler switch table](evidence/javap/WeatherChanger$1.txt), and [C_02860 feature registration](evidence/source/C_02860.java). The switch helper contains enum indices, not a precipitation compositor. The owner has no geometry, lightning RNG/scheduling, sound timing or rendering/event algorithm. The external version-specific implementation is not recoverable from those supplied classes. Reflective/external/native consumers are outside what the scan proves.

`nativeOptions()` exposes enabled plus actual effective options for a real version hook. The two recovered helpers are directly callable. `renderNativeWeather()` throws `UnsupportedOperationException` explaining the missing precipitation/lightning consumer; it does not silently succeed, draw a substitute, or generate guessed vanilla behavior. To produce actual changed weather, integration must provide real Minecraft version hooks for precipitation type/strength/color and the unknown thunder/lightning behavior from an authoritative implementation. Correct geometry, emission frequency, sound policy, shader/render state and event timing for that absent implementation cannot be claimed from the available owner.

Native setting widgets, persistence envelopes, translations and per-option replay/server interception remain framework integration work; portable option maps/UI descriptors and effective snapshots are present. There are no module-owned bundled assets or shaders in the recovered owner. [resources-request.json](evidence/resources-request.json) is empty. No shared source/API change is required; obtaining the actual missing weather consumer is an integration/source-recovery need.

## Verification

[WeatherChangerTest](src/test/java/dev/lunarmodules/modules/weatherchanger/WeatherChangerTest.java) is a standalone main. It covers defaults, every mode enabled/disabled, zero/negative-zero/NaN/infinity predicates, UI visibility, typed boundaries, source enum order, sparse config and nested-color traversal, invalid-load retention, lowercase IDs, deterministic color sampling, translation, override/reset and the explicit unsupported native-render path. Local fixtures and original static disassembly work from the module directory and extracted source archive.

Run only the selected three with the existing offline builder from repository root:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('toggle-sneak','time-changer','weather-changer') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/toggle-sneak/build/verification"
```

The toggle-sneak module's `evidence/verify.ps1` additionally rebuilds/tests an extracted archive of explicitly selected portable/shared sources, local evidence, unchanged builder and the two captured icons. Original binaries and compiled classes are absent from that archive.

[Durable receipt](evidence/verification.json), [selected-three result](evidence/verification/selected3-result.json), [extracted-source result](evidence/verification/source-archive-result.json), [test log](evidence/verification/test.log). Generated artifact/archive paths are historical plain strings in receipts; `build/` outputs are excluded from source deliverables. Runtime checks are portable JDK tests only. They do not establish precipitation rendering, thunder integration, live native behavior or pixel parity.
