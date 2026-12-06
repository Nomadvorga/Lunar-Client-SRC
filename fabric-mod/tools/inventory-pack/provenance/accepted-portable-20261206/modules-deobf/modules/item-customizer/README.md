# Item Customizer

Java 17 implementation of `com/moonsworth/lunar/client/p_62/p_09/p_12/ItemCustomizer`
(`ITEM_CUSTOMIZER`) and its ordered children `CUSTOM_HELD_ITEMS`,
`HELD_ITEM_ANIMATIONS`, `CUSTOM_DROPPED_ITEMS`. The inventory owner remains
historically `VERIFIED`; helper `MISMATCH` records remain unchanged in
`evidence/provenance.txt`. Compilation does not promote the original sources.
Original binary SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

## Recovered behavior

`ItemCustomizer` ports root `m_15407..13`, held child
`p_10/CustomHeldItems.m_15381..92`, per-item/hand config `C_03073` / `C_03074`,
`HeldItemAnimations.m_15373..78`, and `CustomDroppedItems.m_15414..17`.
Root and children default disabled; reserved held `global`/`emptyArms` configs
default enabled, with right hand enabled, left disabled, split hands disabled,
unit scale and zero offsets/rotations. Option ranges/codecs, reset/load/save,
selection callbacks, settings refresh/save/attention and one-tick dropped rebuild
publication are implemented through explicit integration services.

The display-name-keyed cache retains five-minute access expiry, negative entries,
first registry match and collisions between items with equal display names.
`ItemRegistry` ports `C_02071` construction and `C_03052..55` predicates over
native item identities/default stacks/potion IDs. `RegistryTables` preserves all
320 literal legacy item mappings and original potion data, including the trailing
space in legacy splash IDs. The two original version predicates remain typed
boolean inputs; their release meanings are not guessed.

Held selection uses version `>=5` for split hands/equipment selection, while
transform-axis translation/rotation paths use `>5`. Phase ordering, third-person
axis remapping, first-person X correction, scale and empty-arm event payloads
are preserved. `AttachmentTransforms` ports the Item Customizer branch of
`C_01874.m_08427` and `C_00719.m_02064..66`, including native equipment slot
selection, local-player/first-person gates, mirrored left-hand Euler rotations,
quaternion construction and translate/rotate/scale order. It also ports the
animation-dependent drink motion in `C_03150.m_16102`; surrounding OneSeven hooks
remain coordinator-owned.

Dropped selection creates dynamic `<item>Scale` options with default 2 and
bounds 1..5. The original integer rounding multiplier is **2**: values round to
half-unit steps with `Math.round(value * 2) / 2`, including after JSON load.
The two-decimal UI display is a separate operation. Legacy versions `<5` add a
Y translation of 0.15 after entity scaling and on the Item Physics branch. Physics
enablement is an injected snapshot; no dependency on another portable module is
introduced. Animation booleans keep child enable gates; the swing-speed getter
retains the source's independent custom-option gate and reversed 4..0.5 mapping.

## Legacy UHC routing

`ProfileMigrations.profile(root, storedVersion)` implements only the recovered
Item Customizer routes on a profile whose earlier feature/option IDs have already
been normalized by coordinator migrations. Stage indices are inclusive from the
stored version, as proven by `C_02788` and its registry:

* Index 5, `C_02767`: non-null `skullScale` becomes float `playerHeadScale`;
  selected items are rebuilt in original head/ingot/nugget/ore/apple order.
* Index 21, `C_02765.m_12883`: remove object-valued `UHC_OVERLAY`; copy only an
  array-valued `selectedItems` and primitive `*Scale` keys into
  `ITEM_CUSTOMIZER/CUSTOM_DROPPED_ITEMS/options`. Existing destinations are
  replaced as specified; a true legacy flag enables root and child, while false
  leaves existing enablement alone. Missing/malformed options retain source behavior.
* The same index's `m_12880..81` routes `OVERLAY_MOD` held/totem scales into
  held global/totem configs, preserving both-hand strings and enable semantics.
* Index 23, `C_02783`: ItemCustomizer-specific dropped string scales become
  float values before normal option loading (`ProfileMigrations.module`, also
  invoked by `ItemCustomizer.load`). Generic earlier ID migrations are external.

The source's `goldAppleScale` spelling is retained; it is not silently repaired
to the current `goldenAppleScale`. This implements the proven successor route
from the completed UHC investigation. There is no duplicate UHC module, change
to historical `UNMATCHED` status, or inferred Apollo runtime-key remapping.

## Evidence, limitations and verification

`reference/source/`, original disassemblies, `mapping.tiny`, exact `members.tsv`,
`consumers.tsv`, `provenance.txt` and `SHA256SUMS.txt` cover 52 classes from a
static census of 17,432 original classfiles. [NATIVE-BOUNDARIES.md](NATIVE-BOUNDARIES.md)
identifies exact native methods, remaining version hooks and integration ownership.
No native adapter, external Caffeine engine or game registry is bundled; portable
cache lookup policy is recovered locally. No exact bundled Item Customizer feature
texture was found; no UHC image is substituted. Runtime registry, translations,
item models and GPU/native game assets remain required inputs. The resource
request records this distinction.

From this directory, reproduce the selected-three build, extracted source build,
byte comparison and isolated tests:

```powershell
pwsh -File ../waypoints/evidence/VerifyPortable.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

All tests run from module directories with Java 17 and JDK-only classpaths. No
original/research dependency is needed; original/client/native classes are never
executed. Durable [verification](evidence/VERIFICATION.txt),
[receipt](evidence/BUILD-RECEIPT.json), [test output](evidence/TEST-OUTPUT.txt) and
[manifest](evidence/CONTENT-MANIFEST.json) live outside `build/`. Recorded native
commands and deterministic arithmetic establish portable behavior, with no
client runtime or pixel-parity claim.
