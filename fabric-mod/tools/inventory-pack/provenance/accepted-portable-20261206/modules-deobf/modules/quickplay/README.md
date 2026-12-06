# Quickplay — portable recovery

Java 17/JDK-only recovery of `QUICKPLAY`, mapped
`com/moonsworth/lunar/client/p_62/p_09/p_72/Quickplay`. Historical inventory status
is **VERIFIED**; the portable implementation is separately tested and has no
native runtime/pixel-parity claim.

## Coverage

`Quickplay`, `HypixelGame`, `C_03319..C_03323`, and the consumed keybinding,
option, card, hover, panel and toggle helpers are recovered as portable policy
and draw orchestration. Defaults remain disabled with `KEY_R`; data is loaded
once from `hypixel/quickplay.json`, including no retry after failure. The
recursive parser intentionally ignores `disabled`. Command construction,
ordered favorites, nested option-ID persistence, recursive menu lookup and the
original empty/loading-screen behavior are retained.

Root geometry retains four 100×22 columns, 5-pixel gaps, origin
`width/2-210,height/2-120`; favorite cards are 100×16 after the original 44-pixel
increment. Modes start at `height/2-60`; options use a centered 200×98 panel.
Strict hit bounds, pixel-grid rounding, shape passes, icon/font identities,
right-click actions, key editor, mouse binding, reset, modifier priority and
125ms hover endpoint reversal are implemented locally. Explicit `macos` input
preserves Command/right-Ctrl behavior; the shorter key/update overload is the
Windows/Linux convenience path.

Persistence uses `KeyBind`'s enum-name codec and the original nested game ID,
not `C_02754.provide()`'s display metadata. Default binds retain an empty outer
record. `InputKey` recovers the actual `C_00306` identities, so display text such
as `B` fails the config codec while `KEY_B` succeeds. The original apparent
codec/display asymmetry is retained; it is not normalized.

## Local authority

- [Parent source](reference/client_p_62_p_09_p_72_Quickplay.java.txt),
  [parent original disassembly](reference/client_p_62_p_09_p_72_Quickplay.javap.txt),
  [game parser](reference/client_p_62_p_09_p_72_HypixelGame.java.txt).
- [Key codec](reference/client_p_54_KeyBind.java.txt),
  [option persistence](reference/client_p_54_C_02712.java.txt),
  [key widget](reference/client_p_13_p_45_p_66_C_02063.java.txt),
  [menu geometry](reference/client_p_62_p_09_p_72_p_10_C_03319.java.txt).
- [Provenance](reference/provenance.json), [source/class hashes](reference/hashes.json),
  [mappings](reference/mapping-extract.tiny), [ledger](reference/ledger-extract.tsv),
  [UTF-8 original constants](reference/constant-pool.json),
  [integration boundaries](BOUNDARIES.md), [resource request](RESOURCE-REQUEST.json).

Original parent source SHA-256:
`cb844c28fa414daabb034c8e093f71d6d24746080f7c2b4656db61632aceb83f`.
`kind=class` hashes original class bytes; transcript-file hashes are separate
in the durable evidence manifest. Evidence classes are never loaded or executed.

## Reproduce

Run from this directory:

```powershell
& ./verify/RunTests.ps1
```

The assigned-three builder and source-archive verifier commands are recorded in
the Hypixel Mod delivery. This module also compiles/tests independently from an
extracted source tree, with no original binary, research path, network or sibling
module implementation on the classpath. [Durable receipt](verification/receipt.json),
[test log](verification/test.log), [evidence manifest](verification/evidence-files.json).
Build/archive paths in receipts are historical text; `build/` is excluded from
the export.

Native fonts, GPU shape rasterization, screen/command dispatch and data-root
I/O remain typed boundaries. The original binary contains neither the data file,
game icons nor the reset icon; these are explicit resource requirements rather
than fabricated substitutes. All test screens/commands/draws are captured. No
original/client/native code, connections, real profiles/configs or downloads
are used. Shared code changes requested: none.
