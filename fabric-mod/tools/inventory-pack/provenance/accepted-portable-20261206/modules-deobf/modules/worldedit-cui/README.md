# WorldEdit CUI

Java 17 port of `com/moonsworth/lunar/client/p_62/p_09/p_30/WorldeditCui`
(`WORLDEDIT_CUI`). Its original source status is `VERIFIED`; statuses for all
copied helpers are retained in `evidence/provenance.txt`, including `MISMATCH`
records for the shared option/JSON helpers. A successful portable build does not
change those historical findings. Original binary SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

## Recovered implementation

`WorldeditCui` ports the root constructor listeners and `m_14855` settings,
`C_03165.m_16267..69`, selection classes `C_03167..76`, shape registry `C_03177`,
and renderers `C_03178.m_16302..03` / `C_03180.m_16302` with
`C_03179.m_16304`. The default selection is a cuboid, the module defaults off,
and position colors are blue/red with a green outline. The three full color
options retain static/chroma codecs and shared `ChromaColor` clock arithmetic.

Both `WECUI` and `worldedit:cui` register at construction. Connection handshake
policy is independent of module enablement: with an advertised channel and a
connection, enqueue UTF-8 `v|3` to the modern channel, preceded by the legacy
channel only when the original named version predicate permits it. Tests capture
commands; they never send packets. Enabled receive listeners accept either channel.

Parsing keeps Java `split("\\|")`, root-locale shape selection, unknown-message
ignoring, unchecked parsing failures and point mutation before volume decoding.
Only `VolumeSelection` consumes the sixth point field; Polygon2D's separate
`Volume` implementation does not. Index gaps append one point, negative indices
fail, and successful messages publish the current selection. Cylinder radii,
height bounds, ellipsoid center/extents and polyhedron triangles remain mutable
models as in the source; no extra wire commands or renderers are invented.

Only CUBOID has a registered shape renderer. Its outline spans coordinate minima
through maxima plus one and emits the original 12 directed edges. All selections
also emit one unit point box per point with alternating position colors. Camera
subtraction uses a matrix translation. Legacy state/depth-mask calls, modern
through-wall line setup, basic shader scope and restoration order are retained.
Each color component samples the source chroma clock separately, in RGBA order.
The source catches `Throwable` without guaranteed restoration on failure; the
port keeps that behavior and requires a failure sink.

## Evidence and native boundaries

`reference/source`, original `evidence/*.javap.txt`, `mapping.tiny`, `members.tsv`,
`consumers.tsv`, `provenance.txt` and `SHA256SUMS.txt` retain local evidence for
39 classes from a census of 17,432 original classfiles. `members.tsv` pairs
mapped/original owners, names and exact JVM descriptors; stable method names
are also visible in the copied declarations and disassemblies.

Required primitives are documented in [NATIVE-BOUNDARIES.md](NATIVE-BOUNDARIES.md).
They include native line buffers/matrices, shader state, dispatcher position,
event posting and actual channel/packet creation. Known cuboid/point geometry and
protocol policy are implemented locally. There is no Minecraft adapter installed,
no reconstructed external game renderer, and no runtime or pixel-parity claim.
`RESOURCE-REQUEST.txt` gives the two exact bundled feature-icon paths and hashes;
the coordinator owns asset capture.

## Reproduce verification

From this module directory:

```powershell
pwsh -File ../waypoints/evidence/VerifyPortable.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

This runs the exact selected-three offline build (`waypoints`, `worldedit-cui`,
`item-customizer`) with a private output root, all four standalone suites from
their module directories, a source-only ZIP extraction/build with an empty
external classpath, byte comparisons and isolated compilation/tests. Reference
classes are not compiled or executed, and neither the original binary nor the
research tree is required for verification. See durable
[verification](evidence/VERIFICATION.txt), [receipt](evidence/BUILD-RECEIPT.json),
[test output](evidence/TEST-OUTPUT.txt) and [manifest](evidence/CONTENT-MANIFEST.json).
