# Particle Changer — batch 02

Java 17, JDK-only portable implementation of `PARTICLE_CHANGER`, its blood child,
and every source particle child. Source inventory status remains **VERIFIED**;
this is the research source status, not a claim of native or pixel parity.

## Sources and evidence

- [Inventory owner/status/hash](evidence/inventory-row.csv),
  [ledger extracts](evidence/ledger.extract.tsv),
  [original-to-named mappings](evidence/mapping.tiny.extract.txt).
- [ParticleChanger source](reference/com/moonsworth/lunar/client/p_62/p_09/p_01/ParticleChanger.java.txt):
  `m_14854` child construction; `m_14856/57` copy/enable callbacks;
  `m_14858/59` attack/spawn decisions; `m_14860..63` native getters.
- [C_03021 source](reference/com/moonsworth/lunar/client/p_62/p_09/p_01/C_03021.java.txt):
  `m_14872..82` server restriction, amount, RGBA, scale, position and velocity;
  `m_14883` child ID construction.
- [C_03022 source](reference/com/moonsworth/lunar/client/p_62/p_09/p_01/C_03022.java.txt):
  `m_14887..90` remembered hit, blood tick, just-hurt and sound decisions.
- [C_00727 particle registry](reference/com/moonsworth/lunar/p_23/p_70/p_66/C_00727.java.txt),
  [color/chroma helper](reference/com/moonsworth/lunar/client/p_54/C_02748.java.txt),
  [event lifecycle](reference/com/moonsworth/lunar/client/p_62/p_23/C_04291.java.txt).
- Paired static disassemblies include [owner original](evidence/ParticleChanger.original.javap.txt),
  [owner named](evidence/ParticleChanger.named.javap.txt),
  [child named](evidence/C_03021.named.javap.txt),
  [blood named](evidence/C_03022.named.javap.txt), and anonymous child classes.
  [Class hashes](evidence/original-class-sha256.tsv),
  [reference hashes](evidence/reference-sha256.tsv), and
  [provenance](evidence/provenance.json) identify static inputs.

The original owner is
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CCHCCRIHHCROOCROOIHHOOORCOOHIO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`.
Research input root: `D:/Lunar-Client-SRC-deobf-work-20261202`.
Original JAR SHA-256 is recorded in provenance; reference files are inert `.java.txt`.

## Implemented behavior

[ParticleType](src/main/java/dev/lunarmodules/modules/particlechanger/ParticleType.java)
retains the complete enum order, resource arrays, aliases and source spelling
`SKULK_CHARGE`. BLOOD is always first. Other children exist only if the supplied
native registry contains that type or the explicit `sourceF16008` predicate is
true. Registry ID/name maps use native identities, not invented alias lookups.
CRIT/EFFECT/ENCHANTED_HIT/FIREWORK IDs use CRITICAL/POTION_EFFECT/SHARPNESS/FIREWORK_TRAIL.
The source's default-locale uppercase is captured at child construction; an
explicit locale overload supports deterministic import/testing, including Turkish casing.

[ParticleChanger](src/main/java/dev/lunarmodules/modules/particlechanger/ParticleChanger.java)
retains these settings:

| Scope | Keys | Defaults / range |
| --- | --- | --- |
| Parent | `enabled`, `alwaysEnchantStrikes`, `hideFirstPersonParticles`, `hideBlockBreakParticles`, `hideAllParticles` | all false |
| Each child | `enabled`, `overlayColor`, `hideParticle` | false |
| Each child | `colorMode`, `color` | OVERLAY, white ARGB `ffffffff` |
| Each child | `scale`, `particleMultiplier` | 1, respectively [.25,2] and [.25,10] |
| Blood child | `playerBloodParticles`, `entityBloodParticles`, `selfBloodParticles` | true |
| Blood child | `playBloodSound` | false |
| Each color | `chroma`, `chromaSpeed`, `chromaType` | false, 40 in [1,100], WAVE |

- BLOCK/BUBBLE/BUBBLE_POP modifiers are inactive with a non-null **current server
  record**. This does not disable their hide decision. `Child.isActive` is a
  child-local predicate; direct hook math deliberately adds no parent guard.
- Active amount truncates the multiplier and adds one if `nextFloat() <= fraction`.
  An integral multiplier can therefore produce one extra particle at exactly zero
  random input, including 11 for multiplier 10. Inactive amount returns 1 without RNG.
- RGB is multiplied for OVERLAY and replaced for RECOLOR. Overlay alpha replaces
  alpha rather than multiplying it. Scale is a float product; position adds
  `Random.nextFloat(-.2f,.2f)` and velocity multiplies `nextFloat(.6f,1.3f)` after
  promoting the float to double. Per-channel calls evaluate source chroma separately.
- Parent enchant attacks require a living, visible, alive target, and retain the
  unusual **event itself** not-`C_00767` check as `eventImplementsC00767`. The child
  amount still returns one when that child is disabled. Source target/interface
  identity is an explicit native input, never inferred from an entity name.
- Blood pre-attack caches target identity and hit coordinates. A subscribed tick
  filters rendered entities by visibility, alive/just-hurt/living state, self and
  both applicable player/living options. Living players must pass **both** options.
  The remembered target uses hit coordinates; otherwise Y is `y + height / 2.0`.
  Blood emits once per qualifying entity, without adding an amount/geometry layer.
  The tick clears the cache even without a world or with blood hidden. Disabled
  subscriptions do not synthesize a tick, so normal disable retains the cache.
- Copy-to-all includes blood and copies only selected option values. Copying
  COLOR follows `C_02712.m_12607`: stored ARGB changes while destination chroma
  settings remain. Enable/disable-all does not change the parent.

## Integration and exact limits

Use one persistent owner per runtime and supply the real version registry,
`Entity`/`World`, `Random`, and `Effects`. The parent and blood child are separate
priority-100 subscribers; route both attack methods in native bus order. Parent
enablement gates subscribed methods; blood also requires its own enabled flag.
Apply native server/feature policy before dispatch if the host disables a feature.
`playBloodSound`, child visibility and modifier helpers are direct native getters,
not independent subscribers. No source HUD-preview suppression is added.

[C_00487](reference/com/moonsworth/lunar/p_23/p_45/p_40/C_00487.java.txt)
defines `bridge$emitParticleAtEntity(C_00746,C_00727)` and
`bridge$spawnBloodParticles(C_00165,double,double,double)` but contains no native
implementation. Those are exactly the two required `Effects` payloads. Native
blood mesh, count, motion, sound timing, particle instantiation and mixin call
sites are unavailable here. No substitute blood geometry or sound is invented.
[C_00484](reference/com/moonsworth/lunar/p_23/p_45/p_40/C_00484.java.txt) provides
the particle-type/RGBA bridge used by the spawn event. Modifiers are exposed for
the version hook to call at the original sites; this module does not launch a game.
Missing `Effects` fails when an emission is actually required.

Colors delegate recovered WAVE/SHIFT arithmetic to shared `ChromaColor`.
The supplied nanosecond clock must reproduce `C_04834.m_26247` (including native
replay policy); supplied scaled dimensions preserve the spatial phase. Particle
random is supplied explicitly; no replay seed or wall-clock replacement is invented.

`save/load` use a documented portable `Properties` transport with original keys
and child IDs as prefixes. Colors flatten `hex/chroma/chromaSpeed/chromaType`;
enum IDs are lower-case. This is not the original Gson configuration container or
its legacy migration/UI system. Valid option ranges are enforced; malformed input
is rejected, not silently clamped. Missing keys preserve current settings.
`resetOptions` restores constructor settings/default enablement and retains pending
hit state. `close` is portable final disposal: disable and release remembered entity
references. Do not use `close` as the ordinary source disable callback.

[Resource request](evidence/resource-request.json): no owner-defined bundled
assets. The coordinator supplies actual native particle services. Shared source
changes are not required by these portable classes.

## Verification

[Standalone test](src/test/java/dev/lunarmodules/modules/particlechanger/ParticleChangerTest.java)
checks local source hashes, every enum/alias against the copied source, defaults,
registry/version inclusion, exact random boundaries and RGB/alpha/scale math,
fixed-time WAVE/SHIFT colors, attack exclusions, native emission payloads, blood
cache lifecycle, option copy semantics and configuration round trips. It reads
only module-relative inert evidence, never original binary classes.

From repository root, build exactly the three assigned modules:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('particle-changer','glint-colorizer','damage-tint') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/particle-changer/build/verification"
```

Then run `evidence/verify-portability.ps1 -BuildResult <result.json>` to compile
each module with only shared classes and run its standalone test from both the
module directory and a newly extracted source archive. Outputs remain under this
module's private `build/`. Durable results live in [verification receipt](evidence/verification.json).
Generated build/JAR paths in receipts are historical text paths, not source links.
Only `java.base` and `java.desktop` are required. Tests establish portable state,
arithmetic and payload behavior; native rendering and pixel parity are untested.
