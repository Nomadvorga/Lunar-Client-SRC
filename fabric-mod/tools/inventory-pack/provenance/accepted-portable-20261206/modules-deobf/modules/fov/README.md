# FOV

Java 17/JDK-only portable implementation: [Fov.java](src/main/java/dev/lunarmodules/modules/fov/Fov.java).
This implements the recovered base-FOV and dynamic-multiplier handlers, their settings and persistent smoothing state. Native event production and camera consumption require a version adapter. No runtime or pixel parity is claimed.

## Provenance and recovered methods

Authoritative mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_63/Fov`.
Original owner: `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
The inventory source SHA-256 is `c80a7bb20cb4a72b5ac4a95c8aacba2d7ea8ff98b4c01e0d91c48cb0b0302e28`.

| Original mapped method | Portable entry | Evidence |
| --- | --- | --- |
| constructor, `m_14855` | `Settings`, defaults, `dynamicControlsHidden` | [source](reference/client_p_62_p_09_p_63_Fov.java.txt), [original javap](reference/client_p_62_p_09_p_63_Fov.javap.txt) |
| `m_17212(C_04468)` | `onBaseFov` | same source/javap; exact target/write/time order |
| `m_17211(C_04491)` | `onMultiplier` | same source/javap; static path only cancels |
| `m_17213` | `usesStaticFov` | optional external `hasDynamicFov`, absent means true |
| `m_17214` | `calculateMultiplier` | full movement/flying/sprint/bow math in portable code |
| `C_02697.m_09785` | numeric setters | [numeric helper](reference/client_p_54_C_02697.java.txt), [helper javap](reference/client_p_54_C_02697.javap.txt) |
| `C_04725.m_25689/m_25691` | smoothing/adjustment clamps | [source](reference/client_util_C_04725.java.txt), [javap](reference/client_util_C_04725.javap.txt) |

[Mapping](reference/mapping-extract.tiny), [ledger](reference/ledger-extract.tsv), [source/class hashes](reference/hashes.json), [inventory/JAR provenance](reference/provenance.json), and [binary boundary scan](reference/native-boundary-scan.json) are module-local. Hash records with `kind=class` hash the original classfile, not its text disassembly. Anonymous-source copies, where present in evidence sets, contain the enclosing source. Tests never compile reference files.

## Settings and behavior

ID `FOV`, disabled by default; inherited replay-recordable policy defaults true. All six absolute options default 70 with inclusive integer range 30–110: `defaultFov`, `flyingFov`, `slownessFOV`, `speedFOV`, `speedTwoFOV`, `sprintingFOV`. `staticFOV=false`; `smoothFov`, `dynamicFlying`, `dynamicEffects`, `dynamicSprint`, `dynamicBow` are true.

`flyingModifier`, `movementModifier`, `sprintModifier`, `aimingModifier` default 1 in 0–5. The corresponding `Min`/`Max` options default -10/+10 in -200–200. The source's round parameter 2 means `Math.round(value*2)/2`, including negative ties; it is not decimal-place precision. Bounds are independent and may be inverted. The multiplier clamp retains `max(min,min(value,max))` behavior.

Absolute selection runs sprint, flying, slowness, then speed; later matches overwrite earlier ones. Speed amplifier zero uses `speedFOV`, every other amplifier uses `speedTwoFOV`. Missing player/no match uses `defaultFov`. Static mode is the option OR a present false external `hasDynamicFov`. It makes an early base-event write before smoothing and cancels the multiplier event without changing its value.

Smoothing starts at `(lastUpdate=-1,current=70,target=0)`. Target changes reset the timestamp. The first elapsed value is 1 ms, subsequent values are `max(1,now-lastUpdate)`, paused replay uses zero while still storing `now`. The coefficient is the source float expression `.005f*(float)elapsed` clamped to 0–1. Error below `1e-4f` snaps to target. Turning smoothing off snaps without inventing a timestamp update. Disable/re-enable preserves all fields.

The dynamic multiplier retains each float cast, the double movement attribute, independent effect/sprint contributions, double addition and multiplication, and invalid-result reset before bow. A zero walk speed or NaN/infinite intermediate resets the multiplier to 1. Bow identity must be the native bow singleton; duration is divided by 20, capped above 1, otherwise squared (including negatives). There is no extra lower charge clamp.

`saveOptions/loadOptions` expose the original options subtree as JDK maps with default omission. Missing keys reset; setters apply original clamp/round behavior. Typed-map loading rejects malformed/out-of-range values explicitly before mutation, replacing the source JSON codec's logging/error transport. Enclosing module enablement, shared config migration, Apollo broadcasts and replay setting serialization belong to the coordinator/adapter; they are not implemented as fake network services. `Settings.reset()` resets options, not smoothing fields.

## Adapter hooks and precise boundaries

1. Persist one `Fov`. Pass effective configuration enablement to `setEnabled`; pass the inherited subscription decision to `setEventDeliveryAllowed` (default true). [C_04291](reference/client_p_62_p_23_C_04291.java.txt) registers these handlers at priority 100. There is no module preview/HUD/F3 branch.
2. Deliver `C_04466.C_04468` to `onBaseFov`; its sibling `C_04467` is not subscribed. Copy the resulting FOV back to the mutable native event, retaining other fields. [Event evidence](reference/client_p_67_p_10_p_67_C_04466.java.txt).
3. Deliver `C_04491` to `onMultiplier`, propagating its float and cancellation. Resolve player capability, movement attribute, walk speed, effect amplifier and item identity using [C_00556](reference/p_23_p_45_p_67_C_00556.java.txt). Use native `bridge$getSystemTime`, not an arbitrary wall-clock replacement. Replay playback means `Rewind.m_19063()`; paused state comes from the source replay handler ([Rewind](reference/client_p_62_p_09_p_86_p_23_Rewind.java.txt)).

The actual Minecraft camera hook/projection compositor, event producers, native player/config implementations and replay backend are absent from this portable module. [C_00652](reference/p_23_C_00652.java.txt) supplies external bridge instances. Binary scanning covers 17,432 original classfiles; owner references are not proof of event construction. No camera formula, game-version labels or fallback player values are invented. No GPU resources, matrix commands or per-frame render-state push/pop occur in these handlers; cleanup is subscription removal and preserved state, not a guessed camera reset.

## Assets and verification

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) lists original `assets/lunar/icons/features/fov-20x20.png` and `fov-52x52.png` with SHA-256. These are inherited module-menu icons, not camera dependencies. No world assets or shared code changes are requested.

[FovTest](src/test/java/dev/lunarmodules/modules/fov/FovTest.java) runs deterministic bit-exact float fixtures for defaults/ranges/rounding, selection priority, event write/cancel semantics, first/subsequent/backward/paused smoothing, epsilon snap, retained state, movement/bow/NaN/clamps, configuration and local provenance. [verification/receipt.json](verification/receipt.json) retains the selected build result and portable archive checks outside generated output.

From the repository root:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('fov','lighting','fog') -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' -OutputRoot "$PWD/modules-deobf/modules/fov/build/verification"
```

The builder runs this test with the module as working directory. It needs only `reference/` alongside the source; the research tree/original JAR is unnecessary for tests. [verification/verify-portable.ps1](verification/verify-portable.ps1) also checks each isolated module from an extracted source archive. Historical output paths are plain text in the receipt because `build/` and JAR files are excluded from source delivery.
