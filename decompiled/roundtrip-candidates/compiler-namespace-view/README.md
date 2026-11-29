# Reusable compiler namespace view proof

**Result: `TOOL_TESTED_REAL_RESTORE_STRICT_MISMATCH`.** Final measured run:
`evidence/run-03/summary.json`. Offline tests: **113 assertions passed, 0 skipped**.
The new real view transforms 3 explicitly selected original classes, audits
every original JAR entry, and restores every reused generated FPS class (1).
The unchanged strict oracle reports **0 MATCH / 1 MISMATCH / 0 unresolved** for
both raw and restored output. No source-only ordinary `MATCH` or runtime claim.

The tool is `fabric-mod/tools/deobfuscation/CompilationNamespaceView.java`.
Full CLI, schema semantics, safety limits, selected hashes, test details and
reproduction instructions are in
`fabric-mod/docs/deobfuscation/roundtrip/compiler-namespace-view.md`.

```text
build-view --config FILE --input PINNED.jar --output NEWDIR --tool-source SOURCE
restore    --config FILE --input GENERATED_DIR --output NEWDIR --tool-source SOURCE
```

Run with `CompilationNamespaceView` and the tool classes plus local ASM 9.8
`asm`, `asm-commons`, and `asm-tree` JARs in `dependencies/` on the classpath.
`config.schema.json` defines `schemaVersion`, pinned `originalJarSha256`, exact
bijective `aliases[{original,temporary,originalClassSha256}]`, optional
`visibility[{owner,name,descriptor,expectedOriginalClassSha256}]`, and optional
bounded `classEntries`. The actual measured config is
`evidence/run-03/real-config.json`.

```powershell
pwsh -NoProfile -File decompiled/roundtrip-candidates/compiler-namespace-view/reproduce.ps1 -Run reproduction-01
pwsh -NoProfile -File decompiled/roundtrip-candidates/compiler-namespace-view/finalize.ps1 -Run reproduction-01
```

Use a fresh run label. Original code is parsed, never loaded. No downloads,
method renaming, generated flag changes, code/frame grafting, Git, nested agent,
or edits to the prior FPS experiment occur. The prior successful source/raw
output are reused read-only. The bounded view is not claimed to be a standalone
FPS compilation classpath. All generated binary proof outputs live below
`fabric-mod/build/deobfuscation/compiler-namespace-view/`.

Evidence inventory:

- `summary.json`, `test-results.json`: exact scope, status, all assertion names;
- `*-command.json`, `*-result.json`, `*-stdout.log`, `*-stderr.log`: receipts;
- `dependencies.json`: byte-identical local source/copy hashes;
- `real-view/`: provenance and every selected original/view/canonical hash;
- `real-restored/`: every generated raw/restored hash and inverse identity;
- `raw-strict.json`, `restored-strict.json`: unchanged strict decisions/facts;
- `protected-before.json`, `preservation.json`: all 102 protected artifacts;
- `build-artifact-inventory.json`: every generated build artifact and SHA-256;
- `artifact-inventory.json`: durable files, dependencies, source fixtures/tests,
  scripts and reports at reproduction time, excluding its own hash;
- `finalization.json`, `final-artifact-inventory.json`: independently rechecked
  results and final complete owned-file/source/schema/documentation inventory,
  excluding the final inventory's own hash.

`run-01` and `run-02` preserve the two development failures described in the
full documentation. `run-03` is the completed successful tool proof.
