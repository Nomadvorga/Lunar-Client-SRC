# Audio Subtitles — batch03 portable implementation

Java 17 / JDK only. `AudioSubtitles.java` implements recovered native-subtitle
capture, enable/disable state, placement/persistence, fade/direction policy,
color sampling, actual background/border triangles and ordered native text
commands. Native subtitle production, vector primitives, font and GPU services
remain integration requirements. No client or pixel parity is claimed.

## Authority and evidence

Owner: `com/moonsworth/lunar/client/p_62/p_09/p_59/AudioSubtitles`.
[Inventory](evidence/inventory.csv): constructor registration offset `1236`,
historical original-unit status `VERIFIED`, source SHA-256
`de179eb4b25346fd6bbe31cc9b56d8fb48ead16327ac0dcc1ff48d9680b11ec4`.
Original JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
That status is preserved; portable tests do not promote original-source status.

Local `evidence/` contains 13 recovered source files and static disassemblies of
23 original classes. See [source hashes](evidence/source-sha256.txt),
[original class hashes](evidence/original-class-hashes.json),
[mapping](evidence/mapping.tiny), [ledger](evidence/ledger.tsv), and
[exact method descriptors](evidence/methods.tsv). `javap/` filenames are mapped;
contents are original-obfuscated bytecode. Evidence is static input only and is
never compiled by the tests.

| Original method/helper | Retained behavior |
| --- | --- |
| `AudioSubtitles.<init>`, `m_14963`, `m_14855` | Disabled default, exact support token, clearing on both transitions, native-setting warning, UI option conditions |
| `m_17127`, `m_17128` | Retains the captured subtitle list reference, width and direction vectors; clears those references without inventing native expiry |
| `C_03275.m_15191`, `m_17134`, `m_15193`, `m_15827`, `m_15269` | Native setting/preview gates, current-size update after prior-size placement, direction/fade, text and reset behavior |
| `C_04309.m_21899/m_21901`, `load`, `m_21886`, `m_09395`; `C_04337` | Source anchors, signed offsets, grid input, raw persistence vs doubled exported offsets |
| `C_02748.m_12771`–`m_12774`, `m_12801`, `m_12811`; `C_02046.m_09605`–`m_09608`; `C_04929.m_26627` | Exact color sample expressions, triangle order, border expansion, two-stage bilinear color interpolation and rounding |

The files live under `evidence/source/` at their full mapped package paths.
The sibling Markers evidence capture/index scripts can reproduce these static
extracts; verification does not need those scripts or the research/original JAR.

## Defaults, lifecycle and geometry

ID `AUDIO_SUBTITLES`, disabled by default. Background true, border false,
textShadow false; colors are text `-1`, background `-872415232`, border
`-1627389952`; border thickness `.5f`, range `.5f`–`3f`. Initial position is
`(0,-25,BOTTOM_RIGHT)`, scale `1`, cached dimensions initially zero.

Both enable and disable clear the native capture. Enabling while native
`showSubtitles` is false calls the required warning with `enableAudioSubtitles`.
Native `showSubtitles=false` zeroes dimensions and hides even preview. Support
is the explicit token `X_00011.HIIOHORROIOIHRIIHRHIOORHICRCCO`; no release label
is inferred. `Frame.dispatcherAllows` carries the actual native HUD/replay/debug
dispatcher result. The original subtitle HUD `m_15269()` returns false; adapters
must preserve that policy instead of substituting another HUD's replay policy.

Placement uses previous dimensions and the shared source-derived `HudPlacement`
anchor math. Scale is applied without translating to the HUD origin; text and
meshes receive absolute unscaled coordinates. Current width is the captured
native maximum or preview `80`; height is `9*list.size()+.5f`. Preview contains
the original three strings. Background uses both recovered width-based color
samples `x+width+y` and `x+(y+width)`, including that unusual second expression.
Its six colored triangle vertices are local. Border sampling expands by
`thickness`, while the 24 border vertices expand by `2*thickness`.

The text pass translates `(1,.5+height,0)`. Each usable subtitle translates
`(0,-9,0)`, samples RGB at offsets `0,10,...` and draws using fractional native
widths. A null native location reserves height but skips its row translation
and color offset. Native normalization/dot results determine direction; version
`>=20` reverses both signs. `front<=.5` enables `<`/`>` with the recovered
right-arrow `-width(">")-1` gap. The centered text expression stays
`x+width/2-nativeTextWidth/2`.

Fade duration is `notificationDisplayTime*3000.0`; brightness is 255 below zero,
75 beyond one, otherwise `floor(255+ratio*-180)`. RGB channels multiply that
integer and cast separately; alpha is forced FF. Native subtitle expiry,
deduplication, text translation and list ordering are **not** recreated as a
guessed vanilla subtitle engine: the actual native list is an explicit input.

`resetPosition` restores the constructor offsets and anchor. `loadPosition`
uses missing x/y zero and invalid/missing anchor `bottomRight`. `savePosition`
omits zero offsets and includes anchor when needed. `positionProperties`
exports x/y times two and the effective scale. Common option binding/settings
storage and UI dispatcher are coordinator integrations.

## Native requirements and resources

[NATIVE-BOUNDARIES.md](NATIVE-BOUNDARIES.md) names the exact targets/descriptors.
The unavailable `C_00675.bridge$normalize` and `bridge$dotProduct` implementations
are required through `NativeVectors`; null fails explicitly on non-preview
rendering. There is no guessed small-vector threshold or default native backend.
Font/component, matrix stack, native vertex batch, native subtitle list and HUD
dispatcher services are also required. Color/chroma providers preserve the
existing native option time/version semantics; static values work locally.

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) confirms no module-specific
bundled texture is required. Native fonts/rich text remain runtime inputs. No
shared resource or API file was changed.

## Offline verification

From this module directory, with exported shared source siblings:

```powershell
& ./verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

`AudioSubtitlesTest` covers source defaults, transitions/warning, missing service,
support/dispatcher/native/preview gates, previous-size placement, fractional
text/arrow positions, versions 19/20, null locations, fade endpoints/NaN,
triangles/border vertices, color samples and persistence/reset differences.
The vector and painter test doubles record finite fixture behavior only.

Durable [standalone](verification/standalone.json),
[exact-three build](verification/exact-three.json),
[extracted source](verification/extracted-source.json), and
[completed receipt](verification/receipt.json) are outside `build/`.
`verification/payload-sha256.txt` covers delivered source/evidence/docs/scripts.
The standalone script compiles shared sources plus this module only with empty
sourcepath, runs the test from the module directory and scans JDK dependencies.
The Markers `verify-batch03.ps1` also runs this verifier in a hash-checked source
archive extraction. Original/client/native code is never executed, dependencies
are not downloaded, and recorded geometry is not a runtime/pixel-parity result.
