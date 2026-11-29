# Workstream 15 — adapted ledger v5

**PASS with historical limitations.** Implemented the reusable fail-closed
`New-AdaptedRoundtripLedgerV5.ps1` and new
`Test-AdaptedRoundtripLedgerV5Evidence.ps1`. Final suite: **36/36 PASS**. Validated
all **23 unique v4 nonordinary adapted identities** from saved evidence.

Exact new MATCH entries:

- Ordinary: `[]` (0).
- Adapted: `[]` (0).

The 23 identities are historical carry, not new proof. The 155 ordinary baseline
identities are preserved as the exclusion set. The 26 final matching observations
deduplicate to 23 after two ordinary event overlaps and one repeated captured
helper. `historical-carry-receipt.json` and `baseline-result.json` give the exact
23-entry list; `baseline-ledger.json` retains each report/candidate/source/chain
association. No baseline identity is missing.

## Exact selected outcomes

| Profile | Selected | MATCH | MISMATCH | UNRESOLVED |
| --- | ---: | ---: | ---: | ---: |
| previous-1 | 5 | 5 | 0 | 0 |
| previous-2 | 1 | 1 | 0 | 0 |
| previous-3 | 1 | 1 | 0 | 0 |
| hud-1 | 2 | 2 | 0 | 0 |
| hud-2 | 3 | 3 | 0 | 0 |
| coordinates | 3 | 3 | 0 | 0 |
| events-enum | 2 | 1 | 0 | 1 |
| events-debug | 3 | 3 | 0 | 0 |
| config | 7 | 4 | 2 | 1 |
| render-input | 4 | 2 | 2 | 0 |
| captured-fields | 3 | 1 | 2 | 0 |
| Total | 34 | 26 | 6 | 2 |

Complete selected failures, using exact entry names:

1. `events-enum` — UNRESOLVED, unsupported class attribute `Record`:
   `com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`.
2. `config` — UNRESOLVED, unsupported method attribute `RuntimeInvisibleTypeAnnotations`:
   `com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class`.
3. `config` — MISMATCH, 26 retained differing facts:
   `com/moonsworth/lunar/client/IROOICRHIOHHCHCHOCCRCROCRRCOHR/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class`.
4. `config` — MISMATCH, 21 retained differing facts:
   `com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class`.
5. `render-input` — MISMATCH, six retained differing facts:
   `com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`.
6. `render-input` — MISMATCH, 40 retained differing facts:
   `com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI.class`.
7. `captured-fields` — MISMATCH, 40 retained differing facts:
   `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class`.
8. `captured-fields` — MISMATCH, 40 retained differing facts:
   `com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class`.

All saved differences/reasons from these reports remain in
`baseline-result.json` and `baseline-ledger.json`. The oracle originally capped
differences at 40 and truncated some long values; those bounds are unchanged.
The ledger also retains 39 complete raw-emission observations, including 28 raw
failures. Total retained observations: 73; non-MATCH observations: 36. These totals
include repeated scope observations, not just unique classes.

## Evidence and execution

The authority boundary is an independently supplied SHA for a reviewed catalog,
not a report's self-description. Final catalog SHA256:
`278441f952577ba29608543d2655879175775fada916900eec08a41e1a93d871`.
The catalog authorizes the whole selection and every evidence file; arbitrary
replacement reports cannot self-authorize. It is not a digital signature or a
claim that this tool observed the historical execution.

Final durable ledger: `baseline-ledger.json`, SHA256
`a081fab32a032a654da7600c64d0177006e9932d64a1cd6274ad37e98dd878fa`.
Final test summary: `fixtures-summary.json`, SHA256
`af42f78ecdaa606aff30dae5f50c2550f19cf99a64b978bef9f35381dbe6a49d`.
`fixture-evidence.zip` preserves the complete final 36-case test run.
`compiler-context/` preserves 35 exact saved compiler log/argument files covering
all 11 profiles, with original and preserved hashes in its index.

Compiler experiments: **0**. Transformation invocations: **0**. Strict oracle
invocations: **0**. Old fixture suite replays: **0**. Target class loading or
execution: **0**. No Git operations or subagents were used.

The saved compiler/event scope with exit code 4 retains its partial MATCH and
UNRESOLVED sibling. It remains historical carry. The full dispatcher was not
emitted; the missing real `io.sentry.Hint` dependency remains unresolved. HUD
adapted subsets retain all five classes from each original compiler scope.
Captured-fields correctly links to Coordinates v3, not the unrelated v4 source
trial. Namespace/alias inverses, synthetic method naming, captured-field naming
and candidate-only frame pruning remain explicit transformations.

`validation-invocations.json` records all five adapter assembly attempts, four
baseline validator attempts and three runs of the new test suite, including the
development failures. These are ledger/adapter checks, not compiler or oracle
experiments. The final baseline attempt and final suite both exited successfully.

## Preservation and limits

The main JAR is unchanged before/after:
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
The strict oracle is unchanged before/after:
`cc5ece2fe41871c1fb51f63e1d3dde288f7afb86328164e0ee2d3e1f5b91e991`.
All 54 initially protected inputs, all 159 ledger inputs and the 35 supplementary
saved compiler context files are unchanged in this workstream. Exact before/after
rows are in `protected-hashes.json`.

The historical config v4 evidence recorded unrelated protected-set drift in
`TypeAnnotationAudit.java`; this limitation is preserved in
`historical-limitations/` and is not erased by current preservation checks.
Nine sealed durable audits stay pinned in their existing locations instead of
duplicating user-home paths. The final selection requires no ignored build files.
Candidate outputs are preserved only as candidate-only ZIP inventories, with no
original class extraction and no new loose `.class` artifacts. Seven unselected
adapter-development payloads are listed in `evidence-closure.json` as nonproof.

Ownership is lexical and hash-bound; this validator is not Java compilation,
source-text identity, source semantic equivalence or a structural-oracle replay.
Unchanged entry names are required across transformations. No runtime test,
whole-client build or parity claim is made.

New tools live in `fabric-mod/tools/deobfuscation/`. Documentation is
`fabric-mod/docs/deobfuscation/roundtrip/adapted-ledger-v5.md`. All other durable
artifacts live in this candidate directory. Terminal `inventory.json` enumerates
every owned durable artifact, including this result and the two tools/doc, except
itself. Its SHA is supplied in the final handoff to avoid a circular self-hash.
