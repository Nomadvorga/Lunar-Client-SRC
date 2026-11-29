# Research agent 02 — saved failure classifier

Task date: 2026-11-30. Completed metadata-only research and a standalone Node prototype, confined to this child directory. This adds **zero accepted client classes** and changes no verifier, compiler, historical evidence, source, overlay or coordinator policy. No Git, delegation, historical workflow/fixture/compiler/oracle rerun, target loading, network access or executable download occurred.

## Findings from saved evidence

The deterministic classifier must retain independent dimensions: **compiler outcome**, **selected strict-scope outcome**, **individual class status**, **observed fact families**, **evidence completeness**, and **source/dependency closure qualification**. A single label such as “metadata-only” or “missing dependencies” cannot safely replace these dimensions.

`inspect-evidence.mjs` inspected saved root JSON/gzip reports in 28 `*-v7`/`*-v8` workstream directories. It found 134 native strict-report representations, including 16 gzip files; none violated the prototype's native schema/count checks. Their 1,393 selected-row **occurrences** comprise 1,102 MATCH, 254 MISMATCH, 32 UNRESOLVED and five ORIGINAL_MISSING. These include historical carries, multiple stages and lossless projections, and are **not distinct identities, accepted gains or new strict measurements**. There are 35 row occurrences at the native 40-fact boundary and 161 with clipped values. All observed native UNRESOLVED occurrences name `RuntimeInvisibleTypeAnnotations`: 19 field-context and 13 method-context occurrences. Exact paths, file hashes, expanded gzip hashes, root-schema variants and source scopes are in `observations.json` at `/report_index`, `/schema_variants`, `/source_scopes`, `/unresolved_reasons` and `/counts`.

The filename-selected compiler-related text inventory contains 181 `.log`/`stderr.txt` artifacts, 45 nonempty. This deliberately broad inventory includes empty stdout, version-query and some compiler-carry disassembly files; it is **not a count of target compiler invocations**. The English javac grammar parsed 211 source diagnostic occurrences. It detected one explicit error-print cap. Compiler exits/phases in this inspection remain unknown until joined to the correct saved native receipts; no exit is inferred from a log filename or emitted class count.

| Distinction | Saved witness and consequence |
| --- | --- |
| Unsupported attribute | `decompiled/roundtrip-candidates/cycle-index-v7/all-failed-selected-observations.json:33-47` carries `PingResponse$PingData` as UNRESOLVED, reason `unsupported field attribute RuntimeInvisibleTypeAnnotations`. The native source rejects an unknown attribute at `fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java:580-585,692-694`. Route to parser-coverage research, preserving the failure; neither metadata deletion nor source retry is justified. The reason supplies context but no exact member descriptor or failing side. |
| Real instruction plus frame failure | `decompiled/roundtrip-candidates/events-payload-v8/evidence/03-frames-bytecode.json#/results/3/strictParserSupplement/allDifferences` retains eight full differing facts: seven instruction facts plus one StackMapTable fact. The first instruction difference targets a different owner for `bridge$getEntities`, despite the same called method spelling and descriptor. Grouping by method spelling alone would be unsafe. |
| Ordered metadata permutation | In that same supplemental report, `/results/{14,27,31,38,43}/strictParserSupplement/allDifferences` each contains two complete facts, `class/InnerClasses` and `class/NestMembers`. Comparing whole arrays as multisets, preserving duplicates and every tuple field, proves a permutation in each of these five owner rows. This result cannot be proven from the clipped native values alone. |
| Access flags, not instructions | `decompiled/roundtrip-candidates/hud-editor-v8/evidence/trial-01/inverse.facts.json#/results/0` reports 401 facts on each side, 391 equal, and ten full differences. All ten `/allDifferences/*` are method declaration masks 4097 versus 1 (xor 4096, ACC_SYNTHETIC). No ACC_BRIDGE bit is implicated. The strict counterpart is `inverse.strict.json#/results/0/differences`. These remain nonmatches. |
| Metadata marker distinct from flags | `decompiled/roundtrip-candidates/client-session-v8/RESULT.md:41` records the enum's retained runtime `Deprecated` annotation discrepancy, followed by a source annotation introducing an unwanted `Deprecated` marker. Inspect the exact fact suffix/values; do not relabel every annotation/marker mismatch as a missing access flag. |
| Missing explicit dependency classfile | `decompiled/roundtrip-candidates/events-payload-v8/evidence/01-compile-stderr.log:109-112` says `class file for io.netty.buffer.ByteBuf not found`. This supports `MISSING_DEPENDENCY_CLASSFILE` for that compile configuration, not global absence of ByteBuf from local storage. |
| Missing package/type/symbol is weaker evidence | The same log at `:16-18` names missing `javax.annotation`; `:104-108` instead names a missing method. Keep these as `MISSING_PACKAGE_REFERENCE` and `UNRESOLVED_SYMBOL`. A missing class reference may originate in source selection, a namespace collision, an excluded owner or a classpath problem; do not automatically prescribe a JAR. |
| Excluded-owner dependency closure failure | `decompiled/roundtrip-candidates/events-payload-v8/evidence/04-compile-stderr.log:1-10` retains both the exact import and `extends` reference to the excluded owner. `04-compile-result.json#/exitCode` is 1. The scope qualification is explicit in `events-payload-v8/RESULT.md:88-99`: 49 matches from scope 03 are not accepted gains and scope 04 fails compilation. |
| Native report errors | `decompiled/roundtrip-candidates/events-payload-v8/evidence/04-raw-strict-full.json#/errors/0` is `no recompiled .class entries selected`, with `/selected` zero. Keep this report-level failure separate from class UNRESOLVED and from compiler failure; the compiler receipt supplies the latter. |
| Missing exact original versus unselected originals | `decompiled/roundtrip-candidates/lifecycle-settings-v8/evidence/trial-02-raw-strict-full.json#/results/5` is ORIGINAL_MISSING for a compiler collision-view alias. It does not prove the original distribution is missing the logical owner. `/original_only` means unselected original entries, not missing originals or verified classes. |
| Compiler diagnostic truncation | `decompiled/roundtrip-candidates/events-payload-v7/evidence/01-compile-stderr.log` prints 100 source diagnostics and an explicit first-errors cap. See `observations.json#/compiler_log_index` for its exact file hash and parsed cap flags. A complete saved log is not a complete inventory of compiler errors. |

## Actual schemas and report limits

### Native strict schema

The frozen source SHA-256 is `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`; this inspection measured that same SHA. The actual native root is:

```json
{
  "schema_version": 1,
  "tool": "RecoveredClassVerifier",
  "policy": "resolved-class-structure-v1",
  "selected_scope_matches": false,
  "original_jar_sha256": "<archive hash, or empty for directory baseline>",
  "selected": 1,
  "matched": 0,
  "mismatched": 1,
  "original_missing": 0,
  "unresolved": 0,
  "original_only_count": 17431,
  "errors": [],
  "results": [{
    "entry": "<exact relative owner>.class",
    "status": "MISMATCH",
    "original_sha256": "<class hash>",
    "recompiled_sha256": "<class hash>",
    "reason": "canonical class structure differs (first 40 differing facts retained)",
    "differences": [{"fact": "<canonical key>", "original": "<string>", "recompiled": "<string>"}]
  }],
  "limits": ["<native limitations preserved verbatim>"]
}
```

The example is structural notation, not a fabricated native result. Full native reports also carry `original_only`, `ignored`, scope wording, original-entry counts and explicit loading/whole-JAR flags. The authoritative field creation is `RecoveredClassVerifier.java:211-257`; status generation is `:260-298`. Selected scope passes only with a nonempty selected set, no report errors and every selected row MATCH (`:223-229`). `ORIGINAL_MISSING` is emitted before parsing when the exact entry name is absent (`:275-277`). UNRESOLVED is a parser/I/O failure, not a successful partial comparison (`:281-293`), and the recorded reason does not identify which side failed.

Fact keys use `method/` or `field/` followed by the **JSON array `[name,descriptor]`**, then `/suffix` (`:559-566`). Descriptors contain `/`, arrays and nested names; splitting a key on `/` first destroys identity. The prototype scans the quoted JSON array, parses it, and only then interprets the suffix. It retains `<absent>` as a fact-presence difference rather than assuming a flag difference or an entirely missing member.

Three independent completeness axes must survive normalization:

1. **Report representation completeness.** Gzip is lossless storage of a native report; a compact/selected projection may omit only the unselected `original_only` names while preserving every selected row, difference, error, limit and count. This omission must be checked, not assumed from the filename.
2. **Native differing-fact completeness.** The verifier sorts fact keys and stops at 40 differences (`:300-312`). Forty means the total may be forty **or more**; no larger total can be invented. Under the pinned source, fewer than forty native differences enumerates all differing keys for that parsed pair. It does not establish dependency/closure/runtime equality.
3. **Value completeness.** Each differing value is independently clipped at 300 Java UTF-16 code units and suffixed `... [truncated]` (`:143-145`). Even a one-fact report can have incomplete values. Two known-different values can display the **same clipped string**: see `observations.json#/examples/CLASS_METADATA`, backed by `client-values-v7/evidence/trials/trial01/strict-raw.json#/results/10/differences/0`. Never drop a native mismatch because displayed strings compare equal.

The verifier explicitly ignores **member declaration order** (`:251-252`) but retains the sequence of `InnerClasses`, `NestMembers` and `PermittedSubclasses` values (`:643-663`). Consequently, “declaration-order failure” must name the particular ordered metadata fact. Only call it a pure permutation after comparing complete arrays as multisets. Changed membership, nested access masks and clipped arrays are not proven permutations. Exception handler order is not treated as a freely permutable declaration list.

### Compressed full reports and selected projections

`decompiled/roundtrip-candidates/apollo-runtime-v8/evidence/trials/hypothesis-1/strict.selected.json:18-32,46-56` preserves the selected row and native limits; `/originalOnlyOmission/completeSource` locates the full gzip. The sibling `strict.report-pins.json:1-6` distinguishes expanded `/fullSha256` from compressed `/gzipSha256`. `network-rules-v8/evidence/trial-01-raw-strict-compression.json:1-8` instead names `/expandedSha256`, `/archiveSha256`, `/expandedBytes`, `/archiveBytes` and `/completeReadbackEqual`. These are different receipt schemas; do not interpret every `fullSha256` as compressed-byte SHA.

The v7 index already records lossless representation associations at `decompiled/roundtrip-candidates/cycle-index-v7/report-representation-audit.json:3-45`, explicitly checking identical selected rows/errors/limits/counts/policy. This research independently records 25 groups of equal selected-evidence content in `observations.json#/representation_groups`; that equivalence is **not proof that two files represent the same execution**. Native caps remain after decompression. Gzip does not recover facts or value tails never serialized by the verifier.

### Saved supplemental schemas the coordinator can consume

| Family | Exact input paths/pointers and normalization |
| --- | --- |
| Event physical + strict-parser supplement | `events-payload-v8/evidence/03-frames-bytecode.json`: `/role` is `READ_ONLY_SUPPLEMENT_NOT_STRICT_REPLACEMENT`; `/results/i/{entry,originalSha256,candidateSha256}` bind the row. `/results/i/strictParserSupplement/{parser,equalFacts,allDifferenceCount,allDifferences,originalFacts,candidateFacts}` retains all parser facts. Difference fields are `{fact, original, candidate}`; rename only `candidate` to normalized `recompiled`. `/physicalMethodComparison` and physical snapshots are distinct evidence, not a substitute parser verdict. |
| HUD all-difference export | `hud-editor-v8/evidence/trial-01/inverse.facts.json` has `/schema = unchanged-oracle-all-facts-v1`. `/results/i/{entry,baselineSha256,candidateSha256,baselineFactCount,candidateFactCount,equalFactCount,allDifferenceCount,allDifferences}`; differences use `{fact, baseline, candidate}`. Normalize `baseline` to `original`, `candidate` to `recompiled`, preserving the raw pointers. |
| Network full stage facts, v7 and v8 | `network-rules-v7/evidence/selected-full-facts.json` and its v8 counterpart have `/stages/s/{stage,archive,archive_sha256,classes}`. `/stages/s/classes/c/{entry,sha256,facts,all_differences_unclipped}` binds a stage class and its full fact map. The `stage = original` row supplies the original class hash, selected by exact entry. Differences already use `{fact,original,recompiled}`. Some v7 candidate rows also carry `/original_present`; a zero-class stage remains empty, not a match. |

Before using any supplement to refine a native explanation, the coordinator must bind **exact entry, original class SHA, candidate class SHA, stage, namespace, comparison role, verifier source SHA and artifact SHA**. Check all-difference counts and that values are not clipped. Preserve the native status and its original cap flags even when a supplementary explanation is complete. The prototype exports `classifyFact()` for already normalized full supplemental facts; its `classify()` input intentionally accepts only native strict reports or normalized compiler envelopes. The saved supplemental observations in this child explain differences but do not override strict verdicts.

### Compiler receipts

Normalize compiler exits from explicit receipts, not a generic recursive `exit` search:

- `events-payload-v8/evidence/04-compile-result.json#/exitCode`, plus `/stderrSha256`, is one schema; its `04-compile-command.json` supplies the invocation.
- `client-values-v8/evidence/trials/trial01/compile.invocation.json:2-4,26-36` combines `/executable`, `/argv`, `/exitCode`, `/stderr` (a path string) and `/stderrSha256`.
- `hud-editor-v8/evidence/commands/trial-01-compile.result.json:4-17` instead has `/stderr/path`, `/stderr/sha256`, `/stderr/bytes`; its command is separate.
- `network-rules-v7/evidence/commands/compile-full-facts-helper.json` uses `/exit` and `/stderr`; that invocation is a **helper compile**, not a target-source compile.

Check native executable/argv and selected sources before assigning `phase = target_compile` or `helper_compile`; otherwise retain `unknown`. A successful helper never repairs a failed target compile. Error messages may be localized or use `-XDrawDiagnostics`; the prototype preserves the raw text and marks diagnostic inventories nonexhaustive instead of guessing a translation, a missing member descriptor or a successful build.

## JSON contract and coordinator consumption

`contract.schema.json#/$defs/Input` and `#/$defs/Output` are the machine-readable JSON contracts. `synthetic-input.json` / `synthetic-output.json` are explicitly invented examples, not client proof. No package installation is needed; the prototype uses Node standard modules only.

The coordinator should construct envelopes **after** validating the real artifact hash and receipt bindings. `artifact.sha256` is the hash of the saved source bytes: compressed bytes for a gzip artifact; JSON pointers address the decoded JSON. Carry `artifact.expanded_sha256` separately if applicable. `classify()` is pure and trusts the supplied metadata bindings; it does not open the artifact named by the envelope. The CLI reads only the explicitly supplied JSON or gzip-JSON envelope.

| Output pointer | Planner meaning |
| --- | --- |
| `/disposition`, `/integrity_issues` | Quarantine malformed/contradictory reports first. Missing compiler exits remain unknown. These are observations, never coordinator acceptance. |
| `/scope_id`, `/stage_id`, `/invocation_id`, `/namespace_id`, `/comparison_role` | Preserve explicit provenance dimensions. The inspection deliberately sets unreviewed namespace/comparison labels rather than inventing qualification. |
| `/report_errors/*`, `/selected_scope_matches`, `/report_limits` | Selected-scope gates and retained native policy limits. Errors are not attributed arbitrarily to one class. |
| `/rows/i/{entry,owner,status,original_sha256,recompiled_sha256}` | Exact class identity and strict outcome; ordinary versus adapted identity remains the coordinator's external qualification. |
| `/rows/i/categories`, `/rows/i/facts/j/{category,member,fact,underlying_family}` | Multi-label routing. Separate instruction, frame, exception table, code limits, access flags, metadata and presence differences. `member` retains exact name **and descriptor**. |
| `/rows/i/unsupported/{context,attribute,side,member_identity}` | Unsupported attributes retain their exact attribute/context. Side and member identity remain `UNKNOWN` when not serialized by the native report. This is not an attribute-only-success claim. |
| `/rows/i/limits/{fact_cap_reached_or_unknown,native_fact_set_exhaustive,any_values_clipped,unresolved_can_hide_additional_failures}` | Completeness gates. A visible frame-only prefix is insufficient to exclude hidden instruction or metadata failures. |
| `/rows/i/evidence`, `/rows/i/facts/j/evidence` | Source artifact SHA and exact native JSON pointer for every observation. |
| `/rows/i/exact_signature`, `/rows/i/facts/j/exact_signature` | Conservative observation identifiers. They include evidence identity to avoid merging clipped tails. |
| `/rows/i/facts/j/member_fact_identity` | Group the same fact across a trajectory while retaining exact owner, namespace, original hash, member name and descriptor. This groups identity, not repair equivalence. |
| `/rows/i/family_key` | Dashboard-only family count. Never use for deduplication, source edits, batching assumptions or planning identity. |
| `/diagnostics/i/{category,source_path,source_line,source_column,symbol,location,missing_class,descriptor,raw_block,evidence}` | Exact compiler context. `descriptor` is null because plain javac messages do not reliably serialize JVM descriptors. `missing_class` is populated only by explicit `class file for ... not found`. |
| `/phase`, `/exit_code`, `/limits/{stderr_complete,compiler_reported_cap,error_summary_count,parsed_error_count,diagnostic_inventory_exhaustive}` | Preserve compiler status and log/parser limits independently. Diagnostic inventory exhaustiveness is conservatively always false in this prototype. |
| `/acceptance_eligible`, `/rows/i/acceptance_eligible` | Always false. The caller must separately establish source closure, successful enclosing compiler scope, stage lineage and independent coordinator acceptance. |

Safe grouping is deliberately conservative. `exact_key` is a canonical JSON tuple, not delimiter-concatenated text. Class observation keys include scope, role, namespace, policy, original archive, stage, exact entry, both class hashes, native status/reason, source-artifact SHA, row pointer and all retained differences. Fact identity additionally retains the full parsed descriptor and entire fact key. Compiler keys retain invocation, source path and position, symbol, location and raw block. Do not normalize obfuscation strings, strip owners/descriptors, erase instruction indices, collapse `<absent>` into zero/empty, or equate clipped prefixes. Ordered arrays are sorted only in the separate **permutation-detection calculation**, never rewritten in the preserved evidence.

## Ranked integration actions

1. **Integrate schema and provenance normalization before retry planning.** Consume native strict roots and explicit compiler receipt variants, preserve compiler/strict/class/closure dimensions, quarantine count/schema conflicts, and retain unknown identities. No historical task needs to run to achieve this.
2. **Add three-axis completeness to every planner record.** Prefer pinned compressed native sources or validated selected projections for full selected-row evidence; consult already-saved full-fact supplements for clipped/capped explanations. If unavailable, return `NEEDS_SAVED_FULL_FACTS` or bounded unknown; do not treat unseen differences as absent.
3. **Use exact, multi-label member/fact routing.** The five event metadata permutations, the separate instruction/frame owner, HUD synthetic masks and Deprecated marker failures need distinct hypotheses. No automatic source rewrite, frame adaptation or metadata transformation is authorized by a classifier label alone.
4. **Connect compiler references to dependency-closed source planning.** For the event subset, retain the import/extends evidence and excluded-owner identity; the planner must account for that failed owner rather than harvest earlier individual MATCH rows or substitute an original target implementation.
5. **Keep unsupported-attribute coverage research separately versioned.** The native corpus here directly observes field/method `RuntimeInvisibleTypeAnnotations` rejections. `Record`, module and other unsupported boundaries are visible in the frozen source but are not new native target observations in this scan. Any extension belongs outside the frozen verifier/policy and requires its own exact-coverage compatibility work.

## Prototype checks and actual results

From repository root:

```text
node --test decompiled/roundtrip-candidates/acceleration-research-v1/02-failure-classifier/classifier.test.mjs
node decompiled/roundtrip-candidates/acceleration-research-v1/02-failure-classifier/inspect-evidence.mjs
node decompiled/roundtrip-candidates/acceleration-research-v1/02-failure-classifier/classifier.mjs decompiled/roundtrip-candidates/acceleration-research-v1/02-failure-classifier/synthetic-input.json
```

The final synthetic suite has **29 new metadata-only tests**, all passing, zero failures; `synthetic-tests.tap` preserves the actual run. Tests cover embedded-descriptor parsing, quoted `]/` names, capped/clipped reports, identical clipped displays, strict status/error separation, flags versus markers, multiset duplicates, compiler dependencies versus symbols, Windows drive paths, missing exits, conflicting exits, unsafe grouping, malformed metadata and local JSON-schema references. Contract checks parse the JSON Schema and resolve its local references; they do not claim an independent general-purpose JSON Schema validator was installed or run. The standalone CLI example returns `METHOD_FRAME`, selected failure and `acceptance_eligible = false`.

Saved-evidence inspection exits 0 with 134 accepted native report shapes, 0 quarantines, 0 malformed JSON inputs and 0 files over its 25 MiB compressed-file cutoff. Gzip expansion is bounded at 64 MiB. Four explicit saved supplemental artifacts were inspected as metadata, without invoking their original exporters. These are new observations about saved files, **not** fresh original/candidate comparisons, a benchmark or a measured recovery speedup.

The environment's `python` alias was unavailable; its read-only inventory attempt exited 1 before inspecting evidence. The implementation uses installed Node instead. One guessed read-only compiler-receipt pathname did not exist; no evidence claim is based on it. No writes occurred outside this child directory. The prototype does not resolve all localized/global javac grammars, independently authenticate envelope hashes, establish comparison direction from filenames, recover native-censored details, perform JVM verification, load target classes, or certify original source text, runtime behavior or dependency closure. V8 handoff observations remain subject to the coordinator's independent review.
