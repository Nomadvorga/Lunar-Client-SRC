# WebOSR cycle 3

The complete preserved wrapper compiles: 27 recovered Java sources emit all 37
original class names. Current unchanged-verifier result: **30 MATCH, 5 MISMATCH,
2 UNRESOLVED**; zero byte-identical classes. Proof scope is `webosr.jar` only,
excluded from the Lunar 17,432-class metric and all shared manifests.

Full documentation: `fabric-mod/docs/deobfuscation/roundtrip/webosr-v3.md`
from the repository root.

Durable current proof: [all 37 strict results](evidence/trials/trial-02-overlay/verification.json).
Actual compiler: **Temurin javac 17.0.19 with `--release 16`**, not an actual
JDK 16 compiler. Both historical trial commands and logs are preserved verbatim.

- `raw/cfr/`: immutable local CFR 0.152 output.
- `source-overlay/`: only the three source corrections.
- `evidence/original/`: class inventory/hashes, complete javap/jdeps, original
  protected-input hashes, and native/interface descriptor lists.
- `evidence/emitted/`: complete emitted static class inventory and descriptors.
- `evidence/trials/trial-01-raw/`, `evidence/trials/trial-02-overlay/`: both exact
  37-selected strict reports, commands, compiler/source hashes, source arguments,
  emitted hashes, compile logs, verifier logs, and exit/count summaries.
- `evidence/jni-headers/`: all nine saved headers for 56 native declarations.
- `evidence/nonmatches.json`: all seven complete retained nonmatch result objects.
- `evidence/overlay-provenance.json` and `.patch`: exact Java changes, original
  bytecode excerpts/lines, source hashes, and baseline/current verifier facts.
- `evidence/compiler-platform-hashes.json`: actual JDK17 compiler/platform file
  hashes, release 16 target, real java.base dependencies, empty user classpath.
- `evidence/source-compile-linkage.json`: all 54 source-hash linkages from the two
  saved 27-source compiler batches to the preserved raw/overlay Java files.
- `evidence/preservation.json`: byte-identical copy records for 32 saved text/header
  files; `evidence/protected-input-check.json`: static check against input hashes.
- `build/`: ignored historical compilation/extraction outputs and reproduction
  paths only; no generated classes or build trees belong in the durable handoff.
- `evidence/`: status, native/callback contract, source index, declaration-only
  comparison, and artifact hashes.
- `reproduce.ps1`: JDK17 release16 compilation plus unchanged verifier; four
  total trial slots; empty user class/source paths; no stubs.
- `inventory.ps1`, `inventory.mjs`: original static inventory reproduction.
- `handoff.mjs collect`: preserves existing historical results without compiling.
- `report.mjs`: static protected-input check and final durable artifact inventory;
  no compiler, verifier, or tests run. `evidence/artifacts.json` schema 2 is the
  last file written and includes this README, raw/overlay/scripts/evidence, and
  the assigned documentation hash; it excludes itself and every build tree.

No target classes or native code were executed or loaded. No DLL source was
recovered. No network, downloads, Gradle, Git, nested agents, or shared-tool edits.
`sourceComplete=false`, `runtimeComplete=false`, `fullClientComplete=false`.
