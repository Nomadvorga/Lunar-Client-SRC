# Coordinates v3: complete direction context, third cycle

Measured November 29, 2026. **Three source trials of the five-trial allowance were used.** The final plain manifest is **COMPILE_FAILED: 5 errors, 0 emitted classes**. A separate adaptation compiled the complete direction source using the real JDK 17 compiler. Both raw and inverse-type-restored outputs were compared in full by the unchanged `RecoveredClassVerifier`: **3 selected, 0 MATCH, 3 MISMATCH, 0 missing, 0 unresolved, 17,429 original-only classes** at each stage. The complete direction experiment still fails strict parity.

The direction anonymous helper improved from v2's **11 differing facts to 4**. Its synthetic capture flags, assignment before `super`, and original nesting metadata now arise naturally from the enclosing source. The obfuscated captured-field identity still differs. The other two factory helpers were not recovered in this cycle. This advances the permitted direction-probe alternative; it does not establish full Coordinates recovery.

## Scope and measured history

Owned edits: `decompiled/roundtrip-candidates/coordinates-v3/**`, `fabric-mod/tools/deobfuscation/roundtrip-batches/coordinates-v3.json`, and this document. Generated classes and the compile-only JAR stay in `fabric-mod/build/deobfuscation/roundtrip-agent-coordinates-v3/`. No Git operations, commits, pushes, agents, Gradle, network, downloads, client execution, stub dependencies, shared-tool edits or prior-input edits were used.

| Trial | Source/dependencies | Compilation | Strict comparison |
| --- | --- | --- | --- |
| `trial-01-direction-real-prefixes` | Complete unchanged v2 direction source; original JAR; one exact source-package ancestor exclusion | 10 errors, 0 emitted | Not run |
| `trial-02-direction-alias` | Complete source with six exact Boolean type substitutions; unchanged existing alias tool; real dependencies; four exact prefix exclusions | Exit 0, 3 emitted | Raw and restored: 0/3 match |
| `trial-03-plain-exact-prefixes` | Unchanged v2 source, original JAR, same four exact exclusions, no adaptation | 5 errors, 0 emitted | Not run |

The prior v2 direction probe had six errors. The final plain v3 direction probe has five, while the separate adaptation compiles. The v2 79-error four-source baseline, all five v2 attempts, and three-helper / 34-difference result remain unchanged. The v3 three-class scope differs from v2's helper-only scope, so their aggregate difference counts are not comparable measures of progress.

Actual compiler: Temurin JDK `17.0.19.10-hotspot`, `--release 17 -proc:none -implicit:none -encoding UTF-8 -g:none`, with empty sourcepath. Original classes are major 61. The unchanged JDK 21.0.11.10 coordinator/launcher is retained; the adapted compiler worker runs inside the actual JDK 17 JVM, with JDK 21 orchestration, aliasing, restoration and verification. No PATH-selected JDK 25 compiler was used. Exact executable hashes, argument arrays, compiler argument files, logs and exit codes are retained per trial.

## Authentic source and separate adaptation

The plain source is the complete v2 `CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java`, SHA-256 `9a16fab2987b436614d648aa3a942778f5f4fd8d02c7382b79300bf3c9b23477`. `evidence/inspection/source-integrity.json` proves v2 byte equality and checks the full baseline against the sole inherited repair: renderer `super(outer, f, f2)` becomes `super(f, f2)`, supported by original constructor bytecode. Actual source fields, methods, settings, lambdas, factory and renderer bodies remain. No empty outer or stripped/stub method was introduced.

The separate trial-2 source has SHA-256 `0a92719d8eea3a5609fbb3cc561dfb7ecc03825831c513d4d63348cf6ccb65f1`. It replaces exactly six complete Boolean-option type uses: two fields, two allocations and two getter return types. The exact internal name `com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` maps to `recovery/compileview/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`. Longer descendant settings-builder package names remain unchanged. No explicit callback-array rewrite was needed.

The existing FPS `CompilationAlias.java` and `spec.properties` were reused unchanged. The compile view also clears only the known dependency method's synthetic bit, `0x1001 -> 0x0001`:

```text
owner: com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
name: RRHOIIORCCIIIOHRICCCOIRCCORIII
descriptor: ()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
```

This exposes the real inherited implementation to javac. All 17,432 original class entries are ASM-serialized into the class-only view; 528 have type mappings and exactly one method has a flag change. Serialization changes bytes for all entries, so this is not a byte-identical dependency JAR. The existing exhaustive audit records inverse normalized identity for every entry. Generated classes receive no original code/frame graft and no frame recomputation.

Every emitted target is inverse-type-restored. Generated flags, method names and field names stay intact, including `val$string3`, `this$0` and javac lambda names. The helper's raw and restored bytes differ through serialization even with zero type-map visits; both artifacts retain their own strict results and hashes. The plain manifest continues to use the original JAR with no alias/rewrite stage.

## Filtering and remaining plain barrier

Four exact original classes are excluded, leaving descendant package entries available:

```text
com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC
```

They obstruct the Coordinates source package, font package, render-context package and category-enum package respectively. Actual original hashes, javap and descendant witnesses are retained. The real enum contains `GENERAL`; it was not renamed. The required Boolean option and HUD contract remain available. The Boolean class still collides with its descendant settings-builder package in the plain trial; its exact alias belongs only to the separate experiment.

The final plain log retains five diagnostics: two missing descendant setting types, two inherited return-type attribution errors and one same-erasure clash. They are not asserted to be five independent defects.

## Exact emitted scope and mismatch facts

All emitted entries use this original internal-name prefix:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/
```

| Exact entry after that prefix | Equal restored facts | All differing restored facts | Status |
| --- | ---: | ---: | --- |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC$1.class` | 23 | 4 | MISMATCH |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class` | 139 | 111 | MISMATCH |
| `CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | 67 | 277 | MISMATCH |

There are **392 differing canonical fact keys** in this restored scope. Missing and extra declarations count separately; these are not independent semantic-defect counts. Every emitted class, including the real enclosing outer, is compared at both stages.

For `$1`, original/generated capture flags are both `0x1010 ACC_FINAL | ACC_SYNTHETIC`. Both constructors write the capture at PC 3 before `invokespecial super` at PC 10. `EnclosingMethod`, `InnerClasses` and `NestHost` exactly match. The four remaining differences are missing original field `OHHHHIOIRHIRORIHOOIOIORHIOOHIO`, extra javac field `val$string3`, and their constructor `putfield` and getter `getfield` references. These names were not rewritten.

The outer differs in four original obfuscated lambda implementation identities versus javac identities and corresponding bootstrap references, plus instruction-owner differences. The renderer retains its source logic but differs in outer-field identity (`RRRRIHIHRIHHHHIRIIICCCCOHCCHRO` versus `this$0`), constructor field reference, rendering instructions, stack/local limits and frame facts. Original and generated frames were not copied or patched to conceal those differences.

| Class | Original SHA-256 | Raw SHA-256 | Restored SHA-256 |
| --- | --- | --- | --- |
| Anonymous `$1` | `a3c74f1bba04ab80329bf76fedc9ae8849106d50d0029fb9b1527faf7c2548aa` | `75fe3bceba2e9854e55c831475a3a65459bede499178c3c51f93212f40fe32eb` | `905b06218224277b9953ebf8c71eb78949052989da72b40823c28d601b0cb49e` |
| Direction outer | `caddbea2cc677d974b6f42b4be8cc9f8374ec9f406718116bcc1e8c53902c86c` | `c79e5d380ffa3013d87120db27ce70096b0f8af28f06ec016a4917079e7a27e4` | `c47a9fc878995a9a81547db9fbe3ca7cfb211480208ce8266f627c4d33f0f429` |
| Member renderer | `f35df3d73bcdd3d156990e56f874018132d0e185f628bdca5f9c383c8de09728` | `89d36fdd6478dd993c1d8f8748d3441b5e53cd3a3c10795fe03d34ede1574455` | `2cfd0987a397df23036ea100dd8aed1ee54907814e880c26d7ff15c292650ea2` |

## All originals, durable evidence and limits

`evidence/result.json` retains all twelve exact original identities, hashes, major versions, prior v2 statuses and explicit v3 selection status. Only the three direction entries above were recompiled; nine remain unselected. The other two previously mismatching factory helpers retain their prior status, without any v3 recovery claim.

Fresh `javap -p -c -s -v` was captured for all twelve originals plus thirteen relevant dependencies. Supplementary full-fact export uses the unchanged verifier parser. That parser rejects `RuntimeInvisibleTypeAnnotations` on two unselected originals: the Coordinates owner and generic member renderer. Their exact errors/hashes remain recorded with actual original javap. All three selected originals and generated classes parse normally; strict unresolved remains zero. The verifier was not extended or weakened.

Evidence root: `decompiled/roundtrip-candidates/coordinates-v3/evidence/`.

- `trial-*/`: source/manifest snapshots where applicable, exact commands, compiler arguments/logs, exit codes and hashes.
- `trial-02-direction-alias/view/`: exhaustive 17,432-entry audit, one flag change and inverse-normalization proof.
- `trial-02-direction-alias/restore/`: every raw/restored identity, hash, mapping visit and unchanged generated flags/names.
- `trial-02-direction-alias/{raw,restored}-strict.json`: unchanged strict decisions/returned differences; only giant `original_only` name arrays omitted.
- `trial-02-direction-alias/{raw,restored}-full-facts.json`: uncapped, untruncated explanatory differences from the same parser, without replacing verifier decisions.
- `original/`: archive identity, 25 original class hashes/javap dumps and protected-input snapshot.
- `inspection/`: source integrity, exact parser facts, generated javap, anonymous-context facts and read-only exporter recovery logs.
- `preservation-final.json`: 104 prior/shared records with equal before/after hashes.
- `build-artifact-inventory.json`: saved generated file paths, sizes and hashes.
- `artifact-inventory.json`, `protected-input-verification.json`, `classpath-prefix-proof.json`, `final-proof.json`: final scope inventory/digest, protected-input verification, exclusion witnesses and completion proof. The inventory excludes itself and its enclosing proof to avoid circular hashes.

The read-only evidence exporter had two documented tooling failures: silent successful compilation initially did not create an empty log, and its first export stopped on an unsupported unselected original. Recovery records preserve these failures and record unsupported originals explicitly. No target trial or strict-verifier run was repeated. Restarts interrupted supplementary reading/writing only.

Key immutable hashes:

```text
original JAR:     6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441
strict verifier:  cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991
existing alias:   e37e3187ed4dc612bcf6206e148aa9656266b43ddb16eb3b913d17fac05a1bdf
existing spec:    7d0774abf2405a7021176e381c12139ab1c724ad852ce7c74fa326fecc536a0d
compile-only JAR: ed809783d1b96f93aa6bc1d849dda7554511cb3cc09908c0f55a1785fab30dc7
final manifest:   977d8976083172e5e79b4a0df7098a0d338e13943d6098f423a4c21723e7f10e
```

**Source-text identity proven = false; runtime tested = false; full-client parity = false.** The artifacts remain experiments. No original code/frame graft, frame rewrite, verifier relaxation, subset promotion or fabricated outer was used. The remaining barrier is literal synthetic identities and outer/rendering strict facts, plus unrecovered owner, biome and generic contexts.
