# Apollo API v7 — one complete mixed response contract

Seventh cycle, assignment 1 of exactly fifteen; sealed November 29, 2026.

New identities: **1 ordinary + 1 adapted = 2**. Accepted complete source units: **1 mixed**, **0 wholly ordinary**, **0 wholly adapted**, **0 incomplete**. These are absent from all frozen **204 ordinary + 126 nonoverlap adapted = 330** identities and the exact **92 historical holders**. Concurrent cycle-seven additions are not used as a baseline and no cumulative cycle-seven total is claimed.

The unchanged strict comparison reports **selected=2 matched=2 mismatched=0 original_missing=0 unresolved=0 original_only=17430 errors=0 selected_scope=MATCH**, exit 0.

| Exact new identity | Qualification | Original SHA-256 | Final SHA-256 |
| --- | --- | --- | --- |
| `com/lunarclient/apollo/roundtrip/pagination/ApolloPaginatedResponse$ApolloPaginatedResponseBuilder.class` | Individually ordinary, compiler bytes unchanged | `f40ea0e5a45c728080d48e7abf807749352bf1c73ae047284bcb4de9e71c3b67` | `aab3e8588715cc8b8f62d6baeaa96ad2cc7bf0bd297f3b7be8272301801f9b7f` |
| `com/lunarclient/apollo/roundtrip/pagination/ApolloPaginatedResponse.class` | Adapted outer | `4b6e79648db638c641c376aaaa9cee2c587dfa837c0725b73419ac4394af8c82` | `634955880cea0c165f4490db6d0f4918f7d35b88b60fe867f3d22081e8f4c8c5` |

## Source closure and new work

The single source is `sources/com/lunarclient/apollo/roundtrip/pagination/ApolloPaginatedResponse.java`, SHA-256 `6f4a40cacf2fd5749b93cb224c2945e45b5a28289784a763c60fa53821fd8a70`. The class owns the generic paginated response state, inherited response-builder linkage, page/total-page/elements accessors, `combine(UUID,List<T>)` contract, `isLastPage()`, and the entire nested abstract fluent builder with bridge methods. Its original and emitted closure is exactly the two entries above. No anonymous, nested, synthetic class or method is omitted.

Prior v2/v3/v4/v5/frame-v5/v6 dispositions were read before selecting this previously unaccepted contract. The v1 note was also read during final review. Current-byte screening covered **127 source closures** across API, command, player, world, module and roundtrip response paths: 72 frozen-baseline exclusions, 31 neighboring implementation/runtime exclusions, 12 neighboring value exclusions, 9 unsupported contract-metadata boundaries and 3 prior supported-parser failures. Every screened source and original nested closure, source/class SHA and unsupported attribute location is preserved in `evidence/screening.json` and the final disposition file. There are no top-level original-only owners without corresponding raw sources in this screened area. This is not a search of every package in the repository.

Two of the three prior supported-parser failures, `StopwatchModule` and `AbstractApolloPlayer`, retain prior Deprecated-attribute discrepancies; no annotations or attributes were stripped. Command/player interfaces, `ApolloRequest`, `PingResponse` and other unsupported type-annotation paths were screened and not retried. Unsupported metadata is UNRESOLVED, not evidence it is the only difference. Common/util/options/protobuf and neighboring runtime implementations were not selected.

The material new hypothesis applies the existing unchanged `PruneDeadFrameLocals` compact stage uniformly to the **complete previously unadapted response closure**, using authenticated saved successful javac output. It is a new adaptation measurement, not an old compiler/oracle replay or a fresh source compiler experiment. **Target compiler hypotheses used: 0/3; optional final registered compiler subset: 0/1.** New target compiles: 0. Helper compiles: 0. Old fixture suites replayed: 0. No ordinary coordinator manifest or fabricated registered record was created. The ordinary identity is manually qualified authentic javac carry plus a new strict comparison, and its enclosing source is mixed.

## Authentic compiler carry and retained failures

The old `apollo-public-v3/typed-helpers` compilation used actual installed **javac 1.8.0_492**, compiler SHA-256 `37bd5f9042329bf7f4e8988f44c8b24dc1902d4f3799b9cd7638691fc7773a30`; it exited 0. The saved compiler arguments specify `-source 8 -target 8 -proc:none -implicit:none -encoding UTF-8 -g:none`, an empty sourcepath, and the genuine local original JAR plus Lombok 1.18.30. Processing is disabled. The current compiler executable/dependency hashes match the historical command receipt.

Before extraction, **all 219 artifacts** in the prior terminal seal were checked. The full original saved report SHA-256 `fe04630c3ac7aa022b238826d9bb6d1a93074a5058e2adbeb8603a80fbab89a7` agrees with the sealed historical trial. All **50 emitted classes** agree with its selected results and exact saved inventory; all **20 source snapshots** agree with their saved source hashes. The entire 50-class scope and 20 sources are archived here, with the full selected historical report, compiler arguments/specification, source snapshot, logs and all failures. Raw/current/saved source hashes agree for the selected source. No selected original code was substituted as candidate output.

That historical full strict scope **remains failed**: 50 selected, 39 MATCH, 7 MISMATCH, 4 UNRESOLVED. Its compiler succeeded; its strict result did not. The selected outer's original failure is retained: `isLastPage()` frame table `[[250,9,[],[]],[1,10,[],[[1]]]]` versus compiler `[[0,9,[],[]],[1,10,[],[[1]]]]`. The builder's matching fragment was not counted as a complete source until this new entire-closure qualification.

## Adaptation and preservation

Installed **JDK 21.0.11** ran the existing precompiled unchanged pruner and verifier with pinned genuine ASM 9.8 archives. The pruner source SHA-256 is `432f66bdacc0020f0f712e40c72fcb3b8399a9119f7d2e5d7127a6ecccca70b6`; unchanged verifier source SHA-256 is `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. Exact source/tool/archive/JDK/dependency/command/class hashes are in the receipts and accepted-entry bindings. Existing generic code is consumed read-only.

One pruner invocation exited 0 and preserved both outputs: **2 changed frames / 2 pruned slots** in the outer, **0/0** in the byte-identical builder. Both raw and entire-stage archives retain the no-op builder stage. Adaptation receives candidate bytes, owner/SHA expectations, and the unchanged tool source; it never receives the original archive/code/frames. There is no constant-pool insertion, metadata graft/removal, hierarchy lookup, COMPUTE_FRAMES or COMPUTE_MAXS.

Independent readback checks class/report/source bindings, every original hash, exact complete output sets, compressed/full/compact report correspondence, and **byte-identical constant pools, instructions, maxima, exception tables and all non-frame bytes** across the stage. Only frame-table payloads and enclosing lengths may differ. Five new binding rejection checks cover missing nested output, an extra owner, altered selected bytes, a wrong source snapshot hash and falsely labeling the adapted outer ordinary. These checks do not replay old fixtures or execute targets.

Two new evidence-checker attempts failed before final readback: one mishandled the existing historical `original_only_count` projection field; another assumed archive iteration order. Both failed exact checker sources, complete stdout/stderr and exit 1 are retained. The corrected readback passes. No compiler, pruner or oracle was rerun because of these checking errors. No new target compiler, adaptation or strict failure occurred.

## Invocations and durable handoff

Actual workflow commands, from the repository root:

```powershell
node decompiled/roundtrip-candidates/apollo-api-v7/audit.cjs prepare
node decompiled/roundtrip-candidates/apollo-api-v7/carry.cjs
node decompiled/roundtrip-candidates/apollo-api-v7/stage.cjs
node decompiled/roundtrip-candidates/apollo-api-v7/verify.cjs # failed projection check, retained
node decompiled/roundtrip-candidates/apollo-api-v7/verify.cjs # failed ordering check after correction, retained
node decompiled/roundtrip-candidates/apollo-api-v7/verify.cjs # corrected saved-evidence readback, passes
node decompiled/roundtrip-candidates/apollo-api-v7/finalize.cjs
node decompiled/roundtrip-candidates/apollo-api-v7/seal.cjs
```

Shell redirections and exact expanded JVM argument arrays/working directories/start/end/exits are retained in `evidence/invocations.json` and `evidence/adapted/*.command.json`. There are **six** new JVM process invocations: two version queries, two disassemblies, one pruner and one strict comparison. All exit 0. Preparation's initial stdout was captured in the external tool transcript, not a separate raw stdout file; durable screening JSON retains its facts. The initial preparation helper's exact one-line subsequent Buffer-write fix and timing qualification are preserved; failed helper source snapshots are retained. No missing historical configuration JSONL stream was reconstructed or newly labeled verified.

Durable artifact map:

- `accepted-entries.json`: exact ordinary/adapted identities and complete source/compiler/stage/oracle SHA chains.
- `evidence/carry/`: all 50 historical emitted classes and all 20 snapshots in safe ZIPs, complete compressed historical report, selected raw closure, full logs/specs and provenance.
- `evidence/adapted/`: full two-class output ZIP, pruning report, complete compressed strict report, compact projection, verbose original/candidate disassembly and all new JVM command receipts/logs.
- `evidence/preservation-readback.json`, `failure-index.json`, `source-dispositions.json`, `helper-source-history.json`, `invocations.json`: readback, every failure, boundaries and invocation qualifications.
- `protected-hashes.json`: exact before/after protected-input pairs, capture times and unchanged status.
- `inventory.json`: terminal repository-relative forward-slash SHA-256/length inventory of every durable owned artifact plus `fabric-mod/docs/deobfuscation/roundtrip/apollo-api-v7.md`, excluding only the inventory itself. No optional manifest exists.

Only this new candidate subtree, its new matching Fabric document and unique disposable `fabric-mod/build/apollo-api-v7-proof/` staging were written. Every build class stage is preserved in safe durable ZIPs and every report is durably copied or losslessly compressed. The staging directory is disposable, is not a second durable evidence set, and is not included in the durable inventory. No ignored durable log or failed attempt is omitted.

## Timing, boundaries and terminal state

Initial before-hashes precede current-byte class screening and all new measurements; a few explicitly identified read-only document/helper/index previews preceded initial capture. Supplemental before-hashes precede reading saved compiler bytes/full reports and all new JVM invocations. These are current preservation checks, not retroactive before-hashes for the historical compiler run. Current JDK runtime libraries are pinned before new use; no historical JDK-library pre-run hash is invented. Node/helper snapshots that lack pre-execution self-pins are expressly after-only or transcript-derived as recorded. Exact process timestamps are evidence, not a time forecast or runtime performance result. Unsearched dependency locations remain unsearched; no new dependency discovery was needed.

Acceptance proves only unchanged **resolved-class-structure-v1** equality. It does not prove raw class-byte equality with the original, source text identity, JVM verification, external linkage, scheduler/transport semantics, complete behavior or runtime integration. The 17,430 original-only entries in this comparison remain unverified. Original archive SHA-256 remains `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. No Git command, delegation, network/download, client/target loading or execution, shared/historical edit, annotation stripping, original-code/frame copying, oracle weakening or background mutation occurred. All child work is synchronous and complete; no background mutations remain. The terminal inventory SHA-256 is returned separately after final readback to avoid a circular self-hash.
