# Seventh-cycle render math source recovery — assignment 10/15

**PASS: 3 new ordinary + 2 new adapted identities; 4 complete source units.**
Two materially new target compiler hypotheses were used out of at most three;
zero optional final subset compilations. Both target javac commands exited 0.
All five final selected identities MATCH under the unchanged strict oracle.

## Exact accepted entries

- **ordinary**: `com/moonsworth/lunar/client/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`
  Original SHA-256: `a79452386cd0c2b7691cf36509ea28a66e528cff8e737f4c839fd4a982f3699d`; final candidate: `fe3cf3ba295ef5a39b02ab5ccf0c9fc6772b5b080c92c07bce61481c24080fb4`.
- **ordinary**: `com/moonsworth/lunar/client/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class`
  Original SHA-256: `cf03466626a3e41a273f68de14a7a6d0cf9d1698a48150fdec37b0d642a2370a`; final candidate: `01f5ed56594d9c99ebda44e816f95c795d8e5e86987cd76d34167e4267115702`.
- **ordinary**: `com/moonsworth/lunar/client/util/RCOROIRCCIOOIOHIOICHOHIHCRIRRO.class`
  Original SHA-256: `1e8290c217a1ed89bd09c035125e4a8bf490207bf35d28ea70fe0a70be8aade9`; final candidate: `fea2712017b2229ad7eff6810b1e94a7e7cd8f0f4a0fab227da1194abbbe2336`.
- **adapted**: `com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`
  Original SHA-256: `9210374efcddcd88dc1ef9c945282ccd96df6a83d3fc645394064f14695a4921`; final candidate: `20f163dbf56098bbf3a06dad3a2c447689400c5e92e9920417a4ebcb663ba3f2`.
- **adapted**: `com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`
  Original SHA-256: `e35ede53e0d87a56f269a95179eaf467fc14cecb62480876c1427a467119dda7`; final candidate: `0301f84ed232568fd90add55352094068a4c7651b29c64dad55db2f212f27533`.

These additions are disjoint from the frozen 204 ordinary / 126 adapted main-JAR
index and the separately excluded historical 92 option holders. The complete
92-entry set and exact five-entry checks are retained. Concurrent cycle-seven
additions are not part of this baseline and no concurrent aggregate is claimed.

## Complete source units and output ownership

- JOML/Vecmath matrix converter: **complete ordinary source unit**, 1 class; source `decompiled/roundtrip-candidates/render-math-v7/sources/trial-01/com/moonsworth/lunar/client/util/RCOROIRCCIOOIOHIOICHOHIHCRIRRO.java` (SHA-256 `a767f0fffd31340ccb674fb15fd18de24d1e0f495118f2d604ec46ab9c1c1b78`).
- Matrix3f-to-vector render helper: **complete ordinary source unit**, 1 class; source `decompiled/roundtrip-candidates/render-math-v7/sources/trial-01/com/moonsworth/lunar/client/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java` (SHA-256 `4aff66a01ebb3baa111ceb5c545badd66de8e4c29b667e44f2fc3c7546b81d09`).
- Bone-transform callback contract: **complete ordinary source unit**, 1 class; source `decompiled/roundtrip-candidates/render-math-v7/sources/trial-01/com/moonsworth/lunar/client/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` (SHA-256 `99fd5f6b84100eec9839e36730ac121daf4b02e69b2b3018b53c32b0b28853d1`).
- Render-transform stack and nested vector/quaternion state: **complete adapted source unit**, 2 classes; source `decompiled/roundtrip-candidates/render-math-v7/sources/trial-02/com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java` (SHA-256 `5dcc446a13fe39a5cd1b83309892ed473a0d8f41e01ac5defc3b274a419d5e5c`).

The first compiler scope emits exactly three classes. The second emits exactly
the outer and its one static nested class: no anonymous or additional synthetic
class output. Every emitted target class is strictly compared and every helper
class is archived. The nested final identity remains adapted because its source
needs a temporary type alias; there is no ordinary fragment hidden in that unit.
Ordinary gains are manual-command measurements, not fabricated coordinator
records. No registered ordinary manifest was created.

## Source and adaptation evidence

H1 sources are byte-identical snapshots of pinned raw decompilation. JDK 17 with
release 17 reproduces their matrix member/call facts and callback descriptor.
H2 raw CFR conflates outer and nested simple names. Original descriptors and
NEW/ANEWARRAY owners establish the nested state type. Nine source lines repair
type references/declarations to temporary Entry; the copy method name remains
unchanged. One incidental comment trailing-space change is explicitly retained
in the complete line delta. No source was edited after its compiler measurement.

Unchanged generic CompilationNamespaceView restores the nested binary/type names.
At that stage the nested class MATCHes; the outer has exactly one differing fact,
push()V Code/StackMapTable. Unchanged candidate-only PruneDeadFrameLocals removes
one dead this slot at bytecode PC 49, retaining the two live nested locals. Its
report proves non-StackMap bytes preserved and candidate idempotence. No original
code/frames are supplied to that transformer. The nested class is byte-identical
through pruning; its no-op stage is preserved. Both final classes MATCH. Bytecode
PC 49 in the pruner differs from instruction ordinal 29 in strict facts.

All raw, inverse-type and pruned class bytes, per-class hashes, full javap logs,
source snapshots/patches, specifications, actual tool classes and unchanged tools
are retained. No original instruction/frame graft, metadata stripping, constant
pool workaround, recomputed original frames, stubs or oracle weakening occurred.

## Failed scopes and helper development

No target compiler scope failed. The full raw-alias strict scope is retained:
0 MATCH / 1 MISMATCH / 1 ORIGINAL_MISSING. The full inverse-type strict scope is
retained: 1 MATCH / 1 MISMATCH. Neither is relabeled as a successful full scope.
The final complete strict scope is 2 MATCH. Reports retain all original-only
names as well as every selected result; no supplemental projection deletes a
failure. The raw outer has 34 differing keys, below the oracle's 40-key ceiling;
individual long diagnostic values follow the unchanged oracle's truncation
policy. Complete original/restored/pruned javap and full pruner local lists retain
the exact frame detail rather than claiming truncated strings are complete.

Python's Windows Store alias was unavailable. A Node setup attempt selected a
nonexisting ASM commons path and stopped before any compiler; the failed helper
snapshot is retained. One new candidate snapshot command was rejected with exit 2
because its report path was outside fabric-mod/build. That rejected command and
driver/spec snapshot remain intact; a separate corrected build-path invocation
succeeded. No target compiler or completed historical measurement was replayed.

## Actual commands and environment

Every row below has exact executable/argv/cwd, executable SHA-256, start/end time,
stdout/stderr bytes and hashes, actual exit and error state in evidence. The
consolidated file is evidence/all-measured-invocations.json.

| Actual new subprocess | Exit |
| --- | ---: |
| adaptation-tool-compile | 0 |
| original-0-javap | 0 |
| original-1-javap | 0 |
| original-2-javap | 0 |
| stack-original-javap | 0 |
| tool-compile | 0 |
| trial-01-javac | 0 |
| trial-01-strict | 0 |
| trial-02-javac | 0 |
| trial-02-prune | 0 |
| trial-02-pruned-javap | 0 |
| trial-02-pruner-snapshot-build | 0 |
| trial-02-pruner-snapshot | 2 |
| trial-02-restore | 0 |
| trial-02-restored-javap | 0 |
| trial-02-strict-final | 0 |
| trial-02-strict-raw-alias | 1 |
| trial-02-strict-restored | 1 |

Target compiler: C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe.
Both target commands use --release 17 -proc:none -implicit:none -g:none -encoding
UTF-8 and an explicit empty sourcepath. Strict runs use actual JDK 17; generic
adaptation tools are built/run with actual JDK 21.0.11. Compiler release/modules/
source archives and executables are SHA pinned. No target/client class is loaded
or executed; javap and parsers inspect bytes only. No background job was started.

Genuine JOML 1.10.5 is consumed from the existing local Gradle cache. Vecmath is an
exact-entry view of existing original-archive library bytes: declared javax.vecmath
owners only, byte-identical donor members, full read-back hashes, and fresh
duplicate/ownership/multi-release/mislabeled-owner rejection controls. No entire
client donor is appended to a compiler classpath. Local standalone Vecmath JAR
searches in the repository and user tree did not find one; other locations remain
unsearched. JOML/Vecmath implementations remain binary dependencies, not recovered
source gains. Existing local ASM 9.8 supplies only offline generic tools.

## Preservation and seal

The source selection, main archive, oracle, frozen index, actual dependency/tool
bytes and 2817 protected input paths are hashed. Initial orientation
reads, later inspection pins and the late Node-runtime discovery pin are labeled
with their real timing; no retroactive before-inspection assertion is made.
All protection rows must match before final inventory publication.

The original archive remains SHA-256
6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441;
the unchanged strict verifier remains
cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991.
Only the owned new render-math-v7 subtree, matching new Fabric document and unique
render-math-v7-proof build workspace were written. No Git command, delegation,
downloads, shared/historical edits, target loading/execution or old test replays.

Safe ZIPs preserve every emitted class and failed/no-op stage. The complete build
workspace ZIP has a checked full member read-back; ignored loose build files are
working copies, never the sole durable evidence. inventory.json is the last
durable write and lists every owned artifact including this document, excluding
only itself. Its terminal SHA is delivered separately to avoid a circular hash.
No background mutations remain. No changes may be made after terminal sealing.

This is resolved structural parity under the unchanged oracle's debug/constant
pool policy. It is not original-source identity, raw classfile equality, JVM
verification, dependency-linkage proof, runtime/client integration, rendered-image
equivalence, or a universal mathematical/behavioral proof.
