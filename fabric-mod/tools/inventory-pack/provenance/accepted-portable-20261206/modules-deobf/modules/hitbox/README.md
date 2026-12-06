# Hitbox

[Hitbox.java](src/main/java/dev/lunarmodules/modules/hitbox/Hitbox.java) ports the complete bundled `Hitbox` owner: settings, ordered entity predicates, exact distance arithmetic, debug-state synchronization, enable/disable callbacks and hidden Mob config. Java 17; standard JDK plus shared `HudColor`. ID `HITBOX`, constructor enablement default **false**.

**Actual native hitbox rendering is unavailable in the supplied binary.** `renderNativeHitbox()` explicitly throws with the missing path. This module does not claim recovered AABB/eye-box/look-vector geometry or produce a generic substitute cube.

## Evidence and absent render consumer

Authoritative inventory owner is `com/moonsworth/lunar/client/p_62/p_09/p_54/Hitbox`; its three-class source unit remains **VERIFIED**, as recorded by the original ledger. [provenance.txt](evidence/provenance.txt) contains the exact inventory row, original obfuscated class owners, source/class hashes and ledger/JAR hashes. Research source: `D:/Lunar-Client-SRC-deobf-work-20261202/src/vineflower` (historical path only).

| Original method/helper | Portable implementation | Evidence |
| --- | --- | --- |
| Constructor, `m_14855` | All setting keys/defaults and UI list order | [source](reference/source/Hitbox.java), [original javap](evidence/Hitbox.javap.txt) |
| `m_16887`, `m_16886`, `m_16888` | Ordered classifier, static type registry, hidden Mob | Same, [mapping](evidence/mapping.tiny) |
| `C_03219.m_16904` | Null/show guards and inclusive integer distance | [inner-class javap](evidence/Hitbox$C_03219.javap.txt) (`isub`, `imul`, `iadd`, integer compare) |
| `C_03220` | Exact stipple factors, masks and IDs | [enum javap](evidence/Hitbox$C_03220.javap.txt) |
| `m_14963`, constructor's global C_04508 callback | Native debug flag writes and two-way setting reconciliation | [owner javap](evidence/Hitbox.javap.txt) |
| `C_02697.m_09785` | Numeric clamp, line-width precision 0 | [source](reference/source/C_02697.java), [javap](evidence/C_02697.javap.txt) |
| `C_00401` | External dispatcher boundary | [source interface](reference/source/C_00401.java), [javap](evidence/C_00401.javap.txt) |

The static [consumers.tsv](evidence/consumers.tsv) census parses **all 17,432 original JAR classfiles**, including method references targeted by method handles. There are **no bundled call references** to classifier `m_16887`, hidden-config `m_16888`, `C_03219.m_16904/m_16905/m_16906/m_16907` or `getHitboxLinePattern`, and **no concrete/direct implementing class** for dispatcher `C_00401`. Internal construction/options are present. The only bundled native debug flag calls are `bridge$showDebugBoundingBox()` and `bridge$setDebugBoundingBox(boolean)` in this owner. The actual version-injected renderer that consumes these settings is outside this JAR. A concrete native class owner cannot honestly be named from the available artifact.

[SHA256SUMS](evidence/SHA256SUMS) makes local source, javap, mapping and provenance evidence independently checkable. Tests read these local copies, not the original binary/research tree. Reference source is not compiled or executed.

## Settings, classification and math

| Exact key/pattern | Default | Bounds/meaning |
| --- | --- | --- |
| `hitboxLinePattern` | `SOLID` | `SOLID(1,65535)`, `DASHED(3,65280)`, `DOTTED(1,43690)` |
| `maxDistanceToggle` | `false` | Enables distance filter |
| `maxDistance` | `64` | Integer `[1,128]` |
| `hitbox<Type>LineWidth` | `1.0f` | Float `[1,5]`, precision **0** (no rounding) |
| `hitbox<Type>LineColor` | `0xffffffff` | Full shared color effect/provider, never pre-quantized by a guessed renderer |
| `hitbox<Type>LookVector` | `false` | Native-render consumer absent |
| `hitbox<Type>Show` | `true` | Config visibility |

Ordered `<Type>` values: **Player, Item, ExpOrb, ItemFrame, Firework, WitherSkull, Snowball, Fireball, Arrow, Projectile, Monster, Passive, Other**. Traits are separate native facts, so overlapping predicates remain possible and the **first** matching type wins. Player is exactly `instanceof C_00777`; Passive is `instanceof C_00783 || instanceof C_00799`. The five projectile-like bridge predicates and Monster preserve their own native methods. Other always matches. Null classification rejects null, consistent with the original native method-reference predicate; `Config.shouldRender` separately rejects null player/entity.

Hidden **Mob** has identical defaults and type registry membership, but is absent from the classification/UI list. Original `C_03219.f_09299` is static: the latest module construction wins for `config(type)` lookup. This unusual cross-instance behavior is retained and tested, not silently replaced with per-instance lookup. `configs()` and `mobConfig()` still refer to that module's own objects.

`shouldRender` checks player/entity availability, then `show`, then optional distance. Deltas use **native block X/Y/Z**, not interpolated or camera-relative coordinates. The exact expression is `dx*dx + dy*dy + dz*dz <= max*max` in **Java int** arithmetic and left-to-right operand order. Equality passes; overflow remains overflow. No same-team, invisible, spectator, alive, self, frustum, replay or dimension filter is invented. The native renderer may add other conditions, but those are not recoverable here.

Numeric option setters preserve source bounds and `Float.compare` behavior, including NaN clamping to max. Direct public-field assignment is reserved for already resolved source/replay state; use setters for normal config changes. Pattern IDs use `Locale.ROOT`, e.g. `hitbox.solid`.

## Lifecycle and integration

`setEnabled(value,dispatcher)` models `m_14963` and writes the native debug flag for both transitions. `synchronizeFromDispatcher` is the owner's **global** `C_04508` listener, including while disabled: compare effective module enablement against native `showDebugBoundingBox`, then request the corresponding stored enablement setting change only when they differ. The caller resolves overrides and dispatches lifecycle callbacks; a setting request does not itself invent effective enablement.

There is no module-specific reset/load/save or resource owner. Persist exact setting keys through the coordinator's shared option/config framework. Preserve config objects and static-registry semantics, and do not reset settings when enabling/disabling. Shared replay support defaults true in [C_04277](reference/source/C_04277.java); effective replay settings/event cadence belong to that shared framework. There are no module-specific preview or replay render passes to reconstruct from this owner.

The required missing path is the **version-injected debug-bounding-box renderer behind C_00401**, consuming config width/color/look-vector and stipple masks. Its AABB origin/interpolation, twelve-edge ordering (if any), eye-plane size, look length, matrix origin, stipple implementation, depth/blend/cull passes and cleanup are unknown. None are guessed. Request those version implementation classfiles/sources from the coordinator before enabling an actual renderer. No originals/client/natives were executed and there is no pixel-parity claim.

Optional feature icons and exact SHA-256 are listed in [RESOURCE-REQUEST.txt](evidence/RESOURCE-REQUEST.txt). No runtime geometry asset or shared compilation change is required.

## Verification

[HitboxTest](src/test/java/dev/lunarmodules/modules/hitbox/HitboxTest.java) exercises all settings and categories, overlapping precedence, hidden/static registry state, null/show branches, radius equality and overflow, numeric bounds, exact stipple masks, locale-independent IDs, all debug-flag synchronization branches, persistent settings and explicit unsupported rendering. It also verifies the durable evidence hashes and absence of bundled render consumers.

Build with the selected-three command in [Chunk Borders README](../chunk-borders/README.md#verification), using the mandated private output root `modules/chunk-borders/build/verification`. Tests run from this module's working directory and from extracted source. [VERIFICATION.txt](evidence/VERIFICATION.txt) is the durable receipt; generated artifacts are excluded from the source archive.
