# Task 43 — Apollo API raw provenance repair

Status: **new raw/compiler/adapter provenance established; fresh adapted strict 9/9 MATCH; zero admissions.**

## Scope and finding

The independent audit of apollo-api-v10 correctly found that all nine durable raw files and raw-archive entries disagree with the H1 compiler inventory. This attempt identifies and proves the cause: the historical `h1.cjs` writer at line 8 serializes every non-string with `JSON.stringify`, while line 39 passes a Node `Buffer` read from each compiler emission. Thus its durable `.class` files contain JSON `{"type":"Buffer","data":[...]}`, whereas the inventory hashes actual compiler bytes. This is not the expected four-builder frame adaptation.

All nine JSON envelopes were independently parsed with byte-range validation. Their decoded payloads exactly match the saved H1 compiler-output inventory, matching `h1-raw/` members of `all-prefixed-build-files.zip`, and the live old build tree. Historical malformed archive members exactly match the malformed historical raw tree. The complete per-entry evidence is in `evidence/raw-provenance-reconciliation.json`; recovered historical payload bytes are separately saved under `reconstructed/historical-h1-raw/`. Neither the old candidate nor its seal/review/build was edited. Before/after hashes confirm 232 historical files unchanged.

## New isolated reproduction

Five unchanged CFR source units (BodyOptions, CloakOptions, CosmeticOptions, HatOptions, PetOptions) and their exact compiler-input copies were forked into this owned tree. The complete nine-class closure includes the four nested builders. Sources are byte-identical to their saved source/input hashes. No method body, name, descriptor, source text or historical hash was changed. Only bounded historical evidence, four unchanged analysis-tool sources (including both verifier versions) and four existing local JAR suppliers were copied; see `evidence/fork-manifest.json`.

The installed Temurin JDK8 javac 1.8.0_492 was invoked once with `-source 8 -target 8 -proc:none -implicit:none -encoding UTF-8 -g:none`, an empty sourcepath, only genuine Lombok 1.18.30 on the target classpath, and the five explicit compiler-input files. Default JDK8 platform/ext/endorsed lookup was inventoried. Target implementations and the original JAR were excluded from that compiler classpath. Toolchain executables, platform files, source inputs, dependency archives, original JAR and verifier/pruner bytes were hashed before native measurements; all pre-native pins were checked again afterward. Java option injection environment variables were cleared for recorded child processes.

Fresh compiler exit: **0**. All nine fresh raw hashes reproduce H1 exactly. Unmodified strict verifier raw result: **5 MATCH, 4 MISMATCH, 0 unresolved, 0 missing, 0 errors** (exit 1, expected). The four differing facts are the builder `build()` StackMapTables. The unmodified candidate-only `PruneDeadFrameLocals` tool, uniform-compact-v1, received only fresh compiler bytes, its input snapshot and its source; no original classes or frames. It changed 4 classes, 4 frames and 4 local slots. All nine independent AuditFrameBytes checks passed with constant pools, code and every non-frame byte preserved.

Fresh adapted strict: **9 MATCH, 0 MISMATCH, 0 unresolved, 0 missing, 0 errors** (exit 0). All nine adapted hashes reproduce saved adapted output exactly. Raw-to-adapted preservation strict retains the expected 5/4 split. Five new ZIP archives preserve sources, compiler inputs, reconstructed historical raw, fresh raw and fresh adapted outputs. Both Node CRC/member/hash checks and a separate .NET ZipArchive readback passed. These are actual binary class bytes, not JSON envelopes.

| Entry (cosmetic/options/) | Raw SHA-256 (fresh = H1) | Adapted SHA-256 (fresh = saved) |
| --- | --- | --- |
| `BodyOptions$BodyOptionsBuilder.class` | `024325715a62354688b331c9a76aa92ff6ad3845232ce2700de2f1f18a4508e0` | `25f8b259d6df89b1b1e3f7f21d5d1c1a135f7f0e3b74630ff92af7ff2628e918` |
| `BodyOptions.class` | `7de7a408e89a9c93694ca748f362faac300f0e70bdbc81b0d2343ff864cf5259` | `7de7a408e89a9c93694ca748f362faac300f0e70bdbc81b0d2343ff864cf5259` |
| `CloakOptions$CloakOptionsBuilder.class` | `83cfd9428f57f23ddd7e5f4d4da2959df39aea8b3f9bc4cbe2642ff7ec5c0017` | `daa305d5c033e1617e7f9db8109a8872edddec6a028ac53b9268b3202fc2629e` |
| `CloakOptions.class` | `0aaeca3f8ca0160b191e60154b03fd46db43d45cf04dafea013057d1456fe124` | `0aaeca3f8ca0160b191e60154b03fd46db43d45cf04dafea013057d1456fe124` |
| `CosmeticOptions.class` | `0c1516c218504a1c275f77329daa824afe9a1ac3129fe7a40108c40cfc4878d5` | `0c1516c218504a1c275f77329daa824afe9a1ac3129fe7a40108c40cfc4878d5` |
| `HatOptions$HatOptionsBuilder.class` | `3f22a15e756ddf1a37cd4599bee5a6eb5fa383a10cc6d2f927a7c584833500df` | `490b2820c374c18cb274747abb8e03f0f54b4a2b615acf347d1ebe97fb05b865` |
| `HatOptions.class` | `6d14e4d2774ab577878f9ec48cb0c880dadf81b00ce12394cf35507f686cbb33` | `6d14e4d2774ab577878f9ec48cb0c880dadf81b00ce12394cf35507f686cbb33` |
| `PetOptions$PetOptionsBuilder.class` | `fae57922a3c7a5e086210a7b49a122cc3d5d296ff08f9c81f0c6ddbf42ee203a` | `7f10a3f0ac86f5e1ed139900e1acc75d9ce321490715daff318386172d812706` |
| `PetOptions.class` | `3c520e469daa8e0351882db1f1b4eda171cc0428187799f6de481bc56acdadb5` | `3c520e469daa8e0351882db1f1b4eda171cc0428187799f6de481bc56acdadb5` |

## Commands and exact evidence

The task ran:

1. `node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs prepare`
2. `node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs measure`
3. `pwsh -NoProfile -File decompiled/agent45-wave2/43-apollo-api-repair/independent-archive-readback.ps1`
4. `node decompiled/agent45-wave2/43-apollo-api-repair/repair.cjs finalize`

Exact argv, executable hashes, working directories, timestamps, numeric exits and complete stdout/stderr are retained in `evidence/processes/` and `evidence/commands-actually-run.json`. There were 19 native measurements: two version queries, one target compile, one helper compile, one candidate snapshot, one candidate prune, nine byte audits, and four strict invocations. No measurement was silently replayed. The fresh compiler argfile and expanded arguments are `evidence/fresh-javac.args` and `evidence/fresh-expanded-arguments.json`. A separate historical-verifier adapted run also passed 9/9 using exact historical verifier SHA-256 cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991; its report is `evidence/fresh-adapted-historical-verifier-strict.json`. Current verifier SHA-256 is 89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87. Preparation attempt 01 stopped on that version boundary before any native measurements; its copied inputs and failure receipt remain at the owned root. See `evidence/verifier-version-boundary.json`. Source/dependency/platform pins are in `evidence/pre-native-input-pins.json`. Strict reports are `evidence/fresh-raw-strict.json`, `evidence/fresh-adapted-strict.json`, and `evidence/fresh-preservation-strict.json`. Exact new files and their hashes are in `evidence/changed-files.json` and `evidence/terminal-inventory.json`; only this owned tree and its matching owned build tree were written.

## Qualifications and next action

**No admission or reservation edit was made.** The latest pinned ledger snapshot is admissions-016 (331 ordinary, 332 adapted, 663 total). The saved reservation gate still marks these five owners/nine identities as pending or reserved. This task does not reconstruct the complete admission chain, claim globally fresh disjointness, or infer reservation release from absence in an admission. The coordinator must reconcile the reservation against the current append-only ledger and independently review this separate evidence package before deciding any admission. Keep the old malformed package and its audit unchanged.

The result proves a bounded structural source/compiler/adapter chain under the unchanged resolved-class-structure-v1 policy. Four builders still require candidate-only frame adaptation, and all five complete source units remain a pending adapted proposal. This does not prove byte identity to original classes, original source-text identity, JVM class verification, runtime/linkage behavior, standalone dependency closure, or whole-client readiness. No target classes, client, native libraries or services were loaded/executed; no network, nested agents, dependency installation, Git operation or shared edit occurred. Current input pins and before/after hashes are not retrospective proof of the old session's timing. Whole-client readiness remains **UNKNOWN**.
