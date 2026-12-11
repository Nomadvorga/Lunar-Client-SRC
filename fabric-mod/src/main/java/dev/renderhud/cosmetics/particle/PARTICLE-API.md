# Recovered particle API

`dev.renderhud.cosmetics.particle` decodes the 79 imported Bedrock particle schemes and runs their recovered emitter/particle math without Minecraft objects, threads, clocks, texture loading, or global randomness. Production dependencies are the JDK and the existing Gson dependency. All state belongs to the caller's `ParticleRuntime`; schemes and published snapshots can be retained independently.

**5596 Small Particles and 5594 Flame Hands have no attached Bedrock particle scheme.** Their imported Gecko definitions, models, and animations describe geometry/animated texture effects. Small Particles contains animation bones named `particle18`, etc.; these are geometry bones. The standalone attachment check examines effect declaration keys and scheme resource references, and does not mistake bone names for emitters. These 79 schemes are a separate catalog capability. This API adds no entitlement, ownership, resource-selection, or Locker eligibility behavior.

## Source authority

Authority is `lunar-original.jar` and its decompiled `com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI` package. There are 106 recovered source classes. The reproducible `inspect-source.cjs` writes their full-name mapping, shortened review sources, and imported corpus to `fabric-mod/build/particle-source`. Shortened names are review aids, not an alternate executable authority.

Relevant mapping aliases:

| Alias | Original responsibility |
| --- | --- |
| `Source1`, `Source93` | Native registry and scheme JSON adapter |
| `Source94`, `Source55` | Scheme setup/component ordering and curves |
| `Source96`, `Source97` | Base emitter, particle construction and tick integration |
| `Source5` | Native render and post-tick lifecycle |
| `Source61`, `Source62`, `Source63` | Billboard size/UV, tint adapter, colors/gradients |
| `Source86`, `Source91` | Shape defaults and direction math |
| `Source103`, `Source12`, `Source45` | Particle Molang dialect/parser/operators |
| `minecraft_*`, `blockbuster_*` | Corresponding registered components |

The existing Gecko `cosmetics/model/MolangExpression` is unchanged. Particle Molang requires assignments, mutable emitter variables, random functions, and the original parser's unusual comparison precedence. Reusing the Gecko evaluator would change those semantics, so `ParticleExpression` implements this independently in the particle namespace.

## Integration

```java
ParticleScheme scheme;
try (Reader json = /* reader for the exact catalog particle-scheme asset */) {
    scheme = ParticleScheme.decode(json);
}

// These objects contain only values supplied by the native owner.
ParticleRuntime.Owner owner = new ParticleRuntime.Owner(
    position, previousPosition, rotationMatrix, emitterScale,
    suppliedVariables, ParticleRuntime.Environment.NO_WORLD);
ParticleRandom random = /* owner-controlled float/double/seeded draw source */;
ParticleRuntime runtime = new ParticleRuntime(scheme, random, owner);

// At each actual original 20 Hz owner tick:
runtime.owner(currentOwner);
runtime.tick();
runtime.postPhase(exactNativeTimerPartialTick);

// At each native render:
ParticleRuntime.View view = new ParticleRuntime.View(
    partialTick, cameraPosition, cameraY, cameraX, entityScale,
    engineOrientation, sortBackToFront, modernTextures, packedLightProvider);
ParticleRuntime.Frame frame = runtime.frame(view);
// Consume frame.quads() in the given order with the original native billboard matrix path.
runtime.postPhase(view.partialTick());
```

`NO_WORLD` means the original emitter has a null world. It is an explicit context choice, including for offline previews. All 79 imported schemes now support `WORLD` with a caller-supplied `WorldQuery`; 64 need no query and 15 require it. `scheme.requiresWorldQuery()` reports this requirement independently of `scheme.unsupported()`. `scheme.portable()` indicates that the implementation has no unrecovered component behavior; all 79 satisfy this. All 79 still run in `NO_WORLD` with the original early return before collision expression evaluation.

`Owner.position`, `previousPosition`, and `rotation` are the exact emitter values for this phase. The matrix is a row-major float `ParticleMath.Matrix`; do not substitute a camera matrix. Owner transform initialization/relocation and interpolation are native lifecycle responsibilities. `Owner.variables` supplies numeric overrides consumed after the original emitter initialization expressions, when that component exists; those values are not injected ahead of unrelated callbacks. The port does not invent query aliases or player contexts. Missing particle variables begin at zero as in the original parser. Caller overrides must use the full names appearing in the source.

`owner(...)` currently validates and replaces metadata; it does not implement the original first-attachment relocation or emitter-age history capture. The source contract, proposed additive operation, deferred implementation map, and verification gaps are documented in [PARTICLE-ATTACHMENT-HANDOFF.md](/D:/projects/Lunar-client-crack/docs/cosmetics/PARTICLE-ATTACHMENT-HANDOFF.md). That operation remains pending while production/test Java is frozen.

The owner calls exactly one `tick()` for each original 50 ms update; the API does not infer elapsed time or catch up from wall time. Integer ages retain original Java overflow/conversion behavior. `frame()` evaluates render expressions and mutates the original expression context/color/sort order, so it is a phase call, not an observational getter. `postPhase()` implements the steady callback used both after render and after native tick. Keep it separate from `frame()` so the returned batch precedes newly emitted particles, as in the original. Calling additional phases can change random draws, assignments, emission and particle ordering.

`ParticleRandom` supplies `nextFloat()`, `nextDouble()`, and `seededDouble(long)`. The seeded path must return the first `nextDouble()` from `new java.util.Random(seed)`, matching original `math.random(..., seed)`; the caller controls its implementation. Unseeded draws retain original float versus double distinctions and evaluation ordering. Constructor setup consumes eight floats (four emitter field initializers, then four from the scheme setter's `stop()`). Every particle consumes four random variables followed by three float draws for its initial normalized direction, before shape/expression draws. `stop()` redraws four emitter floats only when previously playing. The runtime creates no random source itself.

`start()`/`stop()` control playing state as in the original; `stop()` alone does not remove particles. `retire()` prevents new emission and lets existing particles finish. `reset(boolean retire)` clears particles. `finished()` matches `!running && particles.isEmpty()`. `states()` and `variables()` return detached read-only observations; `Frame`, `Quad`, `Vertex`, and their lists are immutable snapshots. A runtime is called sequentially by its owner; it is not synchronized.

## Native world query handoff

The six-argument `Owner` constructor remains available and defaults `worldQuery` to null. Native world execution adds one argument:

```java
WorldQuery query = /* native adapter bound to the emitter world and collision entity */;
ParticleRuntime.Owner worldOwner = new ParticleRuntime.Owner(
    position, previousPosition, rotationMatrix, emitterScale,
    suppliedVariables, ParticleRuntime.Environment.WORLD, query);
runtime.owner(worldOwner);
// Continue the same tick(), postPhase(), frame(), postPhase() sequence above.
```

`WorldQuery` contains four synchronous operations:

| Operation | Required native answer |
| --- | --- |
| `worldIdentity()` | The emitter world's stable, non-null reference identity |
| `currentWorldIdentity()` | The current client world reference identity, or null |
| `isBlockLoaded(BlockPos)` | Exact original `bridge$isBlockLoaded` result for the floored destination |
| `collisionBoxes(Aabb)` | Complete ordered `bridge$getCollisionBoxes(collisionEntity, sweptBounds)` result, copied to immutable `Aabb` values |

The query adapter captures the emitter's original collision entity (`Source96.RICIOCCIHHCOCCHHIOIHICHOIORIOC`) and native world. Preserve the native entity filters, shape decomposition, world borders, version-specific region/chunk handling, and box encounter order. In the recovered modern bridge, loaded-state means destination Y is inside native build height and `chunkSource.hasChunk(x >> 4, z >> 4)` is true. Collision collection uses native `getCollisions` and flattens each shape's `toAabbs()` in encounter order. Do not substitute block-only geometry or load/generate chunks. The component has no separate whole-sweep area-loaded check; adding one changes its behavior. Adjacent-region handling belongs to the exact native collection call.

Use the same identity object for the same world across calls. Equality is Java reference `==`, with no dimension-ID or `.equals()` substitution. **Original bytecode returns when emitter world and current client world are the same object.** A different world or null current world proceeds to the loaded-state gate. This counterintuitive condition is preserved, including during world changes. Native code must pass actual identities, without flipping the predicate to make collisions run in the current world.

The portable callback runs at priority 50, after motion components and before kill-plane handling:

1. Return immediately for `NO_WORLD`, then for a manual/parametric particle; otherwise evaluate `enabled` with the original epsilon-zero comparison.
2. Transform previous/current positions through the original local-position/local-rotation accessor. Compute displacement; mark movement over 10 blocks on **any** axis. Floor the destination using `(int)Math.floor`, including negative coordinates.
3. Compare world identities. If different, return for over-limit movement or an unloaded destination, in that short-circuit order.
4. Build the previous-position radius box and expand directionally by the displacement. Request one ordered list, copy it, and traverse that same list for Y, then X, then Z, offsetting the moving bounds after each axis. Strict overlap tests preserve touching-face, zero-motion, and embedded-box behavior.
5. When any axis was clipped, `expire_on_contact` marks the particle dead and returns before bounce, position correction or drag. Otherwise detach local position on contact, retaining its previous world position; reconstruct the resolved center from box minima plus the float radius; nudge each clipped axis by one additional signed radius; multiply its stored float movement factor by negative restitution; accumulate float collision drag once per contact callback.

Subsequent integration applies total dynamic-plus-contact drag to the stored velocity, then applies the accumulated per-axis bounce factors to displacement before any particle matrix transform. Restitution does not overwrite the velocity vector. Contact drag persists and accumulates; there is no invented contact timer or epsilon push-out. `expire_on_contact` is immediate death at the existing removal phase, not a new lifetime duration. Literal radius, restitution and drag use `JsonElement.getAsFloat()` as in the original decoder.

Collision `enabled` uses numeric Molang (`0`/`1` or an expression). JSON boolean values are rejected, matching the original numeric expression adapter; `expire_on_contact` is a JSON boolean. A variable named `false` in a string expression remains a variable, rather than a special disabled literal.

`Aabb` is immutable six-double metadata, normalizes endpoint order like the native box constructor, and implements source-derived directional expansion, translation and strict axis clipping. There is no box-count cap or coordinate/radius cap. The original per-axis 10-block movement gate bounds each query's sweep relative to its particle radius; zero displacement still makes the original query. Only finite bounds are accepted: nonfinite native bounds or arithmetic overflow throw explicitly. These malformed-input cases are outside the recovered finite query contract.

Missing queries for active/possibly active `WORLD` collision reject both construction and `owner(...)` transitions. Native errors and unavailable geometry propagate; they never become an empty collision list. An empty result is valid only when it is the actual native answer. `NO_WORLD` does not consult a supplied query, so its semantics and random/expression phases are unchanged. Runtime calls and adapter data must remain stable for each synchronous callback; the native owner controls world replacement between phases.

## Native billboard handoff

Each `Frame` carries the resolved texture identifier, recovered material (`OPAQUE`, `ALPHA`, or `BLEND`), and quads in original particle order. Texture identifiers retain the original default and modern/legacy block/item substitutions. Native code resolves catalog texture data and render state.

Each quad carries:

- Interpolated/scaled world center; the caller already has `View.camera`.
- Four local float-derived corners in original winding and normalized UVs.
- Explicit Y/X rotation flags and camera angles selected by facing mode, interpolated particle Z rotation, and entity scale.
- RGBA floats and caller-provided packed light, with the original full-bright flag.
- Stable runtime-local particle ID for correlation.

Native assembly follows the original `Matrix4f` sequence: identity, multiply `rotY(cameraY / 180f * (float)Math.PI)` when `rotateY`, multiply `rotX(cameraX / 180f * (float)Math.PI)` when `rotateX`, multiply `rotZ(rotation / 180f * (float)Math.PI)`, set translation to float `(worldCenter - camera)`, then `setScale(entityScale)`, and transform each corner. Use the explicit flags to skip unneeded camera matrix multiplications. Emitter `scale_billboard` has already affected the corners; do not apply it again. Native matrix assembly, GPU submission, depth/blend policy, atlas/texture animation, and screenshot fidelity are outside this portable check. The light callback receives the original emitter full-bright flag; the native provider also applies its world-null and GUI full-bright cases.

`View.cameraY`/`cameraX` are the original emitter angles, normally `180 - playerViewY` and `180 - playerViewX`, in degrees. `engineOrientation` is the original renderer's orientation flag. The original width flips when this flag differs from LOOKAT mode; the port does not infer it from perspective. The original native Minecraft billboard path uses the provided angles for LOOKAT as well as ROTATE; it does not compute a replacement look-at basis. Direction facing modes retain the source's absence of camera rotations. Sorting is descending distance from the particle's original world-position accessor, and deliberately ignores billboard scale, as in the source.

## Imported component support

Counts refer to the 79 frozen imported schemes, not automatically selectable cosmetics.

| Declaration | Count | Portable behavior |
| --- | ---: | --- |
| `minecraft:particle_appearance_billboard` | 79 | Recovered size, facing flag, UV/flipbook, immutable native corners |
| `minecraft:particle_lifetime_expression` | 79 | Recovered max lifetime/expiration priority and tick expiry |
| `minecraft:particle_initial_speed` | 78 | Scalar and vector; missing component inserted with speed 1 |
| `minecraft:particle_motion_dynamic` | 68 | Original accumulated acceleration, drag and rotation math |
| `minecraft:emitter_rate_steady` | 64 | Original post-phase rate/cap/requested-count behavior |
| `minecraft:emitter_lifetime_looping` | 48 | Original active/sleep comparison and stop/start ordering |
| `minecraft:particle_appearance_tinting` | 48 | RGBA expressions, hex parsing, gradient stop interpolation |
| `minecraft:emitter_rate_instant` | 15 | Original update-phase emission at age approximately zero |
| `minecraft:emitter_lifetime_once` | 5 | Original seconds-versus-integer-ticks comparison |
| `minecraft:emitter_lifetime_expression` | 24 | Activation followed by expiration |
| `minecraft:emitter_initialization` | 12 | Creation/per-update assignments and owner overrides |
| `minecraft:emitter_local_space` | 32 | Position, rotation, direction; recovered scale/acceleration/gravity/linear inheritance |
| `minecraft:emitter_shape_point` | 45 | Float offsets and original conditional explicit direction |
| `minecraft:emitter_shape_disc` | 25 | Original normal-derived normalized quaternion and draw order |
| `minecraft:emitter_shape_sphere` | 5 | Original cube-sampled normalized direction and radius draw |
| `minecraft:emitter_shape_box` | 4 | Original interior/surface face sampling and direction |
| `minecraft:particle_initial_spin` | 53 | Original initial rotation and rate divided by 20 |
| `minecraft:particle_motion_parametric` | 12 | Original origin/matrix/manual motion and callback order |
| `minecraft:particle_motion_collision` | 19 | Four literal-disabled; 15 support `WORLD` through `WorldQuery`; original gates, bounds, Y/X/Z resolution, bounce, drag and contact expiry |
| `minecraft:particle_kill_plane` | 1 | Original strict sign crossing and local position behavior |
| `blockbuster:particle_collision_appearance` | 57 | All disabled; retained, no collision rendering |
| `blockbuster:particle_collision_tinting` | 56 | All disabled; retained, no collision tint changes |
| `blockbuster:particle_morph` | 44 | Unregistered by original parser; retained and ignored |
| `blockbuster:particle_appearance_tinting` | 1 | Unregistered by original parser; retained and ignored |

`minecraft:particle_appearance_lighting` is also recovered (sets emitter full-bright false). The imported corpus does not require entity-AABB spawn shapes or nonzero angular velocity inheritance. Those remain unrecovered and produce blocking diagnostics; immutable collision `Aabb` support does not implement entity-bounds spawning. Enabled Blockbuster renderers also remain unrecovered. Explicitly disabled collision remains supported with either environment and requires no query. Unknown declarations are retained and reported by `ignoredComponents()` and skipped, matching registry behavior; they do not imply recovered behavior.

The decoder is validated for the imported 1.10 format and the tested synthetic cases, not as a universal Bedrock implementation. Invalid curves missing input/range produce diagnostics instead of inventing evaluation defaults. JSON is defensively copied and preserved by `source()`; this is not a serializer that normalizes the imported assets.

## Preserved arithmetic and ordering

- Ages use `(double)((float)ageTicks + partialTick) / 20.0`; lifetime seconds become `(int)(seconds * 20.0)`.
- Emitter update: emitter variables/curves, sorted emitter callbacks, emitter variables/curves again, particle integration, particle variables/curves and sorted particle callbacks, then increment emitter age.
- Particle integration uses previous stored acceleration first. Dynamic callbacks add new acceleration afterward. Stored acceleration is scaled by `0.05f`, retained and accumulated; it is not replaced by a conventional physics integrator.
- Vector initial speed evaluates `(x, y, y)`, evaluating element 1 twice. This source bug is confirmed in original bytecode and retained.
- Once lifetime compares age in seconds against the integer tick lifetime. Looping may stop and restart within the same callback; sleep time is compared to current age, not added to active time.
- Steady count is `ceil(ageSeconds * rate - alreadyRequested)`. Requested count increases even when max-particle caps prevent emission. Rate sees the prior expression context before the callback refreshes emitter variables.
- Billboard size evaluates to float, then multiplies by `2.25f`. Flipbook frame clamping uses `>` rather than `>=`, including at max frame; looping uses Java `%`.
- Curves use original `HashMap` iteration, input/range division, negative folding `-(1+d)`, clamping, linear or Catmull-Rom interpolation and endpoint rules.
- Particle Molang comparisons/logical operators bind more tightly than arithmetic. Binary logical nodes evaluate both operands; ternary selects one branch. Division by zero substitutes divisor 1. Equality uses absolute epsilon `1e-5`. Assignment/temporary state persists in emitter context, and statement evaluation continues after a `return` expression.
- Numeric JSON strings use `Float.parseFloat` before expression parsing; JSON numbers use double. Hex tint retains original signed `Integer.parseInt` behavior and its unnormalized 8-digit alpha quirk.

## Reproducible verification

Run from the workspace with no Gradle or game process:

```powershell
node fabric-mod/src/test/java/dev/renderhud/cosmetics/particle/inspect-source.cjs
& 'fabric-mod/src/test/java/dev/renderhud/cosmetics/particle/run-checks.ps1' -Oracle
```

`ParticleCheck` compiles only this production namespace and its standalone tests. It decodes all 79 exact catalog resources, samples deterministic tick/render phases in both `NO_WORLD` and `WORLD` with duplicate owner RNG streams, checks immutable retained snapshots and missing-query rejection, and verifies both actual cosmetic attachment sets. `fabric-mod/build/particle-check/result.json` contains every scheme's asset ID, identifier, query requirement, environment support, limitations, query count and sampled vertex count. World answers in standalone tests are explicit finite box fixtures, not a production fallback or actual game-world capture.

`OriginalParticleOracleCheck` loads original classes from `lunar-original.jar` in an isolated loader. It replaces `ThreadLocalRandom`/`Math.random` plumbing with controlled caller draws, removes native renderer static initialization, makes three base classes instantiable, and erases unused game-bridge linkage. Original parser, curve, tint, UV, component callbacks, emitter update/spawn and particle integration bytecode execute unchanged. The oracle compares expression results/assignments, particle positions/velocity/acceleration/rotation/lifetimes, emitter state/counts, curves, tint channels, billboard dimensions and normalized UVs bit for bit. It includes all schemes, synthetic point/disc/sphere/box surface/interior cases, vector speed, and once lifetime.

The collision oracle additionally executes the actual original collision component bytecode, the original mutable-position floor method, and the actual modern bridge's three axis-clipping methods. It redirects only native linkage to `CollisionOracleBridge` test objects. AABB constructor/expand/offset plumbing implements the documented native operations in test code; world identity/loading/geometry are supplied fixtures. Those native operations are not represented as executing a real Minecraft world. Original axis methods are extracted from the available `modern-0.1.0-SNAPSHOT-all-nomappings.jar`, with class identity and bytecode SHA-256 recorded in `oracle.json`. The runner accepts `-ModernJar <path>`; its default is the existing local offline multiver module. No module is downloaded or installed.

Collision comparisons include zero and signed-zero offsets, strict touching/embedded bounds, negative coordinates, exactly-10 and over-10 movement, unloaded/build-height/chunk answers, same/different/null world identity, world switches, local-space detachment, Y/X/Z order, restitution factors including zero and negative values, accumulated contact drag, and contact expiry. All 79 schemes run against original bytecode with loaded, unloaded, identical-world, world-switch and missing-negative-chunk fixtures. Additional emitters exercise repeated bounce/drag and contact expiry over multiple ticks. `fabric-mod/build/particle-check/oracle.json` records the result. Use `-OracleOnly` to rerun this comparison without the deterministic corpus simulation.

These checks establish portable decode, collision component arithmetic and tested phase behavior. Actual native world acquisition, entity filtering, shape enumeration/region policy, GPU rendering and in-game attachments require the native adapter and game validation. These boundaries are delegated explicitly; the portable runtime does not approximate them. Entity-AABB spawning, nonzero angular inheritance and enabled Blockbuster renderers remain unsupported. Assets, frozen UI, model/cloth/shared/render code and Gradle configuration are unchanged by this implementation.

Verified result: **2,228,661 corpus assertions**, all **79** schemes decoded and exercised in both environments, **735,979** quads sampled in each environment, and **209,844** world collision-box queries. The original-bytecode oracle passed **209,887,243 assertions**, including **216,000** direct axis-clipping comparisons, **1,400** collision cases, **405** world runtime scenarios (79 imported plus two contact emitters across five world-query modes), and the existing **176** runtime scenarios / **3,089** expression cases. The direct collision cases include **278** bounce contacts, **47** contact expirations and a complete ordered **5,003**-box response with the colliders at the end. The result JSON files provide per-scheme evidence and the executed authority's class identity/hash.
