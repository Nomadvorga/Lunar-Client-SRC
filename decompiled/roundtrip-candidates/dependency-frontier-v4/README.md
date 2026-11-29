# Offline dependency frontier v4

Completed bounded measurement: [selected report](evidence/measured-01/selected-report.md),
[machine summary](evidence/measured-01/selected-summary.json),
[27 self-test checks](evidence/measured-01/tests.json), and
[50 readback checks](evidence/measured-01/readback.json).

The 13 exact FPS/config/lifecycle/event roots are frozen in `selection.json`.
One real invocation expanded 40 original classfiles at depth 0–1, under an
explicit 64-class expansion budget. The 334-name inventory includes terminal
references and is not a recovered class count or whole-client closure.

Five exact MISSING input barriers remain. Eleven roots have historical
plain structural matches; FPS/config have separately identified adapted
matches. No runtime, whole-client, full JVM verification, or source identity
claim is made.

From the workspace root, a fresh reproduction with a new label:

```powershell
node decompiled/roundtrip-candidates/dependency-frontier-v4/run.mjs --run reproduction-01
```

`run.mjs` compiles only the new tool and unchanged BytecodeIndex into the
task-owned build tree, executes the synthetic fixture suite, and performs
one bounded selected measurement. It downloads nothing, invokes no Gradle,
loads no target classes, and changes no original, prior evidence, or shared
tool. Three existing dependency JARs and five immutable evidence files are
SHA-pinned. Inputs are hashed again after analysis.

Command receipts are append-only. Completed commands are recovered by output
hash, never replayed. A started command without a completion receipt is an
unknown trial and fails closed. Inspect its existing outputs instead of
automatically retrying. Failed completed commands require a new label after
correction. `prepare-selection.mjs` originally froze the existing evidence;
it refuses to overwrite `selection.json` and is not a normal reproduction step.

`finalize.mjs` reads the completed `measured-01` receipts and creates the
durable interpretation and source path enrichment. It never invokes Java,
tests, or traversal and refuses to overwrite its outputs. The enrichment
looks up exact paths only for already measured owners; raw decompiler text
never upgrades a recovery status.

Implementation: `fabric-mod/tools/deobfuscation/RecoveryDependencyFrontier.java`.
Methodology and limits: `fabric-mod/docs/deobfuscation/roundtrip/dependency-frontier-v4.md`.
The final `FINAL-SHA256.json` is the seal: it inventories the new tool, this
directory, the methodology document and the dedicated build output, excluding
only itself. Its SHA-256 is delivered to the coordinator separately; no files
are written after sealing. Commit/push are left to the coordinator.
