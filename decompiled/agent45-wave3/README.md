# Agent wave 3 — Vineflower-ready batch recovery

This wave is a bounded submission of 45 independent tasks: 15 through each available
agent account (`general`, `general-2`, `general-3`) using `xingchi/gpt-6.1-sol`.
Acknowledgement is not proof of execution. Record returned results and gateway failures.

## Shared restrictions

- Work only in the task's own `decompiled/agent45-wave3/NN-topic/` directory and,
  if required, `fabric-mod/build/agent45-wave3/NN-topic/`.
- Preserve all existing dirty files, admissions, sealed trees, generated outputs and
  user artifacts. Do not reset, clean, delete, commit or push.
- Do not download/install Vineflower or any dependency, use the network, inspect
  private profiles/secrets, launch the supplied client/recovered target/native code,
  or start nested agents.
- The pinned local Vineflower artifact is `decompiled/tools/vineflower/vineflower-1.12.0.jar`,
  SHA-256 `1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d`,
  size 1,633,863 bytes. Use it read-only and record the exact command and output
  hash; never overwrite CFR sources or shared generated output.
- Use existing CFR/readable/raw sources and original-JAR static `javap` evidence.
  Isolated compiler and unchanged strict-verifier runs are allowed.
- Preserve exact input/output hashes, class/member descriptors, owner closures,
  compiler options, diagnostics and negative controls. Structural MATCH is not
  runtime proof or original-source identity.
- New candidate work targets the current admission head 020: 682 identities
  (336 ordinary, 346 adapted). Inspect manifests and avoid all overlaps.
- Every task must write `REPORT.md`, `result.json`, actual command receipts and a
  complete owned inventory. A precise blocker is a valid result; never count
  parse-only or speculative source as recovered.

## Vineflower comparison protocol

When used, decompile only into
the task-owned directory, retain the CFR output, compare syntax/control-flow and
compile both variants in isolated directories. The existing unchanged current and
historical strict verifiers remain the admission gate. Do not overwrite CFR sources
or shared generated output.

## Batch allocation

Tasks 01–15: core/module source batches. Tasks 16–30: settings, HUD, events and
rendering batches. Tasks 31–45: resources, integrations, bytecode blockers and
Vineflower/CFR comparison preparation. Each task owns one scope and may return zero
or more candidates only with complete closure and exact evidence.
