# Ninth-cycle render math source recovery — assignment 10/15

Evidence root: `decompiled/roundtrip-candidates/render-math-v9/`.

**PASS: 0 ordinary + 33 adapted identities from 2 complete source units.**

All 33 final classes MATCH under the unchanged `resolved-class-structure-v1` oracle. The final union gate exited **0**, with 0 MISMATCH, 0 ORIGINAL_MISSING, 0 UNRESOLVED and no errors. Coordinator admission is pending; the confirmed baseline remains **453**. Whole-client readiness remains **UNKNOWN**.

## Complete accepted source units

- `com/moonsworth/lunar/client/util/HRHHIHCRCCIORIOOIIHROOIIRHIOHH`: **1 adapted**; accepted H1, successful javac exit 0, complete outer/nested closure.
  Authored source SHA-256: `7298703bd87ae94b32a22668d14e056b4b87b8419416d7ad7fee5a4d9d1822fc`.
  Actual compiler-input SHA-256: `7298703bd87ae94b32a22668d14e056b4b87b8419416d7ad7fee5a4d9d1822fc`.
- `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR`: **32 adapted**; accepted H3, successful javac exit 0, complete outer/nested closure.
  Authored source SHA-256: `fe0b463f5dc93bfca265235d85ecc4882b3fb86f7889d1845fd1c718fe52e3fc`.
  Actual compiler-input SHA-256: `2fd5c417eb580deb66414cae15d7dfa054c9949b8d67bc48624f294104da8148`.

The interpolation family contains its outer class, 25 anonymous classes and 6 named nested classes. Every expected member is emitted, restored and gated. The lookup helper is a complete single-class owner. No nested subset is promoted from the failed H2 owner.

## Bounded compiler hypotheses and retained failures

| Hypothesis | Emitted | Compiler exit | Raw gate | Namespace gate | Frame gate | Admission proposal |
|---|---:|---:|---|---|---|---|
| H1 | 1 | 0 | 0 MATCH / 1 MISMATCH / 0 ORIGINAL_MISSING; exit 1 | identity no-op; raw bytes retained | 1 MATCH / 0 MISMATCH / 0 ORIGINAL_MISSING; exit 0 | complete scope |
| H2 | 32 | 0 | 0 MATCH / 0 MISMATCH / 32 ORIGINAL_MISSING; exit 1 | 16 MATCH / 16 MISMATCH / 0 ORIGINAL_MISSING; exit 1 | 24 MATCH / 8 MISMATCH / 0 ORIGINAL_MISSING; exit 1 | none; preserved mixed scope |
| H3 | 32 | 0 | 0 MATCH / 0 MISMATCH / 32 ORIGINAL_MISSING; exit 1 | 21 MATCH / 11 MISMATCH / 0 ORIGINAL_MISSING; exit 1 | 32 MATCH / 0 MISMATCH / 0 ORIGINAL_MISSING; exit 0 | complete scope |

H1 replaces the decompiler’s negative-guard/continue pattern with the positive guard witnessed by the original DCMPL/IFLE loop. Its sole remaining raw mismatch was a dead parameter in stack-map locals. Candidate-only pruning changes 2 frames and no non-stack-map bytes.

H2 introduces the new interpolation owner. Original NestMembers order witnesses the six named declaration blocks, moved byte-identically. Original class initialization NEW-to-static-field assignments witness the 25 anonymous identities. The actual compiler input uses `RenderMathV9Interpolation`; an explicit bijection restores all 32 type identities. Field and method names remain native. H2 retains 8 instruction-order failures after frame pruning.

H3 is the third and final material hypothesis: 24 source sites in 16 float/double methods across those 8 failed classes separate original-witnessed parameter stores from surrounding expressions. The original bytecode stores before operand loads; no constants or arithmetic operand order are changed. The complete 32-class source is recompiled. After namespace restoration, its only 11 mismatching classes are frame-only; candidate-only pruning gives 32 MATCH.

There are exactly **3 material target compiler invocations**, all exit 0, and **0 optional subset compilations**. Across them javac emitted 65 class versions. H2 is preserved in full and contributes no separate accepted entries. The final 33-class scope is a byte-identical union of complete passing H1/H3 outputs, not a new compilation or a trimmed mixed owner.

## Actual measured child invocations

| Kind | Count |
|---|---:|
| compiler-version | 1 |
| original-byte-disassembly | 1 |
| oracle-tool-compiler | 1 |
| adapter-tool-compiler | 1 |
| target-compiler | 3 |
| strict-oracle | 9 |
| candidate-byte-disassembly | 8 |
| namespace-restoration | 2 |
| candidate-input-snapshot | 3 |
| candidate-only-dead-local-pruning | 3 |
| **Total measured child processes** | **32** |

Nine strict oracle calls retain all reports and actual exits. Eight candidate javap calls plus one original javap call inspect bytes without loading target classes. The two tool compiles are distinct from the three target compiler hypotheses. There are no new fixture calls, target executions, delegation, Git operations or downloads. Read-only client calls and Node wrapper processes are outside this explicitly scoped child-process count.

The setup attempt through `python` failed with shell exit 1 because it resolves to a Windows Store alias. Its child exit is **unknown**. The exact retained diagnostic and wrapper timing limits are in `evidence/initial-observations.json` and `evidence/wrapper-provenance.json`. Node.js provided already-local evidence tooling.

## Compiler, suppliers and adaptation

Compiler: `C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe` (**17.0.19**), `--release 17`, UTF-8, `-g:none`, `-proc:none`, `-implicit:none`, explicit empty sourcepath. H1 uses an explicit empty classpath. H2/H3 use only the owned genuine declaration archive containing exactly these suppliers:

- `toxi/math/MathUtils.class` — SHA-256 `a78d39b5a51b35950867748a66cbc4bf642101d30f1a247d26c6f6704cdbbbdd`; donor `lunar-original.jar`.
- `lombok/Generated.class` — SHA-256 `c06c360b68ff84263faf2108427b9a76cecac033a274fd5d5472094f32f668d9`; donor `C:/Users/PC/.gradle/caches/modules-2/files-2.1/org.projectlombok/lombok/1.18.30/f195ee86e6c896ea47a1d39defbe20eb59cd149d/lombok-1.18.30.jar`.

Donor container hashes, CRC/length/member SHA readback, duplicate and multi-release rejection, ordered classpaths and declaration dependencies are retained. No selected target implementation or missing source parent is supplied from the original archive. Supplier Code/runtime references are outside the compiler-declaration closure claim.

Every class has an ordered raw → type namespace → member names → frames chain in `evidence/all-class-stage-chains.json`. H1 namespace restoration and all three member-name stages are native-byte identity no-ops with per-class audit rows and zero executable passes. Each namespace restore has a complete native canonical inverse/forward audit; every frame pass retains native per-class rows, including 21 byte no-ops in each interpolation trial. The accepted output uses 1 frame-adapted helper plus 32 namespace-adapted interpolation identities, so **none is classified ordinary**, including classes whose frame stage is a no-op.

The candidate-only frame tool does not read original code or frames, does not graft data, recompute frames/maxima, strip attributes or insert constant-pool entries, and preserves every non-stack-map byte. The unchanged structural oracle independently gates every emitted class at each actual stage.

## Exact proposed entries

Every entry below is adapted and belongs to a complete accepted source owner. `evidence/accepted-entries.json` and `RESULT.json` provide machine-readable bindings.

| Entry | Original SHA-256 | Final candidate SHA-256 |
|---|---|---|
| `com/moonsworth/lunar/client/util/HRHHIHCRCCIORIOOIIHROOIIRHIOHH.class` | `a14bb383f669b197ca912d8d7ff763523dccafb47bc78156e77f04bf02a969a5` | `af51c74f1d8016069432b10a2d370384f732ec3375d6e3ce27c3751f77238226` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$1.class` | `5aacbe670311778017f8c125bbd8c73c66ffbacfa5919440e9072ffc4c4ee404` | `06e3249ff90b7e0aa7fb70b1c4b4a9f02ca6ccf756cbdeb9409b133857483cff` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$10.class` | `1aec8484d6b6b2a52e0096645e79850f832270f5b89a721e9879d22f39805338` | `cd270cc5ca3ab94601ec10c589f189d71f19ce8aa031d21f057a8e7e01982d06` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$11.class` | `a0664a238fb62c787e42e37411ae7b6d67337a85e2b8e795fac23ce5b351540d` | `6d2e6363ae66ea6503de331c289c0a60571112c6bb9470a09ceff6d62dd78f8b` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$12.class` | `60ea06eea6e3f3225d0b02ff56c86d809fde951876a9b074359d394304da6cc5` | `82dd47b19244afb9c24955151da456c702b228f8e3620b00867772dcf9183405` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$13.class` | `526fe025242cf496314b2bb97dd3c1e30dbd16f879a088b42c783028bc8feb6e` | `813c6693c08a9bf7fb2672ffc2e8b9903765245a0dfd2c961992539a3e1eae36` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$14.class` | `477ebaadb385af2a3940c48ad8b5b53252d0c79d6532ae3d9479dc6cd6ca054d` | `cf51695203ad8fdf8be1d0bcfdac91925a587e99ccbf5d43464d4281c6c59490` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$15.class` | `576d5307c8fca98d092f32d4be12f27434eee667840a2bddff48d10ae21835db` | `fcd6599b371219cfe66d3dd2dde2fa527d64c6da26bd67853245bcb201d1e8d0` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$16.class` | `0e951476e18bea447391e8fa0dfbf6a3b612d20c56df03fea8f01b39413d408a` | `5a70dc90d72428e92c27ceb89518b7f37a7c9fb9db3ab62172d4f0847aec660b` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$17.class` | `97bc97f4b1c979ce792b507c0c4f70522f7075f18080460a805d4166d373f978` | `3343239bbba3b9f35564fe0fcca5344ca071656c9944f35f7402d1a1723f3f7d` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$18.class` | `bfda52bff85cc661a245d0becf4ed76aae356ec1eb2bc65bf10996fd84c22344` | `053f3867d43817ae25ec4fc037b3f273f61dee46213f0880af4a2d0714f375c8` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$19.class` | `db6858478885fe016016428546318988db21b53394be2f1578b4405aef08a80c` | `92b3ca154863a843485344f6222dc960c0c2910833800d5ff0a7569b3622cf89` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$2.class` | `76777dad371ff0c02a29173afde973544a4220283bfd0f4711b1cf30217515e1` | `d036f71e6cef23bff0014ecf53f763c25e155297d011d36ecc68e317f2886e0d` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$20.class` | `124756194d79472f99a977f86b8a18a119065fca42c0c028a270a4197e9b5363` | `541050dae5a9ca37096020a5943683fe4d101a0b3f9fa3b18ad369c9af5db218` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$21.class` | `f928ae2532af358a82dc2976ae97fbd1bd1a1e30606efa357f1991b772467249` | `a1282a0f12e46fc35da1158b33428745cc3f105ba213a9e16b1aa16acfff9118` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$22.class` | `2afc46881cc311c46103f0661020aeab4b75f82477db7e57cc26460ee72b5525` | `cd368f3811b1bc3d7e1a321673b0c2f530c9fb9f9f8868104d29a10a400c4b22` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$23.class` | `e6d7ba521f221e4ece61a5f6614e9334cf1758f5e7562106432f802b5ae12c44` | `679fb2b07a3e50f5fb9a94cd53aa0e3747ce5ae1b3266beb6c34bb2eb4a5bc3c` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$24.class` | `d377f00395472ac84180098aa02465ce564b97d352dc7be3503e4465f00d28d0` | `e346d0cf6b164145b5f87b3a46e68a5f7f5e05c327802de6176bf024756a809e` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$25.class` | `13701fb3cc1cf31788ee1c6a0cfbdd042e499aa169fdb072f97bc3690e2cf6bb` | `6f7f74cf710160feba8bf7e51e5ebf66ff566a929f3f96a064fdb83cb4a78b20` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$3.class` | `da562b7712e8baf01e9f1257d830dc914044b2ba0e3ffb6b268962c56a085303` | `4624779a5758c47039ddc5fafbc8e58b0e3b5de0a5cc3be9ed16d30d5797a321` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$4.class` | `f3faf448b3a6feb94783a54b213e300e697b345ae2e5a81b183ce71e6d8101c5` | `3f7a716351b181b8c13e040f01117ba3d5552018752b4b652e05db9f0f9d1628` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$5.class` | `881ff98b810ad4876c034c063a3303d76c23cd4dee9ff5e3d9d1579658978ac7` | `7c42a7d939cf69559d2f516b8455b11904b482096e989e9ad675c119f307561e` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$6.class` | `193b121349915dcb5afd5143986dd1d34e3b19d670a03ad921ab497a48d2b069` | `28225abe16d54ceac3d388bb03410eb04d76ffe9e2612eccf7c088cc4f6a8bcd` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$7.class` | `d45d0ec9727df38e3adfe1d5f443cddcbea4fc6871acd10b60cbe0cc2be210aa` | `453916aa4aac1cadaebb8f7563afc0cd9f27ed161b9a0910f2f2ce33d4ad06fb` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$8.class` | `823e4c8e3b1083ea48436644fb0a0c96580b6e6ce0a94087a5c44f1ef10acbd0` | `8c93fe6c6c5e65f986ec1a3d77dd113a38cde3014bf33e945b94dd77deef57e0` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$9.class` | `7206c8ff39528ddb6a21c78811627094bac4322689d9ee49cad50a9e0e4ba6f0` | `4a339c37f235970f0a1c85b952893af413a350e67981ee7cdae1d57312d4fe18` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class` | `6dd548b994057cb636791bcc60d9e73cafb9e11fdc3f82f757b8afea44fa7d5a` | `9174dd298fcf65661c45c3157570a3f88d2c403d838758b31408ce3f863264f4` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | `f9bfd3474174bd78d38156fa5504c495139f8a688372060d00fac271f24f7bb4` | `d31bd9ed8d8b53657d667db8d7b2955b6c6387faf88194766116acf6d9764aed` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class` | `f26cb3c16454e0ae19fb0aa31a35e14b45db790f53c0fa550f7623aaeae6c4a7` | `76ebd040b2c99db040f07c51e8fb83fe3000a38986bbaf6e4f808536de899fd1` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class` | `f8646065bf0c3232bcc74218008e91b02b2529c7402f12a7c2ff12e42586c2d9` | `f29d150149d6b66bafac6c7d19479c8ad180930e59c4b6e0ec6ca88143e9047c` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class` | `8ef370321d41bdac3c0d7682e258a1f705457f50feda60eec8cd90adaf441f37` | `a0af041d087970c1e965450fe58a0a9d743e0a65b9e15f8e2849ad44010dca21` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class` | `d91007f3eda8f5cbb808e4950ae6c7c5e89d6626202c0648c67aeb89ec71a6dd` | `c9abfffb3508bfdfe84560dbcc20ffbbfe7196c1a60e43d7e68f63af9da6b4d6` |
| `com/moonsworth/lunar/client/util/HIHIOORROORIICRIHCRIIHRRHIRHOR.class` | `c965ff7705ec90eff81f3eb8eb7b8f8235addaf2cc8ef42948b15744616588bb` | `02a89091bfdf3e4ed83ff19db1f0d1ed14a08646a615383fe93f98f0d77bdf2c` |

## Protected inputs, durable evidence and terminal seal

Original archive SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Unchanged oracle source SHA-256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

Final full strict report SHA-256: `1aa4410d2444a4baa7d9d40079a7ddb85e626ab0c58c6c3479d5d5a1bf9143da`.

`protected-hashes.json` records 652 observations (644 pin-stream and 8 retained initial shell observations), 518 unique resolved Windows paths and 198 external protected paths. Terminal checks found no external drift and no conflicting aliases. Own authored/versioned files are reported separately.

Initial README/reservation UI reads and early Node use remain late-pinned. JS self-pins follow interpreter/module loading. Generated tool binary hashes have after-only timing, separately from successful tool compiler commands and the namespace tool’s loaded-byte provenance. Missing exact wrapper timestamps remain unavailable. Current hashes do not prove earlier execution timing. See `evidence/temporal-qualifications.json`.

The reservation audit excludes all three ordinary v8 additions and all other reserved owners; prior bone failures are not reopened. No active peer tree is scanned. All writes are within the new candidate tree, matching Fabric document and own build prefix.

All nine full oracle reports remain uncompressed JSON, including original-only entries, failures, errors, limits and the oracle’s intrinsic first-40-differences cap. Complete raw, namespace and frame payloads are checked ZIP archives. The original selected closure and final 33-class union are also archived. All 273 build-prefix files, including compiled tool bytes, are retained and read back in `evidence/build-preservation.zip`; loose ignored class files are not the durable proof.

`inventory.json` is written last and covers every durable candidate artifact, every own build-prefix file, and `fabric-mod/docs/deobfuscation/roundtrip/RENDER-MATH-V9.md`, excluding only the inventory itself. Its terminal SHA-256 is printed by the successful seal and supplied in the handoff. It cannot be embedded in an inventoried artifact without a circular hash. No background work or further writes remain after the seal.

## Limits and baseline

- Strict structural identity under unchanged resolved-class-structure-v1 only; no original source text/comments claim.
- All 33 identities are adapted; no untouched javac/ordinary addition is claimed.
- H2 remains a preserved mixed 24-MATCH/8-MISMATCH owner and supplies no separately accepted subset. H3 recompiles its full 32-class closure.
- Raw H2/H3 temporary names yield ORIGINAL_MISSING before explicit namespace restoration; those complete reports are retained.
- Oracle differences retain the unchanged first-40-facts-per-class cap; unknown metadata remains UNRESOLVED. No unknown metadata occurred in the accepted scope.
- No JVM verification, target/client execution, behavior/native/pixel parity, complete runtime dependencies, resources, whole-client build, or whole-client readiness proof.
- Minimal supplier closure covers compiler-visible declarations only; Code/runtime references in MathUtils are not a runtime closure claim.
- First mandatory UI reads, earlier Node discovery, wrapper timing and generated tool binary pin timing remain qualified; no terminal hash is backdated.
- The 453 confirmed baseline is unchanged pending independent coordinator admission; 486 is only the arithmetic potential union after admitting these 33 disjoint adapted identities.

The arithmetic potential after independent admission is 486 total = 254 ordinary + 232 disjoint adapted. This is a proposal, not a new confirmed project measurement.
