# Hurt Cam

Java 17, JDK-only implementation of source ID `HURT_CAM`, initially disabled.
[HurtCam.java](src/main/java/dev/lunarmodules/modules/hurtcam/HurtCam.java) exposes the recovered
intensity hook, raw old-camera-tilt setting, persistence, aliases, and integration lifecycle.
It has no shared source dependency and does not construct a camera matrix.

## Source and bytecode

Original owner:
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RRIIHIRHRCOROIRHHIRRIROHCOCRRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_89/HurtCam`.
Source SHA-256: `91fcc5625d2519258aab22c7e540fe14a303429a6dec4f5348de7ccc88794e7e`.
The original inventory's `VERIFIED` source status is unchanged; it is not a runtime claim.

| Recovered path | Portable entry point | Local evidence |
| --- | --- | --- |
| Constructor `super(false)`, option defaults, ID | constants and `settings` | [source](evidence/source/HurtCam.java), [original javap](evidence/bytecode/HurtCam.java.javap.txt) |
| `m_19887()` | `intensity()` | [source](evidence/source/HurtCam.java), [original bytecode](evidence/bytecode/HurtCam.java.javap.txt) |
| `getOldCameraTilt()` | `oldCameraTiltOption()` | [source](evidence/source/HurtCam.java) |
| `m_14855` UI hidden predicate and `.m_26566(16)` | `intensityControlHidden`, `OLD_CAMERA_TILT_UI_VERSION=16` | [source](evidence/source/HurtCam.java) |
| `m_14853` aliases | `ALIASES` | [source](evidence/source/HurtCam.java) |
| Numeric clamping without decimal rounding | intensity setter | [C_02697](evidence/source/C_02697.java), [original numeric-setting bytecode](evidence/bytecode/C_02697.java.javap.txt) |
| Registry and framework lifecycle | required installer/close | [C_02860](evidence/source/C_02860.java), [C_04291](evidence/source/C_04291.java) |

See [owners.json](evidence/owners.json) for original class/copied-source hashes,
[provenance.json](evidence/provenance.json) for original JAR/mapping/ledger hashes, local
per-class mapping and ledger extracts, and the unchanged [inventory row](evidence/inventory-row.csv).
Evidence text is local and works after source archive extraction.

## Behavior and settings

| Key | Default | Source constraint |
| --- | --- | --- |
| `enabled` | false | constructor state |
| `disableHurtCam` | false | boolean |
| `hurtShakingIntensity` | `1f` | clamp `0f..2f`, rounding0 |
| `oldCameraTilt` | false | raw boolean; original UI metadata argument16 |

`intensity()` returns `1f` while disabled, `0f` when enabled and `disableHurtCam` is true,
and the configured intensity otherwise. The disable option takes precedence. Clamping
uses Float comparison order: negative zero clamps to positive zero, NaN clamps to 2,
and infinities clamp to the endpoints. There is no original interpolation, tick, partial
tick, preview, replay, random, or version arithmetic in this hook.

The old tilt getter returns the raw setting even while disabled. The source supplies UI
metadata `.m_26566(16)`; the port retains that argument without guessing a Minecraft release
or an enable/version condition in a missing camera consumer. The intensity control is
hidden when the disable option is true. Aliases are `nohurtcam`, `nohitshake`, `nohurtshake`,
and `nohitcam` in source order.

Settings `save/load/reset` use `Properties` with the source option keys. Partial load
updates only supplied fields; reset restores constructor defaults. This is a portable
settings transport, not an original Gson-config or UI widget implementation.

`attach` requires a hook installer returning a closeable registration. It must bind this
instance as the source registry's Hurt Cam module, supply the intensity hook at the actual
game call site, and expose the raw old-tilt option separately. Duplicate attachment fails.
`close` invokes cleanup once and permits subsequent reattachment. This module owns no
native framebuffer, texture, clock, or matrix stack.

## Precise remaining boundary

[closure-scan.json](evidence/closure-scan.json) statically parsed 17,432 original class
headers and method-reference entries. The only non-owner member reference to Hurt Cam is
the registry's constructor call. No game class in this JAR references `m_19887()` or the
old-tilt getter. [consumer-scan.json](evidence/consumer-scan.json) additionally lists every
class containing the owner-name bytes: only owner and registry. These scans cannot resolve
reflection, generated classes, or external/native injected code.

The camera consumer, rotation order/sign, hurt/death timing transforms, and old-tilt matrix
path are therefore unavailable. The portable implementation deliberately exposes the
proven hook and raw setting; it cannot apply an unevidenced vanilla camera formula. Actual
camera motion requires the coordinator's version adapter. There is no blanket claim that
camera shaking is integrated or visually reproduced.

## Verification and coordinator requests

[HurtCamTest](src/test/java/dev/lunarmodules/modules/hurtcam/HurtCamTest.java) covers all
enabled/disable/intensity branches, endpoints and Float edge cases, raw tilt behavior,
defaults/keys/persistence/reset, aliases/UI metadata, duplicate/missing installation, and
cleanup. The tests read only local evidence and execute only the new portable code.
See durable [build receipt](verification/build-result.json), [test log](verification/test.log),
and [module-directory/archive receipt](verification/portability.json).

From repository root:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('block-outline','hit-color','hurt-cam') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/block-outline/build/verification"
& ./modules-deobf/modules/block-outline/evidence/verify-portability.ps1
```

This builds only the assigned three plus the shared foundation; the second command compiles
each module independently, runs from each module directory, then repeats from an extracted
source ZIP excluding generated `build/`/JAR files. Historical generated paths remain plain
text in receipts. Research inputs are optional only for evidence recapture, not tests.

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) lists original SHA-256 values for the two
optional Hurt Cam feature-menu icons, absent from the coordinator's batch-02 receipt when
checked. No runtime asset or shared API change is needed for the hook itself. The coordinator
owns icon capture and camera injection. No original/native class was executed, dependency
downloaded, or pixel-parity result claimed.
