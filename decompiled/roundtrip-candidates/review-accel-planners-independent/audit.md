# Independent acceleration audit

## Scope and result

Read-only review of the planner, source-order materializer, and their tests. No source files were changed. The output-equivalence and graph/closure contracts checked out against the synthetic fixtures; all executed tests passed. This does not establish compiler, oracle, target, full dependency, or campaign behavior.

## Findings

1. **Publication digest is run-dependent (reproducibility caveat).** `analyze()` produces stable fixture bytes covered by a golden length and SHA-256, but `run()` adds `elapsed_metadata_milliseconds` to the serialized plan before calculating `plan_sha256`. Thus identical inputs and tool files can yield different published plan bytes/digests across runs. This does not change planner decisions; if reproducible publication hashes are required, keep timing outside the hashed plan or otherwise explicitly define the digest scope.
   - `fabric-mod/tools/deobfuscation/acceleration/plan.cjs:394-409`
   - `fabric-mod/tools/deobfuscation/acceleration/plan.cjs:418-428`
   - Stable `analyze()` fixture pin: `fabric-mod/tools/deobfuscation/acceleration/plan.test.cjs:40-52`

2. **No correctness defect found in the reviewed acceleration paths.** The result remains qualified to observed typed-reference coverage and exact source-block movement; tests do not establish general Java parsing, complete dependency closure, compiler equivalence, or campaign speedup.
   - Planner qualifications: `fabric-mod/tools/deobfuscation/acceleration/plan.cjs:369-389`
   - Ordering grammar and exact-byte guards: `fabric-mod/tools/deobfuscation/acceleration/order-source.cjs:39-81`, `84-102`
   - Benchmark scope/claims: `fabric-mod/tools/deobfuscation/acceleration/throughput-bench.cjs:446-493`, `509-549`

## Contract checks

- Owner closure assigns each selected outer/nested class to exactly one source owner, requires each outer class and exactly one source snapshot per owner: `plan.cjs:198-228`. Negative cases cover missing outer class and ambiguous ownership: `plan.test.cjs:142-159`.
- SCC computation is iterative Kosaraju with deterministic member/component sorting: `plan.cjs:165-191`. The fixture retains a two-owner cycle and checks the expected graph edges and cyclic component: `plan.test.cjs:40-61`.
- Failed source closures seed a reverse-edge work queue, which blocks dependents while leaving independent owners eligible; output paths are bounded: `plan.cjs:320-345`. Tests cover a blocked parent/dependent, an independent cycle, and a long blocked chain: `plan.test.cjs:54-69`, `117-140`.
- Output-equivalence check pins the fixture JSON at 9,642 bytes and SHA-256 `62777caf516baab12f306728fdd96a2da97a3ac07e010a2895622c41a44d8983`, and also checks parsed semantics and selected graph/classification values: `plan.test.cjs:40-52`.
- Ordering optimization preserves the first duplicate owner row and returns the legacy scan path on a `null` proposal: `order-source.cjs:104-113`; the test compares lookup results with `.find()` across a 100,000-row pool, confirms first-duplicate behavior, and checks the null fallback: `order-source.test.cjs:37-49`.
- Ordering materialization guards exact blocks, prefix, suffix, gaps, length, owner, order, and hashes: `order-source.cjs:84-102`. Tests cover malformed/unsupported syntax and invalid permutations: `order-source.test.cjs:15-35`.
- Synthetic benchmark fixtures and digests reproduce across repeated generation and cold/warm runs; reported scope is explicitly synthetic: `throughput-bench.cjs:332-369`, `393-443`; assertions: `throughput-bench.test.cjs:24-42`, `57-80`, `91-142`.

## Safe Node test runs

- `node --test fabric-mod/tools/deobfuscation/acceleration/plan.test.cjs fabric-mod/tools/deobfuscation/acceleration/order-source.test.cjs` — **50 passed, 0 failed**.
- `node --test fabric-mod/tools/deobfuscation/acceleration/throughput-bench.test.cjs` — **6 passed, 0 failed**.

No compiler, oracle, target, download, or Git command was run.
