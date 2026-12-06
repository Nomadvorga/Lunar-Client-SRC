# 3D Skins (`3D_SKINS`)

Java 17/JDK-only implementation in `dev.lunarmodules.modules.threedskins`. Use one persistent `ThreeDSkinsModule` per client context. The port constructs the image-derived voxel meshes and emits actual vertices. A version adapter supplies native textures, matrices, GPU allocations and event registration. It has no dependency on another portable module or on original classes.

## Source and evidence

The exact inventory owner is [`C_03402`](evidence/source/C_03402.java); see the local [inventory](evidence/inventory.csv), [ledger](evidence/ledger.tsv), [mapping extract](evidence/mapping.tiny.txt) and [provenance](evidence/provenance.json). The owner retains its recorded `VERIFIED` status. Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

| Recovered behavior | Saved authoritative source / static bytecode | Portable implementation |
| --- | --- | --- |
| Settings, eligibility, squared LOD, replacement body-part event, head-before-body registration | [`C_03402`](evidence/source/C_03402.java), [`javap`](evidence/bytecode/C_03402.javap.txt), `shouldRender`, `m_17987–90` | [`SkinSettings`](src/main/java/dev/lunarmodules/modules/threedskins/SkinSettings.java), [`ThreeDSkinsModule`](src/main/java/dev/lunarmodules/modules/threedskins/ThreeDSkinsModule.java) |
| Texture futures, polling, readback fallback, invalidation, weak profile maps | [`C_03394`](evidence/source/C_03394.java), [`C_03395`](evidence/source/C_03395.java), [`cache bytecode`](evidence/bytecode/C_03395.javap.txt), `m_17951–65` | [`SkinDataCache`](src/main/java/dev/lunarmodules/modules/threedskins/SkinDataCache.java), module cache hooks |
| Atlas dimensions, standard/slim arms, head origin, local-default exclusion | [`C_03413`](evidence/source/C_03413.java), [`javap`](evidence/bytecode/C_03413.javap.txt), `m_18053–55` | `SolidPixelWrapper.body/head`, `Player.equalsLocalDefault` |
| Surface traversal, alpha/opaque occlusion, cross-face and two-step neighbors, UV inversion, corner reduction | [`C_03411`](evidence/source/C_03411.java), [`javap`](evidence/bytecode/C_03411.javap.txt), `m_18036–44`; [`C_03412`](evidence/source/C_03412.java) | [`SolidPixelWrapper`](src/main/java/dev/lunarmodules/modules/threedskins/SolidPixelWrapper.java) |
| Direction/axis rules, six quad orders, UVs, mirroring, degenerate corners, normals and vertex transforms | [`C_03405`](evidence/source/C_03405.java), [`C_03407`](evidence/source/C_03407.java), [`quad bytecode`](evidence/bytecode/C_03407$C_03408.javap.txt), `m_18018–24` | [`Direction`](src/main/java/dev/lunarmodules/modules/threedskins/Direction.java), [`VoxelCube`](src/main/java/dev/lunarmodules/modules/threedskins/VoxelCube.java) |
| Modern/legacy transforms, scaled emission, shader-dependent batch compilation and deletion | [`C_03410`](evidence/source/C_03410.java), [`javap`](evidence/bytecode/C_03410.javap.txt), `m_18025–33`, static initializer | [`MeshPart`](src/main/java/dev/lunarmodules/modules/threedskins/MeshPart.java) |
| Body/head feature gates and transforms, legacy compatibility dispatch | [`C_03396`](evidence/source/C_03396.java), [`C_03400`](evidence/source/C_03400.java), [`C_03399`](evidence/source/C_03399.java), corresponding local bytecode | Module feature render methods |
| First-person arm selection, offsets, buffer/flush gates and pose reset | [`C_03401`](evidence/source/C_03401.java), [`javap`](evidence/bytecode/C_03401.javap.txt), `m_17982–85` | Module first-person methods |
| Skull arming, weak profile association, hat suppression, modern/legacy draw | [`C_03403`](evidence/source/C_03403.java), [`javap`](evidence/bytecode/C_03403.javap.txt), `m_18010–15` | Module skull methods |
| Separate persistent hat-pixel cache and low-byte RGBA8 alpha | [`C_03404`](evidence/source/C_03404.java), [`C_00448`](evidence/source/C_00448.java), corresponding local bytecode | [`SkinImage`](src/main/java/dev/lunarmodules/modules/threedskins/SkinImage.java), `hasHatPixels` |

All 15 source files in the skin package are saved, plus consequential external helpers. Inner-class `javap -p -c -s` evidence includes quad UV assignment, vertex helpers, direction switches and feature layers. [Class hashes](evidence/class-hashes.json), [additional helper hashes](evidence/helper-hashes.json) and [file manifest](evidence/files.json) make the saved evidence independently checkable. Evidence files are never compiled into the port.

## Settings and eligibility

The module starts disabled. `enableHat`, `enableJacket`, both sleeve/pants flags, `enableSkulls`, `enableSkullsItems` and `showOthers` default to true.

| Key | Default | Inclusive range |
| --- | --- | --- |
| `baseVoxelSize` | `1.15f` | `1.001f–1.4f` |
| `bodyVoxelWidthSize` | `1.05f` | `1.001f–1.4f` |
| `headVoxelSize` | `1.18f` | `1.001f–1.25f` |
| `firstPersonVoxelSize` | `1.1f` | `1.001f–1.3f` |
| `renderDistanceLod` | `14` | `5–40` |
| `skullVoxelSize` | `1.1f` | `1.001f–1.2f` |

Numeric clamping follows the saved `C_02697` comparable ordering, including NaN clamping to the maximum. `save/load/reset` supplies a portable Properties codec with the recovered setting keys. This is a portable serialization API, not a claim to implement Lunar's complete profile JSON format. A missing property leaves the current setting unchanged; reset restores constructor defaults without clearing caches.

`shouldRender` checks enabled, absence of SUITS, optional local UUID restriction, uploaded skin, visibility, `enableHat` (also gates body), optional camera LOD with dummy-self exemption, then emote state. Player/body LOD accepts equality. The replacement body-part event independently uses the local player's actual position and its own per-part flags, without adding the feature renderer's suits/emote gates. Call `addReplacedBodyParts`, world-transition and player-removal hooks only after the native enabled/Apollo/parent event admission. [`C_04291`](evidence/source/C_04291.java) documents registration/unregistration. No independent replay clock, preview actor or fabricated replay snapshot is introduced; the host delivers the admitted native event/state. Feature hooks use the module enabled setting directly, as the original feature methods do.

## Mesh, transforms and lifetime

Pixels are traversed DOWN, UP, NORTH, SOUTH, WEST, EAST with U outside V. Presence and full opacity are separate tests. The port retains the cross-face corner joins, inward-face omission, two-step lookups and the source's duplicated third vertex for triangular quads. Only unit, zero-expansion cubes used by the recovered wrapper are exposed. RGBA8 uses the low alpha byte; the explicit ARGB adapter uses the high alpha byte.

The identity-based `HashSet<Direction[]>` is deliberately retained. When several corner pairs overwrite the same axis entry, original array identity hash iteration can select a different last pair across allocations/JVMs. This limitation prevents a deterministic universal geometry-parity claim for conflicting corner cases; it is not silently replaced with a guessed priority.

Modern mesh pose order is translate, Z/Y/X radians, then matrix transformation of individually scaled vertices and normals. Legacy order is translate, Y/X/Z degrees, secondary offset, scale, compile/setup/draw/clear. Body order is left leg, right leg, left sleeve, right sleeve, torso. Its offsets are `-.2f`, `-.2f`, `.4f`, `.4f`, `.6f`; sleeve X is `±.998f` or `±.499f`. Y scale is `1.035f`, torso X uses the separate width setting, mesh scale is `.0625f`, and overlay is `655360` or red `196608`. No HUD anchor/padding is applied to world geometry.

Modern head rendering applies the outer head scale before the mesh's inner push/pop, matching the original; the caller must supply the enclosing feature scope. Modern first-person resets the cached arm pose after rendering, legacy retains it. Version `>=33` obtains and flushes a render-type buffer, `>=6` supports direct vertex rendering, and legacy covers `<=5`. The crouch exception remains the explicit opaque equality input `equalsVersion_IOOHHIHIRCOIRRCRROCHIOHIHHRCCH`; no guessed release label is assigned.

Skull preparation uses a single persistent armed flag. Block/worn skull LOD is strictly less than the squared limit; item skulls have no distance gate. Version `>=28` worn skulls require the `C_00408` subtype. Draw consumes the flag even if the profile/mesh is absent. The native model hat is first shown and then hidden only when a replacement mesh exists. The modern skull's outer X rotation and translation, including `y-.01f`, precede the mesh's own pose transform; these apparently repeated operations are retained.

Head/body caches are keyed only by texture, so the first slimness request wins. They nonblockingly poll downloaded content, fall back on game-thread `64×64 RGBA8` readback after failed content futures, and allow native-image wrapping at version `>=6`. Failed futures remain pending and are reported on every poll. World transition retains only the local skin; player removal invalidates that texture. Neither operation cancels futures, closes images nor deletes discarded GPU batches in the source. The separate hat cache and weak profile maps survive those events. Borrowed images are never closed by this code.

Legacy batches are deleted/recompiled only when scale or shader mode changes. `MeshPart.close()` additionally permits explicit adapter unload/context disposal; it is a documented extension, not an invented source cache-clear hook. A batch cannot be reused with another backend until closed. Successful render order matches the source; `try/finally` additionally restores pushed scopes/render state and modern first-person pose when a backend fails. Native GPU release still requires a functioning backend on its owning context.

## Exact native boundaries / coordinator needs

- `SkinDataCache.Textures` and `DownloadedAccess`: `C_00446.bridge$getTexture`, `C_00427.bridge$requestContent`, game-thread `bridge$submit` plus `C_00142.m_00742` RGBA8 readback, and `C_00437.bridge$getNativeImage`. The actual image/mesh algorithm is local. `Player.equalsLocalDefault` is the exact local default-texture equality result from `C_03413.m_18053`; `Profile.skinLocation()` is native skin-manager `Type.SKIN` resolution.
- `MeshPart.PoseStack`, `Matrices`, `VertexSink`, `NativePart` and `PlayerModel`: native `C_00300`, `C_00295/C_00293`, `C_00299`, `C_00478` and native player-model visibility/pose endpoints. Matrix multiply/FMA details remain in those version-specific native implementations. Modern features use player texture and render type `C_00371.f_00730`.
- `LegacyBackend`: `C_00373` matrix calls, batch allocation/deletion/draw and `C_00375` setup/clear. `LegacyType.SOURCE` retains pipeline/shader IDs `none`, QUADS, `C_00353.f_00684`, source alpha/one-minus-source-alpha blending for both color and alpha, texture-state flags, `lunar_3d_skins`, 4096-byte buffer and original builder flags. Shader-enabled compilation requires the native entity-model vertex format; ordinary compilation uses `C_00353.f_00684`; flush mode is BATCHED.
- `FirstPersonBuffers`: `C_00388.m_01411().bridge$getBuffer(type)` and `m_01417(type)` at `>=33`. Missing required buffers fail explicitly. Skull/player event mixins, cosmetics/helmet-hide predicates and effective event admission remain native integration work.

No shared API edits are required for compilation. The coordinator must wire those typed boundaries and capture the two original catalog icons listed with SHA-256 in [`RESOURCE-REQUEST.json`](RESOURCE-REQUEST.json). Runtime player skins are external texture inputs. No shared resources, tools or root reference files were changed by this owner.

## Verification

Run from this module directory, or from this module directory inside an extracted source archive:

```powershell
& ./verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

[`ThreeDSkinsTest`](src/test/java/dev/lunarmodules/modules/threedskins/ThreeDSkinsTest.java) uses module-relative saved evidence and source-derived fixtures: settings/clamps, all atlas face inverses, alpha/opaque boundaries, edge/corner geometry, UVs/normals/mirroring, vertex/transform order, legacy batch recompilation/deletion/state restoration, asynchronous caches, eligibility, body/head/first-person/skull paths and LOD/version boundaries. The standalone script compiles only this module's main/test sources with `--release 17`; it does not need the research tree, original JAR, shared foundation or dependencies.

See [`verification/receipt.json`](verification/receipt.json) and [`verification/VERIFICATION.md`](verification/VERIFICATION.md) for executed checks and historical build paths. These are tests of recovered arithmetic, state and emitted commands. No original/client/native execution or paired-frame/pixel comparison was performed.
