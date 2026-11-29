# Coordinates v5 result

Completed November 29, 2026. **0 new ordinary identities; 3 new distinct adapted identities.** The final complete biome source closure passes the unchanged strict verifier: **3 selected, 3 MATCH, 0 MISMATCH, 0 UNRESOLVED, 0 original-missing**. Frozen baseline deduplication uses the 155 ordinary and 23 non-overlapping adapted v4 identities; none of these three identities overlap.

Full common prefix:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/
```

New adapted MATCH entries after that prefix:

```text
CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1.class
CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class
```

| Entry | Original SHA-256 | Final candidate SHA-256 | Equal facts |
| --- | --- | --- | ---: |
| Biome outer | `2b083dae290a9e1f226e7887e75a0ba039dd1cd5f13186f73589939cbd976cd1` | `9db447f7bed38ee2dbc2dc9b5c372472cfbe4ae4b105afc072d1e9eacb524f95` | 92 |
| Genuine anonymous helper | `9222102262520551b79ea916aa6d5ff3272f55be7bedfc62427fda771d3e3936` | `476577e72cc65897312ce3c52b709d63fe4813ae8685c14217532484dfe3ae99` | 26 |
| Genuine member renderer | `5bb8f529860afd3b2d1b3f68640661f503b92a2289478893dac5adea12e74d6e` | `1cd599386ebbffb932a2f40ae63642575d7f8d6262eea808d9bf01c7ca262eef` | 42 |

Actual complete source is retained in `sources/trial-02-biome/` with the original package and outer identity, temporary renderer simple name and explicit Boolean type binding. `candidate-manifest.json` pins its source and full adaptation chain. The original owner/generic classes are real compiler dependencies, not source recovery claims.

Three compiler experiments were used (two biome, one generic); no final subset recompile. Trial 1 biome: exit 1, four diagnostics, zero outputs. Trial 2 biome: exit 0, all three outputs retained. Trial 3 complete generic: exit 1, 40 diagnostics, zero outputs. Five complete strict stages compare all three emitted classes (15 selected observations), with no failed class omitted. There are 32 JDK command receipts, including two rejected wrapper calls; no completed source trial, oracle call or transformation was repeated.

Selected strict failures are preserved in full:

| Stage | MATCH | MISMATCH | Original missing | UNRESOLVED | Exact failure facts |
| --- | ---: | ---: | ---: | ---: | --- |
| Raw | 0 | 2 | 1 | 0 | Helper 4 / outer 68 differing facts; renderer retains temporary class name |
| Inverse types | 0 | 3 | 0 | 0 | Helper 4 / renderer 6 / outer 45 |
| Synthetic names | 1 | 2 | 0 | 0 | Helper 4 / renderer 6 |
| Dead-local pruning | 1 | 2 | 0 | 0 | Helper 4 / renderer 5 |
| Captured fields | 3 | 0 | 0 | 0 | None |

The six other allocated identities remain unrecovered: the four `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO*` generic identities are compile-blocked, and the Coordinates owner `CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC` plus its member renderer are unselected. Their complete exact names, original hashes and prior statuses are retained in `evidence/allocated-nine.json`. Historical owner/generic-renderer unsupported type annotations were neither stripped nor retried unchanged. The failed generic bridge-removal hypothesis is corrected in `evidence/trial-03-generic/failure-basis.json`; no generic source is accepted.

Key durable evidence:

- `evidence/new-identities.json`: exact identities, original/final hashes, baseline ledger hashes and complete-selection proof.
- `evidence/trial-02-biome/captured-strict.json`: decisive unchanged verifier result, linked to its exact full archived report.
- `evidence/trial-02-biome/exact-strict-reports.zip`: five exact reports including every selected failure and original-only array.
- `evidence/trial-02-biome/generated-classes.zip`: all 15 stage/class outputs; archive-member hashes read back and verified.
- `evidence/trial-*/source-compile-*.{json,log}`, `source-unified.diff`, `source-change.json`: precise commands, raw diagnostics and bytecode-supported source repairs.
- `evidence/trial-02-biome/{types-audit,synthetic-method-audit.json,frame-prune.json,captured-field-audit.json}`: unchanged namespace, member-name, liveness and captured-field transformations.
- `evidence/namespace-view/exact-audit.zip`: exhaustive compiler lookup view audit; the original-derived view JAR remains a pinned build-only dependency.
- `evidence/experiments.json`, `evidence/commands.json`, `evidence/selected-failures.json`: all experiment/command counts and retained failures.
- `evidence/unsupported-originals-carried.json`: both historical unsupported attributes remain UNRESOLVED, with exact source-report hash and no replay.
- `protected-hashes.json`: 639 protected before/after comparisons.
- `inventory.json`: terminal self-excluding SHA-256 inventory, including the new Fabric report.
- `fabric-mod/docs/deobfuscation/roundtrip/coordinates-v5.md`: complete narrative and limitations.

Protected original JAR: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.

Protected strict verifier: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

All writes are confined to this candidate scope, the new Fabric `coordinates-v5.md`, and `fabric-mod/build/coordinates-v5-recovery/`. No Git operations, shared/old edits, downloads, stub dependencies, target loading/execution, code/frame grafting, verifier weakening or subagents. The inventory digest and protected-hash status are returned after the terminal seal. **No ordinary, runtime, full-JVM, whole-Coordinates or whole-client equivalence claim.**
