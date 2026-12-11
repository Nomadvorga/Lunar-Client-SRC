# Portable cosmetic model recovery

Worker-owned API for the native rendering adapter (no Minecraft or JNI dependency):

* `CosmeticModel` contains immutable `Vec3`, `Vertex`, `Quad`, `Cube`, `Bone`, and model records. Cube vertices use original Gecko block units; pivots retain original model pixels. `Quad` carries the original explicit face normal and normalized UVs.
* `GeckoModelDecoder.decode(String)` selects the first `minecraft:geometry` entry, as the original hierarchy builder does. It validates parent links/cycles and builds cubes with the recovered X reflection, rotation signs, inflate inheritance, box/per-face UV mapping, and mirroring behavior.
* `ModelTransform` is an immutable column-major affine matrix with `bone(Bone, positionPixels, rotationRadians, scale)` and `cube(Cube)` helpers. Compose parent and child matrices with `multiply`; transform quad positions with `position`.
* `GeckoAnimationDecoder.decode(String)` returns `Map<String, Animation>`. Each numeric-only `Track.sample(tick)` returns `Optional<Vec3>` and throws for expressions or unsupported easing. Rotation constants are already signed radians. Position values retain pixels. Expression strings remain in `Value.expression()` and in `Animation.unsupportedFeatures()`.
* `GeckoStateMachine.decode(definitionJson)` recovers the actual `single`/`molang` controller definitions and wide/slim model selection. `GeckoAnimationRuntime(model, clips, machine).advance(lifeTick, queries)` evaluates the supported expression corpus, selects states, advances loop/transition clocks, blends poses and returns local bone/normal transforms for native mesh traversal. Retain one runtime per cosmetic/player/model. The concrete [runtime API](RUNTIME-API.md) defines units, timing, callbacks, supported behavior and remaining boundaries.
* `LegacyObjDecoder.decode(String)` exposes OBJ polygons, object/group/material labels and raw UVs as a general adapter. The original indexed renderer's parser is `mchorse.emoticons.skin_n_bones.api.bobj.BOBJLoader`; its `processFaceVertex` flips V and its `readData` retains only the first three vertices per face. `decodeOriginal(String)` exposes that static mesh subset explicitly. It returns `Mesh.polygons()` with three vertices per polygon, float positions/normals, compiled `(u,1-v)` UVs and zero defaults for missing UVs/normals. Skeletal BOBJ/emote evaluation remains unsupported and its directives cause an explicit exception.

No additional JNI scalar positions are required by this package. Native player attachment, resource/image loading and cloth simulation remain caller boundaries. No missing geometry is replaced with fabricated cosmetic geometry.

The geometry/affine/animation APIs compile with `javac --release 21`. Actual-corpus validation passed for **1,256 GEO, 1,253 animation JSON and 273 OBJ resources, zero decode failures**. See `model-check.json` for focused arithmetic assertions and `asset-decode-check.json` for each actual input hash and result. Seven animation files retain explicit pre/post spline boundaries; additional expression/easing/controller boundaries are reported per animation. Two GEOs report `uv_rotation` ignored by the original factory.

Native renderer integration:

```java
var definition = JsonParser.parseString(new String(catalog.readAsset(entry.resource()), StandardCharsets.UTF_8)).getAsJsonObject();
// "model" may be a resource string OR an object keyed by model resource with Molang conditions.
// Read actual definition "attached_bone", "texture", "animation" and "state_machine".
var mesh = GeckoModelDecoder.decode(new String(catalog.readAsset(modelResource), StandardCharsets.UTF_8));
var texture = catalog.asset(definition.get("texture").getAsString());
// texture.textureResource() is the already decoded PNG atlas, not necessarily a single frame.
// Select/crop the frame using original .mcmeta before passing its texture to NativeCosmeticMesh.
// Draw with ModelTransform::bone only when an initial-pose preview is the intended result.
```

`ModelTransform.bone(bone, positionPixels, rotationRadians, scale)` expects the final evaluated absolute rotation. `GeckoAnimationRuntime.Frame.transform(bone)` includes initial rotation plus sampled animation rotation; do not add initial rotation again. `Frame.normalTransform(bone)` supplies matching animated normals. Additional JNI numeric/bool preview arguments are unnecessary.

Actual screenshot dependencies are available now: 7249 Purple Shoes uses `idle`, NONE attachment; 5650 Earmuffs uses `idle`, HEAD attachment and expression tracks; 5596 Small Particles uses a Molang state machine (`gui` when `q.is_in_gui`, otherwise `main`) and SHOULDER attachment; 5594 Flame Hands uses wide/slim conditional geometry, `animation`, NONE attachment and `animated_texture:true`. Their bytes must determine rendering. 9433 Lunar Purple is a cloak atlas and follows a separate cloak path.

9433's actual PNG atlas is 704×5440 with original `.mcmeta` `{ "animation": {"frametime":4,"width":704,"height":544} }`: ten vertical frames at four ticks each. Keep those frame dimensions; the atlas aspect ratio is not the cloak frame aspect ratio. A returned `CosmeticModel` represents the mesh without native attachment or texture frame selection.
