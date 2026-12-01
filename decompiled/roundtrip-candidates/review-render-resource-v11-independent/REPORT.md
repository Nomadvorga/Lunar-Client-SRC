# Independent saved-evidence audit: admission-012

**Subject:** `render-resource-extensions-v11-retry` / one ordinary shader-uniform bridge  
**Admission:** `decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-012.json`  
**Review mode:** read-only audit of already-published evidence; no compiler, strict oracle, transform, target, client, native, download, Git, package, or shared-tool write was performed.  
**Result:** **PASS for the published structural admission evidence; runtime/client claims remain unproven.**

## Findings

### 1. Admission and ledger identity

- Admission 012 is `ADMITTED_WITH_PRESERVED_QUALIFICATIONS`.
- Its contribution is exactly `render-resource-extensions-v11-retry`, with 1 new ordinary, 0 adapted, 1 union identity, 1 complete source unit, and an empty `duplicate_identities` list.
- The published counts advance from 308 ordinary / 320 adapted / 628 union to 309 ordinary / 320 adapted / 629 union.
- The saved append-only links for admissions 001 through 014 were checked against the current SHA-256 of each preceding row; all links agree. Admission 012 points to admission 011 at the pinned path and digest.
- Admission 012 records `disjoint_union: true`. The v11 reservation snapshot contains 622 admitted entries, 43 unadmitted v10 proposal entries, and 517 reserved source-owner roots. The selected owner has zero exact/prefix hits in all three conflict sets. The direct declaration supplier also has zero exact/prefix hits. No selected identity is claimed as a duplicate.
- This is an audit of the saved ledger and reservation evidence, not a new admission or a modification of global totals.

### 2. Source and compiler-input identity

- The candidate source is 438 bytes with SHA-256 `d6e37667c004a662caffc5853e57258e739ba0038e73c0060f2907e396b21523`.
- The raw CFR source is also 438 bytes with the same SHA-256; a byte-for-byte readback comparison passed.
- The compiler input is the candidate source file itself and is pinned to the same 438-byte digest. The saved stage record reports zero source-text edits.
- The accepted manifest, stages record, result, and admission contribution all bind the same owner, source path, compiler-input path, and source digest.

### 3. JDK 17 / `--release 17` command and exits

- The saved `javac -version` receipt is `javac 17.0.19`, exit 0.
- The saved compiler argument file contains `-proc:none`, `-implicit:none`, UTF-8 encoding, `-g:none`, `--release`, `17`, an empty sourcepath, the original JAR classpath, one source input, and the isolated output directory.
- The saved target compiler-worker command uses the pinned Temurin JDK 17 Java executable, `OriginalSourceCompiler`, the saved worker argument file, `--source-count 1`, and the selected implementation in `--hidden-classes`; its exit is 0.
- The saved launcher receipt and strict-verifier receipt both have exit 0. The compiler emitted exactly one owner class. No compiler or verifier process was replayed for this review.

### 4. Selected implementation exclusion and dependency supplier scope

- The selected implementation is explicitly listed as hidden from classpath lookup, and the compile log records the requested and observed hidden class.
- The ordered classpath is only `lunar-original.jar`, pinned to SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
- The source evidence records one direct imported declaration supplier: `.../ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class`, 1,315 bytes, SHA-256 `b29b5c9ccd590ba6b7915d8dd9a611e94a50d9d44b0875f7a1438332e00c5219` in the pinned original JAR.
- The supplier is a genuine nonselected declaration supplier. The evidence scope is direct declaration supply only; it does **not** establish transitive runtime or complete client dependency closure.

### 5. Complete structural closure

- Source, original, and emitted closures each contain exactly the owner `.class` entry and no other class.
- Original nested entries and emitted nested entries are both empty. The accepted complete-scope archive has exactly one member: the owner `.class`.
- The original JAR owner member is 382 bytes with SHA-256 `0874b148522613440307c7cfce136164ac69be93008dac502c210054a0bbda02`.
- The accepted archive owner member is 382 bytes with SHA-256 `b6ebc0ecb7d904486892f6ecd1bbb594df990b26bb7575848b5f04639c83ca75`; the independent archive readback agrees with the accepted manifest and strict-report row.
- The accepted archive and complete-build snapshot both retain member readback records. No namespace restoration, member-name transform, frame transform, byte graft, metadata removal, or flag patch is present in the saved stage evidence.

### 6. Full strict report preservation

- The saved full strict report is `evidence/original-roundtrip/run/class-equivalence.json`, 1,775,540 bytes, SHA-256 `87c79a95046100fcddc1ca41afc967c4e46eb2998e03f048f82888349d2b0226`.
- It is produced under `RecoveredClassVerifier` with policy `resolved-class-structure-v1`, uses the pinned original JAR, and records `selected=1`, `matched=1`, `mismatched=0`, `original_missing=0`, `unresolved=0`, `errors=[]`, and `selected_scope_matches=true`.
- The sole strict row is `MATCH` and binds the original and emitted digests above. The saved report retains 17,431 original-only entries outside the selected scope; that is not a claim of whole-JAR parity.
- The published full-report hash is consistently referenced by the accepted manifest, result, stages, archives, admission review, and the saved build snapshot. No report was regenerated for this audit.

## Explicit limits

This verifies saved structural evidence for one ordinary singleton bridge only. It does not prove original source text or comments, source-level identity, JVM-wide type-flow verification, runtime behavior, shader/render/resource behavior, transitive dependency closure, Fabric linkage, native/GL behavior, pixel parity, full-client compilation, or whole-client readiness. The published status remains whole-client readiness **UNKNOWN**. Current hashes do not establish historical before-first-read protection timing. No active peer tree was inspected.

## Handoff state

Only this fresh report and the accompanying exact input-pin file were written under `review-render-resource-v11-independent`. Writes stopped after those two files were created.
