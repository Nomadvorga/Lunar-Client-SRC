# Portable rigid cloak and wings

`dev.renderhud.cosmetics.rigid` is ready for the native adapter. It supplies immutable geometry, frame UVs, normals, quads/triangles, explicit motion inputs, caller-selected wing time, and ordered transforms. The main package uses the JDK only. Native drawing, player state extraction, visibility, texture animation, and preview cameras remain caller-owned.

**Default cloak 9433 uses `RigidCloak.mesh(COMPACT_22_17)` with `clothCloak=false`.** No cloth simulation or metadata change is needed. The native renderer still needs to dispatch rigid cloaks and wings to these APIs; this recovery does not edit its files or claim in-game verification.

## Default cloak 9433: concrete native handoff

```java
import dev.renderhud.cosmetics.rigid.*;

// Existing native loader uploads the selected frame and returns that cell's dimensions.
var texture = textures.resolve(selected.texture(), context.state.age, selected.entry().animated());
var layout = RigidCloak.layoutForFrame(texture.width(), texture.height());
var mesh = RigidCloak.mesh(layout);

// At the native player-model attachment point, after the entity/world transform:
applyRigid(matrices, RigidCloak.equipmentOffset(
        context.chestLayer(EquipmentModel.LayerType.HUMANOID)));

// Use the fully posed cape body's transform here. PlayerCapeModel derives it through
// BipedEntityModel.setAngles; crouch/swim/model scaling belong to that native pose.
posedCapeBody.rotate(matrices);

// These are the mapped 1.21.4 PlayerEntityRenderState cape channels.
var motion = new RigidCloak.Motion(context.state.field_53536,
        context.state.field_53537, context.state.field_53538);
applyRigid(matrices, RigidCloak.modernAttachment(motion));
emitRigid(mesh, matrices, buffers, texture.id(), light);
```

For a standalone cosmetic card, use `Motion.STILL`, the card's existing cloak camera/model convention, and no player body or equipment transform. For player previews, supply their actual posed body and motion channels. Use the active outfit reference's existing metadata and global cloth selector. Add a rigid dispatch when cloth is unselected; do not change `clothCloak` to make the default cloak visible.

If the native adapter already has the **final cape model-part pose**, use this exact pose-copy path instead of `modernAttachment`:

```java
applyRigid(matrices, RigidCloak.copiedPose(new RigidTransform.ModelPartPose(
        cape.pivotX, cape.pivotY, cape.pivotZ, cape.pitch, cape.yaw, cape.roll,
        cape.xScale, cape.yScale, cape.zScale)));
```

The body transform and equipment offset precede either local cape path. Choose one local cape path. Do not apply a second 180-degree turn, a cloth offset, a second body/crouch transform, or the separate original preview scale `0.0315f` to this modern path.

### Native operation adapter and drawing

The adapter applies operations in list order as matrix **post-multiplications**. `Translate` uses model units. Rotation units are explicit. `ModelPartRotation` must use one quaternion `rotationZYX(roll, yaw, pitch)` to preserve modern model-part arithmetic.

```java
static void applyRigid(MatrixStack matrices, RigidTransform transform) {
    for (var operation : transform.operations()) {
        if (operation instanceof RigidTransform.Translate t) {
            matrices.translate(t.x(), t.y(), t.z());
        } else if (operation instanceof RigidTransform.Scale s) {
            matrices.scale(s.x(), s.y(), s.z());
        } else if (operation instanceof RigidTransform.ModelPartRotation r) {
            matrices.multiply(new org.joml.Quaternionf().rotationZYX(r.roll(), r.yaw(), r.pitch()));
        } else if (operation instanceof RigidTransform.Rotate r) {
            var axis = switch (r.axis()) {
                case X -> RotationAxis.POSITIVE_X;
                case Y -> RotationAxis.POSITIVE_Y;
                case Z -> RotationAxis.POSITIVE_Z;
            };
            matrices.multiply(r.unit() == RigidTransform.Unit.DEGREES
                    ? axis.rotationDegrees(r.angle()) : axis.rotation(r.angle()));
        }
    }
}

static void emitRigid(RigidMesh mesh, MatrixStack matrices, VertexConsumerProvider buffers,
                      Identifier texture, int light) {
    // The adapter selects its original-compatible opaque/cutout/translucent layer.
    var sink = buffers.getBuffer(RenderLayer.getEntityCutoutNoCull(texture));
    for (var quad : mesh.quads()) for (var vertex : quad.vertices()) {
        var p = vertex.position();
        var n = vertex.normal();
        var normal = matrices.peek().getNormalMatrix()
                .transform(new org.joml.Vector3f(n.x(), n.y(), n.z())).normalize();
        sink.vertex(matrices.peek().getPositionMatrix(), p.x() / 16.0f, p.y() / 16.0f, p.z() / 16.0f)
                .color(255, 255, 255, 255).texture(vertex.u(), vertex.v())
                .overlay(OverlayTexture.DEFAULT_UV).light(light)
                .normal(normal.x, normal.y, normal.z);
    }
}
```

Geometry positions are **pixels**. Divide positions by `16.0f` once at emission, as the recovered cuboid renderer does. The part pivots already divide by 16 in the returned transforms; do not scale the entire transform stack by 1/16 in addition. Normals are directions and never receive positional division. The sample uses a cutout layer for the adapter example; layer selection, alpha/highlight passes, lighting, culling, and texture filtering remain native policy.

The cloak has six quads / 24 independent vertices / 12 conventional triangles. Face order is **down, up, west, north, east, south**, with the original per-face winding and UVs. `triangles()` uses `[0,1,2]` and `[0,2,3]`; the source emits quads, so that diagonal is an explicit portable triangulation choice. All returned lists and nested values are immutable.

## Layout and animation cells

The cloak box is `(-5,0,-1)` with size `(10,16,1)`, texture origin `(0,0)`, no modern dilation, and caller-selected texture dimensions.

| API layout | Logical dimensions | Evidence |
| --- | --- | --- |
| `COMPACT_22_17` | 22 × 17 | Original manager's helper construction; all six box regions fill the compact unwrap |
| `CLASSIC_64_32` | 64 × 32 | Original manager's second helper construction; same box with classic UV normalization |

`layoutForFrame` accepts integral scaled frames of those ratios and rejects unsupported shapes. It uses `long` cross-products. Do not pass a full multi-frame atlas as a cell.

9433 is `lunar:cosmetics/cloaks/lunarpurp.webp`. The retained PNG is **704×5440**; original `.mcmeta` declares **704×544** cells and **4 ticks per frame**. There are ten vertical cells and a 40-tick loop. A cell is exactly 32 times the 22×17 logical layout. In particular, the broad faces begin at `v=1/17`, preserving the one-pixel top band.

The current native `NativeCosmeticTextures.resolve` uploads one selected 704×544 cell. Use the mesh UVs directly with that upload. With a backend that uploads the full atlas, map frame UVs once: `atlasU=u`, `atlasV=(frameIndex+v)/10`. The rigid package owns neither frame timing nor texture uploads. Keep the whole atlas and original metadata frozen.

## Cloak motion and version boundary

`Motion(vertical, forward, sideways)` accepts the native 1.21.4 render-state channels in degrees. `motion(deltaX,deltaY,deltaZ,bodyYawDegrees,strideDistance,distanceMoved,glidingProgress)` also reproduces their delegated calculation. Supply **interpolated cape position minus interpolated player position**, interpolated body yaw, stride and distance moved, and native gliding progress. The adapter owns position interpolation and wrapped yaw interpolation.

The calculation preserves cast/operation order, Minecraft's 65,536-entry float sine table, vertical clamp `[-6,32]`, forward scaling by `(1-glidingProgress)` and clamp `[0,150]`, sideways clamp `[-20,20]`, and gait addition `sin(distanceMoved*6)*32*strideDistance` after vertical clamping. These are separate from the cloth solver's velocity inputs.

The modern local attachment is translation `(0,0,2/16)` followed by the original initial cape yaw and the rotation product from `PlayerCapeModel.setAngles`: `Y(pi)`, `Y(-pi)`, `X((6+forward/2+vertical)*radiansPerDegree)`, `Z(sideways/2*radiansPerDegree)`, `Y((180-sideways/2)*radiansPerDegree)`. The initial turns are retained to make the source composition explicit. The source composes a quaternion and extracts Euler angles; the portable ordered-product path is geometrically equivalent within float rounding, with maximum checked matrix difference `2.3841858e-7` against its composed quaternion. Native Euler extraction/recomposition can introduce further rounding. `copiedPose` preserves the final supplied native pose and its model-part transform arithmetic exactly.

`equipmentOffset(true)` returns the 1.21.4 `CapeFeatureRenderer` humanoid equipment translation `(0,-0.053125f,0.06875f)`. The native adapter determines the actual equipment-model layer, wings-layer suppression, invisibility, spectator, emote permissions, and selected cosmetic visibility. A chest item merely being nonempty does not establish that equipment layer.

The supplemental cloak builder's older branch calls `addBox(...,0.0625f)`; the original preview helper is called with `0.0315f`, and legacy rendering uses `0.0625f` as model scale. These are distinct parameters. This API supports the recovered **modern undilated geometry and modern pose convention**. It does not claim legacy inflation, legacy player-motion transforms, or all bridge versions are interchangeable.

## Wings

```java
// The original selects replay time while replay is active; otherwise wall-clock milliseconds.
// Supply that resolved time explicitly; do not let the mesh code read a clock.
long wingTimeMillis = resolvedWallOrReplayTimeMillis;

// Caller has applied its entity transform and, for an emote, the low_body bone matrix.
applyRigid(matrices, RigidWings.attachment(emoting, visiblyCrouching));
for (var part : RigidWings.parts(wingTimeMillis, RigidWings.WORN_SCALE)) {
    matrices.push();
    applyRigid(matrices, part.transform());
    emitRigid(part.mesh(), matrices, buffers, original256Texture, light);
    matrices.pop();
}
```

`parts(timeMillis,scale)` returns a flat immutable draw list: **positive root, positive tip, negative root, negative tip**. Every part contains its full helper/root/parent transform, so start each part from the same caller stack. Each root or tip mesh has a bone box followed by a membrane box, twelve quads in total. Across all four parts there are 48 quads / 192 logical vertices. The membrane has zero height and retains both broad faces and four zero-area edge faces. Do not add thickness or discard one side as a geometry fix.

| Part | Box coordinates and size | Texture origin | Pivot |
| --- | --- | --- | --- |
| Root bone | `(x,-4,-4)`, `(56,8,8)` | `(112,88)` | `(±12,5,2)` |
| Root membrane | `(x,0,2)`, `(56,0,56)` | `(-56,88)` | Shares root |
| Tip bone | `(x,-2,-2)`, `(56,4,4)` | `(112,136)` | `(±56,0,0)` relative to root |
| Tip membrane | `(x,0,2)`, `(56,0,56)` | `(-56,144)` | Shares tip |

Texture dimensions are **256×256**. Negative parts use box `x=-56`, mirror false. Positive parts use `x=0`, mirror true. Cuboid mirroring swaps min/max X, reverses the four face vertices, and multiplies the face normal by `(-1,1,1)`. Keep original UVs and normals, including signed zeros. Negative texture-origin values are part of the original box unwrap; do not clamp the origin before baking.

The helper first scales uniformly by the supplied scale (`WORN_SCALE=0.13f`), translates `(0,0.75,1)`, then applies **X, Y, Z degrees in that order**: `(15,12.5,150)` for the positive root and `(15,-6.5,205)` for the negative root. Each model part then translates its pivot /16 and rotates through one `rotationZYX` quaternion. Tip transforms follow the parent. The original second helper float argument `0.0625f` is unused in this recovered modern rendering method and is not applied again.

`animation(timeMillis)` exposes the phase and paired rotation channels separately. The phase is `(timeMillis % 2000L) / 2000.0f * 3.1415927f * 2.0f`. The first root uses `float(cosTable(phase))*0.2f`, `-0.65f`, `float(sinTable(phase)+0.25d)*0.65f`; its tip uses `float(sinTable(phase+2.0f)+0.5d)*0.55f`. The second copies X and negates root Y/Z and tip Z. The table has 8,192 doubles for a half cosine cycle and truncates the 16,384-step full-cycle index. It preserves Java remainder semantics even for negative replay times. Substituting `Math.sin` directly changes animation bits.

The original main-JAR wings layer establishes the worn helper arguments and outer attachment. Modern emote attachment uses the caller's **`low_body`** matrix, then Z rotation 180 degrees and translation `(0,-0.35,0)`. Visible crouch adds `(0,0.2f,0)`. `attachment` returns those operations; it does not fetch a bone or evaluate an emote. The legacy layer additionally calls `BODY.translate(model)` and excludes one version from crouch translation. That legacy attachment is outside the modern API contract.

## Provenance and limits

`lunar-original.jar` is the primary authority for the manager, helper interfaces, common cloak selector, and wings attachment layer. Its concrete bridge implementations were not identified in that JAR. Concrete geometry/animation therefore uses the locally installed bridge as **supplemental evidence**. Structural agreement and matching constants do not prove byte-for-byte parity to the missing main-JAR implementation.

| Input | SHA-256 |
| --- | --- |
| `lunar-original.jar` | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Installed `multiver/1.21.4/modern-0.1.0-SNAPSHOT-all-nomappings.jar` | `928a30dd324f74881f6229980c37ec80f5b3995bd338f9fb874512b2339ae7d1` |
| Installed `multiver/1.21.4/lunar.jar` | `f4a6a62df2d548906f272d2d0dc906b6caae6f3592f9e2dae918783324bf3cca` |
| Installed current `multiver/modern-0.1.0-SNAPSHOT-all-nomappings.jar` | `f6baace4bd2723edb61cdd1f43a69dae35d9460d3e9d351c97f2d2c9241f0451` |
| Cached mapped Minecraft 1.21.4 clientOnly, Yarn build 8 | `955689550db8ecf21d609a16dec9c4bbbe625345ef281d2e2ddd510b55ef84bc` |
| Cached mapped Minecraft 1.21.4 common, Yarn build 8 | `f00abff53d380d972e78e51eecd37b73f7ebb19cbf534492d4b7f6aa60c21c90` |

The directory label `1.21.4` identifies the installed cache location. The bridge contains multiversion references extending beyond that version; this document does not infer its release date or equate that label with the main JAR's revision.

Primary readable anchors, under `decompiled/render-complete/readable/`:

- `com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`: cloak/wings helper factories, lines 183–185.
- `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/RRHICHRIRRRCORIIIOICHIOIROCCRO.java`: 22×17, 64×32 and wing helper construction, lines 93–95.
- `com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`: modern wings outer attachment and helper call, lines 83–121; legacy branch, lines 38–78.
- `com/moonsworth/lunar/client/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`: cloak helper selection/preview call, line 250 onward.

Supplemental concrete classes:

- Current bridge cloak: `com.moonsworth.lunar.gvvzshxylkgckr.rxgilqkqhplapa.dpndaqsekumsnj.dtudxzdrdcvkve.qfqxqmcfezcjsq`; class SHA-256 `1924073a20131a7754966a4a799d21bf9b6a71307b299422e592247302197b54`. Matching readable constructor is in `decompiled/modern/com/moonsworth/lunar/RCOORCCHCORROOCRICIICHHOIOROOI/RHHIHCHCOHORHOCHRHCIIHRCIRIOOR/CCCRIROROCORHRRIIOCIOHRCROIOHH/ORHIICHHOORORCHROCCICIIICCRHHI/OROIHROHIRIOOOCCICOOOICHRCOCHI.java`, lines 41–54.
- Cached wings: `com.moonsworth.lunar.IHIRRHORRRRHICCOHOHORCHIHHHIOO.ICCRRCCIOOIRICIHHCIOROHHROOHHR.ICCRRCCIOOIRICIHHCIOROHHROOHHR`; class SHA-256 `d89a6c738c0cef1feff79f7e84c535aa9d214cc2a81fdd4818ec87e562b1ec1a`.
- Cached trig: `com.moonsworth.lunar.client.util.CCIIROCRRHHROIRHRRIHOCRHIHIOHO`; class SHA-256 `16d87524f9258e8526de7b390c1fe7c6a1a817aebd81b10d0395537456214403`.
- Cached pose bridge: `com.moonsworth.lunar.IHIRRHORRRRHICCOHOHORCHIHHHIOO.ORCOIHCCICICIHRCCCCHHHRICHHICI.CICOHIIRRHHIIHRROHOICOCRHHHHOO.ROHIOOCICRORHRCIHHHHHHRICCCRRC.ROHIOOCICRORHRCIHHHHHHRICCCRRC`, `bridge$rotateDegrees`.
- Delegated Minecraft: `ModelPart$Cuboid`, `$Quad`, `$Vertex`, `ModelPart.rotate(MatrixStack)`, `PlayerEntityRenderer.updateCape`, `PlayerCapeModel.setAngles`, and `CapeFeatureRenderer.render` in the cached mapped JARs above.

## Standalone validation

From the repository root, with JDK 21+ and the existing local dependency/cache files:

```powershell
& 'fabric-mod/src/test/java/dev/renderhud/cosmetics/rigid/run-checks.ps1' -Oracle
```

`-JavaBin` overrides the JDK directory. `-BridgeRoot` overrides the installed `multiver` directory. The script compiles only rigid-owned main/test sources into `fabric-mod/build/rigid-check/classes`. Gson, ASM/tree/commons and JOML are test-only dependencies from existing local JARs. The checks do not initialize the client or call a game entry point.

The API/resource check covers immutable lists, dimensions, normals, membrane degeneracy, paired channels, loop/replay behavior, exact compact UVs, actual 9433 PNG header/metadata, and all frame rectangles. It checks the frozen catalog SHA-256 `13dbc94f32ab20f7024e349ee653be515f0e50f13d55c5401206dca4d26787cd` and resource-manifest SHA-256 `86256ce45e361f04d066f038802baaacefb698f4495c78a8352ee988d31f8159`.

The bytecode oracle copies selected source methods into an isolated classloader. It executes the original cuboid/quad/vertex constructors, original wing root/tip builder methods with collecting builder substitutes, the modern factory's straight-line pivot/hierarchy block, original animation arithmetic for every millisecond from -4001 through 6001, and original trig table initialization. It checks copied-pose transforms for 300 supplied poses and delegated cloak motion for 2,000 input states. It also compares 1,000 cloak rotation products against `PlayerCapeModel`'s original quaternion expression. The oracle prunes unrelated initializers/rendering methods; for `MathHelper` it initializes only the sine table using the original fill method. Geometry positions/UVs/normals, wing channels, cloak motion channels, and copied-pose matrices compare by raw float bits. The direct ordered cloak rotation product uses the documented matrix tolerance. Tests fix JOML's FMA option off.

Whole-JAR and selected-class hashes plus assertion totals are written to `fabric-mod/build/rigid-check/original-bytecode-evidence.json`. These checks establish portable geometry and math behavior. Native dispatch, actual player/emote attachments, transparency behavior, preview framing, GPU drawing, and pixel/in-game verification remain with the native worker.

The completed run passes **4,378 API/resource assertions** and **108,763 bytecode assertions**. The maximum observed difference for the direct cloak rotation product is **`2.3841858e-7`**; all components in the exact-comparison groups above pass raw-bit equality.

Only the rigid main namespace, its tests/runner, and this rigid document were created or edited for this recovery. No assets, manifests, defaults, shared/model/cloth/render files, Gradle tasks, game launch, agent spawn, commit, or push were used for this work.
