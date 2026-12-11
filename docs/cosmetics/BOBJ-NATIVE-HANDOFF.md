# BOBJ player and prop native handoff

Status: documentation handoff under the root freeze. All production/test Java, native integration, resources, catalog, manifests, indexes and defaults remain frozen. Implementation starts only after root release and candidate graphical acceptance. This work performed source/resource inspection and hashing only; it ran no Java, build, game, process-control action, agent, commit or push.

The portable BOBJ package already decodes geometry, compiles exact triangle attributes, samples channels and evaluates non-IK poses. The missing integration is the assembly and playback layer that selects a player, resolves actions and props, owns per-player state, skins meshes and supplies native render passes. Decoding an emote's action file alone supplies neither a player mesh nor its complete dependency/configuration context.

## Authority and existing coverage

Primary authority is `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. The readable CFR sources used here are under `decompiled/render-complete/readable/`; exact original-class and readable-source hashes are recorded below. Decompiled control flow is source evidence, not a new execution/parity result. No supplemental installed JAR supplies BOBJ behavior in this handoff.

Retained assets live under `fabric-mod/src/main/resources/assets/renderhud/cosmetics/original/assets/lunar/`. Resource IDs below use their original `lunar:` namespace; resolve them through the existing catalog rather than creating a second resource inventory.

| Frozen input | SHA-256 |
| --- | --- |
| `fabric-mod/src/main/resources/assets/renderhud/cosmetics/catalog.json` | `13dbc94f32ab20f7024e349ee653be515f0e50f13d55c5401206dca4d26787cd` |
| `fabric-mod/src/main/resources/assets/renderhud/cosmetics/SHA256SUMS` | `86256ce45e361f04d066f038802baaacefb698f4495c78a8352ee988d31f8159` |

[BOBJ-API.md](BOBJ-API.md) is the frozen portable contract, and [BOBJ-CHECK.json](BOBJ-CHECK.json) holds the prior per-resource/original-class receipts. Prior validation passed 57 focused and 7,465,926 corpus assertions over 271 BOBJ files / 57,331,524 original bytes, with zero unresolved compiled influence names when the player skeleton was supplied. Maximum pose matrix error was `2.3841858e-7`. These are historical results; this handoff did not rerun them and does not establish graphical parity.

## Source map

Paths in this table are relative to `decompiled/render-complete/readable/mchorse/emoticons/`. Line numbers refer to the inspected readable snapshot.

| Source | Methods/lines and responsibility |
| --- | --- |
| [ClientProxy.java](../../decompiled/render-complete/readable/mchorse/emoticons/ClientProxy.java) | `initModelSpecs` 45–53; common actions 56–61; model bone audit 64–82; assembly/config overlay 95–122. |
| [common/emotes/Emotes.java](../../decompiled/render-complete/readable/mchorse/emoticons/common/emotes/Emotes.java) | Custom constructors 42; declaration/config parsing 65–113; effect registration 128–135. |
| [common/emotes/Emote.java](../../decompiled/render-complete/readable/mchorse/emoticons/common/emotes/Emote.java) | Defaults 11–31; flags and loop limit 34–80; callback and metadata extension points 83–109. |
| [common/emotes/ScriptedEmote.java](../../decompiled/render-complete/readable/mchorse/emoticons/common/emotes/ScriptedEmote.java) | Mesh reveal 27–33, hide on start/stop 37–53. |
| [common/emotes/CoinflipEmote.java](../../decompiled/render-complete/readable/mchorse/emoticons/common/emotes/CoinflipEmote.java), [RockPaperScissorsEmote.java](../../decompiled/render-complete/readable/mchorse/emoticons/common/emotes/RockPaperScissorsEmote.java) | Metadata-selected meshes and custom start/progress/stop behavior. |
| [common/EmoteAPI.java](../../decompiled/render-complete/readable/mchorse/emoticons/common/EmoteAPI.java) | Metadata application/mode gate 20–29; progress seeking advances update/effect state 32–48. |
| [capabilities/cosmetic/EmoteController.java](../../decompiled/render-complete/readable/mchorse/emoticons/capabilities/cosmetic/EmoteController.java) | UUID state 44–66; start/avoid 80–96; timers/stop predicates 111–145; action setup 155–172; modern player selection/render 231–274. |
| [client/EntityModelHandler.java](../../decompiled/render-complete/readable/mchorse/emoticons/client/EntityModelHandler.java) | Spectator/invisibility guard and player render interception 20–36; player tick hook 40–41. |
| [skin_n_bones/api/animation/Animation.java](../../decompiled/render-complete/readable/mchorse/emoticons/skin_n_bones/api/animation/Animation.java) | Exact action-name lookup 47–61; mesh compilation 64–70; base/extra pass construction 90–98. |
| [skin_n_bones/api/animation/model/Animator.java](../../decompiled/render-complete/readable/mchorse/emoticons/skin_n_bones/api/animation/model/Animator.java) | Action selection/update 100–120, 134–135, 214–238; channel application order 241–255. |
| [skin_n_bones/api/animation/model/ActionPlayback.java](../../decompiled/render-complete/readable/mchorse/emoticons/skin_n_bones/api/animation/model/ActionPlayback.java) | Reset/fade/speed 42–73; update/sample time 75–107; active/inactive channel application 110–123. |
| [skin_n_bones/api/animation/model/AnimatorController.java](../../decompiled/render-complete/readable/mchorse/emoticons/skin_n_bones/api/animation/model/AnimatorController.java) | Modern outer transform and rendering 214–281; reset/pose 351–373; attachments 438–470; per-controller config copy 492–503. |
| [skin_n_bones/api/animation/AnimationMesh.java](../../decompiled/render-complete/readable/mchorse/emoticons/skin_n_bones/api/animation/AnimationMesh.java) | CPU skinning 122–169; modern vertex emission 188–237; legacy triangle draw 295. |
| [api/animation/model/AnimatorEmoticonsController.java](../../decompiled/render-complete/readable/mchorse/emoticons/api/animation/model/AnimatorEmoticonsController.java) | Armor updates 74–150; held-item dispatch and local attachment transform 175–207. |
| [skin_n_bones/api/bobj/BOBJLoader.java](../../decompiled/render-complete/readable/mchorse/emoticons/skin_n_bones/api/bobj/BOBJLoader.java), [BOBJChannel.java](../../decompiled/render-complete/readable/mchorse/emoticons/skin_n_bones/api/bobj/BOBJChannel.java), [BOBJArmature.java](../../decompiled/render-complete/readable/mchorse/emoticons/skin_n_bones/api/bobj/BOBJArmature.java) | Geometry/armature merge 34–46; scalar channel interpolation 104–145; global-bone attachment 66–71, respectively. |

Configuration details also come from `skin_n_bones/api/animation/model/{ActionConfig,AnimatorActionsConfig,AnimatorConfig,AnimatorHeldItemConfig}.java` and `skin_n_bones/api/animation/json/{ActionConfigAdapter,AnimatorActionsConfigAdapter,AnimationMeshConfigAdapter,AnimatorHeldItemConfigAdapter}.java`. Retained entity JSON, rather than class defaults alone, determines effective player configuration.

## Declaration and resource assembly

Read [the retained declaration](../../fabric-mod/src/main/resources/assets/renderhud/cosmetics/original/assets/lunar/emotes/emotes.json). Its four top-level members have distinct roles:

| Member | Retained count | Meaning |
| --- | ---: | --- |
| `actions` | 188 resources | Ordered common action files overlaid into every assembled player model. They retain 191 action names; no name replacement occurs between these selected files. |
| `props` | 54 resources | Ordered extra geometry/skeleton files merged into every player model. These are global dependencies, not a list nested in each emote. |
| `meshes` | 54 entries | Global prop mesh configurations overlaid on entity mesh configurations. |
| `emotes` | 184 entries | ID/name, declared lifetime, looping, author and optional callback/effect/render flags. |

Read-only audit found an `emote_<name>` action for all 184 declarations after the selected action overlay, and no missing catalog asset among the declared action resources, prop resources or `lunar:` global mesh textures. The 191 selected names are a different set from the 383 retained actions / 385 `an` declarations across all 271 BOBJ files. The corpus contains old aggregate action/prop files too; decoding every file is not the original assembly recipe. Twenty-two retained BOBJ resources are outside this recipe, including `models/actions.bobj`, `actions-1` through `actions-8`, `entity/actions-9.bobj`, and the numbered prop bundles.

`Emotes.registerJsonEmotes` appends resource arrays in declaration order, parses global mesh configs, and creates each emote. `coin_flip` and `rock_paper_scissors` use explicit custom constructors. All other declarations use `ScriptedEmote`. There are 39 declarations carrying a `meshes` member, but the one on `coin_flip` is not processed as a scripted mesh list because the parser gates it on `instanceof ScriptedEmote`. Preserve that distinction.

The original `ClientProxy.init` performs the following assembly for each player spec:

1. Decode the selected player BOBJ, which supplies mesh `body` and player `Armature`.
2. For every common action resource in order, apply `player.actions.putAll(file.actions)`. A later selected action with the same name would replace the earlier value.
3. Merge `models/props.bobj`, or `models/props_simple.bobj` for a simple spec.
4. Merge each of the 54 declared prop resources in order.
5. Compile meshes and create the animation entry.
6. Parse `models/entity/<spec.name>.json`, then apply `entityConfig.meshes.putAll(extraMeshes)`. Each extra entry replaces the whole mesh config, not individual fields.
7. Audit that the player `Armature` bone-name set agrees across player models.

`BOBJLoader.merge` appends vertex/normal/UV tables, overlays armatures with `putAll`, rebases incoming mesh corner indices and resolves each incoming mesh's `armatureName` against the merged armature map. It does **not** merge actions. Action overlay is the separate step above. The inspected selected data has unique prop skeleton names, so no replacement of the player skeleton is needed.

Portable models are immutable and expose no assembly/merge API. A future adapter can preserve each file's local corner indices, collect the same final action/armature maps, and call `BobjMeshes.compile(file, assembledArmatures)` on each geometry file. This is an integration approach, not an existing portable method. Preserve the original mesh-name collision policy if supporting other inputs: original `loadMeshes` returns a map by mesh name; blindly concatenating duplicate names is not equivalent.

### Player model selection and configuration

| Spec name | BOBJ under `lunar:emotes/models/entity/` | Entity JSON | Common props |
| --- | --- | --- | --- |
| `default` | `default.bobj` | `default.json` | `props.bobj` |
| `default_simple` | `default_simple.bobj` | `default_simple.json` | `props_simple.bobj` |
| `slim` | `slim.bobj` | `slim.json` | `props.bobj` |
| `slim_simple` | `slim_simple.bobj` | `slim_simple.json` | `props_simple.bobj` |
| `legacy` | `default_1_7.bobj` for the original `IOOHHIHIRCOIRRCRROCHIOHIHHRCCH` version branch; otherwise `default.bobj` | `legacy.json` | `props.bobj` |

Do not construct `legacy.bobj`. Controller selection uses actual skin type when `hasModernSkin` succeeds and otherwise `legacy`; the simple setting appends `_simple` when source `MC_VERSION != 0`. The registered spec list contains only the five entries above: a generated `legacy_simple` name has no registered spec here. Do not invent a resource/config fallback for that combination. Original version ordinals are source branch conditions, not native Minecraft version numbers.

The five retained player BOBJ files expose the same 22 player bone names. Every selected player has one mesh `body`. Each selected common prop file contains `armor_helmet`, `armor_chest`, `armor_leggings`, `armor_feet` and `popcorn`; all refer to the external player `Armature`. Adding the 54 named prop files yields 60 distinct meshes per assembled spec. Five named props define additional armatures, so the complete assembly needs six armatures, not just the player's.

All five entity configs set `primaryMesh: body`, `scale: 0.9375`, `scaleGui: 0.9375`, `scaleItems: 1`, `renderHeldItems: true`, and head bone `head`; they declare no action overrides. The body texture in entity JSON is a placeholder. Every render substitutes the actual player's skin texture. Keep that substitution per player.

`AnimatorConfig.copy` clones held-item and mesh configs into controller-owned maps; visibility/texture mutation must not leak between players or into frozen declaration objects. Class-level mesh defaults are texture null, nearest filtering (`9728`), normals false, smooth false, visible true, lighting true, color `10511680`, animated texture false. Entity/global JSON overrides these. Armor and popcorn begin hidden; all 54 global prop configs also begin hidden with normals enabled. Nearest filtering is the default; explicit case-insensitive `linear` selects `9729`.

## Concrete emote dependencies

In this table action files are under `lunar:emotes/models/actions/`, named prop files under `lunar:emotes/models/props/`, and Lunar textures under `lunar:emotes/textures/`. The resource name, actual action name, mesh name and texture name are separate keys. All rows also need the selected player model, entity config and the global assembly above. Bone names below are actual retained influence/channel names.

| Declaration | Action file → action | Geometry → visible mesh / texture | Pose and lifetime contract |
| --- | --- | --- | --- |
| ID 37 `bow` | `bow.bobj` → `emote_bow` | Player `body` / current skin; no declared prop | Nonlooping, declared 43 ticks; last key frame 43. Groups include body, head, arms, legs and `low_right_arm.end`. |
| ID 190 `bicep_curls` | `bicep_curls.bobj` → `emote_bicep_curls` | `dumbbells.bobj` → `dumbbells` / `dumbbell.webp` | Prop weights reference `low_left_arm.item` and `low_right_arm.item`; the action animates both names. Reveal at sampled integer tick ≥0; nonlooping, 240 declared ticks, last frame 240; `stopOnMove: true`. |
| ID 189 `bench_press` | `bench_press.bobj` → `emote_bench_press` | `bench_press.bobj` → `bench_press` / `bench_press.webp` | Weights and action groups use `misc_bone_1` and `misc_bone_3`. Reveal ≥0; nonlooping, **243 declared ticks**, last frame **263.333333** (action duration truncates to 263); stop on move; cloak disabled. |
| ID 50 `popcorn` | `popcorn.bobj` → `emote_popcorn` | Common `models/props.bobj` or `models/props_simple.bobj` → `popcorn` / `popcorn.webp` | Reveal ≥1; looping, 102 ticks / last frame 102. Also declares morph `popcorn`; rendering the mesh does not implement that morph. |
| ID 342 `coin_flip` | `coin_flip.bobj` → `emote_coin_flip` | `tone_coin.bobj`, `coin_heads.bobj`, `coin_tails.bobj` → same-named meshes / `tone_coin.webp`, `heads.webp`, `tails.webp` | `tone_coin` weights use `misc_gbone_1`; side meshes use `misc_gbone_3`. Custom metadata selects visibility at start. Nonlooping, 110 ticks / last frame 110. |
| ID 88 `rock_paper_scissors` | `rock_paper_scissors.bobj` → `emote_rock_paper_scissors` | `rps_rock.bobj`, `rps_paper.bobj`, `rps_scissors.bobj` / `stone.webp`, `paper.webp`, `shears.webp` | All use `low_right_arm.item`. Custom metadata reveals one mesh at tick ≥1. Nonlooping, 60 ticks / last frame 60. |
| ID 375 `instruments_drums` | `instruments_drums.bobj` → `emote_instruments_drums` | `instruments_drums.bobj` → `instruments_drums` / `drumset.webp` | Additional `Armature_Drumset`; selected action also has `drums_hihat`, `drums_kick`, stick and snare groups. Reveal ≥0; looping, 88 ticks; stop on move. |
| ID 179 `christmas_box` | `christmas_box.bobj` → `emote_christmas_box` | `christmas_present.bobj` / `christmas_present.webp`; `christmas_dog.bobj` / `minecraft:textures/entity/wolf/wolf.png` | Present uses player `misc_gbone_2/3`; dog has `Armature_Christmas_Dog`. One action supplies player and dog groups. Both reveal ≥0; nonlooping, 183 ticks / last frame 183.333333; stop on move. |

The five extra skeletons are `Armature_Christmas_Dog`, `Armature_Christmas_Reindeer`, `Armature_Christmas_Snowman`, `Armature_Drumset` and `Armature_Trombone`, supplied by the correspondingly named prop files (`christmas_dog`, `christmas_reindeer`, `christmas_snowman`, `instruments_drums`, `instruments_trombone`). For every armature, original `setupBoneMatrices` applies the **same selected playback's groups by bone name**, skipping groups absent from that armature. Evaluate each armature separately and keep its own bone indices/matrices.

`arm_action` is parsed as armature metadata. Some props contain names such as `emote_instruments_drums_ik` or `emote_instruments_trombone_ik`; the inspected renderer/playback path does not read that field to select another action. The selected action files contain `emote_instruments_drums` and `emote_instruments_trombone`, respectively. Do not infer missing action dependencies or IK execution from the `_ik` metadata suffix. Actual `arm_ik` modifier records are the relevant unsupported input, and the retained corpus has none.

### Texture and effect availability

Use `CosmeticCatalog.readAsset` and the existing decoded-texture facilities for retained assets. `catalog.emotes()` lists 184 entries with `availability: resource-inventory-only`; its per-emote `actionAsset` is useful inventory, not the assembly graph or a renderer support promise. Original-resource lookup must use the existing catalog, not a guessed filesystem path at runtime.

Four global mesh configs use game-owned textures: `christmas_dog` uses the wolf path above; `christmas_ice` specifies legacy `minecraft:textures/blocks/ice_packed.png` and explicit modern `minecraft:textures/block/packed_ice.png`; `christmas_snow` and `christmas_snowballs` specify `minecraft:textures/blocks/snow.png`. `AnimationMeshConfigAdapter` converts plural `blocks/items` to singular `block/item` in its modern branch and honors `modern_texture`; its legacy branch reverses the path conversion. These game resources are caller-owned. This handoff does not assert that every historic entity texture path exists in the target native version.

`mm_fire_breath` explicitly enables `animated_texture` for `mm_lava_chicken.webp`; its retained `.webp.mcmeta` must be handled by the texture animation path. The original registers an animated texture at declaration load and updates animation through controller events. A decoded static image alone does not implement that behavior.

Forty declarations have a `morph`, and one declares particle effect `make_it_rain`. The frozen catalog contains 107 resources under `lunar:particles/`, including `configuration.json` and `schemes/make_it_rain.particle.json`. They are available evidence, not implemented BOBJ features. The original effect manager is `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.java`: configuration at line 48, particle scheme loading at 150, bone/world transform handoff at 161–187, morph registration at 217–228. This path passes an outer model matrix, the actual armature and partial tick to per-player effect state. Morphs have separate start/length/fade and bone/transform data; there is no basis for replacing them with a generic particle callback.

## Playback, visibility and lifecycle contract

### Action lookup and clocks

`EmoteController.setActionEmote` requests `config.actions.getConfig("emote_" + emote.name)`. `AnimatorActionsConfig.getConfig` returns the stored config, or a new `ActionConfig` whose **name is the requested key**. `Animation.createAction` then does an exact `data.actions.get(config.name)` and returns null if absent. There is no fallback to the first action or to a filename. Defaults are clamp/reset true, speed 1, fade 5 and tick 0. All retained entity configs lack action overrides, so this fallback-name rule resolves the current declarations. `gun_lean` changes `config.tick` to 8.

For future config parsing, `AnimatorActionsConfigAdapter` converts camel-case keys to snake case with `([a-z])([A-Z])`, lowercases them, and sets an object-valued config's `name` to that converted key before deserialization. A primitive string supplies an alias action name. Object fields are name/clamp/reset/speed/fade/tick. Do not treat the adapter as a field-wise overlay on the underlying action file.

Preserve three different quantities: declaration duration for controller lifetime/loop limits; action duration (maximum last key frame truncated to integer) for playback; and the floating sampled frame including partial tick. Neither duration is a request to rescale the keyframes. `bench_press` is a concrete counterexample to equating them.

The source `ActionPlayback` behavior is:

- Effective speed = `setSpeed(argument) * config.speed`. Reset sets ticks to 0 for positive speed or action duration for negative speed when `reset` is true, then clears fading. `config.tick` is a loop restart adjustment, not the initial sample frame.
- An update while `fading && fade > 0` decrements fade and returns before advancing ticks. Otherwise a paused (`playing == false`) playback returns; a playing one adds effective speed. A nonlooping playback starts fading when ticks reach action duration.
- A looping update with clamp enabled wraps **once** when crossing the relevant boundary: positive speed subtracts duration and adds `config.tick`; negative speed below zero adds duration and subtracts `config.tick`. The source does not use modulo or a multi-wrap loop.
- `getTick(partial)` starts with `ticks + partial * speed`. Its positive wrap subtracts duration without adding `config.tick`; its negative branch checks stored `ticks < 0`, then adds duration. Preserve those differences from update. It does not suppress the partial term while fading.
- `fade()` sets the countdown to `(int)config.fade`; factor = `(fade - partial) / config.fade`. No generic smoothing/easing or extra clamping appears here. Zero-duration/fade edge behavior is not newly validated by this handoff.

`Animator` applies active channels first, the fading previous active action next, and additional actions in list order last. For a fading layer, `applyInactive` samples at stored ticks (not `getTick(partial)`), then computes each declared scalar channel as `oldSample + (currentValue - oldSample) * (1 - fadeFactor)`. Missing groups/channels leave the current value intact. Rotations use the same scalar rule; no quaternion blending or angle wrapping is present. Reset translation/rotation to zero and scale to one once per armature, apply layers in that order, then build matrices. Blending whole output matrices, or replacing every absent channel with an identity transform on each layer, changes the source result.

`BobjAnimation.pose(armature, action, frame)` implements a single action after reset. It has no layered-transform input, head-context input or playback state. `sample(Channel, frame)` is available for future channel orchestration, but full blending still needs an integration design using the existing portable matrix conventions. Do not claim a new layered API exists or silently reimplement the decoder in native code.

### Per-player state and callbacks

The original caches controllers by UUID and exposes explicit cache clearing. It rejects starting while sneaking, riding, swimming or elytra flying. Client start first stops the previous callback, resets `emoteTimer`, resolves playback, passes it to the animator, then calls the new emote's start callback. Modern rendering requires an animator, an emote and the player's `isEmoting` context.

In client mode, update evaluates the stop conditions before incrementing `emoteTimer` and updating the animator. The timer increments only while both emote and playback exist. The source movement check is exactly `abs(dx + dy + dz) > 0.015`, gated by `stopOnMove || riding || elytraFlying || swimming`. Opposite-signed displacements can cancel; substituting distance or `abs(dx)+abs(dy)+abs(dz)` changes behavior. Using an item or sneaking also stops. Nonlooping lifetime stops when `emoteTimer >= declaration.duration`. Loop count is `floor(emoteTimer / declaration.duration)`; the loop limit uses `loopsDone() > loops()`, and base `Emote.loops()` is -1 (no limit). `SERVER` mode bypasses this client stop-policy block.

Scripted visibility is per controller. Start and stop hide all meshes in that emote's scripted list. Progress sets a mesh visible when `(int)playback.getTick(partial) >= show_at`. Once revealed, it stays visible until another callback changes it; this class has no hide-at event or loop-boundary reset. The integer cast truncates, and `show_at` is read as a float. In modern rendering, progress runs before animator rendering/pose setup and is skipped while the game is paused; legacy progress occurs after rendering. Do not move these callbacks into the channel sampler or assume a per-tick reveal check is identical to the source render-time behavior.

`coin_flip` maps metadata 1 to heads and all other values to tails, enables `tone_coin` plus the chosen side at start, and hides all three at stop. Its custom class does not consume the JSON scripted `show_at`. `rock_paper_scissors` maps 1 to rock, 2 to paper, otherwise scissors; start hides all, progress at integer tick ≥1 selects one, stop hides all. A caller chooses/synchronizes metadata once per emote instance; drawing must not reroll it each frame. The original random metadata methods yield 1–2 and 1–3, respectively.

Defaults are `stopOnMove: false`, render cloak/wings/bodywear true. Optional JSON fields change those decisions. Base callbacks themselves do not implement effects, camera changes or networking. The original outer emote manager (same directory as the effect manager, file `OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.java`) owns use/stop requests, soundtrack/replay state and cleanup; stop cleanup at 263–285 calls `EmoteAPI.setEmoteClient(null, player, -1)`, invokes the outer emote's cleanup and removes its UUID entry. Implementing only `stopAction()` would not reproduce that caller context.

## Native pose, skinning and draw contract

### Matrices and attachments

Keep BOBJ coordinates as exported: no `/16`, Gecko reflections or inferred axis conversion. Channel rotations are radians. Per-bone local matrix = `relativeBind * translation * scale * Rz * Ry * Rx`; global = parent global × local; skin = global × inverse(bind). Portable matrices are row-major with column-vector math. Use original bone indices for the correct mesh armature; a name/index from another skeleton is not interchangeable.

Original rendering resets and evaluates every assembled armature before skinning. For source `MC_VERSION <= 25`, `AnimatorController.setupBoneTransformations` also initializes head rotation from player head/body yaw and pitch before applying action channels; absent action channels preserve that head context. The later source branch does not run that head initializer. `BobjAnimation.pose` alone supplies neither branch's entity context.

The original attachment API multiplies bone **global** `mat` into the caller pose; it does not use the skin matrix. `BOBJArmature.applyBoneTransform` uses the same global matrix. Native attachments therefore consume `pose.bones().get(name).global()` together with the correct outer player transform. Weighted BOBJ props such as dumbbells and bench geometry instead consume skin matrices for their per-vertex influences. A single attachment matrix cannot replace those influences, and applying a global bone transform again after skinning double-transforms the mesh.

Modern `EmoteController` first applies the actual player's scale. `AnimatorController.renderModern` copies the incoming pose, applies user scale (retained default 0.9375), then rotates Y by `180 - (bodyYaw - 180)` degrees. Source version ≥26 reads current body yaw; older versions interpolate previous/current body yaw with partial tick and may obtain a scale override from a source event. Modern world/view translation is already supplied by the caller pose. Do not add world coordinates twice, reuse an already transformed vanilla biped stack without checking it, or treat user scale as a decoder unit conversion.

Held-item config uses bones `low_left_arm.end` and `low_right_arm.end` with translation `(0, 0.1, -0.1)` and rotations `(-90, 180, 0)` **degrees**. Modern item attachment order is outer pose × global bone × translation × item scale × Rx × Ry × Rz, with negative X scale for the left-hand transform mode. The inspected controller's dispatch uses its right-hand config entries for its item slot; the presence of a left-hand map alone does not prove offhand dispatch. Equipment/item render modes, slot animation and head-item special cases remain caller integration work.

### Vertex contract

`BobjMeshes.CompiledMesh` already supplies expanded triangles with position float4, UV float2, normal float3, weight float4, bone index int4 and sequential indices. UV V is already `1-v`; do not flip it again. The decoder/compiler has already applied original tiny-weight filtering/deficit handling and retained the first four ordered influences. Use those compiled weights, not a newly normalized/sorted interpretation of raw weights.

For each compiled vertex, original `AnimationMesh.updateMesh` sums the first four slots whose weight is positive:

```text
p4 = sum_j(weight[j] * skin[boneIndex[j]] * (x, y, z, 1))
n3 = sum_j(weight[j] * upper3x3(skin[boneIndex[j]]) * originalNormal)
if no positive slots: p4 = (x, y, z, 1); n3 = originalNormal
```

The source does not divide weights by their sum, apply inverse-transpose per bone, or normalize `n3` in this skinning stage. Modern emission uses `p4.xyz / p4.w`, so dropping homogeneous W changes results when retained weights do not sum to one. It then supplies the outer pose and outer normal matrix through the native vertex consumer. Preserve the recovered normal calculation; a different nonuniform-scale normal policy would require separate evidence/acceptance.

Modern mesh emission checks visibility and uses the mesh config's texture or its animation mesh fallback. The fallback constructed by `Animation.init` is `s_b:<animationName>/textures/<meshName>/default.png`, not a retained Lunar prop texture rule. Real selected body/prop paths come from config and the current skin; armor texture comes from equipment context.

Each emitted vertex has the already compiled UV, alpha 255, overlay coordinates `(0,10)`, and caller-supplied packed light. Color defaults to config color when present, but a non-null texture whose path does not contain `leather` forces RGB white. Armor trims use an extra atlas/sprite render pass; they do not alter the base BOBJ geometry.

BOBJ primitives are triangles. Original legacy draw uses `GL_TRIANGLES`; modern emission iterates triplets and has a caller-mode special case that duplicates the third vertex to one side of a combined consumer. That special case is not proof that every target layer accepts raw triplets. Existing [NativeCosmeticMesh.java](../../fabric-mod/src/client/java/dev/renderhud/cosmetics/render/NativeCosmeticMesh.java) emits rigid cube quads, normalizes normals and selects an entity cutout layer; it is not a BOBJ skinning/triangle adapter. Select a triangle-capable native pass or establish the required consumer conversion before connecting these buffers. The complete target render-layer/culling/transparency/glint mapping is not established by this documentation audit.

### Render ownership and remaining caller contexts

`EntityModelHandler` skips spectator/invisible players before render interception. For an active emote its modern path cancels the ordinary player render and returns custom passes; legacy cancellation depends on the render result. This is a whole-player replacement contract, not an additive cosmetic feature that draws another full body over vanilla. Native eligibility, cancellation and restoration must be coordinated with the existing player renderer.

The original specialized controller updates armor visibility, equipment textures, leather colors and trim passes from actual equipment and limb-module visibility state. The parent controller invokes held/head items and other player/cosmetic feature paths around the BOBJ passes. Original emote flags decide whether cloak/wings/bodywear participate. Indexed `EMOTE_BONE` needs the actual corresponding BOBJ global bone matrix and outer context; [NativeIndexedCosmeticPose.java](../../fabric-mod/src/client/java/dev/renderhud/cosmetics/render/NativeIndexedCosmeticPose.java) currently throws for that unsupported context. Do not substitute an ordinary biped matrix.

Other explicitly outstanding contexts are effect/morph lifetime and bone/world placement, soundtrack/audio cleanup, camera and first-person policy, nametag/head placement, GUI/preview scale and seeking, pause/replay synchronization, networking/remote metadata and user selection. Having the bytes or channel pose does not supply these contexts. `EmoteAPI.setEmoteProgress` advances update/effect state repeatedly rather than setting a single pose frame; preview scrubbing requires its own bounded contract.

The portable evaluator rejects actual IK modifiers. Original IK is inspectable in `BOBJBoneModifier.apply`; it is not implemented by this recovery. Unsupported paths must remain explicit until recovered and accepted. This document establishes no support for all 184 emotes, every native player context or full visual equivalence.

## Next integration unit after graphical acceptance

Proposed unit: **native player replacement for `bow` (37) and `bicep_curls` (190), using the existing portable BOBJ package and existing `dev.renderhud.cosmetics.render` integration**. This is a future implementation boundary, not authorization to lift the current freeze or a new implementation/namespace in this handoff. Candidate graphical acceptance and root release precede it.

The two declarations have no morph/particle dependency, use the player armature, and expose a body-only action plus a prop weighted to both item bones. `bench_press` is the subsequent lifetime-mismatch case; it should not be used to justify replacing declaration duration with action duration in the initial unit.

Deliver the following as one bounded change after release:

1. Add declaration/config assembly above the frozen decoder, retaining ordered action overlay, the selected player's armature and common/declared props, effective per-mesh config, original-resource provenance and per-player mutable state. Keep catalog availability/defaults frozen; expose only the two named emotes as the unit's supported cases. Resolve default/slim players explicitly; simple/legacy variants remain outside this first acceptance scope.
2. Add per-player start/tick/render/stop handling for the two nonlooping declarations, preserving distinct clocks, default playback timing, source stop/avoid predicates, and scripted dumbbell visibility. Retain current-skin substitution. Keep unsupported equipment, effects, camera/preview and cosmetic-attachment contexts outside the accepted eligibility set. Ordinary rendering must remain usable when the selected emote/context cannot be rendered.
3. Bind the target to its actual original version branch before using the portable single-action pose: source version ≤25 additionally requires the head initialization described above. Implement the source CPU skinning formula and a native triangle submission adapter, then coordinate body replacement/restoration with the existing player renderer. Keep BOBJ coordinates, W division, normals, UVs, light and outer transforms as specified above. Action transitions that require the full layered animator remain outside the first unit; do not describe an immediate cut as source fade parity.
4. Before broadening selection, exercise default and slim bodies with actual distinct skins, player yaw/scale and fractional frames; dumbbell influence/visibility on start/stop/restart; natural completion and movement/item/sneak interruption; pause and unsupported-context fallback; and absence of duplicate vanilla bodies or leaked prop state. Use focused isolated assertions for assembly, clock boundaries and skinning values, followed by graphical acceptance once root permits builds/games. Include a weighted-W case so a silent normalization bug cannot pass only sum-one examples.

Acceptance requires a player body and both dumbbells following the recovered animation, correct skins/UVs/lighting/orientation, clean interruption/restoration and no change to indexed/rigid outputs or frozen resource hashes. Root owns required integrated compilation and candidate/game acceptance. Multi-armature props, scripted loop transitions, `gun_lean` restart offset, custom metadata games, armor/items, effects and indexed emote attachments follow in separately bounded units once this one is accepted.

## Hash receipts for this handoff

The following selected retained files were read from disk and matched to their frozen catalog hashes during this documentation audit. Their resource paths are the existing catalog paths. Full corpus hashes remain in `BOBJ-CHECK.json` and `SHA256SUMS`.

| Resource ID | SHA-256 |
| --- | --- |
| `lunar:emotes/emotes.json` | `30410c51cba032898de41b259b6b1230db54b45f25a7db189cb2d8d74780a6d0` |
| `lunar:emotes/models/entity/default.json` | `c381df1326d43f348f19301976fa6a0ec7871e07b3483e771839c2b51870b30f` |
| `lunar:emotes/models/entity/default.bobj` | `4e4a7c11a854f8d7e2e0728c294a6bba9808a7a25e54ac580ae18f810f27b5c5` |
| `lunar:emotes/models/entity/default_simple.bobj` | `33b9b393aa20d40551ed046623b16aaa3cf02ec01d6c031ae496368fb712852d` |
| `lunar:emotes/models/entity/slim.bobj` | `5f971c1365c85fd37074491237aca8c47c6c188937f13b9cbd116ac6fa06c331` |
| `lunar:emotes/models/entity/slim_simple.bobj` | `f21b6d5e1dfe33e85af19113e32eb4f6301f5a2c1c435120ca24dea6ba7f78f4` |
| `lunar:emotes/models/entity/default_1_7.bobj` | `9f59a054ddd37458ddc7d31ef80f0099c1cc7e279340e9b7939cc73a448db281` |
| `lunar:emotes/models/props.bobj` | `768f527f914d40ff57c09e3e63e8fca33bf822bd706fef90088b939bcb1d6da0` |
| `lunar:emotes/models/props_simple.bobj` | `c905933ec631c07364563be608ff4770aec56b2a881c3b197755782a0c47d473` |
| `lunar:emotes/models/actions/bow.bobj` | `6356d757b303375f7f36ae3cb497b06f785d129afa358de10fb7afa112b3cb44` |
| `lunar:emotes/models/actions/bench_press.bobj` | `eb86f13b9c8aef18c4e8cbbebe70ea48fa808db2a0e4aa3f40a9d98bf1472513` |
| `lunar:emotes/models/props/bench_press.bobj` | `518f507f074f9e26e73e448024e13ed7d97ff375b112d584e0b9bae2882a3df3` |
| `lunar:emotes/textures/bench_press.webp` | `88fda7cdca49d1ce326ac237fb767b3f5c2124a08086e805a509f449e177d7e5` |
| `lunar:emotes/models/actions/bicep_curls.bobj` | `fb920abe1306edc66c748c0965acd23cf0caf6db3416cda232fdd5d246da292a` |
| `lunar:emotes/models/props/dumbbells.bobj` | `3ec4ec41d6d5a8d7830c893d47d358ba531064b58cf8c2612c8b82ac03c243b1` |
| `lunar:emotes/textures/dumbbell.webp` | `2a13b9b224df9aba6853f169d4eba0dc5c8d0154c838663183461bbc006aabb5` |

In the table below, each suffix expands to original JAR entry `mchorse/emoticons/<suffix>.class` and readable source `decompiled/render-complete/readable/mchorse/emoticons/<suffix>.java`. Original hashes were calculated directly from ZIP entry streams without loading/executing the classes; readable hashes identify the exact inspected files.

| Class/source suffix | Original `.class` SHA-256 | Readable `.java` SHA-256 |
| --- | --- | --- |
| `ClientProxy` | `22f80f88fa64f3f164399bd8a0a0f2de51532f7993152aa42ce72b30a54df951` | `03f0d1812962021b952a410ce2c7bf7e0bdd3a6d2e0e058e5d6a1ae9dd211ab7` |
| `common/emotes/Emotes` | `7d313ebafc4deb366205001e237cd323cf8dd5fa226170937dd6cbf8a9ba09b8` | `95ee90d2ba3b00326c94c109d4ff341b36d3bada24eb45331946eba394073ad7` |
| `capabilities/cosmetic/EmoteController` | `c28690cd623ec822687319a8ed7227347c6374db814e5dee687edac96169c3e4` | `d5e8f120aee087a666d6a3117fbbc965e7feb0a3ab22854a0731f7c3891cbcbb` |
| `skin_n_bones/api/animation/AnimationMesh` | `4564eb325b1f2333deee980fb6e022ea921d24f3c107a5184137c5259d9768af` | `ebcbfdec0afe2b8a4bb2907253e1bfab4dda9b080556138927284096d40ea88f` |
| `skin_n_bones/api/animation/model/ActionPlayback` | `93269de83402577eae96f8ca378e01082c6c5d1188805b75645486b700b7f8ff` | `668532c459109570d55b2f51facc0d4b640fd7f1683c2f0261741eaccfc56aac` |
| `skin_n_bones/api/animation/model/Animator` | `256a0c1225e92037e46a553df84d977318ee469b7c6f2251778807b2e06a4a5e` | `675a86c12f7365999113afcf4508a76015bc7eae66654f55963ef312326e880d` |
| `skin_n_bones/api/animation/json/AnimationMeshConfigAdapter` | `31ff04379db0c1502bc803de3cd667b75309ddb30586985f2a917c47ed718673` | `b7ebc2aaca863e5dae846766910e38206af6ff8e937b4fa616f055087e600705` |
| `api/animation/model/AnimatorEmoticonsController` | `f88a7c49a6a9fa4b629c58c5b1a6c64fba62b7130988c9c4ff9d9453d1f105a3` | `85a3b3b01b4b134cb1f559a190aea15e5e6dd0a6124d072344e24fbe08c5104f` |
| `client/EntityModelHandler` | `0375aeebab91655f23201b17b424c902b568f682204cac7477b07d86c58f437f` | `bb334b61b6f7790d12d9d1996ace767b9d88d6457ae064f3a0573986f016b4fd` |
| `skin_n_bones/api/bobj/BOBJLoader` | `5aaf9c261fb1a31ad73af0c889dce829a24da5d8e622797f92ebb60b1d498e47` | `3793262f49bc00f3eef39048edc857d2e99294fdd45f410d6c543fb3ac6e1874` |
| `skin_n_bones/api/bobj/BOBJChannel` | `92252b41f3d9f1611d0af0ba9a9f9cf52b8a2ecd74f89dabfaad23a54bfc9d7a` | `57dbfeb00b26b0b1d11afc1d080117d5a7fae4175432d05bace0954d0171d232` |
| `skin_n_bones/api/animation/model/AnimatorController` | `92f95329777695f604fb8488db69a5f5312f61dbc3c90cd56bd3900799b13cd2` | `d3a39b5ee156bfcfa01b3f7e61e21db59de7be292136c7abce363b7963d038fd` |

This handoff leaves Java, assets, native code and prior receipts frozen. No additional runtime validation or implementation is implied by the source/resource audit.
