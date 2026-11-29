# WebOSR callback contract slice, cycle 5

Workstream 10. Read `RESULT.md` and the uniquely owned documentation
`fabric-mod/docs/deobfuscation/roundtrip/webosr-contract-v5.md`.

This directory preserves source-backed static contracts for function binding,
callback dispatch, queue service, promise completion, and wrapper teardown.
There is no new recovered class or runtime-equivalence claim. Historical strict
35/37 evidence is carried without compiler, transformation, or verifier replay.

The new Node audit parses archive/class bytes as data and reuses only the sealed
cycle-4 `parseClass` export. It never imports, loads, instantiates, or executes a
target class, JNI library, browser, or client. The audit's own positive and
negative controls mutate in-memory evidence models or class bytes only.

Entrypoints from the repository root (already completed runs are not replay
instructions): `node decompiled/roundtrip-candidates/webosr-contract-v5/audit.mjs
capture`, then `audit`, then `seal`. Every destination rejects overwrite.
`capture` preserves exact source payloads and historical report bytes. `audit`
checks contract predicates and controls. `seal` checks input preservation and
creates the terminal inventory after documentation and RESULT exist.

No Java tool compilation is necessary; the optional Java audit was not added.
No files outside this directory and the assigned new documentation are written.
