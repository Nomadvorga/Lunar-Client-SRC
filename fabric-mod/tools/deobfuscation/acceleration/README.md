# Source recovery acceleration tools

These tools prepare source recovery work from saved evidence. They do not run a
compiler, load client classes, change class files or grant new MATCH results.
The existing `resolved-class-structure-v1` oracle remains unchanged.

## Implemented

`plan.cjs` authenticates explicitly pinned saved input receipts, compiler results,
strict reports and typed bytecode snapshots. It classifies observed differences,
keeps complete source-owner closures together, finds strongly connected groups
and propagates excluded dependencies to their dependents. Original and candidate
snapshots stay bound to their own comparison stage. A candidate hash from an
earlier stage is never silently treated as a later candidate hash.

```powershell
node fabric-mod/tools/deobfuscation/acceleration/plan.cjs <pinned-manifest.json> <new-output-directory>
```

The output directory must be a fresh direct child of
`fabric-mod/build/deobfuscation/acceleration/`. Input paths must stay inside the
repository. Input hashes, strict UTF-8, duplicate JSON keys, gzip expansion,
report counters, policy, complete selected membership and target-execution flags
are checked before publishing output. Blocked dependency witnesses use compact
predecessors and bounded displayed paths.

Classification parses native JSON member keys separately from attribute paths.
A method named `StackMapTable` therefore does not imply a frame difference.
Clipped values and bounded native difference displays remain explicitly
nonexhaustive; a repair family is a diagnostic suggestion, not an admission.

The current planner has only saved typed-reference coverage. Source-only
dependencies, annotation processing context, exception-handler coverage and
external ABI closure are incomplete. Its proposed subsets are consequently
**not dispatchable**: `dispatchable` is false and dispatch counts are zero.
Neither a complete source-owner closure nor a saved MATCH proves compiler
dependency closure. Do not feed the proposal to javac as an approved plan.

`order-source.cjs` materializes narrowly qualified declaration-order hypotheses
into a new directory. It moves complete nested-class source blocks while checking
the pinned original source, exact block bytes, original block multiset, prefix,
suffix, gaps and the resulting lexical order. It rejects unsupported syntax and
ambiguous boundaries rather than guessing. Original sources remain unchanged.

```powershell
node fabric-mod/tools/deobfuscation/acceleration/order-source.cjs <pinned-order-manifest.json> <new-output-directory>
```

The input must bind a reviewed `PROPOSED_UNCOMPILED` research proposal, exact
source hashes, complete owner/nested membership and full order-only witnesses.
The writer currently accepts a narrow ASCII source grammar with two to six flat
trailing public static nested classes. It is not a general Java parser.
Materialized sources remain **uncompiled hypotheses** until a new measured
compiler run, full emission inventory and unchanged strict comparison qualify
them. Source block movement is not a bytecode transformation or an acceptance.

`strict-json.cjs` supplies bounded UTF-8 JSON ingestion. It rejects duplicate
decoded object keys, malformed Unicode bytes, invalid syntax, nonfinite numbers
and excessive depth, size or tokens. Consumer-specific integer and schema checks
still apply.

## Tests and saved examples

The coordinator integration suite has 66 passing synthetic and filesystem
contracts. Its first combined run had one incorrect expected category label;
the assertion was corrected and both runs are preserved in the research record.

```powershell
node --test fabric-mod/tools/deobfuscation/acceleration/plan.test.cjs fabric-mod/tools/deobfuscation/acceleration/strict-json.test.cjs fabric-mod/tools/deobfuscation/acceleration/order-source.test.cjs
```

The saved event example contains 41 source owners and 55 classes. A previous
35-owner subset omitted a parent of a retained child and failed compilation.
The planner exposes that edge from saved metadata. Its 34-owner, 35-class observed
upper bound is still not dispatchable because dependency coverage is incomplete.
None of the 49 saved matching rows is newly accepted by this operation.

Five independently checked declaration-order proposals have also been
materialized, moving twelve complete source blocks. No new client compilation
or class comparison was performed. The example builders are one-shot
registrations tied to these saved repository receipts; they refuse existing
outputs. They are not production queue admission tools.

## Next integration gates

The fifteen research reports also cover supplier selection, source repair
patterns, invocation caching, archive indexing, hypothesis selection, scheduling,
Record/type-annotation support and admission validation. Their prototypes remain
research artifacts unless explicitly integrated and tested here.

In particular, persistent caches need a complete compilation context and trusted
immutable output admission. There is no verdict cache or production cache hit
path in these tools. Proposed attribute parsers require a separately versioned
oracle and compatibility testing; the frozen oracle has not been extended or
weakened. An isolated parsed metadata fragment does not establish a class MATCH.

Measure any future acceleration as newly admitted complete source units per
campaign wall time, retaining failed attempts and unknown costs. No speedup
factor or full-client readiness percentage has been measured by this research.
