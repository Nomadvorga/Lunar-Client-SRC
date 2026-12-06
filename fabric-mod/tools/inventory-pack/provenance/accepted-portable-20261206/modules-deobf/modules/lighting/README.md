# Lighting

Java 17/JDK-only implementation: [Lighting.java](src/main/java/dev/lunarmodules/modules/lighting/Lighting.java). Gamma override selection, shader confirmation, notifications, key input and option lifecycle are recovered. The native gamma/lightmap implementation remains a required service. This is not a claim of runtime or pixel parity.

## Provenance and methods

Mapped owner `com/moonsworth/lunar/client/p_62/p_09/p_33/Lighting`; original owner `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HHIICHROIRHHCIRCIIOCOOHICCRIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`, recorded in [provenance.json](reference/provenance.json) and [mapping-extract.tiny](reference/mapping-extract.tiny).
Authoritative source SHA-256: `c4525ff42bcaccaf3106c74a3f8cee30bfe0e0063b893bffdc59ede99ca00be8`.

| Recovered path | Portable entry | Local evidence |
| --- | --- | --- |
| constructor / `m_14855` | defaults, `initializeOptions` | [source](reference/client_p_62_p_09_p_33_Lighting.java.txt), [original javap](reference/client_p_62_p_09_p_33_Lighting.javap.txt) |
| `m_16353` | `isFullBrightActive` | effective enabled AND option, independent of event delivery |
| `m_16354`, `C_04508` callback | `onGameSettingsEvent`, option refresh | source/javap above |
| `m_14963` and anonymous `close` | `onEnablementChanged`, `answerConfirmation`, `onConfirmationClosed` | [anonymous javap](reference/client_p_62_p_09_p_33_Lighting-1.javap.txt) |
| `m_16355` | `onAutomaticDisableRequested` | replay no-op, optional 3000ms notification, disable |
| `C_02690.m_12422` / `C_02754` | `onKeyInput` | [dispatcher](reference/client_p_49_p_66_C_02690.java.txt), [binding](reference/client_p_54_C_02754.java.txt), respective `.javap.txt` siblings |
| legacy fullBright key migration | `migrateLegacyFullBrightKey` | [C_02780](reference/client_p_57_p_10_p_10_C_02780.java.txt), [javap](reference/client_p_57_p_10_p_10_C_02780.javap.txt) |

Also retained: [hashes](reference/hashes.json), [ledger](reference/ledger-extract.tsv), [consumer scan](reference/original-class-consumers.json), [native-boundary scan](reference/native-boundary-scan.json). `kind=class` SHA-256 is the binary class hash; it is not the disassembly text hash. Anonymous `.java.txt` copies contain the enclosing source, while anonymous javap describes the real inner class.

## Settings, callbacks and state

ID `LIGHTING`, enabled by default, inherited replay-recordable default true. `fullBright=true`; `brightnessBoost=1f` in inclusive 1–10, no rounding parameter; `fullBrightToggle=KEY_NONE` with no modifiers. All original key enum identities are retained; native/platform key codes are resolved externally. UI groups are `performanceOptions` (fullBright/key) and `brightnessOptions` (boost).

Call `initializeOptions()` once at the source options-registration phase. The warning callback is non-immediate; the two gamma callbacks registered with `m_12599` run immediately and in order. While enabled, a settings event applies 100f when fullBright is on, otherwise the boost; disabled callbacks do not write gamma. Disabling calls `removeGammaOverride()` after any warning. The implementation never saves a guessed vanilla gamma or writes one back. The native service must remove its override layer and reveal the underlying setting, including changes made while overridden.

Enablement queries both optional shader providers. External `hasShaders=true` wins over enabled integration with pack unequal to the exact string `"(off)"`. A conflict displays `gui.lightingConfirm` and returns before gamma application. Accept writes external pack `"OFF"` preferentially or disables integration shaders, refreshes gamma, then closes the screen. Deny disables then closes. An unanswered close disables; the shared answered flag is cleared on close. The adapter must deliver close callbacks once and retain the matching confirmation token. `answerConfirmation` consumes the normal close itself if no reentrant native close already did so.

Disable-in-world warning requires world, fullBright and the unknown version predicate `OIHOHIIHIRICCOIIHICHCHRRHRCIRR`; duration 5000ms. It deliberately has no replay/manager-present gate. Turning the fullBright option off adds manager-present and not-in-replay checks, also 5000ms. Key toggling uses the silent setter and bypasses the warning callback. Automatic disable does nothing during replay; otherwise, when enabled, it issues a null-checked 3000ms notification and performs regular disable. Notification keys and `gui.lightingMod` translation path are retained in `Message`.

The key dispatcher has no owning-module gate for this binding, so the option can change while Lighting is disabled. It rejects open screens, checks required native left-shift/left-alt and source Ctrl predicate, then handles the matching native key-down state and press event. Extra unrequired modifiers are permitted. Release state retains the inclusive 200ms short-release threshold. Mouse events map zero-based button `n` to `KEY_MOUSE(n+1)` in the adapter. No key code or current-screen fallback is invented.

Current options save/load use JDK maps, default omission and the original keybinding object schema. Reset affects options, not effective module enablement. Malformed typed maps fail explicitly instead of reproducing JSON codec logging. `migrateLegacyFullBrightKey` retains the source pre-keybinding-codec migration; the coordinator must subsequently run its shared migration into the current key object. Historical `gammaFromFile`/`skip_lighting_bl` migration is in [C_02784](reference/client_p_57_p_10_p_10_C_02784.java.txt); it is a shared one-time config migration, not a periodic module gamma write. Network/Apollo and replay-setting serialization belong to shared integration.

## Native services and limits

Required `GammaOverrides` targets [C_00499](reference/p_23_p_45_p_62_C_00499.java.txt) methods `bridge$setGammaOverride(float)` and `bridge$removeGammaOverride()`. Both are abstract interface methods in the supplied binary; no implementation or gamma/lightmap formula is present in the portable module. The static scan of 17,432 original classfiles found no direct concrete implementor of that interface. [C_01931](reference/client_p_10_p_10_p_10_C_01931.java.txt) is another caller, not a recovered implementation. Gamma ownership among other runtime override users requires native integration testing.

Required `Shaders` targets optional [C_00643](reference/p_23_p_63_C_00643.java.txt) `hasShaders`, [C_00651](reference/p_23_p_63_C_00651.java.txt) `setShaderPack`, and [C_04675](reference/client_p_87_p_23_C_04675.java.txt) `lunar$areShadersEnabledInConfig/lunar$getShaderPack/lunar$toggleShaders`. Source-optional providers are represented with `Optional`; service objects themselves are required. Native implementations must preserve the original optional lookup semantics if a provider disappears while a confirmation is open.

`UserInterface` must supply the translated confirmation, screen lifecycle and real notification objects. A null notification is allowed only where the source checks it (automatic disable); other branches fail explicitly. World presence, game-settings event cadence, player input polling and replay activity are native inputs. [C_00652](reference/p_23_C_00652.java.txt) registers external bridge instances. The version enum mapped as `p_83/X_00011` is absent from the original JAR and named tree; its raw predicate remains a typed named boolean, with no guessed release threshold. [Rewind.m_19063](reference/client_p_62_p_09_p_86_p_23_Rewind.java.txt) means playback handler present, not recording active.

Use `onEnablementChanged` after publishing the effective enablement transition; use `setEventDeliveryAllowed` for the inherited priority-100 subscription gate. These are game-state events, with no module preview path or independent HUD geometry. No framebuffer, texture, vertex or matrix passes are present. Override removal is the source state-restoration path and is tested against a backend whose underlying gamma changes while overridden. Native rendering, lightmap recomputation, event production and shader/UI engines are not supplied or simulated as game behavior.

## Resources and verification

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) requests only original `lighting-20x20.png` / `lighting-52x52.png` module-menu icons with hashes. There are no module world textures/shaders or requested shared code edits.

[LightingTest](src/test/java/dev/lunarmodules/modules/lighting/LightingTest.java) covers initialization/event order, gamma removal/restoration, shader provider/pack/accept/deny/close branches, all warning booleans/replay gates, key/modifier/release behavior, defaults/config/migration, required-service failure and portable source/bytecode evidence. Tests run with this module as working directory. [verification/receipt.json](verification/receipt.json) retains actual build and extracted-source results outside generated output.

Build only this owner's selected three using the command in [FOV README](../fov/README.md), with JDK 17.0.19.10 and private output `modules/fov/build/verification`. The tests require local `reference/` only, never the research tree or original JAR. `build/` and JAR paths in receipts are historical plain text; generated files are not source deliverables.
