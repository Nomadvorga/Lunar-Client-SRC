# Agent45 w07 round-trip candidates

Three complete source-owner units passed the unchanged strict structural comparison and are preserved under `decompiled/roundtrip-candidates/agent45/w07/`.

- `CRRRHIIOROHIIOHRHHHRHOHIHCROHC` (the RGB bridge interface) — JDK 21 `javac --release 17`; `STRUCTURAL_MATCH`. Its original class/package collision was handled with the runner’s explicit lookup-only exclusion for the colliding original JAR entry; the excluded name, observed compiler diagnostic, worker logs and strict result are retained.
- `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` (empty client interface) — JDK 21 `javac --release 17`; `STRUCTURAL_MATCH` without exclusions.
- `HRIIORRRCCIIHRRIOHOHHIHROCIOHI` (empty Lunar interface) — JDK 21 `javac --release 17`; `STRUCTURAL_MATCH` after an explicit lookup-only exclusion for the class/package collision shown by the initial compiler diagnostic.

Each delivered candidate has an exact raw-source copy, manifest, compiler arguments, version and compilation logs, generated class, complete unchanged strict report, and runner report. `source-provenance.json` pins assignment membership and raw/copy hashes; `dependency-supplier-proof.json` records classpath suppliers, exclusions, emitted classes and strict class hashes. The only classpath supplier was the pinned `lunar-original.jar`; the three sources import no non-JDK classes and emit no nested classes.

The package also preserves two diagnostic-only source experiments (`AnimatorHeldItemConfig` and `BOBJAction`). Both compiled under JDK 17 and 21 but failed strict comparison under both compilers; their mismatch reports and exact inputs are retained, and they are not counted as recovered units. The unfiltered RGB and Lunar collision runs are also preserved as negative cases. `attempts.json` additionally records three executable-path launch failures that occurred before any compiler process started.

All successful comparisons selected one class and matched one class with zero mismatches, missing classes or unresolved dependencies. No client target code was loaded or executed; no classfiles were rewritten. A structural match is limited to the documented verifier scope and does not prove source-text identity, whole-client parity, runtime behavior or admission into a recovery overlay.

Pinned original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
Pinned verifier source SHA-256: `89cd6ce77f5dbca60d9143058d3910cf3dc2960272c827733d6163aef6ce5d87`.
w07 shard SHA-256: `dd7c28adac8ea4836987439c6d8d44259fea311b5e9e7f11b23f80bbf5d979e1`; reservation snapshot SHA-256: `af37d322c8a5b8e2261497c0d062dde77fb491685804393e9dd592e066bee288`.

The terminal file inventory is `inventory.json`; its own entry is excluded from its exhaustive file list. The inventory covers this candidate directory and this handoff document.
