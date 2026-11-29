# Agent 07 — exact type-annotation oracle extension

Date: 2026-11-30. Research/prototype handoff; not an integrated verifier or a recovery claim.

Recommend a separate `resolved-class-structure-v2-type-annotations-exact` policy and executable. Keep `RecoveredClassVerifier.java`, `resolved-class-structure-v1`, existing reports, and accepted identities frozen. The extension must compare the entire old structural model plus both type-annotation attributes; equality of annotation fragments alone is insufficient.

New measured result: **266/266 new synthetic tests passed, zero failed**, using Node.js v22.22.3. No historical suite, target compiler, old oracle, transformation, or client class was executed. **Accepted client classes added: 0.** Runtime parity, full-client readiness, full-verifier compatibility, and speedup remain unmeasured.

## 1. Evidence and conclusions

Repository paths below are relative to the workspace root. JSON pointers identify saved records, not newly run target measurements. `saved-evidence-readback.json` collects the relevant saved facts and hashes 17 text/source inputs. Its `/post_read_pins_equal` is true and `/frozen_verifier_matches_published_sha256` is true. The latter matches the published source pin `cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`. This collection brackets its own reads; it is not an inventory of the entire shared workspace.

### Frozen verifier

- `fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java:14` names v1. Lines 535–537 accept major 45–69 with the existing restricted minor policy. Lines 578–694 dispatch attributes and fail on unknown ones, including the two type-annotation attributes.
- Lines 697–706 retain annotation element-name/value pairs in a list, in encoded order. Lines 708–725 preserve element tags and symbolic CP values. Lines 380–383 retain numeric CP bits; a new parser must not introduce float/NaN conversion.
- Lines 729–899 decode instructions and labels. In particular, line 742 folds `ldc_w` to `ldc`; the frozen model does not adopt the supplemental audit's compact/wide-local or `goto_w` folding. Lines 893–895 map offsets to instruction ordinals and allow code-end only when requested.

### Existing supplemental audit

`fabric-mod/tools/deobfuscation/TypeAnnotationAudit.java:530–594` implements all 22 target tags, context checks, ranges, paths, and element parsing. It is useful design evidence but cannot become the strict extension unchanged:

1. Lines 598–603 use a `TreeMap` for annotation pairs. This loses encoded pair order relative to v1. New type annotations must retain ordered pairs, including nested annotations.
2. Lines 349–352 and 408–419 normalize more bytecode forms than v1. Reusing those normalized instructions would broaden structural equality outside this extension.
3. Lines 551–553 bound a formal index by descriptor parameter count. That can be a conservative safety cap; it does not prove a source-to-descriptor ordinal mapping. JVMS explicitly warns that those ordinals need not correspond.
4. Line 576 requires `invokedynamic` for reference targets 45/46. The proposed profile checks the instruction boundary without assuming one universal lowering for reference expressions; the annotation target itself remains exact. This does not weaken the unchanged comparison of the actual instruction stream.
5. Lines 609–613 add byte/char/short/boolean value-range checks. The new fragment model instead retains the raw integer CP bits, as the frozen annotation model does. A binary value that is not expressible by Java source must never be silently narrowed or rewritten.
6. `fabric-mod/docs/deobfuscation/roundtrip/type-annotations-v4.md:71–89` records major 52–65, depth/node/symbol limits, no separate output cap, and 174 cases with successful last observations. The initial complete batch passed 171 and failed 3; only the corrected three were rerun. That is **not** a complete 174-case run on the final binary. None was rerun here.

### HUD Visibility: useful priority, no predicted MATCH

The exact outer entry is:

`com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class`

Its builder appends `$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC` before `.class`.

- `decompiled/roundtrip-candidates/hud-editor-v7/evidence/metadata-barriers.json#/records/1` identifies the outer method `COCIOHCCRRICOHHIOOIRCRHRIIRIRC(Ljava/lang/String;)Lcom/moonsworth/lunar/client/util/RCRCIRCCHIIHOCCRRICHICCCRHRHIH;` with `RuntimeInvisibleTypeAnnotations`.
- The same file `/records/0/fields` identifies four builder field barriers: `IRIIIRRROICCRROIRIRCCCIHORRIOH`, `CIHORHRRCHHIHHCRICOCRICHCIHHCH`, `OIOCHCIRHIHOIHOORIHHHRHICCCICO`, and `OOHIIOIHIHHRCIRORHROOHRIOIRHRO`.
- `.../hud-editor-v7/evidence/original-hud-preflight.json#/records/0` and `/records/1` record major 61, minor 0. The builder's four type attributes each have 8-byte payloads; the outer method's has 9 bytes. Attribute lengths alone do not disclose the complete annotation payloads.
- `.../hud-editor-v7/evidence/commands/original-disassembly-1.stdout.txt:141–147` records the outer invisible `Nullable` type annotation at formal index 0 alongside a distinct parameter-declaration annotation. These are two different attributes and must stay distinct.
- `.../hud-editor-v7/evidence/trial-01-full-final.strict.json` has `/selected:3`, `/matched:1`, `/unresolved:2`, `/selected_scope_matches:false`. The exact outer and builder rows remain UNRESOLVED. The third MATCH is another selected class, not permission to promote this closure.
- The Visibility source at `.../hud-editor-v7/sources/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.java:22` already spells `@Nullable`; builder source fields are at lines 79–87. Spelling an annotation in source does not establish emitted type metadata with the actual dependency.

The saved evidence establishes a parser barrier, not annotation equality or equality of all facts hidden behind the first barrier. A future inventory of the exact saved original/generated pair is required. This work did not read either class binary or run that inventory.

### Dispatcher: metadata and implementation remain separate failures

Exact dispatcher entry:

`com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class`

- `decompiled/roundtrip-candidates/events-dependency-v5/evidence/dispatcher-implementation-assessment.json` records 38 methods and 9 fields on each side, agreement of the compared declarations, 31 instruction-identical methods, 7 instruction differences, 6 handler differences, and 22 frame differences. Categories overlap; they are not additive failed-method counts.
- `.../events-dependency-v5/evidence/03-names-bytecode.json#/results/2/strictParserSupplement` retains `UNCHANGED_ORACLE`, UNRESOLVED, and the unsupported method type-annotation diagnostic. Its snapshots are a supplement, not strict acceptance.
- Original saved javap text `.../events-dependency-v5/evidence/inspect-original-javap-stdout.log:1044–1048,1210–1212,1342–1344` contains three invisible type-annotation sections and four nodes: formal indices 1 and 2, then two method returns. The complete saved candidate javap text contains no type-annotation section. This is a newly recorded inspection of saved text, not a fresh binary-parser measurement.
- `fabric-mod/docs/deobfuscation/roundtrip/events-dependency-v5.md:64–99` records a successful complete compiler scope emitting four classes but final strict counts 0 MATCH, 1 MISMATCH, 3 UNRESOLVED. Record barriers and the nested enum frame mismatch do not disappear with type-annotation support.

Inference from these saved facts: parsing the metadata should expose additional differences, not justify a new match. No fresh target status is assigned here.

### Actual annotation dependencies constrain source recovery

`decompiled/roundtrip-candidates/lifecycle-v3/evidence/annotation-blockers.json#/actual_original_jar_dependencies` pins the bundled annotation classes. Their saved javap `/log` strings are in `.../lifecycle-v3/evidence/setup/javap-annotation-Nullable.json` and `javap-annotation-TestOnly.json`.

- The saved bundled `Nullable` has CLASS retention, but its Target does not include TYPE_USE. Existing declaration annotations cannot automatically reproduce original type-use attributes with that dependency.
- The saved bundled `TestOnly` has SOURCE retention, so its source use cannot reproduce a required binary annotation under the recorded dependency. This is a distinct metadata obstacle, not a reason to enlarge this extension's attribute allowlist.
- A concrete saved negative control is `.../type-annotations-v4/evidence/selected-reports/02-lifecycle-subscription.json#/differences/0`: two original invisible formal-parameter nodes versus an absent generated attribute, `annotation_equal:false`. The controller report also has missing nodes and synthetic member identity differences. These remain historical supplemental results.

Do not substitute a fabricated annotation declaration, change retention/targets, copy original attributes, graft instructions/frames, or suppress the mismatch to get a passing report.

## 2. Proposed policy and report contract

**Policy:** `resolved-class-structure-v2-type-annotations-exact`.

**Implementation boundary:** a new separately named tool, its own build output, tests, schema, and provenance. No patch to the frozen source, no silent default-policy change, no wrapper that strips new attributes before invoking v1. Review reuse of v1 source logic into the new implementation separately; this prototype does not import it.

**Meaning of exact:** equality of resolved structural facts under precisely the frozen core normalizations plus the annotation rules specified here. It does not mean byte-for-byte class identity, source-text identity, JVM linkage/type-flow validity, or runtime equivalence.

**Supported extension locations:** class, field, method, and nested Code. Both attribute names are recognized independently. Type attributes require major 52–69 and minor 0 in this proposed profile. Inputs without type attributes retain v1's existing version acceptance and failure behavior. Preview files remain unsupported. The SE17 and SE25 official format endpoints were consulted; implementation/version-boundary tests remain a release gate, not an accomplished claim.

**Deferred:** `Record` and record-component contexts, modules, every other unknown attribute, and anything else v1 refuses for a reason independent of these two attribute names. JVMS permits record-component type annotations; rejecting them here is an explicit scope boundary, not a claim that they are illegal JVM metadata. Records/modules require separate versioned work, not opportunistic skipping.

A future full report must retain exact owner/entry identity, full-scope membership, both input hashes, new tool source/binary hashes, compiler provenance when applicable, policy/schema/limit-profile IDs, complete parse state, old-core and new-attribute differences, and typed diagnostics. A missing requested class, duplicate entry, failed process, partial parse, resource failure, or unsupported attribute yields UNRESOLVED. Two fully parsed unequal models yield MISMATCH. MATCH requires all core and extension facts equal for the complete selected class. Supplemental equality never authorizes MATCH.

Keep old and new rows side by side, keyed by policy and input hashes. Do not relabel saved v1 UNRESOLVED rows as v2 results or overwrite old acceptance totals. Whole selected scope and source closure acceptance are additional coordinator decisions after every emitted/required member is accounted for. Runtime and whole-client claims remain false unless independently established.

### Canonical representation and order

Use existing exact class/member keys and existing core fact values. New keys are `<scope>/attributes/RuntimeVisibleTypeAnnotations` and the invisible equivalent. Each present key contains an **ordered list** of:

`[target_type, target_info, ordered_type_path, [annotation_descriptor, ordered_element_pairs]]`

The fragment prototype uses nested arrays with the same information, not the future full-verifier wire schema. An absent key and a present empty list differ. Preserve visibility, annotation duplicates, annotation-array order, local-table order and duplicates, path order, pair order, and element-array order. Keep the target tag even where union payload shapes coincide. Attribute-table placement order alone does not matter, consistently with keyed core facts. Duplicate occurrences of either singleton type-annotation attribute fail closed. Duplicate element names in a new annotation fail closed; do not alter the old annotation parser's treatment of old attributes.

Resolve CP indices to exact symbols; different CP numbering may compare equal. Preserve UTF-16 code units, annotation descriptor, element names, scalar tags, and full integer/long/float/double bit patterns. Do not coerce boolean values, round longs through JavaScript numbers, canonicalize NaNs, expand defaults, sort pairs, deduplicate repeated annotations, normalize Unicode, or alias owners/methods. Nested annotation pairs follow the same order rule.

## 3. Complete target coverage

Hex values below enumerate all 22 legal target tags and every `target_info` union. Payload integers are unsigned. These proposed checks supplement complete core parsing; they do not reinterpret or repair metadata. Format reference: official JVMS 4.7.20, 4.7.20.1, 4.7.20.2 and 4.7.21, identified in `official-sources.json`.

| Tag | Location | Union and exact facts/checks |
| --- | --- | --- |
| 00 | Class | `type_parameter_target`: u1 parameter ordinal; bound against parsed class Signature parameters. |
| 01 | Method | Same union; use the method/constructor Signature, not the owner's parameters. |
| 10 | Class | `supertype_target`: u2; preserve 65535 superclass sentinel or exact interface ordinal. Require an actual superclass for the sentinel and reject it on interfaces; other values index the ordered interfaces table. |
| 11 | Class | `type_parameter_bound_target`: u1 parameter, u1 bound. Require the actual Signature slot; an absent class bound does not turn interface bound 1 into bound 0. |
| 12 | Method | Same two ordinals, in the method/constructor's Signature scope. |
| 13 | Field | `empty_target`: no payload; field identity is enclosing context. Record components remain deferred. |
| 14 | Method | `empty_target`: retain return/constructor-result target; reject class initializer context. Constructor result is not rewritten to descriptor return `V`. |
| 15 | Method | `empty_target`: receiver; reject static context. Do not insert an implicit parameter index. |
| 16 | Method | `formal_parameter_target`: preserve u1 ordinal. Descriptor parameter count is only a conservative upper cap, never a local-slot count or a source-ordinal mapping. |
| 17 | Method | `throws_target`: u2 index into the exact ordered Exceptions table; not a CP index. Missing/out-of-range table is unresolved. |
| 40 | Code | `localvar_target`: ordered u2-counted rows of start_pc, length, slot; convert valid endpoints to frozen labels and preserve slot. |
| 41 | Code | Same range union for resource variables, distinguished by target tag. |
| 42 | Code | `catch_target`: u2 handler-table ordinal; preserve it plus canonical referenced handler tuple. Equal duplicate handler tuples must not collapse their ordinals. |
| 43 | Code | `offset_target`: u2 instruction offset; label it and require instanceof opcode 193. |
| 44 | Code | Same union for allocation; support new/newarray/anewarray/multianewarray (187/188/189/197), retaining the actual core opcode. |
| 45 | Code | Same union for constructor reference; validate a real instruction boundary without inferring a mandatory lowering opcode. |
| 46 | Code | Same union for method reference; retain distinct tag and exact boundary label. |
| 47 | Code | `type_argument_target`: u2 offset plus u1 intersection-cast type ordinal; no fabricated checkcast or erased-type arity bound. |
| 48 | Code | Same union for generic constructor invocation/new; offset may precede final invocation, followed by exact argument ordinal. |
| 49 | Code | Same union for method invocation; preserve expression instruction label and argument ordinal, without aligning by source line. |
| 4a | Code | Same union for constructor-reference type argument. |
| 4b | Code | Same union for method-reference type argument. |

Signature-dependent parameter/bound checks require a bounded syntax parse retaining actual slots and correct method scope. Recursive F-bounds must not expand type variables. If the needed Signature cannot be established, return a context/unsupported diagnostic; never invent a bound or simply retain an unchecked CP index. Attribute order cannot affect this: decode enclosing context first, or defer references until it is available. The prototype receives this context already decoded and does not test Signature parsing.

Formal indices require particular care. JVMS 4.7.20.1 states that formal-parameter ordinals need not match descriptor ordinals. Preserve the u1 unchanged; never shift for `this`, synthetic enclosing-instance/enum parameters, long/double slots, parameter annotation tables, or MethodParameters. The proposed cap can conservatively refuse unusual unsupported provenance. It does not justify inferring the annotated type, reconstructing synthetic-source parameters, or declaring Java expressibility. Constructor/lambda/synthetic-parameter integration fixtures are mandatory before release.

For local/resource rows, add start and length in a wider integer before testing `end <= code_length`; reject wraparound, truncated rows, invalid starts/endpoints, and slot `>= max_locals`. Allow an empty table and a zero-length range at a valid instruction start. A range start must be inside Code; only an end may use the code-end sentinel. Retain overlaps, duplicates, and encoded row order. One slot check is not proof of a category-2 local's width or live type; the attribute does not itself encode that type, and the profile does not fabricate it from optional debug tables.

### Type paths

Retain the u1-counted ordered pairs. Kinds 0/1/2 mean array element/inner type/wildcard bound and require argument zero. Kind 3 retains its u1 type-argument ordinal, including 255. Reject kind >3, nonzero argument on 0–2, truncation, and impossible byte lengths. Do not sort or flatten paths. Encoding equality is not proof that a path is inhabitable in an externally resolved generic type. External generic arities and erased expression type arguments are outside this structural comparison claim.

### Recursive element values

| Tags | Required resolved representation |
| --- | --- |
| B C I S Z | Exact tag plus CONSTANT_Integer raw 32 bits. No narrowing or boolean coercion. |
| F | Exact CONSTANT_Float 32 bits, retaining signed zero and NaN payload. |
| J | Exact CONSTANT_Long 64 bits. |
| D | Exact CONSTANT_Double 64 bits. |
| s | CONSTANT_Utf8 code units, never CONSTANT_String. |
| e | Object-type descriptor and exact enum constant name, through two Utf8 entries. |
| c | Utf8 return descriptor, allowing primitive, array, object, or `V`. |
| @ | Nested object-type annotation descriptor and ordered pairs, recursively. |
| [ | Ordered recursive value list; retain empty arrays and exact count. |

Require nonzero in-range CP references with the correct tag, excluding long/double holes; consume complete descriptors and legal names. Unknown element tags fail closed. Do not load annotation classes, resolve enum fields, or expand annotation defaults. Raw values with no faithful source expression remain a source recovery obstacle, even when structurally comparable.

## 4. Offset normalization and whole-core equality

Decode Code once using the new implementation's reviewed copy of frozen v1 logic. Annotation offsets, range endpoints, branches, handlers, and frames must all use that same instruction-ordinal map. The existing `ldc_w`/`ldc` normalization can alter byte offsets while retaining instruction identity; annotation labels must follow the normalized instruction ordinal. Switch padding also must not produce fake instruction labels. Actual `nop` instructions remain in the stream.

Do not import the audit's extra `goto_w`, compact-local, wide-local, or wide-iinc equivalences. Do not remove no-ops, instructions, handlers, stack maps, max_stack, max_locals, bridge/synthetic members, debug facts retained by v1, or declaration metadata. Any unequal core fact remains a mismatch even if annotation fragments match. Never remap labels by nearby opcode, source line, method name similarity, or a longest-common-subsequence alignment.

For 45–4b, boundary validation is intentionally not an assertion about final invoke/checkcast opcodes. The prototype constructs qualifier-start contexts to exercise this policy; it does not establish that a particular compiler emits each synthetic context. Future compiler fixtures must validate actual supported lowerings independently. Catch-all handler targets likewise receive structural representation, not a fabricated Java catch type.

## 5. Bounds, resources and failure behavior

Preserve the v1 core input ceiling (64 MiB) and existing core parse behavior on inputs with no type attributes. Apply an extension-specific, versioned budget to all new type attributes across one class, not freshly per attribute or member:

| Extension budget | Proposed default / prototype behavior |
| --- | --- |
| Individual attribute | 8 MiB, checked before slicing/allocation. |
| Code | 1..65535 bytes, inherited from validated core decoder. |
| Recursive element depth | 64, checked before descent. |
| Target/path/pair/value/range work nodes | 250,000 aggregate per class. |
| Individual resolved text | 1,048,576 UTF-16 code units. |
| Aggregate charged resolved text | 16,777,216 UTF-16 code units; charge repeated resolutions. |
| Serialized extension facts | 8 MiB UTF-8 output; check while constructing, before append. |

The fragment's symbol counters deliberately measure UTF-16 code units, **not bytes**. UTF-8 output has a separate byte counter. A future full implementation must cap and account for the entire extension fact set once, and bound diagnostic/whole-report output independently. Do not apply a new extension-output limit to old-only facts and silently change old decisions. If a release cannot preserve this distinction, report the restricted compatibility domain explicitly rather than claiming universal v1 compatibility.

All u2 counts require lower-bound byte feasibility checks before iteration; u4 lengths must not wrap into signed integers. Reject payload and table trailing bytes. Unknown targets, wrong contexts, duplicate singleton attributes, unsupported versions, malformed descriptors, CP errors, invalid labels, and budget excess remain distinguishable diagnostics with UNRESOLVED status. Process termination, unexpected internal exceptions, and incomplete reports cannot establish equality. No partial fact inventory can be promoted to a successful comparison.

## 6. Prototype and actual new measurements

Files authored only in this assigned directory:

- `prototype/type-annotations-v2-prototype.cjs`: standalone metadata-fragment parser/comparator. Reads a synthetic attributes_count and attribute_info fragments containing only the two type attributes, plus supplied CP/context objects. It imports no existing tool and has no classfile reader, archive reader, JVM, compiler, or class loader.
- `prototype/synthetic-mutations.cjs`: all-new, in-memory fixtures; emits `synthetic-test-results.json`. No old test/fixture files or target binaries are inputs.
- `collect-saved-evidence.cjs`: saved text/JSON/source readback and pins only; emits `saved-evidence-readback.json`. It hashes source and text inputs, never classes/JARs.
- `official-sources.json`: official section references, consultation date, and scope.
- `RESULT.md` and `result.json`: human and machine handoff.

Commands, from this directory:

```powershell
node prototype/synthetic-mutations.cjs
node collect-saved-evidence.cjs
```

Actual synthetic command completed successfully: Node v22.22.3, **266 tests, 266 passed, 0 failed**. The test report includes SHA-256 pins of both exact prototype sources used in that complete run. Each every-prefix row checks multiple truncations, and each both-visibilities row checks both names; 266 is the named-test count, not the number of individual assertions or generated byte inputs. The collector was rerun after its exact-entry filter was corrected to exclude an unrelated same-suffix HUD class; this is solely a new read-only text collector, not a historical target measurement.

Measured groups include every target under both visibilities; every target's other three containing contexts; every strict prefix of each union fixture; reserved targets; all scalar tags/wrong tags; enums/classes/nesting/arrays; reordered pairs/annotations/arrays/paths/ranges; absent versus empty; visibility; duplicate attributes/names; CP renumbering, holes and invalid indices; raw NaN/signed zero distinctions; formal/bound/supertype/throws/catch indices; local zero/empty/overflow/slot cases; Code interior/end offsets; allocation families; expression qualifier-start boundaries; type argument bytes; changed instruction/max_stack context; length/count/trailing failures; depth/node/text/attribute/output budgets; and no-positive-claim flags.

The width-normalization test supplies two already-canonical identical core instruction arrays with different raw offset maps. Its test label is `ldc-width-offset-label-normalization`; **no ldc decoder is exercised**, and the constructed context is not evidence of a legal executable class. The test shows use of supplied ordinal maps only. It must not be cited as a full frozen-decoder compatibility test.

Prototype statuses are `SUPPLEMENTAL_FRAGMENT_EQUAL`, `ANNOTATION_DIFFERENT`, and `UNRESOLVED`. Every comparison sets `strict_match_proven:false`, `runtime_proven:false`, `whole_client_proven:false`, and `client_classes_added:0`, including identical well-formed fragments.

### Explicit prototype limitations

This is not production parser code. CP decoding/modified UTF-8, whole CP validation, Signature syntax/bounds extraction, enclosing-member identity, bytecode decoding, branches/switches/frames/bootstrap validation, complete class version checks on empty fragment tables, and whole-class scope/closure checks are supplied or absent. The prototype receives trusted, coherent synthetic context objects; missing or inconsistent objects can cause an internal exception and unsuccessful process, not a usable UNRESOLVED report. Canonical output bounds apply to one supplied fragment table, not a class inventory. Context serialization can repeat objects already supplied by the caller. No alternate reader, fuzz campaign, hostile-process memory measurement, independent class parser, actual compiler lowering, or v1 differential run was measured here.

The prototype accepts major 52–69 for nonempty attribute tables but new positive fixtures use major 61; it does not demonstrate every supported class version. It structurally compares type paths without external type inhabitation or retention checks. None of the tests proves source re-expression or full class correctness.

## 7. Java re-expression feasibility

Treat parser support, Java expressibility, and complete compiler reproduction as three different gates:

1. **Parse** every recorded target/path/value exactly without suppressing it. This prototype addresses a metadata-fragment portion of that gate.
2. **Establish source feasibility** using actual pinned annotation declarations, Target, Retention, source level, compiler flags and dependency classpath. Relevant syntax exists for type parameters/bounds/supertypes, fields/returns/receivers/parameters/throws, local/resource/catch types, instance tests/allocations/casts and explicit invocation/reference type arguments. Syntax alone does not force original pair/annotation order, synthetic member identities, offsets, live ranges, handler choice, frames, or instruction lowering.
3. **Compile the full owner/nested/dependency closure and compare it under the released full policy.** Invisible versus visible attributes depend on actual retention. Declaration-only and type-use annotations may coexist or be emitted differently according to the actual Target. No source mutation should be attempted solely because the parser can now read a barrier.

Examples of conservative blockers: the saved Nullable/TestOnly declarations above; binary empty attributes a compiler does not emit; duplicated/ordered metadata with no matching source emission; explicit values carrying raw NaN payloads; annotations on synthesized lambda/bridge methods; catch-all annotations with no legal matching source catch; erased casts and qualifier offsets that a chosen compiler lowers differently. These are feasibility questions, not reasons to weaken equality. JLS 9.6.4.1, 9.6.4.2 and 9.7.4 govern applicability/retention context; source details are recorded in `official-sources.json`.

## 8. Mandatory future acceptance gates

These are **proposed coordinator work, not commands executed in this research scope**. A release is blocked until they pass.

| Gate | Required evidence and acceptance condition |
| --- | --- |
| G0 Freeze and provenance | Independently verify v1 source/binary/report pins; separate policy/executable/build/report/cache namespaces. No edits to or report relabeling of v1. |
| G1 Old-only compatibility | Compare every existing accepted/refused synthetic and saved baseline case in a newly authorized independent scope. For inputs with no new attributes, identical old fact keys/values, status, decision-bearing diagnostics, class selection and scope counts. Report-envelope policy/provenance differences are expected and explicitly excluded. No MATCH→MISMATCH/UNRESOLVED or refusal→MATCH. Historical baseline rows stay immutable. |
| G2 Core projection | For new attributes, project full v2 facts to old keys and independently check reviewed v1 core semantics; no byte-stripping oracle shortcut. Add negative controls for compact vs ordinary/wide locals, goto vs goto_w, nop insertion, handlers, frames, max_stack/locals, member names and all retained old attributes. Only frozen normalizations may compare equal. |
| G3 Exact metadata | Complete final-binary synthetic run covering all 22 tags, both attributes, all legal contexts, every union/path/value, pair order, duplicates/presence, CP renumbering, references and malformed/count/length cases. Include independent full-class encodings and exact-end/past-end resource boundaries, not only the supplied-context fragments. |
| G4 Enclosing context | New compiler fixtures for constructors, enum/enclosing-instance/mandated/synthetic parameters, lambda annotation placement, absent class bound, recursive F-bounds, reordered attributes, absent Signature/Exceptions and records/modules remaining refused. Prove no accidental formal-index/slot mapping. |
| G5 Code labels | Independent new decoder fixtures for ldc/ldc_w length changes, switch padding, range ends, duplicate/catch-all/multi-catch handlers, reference qualifiers, erased/intersection casts and all invocation/reference argument targets; preserve all non-annotation Code facts. |
| G6 Failure and budgets | Whole-class aggregate budgets, hostile supplied contexts eliminated by internal parsing, malformed unused/unselected attributes rejected, deterministic diagnostics, output cap, no positive after timeout/OOM/internal exception/partial output. Record exact limit profile; prove no hidden old-only acceptance change. |
| G7 Source feasibility | Pinned real dependencies/targets/retention and actual complete compiler closure. Original-only annotations remain an observable mismatch; no fabricated dependency, metadata graft or synthetic name alias. |
| G8 Independent saved-scope evaluation | Coordinator-authorized new full-policy reports for exact HUD and dispatcher pairs, all emitted classes and required closure, separate compiler/scope/metadata/core outcomes, full provenance. Do not translate supplemental counts into strict rows. |
| G9 Promotion and progress | Independent review accepts the new policy and each complete closure. Keep ordinary/adapted identities separate and old rows intact; publish only newly established gains. No runtime/full-client conclusion from structural matches. |

`result.json#/compatibility_gates` encodes the same identifiers; all execution statuses are pending. The 266 tests satisfy only the fragment demonstration portion of G3, not any release gate in full.

## 9. Ranked actions and integration boundaries

1. **P0 — Specify/freeze policy before integration.** Retain this handoff's ordered-pair/core-label rules and explicit record/module boundary. Build the new tool separately and run G0–G2 under coordinator authorization. Do not transplant the audit's comparer or bytecode normalizer wholesale.
2. **P1 — Close parser/context and final-binary test gaps.** Internally derive CP/Signature/Code context, aggregate extension budgets per class, bound full output, and meet G3–G6 using new independent fixtures. Keep this Node module a prototype, not a strict result generator.
3. **P2 — Triage source feasibility from saved gaps first.** The pinned annotations can make a straightforward javac re-expression impossible. Obtain a legitimate reproducible source/dependency/compiler explanation before spending target compilation budget; never manufacture new declarations to match old metadata.
4. **P3 — Evaluate HUD's complete outer/builder closure.** It is a focused metadata-barrier candidate, but missing annotation equality and all post-barrier structural facts must be measured. Preserve the saved 1/0/2 scope result.
5. **P4 — Keep dispatcher as a negative control until implementation gaps close.** Saved missing type annotations coexist with instruction/handler/frame differences and unresolved nested Records. Parsing support does not address these failures.
6. **P5 — Measure throughput only after release correctness.** If an acceleration claim is desired, compare complete bounded parsing/serialization at fixed inputs, limits, environment and acceptance semantics. This research ran no timing benchmark and promises no speedup.

All writes in this handoff are confined to `decompiled/roundtrip-candidates/acceleration-research-v1/07-type-annotation-oracle-extension/`. No Git commands, delegation, shared tool edits, original class reads/promotions, target execution, old test execution, or target compilation were performed. Official specification text was the only network material consulted. The shared README's accepted baseline is unchanged by this work.
