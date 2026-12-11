# Recovered cloth cloak and settings API

The portable implementation is complete in `dev.renderhud.cosmetics.cloth`. Native rendering, driver cadence, player state extraction, option publication, texture registration, and Minecraft transforms belong to the native adapter. This package depends on the JDK and Gson; it imports no model or renderer namespace and creates no worker thread.

## Integration contract

Keep one `ClothCloakSimulation` per player/preview identity, on one owner thread. Keep preview identities independent from the equipped player. Supply one consistent millisecond clock to the constructor, `setMotion`, and `update`. Publish the immutable `Snapshot` if another thread consumes geometry.

```java
var simulation = new ClothCloakSimulation(nowMillis);

// On visible player/preview frames; tick displacements, not interpolated frame deltas.
simulation.setMotion(nowMillis, ClothCloakSimulation.Motion.fromTickDisplacement(
        playerX - lastTickX, playerY - lastTickY, playerZ - lastTickZ,
        bodyYawDegrees, visiblyCrouching));

// Drive near the original 10 ms cadence on the owner thread.
simulation.update(nowMillis);
var snapshot = simulation.snapshot();
var strips = ClothCloakMesh.build(snapshot, ClothCloakMesh.Layout.COMPACT_22_17);
```

`Motion.fromWorldVelocity` accepts blocks/second. `fromTickDisplacement` first multiplies by 20, matching the original. Both rotate by negative body yaw and multiply by `0.06f`. The solver subsequently negates x, multiplies by `0.1f`, and multiplies by elapsed milliseconds / 10. Do not apply these factors a second time in the adapter.

`update` does two original integration/constraint passes once at least 10 ms have elapsed. It records the supplied time, with no accumulated remainder or catch-up loop. A 20 Hz driver therefore has fewer integration passes than the original 100 Hz daemon. After more than 5,000 ms without `setMotion`, updates stop. Resume through `setMotion`; do not substitute a different solver reset policy silently.

`Snapshot.particle(column, row)` supplies position, previous position, normal, and lock state. The immutable particle list uses `column * 8 + row`. The grid has 5 columns and 8 rows, with 123 constraints and two locked top corners. Initialization uses repeated float additions for x/y, preserving the original rounding. Normal updates remain inside the particle integration loop, before the final constraint corrections.

`ClothCloakMesh.build` returns 18 independent strips and 192 logical vertices: seven strips for each broad face, then left, right, bottom, and top. Each vertex supplies position, frame UV, and normal. Preserve strip boundaries and vertex order. A backend requiring quads can convert adjacent pairs `[i, i+1, i+2, i+3]` to `[i, i+2, i+3, i+1]` for `i += 2`, matching the original outline emitter. A triangle backend can triangulate each strip with alternating winding. The thickness is `0.03125f` along the particle normal; the back face retains reversed U coordinates.

The mesh is in original solver coordinates. The adapter applies the original player/model transformations and normal matrix. At the original renderer's local attachment point these include chest-item z translation `0.08`, translation `(0.08, 0.635, 0.14)`, x rotation `2.76` degrees, and scale `(1.5, 1.5, 1.5)`. Visible crouching adds x rotation `30` degrees followed by a version-dependent translation: `(0, 0.02f, 0.31f)` for the original specifically tested version enum, otherwise `(0, 0.19f, 0.21)`. Earlier model/axis transformations also depend on version/context. The native adapter must select the branch from its own Minecraft coordinate conventions; this package does not guess a replacement transform stack.

Read active per-cosmetic metadata through `CosmeticRenderSettings.fromMetadata`. In particular, use metadata from the active outfit references supplied by the shared wardrobe API. This package reads metadata without modifying or persisting it. It does not equip, save, or grant anything.

## Resource 9433 and atlas handling

The actual catalog record is **9433 Lunar Purple**, resource `lunar:cosmetics/cloaks/lunarpurp.webp`. Its source metadata is retained at:

```
fabric-mod/src/main/resources/assets/renderhud/cosmetics/original/assets/lunar/cosmetics/cloaks/lunarpurp.webp.mcmeta
```

The PNG derivative is the full **704 × 5440** atlas. The exact metadata specifies **704 × 544** cells and **4 ticks** per frame: ten sequential vertical frames, a 40-tick/2-second loop at 20 ticks/second. Frame shape is **22:17**. Use `COMPACT_22_17`; the mesh's V edge at `1/17` represents the original one-pixel top band. The standard layout instead uses the original 64×32 cape UV regions.

Resolve `.mcmeta` using the original resource ID, through `CosmeticCatalog.readAsset(originalId + ".mcmeta")`. A registered PNG texture does not automatically acquire that metadata. `UniformCloakAtlas` handles explicit dimensions, uniform timing, and sequential cells, including row-major grids:

```java
var atlas = UniformCloakAtlas.fromExplicitMetadata(704, 5440, originalMcmeta);
var frame = atlas.frameAtTick(elapsedGameTicks);
float atlasU = frame.u(vertex.u());
float atlasV = frame.v(vertex.v());
```

If the native texture loader uploads the selected **704×544 frame** into a frame-sized GPU texture, use the mesh UVs directly. If it uploads the whole atlas, map both coordinates with the selected frame rectangle. Apply one of these mappings once. Keep the full source atlas; extracting/uploading one current frame is an upload strategy and must not discard later frames from the resource.

The existing native `CosmeticTextureFrames` parser/texture loader can remain the animation authority. `UniformCloakAtlas` is a portable mapping helper and a checked 9433 integration example. It deliberately rejects missing explicit sizing/timing, explicit `frames` sequences, and interpolation requests, leaving those forms to the native animation loader. It rejects nonintegral layouts, including 5381's observed 80×160 texture / 64×64 cells. The native loader must check device texture limits and can upload one frame at a time for tall atlases.

## Settings and rendering policy

| Original metadata | Default | Recovered use |
| --- | --- | --- |
| `clothCloak` | `false` | Combined with global `renderClothCloaks` to select the solver |
| `showHatsOverHelmet` | `true` | Enables matching `HELMET` model transforms when head armor is present |
| `showOverChestplate` | `true` | Enables matching `CHESTPLATE` transforms when chest armor is present |
| `showOverLeggings` | `true` | Enables matching `LEGGINGS` transforms when leg armor is present |
| `showOverBoots` | `true` | Enables matching `BOOTS` transforms when foot armor is present |
| `showHatsOverSkinlayer` | `true` | Enables eligible `SKIN_LAYER` transforms when the helmet transform does not apply |
| `flipShoulder` | `false` | PET shoulder swapping; original UI option is `flipArm` |
| `hatHeightOffset` | `0` | Hat translation magnitude `height × 0.1`, with context-dependent sign |

These armor flags gate conditional model transforms, not whole-cosmetic visibility. `CosmeticRenderPolicy.armorTransform` and `skinLayerTransform` reproduce the original predicates. Supply armor presence, player presence, the original bridge's suppression state, and skin-layer eligibility. The suppression state remains named from the recovered bridge `OOOCHRCHHIOOHICCOICIHIHOHRRCOR()`; no semantic replacement has been inferred. Existing model transforms also carry render-context conditions, which the model/native adapter must evaluate separately.

`hatHeightTranslation` accepts the adapter's resolved inverted-Y flag. The original legacy branch uses negative Y. The modern branch negates for either the tested version-axis predicate or its alternate model-context flag. Height option bounds come from the recovered model's `Range<Float>`; the callback parses a float without visible clamping. Do not fabricate one shared height range for every cosmetic.

`offeredOptions(OptionFacts)` provides the source-backed built-in option order. The adapter supplies actual decoded model facts: cloak category, PET category, presence of a height range, and armor-adjustment eligibility/slot. The original option IDs map as follows:

| Option ID | Metadata key / applicability |
| --- | --- |
| `showClothCloaksForOthers` | `clothCloak`, cloak category |
| `showHatAboveHelmet` | `showHatsOverHelmet`, eligible model with head armor slot |
| `showOverChestplate` | Same key, eligible model with chest armor slot |
| `showOverLeggings` | Same key, eligible model with leg armor slot |
| `showOverBoots` | Same key, eligible model with feet armor slot |
| `flipArm` | `flipShoulder`, PET category |
| `cosmeticHeight` | `hatHeightOffset`, model declares a height range |

The recovered callback does not expose a built-in `showHatsOverSkinlayer` option. Its metadata reader and render predicate do exist. The original cloth option is gated by a subscription check, and its original option projection resets `clothCloak` to false when the check fails. Portable local rendering support is independent of service entitlements. The local provider must continue reporting `localOnly:true` and `serviceEntitlements:false`; availability of this solver is not proof of a subscription or online ownership.

Global defaults are `renderClothCloaks:true`, `showCloakOnElytra:true`, and `scaleHatWithSkinLayer:true`.

`clothVisible` represents the modern path: it suppresses invisible, spectator, invisible-to-viewer, equipped-elytra, and emote-disallowed states, in addition to cloth selection. The legacy renderer checks elytra flight instead of equipped elytra; that version-specific extraction belongs to the native adapter.

`showCloakOnElytra` has one confirmed caller: the derived elytra texture factory. It does not override cloth suppression. `cloakTextureOnElytra` provides that factory's early gates: a player with a showable cloak, a resolved texture, global permission, and no excluded custom-animation entry. The original asynchronous conversion/readiness/cache checks and actual elytra pixel conversion are not ported here; returning true does not mean a GPU texture is ready.

The whole-JAR scan found **zero callers** of the `scaleHatWithSkinLayer` getter and no external direct field accesses. Its definition/default can be preserved, but there is no recovered scale factor or caller to implement. It is not silently coupled to the separately recovered `SKIN_LAYER` transform predicate.

The same scan found **no case-insensitive `flipCloak` or `flipCape` strings in 17,432 class files**. No source-backed cloak flipping behavior has been recovered. `metadataKeyForOption("flipCloak")` rejects the unsupported option. `flipArm`/`flipShoulder` remains the distinct PET behavior; unknown metadata remains the wardrobe store's responsibility to preserve.

## Provenance

Authority is `lunar-original.jar`; readable source is under `decompiled/render-complete/readable`. Original cloth class prefix:

```
com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/
  OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/
```

| Class beneath that prefix | Recovered portion |
| --- | --- |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | Grid, constraint insertion order, two-pass loop, wind/gravity, crouch impulse, activity/update timing |
| `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | Verlet integration, normals, collision projection, lock semantics |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` | Constraint correction and equal displacement split with locked endpoints |
| `ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | Visibility, velocity conversion, attachment transforms, six surfaces, UVs, normal blending |

Other readable source anchors, relative to `com/moonsworth/lunar/client/`:

- `ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java`: metadata defaults/read/write, lines 12–74.
- `util/RIHOOHIRHCIOROHICIIRRRHOICHOCC.java`: armor and skin-layer transform predicates, lines 339–392.
- `util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR.java`: UV interpolation, line 79.
- `COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java`: option callbacks, lines 83–180; applicability/order, lines 216–297.
- `ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`: hat-height translation, lines 67–69 and 176–179.
- `OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java`: global defaults at lines 68 and 98–99; getters at 573, 723, 728.
- `CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`: cloak-derived elytra texture factory, lines 60–101.

## Explicit adaptations

1. **Clock/thread ownership.** Original construction and update use `bridge$getSystemTime()` in milliseconds, while rendering stores `System.nanoTime()` as the last activity value. This mixes clock domains/units. The port requires one consistent millisecond clock. It removes the automatically started global daemon and exposes explicit calls on one owner thread. Within one update, the supplied time is also the wind time; the original reads the system clock per particle. The oracle fixes that clock for each update.
2. **Singular mesh normals.** Original face-normal interpolation can produce an exact zero vector and then NaNs during normalization, notably on a flat initial back face. For exactly zero length, the mesh uses that face's base normal. Solver normals, positions, winding, UVs, and all nonsingular mesh normals retain the original arithmetic. This is a finite GPU-normal adaptation, not a different cloth force or mesh displacement.
3. **Settings persistence defect.** The original bytecode really writes `true` when any of the five overlay/skin-layer fields is false, and removes the key when it is true. That loses false values on reload. The new settings API only reads; the existing local wardrobe keeps literal booleans and unknown fields, rather than reproducing this lossy serializer. The oracle invokes the actual original serializer to establish the defect.
4. **Arithmetic.** The JDK-only vectors reproduce JOML 1.10.5's default non-FMA operation order. Validation fixes `joml.useMathFma=false` for the original-bytecode oracle. FMA-enabled JOML is not the parity target.

## Validation and handoff status

From the repository root:

```powershell
& 'fabric-mod/src/test/java/dev/renderhud/cosmetics/cloth/run-checks.ps1' -Oracle
```

`-JavaBin` can point to another JDK 21+ installation. Compilation targets Java 21 and writes only `fabric-mod/build/cloth-check`. Dependencies are the existing local Gson, Guava, ASM, and JOML JARs listed in the script. No Gradle task or game launch runs. Guava's optional missing J2ObjC annotation emits one compilation warning in this isolated dependency set.

The completed run passes **245,554 API/stability assertions** and **389,611 original-bytecode assertions**. The API check includes 2,000 driven updates, fixed anchors, finite/unit normals, visibility and metadata policies, immutable snapshots, atlas rejection, and actual 9433 PNG dimensions/metadata/frame timing. The bytecode oracle compares five trajectories: still, moving, crouching transitions, clamped high velocity, and irregular timing across wind-period wrap, plus skipped updates, inactivity, and reactivation.

The oracle loads only the three original solver classes and the original settings class. ASM replaces the original daemon initializer with just its timing constants and redirects clock reads. It copies the six original geometry methods and UV interpolation bytecode into an isolated collector, replacing only the graphics sink/UV holder types. It does not rewrite integration, forces, constraint/collision math, geometry ordering, or UV calculations. Position, previous position, and solver normal components compare by exact float bits. Geometry positions/UVs and nonsingular normals compare the same way; **758 singular emitted normal instances** exercise the documented fallback across the sampled meshes.

`fabric-mod/build/cloth-check/original-bytecode-evidence.json` records original class SHA-256 hashes, the whole-JAR setting-reference scan, and the absent cloak-flip strings.

Root's separate WebOSR Locker run `fabric-mod/build/locker-integration-check-20261210-c/result.json` passed all **12 assertions**, covering the original home route, all five sample records, thumbnail preview, Equip/Unequip, persistence after reopen, and return home. That result establishes the web/service flow, not Minecraft or GL cloth rendering.

Native adapter wiring and in-game rendering verification remain with root/native ownership. No `MinecraftMenuHost`, model/render namespace, frozen web bundle, or shared root file was edited for this cloth work. No Gradle build, client installation/launch, commit, or push was performed.
