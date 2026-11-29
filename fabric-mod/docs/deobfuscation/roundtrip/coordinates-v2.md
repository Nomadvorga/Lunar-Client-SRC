# Coordinates v2: bounded original helper recovery

Measured November 29, 2026. Current manifest: **VERIFICATION_FAILED**, with
**successful real JDK 17 compilation of 3 original helper classes**, followed by
the unchanged strict verifier: **3 selected, 0 MATCH, 3 MISMATCH, 0 missing,
0 unresolved**. All emitted target classes were selected. `original_only_count`
is **17,429**; its giant name list is omitted from durable compact evidence.

**The Coordinates owner remains blocked.** The final manifest is explicitly
narrower than the original four-source / twelve-class owner scope. This is real
compilation and strict-comparison progress for original helpers, not owner,
rendering, runtime, or whole-client parity.

## Bounded measured attempts

Every attempt used the JDK 21.0.11.10 launcher/coordinator, actual Temurin
`javac 17.0.19`, original major 61 / release 17, `-proc:none -implicit:none
-encoding UTF-8 -g:none`, empty sourcepath and fresh output directories below
`fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v2/`.

| Output directory | Scope | Compilation | Strict comparison |
| --- | --- | --- | --- |
| `full-baseline` | Original 4 copied sources / 12 classes | 79 errors, 0 emitted | Not run |
| `direction-only` | Direction helper source, 3 intended classes | 6 errors, 0 emitted | Not run |
| `factory-helpers` | Three independent original factory helpers | Exit 0, 3 emitted | 3 mismatches; 35 differing facts |
| `renderer-probe` | Independent full generic renderer source | javac internal NPE, 0 emitted | Not run |
| `factory-helpers-final` | Same three factories, exact raw constructor Supplier | Exit 0, 3 emitted | 3 mismatches; 34 differing facts |

Five central attempts were made. There were no compiler-setting permutations,
target loads/execution, downloads, Gradle runs, shared-tool edits, byte rewrites,
frame patches, or changes to old work. The renderer NPE occurs in
`Lint.augment` / `Flow$AliveAnalyzer.visitVarDef`; it is recorded as a compiler
failure, not a semantic diagnostic or a successful renderer recovery.

## Final source scope and provenance

Manifest: `fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v2.json`.
Source root: `decompiled/roundtrip-candidates/coordinates-v2/helpers/`.
Within the original Coordinates package, the selected original binary names are:

- `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1` — biome captured-ID factory helper.
- `CRRRHIIOROHIIOHRHHHRHOHIHCROHC$1` — direction captured-ID factory helper.
- `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$2` — generic captured-ID factory helper.

Each standalone source declares exactly the original String field, constructor
descriptor, superclass and `getId()Ljava/lang/String;` method. Original fields
are respectively `ROHRIROOCOORRIIORIIHOHOHOOIICO`,
`OHHHHIOIRHIRORIHOOIOIORHIOOHIO`, and
`IICCICOIORCIRCOHOCHIOIIIRHHICH`. Full original `javap -p -c -s -v` dumps provide
the field/constructor/getter instructions and nesting metadata. No substitute
superclass, stub, extra method, invented branch, constant or algorithm was added.

These are **standalone source representations**, not exact anonymous-class
source recovery. Original captured fields are assigned before superclass
initialization; javac 17 requires an explicit source assignment after `super`.
That ordering differs and no behavioral-equivalence claim is made. In particular,
superclass construction could observe a different captured-field value. This
limitation is retained as a strict mismatch rather than byte-patched away.

The four original copied top-level sources remain in `sources/`. Their only new
v2 edit is direction renderer `super(outer, f, f2)` -> `super(f, f2)`: CFR exposed
the implicit enclosing-instance argument. Original constructor PC 9 invokes
generic renderer `<init>(L<generic-child>;FF)V`, corroborating the source binding.
The narrowed direction attempt no longer reports that constructor-arity error.
`evidence/source-repairs.json` checks every copied source against the old candidate
plus that exact whitelist. Original seeds and the prior manifest were untouched.

The final generic factory constructor uses **raw `Supplier`**, matching its
original erased descriptor and absence of a `Signature` attribute. This removed
one measured strict difference from the initial helper attempt; no unchecked
logic or runtime implementation was substituted.

## Exact strict differences

`evidence/factory-helpers-final/strict-selected.json` preserves all three selected
statuses, original/recompiled hashes and **all 34 returned differences**. Per
helper there are 11, 11 and 12 differing facts respectively; none reaches the
unchanged verifier's 40-fact cap. The verifier itself truncates some long value
strings; those are preserved without additional filtering.

The differences are absent `EnclosingMethod`, `InnerClasses` and `NestHost`,
captured-field flags `0x1010` -> `0x0010`, and constructor instruction ordering.
There are no reported `getId` differences, added methods, missing originals or
unresolved selected classes. None of this makes a whole class a strict MATCH.
No generated class was dropped from comparison.

## Classpath filtering and inherited API blockers

The final manifest retains only this exact excluded original class:

`com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC`.

Its original entry hash is
`91c124b4865724934530fcd430055abf74778e43dc54fac2670f9aa6488ad2a6`.
It is a strict ancestor package prefix of these helper entries; the historical
javac diagnostic is `compiler.err.pkg.clashes.with.class.of.same.name`.
`evidence/hidden-classpath-proof.json` retains and revalidates the exact original
entry, descendant witness, diagnostic and hash. It is not a selected helper
superclass, owner, field or constructor type. Actual final compilation succeeds
with the original required dependency types available. Six inherited exclusions
were removed from final scope, including required Boolean-setting/HUD-contract
names exposed as missing in the direction probe. No new exclusion was invented.

The owner/full-source blockers remain: original illegal same-name biome member,
class/package collisions that also name required settings/HUD types, inherited
contract attribution and synthetic API visibility. Exact owner/name/descriptors/
flags are in `evidence/inherited-synthetic-api.json`, notably:

- Original superclass
  `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
  declares `RRHOIIORCCIIIOHRICCCOIRCCORIII`
  `()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;`,
  flags **0x1001 ACC_PUBLIC, ACC_SYNTHETIC**, not ACC_BRIDGE. The corresponding
  event interface `.../ORHHHIOORROROCCHCIRHHCIHHHIHRC/RRHICHRIRRRCORIIIOICHIOIROCCRO`
  declares that exact descriptor with **0x0401 ACC_PUBLIC, ACC_ABSTRACT**. The
  full-source compiler reports the inherited abstract contract as unimplemented.
- Original owned generic renderer
  `.../OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`
  declares `RHOIROOICIIRHHIHICCHOCCHIOHROO(Z)Ljava/lang/Object;`, flags
  **0x1001 ACC_PUBLIC, ACC_SYNTHETIC**, not ACC_BRIDGE. Its original generic base
  `.../OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OHICCRROROHOORIOHHOIHIHHIRCOHC`
  declares the same erased descriptor with **0x0401 ACC_PUBLIC, ACC_ABSTRACT**
  and generic Signature `(Z)TT;`. The owned typed method has a different name,
  `ORHCIRRHIIIOHOCOOIOIRORIOCCICR(Z)Ljava/lang/String;`. No missing source method
  was fabricated to bypass that original synthetic/generic contract.

## Durable evidence and reproduction

`decompiled/roundtrip-candidates/coordinates-v2/evidence/` includes all attempt
reports, complete compiler diagnostics, exact coordinator/worker/verifier
commands, input/tool/source hashes, original twelve-class statuses and hashes,
compact strict results, filtering provenance and dependency API dumps.
`result.json` explicitly retains all twelve original entries, including the nine
outside the narrowed final selection. `capture-evidence.ps1` collects the five
completed builds without recompiling. `probe-renderer.ps1` documents the mechanical
renderer extraction; it is a failed probe outside the final manifest.

Reproduce the current manifest from the workspace with a **new output directory**:

```powershell
& 'C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe' -Xmx768m fabric-mod/tools/deobfuscation/OriginalRoundtrip.java --workspace-root . --manifest fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v2.json --output fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v2/NEW-unique-folder --javac 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
```
