# Radio — batch 03 portable recovery

Java 17, JDK only. ID `RADIO`, enabled by the original `super(true)`. This is a
portable state machine and painter with required typed adapters; it does not play
audio or connect to STYNGR. The historical source status remains **MISMATCH /
code-length**, irrespective of the portable tests.

## Authority and bytecode difference

Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_80/Radio`.
The exact original owner and constructor location are in
[evidence/inventory.csv](evidence/inventory.csv). The captured owner source hash is
`09f9290589ae56ecfae4dca7a4ae120ca31e000fcf3e57700037ada3b771e5f0`.

[evidence/ledger.tsv](evidence/ledger.tsv) preserves the original finding:
`m_17915(Ljava/lang/String;)Lcom/moonsworth/lunar/p_23/p_70/C_00705;`
has 11 instructions in the original versus 10 after the historical recompile.
At instruction 2 the original calls `String.valueOf(Object)` on the UUID; the
recompile concatenates a UUID directly through `invokedynamic`. `Radio.cover`
retains the explicit conversion. This identifies the reported differing path;
it does not revalidate or promote that historical compilation unit.

[Radio-mapped.txt](evidence/javap/Radio-mapped.txt) and
[Radio-original.txt](evidence/javap/Radio-original.txt) are static `javap -p -c -s`
outputs. They are never on a compilation or execution classpath. The complete
copied helper sources, mappings, original class hashes and original JAR hash are
under `evidence/`. [capture.ps1](evidence/capture.ps1) reproduces static capture
for these two owned modules only, given the historical research paths.

## Recovered implementation

- Constructor and option callbacks: exact option names, including `boldAristName`;
  volume 50 with UI bounds 0–100; mute false; all four keybinds `KEY_NONE`.
  Cover/progress/scroll/bold song/duration/play button default true; bold artist
  and show-when-empty default false. Both audio options deliberately ignore load.
- `m_17908`, constructor event handlers and `m_17912`: joined artists, asynchronous
  track/control publication, direct progress update, integer volume truncation,
  and track-gated playing state. Server control assignment does not echo RPCs.
- `C_04508` callback: strict `sourceTime-lastFetch > 2000`; a present non-OPEN
  connection clears state and publishes false before still requesting state.
  The fetch timestamp uses a second source-clock read even with no connection.
- `m_17913` plus `C_03009.C_03010.m_14767(Z)...C_03010;`: portable null-player guard,
  `computeIfPresent`, same-reference return when playing is unchanged, and
  preservation of all six other state fields. `Hooks` supplies only a UUID,
  typed map, submit primitive and notification sink; it cannot decide map policy.
- Key/click callbacks: no optimistic playing or skip mutation; unlimited skip
  sentinel -1; exact singular/plural notification selection; disconnect behavior;
  inclusive outer click bounds and strict inner hover bounds.
- `m_17909` / `m_17915` / `C_04879.m_26462, m_26463`: title-keyed cover cache,
  capacity setting 10, maximum 60, 20 minute access expiry, native texture deletion,
  UTF-8 MD5 cache filenames, PNG MIME, fallback resource, and mkdir error reporting.
  A mkdir `IOException` reports `Loading Downloads` and returns, leaving the new
  resource identity cached, exactly as the helper does.
- `C_03393.m_15191`: width 140; height `max(vanillaHeight, backgroundHeight)+4`;
  cover dimensions, source gaps, previous-frame anchor dimensions, progress-off
  offsets, overflow decision order, unclamped progress (including NaN/Infinity),
  duration cast/format, font-returned chroma endpoints, 30 px/s marquee with strict
  2000 ms waits, and 125 ms button hover colors with independent wall time.
- `C_04841.m_26303..m_26311`: target resizing/deletion, one-time resource registration,
  offscreen override order, six mask vertices, four composite vertices, UV math,
  Y offset, explicit shader/blend/depth operands. `C_02046.m_09605..m_09607` supplies
  local gradient/background and extrapolated border math.

Settings are typed mutable fields for integration. Call `setVolume`, `setMuted`
and `backgroundSizeChanged` for UI changes that must trigger source callbacks;
plain field assignment is silent. `Frame.systemTime` is the original game system
clock used by scrolling; `wallTime` is the animation wall clock. The polling
`LongSupplier` follows `C_04834.m_26246`, including its host time/replay semantics.
The four keybind registrations require the original two true flags from
`m_12548(true).m_12547(true)` in the host input adapter.

## Required native boundaries

| Portable interface | Exact source target and integration responsibility |
| --- | --- |
| `Connection` | `C_04657.m_25345(Class,Consumer)` and `m_25361()` STYNGR generated service: `fetchState`, `setPlaying`, `nextTrack`, `setVolume`, `setMuted`, `openSelector`; null RPC controller, generated request values and ignored success callbacks. Preserve readiness separately from connection presence. No audio decoder or local playback engine is supplied. |
| `Hooks.submit`, player map | `C_00488.bridge$submit`, `C_00556.bridge$getUniqueID`, `C_03009.m_14731`. Map values correspond to `C_03010`; `PlayerData` carries the untouched native `C_02428` identity. Invoke scheduled jobs in source order. |
| `Images` | `Files.createDirectories`, error reporter `C_04646.m_25317`, native factory `C_00652.m_01848().m_00667(File,String,C_00705,C_00705):C_00427`, `C_00427.setMimeType`, texture-manager `bridge$loadTexture` / `bridge$deleteTexture`. Native downloader/decoder, async upload and file I/O remain required; no actual network/filesystem service is implemented or exercised. |
| `Canvas` | `C_02042.m_09482/m_09496/m_09492` font metrics, trim and draw endpoint; texture `C_02046.m_09549`; native fill/gradient primitives. Song uses Roboto light/bold 18, artist light/bold 16, durations medium 10. Font metrics are required inputs, never guessed. |
| `RadioStencil.Backend` | `C_00495` framebuffer, `C_00442` registered texture and `C_00424.m_01495` target override. Native flush predicate, main-target pixel dimensions and source scaled-resolution dimensions must be supplied exactly. `maskUsesPositionColorShader` selects original `core/position_color` versus `core/rendertype_gui`; composite uses `core/position_tex_color`. Native vanilla shader implementations are absent here. Preserve the source vertex mode and ZERO mask / premultiplied composite blends. |

The shared HUD dispatcher still supplies debug/overlay/replay gates and effective
version/DPI scale. The local `render` covers module enable/visibility, scale-only
push, placement and painter order; `paint` is available to an already-scaled
dispatcher. Do not apply the ordinary scalar text baseline to this composite HUD.

No adapter has a default no-op implementation. The host must supply all required
primitives. The JDK cache is serial access-order policy, not a reproduction of
Guava's segmented concurrency, admission/maintenance batching or exception taxonomy.
Expiry maintenance can be invoked through `cleanUpExpiredCovers`; it is not an
invented disable callback. The original owner has no disable-time invalidation.
`close()` is explicit host disposal of covers; the optionally shared stencil has
separate ownership and its own `close()`. Neither is called automatically on disable.

## Resources and verification

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) lists seven exact bundled paths,
byte counts and SHA-256 hashes: play, pause, missing art, dirt fallback, and three
Roboto font files. No assets were copied to shared resources. Runtime cover URLs,
downloaded images and native vanilla shader resources remain external inputs.

[verification/delivery.json](verification/delivery.json) is the durable receipt.
It includes the explicit two-ID Java 17 build, per-module isolated builds, module
working directories, extracted archive runs, JDK dependencies, source hashes and
log hashes. Logs and build results are retained beside it. Generated locations
under `build/` are historical plain text because source exports exclude them.

From this directory, run:

```powershell
& ./verify-delivery.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

That script uses `tools/build.ps1` with an explicit selection and private output,
packages only these two module source deliveries plus the shared Java foundation
and unmodified builder, extracts it privately, and rebuilds the selected modules
without the original JAR or research tree. `RadioTest` covers defaults, RPC/event
ordering, clocks, map policy, error paths, cache disposal, placement, source drawing
coordinates, font identities and stencil vertices/state. These tests establish
portable behavior and emitted commands, not native runtime or pixel parity.
