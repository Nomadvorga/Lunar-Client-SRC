**Server Address — `SERVER_ADDRESS`**

Java 17 implementation: [ServerAddressModule.java](src/main/java/dev/lunarmodules/modules/serveraddress/ServerAddressModule.java), with [ServerAddressPainter.java](src/main/java/dev/lunarmodules/modules/serveraddress/ServerAddressPainter.java) for the original string/color operations. Address formatting, hosted-world labels, replay interception, icon staging/upload/deletion, and the custom texture/text HUD are implemented behind typed services.

The mapped owner is `com/moonsworth/lunar/client/p_62/p_09/p_53/ServerAddress2`. Its original owner is:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IOHORHROICOIIHOCIHCRCCIOHHIHRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
```

[ServerAddress2.java](reference/ServerAddress2.java) is the unchanged `VERIFIED` source snapshot, SHA-256 `3abd35715d95fd5c9357a4610052739cff63da6ca50c3cea131c80a440a95a4b`. Its [original dump](reference/original-javap.txt) and [nested renderer dump](reference/ServerAddress2$C_03218-javap.txt) were generated statically with `javap -classpath lunar-original.jar -c -p <original-owner>`. Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. The coordinator's [batch manifest](../../reference/batch-01/manifest.json) records original classfiles, source hashes and disassembly. No original classes were executed.

| Evidence | Implemented behavior |
| --- | --- |
| `C_03218.m_15366` | Dereference the current server's IP before testing hosted-world ownership. Use `owner + translate("playersWorld")` when present; otherwise the raw address verbatim. Intercept `SERVER_ADDRESS/ip`. The caught NPE branch uses editor `na.lunar.gg` or runtime empty string, also intercepted. |
| `m_14963`, `m_16877`, `m_16879` | Enable(true) or `C_04398` decodes a nonempty Base64 icon into a pending image. Empty/absent server/icon clears the active texture reference without deletion and leaves pending data untouched. An empty decode result leaves both prior fields untouched. |
| `m_16876(C_04508)` | If pending exists, delete the old active texture, upload it as `server-icon-thumbnail`, then clear pending. Upload is separate from decode. |
| `m_16878(C_04380)` | Delete/null the active texture only; pending survives. Disable(false) itself performs no deletion. |
| `C_03218.m_15191` | Skip empty text. Brackets only without background. Width is measured text + 8 + optional backgroundHeight square; height always equals backgroundHeight. Paint total background/border, left icon, then text in the remaining area. |
| `C_03218.m_15370`, `m_15369` | Force static width policy false; recover size tuple `10,18,22,40,56,62`. The explicit `hud.staticBackgroundWidthOverride` exposes that policy. |
| [C_04879.m_26460/m_26461](reference/C_04879.java) | Plain Base64 decode, native image bridge, optional result; IOException yields empty after cleanup. Decoder/texture operations remain typed service boundaries. |

There is no additional hide-IP option, port stripping, normalization, or lowercasing in this source. Hiding/redacting can be supplied by the original replay value provider; a nonexistent independent setting was not introduced. A hosted owner does not bypass an absent current server: the first dereference still fails into the preview/empty branch.

| Setting | Default / source bounds |
| --- | --- |
| `hud.enabled`, `serverIcon` | `false`, `true` |
| `hud.x`, `hud.y`, `hud.anchor`, `hud.scale` | `70`, `66`, `TOP_LEFT`, `1` |
| `HUD_SIZE` | Height min/default/max `10/18/22`; width `40/56/62` |
| `background`, `brackets`, `staticBackgroundWidth`, `staticBackgroundHeight`, `textShadow` | All user options default `true`; effective static width is forced `false` |
| `backgroundWidth`, `backgroundHeight`, `border` | `56`, `18`, `false`; this custom renderer ignores static sizing toggles and always uses `backgroundHeight` |
| `textColor`, `bracketColor`, `backgroundColor`, `borderColor` | `-1`, `-1`, `1862270976`, `-1627389952` |
| `borderThickness`, `textAlignment` | `0.5 [0.5..3]`, `CENTER` |

Text Y is `height / 1.88f - fontHeight / 2 + 0.5f`. Centering applies to the area after the icon; inherited left/right alignment is also supported. The icon occupies the full height square, using `minecraft:textures/misc/unknown_server.png` when no active texture exists. `C_02046.m_09554` draws a square full-image quad of side `radius*2`; there is no circular mask. The coordinator's captured original `C_02046` bytecode confirms this helper even though that entire source unit has a `MISMATCH` ledger status.

The [original `C_04309` dispatcher](../ping/reference/C_04309-javap.txt) supplies absolute coordinates under a scale-only push. The painter uses `canvas.push(0,0,scale)` and passes actual absolute, unscaled coordinates to fonts, textures and background/border draws. With an icon, source ordering first computes `areaX=originX+height` and `areaWidth=width-height`; CENTER is `areaX + areaWidth/2 - stringWidth/2`, while texture/background origin is reconstructed as `areaX-height`. These intermediate float operations are retained even when the reconstructed origin differs from `originX`. General HUD x/y offsets, anchor, scale and position grid apply before this sequence. `Layout.textX/textY` stay relative helper metrics, not a source-exact substitute for absolute font arguments.

Background and border include the icon area; border is outside the rectangle by twice the configured thickness and is painted only with a background. String colors use the source's minimum alpha, bracket segmentation, shadow-advance correction, and optional `HudColor` effects. Gradient backends must implement `HudCanvas.gradient` for differing corner colors. The module retains settings and prior measured dimensions, so the first frame and changed-width frames resolve anchors from previous dimensions. Empty frames preserve those dimensions.

Font bridge return values remain absolute through character/bracket advancement; the original one-unit shadow correction is applied after each returned value. A shared text/bracket effect samples the complete string once at `absoluteX + absoluteY`. Background endpoint samples preserve `(x+width)+y` and `x+(y+width)`. Border color bounds use the HUD owner's position and dimensions: first `x0=x-b, y0=y-b, x1=x+width+b, y1=y+height+b`, then `x0+y1, x1+y1, x1+y0, x0+y0`. Geometry and interpolation separately preserve the actual icon-adjusted draw bounds expanded by `2*b`, including source endpoint subtraction when representing quads through `HudCanvas`. Float additions are not regrouped across those intermediate bounds.

The host supplies `ServerProvider`, the exact module `playersWorld` translation, `ReplayValues`, and events for server change, tick/upload, disconnect, and enable. `TextureService` owns actual GPU upload/deletion; `TextureCanvas` extends the shared canvas with a required full-image quad operation, with no no-op default. The host must provide Minecraft's `unknown_server.png`; the extracted Lunar resources under `../../resources/` and their coordinator manifest do not establish that Minecraft-owned asset. No image was downloaded or substituted.

`ImageIoIconDecoder` is an optional Java SE implementation for ordinary plain Base64 images: it accepts space/tab/CR/LF, preserves decoded dimensions, reports IOException through a required callback, and rejects data-URL prefixes. Exact acceptance of malformed Base64 and unsupported image formats by the original Netty/native bridge remains unverified; use a host `IconDecoder` when those exact semantics matter. Pending and active texture state transitions are independent of this decoder choice. The original game image decoder, texture manager/resource location allocation, GPU state, font metrics, and event gating are explicit adapter boundaries. The low-level painter delegates visibility/enabled/editor gates to the host. Settings validation belongs to the host UI/persistence layer. There is no unresolved pure-logic compilation blocker.

[ServerAddressModuleTest.java](src/test/java/dev/lunarmodules/modules/serveraddress/ServerAddressModuleTest.java) covers raw address/port preservation, hosted labels and absent-server ordering, preview/replay values, all icon-lifetime transitions (including retained pending data and forgotten active references), background/bracket/icon/alignment/gradient paths, minimum text alpha, generated in-memory PNG decoding, and first/settled/right-anchor movement after text width changes. Coordinate regressions cover every anchor, all three alignments, fractional positive/negative x/y offsets, non-unit scales, explicit position grid, icon/background switches, and changing widths across three persistent frames. A deterministic quantizing font checks absolute returned advances and shadow correction. Additional fixtures distinguish float reassociation in CENTER, icon-bound reconstruction, same-effect bracket sampling and border samples, and check solid/animated border endpoints. No native font or GPU implementation is executed by these fixtures.

From the repository root:

```powershell
& modules-deobf/tools/build.ps1 -Modules @('reach-display','ping','server-address') -OutputRoot 'modules-deobf/modules/ping/verification/build'
```

Verified run: `20261204-182406-32dc96cf`, `--release 17`, **29,624 Server Address assertions passed**. The three module suites and shared HUD suite all passed. The saved report `../ping/verification/build/runs/20261204-182406-32dc96cf/result.json` includes source/resource hashes and logs, the durable [verification receipt](../ping/verification/result.json) records coordinate-review evidence, and the portable JAR `../ping/verification/build/runs/20261204-182406-32dc96cf/lunar-modules-portable.jar` is available in that original checkout run. All image and server fixtures were local test inputs; no real network, original/client/native execution, downloads, commits or shared-file edits were performed by this worker.
