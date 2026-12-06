# Chat — portable Java 17 policy

Package: `dev.lunarmodules.modules.chat`. This module contains recovered chat event,
component, filter, stack, alias, image-cache and preview drawing policy. All main
sources compile using JDK 17 alone, independently of the other portable modules.
The version chat compositor/history/input implementation remains an explicit
integration gap. Runtime and pixel parity have not been established.

## Authority and source status

Original owner: `com/moonsworth/lunar/client/p_62/p_09/p_45/Chat`, mapped from
`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`.
The original source SHA-256 is
`ddad6fc5ab306888fa93e66e6cf95a55c46e4405c45c141fc4fdb54a8695db13`.
Its ledger status remains **MISMATCH / code-length**. Portable test success does
not promote that source or establish original bytecode equivalence.

[Inventory](evidence/inventory.csv), [ledger](evidence/ledger.tsv),
[mapping](evidence/mapping.tiny), [source/class hashes](evidence/provenance.json)
and [closure provenance](evidence/closure-provenance.json) retain exact identities.
Original JAR SHA-256:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Renamed JAR SHA-256:
`8532397d429e7305c7c34c31e759f3d96e219d1c4f6cb54889c64cce0f260b19`.

## Implemented paths

| Original evidence | Portable implementation |
| --- | --- |
| `Chat.<init>`, `m_14855`, `m_16625`, `load` | 31 boolean options, exact enum/binding/numeric defaults, ranges, numeric conversion/rounding, default-omitting persistence, applicable v0/v23 migrations, timestamp/filter/domain callbacks |
| `Chat.m_16627`, `m_16628`, `m_16632` | Cancellation/player/Hypixel/marker gates; name/profanity → disable → ping → timestamp → stack order; exact sound selection and ping exclusions; injected clock, format locale and timezone |
| `C_03200.m_16619`, `clear` | Component-keyed stack history, strict expiry, consecutive-count behavior, blank/break quirks, ID deletion and world-change clearing |
| `C_03204.m_16722`–`m_16727` | Per-node name/profanity transforms, NORMAL/HIGH/CUSTOM/OFF selection, original quoted custom-pattern assembly, UTF-8 filesystem sequence, caught I/O failure and reload notification |
| `AdventureMixins`, `ComponentTransformRendererImpl`, `C_00148`, BASIC flattener | Supplied style/children/translation argument preservation, original rebuilt-argument scalar dropping and hover behavior, separate plain/native-text serialization, empty-child and zero-width-match quirks |
| `Chat.m_16624`, `m_16629`–`m_16638` | Copy/right-click gates, history lookup, debug-copy boundary, Latin-1 toast preview, visibility toggle, smooth speed/input opacity operand order and input-length/cache hooks |
| `ChatCommandAliasesChild`, `C_03205` | Case policy, prefix normalization before trimming, ordered lookup, two-pass recursion guard, persistence, option rebuild/screen refresh/panel expansion |
| `C_03202`, `C_04929.m_26607`, `GuiScreenContext.m_19470/m_19471` | HTTPS extraction/rewrite, allowed-domain policy, captured GET request, ImageIO decode and cleanup, red/blue conversion, max-10 soft future cache, 5-minute monotonic access expiry, texture lifecycle, 250ms exponent-2 animation, replay pointer interpolation and exact preview quad |

The differing `Chat.m_16633()Ljava/io/File;` path explicitly retains
`String.valueOf(directory)`, corresponding to original offset 7. See
[closure and mismatch notes](evidence/CLOSURE.md). Formatting is U+00A7: a raw
original constant-pool read confirms string constant #28 is code units
`[167,36,49]`, independently of terminal glyph decoding. The numeric evidence is
in [formatting-bytecode.json](evidence/formatting-bytecode.json).

## Integration

Construct `Chat` with typed `Content`, `Effects`, `FilterCatalog` and
`HoverImagePreview.Services`, wall/time/locale providers. `FilterStore` exposes
exists/create/read separately; the portable owner controls their sequence.
Opening a filter is an injected UI effect. `Effects` also exposes alias option
and screen operations. Call `optionsChanged()` after direct field edits to run
registered option policy. `ChatSettings.setNumber` models a UI slider mutation;
saved values use the separate range-validation path.

Dispatch incoming and outgoing events separately; feed original/current component
text through `Event` as the native event bridge does. Dispatch world change to
`worldChanged()`. That operation clears stack state, without resetting filters,
settings, image cache or the static hovered ID/ignored-ping text. Supply the exact
original version predicate; no release-number guess is made. The debug binding is
deliberately excluded from persisted options.

Transport, one-daemon-worker execution, public suffix lookup, texture objects,
GPU/font primitives, clipboard/toasts, native translation/debug examination and
history are host services. A suffix heuristic cannot substitute for Guava's
matching public suffix data. NORMAL/HIGH profanity catalogs are runtime server
inputs. `requireNativeLayout()` fails explicitly for a missing version compositor;
it does not produce a guessed chat GUI. [Native boundary details](NATIVE-BOUNDARIES.md)
and [exact resource requests](RESOURCE-REQUEST.json) describe required integration.

## Offline verification

`ChatTest` covers source-derived defaults, migrations, numeric edge cases,
component/hover/translation behavior, event ordering, filtering failures,
timestamps, stack expiry, copy, aliases, captured image requests/cleanup/cache,
animation, replay, texture commands and preview geometry. PNG bytes are generated
in memory with ImageIO disk caching disabled. No real profile, network, clipboard,
sound, notification or original class is used.

From the repository root, build only this group with the shared builder:

```powershell
& ./modules-deobf/tools/build.ps1 -Modules @('chat','auto-text-hotkey','auto-text-actions') `
  -JdkRoot 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot' `
  -OutputRoot "$PWD/modules-deobf/modules/chat/build/verification"
```

[verify.ps1](verification/verify.ps1) independently compiles/tests each module from
its directory with an empty source/class path, creates a source-only archive,
repeats those checks from extraction, and compares portable class hashes. It
needs only the JDK and this group's sources. [receipt.json](verification/receipt.json)
and [changes/assets report](CHANGES-AND-ASSETS.md) are durable records outside
`build/`. Generated artifact locations in receipts are historical plain-text paths;
source exports omit `build/`, JARs and original classfiles.
