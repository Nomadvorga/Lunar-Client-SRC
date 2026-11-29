# Agent 12 — reusable static original-archive metadata index

Completed 2026-11-30. Research and synthetic prototypes only. All writes are in
`decompiled/roundtrip-candidates/acceleration-research-v1/12-original-archive-index/`.
No Git, delegation, JVM, client loading, original-archive opening/hashing, large
table scan, historical test replay, or accepted recovery promotion occurred.

## Recommendation and integration boundary

Add a separately versioned **OriginalArchiveIndex v1** with two independent layers:

1. An immutable archive-member catalog keyed by `(archiveSha256, centralDirectoryOrdinal)`.
2. Entry-independent parsed facts keyed by `(parserKey, uncompressedClassSha256)`.

Add source-unit associations and closure decisions as a third, separately keyed
derived view. Archive members, JVM binary owners, lexical/source ownership, nests,
symbolic member owners, actual declaring members, and recovered proof identities
are different identities. Preserve each distinction. Nothing in this proposal
replaces or relaxes `RecoveredClassVerifier.java`.

Deliverables: `schema.json` defines six exact JSONL record alternatives;
`synthetic-wire-examples.jsonl` contains shape examples with explicitly synthetic
placeholder digests; `prototype.cjs` tests a deliberately limited byte/ZIP/cache
model; `validate-contract.cjs` tests the wire shapes. These are implementation
inputs, not a completed production original-JAR index.

## Observed repository evidence

| ID | Concrete evidence | Observed fact and implication |
| --- | --- | --- |
| E1 | `fabric-mod/build/deobfuscation/bytecode/report.json:4-27,31-43` and `fabric-mod/docs/generated/deobfuscation-bytecode-summary.json:4-43` | Saved report records original SHA `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`, 58,984,756 bytes, 18,610 archive entries, 17,432 parsed classes, zero failed and zero multi-release class entries. These are historical saved observations, not fresh verification of the archive. |
| E2 | `fabric-mod/tools/deobfuscation/BytecodeIndex.java:19-27,122-205,283-313` | Tables cover headers, declarations, inheritance, code operands, bootstraps and handlers. Each run hashes the whole JAR before/after and parses selected classes. `Data` contains entry/release/bytes and entry-prefixed rows, so it is unsafe to cache and reuse unchanged under a different archive name. |
| E3 | `fabric-mod/tools/deobfuscation/BytecodeIndex.java:338-449,494-608,611-738` | Existing bounded Reader, strict modified UTF-8, constant-pool validation, descriptor and instruction decoder are reusable implementation references. Major 45..65. Most attributes are opaque counts, including source/ownership/nest information. |
| E4 | `fabric-mod/tools/deobfuscation/RecoveryDependencyFrontier.java:126-181,185-250,368-423,449-463` | Re-enumerates archive base class names, creates a parser per expansion, supplements metadata with a second framing/constant-pool walk, collapses ownership and nests to generic metadata references, and uses first-`$` source-file fallback as a hint. It correctly treats collision origins as ambiguous and reflection strings as non-traversable. |
| E5 | `fabric-mod/tools/deobfuscation/FindRecoveryDependencyInputsV5.java:139-190,194-204` | Preserves exact base/MR distinctions, CRC observations and duplicate failures. At lines 170 and 182, parsing precedes `CLASSES.putIfAbsent(hash, ...)`: the hash map retains parsed results but does not avoid repeated parsing. Its depth-one references include all CP class/member entries; BytecodeIndex's code references alone do not. |
| E6 | `fabric-mod/tools/deobfuscation/ClassAnnotationIndex.java:15-19,491-510,512-592,595-681` | Existing bounded ZIP directory/ZIP64 preflight, raw-byte digest and CRC stream, path/MR checks, staging publication and duplicate-entry policy are useful. The duplicate workaround uses a bounded sequential payload pass. Do not reuse that whole-archive rescan merely to catalog duplicates: directory records suffice to mark every duplicate ineligible. |
| E7 | `fabric-mod/tools/deobfuscation/SourceRecovery.java:119-122,153-189,313-359` | Parses original and selected source maps independently, including unchanged content, in 96-file parser-only batches. It records source hashes and syntax/provenance, not attributed dependency closure. Its source-manifest rows can be pinned input to the derived source view. |
| E8 | `fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java:531-543,580-695` | Frozen oracle accepts major 45..69, excludes preview minors, records version, parses ownership/nest metadata and rejects unsupported attributes. Its version/attribute policy differs from BytecodeIndex; metadata-cache acceptance must never imply oracle acceptance. |
| E9 | `fabric-mod/tools/deobfuscation/RecordStructureAudit.java:144-198,226-275` | Independent supplemental parser provides ordered Record/component, annotation, nest and unknown-attribute facts. Debug/frame data remain excluded in that audit. Use as coverage guidance, not an excuse to alter the frozen oracle. |
| E10 | `fabric-mod/tools/deobfuscation/BYTECODE-INDEX.md:60-66,96-112,114-156` | A fatal run may leave unfinished outputs and an old summary; artifact digest/receipt validation is required. CSV needs a real CSV parser; operand owners are symbolic and dynamic sites do not identify runtime callees. |

Only the small saved reports and source code were read. The existing table directory
was listed to confirm file names. In particular, `references.csv` was **not** read
or hashed: its saved size is 569,468,608 bytes (E1, line 40).

## Exact wire contract

`schema.json` is JSON Schema draft 2020-12. One record per UTF-8/LF JSONL line;
no comments, duplicate JSON keys, non-finite numbers or ambiguous blank sentinels.
All byte counts/offsets are nonnegative safe integers; a production reader using
longs must reject values outside the schema range. All hashes are lowercase hex.
Unavailable and inapplicable values are `null`; absence from an array is meaningful
only when its associated feature is COMPLETE. Arrays preserve classfile order
except explicitly declared reference inventories; their ordinals are zero-based.

| Record | Primary key / required join | Exact meaning |
| --- | --- | --- |
| `manifest` | SHA-256 of its exact published bytes | Commits one original archive identity, parser key, producer/config limits, explicit selection, admission receipt and all artifact digests/counts. State must be COMMITTED. |
| `archiveMember` | `id = {archiveSha256, centralDirectoryOrdinal}` | One physical central-directory member, including resources/directories/invalid paths/duplicates. Carries original raw name bytes in base64, decoded name status, duplicate occurrence, CRC/sizes/flags/compression/offset, raw-byte validation and class-identity binding. |
| `classFacts` | `(parserKey, classSha256)` | Complete accepted output under that parser profile: header/version/owner/super/interfaces, field/method declarations, attribute inventory, ownership/nest facts, class/member/dynamic references, bootstrap adjacency and a per-feature coverage vector. Contains no archive path/release/source-proof status. |
| `parseFailure` | `(parserKey, classSha256)` | Deterministic byte-parse failure with stage/code/offset. Container I/O failure and archive-member owner mismatch are not class-parse failures and must not poison this cache. |
| `sourceBinding` | `(sourceInventorySha256, unitKey, association)` | Independently pinned source unit, original archive-member associations, source hash, compilation receipt/mode and completeness. Filename/SourceFile/ownership hints remain UNKNOWN. |
| `closureView` | `viewKey` | Exact-base derived graph, including typed witnesses, source units, resolution candidates, blockers, and policy-specific planning status. It asserts neither compilation nor equivalence. |

Class facts define implicit graph nodes as follows:

- Class-content node: `(parserKey, classSha256)`; header owner is a label, not its key.
- Archive-member node: `archiveMember.id`; member binding points to the content key.
- Field/method declaration node: `(contentKey, kind, declaration.ordinal)`; name plus
  descriptor is checked unique within its kind, and its ordinal is classfile order.
- Symbol node: `(kind, owner, name, descriptor)`; CLASS has null name/descriptor.
  FIELD/METHOD/INTERFACE_METHOD require nonnull name/descriptor. Owners are exact
  slash-separated internal names, never lowercased, split on `$`, or path-normalized.
- Attribute node: `(contentKey, attribute.ordinal)`; ordinal is global preorder
  through the class, fields, methods, Code and Record component attribute trees.
  The parent ordinal, scope and declaration/component ordinal remove ambiguity.
- Type-reference edge: `(contentKey, typeReference.ordinal)` to a symbolic class.
  `encodedType` preserves the full original descriptor/array/signature text when
  applicable; `targetOwner` is one object component. Primitive arrays have no object
  owner edge. Site retains kind, opcode/role/dimensions and exact member/CP offsets.
- Member-reference edge: `(contentKey, cpIndex)` to the exact symbolic member.
  `uses=[]` means a CP reference with no decoded operand/bootstrap use. Instruction
  uses and method-handle/bootstrap uses have separate kinds and retain operand
  CP indexes, handle kinds, offsets, bootstrap and argument ordinals. No CP entry
  by itself becomes a call site. Never replace the symbolic owner with a guessed
  inherited declaring owner.
- Relationship edge: `(contentKey, relationship.ordinal)`. INNER_OUTER is inner
  to outer (nullable for anonymous/local rows), ENCLOSING is this owner to enclosing
  owner with nullable method pair, NEST_HOST is this owner to host, NEST_MEMBER is
  host to listed member. The containing class supplies the evidence witness;
  foreign InnerClasses rows are retained without treating them as this class's
  own children. Preserve every InnerClasses row, including null outer/simple name.
- Dynamic-reference node: `(contentKey, cpIndex)` with kind, NameAndType, bootstrap
  index and code sites. Bootstrap nodes retain ordered argument CP indexes and
  nested-bootstrap adjacency without recursively expanding cycles. The handle
  mapping is retained by `memberReferences[].uses` with the operand handle CP
  index and kind. Runtime target is always UNKNOWN in this static index.

Semantic validation is required after JSON shape validation: foreign keys resolve;
ordinals/CP indexes are in bounds and unique; payload CRC/size agree; declared owner
matches the member's logical owner; each feature occurs once; required profile
features are COMPLETE; sources/receipts/modes have compatible evidence; archive
members are unique by ID; all artifact paths remain within the protected index
root; declared artifact counts/hashes match. These invariants are not all expressed
by JSON Schema, and the shape prototype does not claim to test them all.

### Exact parser and view keys

For deterministic cross-language keys define
`H(tag, parts) = SHA256(ASCII(tag) || 00 || concat(U32BE(byteLength(p)) || p))`.
Each part is explicitly either exact artifact bytes or UTF-8 text; hashes passed
as parts are their lowercase ASCII hex strings. Never concatenate identifiers
with slashes, `$`, `:`, NUL or unescaped user names to form a parseable key.

- `parserKey = H("original-class-parser-v1", [sourceTreeDigest, executableDigestOrSourceLauncherDigest, readerCodecDigest, schemaDigest, featureProfileDigest, exactLimitsDocumentDigest, identifierAndLiteralRedactionPolicyDigest])`.
- Parsed facts live under `parsers/<parserKey>/classes/<classSha256[0:2]>/<classSha256>.json`
  or deterministic bounded JSONL shards committed by a manifest. Archive catalogs
  live under `archives/<archiveSha256>/catalog.jsonl`. Data-only JSON, no serialized
  Java/Python objects or dynamically imported cache code.
- `unitKey = H("source-unit-v1", [sourceInventorySha256, sourceRootIdentity, exactRelativePath, selectedSourceSha256, sourceParserAndCompileContextDigest, mode, namespaceMapAndTransformPlanDigestOrNone])`.
- `viewKey = H("static-original-source-closure-v1", [indexManifestSha256, sourceInventorySha256, sortedDependencyCatalogManifestDigests, platformCatalogManifestDigestOrNone, closurePolicyDigest, rootMemberTupleDocumentDigest, modeAndTransformPlanDigestOrNone])`.

Pins for source inventory/context include exact source parser version/options,
syntax status, toolchain/compiler/dependency identities if observed, source
relative paths and chosen bytes, and any emitted-set receipt. Root/dependency
arrays have deterministic explicitly sorted tuple ordering. Evidence/proof ledgers
are separate pinned inputs to any recovery-status join; they are not inserted into
class-facts cache keys or silently cached in class metadata.

The synthetic prototype's simple profile hash is intentionally smaller than this
production key. Its admission test models required rejection decisions; it does
not implement a secure filesystem, signature scheme or immutable-file service.

## Archive bounds, path distinctions and admission

Proposed production defaults, drawn from existing limits and subject to explicit
profile versioning: 8 GiB container, 64 MiB central directory, 1,000,000 entries,
16 MiB aggregate raw name bytes, 64 MiB per class, 16 GiB aggregate expanded class
bytes, 100,000 references per class and nesting depth 32. Explicitly fail a bound
instead of dropping edges. The synthetic profile is much smaller and is recorded
in `test-outcomes.json#/parserProfile`. No speed or sufficiency claim is made for
these production bounds before a coordinator compatibility test.

1. Before opening a high-level ZIP reader, preflight bounded EOCD/ZIP64 records,
   single-disk counts and central-directory ranges. Production should retain the
   existing ZIP64 compatibility from E6; the tiny prototype explicitly rejects it.
2. Enumerate the central directory once with aggregate name/entry bounds. Preserve
   each record ordinal and exact raw name bytes, including duplicate occurrences.
   UTF-8-flag decoding is strict; unflagged ASCII is unambiguous. Non-ASCII legacy
   encodings need an explicitly keyed charset policy or remain unsupported. Do
   not guess through filesystem decoding or normalize Unicode.
3. Use ordinal plus raw local-header offset for payload binding. Exact duplicate
   raw names all remain inadmissible even for identical content, because consumers
   may disagree on lookup semantics. Do not fetch a duplicate by `getEntry(name)`
   or pick the first occurrence. A complete duplicate catalog requires no payload
   decompression. If duplicate bytes are later needed for diagnostics, use direct
   bounded per-offset reads under a separately approved policy.
4. Store case-only names separately. `asciiCaseGroupSha256` hashes raw bytes with
   ASCII A..Z folded only as a collision diagnostic; it is never a lookup key.
   `p/A.class` and `p/a.class`, NFC/NFD names and names containing `$` stay distinct.
   Never extract these members onto a case-insensitive filesystem for identity.
5. Reject absolute, traversal, empty/dot components, backslash, drive/ADS/control
   names for binding; keep inventory failure rows. Directory trailing slash is
   allowed only for catalogued directory entries. MR paths must be canonical
   decimal releases 9..65535; malformed variants are not flattened. Base release
   is zero; resource/nonclass entries have null logical owner/release. Every MR
   variant is retained separately, regardless of the manifest boolean.
6. Reject encryption and unsupported compression explicitly. Stored/deflate are
   the intended initial production profile. Handle ZIP data descriptors and ZIP64
   sizes under explicit framing rules; compare local/central method/name/flags,
   sizes and CRC when fields are available. Reject inconsistent or overlapping
   payload ranges; those production cases are not covered by the tiny prototype.
7. On each admitted read, enforce actual expanded-byte bounds while inflating,
   compute uncompressed SHA-256 and CRC32 together, and compare actual size/CRC
   to the directory metadata. A class hash permits parse reuse; CRC32 alone never
   does. Verify owner/path binding on **every** member, including content-cache hits.
8. Cache parsed facts only after full framing and required profile checks. Cache
   deterministic malformed-byte/unsupported-version failures under that exact
   parser key, not transient file I/O, stale receipts or caller traversal-budget
   exhaustion. Store class-byte-bound failures as member failures until bytes are
   admitted under an adequate keyed profile.

### Protected cache identity and stale rejection

The historical expected original hash in E1 is a protected **expectation**, not a
measurement of the current mutable path. An unchanged path, inode/file ID, size,
mtime, central-directory digest or per-member CRC cannot prove full-archive SHA
identity. No implementation may call those a cryptographic cache hit.

Admissible reuse has exactly two declared modes:

- `IMMUTABLE_ADMISSION`: a trusted, independently pinned admission receipt binds
  original SHA and size to the exact immutable object/handle read by this job.
  Admission must have hashed the bytes at a permitted earlier boundary; it must
  prevent mutation or hold a platform-appropriate deny-write identity lease. A
  writable file named after a hash is not an immutable store. File metadata and
  bounded directory fingerprints are additional rejection checks, not the trust
  root. No such service/lease was found or assumed present during this research.
- `OFFLINE_SAVED_INDEX_ONLY`: consume saved artifacts whose digests and producer
  receipt are independently pinned, with `currentPathVerified=false`. This gives
  facts about that historical archive identity; it neither opens the original nor
  certifies that the current `lunar-original.jar` still has those bytes.

Otherwise reject current-path reuse as `MUTABLE_PATH_UNVERIFIED`; leave a stronger
whole-archive admission measurement to an explicitly authorized coordinator phase.
This agent performs neither admission nor archive hashing.

Reject an index on expected archive-hash/size mismatch, parser/config/schema change,
missing committed receipt, untrusted cache manifest, artifact digest/count mismatch,
bad key-to-payload binding, altered source inventory/dependency catalog/transform
plan for a view, unsafe cache paths/reparse points, wrong release policy, incomplete
required coverage, or original-hash mismatch with a proof observation. Do not trust
an editable manifest's self-reported hashes without its external receipt pin.
Validate only relevant committed shards on demand after validating their parent
manifest; never treat unvalidated shards as exhaustive negative lookup evidence.
Protect cache directories from symlink/junction redirection; publish in an exclusive
staging directory with atomic artifact commits and the manifest last. Re-read and
verify published artifacts; no partially written file is a reusable cache entry.

## Source closure and archive member references

The default view uses `EXACT_BASE_NO_OVERLAY`. Resolve an exact owner against all
explicit original/supplier/platform catalogs. Duplicate original members, multiple
suppliers, original/dependency/platform collisions and byte-identical duplicate
origins remain AMBIGUOUS, following E4. No implicit classpath precedence. A missing
name is `MISSING_IN_COMPLETE_CATALOG` only after validating a complete catalog;
otherwise `UNKNOWN_PARTIAL_CATALOG`. MR alternatives remain visible but unselected.

Resolve a member reference in stages: preserve its exact symbolic owner/name/
descriptor and Fieldref/Methodref/InterfaceMethodref kind; resolve owner candidates;
optionally traverse super/interfaces for a separately versioned static declaration
lookup. Keep a lookup result separate from dispatch and linkage/access proof.
Inheritance cycles, unresolved supertypes or multiple viable declarations block
that optional lookup. Virtual/interface dispatch and runtime receivers stay unknown.
Resource/native/service/reflection-based targets and source-only dynamic references
are **UNKNOWN**, not empty sets. Plausible strings may be separate redacted hints,
never hard edges or automatic missing-input diagnoses.

For source planning:

1. Seed exact archive-member roots and compatible source bindings. A SourceFile
   basename, matching source filename, first `$`, same nest or AST-only lexical
   declaration is a hint, never proof of an emitted binary set. SourceFile paths
   must be treated as data and validated before any root-relative lookup.
2. Form lexical owner groups from verified self InnerClasses and EnclosingMethod
   facts; validate conflicting rows and cycles. Form nest groups separately and
   check host/member reciprocity in the selected release view. A nest may be useful
   for conservative scheduling but does not by itself establish one compilation unit.
   Foreign InnerClasses rows and PermittedSubclasses never merge lexical units.
3. Prefer existing source-hash-pinned successful compilation receipts for an observed
   emitted-class set. Record `EMITTED_SET_OBSERVED` rather than asserting original
   source identity. AST declarations can associate named lexical owners only; local
   and anonymous binary numbering remains unknown without emitted-set evidence.
4. Choose an explicit policy, for example hard static compilation types from headers,
   declaration descriptors, exception types, bytecode operands, bootstrap descriptors,
   annotations, parsed signatures and record components. Preserve CP-only, nest,
   stackmap and debug references as distinct edges; let the policy select them.
   A metadata edge is not automatically a mandatory source recompilation edge.
5. Compute source-unit dependency SCCs and expand until no required unit/owner edge
   remains outside the workset. Do not emit a closed plan across parse/coverage gaps,
   ambiguous resolution, unresolved source association or traversal truncation.
   Use deterministic shortest typed witness paths for blockers. `witnessOrdinal`
   identifies a relationship/type/member row according to edge kind.
6. A successful compile/strict match for one retained class cannot promote an
   excluded failed owner or an incomplete emitting unit. Ordinary/adapted raw/final
   namespaces and transform receipts stay distinct. `STATIC_PLAN_COMPLETE_FOR_POLICY`
   means exactly that policy's static planning finished; compilation, equivalence,
   runtime, and source-text identity claims remain false.

## Ranked actions with exact integration points

1. **P0 — shared data adapter and explicit incomplete coverage.** Read the saved E1
   report through an independently pinned producer receipt; validate only the tables
   needed. Integrate a common lookup at `RecoveryDependencyFrontier.java:126-181`
   and `FindRecoveryDependencyInputsV5.java:139-190`. Preserve exact names and
   ambiguity rules. A one-time streaming import of saved CSV, if coordinator-approved,
   is cheaper to share than reparse per consumer, but no speedup is measured here.
   Do not immediately read the 569 MB references table to answer header-only queries.
2. **P0 — fix parse-reuse ordering.** At supplier scanner lines `170-172`, hash
   validated uncompressed bytes first, then `computeIfAbsent(parserKey,classSha)`;
   normalize `BytecodeIndex.Data` entry/release prefixes out before persistence
   (`BytecodeIndex.java:283-313`). Every use must redo archive-name/declared-owner
   binding. Do not memoize `ZipEntry`, mutable pool objects, array positions into
   overwritten byte buffers, caller-specific source roots or proof statuses.
3. **P1 — versioned metadata supplement.** Reuse Reader/Pool and instruction
   extraction (E3), E4 ownership/annotation framing, E6 ZIP admission and E9 Record
   framing in a new source/tool/profile. At `RecoveryDependencyFrontier.java:213-250`
   replace its repeated supplemental walk with stored normalized structured facts.
   First cover SourceFile, InnerClasses, EnclosingMethod, NestHost/NestMembers and
   named attribute inventory; then signatures, record/module/debug/stackmap type
   references under separately tested feature profiles. Do not modify the oracle.
4. **P1 — independent source view.** Replace first-`$` planning heuristics at
   `RecoveryDependencyFrontier.java:373-383` with the source binding/view join above.
   Feed selected source hashes and syntax states from `SourceRecovery.java:153-189`.
   Optional source parse reuse at `119-122,313-359` needs its own source-hash/parser-
   version/options/context key; classfile parse results cannot replace javac syntax
   results. Add closure checks beside planning, not false semantic attribution to
   SourceRecovery's existing parser-only summary.
5. **P2 — meaningful production compatibility/performance test.** Coordinator should
   independently compare approved selected samples against existing saved tables,
   exercise JVM modified UTF-8, CP/tag/version bounds, every advertised attribute,
   malformed/framing failures, ZIP64/data descriptors/overlap rejection, and cache
   publication/concurrency. Measure cold admission, warm header queries, warm member
   queries, closure planning, bytes read, parse calls and memory. This agent did not
   run those tests and supplies no claimed wall-clock speedup.

Legacy import caveat: existing CSV is sorted and lacks raw ZIP names/central-directory
ordinals, CRCs, original declaration order, complete CP-only references and ownership
attribute payloads. Import it as a separately versioned `legacy-bytecode-tables-view-v1`
with known gaps. Never invent physical ordinals/CRCs/attribute coverage to publish a
native `archiveMember` or `classFacts` row satisfying this contract. A native complete
index requires an approved metadata admission/supplement pass or equivalent already
saved detailed evidence. E1's `complete=true` means BytecodeIndex's own scope, not
complete source closure or this proposed schema.

## NEW measured prototype outcomes

Executed once each from repository root using installed Node `v22.22.3`:

```powershell
node decompiled/roundtrip-candidates/acceleration-research-v1/12-original-archive-index/prototype.cjs
node decompiled/roundtrip-candidates/acceleration-research-v1/12-original-archive-index/validate-contract.cjs
```

- Byte/ZIP/cache prototype: **42 PASS, 0 FAIL**, `test-outcomes.json#/tests`.
  Covers header/member/unused-CP/nest metadata, explicit unknown dynamic references,
  truncation, trailing bytes, version/minor/nest bounds, duplicate singleton metadata,
  stored/deflated equality, exact duplicates, case/Unicode distinctions, unsafe paths,
  malformed releases/UTF-8 names, CRC and local-header-name corruption, resource
  budgets, encryption, explicit ZIP64 rejection, stale archive/parser/tampered catalog/
  partial publication rejection, and saved-only versus current-path identity.
- One synthetic base+MR pair with identical class bytes made **1 parse call and
  1 parse-cache hit**. Wrong declared-owner binding was rejected even on a hit.
  This measures control flow only, not original-archive performance.
- Wire contract: **13 PASS, 0 FAIL**, `schema-checks.json#/tests`; all local `$ref`s
  resolve, all six record shapes have synthetic positive examples, and extra identity
  fields, missing parser key, invalid version type, unsupported dynamic-completeness
  claims, invented source-completeness enum and STAGING publication are rejected.
- Total: **55 new synthetic tests passed; 0 failed; 0 original archives opened or
  hashed; no JVM started or client classes loaded.** Python was unavailable, so the
  permitted new prototype uses built-in Node modules; no dependencies were installed.

The scripts use create-new output flags to avoid silently replacing saved outcomes.
For an intentional independent rerun, preserve/copy this entire child directory to
an approved fresh child-owned location and remove only that copied run's generated
test output files before running; do not replay against the original JAR.

## Limitations and remaining questions

The prototype is **ASCII constant-pool metadata only**, not strict general modified
UTF-8, bytecode/descriptor/JVM verification or a production parser. It reads tiny
in-memory synthetic ZIPs, supports stored/deflate without data descriptors, rejects
ZIP64 and directory entries, and does not check all overlapping-payload or raw-deflate
trailing-data cases. The schema checker implements only the keywords used in this
file; it is not a general draft-2020-12 compliance suite. It tests shape, not all
cross-record semantic invariants. No actual original-JAR metadata index was built.

Preview-minor retention in the byte prototype follows BytecodeIndex's policy; the
frozen oracle currently rejects previews (E8). All production attribute profiles and
version compatibility remain separate explicit gates. Runtime/dynamic/source-only
references remain UNKNOWN. Existing archive/source evidence has not been re-attested,
no full-client build or runtime parity is established, and no accepted class count
changes. The coordinator still needs to choose a genuine immutable admission/lease
provider or operate honestly in saved-index-only mode.
