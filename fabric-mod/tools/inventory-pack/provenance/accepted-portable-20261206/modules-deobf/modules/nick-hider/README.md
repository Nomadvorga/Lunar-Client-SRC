# Nick Hider

Portable Java 17 implementation of `NICK_HIDER`, in
`dev.lunarmodules.modules.nickhider`. It implements alias policy, legacy styled
text and the used Adventure replacement specialization, local skin decisions,
nickname observations, settings, caches and lifecycle. Native hooks and game
state enter through typed snapshots.

## Authority and evidence

Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_21/NickHider`.
Its exact original owner, constructor offset and original identity/statuses are
retained in [inventory.csv](evidence/inventory.csv).

| Evidence | SHA-256 |
| --- | --- |
| Original JAR | `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` |
| Owner original class entry | `991186d9a51465d13b61837fdd6b3dac72fc001dd1c9e0d441d2aeb9551bf3a0` |
| Owner Vineflower source | `606125609aa78277b6a4446a8496060f81fd9a859c2fbd586b79cd4a6edacb25` |

[authority.json](evidence/authority.json) hashes 43 source files and 69 original
class entries. Evidence includes the complete used Adventure pattern/transform/
renderer/utils closure, original/mapped static disassembly, mappings and
[method-index.tsv](evidence/method-index.tsv), which pairs exact method symbols,
JVM descriptors and 1-based disassembly lines. Captured original code is never
compiled or executed by the portable verification.

Owner status remains `VERIFIED / UNIQUE_CANDIDATE / vineflower`; inventory
port/visual status remains `NOT_ASSESSED / NOT_CHECKED`. The closure still contains
original `COMPILE_ERROR` units (`ComponentPattern`, `ComponentTransform`,
`ComponentTransformer`, `WrappedTransformable`) and `MISMATCH` units
(`ComponentTransformRenderer`, `PatternTransformation`, `TransformationFunctor`,
`C_02712`, `C_03139`). Exact reasons and unmodified ledger rows are in
[ledger-exceptions.json](evidence/ledger-exceptions.json). The portable build does
not promote any research-source status.

## Implemented behavior and method closure

| Original methods | Portable implementation |
| --- | --- |
| `NickHider.<init>`, `m_14855`, `m_14963`, `m_15901/2`, `m_15908/9`, `m_15914/15` | Defaults, validators/callbacks, immutable alias snapshots, quoted case-insensitive patterns, suffix/counter policy |
| `NickHider.m_15903/4`, `m_15916` through `m_15926`, `clean`, `load`, `m_09395` | Observation/replacement, local lobby filter, resets, native invalidation, persistence/event ordering |
| `NickHider.m_15910/11/12/13/27`; `C_03141.m_15971` through `m_15977` | Skin/model hooks, lobby-tab predicate, chat/book/sign nickname detection |
| `C_03137.m_15961`; `ComponentTransformer.replacePattern/transform`, `ComponentTransform.replace`, `AdventureMixins.renderSelfText/renderSelfTranslatable`, `ComponentTransformRendererImpl.render` | Local `ComponentText.replace` specialization for the alias replacement path |
| `C_03139.m_01818`, `m_15964/65/66/67`; `C_00619.m_01818/19/20`; `C_00620.accept` | UTF-16 styles, float replacement sampling, code-point traversal and legacy serialization |
| `C_03140.m_15969/70`, owner component loading cache | String maximum 2500/access 5 minutes and component maximum 5000, invalidation/failure policy |

The module starts disabled. `hideName`, `hideRealName`, `hideOwnSkin` and
`useRealSkin` default true; others-name/skin, lobby-ID hiding and custom suffix
default false. Defaults are `You`, `Player` and empty suffix. Names must match
ASCII `[a-zA-Z0-9_]{3,16}`. Patterns use quoted names, case-insensitive matching,
longest-first ordering and no word boundaries. The atomic counter increases only
for generated other-player suffixes, is not recycled on removal and resets on
clean. An immutable alias list retains original insertion order for equal lengths.

The source's counterintuitive `hideOthersNames=false` callback removes OWN aliases
and retains OTHER aliases, which are then gated by the setting. This behavior is
preserved. Refresh conditions, prohibited-name validation, allowed character and
16-character UI filter, case preservation, blank-value rollback and custom
suffix world rebuild are also retained. The direct raw-string method uses Java
Matcher replacement syntax; styled/component replacement strings are literal.

String transformation parses legacy codes and reserializes even on no match.
Replacement style sampling uses `(float)matchedLength/replacementLength`, a float
cursor, integer truncation and the original endpoint bound. A non-BMP code point
occupies two style entries, and emitted glyph indices retain the low-surrogate
index. Legacy serializer order and redundant-format removal follow the bytecode;
integer `167` (`§`) takes precedence over the decompiler's U+0015 literal.

`ComponentText` matches each text node independently, places generated children
before original children, preserves native style attributes and transforms
component-valued translation arguments while retaining the translation key.
Full text matches preserve their own hover and suppress traversal of that hover.
Partial matches clear the root hover; it is reinstalled only if rendered hover
content changes identity. Unmatched text traverses SHOW_TEXT and SHOW_ENTITY
component values. The ordinary buildable fallback (`Kind.OTHER`) preserves its
own hover and still traverses children. Translation argument rebuilding preserves
prefix scalars but omits later scalar arguments; that unusual branch is confirmed
in the original bytecode, not normalized away.

This is the module's actual replace-pattern specialization, not a generic
Adventure engine. `Kind.OTHER` represents ordinary buildable components; custom
native `ComponentTransformable` implementations, arbitrary third-party component
types and unrelated transformation actions need their own integration. The
adapter must preserve opaque style attributes and native payload/type data when
converting to/from this DTO. It must not flatten an unknown native component to
fake plain text. Local access-ordered cache bounds replace Guava's concurrent
segmented eviction scheduling; no concurrency-scheduling parity is asserted.

Nickname detection preserves chat's Hypixel gate, case-insensitive exact reset,
regex `find` behavior, book detection without a Hypixel gate, current-page scope
and the sign-screen four-line condition. The caller supplies those events; the
module never reads a live book/screen/profile. Load invalidates and refreshes
before assigning `lastKnownHypixelNick`, so the persisted nickname is not applied
until a later refresh. World reset cleans then refreshes own aliases only.
Real self skin wins over hiding, default/slim resource choice is case-sensitive,
and the real self model result may be null, matching the original.

## Integration and resources

`Environment` supplies immutable synthetic/authorized snapshots, prohibited-name
patterns, validation messages and the optional native cache invalidator. A
missing required environment fails explicitly; invalidation remains optional
because the original optional native hook is conditional. Bind it to
`C_03138.m_15962()V`, called from `NickHider.m_15926()V`. Exact original/mapped
targets, descriptors and evidence lines are in
[native-targets.tsv](evidence/native-targets.tsv). Real skin/model and external
profile/prohibited-name sources stay injected; no lookup client is created.

String loader failures propagate as an exception; component loader runtime
failures return the original component. Base dispatch owns enablement for
callbacks that do not test it themselves, including lobby cancellation. Native
profile/screen/chat/tab/skin hook registration and before/after text conversion
must preserve the captured event order. No generic no-op native service is
provided.

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) records exact paths, byte lengths
and SHA-256 hashes for both module icons and the required bundled
`assets/minecraft/textures/skins/wide/steve.png` and
`assets/minecraft/textures/skins/slim/alex.png`. Resource IDs are returned as hook
payloads; the coordinator captures those exact entries and installs the native
resource bindings. No substitute texture is copied. Runtime player skins remain
explicit external inputs.

## Verification and reproduction

From this module directory:

```powershell
& ./Verify.ps1 -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot'
```

`NickHiderTest` checks defaults, name/option validation, callback quirks, ordering,
alias removal/sequence, observations/persistence/reset, disabled/missing services,
skin precedence, lobby regexes, style sampling/surrogates, Adventure replacement
trees/hover/translation behavior and both cache bounds/expiry. All identities,
clocks, screens, text and native invalidation are synthetic. No authlib,
Adventure, filesystem profile access or transport is used. Compilation targets
release 17, with only shared `api/core/render` on the module classpath and an empty
source path; the module itself needs only `java.base`.

Exact-three build and extracted-source commands are in
[Tier Tagger's README](../tier-tagger/README.md#verification-and-reproduction).
The extracted verifier checks archive hashes, compiles/tests from each module's
own extracted directory, and uses no original binary/research path or other
module classes.

Durable receipts are [module-tests.json](verification/module-tests.json),
[private-build.json](verification/private-build.json),
[extracted-source.json](verification/extracted-source.json), associated logs and
[completion.json](verification/completion.json). Generated artifacts have plain
historical paths in receipts and are unnecessary in source exports. Native game
integration and runtime/pixel parity have not been checked.
