# Apollo runtime v7 — one complete adapted scheduler support closure

November 29, 2026. Seventh cycle assignment 3 of exactly fifteen.

**New ordinary: 0. New adapted: 1. New complete source units: 1.**
The sole accepted entry is `com/lunarclient/apollo/roundtrip/ApolloRoundtripManager.class`.
It is absent from the frozen 204 ordinary / 126 adapted / 330 union and the exact historical 92-holder exclusion list. Concurrent v7 work is not a baseline input.

The actual installed JDK8 javac compiled this genuinely new implementation closure once with `-source 8 -target 8 -proc:none -implicit:none -encoding UTF-8 -g:none`, an empty sourcepath and only the protected original JAR plus local Lombok 1.18.30 as classpath. Compiler exit 0; emitted exactly one class. The complete class includes its synthetic `lambda$registerListener$0` method, with no extra nested/anonymous classes. Source repair is the single raw UncertainFuture cast at Map.put, restoring erased covariance without adding an instruction; original disassembly justifies the direct argument put. Exact raw/repaired sources, snapshots and repair are preserved.

| Stage | Compiler exit | Strict exit | Selected | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| New hypothesis 1, javac output | 0 | 1 | 1 | 0 | 1 | 0 |
| Existing candidate-only generic dead-local adaptation | — | 0 | 1 | 1 | 0 | 0 |

Original class SHA-256: `d22e04a8098ec12c27cde14c2ba8a517283559f28ce3578d12e2ead22e3d8ab8`.
Compiler output SHA-256: `cfd2a40f400b55162f4fc2851313e71d5a116858eeae6076b9ea6a7438c62bd5`.
Final adapted SHA-256: `459e9484755f2d60a6ee10bdd0f694b5466e611fb906e964f279cdc6aae1f6fc`.

The raw selected scope fails on two StackMapTable facts, in completeFuture and the timeout lambda. Its complete report and output remain archived. The unchanged existing PruneDeadFrameLocals compact adaptation changes 4 frames / 12 slots. It derives liveness only from candidate instructions, receives no original archive, inserts no constant-pool entries and preserves all non-frame bytes. The helper report and an independent inspection-only byte projection both check preservation of constant-pool bytes, method instructions/maxima/exceptions and all other metadata. The unchanged strict oracle then reports selected=1 matched=1 mismatched=0 unresolved=0, exit 0. This is adapted evidence, never an ordinary coordinator record; no manifest was created.

One target compiler hypothesis of at most three was used. No optional final passing-subset compilation was needed; no historical compiler, transformation, oracle trial or fixture was replayed. The initial trial wrapper failed after the compiler and strict comparison completed because its helper did not export zlib. The unchanged failed driver, exact location, observed diagnostic, exit 1 and separate read-back recovery are retained. No compilation/comparison was repeated. There are no failed target compiler invocations; the raw strict scope and wrapper failure are explicitly retained.

Protected ApolloModule and ApolloStatsThread were already adapted MATCH in v6 and were not recompiled. StatsManager's byte-identical declaration-order failure and AbstractApolloPlayer's Deprecated mismatch are carried without retry or metadata stripping. VersionManager was inspected as bytes, then excluded after discovering its historical v5 failure, including the synthetic switch-class fragment. Its old output was not compiled, transformed, compared or counted. All nonbaseline player/module implementation closures screened with unsupported type annotations stay UNRESOLVED without a trial. API/interface contracts, common/options/util values, event payloads, configuration targets and protobuf failures belong outside this selection. ApolloManager is not selected: Configurate ABI is absent from the original archive; external locations were not exhaustively searched.

Dependency boundary: genuine original-JAR bytes supply ApolloRequest, ApolloResponse, ApolloPaginatedResponse, ApolloPaginationManager, UncertainFuture and ApiResponse ABI. These are not replacement outputs and their behavior is not reverified here. No stubs, generated dependency fakes, donor-JAR append shortcut, new namespace/name transform or source dependency rewrite was used. JDK8 compiles; installed JDK21 runs the existing oracle/adaptation tools. Original client classes and candidates were never loaded or executed.

Durable root: `decompiled/roundtrip-candidates/apollo-runtime-v7/`. Complete strict reports (including original-only lists) are losslessly gzip-compressed with uncompressed/compressed SHA pins and checked complete readback. Supplemental selected projections explicitly omit only original-only name lists. Both safe class ZIPs retain every emitted class. Evidence includes source closure/stages, all strict selected differences, child command arguments/times/exits/stdout/stderr, stage inputs and tool/dependency pins, carry/no-replay receipt, all source snapshots, failures and preservation readback. Build path `fabric-mod/build/apollo-runtime-v7-measurements/` is disposable; all measurement output needed for handoff is durably preserved in this scope. No ordinary manifest exists.

Actual wrapper invocations, repository-root working directory:

```powershell
node decompiled/roundtrip-candidates/apollo-runtime-v7/workflow.cjs prepare
node decompiled/roundtrip-candidates/apollo-runtime-v7/inspect.cjs
node decompiled/roundtrip-candidates/apollo-runtime-v7/select.cjs
node decompiled/roundtrip-candidates/apollo-runtime-v7/trial.cjs
# Exit 1 after completed compile/strict; no replay:
node decompiled/roundtrip-candidates/apollo-runtime-v7/recover-trial.cjs
node decompiled/roundtrip-candidates/apollo-runtime-v7/adapt.cjs
node decompiled/roundtrip-candidates/apollo-runtime-v7/finalize.cjs
node decompiled/roundtrip-candidates/apollo-runtime-v7/seal.cjs
```

Expanded exact compiler, JVM, disassembly and transformation commands are in `evidence/invocation-inventory.json` and individual command receipts. Wrapper timing/output not automatically captured is explicitly qualified; no successful invocation was invented. Original archive SHA remains `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`; strict source remains `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. The protected before/after file records 996 consumed inputs unchanged, plus selected-source pairs and explicitly after-only runtime-environment pins. Initial read-only discovery before early pins and late supplemental inspection pins are labeled.

This establishes resolved-class-structure-v1 equality for one complete implementation closure. It does not establish source-text identity, raw class-byte equality, JVM verification, full linkage, scheduler race/timeout behavior, statistics/player/module runtime completion, integration or whole-client parity. No Git command, delegation, download, shared/old-tree modification, target execution or background writer occurred. Terminal inventory includes every durable scope file plus this matching Fabric doc, excluding inventory itself only. Seal before return; no further mutations afterward.
