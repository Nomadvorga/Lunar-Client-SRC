# Particle first-attachment and history handoff

This is a source-research contract and an additive API proposal. **The attachment operation is not implemented.** Particle production and test Java remain frozen while root builds and accepts the native candidate. This document adds no native capability or acceptance claim. Per root's current integration handoff, native morph particles remain gated, and the five target products have no morph attachments; this research does not independently recount their assets.

Authority is `lunar-original.jar`. The existing shortened review source [Source5.txt][s5-attach], lines 201–231, contains the attachment method. Its superclass field declarations and lifecycle are in [Source96.txt][s96-fields]. Original obfuscated class identities appear on line 1 of those files. The rules below are source-derived; this task runs no compiler, bytecode extraction, oracle, Gradle, game, or process operation.

## Existing gap and smallest proposed API

The current [ParticleRuntime.owner(Owner)][runtime-owner] validates and replaces immutable caller metadata. It does not relocate existing particles or remember the emitter age of an attachment. [states()][runtime-states] returns detached observations. Editing a snapshot or repeatedly setting owner metadata therefore cannot reproduce the original attachment operation.

Propose one additive method, retaining every existing constructor and the behavior of `owner(Owner)`:

```java
// PROPOSED ONLY; this method does not exist in the frozen Java.
public void attach(Owner value);
```

`value` supplies the new native attachment position/matrix plus the phase's scale, variables, environment, query, shape context, and angular offset. The operation reads the **previously installed owner** before installing this new owner. It computes previous emitter position/matrix using the rules below. `value.previousPosition()` and `value.angularContext().previousRotation()` do not replace managed history on this path. Existing callers using only `owner(...)` retain fully caller-supplied history. These are proposed portable API choices, not an original overload signature.

The source input is `Vector4f`, so each incoming position coordinate must be interpreted as `(double)(float)value.position().axis()`, with narrowing before subtraction or storage. Native code should supply the already computed float attachment coordinates. `w` is unused; there is no homogeneous division, inverse transform, camera subtraction, interpolation, scale application, or orthogonalization inside attachment. The supplied matrix contains nine floats. [Source5, lines 201–231][s5-attach]

Use `attach(value)` in place of `owner(value)` at the actual native attachment callback. Calling `owner(value)` first would discard the old current transform needed for the delta and history capture. Keep one update path per emitter: direct `owner(...)` is the existing manual-history path; `attach(...)` is the proposed managed-history path. Arbitrary switching between them requires a separately specified migration contract and is outside this proposal.

## Field correspondence and initial state

These names distinguish **emitter history** from each particle's own previous position or billboard rotation:

| Meaning | Original field | Portable location / proposed state |
| --- | --- | --- |
| First attachment has happened | `Source5.HIHCCOCHCICIICRICCICCHRHOCORII` | New private boolean `attachmentInitialized`, initially false |
| Age of last attachment | `Source96.HIRRIOHICCHHCIOIHICROOROOOHOIC` | New private int `attachmentAge`, initially **0** |
| Current emitter age | `Source96.CRIORHCCRRCCOOIRICOIHHRRRRHHRH` | Existing `age` / `ageTicks()` |
| Current emitter position | `Source96.OCHCCIOOOROCOIOIOCCRCIHCOORHCR` | Existing `owner.position()` |
| Previous emitter position | `Source96.ORHICCRRHICRHCCHICCIRIOOCRHCIC` | Existing `owner.previousPosition()` |
| Current emitter matrix | `Source96.HHIHHRRRIICOCCRICRCRHOCICRORCO` | Existing `owner.rotation()` |
| Previous emitter matrix | `Source96.IOHHIRIHRROROHIHRCIICICCOIRIOH` | New private retained `previousAttachmentRotation`; expose to existing integration through effective `AngularContext.previousRotation()` when that context exists |
| Angular offset vector | `Source96.ROIIIOOCRRRORCCRRCRIOOIOCOOCHR` | Existing `AngularContext.rotationOffset()`; attachment does not calculate or modify it |
| Particle current position | `Source97.CIRRIORIRRIRHORIHCHCRHIRHIRHRC` | Existing `Particle.position` |
| Particle previous position | `Source97.CICOCHHIOIOCCOIIRRCCICHRRIHRHR` | Existing `Particle.previous` |
| Particle parametric origin | `Source97.RIHHOIIHOCICRIRHORCHIOROHIRIIH` | Existing `Particle.origin` |

Field declarations: [Source5:22][s5-flag], [Source96:18][s96-fields], [Source97:15][s97-fields]; portable counterparts: [Owner/AngularContext][runtime-context], [Particle][runtime-particle]. New field names are proposed implementation choices.

The original first flag is Java's default false, both age ints default to zero, both position vectors start at zero, both emitter matrices start at identity, and the angular offset starts at zero. [Source5:22][s5-flag]; [Source96, lines 18–24][s96-fields]. Thus `attachmentAge = -1` or an initial “always copy history” branch would change the original age-zero case.

For a source-default native emitter, the constructor owner must describe those zero positions/identity matrices before the first attachment. To preserve the existing portable constructor contract, a caller's explicitly supplied initial owner remains the pre-attachment state: keep its current and previous positions and current rotation; initialize retained previous rotation from its existing angular context when provided, otherwise use the source's identity default. Do not derive a previous matrix or the angular offset from positions. This constructor mapping is a proposal; original construction has no `Owner` parameter. [Original defaults][s96-fields]; [existing Owner and AngularContext][runtime-context]

## Exact mutation order

Let `P` and `R` be the old current emitter position and matrix, `Pprev` and `Rprev` their stored histories, `A` the current emitter integer age, and `H` the last attachment age. Let `T` be the incoming float position widened to double, and `M` the incoming matrix. The following describes a valid source call, in its original order:

1. If `attachmentInitialized` is false, set it true **before** reading the input position. Compute `dx = (double)input.x - P.x`, then `dy`, then `dz`. Use ordinary double subtraction and exact comparisons against `0.0`, not an epsilon. [Source5, lines 202–207][s5-attach]
2. If any delta component is unequal to zero, traverse the existing particle list in encounter order. Skip a particle only when **both its stored** local-position and local-rotation flags are true. For every other particle, add the double delta to current X/Y/Z, then previous X/Y/Z, then origin X/Y/Z. The same delta is used throughout. [Source5, lines 208–219][s5-particles]
3. Still on the first call, set `Pprev = T`, even with no particles, zero delta, or every particle skipped. [Source5:221][s5-first-prev]
4. Independently of the first-call branch, if `H != A`, copy **old** `R` into `Rprev`, then copy **old** `P` into `Pprev`. This can overwrite step 3. [Source5, lines 223–225][s5-history]
5. Set `H = A` on every call. [Source5:227][s5-history]
6. Assign current emitter position X/Y/Z from the incoming floats, then assign the incoming current matrix. [Source5, lines 228–231][s5-history]

The zero-delta test guards the whole particle traversal, rather than each axis separately. If any axis differs, the original also adds the zero components on the other axes. Preserve that detail for signed-zero arithmetic. An empty or zero-delta first call still consumes the first-attachment flag; particles emitted later are not relocated by a subsequent call. [Source5, lines 202–221][s5-attach]

Attachment never changes velocities, accelerations, local flags, particle matrices or their captured flag, IDs, particle/emitter ages, lifetimes, requested spawn count, random values, expression variables, playing/running state, or particle order. It neither rotates the existing particle cloud nor reinitializes particles. The method contains only the writes listed above and no RNG/component/phase calls. These are direct consequences of its complete body. [Source5, lines 201–231][s5-attach]

## First call, repeated calls, and age changes

| Entry state | First relocation | Previous emitter position after call | Previous emitter matrix after call |
| --- | --- | --- | --- |
| Fresh source defaults: first call at `A=0`, `H=0` | Apply delta once to eligible particles | Incoming `T` | Existing identity; the incoming matrix is not copied into history |
| First call delayed until `A != H` | Apply delta once to eligible particles | Old `P`; step 4 overwrites the incoming initialization | Old `R` |
| Subsequent call with `A == H` | None | Retain existing `Pprev` | Retain existing `Rprev` |
| Subsequent call with `A != H` | None | Capture old `P` once | Capture old `R` once |

All four cases follow the two independent conditionals in [Source5, lines 202–231][s5-attach] and the [zero/identity field defaults][s96-fields]. There is no special first-matrix initialization to the incoming matrix.

For example, starting at source defaults, attaching `(T0,M0)` at age zero yields current `(T0,M0)`, previous `(T0,I)`. A second attachment `(T1,M1)` at age zero yields current `(T1,M1)`, previous still `(T0,I)`. The first attachment `(T2,M2)` at age one yields previous `(T1,M1)`; further age-one attachments change current values while keeping that history. A delayed first call at age one from defaults instead yields previous `(0,I)`. These are substitutions into the source order above, not new initialization policies.

The gate compares integer age for **inequality**, not elapsed time, frame ID, partial tick, monotonic generation, or `>`; `update()` increments emitter age only after its callbacks/particle update. If several ticks occur with no attachment, the next call captures the last installed current transform once and does not reconstruct missing samples. [Source5:223][s5-history]; [Source96, lines 190–200][s96-update]

Paused or duplicate frames at the same emitter age follow the same-age row, including calls with different positions or rotations. A native game pause and `stop()` are separate concepts: `stop()` changes playing state and redraws emitter randoms, while an actual `update()` still increments age. `start()` resets age to zero only when previously stopped. Attachment itself has no playing/running guard and invokes neither method. [Source96, lines 168–200][s96-start]; [Source5, lines 201–231][s5-attach]

`reset(boolean)` clears particles and optionally retires the emitter, but does not reset the first flag, attachment-age stamp, current/previous transform, or angular offset. `start()`, `stop()`, and scheme setup likewise do not clear attachment history. Restarted ages still use literal `H != A`, even if a repeated integer age occurs after a lifecycle change. A fresh runtime is required for a fresh attachment lifecycle; do not use reset as an attachment reset. [Source5, lines 235–239][s5-reset]; [Source96, lines 63–75][s96-setup]; [Source96, lines 168–187][s96-start]

## Local flags and parametric particles

The component maps JSON `position` and `rotation` to the two particle flags used by the attachment predicate. Both default to false and are copied at particle initialization. [minecraft_emitter_local_space, lines 10–11, 30–35, 94–96][local-flags]

| Particle local position | Particle local rotation | First-attachment action on current / previous / origin | Original world-position treatment |
| --- | --- | --- | --- |
| false | false | Translate all three vectors | Stored position is already world position |
| false | true | Translate all three vectors | Stored position is already world position |
| true | false | Translate all three vectors | Stored position is already world position |
| true | true | Preserve all three vectors exactly | Float-transform local position by current emitter matrix, then add current emitter position |

The table's translation column is the exact AND-skip predicate in [Source5:209][s5-particles]. Its world-position column is [Source97, lines 66–80][s97-world]. Emission uses the same both-local distinction before adding emitter position to particle current position and origin; local-position-only particles additionally transform initial position through their captured particle matrix. [Source96, lines 239–250][s96-spawn]

Attachment does not refresh those particle matrices. During ordinary particle matrix updates, both-local uses identity, local-position-only captures the emitter matrix once, and rotation-only copies the current emitter matrix. Keep that separate from the attachment translation. [Source97, lines 163–172][s97-matrix]

Manual/parametric particles are **not exempt** from first relocation; the attachment body does not inspect the manual flag. Their origin must move too, because each parametric update reconstructs current position from origin plus transformed relative position. Collision can also clear a particle's local-position flag before the first attachment, so test the live particle flags rather than rereading scheme flags. [Source5:209][s5-particles]; [minecraft_particle_motion_parametric, lines 51–68][parametric]; [minecraft_particle_motion_collision, lines 118–120][collision-detach]

## History consumers and phase boundaries

Linear inheritance reads current emitter position narrowed to float, then subtracts the stored previous double position and narrows the result, before multiplying its float coefficient. Angular inheritance reads current and previous emitter matrices and the independently supplied angular offset. Both run only at particle age zero in nonmanual integration. Preserve these consumers' existing arithmetic; only supply history using attachment's rules. [Source97, lines 88–132][s97-integrate]; [current integrate()/inheritAngular()][runtime-integrate]

`Source5` has separate attachment, native render, and native update methods. Native update performs base `update()` and then post callbacks with the native timer partial tick; native render performs its post callbacks after drawing. Attachment calls neither phase. Keep the existing strict portable `tick()`, `frame(View)`, and `postPhase(float)` contract, and invoke attachment only where the native owner actually obtains the attachment transform. The source body alone does not establish the outer caller's attachment-versus-update ordering. [Source5, lines 72–128][s5-render]; [Source5, lines 193–196][s5-tick]; [Source5, lines 201–231][s5-attach]

## Exceptions, null world, and caller ownership

Original attachment reads no world, entity, scheme, or query and has no world-null early return or catch block. It operates with a null world or entity using the same transform rules. Entity/world binding happens separately; a null bound entity selects a null world in that binding method. Null-world collision then returns before evaluating `enabled`. Keep explicit portable `NO_WORLD` behavior; never synthesize an empty production world. [Source5, lines 46–63][s5-binding]; [attachment body][s5-attach]; [minecraft_particle_motion_collision, lines 73–77][collision-null]

Original attachment does not invert matrices, check determinants, clamp coordinates, or check finiteness. A singular but non-null matrix is assigned; the later angular consumer catches only `SingularMatrixException` from its inversions. Other failures propagate. [Source5, lines 201–231][s5-attach]; [Source97, lines 111–132][s97-angular]

Malformed original calls are not transactional: a null input vector on the first call can throw after the first flag has already been set. A null matrix is assigned at the end and can fail when a later history copy or transform dereferences it. A null particle in the live list fails while reading its flags, after any preceding particles have moved. These follow directly from the dereferences and assignment order; there are no guards or rollback. Do not claim malformed-call atomicity as original behavior. [Source5, lines 202–231][s5-attach]

The proposed portable method can retain existing `Owner` non-null requirements and `verify(...)` checks, with validation before any attachment mutation. `WORLD` validation can call `worldIdentity()`; errors propagate. Required shape/angular contexts and active collision queries remain required, and `NO_WORLD` does not consult the query. Fail-before-mutation would be an explicit portable validation boundary, consistent with the current setter, not a reproduction of the source's null-vector partial failure. No extra finite-coordinate policy is proposed here. [Owner constructor][runtime-context]; [verify() and owner()][runtime-verify]

The original copies the old matrix into its separate previous matrix, then **assigns the caller's matrix reference** as current. External mutation of that same matrix object before the next call can therefore change what history subsequently captures. Portable `Matrix` and `Vec3` are immutable values; the proposed API represents samples, not mutable native object aliases. Native must supply an accurate snapshot of the source current matrix before it would be copied. Exact alias-side-effect parity is an identified gap requiring caller evidence, not permission to infer a transpose or previous matrix. [Source5, lines 224–231][s5-history]; [ParticleMath records][math-values]

Attachment does not write the angular offset. Its zero initializer and its use in particle integration are visible in this recovered package, but the external writer/caller lifecycle has not been established here. Native owns that input; no offset formula is proposed. [Source96:23][s96-fields]; [Source97, lines 120–123][s97-angular]

## Owned implementation touchpoints after candidate acceptance

The following is a deferred implementation map, not authorization to change frozen Java:

| Existing location | Required later change |
| --- | --- |
| [Owner/AngularContext and runtime fields][runtime-context], fields at lines 84–88 | Add private first flag, age stamp initialized to zero, and retained previous matrix. Keep existing records and constructor overloads. |
| [ParticleRuntime constructor][runtime-constructor] | Initialize only new attachment bookkeeping from source defaults / explicit initial owner as described above; leave setup draws and initialization phases intact. |
| [owner(Owner) / verify(Owner)][runtime-verify] | Add adjacent `attach(Owner)` method. Reuse validation, retain direct setter semantics, compute from the old owner, then publish one effective Owner preserving supplied non-transform context. If angular context exists, retain its caller offset and install managed previous rotation. Keep previous matrix internally even when angular context is absent. |
| [Particle fields and particle list][runtime-particle] | Mutate existing `position`, `previous`, and `origin` values only for eligible particles on the first attachment. Use double `Vec3.add` arithmetic, preserving per-vector X/Y/Z addition order and the whole-delta guard. |
| [reset/start/stop/retire][runtime-states] | Retain new history fields across these calls; do not introduce resets. |
| [integrate()/inheritAngular()][runtime-integrate] | Confirm reads use the effective Owner's managed position/matrix history; preserve existing numeric ordering. No new history advancement inside integration or tick. |
| [emit()][runtime-emit], [worldPosition()/collision()][runtime-collision], [frame()/quad()][runtime-frame] | Verify relocated live state flows through the existing paths and retained snapshots remain detached. No new collision/render phase or particle-matrix update belongs in attachment. |

No shared, render, model, cloth, asset, native phase, or Gradle change is part of this portable operation.

## Verification gaps and deferred acceptance cases

The existing [oracle constructor][oracle-original] instantiates `Source96`; its moving-owner comparisons write transform fields directly. They **do not execute `Source5`'s attachment method**, so the prior passing corpus/oracle sweep does not establish first-attachment behavior. Source inspection in this handoff does not close that gap.

After candidate acceptance and an explicit release of the Java freeze, extend the owned oracle to execute the original attachment bytecode, either using a suitably isolated `Source5` or transplanting only its attachment method and first flag into a test subclass of the original base emitter. Keep its arithmetic, branches, field writes, and iteration unchanged; document any receiver/linkage remapping. This is a proposed test technique; no such extraction has been performed in this task.

Required comparisons are: first calls at age zero and after delayed ticks; nonzero old double emitter coordinates and float incoming coordinates; exact-zero, signed-zero, and small nonzero deltas; all four local flag combinations including manual particles; current/previous/origin values; zero-particle first calls followed by emission; repeated identical and differing transforms at the same age; paused render calls without ticks; moving/rotating owners across skipped ages; reset without rearming, stop/start age reuse, and retirement. Compare the effective previous emitter matrix and position, particle IDs/ages/order/velocity, expression/spawn state, and unchanged RNG state. Verify failed portable context validation before mutation separately from the source's malformed-null behavior. These cases are derived from the rules above, not claimed as executed tests.

The exact external attachment caller, its world/entity metadata binding order, matrix alias reuse, and angular-offset writes remain native/source-research gaps. No new asset impact count or pixel/game acceptance is claimed. Native morph gating remains until the portable operation and native phase wiring are verified together. Root retains ownership of sequential candidate builds and game acceptance.

[s5-flag]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source5.txt:22
[s5-binding]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source5.txt:46
[s5-render]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source5.txt:72
[s5-tick]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source5.txt:193
[s5-attach]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source5.txt:201
[s5-particles]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source5.txt:208
[s5-first-prev]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source5.txt:221
[s5-history]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source5.txt:223
[s5-reset]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source5.txt:235
[s96-fields]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source96.txt:18
[s96-setup]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source96.txt:63
[s96-start]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source96.txt:168
[s96-update]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source96.txt:190
[s96-spawn]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source96.txt:239
[s97-fields]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source97.txt:15
[s97-world]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source97.txt:66
[s97-integrate]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source97.txt:88
[s97-angular]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source97.txt:111
[s97-matrix]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/Source97.txt:163
[local-flags]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/minecraft_emitter_local_space.txt:94
[parametric]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/minecraft_particle_motion_parametric.txt:51
[collision-null]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/minecraft_particle_motion_collision.txt:73
[collision-detach]: /D:/projects/Lunar-client-crack/fabric-mod/build/particle-source/minecraft_particle_motion_collision.txt:118
[runtime-context]: /D:/projects/Lunar-client-crack/fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/ParticleRuntime.java:19
[runtime-particle]: /D:/projects/Lunar-client-crack/fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/ParticleRuntime.java:61
[runtime-constructor]: /D:/projects/Lunar-client-crack/fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/ParticleRuntime.java:90
[runtime-verify]: /D:/projects/Lunar-client-crack/fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/ParticleRuntime.java:106
[runtime-owner]: /D:/projects/Lunar-client-crack/fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/ParticleRuntime.java:120
[runtime-states]: /D:/projects/Lunar-client-crack/fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/ParticleRuntime.java:127
[runtime-emit]: /D:/projects/Lunar-client-crack/fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/ParticleRuntime.java:176
[runtime-integrate]: /D:/projects/Lunar-client-crack/fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/ParticleRuntime.java:256
[runtime-collision]: /D:/projects/Lunar-client-crack/fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/ParticleRuntime.java:302
[runtime-frame]: /D:/projects/Lunar-client-crack/fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/ParticleRuntime.java:340
[math-values]: /D:/projects/Lunar-client-crack/fabric-mod/src/main/java/dev/renderhud/cosmetics/particle/ParticleMath.java:6
[oracle-original]: /D:/projects/Lunar-client-crack/fabric-mod/src/test/java/dev/renderhud/cosmetics/particle/OriginalParticleOracleCheck.java:95
