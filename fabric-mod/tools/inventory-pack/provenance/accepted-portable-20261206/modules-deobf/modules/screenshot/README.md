# Screenshot

Portable Java 17 implementation of `SCREENSHOT`, owned by
`com/moonsworth/lunar/client/p_62/p_09/p_88/Screenshot`.
The original inventory and ledger status remains **MISMATCH**. This port does
not change the original source's verification result.

## Implemented behavior

`Screenshot` retains the enabled default; automatic copy off; copy, upload,
tweet and world-details options on; unlisted privacy; option-group order;
keyboard/mouse interception and replay predicates; command validation;
literal-space argument splitting; UUID parsing; timestamp collision naming;
chat component colors, decorations, hovers and actions; and browser payloads.
Mouse events supply the original effective repeat value of false. Keyboard
repeats still cancel the native event but do not start another capture.

`ScreenshotImages` keeps readback at `(0,0)` in RGBA8, the source `m_01544`
texture-size override, one worker per completed readback, channel conversion,
vertical row swaps and padded framebuffer cropping. A custom image callback
runs after conversion and flipping, before ordinary composition. Plain saves
create parents and complete after writing. Metadata saves prepare `lc_1` and
`lc_2` PNG text, issue the optional record request, write, optionally copy, queue
chat, then complete. Metadata or record failure retries a plain PNG. A failed
fallback or canonical-path `IOException` follows the outer warning path and
does not call completion. Storage owns actual file creation; the portable
encoder uses memory and disposes its JDK image writer.

`ScreenshotMetadata` implements the generated protobuf field numbers and wire
types used by this producer, player/state priority, perspective, visible-player
selection at source distance `<=100.0`, first-person self omission, first-match
emote catalog lookup, cosmetic narrowing, weather priority, float casts and
world-details filtering. Stored `lc_1` omits dimensions; the separate
record-screenshot request adds them. The independent external Location message
is a required wire input, not a fabricated location.

`ScreenshotUpload` builds the Base64 JSON POST, exact headers and endpoint suffix,
status-specific errors, authorization callback, worker/UI queue order, copy
precedence and tweet URL. No transport is installed. Its progress stream retains
the original JDK dispatch quirks: `read(byte[])` counts twice, offset reads once,
and JDK 17 `readAllBytes()` bypasses the counters. Callbacks can exceed 100; only
rendering clamps them. Interruption is wrapped without adding a reinterrupt.

`UploadProgress` implements the iconless/titleless source popup: wrap width
`200-6-8`, minimum width 125, 6-point text margins, 8-point rows, minimum body
height 20 plus 14, radius 4 and the original gradient/bar colors. The bar starts
at `(x+2,y+height-10-2)`; its inner width is `(width-6)*(clamp(progress)/100.0F)`.
It retains independent 250 ms quadratic entry/exit animation and 2500 ms life;
incomplete progress refreshes the lifetime when remaining time is queried.
`PopupGeometry` expands the shared helper into three fill rectangles, four
filled corner arcs and two borders with four arcs and four line rectangles
each. Arcs retain ten segments, the 8192-entry source cosine table, original
float/double operand order, triangle ordering and source Z versus literal zero
Z. A normal progress draw submits 25 triangle batches and 798 vertices, plus
font calls. Font measurement/wrapping and native triangle submission are the
remaining drawing adapters; no recovered tessellation is delegated to them.

## Original evidence

All links below are local text evidence; none is compiled or executed.

| Producer or consumer | Portable responsibility | Evidence |
| --- | --- | --- |
| `Screenshot.m_19849..m_19854`, `m_19859` | Input/validation/commands, options, naming | [source](evidence/source/Screenshot.java), [original javap](evidence/bytecode/Screenshot.javap.txt) |
| `C_03695.m_19865..m_19869` | Flip, capture orchestration and RGBA8 request | [source](evidence/source/C_03695.java), [javap](evidence/bytecode/C_03695.javap.txt) |
| `C_03697.run`, `m_19876..m_19883` | Image save, metadata, state and player selection | [source](evidence/source/C_03697.java), [javap](evidence/bytecode/C_03697.javap.txt) |
| `C_03692.run`, `C_03696`, `C_03693` | Upload, response policy, progress stream | [worker](evidence/source/C_03692.java), [upload](evidence/source/C_03696.java), [stream](evidence/source/C_03693.java) |
| `C_02246.m_10935`, nested `C_02247` | Browser callback and authorization | [source](evidence/source/C_02246.java), [javap](evidence/bytecode/C_02246.javap.txt) |
| `C_03698`, `C_02130.m_10008/m_10026/m_10028`, `C_02034` | Popup geometry and animation | [progress](evidence/source/C_03698.java), [base](evidence/source/C_02130.java), [easing](evidence/source/C_02034.java) |
| `C_02046.m_09565..m_09575/m_09595/m_09600/m_09611`, `C_04798` | Popup fill/border meshes and lookup trigonometry | [drawing closure](evidence/source/C_02046.java), [math](evidence/source/C_04798.java) |

[owners.json](evidence/owners.json) records mapped and original class identities,
source hashes and original class-entry hashes. Each owner has mapping/ledger
extracts and original `javap -p -c -s` text. Generated protobuf sources establish
field identities. [provenance.json](evidence/provenance.json) pins the original
JAR, mapping and ledger hashes. [RECONCILIATION.md](evidence/RECONCILIATION.md)
identifies the exact 110-versus-102-instruction command mismatch: original
nonnull-receiver checks and runtime `_tweet`/`_copy` concatenation, retained here.
The verbose javap records the invokedynamic recipes.

## Integration and verification

[INTEGRATION-REQUEST.md](INTEGRATION-REQUEST.md) identifies required targets,
descriptors, event gates and thread ownership. Missing adapters fail at their
use sites; this module does not install a client, renderer, filesystem, browser,
authorization service, telemetry service, clipboard or network implementation.
Popup placement/configuration belongs to the shared popup manager; the module
supplies its size, animation and drawing commands. Original native/version
implementations and browser UI are not reconstructed or runtime-validated.
[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) pins the two original feature
icons; they have not been copied into shared resources.

Run from this directory, using only the installed JDK and this module:

```powershell
& ./verification/verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

The script compiles only `src/main/java`, then `src/test/java`, against an empty
sourcepath and JDK-only classpath. The three standalone suites use generated
in-memory images, synthetic snapshots, deferred queues and captured effects.
They cover PNG metadata/wire goldens, crop geometry, version/replay/repeat gates,
authorization, callback/failure ordering, upload errors, animation and missing
services. Evidence is read as text only. [verification/FINAL-RECEIPT.json](verification/FINAL-RECEIPT.json)
links the durable build, isolation, archive and integrity results; the batch
receipt is [verification/batch03-final.json](verification/batch03-final.json).
Generated historical paths in receipts are plain strings because source
exports omit `build/`, JARs and original classfiles. Passing portable tests is
not a runtime or pixel-parity claim.
