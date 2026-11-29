# Independent synthetic planner contract — prototype 1

This is a proposed adversarial interchange contract, not an assertion about the
coordinator's implementation, actual saved-report formats, verifier policy, or
accepted class counts. Every report ID, class, owner, path, digest and compile
invocation in the corpus is invented. No historical fixture is copied or run.

## Decisions and authority

- `REJECTED`: unparseable, unbounded, unsafe, contradictory, wrong-identity, or
  wrong-policy submitted evidence. No plan groups are returned.
- `BLOCKED`: valid metadata lacks a complete, compiled, all-MATCH requested source
  closure. Reasons and affected owners are returned; no plan groups are returned.
- `READY_REVIEW`: the entire explicit request has a dependency-closed review plan.
  It confers no acceptance, verification, fresh compiler result or execution right.
- Every output has `accepted: false` and `commands: []`. There is no execution API.
  Cache payloads cannot add owners, commands or acceptance.

The request is atomic: if any requested owner is blocked, all plan groups are
withheld. Unrequested, unrelated valid-but-failed owners need not block a request.
Malformed or contradictory submitted evidence rejects the submitted collection;
the prototype never chooses a convenient conflicting report as authoritative.

## Portable fixtures

`fixtures/cases.json` is UTF-8 JSON with `format`, `synthetic`, `expected_contract`
and `cases`. Each case has a stable `id`, category, purpose, input and complete
hand-authored expected output. `corpus.schema.json` specifies this envelope, not
the validity of intentionally bad reports. The runner validates the relevant
envelope invariants itself; no third-party JSON Schema validator is required or
claimed to have been run. JSON pointers use the exact stored array indices.

Input has `request: {owners, exclude, identity}`, a `reports` array of wire values,
and optionally a cache entry. Optional `limits` are trusted test-harness budget
overrides, never report-controlled configuration in an integration.

Wire values are `{encoding: "json", document: ...}`, `{encoding: "utf8", text:
...}`, or `{encoding: "bytes-base64" | "gzip-base64" | "zip-base64", base64: ...}`.
Base64 is strict. Compressed fixtures contain actual deterministic bytes. ZIP
fixtures are never extracted and cannot contain executable dependencies.

## Synthetic report shape

All report fields are required; unknown report fields reject:

| Field | Meaning |
| --- | --- |
| `schema` | Exactly `synthetic.saved-report/1`. |
| `report_id` | Stable report identity; same ID and differing content conflicts. |
| `oracle` | Exact synthetic name, version and binary SHA-256 tuple. |
| `policy` | Exact synthetic policy ID, policy hash and attribute-coverage hash. |
| `identity` | `ordinary` or `adapted`, exactly matching request, sources and units. |
| `scope` | Complete status, Boolean capped/truncated, integer omitted count, selected class set. |
| `compile` | Status, completion flag, nonempty invocation ID, per-source units and source hashes. |
| `sources` | Owner, relative source path, SHA-256, identity, exhaustive emitted class inventory and owner dependencies. |
| `results` | Class, owner, status, original/recovered/source hashes and optional explicit nest host. |
| `nests` | Explicit nest host and exhaustive nest member identities. |

Class names are deliberately restricted to a portable ASCII internal-name subset.
Result source hashes must bind to their source owner; compile unit hashes must bind
to that same source revision. Original and recovered byte hashes may differ even
when the saved structural status is MATCH. Exact duplicates are idempotent, while
hash, owner, source alias, dependency metadata or result-status conflicts reject.

Selected classes must equal reported class identities. A complete selected scope
still cannot stand in for all classes of its source or all explicit nest members.
Dollar signs alone never infer nest membership. Missing source/nest peers block;
inconsistent explicit nest hosts or owners reject.

Report-level failed, skipped, mixed or incomplete compilation blocks all source
owners supplied by that report, including a successful individual unit in a mixed
job. A failed/skipped/missing unit also blocks its owner even under a success flag.
These deliberately conservative rules prevent promotion from a misleading MATCH
subset. This is an integration policy choice, not a changed verifier rule.

## Graph semantics

Begin with requested owners and include all transitive dependencies. Exclusions,
missing owners, non-MATCH results, incomplete sources/nests and failed compile
evidence block their owner and all dependants. Cycles are valid only as complete
strongly connected review groups; every external prerequisite must precede a
group. Owners and tie-breaking groups are sorted lexically. An incomplete or
failed member blocks its whole cycle. No command or compiler invocation is built.

The prototype computes mutual reachability instead of relying on a production
Tarjan implementation. The independent graph checks use a Boolean transitive
closure matrix for all 512 directed graphs on three vertices, then independently
check closure, exact SCC grouping, dependency ordering and failure propagation.

## Resource and path boundaries

Default budgets: 128 KiB wire bytes; 64 KiB expanded bytes; compression ratio 100;
one ZIP member; JSON nesting 48; 16 reports; 128 owners; 512 rows; 1,024 edges.
Budget equality is permitted. Decompression has an output cap before JSON parsing;
ZIP declared sizes/ratios are checked before member reads. Only one unencrypted,
non-symlink `report.json` in stored/deflate ZIP form is allowed. Gzip must contain
exactly one complete member with no trailing data. Nested archives are rejected.

Paths must be canonical relative forward-slash paths without dot/empty segments,
controls, colons, trailing spaces/dots or reserved Windows device components.
Paths must use NFC; aliases are checked with conservative case folding. Unpaired
Unicode surrogates reject before identity hashing. ZIP original filenames are
checked before their library-normalized forms, and prefix/trailing polyglots are
rejected. A nest host cannot simultaneously claim membership in another nest.
No filesystem containment or symlink safety claim follows from lexical metadata
checks; integrations must apply their own filesystem policy before any later IO.

## Cache boundary

The synthetic key explicitly binds planner schema, full oracle/policy identity,
ordinary/adapted identity, request, every report, source/nest inventory, compile
metadata and selected scope. Digests use sorted-key compact UTF-8 JSON, preserving
array order. Semantically equivalent array permutations may therefore miss cache;
they must still recompute the same plan. Omitted/stale fields invalidate the hint.

Committed state, positive integer generation, equal observed generation and a
payload digest are checked. Writing, raced, corrupt or unsafe entries are ignored.
Even a matching, well-hashed fake plan is ignored as authority: graph eligibility
is always recomputed. These are synthetic concurrent-write *states*, not proof of
filesystem atomic rename, locking, durability or real parallel-writer correctness.

## Reproduction and integration

Run from this directory with Python 3, standard library only:

```text
python -B build_corpus.py
python -B run_suite.py
python -B finalize_results.py
```

`build_corpus.py` imports no planner and never derives expected decisions by
executing the subject. `run_suite.py` imports only this directory's fixture factory
and independent prototype, writes `test-results.json` here, and never invokes a
historical tool, fixture, compiler, target, oracle or external command.
On the observed Windows environment, the installed interpreter is selected with
`py -3.14 -B` because `python` resolves to the Microsoft Store alias. The duplicate
ZIP member warning during fixture construction is intentional adversarial input.

Map the coordinator's normalized report/input/output into this contract in a
separate adapter before running these fixtures against it. Preserve raw wire
fixtures for classifier tests; do not normalize away truncation, duplicate keys,
caps, identity mismatches or compressed-resource attacks. Prototype passes alone
provide no evidence that the coordinator implementation passes this corpus.
