# Communication native integration handoff

The communication install now registers **eleven real bridges**, including Radio.
This is source integration, not a claim that all 85 modules have passed runtime
verification. Root reports whole-project compilation/distribution and production
transformation of **ALL registered targets** passed for its latest completed
versions. Root's build of the latest fixed source, including the Audio Subtitles
startup repair, is running as last reported; its result and actual runtime remain
pending. Those root-reported passes are distinct from this owner's static checks.

Radio authority remains the audited portable
[`Radio` recovery](../../../../modules-deobf/modules/radio/README.md), including
the recovered source references and preserved code-length mismatch. These changes
install its typed native services without changing the frozen portable model.

## Root integration

- Call `CommunicationModules.install()` once. Root has already added this call.
- Include `deobfuscated.communication.mixins.json` in `fabric.mod.json`. It lists
  22 required client mixins/accessors and has `defaultRequire: 1`.
- Continue root-owned registry tick, HUD render and disconnect dispatch. This
  package does not register a second tick/HUD/disconnect loop.
- `install()` registers opt-in evidence through `ModuleEvidence.register` when
  `ModuleEvidence.enabled()` is true. No separate evidence call is needed.
- Actions are exposed through the registered `ModuleBridge.actions()` and
  `/renderhud-communication [module]`. Child editors save the actual parent
  bridge through `PortableModuleRegistry`.
- Optional native policy services are
  `CommunicationModules.serverContext(Supplier<ServerContext>)` and
  `profilePolicy(Supplier<ProfilePolicy>)`. Hostnames alone never supply Apollo
  profile predicates, authoritative game identity, or server restrictions.
- `CommunicationModules.radioServices(Supplier<Optional<Radio.Connection>>,
  Radio.Images)` supplies original typed service implementations if provisioned.
  Install them on the client thread after `install()`. The built-in fallback is
   an explicit local station backend; it does not impersonate STYNGR.

## Client initializer lifecycle review

Read-only review of the eleven communication installers/constructors and config
loads found no concrete startup fault on a fresh launch without saved configs.
Existing configs are loaded synchronously by registry registration during the
Fabric client initializer, when `MinecraftClient.options` may still be null.

Root repaired that saved-config fault in `AudioSubtitlesBridge`, without changing
the portable model. `enabled(value)` now short-circuits the native subtitle option
read when options are null, passing `true` to the model's native-subtitle argument.
The source enable/disable callback still preserves the requested flag and clears
captured state once, while the unavailable-options path emits no warning.
`pendingNativeWarning` is set only for an enabled module with null options;
disabling the module cancels it.

`tick` waits for both actual options and a player, then consumes the pending flag.
It warns only if the module is still enabled and native subtitles are disabled.
It does not call `setEnabled` again, so deferred warning delivery does not clear
subtitle state captured since config loading. Enabled native subtitles consume
the flag without a warning. Source review confirms these branches; validation in
the actual fixed-build client remains pending.

## Implemented behavior and remaining scope

| ID | Installed behavior | Remaining boundary / fidelity limitation |
| --- | --- | --- |
| `audio-subtitles` | Native audible subtitle entries after vanilla expiry/filtering, first nearest sound on ties, native listener vectors, source HUD painter. | Vanilla accessibility subtitles must be enabled; original-version gate is mapped to 1.21.4. |
| `auto-text-actions` | Source literal/contains/regex matching, native message cancellation, local title canvas, ping and local notices, editable actions. Never sends chat. | Desktop notification transport is unavailable. |
| `auto-text-hotkey` | Native keyboard/mouse names and modifier mapping, source activation gates/repeat/rate policy, native command/chat sender, binding/text editor. | Apollo/server restrictions require the authoritative context provider. |
| `chat` | Native history IDs, duplicate replacement/stacking, timestamps, rich native component preservation, local custom filters, alias/copy/visibility actions and bindings. | **MISMATCH retained**. Original smooth/input/layout compositor, bundled profanity catalogs and remote hover-image transport are absent. Vanilla outgoing network length limits remain. |
| `screenshot` | Actual native RGBA framebuffer readback, source flip/crop/PNG naming and metadata, saved-chat actions, clipboard and native local action popup. | **MISMATCH retained**. Upload/auth/tweet/record services absent. World/location/cosmetic metadata absent. |
| `scrollable-tooltips` | Native hovered stack/slot identity, line transforms, animated wheel position/scale and native tooltip compositor. | Bundle special-item bypass retained; original excluded screen classes have no identified 1.21.4 equivalent. |
| `sound-changer` | Native registered sounds and bundled mappings; factors affect initial, ticking, category-adjusted and already-playing sources; native/resource reload hooks and per-sound editor. | **MISMATCH retained**. Separate `sound_settings.txt` and source disabled-callback runtime-volume semantics retained. |
| `kill-sounds` | Real local file catalog/watch/preview and Java Sound backend; native melee/projectile hit/removal correlation, translated death messages, BEDWARS title gate. | Original `kill-sound-chat-patterns.json` absent. Authoritative game context required. MP3/device support depends on installed Java Sound providers. |
| `quickplay` | Actual game/mode/favorite/binding screens, local/resource catalog loader and server-gated command route; saved state retained without catalog. | Original `hypixel/quickplay.json` absent. No game list is fabricated; no live server queue proof. Native widget styling differs. |
| `nick-hider` | Native chat/tab/nameplate/skin hooks, own-name/nick aliases, local default skin and lobby suppression, source mutation callbacks. | Other-player observation requires `profilePolicy`; original prohibited-name catalog, book/sign observation and renderer-cache service absent. |
| `radio` | Registered source `Radio` model, typed connection/controls/polling, explicit configured stations, native JDK PCM stream playback, volume/mute/pause/next/list actions, four native bindings, source HUD painter. | **MISMATCH retained**. STYNGR catalog/RPC/auth and original player-state transport absent. Local images use bundled missing art or explicitly supplied file PNGs. Native font mapping/truncation is used; Roboto metrics and original offscreen marquee compositor are not implemented. Unknown-duration streams hide the progress bar. |

## Radio station and audio policy

Adding/saving a station records only its name and source. A user must press
`Play selected (opens file or URL)` to open that source. Loading config, enabling
the module, startup, and tick do not open audio files or connect to external
streams. Next-station behavior is invoked only by its explicit action/hotkey.
Disconnect, disable, stop and client shutdown stop the local stream and release
its device. It does not auto-reconnect or start another station at end of stream.
Queued work checks cancellation before opening a source. An already active
HTTP(S) connect/read uses ten-second timeouts. Skip defers the station change to
the next client tick so the recovered handler can finish reading its current track.

The local connection accepts a file path/file URI or HTTP(S) audio stream. It
converts formats supported by installed Java Sound providers to signed 16-bit
PCM, writes a real `SourceDataLine`, and scales samples for volume/mute. PCM/WAV
is the baseline. MP3/AAC/OGG/HLS, station playlists, provider metadata and cover
URLs are not promised. Decoder/device failures appear in the station page and
log. Source volume/mute settings deliberately ignore persisted load, as the
recovered options do. The station list and display/HUD/binding settings persist.
The owned ARGB color page persists source song, artist and progress colors as
scalar values and applies them to the recovered color interfaces; the generic
reflection settings transport cannot serialize those functional interfaces.

## Opt-in behavior evidence

All scenes use the real root `ModuleEvidence` runner and framebuffer capture.
The communication contributor is inactive without its opt-in property. It
requires the harness integrated world. Generic settings captures are supplemented
by these scenes:

| Scene | Exercised behavior / provenance |
| --- | --- |
| `communication-chat-history` | Synthetic local messages enter native ChatHud and prove duplicate replacement, a timestamp and preserved native hover style. No transport provenance is claimed. |
| `communication-nickname-chat` | Actual session name in a synthetic local native message becomes the configured own alias. |
| `communication-local-title-action` | Seeded local trigger is cancelled in ChatHud and source title reaches the real HUD canvas. |
| `communication-hotkey-captured-sender` | The installed adapter dispatches a seeded F8 binding to a captured sender; only a local receipt is displayed. |
| `communication-framebuffer-capture` | Actual communication capture hook reads the current framebuffer into a newly created source PNG and emits saved-chat actions. |
| `communication-screenshot-unavailable-popup` | The new capture's local command opens the actual unavailable-service popup. No upload/share/copy/delete of user data. |
| `communication-audio-subtitles-native-audio` | A real registered chest sound passes native audible subtitle capture and source HUD drawing. |
| `communication-sound-changer-native-audio` | Actual SoundSystem factor hook observes initial 25%; an existing native source is updated to 60%. |
| `communication-long-item-tooltip` | A local native ItemStack with 70 lore lines is hovered in a real container screen; installed wheel/line/scale hooks transform it. |
| `communication-kill-sound-local-preview` | A newly generated PCM WAV enters the real file catalog and native Preview button/Java Sound path; actual device frames are observed. Unavailable device and missing original patterns are explicit blockers. |
| `communication-quickplay-catalog-route` | Native catalog action opens real supplied games or records the missing catalog blocker. |
| `communication-radio-local-station` | The native Play button opens a generated local WAV on a real SourceDataLine and actual device frames are observed. Source Radio painter/mute/pause/resume and the native skip binding run through the typed connection; skip opens the local fixture again. Decoder/device failure blocks coverage. |
| `communication-radio-unavailable` | Actual original-service status route reports STYNGR absent. Local playback is not proof of the original provider. |

Smoke suppresses remote sends and communication playback. Evidence suppresses
chat/command network transport and remote Radio station URLs, while permitting
the explicit native/local audio fixtures. No evidence scene connects to an
external stream. Local fixture provenance is recorded in scene descriptions;
no renderer/framebuffer is fabricated. Scenarios restore temporary in-memory
options, stop only their own audio, and delete only their newly created WAV
fixtures. The newly created screenshot is retained for review. No user file is
deleted, uploaded, or shared. The contributor does not persist scene options.
Restoration runs on the next scene, on the final restore scene and on client
shutdown, including an early harness stop. Native audio scenes temporarily set
master/block volume and subtitle options, restoring those values afterward.
Missing native playback/subtitle/factor observations produce a visible blocker;
that condition still requires root to investigate device, resource and hook state.

## Validation and exact outstanding work

`native-contract-check.json` reports **PASS: 22 mixin classes, 27 native classes,
57 member/descriptor checks** against cached named 1.21.4 jars, including the new
public evidence/Radio adapter surfaces. The refreshed snapshot includes root's
Audio Subtitles startup fix and records native jar, source and mixin config
SHA-256 values. Its `lifecycleReview` records the manual source review above;
`rootReportedValidation` separately records root's reported validation status.
Those annotations are not produced or established by the descriptor checker.
Reproduce the static portion with:

```powershell
py -3 fabric-mod/docs/deobfuscated-modules/communication/verify-native-contracts.py
```

This owner's check uses read-only `javap`; it does not compile, run AP, transform
mixins or launch a client. Root separately reports whole-project compilation and
distribution passed, and production transformation of **ALL registered targets**
passed on its latest completed versions. The report does not bind those passes to
the source hashes in this refreshed receipt. Root's latest fixed-source build was
still running at the last report; no completion result is claimed here. An earlier
actual launch failed before world entry; fixed-build runtime and communication
behavior evidence remain **pending**. No Gradle tasks or client runs were performed
by this owner.

The earlier `syntax-check.txt` reports **PASS: 41 Java sources parsed, zero syntax
errors** and predates the startup fix. It was not regenerated for this review.
`verify-syntax.jsh` only parses syntax: no type attribution, compilation, AP or class
output. It can be rerun with `jshell --feedback concise
fabric-mod/docs/deobfuscated-modules/communication/verify-syntax.jsh` from repo root.

Root still needs to:

1. Report the result of the running latest fixed-source build/distribution and
   identify the resulting artifact; the earlier whole-project pass is recorded.
2. Confirm AP coverage for the fixed version and required mixin application in
   the actual client; root's completed all-target production transform pass is
   recorded separately from gameplay. The
   repaired subtitle contract uses exact `text`/`sounds` and `location`/`time`
   field accessors, with no private-return-type invoker and no `require = 0`.
3. Run the opt-in all-module evidence and inspect the real images/assertions.
   Static descriptors and the reported production transform do not prove native
   rendering, sound device availability or successful playback. Exercise both a
   fresh config and saved Audio Subtitles config: enabled/disabled while options
   are null, one deferred warning with native subtitles off, no warning with them
   on, and no additional capture reset when the warning is delivered.
   Check chat duplicate replacement/native styles, hidden-trigger cancellation,
   title visibility, native subtitle capture, initial/live sound factors, long
   tooltip line removal/scale, new screenshot PNG/popup, Java Sound device frames,
   Radio stop/pause/resume/skip and startup with saved external stations remaining
   idle. Use a dedicated evidence config and the harness integrated world.
4. Supply the original Quickplay and Kill Sounds catalogs plus authoritative
   Apollo/game/profile services to close those scopes; supply original STYNGR,
   image/font/stencil/player-state services for Radio equivalence. The preserved
   Chat/Screenshot/Sound Changer/Radio **MISMATCH** statuses must not be promoted.

Absent those services and runtime results, report installed behavior and blockers;
do not report complete 85-module runtime success.
