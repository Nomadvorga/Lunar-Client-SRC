# Coordinates v5: complete biome source closure

Measured November 29, 2026. The complete biome source closure is **3 selected, 3 MATCH, 0 MISMATCH, 0 UNRESOLVED, 0 original-missing** under the unchanged `RecoveredClassVerifier` (`resolved-class-structure-v1`). This adds **0 ordinary identities and 3 distinct adapted identities**, checked against the frozen 155 ordinary / 23 non-overlapping adapted v4 identities. The accepted v4 direction outer, helper and renderer were not recompiled or reverified.

Three new compiler experiments were run: two biome experiments and one generic experiment. No extra final-subset compile was used. The complete generic source failed with 40 diagnostics and zero emitted classes. The Coordinates owner and its member renderer were not selected; the known unsupported owner type annotations were not retried.

## Exact new identities

All names below share this internal-name prefix:

```text
com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/
```

| Entry after prefix | Final equal facts | Differing facts | Result |
| --- | ---: | ---: | --- |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | 92 | 0 | MATCH, adapted |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1.class` | 26 | 0 | MATCH, adapted |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class` | 42 | 0 | MATCH, adapted |

The final source is the complete biome outer, its genuine anonymous factory helper and its genuine member renderer. Settings initialization, supplier lambda, settings callback, factory ID construction, generated getter, renderer constructor and conditional biome color selection all remain. Dependencies supplied from the real original archive are compiler inputs, not recovered source claims.

Durable root: `decompiled/roundtrip-candidates/coordinates-v5/`. The decisive selected report is `evidence/trial-02-biome/captured-strict.json`; all differing facts at every measured stage are in `*-full-facts.json`. The source is under `sources/trial-02-biome/` at the package path above. `candidate-manifest.json` records its ownership and complete transformation chain. `evidence/new-identities.json` pins the two frozen baseline ledgers and proves no overlap.

## Compiler experiments and retained failures

| Experiment | Material source hypothesis | Actual compiler result |
| --- | --- | --- |
| `trial-01-biome` | Bind the three exact Boolean type uses to the established compile name; temporarily name the illegal duplicate member `BiomeRenderer`; express the implicit superclass outer parameter as `super(f, f2)` | JDK 17 exit 1, 4 diagnostics, 0 emitted |
| `trial-02-biome` | Additionally qualify the actual biome outer in the static factory return/allocation and lexical outer references; the inherited generic member had shadowed its simple name in trial 1 | JDK 17 exit 0, 3 emitted |
| `trial-03-generic` | Bind the three exact Boolean type uses and test removal of CFR's explicit synthetic Object forwarding method in the complete generic source | JDK 17 exit 1, 40 diagnostics, 0 emitted |

Trial 1's complete raw failures are preserved: the inherited generic renderer name was resolved in the static factory, producing a non-static-`this` error and failed `getId` override; two lexical-outer references also resolved to the inherited member instead of the biome outer. Trial 2 repairs only those references. Every original body remains present.

Trial 3's full diagnostic log is preserved. It still encounters two additional class/package prefix collisions, failed HUD-renderer imports, outer-simple-name shadowing and downstream missing-member/type diagnostics. No stub or neighboring dependency was substituted. Its bridge-removal hypothesis is explicitly unvalidated: the real superclass declares abstract `T RHOIROOICIIRHHIHICCHOCCHIOHROO(boolean)`, while the decompiled String method is named `ORHCIRRHIIIOHOCOOIOIRORIOCCICR`. Removing the differently named Object forwarding method cannot alone derive the original bridge. `evidence/trial-03-generic/failure-basis.json` records this correction; the failed compiled source is unchanged. No generic source or helper is promoted.

All compiler arguments, compiler-worker NUL-delimited argument files, original stdout/stderr, command input hashes and exit receipts remain. There are **32 JDK command invocations**: 24 exit 0, seven exit 1 and one exit 2. These include three candidate compiler invocations, five strict-verifier invocations, five uncapped parser exports, nine candidate `javap` calls, preparation and transformations. No completed command was replayed.

## Complete emitted-class measurements

All three emitted classes were compared in all five strict stages, including the unsuccessful stages. The temporary member name is intentionally retained in the raw stage.

| Stage | Helper differences | Renderer differences | Outer differences | Strict selected outcomes |
| --- | ---: | ---: | ---: | --- |
| Raw compiler output | 4 | ORIGINAL_MISSING under temporary name | 68 | 0 MATCH, 2 MISMATCH, 1 original-missing |
| Inverse type names | 4 | 6 | 45 | 0 MATCH, 3 MISMATCH |
| Synthetic method names | 4 | 6 | 0 | 1 MATCH, 2 MISMATCH |
| Candidate-only dead-local frame pruning | 4 | 5 | 0 | 1 MATCH, 2 MISMATCH |
| Captured-field names | 0 | 0 | 0 | 3 MATCH |

UNRESOLVED is zero in every measured three-class stage. Each full report accounts for all 17,432 original entries: final original-only count is 17,429. The five exact reports, including their entire original-only arrays, are retained in `evidence/trial-02-biome/exact-strict-reports.zip`; the readable reports remove only that unrelated array and point to its exact archived member hash. The five complete class stages are in `generated-classes.zip`, with 15 stage/member records and verified archive-member hashes. No unsuccessful class output was dropped.

## Source and adaptation provenance

Target compilation invokes the real installed Temurin JDK 17.0.19.10 Java compiler worker with `--release 17 -proc:none -implicit:none -encoding UTF-8 -g:none` and an empty sourcepath. Tool compilation and byte-array operations use actual Temurin JDK 21.0.11.10. Executable/dependency hashes and exact arguments are pinned. The four inherited exact class-prefix exclusions are unchanged. No annotation dependency was fabricated and no download or target execution occurred.

The unchanged `CompilationNamespaceView.java` builds a new all-17,432-class compiler lookup view with two explicit type bindings:

1. The existing Boolean option binding to `recovery/compileview/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` resolves its class/descendant-package collision.
2. The biome renderer binding changes the original member name to `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$BiomeRenderer` within the same package/outer, because Java forbids equal outer/member simple names.

The existing, exact inherited synthetic-method visibility correction is retained, exposing the real base implementation to javac. The tool audits all input entries and forward/inverse canonical identities; exactly one original synthetic visibility bit is cleared. View SHA-256: `659ac78d484447b02d1039623a3b574cc5e3c9526399cc079d534a9dc028a936`. The full namespace audit is archived in `evidence/namespace-view/exact-audit.zip`. This view contains original-derived dependency bytes and stays a build-only compiler input, not a recovered source artifact.

The unchanged generic `RestoreSyntheticMethodNames` restores the biome constructor supplier (`lambda$new$0` to `OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`, exact static/synthetic access `100a`) and settings callback (`lambda$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1` to `CRIHCRIRROOHHOHCCHOCIICHHIRRHR`, exact private/synthetic access `1002`). Full descriptors, candidate hashes and typed bootstrap-reference audits are in the TSV and audit.

The unchanged `PruneDeadFrameLocals` uses its predetermined uniform compact policy and candidate bytes only. It removes the dead receiver local at the final integer join of the renderer color method: one frame, one local slot. The helper and outer are byte-identical through this stage. Its raw guard preserves all non-StackMapTable bytes and it uses no original frames, hierarchy oracle, frame computation or policy search.

The unchanged generic `RestoreCapturedFieldNames` consumes candidate-only bytes and hash-bound rules:

| Owner suffix | Compiler field | Original field | Descriptor / exact flags |
| --- | --- | --- | --- |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$1` | `val$string3` | `ROHRIROOCOORRIIORIIHOHOHOOIICO` | `Ljava/lang/String;` / `1010` |
| `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` | `this$0` | `OHRRICHROHOOCIIHROICRRHROHHHRH` | `L` + prefix + biome outer + `;` / `1010` |

The field restorer's authorized raw gate, normalized forward/inverse and raw-inverse gates all pass. Only the authorized declaration and typed field-reference identities change; code outside those references, frames, flags, ordering and unrelated pool bytes remain preserved. Original capture assignment-before-super and nesting facts arise from the complete real enclosing source.

Two wrapper failures remain visible. The first snapshot call was rejected because its report destination was outside `fabric-mod/build` (exit 2, no output); the corrected call used new build destinations without repeating the completed name pass or strict run. The first captured-field call rejected a malformed PowerShell-generated TSV (exit 1, no class output); a separately named corrected TSV and invocation completed the first actual field transform. Both raw commands/logs, malformed map and recovery receipts remain. A separate correction receipt preserves an initial flattened-array metadata error in the no-replay declaration.

## Limits and preservation

`evidence/allocated-nine.json` retains every allocated original identity: three biome adapted matches, four generic identities compile-blocked, and two owner-context identities unselected. `evidence/unsupported-originals-carried.json` carries the owner's and generic renderer's historical `RuntimeInvisibleTypeAnnotations` parsing limitations as UNRESOLVED, pinned to the exact prior parser report with no replay; neither was stripped or retried solely for metadata.

`protected-hashes.json` compares 639 before/after protected records covering the original JAR, strict verifier, shared compiler/transforms, dependencies, JDK executables and all v2/v3/v4 candidate files. `inventory.json` enumerates every durable owned artifact except itself, plus this new report. Class outputs and exact reports are retained in verified ZIP archives, not loose class files. Its terminal digest is supplied in the workstream handoff.

Original JAR SHA-256: `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Strict verifier SHA-256: `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.

No old/shared source or tool, recovery overlay, original archive, runtime/Fabric source, root documentation or Git state was modified. No agent was spawned. **Ordinary source-only match: false; original source-text identity: unproven; full JVM verification: unperformed; runtime/whole-client equivalence: unproven; complete Coordinates recovery: false.**
