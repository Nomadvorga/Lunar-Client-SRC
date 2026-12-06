# Hit Color

Java 17 implementation of source ID `HIT_COLOR`, disabled by default. The public entry
point and settings are in [HitColor.java](src/main/java/dev/lunarmodules/modules/hitcolor/HitColor.java).
The only shared code dependency is `ChromaColor`/`HudColor`; JDK `java.awt.Color` supplies
the recovered RGB/HSB conversion. There is no Minecraft or original class dependency.

## Source and evidence

Original owner:
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
Mapped owner: `com/moonsworth/lunar/client/p_62/p_09/p_42/HitColor`.
Source SHA-256: `364dafea9dacdafd9281e573b179c0a405858e7be4beed96f3fbbe87dcd76627`.
The existing inventory `VERIFIED` source status is preserved and makes no native-runtime claim.

| Source method/path | Portable entry point | Evidence |
| --- | --- | --- |
| Constructor, `getId`, `m_14855` | constants/settings/`attach` | [source](evidence/source/HitColor.java), [original javap](evidence/bytecode/HitColor.java.javap.txt) |
| `m_16562(C_04496)` | `onArmorRender` | [source](evidence/source/HitColor.java), [event and enum](evidence/source/C_04496.java) |
| Static `m_16563(int)` | `packedColor` | [source](evidence/source/HitColor.java), [bytecode](evidence/bytecode/HitColor.java.javap.txt) |
| Internal `m_16564()` | `convertedColor` | [source](evidence/source/HitColor.java), [packed color utility](evidence/source/C_04929.java) |
| `m_16565/66/67/68(float)` | `red/green/blue/alpha` | [source](evidence/source/HitColor.java), [original bytecode](evidence/bytecode/HitColor.java.javap.txt) |
| External predicate `m_13278().m_16401()` | typed `OverlayState.enabled && disableDamageOverlay` | [OverlayMod](evidence/source/OverlayMod.java), [registry](evidence/source/C_02860.java) |
| Color sampling and chroma | `Settings.sample`, deterministic `ColorContext` | [C_02748](evidence/source/C_02748.java) |
| Enabled listener subscription and legacy consumer | installer lifecycle/host effective gate | [C_04291](evidence/source/C_04291.java), [C_03149](evidence/source/C_03149.java) |

[owners.json](evidence/owners.json) includes source/original-class hashes and
[provenance.json](evidence/provenance.json) includes original JAR/mapping/ledger hashes.
Local mappings, ledger extracts, original javap and the unchanged [inventory row](evidence/inventory-row.csv)
are retained. Tests need these local text fixtures, not the research tree or original binary.

## Implemented behavior

`hitArmorColor` defaults to `0x66990000`, from `(.6f,0f,0f,.4f)`;
`shouldColorArmor` defaults true. Chroma defaults are false, speed 40 (1..100), type WAVE.
Properties save/load/reset retain the option keys and dotted child chroma keys. Partial
load updates only supplied values. This portable transport does not parse original Gson
configuration or emulate unquantized color-picker widget state.

The priority-130 armor listener cancels only EQUIPPED_ARMOR with a nonnull living entity,
the armor option true, and `hurtTime>0 || deathTime>0f`. It preserves short-circuit order,
never uncancels, and ignores ITEM/GUI. Public dispatch also checks module enablement.
The legacy glint consumer `C_03149` repeats the same equipped-armor condition; its separate
item-glint drawing algorithm belongs to that consumer, not to Hit Color.

`packedColor(original,client,context)` returns the input for null client/registry/module
or disabled module. The external Overlay Mod predicate precedes the module lookup;
when enabled with `disableDamageOverlay`, it returns `0xff000000`, including if Hit Color
is missing/disabled. Otherwise enabled Hit Color samples at position zero, changes alpha
to `255-alpha`, and swaps R/B from ARGB to ABGR. The internal disabled fallback red
with alpha77 is retained in `convertedColor` (`0xb20000ff` after conversion); static dispatch
does not reach it when disabled.

The float hooks evaluate the same external predicate first: RGB return `1f`, alpha `0f`.
Otherwise disabled hooks return the incoming operand unchanged, and enabled hooks return
the independently sampled selected channel divided by `255f`. Float alpha is not inverted.
Registry and OverlayMod are required by these source paths; absent services fail rather
than inventing a fallback. Chroma requires explicit scaled resolution and a source-equivalent
nanosecond provider. Static colors need no context. The owner contains no extra version,
preview, tick, or replay branch; the provider carries the source replay-clock policy.

`attach` requires a hook installer that binds the static packed hook, four float hooks,
and priority-130 event listener and returns a closeable registration. Duplicate attach
fails; `close` cleans up once. The host retains the source effective server/parent event
gates from `C_04291` and owns game callback installation. No GPU buffer/texture lifetime
is introduced by this module.

## Limits, tests, and integration

[closure-scan.json](evidence/closure-scan.json) records static parsing of 17,432 original
class headers and method-reference entries. Apart from the owner, only the registry's
constructor and legacy `C_03149` getters refer to this owner. No external reference to
`m_16563` or `m_16565..68` appears. The exact injected game call sites and their consumer
render-state changes are absent from this JAR; these remain required adapter hooks.
The static scan cannot exclude reflection, generated code, or external native consumers.
No entity recolor shader, texture, or glint substitute has been invented.

[HitColorTest](src/test/java/dev/lunarmodules/modules/hitcolor/HitColorTest.java) covers packed
byte order and alpha endpoints, null chains and predicate precedence, all render kinds,
positive/zero/negative/NaN entity timers, hurt short-circuit, disablement, independent float
operands, chroma clock requirements, persistence/reset, priority installation, and cleanup.
See durable [build receipt](verification/build-result.json), [test log](verification/test.log),
and [isolation/archive receipt](verification/portability.json).

From repository root, use only the assigned modules and private output:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('block-outline','hit-color','hurt-cam') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/block-outline/build/verification"
& ./modules-deobf/modules/block-outline/evidence/verify-portability.ps1
```

The second command independently compiles/runs each module from its own directory and
an extracted source archive, with no research/original paths or original class loading.
Generated build/JAR historical paths are recorded as text in receipts and are excluded
from the source archive. Original sources and bytecode are evidence only.

[RESOURCE-REQUEST.json](RESOURCE-REQUEST.json) lists both optional menu icons and original
SHA-256 values. They were not listed in the coordinator's batch-02 capture receipt when
checked. There are no module runtime assets or shared API changes requested. The coordinator
owns the hook bindings, optional icon capture, and actual Minecraft validation. Portable
tests confirm hook operands and state behavior, not native runtime or pixel parity.
