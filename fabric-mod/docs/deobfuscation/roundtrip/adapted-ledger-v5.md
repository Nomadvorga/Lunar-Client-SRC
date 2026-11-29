# Adapted roundtrip ledger v5

Workstream 15, November 29, 2026. The new `New-AdaptedRoundtripLedgerV5.ps1`
validates saved source-derived adapted evidence without running a compiler,
transformation, strict oracle, JVM client class, or historical fixture suite.
Existing ordinary ledger/import tools, source materializer, strict oracle and
original archive remain unchanged.

The frozen fourth-cycle baseline passes evidence validation: **23 unique
nonordinary adapted identities carried, zero new ordinary identities and zero
new adapted identities**. The 155 ordinary identities are used only for overlap
exclusion. The historical 92 metadata-restored option-holder proofs and WebOSR
archive are outside this ledger.

## Interface and authority

Run in PowerShell 7 from the repository root, with a fresh output path:

```powershell
./fabric-mod/tools/deobfuscation/New-AdaptedRoundtripLedgerV5.ps1 `
  -Selection decompiled/roundtrip-candidates/adapted-ledger-v5/baseline-selection.json `
  -TrustCatalog decompiled/roundtrip-candidates/adapted-ledger-v5/baseline-trust-catalog.json `
  -CatalogSha256 278441f952577ba29608543d2655879175775fada916900eec08a41e1a93d871 `
  -OutputFile fabric-mod/build/adapted-ledger-v5-review/ledger.json
```

The catalog SHA must come from a separately reviewed handoff. Calculating a fresh
SHA for an arbitrary report or its self-authored catalog is not authentication.
There is no digital signature and this script cannot prove that a past process
ran. It verifies that the exact externally authorized files satisfy the evidence
contract. An authorized reviewer controls that boundary.

The schema is repository-specific: it pins the main JAR and unchanged strict
oracle identities. It accepts caller-selected scopes and source owners, rather
than hardcoding the 23 class names. Outputs must be fresh files below
`fabric-mod/build/`; unsafe paths, reparse points and conflicting pins fail.

The selection schema is `adapted-ledger-selection-v5`. Each scope contains:

- A unique ID and evidence mode, compiler command/result/input pins, exit-code
  and source-input JSON pointers, complete compiler-emission inventory, and its
  complete saved strict report.
- Exact source bytes, original compiler input path and lexically declared
  top-level owner. Every emitted class, including nested and anonymous classes,
  must have one source owner; every final class has an explicit binding.
- Ordered candidate-only ZIP inventories from compiler output through every
  transformation. Each class entry has its SHA and matching internal `this_class`.
- A tool pin, external spec pins or explicit embedded-policy declaration, exact
  saved audit pins, policy projections, and input/output SHA projections for
  every class in every transformation link.
- The final complete selected-scope strict report. Historical mode also requires
  an explicit no-replay, no-new-proof receipt tied to the prior index.

The trust catalog schema is `adapted-ledger-trust-catalog-v5`. It pins the whole
selection and an independently authorized file allowlist. Every consumed evidence
file must be on that allowlist; a selection cannot authorize its own replacement
report. Missing files, hash mutations, duplicate JSON keys and scope conflicts
prevent successful output.

## Validation and counting

The validator checks the strict tool/policy/disclosures; integer counters; exact
report-entry set versus the physical candidate archive; candidate hashes; original
class hashes read from the pinned JAR; failure reasons/differences; and the truth
of the scope-success flag. It does not run the oracle or recompute structural
parity. Raw compiler scope and final selected scope are both retained, including
all non-MATCH observations. A selected adapted subset does not hide unselected
compiler siblings: their raw observations remain in the output.

The class reader only traverses constant-pool metadata to verify `this_class`.
Lexical Java ownership and JSON-pointer utilities are reused from the unchanged,
SHA-pinned `MaterializeVerifiedSources.ps1` through `-LibraryOnly`.

Modes have different counting consequences:

| Mode | Retained evidence | New-proof eligibility |
| --- | --- | --- |
| `historical-carry` | Full saved chain and prior per-entry report attestation | Never |
| `observation-only` | Full saved chain and outcomes | Never |
| `saved-measurement` | Full authorized measurement closure | Only a successful compiler run and fully matching final scope, absent from both ordinary and historical baselines |

Synthetic catalogs never produce new proof. Historical identities remain excluded
even if relabeled as saved measurements. Failed or partial compiler runs cannot
produce new proof. Matching entries are deduplicated by exact case-sensitive
relative class entry. Ordinary overlaps are excluded; repeated nonordinary
observations are retained but count once. Conflicting statuses for the same entry
and candidate bytes fail validation.

## Frozen baseline result

| Profile | Complete raw emitted | Final selected | MATCH | MISMATCH | UNRESOLVED | Compiler exit |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| previous-1 | 5 | 5 | 5 | 0 | 0 | 0 |
| previous-2 | 1 | 1 | 1 | 0 | 0 | 0 |
| previous-3 | 1 | 1 | 1 | 0 | 0 | 0 |
| hud-1 | 5 | 2 | 2 | 0 | 0 | 0 |
| hud-2 | 5 | 3 | 3 | 0 | 0 | 0 |
| coordinates | 3 | 3 | 3 | 0 | 0 | 0 |
| events-enum | 2 | 2 | 1 | 0 | 1 | 4 |
| events-debug | 3 | 3 | 3 | 0 | 0 | 0 |
| config | 7 | 7 | 4 | 2 | 1 | 0 |
| render-input | 4 | 4 | 2 | 2 | 0 | 0 |
| captured-fields | 3 | 3 | 1 | 2 | 0 | 0 |
| Total observations | 39 | 34 | 26 | 6 | 2 | |

The 26 final MATCH observations reduce to 23 unique nonordinary identities after
two ordinary event overlaps and one repeated captured helper. All 23 historical
index entries are covered. The output contains 73 observations: 39 complete raw
emissions and 34 final selections. It retains 28 raw failures and eight final
failures. These are observations, not unique class counts; the two HUD profiles
deliberately retain their complete five-class compiler scopes.

Events enum compilation exited 4 and did not emit the full event dispatcher;
the real `io.sentry.Hint` dependency remained missing. Its matching enum is a
historical observation, and its sibling Record remains UNRESOLVED. Config keeps
two mismatches and an unsupported type-annotation result; render-input and
captured-fields keep two mismatches each. No unsupported attribute is stripped.

The captured-fields chain starts with **Coordinates v3** compiler output and its
recorded compiler-alias inverse, followed by captured-field restoration. It is
not attributed to the different Coordinates v4 trial. Prior FPS/config/F3 and
HUD chains keep the original compiler and frame-pruning associations.

## New tests and durable evidence

`Test-AdaptedRoundtripLedgerV5Evidence.ps1` creates 36 ledger-only checks from two
saved source scopes. It runs no old test suite and no compiler/oracle. Checks
cover valid complete scopes, overlap/dedup and failure retention; synthetic and
historical nonpromotion; wrong counters, forged policies/statuses and hash drift;
incomplete reports/inventories; absent or wrong owners; missing tools/specs/chain
links; broken projections; duplicate entries/scope IDs; contradictory identical
candidates; unjustified carry and report substitution; duplicate JSON keys and
unsafe paths. Final result: **36/36 PASS**.

The evidence root is `decompiled/roundtrip-candidates/adapted-ledger-v5/`:

- `baseline-selection.json`, `baseline-trust-catalog.json` and
  `assembly-receipt.json`: exact authorized selection and origin map.
- `payload/`: exact strict reports, compiler/source/tool/spec evidence and 35
  candidate-only ZIP inventories. No original classes are extracted or copied.
- `baseline-ledger.json`, `baseline-result.json` and
  `historical-carry-receipt.json`: full output, compact outcome and no-replay carry.
- `fixtures-summary.json` and `fixture-evidence.zip`: final full test evidence,
  including synthetic mutated reports, manifests, catalogs and accepted ledgers.
- `compiler-context/`: 35 exact saved compiler log/argument files covering all
  11 profiles, with original/preserved hashes; preservation runs no compiler.
- Attempt receipts/logs, `validation-invocations.json` and
  `historical-limitations/`: development failures and prior preservation limits.
- `evidence-closure.json`, `protected-hashes.json` and terminal `inventory.json`:
  durable dependencies, before/after identities and final artifact hashes.

Nine existing sealed durable audits are referenced with exact hashes in their
original repository locations to avoid duplicating user-home paths. No ignored
build file is required by the final selection. Seven unselected setup payloads
are explicitly identified as nonproof leftovers; they are not catalog authority.

## Limits

The current work preserves all 54 initially protected inputs, all 159 ledger
inputs and the 35 supplementary compiler context files unchanged. That does not
retroactively repair config v4's recorded unrelated
`TypeAnnotationAudit.java` protected-set drift; the exact historical limitation is
preserved separately. Reports retain the oracle's original limit of 40 differing
facts and may truncate long fact values. No fuller failure reconstruction is
claimed.

The validator currently requires unchanged class-entry names across stages,
explicit packaged Java sources, supported lexical ownership, and a single source
owner per emitted class. It does not establish source-text identity, JVM
verification, source semantic equivalence, dependency recovery, runtime behavior
or whole-client parity. It aggregates authorized saved evidence only.
