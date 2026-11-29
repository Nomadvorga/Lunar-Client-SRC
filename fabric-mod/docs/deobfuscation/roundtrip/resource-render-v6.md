# Sixth-cycle texture and render-support recovery

November 29, 2026. Result: **one new ordinary identity and one new adapted
identity**, in two complete original-client source units. Both are novel against
the frozen fifth-cycle 192 ordinary + 41 adapted baseline. No other concurrent
sixth-cycle results are included and no coordinator ledger is changed.

Owned source/evidence root:
`decompiled/roundtrip-candidates/resource-render-v6/`.
Unique ignored outputs: `fabric-mod/build/resource-render-v6-recovery/`.
The [scope result](../../../../decompiled/roundtrip-candidates/resource-render-v6/RESULT.md)
and [machine-readable closure/gains](../../../../decompiled/roundtrip-candidates/resource-render-v6/evidence/closure-and-gains.json)
give the complete handoff.

## Exact gains and source closures

All names below have the exact prefix `com/moonsworth/lunar/client/util/`.

| Class entry | Role | Classification | Equal facts |
| --- | --- | --- | ---: |
| `RRHIROCICOCCHRIIOHHIIIOIHIRRHC.class` | Index-buffer initialization, interpolation, UVs and face vertices | Ordinary MATCH | 610/610 |
| `COCCOICCHCIOHCHHOHOCIHOHOICIIH.class` | Block-texture alpha detection/normalization | Adapted MATCH after candidate-only frame pruning | 454/454 |

The ordinary source is unchanged from raw CFR. Its original class SHA-256 is
`d58a557dba7c1686a44d7d179c0e3e54fffc7ed05190574cb6ad6aa4d03a0a5e`;
the compiler output is
`a10372b638e5e19a797c792dc0cc3b1fe7b4a799329ee9089ef3b389fef153bd`.
The independent final ordinary subset compiles without the original JAR on its
compiler classpath and passes the unchanged strict oracle. Its output equals
the same unit's trial-01 output; this is one identity, counted once.

The texture original SHA-256 is
`7084d28e3c517564b637e547d12fc7619ccf5bed991dd260420c0faf53f1b149`.
Trial-02 compiler output is
`cfee11513a98b6ce6390c967b05b927a171beb5c4e73807ada7bf22d6aac1a2c`;
the accepted candidate-derived frame stage is
`4b94c40bd92248ef79d487cad8717e97b95b047e2c1e0579921e51e33abc5d5a`.

Each selected source has precisely one original class entry and emits precisely
one class file. All selected compiler outputs are retained, with no omitted
nested, anonymous or synthetic sibling. These complete selected source units
depend on immutable genuine local libraries; recursive source closure and
whole-client integration are not established.

## Trials and bytecode-backed repairs

Exactly two new target compiler experiments and one explicitly permitted final
passing subset compilation were run. Target compiler and offline tools use the
actual installed Eclipse Adoptium **JDK 17.0.19**. Target options are
`--release 17 -proc:none -implicit:none -g:none -encoding UTF-8`, with an explicit
empty sourcepath and explicit source filenames. Every command and exit is saved.

Trial 01 compiles the texture and render-buffer sources: **1 MATCH, 1 MISMATCH,
0 UNRESOLVED, 0 missing**. The texture retains 36 differing facts, including
decompiler-induced branches and an extra temporary local. Generic inference is
repaired before this trial by removing only seven redundant `Object`/`Object[]`
casts in the immutable texture-name set. The original invocation descriptor and
generic field signature are retained.

Trial 02 compiles only the failing texture unit. A positive `alpha < 200` return
guard reconstructs the original shared loop tail, and a descending indexed
compound OR reconstructs the original `dup2`/`iaload`/`iastore` sequence without
the extra local. All instruction and local-limit differences disappear. Its
unadapted result remains **0 MATCH, 1 MISMATCH**, solely for two StackMapTable
facts. The [source-repair record](../../../../decompiled/roundtrip-candidates/resource-render-v6/source-repairs.md)
ties the changes to complete original javap dumps and exact fact keys.

The unchanged `PruneDeadFrameLocals.java`, using uniform compact encoding,
processes the entire one-class trial-02 closure. It changes four frames, prunes
twelve local slots, confirms idempotence and preserves every non-StackMapTable
byte. The independent unchanged-oracle before/after gate reports exactly two
StackMapTable differences and nothing else. Original-versus-pruned strict
comparison is **1 MATCH**, with every one of 454 facts equal. No original frames
or implementation bytes are supplied to the transform. No constant-pool entry,
synthetic name, type alias, access flag or unsupported metadata is injected or
stripped. This remains an adapted result, separate from ordinary compilation.

The final subset compiles only the ordinary render-buffer source and is an
independently passing entire compiler scope. It establishes no additional gain.
All failed parent scopes and their full reports remain intact.

## Dependencies, exclusions and preserved failures

Inputs are genuine existing local Lombok 1.18.30, Guava 33.3.1-jre, JOML 1.10.8,
LWJGL core/OpenGL 3.3.3 and ASM core/tree/analysis 9.8 bytes. No shaded donor
archive is blindly appended. A class-only compiler dependency view contains
2,951 audited exact entries, with unchanged bytes and rejected duplicate or
conflicting owners. Two initial view preparations fail closed on versioned
LWJGL alternatives before any compiler runs. Both partial archives are retained
and never used. The successful new view excludes all six version-ambiguous
owners entirely, including `VersionImpl` and `CheckIntrinsics`; no release is
guessed. Successful compilation establishes this bounded source input scope,
not dependency runtime compatibility.

The color utility `ROHRORIOICHORHHHCRCIIRRHCCCOIR` is inspected but excluded
before target compilation because its original has unsupported
`RuntimeInvisibleTypeAnnotations`. Its raw copied source is explicitly
preflight-only. No metadata-only retry or UNRESOLVED result is misrepresented
as a match. Apollo, HUD/editor, all Coordinates, keyboard/input, render
base/composite, accepted callbacks and third-party source owners are excluded.

The [invocation inventory](../../../../decompiled/roundtrip-candidates/resource-render-v6/evidence/invocation-inventory.json)
binds 21 measured subprocess calls. Their three intentional nonzero exits are
trial-01 strict, trial-02 strict and the expected before/after frame-only gate.
Development diagnostics separately retain the absent Python alias, the local
PowerShell preparation defect and both dependency-view rejections. No completed
compiler or oracle invocation is replayed to recover missing evidence.

## Durable artifacts and terminal seal

All full strict reports retain the original-only inventory; all-fact exports
retain every differing value without clipping. Source snapshots and every
compiler, helper and adaptation output survive in the safe build-output ZIP.
Its entry inventory and receipt bind every path, stage class and report SHA-256.
Tool/runtime bindings distinguish command-time source/input pins from the
post-measurement compiled-tool inventory. No absent audit bytes are claimed.

`protected-hashes.json` validates unchanged before/after identities for original
and consumed sealed sources, docs, tools, baseline indices, catalog, compiler/
JDK inputs and dependencies. The original JAR remains
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`;
the strict verifier remains
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
No Git, network, target/client/OpenGL execution, target loading, delegation,
sibling call, old/shared edit or change to the oracle/tool policy occurred.

These manual measurements do not fabricate coordinator reports or create an
optional registered manifest. The terminal `inventory.json` hashes every durable
owned artifact except itself, including this new doc and protection records.
All writes and validation precede that seal.

The results prove only the selected structural policy. They establish neither
original source text nor raw byte identity, JVM verification, recursive linking,
actual texture/resource-pack behavior, buffer lifetime, native/OpenGL execution,
pixels, visual parity or whole-client runtime equivalence.
