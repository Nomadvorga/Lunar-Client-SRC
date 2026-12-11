# Portable BOBJ recovery

The resource worker owns `fabric-mod/src/main/java/dev/renderhud/cosmetics/bobj` and its standalone tests. This package uses the JDK only. It does not edit resources, the catalog, other model/render packages, or build scripts.

## Concrete API for the native backend

```java
import dev.renderhud.cosmetics.bobj.*;

// catalog.readAsset verifies the original bytes. No dependency on the catalog in this package.
var player = BobjDecoder.decode("lunar:emotes/models/entity/default.bobj",
    catalog.readAsset("lunar:emotes/models/entity/default.bobj"));
var actions = BobjDecoder.decode(actionResource, catalog.readAsset(actionResource));
var armature = player.armatures().get("Armature");
var action = actions.actions().get(actualActionName);
var buffers = BobjMeshes.compile(player);
var pose = BobjAnimation.pose(armature, action, tickWithPartialTick);
// One matrix per Bone.index(), for this mesh's armature:
var skinRowMajor = pose.bones().get("body").skin().rowMajor();

// Props often refer to the player's Armature without defining it locally.
var props = BobjDecoder.decode(propResource, catalog.readAsset(propResource));
var armatures = new java.util.LinkedHashMap<>(player.armatures());
armatures.putAll(props.armatures());
var propBuffers = BobjMeshes.compile(props, armatures);
```

`BobjDecoder.decode(sourceId, byte[]/String/InputStream)` returns `BobjModel`. Stream input remains caller-owned. Each source records exact byte count and SHA-256. Nested lists/maps and matrices are immutable; compiled-array accessors return copies. `meshes()` may be empty on a valid action-only BOBJ file. Action names and resource selection come from actual emote definitions; parsing one resource is not a complete emote dependency resolver.

`BobjModel` exposes:

- `vertices()`: `position`, exact `rawWeights` (including zero/tiny entries) and original-loader `weights`.
- `textures()` and `normals()`: original float tables; `meshes()` holds triangle corners with zero-based global position/UV/normal indices; absent UV/normal uses `-1`.
- `armatures()`: ordered bones, declared index, name, empty-string root parent, tail, row-major bind matrix, default action and IK declarations.
- `actions()`: named groups, channels (`path`, axis), ordered keyframes with original interpolation label and effective original interpolation plus both Bezier handles.
- `recordCounts()` and `source()`: audit coverage and byte provenance.

`BobjMeshes.compile(model[, armatureMap])` or `compile(model, mesh, armature)` reproduces the original `BOBJLoader.loadMeshes` layout. Expanded triangle buffers have sequential indices and per-vertex attributes: **position float4** (`w=1`), **UV float2**, **normal float3**, **weight float4**, **bone index int4**. Positions/normals retain original coordinates without Gecko-style reflections, 1/16 scaling or inferred units. UV V is flipped to `1-v` exactly once during compilation. Missing UV/normal values remain zero. Unused weight/bone slots are `-1`; a missing named bone gives weight zero / bone `-1` and is listed in `missingBones()`. Missing external armatures for weighted meshes cause an explicit exception.

`Channel.sample(frame)` reproduces `BOBJChannel.calculate`, with constant, linear, and original Bezier-handle evaluation. Before/after the channel it clamps to endpoint values. An empty channel returns zero. The original interpolation selector treats every label except `CONSTANT` and `BEZIER` as `LINEAR`; the actual corpus includes **50 `SINE` keys**, preserved as a source label with effective LINEAR. This API intentionally does not invent sine easing. `Action.duration()` reproduces the original maximum-last-frame truncation to integer.

There are **385 `an` declarations but 383 retained actions** across the corpus: the original maps by action name within each file, and later same-name declarations replace earlier ones. The decoder mirrors that behavior; `recordCounts()` retains the declaration count. This is separate from action names repeated across different files, which callers should resolve using the original resource/configuration selection.

`BobjAnimation.pose(armature, actionOrNull, frame)` resets translation/rotation to zero and scale to one, samples matching groups, and calculates the recovered non-IK hierarchy. Local transform order is **relative bind × translation × scale × Z rotation × Y rotation × X rotation**. Rotations are **radians**. Global = parent global × local; skin = global × inverse(original bind). Root relative bind is its bind matrix; child relative bind = inverse(parent bind) × child bind. Matrices are row-major with column-vector math; transpose explicitly if a backend needs column-major uploads. Bone matrices are indexed by original declaration order. A parent must precede its child for this evaluator, matching the original indexed traversal requirement. Original `ActionPlayback.update()` advances the frame domain by configured speed per game tick; scheduling, loop/clamp/fade policy and partial ticks belong to its caller.

## Format evidence

The original parser is in `lunar-original.jar`:

```
mchorse/emoticons/skin_n_bones/api/bobj/BOBJLoader.class
mchorse/emoticons/skin_n_bones/api/bobj/BOBJLoader$Vertex.class
mchorse/emoticons/skin_n_bones/api/bobj/BOBJLoader$Face.class
mchorse/emoticons/skin_n_bones/api/bobj/BOBJLoader$BOBJData.class
mchorse/emoticons/skin_n_bones/api/bobj/BOBJArmature.class
mchorse/emoticons/skin_n_bones/api/bobj/BOBJBone.class
mchorse/emoticons/skin_n_bones/api/bobj/BOBJBoneModifier.class
mchorse/emoticons/skin_n_bones/api/bobj/BOBJAction.class
mchorse/emoticons/skin_n_bones/api/bobj/BOBJGroup.class
mchorse/emoticons/skin_n_bones/api/bobj/BOBJChannel.class
mchorse/emoticons/skin_n_bones/api/bobj/BOBJKeyframe.class (and Interpolation classes)
mchorse/mclib/utils/Interpolations.class
```

Recovered with `javap -c -p` and Vineflower 1.12.0, cross-checked against the bytecode and actual files. **All 271 imported `.bobj` files are text**, not a binary container. Headers identify Blender's **Blockbuster OBJ** exporter. No binary BOBJ schema was found; binary/NUL inputs are explicitly rejected.

The Bezier implementation calls `RCORHCHCCORHIOICHIHCOOHHHOOHHH.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(float,float,float)`. Its original class annotation maps this intrinsic to Minecraft `MathHelper.clamp_float` / `clamp(FFF)F`; the untransformed Java body only throws. This package supplies the mapped scalar clamp explicitly. The standalone reference check calls unmodified original channels where executable; for interior Bezier segments it runs the recovered expression with that scalar clamp and the **unmodified original `Interpolations.bezierX` and `bezier`**. This distinction is recorded in the result instead of claiming the untransformed original client can execute every sampler directly.

Recognized records: `o`, `o_arm`, `v`, `vw`, `vt`, `vn`, `f`, `arm_name`, `arm_action`, `arm_bone`, `arm_ik`, `an`, `ao`, `ag`, `kf`. Root bones have an empty parent represented by **two consecutive whitespace separators**; collapsing that field shifts every matrix value. All corpus faces are triangles with positive absolute indices. `arm_bone` carries name/parent, three tail coordinates and sixteen row-major float matrix entries. `kf` supports the original 3/4/8-token forms; all actual keys use the eight-token form.

Original `Vertex.eliminateTinyWeights()` discards weights **strictly below double `0.05`**, then adds any deficit below one to the **last** retained weight. It never sorts or normalizes a sum above one. `loadMeshes()` takes the first four retained influences in source order. There is an original pointer-reset quirk: starting `o` resets the current vertex without pruning the preceding object's final vertex. The portable decoder preserves both raw weights and that loader behavior rather than quietly applying a different skinning policy.

## Explicit boundaries

- This is a skeletal BOBJ decoder and sampler, not the static legacy OBJ subset. Unknown directives, binary files, nontriangular faces, relative/negative indices, malformed/nonfinite data, unresolved parent links and hierarchy cycles fail explicitly. The original ignores unknown directives and truncates a polygon to three corners; rejecting those unsupported inputs avoids silently losing geometry. No current corpus directive or polygon requires those lossy fallbacks.
- IK declarations are recovered, but the pose evaluator **throws** when modifiers are present. No `arm_ik` records occur in the imported corpus. Original IK runtime behavior is inspectable in `BOBJBoneModifier.apply`; it is not presented as implemented.
- Skin matrices and exact vertex influences are exposed. GPU shader integration, CPU skinning policy, transformed normal policy under nonuniform scale, player-space attachment and actual drawing remain native-backend work.
- The higher-level original animator's blending, per-emote callbacks, prop visibility/texture assignment, sounds/particles, held items, cape behavior and user interaction are not implemented here. They must be recovered/integrated separately; loading all BOBJ bytes alone does not reproduce every original emote.
- Pose inversion uses JDK double elimination with float output rather than javax.vecmath's internal inversion algorithm; matrix parity is checked within a documented tolerance. Channel and mesh buffer parity can be checked bit-for-bit against the original classes.

## Validation

Standalone checks live under `fabric-mod/src/test/java/dev/renderhud/cosmetics/bobj`. Run from PowerShell:

```powershell
& ./fabric-mod/src/test/java/dev/renderhud/cosmetics/bobj/run-checks.ps1
```

This compiles the JDK-only package and `BobjCheck` with `javac --release 21`, runs **57 focused assertions**, then compiles/runs the original-reference corpus harness against the local original JAR and cached Gson/commons-lang3. All compiler outputs stay in `%LOCALAPPDATA%/Temp/opencode/bobj-checks`. The reference harness has a `.java.source` extension and is copied to a temporary `.java` file solely for this explicit check; original-client/vecmath dependencies do not enter the mod's normal test compilation or runtime. No Gradle or game entry point is launched.

Actual-corpus parity **passed** for **271 files / 57,331,524 original bytes**, including **73 geometry files, 198 action-only files, 12 files with skeletons, 123 meshes, 15 armature declarations, 206 bone records, 46,824 triangles, 20,793 channel declarations and 768,823 keyframes**. The check passes **7,465,926 assertions**, samples **825,740 channel positions**, compares **1,826,136 compiled attribute float values**, and compares **818,784 matrix elements**. The maximum absolute matrix error versus the original vecmath implementation is **2.3841858e-7**, below relative tolerance `2e-5`. All prop influence names resolve when the original player skeleton is supplied; there are **zero decode failures, unknown directives or unresolved compiled bone names**.

Per-resource SHA-256, original-class hashes and exact comparison details are in [BOBJ-CHECK.json](BOBJ-CHECK.json). Every input hash is checked against the frozen `SHA256SUMS`; no source assets or manifest bytes were regenerated.
