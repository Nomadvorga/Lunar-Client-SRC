# Task44b — independent Apollo API audit

**QUALIFIED PASS. Recommend coordinator admission of 9 adapted identities in 5 complete source units, with the qualifications below. No admission or reservation change was made.**

## Current file integrity

Task43's complete package seal and the historical candidate seal were independently checked with the existing unchanged seal verifier. Pre/post hashes preserve 561 files across Task43, Task42, the relevant historical candidate/review/build and the admission directory. All 85 pre-native source/tool/executable/platform/classpath pins were rechecked after measurement. These are current integrity observations, separate from historical provenance or structural equality. The successful attempt is sealed by attempt-03/inventory.json; the root inventory.json covers both authorized 44b trees, including preparation failures and this complete handoff.

## Original raw provenance diagnosis

The historical h1.cjs writer, line 8, JSON-stringifies every non-string; line 39 passes each emitted Buffer to it. Each of the nine durable raw files is an exact Node Buffer JSON envelope. I checked the two keys, Buffer type, array and every integer byte in [0,255], decoded it, and independently reserialized that Buffer with the defective JSON.stringify formatting. The reproduced JSON equals the malformed file byte-for-byte. The malformed archive members also equal those files.

All nine decoded payload lengths and SHA-256 values equal saved H1 compiler inventory rows, the saved all-prefixed build archive, live original build outputs, Task43 reconstructed/fresh raw outputs and this audit's fresh isolated compile. The four-builder adaptation is a separate transformation and does not explain the JSON serialization failure. The nine original-inspection-only snapshots also contain Buffer envelopes; their decoded values match original JAR members. No old file, archive, seal, hash or receipt was changed.

## Full owner closures and current reservations

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Original class count: 17432. Original class metadata (owned InnerClasses/NestMembers graph) and every owner-prefixed ZIP member agree on five complete owners: BodyOptions 2, CloakOptions 2, CosmeticOptions 1, HatOptions 2 and PetOptions 2. Their disjoint union is exactly the nine selected original/raw/adapted identities. No partial owner is proposed. Full member identities and hashes are in attempt-03/evidence/static-provenance.json and result.json.

Task42's refreshed snapshot is bound to admission016, not admission017. I rehashed its 162 input pins, checked the admitted identity sets, verified admission017's predecessor/contribution references, and appended its four unique ordinary rows. The current set is **335 ordinary + 332 adapted = 667**, with zero candidate identity or owner overlap. Current admission017 SHA-256: `48e597891fecb0a3774ef3c138be770a1663747d6f0271e8e85d0150ffcc0d20`.

The nine Apollo entries exactly equal Task42's remaining pending proposal; all five owners are still reserved. The reservation overlap is the proposal itself, not competing work. Other explicit pending proposal overlap is zero. Task42 also retains nine missing terminal handoffs; their absence is not proof of owner availability. This audit does not consume or release that reservation. Admission017 remained the current terminal record at finalization.

## Independent isolated compilation and adaptation

Five unchanged source/compiler-input files were copied and verified against historical and Task43 hashes. Real installed JDK8 javac 1.8.0_492 was invoked once with the same source/options profile: `-source 8 -target 8 -proc:none -implicit:none -encoding UTF-8 -g:none`, the five explicit files, an empty sourcepath and only genuine Lombok 1.18.30 as target classpath. Paths to byte-identical source copies and the Lombok supplier, the empty sourcepath, and output directories were relocated to the exclusive 44b trees. Compiler flags and argument order match the historical profile. JDK8 default boot/ext/endorsed lookup was inventoried; all available JRE library archives and extension/endorsed/classes directory inventories were pinned before measurement and rechecked. Selected implementations are absent from the supplier/platform archives. The original target JAR was never on target javac's classpath.

Fresh javac exited 0 and emitted exactly nine real major-52 classes. All nine raw hashes independently reproduce H1. Both unchanged verifiers preserve the full raw failure: **5 MATCH / 4 MISMATCH**, with only four builder build() StackMapTable discrepancies.

The unchanged candidate-only PruneDeadFrameLocals source hash is `432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6`. Its uniform-compact-v1 snapshot/prune invocation received fresh compiler bytes, their snapshot and its source only; no original classes or frames were supplied. It changed exactly four classes, four frames and four local slots. All nine adapted hashes equal the historical adapted inventory and Task43 outputs.

The unchanged AuditFrameBytes helper was compiled independently and run for every one of the nine raw/adapted pairs. All passed: constant pools, opcodes, method identities and every non-frame byte were preserved. Current verifier hash: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`. Historical verifier hash: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. Both independently report **9 MATCH / 0 MISMATCH / 0 unresolved / 0 missing / 0 errors** for the entire adapted scope.

| Scope / unchanged verifier | Selected | MATCH | MISMATCH | Exact report SHA-256 |
| --- | ---: | ---: | ---: | --- |
| raw / current | 9 | 5 | 4 | `c057809c7d325a12f17b7123c1bb288ca2eb3d10397eba193b760cdde7809ceb` |
| raw / historical | 9 | 5 | 4 | `94b9bc407fa99d6b36f617016c464a36c9cfdb457c134975ca3650714f1f235d` |
| adapted / current | 9 | 9 | 0 | `f73a69c731fcb38203c5cb2bfd48e511184d791f53614c1ddb4338a4ffcf3aa8` |
| adapted / historical | 9 | 9 | 0 | `b5a0d5116625ae30789f85bca4071ab7ff5834e23ca4e03e6611d93a886579d1` |

## Exact original and replayed hashes

All entries below are relative to com/lunarclient/apollo/module/cosmetic/options/.

| Entry | Original SHA-256 | Fresh raw SHA-256 | Fresh adapted SHA-256 |
| --- | --- | --- | --- |
| `BodyOptions$BodyOptionsBuilder.class` | `5e08cdf70534f7372570970e263b13c5e70f61b217491310d770f3452ccd4890` | `024325715a62354688b331c9a76aa92ff6ad3845232ce2700de2f1f18a4508e0` | `25f8b259d6df89b1b1e3f7f21d5d1c1a135f7f0e3b74630ff92af7ff2628e918` |
| `BodyOptions.class` | `50b8aaa1f33127aa9acf9218d88abc2785b5a2ddc284baf7b4689624f068cb94` | `7de7a408e89a9c93694ca748f362faac300f0e70bdbc81b0d2343ff864cf5259` | `7de7a408e89a9c93694ca748f362faac300f0e70bdbc81b0d2343ff864cf5259` |
| `CloakOptions$CloakOptionsBuilder.class` | `3dcac7f2a0ca140d8b384cd20874996dda83b70d72098c31b683b6fd03f121ea` | `83cfd9428f57f23ddd7e5f4d4da2959df39aea8b3f9bc4cbe2642ff7ec5c0017` | `daa305d5c033e1617e7f9db8109a8872edddec6a028ac53b9268b3202fc2629e` |
| `CloakOptions.class` | `2e773ab388588bd88c99ba144c2a6f4ee07d3f85579753a1e6687cf8077f0de2` | `0aaeca3f8ca0160b191e60154b03fd46db43d45cf04dafea013057d1456fe124` | `0aaeca3f8ca0160b191e60154b03fd46db43d45cf04dafea013057d1456fe124` |
| `CosmeticOptions.class` | `190fa4afe72807627628b39bc509ab8076f1f0312c43f339f2d49dac79a24458` | `0c1516c218504a1c275f77329daa824afe9a1ac3129fe7a40108c40cfc4878d5` | `0c1516c218504a1c275f77329daa824afe9a1ac3129fe7a40108c40cfc4878d5` |
| `HatOptions$HatOptionsBuilder.class` | `76b60f0b1bc8ceee36f938ad3186427f741823beb2b298b43f306a485d47eea2` | `3f22a15e756ddf1a37cd4599bee5a6eb5fa383a10cc6d2f927a7c584833500df` | `490b2820c374c18cb274747abb8e03f0f54b4a2b615acf347d1ebe97fb05b865` |
| `HatOptions.class` | `211262e4c8dcc1f1e5fa429a31c93d9c78ac6826845afdf3016cdc7216b13f32` | `6d14e4d2774ab577878f9ec48cb0c880dadf81b00ce12394cf35507f686cbb33` | `6d14e4d2774ab577878f9ec48cb0c880dadf81b00ce12394cf35507f686cbb33` |
| `PetOptions$PetOptionsBuilder.class` | `6f60f8fd497bebe821db8f2330ed22c02bcce3fb099751647b1052e75f4cc5b9` | `fae57922a3c7a5e086210a7b49a122cc3d5d296ff08f9c81f0c6ddbf42ee203a` | `7f10a3f0ac86f5e1ed139900e1acc75d9ce321490715daff318386172d812706` |
| `PetOptions.class` | `f6094c46c1a04208c1fd9d394f0c06fc1eb9374fb11e4e9022a60956edabdd73` | `3c520e469daa8e0351882db1f1b4eda171cc0428187799f6de481bc56acdadb5` | `3c520e469daa8e0351882db1f1b4eda171cc0428187799f6de481bc56acdadb5` |

Only 0 of nine selected adapted files are byte-identical to original JAR members. Structural MATCH is not a byte-identity claim. Full source hashes, malformed raw hashes, input pins, executable hashes, archives/member digests, exact command arguments, timestamps, numeric exits, stdout and stderr are retained under attempt-03/evidence/.

## Executed commands and receipts

From D:/projects/Lunar-client-crack:

1. `node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs prepare`
2. `node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs measure`
3. `node decompiled/agent45-wave2/44b-apollo-api-audit/audit.cjs finalize`

There were 19 Java/javac processes: two version queries, one target compile, one helper compile, one candidate snapshot, one candidate prune, four full-nine strict comparisons (both tools on raw and adapted), and nine independent byte audits. Complete pre-execution input pins and actual receipts/logs are in attempt-03/evidence/processes/ and attempt-03/evidence/commands-actually-run.json. Java option/classpath injection variables were cleared; child temporary output was directed to the owned build scope. Three new binary archives were fully read back with size/CRC/member-byte verification. No native measurement was silently rerun.

## Recommendation, qualifications and runtime unknowns

- Historical malformed raw files/archives and original-inspection snapshots remain malformed and unchanged; fresh evidence is an addendum, not retroactive validation.
- Both raw full-nine verifier scopes deliberately retain 5 MATCH / 4 MISMATCH. Four builder StackMapTables require unchanged candidate-only uniform-compact-v1 adaptation.
- All nine remain proposed as adapted in five complete source units; unchanged output bytes in five members do not authorize partial source-owner promotion.
- Task42 snapshot covers 663 through admission016; this audit independently appends the four admission017 rows and verifies disjointness against 667. Nine explicit pending reservations are this proposal itself. Its nine missing terminal handoffs remain unresolved; their absence does not authorize selection from unfinished assignments.
- Current pre/post hash integrity is separate from original historical execution timing. Pin observations do not retroactively establish historical first-read protection.
- Structural equality under resolved-class-structure-v1 is not original byte identity, original source-text identity, full JVM verification, runtime/linkage equivalence, standalone buildability or whole-client readiness.

The recommendation preserves the existing 0 ordinary + 9 adapted whole-source-unit classification. If the coordinator admits this complete contribution, its arithmetic projection is 335 ordinary + 341 adapted = 676; this is **not an admission record**. Reservation consumption and the append-only admission remain exclusively coordinator actions. Keep the old malformed package and Task43 addendum as historical evidence.

New proof obtained: independent defect reproduction, raw/source/compiler provenance replay, full original closures, current 667 disjointness, both unchanged structural verifiers, and all-nine independent byte preservation audits. No target/client/native library execution, network, private data, nested agents, installs, shared writes or edits to the old sealed44 tree occurred. Runtime behavior, linkage, original source-text identity, standalone buildability and whole-client readiness remain UNKNOWN or unproven.

Documentation observation: Task43 has no README.md at its root or in attempt-02. Its required result and detailed report, plus the wave README and deobfuscation README, were read.

## Preparation history and root seal

Two failed preparations are retained. Attempt 01 stopped because the historical candidate inventory includes the shared documentation file fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v10.md, which was omitted from the explicit read-only seal scope. Attempt 02 stopped because the audit directory walker did not accept that file root. Both failures occurred before Java/javac execution. Their failure receipts, exact script versions and the initial protected-file snapshot remain in evidence/ and attempt-02/evidence/. No historical file was repaired or overwritten.

Attempt 03 corrected only this audit harness, then completed the sole target compiler invocation and all 19 Java/javac tool processes. Its pinned script, measurements, receipts, raw 5/4 failures, adapted 9/0 results, byte audits, sources, tool copies and both output stages remain sealed. This root report clarifies the relocated-path wording in the unchanged sealed detailed report.

The root result.json carries the explicit recommendation, separate integrity/provenance/structure/runtime layers, full per-entry hashes, exact owner closures and all qualifications. The root inventory.json covers every file in both exclusive 44b scopes except itself, including its nested attempt inventory. No pre-existing file in these scopes was overwritten, and no file outside them was written.

Root publication: `node decompiled/agent45-wave2/44b-apollo-api-audit/finish.cjs`. Final read-only verification: `node decompiled/agent45-wave2/44b-apollo-api-audit/finish.cjs --verify`. This root wrapper adds no target compiler, verifier, adapter or class execution.
